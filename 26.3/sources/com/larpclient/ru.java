package com.larpclient;

import com.larpclient.module.o_;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector3f;

public final class ru {
   private static final int a = -4208428;
   private static final int h = -30150;
   private static final int k = 3;
   public static final int D = 512;
   private static  List<ru.e> x;
   private static ru.y A;
   private static  String[] b;
   private static  String[] c;

   private ru() {
   }

   public static void k() {
      A = null;
      x.clear();
   }

   public static void k(float var0) {
      com.larpclient.ru.e var37 = null;
      java.util.List<com.larpclient.ru.e> var38 = null;
      net.minecraft.world.phys.Vec3 var45 = null;
      net.minecraft.world.phys.Vec3 var30 = null;
      int var10000 = (k9.p ? 1 : 0);
      A = null;
      boolean var1 = (boolean)(var10000 != 0);
      Minecraft var2 = Minecraft.getInstance();
      ClientLevel var3 = var2.level;
      ClientLevel var35 = var3;
      if (!var1) {
         if (var3 == null) {
            x.clear();
            return;
         }

         var35 = var3;
      }

      double var4;
      o_.c var6;
      label237: {
         label232: {
            var4 = (float)var35.getGameTime() + var0;
            var6 = o_.d(var0);
            if (!var1) {
               if (var6 != null) {
                  ru.e var7 = null;
                  Iterator var8 = x.iterator();

                  label227: {
                     while (true) {
                        if (var8.hasNext()) {
                           ru.e var9 = (ru.e)var8.next();
                           if (var1) {
                              break;
                           }

                           label221: {
                              ru.e var36 = var9;
                              if (!var1) {
                                 if (var9.I != var6.track()) {
                                    break label221;
                                 }

                                 var36 = var9;
                              }

                              var7 = var36;
                           }

                           if (!var1) {
                              continue;
                           }
                        }

                        var37 = var7;
                        if (var1) {
                           break label227;
                        }

                        if (var7 == null) {
                           var7 = new ru.e(var6.track(), var3);
                           x.add(var7);

                           while (x.size() > 3) {
                              var38 = x;
                              if (var1) {
                                 break label232;
                              }

                              x.removeFirst();
                              if (var1) {
                                 break;
                              }
                           }
                        }

                        var7.n = var6.age();
                        var7.V = var4;
                        break;
                     }

                     var37 = var7;
                  }

                  var37.E = var6.lastEmission();
               }

               var10000 = x.removeIf(var4x -> {
                  boolean var5 = k9.p;
                  if (var4x.A == var3) {
                     ru.e var10000x;
                     label27: {
                        if (var6 != null) {
                           var10000x = var4x;
                           if (var5) {
                              break label27;
                           }

                           if (var4x.I == var6.track()) {
                              return false;
                           }
                        }

                        var10000x = var4x;
                     }

                     boolean var6x = var10000x.D(var4);
                     return var5 ? var6x : var6x;
                  } else {
                     return true;
                  }
               });
               if (var1) {
                  break label237;
               }
            }

            var38 = x;
         }

         if (var38.isEmpty()) {
            return;
         }

         var10000 = (var2.options.getCameraType().isFirstPerson() ? 1 : 0);
      }

      byte var20 = var10000;
      ArrayList var21 = new ArrayList();
      Vec3 var22 = null;
      Iterator var10 = x.iterator();

      label190:
      while (true) {
         Iterator var40 = var10;

         label187:
         while (true) {
            if (var40.hasNext()) {
               ru.e var11 = (ru.e)var10.next();
               if (var1) {
                  break;
               }

               int var12;
               float var13;
               label176: {
                  var12 = var6 != null && var11.I == var6.track() ? 1 : 0;
                  var13 = var12 != 0 ? var6.age() : var11.R(var4);
                  var10000 = var12;
                  if (!var1) {
                     if (var12 != 0) {
                        var10000 = var11.E;
                        break label176;
                     }

                     var10000 = var11.E;
                  }

                  var10000 = Math.min(var10000, (int)Math.floor(var11.n));
               }

               int var14;
               label170: {
                  label247: {
                     var14 = var10000;
                     var10000 = var12;
                     if (!var1) {
                        if (var12 == 0) {
                           break label247;
                        }

                        var10000 = (var6.stopping() ? 1 : 0);
                     }

                     if (!var1) {
                        if (var10000 != 0) {
                           break label247;
                        }

                        var10000 = var20;
                     }

                     if (var1) {
                        break label170;
                     }

                     if (var10000 == 0) {
                        var10000 = 1;
                        break label170;
                     }
                  }

                  var10000 = 0;
               }

               int var15 = var10000;
               kq.y var16 = var11.I;
               int var17 = var16.k.W.b.color();
               Iterator var18 = kq.Q(var16, var13, var14, (boolean)(var15 != 0)).iterator();

               while (var18.hasNext()) {
                  var40 = var18;
                  if (var1) {
                     continue label187;
                  }

                  kq.k var19 = (kq.k)var18.next();
                  var21.add(
                     new ru.a(
                        var16.Z + var19.x(),
                        var16.Q + var19.y(),
                        var16.C + var19.z(),
                        var19.size(),
                        var19.angle(),
                        var19.alpha(),
                        var19.tip() ? -4208428 : var17
                     )
                  );
                  if (var1) {
                     break;
                  }
               }

               label145:
               if (var22 == null) {
                  kq.y var44 = var16;
                  if (!var1) {
                     if (var16.U() <= 0) {
                        break label145;
                     }

                     var44 = var16;
                  }

                  Vector3f var33 = var44.P(Math.min(var16.U() - 1, Math.max(0, (int)var13)), var16.k.D(Math.max(0, (int)var13)));
                  var22 = new Vec3(var16.Z + var33.x, var16.Q + var33.y, var16.C + var33.z);
               }

               if (!var1) {
                  continue label190;
               }
            }

            var45 = var22;
            if (var1) {
               break label190;
            }

            if (var22 == null) {
               return;
            }
            break;
         }

         var45 = var2.gameRenderer.mainCamera().position();
         break;
      }

      Vec3 var23 = var45;
      var21.replaceAll(
         var1x -> {
            double var2x = Math.sqrt(
               (var1x.x - var23.x) * (var1x.x - var23.x) + (var1x.y - var23.y) * (var1x.y - var23.y) + (var1x.z - var23.z) * (var1x.z - var23.z)
            );
            float var4x = (float)Math.clamp((var2x - var1x.size * 0.5 - 0.2) / 0.8, 0.0, 1.0);
            return new ru.a(var1x.x, var1x.y, var1x.z, var1x.size, var1x.angle, var1x.alpha * var4x * var4x * (3.0F - 2.0F * var4x), var1x.color);
         }
      );
      var10000 = var21.removeIf(var0x -> {
         boolean var1x = k9.p;
         float var2x;
         int var10000x = (var2x = var0x.alpha - 0.004F) == 0.0F ? 0 : (var2x < 0.0F ? -1 : 1);
         if (!var1x) {
            var10000x = var10000x <= 0 ? 1 : 0;
         }

         return (boolean)(var10000x != 0);
      });
      if (!var1) {
         if (var21.size() > 512) {
            q2.U("Yart smoke puffs over budget", var21.size() - 512);
            W(var21);
         }

         var10000 = var3.getRawBrightness(BlockPos.containing(var22.x, var22.y, var22.z), var3.getSkyDarken());
      }

      int var24 = var10000;
      float var25 = 0.22F + 0.78F * (float)Math.pow(var24 / 15.0, 1.3);
      int var26 = var21.size();
      double[] var27 = new double[var26 * 3];
      float[] var28 = new float[var26 * 3];
      int var29 = 0;

      while (var29 < var26) {
         ru.a var31 = (ru.a)var21.get(var29);
         var27[var29 * 3] = var31.x;
         var27[var29 * 3 + 1] = var31.y;
         var27[var29 * 3 + 2] = var31.z;
         var28[var29 * 3] = var31.size;
         var28[var29 * 3 + 1] = var31.angle;
         var28[var29 * 3 + 2] = Float.intBitsToFloat(gb.n(b(var31.color, var25), Math.clamp(var31.alpha, 0.0F, 1.0F)));
         var29++;
         if (var1) {
            break;
         }
      }

      float var32;
      label250: {
         var30 = null;
         var32 = 0.0F;
         o_.c var47 = var6;
         if (!var1) {
            if (var6 == null) {
               break label250;
            }

            var47 = var6;
         }

         byte var48 = (byte)(var47.stopping() ? 1 : 0);
         if (!var1) {
            if (var48 != 0) {
               break label250;
            }

            var48 = var20;
         }

         label113:
         if (var48 == 0) {
            o_.c var49 = var6;
            if (!var1) {
               if (var6.track().k.W != ml.m) {
                  break label113;
               }

               var49 = var6;
            }

            Vector3f var34 = kq.I(var49.facing()).transform(new Vector3f(var6.track().k.v(var6.pose())).mul(var6.scale()));
            var30 = var6.feet().add(var34.x, var34.y - var6.drop(), var34.z);
            var32 = o.H(var6.pose()) * var6.weight();
         }
      }

      A = new ru.y(var27, var28, var26, var30, var32);
   }

   private static void W(List<ru.a> var0) {
      boolean var10000 = k9.p;
      ArrayList var2 = new ArrayList(var0.size());
      int var3 = 0;
      boolean var1 = var10000;

      while (true) {
         if (var3 < var0.size()) {
            var2.add(var3);
            if (var1) {
               break;
            }

            var3++;
            if (!var1) {
               continue;
            }
         }

         var2.sort((var1x, var2x) -> Float.compare(((ru.a)var0.get(var2x)).alpha, ((ru.a)var0.get(var1x)).alpha));
         break;
      }

      boolean[] var6 = new boolean[var0.size()];
      int var4 = 0;

      while (var4 < 512) {
         var6[var2.get(var4)] = true;
         var4++;
         if (var1) {
            break;
         }
      }

      ArrayList var7 = new ArrayList(512);
      int var5 = 0;

      while (true) {
         if (var5 < var0.size()) {
            var10000 = var6[var5];
            if (var1) {
               break;
            }

            if (!var1 && var10000) {
               var7.add((ru.a)var0.get(var5));
            }

            var5++;
            if (!var1) {
               continue;
            }
         }

         var0.clear();
         var0.addAll(var7);
         break;
      }
   }

   private static int b(int var0, float var1) {
      int var2 = Math.round((var0 >> 16 & 0xFF) * var1);
      int var3 = Math.round((var0 >> 8 & 0xFF) * var1);
      int var4 = Math.round((var0 & 0xFF) * var1);
      return 0xFF000000 | var2 << 16 | var3 << 8 | var4;
   }

   public static void O(sd var0, boolean var1) {
      com.larpclient.ru.y var5 = null;
      ru.y var3 = A;
      boolean var2 = k9.p;
      if (var3 != null) {
         sd var6;
         double var10001;
         double var10002;
         double var10003;
         double var10004;
         double var10005;
         int var10006;
         label57: {
            label51: {
               label50: {
                  int var10000 = (var1 ? 1 : 0);
                  if (!var2) {
                     if ((var1 ? 1 : 0) != 0) {
                        break label50;
                     }

                     var5 = var3;
                     if (var2) {
                        break label51;
                     }

                     var10000 = var3.count;
                  }

                  if (var10000 > 0) {
                     var0.blend(h0.q.m);
                     var0.v(true);
                     int var4 = 0;

                     while (var4 < var3.count) {
                        var6 = var0;
                        var10001 = var3.at[var4 * 3];
                        var10002 = var3.at[var4 * 3 + 1];
                        var10003 = var3.at[var4 * 3 + 2];
                        var10004 = var3.puffs[var4 * 3];
                        var10005 = var3.puffs[var4 * 3 + 1];
                        var10006 = Float.floatToRawIntBits(var3.puffs[var4 * 3 + 2]);
                        if (var2) {
                           break label57;
                        }

                        var0.q(var10001, var10002, var10003, var10004, var10005, var10006, b8.y.V, 0.0, 0.0, 0.0);
                        var4++;
                        if (var2) {
                           break;
                        }
                     }

                     var0.v(false);
                     q2.U("Yart smoke puffs", var3.count);
                  }
               }

               var5 = var3;
            }

            if (!var2) {
               if (var5.ember == null) {
                  return;
               }

               var5 = var3;
            }

            if (!(var5.emberGlow > 0.0F)) {
               return;
            }

            var0.blend(h0.q.q);
            var6 = var0;
            var10001 = var3.ember.x;
            var10002 = var3.ember.y;
            var10003 = var3.ember.z;
            var10004 = 0.035 + 0.035 * var3.emberGlow;
            var10005 = 0.0;
            var10006 = gb.n(-30150, 0.35F + 0.5F * var3.emberGlow);
         }

         var6.q(var10001, var10002, var10003, var10004, var10005, var10006, b8.y.e, 0.0, 0.0, 0.0);
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   private record a(double x, double y, double z, float size, float angle, float alpha, int color) {
   }

   private static final class e {
      final kq.y I;
      final Object A;
      float n;
      double V;
      int E;

      e(kq.y var1, Object var2) {
         this.I = var1;
         this.A = var2;
      }

      float R(double var1) {
         return this.n + (float)(var1 - this.V);
      }

      boolean D(double var1) {
         int var10000 = (k9.p ? 1 : 0);
         float var4 = Math.max(this.I.j(), 34.0F);
         boolean var3 = (boolean)(var10000 != 0);
         float var6;
         var10000 = (var6 = this.R(var1) - Math.min(this.n, this.E + 1) - var4) == 0.0F ? 0 : (var6 < 0.0F ? -1 : 1);
         if (!var3) {
            var10000 = var10000 > 0 ? 1 : 0;
         }

         return (boolean)(var10000 != 0);
      }
   }

   private record y(double[] at, float[] puffs, int count, Vec3 ember, float emberGlow) {
   }
}
