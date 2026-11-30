package com.larpclient.module;

import com.larpclient.aq;
import com.larpclient.bk;
import com.larpclient.gw;
import com.larpclient.k8;
import com.larpclient.mz;
import java.util.Iterator;
import java.util.List;
import net.minecraft.client.CloudStatus;
import net.minecraft.client.PrioritizeChunkUpdates;
import net.minecraft.server.level.ParticleStatus;

public final class wt extends Module {
   private static wt q;
   public final i o = this.addSetting(new i("Chunk Updates", "Balanced threads terrain updates but keeps player edits immediate; Threaded may delay visible block updates", "Balanced", "Balanced", "Threaded", "Unchanged"));
   public final com.larpclient.module.q R = this.addSetting(new com.larpclient.module.q("Streaming FPS Limit", "Cap gameplay FPS to leave GPU headroom for recording; never raises Minecraft's existing limit", false));
   public final z W = this.addSetting(new z("Streaming FPS", "Gameplay frame limit while recording or streaming", 120.0, 30.0, 240.0, 1.0));
   public final com.larpclient.module.q f = this.addSetting(new com.larpclient.module.q("Aggressive Mode", "Applies the reductions below together while Performance is on. Your video, effect and module settings stay as saved", false));
   public final com.larpclient.module.q b;
   public final f z;
   public final i F;
   public final i s;
   public final com.larpclient.module.q B;
   public final z w;
   private static  String[] a;
   private static  String[] c;

   public wt() {
      super("Performance", "Client effect quality settings always apply. Turn it on for smoother chunk updates and an optional FPS cap for recording", Category.PLAYER, -1);
      boolean var10000 = w8.S;
      this.b = this.addSetting(new com.larpclient.module.q("Single Color Blocks", "Draws solid and cutout terrain in one color with its shapes, face shading and light. Water and glass keep their textures", false));
      this.z = this.addSetting(new f("Block Color", "Terrain color for Single Color Blocks", -4932926));
      this.F = this.addSetting(new i("Particles", "Caps Minecraft's particle setting; Unchanged keeps your video setting", "Decreased", "Unchanged", "Decreased", "Minimal"));
      this.s = this.addSetting(new i("Client Effects", "Caps Larp effect detail and glow; Unchanged keeps your Render quality choices", "Low", "Unchanged", "Low", "Off"));
      this.B = this.addSetting(new com.larpclient.module.q("Hide Clouds", "Skips cloud rendering", true));
      this.w = this.addSetting(new z("Entity Distance", "Share of your entity render distance; 100 keeps it", 100.0, 25.0, 100.0, 5.0));
      q = this;
      this.W.N(this.R::getValue);
      this.o.h(var1x -> this.j());
      boolean var1 = var10000;
      this.R.h(var1x -> this.j());
      this.W.h(var1x -> this.j());
      Iterator var2 = this.X().iterator();

      while (true) {
         if (var2.hasNext()) {
            p var3 = (p)var2.next();
            if (var1) {
               break;
            }

            if (!var1) {
               if (var3 != this.f) {
                  var3.N(this.f::getValue);
               }

               var3.h(var1x -> this.j());
            }

            if (!var1) {
               continue;
            }
         }

         this.z.N(() -> {
            boolean var1x = w8.S;
            Object var10000x = this;
            if (!var1x) {
               if (!this.f.getValue()) {
                  return false;
               }

               var10000x = this.b.getValue();
            }

            boolean var2x = (Boolean)var10000x;
            return var1x ? var2x : var2x;
         });
         bk.b = wt::g;
         break;
      }
   }

   public List<p<?>> W() {
      return List.of(this.o, this.R, this.W);
   }

   public List<p<?>> X() {
      return List.of(this.f, this.b, this.z, this.F, this.s, this.B, this.w);
   }

   public List<p<?>> F() {
      i var1 = new i("Bloom", "Glow quality for effects that request bloom", bk.F.name(), "Off", "Low", "Medium", "High", "Ultra");
      var1.h(var0 -> bk.F = bk.z.valueOf(var0));
      i var2 = new i("Blur", "Blur quality behind the ClickGUI window and HUD panels", bk.i.name(), "Off", "Low", "Medium", "High", "Ultra");
      var2.h(var0 -> bk.i = bk.z.valueOf(var0));
      bk.z var3 = k8.E();
      i var4 = new i(
         "Effects",
         "Particle detail, glow and refraction for trails and weather",
         var3 == bk.z.l ? "Balanced" : var3.name(),
         "Off",
         "Low",
         "Balanced",
         "High",
         "Ultra"
      );
      var4.h(var1x -> {
         boolean var2x;
         bk.z var5x;
         label35: {
            var2x = w8.S;
            String var10000 = var1x;
            if (!var2x) {
               if (var1x.equals("Balanced")) {
                  var5x = bk.z.l;
                  break label35;
               }

               var10000 = var1x;
            }

            var5x = bk.z.valueOf(var10000);
         }

         bk.z var3x = var5x;
         var5x = var3x;
         if (!var2x) {
            if (mz.b(var3x)) {
               return;
            }

            var5x = mz.c().Zu;
         }

         String var7;
         label23: {
            bk.z var4x = var5x;
            bk.z var10001 = var4x;
            if (!var2x) {
               if (var4x == bk.z.l) {
                  var7 = "Balanced";
                  break label23;
               }

               var10001 = var4x;
            }

            var7 = var10001.name();
         }

         var4.setValue(var7);
      });
      com.larpclient.module.q var5 = new com.larpclient.module.q("Soft particles", "Fade glow and smoke where they meet solid surfaces", aq.d);
      var5.h(var1x -> {
         if (!mz.Y(var1x)) {
            var5.setValue(mz.c().m);
         }
      });
      return List.of(var1, var2, var4, var5);
   }

   public static PrioritizeChunkUpdates C(PrioritizeChunkUpdates var0) {
      wt var2 = q;
      boolean var1 = w8.S;
      wt var10000 = var2;
      if (!var1) {
         if (var2 == null) {
            return var0;
         }

         var10000 = var2;
      }

      if (!var1) {
         if (!var10000.isRuntimeActive()) {
            return var0;
         }

         var10000 = var2;
      }

      if (!var1) {
         if (var10000.o.b("Threaded")) {
            return PrioritizeChunkUpdates.NONE;
         }

         var10000 = var2;
      }

      if (var10000.o.b("Balanced")) {
         if (var1) {
            return var0;
         }

         if (var0 == PrioritizeChunkUpdates.NEARBY) {
            return PrioritizeChunkUpdates.PLAYER_AFFECTED;
         }
      }

      return var0;
   }

   private static wt h() {
      wt var1 = q;
      boolean var0 = w8.S;
      Object var10000 = var1;
      if (!var0) {
         if (var1 == null) {
            return null;
         }

         var10000 = var1;
      }

      if (!var0) {
         if (!((wt)var10000).isRuntimeActive()) {
            return null;
         }

         if (var0) {
            return var1;
         }

         var10000 = var1.f.getValue();
      }

      return (Boolean)var10000 ? var1 : null;
   }

   public static boolean q() {
      boolean var10000 = w8.S;
      wt var1 = h();
      boolean var0 = var10000;
      Object var2 = var1;
      if (!var0) {
         if (var1 == null) {
            return false;
         }

         var2 = var1.b.getValue();
      }

      boolean var3 = (Boolean)var2;
      return var0 ? var3 : var3;
   }

   public static int Z() {
      wt var1 = q;
      boolean var0 = w8.S;
      Object var10000 = var1;
      if (!var0) {
         if (var1 == null) {
            return -4932926;
         }

         var10000 = var1.z.getValue();
      }

      return (Integer)var10000;
   }

   public static ParticleStatus Q(ParticleStatus var0) {
      boolean var10000 = w8.S;
      wt var2 = h();
      boolean var1 = var10000;
      wt var4 = var2;
      if (!var1) {
         if (var2 == null) {
            return var0;
         }

         var4 = var2;
      }

      i var5 = var4.F;
      if (!var1) {
         if (var4.F.b("Unchanged")) {
            return var0;
         }

         var5 = var2.F;
      }

      ParticleStatus var3 = var5.b("Minimal") ? ParticleStatus.MINIMAL : ParticleStatus.DECREASED;
      ParticleStatus var6 = var0;
      if (!var1) {
         var6 = var0.ordinal() >= var3.ordinal() ? var0 : var3;
      }

      return var6;
   }

   public static CloudStatus Q(CloudStatus var0) {
      boolean var10000 = w8.S;
      wt var2 = h();
      boolean var1 = var10000;
      Object var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return var0;
         }

         var3 = var2.B.getValue();
      }

      return (Boolean)var3 ? CloudStatus.OFF : var0;
   }

   public static double f(double var0) {
      wt var2 = h();
      return var2 == null ? var0 : var0 * var2.w.getValue() / 100.0;
   }

   public static bk.z g() {
      boolean var10000 = w8.S;
      wt var1 = h();
      boolean var0 = var10000;
      wt var2 = var1;
      if (!var0) {
         if (var1 == null) {
            return null;
         }

         var2 = var1;
      }

      i var3 = var2.s;
      String var10001 = "Unchanged";
      if (!var0) {
         if (var3.b(var10001)) {
            return null;
         }

         var3 = var1.s;
         var10001 = "Off";
      }

      return var3.b(var10001) ? bk.z.s : bk.z.v;
   }

   public static int V(int var0) {
      wt var2 = q;
      boolean var1 = w8.S;
      Object var10000 = var2;
      if (!var1) {
         if (var2 == null) {
            return var0;
         }

         var10000 = var2;
      }

      if (!var1) {
         if (!((wt)var10000).isRuntimeActive()) {
            return var0;
         }

         var10000 = var2.R.getValue();
      }

      byte var3 = (Boolean)var10000;
      if (var1) {
         return var3;
      } else {
         return var3 != 0 ? Math.min(var0, var2.W.getValue().intValue()) : var0;
      }
   }

   private void j() {
      boolean var1 = w8.S;
      wt var10000 = this;
      if (!var1) {
         if (!this.isRuntimeActive()) {
            return;
         }

         var10000 = this;
      }

      var10000.I();
   }

   private void I() {
      java.lang.String var3 = null;
      boolean var1;
      Double var2;
      String var10000;
      String var10001;
      Object[] var10002;
      label34: {
         var1 = w8.S;
         var10000 = "Performance";
         var10001 = "Chunk updates={}; recording FPS limit={}";
         var10002 = new Object[]{this.o.getValue(), null};
         var2 = this.R;
         if (!var1) {
            if (!this.R.getValue()) {
               var2 = "off";
               break label34;
            }

            var2 = this.W.getValue();
         }

         var2 = var2.intValue();
      }

      Object[] var10003;
      byte var10004;
      label27: {
         var10002[1] = var2;
         if (!var1) {
            gw.C(var10000, var10001, var10002);
            if (!this.f.getValue()) {
               return;
            }

            var10000 = "Performance";
            var10001 = "Aggressive: single color={} ({}), particles={}, client effects={}, clouds={}, entity distance={}%";
            var10002 = new Object[]{this.b.getValue(), null, null, null, null, null};
            var10003 = var10002;
            var10004 = 1;
            var3 = this.z.getValueAsString();
            if (var1) {
               break label27;
            }

            var10002[1] = var3;
            var10002[2] = this.F.getValue();
            var10002[3] = this.s.getValue();
         }

         var10003 = var10002;
         var10004 = 4;
         var3 = this.B.getValue() ? "hidden" : "unchanged";
      }

      var10003[var10004] = var3;
      var10002[5] = this.w.getValue().intValue();
      gw.C(var10000, var10001, var10002);
   }

   @Override
   public void onEnable() {
      this.I();
   }

   @Override
   public void onDisable() {
      gw.C("Performance", "Native render policy released; video preferences retained");
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }
}
