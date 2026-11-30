package com.larpclient.module;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.larpclient.gw;
import com.larpclient.h_;
import com.larpclient.hy;
import com.larpclient.qe;
import com.larpclient.qm;
import com.larpclient.rj;
import com.larpclient.loader.uy;
import com.larpclient.loader.features.q2.bv;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Function;
import java.util.function.Supplier;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Vec3i;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;

public final class vb extends rj.a implements hy.v {
   private final hy E = qm.j(this, var1 -> this.addSetting(var1), 0.75, 0.35);
   private static vb q;
   private static  boolean O;
   private static Supplier<uy> y;
   private static Supplier<uy> a;
   private final i H = this.addSetting(new i(c(-5618, -31096), c(-5622, -19942), c(-5594, -25859), c(-5569, 332), c(-5607, 6753)));
   private final i M = this.addSetting(
      new i(
         c(-5586, -18129),
         c(-5590, 19761),
         c(-5573, 12796),
         c(-5625, -8618),
         c(-5614, 8647),
         c(-5616, -1728),
         c(-5632, -24795),
         c(-5575, -18845),
         c(-5596, 21804)
      )
   );
   private final com.larpclient.module.q r = this.H(c(-5630, -32148), c(-5592, 6823), true);
   private final i X = this.addSetting(new i(c(-5572, 16206), c(-5605, -15038), c(-5570, 30315), c(-5613, 20966), c(-5599, -19380), c(-5585, 6526)) {
      private static  String c;

      @Override
      public String getDisplayName() {
         return c;
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static { /* Obfuscated string initialization removed. */ }
   });
   private final com.larpclient.module.q k = this.H(c(-5576, 2724), c(-5578, 15343), false);
   private final z N = this.d(c(-5595, -21654), c(-5580, 386), 2.0, 0.0, 10.0, 0.5);
   private final com.larpclient.module.q i = this.H(c(-5619, -9874), c(-5628, 26934), true);
   private final z D = this.d(c(-5612, -21745), c(-5593, 1646), 3.0, 2.0, 40.0, 1.0);
   private final z B = this.d(c(-5606, 22067), c(-5627, -28956), 270.0, 30.0, 360.0, 15.0);
   private uy w;
   private uy f;
   private Player s;
   private Object g;
   private Object R;
   private BlockPos F;
   private int l;
   private Vec3 G;
   private BlockPos u;
   private boolean d;
   private static  String[] b;
   private static  String[] e;

   @Override
   public hy placementPreview() {
      return this.E;
   }

   @Override
   public void onEnable() {
      super.onEnable();
      this.z();
      this.E.onEnable();
      gw.C(this.getName(), c(-5601, -21488), this.H.getValue(), this.D.getValue(), this.c.getValue(), this.B.getValue());
   }

   @Override
   public void onDisable() {
      super.onDisable();
      this.z();
      this.E.clear();
   }

   private void z() {
      boolean var10000 = v4.d;
      qe.i(qe.i.O);
      boolean var1 = var10000;
      uy var2 = this.L();
      if (!var1) {
         if (var2 != null) {
            var2.clear();
         }

         this.s = null;
         this.F = null;
         this.g = this.R = null;
         this.G = null;
      }
   }

   @Override
   protected void aim(float var1, float var2) {
      boolean var3;
      label44: {
         vb var6;
         label45: {
            var3 = v4.d;
            boolean var10000 = qe.R(qe.i.O);
            if (!var3) {
               if (!var10000) {
                  return;
               }

               var6 = this;
               if (var3) {
                  break label45;
               }

               var10000 = this.p();
            }

            if (var10000) {
               super.aim(var1, var2);
               if (!var3) {
                  break label44;
               }
            }

            var6 = this;
         }

         uy var4 = var6.b$uy();
         uy var7 = var4;
         if (!var3) {
            if (var4 == null) {
               qe.i(qe.i.O);
               return;
            }

            var7 = var4;
         }

         float[] var5 = var7.turn(mc.player.tickCount, mc.player.getYRot(), mc.player.getXRot(), var1, var2, this.B.getValue());
         h_.Z(h_.d.W, var5[0], var5[1], 1.0);
      }

      if (h_.P(h_.d.W)) {
         qe.k(qe.i.O);
         if (!var3) {
            return;
         }
      }

      qe.i(qe.i.O);
   }

   public vb() {
      super(c(-5583, -6578), c(-5604, 20774), 3);
      this.H.h(var1 -> {
         rj.A(this);
         this.z();
         this.E.clear();
      });
      this.z.N(() -> {
         boolean var1 = v4.d;
         boolean var10000 = this.p();
         if (!var1) {
            var10000 = !var10000;
         }

         return var10000;
      });
      this.z.h(var1 -> {
         rj.A(this);
         this.z();
      });
      this.c.N(() -> {
         boolean var1 = v4.d;
         boolean var10000 = this.p();
         if (!var1) {
            var10000 = !var10000;
         }

         return var10000;
      });
      this.D.N(() -> {
         boolean var1 = v4.d;
         boolean var10000 = this.p();
         if (!var1) {
            var10000 = !var10000;
         }

         return var10000;
      });
      this.B.N(() -> {
         boolean var1 = v4.d;
         vb var10000 = this;
         if (!var1) {
            if (this.p()) {
               return false;
            }

            var10000 = this;
         }

         boolean var2 = var10000.z.b(c(-5588, -2451));
         return var1 ? var2 : var2;
      });
      q = this;
      this.N.N(this.k::getValue);
      this.i.N(this.k::getValue);
      this.r.N(() -> false);
   }

   public boolean p() {
      return this.H.b(c(-5603, -1089));
   }

   private boolean b() {
      boolean var1 = v4.d;
      boolean var10000 = this.p();
      if (!var1) {
         if (!var10000) {
            var10000 = this.z.b(c(-5608, -5888));
            if (var1) {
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

   public boolean j() {

      uy var7 = null;
      com.larpclient.module.vb var6 = null;
      boolean var10000 = v4.d;
      uy var2 = this.L();
      boolean var1 = var10000;
      vb var3 = this;
      if (!var1) {
         if (!this.isRuntimeActive()) {
            return false;
         }

         var3 = this;
      }

      if (var3.b()) {
         label104: {
            label105: {
               var10000 = (boolean)mc;
               if (!var1) {
                  if (mc.player == null) {
                     return false;
                  }

                  var10000 = (boolean)this;
                  if (var1) {
                     break label105;
                  }

                  var10000 = (boolean)this.g;
               }

               if (var10000 != mc.level) {
                  return false;
               }

               var6 = this;
               if (var1) {
                  break label104;
               }

               var10000 = (boolean)this.R;
            }

            if (var10000 != mc.player) {
               return false;
            }

            var6 = this;
         }

         if (var6.T(this.s)) {
            label82: {
               label107: {
                  label108: {
                     var7 = var2;
                     if (!var1) {
                        if (var2 == null) {
                           break label108;
                        }

                        var7 = var2;
                     }

                     if (var1) {
                        break label82;
                     }

                     if (((uy)var7).selection() != null) {
                        break label107;
                     }
                  }

                  var7 = this;
                  if (var1) {
                     break label82;
                  }

                  if (this.F == null) {
                     return false;
                  }
               }

               var7 = this.V.getValue();
            }

            Boolean var8 = (Boolean)var7;
            if (!var1) {
               label65: {
                  if (var8) {
                     var8 = mc;
                     if (var1) {
                        break label65;
                     }

                     if (mc.player.isUsingItem()) {
                        return false;
                     }
                  }

                  var8 = this.P.getValue();
               }

               var8 = var8;
            }

            boolean var10 = var8;
            if (var1) {
               return var10;
            }

            if (!var10) {
               return true;
            }

            var10 = mc.options.keyAttack.isDown();
            if (var1) {
               return var10;
            }

            if (!var10) {
               return true;
            }
         }
      }

      return false;
   }

   public float x(float var1) {
      if (this.isRuntimeActive() && qe.E() == qe.i.O && h_.P(h_.d.W)) {
         mc.player.setYHeadRot(mc.player.getYRot());
         return mc.player.getYRot();
      } else {
         return var1;
      }
   }

   public boolean S(int var1, boolean var2, boolean var3) {
      boolean var4 = v4.d;
      boolean var10000 = this.p();
      if (!var4) {
         if (var10000) {
            return true;
         }

         var10000 = var2;
      }

      if (!var4) {
         if (var10000) {
            uy var5 = this.b$uy();
            uy var6 = var5;
            if (!var4) {
               if (var5 == null) {
                  return false;
               }

               var6 = var5;
            }

            var10000 = var6.ready(var1, this.D.getValue().intValue(), var3);
            if (var4) {
               return var10000;
            }

            if (var10000) {
               return true;
            }

            return false;
         }

         var10000 = false;
      }

      return var10000;
   }

   public List<p<?>> o() {
      return List.of(this.H, this.M, this.T, this.X);
   }

   public List<p<?>> W() {
      return List.of(this.W, this.z, this.J, this.V, this.P, this.c, this.D, this.B, this.k, this.N, this.i, this.r);
   }

   private boolean n(BlockPos var1, Item var2) {
      return rj.T(var1, var2, this.T.getValue(), this.b()) != null;
   }

   public static void O(JsonObject var0) {
      boolean var1 = v4.d;
      JsonObject var10000 = var0;
      if (!var1) {
         if (var0.has(c(-5600, -20885))) {
            return;
         }

         z(var0, c(-5582, -6871), 6.0, 3.0);
         z(var0, c(-5631, 17413), 6.0, 3.0);
         var10000 = var0;
      }

      z(var10000, c(-5629, 31712), 180.0, 270.0);
   }

   private static void z(JsonObject var0, String var1, double var2, double var4) {
      boolean var10000 = v4.d;
      JsonElement var7 = var0.get(var1);
      boolean var6 = var10000;
      JsonElement var8 = var7;
      if (!var6) {
         if (var7 == null) {
            return;
         }

         var8 = var7;
      }

      if (!var6) {
         if (!var8.isJsonPrimitive()) {
            return;
         }

         var8 = var7;
      }

      if (!var6) {
         if (!var8.getAsJsonPrimitive().isNumber()) {
            return;
         }

         var8 = var7;
      }

      if (Math.abs(var8.getAsDouble() - var2) < 1.0E-9) {
         var0.addProperty(var1, var4);
      }
   }

   public static vb p$vb() {
      return q;
   }

   // $VF: Could not properly define all variable types!
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public Item k() {
      boolean var1;
      int var4;
      boolean var10000 = v4.d;
      String var2 = this.M.getValue();
      var1 = var10000;
      byte var3 = -1;
      var4 = var2.hashCode();
      label77:
      if (!var1) {
         switch (var4) {
            case -500287549:
               var4 = (var2.equals(c(-5587, 30039)) ? 1 : 0);
               if (var1) {
                  break label77;
               }

               if (var4 == 0) {
                  break;
               }

               var3 = 0;
               if (!var1) {
                  break;
               }
            case -926464151:
               var4 = (var2.equals(c(-5589, -25563)) ? 1 : 0);
               if (var1) {
                  break label77;
               }

               if (var4 == 0) {
                  break;
               }

               var3 = 1;
               if (!var1) {
                  break;
               }
            case 80218181:
               var4 = (var2.equals(c(-5579, -23519)) ? 1 : 0);
               if (var1) {
                  break label77;
               }

               if (var4 == 0) {
                  break;
               }

               var3 = 2;
               if (!var1) {
                  break;
               }
            case 656441272:
               var4 = (var2.equals(c(-5626, 22390)) ? 1 : 0);
               if (var1) {
                  break label77;
               }

               if (var4 == 0) {
                  break;
               }

               var3 = 3;
               if (!var1) {
                  break;
               }
            case -351954974:
               var4 = (var2.equals(c(-5620, 5938)) ? 1 : 0);
               if (var1) {
                  break label77;
               }

               if (var4 != 0) {
                  var3 = 4;
               }
         }

         var4 = var3;
      }
      return switch (var4) {
         case 0 -> Items.CRYING_OBSIDIAN;
         case 1 -> Items.ENDER_CHEST;
         case 2 -> Items.STONE;
         case 3 -> Items.OAK_PLANKS;
         case 4 -> {
            if (mc.player == null) {
               yield Items.AIR;
            }

            Item var5 = mc.player.getMainHandItem().getItem();
            if (var5 instanceof BlockItem) {
               yield var5;
            }

            yield Items.AIR;
         }
         default -> Items.OBSIDIAN;
      };
   }

   public List<BlockPos> c(Player var1) {

      boolean var2;
      vb var4;
      label61: {
         label60: {
            var2 = v4.d;
            Object var10000 = var1;
            if (!var2) {
               if (var1 != mc.player) {
                  break label60;
               }

               var4 = this;
               if (var2) {
                  break label61;
               }

               var10000 = this.r.getValue();
            }

            if ((Boolean)var10000 && var1.onGround()) {
               return List.of();
            }
         }

         var4 = this;
      }

      uy var3 = var4.b$uy();
      uy var5 = var3;
      if (!var2) {
         if (var3 == null) {
            return List.of();
         }

         var5 = var3;
      }

      double var6;
      Vec3 var10002;
      String var10003;
      label50: {
         var10002 = mc.player.getEyePosition();
         var10003 = this.X.getValue();
         Object var10004 = this;
         if (!var2) {
            if (!this.k.getValue()) {
               var6 = 0.0;
               break label50;
            }

            var10004 = this.N.getValue();
         }

         var6 = (Double)var10004;
      }

      Object var10005 = this.k;
      if (!var2) {
         if (!this.k.getValue()) {
            return var5.positions(var1, var10002, var10003, var6, false);
         }

         var10005 = this.i.getValue();
      }

      boolean var7 = (Boolean)var10005;
      if (var2) {
         return var5.positions(var1, var10002, var10003, var6, var7);
      } else {
         return var7 ? var5.positions(var1, var10002, var10003, var6, true) : var5.positions(var1, var10002, var10003, var6, false);
      }
   }

   private boolean o(uy var1, Player var2, BlockPos var3) {
      boolean var10000 = v4.d;
      List var5 = this.c(var2);
      boolean var4 = var10000;
      var10000 = var5.contains(var3);
      if (!var4) {
         if (!var10000) {
            uy var7 = var1;
            if (!var4) {
               if (!var1.openRoof(var5, this.X.getValue())) {
                  return false;
               }

               var7 = var1;
            }

            var10000 = var7.roofSupports(var5, mc.player.getEyePosition()).contains(var3);
            if (var4) {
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

   @Override
   public void onTick() {
      com.larpclient.module.vb var24 = null;
      java.lang.Object var34 = null;
      java.lang.Object var35 = null;
      net.minecraft.core.BlockPos var37 = null;
      java.util.List var39 = null;
      java.util.List var42 = null;
      boolean var43 = false;
      boolean var10000 = v4.d;
      this.E.select(null);
      this.E.plan(List.of());
      boolean var1 = var10000;
      rj.A(this);
      uy var2 = this.b$uy();
      uy var23 = var2;
      if (!var1) {
         if (var2 == null) {
            this.z();
            this.c(c(-5602, -6930));
            return;
         }

         var23 = var2;
      }

      label369: {
         label373: {
            if (!var1) {
               if (var23 == this.f) {
                  break label369;
               }

               var24 = this;
               if (var1) {
                  break label373;
               }

               var23 = this.f;
            }

            if (var23 != null) {
               this.z();
            }

            var24 = this;
         }

         var24.f = var2;
      }

      vb var25 = this;
      if (!var1) {
         if (!this.T()) {
            var2.clear();
            return;
         }

         var25 = this;
      }

      label375: {
         label376: {
            label356: {
               label377: {
                  label354:
                  if (!var1) {
                     if (var25.b()) {
                        var25 = qe.E();
                        if (var1) {
                           break label354;
                        }

                        if (var25 != qe.i.K) {
                           var25 = qe.E();
                           if (var1) {
                              break label354;
                           }

                           if (var25 != qe.i.O) {
                              var2.clear();
                              this.c(c(-5577, -24007));
                              return;
                           }
                        }
                     }

                     var25 = this;
                     if (var1) {
                        break label377;
                     }

                     var25 = (vb)this.g;
                  }

                  if (var25 == mc.level) {
                     var25 = this;
                     if (var1) {
                        break label377;
                     }

                     if (this.R == mc.player) {
                        var25 = this;
                        if (var1) {
                           break label376;
                        }

                        if (this.G == null) {
                           break label356;
                        }

                        var25 = this;
                        if (var1) {
                           break label376;
                        }

                        if (!(this.G.distanceToSqr(mc.player.position()) > 64.0)) {
                           break label356;
                        }
                     }
                  }

                  var25 = this;
               }

               var25.z();
            }

            this.g = mc.level;
            this.R = mc.player;
            var25 = this;
            if (var1) {
               break label375;
            }

            this.G = mc.player.position();
            var25 = this;
         }

         if (!var25.T(this.s)) {
            this.s = this.f();
            var2.clear();
         }

         var25 = this;
      }

      if (!var1) {
         if (var25.s == null) {
            this.c(c(-5615, -25805));
            return;
         }

         var25 = this;
      }

      Item var3 = var25.k();
      if (!var1) {
         if (var3 != Items.AIR && rj.g(var3, this.J.getValue()) != -1) {
            List var4;
            ArrayList var5;
            label381: {
               var4 = this.c(this.s);
               var5 = new ArrayList(var4);
               boolean var29 = var2.openRoof(var4, this.X.getValue());
               if (!var1) {
                  if (var29) {
                     var5.addAll(var2.roofSupports(var4, mc.player.getEyePosition()));
                  }

                  var25 = this;
                  if (var1) {
                     break label381;
                  }

                  var29 = this.E.enabled();
               }

               if (var29) {
                  this.E.plan(var5.stream().filter(rj::K).toList());
               }

               var25 = this;
            }

            label383: {
               if (!var1) {
                  if (var25.F == null) {
                     break label383;
                  }

                  var25 = this;
               }

               int var31 = (rj.K(var25.F) ? 1 : 0);
               if (!var1) {
                  if (var31 == 0) {
                     this.F = null;
                     if (!var1) {
                        break label383;
                     }
                  }

                  var31 = mc.player.tickCount - this.l;
               }

               if (var31 < 10) {
                  this.E.select(this.F);
                  this.c(c(-5581, 9339));
                  return;
               }

               this.F = null;
               var2.clearPreview();
               this.c(c(-5621, 5364));
            }

            List var6 = var5.stream().filter(var1x -> {
               boolean var2x = v4.d;
               BlockPos var10000x = var1x;
               if (!var2x) {
                  if (!rj.K(var1x)) {
                     return false;
                  }

                  var10000x = var1x;
               }

               boolean var3x = rj.k(var10000x, var3);
               return var2x ? var3x : var3x;
            }).toList();
            rj.b[] var7 = new rj.b[1];
            Function var8 = var4x -> {
               boolean var5x = v4.d;
               if (!this.b()) {
                  return null;
               }

               rj.b[] var10000x = var7;
               if (!var5x) {
                  if (var7[0] == null) {
                     var7[0] = rj.n(this, var6, var3, this.J.getValue());
                  }

                  var10000x = var7;
               }

               return var10000x[0].p(var4x);
            };
            BlockPos var9 = var2.selection();
            BlockPos var10 = null;
            BlockPos var11 = null;
            BlockPos var32 = var9;
            if (!var1) {
               label283:
               if (var9 != null) {
                  label294: {
                     label385: {
                        boolean var33 = var5.contains(var9);
                        if (!var1) {
                           if (!var33) {
                              break label294;
                           }

                           var34 = this;
                           if (var1) {
                              break label385;
                           }

                           var33 = this.n(var9, var3);
                        }

                        if (!var33) {
                           break label294;
                        }

                        var34 = var8.apply(var9);
                     }

                     if (var34 == null) {
                        break label283;
                     }
                  }

                  var9 = null;
               }

               var32 = var9;
            }

            label279: {
               label397: {
                  if (var32 == null) {
                     for (BlockPos var13 : var5) {
                        var35 = this;
                        if (var1) {
                           break label397;
                        }

                        if (!var1) {
                           if (!this.n(var13, var3)) {
                              continue;
                           }

                           var35 = var8.apply(var13);
                        }

                        BlockPos var14 = (BlockPos)var35;
                        BlockPos var36 = var14;
                        if (!var1) {
                           if (var14 == null) {
                              var9 = var13;
                              if (!var1) {
                                 break;
                              }
                           }

                           var36 = var10;
                        }

                        label269: {
                           if (!var1) {
                              if (var36 != null) {
                                 break label269;
                              }

                              var10 = var13;
                              var36 = var14;
                           }

                           var11 = var36;
                        }

                        if (var1) {
                           break;
                        }
                     }
                  }

                  var37 = var9;
                  label249:
                  if (!var1) {
                     if (var9 == null) {
                        var37 = var10;
                        if (var1) {
                           break label249;
                        }

                        if (var10 != null && this.n(var11, var3)) {
                           var9 = var10;
                        }
                     }

                     var37 = var9;
                  }

                  if (var1) {
                     break label279;
                  }

                  if (var37 == null) {
                     var37 = var10;
                     if (var1) {
                        break label279;
                     }

                     if (var10 != null) {
                        var2.clear();
                        var25 = this;
                        if (!var1) {
                           this.E.select(var11);
                           if (!var11.equals(this.u)) {
                              this.u = var11;
                              gw.C(this.getName(), c(-5610, 4505), var10.toShortString(), var11.toShortString());
                           }

                           var25 = this;
                        }

                        var25.c(c(-5624, -646));
                        return;
                     }
                  }

                  var35 = this;
               }

               ((vb)var35).u = null;
               var37 = var9;
            }

            if (!var1) {
               if (var37 != null) {
                  this.d = false;
               }

               var37 = var9;
            }

            if (!var1) {
               if (var37 == null) {
                  List var19;
                  label230: {
                     var2.clear();
                     boolean var17 = var4.stream().anyMatch(var1x -> {
                        boolean var2x = v4.d;
                        BlockPos var10000x = var1x;
                        if (!var2x) {
                           if (!rj.K(var1x)) {
                              return false;
                           }

                           var10000x = var1x;
                        }

                        boolean var3x = rj.k(var10000x, var3);
                        return var2x ? var3x : !var3x;
                     });
                     var19 = var4.stream().filter(var6::contains).toList();
                     if (!var1) {
                        if (var17) {
                           var39 = var19;
                           if (var1) {
                              break label230;
                           }

                           if (var19.isEmpty()) {
                              var25 = this;
                              if (!var1) {
                                 if (!this.d) {
                                    this.d = true;
                                    gw.C(this.getName(), c(-5574, -11137), this.s.getScoreboardName());
                                 }

                                 var25 = this;
                              }

                              var25.c(c(-5609, 14115));
                              return;
                           }
                        }

                        this.d = false;
                     }

                     var39 = var4;
                  }

                  boolean var21;
                  label222: {
                     label391: {
                        label392: {
                           var21 = var39.stream().noneMatch(rj::K);
                           boolean var41 = this.X.b(c(-5623, -3535));
                           if (!var1) {
                              if (var41) {
                                 break label391;
                              }

                              var42 = var19;
                              if (var1) {
                                 break label392;
                              }

                              var41 = var19.isEmpty();
                           }

                           if (var41) {
                              break label391;
                           }

                           var42 = var19;
                        }

                        var43 = var42.stream().allMatch(var1x -> {
                           boolean var2x = v4.d;
                           int var10000x = var1x.getY();
                           if (!var2x) {
                              var10000x = var10000x == var4.stream().mapToInt(Vec3i::getY).max().orElse(0) ? 1 : 0;
                           }

                           return (boolean)(var10000x != 0);
                        });
                        if (var1) {
                           break label222;
                        }

                        if (var43) {
                           var43 = true;
                           break label222;
                        }
                     }

                     var43 = false;
                  }

                  String var44;
                  label205: {
                     boolean var22 = var43;
                     boolean var10001 = var21;
                     if (!var1) {
                        if (var21) {
                           var44 = c(-5611, 22686);
                           break label205;
                        }

                        var10001 = var22;
                     }

                     var44 = var10001 ? c(-5598, 961) : c(-5617, 22642);
                  }

                  this.c(var44);
                  return;
               }

               var37 = var9;
            }

            BlockPos var16 = var37;
            Player var18 = this.s;
            var2.select(var16, var18, var3, mc.player.tickCount);
            this.E.select(var16);
            BlockHitResult var20 = rj.T(var16, var3, this.T.getValue(), this.b());
            if (!var1) {
               if (var20 != null) {
                  boolean var15 = rj.C(this, var16, var3, this.T.getValue(), this.b(), this.J.getValue(), () -> {
                     boolean var5x = v4.d;
                     vb var10000x = this;
                     if (!var5x) {
                        if (!this.T()) {
                           return false;
                        }

                        var10000x = this;
                     }

                     if (!var5x) {
                        if (var10000x.s != var18) {
                           return false;
                        }

                        var10000x = this;
                     }

                     if (!var5x) {
                        if (!var10000x.T(var18)) {
                           return false;
                        }

                        var10000x = this;
                     }

                     if (!var5x) {
                        if (var10000x.k() != var3) {
                           return false;
                        }

                        var10000x = this;
                     }

                     boolean var6x = var10000x.o(var2, var18, var16);
                     return var5x ? var6x : var6x;
                  }, () -> {
                     boolean var2x;
                     int var6x;
                     label43: {
                        label46: {
                           boolean var10000x = v4.d;
                           float[] var3x = h_.J(mc.player.getEyePosition(), var20.getLocation());
                           var2x = var10000x;
                           float var5x = Mth.wrapDegrees(var3x[0] - mc.player.getYRot());
                           if (!var2x) {
                              if (!(Math.abs(var5x) < 2.0F)) {
                                 break label46;
                              }

                              var5x = Math.abs(var3x[1] - mc.player.getXRot());
                           }

                           float var9x;
                           var6x = (var9x = var5x - 2.0F) == 0.0F ? 0 : (var9x < 0.0F ? -1 : 1);
                           if (var2x) {
                              break label43;
                           }

                           if (var6x < 0) {
                              var6x = 1;
                              break label43;
                           }
                        }

                        var6x = 0;
                     }

                     int var4x = var6x;
                     vb var7x = this;
                     if (!var2x) {
                        if (this.b() && qe.E() != qe.i.O) {
                           return false;
                        }

                        var7x = this;
                     }

                     boolean var8x = var7x.S(mc.player.tickCount, this.X(), (boolean)(var4x != 0));
                     return var2x ? var8x : var8x;
                  }, var3x -> {
                     label16: {
                        boolean var4x = v4.d;
                        vb var10000x = this;
                        if (!var4x) {
                           this.p(var3x);
                           if (!var3x) {
                              break label16;
                           }

                           this.F = var16;
                           var10000x = this;
                        }

                        var10000x.l = mc.player.tickCount;
                        if (!var4x) {
                           return;
                        }
                     }

                     var2.clearPreview();
                  });
                  if (var15) {
                     this.c(c(-5597, 29474));
                  }

                  return;
               }

               var2.clearPreview();
            }

            return;
         }

         var2.clear();
         this.c(c(-5571, -30810));
      }
   }

   private uy b$uy() {
      boolean var1 = v4.d;
      if (!O) {
         vb var3 = this;
         if (!var1) {
            if (this.w == null) {
               this.w = new bv();
            }

            var3 = this;
         }

         return var3.w;
      } else {
         Object var10000 = y;
         if (!var1) {
            if (y == null) {
               return null;
            }

            var10000 = y.get();
         }

         return (uy)var10000;
      }
   }

   private uy L() {
      boolean var1 = v4.d;
      uy var2;
      if (O) {
         var2 = a;
         if (!var1) {
            if (a == null) {
               return null;
            }

            var2 = a.get();
         }

         var2 = var2;
      } else {
         var2 = this.w;
      }

      return var2;
   }

   public static void d(Supplier<uy> var0, Supplier<uy> var1) {
      if (!O) {
         throw new IllegalStateException(c(-5591, -28482));
      }

      y = Objects.requireNonNull(var0);
      a = Objects.requireNonNull(var1);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String c(int var0, int var1) { return ""; }
}
