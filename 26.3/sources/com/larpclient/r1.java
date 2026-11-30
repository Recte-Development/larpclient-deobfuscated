package com.larpclient;

import com.mojang.blaze3d.platform.NativeImage;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import javax.imageio.ImageIO;
import javax.imageio.ImageReader;
import javax.imageio.stream.ImageInputStream;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.texture.MipmapStrategy;
import net.minecraft.client.renderer.texture.ReloadableTexture;
import net.minecraft.client.renderer.texture.TextureContents;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.resources.metadata.texture.TextureMetadataSection;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.resources.ResourceManager;

public final class r1 {
   private static final int q = 128;
   private static final int x = 262144;
   private static final int d = 256;
   private static final int R = 512;
   private static  long t;
   private static  AtomicInteger Z;
   private final Identifier i;
   private volatile String O;
   private volatile BufferedImage G;
   private volatile boolean s;
   private volatile long j;
   private r1.k U;
   private TextureManager W;
   private int b;
   private static  String[] a;
   private static  String[] c;

   public r1() {
      this.i = Identifier.fromNamespaceAndPath("larp-client", "discord/avatar-" + Z.getAndIncrement());
      this.O = "";
   }

   public boolean z(GuiGraphicsExtractor var1, int var2, int var3, int var4) {
      int var5 = p4.J;
      gz var6 = y.current().account();
      if (var5 == 0) {
         if (var6 != null) {
            if (var5 != 0) {
               return (boolean)(var4 != 0);
            }

            if (var4 > 0) {
               String var7;
               label46: {
                  var7 = var6.id() + "/" + var6.avatar();
                  if (var5 == 0) {
                     if (var7.equals(this.O)) {
                        break label46;
                     }

                     this.e();
                  }

                  this.O = var7;
               }

               BufferedImage var8 = this.G;
               if (var8 != null) {
                  int var9 = (int)Math.clamp(Math.ceil(Minecraft.getInstance().getWindow().getGuiScale()), 1.0, 6.0);
                  int var10 = Math.min(256, var4 * var9);
                  if (var5 == 0) {
                     if (!this.i(var8, var10)) {
                        return false;
                     }

                     var1.blit(RenderPipelines.GUI_TEXTURED, this.i, var2, var3, 0.0F, 0.0F, var4, var4, this.b, this.b, this.b, this.b, g5.q(-1));
                  }

                  return true;
               }

               int var11 = (this.s ? 1 : 0);
               if (var5 == 0) {
                  if (!this.s) {
                     long var12;
                     var11 = (var12 = System.nanoTime() - this.j) == 0L ? 0 : (var12 < 0L ? -1 : 1);
                     if (var5 != 0) {
                        return (boolean)(var11 != 0);
                     }

                     if (var11 >= 0) {
                        this.D(var6, var7);
                     }
                  }

                  var11 = 0;
               }

               return (boolean)(var11 != 0);
            }
         }

         this.e();
      }

      return false;
   }

   public void e() {
      int var1;
      r1 var10000;
      var1 = p4.J;
      var10000 = this;
      label25:
      if (var1 == 0) {
         if (this.U == null) {
            var10000 = this;
            if (var1 != 0) {
               break label25;
            }

            if (this.O.isEmpty()) {
               return;
            }
         }

         var10000 = this;
      }

      if (var1 == 0) {
         if (var10000.U != null) {
            Minecraft.getInstance().getTextureManager().release(this.i);
            this.U = null;
         }

         this.O = "";
         this.G = null;
         this.b = 0;
         var10000 = this;
      }

      var10000.j = 0L;
   }

   private boolean i(BufferedImage var1, int var2) {
      int var3;
      TextureManager var4;
      label39: {
         var3 = p4.J;
         var4 = Minecraft.getInstance().getTextureManager();
         if (var3 == 0) {
            if (var4 == this.W) {
               break label39;
            }

            this.U = null;
            this.b = 0;
         }

         this.W = var4;
      }

      r1.k var10000 = this.U;
      if (var3 == 0) {
         if (this.U != null) {
            if (var3 != 0) {
               return (boolean)(this.b != 0);
            }

            if (this.b == var2) {
               return true;
            }
         }

         var10000 = new r1.k(this.i, var1, var2);
      }

      r1.k var5 = var10000;

      try {
         var4.registerAndLoad(this.i, var5);
      } catch (RuntimeException var7) {
         var5.close();
         this.G = null;
         this.U = null;
         this.b = 0;
         this.j = System.nanoTime() + t;
         gw.f(a(-14176, 3709), "Avatar upload failed; the account card keeps the game head", var7);
         return false;
      }

      this.U = var5;
      this.b = var2;
      gw.a(a(-14176, 3709), "Prepared the linked avatar at {} pixels", var2);
      return true;
   }

   private void D(gz var1, String var2) {
      this.s = true;
      String var3 = var1.avatarUrl(128);
      Thread.ofPlatform().daemon().name("Larp-Discord-Avatar").start(() -> {
         int var3x = p4.J;
         boolean var9 = false /* VF: Semaphore variable */;

         label57: {
            try {
               var9 = true;
               byte[] var4 = kr.P(var3, 262144, "image/png");
               q(var4);
               BufferedImage var5 = J(var4);
               if (var3x != 0) {
                  var9 = false;
                  return;
               }

               if (var2.equals(this.O)) {
                  this.G = var5;
                  var9 = false;
               } else {
                  var9 = false;
               }
               break label57;
            } catch (Exception var10) {
               this.j = System.nanoTime() + t;
               gw.f(a(-14174, 18751), "Avatar download failed; the account card keeps the game head", var10);
               var9 = false;
            } finally {
               if (var9) {
                  this.s = false;
               }
            }

            this.s = false;
            return;
         }

         this.s = false;
      });
   }

   private static BufferedImage J(byte[] var0) throws IOException {
      java.awt.image.BufferedImage var17 = null;
      int var10000 = p4.J;
      ImageInputStream var2 = ImageIO.createImageInputStream(new ByteArrayInputStream(var0));
      int var1 = var10000;

      BufferedImage var6;
      try {
         Iterator var3 = ImageIO.getImageReaders(var2);
         ImageReader var14 = var3;
         if (var1 == 0) {
            if (!var3.hasNext()) {
               throw new IOException("Avatar response is not a PNG");
            }

            var14 = (ImageReader)var3.next();
         }

         ImageReader var4 = var14;

         try {
            var14 = var4;
            if (var1 == 0) {
               var4.setInput(var2, true, true);
               if (!var4.getFormatName().equalsIgnoreCase("png")) {
                  throw new IOException("Avatar response is not a PNG");
               }

               var14 = var4;
            }

            label139: {
               BufferedImage var5 = var14.read(0);
               int var16 = var5.getWidth();
               if (var1 == 0) {
                  if (var16 > 512) {
                     throw new IOException("Avatar is too large");
                  }

                  var17 = var5;
                  if (var1 != 0) {
                     break label139;
                  }

                  var16 = var5.getHeight();
               }

               if (var16 > 512) {
                  throw new IOException("Avatar is too large");
               }

               var17 = var5;
            }

            var6 = var17;
         } finally {
            var4.dispose();
         }
      } catch (Throwable var13) {
         if (var1 == 0 && var2 != null) {
            try {
               var2.close();
            } catch (Throwable var11) {
               var13.addSuppressed(var11);
            }
         }

         throw var13;
      }

      ImageInputStream var18 = var2;
      if (var1 == 0) {
         if (var2 == null) {
            return var6;
         }

         var18 = var2;
      }

      var18.close();
      return var6;
   }

   private static void q(byte[] var0) throws IOException {
      int var1 = p4.J;
      byte[] var10000 = var0;
      if (var1 == 0) {
         if (var0.length < 24) {
            throw new IOException("Avatar response is not a PNG");
         }

         var10000 = var0;
      }

      ByteBuffer var2 = ByteBuffer.wrap(var10000);
      ByteBuffer var5 = var2;
      if (var1 == 0) {
         if (var2.getLong() != -8552249625308161526L) {
            throw new IOException("Avatar response is not a PNG");
         }

         var5 = var2;
      }

      if (var1 == 0) {
         if (var5.getInt() != 13) {
            throw new IOException("Avatar response is not a PNG");
         }

         var5 = var2;
      }

      if (var1 == 0) {
         if (var5.getInt() != 1229472850) {
            throw new IOException("Avatar response is not a PNG");
         }

         var5 = var2;
      }

      int var3 = var5.getInt();
      int var4 = var2.getInt();
      int var6 = var3;
      if (var1 == 0) {
         if (var3 < 1) {
            throw new IOException("Avatar is " + var3 + "x" + var4 + "; at most 512 per side");
         }

         var6 = var4;
      }

      if (var1 == 0) {
         if (var6 < 1) {
            throw new IOException("Avatar is " + var3 + "x" + var4 + "; at most 512 per side");
         }

         var6 = var3;
      }

      if (var1 == 0) {
         if (var6 > 512) {
            throw new IOException("Avatar is " + var3 + "x" + var4 + "; at most 512 per side");
         }

         var6 = var4;
      }

      if (var6 > 512) {
         throw new IOException("Avatar is " + var3 + "x" + var4 + "; at most 512 per side");
      }
   }

   private static int[] t(BufferedImage var0, int var1) {
      int var10000 = p4.J;
      int var3 = var0.getWidth();
      int var4 = var0.getHeight();
      int var2 = var10000;
      int[] var5 = var0.getRGB(0, 0, var3, var4, null, 0, var3);
      int[] var6 = new int[var1 * var1];
      int var7 = 0;

      while (var7 < var1) {
         int var8 = var7 * var4 / var1;
         int var9 = Math.max(var8 + 1, (var7 + 1) * var4 / var1);
         int var10 = 0;

         label68:
         while (true) {
            var10000 = var10;

            label65:
            while (true) {
               if (var10000 < var1) {
                  int var11 = var10 * var3 / var1;
                  int var12 = Math.max(var11 + 1, (var10 + 1) * var3 / var1);
                  if (var2 != 0) {
                     break;
                  }

                  long var13 = 0L;
                  long var15 = 0L;
                  long var17 = 0L;
                  long var19 = 0L;
                  int var21 = 0;
                  int var22 = var8;

                  while (var22 < var9) {
                     var10000 = var11;
                     if (var2 != 0) {
                        continue label65;
                     }

                     int var23 = var11;

                     label57: {
                        while (var23 < var12) {
                           int var24 = var5[var22 * var3 + var23];
                           int var25 = var24 >>> 24;
                           var13 += var25;
                           var15 += (var24 >> 16 & 0xFF) * var25;
                           var17 += (var24 >> 8 & 0xFF) * var25;
                           if (var2 != 0) {
                              break label57;
                           }

                           var19 += (var24 & 0xFF) * var25;
                           var21++;
                           var23++;
                           if (var2 != 0) {
                              break;
                           }
                        }

                        var22++;
                     }

                     if (var2 != 0) {
                        break;
                     }
                  }

                  int var27;
                  int var10001;
                  label43: {
                     var10001 = var7 * var1 + var10;
                     long var10002 = var13;
                     long var10003 = 0L;
                     if (var2 == 0) {
                        if (var13 == 0L) {
                           var27 = 0;
                           break label43;
                        }

                        var10002 = var13;
                        var10003 = var21;
                     }

                     var27 = (int)(var10002 / var10003) << 24 | (int)(var15 / var13) << 16 | (int)(var17 / var13) << 8 | (int)(var19 / var13);
                  }

                  var6[var10001] = var27;
                  var10++;
                  if (var2 == 0) {
                     continue label68;
                  }
               }

               var7++;
               break;
            }

            if (var2 != 0) {
               return var6;
            }
            break;
         }
      }

      return var6;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   private static final class k extends ReloadableTexture {
      private final BufferedImage X;
      private final int t;

      k(Identifier var1, BufferedImage var2, int var3) {
         super(var1);
         this.X = var2;
         this.t = var3;
      }

      public TextureContents loadContents(ResourceManager var1) {
         int var10000 = p4.J;
         int[] var3 = r1.t(this.X, this.t);
         int var2 = var10000;
         NativeImage var4 = new NativeImage(this.t, this.t, false);

         try {
            double var5 = this.t / 2.0;
            int var7 = 0;

            while (var7 < this.t) {
               int var8 = 0;

               while (true) {
                  if (var8 < this.t) {
                     double var9 = var5 - Math.hypot(var8 + 0.5 - var5, var7 + 0.5 - var5);
                     int var11 = var3[var7 * this.t + var8];
                     int var12 = (int)Math.round((var11 >>> 24) * Math.clamp(var9 + 0.5, 0.0, 1.0));
                     var4.setPixel(var8, var7, var12 << 24 | var11 & 16777215);
                     if (var2 != 0) {
                        break;
                     }

                     var8++;
                     if (var2 == 0) {
                        continue;
                     }
                  }

                  var7++;
                  break;
               }

               if (var2 != 0) {
                  break;
               }
            }

            return new TextureContents(var4, new TextureMetadataSection(true, true, MipmapStrategy.MEAN, 0.0F));
         } catch (RuntimeException var13) {
            var4.close();
            throw var13;
         }
      }
   }
}
