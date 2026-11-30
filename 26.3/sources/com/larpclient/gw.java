package com.larpclient;

import java.util.HashSet;
import java.util.Set;
import java.util.regex.Pattern;
public final class gw {
   private static  Logger m;
   private static  Set<String> K;
   private static  boolean p;
   private static  Pattern V;
   public static int v;
   private static  String[] a;
   private static  String[] b;

   private static boolean Q() {
      if (Boolean.getBoolean(a(30660, -1302))) {
         return false;
      }

      try {
         return a(30657, 18097).equals(rd.K);
      } catch (Throwable var1) {
         return false;
      }
   }

   public static boolean u() {
      return p;
   }

   public static void C(String var0, String var1, Object... var2) {
      hg.L(var0, a(30665, -21585), null);
      if (p) {
         m.debug("[Larp/" + var0 + "] " + var1, var2);
      } else {
         m.info("[Larp/" + var0 + "] " + var1, var2);
      }
   }

   public static void a(String var0, String var1, Object... var2) {
      label16: {
         int var3 = v;
         String var10000 = a(30662, -12752);
         if (var3 == 0) {
            if (!Boolean.getBoolean(var10000)) {
               break label16;
            }

            var10000 = var0;
         }

         C(var10000, var1, var2);
         if (var3 == 0) {
            return;
         }
      }

      m.debug("[Larp/" + var0 + "] " + var1, var2);
   }

   public static void b(String var0, String var1, Object... var2) {
      hg.L(var0, a(30661, 3747), null);
      if (p) {
         m.warn("[Larp/" + var0 + "] " + g(var1, var2, null));
      } else {
         m.warn("[Larp/" + var0 + "] " + var1, var2);
      }
   }

   public static void F(String var0, String var1, Throwable var2) {
      label16: {
         int var3 = v;
         hg.L(var0, a(30656, -14100), var2);
         if (var3 == 0) {
            if (!p) {
               break label16;
            }

            m.error("[Larp/" + var0 + "] " + g(var1, new Object[0], var2));
         }

         if (var3 == 0) {
            return;
         }
      }

      m.error("[Larp/" + var0 + "] " + var1, var2);
   }

   public static void f(String var0, String var1, Throwable var2) {
      if (K.add(var0 + var1)) {
         F(var0, var1, var2);
      }
   }

   public static String g(String var0, Object[] var1, Throwable var2) {
      FormattingTuple var3 = MessageFormatter.arrayFormat(var0, var1);
      Throwable var4 = var2 != null ? var2 : var3.getThrowable();
      String var5 = var3.getMessage();
      if (var4 != null) {
         var5 = var5 + " (" + var4.getClass().getSimpleName() + ")";
      }

      return hg.q(V.matcher(var5).replaceAll(a(30659, -1539)));
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   // Optional native API unavailable in the keyless compile classpath.
   public static class FormattingTuple { public String getMessage() {return "";} public Throwable getThrowable(){return null;} }

   // Optional native API unavailable in the keyless compile classpath.
   public static class Logger { public void info(Object... args) {}public void warn(Object... args) {}public void error(Object... args) {}public void trace(Object... args) {}public void debug(Object... args) {} }

   // Optional native API unavailable in the keyless compile classpath.
   public static class LoggerFactory { public static Logger getLogger(Object... args) { return new Logger(); } }

   // Optional native API unavailable in the keyless compile classpath.
   public static class MessageFormatter { public static FormattingTuple arrayFormat(Object... args){return new FormattingTuple();} }
}
