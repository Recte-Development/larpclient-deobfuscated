package com.larpclient.module;

import com.larpclient.gw;
import com.larpclient.m0;
import com.larpclient.mt;
import com.larpclient.loader.ff;
import com.larpclient.loader.features.q8.mu;
import com.mojang.blaze3d.vertex.PoseStack;
import java.util.Objects;
import java.util.function.Supplier;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.state.level.CameraRenderState;

public final class ol extends Module {
   private static  boolean n;
   private static Supplier<ff> x;
   private static Supplier<ff> R;
   private static ol T;
   private final i o = this.addSetting(new i("Style", "Fixed plane tilt for new lyric lines", "Calm", "Calm", "Floating", "Dreamy"));
   private final i u = this.addSetting(new i("Motion", "How letters enter, move while sung and leave", "Pop", "Pop", "Wave", "Fade"));
   private final z O = this.addSetting(new z("Density", "Length and amount of fading lyric trail", 16.0, 4.0, 32.0, 1.0));
   private final z J = this.addSetting(new z("Size", "World text size", 1.0, 0.5, 2.0, 0.1));
   private final f E = this.addSetting(new f("Color", "Lyric tint", -724993));
   private final com.larpclient.module.q G = this.addSetting(new com.larpclient.module.q("Gradient", "Flow the lyric tint into the client accent color", true));
   private final com.larpclient.module.q a = this.addSetting(new com.larpclient.module.q("Glow", "Soft text bloom", true));
   private final com.larpclient.module.q A = this.addSetting(new com.larpclient.module.q("Through Walls", "Keep lyrics visible behind blocks and entities", true));
   private final i w = this.addSetting(new i("Player", "Desktop app whose song is shown", mt.x.R.P, mt.D));
   private final i N = this.addSetting(new i("Display", "Whole lines, or one word at a time near the crosshair", "Line", "Line", "Word"));
   private final z K = this.addSetting(new z("Timing Offset", "Positive shows lyrics earlier, negative later", 0.0, -3.0, 3.0, 0.05).P("s"));
   private final ff r;
   private m0 v;
   private static  String[] b;
   private static  String[] c;

   public ol() {
      super("WorldLyrics", "Shows lyrics from Spotify, YouTube Music, Riff or Sonora near your crosshair. They follow you and type out letter by letter. The song title, artist, album and length get sent to LRCLIB to find the lyrics", Category.VISUALS, -1);
      this.r = n ? null : new mu();
      T = this;
      this.w.h(var1 -> {
         boolean var2 = wm.h;
         ol var10000 = this;
         if (!var2) {
            if (this.v == null) {
               return;
            }

            var10000 = this;
         }

         var10000.v.B(this, mt.x.U(var1));
      });
   }

   public static ol P() {
      return T;
   }

   @Override
   public String getDisplayName() {
      return "Spotify World Lyrics";
   }

   @Override
   public String getStatus() {
      boolean var1 = wm.h;
      ol var10000 = this;
      if (!var1) {
         if (this.v == null) {
            return "Play a song in " + this.w.getValue();
         }

         var10000 = this;
      }

      return var10000.v.R().status();
   }

   @Override
   public void onEnable() {
      this.A();
      this.v = m0.D(this, mt.x.U(this.w.getValue()));
      gw.C(
         "WorldLyrics",
         "Spotify World Lyrics enabled; player="
            + this.w.getValue()
            + ", display="
            + this.N.getValue()
            + ", motion="
            + this.u.getValue()
            + ", throughWalls="
            + this.A.getValue()
            + ", lines follow the player with fixed birth orientation"
      );
   }

   @Override
   public void onDisable() {
      this.A();
   }

   public void A() {
      boolean var1 = wm.h;
      ol var10000 = this;
      if (!var1) {
         if (this.v != null) {
            m0.k(this);
            this.v = null;
         }

         var10000 = this;
      }

      var10000.e();
      gw.a("WorldLyrics", "Stopped playback worker and released world text resources");
   }

   public void e() {
      boolean var10000 = wm.h;
      ff var2 = this.Y();
      boolean var1 = var10000;
      ff var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.clear();
   }

   public void w(CameraRenderState var1) {
      com.larpclient.module.ol var10005 = null;
      boolean var2;
      label57: {
         boolean var10000 = wm.h;
         ff var3 = this.Y();
         var2 = var10000;
         ff var7 = var3;
         if (!var2) {
            if (var3 == null) {
               break label57;
            }

            var7 = var3;
         }

         var7.hide();
      }

      Minecraft var4 = getMc();
      ol var8 = this;
      if (!var2) {
         if (!this.isRuntimeActive()) {
            return;
         }

         var8 = this;
      }

      if (!var2) {
         if (!var8.isInGame()) {
            return;
         }

         var8 = this;
      }

      if (!var2) {
         if (!var8.getPlayer().isAlive()) {
            return;
         }

         var8 = this;
      }

      ff var5 = var8.X();
      if (var5 != null) {
         boolean var6;
         m0.t var9;
         label35: {
            label34: {
               var6 = var4.isPaused();
               if (!var6) {
                  var10005 = this;
                  if (var2) {
                     break label34;
                  }

                  if (this.v != null) {
                     var10005 = this;
                     break label34;
                  }
               }

               var9 = null;
               break label35;
            }

            var9 = var10005.v.R();
         }

         var5.prepare(
            var1,
            var4.level,
            var4.player,
            var6,
            var9,
            new ff.s(
               this.o.getValue(),
               this.u.getValue(),
               this.O.getValue().intValue(),
               this.J.getValue(),
               this.E.getValue(),
               this.G.getValue(),
               this.a.getValue(),
               this.A.getValue(),
               this.N.b("Word"),
               this.K.getValue()
            )
         );
      }
   }

   public boolean g() {
      boolean var1 = wm.h;
      ol var10000 = this;
      if (!var1) {
         if (!this.isRuntimeActive()) {
            return false;
         }

         var10000 = this;
      }

      ff var2 = var10000.X();
      ff var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return false;
         }

         var3 = var2;
      }

      boolean var4 = var3.glowing();
      return var1 ? var4 : var4;
   }

   public void p(PoseStack var1, CameraRenderState var2, boolean var3) {
      boolean var4 = wm.h;
      ol var10000 = this;
      if (!var4) {
         if (!this.isRuntimeActive()) {
            return;
         }

         var10000 = this;
      }

      ff var5 = var10000.X();
      ff var6 = var5;
      if (!var4) {
         if (var5 == null) {
            return;
         }

         var6 = var5;
      }

      var6.render(var1, var2, getMc().level, var3, this.A.getValue());
   }

   public void i() {
      boolean var10000 = wm.h;
      ff var2 = this.Y();
      boolean var1 = var10000;
      ff var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.endFrame();
   }

   private ff X() {
      boolean var1 = wm.h;
      ff var2;
      if (n) {
         var2 = x;
         if (!var1) {
            if (x == null) {
               return null;
            }

            var2 = x.get();
         }

         var2 = var2;
      } else {
         var2 = this.r;
      }

      return var2;
   }

   private ff Y() {
      boolean var1 = wm.h;
      ff var2;
      if (n) {
         var2 = R;
         if (!var1) {
            if (R == null) {
               return null;
            }

            var2 = R.get();
         }

         var2 = var2;
      } else {
         var2 = this.r;
      }

      return var2;
   }

   public static void O(Supplier<ff> var0, Supplier<ff> var1) {
      if (!n) {
         throw new IllegalStateException("The streamed World Lyrics host requires its bootstrap marker");
      }

      x = Objects.requireNonNull(var0);
      R = Objects.requireNonNull(var1);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }
}
