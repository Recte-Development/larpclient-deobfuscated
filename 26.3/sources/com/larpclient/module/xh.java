package com.larpclient.module;

import com.larpclient.aw;
import com.larpclient.gw;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Supplier;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;

public final class xh extends Module {
   private static final String l = "";
   private static  boolean H;
   private static Supplier<com.larpclient.loader.h> g;
   private static xh Q;
   private static Map<ParticleType<?>, String> t;
   private final Map<String, com.larpclient.module.q> o;
   private static  String[] a;
   private static  String[] b;

   public xh() {
      boolean var10000 = wm.h;
      super(b(26522, -20556), b(26519, -12833), Category.VISUALS, -1);
      this.o = new LinkedHashMap<>();
      boolean var1 = var10000;
      Q = this;

      for (aw.l var3 : aw.l) {
         final String var4 = var3.label();
         this.o.put(var3.key(), this.addSetting(new com.larpclient.module.q(var3.key(), var3.description(), false) {
            @Override
            public String getDisplayName() {
               return var4;
            }
         }));
         if (var1) {
            break;
         }
      }
   }

   public static xh b() {
      return Q;
   }

   public List<p<?>> k() {
      return List.copyOf(this.getSettings());
   }

   @Override
   public Set<y> getNetworkImpacts() {
      return Set.of(y.Z);
   }

   public static boolean S(String var0) {
      xh var2 = Q;
      boolean var1 = wm.h;
      Object var10000 = var2;
      if (!var1) {
         if (var2 == null) {
            return false;
         }

         var10000 = var2;
      }

      if (!var1) {
         if (!((xh)var10000).isRuntimeActive()) {
            return false;
         }

         var10000 = var2.o.get(var0);
      }

      com.larpclient.module.q var3 = (com.larpclient.module.q)var10000;
      var10000 = var3;
      if (!var1) {
         if (var3 == null) {
            return false;
         }

         var10000 = var3.getValue();
      }

      boolean var5 = (Boolean)var10000;
      return var1 ? var5 : var5;
   }

   public static boolean T(ParticleType<?> var0) {
      xh var2 = Q;
      boolean var1 = wm.h;
      xh var10000 = var2;
      if (!var1) {
         if (var2 == null) {
            return false;
         }

         var10000 = var2;
      }

      boolean var5 = var10000.isRuntimeActive();
      if (var1) {
         return var5;
      }

      if (var5 && var0 != null) {
         com.larpclient.loader.h var3 = k$comlarpclientloaderh();
         if (var3 == null) {
            return false;
         }

         String var6 = b(26525, 4406);
         if (!var1) {
            if (S(var6)) {
               return true;
            }

            var6 = t.computeIfAbsent(var0, var1x -> B(var3, (ParticleType<?>)var1x));
         }

         String var4 = var6;
         String var7 = var4;
         if (!var1) {
            if (var4.isEmpty()) {
               return false;
            }

            var7 = var4;
         }

         boolean var8 = S(var7);
         return var1 ? var8 : var8;
      } else {
         return false;
      }
   }

   public static boolean B() {
      boolean var0 = wm.h;
      if (k() == null) {
         return false;
      }

      boolean var10000 = S(b(26525, 4406));
      if (!var0) {
         if (!var10000) {
            var10000 = S(b(26516, -19998));
            if (var0) {
               return var10000;
            }

            if (!var10000) {
               return false;
            }
         }

         var10000 = true;
      }

      return var10000;
   }

   public static com.larpclient.loader.h k$comlarpclientloaderh() {
      boolean var0 = wm.h;
      com.larpclient.loader.h var1;
      if (H) {
         var1 = g;
         if (!var0) {
            if (g == null) {
               return null;
            }

            var1 = g.get();
         }

         var1 = var1;
      } else {
         var1 = com.larpclient.loader.features.qa.v.T;
      }

      return var1;
   }

   public static void W(Supplier<com.larpclient.loader.h> var0) {
      if (!H) {
         throw new IllegalStateException(b(26517, 1353));
      }

      g = Objects.requireNonNull(var0);
   }

   private static String B(com.larpclient.loader.h var0, ParticleType<?> var1) {
      boolean var10000 = wm.h;
      Identifier var3 = BuiltInRegistries.PARTICLE_TYPE.getKey(var1);
      boolean var2 = var10000;
      String var4 = var3 == null ? null : var0.group(var3.toString());
      String var5 = var4;
      if (!var2) {
         var5 = var4 == null ? "" : var4;
      }

      return var5;
   }

   @Override
   public String getStatus() {
      boolean var1 = wm.h;
      boolean var10000 = this.isRuntimeActive();
      if (!var1) {
         if (!var10000) {
            return "";
         }

         String var4 = b(26512, -29307);
         if (var1) {
            return var4;
         }

         var10000 = S(var4);
      }

      if (!var10000) {
         long var2 = this.o.values().stream().filter(p::getValue).count();
         long var5 = var2;
         if (!var1) {
            if (var2 == 0L) {
               return b(26513, 29304);
            }

            var5 = var2;
         }

         return "Hiding " + var5 + (var2 == 1L ? b(26521, -20658) : b(26514, 26101));
      } else {
         return b(26523, 5697);
      }
   }

   @Override
   public void onEnable() {
      gw.C(b(26515, -6167), b(26518, 3812), this.o.entrySet().stream().filter(var0 -> var0.getValue().getValue()).map(Entry::getKey).toList());
   }

   @Override
   public void onDisable() {
      gw.C(b(26515, -6167), b(26524, -29458));
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }
}
