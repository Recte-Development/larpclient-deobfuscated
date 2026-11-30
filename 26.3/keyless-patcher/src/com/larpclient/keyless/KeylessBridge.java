package com.larpclient.keyless;

import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Constructor;
import java.lang.reflect.Modifier;
import java.nio.charset.StandardCharsets;
import java.security.PublicKey;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

// Keyless replacement for com.larpclient.auth.a.H and com.larpclient.loader.u6.z.
// a.H normally fetches a signed archive from larpclient.com; we build an empty u6
// whose q.id() is the requested feature name. u6.z normally loads q.factoryClass();
// we scan the bundled captured feature classes for one assignable to the target.
public final class KeylessBridge {

   private static final String FEATURE_LIST_RESOURCE = "/keyless-features.list";

   private static final Map<Class<?>, Class<?>> IMPL_CACHE = new ConcurrentHashMap<>();
   private static volatile List<String> FEATURE_CLASSES;

   private KeylessBridge() {}

   // Called from patched com.larpclient.auth.a.H(String, long).
   public static Object buildU6(String name, long generation) throws IOException {
      try {
         ClassLoader loader = KeylessBridge.class.getClassLoader();
         Class<?> cPn = Class.forName("com.larpclient.loader.p_$n", false, loader);
         Constructor<?> pnCtor = cPn.getDeclaredConstructor(String.class, String.class, List.class);
         pnCtor.setAccessible(true);
         Object pn = pnCtor.newInstance(name, "", Collections.emptyList());

         Class<?> cPm = Class.forName("com.larpclient.loader.p_", false, loader);
         Class<?> cU6 = Class.forName("com.larpclient.loader.u6", false, loader);
         Class<?> cL  = Class.forName("com.larpclient.loader.u6$l", false, loader);
         Constructor<?> u6Ctor = cU6.getDeclaredConstructor(
               cPm, cPn, ClassLoader.class, byte[].class, Map.class, Map.class, cL);
         u6Ctor.setAccessible(true);
         return u6Ctor.newInstance(null, pn, loader, new byte[32],
               new HashMap<>(), new HashMap<>(), null);
      } catch (ReflectiveOperationException e) {
         throw new IOException("Keyless u6 build failed for " + name, e);
      }
   }

   // Called from patched com.larpclient.loader.u6.z(Class<T>).
   public static Object resolveFeature(Object host, Class<?> target) throws IOException {
      ClassLoader loader = host.getClass().getClassLoader();
      if (target.getName().equals("com.larpclient.loader.u2")) {
         return buildCompositeU2(target, loader);
      }
      Class<?> impl = IMPL_CACHE.get(target);
      if (impl == null) {
         impl = findImpl(target, loader);
         if (impl == null) {
            if (target.isInterface()) return synthesizeInterface(target, loader);
            throw new IOException("Keyless: no feature impl for " + target.getName());
         }
         IMPL_CACHE.putIfAbsent(target, impl);
      }
      return instantiate(impl, target);
   }

   // Build a Proxy for an interface target with every method returning a type-shaped default.
   // The loader asks resolveFeature for dozens of interfaces whose impls never shipped; this
   // is what keeps nj.java:941's Objects.requireNonNull(create(iface)) from tripping.
   static Object synthesizeInterface(Class<?> iface, ClassLoader loader) {
      return java.lang.reflect.Proxy.newProxyInstance(
            loader, new Class<?>[] { iface, AutoCloseable.class },
            (p, m, a) -> interfaceDefault(iface, m));
   }

   private static Object interfaceDefault(Class<?> iface, java.lang.reflect.Method m) {
      Class<?> rt = m.getReturnType();
      if (rt == void.class) return null;
      if (rt == boolean.class) return Boolean.FALSE;
      if (rt == byte.class) return (byte) 0;
      if (rt == short.class) return (short) 0;
      if (rt == int.class) return 0;
      if (rt == char.class) return (char) 0;
      if (rt == long.class) return 0L;
      if (rt == float.class) return 0.0f;
      if (rt == double.class) return 0.0;
      if (rt == java.util.List.class) return Collections.emptyList();
      if (rt == java.util.Set.class) return Collections.emptySet();
      if (rt == java.util.Map.class) return Collections.emptyMap();
      if (rt.isArray()) return java.lang.reflect.Array.newInstance(rt.getComponentType(), 0);
      return null;
   }

   private static Object instantiate(Class<?> impl, Class<?> target) throws IOException {
      try {
         try {
            Constructor<?> c = impl.getDeclaredConstructor(String.class, PublicKey.class, Map.class);
            c.setAccessible(true);
            return c.newInstance("keyless", null, Collections.emptyMap());
         } catch (NoSuchMethodException ignored) {
         }
         Constructor<?> c = impl.getDeclaredConstructor();
         c.setAccessible(true);
         return c.newInstance();
      } catch (ReflectiveOperationException e) {
         throw new IOException("Keyless: cannot instantiate " + impl.getName() + " for " + target.getName(), e);
      }
   }

   // u2 is the bundle factory FunctionalInterface: <T> T create(Class<T>). Each bundle has
   // its own u2 impl in its qN package that only knows how to vend its own feature classes.
   // We don't know name->qN mapping, so return a composite that tries each qN impl in turn.
   private static Object buildCompositeU2(Class<?> u2iface, ClassLoader loader) throws IOException {
      List<Object> impls = new ArrayList<>();
      for (String fqn : features()) {
         Class<?> c;
         try {
            c = Class.forName(fqn, false, loader);
         } catch (Throwable ignored) {
            continue;
         }
         if (c.isInterface() || Modifier.isAbstract(c.getModifiers())) continue;
         try {
            if (!u2iface.isAssignableFrom(c)) continue;
         } catch (Throwable ignored) {
            continue;
         }
         try {
            Constructor<?> ctor = c.getDeclaredConstructor();
            ctor.setAccessible(true);
            impls.add(ctor.newInstance());
         } catch (Throwable ignored) {
         }
      }
      if (impls.isEmpty()) throw new IOException("Keyless: no u2 bundle factories found");
      return java.lang.reflect.Proxy.newProxyInstance(
            loader, new Class<?>[] { u2iface }, new U2Composite(impls));
   }

   private static final class U2Composite implements java.lang.reflect.InvocationHandler {
      private final List<Object> impls;
      U2Composite(List<Object> impls) { this.impls = impls; }

      @Override
      public Object invoke(Object proxy, java.lang.reflect.Method method, Object[] args) throws Throwable {
         if ("create".equals(method.getName()) && args != null && args.length == 1 && args[0] instanceof Class) {
            for (Object impl : impls) {
               try {
                  Object r = impl.getClass().getMethod("create", Class.class).invoke(impl, args[0]);
                  if (r != null) return r;
               } catch (Throwable ignored) {
               }
            }
            Class<?> wanted = (Class<?>) args[0];
            if (wanted.isInterface()) {
               ClassLoader cl = wanted.getClassLoader();
               if (cl == null) cl = KeylessBridge.class.getClassLoader();
               return synthesizeInterface(wanted, cl);
            }
            return null;
         }
         if ("close".equals(method.getName()) && (args == null || args.length == 0)) {
            for (Object impl : impls) {
               try {
                  ((AutoCloseable) impl).close();
               } catch (Throwable ignored) {
               }
            }
            return null;
         }
         if ("toString".equals(method.getName())) return "KeylessU2Composite(" + impls.size() + ")";
         if ("hashCode".equals(method.getName())) return System.identityHashCode(proxy);
         if ("equals".equals(method.getName())) return proxy == args[0];
         return null;
      }
   }

   private static Class<?> findImpl(Class<?> target, ClassLoader loader) {
      if (!target.isInterface() && !Modifier.isAbstract(target.getModifiers())) {
         return target;
      }
      for (String fqn : features()) {
         Class<?> c;
         try {
            c = Class.forName(fqn, false, loader);
         } catch (Throwable ignored) {
            continue;
         }
         if (c == target) continue;
         if (c.isInterface()) continue;
         int m = c.getModifiers();
         if (Modifier.isAbstract(m)) continue;
         try {
            if (!target.isAssignableFrom(c)) continue;
         } catch (Throwable ignored) {
            continue;
         }
         return c;
      }
      return null;
   }

   private static List<String> features() {
      List<String> cached = FEATURE_CLASSES;
      if (cached != null) return cached;
      synchronized (KeylessBridge.class) {
         if (FEATURE_CLASSES != null) return FEATURE_CLASSES;
         List<String> parsed = new ArrayList<>();
         try (InputStream is = KeylessBridge.class.getResourceAsStream(FEATURE_LIST_RESOURCE)) {
            if (is != null) {
               String body = new String(is.readAllBytes(), StandardCharsets.UTF_8);
               for (String line : body.split("\\r?\\n")) {
                  String t = line.trim();
                  if (!t.isEmpty()) parsed.add(t);
               }
            }
         } catch (IOException ignored) {
         }
         FEATURE_CLASSES = Collections.unmodifiableList(parsed);
         return FEATURE_CLASSES;
      }
   }
}
