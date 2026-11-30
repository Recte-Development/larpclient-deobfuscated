package com.larpclient;

import com.larpclient.module.Category;
import com.larpclient.module.Module;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;
import java.util.function.Supplier;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderEvents;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderEvents.BeforeGizmos;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.server.IntegratedServer;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.storage.LevelResource;

public final class ge extends Module {
   private static  boolean r;
   private static Supplier<com.larpclient.loader.r> L;
   private static  int[] X;
   private final com.larpclient.module.q p = this.addSetting(new com.larpclient.module.q(b(-9599, 4716), b(-9575, 15354), true));
   private final com.larpclient.module.q u = this.addSetting(new com.larpclient.module.q(b(-9569, 31335), b(-9584, -15242), false));
   private final com.larpclient.module.q R = this.addSetting(new com.larpclient.module.q(b(-9572, -7248), b(-9587, 3297), true));
   private final com.larpclient.module.q M = this.addSetting(new com.larpclient.module.q(b(-9591, 20934), b(-9596, 295), true));
   private final com.larpclient.module.z h;
   private final com.larpclient.module.h C;
   private final com.larpclient.loader.r i;
   private final ge.a W;
   private h8 f;
   private boolean K;
   private Object V;
   private String d;
   public static boolean T;
   private static  String[] a;
   private static  String[] b;

   public ge() {
      super(b(-9598, 4109), b(-9592, -8361), Category.RENDER, -1);
      boolean var10000 = T;
      this.h = this.addSetting(new com.larpclient.module.z(b(-9586, -8211), b(-9594, -29652), 1.0, 0.5, 2.0, 0.1));
      this.C = this.addSetting(new com.larpclient.module.h(b(-9597, -22696), b(-9589, -25494), -1));
      boolean var1 = var10000;
      this.i = r ? null : new com.larpclient.loader.features.q8.mk();
      this.W = new ge.a();
      this.M.N(this.R::getValue);
      this.h.N(this.R::getValue);
      LevelRenderEvents.BEFORE_GIZMOS.register((BeforeGizmos)var1x -> this.X());
      HudElementRegistry.addLast(Identifier.fromNamespaceAndPath(b(-9595, 24582), b(-9577, 9877)), this::J);
      if (var1) {
         Module.Z = !Module.Z;
      }
   }

   public List<com.larpclient.module.p<?>> m() {
      return List.of(this.p, this.u, this.R, this.M, this.h);
   }

   public List<com.larpclient.module.p<?>> L() {
      return List.of(this.C);
   }

   private h8 b() {
      boolean var1 = T;
      ge var10000 = this;
      if (!var1) {
         if (this.f == null) {
            this.f = new h8(FabricLoader.getInstance().getConfigDir().resolve(b(-9571, -17978)).resolve(b(-9578, -10089)));
         }

         var10000 = this;
      }

      return var10000.f;
   }

   public String r() {
      boolean var1 = T;
      ge var10000 = this;
      if (!var1) {
         if (this.isInGame()) {
            Minecraft var3 = mc;
            if (!var1) {
               if (mc.level == this.V) {
                  return this.d;
               }

               this.V = mc.level;
               var3 = mc;
            }

            label34: {
               IntegratedServer var2 = var3.getSingleplayerServer();
               if (!var1) {
                  if (var2 == null) {
                     break label34;
                  }

                  this.d = h8.Y(String.valueOf(var2.getWorldPath(LevelResource.ROOT).normalize().getFileName()));
               }

               if (!var1) {
                  return this.d;
               }
            }

            String var4;
            label26: {
               Minecraft var10001 = mc;
               if (!var1) {
                  if (mc.getCurrentServer() == null) {
                     var4 = null;
                     break label26;
                  }

                  var10001 = mc;
               }

               var4 = var10001.getCurrentServer().ip;
            }

            this.d = h8.a(var4);
            return this.d;
         }

         this.V = null;
         var10000 = this;
      }

      var10000.d = null;
      return null;
   }

   public boolean L$Z() {
      return this.isInGame() && mc.getSingleplayerServer() == null;
   }

   public List<af> J() {
      String var1 = this.r();
      return var1 == null ? List.of() : this.b().Z(var1);
   }

   public Optional<af> w(String var1) {
      String var2 = this.r();
      return var2 == null ? Optional.empty() : this.b().O(var2, var1);
   }

   public boolean x() {
      boolean var10000 = T;
      String var2 = this.r();
      boolean var1 = var10000;
      if (var2 != null) {
         var10000 = this.b().M(var2);
         if (var1) {
            return var10000;
         }

         if (var10000) {
            return true;
         }
      }

      return false;
   }

   public String K() {
      return this.b().J();
   }

   public int X() {
      return X[this.J().size() % X.length];
   }

   public String L$String() {
      boolean var1 = T;
      ge var10000 = this;
      if (!var1) {
         if (!this.isInGame()) {
            return "";
         }

         var10000 = this;
      }

      return pf.d(var10000.B());
   }

   private pf.w B() {
      BlockPos var1 = this.getPlayer().blockPosition();
      return new pf.w(var1.getX(), var1.getY(), var1.getZ());
   }

   private String t() {
      return mc.level.dimension().identifier().toString();
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public String i(String var1, String var2, int var3) {
      boolean var10000 = T;
      String var5 = this.r();
      boolean var4 = var10000;
      String var10 = var5;
      label23:
      if (var4) {
         try {
            pf.w var6 = pf.x(var10, this.B());
            String var7 = af.cleanName(var1);
            this.b().V(var5, new af(UUID.randomUUID().toString(), var7.isEmpty() ? this.M() : var7, var6.x(), var6.y(), var6.z(), this.t(), var3, true));
            gw.C(b(-9583, -15860), b(-9582, 29449), this.t());
            return this.b().J();
         } catch (IllegalArgumentException var8) {
            return var8.getMessage();
         }
      } else {
         if (var5 == null) {
            return b(-9585, 19852);
         }

         try {
            var10 = var2;
            break label23;
         } catch (IllegalArgumentException var9) {
            return var9.getMessage();
         }
      }
   }

   private String M() {
      int var10000 = (com.larpclient.DecompiledValues.integer(T));
      HashSet var2 = new HashSet();
      Iterator var3 = this.J().iterator();
      boolean var1 = com.larpclient.DecompiledValues.bool(var10000);

      while (true) {
         if (var3.hasNext()) {
            af var4 = (af)var3.next();
            var10000 = (com.larpclient.DecompiledValues.integer(var2.add(var4.name())));
            if (var1) {
               break;
            }

            if (!var1) {
               continue;
            }
         }

         var10000 = this.J().size() + 1;
         break;
      }

      int var5 = var10000;

      while (var2.contains("Waypoint " + var5)) {
         var5++;
         if (var1) {
            break;
         }
      }

      return "Waypoint " + var5;
   }

   public String B(String var1, String var2, String var3, int var4) {
      boolean var10000 = T;
      String var6 = this.r();
      boolean var5 = var10000;
      af var7 = this.w(var1).orElse(null);
      String var11 = var6;
      if (!var5) {
         if (var6 != null && var7 != null) {
            String var8 = af.cleanName(var2);
            String var12 = var8;
            if (!var5) {
               if (var8.isEmpty()) {
                  return b(-9590, 10808);
               }

               try {
                  this.b().z(var6, var7.edited(var8, pf.x(var3, var7.position()), var4));
                  gw.C(b(-9583, -15860), b(-9581, 11924), var7.dimension());
                  var12 = this.b().J();
               } catch (IllegalArgumentException var10) {
                  return var10.getMessage();
               }
            }

            return var12;
         }

         var11 = b(-9570, -954);
      }

      return var11;
   }

   public void d(String var1, boolean var2) {
      String var3 = this.r();
      this.w(var1).ifPresent(var3x -> this.b().z(var3, var3x.withVisible(var2)));
   }

   public void S(String var1) {
      String var2 = this.r();
      if (var2 != null && this.b().x(var2, var1)) {
         gw.C(b(-9583, -15860), b(-9588, -29676));
      }
   }

   public String N(af var1) {
      boolean var10000 = T;
      String var3 = pf.d(var1.position());
      boolean var2 = var10000;
      var10000 = this.isInGame();
      if (!var2) {
         if (!var10000) {
            return var3;
         }

         String var5 = var1.dimension();
         if (var2) {
            return var5 + "  ·  " + pf.n(Math.sqrt(this.getPlayer().distanceToSqr(var1.x() + 0.5, var1.y() + 0.5, var1.z() + 0.5)));
         }

         var10000 = var5.equals(this.t());
      }

      return !var10000
         ? var3 + "  ·  " + af.dimensionLabel(var1.dimension())
         : var3 + "  ·  " + pf.n(Math.sqrt(this.getPlayer().distanceToSqr(var1.x() + 0.5, var1.y() + 0.5, var1.z() + 0.5)));
   }

   @Override
   public void onDisable() {
      this.K = false;
   }

   @Override
   public void onTick() {
      ge var6 = null;
      boolean var1;
      boolean var5;
      label48: {
         var5 = T;
         int var2 = this.C.getValue();
         var1 = var5;
         label47:
         if (var2 != -1) {
            Minecraft var4 = mc;
            if (!var1) {
               if (mc.gui.screen() != null) {
                  break label47;
               }

               var4 = mc;
            }

            if (!var1) {
               if (!var4.isWindowActive()) {
                  break label47;
               }

               var4 = mc;
            }

            var5 = q_.i(var4.getWindow().handle(), var2);
            if (var1) {
               break label48;
            }

            if (var5) {
               var5 = true;
               break label48;
            }
         }

         var5 = false;
      }

      boolean var3 = var5;
      if (!var1) {
         label29: {
            if (var3) {
               var6 = this;
               if (var1) {
                  break label29;
               }

               if (!this.K) {
                  this.v();
               }
            }

            var6 = this;
         }

         var6.K = var3;
      }
   }

   private void v() {
      boolean var10000 = T;
      int var2 = this.J().size();
      boolean var1 = var10000;
      String var3 = this.i("", "", this.X());
      if (!var1) {
         if (var3.isEmpty()) {
            List var4 = this.J();
            if (var4.size() > var2) {
               com.larpclient.bb.J(b(-9579, -20389), ((af)var4.getLast()).name());
            }

            return;
         }

         com.larpclient.bb.F(b(-9583, -15860), var3);
      }
   }

   @com.larp.l
   private void X$V() {
      ge var5 = null;
      boolean var1 = T;
      Object var10000 = this;
      if (!var1) {
         if (!this.isOperational()) {
            return;
         }

         var10000 = this;
      }

      label41: {
         if (!var1) {
            if (!((ge)var10000).isInGame()) {
               return;
            }

            var5 = this;
            if (var1) {
               break label41;
            }

            var10000 = this.p.getValue();
         }

         if (!(Boolean)var10000) {
            var5 = this;
            if (var1) {
               break label41;
            }

            if (!this.u.getValue()) {
               return;
            }
         }

         var5 = this;
      }

      com.larpclient.loader.r var2 = var5.Q();
      if (var2 != null) {
         long var3 = q2.W();
         var2.drawWorld(this.W);
         q2.h(b(-9583, -15860), var3);
      }
   }

   @com.larp.l
   private void J(GuiGraphicsExtractor var1, DeltaTracker var2) {
      boolean var3 = T;
      ge var10000 = this;
      if (!var3) {
         if (!this.R.getValue()) {
            return;
         }

         var10000 = this;
      }

      if (!var3) {
         if (!var10000.isOperational()) {
            return;
         }

         var10000 = this;
      }

      boolean var8 = var10000.isInGame();
      if (!var3) {
         if (!var8) {
            return;
         }

         var8 = mc.gameRenderer.gameRenderState().guiRenderState.isHudHidden;
      }

      if (!var8) {
         var1 = h4.Q(var1, false, false);
         if (var1 != null) {
            com.larpclient.loader.r var4 = this.Q();
            if (var4 != null) {
               long var5 = q2.W();
               var4.drawLabels(this.W, var1);
               q2.h(b(-9593, -20399), var5);
            }
         }
      }
   }

   private com.larpclient.loader.r Q() {
      boolean var1 = T;
      com.larpclient.loader.r var2;
      if (r) {
         var2 = L;
         if (!var1) {
            if (L == null) {
               return null;
            }

            var2 = L.get();
         }

         var2 = var2;
      } else {
         var2 = this.i;
      }

      return var2;
   }

   public static void m(Supplier<com.larpclient.loader.r> var0) {
      if (!r) {
         throw new IllegalStateException(b(-9580, 9810));
      }

      L = Objects.requireNonNull(var0);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }

   private final class a implements com.larpclient.loader.r.y {
      @Override
      public List<af> waypoints() {
         return ge.this.J();
      }

      @Override
      public String dimension() {
         return ge.this.t();
      }

      @Override
      public boolean beams() {
         return ge.this.p.getValue();
      }

      @Override
      public boolean tracers() {
         return ge.this.u.getValue();
      }

      @Override
      public boolean distance() {
         return ge.this.M.getValue();
      }

      @Override
      public float labelScale() {
         return ge.this.h.getValue().floatValue();
      }
   }
}
