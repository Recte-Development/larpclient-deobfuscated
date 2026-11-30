package com.larpclient.module;

import com.larpclient.gw;
import com.larpclient.loader.fs;
import com.larpclient.loader.features.q8.m5;
import com.mojang.blaze3d.vertex.PoseStack;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.function.Supplier;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.world.entity.Avatar;

public final class w1 extends Module {
   private static  boolean Y;
   private static Supplier<fs> C;
   private static Supplier<fs> y;
   public static  String[] a;
   public static final String J = "From Name";
   private static w1 n;
   private final vp v;
   private final i x;
   private final z N;
   private final z k;
   private final z T;
   private final h g;
   private final com.larpclient.module.q z;
   private final com.larpclient.module.q E;
   private final com.larpclient.module.q f;
   private final com.larpclient.module.q R;
   private final com.larpclient.module.q M;
   private final z u;
   private final com.larpclient.module.q o;
   private final z m;
   private final com.larpclient.module.q d;
   private final h h;
   private final fs U;
   private final fs.s l;
   private fs t;
   private static  String[] b;
   private static  String[] c;

   public w1() {
      super("Fake Girlfriend", "Spawns a fake girlfriend who follows you around and keeps wanting to hug you", Category.PLAYER, -1);
      boolean var10000 = w8.S;
      this.v = this.addSetting(new vp("Name", "Name shown above her head and in her chat lines", "LarpGF").u(var0 -> {
         boolean var1x = w8.S;
         boolean var10000x = x3.H(var0);
         if (!var1x) {
            var10000x = !var10000x;
         }

         return var10000x;
      }, "Use 1 to 16 letters, digits or underscores").z("Name"));
      boolean var1 = var10000;
      this.x = this.addSetting(new i("Skin", "A vanilla slim skin, or From Name to copy the Minecraft account with her name", "Alex", u()));
      this.N = this.addSetting(new z("Height", "Her size next to yours", 93.0, 80.0, 100.0, 1.0).P("%"));
      this.k = this.addSetting(new z("Hug Every", "Time between the hugs she asks for; she waits until you stand still", 20.0, 5.0, 120.0, 1.0).P("s"));
      this.T = this.addSetting(new z("Hug Length", "How long each hug lasts", 3.0, 1.0, 10.0, 0.5).P("s"));
      this.g = this.addSetting(new h("Hug Key", "Press to ask her for a hug; she comes over as soon as you stand still", -1));
      this.z = this.addSetting(new com.larpclient.module.q("Hug Back", "Your own avatar hugs her back, seen in third person", true));
      this.E = this.addSetting(new com.larpclient.module.q("Hearts", "Hearts float up while you hug", true));
      this.f = this.addSetting(new com.larpclient.module.q("Messages", "She says cute things in your chat; only you see them", true));
      this.R = this.addSetting(new com.larpclient.module.q("Copy Emotes", "She dances along when you play an emote; held props come along", true));
      this.M = this.addSetting(new com.larpclient.module.q("Boobs", "Two chest blobs made from her skin", true));
      this.u = this.addSetting(new z("Boobs Size", "How big her boobs are", 1.0, 0.5, 2.5, 0.05));
      this.o = this.addSetting(new com.larpclient.module.q("Butt", "Two round cheeks made from her pants", true));
      this.m = this.addSetting(new z("Butt Size", "How big her butt is", 1.0, 0.5, 2.5, 0.05));
      this.d = this.addSetting(new com.larpclient.module.q("Jiggle Physics", "They bounce and sway as she walks, jumps and hugs you", true));
      this.h = this.addSetting(new h("Cracking Girlfriend", "Play the two-avatar animation while standing on open ground", -1));
      this.U = Y ? null : new m5();
      this.l = new w1.y();
      n = this;
      this.v.h(var1x -> this.p());
      this.N.h(var1x -> {
         boolean var10000x = w8.S;
         fs var3x = this.N();
         boolean var2x = var10000x;
         fs var4 = var3x;
         if (!var2x) {
            if (var3x == null) {
               return;
            }

            var4 = var3x;
         }

         var4.resize(this.l);
      });
      this.k.h(var1x -> {
         boolean var10000x = w8.S;
         fs var3x = this.N();
         boolean var2x = var10000x;
         fs var4 = var3x;
         if (!var2x) {
            if (var3x == null) {
               return;
            }

            var4 = var3x;
         }

         var4.hugEveryChanged(this.l);
      });
      x1.W(var0 -> {
         boolean var1x;
         w1 var5;
         label64: {
            w1 var2x = n;
            var1x = w8.S;
            var5 = var2x;
            if (!var1x) {
               if (var2x == null) {
                  return false;
               }

               var5 = var2x;
            }

            boolean var4 = var5.isRuntimeActive();
            if (var1x) {
               return var4;
            }

            if (var4) {
               var5 = var2x;
               if (var1x) {
                  break label64;
               }

               if (var2x.R.getValue()) {
                  var5 = var2x;
                  break label64;
               }
            }

            return false;
         }

         fs var3x = var5.N();
         fs var6 = var3x;
         if (!var1x) {
            if (var3x == null) {
               return false;
            }

            var6 = var3x;
         }

         boolean var7 = var6.owns(var0);
         return var1x ? var7 : var7;
      });
      this.u.N(this.M::getValue);
      this.m.N(this.o::getValue);
      Iterator var2 = this.l().iterator();

      while (true) {
         if (var2.hasNext()) {
            p var3 = (p)var2.next();
            var3.h(
               var1x -> gw.C("FakeGirlfriend", "Figure: boobs={} at {}, butt={} at {}, jiggle={}", this.M.getValue(), this.u.getValue(), this.o.getValue(), this.m.getValue(), this.d.getValue())
            );
            if (var1) {
               break;
            }

            if (!var1) {
               continue;
            }

            Module.Z = !Module.Z;
         }

         wy.N(w1::Z, w1::n);
         break;
      }
   }

   private static boolean Z() {

      w1 var1 = n;
      boolean var0 = w8.S;
      Object var10000 = var1;
      if (!var0) {
         if (var1 == null) {
            return false;
         }

         var10000 = var1;
      }

      if (!var0) {
         if (!((w1)var10000).isEnabled()) {
            return false;
         }

         var10000 = var1.M.getValue();
      }

      boolean var2 = (Boolean)var10000;
      if (var0) {
         return var2;
      }

      if (var2) {
         return true;
      }

      var2 = var1.o.getValue();
      return var0 ? var2 : var2;
   }

   private static boolean n(Object var0, float[] var1) {
      boolean var2;
      w1 var3;
      w1 var6;
      label90: {
         var3 = n;
         var2 = w8.S;
         var6 = var3;
         if (!var2) {
            if (var3 == null) {
               return false;
            }

            var6 = var3;
         }

         boolean var5 = var6.isEnabled();
         if (var2) {
            return var5;
         }

         if (var5) {
            var6 = var3;
            if (var2) {
               break label90;
            }

            if (var3.isRuntimeActive()) {
               var6 = var3;
               break label90;
            }
         }

         return false;
      }

      fs var4 = var6.N();
      fs var7 = var4;
      if (!var2) {
         if (var4 == null) {
            return false;
         }

         var7 = var4;
      }

      boolean var8 = var7.owns(var0);
      if (var2) {
         return var8;
      }

      if (var8) {
         float var9;
         label47: {
            Object var10002 = var3;
            if (!var2) {
               if (!var3.M.getValue()) {
                  var9 = 0.0F;
                  break label47;
               }

               var10002 = var3.u.getValue();
            }

            var9 = ((Double)var10002).floatValue();
         }

         label41: {
            var1[0] = var9;
            Object var10 = var3.o.getValue();
            if (!var2) {
               if (!(Boolean)var10) {
                  var9 = 0.0F;
                  break label41;
               }

               var10 = var3.m.getValue();
            }

            var9 = ((Double)var10).floatValue();
         }

         var1[1] = var9;
         var1[2] = var3.d.getValue() ? 1.0F : 0.0F;
         return true;
      } else {
         return false;
      }
   }

   private static String[] u() {
      String[] var0 = Arrays.copyOf(a, a.length + 1);
      var0[a.length] = "From Name";
      return var0;
   }

   public List<p<?>> b() {
      return List.of(this.v, this.x, this.N);
   }

   public List<p<?>> L() {
      return List.of(this.k, this.T, this.g, this.z);
   }

   public List<p<?>> h() {
      return List.of(this.E, this.f, this.R, this.h);
   }

   public List<p<?>> l() {
      return List.of(this.M, this.u, this.o, this.m, this.d);
   }

   @Override
   public Set<com.larpclient.module.y> getNetworkImpacts() {
      return Set.of(com.larpclient.module.y.Z);
   }

   @Override
   public String getStatus() {
      boolean var1 = w8.S;
      w1 var10000 = this;
      if (!var1) {
         if (!this.isRuntimeActive()) {
            return "";
         }

         var10000 = this;
      }

      fs var2 = var10000.N();
      fs var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return "";
         }

         var3 = var2;
      }

      return var3.status();
   }

   public static boolean f(String var0) {
      w1 var2 = n;
      boolean var1 = w8.S;
      w1 var10000 = var2;
      if (!var1) {
         if (var2 == null) {
            return false;
         }

         var10000 = var2;
      }

      if (!var1) {
         if (!var10000.isRuntimeActive()) {
            return false;
         }

         var10000 = var2;
      }

      fs var3 = var10000.N();
      fs var4 = var3;
      if (!var1) {
         if (var3 == null) {
            return false;
         }

         var4 = var3;
      }

      boolean var5 = var4.isGirlfriend(var0);
      return var1 ? var5 : var5;
   }

   @Override
   public void onEnable() {
      this.S();
      if (this.t == null) {
         gw.C("FakeGirlfriend", "Enabled; the girlfriend spawns once its implementation attaches");
      }
   }

   @Override
   public void onDisable() {
      fs var2 = this.Y();
      boolean var10000 = w8.S;
      this.t = null;
      boolean var1 = var10000;
      fs var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.remove();
   }

   @Override
   public void onTick() {
      boolean var10000 = w8.S;
      LocalPlayer var2 = this.getPlayer();
      boolean var1 = var10000;
      ClientLevel var3 = getMc().level;
      if (var2 != null && var3 != null) {
         w1 var4 = this;
         if (!var1) {
            this.S();
            if (this.t == null) {
               return;
            }

            var4 = this;
         }

         var4.t.tick(var2, var3, this.l);
      }
   }

   private void S() {
      boolean var10000 = w8.S;
      fs var2 = this.U();
      boolean var1 = var10000;
      LocalPlayer var3 = getMc().player;
      fs var4 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var4 = var2;
      }

      if (var4 != this.t && var3 != null) {
         w1 var5 = this;
         if (!var1) {
            if (this.t != null) {
               gw.C("FakeGirlfriend", "Implementation replaced; spawning again");
               this.t.remove();
            }

            var5 = this;
         }

         var5.t = var2;
         var2.spawn(var3, this.l);
      }
   }

   private void p() {
      boolean var1 = w8.S;
      w1 var10000 = this;
      if (!var1) {
         if (!this.isRuntimeActive()) {
            return;
         }

         var10000 = this;
      }

      fs var2 = var10000.N();
      fs var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.rename(this.getPlayer(), this.l);
   }

   public static void o(Avatar var0, AvatarRenderState var1, float var2) {
      w1 var4 = n;
      boolean var3 = w8.S;
      w1 var10000 = var4;
      if (!var3) {
         if (var4 == null) {
            return;
         }

         var10000 = var4;
      }

      if (!var3) {
         if (!var10000.isRuntimeActive()) {
            return;
         }

         var10000 = var4;
      }

      fs var5 = var10000.N();
      fs var6 = var5;
      if (!var3) {
         if (var5 == null) {
            return;
         }

         var6 = var5;
      }

      var6.extract(var0, var1, var2, var4.l);
   }

   public static void D(AvatarRenderState var0, PoseStack var1, SubmitNodeCollector var2, int var3) {
      w1 var5 = n;
      boolean var4 = w8.S;
      w1 var10000 = var5;
      if (!var4) {
         if (var5 == null) {
            return;
         }

         var10000 = var5;
      }

      if (!var4) {
         if (!var10000.isRuntimeActive()) {
            return;
         }

         var10000 = var5;
      }

      fs var6 = var10000.N();
      fs var7 = var6;
      if (!var4) {
         if (var6 == null) {
            return;
         }

         var7 = var6;
      }

      var7.submitProp(var0, var1, var2, var3);
   }

   private fs N() {
      boolean var10000 = w8.S;
      fs var2 = this.Y();
      boolean var1 = var10000;
      fs var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return null;
         }

         var3 = var2;
      }

      if (var1) {
         return var3;
      } else {
         return var3 == this.t ? var2 : null;
      }
   }

   private fs U() {
      boolean var1 = w8.S;
      fs var2;
      if (Y) {
         var2 = C;
         if (!var1) {
            if (C == null) {
               return null;
            }

            var2 = C.get();
         }

         var2 = var2;
      } else {
         var2 = this.U;
      }

      return var2;
   }

   private fs Y() {
      boolean var1 = w8.S;
      fs var2;
      if (Y) {
         var2 = y;
         if (!var1) {
            if (y == null) {
               return null;
            }

            var2 = y.get();
         }

         var2 = var2;
      } else {
         var2 = this.U;
      }

      return var2;
   }

   public static void G(Supplier<fs> var0, Supplier<fs> var1) {
      if (!Y) {
         throw new IllegalStateException("The streamed Fake Girlfriend host requires its bootstrap marker");
      }

      C = Objects.requireNonNull(var0);
      y = Objects.requireNonNull(var1);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }

   private final class y implements fs.s {
      @Override
      public String name() {
         return w1.this.v.getValue();
      }

      @Override
      public String skin() {
         return w1.this.x.getValue();
      }

      @Override
      public double height() {
         return w1.this.N.getValue();
      }

      @Override
      public double hugEvery() {
         return w1.this.k.getValue();
      }

      @Override
      public double hugLength() {
         return w1.this.T.getValue();
      }

      @Override
      public int hugKey() {
         return w1.this.g.getValue();
      }

      @Override
      public boolean hugBack() {
         return w1.this.z.getValue();
      }

      @Override
      public boolean hearts() {
         return w1.this.E.getValue();
      }

      @Override
      public boolean messages() {
         return w1.this.f.getValue();
      }

      @Override
      public boolean copyEmotes() {
         return w1.this.R.getValue();
      }

      @Override
      public int crackingKey() {
         return w1.this.h.getValue();
      }
   }
}
