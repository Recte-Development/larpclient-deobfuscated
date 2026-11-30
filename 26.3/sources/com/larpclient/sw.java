package com.larpclient;

import com.mojang.blaze3d.pipeline.TextureTarget;
import com.mojang.renderpearl.api.GpuFormat;
import com.mojang.renderpearl.api.textures.GpuTexture;
import java.util.Objects;

public final class sw implements AutoCloseable {
   public TextureTarget n;
   public TextureTarget q;
   public TextureTarget l;
   private final sw.u a;
   private final GpuFormat s;
   private sw.i Y;
   private static  String[] b;
   private static  String[] c;

   public sw() {
      this(k_::p);
   }

   public sw(GpuFormat var1) {
      this(k_::p, var1);
   }

   sw(sw.u var1) {
      this(var1, GpuFormat.RGBA8_UNORM);
   }

   private sw(sw.u var1, GpuFormat var2) {
      this.a = Objects.requireNonNull(var1);
      this.s = Objects.requireNonNull(var2);
   }

   public void O(int var1, int var2, int var3, boolean var4) {
      this.q(var1, var2, var3, var4 ? sw.h.p : sw.h.l);
   }

   public void q(int var1, int var2, int var3, sw.h var4) {
      int var5 = gw.v;
      sw.i var6 = new sw.i(var1, var2, var3, var4);
      if (var5 == 0) {
         if (var6.equals(this.Y)) {
            return;
         }

         this.close();
      }

      try {
         sw.h var10000 = var4;
         if (var5 == 0) {
            if (var4.s) {
               this.n = this.a.t("Larp glow mask", var1, var2, var4 != sw.h.H, this.s);
            }

            var10000 = var4;
         }

         if (var5 == 0) {
            if (var10000.E) {
               this.q = this.a.t("Larp blur ping", var6.scaledWidth(), var6.scaledHeight(), false, this.s);
            }

            var10000 = var4;
         }

         if (var10000.C) {
            this.l = this.a.t("Larp blur pong", var6.scaledWidth(), var6.scaledHeight(), false, this.s);
         }

         this.Y = var6;
      } catch (RuntimeException var10) {
         try {
            this.close();
         } catch (RuntimeException var9) {
            var10.addSuppressed(var9);
         }

         throw var10;
      }

      gw.a("Render", "Framebuffers recreated {}x{}, scale=1/{}, mode={}", var1, var2, var3, var4);
   }

   public long K() {
      long var2 = 0L;
      int var10000 = gw.v;
      TextureTarget[] var4 = new TextureTarget[]{this.n, this.q, this.l};
      int var1 = var10000;

      for (TextureTarget var7 : var4) {
         if (var7 != null) {
            GpuTexture[] var8 = new GpuTexture[]{var7.getColorTexture(), var7.getDepthTexture()};
            GpuTexture[] var12 = var8;

            label35:
            while (true) {
               int var9 = var12.length;
               int var10 = 0;

               while (true) {
                  if (var10 >= var9) {
                     break label35;
                  }

                  var12 = var8;
                  if (var1 != 0) {
                     break;
                  }

                  GpuTexture var11 = var8[var10];
                  if (var1 == 0) {
                     if (var11 != null) {
                        var2 += (long)var11.getWidth(0) * var11.getHeight(0) * var11.getFormat().blockSize();
                     }

                     var10++;
                  }

                  if (var1 != 0) {
                     break label35;
                  }
               }
            }
         }

         if (var1 != 0) {
            break;
         }
      }

      return var2;
   }

   @Override
   public void close() {
      TextureTarget var2 = this.n;
      TextureTarget var3 = this.q;
      TextureTarget var4 = this.l;
      int var1 = gw.v;
      this.n = this.q = this.l = null;
      this.Y = null;
      RuntimeException var5 = null;
      TextureTarget[] var6 = new TextureTarget[]{var2, var3, var4};
      int var7 = var6.length;
      int var8 = 0;

      while (true) {
         if (var8 < var7) {
            TextureTarget var9 = var6[var8];
            if (var1 != 0) {
               break;
            }

            if (var1 == 0 && var9 != null) {
               try {
                  var9.destroyBuffers();
               } catch (RuntimeException var11) {
                  label62: {
                     RuntimeException var10000 = var5;
                     if (var1 == 0) {
                        if (var5 == null) {
                           var5 = var11;
                           if (var1 == 0) {
                              break label62;
                           }
                        }

                        var10000 = var5;
                     }

                     var10000.addSuppressed(var11);
                  }
               }
            }

            var8++;
            if (var1 == 0) {
               continue;
            }
         }

         if (var1 != 0) {
            throw var5;
         }

         if (var5 != null) {
            throw var5;
         }
         break;
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   public enum h {
      Q(false, true, false),
      h(true, false, false),
      H(true, false, false),
      l(false, true, true),
      p(true, true, true);

      final boolean s;
      final boolean E;
      final boolean C;

      h(boolean var3, boolean var4, boolean var5) {
         this.s = var3;
         this.E = var4;
         this.C = var5;
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      
   
      h() { this(false, false, false); }
}

   public record i(int width, int height, int divisor, sw.h mode) {
      private static  String a;

      public i(int width, int height, int divisor, sw.h mode) {
         int var10000 = gw.v;
         
         int var5 = var10000;
         var10000 = width;
         if (var5 == 0) {
            if (width < 1) {
               throw new IllegalArgumentException(a);
            }

            var10000 = height;
         }

         if (var5 == 0) {
            if (var10000 < 1) {
               throw new IllegalArgumentException(a);
            }

            var10000 = divisor;
         }

         if (var10000 >= 1 && mode != null) {
            this.width = width;
            this.height = height;
            this.divisor = divisor;
            this.mode = mode;
         } else {
            throw new IllegalArgumentException(a);
         }
      }

      public int scaledWidth() {
         return Math.max(1, this.width / this.divisor);
      }

      public int scaledHeight() {
         return Math.max(1, this.height / this.divisor);
      }

      public long colorBytes() {
         int var1 = gw.v;
         sw.i var10000 = this;
         if (var1 == 0) {
            if (!this.mode.s) {
               return 0L + ((this.mode.E ? 1L : 0L) + (this.mode.C ? 1L : 0L)) * this.scaledWidth() * this.scaledHeight() * 4L;
            }

            var10000 = this;
         }

         return (long)var10000.width * this.height * 4L + ((this.mode.E ? 1L : 0L) + (this.mode.C ? 1L : 0L)) * this.scaledWidth() * this.scaledHeight() * 4L;
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static { /* Obfuscated string initialization removed. */ }
   }

   @FunctionalInterface
   interface u {
      TextureTarget t(String var1, int var2, int var3, boolean var4, GpuFormat var5);
   }
}
