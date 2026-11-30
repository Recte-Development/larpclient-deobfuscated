package com.larpclient.module;

import com.larpclient.ae;
import com.larpclient.g6;
import com.larpclient.gw;
import com.larpclient.q2;
import com.larpclient.loader.fi;
import com.larpclient.loader.features.q8.b8;
import com.mojang.blaze3d.vertex.PoseStack;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.function.Supplier;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.world.entity.LivingEntity;

public class wx extends Module {
   private static  boolean l;
   private static Supplier<fi> r;
   private static Supplier<fi> y;
   private final com.larpclient.module.q U = this.addSetting(new com.larpclient.module.q("Players", "Apply to players", true));
   private final com.larpclient.module.q i = this.addSetting(new com.larpclient.module.q("Mobs", "Apply to mobs", false));
   private final z m = this.addSetting(new z("Red", "Red color component", 1.0, 0.0, 1.0, 0.05));
   private final z F = this.addSetting(new z("Green", "Green color component", 0.3, 0.0, 1.0, 0.05));
   private final z x = this.addSetting(new z("Blue", "Blue color component", 0.3, 0.0, 1.0, 0.05));
   private final com.larpclient.module.q R = this.addSetting(new com.larpclient.module.q("Theme Colors", "Use the live Larp accent instead of RGB", true));
   private final z C = this.addSetting(new z("Range", "Maximum material distance", 128.0, 16.0, 512.0, 16.0));
   private final z Y = this.addSetting(new z("Visible Opacity", "Material strength on visible surfaces", 0.3, 0.0, 1.0, 0.05));
   private final z h = this.addSetting(new z("Hidden Opacity", "Material strength behind walls", 0.55, 0.0, 1.0, 0.05));
   private final f T;
   private final com.larpclient.module.q Q;
   private final com.larpclient.module.q N;
   private final z w;
   public final ae j;
   private final com.larpclient.module.q G;
   private final com.larpclient.module.q o;
   public final i D;
   public final z V;
   public final z P;
   private final fi.r L;
   private final fi X;
   private static wx I;
   private static  String[] a;
   private static  String[] b;

   public wx() {
      super("Chams", "Puts animated outlines, glow and colored surfaces on entities", Category.RENDER, -1);
      boolean var10000 = wm.h;
      this.T = this.addSetting(new f("Hidden Color", "Color of occluded surfaces", -1077331));
      this.Q = this.addSetting(new com.larpclient.module.q("Through Walls", "Draw the occluded material pass", true));
      this.N = this.addSetting(new com.larpclient.module.q("Outline", "Add a vanilla silhouette outline", false));
      this.w = this.addSetting(new z("Max Entities", "Nearest models drawn", 32.0, 8.0, 128.0, 8.0));
      wx var2 = this;
      this.j = new ae(var1x -> var2.addSetting(var1x));
      this.G = this.addSetting(new com.larpclient.module.q("Render Self", "Include your model in third person", false));
      this.o = this.addSetting(new com.larpclient.module.q("Team Colors", "Use entity team colors instead of the gradient", false));
      boolean var1 = var10000;
      this.D = this.addSetting(
         new i(
            "Style",
            "Surface look inside the outline",
            "Gradient",
            "Gradient",
            "Plasma",
            "Force Field",
            "Fracture",
            "Galaxy",
            "Wireframe"
         )
      );
      this.V = this.addSetting(new z("Style Opacity", "Style strength over the model", 0.85, 0.0, 1.0, 0.05));
      this.P = this.addSetting(new z("Pattern Scale", "Pattern cells per skin area; higher is finer", 1.0, 0.25, 4.0, 0.05));
      this.L = new fi.r(this.U, this.i, this.C, this.w, this.j, this.G, this.o, this.D, this.V, this.P, this.Q);
      this.X = l ? null : new b8();
      I = this;
      Iterator var4 = List.of(this.m, this.F, this.x, this.R, this.Y, this.h, this.T, this.N).iterator();

      while (true) {
         if (var4.hasNext()) {
            p var3 = (p)var4.next();
            var3.N(() -> false);
            if (var1) {
               break;
            }

            if (!var1) {
               continue;
            }
         }

         this.j.Q.N(() -> {
            boolean var1x = wm.h;
            boolean var10000x = this.o.getValue();
            if (!var1x) {
               var10000x = !var10000x;
            }

            return var10000x;
         });
         this.j.x.N(() -> {
            boolean var1x = wm.h;
            boolean var10000x = this.o.getValue();
            if (!var1x) {
               var10000x = !var10000x;
            }

            return var10000x;
         });
         this.j.i.N(() -> this.D.b("Gradient"));
         this.V.N(() -> {
            boolean var1x = wm.h;
            boolean var10000x = this.D.b("Gradient");
            if (!var1x) {
               var10000x = !var10000x;
            }

            return var10000x;
         });
         this.P.N(() -> {
            boolean var1x = wm.h;
            boolean var10000x = this.D.b("Gradient");
            if (!var1x) {
               var10000x = !var10000x;
            }

            return var10000x;
         });
         this.D.h(var0 -> gw.C("Chams", "Style: {}", var0));
         break;
      }
   }

   public static wx l() {
      return I;
   }

   @Override
   public void onEnable() {
      gw.C("Chams", "Enabled with style {}; nearest model surfaces, stable wall visibility and native skin retained", this.D.getValue());
   }

   public List<p<?>> N() {
      return List.of(this.U, this.i, this.G);
   }

   public List<p<?>> x() {
      return List.of(this.o, this.j.Q, this.j.x);
   }

   public List<p<?>> s() {
      return List.of(this.Q);
   }

   public List<p<?>> y() {
      return List.of(this.C, this.w);
   }

   public boolean u() {
      boolean var1 = wm.h;
      Object var10000 = this;
      if (!var1) {
         if (!this.isOperational()) {
            return false;
         }

         var10000 = this.U.getValue();
      }

      boolean var2 = (Boolean)var10000;
      return var1 ? var2 : var2;
   }

   public boolean H() {
      boolean var1 = wm.h;
      Object var10000 = this;
      if (!var1) {
         if (!this.isOperational()) {
            return false;
         }

         var10000 = this.i.getValue();
      }

      boolean var2 = (Boolean)var10000;
      return var1 ? var2 : var2;
   }

   public float u$F() {
      return this.m.getValue().floatValue();
   }

   public float a() {
      return this.F.getValue().floatValue();
   }

   public float P() {
      return this.x.getValue().floatValue();
   }

   @com.larp.l
   public int r(LivingEntity var1) {
      return 0;
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @com.larp.l
   public void j(float var1, Frustum var2) {
      boolean var10000 = wm.h;
      long var4 = q2.W();
      boolean var3 = var10000;
      boolean var10 = false /* VF: Semaphore variable */;

      try {
         label66: {
            label79: {
               var10 = true;
               wx var16 = this;
               if (!var3) {
                  if (!this.isRuntimeActive()) {
                     break label79;
                  }

                  var16 = this;
               }

               var10000 = var16.isInGame();
               if (var3) {
                  break label66;
               }

               if (var10000) {
                  var10000 = true;
                  break label66;
               }
            }

            var10000 = false;
         }

         boolean var6 = var10000;
         fi var7 = var6 ? this.i() : this.K();
         if (var3) {
            var10 = false;
            return;
         }

         if (var7 != null) {
            var7.prepare(this.L, var1, var2, var6);
            var10 = false;
         } else {
            var10 = false;
         }
      } finally {
         if (var10) {
            q2.h(b(16295, 23659), var4);
         }
      }

      q2.h("Chams prepare", var4);
   }

   public void J(PoseStack var1, g6 var2, float var3) {
      wx var10000 = null;
      boolean var4;
      fi var6;
      label38: {
         label37: {
            label41: {
               var4 = wm.h;
               var10000 = this;
               if (!var4) {
                  if (!this.isRuntimeActive()) {
                     break label41;
                  }

                  var10000 = this;
               }

               if (var4) {
                  break label37;
               }

               if (var10000.isInGame()) {
                  var10000 = this;
                  break label37;
               }
            }

            var6 = null;
            break label38;
         }

         var6 = var10000.i();
      }

      label24: {
         fi var5 = var6;
         var6 = var5;
         if (!var4) {
            if (var5 == null) {
               break label24;
            }

            var6 = var5;
         }

         if (var6.render(var1, var2, mc.level, mc.player)) {
            return;
         }
      }

      this.d();
   }

   public void d() {
      boolean var1 = wm.h;
      fi var2 = this.K();
      if (!var1) {
         if (var2 != null) {
            var2.clear();
         }

         this.j.R();
      }
   }

   @Override
   public void onDisable() {
      this.d();
   }

   @Override
   public void onTick() {
      boolean var1 = wm.h;
      wx var10000 = this;
      if (!var1) {
         if (!this.isInGame()) {
            this.d();
            return;
         }

         var10000 = this;
      }

      fi var2 = var10000.K();
      fi var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      if (var3.stale(mc.level, mc.player)) {
         this.d();
      }
   }

   private fi i() {
      boolean var1 = wm.h;
      fi var2;
      if (l) {
         var2 = r;
         if (!var1) {
            if (r == null) {
               return null;
            }

            var2 = r.get();
         }

         var2 = var2;
      } else {
         var2 = this.X;
      }

      return var2;
   }

   private fi K() {
      boolean var1 = wm.h;
      fi var2;
      if (l) {
         var2 = y;
         if (!var1) {
            if (y == null) {
               return null;
            }

            var2 = y.get();
         }

         var2 = var2;
      } else {
         var2 = this.X;
      }

      return var2;
   }

   public static void k(Supplier<fi> var0, Supplier<fi> var1) {
      if (!l) {
         throw new IllegalStateException("The streamed Chams host requires its bootstrap marker");
      }

      r = Objects.requireNonNull(var0);
      y = Objects.requireNonNull(var1);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }
}
