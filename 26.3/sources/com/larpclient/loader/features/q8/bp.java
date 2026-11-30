package com.larpclient.loader.features.q8;

import com.larpclient.g6;
import com.larpclient.k1;
import com.larpclient.pt;
import com.larpclient.q2;
import com.larpclient.loader.features.q8.bp.a;
import com.mojang.blaze3d.vertex.PoseStack;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.world.phys.Vec3;

public final class bp {
   private final ArrayDeque<bp.j> H = new ArrayDeque<>();
   private double q = -100.0;
   private Vec3 O;
   private boolean F;
   private List<a> u = List.of();
   private boolean i;
   public double o = 1.2;
   public double M = 2.4;
   public double C = 0.45;
   public int A = 6;
   public int X = -8798209;
   public boolean n = true;
   public String k = "Original";
   public String b = "Smooth";
   private static  String[] a;
   private static  String[] c;

   public boolean N() {
      return this.i;
   }

   public void b(Vec3 var1) {
      int var21 = 0;
      int var2;
      label89: {
         var2 = __$h.e;
         bp var10000 = this;
         if (var2 == 0) {
            if (!this.F) {
               break label89;
            }

            this.F = false;
            var10000 = this;
         }

         var10000.A();
      }

      ArrayList var3 = new ArrayList();
      this.i = false;
      Iterator var4 = this.H.iterator();

      while (true) {
         if (var4.hasNext()) {
            bp.j var5 = (bp.j)var4.next();
            EntityRenderState var6 = var5.state;
            if (var2 != 0) {
               break;
            }

            double var7 = var6.x - var1.x;
            double var9 = var6.y - var1.y;
            double var11 = var6.z - var1.z;
            double var20 = var7 * var7 + var9 * var9;
            if (var2 == 0) {
               if (var20 + var11 * var11 > 2304.0) {
                  continue;
               }

               var20 = Math.clamp((pt.S() - var5.born) / var5.lifetime, 0.0, 1.0);
            }

            double var13 = var20;
            double var15 = this.C * (this.b.equals("Linear") ? 1.0 - var13 : com.larpclient.m.z(1.0 - var13));
            if (var15 <= 0.0) {
               continue;
            }

            String var18 = this.k;
            byte var19 = -1;
            var21 = var18.hashCode();
            label61:
            if (var2 == 0) {
               switch (var21) {
                  case 1443687921:
                     var21 = (byte)(var18.equals("Original") ? 1 : 0);
                     if (var2 != 0) {
                        break label61;
                     }

                     if (var21 == 0) {
                        break;
                     }

                     var19 = 0;
                     if (var2 == 0) {
                        break;
                     }
                  case 410159928:
                     var21 = (byte)(var18.equals("Silhouette") ? 1 : 0);
                     if (var2 != 0) {
                        break label61;
                     }

                     if (var21 == 0) {
                        break;
                     }

                     var19 = 1;
                     if (var2 == 0) {
                        break;
                     }
                  case -440373695:
                     var21 = (byte)(var18.equals("Hologram") ? 1 : 0);
                     if (var2 != 0) {
                        break label61;
                     }

                     if (var21 != 0) {
                        var19 = 2;
                     }
               }

               var21 = var19;
            }
            com.larpclient.k1.a var17 = switch (var21) {
               case 0 -> com.larpclient.k1.a.w;
               case 1 -> com.larpclient.k1.a.j;
               case 2 -> com.larpclient.k1.a.S;
               default -> com.larpclient.k1.a.p;
            };
            var3.add(new a(var6, var17, this.k.equals("Theme Tint") ? com.larpclient.mk.W : this.X, var15, this.n));
            this.i = this.i | this.n;
            if (var2 == 0) {
               continue;
            }
         }

         this.u = List.copyOf(var3);
         break;
      }
   }

   public void J() {
      int var1 = __$h.e;

      ArrayDeque var10000;
      while (true) {
         if (this.H.size() > Math.clamp(this.A, 1, 12)) {
            var10000 = this.H;
            if (var1 != 0) {
               break;
            }

            this.H.removeFirst();
            if (var1 == 0) {
               continue;
            }
         }

         var10000 = this.H;
         break;
      }

      label21: {
         var10000.removeIf(var0 -> {
            int var1x = __$h.e;
            double var2x;
            int var10000x = (var2x = pt.i() - var0.born - var0.lifetime) == 0.0 ? 0 : (var2x < 0.0 ? -1 : 1);
            if (var1x == 0) {
               var10000x = var10000x >= 0 ? 1 : 0;
            }

            return (var10000x != 0);
         });
         Minecraft var2 = Minecraft.getInstance();
         Minecraft var3 = var2;
         if (var1 == 0) {
            if (var2.player == null) {
               break label21;
            }

            var3 = var2;
         }

         if (var3.player.isAlive()) {
            return;
         }
      }

      this.L();
   }

   public void M() {
      this.F = true;
   }

   private void A() {
      java.util.ArrayDeque<com.larpclient.loader.features.q8.bp.j> var9 = null;
      bp var8 = null;
      int var10000 = __$h.e;
      Minecraft var2 = Minecraft.getInstance();
      int var1 = var10000;
      Minecraft var7 = var2;
      if (var1 == 0) {
         if (var2.player == null) {
            return;
         }

         var7 = var2;
      }

      if (var7.player.isAlive()) {
         double var3 = pt.i();
         Vec3 var5 = var2.player.position();
         if (!(var3 - this.q < this.o)) {
            var8 = this;
            label56:
            if (var1 == 0) {
               if (this.O != null) {
                  var8 = this;
                  if (var1 != 0) {
                     break label56;
                  }

                  if (this.O.distanceToSqr(var5) < 0.04) {
                     return;
                  }
               }

               var8 = this;
            }

            if (var1 == 0) {
               if (var8.O == null) {
                  this.O = var5;
                  this.q = var3;
                  return;
               }

               var8 = this;
            }

            if (var1 == 0) {
               if (!(var8.O.distanceToSqr(var5) > 64.0)) {
                  EntityRenderState var6 = k1.P(var2.player, 1.0F);
                  var6.nameTag = null;
                  var6.scoreText = null;
                  var6.shadowPieces.clear();
                  var6.outlineColor = 0;

                  while (true) {
                     if (this.H.size() >= Math.clamp(this.A, 1, 12)) {
                        var9 = this.H;
                        if (var1 != 0) {
                           break;
                        }

                        this.H.removeFirst();
                        if (var1 == 0) {
                           continue;
                        }
                     }

                     var9 = this.H;
                     break;
                  }

                  var9.addLast(new bp.j(var6, var3, this.M));
                  this.O = var5;
                  this.q = var3;
                  return;
               }

               this.L();
               this.O = var5;
               var8 = this;
            }

            var8.q = var3;
         }
      }
   }

   public boolean S() {
      return this.H.isEmpty();
   }

   public void L() {
      this.H.clear();
      this.u = List.of();
      this.i = this.F = false;
      this.O = null;
      this.q = -100.0;
   }

   public void A(PoseStack var1, g6 var2, boolean var3) {
      a var10 = null;
      long var5 = q2.W();
      int var10000 = __$h.e;
      Iterator var7 = this.u.iterator();
      int var4 = var10000;

      while (true) {
         if (var7.hasNext()) {
            a var8 = (a)var7.next();
            if (var4 != 0) {
               break;
            }

            label34: {
               label33: {
                  boolean var9 = var3;
                  if (var4 == 0) {
                     if (!var3) {
                        break label33;
                     }

                     var10 = var8;
                     if (var4 != 0) {
                        break label34;
                     }

                     var9 = var8.bloom;
                  }

                  if (!var9) {
                     continue;
                  }
               }

               var10 = var8;
            }

            k1.B(var10.state, var1, var2, var8.material, var8.color, var8.alpha * (var3 ? 0.5 : 1.0), false);
            if (var4 == 0) {
               continue;
            }
         }

         q2.h("GhostEcho", var5);
         break;
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   private record j(EntityRenderState state, double born, double lifetime) {
   }

   public static class a { public a(Object... args) {} 
    public static boolean bloom = false;

    public static float alpha = 0;
}
}
