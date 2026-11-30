package com.larpclient.module;

import com.larpclient.ah;
import com.larpclient.bk;
import com.larpclient.gw;
import com.larpclient.hr;
import com.larpclient.k8;
import com.larpclient.mk;
import com.larpclient.pt;
import com.larpclient.sd;
import com.larpclient.se;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.Vec3;

public final class w4 extends Module implements ah {
   private static w4 v;
   private final i Q = this.addSetting(new i("Style", "Energy ribbon appearance", "Astral", "Astral", "Prismatic", "Void"));
   private final z r = this.addSetting(new z("Trail Duration", "Seconds of recent blade motion", 0.28, 0.1, 0.7, 0.02));
   private final z d = this.addSetting(new z("Width", "Ribbon span along the actual blade", 0.65, 0.15, 1.0, 0.05));
   private final z E = this.addSetting(new z("Intensity", "Body and leading edge brightness", 1.0, 0.2, 2.0, 0.1));
   private final com.larpclient.module.q S = this.addSetting(new com.larpclient.module.q("Theme Colors", "Use the current theme palette", true));
   private final f P = this.addSetting(new f("Primary Color", "Leading energy color", -8790017));
   private final f c = this.addSetting(new f("Secondary Color", "Fading wake color", -9142785));
   private final com.larpclient.module.q h = this.addSetting(new com.larpclient.module.q("Bloom", "Soft emissive halo on the native hand ribbon", true));
   private final com.larpclient.module.q L = this.addSetting(new com.larpclient.module.q("Sparks", "Small streaks separating from the swing", true));
   private final com.larpclient.module.q k = this.addSetting(new com.larpclient.module.q("First Person", "Show trails on the local rendered weapon", true));
   private final com.larpclient.module.q z = this.addSetting(new com.larpclient.module.q("Motion Smoothing", "Curve between captured blade poses", true));
   private Object p;
   private Object w;
   private Vec3 x;
   private int j = -1;
   private int a = -1;
   private boolean N;
   private static  String[] b;
   private static  String[] e;

   public w4() {
      super("Astral Weapon Trails", "Glowing trails that follow your sword or knife", Category.VISUALS, -1);
      v = this;
      this.P.N(() -> {
         boolean var1 = wm.h;
         boolean var10000 = this.S.getValue();
         if (!var1) {
            var10000 = !var10000;
         }

         return var10000;
      });
      this.c.N(() -> {
         boolean var1 = wm.h;
         boolean var10000 = this.S.getValue();
         if (!var1) {
            var10000 = !var10000;
         }

         return var10000;
      });
      this.Q.h(var0 -> {
         se.G();
         gw.a(b(-1559, -21035), "Style changed to {}; history reset", var0);
      });
      this.k.h(var0 -> se.G());
   }

   public static w4 U() {
      return v;
   }

   public List<p<?>> D() {
      return List.of(this.Q, this.r, this.d, this.E);
   }

   public List<p<?>> c() {
      return List.of(this.S, this.P, this.c, this.h);
   }

   public List<p<?>> s() {
      return List.of(this.L, this.k, this.z);
   }

   public int I() {
      return Math.max(16, k8.h(64));
   }

   public hr.v c$hrv() {
      return new hr.v(
         this.Q.getValue(),
         this.r.getValue(),
         this.d.getValue(),
         this.E.getValue(),
         this.S.getValue() ? mk.W : this.P.getValue(),
         this.S.getValue() ? mk.x : this.c.getValue(),
         this.h.getValue() && k8.E != bk.z.s,
         this.L.getValue(),
         this.z.getValue(),
         k8.Q() ? 3 : 2
      );
   }

   public boolean V(ItemStack var1) {
      boolean var10000 = wm.h;
      Minecraft var3 = getMc();
      boolean var2 = var10000;
      Object var4 = this;
      if (!var2) {
         if (!this.isRuntimeActive()) {
            return false;
         }

         var4 = this.k.getValue();
      }

      boolean var5 = (Boolean)var4;
      if (!var2) {
         if (!var5) {
            return false;
         }

         var5 = ob.a(var1);
      }

      if (var5) {
         Minecraft var6 = var3;
         if (!var2) {
            if (var3.player == null) {
               return false;
            }

            var6 = var3;
         }

         if (!var2) {
            if (var6.level == null) {
               return false;
            }

            var6 = var3;
         }

         if (!var2) {
            if (!var6.player.isAlive()) {
               return false;
            }

            var6 = var3;
         }

         if (!var2) {
            if (var6.player.isScoping()) {
               return false;
            }

            var6 = var3;
         }

         var5 = var6.options.getCameraType().isFirstPerson();
         if (var2) {
            return var5;
         }

         if (var5) {
            return true;
         }
      }

      return false;
   }

   @Override
   public String effectName() {
      return "WeaponTrails";
   }

   @Override
   public void onEnable() {
      this.clear();
      gw.C("WeaponTrails", "Enabled {}; native sword layer and articulated knife blade capture, two hands, at most 128 retained samples", this.Q.getValue());
   }

   @Override
   public void onDisable() {
      this.clear();
   }

   @Override
   public void tick(Minecraft var1) {
      com.larpclient.module.w4 var6 = null;
      com.larpclient.module.w4 var9 = null;
      boolean var2 = wm.h;
      boolean var10000 = this.isRuntimeActive();
      if (!var2) {
         if (!var10000) {
            this.clear();
            return;
         }

         var10000 = var1.options.getCameraType().isFirstPerson();
      }

      boolean var3;
      label102: {
         label101: {
            var3 = var10000;
            if (!var2) {
               if (this.p == var1.level) {
                  var6 = this;
                  if (var2) {
                     break label101;
                  }

                  if (this.w == var1.player) {
                     var6 = this;
                     if (var2) {
                        break label101;
                     }

                     if (this.N == var3) {
                        var6 = this;
                        if (var2) {
                           break label101;
                        }

                        if (this.j == bk.U) {
                           break label102;
                        }
                     }
                  }
               }

               this.clear();
               this.p = var1.level;
               this.w = var1.player;
               this.N = var3;
            }

            var6 = this;
         }

         var6.j = bk.U;
      }

      label106: {
         Minecraft var7 = var1;
         if (!var2) {
            if (var1.player == null) {
               break label106;
            }

            var7 = var1;
         }

         if (!var2) {
            if (var7.level == null) {
               break label106;
            }

            var7 = var1;
         }

         var10000 = var7.player.isAlive();
         if (!var2) {
            if (!var10000) {
               break label106;
            }

            var10000 = var3;
         }

         if (var10000) {
            Vec3 var4 = var1.player.position();
            if (!var2) {
               label66: {
                  if (this.x != null) {
                     var9 = this;
                     if (var2) {
                        break label66;
                     }

                     if (this.x.distanceToSqr(var4) > 64.0) {
                        se.G();
                        gw.a("WeaponTrails", "Cleared blade history after player relocation");
                     }
                  }

                  var9 = this;
               }

               var9.x = var4;
            }

            int var5 = var1.player.getInventory().getSelectedSlot();
            if (!var2) {
               if (this.a != var5) {
                  se.I(InteractionHand.MAIN_HAND);
               }

               this.a = var5;
            }

            LocalPlayer var10 = var1.player;
            if (!var2) {
               if (!ob.a(var1.player.getMainHandItem())) {
                  se.I(InteractionHand.MAIN_HAND);
               }

               var10 = var1.player;
            }

            if (!ob.a(var10.getOffhandItem())) {
               se.I(InteractionHand.OFF_HAND);
            }

            se.l(pt.i(), this.r.getValue());
            return;
         }
      }

      se.G();
   }

   @Override
   public void prepare(float var1, CameraRenderState var2) {
   }

   @Override
   public void render(sd var1, boolean var2) {
   }

   @Override
   public boolean glowing() {
      return false;
   }

   @Override
   public void clear() {
      se.G();
      this.p = this.w = null;
      this.x = null;
      this.a = -1;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }
}
