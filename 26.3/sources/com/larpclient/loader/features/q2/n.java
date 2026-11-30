package com.larpclient.loader.features.q2;

import com.larpclient.loader.features.q2.n.p;

public final class n {
   private n.r R = ((n.r)null).v;
   private boolean B;
   private boolean b;
   private long r;
   private long p;
   private int t;
   private static  String[] a;
   private static  String[] c;

   public n.r x() {
      return this.R;
   }

   public boolean B() {
      return this.R != ((n.r)null).v;
   }

   public void L(long var1) {
      this.V();
      this.b = true;
      this.p = var1 + 250000000L;
   }

   public boolean a(long var1) {
      int var3;
      int var4;
      label27: {
         var3 = f.p;
         n var10000 = this;
         if (var3 == 0) {
            if (this.b) {
               long var5;
               var4 = (var5 = var1 - this.p - 0L) == 0L ? 0 : (var5 < 0L ? -1 : 1);
               if (var3 != 0) {
                  break label27;
               }

               if (var4 >= 0) {
                  this.b = false;
               }
            }

            var10000 = this;
         }

         var4 = (var10000.b ? 1 : 0);
      }

      if (var3 == 0) {
         var4 = var4 == 0 ? 1 : 0;
      }

      return (var4 != 0);
   }

   public void R(long var1, long var3, boolean var5) {
      int var6 = f.p;
      n var10000 = this;
      if (var6 == 0) {
         if (this.B()) {
            throw new IllegalStateException(a(12675, 27690));
         }

         this.B = var5;
         this.r = var1 + var3;
         this.t = 0;
         var10000 = this;
      }

      var10000.R = ((n.r)null).c;
   }

   public p v(long var1, boolean var3, boolean var4, boolean var5, boolean var6, boolean var7) {
      n var9 = null;
      int var8 = f.p;
      int var10000 = (this.B() ? 1 : 0);
      if (var8 == 0) {
         if (var10000 == 0) {
            return ((com.larpclient.loader.features.q2.n.p)null).z;
         }

         long var13;
         var10000 = (var13 = var1 - this.r - 0L) == 0L ? 0 : (var13 < 0L ? -1 : 1);
      }

      label87: {
         if (var8 == 0) {
            if (var10000 >= 0) {
               return ((com.larpclient.loader.features.q2.n.p)null).l;
            }

            var9 = this;
            if (var8 != 0) {
               break label87;
            }

            var10000 = ++this.t;
         }

         if (var10000 >= 60) {
            return ((com.larpclient.loader.features.q2.n.p)null).l;
         }

         var9 = this;
      }

      if (var9.R == ((n.r)null).c) {
         if (!var3) {
            return ((com.larpclient.loader.features.q2.n.p)null).z;
         }

         this.R = ((n.r)null).W;
      }

      boolean var10 = var3;
      if (var8 == 0) {
         if (!var3) {
            return ((com.larpclient.loader.features.q2.n.p)null).l;
         }

         var10 = var5;
      }

      if (var10) {
         return ((com.larpclient.loader.features.q2.n.p)null).l;
      }

      if (this.R == ((n.r)null).F) {
         return ((com.larpclient.loader.features.q2.n.p)null).z;
      }

      var10 = var4;
      if (var8 == 0) {
         if (var4) {
            n var12 = this;
            if (var8 == 0) {
               if (!this.B) {
                  return ((com.larpclient.loader.features.q2.n.p)null).l;
               }

               var12 = this;
            }

            var12.R = ((n.r)null).E;
            return ((com.larpclient.loader.features.q2.n.p)null).j;
         }

         var10 = var6;
      }

      if (var8 == 0) {
         if (var10) {
            return ((com.larpclient.loader.features.q2.n.p)null).l;
         }

         var10 = var7;
      }

      return !var10 ? ((com.larpclient.loader.features.q2.n.p)null).z : ((com.larpclient.loader.features.q2.n.p)null).l;
   }

   public void H() {
      int var1 = f.p;
      n var10000 = this;
      if (var1 == 0) {
         if (this.R != ((n.r)null).E) {
            throw new IllegalStateException(a(12674, 21057));
         }

         var10000 = this;
      }

      var10000.R = ((n.r)null).F;
   }

   public void V() {
      this.R = ((n.r)null).v;
      this.b = false;
      this.t = 0;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   public enum r {
      v(),
      c(),
      W(),
      E(),
      F();

      // $VF: Irreducible bytecode was duplicated to produce valid code
      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      
   }

   public static final class s {
      private long H;
      private boolean t;

      public boolean r(long var1) {
         int var3 = f.p;
         int var10000 = (this.t ? 1 : 0);
         if (var3 == 0) {
            if (this.t) {
               long var4;
               var10000 = (var4 = var1 - this.H - 0L) == 0L ? 0 : (var4 < 0L ? -1 : 1);
               if (var3 != 0) {
                  return (var10000 != 0);
               }

               if (var10000 < 0) {
                  return false;
               }
            }

            var10000 = 1;
         }

         return (var10000 != 0);
      }

      public void i(long var1, long var3) {
         this.H = var1 + var3;
         this.t = true;
      }

      public void f(long var1, long var3) {
         this.H = var1 + var3;
         this.t = true;
      }

      public void f() {
         this.t = false;
      }
   }

   public enum p { j, l, z }


}
