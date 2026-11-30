package com.larpclient.module;

import com.larpclient.gu;
import com.larpclient.gw;
import com.larpclient.hp;
import com.larpclient.k9;
import com.larpclient.kq;
import com.larpclient.ml;
import com.larpclient.q_;
import java.util.Arrays;
import java.util.EnumMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Avatar;
import net.minecraft.world.phys.Vec3;

public final class o_ extends Module {
   private static final int k = 3;
   private static final int z = 6;
   private static final float U = 0.5F;
   private static final int e = 4849664;
   private static final float o = 0.62F;
   private static final float p = 0.1F;
   private static o_ c;
   public final h f = this.addSetting(new h("Hit Key", "Press to take a hit; hold it to keep drawing and blow a bigger cloud", 72));
   public final com.larpclient.module.i M = this.addSetting(new com.larpclient.module.i("Model", "What you smoke: a rolled yart with a glowing ember, or a box-mod vape that blows big clouds", ml.m.u, ml.e()));
   public final com.larpclient.module.q H = this.addSetting(new com.larpclient.module.q("Lung Collapse", "Hit it too hard and your lung collapses: you cough, the screen goes dark red and you wait it out", true));
   private final Map<ml, kq.e> t = new EnumMap<>(ml.class);
   private final o_.f u = new o_.f();
   private ml B;
   private k9 J;
   private kq.y g;
   private int L;
   private int Y;
   private int S = -1;
   private boolean x;
   private boolean d;
   private boolean n;
   private Object C;
   private Object D;
   private static  String[] a;
   private static  String[] b;

   public o_() {
      super("Yart", "Press a key to hit a yart or a vape and blow out real smoke, even while you move", Category.RENDER, -1);
      c = this;
      this.H.h(var1 -> {
         if (!var1) {
            this.g();
         }

         gw.C("Yart", "Lung Collapse {}", var1 ? "on" : "off");
      });
      HudElementRegistry.addLast(Identifier.fromNamespaceAndPath(b(14219, 24893), "yart_lungs"), (var0, var1) -> {
         o_ var3 = c;
         boolean var2 = wm.h;
         o_ var10000 = var3;
         if (!var2) {
            if (var3 == null) {
               return;
            }

            var10000 = var3;
         }

         var10000.q(var0, var1.getGameTimeDeltaPartialTick(false));
      });
   }

   public static o_ F() {
      return c;
   }

   @Override
   public Set<y> getNetworkImpacts() {
      return Set.of(y.Z);
   }

   public int Q() {
      return this.f.getValue();
   }

   public boolean i() {
      boolean var1 = wm.h;
      o_ var10000 = this;
      if (!var1) {
         if (this.J == null) {
            return false;
         }

         var10000 = this;
      }

      return var1 ? var10000.x : !var10000.x;
   }

   public boolean O() {
      boolean var1 = wm.h;
      o_ var10000 = this;
      if (!var1) {
         if (!this.i()) {
            return false;
         }

         var10000 = this;
      }

      boolean var2 = var10000.g.b();
      return var1 ? var2 : var2;
   }

   public o_.f f() {
      return this.u;
   }

   @Override
   public void onEnable() {
      this.d = this.Z();
      gw.a("Yart", "Ready; hit key={}, model={}, lung collapse={}", this.f.getValue(), this.M.getValue(), this.H.getValue());
   }

   @Override
   public void onDisable() {
      this.x("module disabled");
      this.g();
   }

   @Override
   public void onTick() {
      o_ var5;
      boolean var10001;
      label42: {
         label44: {
            boolean var1;
            label45: {
               boolean var2;
               boolean var3;
               label39: {
                  boolean var10000 = wm.h;
                  var2 = this.Z();
                  var1 = var10000;
                  var3 = this.N();
                  if (!var1) {
                     if (var2) {
                        var5 = this;
                        if (var1) {
                           break label39;
                        }

                        if (!this.d && var3) {
                           this.M();
                        }
                     }

                     var5 = this;
                     var10001 = var2;
                     if (var1) {
                        break label45;
                     }

                     this.d = var2;
                  }

                  var5 = this;
               }

               if (!var2) {
                  break label44;
               }

               var10001 = var3;
            }

            if (var1) {
               break label42;
            }

            if (var10001) {
               var10001 = true;
               break label42;
            }
         }

         var10001 = false;
      }

      boolean var4 = var5.t(var10001);
      this.Q(var4);
   }

   private boolean N() {
      boolean var10000 = wm.h;
      Minecraft var2 = getMc();
      boolean var1 = var10000;
      Minecraft var3 = var2;
      if (!var1) {
         if (var2.gui.screen() != null) {
            return false;
         }

         var3 = var2;
      }

      if (!var1) {
         if (var3.gui.overlay() != null) {
            return false;
         }

         var3 = var2;
      }

      var10000 = var3.isWindowActive();
      return var1 ? var10000 : var10000;
   }

   private boolean Z() {
      boolean var10000 = wm.h;
      Minecraft var2 = getMc();
      boolean var1 = var10000;
      if (this.f.getValue() >= 0) {
         Minecraft var3 = var2;
         if (!var1) {
            if (var2.getWindow() == null) {
               return false;
            }

            var3 = var2;
         }

         var10000 = q_.i(var3.getWindow().handle(), this.f.getValue());
         if (var1) {
            return var10000;
         }

         if (var10000) {
            return true;
         }
      }

      return false;
   }

   public void M() {
      net.minecraft.client.player.LocalPlayer var13 = null;
      boolean var1 = wm.h;
      o_ var10000 = this;
      if (!var1) {
         if (!this.isRuntimeActive()) {
            return;
         }

         var10000 = this;
      }

      if (var10000.isInGame()) {
         Minecraft var2 = getMc();
         LocalPlayer var3 = var2.player;
         var10000 = this;
         if (!var1) {
            if (this.i()) {
               gw.a("Yart", "Hit ignored: one is already playing (tick {})", this.L);
               return;
            }

            var10000 = this;
         }

         if (!var1) {
            if (!var10000.u.s()) {
               label84: {
                  label83: {
                     x1 var10 = x1.h();
                     x1 var12 = var10;
                     if (!var1) {
                        if (var10 == null) {
                           break label83;
                        }

                        var12 = var10;
                     }

                     if (var12.V()) {
                        var13 = var3;
                        if (var1) {
                           break label84;
                        }

                        if (var3 != null) {
                           var13 = var3;
                           if (var1) {
                              break label84;
                           }

                           if (var3.isAlive()) {
                              var10.f("Yart hit");
                           }
                        }
                     }
                  }

                  var13 = var3;
               }

               String var5 = g(var13);
               String var14 = var5;
               if (!var1) {
                  if (var5 != null) {
                     gw.a("Yart", "Hit refused: {}", var5);
                     return;
                  }

                  var14 = this.M.getValue();
               }

               ml var6 = ml.U(var14);
               k9 var7 = com.larpclient.p.x(var6.N());
               Object var15 = var7;
               if (!var1) {
                  if (var7 == null) {
                     return;
                  }

                  var15 = this.t.computeIfAbsent(var6, var1x -> kq.e.W(var7, var1x));
               }

               kq.e var8 = (kq.e)var15;
               this.B = var6;
               this.J = var7;
               if (!var1) {
                  this.g = new kq.y(var8, var3.getX(), var3.getY(), var3.getZ());
                  if (this.Z()) {
                     this.g.V();
                  }

                  this.L = this.Y = 0;
                  this.x = false;
                  this.C = var3;
                  this.D = var2.level;
                  this.d(var3);
               }

               boolean var9 = var2.options.getCameraType().isFirstPerson();
               String var16 = "Yart";
               String var10001 = "Hit {} ({} view, moving={}, crouching={}, lungs {}%)";
               Object[] var10002 = new Object[5];
               Object[] var10003 = var10002;
               byte var10004 = 0;
               String var10005 = this.B.u;
               if (!var1) {
                  var10002[0] = this.B.u;
                  var10003 = var10002;
                  var10004 = 1;
                  var10005 = var9 ? "first-person" : "third-person";
               }

               var10003[var10004] = var10005;
               double var18;
               int var17 = (var18 = var3.getDeltaMovement().horizontalDistanceSqr() - 1.0E-4) == 0.0 ? 0 : (var18 < 0.0 ? -1 : 1);
               if (!var1) {
                  var17 = var17 > 0 ? 1 : 0;
               }

               var10002[2] = Boolean.valueOf((boolean)(var17 != 0));
               var10002[3] = var3.isCrouching();
               var10002[4] = Math.round(this.u.A() * 100.0F);
               gw.C(var16, var10001, var10002);
               return;
            }

            var10000 = this;
         }

         int var4 = (var10000.u.r() + 19) / 20;
         gw.a("Yart", "Hit refused: lung collapsed, {} ticks to recover", this.u.r());
         U("Lung collapsed", "Breathe. You can hit it again in " + var4 + "s", com.larpclient.t.c.m, 2000L);
      }
   }

   private static String g(LocalPlayer var0) {
      boolean var1 = wm.h;
      LocalPlayer var10000 = var0;
      if (!var1) {
         if (var0 == null) {
            return "no living player";
         }

         var10000 = var0;
      }

      if (!var1) {
         if (!var10000.isAlive()) {
            return "no living player";
         }

         var10000 = var0;
      }

      if (var10000.isSpectator()) {
         return "spectator";
      }

      x1 var2 = x1.h();
      x1 var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return K(var0);
         }

         var3 = var2;
      }

      return var3.K() ? "an emote is playing" : K(var0);
   }

   private static String K(LocalPlayer var0) {
      boolean var10000 = wm.h;
      String var2 = c(var0);
      boolean var1 = var10000;
      String var3 = var2;
      if (!var1) {
         if (var2 == null) {
            LocalPlayer var4 = var0;
            if (!var1) {
               if (!var0.isUsingItem()) {
                  return null;
               }

               var4 = var0;
            }

            if (var4.getUsedItemHand() == InteractionHand.MAIN_HAND) {
               return "using the main-hand item";
            }

            return null;
         }

         var3 = var2;
      }

      return var3;
   }

   private static String c(LocalPlayer var0) {
      boolean var1 = wm.h;
      LocalPlayer var10000 = var0;
      if (!var1) {
         if (var0.isSleeping()) {
            return "sleeping";
         }

         var10000 = var0;
      }

      if (!var1) {
         if (var10000.isVisuallySwimming()) {
            return "swimming";
         }

         var10000 = var0;
      }

      return var10000.isFallFlying() ? "gliding" : null;
   }

   private void d(LocalPlayer var1) {
      Vec3 var2 = var1.getDeltaMovement();
      this.g.f(this.L, var1.getX(), var1.getY(), var1.getZ(), var1.getYHeadRot(), var1.getScale(), var1.isCrouching(), var2.x, var2.y, var2.z);
   }

   public void E(String var1) {
      boolean var2 = wm.h;
      o_ var10000 = this;
      if (!var2) {
         if (this.J == null) {
            return;
         }

         var10000 = this;
      }

      if (!var2) {
         if (var10000.x) {
            return;
         }

         var10000 = this;
      }

      if (!var2) {
         if (var10000.g.b()) {
            this.g.j(this.L);
         }

         this.x = true;
         var10000 = this;
      }

      var10000.Y = 0;
      gw.C("Yart", "{} hit ended after {} ticks: {}", this.B.u, this.L, var1);
   }

   private void x(String var1) {
      o_ var10000;
      boolean var2 = wm.h;
      var10000 = this;
      label17:
      if (!var2) {
         if (this.J != null) {
            var10000 = this;
            if (var2) {
               break label17;
            }

            if (!this.x) {
               gw.C("Yart", "{} hit ended after {} ticks: {}", this.B.u, this.L, var1);
            }
         }

         this.J = null;
         this.B = null;
         this.g = null;
         this.x = false;
         var10000 = this;
      }

      var10000.C = this.D = null;
   }

   private void d(String var1) {
      this.g.j(this.L);
      if (this.g.T() > 0) {
         gw.C("Yart", "{} draw held {} extra ticks ({}): {}% bigger cloud, exhale {} ticks longer", this.B.u, this.g.T(), var1, Math.round(this.g.i() * 100.0F), this.g.W());
      }
   }

   private boolean t(boolean var1) {
      com.larpclient.module.o_ var8 = null;
      com.larpclient.module.o_ var9 = null;
      java.lang.String var14 = null;
      com.larpclient.module.o_ var15 = null;
      float var17 = 0;
      boolean var2 = wm.h;
      if (this.J == null) {
         return false;
      }

      Minecraft var3 = getMc();
      LocalPlayer var4 = var3.player;
      if (!var2) {
         label116:
         if (var4 != null && var4 == this.C && var3.level == this.D) {
            kq.y var12;
            label141: {
               label168: {
                  label152: {
                     boolean var10000 = var4.isAlive();
                     if (!var2) {
                        if (!var10000) {
                           break label116;
                        }

                        var8 = this;
                        if (var2) {
                           break label152;
                        }

                        var10000 = this.x;
                     }

                     if (var10000) {
                        int var10 = ++this.Y;
                        if (!var2) {
                           if (var10 >= 6) {
                              this.x("blend finished");
                           }

                           var10 = 0;
                        }

                        return (boolean)(var10 != 0);
                     }

                     var9 = this;
                     if (var2) {
                        break label168;
                     }

                     this.L++;
                     var8 = this;
                  }

                  label127:
                  if (var8.g.b()) {
                     boolean var11 = var1;
                     if (!var2) {
                        if (!var1) {
                           this.d("let go");
                           if (!var2) {
                              break label127;
                           }
                        }

                        var12 = this.g;
                        if (var2) {
                           break label141;
                        }

                        var11 = this.g.Y(this.L);
                     }

                     if (!var11) {
                        this.d("reached the 60 tick cap");
                     }
                  }

                  this.d(var4);
                  var9 = this;
               }

               var12 = var9.g;
            }

            float var5;
            label105: {
               label104: {
                  var5 = var12.Y((float)this.L);
                  x1 var6 = x1.h();
                  x1 var13 = var6;
                  if (!var2) {
                     if (var6 == null) {
                        break label104;
                     }

                     var13 = var6;
                  }

                  if (var13.K()) {
                     var14 = "an emote started";
                     break label105;
                  }
               }

               var14 = K(var4);
            }

            label96: {
               label156: {
                  label94: {
                     String var7 = var14;
                     if (!var2) {
                        if (var7 == null) {
                           break label94;
                        }

                        this.E(var7);
                     }

                     if (!var2) {
                        break label156;
                     }
                  }

                  var15 = this;
                  if (var2) {
                     break label96;
                  }

                  if (this.J.C((int)var5)) {
                     this.E("hit finished");
                  }
               }

               var15 = this;
            }

            label158: {
               byte var16 = (byte)(var15.x ? 1 : 0);
               if (!var2) {
                  if ((var15.x ? 1 : 0) != 0) {
                     return false;
                  }

                  var17 = var5;
                  if (var2) {
                     break label158;
                  }

                  float var19;
                  var16 = (byte)((var19 = var5 - 10.0F) == 0.0F ? 0 : (var19 < 0.0F ? -1 : 1));
               }

               if (var16 < 0) {
                  return false;
               }

               var17 = var5;
            }

            float var20;
            int var18 = (var20 = var17 - 27.0F) == 0.0F ? 0 : (var20 < 0.0F ? -1 : 1);
            if (var2) {
               return (boolean)(var18 != 0);
            }

            if (var18 < 0) {
               return true;
            }

            return false;
         }

         this.x("world or player changed");
      }

      return false;
   }

   private void Q(boolean var1) {
      boolean var2;
      boolean var5;
      label86: {
         label89: {
            var2 = wm.h;
            o_ var10002 = this;
            if (!var2) {
               if (this.J == null) {
                  break label89;
               }

               var10002 = this;
            }

            var5 = var10002.x;
            if (var2) {
               break label86;
            }

            if (!var10002.x) {
               var5 = true;
               break label86;
            }
         }

         var5 = false;
      }

      o_ var3;
      label95: {
         int var10000 = this.u.p(var1, var5, this.H.getValue()).ordinal();
         if (!var2) {
            switch (var10000) {
               case 0:
               default:
                  break;
               case 1:
                  gw.C("Yart", "Lungs at {}%: warned before a collapse", Math.round(this.u.A() * 100.0F));
                  U("Lungs burning", "Ease off or your lung collapses", com.larpclient.t.c.m, 3000L);
                  if (!var2) {
                     break;
                  }
               case 2:
                  this.r();
                  if (!var2) {
                     break;
                  }
               case 3:
                  gw.C("Yart", "Lung recovered; hits allowed again");
                  U("Lung recovered", "You can hit it again", com.larpclient.t.c.O, 2500L);
            }

            var3 = this;
            if (var2) {
               break label95;
            }

            var10000 = (this.n ? 1 : 0);
         }

         if (var10000 != 0) {
            var3 = this;
            label60:
            if (!var2) {
               if (this.J != null) {
                  var3 = this;
                  if (var2) {
                     break label60;
                  }

                  if (!this.x) {
                     var3 = this;
                     if (var2) {
                        break label60;
                     }

                     if (!(this.g.Y((float)this.L) >= 33.0F)) {
                        return;
                     }
                  }
               }

               this.n = false;
               var3 = this;
            }

            var3.S = 0;
            if (!var2) {
               return;
            }
         }

         var3 = this;
      }

      if (!var2) {
         if (var3.S < 0) {
            return;
         }

         var3 = this;
      }

      if (!var2) {
         if (++var3.S < 120) {
            return;
         }

         var3 = this;
      }

      var3.S = -1;
      gw.a("Yart", "Coughing fit over");
   }

   private void r() {
      boolean var1 = wm.h;
      String var2 = ml.U(this.M.getValue()).u.toLowerCase(Locale.ROOT);
      if (!var1) {
         if (this.i()) {
            o_ var10000 = this;
            if (!var1) {
               var2 = this.B.u.toLowerCase(Locale.ROOT);
               if (this.g.b()) {
                  this.d("lung collapsed");
               }

               var10000 = this;
            }

            var10000.g.Q();
         }

         this.n = true;
      }

      String var3;
      int var4;
      String var10001;
      Object[] var10002;
      label29: {
         var3 = "Yart";
         var10001 = "Lung collapsed on the {} (hit tick {}); hits refused for {} ticks";
         var10002 = new Object[]{var2, null, null};
         o_ var10005 = this;
         if (!var1) {
            if (!this.i()) {
               var4 = -1;
               break label29;
            }

            var10005 = this;
         }

         var4 = var10005.L;
      }

      var10002[1] = var4;
      var10002[2] = 300;
      gw.C(var3, var10001, var10002);
      U("Lung collapsed", "You hit the " + var2 + " too hard. Breathe for 15s", com.larpclient.t.c.w, 5000L);
   }

   private void g() {
      this.u.u();
      this.S = -1;
      this.n = false;
   }

   private static void U(String var0, String var1, com.larpclient.t.c var2, long var3) {
      boolean var5 = wm.h;
      com.larpclient.t var6 = com.larpclient.t.i();
      if (!var5) {
         if (var6 == null) {
            return;
         }

         var6.U(var0);
         var6.p(var0, var1, var2, var3);
      }
   }

   private float m(float var1) {
      float var2 = Math.min(1.0F, (this.L + (this.x ? 0.0F : var1)) / 3.0F);
      float var3 = this.x ? 1.0F - Math.min(1.0F, (this.Y + var1) / 6.0F) : 1.0F;
      float var4 = Math.min(var2, var3);
      return var4 * var4 * (3.0F - 2.0F * var4);
   }

   private float z(float var1) {
      return this.g.Y(this.L + (this.x ? 0.0F : var1));
   }

   private float Y(float var1) {
      boolean var2 = wm.h;
      o_ var10000 = this;
      if (!var2) {
         if (this.S < 0) {
            return 0.0F;
         }

         var10000 = this;
      }

      return r(var10000.S + var1);
   }

   public static float r(float var0) {
      boolean var1 = wm.h;
      float var10000 = var0;
      if (!var1) {
         label20:
         if (var0 >= 0.0F) {
            var10000 = var0;
            if (!var1) {
               if (!(var0 < 120.0F)) {
                  break label20;
               }

               var10000 = 7.0F;
            }

            float var2 = var10000;
            float var3 = var0 % var2;
            int var4 = (int)(var0 / var2);
            float var5 = (1.0F - (float)Math.exp(-var3 * 1.2F)) * (float)Math.exp(-var3 / 1.6F) * 2.66F;
            float var6 = 0.75F + 0.25F * (float)Math.sin(var4 * 2.3F);
            float var7 = 1.0F - R(72.0F, 120.0F, var0);
            return Math.min(1.0F, var5) * var6 * var7;
         }

         var10000 = 0.0F;
      }

      return var10000;
   }

   private static float R(float var0, float var1, float var2) {
      float var3 = Math.clamp((var2 - var0) / (var1 - var0), 0.0F, 1.0F);
      return var3 * var3 * (3.0F - 2.0F * var3);
   }

   private float B(float var1) {
      boolean var2 = wm.h;
      int var10000 = (this.u.s() ? 1 : 0);
      if (!var2) {
         if (var10000 == 0) {
            return 0.0F;
         }

         var10000 = 300 - this.u.r();
      }

      float var3 = var10000 + var1;
      float var4 = R(0.0F, 8.0F, var3) * (1.0F - R(150.0F, 300.0F, var3));
      return var4 * (0.6F + 0.4F * this.Y(var1));
   }

   private void q(GuiGraphicsExtractor var1, float var2) {
      boolean var3 = wm.h;
      o_ var10000 = this;
      if (!var3) {
         if (!this.isRuntimeActive()) {
            return;
         }

         var10000 = this;
      }

      if (!var3) {
         if (!var10000.isInGame()) {
            return;
         }

         var10000 = this;
      }

      float var4 = var10000.B(var2);
      if (!(var4 <= 0.005F)) {
         Minecraft var5 = getMc();
         if (!var3) {
            if (var5.gameRenderer.gameRenderState().guiRenderState.isHudHidden) {
               return;
            }

            var1 = gu.i(var1);
         }

         if (var1 != null) {
            int var6 = var5.getWindow().getGuiScaledWidth();
            int var7 = var5.getWindow().getGuiScaledHeight();
            var1.fill(0, 0, var6, var7, u(0.1F * var4));
            byte var8 = 12;
            int var9 = Math.max(1, Math.min(var6, var7) / 4 / var8);
            int var10 = 0;

            while (var10 < var8) {
               float var11 = 1.0F - (float)var10 / var8;
               int var12 = u(0.62F * var4 * var11 * var11);
               int var13 = var10 * var9;
               int var14 = var13 + var9;
               var1.fill(var13, var13, var6 - var13, var14, var12);
               var1.fill(var13, var7 - var14, var6 - var13, var7 - var13, var12);
               var1.fill(var13, var14, var14, var7 - var14, var12);
               var1.fill(var6 - var14, var14, var6 - var13, var7 - var14, var12);
               var10++;
               if (var3) {
                  break;
               }
            }
         }
      }
   }

   private static int u(float var0) {
      return Math.round(Math.clamp(var0, 0.0F, 1.0F) * 255.0F) << 24 | 4849664;
   }

   public static void T(Avatar var0, AvatarRenderState var1, float var2) {
      o_ var4 = c;
      boolean var3 = wm.h;
      o_ var10000 = var4;
      if (!var3) {
         if (var4 == null) {
            return;
         }

         var10000 = var4;
      }

      if (var10000.isRuntimeActive() && var0 == getMc().player) {
         hp var5 = (hp)var1;
         float[] var6 = var5.larp$emoteSample();
         int var7 = k9.l.i.ordinal() * 10 + 3;
         float var8 = var4.Y(var2);
         var10000 = var4;
         if (!var3) {
            if (var4.J == null) {
               if (!(var8 <= 0.0F) && c(getMc().player) == null) {
                  Arrays.fill(var6, Float.NaN);
                  var6[var7] = (float)Math.toRadians(var1.xRot) + 0.5F * var8;
                  var5.larp$setEmoteWeight(1.0F);
                  var5.larp$setEmoteProp(null, 0.0F);
                  return;
               }

               return;
            }

            var10000 = var4;
         }

         float var9 = var10000.m(var2);
         float var13 = var9;
         if (!var3) {
            if (var9 <= 0.0F) {
               return;
            }

            var13 = var4.z(var2);
         }

         float var10 = var13;
         int var11 = (int)Math.floor(var10);
         var4.J.J(var11, var10 - var11, var6);
         if (!var3) {
            if (var1.isCrouching) {
               var6[k9.l.i.ordinal() * 10 + 1] += 4.2F;
               var6[k9.l.p.ordinal() * 10 + 1] += 4.2F;
            }

            var6[var7] += 0.5F * var8;
            var5.larp$setEmoteWeight(var9);
            var5.larp$setEmoteProp(var4.B.T, var10);
            var1.bodyRot = var1.bodyRot + var9 * var1.yRot;
         }
      }
   }

   public static o_.c d(float var0) {
      o_ var2 = c;
      boolean var1 = wm.h;
      o_ var10000 = var2;
      if (!var1) {
         if (var2 == null) {
            return null;
         }

         var10000 = var2;
      }

      if (!var1) {
         if (var10000.J == null) {
            return null;
         }

         var10000 = var2;
      }

      if (!var1) {
         if (var10000.g == null) {
            return null;
         }

         var10000 = var2;
      }

      if (var10000.isRuntimeActive()) {
         LocalPlayer var3 = getMc().player;
         LocalPlayer var6 = var3;
         if (!var1) {
            if (var3 == null) {
               return null;
            }

            var6 = var3;
         }

         if (var6 == var2.C) {
            int var7;
            label40: {
               o_ var10001 = var2;
               if (!var1) {
                  if (!var2.x) {
                     var7 = 0;
                     break label40;
                  }

                  var10001 = var2;
               }

               var7 = var10001.Y;
            }

            float var4 = var2.L + var7 + var0;
            float var5 = Mth.rotLerp(var0, var3.yHeadRotO, var3.yHeadRot);
            return new o_.c(
               var2.g,
               var4,
               var2.x ? var2.L : Integer.MAX_VALUE,
               var2.x,
               var2.z(var0),
               var3.getPosition(var0),
               var5,
               var3.getScale(),
               var3.isCrouching() ? 0.37109375F * var3.getScale() : 0.0F,
               var2.m(var0)
            );
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   public static o_.i K(float var0) {
      float var7 = 0;
      o_ var2 = c;
      boolean var1 = wm.h;
      o_ var10000 = var2;
      if (!var1) {
         if (var2 == null) {
            return null;
         }

         var10000 = var2;
      }

      if (var10000.isRuntimeActive()) {
         LocalPlayer var3 = getMc().player;
         if (var3 == null) {
            return null;
         }

         float var4 = var2.Y(var0);
         if (var2.J != null && var3 == var2.C) {
            label38: {
               label52: {
                  var10000 = var2;
                  if (!var1) {
                     if (!var2.x) {
                        break label52;
                     }

                     var10000 = var2;
                  }

                  var7 = var10000.g.Y((float)var2.L);
                  if (var1) {
                     break label38;
                  }

                  if (var7 <= 58.0F) {
                     var7 = Math.min(1.0F, (var2.Y + var0) / 6.0F);
                     break label38;
                  }
               }

               var7 = 0.0F;
            }

            float var5 = var7;
            return new o_.i(var2.B, var2.z(var0), var5, var4);
         } else {
            return var4 > 0.0F ? new o_.i(null, 0.0F, 0.0F, var4) : null;
         }
      } else {
         return null;
      }
   }

   @Override
   public String getStatus() {
      java.lang.String var6 = null;
      java.lang.String var9 = null;
      boolean var1 = wm.h;
      o_ var10000 = this;
      if (!var1) {
         if (!this.isRuntimeActive()) {
            return "Idle";
         }

         var10000 = this;
      }

      if (!var1) {
         if (var10000.u.s()) {
            return "Lung collapsed, " + (this.u.r() + 19) / 20 + "s";
         }

         var10000 = this;
      }

      label69: {
         if (!var1) {
            if (var10000.B == null) {
               var6 = "";
               break label69;
            }

            var10000 = this;
         }

         var6 = var10000.B.u.toLowerCase(Locale.ROOT);
      }

      String var2 = var6;
      Object var7 = this;
      if (!var1) {
         if (this.O()) {
            return "Drawing on the " + var2;
         }

         var7 = this;
      }

      if (!var1) {
         if (((o_)var7).i()) {
            return "Hitting the " + var2;
         }

         var7 = this.f.getValue();
      }

      label60: {
         int var3 = (Integer)var7;
         int var8 = var3;
         if (!var1) {
            if (var3 < 0) {
               var9 = "Hit key unbound";
               break label60;
            }

            var8 = var3;
         }

         var9 = "Press " + q_.R(var8);
      }

      String var4 = var9;
      int var5 = Math.round(this.u.A() * 100.0F);
      int var10 = this.H.getValue();
      if (!var1) {
         if (var10 == 0) {
            return var4;
         }

         var10 = var5;
      }

      return var10 >= 5 ? var4 + ", lungs " + var5 + "%" : var4;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }

   public record c(kq.y track, float age, int lastEmission, boolean stopping, float pose, Vec3 feet, float facing, float scale, float drop, float weight) {
   }

   public static final class f {
      public static final float r = 200.0F;
      public static final float s = 0.5F;
      public static final int A = 300;
      public static final int Q = 120;
      public static final float g = 0.75F;
      public static final float k = 0.5F;
      private float a;
      private int J;
      private boolean c;

      public o_.f.o p(boolean var1, boolean var2, boolean var3) {
      com.larpclient.module.o_.f var7 = null;
      com.larpclient.module.o_.f var5 = null;
         boolean var4 = wm.h;
         int var10000 = this.J;
         if (!var4) {
            if (this.J > 0) {
               o_.f var8 = this;
               if (!var4) {
                  if (--this.J > 0) {
                     return o_.f.o.P;
                  }

                  this.a = 0.0F;
                  var8 = this;
               }

               var8.c = false;
               return o_.f.o.o;
            }

            var10000 = (var3 ? 1 : 0);
         }

         if (!var4) {
            if (var10000 == 0) {
               this.a = 0.0F;
               this.c = false;
               return o_.f.o.P;
            }

            var10000 = (var1 ? 1 : 0);
         }

         label87: {
            if (!var4) {
               if (var10000 == 0) {
                  label89: {
                     byte var6 = (byte)(var2 ? 1 : 0);
                     if (!var4) {
                        if ((var2 ? 1 : 0) == 0) {
                           this.a = Math.max(0.0F, this.a - 0.5F);
                        }

                        var7 = this;
                        if (var4) {
                           break label89;
                        }

                        float var9;
                        var6 = (byte)((var9 = this.a - 100.0F) == 0.0F ? 0 : (var9 < 0.0F ? -1 : 1));
                     }

                     if (var6 >= 0) {
                        return o_.f.o.P;
                     }

                     var7 = this;
                  }

                  var7.c = false;
                  return o_.f.o.P;
               }

               this.a++;
               var5 = this;
               if (var4) {
                  break label87;
               }

               float var10;
               var10000 = (var10 = this.a - 200.0F) == 0.0F ? 0 : (var10 < 0.0F ? -1 : 1);
            }

            if (var10000 >= 0) {
               this.J = 300;
               return o_.f.o.D;
            }

            var5 = this;
         }

         if (!var4) {
            if (var5.c) {
               return o_.f.o.P;
            }

            var5 = this;
         }

         if (!var4) {
            if (!(var5.a >= 150.0F)) {
               return o_.f.o.P;
            }

            var5 = this;
         }

         var5.c = true;
         return o_.f.o.y;
      }

      public boolean s() {
         boolean var1 = wm.h;
         int var10000 = this.J;
         if (!var1) {
            var10000 = this.J > 0 ? 1 : 0;
         }

         return (boolean)(var10000 != 0);
      }

      public int r() {
         return this.J;
      }

      public float A() {
         return Math.min(1.0F, this.a / 200.0F);
      }

      public void u() {
         this.a = 0.0F;
         this.J = 0;
         this.c = false;
      }

      public enum o {
      P(),
      y(),
      D(),
      o();

         // $VF: Irreducible bytecode was duplicated to produce valid code
         // $VF: Failed to inline enum fields
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         
      }
   }

   public record i(ml prop, float age, float exit, float cough) {
   }
}
