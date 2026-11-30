package com.larpclient.module;

import com.larpclient.bk;
import com.larpclient.g6;
import com.larpclient.gw;
import com.larpclient.qe;
import com.larpclient.loader.fu;
import com.larpclient.loader.features.q8.j3;
import com.mojang.blaze3d.vertex.PoseStack;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.function.Supplier;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.phys.Vec3;

public final class xm extends Module {
   private static  boolean C;
   private static Supplier<fu> h;
   private static xm y;
   private final i w = this.addSetting(
      K()
         ? new i("Character", "Which character replaces your body", "Tung Tung Tung Sahur", "Tung Tung Tung Sahur", "Banana")
         : new i("Character", "Which character replaces your body", "Tung Tung Tung Sahur", "Tung Tung Tung Sahur")
   );
   private final z T = this.addSetting(new z("Scale", "Visual character size", 1.0, 0.5, 2.0, 0.05));
   private final com.larpclient.module.q O = this.addSetting(new com.larpclient.module.q("Show Timing", "Show CPU model submission timing", false));
   private Object z;
   private Object H;
   private long i;
   private long v;
   private long p;
   private boolean V;
   private LivingEntityRenderState c;
   private int M = -1;
   private final fu N;
   private static  String[] a;
   private static  String[] b;

   public static boolean K() {
      return xm.class.getResource("/assets/larp-client/models/player/banana/mesh.bin") != null;
   }

   public xm() {
      super("Player Model", "Shows a character model instead of your player", Category.VISUALS, -1);
      this.N = C ? null : new j3();
      y = this;
      this.w.h(var1 -> {
         this.B();
         gw.a(b(30704, -3941), "Character changed to {}", var1);
      });
   }

   public static xm N() {
      return y;
   }

   public List<p<?>> l() {
      return List.of(this.w, this.T);
   }

   public List<p<?>> F() {
      return List.of(this.O);
   }

   private boolean F$Z() {
      return "Banana".equals(this.w.getValue());
   }

   public boolean c() {
      boolean var1 = wm.h;
      boolean var10000 = this.isRuntimeActive();
      if (!var1) {
         label39:
         if (var10000) {
            xm var3 = this;
            if (!var1) {
               if (this.M == bk.U) {
                  break label39;
               }

               var3 = this;
            }

            fu var2 = var3.k();
            fu var4 = var2;
            if (!var1) {
               if (var2 == null) {
                  return false;
               }

               var4 = var2;
            }

            var10000 = var4.ready(this.F$Z());
            if (var1) {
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

   public boolean I(EntityRenderState var1) {
      boolean var2 = wm.h;
      xm var10000 = this;
      if (!var2) {
         if (!this.c()) {
            return false;
         }

         var10000 = this;
      }

      return var10000.c == var1;
   }

   public void h(LivingEntityRenderState var1) {
      this.c = var1;
   }

   @Override
   public void onEnable() {
      boolean var10000 = wm.h;
      this.B();
      boolean var1 = var10000;

      try {
         fu var2 = this.k();
         fu var4 = var2;
         if (!var1) {
            if (var2 == null) {
               return;
            }

            var4 = var2;
         }

         var4.load(this.F$Z(), this.T.getValue());
      } catch (Exception var3) {
         gw.F("PlayerModel", "Mesh stage failed; retaining native body", var3);
         this.setEnabled(false);
      }
   }

   @Override
   public void onDisable() {
      this.B();
   }

   public void B() {
      this.V = false;
      this.c = null;
      this.z = this.H = null;
      this.p = this.v = 0L;
   }

   public void c$V() {
      this.B();
      this.M = bk.U;
   }

   public void e(float var1, Vec3 var2) {
      boolean var3 = wm.h;
      xm var10000 = this;
      if (!var3) {
         this.V = false;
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

      if (!var3) {
         if (var10000.M == bk.U) {
            return;
         }

         var10000 = this;
      }

      fu var4 = var10000.k();
      fu var9 = var4;
      if (!var3) {
         if (var4 == null) {
            return;
         }

         var9 = var4;
      }

      label100: {
         boolean var10 = var9.loaded(this.F$Z());
         if (!var3) {
            if (!var10) {
               var4.load(this.F$Z(), this.T.getValue());
            }

            var10000 = this;
            if (var3) {
               break label100;
            }

            var10 = this.c();
         }

         if (!var10) {
            return;
         }

         var10000 = this;
      }

      if (var10000.isInGame()) {
         LocalPlayer var5;
         label70: {
            var5 = mc.player;
            var10000 = this;
            label69:
            if (!var3) {
               if (this.z == var5) {
                  var10000 = this;
                  if (var3) {
                     break label69;
                  }

                  if (this.H == mc.level) {
                     break label70;
                  }
               }

               var10000 = this;
            }

            LivingEntityRenderState var6 = var10000.c;
            this.B();
            this.c = var6;
            this.z = var5;
            this.H = mc.level;
         }

         label60: {
            boolean var13 = mc.options.getCameraType().isFirstPerson();
            if (!var3) {
               if (!var13) {
                  break label60;
               }

               var13 = qe.q();
            }

            if (!var13) {
               return;
            }
         }

         if (this.c != null) {
            long var8 = var4.pose(this.F$Z(), var5, this.c, var1, var2, this.T.getValue().floatValue());
            if (!var3) {
               if (this.O.getValue()) {
                  this.v += var8;
               }

               this.V = true;
            }
         }
      }
   }

   public void I(PoseStack var1, g6 var2) {
      java.lang.Object var9 = null;
      boolean var3 = wm.h;
      xm var10000 = this;
      if (!var3) {
         if (!this.V) {
            return;
         }

         var10000 = this;
      }

      label72: {
         label73: {
            if (!var3) {
               if (!var10000.c()) {
                  return;
               }

               var9 = this;
               if (var3) {
                  break label73;
               }

               var10000 = (xm)this.z;
            }

            if (var10000 != mc.player) {
               return;
            }

            var10000 = this;
            if (var3) {
               break label72;
            }

            var9 = this.H;
         }

         if (var9 != mc.level) {
            return;
         }

         var10000 = this;
      }

      fu var4 = var10000.k();
      if (var4 != null) {
         long var5 = System.nanoTime();

         try {
            var4.render(var1, var2, this.F$Z());
         } catch (RuntimeException var8) {
            gw.F("PlayerModel", "Submission failed; restoring native body", var8);
            this.setEnabled(false);
         }

         var10000 = this;
         if (!var3) {
            if (!this.O.getValue()) {
               return;
            }

            this.v = this.v + (System.nanoTime() - var5);
            var10000 = this;
         }

         long var10001 = var10000.p;
         if (!var3) {
            var10000.p++;
            if (System.nanoTime() - this.i <= 1000000000L) {
               return;
            }

            mc.player
               .sendOverlayMessage(Component.literal(String.format(Locale.ROOT, "%s: %.3f ms CPU/frame", this.w.getValue(), this.v / 1000000.0 / Math.max(1L, this.p))));
            this.i = System.nanoTime();
            var10000 = this;
            var10001 = this.p = 0L;
         }

         var10000.v = var10001;
      }
   }

   public boolean K(EntityRenderState var1, HumanoidArm var2, PoseStack var3) {
      boolean var4 = wm.h;
      boolean var10000 = this.I(var1);
      if (!var4) {
         label28:
         if (var10000) {
            xm var6 = this;
            if (!var4) {
               if (!this.V) {
                  break label28;
               }

               var6 = this;
            }

            fu var5 = var6.k();
            if (!var4) {
               if (var5 == null) {
                  return false;
               }

               var5.attach(this.F$Z(), this.c, var2, var3);
            }

            return true;
         }

         var10000 = false;
      }

      return var10000;
   }

   private fu k() {
      boolean var1 = wm.h;
      fu var2;
      if (C) {
         var2 = h;
         if (!var1) {
            if (h == null) {
               return null;
            }

            var2 = h.get();
         }

         var2 = var2;
      } else {
         var2 = this.N;
      }

      return var2;
   }

   public static void f(Supplier<fu> var0) {
      if (!C) {
         throw new IllegalStateException("The streamed Player Model host requires its bootstrap marker");
      }

      h = Objects.requireNonNull(var0);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }
}
