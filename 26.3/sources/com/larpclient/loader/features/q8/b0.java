package com.larpclient.loader.features.q8;

import com.larpclient.gw;
import com.larpclient.loader.pt;
import com.mojang.blaze3d.platform.NativeImage;
import java.io.IOException;
import java.io.InputStream;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.Map.Entry;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.resources.Identifier;

public final class b0 {
   private static  String k;
   static String[] m;
   private static EnumMap<pt, bh> S;
   private static boolean x;
   private static boolean Z;
   private static bh Y;
   private static  String[] a;
   private static  String[] b;

   public static Identifier k(pt var0) {
      return Identifier.fromNamespaceAndPath(a(-4884, -1369), "dynamic/knife_" + var0.A);
   }

   public static Identifier Y(int var0) {
      return Identifier.fromNamespaceAndPath(a(-4869, -30739), "dynamic/knife_" + m[var0]);
   }

   public static bh e(pt var0) {
      return x ? S.get(var0) : null;
   }

   public static bh M(pt var0, boolean var1) {
      int var2 = __$h.e;
      if (x) {
         if (var2 != 0) {
            return e(var0);
         }

         if (var0 == pt.j && var1) {
            return Y;
         }
      }

      return e(var0);
   }

   static void N() {
      if (!Z) {
         gw.C(a(-4883, 10890), a(-4892, -4728), new Object[0]);
         h();
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public static void h() {
      com.larpclient.loader.pt var30 = null;
      Z = true;
      x = false;
      S.clear();
      int var10000 = __$h.e;
      Y = null;
      pt[] var1 = pt.values();
      int var0 = var10000;
      int var2 = var1.length;
      int var3 = 0;

      label220: {
         label219: {
            while (true) {
               if (var3 < var2) {
                  var30 = var1[var3];
                  if (var0 != 0) {
                     break;
                  }

                  pt var4 = var30;

                  try {
                     S.put(var4, bh.read(b0.class.getResourceAsStream("/assets/larp-client/knives/" + var4.A + ".bin")));
                  } catch (IOException var15) {
                     gw.F(a(-4893, -21732), "Cannot load " + var4.A + "; retaining vanilla sword", var15);
                  }

                  var3++;
                  if (var0 == 0) {
                     continue;
                  }
               }

               try {
                  Y = bh.read(b0.class.getResourceAsStream(a(-4890, 20696))).sharing(S.get(pt.j), a(-4881, 16227));
               } catch (IOException var14) {
                  S.remove(pt.j);
                  gw.F(a(-4883, 10890), a(-4882, -23954), var14);
               }

               try {
                  label226: {
                     int var21 = 0;

                     while (var21 < m.length) {
                        String var23 = m[var21];
                        InputStream var25 = b0.class.getResourceAsStream("/assets/larp-client/knives/" + var23 + ".png");
                        if (var0 != 0) {
                           break label226;
                        }

                        try {
                           InputStream var31 = var25;
                           if (var0 == 0) {
                              if (var25 == null) {
                                 throw new IOException("Missing " + var23 + " texture");
                              }

                              var31 = var25;
                           }

                           NativeImage var27 = NativeImage.read(var31);

                           DynamicTexture var5;
                           try {
                              var5 = new DynamicTexture(() -> "LARP knife " + var23, var27);
                           } catch (RuntimeException var13) {
                              var27.close();
                              throw var13;
                           }

                           try {
                              Minecraft.getInstance().getTextureManager().register(Y(var21), var5);
                           } catch (RuntimeException var12) {
                              var5.close();
                              throw var12;
                           }
                        } catch (Throwable var19) {
                           if (var0 == 0 && var25 != null) {
                              try {
                                 var25.close();
                              } catch (Throwable var11) {
                                 var19.addSuppressed(var11);
                              }
                           }

                           throw var19;
                        }

                        label191: {
                           InputStream var32 = var25;
                           if (var0 == 0) {
                              if (var25 == null) {
                                 break label191;
                              }

                              var32 = var25;
                           }

                           var32.close();
                        }

                        var21++;
                        if (var0 != 0) {
                           break;
                        }
                     }

                     gw.a(a(-4883, 10890), a(-4891, 20688), new Object[]{String.join(a(-4885, -27360), m)});
                  }
               } catch (IOException | RuntimeException var20) {
                  S.keySet().removeIf(var0x -> {
                     int var1x = __$h.e;
                     boolean var10000x = var0x.M();
                     if (var1x == 0) {
                        var10000x = !var10000x;
                     }

                     return var10000x;
                  });
                  gw.F(a(-4883, 10890), a(-4895, 4402), var20);
               }

               var1 = pt.values();
               var2 = var1.length;
               var3 = 0;
               if (var3 >= var2) {
                  break label219;
               }

               var30 = var1[var3];
               break;
            }

            while (true) {
               pt var28 = var30;
               if (var0 != 0) {
                  break label220;
               }

               try {
                  label231: {
                     InputStream var29 = b0.class.getResourceAsStream("/assets/larp-client/knives/" + var28.A + ".png");

                     try {
                        InputStream var33 = var29;
                        if (var0 == 0) {
                           if (var29 == null) {
                              throw new IOException(a(-4887, -32353));
                           }

                           var33 = var29;
                        }

                        NativeImage var6 = NativeImage.read(var33);

                        DynamicTexture var7;
                        try {
                           bh var8 = S.get(var28);
                           if (var8 != null && var0 == 0 && !var28.M()) {
                              S.put(var28, var8.shaded(var6.getWidth(), var6.getHeight(), var6::getPixel));
                           }

                           var7 = new DynamicTexture(() -> "LARP " + var28.A, var6);
                        } catch (RuntimeException var16) {
                           var6.close();
                           throw var16;
                        }

                        try {
                           Minecraft.getInstance().getTextureManager().register(k(var28), var7);
                        } catch (RuntimeException var10) {
                           var7.close();
                           throw var10;
                        }
                     } catch (Throwable var17) {
                        if (var0 == 0 && var29 != null) {
                           try {
                              var29.close();
                           } catch (Throwable var9) {
                              var17.addSuppressed(var9);
                           }
                        }

                        throw var17;
                     }

                     InputStream var34 = var29;
                     if (var0 == 0) {
                        if (var29 == null) {
                           break label231;
                        }

                        var34 = var29;
                     }

                     var34.close();
                  }
               } catch (IOException | RuntimeException var18) {
                  S.remove(var28);
                  gw.F(a(-4883, 10890), "Cannot load " + var28.A + " texture; using vanilla sword", var18);
               }

               if (var0 != 0 || ++var3 >= var2) {
                  break;
               }

               var30 = var1[var3];
            }
         }

         x = true;
      }

      EnumMap var35 = S;
      if (var0 == 0) {
         if (!S.containsKey(pt.j)) {
            Y = null;
         }

         var35 = S;
      }

      Iterator var22 = var35.entrySet().iterator();

      while (true) {
         if (var22.hasNext()) {
            Entry var24 = (Entry)var22.next();
            if (var0 != 0) {
               break;
            }

            Object var36 = var24;
            if (var0 == 0) {
               if (((pt)var24.getKey()).M()) {
                  continue;
               }

               var36 = var24.getValue();
            }

            var3 = ((bh)var36).parts().stream().mapToInt(var0x -> var0x.vertices().length / 8).sum();
            gw.a(a(-4883, 10890), a(-4886, -7238), new Object[]{((pt)var24.getKey()).C, var3, jj.o((pt)var24.getKey()), jj.U((pt)var24.getKey())});
            if (var0 == 0) {
               continue;
            }
         }

         gw.C(a(-4883, 10890), a(-4896, -29710), new Object[]{S.size()});
         break;
      }
   }

   private b0() {
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
