package com.larpclient;

import java.util.random.RandomGenerator;

public final class rh {
   private rh.h o = rh.h.f;
   private int b;
   private int d = 1;
   private static  String[] a;
   private static  String[] c;

   public rh.h M() {
      return this.o;
   }

   public int g() {
      return this.b;
   }

   public boolean H() {
      int var1 = q5.n;
      int var10000 = this.b;
      if (var1 == 0) {
         var10000 = this.b >= this.d ? 1 : 0;
      }

      return (var10000 != 0);
   }

   public boolean o() {
      int var1 = q5.n;
      int var10000 = this.b;
      if (var1 == 0) {
         var10000 = this.b >= this.d + 20 ? 1 : 0;
      }

      return (var10000 != 0);
   }

   public void n() {
      int var1 = q5.n;
      rh var10000 = this;
      if (var1 == 0) {
         if (this.b >= Integer.MAX_VALUE) {
            return;
         }

         var10000 = this;
      }

      var10000.b++;
   }

   public void M(rh.h var1, int var2) {
      this.o = var1;
      this.d = Math.max(0, var2);
      this.b = 0;
   }

   public void z() {
      this.M(rh.h.f, 1);
   }

   public static int E(int var0, int var1, boolean var2, RandomGenerator var3) {
      int var5 = Math.min(var0, var1);
      int var10000 = q5.n;
      int var6 = Math.max(var0, var1);
      int var4 = var10000;
      byte var10001 = (byte)((byte)(var2 ? 1 : 0) ? 1 : 0);
      if (var4 == 0) {
         var10001 = (byte)(var2 != false ? var3.nextInt(var5, var6 + 1) + var3.nextInt(-2, 3) : var5);
      }

      return Math.max(0, var10001);
   }

   public static int z(int var0, boolean var1, RandomGenerator var2) {
      int var3 = q5.n;
      byte var10002 = (byte)((byte)(var1 ? 1 : 0) ? 1 : 0);
      if (var3 == 0) {
         var10002 = (byte)(var1 != false ? var2.nextInt(-1, 2) : 0);
      }

      return Math.max(0, var0 + var10002);
   }

   public static boolean Q(int var0, int var1, long var2, long var4) {
      int var6 = q5.n;
      int var10000 = var0;
      if (var6 == 0) {
         if (var0 == var1) {
            return false;
         }

         long var7;
         var10000 = (var7 = var2 - var4) == 0L ? 0 : (var7 < 0L ? -1 : 1);
      }

      return (boolean)(var6 != 0 ? (var10000 != 0) : var10000 != 0);
   }

   public static boolean U(String var0, String var1) {
      int var2 = q5.n;
      String var10000 = var0;
      if (var2 == 0) {
         if (var0 == null) {
            return false;
         }

         var10000 = var1;
      }

      if (var2 == 0) {
         if (var10000 == null) {
            return false;
         }

         var10000 = var0.trim();
      }

      boolean var3 = var10000.equalsIgnoreCase(var1.trim());
      return var2 != 0 ? var3 : var3;
   }

   public static boolean m(String var0) {
      int var1 = q5.n;
      boolean var10000 = a(-24948, 9915).equals(var0);
      if (var1 == 0) {
         if (!var10000) {
            var10000 = "green_stained_glass_pane".equals(var0);
            if (var1 != 0) {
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

   public static boolean y(String var0) {
      int var4 = 0;
      int var1 = q5.n;
      String var10000 = var0;
      if (var1 == 0) {
         if (var0 == null) {
            return false;
         }

         var10000 = var0;
      }

      String var2 = var10000;
      byte var3 = -1;
      var4 = var2.hashCode();
      label77:
      if (var1 == 0) {
         switch (var4) {
            case 96586:
               var4 = (byte)(var2.equals("air") ? 1 : 0);
               if (var1 != 0) {
                  break label77;
               }

               if (var4 == 0) {
                  break;
               }

               var3 = 0;
               if (var1 == 0) {
                  break;
               }
            case -489231504:
               var4 = (byte)(var2.equals("lime_stained_glass_pane") ? 1 : 0);
               if (var1 != 0) {
                  break label77;
               }

               if (var4 == 0) {
                  break;
               }

               var3 = 1;
               if (var1 == 0) {
                  break;
               }
            case -1435307646:
               var4 = (byte)(var2.equals("green_stained_glass_pane") ? 1 : 0);
               if (var1 != 0) {
                  break label77;
               }

               if (var4 == 0) {
                  break;
               }

               var3 = 2;
               if (var1 == 0) {
                  break;
               }
            case 70537524:
               var4 = (byte)(var2.equals("red_stained_glass_pane") ? 1 : 0);
               if (var1 != 0) {
                  break label77;
               }

               if (var4 == 0) {
                  break;
               }

               var3 = 3;
               if (var1 == 0) {
                  break;
               }
            case 387135238:
               var4 = (byte)(var2.equals("black_stained_glass_pane") ? 1 : 0);
               if (var1 != 0) {
                  break label77;
               }

               if (var4 == 0) {
                  break;
               }

               var3 = 4;
               if (var1 == 0) {
                  break;
               }
            case -1408517598:
               var4 = (byte)(var2.equals("gray_stained_glass_pane") ? 1 : 0);
               if (var1 != 0) {
                  break label77;
               }

               if (var4 != 0) {
                  var3 = 5;
               }
         }

         var4 = var3;
      }

      switch (var4) {
         case 0:
         case 1:
         case 2:
         case 3:
         case 4:
         case 5:
            if (var1 != 0) {
               return true;
            }

            return false;
         default:
            return true;
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   public enum h {
      f(),
      n(),
      m(),
      B(),
      H(),
      G(),
      l(),
      x(),
      z(),
      R();

      // $VF: Irreducible bytecode was duplicated to produce valid code
      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      
   }

   public static final class r {
      private long Y;
      private int I;
      private static  String a;

      public void q(int var1, long var2) {
         int var4 = q5.n;
         int var10000 = var1;
         if (var4 == 0) {
            if (var1 < 1) {
               throw new IllegalArgumentException(a);
            }

            var10000 = var1;
         }

         if (var10000 <= 5) {
            this.I = var1;
            this.Y = var2;
         } else {
            throw new IllegalArgumentException(a);
         }
      }

      public int s(long var1) {
         int var3 = q5.n;
         int var10000 = this.I;
         if (var3 == 0) {
            label20:
            if (this.I != 0) {
               long var6;
               var10000 = (var6 = var1 - this.Y - 1000000000L) == 0L ? 0 : (var6 < 0L ? -1 : 1);
               if (var3 == 0) {
                  if (var10000 < 0) {
                     break label20;
                  }

                  var10000 = this.I;
               }

               int var4 = var10000;
               this.R();
               return var4;
            }

            var10000 = 0;
         }

         return var10000;
      }

      public void R() {
         this.I = 0;
         this.Y = 0L;
      }

      public boolean P() {
         int var1 = q5.n;
         int var10000 = this.I;
         if (var1 == 0) {
            var10000 = this.I != 0 ? 1 : 0;
         }

         return (var10000 != 0);
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static { /* Obfuscated string initialization removed. */ }
   }
}
