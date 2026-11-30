package com.larpclient.module;

import com.larpclient.ah;
import com.larpclient.gw;
import com.larpclient.ha;
import com.larpclient.k8;
import com.larpclient.kc;
import com.larpclient.mk;
import com.larpclient.sd;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.dimension.DimensionType.Skybox;
import net.minecraft.world.level.levelgen.Heightmap.Types;
import net.minecraft.world.phys.Vec3;

public final class wh extends Module implements ah {
   private static wh J;
   public final i C = this.addSetting(new i("Style", "Local celestial atmosphere", "Meteor Shower", "Meteor Shower", "Stardust", "Astral Rain", "Glowing Snow"));
   public final z N = this.A("Density", "Emission strength within the weather budget", 1.0, 0.1, 4.0, 0.1);
   public final z u = this.A("Speed", "Flight and floating motion", 1.0, 0.0, 3.0, 0.1);
   public final z o = this.A("Size", "Meteor cores, dust, droplets and snowflakes", 1.0, 0.4, 2.5, 0.1);
   public final com.larpclient.module.q P = this.addSetting(new com.larpclient.module.q("Theme Colors", "Use the current theme palette", true));
   public final f k = this.addSetting(new f("Color", "Celestial cores and dust", -2561281));
   public final f r = this.addSetting(new f("Secondary Color", "Celestial tails and contact glow", -6059009));
   public final com.larpclient.module.q D = this.addSetting(new com.larpclient.module.q("Bloom", "Use shared world glow", true));
   public final z X = this.A("Radius", "World-space emission region in blocks", 28.0, 8.0, 48.0, 1.0);
   public final z s = this.A("Wind Strength", "Coherent horizontal drift", 0.8, 0.0, 6.0, 0.1);
   public final com.larpclient.module.q c = this.addSetting(new com.larpclient.module.q("Surface Impacts", "Selected nearby flights contact actual block surfaces", true));
   public final z h = this.A("Render Distance", "Fade celestial weather beyond this distance", 80.0, 24.0, 128.0, 4.0);
   public final i O = this.addSetting(new i("Dimension Filter", "Choose where local weather appears", "Overworld", "Overworld", "All"));
   public final i G = this.addSetting(new i("Indoors", "Fade weather when the camera is sheltered", "Fade", "Fade", "Allow"));
   private final kc.b q = this::F;
   private final kc p = new kc();
   private Object f;
   private Object V;
   private Vec3 K;
   private int n;
   private boolean Q;
   private boolean a;
   private static  String[] b;
   private static  String[] d;

   public wh() {
      super("Celestial Weather", "Adds meteor showers, stardust and glowing rain and snow", Category.VISUALS, -1);
      J = this;
      this.k.N(() -> {
         boolean var1 = wm.h;
         boolean var10000 = this.P.getValue();
         if (!var1) {
            var10000 = !var10000;
         }

         return var10000;
      });
      this.r.N(() -> {
         boolean var1 = wm.h;
         boolean var10000 = this.P.getValue();
         if (!var1) {
            var10000 = !var10000;
         }

         return var10000;
      });
      this.c.N(() -> {
         boolean var1 = wm.h;
         i var10000 = this.C;
         if (!var1) {
            if (this.C.b("Stardust")) {
               return false;
            }

            var10000 = this.C;
         }

         boolean var2 = var10000.b("Glowing Snow");
         return var1 ? var2 : !var2;
      });
      this.G.N(() -> {
         boolean var1 = wm.h;
         boolean var10000 = this.C.b("Glowing Snow");
         if (!var1) {
            var10000 = !var10000;
         }

         return var10000;
      });
      this.C.h(var1 -> this.clear());
      this.O.h(var1 -> this.clear());
   }

   private z A(String var1, String var2, double var3, double var5, double var7, double var9) {
      return this.addSetting(new z(var1, var2, var3, var5, var7, var9));
   }

   public List<p<?>> M() {
      return List.of(this.C, this.N, this.u, this.o);
   }

   public List<p<?>> o() {
      return List.of(this.P, this.k, this.r, this.D);
   }

   public List<p<?>> I() {
      return List.of(this.X, this.s, this.c, this.h, this.O, this.G);
   }

   public static wh l() {
      return J;
   }

   public kc z() {
      return this.p;
   }

   public kc.p v() {
      kc.o var3;
      label39: {
         boolean var1 = wm.h;
         i var10000 = this.C;
         String var10001 = "Stardust";
         if (!var1) {
            if (var10000.b(var10001)) {
               var3 = kc.o.L;
               break label39;
            }

            var10000 = this.C;
            var10001 = "Astral Rain";
         }

         if (!var1) {
            if (var10000.b(var10001)) {
               var3 = kc.o.I;
               break label39;
            }

            var10000 = this.C;
            var10001 = "Glowing Snow";
         }

         var3 = var10000.b(var10001) ? kc.o.O : kc.o.r;
      }

      kc.o var2 = var3;
      return new kc.p(
         var2,
         this.N.getValue(),
         this.X.getValue(),
         this.u.getValue(),
         this.o.getValue(),
         this.s.getValue(),
         this.h.getValue(),
         this.P.getValue() ? mk.W : this.k.getValue(),
         this.P.getValue() ? mk.x : this.r.getValue(),
         this.D.getValue(),
         this.c.getValue(),
         k8.h(256)
      );
   }

   @Override
   public String effectName() {
      return "Celestial Weather";
   }

   @Override
   public void tick(Minecraft var1) {
      boolean var11 = false;
      com.larpclient.kc var13 = null;
      boolean var2 = wm.h;
      wh var10000 = this;
      if (!var2) {
         label142:
         if (this.isRuntimeActive()) {
            Minecraft var6 = var1;
            if (!var2) {
               if (var1.level == null) {
                  break label142;
               }

               var6 = var1;
            }

            if (!var2) {
               if (var6.player == null) {
                  break label142;
               }

               var6 = var1;
            }

            boolean var7 = var6.player.isAlive();
            if (!var2) {
               if (!var7) {
                  break label142;
               }

               this.a = var1.isPaused();
               var7 = this.a;
            }

            if (var7) {
               return;
            }

            Vec3 var3;
            label123: {
               label122: {
                  label121: {
                     var3 = var1.gameRenderer.mainCamera().position();
                     if (!var2) {
                        if (this.f == var1.level) {
                           var10000 = this;
                           if (var2) {
                              break label121;
                           }

                           if (this.V == var1.player) {
                              var10000 = this;
                              if (var2) {
                                 break label123;
                              }

                              if (this.K == null) {
                                 break label122;
                              }

                              var10000 = this;
                              if (var2) {
                                 break label123;
                              }

                              if (!(this.K.distanceToSqr(var3) > 4096.0)) {
                                 break label122;
                              }
                           }
                        }

                        this.clear();
                        this.f = var1.level;
                        this.V = var1.player;
                     }

                     var10000 = this;
                  }

                  gw.a(var10000.effectName(), "World field initialized; style={}; max flights={}; max sprites={}; max terrain queries/tick={}", this.C.getValue(), 256, 1024, 4);
               }

               this.K = var3;
               var10000 = this;
            }

            if (!var2) {
               if (var10000.O.b("Overworld") && var1.level.dimensionType().skybox() != Skybox.OVERWORLD) {
                  this.p.o();
                  return;
               }

               var10000 = this;
            }

            if (!var2) {
               int var10 = var10000.n;
               var10000.n += 1;
               if (var10 % 5 == 0) {
                  BlockPos var4 = BlockPos.containing(var3);
                  var11 = this.G.b("Allow");
                  label98:
                  if (!var2) {
                     if (!var11) {
                        var11 = this.C.b("Glowing Snow");
                        if (var2) {
                           break label98;
                        }

                        label86:
                        if (!var11) {
                           label152: {
                              Minecraft var12 = var1;
                              if (!var2) {
                                 if (!var1.level.hasChunkAt(var4)) {
                                    break label152;
                                 }

                                 var12 = var1;
                              }

                              var11 = var12.level.canSeeSky(var4);
                              if (var2) {
                                 break label98;
                              }

                              if (var11) {
                                 break label86;
                              }
                           }

                           var11 = false;
                           break label98;
                        }
                     }

                     var11 = true;
                  }

                  boolean var5 = var11;
                  if (var5 != this.Q) {
                     gw.a(this.effectName(), "Exposure changed: {}; doorway fade active", var5 ? "outdoors" : "sheltered");
                  }

                  this.Q = var5;
               }

               var10000 = this;
            }

            kc.p var14;
            kc.b var15;
            boolean var10003;
            ha.s var10004;
            label76: {
               var13 = var10000.p;
               var14 = this.v();
               var10003 = this.Q;
               var10004 = (var1x, var2x) -> ha.t(var1.level, var1x, var2x);
               wh var10005 = this;
               if (!var2) {
                  if (!this.C.b("Glowing Snow")) {
                     var15 = null;
                     break label76;
                  }

                  var10005 = this;
               }

               var15 = var10005.q;
            }

            var13.L(var3, var14, var10003, var10004, var15);
            return;
         }

         var10000 = this;
      }

      var10000.clear();
   }

   private double F(int var1, int var2) {
      boolean var10000 = wm.h;
      ClientLevel var4 = Minecraft.getInstance().level;
      boolean var3 = var10000;
      ClientLevel var5 = var4;
      if (!var3) {
         if (var4 == null) {
            return Double.NaN;
         }

         var5 = var4;
      }

      if (!var3) {
         if (!var5.hasChunk(var1 >> 4, var2 >> 4)) {
            return Double.NaN;
         }

         var5 = var4;
      }

      return var5.getHeight(Types.MOTION_BLOCKING, var1, var2);
   }

   @Override
   public void prepare(float var1, CameraRenderState var2) {
      boolean var3 = wm.h;
      wh var10000 = this;
      if (!var3) {
         if (!this.isRuntimeActive()) {
            this.p.o();
            return;
         }

         var10000 = this;
      }

      var10000.p.v(var2.pos, this.a ? 1.0F : var1, var2.cullFrustum);
   }

   @Override
   public void render(sd var1, boolean var2) {
      this.p.o(var1, var2);
   }

   @Override
   public boolean glowing() {
      return this.p.W();
   }

   @Override
   public boolean soft() {
      return this.p.N();
   }

   @Override
   public void clear() {
      this.p.o();
      this.f = this.V = null;
      this.K = null;
      this.n = 0;
      this.Q = this.a = false;
   }

   @Override
   public void onEnable() {
      this.clear();
      gw.C(this.effectName(), "Enabled {}; isolated weather pool; terrain queries capped at {}/tick", this.C.getValue(), 4);
   }

   @Override
   public void onDisable() {
      this.clear();
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }
}
