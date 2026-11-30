package com.larpclient;

import java.util.EnumSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

public final class mt {
   public static  String[] D;
   private final Map<Object, mt.x> y = new IdentityHashMap<>();
   private volatile Set<mt.x> H = EnumSet.of(mt.x.R);
   private static  String[] a;
   private static  String[] b;

   public synchronized void s(Object var1, mt.x var2) {
      this.y.put(var1, var2);
      this.I();
   }

   public synchronized void v(Object var1) {
      this.y.remove(var1);
      this.I();
   }

   private void I() {
      EnumSet var2 = EnumSet.noneOf(mt.x.class);
      int var10000 = m0.u;
      var2.addAll(this.y.values());
      int var1 = var10000;
      EnumSet var10001 = var2;
      if (var1 == 0) {
         var10001 = var2.isEmpty() ? EnumSet.of(mt.x.R) : var2;
      }

      this.H = var10001;
   }

   public boolean z(String... var1) {
      int var10000 = m0.u;
      Iterator var3 = this.H.iterator();
      int var2 = var10000;

      label55:
      while (true) {
         if (var3.hasNext()) {
            mt.x var4 = (mt.x)var3.next();
            String[] var5 = var1;
            var10000 = var5.length;
            if (var2 != 0) {
               break;
            }

            int var6 = var10000;
            int var7 = 0;

            while (var7 < var6) {
               String var8 = var5[var7];
               if (var2 == 0) {
                  if (var2 != 0) {
                     continue label55;
                  }

                  label43:
                  if (var8 != null) {
                     boolean var10 = var8.isBlank();
                     if (var2 == 0) {
                        if (var10) {
                           break label43;
                        }

                        var10 = var4.q(var8);
                     }

                     if (var2 != 0) {
                        return var10;
                     }

                     if (var10) {
                        return true;
                     }
                  }

                  var7++;
               }

               if (var2 != 0) {
                  break;
               }
            }

            if (var2 == 0) {
               continue;
            }
         }

         var10000 = 0;
         break;
      }

      return com.larpclient.DecompiledValues.bool(var10000);
   }

   boolean T() {
      boolean var5 = false;
      Set var2 = this.H;
      int var1 = m0.u;
      Set var10000 = var2;
      if (var1 == 0) {
         if (var2.contains(mt.x.s)) {
            return true;
         }

         var10000 = var2;
      }

      Iterator var3 = var10000.iterator();

      while (true) {
         if (var3.hasNext()) {
            mt.x var4 = (mt.x)var3.next();
            var5 = var4.P();
            if (var1 != 0) {
               break;
            }

            if (var1 != 0) {
               return var5;
            }

            if (!var5) {
               return false;
            }

            if (var1 == 0) {
               continue;
            }
         }

         var5 = true;
         break;
      }

      return var5;
   }

   boolean H() {
      return this.H.equals(EnumSet.of(mt.x.R));
   }

   public String Z() {
      Set var2 = this.H;
      int var1 = m0.u;
      if (var2.contains(mt.x.s)) {
         return "a media player";
      }

      StringBuilder var3 = new StringBuilder();
      Iterator var4 = var2.iterator();

      StringBuilder var10000;
      while (true) {
         if (var4.hasNext()) {
            mt.x var5 = (mt.x)var4.next();
            if (var1 == 0) {
               var10000 = var3;
               if (var1 != 0) {
                  break;
               }

               if (!var3.isEmpty()) {
                  var3.append(" or ");
               }

               var3.append(var5.P);
            }

            if (var1 == 0) {
               continue;
            }
         }

         var10000 = var3;
         break;
      }

      return var10000.toString();
   }

   public static mt W() {
      return new mt();
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   public enum x {
      R("Spotify"),
      U("YouTube Music"),
      J("Riff"),
      r("Sonora"),
      s("Any Player");

      public final String P;
      private static  String[] a;
      private static  String[] b;

      x(String var3) {
         this.P = var3;
      }

      public static mt.x U(String var0) {
      com.larpclient.mt.x var6 = null;
         int var10000 = m0.u;
         mt.x[] var2 = values();
         int var3 = var2.length;
         int var4 = 0;
         int var1 = var10000;

         while (true) {
            if (var4 < var3) {
               var6 = var2[var4];
               if (var1 != 0) {
                  break;
               }

               mt.x var5 = var6;
               if (var1 == 0) {
                  if (var5.P.equals(var0)) {
                     return var5;
                  }

                  var4++;
               }

               if (var1 == 0) {
                  continue;
               }
            }

            var6 = R;
            break;
         }

         return var6;
      }

      boolean q(String var1) {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         // java.lang.IllegalStateException: Assertion failed: Var types not processed! Is the graph broken?
         //   at org.jetbrains.java.decompiler.modules.decompiler.ValidationHelper.assertTrue(ValidationHelper.java:510)
         //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarDefinitionHelper.mergeVars(VarDefinitionHelper.java:792)
         //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarDefinitionHelper.mergeVars(VarDefinitionHelper.java:723)
         //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarDefinitionHelper.mergeVars(VarDefinitionHelper.java:723)
         //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarDefinitionHelper.mergeVars(VarDefinitionHelper.java:723)
         //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarDefinitionHelper.mergeVars(VarDefinitionHelper.java:723)
         //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarDefinitionHelper.mergeVars(VarDefinitionHelper.java:723)
         //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarDefinitionHelper.mergeVars(VarDefinitionHelper.java:723)
         //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarDefinitionHelper.mergeVars(VarDefinitionHelper.java:652)
         //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarDefinitionHelper.setVarDefinitions(VarDefinitionHelper.java:246)
         //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarProcessor.setVarDefinitions(VarProcessor.java:53)
         //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:458)
         //
         // Bytecode:
         // 00: getstatic com/larpclient/m0.u I
         // 03: aload 1
         // 04: getstatic java/util/Locale.ROOT Ljava/util/Locale;
         // 07: invokevirtual java/lang/String.toLowerCase (Ljava/util/Locale;)Ljava/lang/String;
         // 0a: astore 3
         // 0b: istore 2
         // 0c: aload 0
         // 0d: invokevirtual com/larpclient/mt$x.ordinal ()I
         // 10: tableswitch 36 0 4 46 62 170 186 202
         // 34: new java/lang/MatchException
         // 37: dup
         // 38: aconst_null
         // 39: aconst_null
         // 3a: invokespecial java/lang/MatchException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
         // 3d: athrow
         // 3e: aload 3
         // 3f: sipush -21230
         // 42: sipush -30142
         // 45: invokestatic com/larpclient/mt$x.a (II)Ljava/lang/String;
         // 48: invokevirtual java/lang/String.contains (Ljava/lang/CharSequence;)Z
         // 4b: goto db
         // 4e: aload 3
         // 4f: sipush -21229
         // 52: sipush 2793
         // 55: invokestatic com/larpclient/mt$x.a (II)Ljava/lang/String;
         // 58: invokevirtual java/lang/String.contains (Ljava/lang/CharSequence;)Z
         // 5b: iload 2
         // 5c: ifne b3
         // 5f: ifne b2
         // 62: aload 3
         // 63: sipush -21227
         // 66: sipush 14770
         // 69: invokestatic com/larpclient/mt$x.a (II)Ljava/lang/String;
         // 6c: invokevirtual java/lang/String.contains (Ljava/lang/CharSequence;)Z
         // 6f: iload 2
         // 70: ifne b3
         // 73: ifne b2
         // 76: aload 3
         // 77: sipush -21220
         // 7a: sipush -17949
         // 7d: invokestatic com/larpclient/mt$x.a (II)Ljava/lang/String;
         // 80: invokevirtual java/lang/String.contains (Ljava/lang/CharSequence;)Z
         // 83: iload 2
         // 84: ifne b3
         // 87: ifne b2
         // 8a: aload 3
         // 8b: sipush -21217
         // 8e: sipush -8163
         // 91: invokestatic com/larpclient/mt$x.a (II)Ljava/lang/String;
         // 94: invokevirtual java/lang/String.contains (Ljava/lang/CharSequence;)Z
         // 97: iload 2
         // 98: ifne b3
         // 9b: ifne b2
         // 9e: aload 3
         // 9f: sipush -21233
         // a2: sipush 20627
         // a5: invokestatic com/larpclient/mt$x.a (II)Ljava/lang/String;
         // a8: invokevirtual java/lang/String.contains (Ljava/lang/CharSequence;)Z
         // ab: iload 2
         // ac: ifne b7
         // af: ifeq b6
         // b2: bipush 1
         // b3: goto db
         // b6: bipush 0
         // b7: goto db
         // ba: aload 3
         // bb: sipush -21225
         // be: sipush 9013
         // c1: invokestatic com/larpclient/mt$x.a (II)Ljava/lang/String;
         // c4: invokevirtual java/lang/String.contains (Ljava/lang/CharSequence;)Z
         // c7: goto db
         // ca: aload 3
         // cb: sipush -21219
         // ce: sipush 25554
         // d1: invokestatic com/larpclient/mt$x.a (II)Ljava/lang/String;
         // d4: invokevirtual java/lang/String.contains (Ljava/lang/CharSequence;)Z
         // d7: goto db
         // da: bipush 1
         // db: ireturn
      }

      boolean P() {
         int var1 = m0.u;
         mt.x var10000 = this;
         if (var1 == 0) {
            if (this == R) {
               return true;
            }

            var10000 = this;
         }

         if (var1 == 0) {
            if (var10000 == r) {
               return true;
            }

            var10000 = this;
         }

         return var10000 == s;
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      

      private static String a(int var0, int var1) { return ""; }
   
      x() { this(""); }
}
}
