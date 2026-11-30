package com.larpclient.module;

import com.larpclient.bk;
import com.larpclient.g6;
import com.larpclient.gw;
import com.larpclient.k1;
import com.larpclient.r2;
import com.larpclient.sd;
import com.larpclient.loader.features.q8.jc;
import com.mojang.blaze3d.vertex.PoseStack;
import java.util.List;
import java.util.Objects;
import java.util.function.Supplier;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.network.protocol.game.ClientboundDamageEventPacket;
import net.minecraft.network.protocol.game.ClientboundEntityEventPacket;
import net.minecraft.world.entity.Entity;

public final class x2 extends Module {
   public static final int w = 4;
   public static final double B = 0.45;
   private static  boolean o;
   private static Supplier<com.larpclient.loader.l> p;
   private static Supplier<com.larpclient.loader.l> W;
   private static x2 I;
   private final i k = this.addSetting(
      new i(
         "Style",
         "Choose a finisher or vary each kill",
         "Random",
         "Random",
         "Execution",
         "Singularity",
         "Soul Pyre",
         "Star of David",
         "Tung Tung",
         "Tung Tung Floss",
         "Sakura",
         "Shatter",
         "Rug Pull"
      )
   );
   private final i C = this.addSetting(new i("Colors", "Authored palettes, your theme or custom colors", "Style", "Style", "Theme", "Custom"));
   private final f l = this.addSetting(new f("Primary Color", "Main energy color", -10101505));
   private final f F = this.addSetting(new f("Secondary Color", "Trail and impact color", -32547));
   private final com.larpclient.module.q T = this.addSetting(new com.larpclient.module.q("Bloom", "Use the shared world bloom pass", true));
   private final com.larpclient.module.q f = this.addSetting(new com.larpclient.module.q("Sound", "Local windup and finishing cues", true));
   private final z e = this.addSetting(new z("Volume", "Local sound volume", 0.55, 0.0, 1.0, 0.05));
   private final z u = this.addSetting(new z("Render Distance", "Maximum distance in blocks", 48.0, 8.0, 64.0, 4.0));
   private final com.larpclient.loader.l b;
   private static  String[] a;
   private static  String[] c;

   public x2() {
      super("KillFX", "Plays a finisher effect when a player you hit dies", Category.VISUALS, -1);
      this.b = o ? null : new jc();
      I = this;
      this.l.N(() -> this.C.b("Custom"));
      this.F.N(() -> this.C.b("Custom"));
      this.e.N(() -> this.f.getValue());
      this.k.h(var1 -> {
         this.Q();
         gw.C("KillFX", "Style changed: {}; active finishers cleared", var1);
      });
   }

   public static x2 S() {
      return I;
   }

   public List<p<?>> d() {
      return List.of(this.k, this.C, this.l, this.F);
   }

   public p<?> Z() {
      return this.k;
   }

   public List<p<?>> t() {
      return List.of(this.T, this.f, this.e);
   }

   public List<p<?>> F() {
      return List.of(this.u);
   }

   public String A() {
      int var10000;
      String var2 = this.k.getValue();
      byte var3 = -1;
      boolean var1 = wm.h;
      var10000 = var2.hashCode();
      label96:
      if (!var1) {
         switch (var10000) {
            case 912993016:
               var10000 = (var2.equals("Execution") ? 1 : 0);
               if (var1) {
                  break label96;
               }

               if (var10000 == 0) {
                  break;
               }

               var3 = 0;
               if (!var1) {
                  break;
               }
            case -464067305:
               var10000 = (var2.equals("Singularity") ? 1 : 0);
               if (var1) {
                  break label96;
               }

               if (var10000 == 0) {
                  break;
               }

               var3 = 1;
               if (!var1) {
                  break;
               }
            case 71306249:
               var10000 = (var2.equals("Soul Pyre") ? 1 : 0);
               if (var1) {
                  break label96;
               }

               if (var10000 == 0) {
                  break;
               }

               var3 = 2;
               if (!var1) {
                  break;
               }
            case -439793479:
               var10000 = (var2.equals("Star of David") ? 1 : 0);
               if (var1) {
                  break label96;
               }

               if (var10000 == 0) {
                  break;
               }

               var3 = 3;
               if (!var1) {
                  break;
               }
            case -1929809824:
               var10000 = (var2.equals("Tung Tung") ? 1 : 0);
               if (var1) {
                  break label96;
               }

               if (var10000 == 0) {
                  break;
               }

               var3 = 4;
               if (!var1) {
                  break;
               }
            case -115085143:
               var10000 = (var2.equals("Tung Tung Floss") ? 1 : 0);
               if (var1) {
                  break label96;
               }

               if (var10000 == 0) {
                  break;
               }

               var3 = 5;
               if (!var1) {
                  break;
               }
            case -1825862521:
               var10000 = (var2.equals("Sakura") ? 1 : 0);
               if (var1) {
                  break label96;
               }

               if (var10000 == 0) {
                  break;
               }

               var3 = 6;
               if (!var1) {
                  break;
               }
            case -576022087:
               var10000 = (var2.equals("Shatter") ? 1 : 0);
               if (var1) {
                  break label96;
               }

               if (var10000 == 0) {
                  break;
               }

               var3 = 7;
               if (!var1) {
                  break;
               }
            case 621129377:
               var10000 = (var2.equals("Rug Pull") ? 1 : 0);
               if (var1) {
                  break label96;
               }

               if (var10000 != 0) {
                  var3 = 8;
               }
         }

         var10000 = var3;
      }
      return switch (var10000) {
         case 0 -> "Lifts the victim into a double helix, slices the body and drops the skinned pieces onto terrain.";
         case 1 -> "Twists the body into a collapsing star vortex, then releases a sharp ring of light.";
         case 2 -> "Burns the skin away in glowing fragments while spiralling soul embers rise from the body.";
         case 3 -> "Lifts the body and turns its six skinned parts into two interlocking triangles facing your view.";
         case 4 -> "Summons a towering Tung Tung Sahur, who raises his wooden bat and slams the victim to the ground.";
         case 5 -> "Sahur crouches, jumps onto the fallen player and dances the Floss with swinging arms and counter-swaying hips.";
         case 6 -> "A petal shockwave drops the victim, the body blooms into a swirling sphere under a pillar of light, then bursts and settles into a glowing yin-yang seal.";
         case 7 -> "Frost climbs the frozen victim and cracks of light spread before the body shatters into ice shards and tumbling pieces that melt away.";
         case 8 -> "A trading chart pumps from $0 to $1,000 beside the victim, then a red candle crashes through the floor, the rug is yanked away and the profit drops to -$67,000 while a headline falls from the sky and floats in front of the chart.";
         default -> "Varies between all finishers without repeating the last animation.";
      };
   }

   @Override
   public void onEnable() {
      this.Q();
      gw.C(b(13719, 9641), "Enabled: {}; server death events only, four playing finishers maximum", this.k.getValue());
   }

   @Override
   public void onDisable() {
      this.Q();
   }

   public void Q() {
      boolean var10000 = wm.h;
      com.larpclient.loader.l var2 = this.A$comlarpclientloaderl();
      boolean var1 = var10000;
      com.larpclient.loader.l var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.clear();
   }

   private com.larpclient.loader.l y() {
      boolean var1 = wm.h;
      Minecraft var2 = getMc();
      if (!var1) {
         label27:
         if (this.isRuntimeActive()) {
            Minecraft var10000 = var2;
            if (!var1) {
               if (var2.level == null) {
                  break label27;
               }

               var10000 = var2;
            }

            if (var10000.player != null) {
               com.larpclient.loader.l var3 = this.Q$comlarpclientloaderl();
               com.larpclient.loader.l var4 = var3;
               if (!var1) {
                  if (var3 != null) {
                     var3.track(var2.level, var2.player, bk.U);
                  }

                  var4 = var3;
               }

               return var4;
            }
         }

         this.Q();
      }

      return null;
   }

   private com.larpclient.loader.l.r A$comlarpclientloaderlr() {
      return new com.larpclient.loader.l.r(
         this.k.getValue(), this.C.getValue(), this.l.getValue(), this.F.getValue(), this.T.getValue(), this.f.getValue(), this.e.getValue(), this.u.getValue()
      );
   }

   public void j(ClientboundDamageEventPacket var1) {
      boolean var10000 = wm.h;
      com.larpclient.loader.l var3 = this.y();
      boolean var2 = var10000;
      com.larpclient.loader.l var4 = var3;
      if (!var2) {
         if (var3 == null) {
            return;
         }

         var4 = var3;
      }

      var4.damage(var1);
   }

   public void j(ClientboundEntityEventPacket var1) {
      boolean var10000 = wm.h;
      com.larpclient.loader.l var3 = this.y();
      boolean var2 = var10000;
      com.larpclient.loader.l var4 = var3;
      if (!var2) {
         if (var3 == null) {
            return;
         }

         var4 = var3;
      }

      var4.entityEvent(var1, this.A$comlarpclientloaderlr());
   }

   public void M() {
      boolean var10000 = wm.h;
      com.larpclient.loader.l var2 = this.y();
      boolean var1 = var10000;
      com.larpclient.loader.l var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.tick();
   }

   public void O(CameraRenderState var1) {
      boolean var10000 = wm.h;
      com.larpclient.loader.l var3 = this.A$comlarpclientloaderl();
      boolean var2 = var10000;
      com.larpclient.loader.l var5 = var3;
      if (!var2) {
         if (var3 != null) {
            var3.endFrame();
         }

         var5 = this.y();
      }

      com.larpclient.loader.l var4 = var5;
      com.larpclient.loader.l var6 = var4;
      if (!var2) {
         if (var4 == null) {
            return;
         }

         var6 = var4;
      }

      var6.prepare(var1, this.u.getValue());
   }

   public boolean Z$Z() {
      boolean var10000 = wm.h;
      com.larpclient.loader.l var2 = this.A$comlarpclientloaderl();
      boolean var1 = var10000;
      com.larpclient.loader.l var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return false;
         }

         var3 = var2;
      }

      var10000 = var3.hasFinishers();
      return var1 ? var10000 : var10000;
   }

   public void X(Entity var1, EntityRenderState var2) {
      boolean var3 = wm.h;
      x2 var10000 = this;
      if (!var3) {
         if (!this.isRuntimeActive()) {
            return;
         }

         var10000 = this;
      }

      com.larpclient.loader.l var4 = var10000.Q$comlarpclientloaderl();
      com.larpclient.loader.l var5 = var4;
      if (!var3) {
         if (var4 == null) {
            return;
         }

         var5 = var4;
      }

      var5.tag(var1, var2);
   }

   public boolean g(EntityRenderState var1) {
      boolean var2 = wm.h;
      boolean var10000 = this.isRuntimeActive();
      if (!var2) {
         if (var10000) {
            var10000 = r2.B();
            if (var2) {
               return var10000;
            }

            if (var10000) {
               var10000 = r2.k("KillFX");
               if (var2) {
                  return var10000;
               }

               if (var10000) {
                  var10000 = k1.G();
                  if (var2) {
                     return var10000;
                  }

                  if (!var10000) {
                     com.larpclient.loader.l var3 = this.Q$comlarpclientloaderl();
                     com.larpclient.loader.l var4 = var3;
                     if (!var2) {
                        if (var3 == null) {
                           return false;
                        }

                        var4 = var3;
                     }

                     var10000 = var4.replaces(var1, getMc().level, bk.U);
                     if (var2) {
                        return var10000;
                     }

                     if (var10000) {
                        return true;
                     }

                     return false;
                  }
               }
            }
         }

         var10000 = false;
      }

      return var10000;
   }

   public boolean p() {
      boolean var1 = wm.h;
      x2 var10000 = this;
      if (!var1) {
         if (!this.isRuntimeActive()) {
            return false;
         }

         var10000 = this;
      }

      com.larpclient.loader.l var2 = var10000.Q$comlarpclientloaderl();
      com.larpclient.loader.l var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return false;
         }

         var3 = var2;
      }

      boolean var4 = var3.glowing();
      return var1 ? var4 : var4;
   }

   public void A(sd var1, PoseStack var2, g6 var3, boolean var4) {
      boolean var5 = wm.h;
      x2 var10000 = this;
      if (!var5) {
         if (!this.isRuntimeActive()) {
            return;
         }

         var10000 = this;
      }

      com.larpclient.loader.l var6 = var10000.Q$comlarpclientloaderl();
      com.larpclient.loader.l var7 = var6;
      if (!var5) {
         if (var6 == null) {
            return;
         }

         var7 = var6;
      }

      var7.render(var1, var2, var3, var4);
   }

   private com.larpclient.loader.l Q$comlarpclientloaderl() {
      boolean var1 = wm.h;
      com.larpclient.loader.l var2;
      if (o) {
         var2 = p;
         if (!var1) {
            if (p == null) {
               return null;
            }

            var2 = p.get();
         }

         var2 = var2;
      } else {
         var2 = this.b;
      }

      return var2;
   }

   private com.larpclient.loader.l A$comlarpclientloaderl() {
      boolean var1 = wm.h;
      com.larpclient.loader.l var2;
      if (o) {
         var2 = W;
         if (!var1) {
            if (W == null) {
               return null;
            }

            var2 = W.get();
         }

         var2 = var2;
      } else {
         var2 = this.b;
      }

      return var2;
   }

   public static void X(Supplier<com.larpclient.loader.l> var0, Supplier<com.larpclient.loader.l> var1) {
      if (!o) {
         throw new IllegalStateException("The streamed KillFX host requires its bootstrap marker");
      }

      p = Objects.requireNonNull(var0);
      W = Objects.requireNonNull(var1);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }
}
