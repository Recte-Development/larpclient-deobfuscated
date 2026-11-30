package com.larpclient.loader.features.q8;

import com.larpclient.gw;
import com.larpclient.hp;
import com.larpclient.q2;
import com.larpclient.module.xm;
import com.mojang.blaze3d.platform.NativeImage;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.PoseStack.Pose;
import java.io.IOException;
import java.io.InputStream;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.world.entity.HumanoidArm;

public final class j5 {
   private static  Identifier h;
   private static  Identifier J;
   public static final int d = 4;
   private static DynamicTexture k;
   private static long t;
   private static long z;
   private static  String[] a;
   private static  String[] b;

   private j5() {
   }

   private static Identifier X(String var0) {
      return Identifier.fromNamespaceAndPath("larp-client", var0);
   }

   public static boolean t(PlayerModel var0, AvatarRenderState var1, PoseStack var2, SubmitNodeCollector var3, int var4) {
      double var32 = 0;
      hp var6 = (hp)var1;
      int var5 = __$h.e;
      float var7 = var6.larp$emoteWeight();
      float var33;
      int var10000 = (var33 = var7 - 0.0F) == 0.0F ? 0 : (var33 < 0.0F ? -1 : 1);
      if (var5 == 0) {
         if (var10000 > 0) {
            byte var35 = (byte)("cash_fans".equals(var6.larp$emoteProp()) ? 1 : 0);
            if (var5 != 0) {
               return (var35 != 0);
            }

            if (var35 != 0) {
               label138: {
                  xm var8 = xm.N();
                  xm var29 = var8;
                  if (var5 == 0) {
                     if (var8 == null) {
                        break label138;
                     }

                     var29 = var8;
                  }

                  boolean var30 = var29.I(var1);
                  if (var5 != 0) {
                     return var30;
                  }

                  if (var30) {
                     return false;
                  }
               }

               float[] var9;
               int var10;
               double var11;
               label139: {
                  var9 = var6.larp$emoteSample();
                  var10 = com.larpclient.k9.l.z.ordinal() * 10;
                  var11 = h(var9[var10 + 7], 1.0) * var7;
                  var35 = (byte)(c() ? 1 : 0);
                  if (var5 == 0) {
                     if (var35 == 0) {
                        return false;
                     }

                     var32 = var11;
                     if (var5 != 0) {
                        break label139;
                     }

                     double var34;
                     var35 = (byte)((var34 = var11 - 0.001) == 0.0 ? 0 : (var34 < 0.0 ? -1 : 1));
                  }

                  if (var35 < 0) {
                     return true;
                  }

                  var32 = h(var9[var10 + 3], 0.0);
               }

               double var13 = var32;
               double var15 = h(var9[var10 + 4], 0.0);
               double var17 = h(var9[var10 + 5], 0.0);
               double var19 = h(var9[var10 + 8], 0.0);
               HumanoidArm[] var21 = HumanoidArm.values();
               int var22 = var21.length;
               int var23 = 0;

               while (true) {
                  if (var23 < var22) {
                     HumanoidArm var24 = var21[var23];
                     if (var5 != 0) {
                        break;
                     }

                     float[] var25 = _i.U(var24 == HumanoidArm.RIGHT, var13, var15, var17, var19, var11, var6.larp$emoteCycle());
                     var2.pushPose();

                     try {
                        var0.translateToHand(var1, var24, var2);
                        var3.submitCustomGeometry(var2, com.larpclient.loader.features.q8.j5.k.v, (var2x, var3x) -> n(var25, var2x, var3x, var4));
                     } finally {
                        var2.popPose();
                     }

                     var23++;
                     if (var5 == 0) {
                        continue;
                     }
                  }

                  q2.i("Cash fan bills", 14L);
                  break;
               }

               return true;
            }
         }

         var10000 = 0;
      }

      return (var10000 != 0);
   }

   private static double h(float var0, double var1) {
      int var3 = __$h.e;
      float var10000 = var0;
      if (var3 == 0) {
         if (Float.isNaN(var0)) {
            return var1;
         }

         var10000 = var0;
      }

      return var10000;
   }

   private static void n(float[] var0, Pose var1, VertexConsumer var2, int var3) {
      byte var5 = 0;
      int var4 = __$h.e;

      while (var5 < var0.length) {
         int var6 = Math.round(Math.clamp(var0[var5 + 8], 0.0F, 1.0F) * 255.0F);
         var2.addVertex(var1, var0[var5], var0[var5 + 1], var0[var5 + 2])
            .setColor(0xFF000000 | var6 * 65793)
            .setUv(var0[var5 + 3], var0[var5 + 4])
            .setOverlay(OverlayTexture.NO_OVERLAY)
            .setLight(var3)
            .setNormal(var1, var0[var5 + 5], var0[var5 + 6], var0[var5 + 7]);
         var5 += 9;
         if (var4 != 0) {
            break;
         }
      }
   }

   private static boolean c() {
      boolean var6 = false;
      int var0 = __$h.e;
      long var4;
      int var10000 = (var4 = z - com.larpclient.bk.U) == 0L ? 0 : (var4 < 0L ? -1 : 1);
      if (var0 == 0) {
         if (var10000 != 0) {
            if (k != null) {
               long var5;
               var10000 = (var5 = t - com.larpclient.bk.U) == 0L ? 0 : (var5 < 0L ? -1 : 1);
               if (var0 != 0) {
                  return (var10000 != 0);
               }

               if ((var10000 == 0)) {
                  return true;
               }
            }

            try {
               M();
               var6 = true;
            } catch (IOException | RuntimeException var2) {
               z = com.larpclient.bk.U;
               k = null;
               gw.F(a(-11712, -10077), "Cash fan atlas unavailable; Money Spread shows held items until resource reload", var2);
               return false;
            }

            return var6;
         }

         var10000 = 0;
      }

      return (var10000 != 0);
   }

   private static void M() throws IOException {
      ResourceManager var1 = Minecraft.getInstance().getResourceManager();
      int var10000 = __$h.e;
      InputStream var5 = var1.getResourceOrThrow(h).open();
      int var0 = var10000;

      int[] var2;
      int var3;
      int var4;
      try {
         label99: {
            NativeImage var6 = NativeImage.read(var5);

            try {
               var3 = var6.getWidth() / 4;
               var4 = var6.getHeight() / 4;
               var10000 = var3;
               if (var0 == 0) {
                  if (var3 * 4 != var6.getWidth()) {
                     throw new IOException("Cash atlas size " + var6.getWidth() + "x" + var6.getHeight() + " is not a multiple of 4");
                  }

                  var10000 = var4 * 4;
               }

               if (var10000 != var6.getHeight()) {
                  throw new IOException("Cash atlas size " + var6.getWidth() + "x" + var6.getHeight() + " is not a multiple of 4");
               }

               var2 = S(var6.getPixels(), var6.getWidth(), var6.getHeight(), 4);
               if (var0 != 0) {
                  break label99;
               }
            } catch (Throwable var13) {
               if (var0 == 0 && var6 != null) {
                  try {
                     var6.close();
                  } catch (Throwable var10) {
                     var13.addSuppressed(var10);
                  }
               }

               throw var13;
            }

            if (var6 != null) {
               var6.close();
            }
         }
      } catch (Throwable var14) {
         if (var0 == 0 && var5 != null) {
            try {
               var5.close();
            } catch (Throwable var9) {
               var14.addSuppressed(var9);
            }
         }

         throw var14;
      }

      label78: {
         InputStream var18 = var5;
         if (var0 == 0) {
            if (var5 == null) {
               break label78;
            }

            var18 = var5;
         }

         var18.close();
      }

      NativeImage var15 = new NativeImage(var3, var4, false);

      DynamicTexture var16;
      try {
         int var7 = 0;

         while (var7 < var2.length) {
            var15.setPixel(var7 % var3, var7 / var3, var2[var7]);
            var7++;
            if (var0 != 0) {
               break;
            }
         }

         var16 = new DynamicTexture(() -> "LARP cash fan", var15);
      } catch (RuntimeException var12) {
         var15.close();
         throw var12;
      }

      try {
         Minecraft.getInstance().getTextureManager().register(J, var16);
      } catch (RuntimeException var11) {
         var16.close();
         throw var11;
      }

      k = var16;
      t = com.larpclient.bk.U;
      gw.C(a(-11698, 23349), "Cash fan atlas ready: {}x{}, resource generation {}", new Object[]{var3, var4, t});
   }

   public static int[] S(int[] var0, int var1, int var2, int var3) {
      long var36 = 0;
      int[] var39 = null;
      int var5 = var1 / var3;
      int var6 = var2 / var3;
      int[] var7 = new int[var5 * var6];
      int var8 = 0;
      int var4 = __$h.e;

      int var10000;
      while (true) {
         if (var8 < var6) {
            var10000 = 0;
            if (var4 != 0) {
               break;
            }

            int var9 = 0;

            label196: {
               while (var9 < var5) {
                  long var10 = 0L;
                  long var12 = 0L;
                  long var14 = 0L;
                  long var16 = 0L;
                  if (var4 != 0) {
                     break label196;
                  }

                  int var18 = 0;

                  label192: {
                     label207: {
                        while (true) {
                           if (var18 < var3) {
                              var10000 = 0;
                              if (var4 != 0) {
                                 break;
                              }

                              int var19 = 0;

                              label185: {
                                 while (var19 < var3) {
                                    int var20 = var0[(var8 * var3 + var18) * var1 + var9 * var3 + var19];
                                    int var21 = var20 >>> 24;
                                    var10 += var21;
                                    var12 += (var20 >> 16 & 0xFF) * var21;
                                    if (var4 != 0) {
                                       break label185;
                                    }

                                    var14 += (var20 >> 8 & 0xFF) * var21;
                                    var16 += (var20 & 0xFF) * var21;
                                    var19++;
                                    if (var4 != 0) {
                                       break;
                                    }
                                 }

                                 var18++;
                              }

                              if (var4 == 0) {
                                 continue;
                              }
                           }

                           var36 = var10;
                           if (var4 != 0) {
                              break label207;
                           }

                           long var42;
                           var10000 = (var42 = var10 - 0L) == 0L ? 0 : (var42 < 0L ? -1 : 1);
                           break;
                        }

                        if ((var10000 == 0)) {
                           break label192;
                        }

                        var36 = Math.round((double)var10 / (var3 * var3));
                     }

                     var18 = (int)var36;
                     var7[var8 * var5 + var9] = var18 << 24
                        | (int)Math.round((double)var12 / var10) << 16
                        | (int)Math.round((double)var14 / var10) << 8
                        | (int)Math.round((double)var16 / var10);
                  }

                  var9++;
                  if (var4 != 0) {
                     break;
                  }
               }

               var8++;
            }

            if (var4 == 0) {
               continue;
            }
         }

         var10000 = 0;
         break;
      }

      var8 = var10000;

      label152:
      while (true) {
         var10000 = var8;

         label149:
         while (var10000 < 2) {
            if (var4 != 0) {
               return var7;
            }

            int[] var25 = (int[])var7.clone();
            int var26 = 0;

            label146:
            while (true) {
               if (var26 < var6) {
                  var10000 = 0;
                  if (var4 != 0) {
                     continue label149;
                  }

                  int var11 = 0;

                  while (var11 < var5) {
                     var39 = var7;
                     if (var4 != 0) {
                        break label146;
                     }

                     if (var7[var26 * var5 + var11] >>> 24 == 0) {
                        long var27 = 0L;
                        long var28 = 0L;
                        long var29 = 0L;
                        int var31 = 0;
                        int var32 = -1;

                        while (true) {
                           if (var32 <= 1) {
                              var10000 = -1;
                              if (var4 != 0) {
                                 break;
                              }

                              int var33 = -1;

                              label132: {
                                 while (var33 <= 1) {
                                    int var34 = var11 + var33;
                                    int var22 = var26 + var32;
                                    if (var4 == 0) {
                                       if (var4 != 0) {
                                          break label132;
                                       }

                                       label124:
                                       if (var34 >= 0) {
                                          var10000 = var22;
                                          if (var4 == 0) {
                                             if (var22 < 0) {
                                                break label124;
                                             }

                                             var10000 = var34;
                                          }

                                          if (var4 == 0) {
                                             if (var10000 >= var5) {
                                                break label124;
                                             }

                                             var10000 = var22;
                                          }

                                          if (var4 == 0) {
                                             if (var10000 >= var6) {
                                                break label124;
                                             }

                                             var10000 = var7[var22 * var5 + var34];
                                          }

                                          int var23 = var10000;
                                          if (var4 == 0) {
                                             if (var23 >>> 24 < 128) {
                                                break label124;
                                             }

                                             var27 += var23 >> 16 & 0xFF;
                                             var28 += var23 >> 8 & 0xFF;
                                             var29 += var23 & 0xFF;
                                          }

                                          var31++;
                                       }

                                       var33++;
                                    }

                                    if (var4 != 0) {
                                       break;
                                    }
                                 }

                                 var32++;
                              }

                              if (var4 == 0) {
                                 continue;
                              }
                           }

                           var10000 = var31;
                           break;
                        }

                        if (var10000 > 0) {
                           var25[var26 * var5 + var11] = 0xFF000000 | (int)(var27 / var31) << 16 | (int)(var28 / var31) << 8 | (int)(var29 / var31);
                        }
                     }

                     var11++;
                     if (var4 != 0) {
                        break;
                     }
                  }

                  var26++;
                  if (var4 == 0) {
                     continue;
                  }
               }

               var39 = var25;
               break;
            }

            var7 = var39;
            var8++;
            if (var4 == 0) {
               continue label152;
            }
            break;
         }

         return var7;
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
