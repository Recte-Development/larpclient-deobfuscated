package com.larpclient.loader.features.q8;

import com.larpclient.ek;
import com.larpclient.gw;
import com.larpclient.h3;
import com.larpclient.hp;
import com.larpclient.k9;
import com.larpclient.qe;
import com.larpclient.sd;
import com.larpclient.p.a;
import com.larpclient.qe.i;
import com.mojang.blaze3d.vertex.PoseStack;
import java.util.function.DoubleSupplier;
import net.minecraft.client.CameraType;
import net.minecraft.client.Minecraft;
import net.minecraft.client.Options;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.sounds.SoundEngine.PlayResult;
import net.minecraft.world.entity.player.Input;
import net.minecraft.world.phys.Vec3;

public final class _6 implements com.larpclient.loader.e {
   private static final int m = 3;
   private static final int R = 4;
   private k9 G;
   private a T;
   private String E = "";
   private int V;
   private int Z;
   private boolean f;
   private boolean t;
   private boolean C;
   private CameraType D = CameraType.FIRST_PERSON;
   private CameraType r = CameraType.THIRD_PERSON_BACK;
   private final float[] N = new float[k9.f];
   private float I;
   private int P;
   private Object J;
   private Object M;
   private bo w;
   private static  String[] a;
   private static  String[] b;

   private static Minecraft C() {
      return Minecraft.getInstance();
   }

   public boolean emoting() {
      return this.G != null;
   }

   public boolean playing() {
      int var1 = __$h.e;
      _6 var10000 = this;
      if (var1 == 0) {
         if (this.G == null) {
            return false;
         }

         var10000 = this;
      }

      return var1 != 0 ? var10000.f : !var10000.f;
   }

   public boolean idle() {
      return this.C;
   }

   public String label() {
      return this.E;
   }

   public boolean play(a var1, int var2, boolean var3, DoubleSupplier var4) {
      String var6 = null;
      String var9 = null;
      int var5 = __$h.e;
      boolean var10000 = this.Q(var1, false, var3, var4);
      if (var5 == 0) {
         if (var10000) {
            _6 var7;
            String var10001;
            Object[] var10002;
            Object[] var10003;
            byte var10004;
            label29: {
               var6 = "Emotes";
               var10001 = "Playing {} from slot {} (camera switch={}, prop={})";
               var10002 = new Object[4];
               var10003 = var10002;
               var10004 = 0;
               var7 = this;
               if (var5 == 0) {
                  var10002[0] = this.E;
                  var10002[1] = var2 + 1;
                  var10003 = var10002;
                  var10004 = 2;
                  if (!this.t) {
                     var7 = "none";
                     break label29;
                  }

                  var7 = this;
               }

               var7 = var7.r;
            }

            label23: {
               var10003[var10004] = var7;
               a var8 = var1;
               if (var5 == 0) {
                  if (var1.prop() == null) {
                     var9 = "none";
                     break label23;
                  }

                  var8 = var1;
               }

               var9 = var8.prop();
            }

            var10002[3] = var9;
            gw.C(var6, var10001, var10002);
            return true;
         }

         var10000 = false;
      }

      return var10000;
   }

   public boolean startIdle(a var1) {
      return this.Q(var1, true, false, null);
   }

   private boolean Q(a var1, boolean var2, boolean var3, DoubleSupplier var4) {
      int var10000 = __$h.e;
      k9 var6 = com.larpclient.p.x(var1);
      int var5 = var10000;
      Minecraft var7 = C();
      LocalPlayer var8 = var7.player;
      if (var6 != null && var8 != null) {
         this.G = var6;
         this.T = var1;
         this.E = var1.label();
         this.C = var2;
         this.V = this.Z = 0;
         this.f = false;
         this.J = var8;
         this.M = var7.level;
         this.P = var8.hurtTime;
         this.I = var8.getYRot();
         boolean var9 = var2;
         if (var5 == 0) {
            if (!var2) {
               this.v(var1, var4);
               this.p(var1, var3);
            }

            var9 = true;
         }

         return var9;
      } else {
         return false;
      }
   }

   private void p(a var1, boolean var2) {
      Options var4;
      CameraType var5;
      CameraType var6;
      boolean var7;
      int var9;
      var4 = C().options;
      var9 = __$h.e;
      var5 = var4.getCameraType();
      int var3 = var9;
      var6 = var1.prop() != null ? CameraType.THIRD_PERSON_FRONT : CameraType.THIRD_PERSON_BACK;
      var7 = this.t && var5 == this.r;
      var9 = (var5.isFirstPerson() ? 1 : 0);
      label48:
      if (var3 == 0) {
         if ((var9 == 0)) {
            var9 = (var7 ? 1 : 0);
            if (var3 != 0) {
               break label48;
            }

            if (!var7 && (var1.prop() == null || var5 != CameraType.THIRD_PERSON_BACK)) {
               var9 = 0;
               break label48;
            }
         }

         var9 = 1;
      }

      boolean var8 = (var9 != 0);
      if (var2 && qe.E() == i.K && var8 && var5 != var6) {
         if (!var7) {
            this.D = var5;
         }

         var4.setCameraType(var6);
         this.t = true;
         this.r = var6;
      }
   }

   public void stop(String var1) {
      int var2 = __$h.e;
      _6 var10000 = this;
      if (var2 == 0) {
         if (this.G == null) {
            return;
         }

         var10000 = this;
      }

      if (var2 == 0) {
         if (var10000.f) {
            return;
         }

         this.f = true;
         this.Z = 0;
         if (var2 != 0) {
            return;
         }

         var10000 = this;
      }

      if (var10000.w != null) {
         this.w.U();
      }

      this.w();
      gw.C("Emotes", "Stopped {} after {} ticks: {}", new Object[]{this.E, this.V, var1});
   }

   public void end(String var1) {
      _6 var10000;
      int var2 = __$h.e;
      var10000 = this;
      label17:
      if (var2 == 0) {
         if (this.G != null) {
            var10000 = this;
            if (var2 != 0) {
               break label17;
            }

            if (!this.f) {
               gw.C("Emotes", "Stopped {} after {} ticks: {}", new Object[]{this.E, this.V, var1});
            }
         }

         this.w();
         this.H();
         this.G = null;
         this.T = null;
         this.E = "";
         this.f = false;
         this.C = false;
         var10000 = this;
      }

      var10000.J = this.M = null;
   }

   private void v(a var1, DoubleSupplier var2) {
      this.H();
      if (!(var2.getAsDouble() <= 0.0)) {
         if (C().getSoundManager().getSoundEvent(var1.music()) == null) {
            gw.a("Emotes", "No music for {}: add {} with the emote music resource pack", new Object[]{var1.label(), var1.music()});
         } else {
            bo var3 = new bo(var1, var2, 4);

            try {
               PlayResult var4 = C().getSoundManager().play(var3);
               this.w = var3;
               gw.a("Emotes", "Music {} started at {}% volume: {}", new Object[]{var1.music(), Math.round(var2.getAsDouble() * 100.0), var4});
            } catch (RuntimeException var5) {
               gw.f("Emotes", "Emote music failed to start; the dance plays silently, reload resources to retry", var5);
            }
         }
      }
   }

   private void H() {
      int var1 = __$h.e;
      _6 var10000 = this;
      if (var1 == 0) {
         if (this.w == null) {
            return;
         }

         var10000 = this;
      }

      bo var2 = var10000.w;
      this.w = null;

      try {
         C().getSoundManager().stop(var2);
      } catch (RuntimeException var4) {
         gw.f("Emotes", "Emote music stop failed; it ends with the sound engine", var4);
      }
   }

   private void w() {
      int var1 = __$h.e;
      if (this.t) {
         Options var2 = C().options;
         if (var1 == 0) {
            if (var2.getCameraType() == this.r) {
               var2.setCameraType(this.D);
            }

            this.t = false;
         }
      }
   }

   public void tick() {
      int var1 = __$h.e;
      if (this.G != null) {
         Minecraft var2 = C();
         LocalPlayer var3 = var2.player;
         if (var1 == 0) {
            label64:
            if (var3 != null && var3 == this.J && var2.level == this.M) {
               _6 var5;
               label81: {
                  boolean var10000 = var3.isAlive();
                  if (var1 == 0) {
                     if (!var10000) {
                        break label64;
                     }

                     var5 = this;
                     if (var1 != 0) {
                        break label81;
                     }

                     var10000 = this.f;
                  }

                  if (var10000) {
                     var5 = this;
                     if (var1 == 0) {
                        if (++this.Z < 4) {
                           return;
                        }

                        var5 = this;
                     }

                     var5.end("blend finished");
                     return;
                  }

                  this.V++;
                  var5 = this;
               }

               label52: {
                  String var4 = var5.d(var3);
                  if (var1 == 0) {
                     if (var4 == null) {
                        break label52;
                     }

                     this.stop(var4);
                  }

                  if (var1 == 0) {
                     return;
                  }
               }

               var5 = this;
               if (var1 == 0) {
                  if (!this.G.C(this.V)) {
                     return;
                  }

                  var5 = this;
               }

               var5.stop("emote finished");
               return;
            }

            this.end("world or player changed");
         }
      }
   }

   private String d(LocalPlayer var1) {
      LocalPlayer var9 = null;
      Input var3 = var1.input.keyPresses;
      int var2 = __$h.e;
      Input var10000 = var3;
      if (var2 == 0) {
         if (var3.forward()) {
            return "movement input";
         }

         var10000 = var3;
      }

      if (var2 == 0) {
         if (var10000.backward()) {
            return "movement input";
         }

         var10000 = var3;
      }

      if (var2 == 0) {
         if (var10000.left()) {
            return "movement input";
         }

         var10000 = var3;
      }

      if (var2 == 0) {
         if (var10000.right()) {
            return "movement input";
         }

         var10000 = var3;
      }

      if (var2 == 0) {
         if (var10000.jump()) {
            return "jump";
         }

         var10000 = var3;
      }

      int var6 = (var10000.shift() ? 1 : 0);
      if (var2 == 0) {
         if (var6 != 0) {
            return "sneak";
         }

         var6 = var1.hurtTime;
      }

      int var4 = var6;
      int var7 = var4;
      if (var2 == 0) {
         var7 = var4 > this.P ? 1 : 0;
      }

      label126: {
         int var5 = var7;
         this.P = var4;
         int var8 = var5;
         if (var2 == 0) {
            if (var5 != 0) {
               return "took damage";
            }

            var9 = var1;
            if (var2 != 0) {
               break label126;
            }

            var8 = (ek.K(var1) ? 1 : 0);
         }

         if (var8 != 0) {
            return "attack or item use";
         }

         var9 = var1;
      }

      if (var2 == 0) {
         if (var9.isUsingItem()) {
            return "attack or item use";
         }

         var9 = var1;
      }

      if (var2 == 0) {
         if (var9.isPassenger()) {
            return "pose changed";
         }

         var9 = var1;
      }

      if (var2 == 0) {
         if (var9.isFallFlying()) {
            return "pose changed";
         }

         var9 = var1;
      }

      if (var2 == 0) {
         if (var9.isSwimming()) {
            return "pose changed";
         }

         var9 = var1;
      }

      if (var2 == 0) {
         if (var9.isSleeping()) {
            return "pose changed";
         }

         var9 = var1;
      }

      return !var9.getAbilities().flying ? null : "pose changed";
   }

   public void extract(AvatarRenderState var1, float var2, boolean var3, boolean var4) {
      hp var6 = (hp)var1;
      int var5 = __$h.e;
      _6 var10000 = this;
      if (var5 == 0) {
         if (this.G == null) {
            var6.larp$setEmoteWeight(0.0F);
            var6.larp$setEmoteProp(null, 0.0F);
            return;
         }

         var10000 = this;
      }

      float var7 = var10000.O(var2);
      var6.larp$setEmoteWeight(var7);
      float var12;
      int var10 = (var12 = var7 - 0.0F) == 0.0F ? 0 : (var12 < 0.0F ? -1 : 1);
      if (var5 == 0) {
         if (var10 <= 0) {
            return;
         }

         var10 = this.V;
      }

      int var8 = var10;
      float var9 = this.f ? 0.0F : var2;
      this.G.J(var8, var9, var6.larp$emoteSample());
      var6.larp$setEmoteProp(this.T.prop(), this.G.S(var8, var9));
      boolean var11 = var3;
      if (var5 == 0) {
         if (!var3) {
            var1.yRot = 0.0F;
            var1.xRot = 0.0F;
            return;
         }

         var11 = var4;
      }

      if (var11) {
         var1.bodyRot = this.I;
         var1.yRot = 0.0F;
         var1.xRot = 0.0F;
      }
   }

   private float O(float var1) {
      float var2 = Math.min(1.0F, (this.V + (this.f ? 0.0F : var1)) / 3.0F);
      float var3 = this.f ? 1.0F - Math.min(1.0F, (this.Z + var1) / 4.0F) : 1.0F;
      float var4 = Math.min(var2, var3);
      return var4 * var4 * (3.0F - 2.0F * var4);
   }

   _6.s Y(float var1) {
      float var11 = 0;
      float var13 = 0;
      int var2 = __$h.e;
      _6 var10000 = this;
      if (var2 == 0) {
         if (this.G == null) {
            return null;
         }

         var10000 = this;
      }

      if (var2 == 0) {
         if (var10000.T == null) {
            return null;
         }

         var10000 = this;
      }

      if (var2 == 0) {
         if (var10000.T.prop() == null) {
            return null;
         }

         var10000 = this;
      }

      if (!var10000.T.handProp()) {
         LocalPlayer var3 = C().player;
         LocalPlayer var10 = var3;
         if (var2 == 0) {
            if (var3 == null) {
               return null;
            }

            var10 = var3;
         }

         if (var10 == this.J) {
            this.G.J(this.V, this.f ? 0.0F : var1, this.N);
            int var4 = com.larpclient.k9.l.z.ordinal() * 10;
            float[] var5 = new float[7];
            int var6 = 0;

            label79: {
               while (true) {
                  if (var6 < 7) {
                     if (var2 != 0) {
                        break;
                     }

                     int var10002 = var6;
                     if (var2 == 0) {
                        var10002 = var6 == 6 ? 7 : var6;
                     }

                     label109: {
                        float var7 = this.N[var4 + var10002];
                        var10002 = (Float.isNaN(var7) ? 1 : 0);
                        if (var2 == 0) {
                           if (var10002 == 0) {
                              var13 = var7;
                              break label109;
                           }

                           var10002 = var6;
                        }

                        if (var2 == 0) {
                           var10002 = var10002 == 6 ? 1 : 0;
                        }

                        var13 = var10002;
                     }

                     var5[var6] = var13;
                     var6++;
                     if (var2 == 0) {
                        continue;
                     }
                  }

                  if (this.f) {
                     var11 = Math.min(1.0F, (this.Z + var1) / 4.0F);
                     break label79;
                  }
                  break;
               }

               var11 = 0.0F;
            }

            float var8 = var11;
            float var9 = 1.0F - var8 * var8 * (3.0F - 2.0F * var8);
            return new _6.s(
               this.T.prop(),
               var3.getPosition(var1),
               this.I,
               var3.getScale(),
               var5,
               var9,
               this.V + (this.f ? 0.0F : var1),
               this.f ? this.Z + var1 : 0.0F,
               this.f
            );
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   public void clearProps() {
      _x.q();
   }

   public void prepareProps(float var1, boolean var2) {
      _x.i(var2 ? this.Y(var1) : null);
   }

   public void renderProps(sd var1, boolean var2) {
      _x.L(var1, var2);
   }

   public boolean handProp(PlayerModel var1, AvatarRenderState var2, PoseStack var3, SubmitNodeCollector var4, int var5) {
      int var6 = __$h.e;

      try {
         label49: {
            boolean var10000 = j5.t(var1, var2, var3, var4, var5);
            if (var6 == 0) {
               if (!var10000) {
                  break label49;
               }

               var10000 = true;
            }

            return var10000;
         }
      } catch (RuntimeException var10) {
         gw.f("Emotes", "Cash fan submission failed; held items stay visible", var10);
      }

      try {
         label41: {
            boolean var11 = h3.H(var1, var2, var3, var4, var5);
            if (var6 == 0) {
               if (!var11) {
                  break label41;
               }

               var11 = true;
            }

            return var11;
         }
      } catch (RuntimeException var9) {
         gw.f("Emotes", "Rifle submission failed; held items stay visible", var9);
      }

      try {
         boolean var12 = j.l(var1, var2, var3, var4, var5);
         if (var6 == 0) {
            if (!var12) {
               return false;
            }

            var12 = true;
         }

         return var12;
      } catch (RuntimeException var8) {
         gw.f("Emotes", "Pickaxe submission failed; held items stay visible", var8);
         return false;
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   public record s(String prop, Vec3 feet, float facing, float avatarScale, float[] track, float fade, float age, float stopAge, boolean stopping) {
   }
}
