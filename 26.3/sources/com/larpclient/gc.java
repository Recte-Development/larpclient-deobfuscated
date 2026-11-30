package com.larpclient;

import com.mojang.blaze3d.platform.NativeImage;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.renderpearl.api.GpuFormat;
import com.mojang.renderpearl.api.commands.CommandEncoder;
import com.mojang.renderpearl.api.device.GpuDevice;
import com.mojang.renderpearl.api.textures.AddressMode;
import com.mojang.renderpearl.api.textures.FilterMode;
import java.io.IOException;
import net.minecraft.client.renderer.texture.ReloadableTexture;
import net.minecraft.client.renderer.texture.TextureContents;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.resources.ResourceManager;

public class gc extends ReloadableTexture {
   private final boolean N;

   public gc(Identifier var1) {
      this(var1, true);
   }

   protected gc(Identifier var1, boolean var2) {
      super(var1);
      this.N = var2;
   }

   public TextureContents loadContents(ResourceManager var1) throws IOException {
      return TextureContents.load(var1, this.resourceId());
   }

   public void apply(TextureContents var1) {
      int var10000 = gw.v;
      super.apply(var1);
      int var2 = var10000;
      boolean var5 = this.N;
      if (var2 == 0) {
         if (!this.N) {
            return;
         }

         var5 = var1.clamp();
      }

      AddressMode var3 = var5 ? AddressMode.CLAMP_TO_EDGE : AddressMode.REPEAT;
      FilterMode var4 = var1.blur() ? FilterMode.LINEAR : FilterMode.NEAREST;
      this.sampler = RenderSystem.getSamplerCache().getSampler(var3, var3, var4, var4, true);
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   protected void doLoad(NativeImage var1) {
      NativeImage var19 = null;
      int var2 = gw.v;
      gc var10000 = this;
      if (var2 == 0) {
         if (this.N) {
            GpuDevice var3 = RenderSystem.getDevice();
            this.close();
            int var4 = F(var1.getWidth(), var1.getHeight());
            Identifier var5 = this.resourceId();
            this.texture = var3.createTexture(() -> var5 + " (mipmapped)", 5, GpuFormat.RGBA8_UNORM, var1.getWidth(), var1.getHeight(), 1, var4);
            this.textureView = var3.createTextureView(this.texture);
            CommandEncoder var6 = var3.createCommandEncoder();
            var6.writeToTexture(this.texture, var1, 0, 0, 0, 0);
            NativeImage var7 = var1;
            boolean var12 = false /* VF: Semaphore variable */;

            label96: {
               try {
                  var12 = true;
                  int var8 = 1;

                  while (true) {
                     if (var8 < var4) {
                        var19 = var7;
                        if (var2 == 0) {
                           NativeImage var9 = M(var7);
                           if (var2 == 0) {
                              if (var7 != var1) {
                                 var7.close();
                              }

                              var7 = var9;
                              var6.writeToTexture(this.texture, var7, var8, 0, 0, 0);
                              var8++;
                           }

                           if (var2 == 0) {
                              continue;
                           }

                           var12 = false;
                           break;
                        }

                        var12 = false;
                        break label96;
                     }

                     var12 = false;
                     break;
                  }
               } finally {
                  if (var12) {
                     label76: {
                        NativeImage var18 = var7;
                        if (var2 == 0) {
                           if (var7 == var1) {
                              break label76;
                           }

                           var18 = var7;
                        }

                        var18.close();
                     }
                  }
               }

               var19 = var7;
            }

            if (var2 == 0) {
               if (var19 == var1) {
                  return;
               }

               var19 = var7;
            }

            var19.close();
            return;
         }

         var10000 = this;
      }

      var10000.doLoad(var1);
   }

   public static int F(int var0, int var1) {
      return 32 - Integer.numberOfLeadingZeros(Math.max(1, Math.max(var0, var1)));
   }

   static NativeImage M(NativeImage var0) {
      int var20 = 0;
      int var10000 = gw.v;
      int var2 = Math.max(1, var0.getWidth() / 2);
      int var1 = var10000;
      int var3 = Math.max(1, var0.getHeight() / 2);
      NativeImage var4 = new NativeImage(var2, var3, false);
      int var5 = var0.getWidth() - 1;
      int var6 = var0.getHeight() - 1;
      int var7 = 0;

      while (var7 < var3) {
         int var8 = 0;

         while (true) {
            if (var8 < var2) {
               long var9 = 0L;
               long[] var11 = new long[3];
               if (var1 != 0) {
                  break;
               }

               long[] var12 = new long[3];
               int var13 = 0;

               label93: {
                  while (var13 < 2) {
                     var20 = 0;
                     if (var1 != 0) {
                        break label93;
                     }

                     int var14 = 0;

                     while (true) {
                        if (var14 < 2) {
                           int var15 = var0.getPixel(Math.min(var5, var8 * 2 + var14), Math.min(var6, var7 * 2 + var13));
                           int var16 = var15 >>> 24;
                           if (var1 != 0) {
                              break;
                           }

                           var9 += var16;
                           int var17 = 0;

                           label84: {
                              while (var17 < 3) {
                                 int var18 = var15 >> 16 - 8 * var17 & 0xFF;
                                 var11[var17] += (long)var18 * var16;
                                 var12[var17] += var18;
                                 if (var1 != 0) {
                                    break label84;
                                 }

                                 var17++;
                                 if (var1 != 0) {
                                    break;
                                 }
                              }

                              var14++;
                           }

                           if (var1 == 0) {
                              continue;
                           }
                        }

                        var13++;
                        break;
                     }

                     if (var1 != 0) {
                        break;
                     }
                  }

                  var13 = (int)((var9 + 2L) / 4L) << 24;
                  var20 = 0;
               }

               int var19 = var20;

               label61: {
                  while (var19 < 3) {
                     if (var1 != 0) {
                        break label61;
                     }

                     long var21;
                     label57: {
                        var21 = var9;
                        if (var1 == 0) {
                           if (var9 == 0L) {
                              var21 = (var12[var19] + 2L) / 4L;
                              break label57;
                           }

                           var21 = var11[var19] + var9 / 2L;
                        }

                        var21 /= var9;
                     }

                     var13 |= (int)var21 << 16 - 8 * var19;
                     var19++;
                     if (var1 != 0) {
                        break;
                     }
                  }

                  var4.setPixel(var8, var7, var13);
                  var8++;
               }

               if (var1 == 0) {
                  continue;
               }
            }

            var7++;
            break;
         }

         if (var1 != 0) {
            break;
         }
      }

      return var4;
   }
}
