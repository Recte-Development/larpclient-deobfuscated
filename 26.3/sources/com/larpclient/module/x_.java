package com.larpclient.module;

import com.larpclient.gw;
import com.larpclient.hf;
import com.larpclient.m0;
import com.larpclient.mt;
import java.util.Iterator;
import java.util.List;
import net.minecraft.client.gui.GuiGraphicsExtractor;

public final class x_ extends Module {
   private static x_ V;
   private final hf b;
   private final i I;
   private final i W;
   private final z G;
   private final f g;
   private final com.larpclient.module.q o;
   private final com.larpclient.module.q w;
   private final com.larpclient.module.q c;
   private m0 B;
   private static  String[] a;
   private static  String[] d;

   public x_() {
      boolean var10000 = wm.h;
      super("Island Lyrics", "Shows the current lyric from Spotify, YouTube Music, Riff or Sonora in a pill you can move. The song title, artist, album and length get sent to LRCLIB to find the lyrics", Category.RENDER, -1);
      boolean var1 = var10000;
      this.b = new hf();
      this.I = this.addSetting(new i("Player", "Desktop app whose song is shown", mt.x.R.P, mt.D));
      this.W = this.addSetting(new i("Display", "Whole line, one word at a time, or the line with sung words lit", hf.f.G.M, hf.f.G.M, hf.f.J.M, hf.f.y.M));
      this.G = this.addSetting(new z("Timing Offset", "Positive shows lyrics earlier, negative later", 0.0, -3.0, 3.0, 0.05).P("s"));
      this.g = this.addSetting(new f("Lyric Color", "Lyric text color", -1250068));
      this.o = this.addSetting(new com.larpclient.module.q("Show Song", "Show the song and artist between lyric lines", true));
      this.w = this.addSetting(new com.larpclient.module.q("Logo", "Spinning client logo on the left", true));
      this.c = this.addSetting(new com.larpclient.module.q("Equalizer", "Moving bars on the right", true));
      V = this;
      this.I.h(var1x -> {
         boolean var2x = wm.h;
         x_ var10000x = this;
         if (!var2x) {
            if (this.B == null) {
               return;
            }

            var10000x = this;
         }

         var10000x.B.B(this, mt.x.U(var1x));
      });
      Runnable var2 = this::o;
      Iterator var3 = List.of(this.W, this.G, this.g, this.o, this.w, this.c).iterator();

      while (true) {
         if (var3.hasNext()) {
            p var4 = (p)var3.next();
            var4.h(var1x -> var2.run());
            if (var1) {
               break;
            }

            if (!var1) {
               continue;
            }
         }

         this.o();
         break;
      }
   }

   private void o() {
      this.b.Q(new hf.g(hf.f.L(this.W.getValue()), this.G.getValue(), this.o.getValue(), this.w.getValue(), this.c.getValue(), this.g.getValue()));
   }

   public static x_ O() {
      return V;
   }

   public static boolean n() {
      boolean var0 = wm.h;
      x_ var10000 = V;
      if (!var0) {
         if (V == null) {
            return false;
         }

         var10000 = V;
      }

      boolean var1 = var10000.isOperational();
      return var0 ? var1 : var1;
   }

   public static boolean B() {
      boolean var0 = wm.h;
      x_ var10000 = V;
      if (!var0) {
         if (V == null) {
            return false;
         }

         var10000 = V;
      }

      boolean var1 = var10000.a();
      return var0 ? var1 : var1;
   }

   @Override
   public String getStatus() {
      boolean var1 = wm.h;
      x_ var10000 = this;
      if (!var1) {
         if (this.B == null) {
            return "Play a song in " + this.I.getValue();
         }

         var10000 = this;
      }

      return var10000.B.R().status();
   }

   @Override
   public void onEnable() {
      this.c();
      this.B = m0.D(this, mt.x.U(this.I.getValue()));
      this.o();
      gw.C(b(-9457, 14094), "Island Lyrics enabled; player={}, display={}, offset={}s, shared lyrics worker", this.I.getValue(), this.W.getValue(), this.G.getValue());
   }

   @Override
   public void onDisable() {
      this.c();
      gw.a(b(-9446, -23924), "Released the shared lyrics worker and reset the pill");
   }

   private void c() {
      boolean var1 = wm.h;
      x_ var10000 = this;
      if (!var1) {
         if (this.B != null) {
            m0.k(this);
            this.B = null;
         }

         var10000 = this;
      }

      var10000.b.M();
   }

   public boolean a() {
      boolean var1 = wm.h;
      x_ var10000 = this;
      if (!var1) {
         if (!this.isRuntimeActive()) {
            return false;
         }

         var10000 = this;
      }

      if (!var1) {
         if (var10000.B == null) {
            return false;
         }

         var10000 = this;
      }

      boolean var2 = var10000.b.t(this.B.R(), System.nanoTime());
      return var1 ? var2 : var2;
   }

   public void U(GuiGraphicsExtractor var1, int var2, int var3, int var4, boolean var5) {
      boolean var6;
      long var7;
      x_ var10;
      label35: {
         boolean var10000 = wm.h;
         var7 = System.nanoTime();
         var6 = var10000;
         boolean var9 = var5;
         if (!var6) {
            if (var5) {
               this.b.W(var1, var2, var3, var4, var7);
               if (!var6) {
                  return;
               }
            }

            var10 = this;
            if (var6) {
               break label35;
            }

            var9 = this.isRuntimeActive();
         }

         if (!var9) {
            return;
         }

         var10 = this;
      }

      if (!var6) {
         if (var10.B == null) {
            return;
         }

         var10 = this;
      }

      var10.b.P(var1, var2, var3, var4, this.B.R(), var7);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }
}
