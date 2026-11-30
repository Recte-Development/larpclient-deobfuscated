package com.larpclient.module;

import com.larpclient.gw;
import com.larpclient.h4;
import com.larpclient.q6;
import com.larpclient.loader.np;
import com.larpclient.loader.features.q8.j4;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.function.Supplier;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderEvents;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderEvents.BeforeGizmos;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.ChestBlock;
import net.minecraft.world.level.block.entity.BarrelBlockEntity;
import net.minecraft.world.level.block.entity.BeehiveBlockEntity;
import net.minecraft.world.level.block.entity.BlastFurnaceBlockEntity;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BrewingStandBlockEntity;
import net.minecraft.world.level.block.entity.ChestBlockEntity;
import net.minecraft.world.level.block.entity.ChiseledBookShelfBlockEntity;
import net.minecraft.world.level.block.entity.CrafterBlockEntity;
import net.minecraft.world.level.block.entity.DecoratedPotBlockEntity;
import net.minecraft.world.level.block.entity.DispenserBlockEntity;
import net.minecraft.world.level.block.entity.DropperBlockEntity;
import net.minecraft.world.level.block.entity.EnderChestBlockEntity;
import net.minecraft.world.level.block.entity.FurnaceBlockEntity;
import net.minecraft.world.level.block.entity.HopperBlockEntity;
import net.minecraft.world.level.block.entity.JukeboxBlockEntity;
import net.minecraft.world.level.block.entity.ShulkerBoxBlockEntity;
import net.minecraft.world.level.block.entity.SmokerBlockEntity;
import net.minecraft.world.level.block.entity.SpawnerBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.ChestType;
import net.minecraft.world.phys.Vec3;
import org.joml.Quaternionf;
import org.joml.Vector3f;

public class op extends Module {
   private static  boolean c;
   private static Supplier<np> P;
   private static Supplier<np> q;
   private final com.larpclient.module.q a = this.addSetting(new com.larpclient.module.q("Chests", "Highlight regular and trapped chests", true));
   private final com.larpclient.module.q V = this.addSetting(new com.larpclient.module.q("Ender Chests", "Highlight ender chests", true));
   private final com.larpclient.module.q M = this.addSetting(new com.larpclient.module.q("Shulkers", "Highlight shulker boxes", true));
   private final com.larpclient.module.q t = this.addSetting(new com.larpclient.module.q("Barrels", "Highlight barrels", false));
   private final com.larpclient.module.q s = this.addSetting(new com.larpclient.module.q("Spawners", "Highlight mob spawners", true));
   private final com.larpclient.module.q A = this.addSetting(new com.larpclient.module.q("Hoppers", "Highlight hoppers", false));
   private final com.larpclient.module.q X = this.addSetting(new com.larpclient.module.q("Furnaces", "Highlight furnaces", false));
   private final com.larpclient.module.q b = this.addSetting(new com.larpclient.module.q("Blast Furnaces", "Highlight blast furnaces", false));
   private final com.larpclient.module.q B = this.addSetting(new com.larpclient.module.q("Smokers", "Highlight smokers", false));
   private final com.larpclient.module.q E = this.addSetting(new com.larpclient.module.q("Dispensers", "Highlight dispensers", false));
   private final com.larpclient.module.q L = this.addSetting(new com.larpclient.module.q("Droppers", "Highlight droppers", false));
   private final com.larpclient.module.q g = this.addSetting(new com.larpclient.module.q("Crafters", "Highlight crafters", false));
   private final com.larpclient.module.q d = this.addSetting(new com.larpclient.module.q("Brewing Stands", "Highlight brewing stands", false));
   private final com.larpclient.module.q J = this.addSetting(new com.larpclient.module.q("Beehives", "Highlight beehives", false));
   private final com.larpclient.module.q y = this.addSetting(new com.larpclient.module.q("Decorated Pots", "Highlight decorated pots", false));
   private final com.larpclient.module.q e = this.addSetting(new com.larpclient.module.q("Chiseled Bookshelves", "Highlight chiseled bookshelves", false));
   private final com.larpclient.module.q l = this.addSetting(new com.larpclient.module.q("Jukeboxes", "Highlight jukeboxes", false));
   private final z o = this.addSetting(new z("Range", "Loaded storage scan radius", 64.0, 16.0, 128.0, 8.0));
   private final z i = this.addSetting(new z("Max Blocks", "Nearest storage blocks drawn", 256.0, 16.0, 512.0, 16.0));
   private final i H;
   private final com.larpclient.module.q N;
   private final z G;
   private final z x;
   private final z O;
   private final com.larpclient.module.q T;
   private final com.larpclient.module.q k;
   private final com.larpclient.module.q R;
   private final com.larpclient.module.q C;
   private final i p;
   private final z D;
   private final z S;
   private final q6 f;
   private final np.n j;
   private final np n;
   private static op F;
   private static boolean u;
   private static  String[] h;
   private static  String[] m;

   public op() {

      java.util.Iterator var9 = null;
      super("StorageESP", "Highlights chests and other storage blocks", Category.RENDER, -1);
      boolean var10000 = wm.h;
      this.H = this.addSetting(new i("Mode", "Storage highlight style", "Filled", "Box", "Corners", "Filled"));
      this.N = this.addSetting(new com.larpclient.module.q("Labels", "Show storage names above highlighted blocks", true));
      boolean var1 = var10000;
      this.G = this.addSetting(new z("Label Range", "Maximum name-tag distance, within the storage scan range", 128.0, 16.0, 128.0, 8.0));
      this.x = this.addSetting(new z("Max Labels", "Nearest storage name tags drawn", 64.0, 1.0, 128.0, 1.0));
      this.O = this.addSetting(new z("Label Scale", "Name-tag size on screen, the same at every distance", 1.0, 0.5, 2.0, 0.1));
      this.T = this.addSetting(new com.larpclient.module.q("Label Icons", "Show the block item beside each storage name", true));
      this.k = this.addSetting(new com.larpclient.module.q("Hide Overlaps", "Skip farther name tags that would cover nearer ones", true));
      this.R = this.addSetting(new com.larpclient.module.q("Boxes", "Draw storage highlight boxes", true));
      this.C = this.addSetting(new com.larpclient.module.q("Tracers", "Draw lines to selected storage blocks", false));
      this.p = this.addSetting(new i("Tracer Origin", "Start at the camera crosshair or player feet", "Crosshair", "Crosshair", "Feet"));
      this.D = this.addSetting(new z("Tracer Range", "Maximum line distance, within scan range", 64.0, 16.0, 128.0, 8.0));
      this.S = this.addSetting(new z("Max Tracers", "Nearest selected storage lines drawn", 64.0, 1.0, 128.0, 1.0));
      op var2 = this;
      this.f = new q6(var1x -> var2.addSetting(var1x));
      this.j = new np.n(this::e, this.o, this.i, this.H, this.N, this.G, this.x, this.O, this.T, this.k, this.R, this.C, this.p, this.D, this.S, this.f);
      this.n = c ? null : new j4();
      Iterator var4 = List.of(this.G, this.x, this.O, this.T, this.k).iterator();

      label61: {
         while (true) {
            if (var4.hasNext()) {
               p var3 = (p)var4.next();
               var3.N(this.N::getValue);
               if (var1) {
                  break;
               }

               if (!var1) {
                  continue;
               }
            }

            Iterator var5 = List.of(this.p, this.D, this.S).iterator();

            while (var5.hasNext()) {
               var9 = var5;
               if (var1) {
                  break label61;
               }

               p var7 = (p)var5.next();
               var7.N(this.C::getValue);
               if (var1) {
                  break;
               }
            }

            this.H.N(this.R::getValue);
            break;
         }

         this.f.k(() -> {
            boolean var1x = wm.h;
            boolean var10000x = this.R.getValue();
            if (!var1x) {
               if (!var10000x) {
                  var10000x = this.C.getValue();
                  if (var1x) {
                     return var10000x;
                  }

                  if (!var10000x) {
                     var10000x = this.N.getValue();
                     if (var1x) {
                        return var10000x;
                     }

                     if (!var10000x) {
                        return false;
                     }
                  }
               }

               var10000x = true;
            }

            return var10000x;
         }, () -> {
            boolean var1x = wm.h;
            boolean var10000x = this.R.getValue();
            if (!var1x) {
               if (!var10000x) {
                  var10000x = this.C.getValue();
                  if (var1x) {
                     return var10000x;
                  }

                  if (!var10000x) {
                     return false;
                  }
               }

               var10000x = true;
            }

            return var10000x;
         }, () -> {
            boolean var1x = wm.h;
            boolean var10000x = this.R.getValue();
            if (!var1x) {
               if (!var10000x) {
                  var10000x = this.C.getValue();
                  if (var1x) {
                     return var10000x;
                  }

                  if (!var10000x) {
                     var10000x = this.N.getValue();
                     if (var1x) {
                        return var10000x;
                     }

                     if (!var10000x) {
                        return false;
                     }
                  }
               }

               var10000x = true;
            }

            return var10000x;
         }, () -> {
            boolean var1x = wm.h;
            op var10000x = this;
            if (!var1x) {
               if (!this.R.getValue()) {
                  return false;
               }

               var10000x = this;
            }

            boolean var2x = var10000x.H.b("Filled");
            return var1x ? var2x : var2x;
         });
         var9 = this.F().iterator();
      }

      Iterator var6 = var9;

      label67: {
         while (true) {
            if (var6.hasNext()) {
               p var8 = (p)var6.next();
               if (var1) {
                  break;
               }

               ((com.larpclient.module.q)var8).h(var1x -> this.z());
               if (!var1) {
                  continue;
               }
            }

            this.o.h(var1x -> this.z());
            this.i.h(var1x -> this.z());
            LevelRenderEvents.BEFORE_GIZMOS.register((BeforeGizmos)var1x -> this.P());
            F = this;
            if (var1) {
               break label67;
            }
            break;
         }

         if (u) {
            return;
         }

         u = true;
      }

      HudElementRegistry.addLast(Identifier.fromNamespaceAndPath("larp-client", "storage_esp_labels"), (var0, var1x) -> F.l(var0, var1x));
   }

   @Override
   public void onEnable() {
      boolean var1 = wm.h;
      np var2 = this.G();
      if (!var1) {
         if (var2 != null) {
            var2.reset();
         }

         gw.a("ESP", "StorageESP enabled; received loaded storage only, tracers={}", this.C.getValue());
      }
   }

   @Override
   public void onDisable() {
      boolean var10000 = wm.h;
      np var2 = this.G();
      boolean var1 = var10000;
      np var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.clear();
   }

   public List<p<?>> F() {
      return List.of(this.a, this.V, this.M, this.t, this.s, this.A, this.X, this.b, this.B, this.E, this.L, this.g, this.d, this.J, this.y, this.e, this.l);
   }

   public List<p<?>> f() {
      return List.of(this.o, this.i);
   }

   public List<p<?>> u() {
      return List.of(this.o, this.R, this.H, this.N, this.C, this.p);
   }

   public List<p<?>> w() {
      return List.of(this.i, this.G, this.x, this.D, this.S);
   }

   public List<p<?>> H() {
      return List.of(this.C, this.p, this.D, this.S);
   }

   public List<p<?>> N() {
      return List.of(this.R, this.H);
   }

   public List<p<?>> L() {
      ArrayList var1 = new ArrayList<>(this.f.l());
      var1.addAll(this.f.f());
      var1.addAll(this.f.P());
      var1.addAll(List.of(this.O, this.T, this.k));
      return List.copyOf(var1);
   }

   private void z() {
      boolean var10000 = wm.h;
      np var2 = this.G();
      boolean var1 = var10000;
      np var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.invalidate();
   }

   public static Vec3 j(Vec3 var0, Quaternionf var1, Vec3 var2, String var3) {
      if (var3.equals("Feet")) {
         return var2.add(0.0, 0.1, 0.0);
      }

      Vector3f var4 = new Vector3f(0.0F, 0.0F, -1.0F).rotate(var1);
      return var0.add(var4.x * 0.5, var4.y * 0.5, var4.z * 0.5);
   }

   public List<p<?>> W() {
      return List.of(this.N, this.G, this.x, this.O, this.T, this.k);
   }

   public static String n(BlockEntity var0) {
      return var0.getBlockState().getBlock().getName().getString();
   }

   public static BlockPos I(BlockEntity var0) {
      boolean var10000 = wm.h;
      BlockState var2 = var0.getBlockState();
      boolean var1 = var10000;
      BlockState var3 = var2;
      if (!var1) {
         if (!(var2.getBlock() instanceof ChestBlock)) {
            return null;
         }

         var3 = var2;
      }

      if (!var1) {
         if (!var3.hasProperty(ChestBlock.TYPE)) {
            return null;
         }

         var3 = var2;
      }

      return var3.getValue(ChestBlock.TYPE) != ChestType.SINGLE ? ChestBlock.getConnectedBlockPos(var0.getBlockPos(), var2) : null;
   }

   public static String g(BlockEntity var0, boolean var1) {
      return var1 ? n(var0) + " x2" : n(var0);
   }

   public static String u(String var0, double var1) {
      String var4 = (int)var1 + "m";
      boolean var3 = wm.h;
      String var5 = var0;
      if (!var3) {
         label19:
         if (var0 != null) {
            var5 = var0;
            if (!var3) {
               if (var0.isBlank()) {
                  break label19;
               }

               var5 = var0;
            }

            return var5 + " · " + var4;
         }

         var5 = var4;
      }

      return var5;
   }

   private boolean e(BlockEntity var1) {
      boolean var2 = wm.h;
      Object var10000 = var1;
      if (!var2) {
         if (var1 instanceof DropperBlockEntity) {
            return this.L.getValue();
         }

         var10000 = var1;
      }

      if (!var2) {
         if (var10000 instanceof DispenserBlockEntity) {
            return this.E.getValue();
         }

         var10000 = var1;
      }

      if (!var2) {
         if (var10000 instanceof ChestBlockEntity) {
            boolean var3 = this.a.getValue();
            if (var2) {
               return var3;
            }

            if (var3) {
               return true;
            }
         }

         var10000 = var1;
      }

      if (!var2) {
         if (var10000 instanceof EnderChestBlockEntity) {
            boolean var4 = this.V.getValue();
            if (var2) {
               return var4;
            }

            if (var4) {
               return true;
            }
         }

         var10000 = var1;
      }

      if (!var2) {
         if (var10000 instanceof ShulkerBoxBlockEntity) {
            boolean var5 = this.M.getValue();
            if (var2) {
               return var5;
            }

            if (var5) {
               return true;
            }
         }

         var10000 = var1;
      }

      if (!var2) {
         if (var10000 instanceof BarrelBlockEntity) {
            boolean var6 = this.t.getValue();
            if (var2) {
               return var6;
            }

            if (var6) {
               return true;
            }
         }

         var10000 = var1;
      }

      if (!var2) {
         if (var10000 instanceof SpawnerBlockEntity) {
            boolean var7 = this.s.getValue();
            if (var2) {
               return var7;
            }

            if (var7) {
               return true;
            }
         }

         var10000 = var1;
      }

      if (!var2) {
         if (var10000 instanceof HopperBlockEntity) {
            boolean var8 = this.A.getValue();
            if (var2) {
               return var8;
            }

            if (var8) {
               return true;
            }
         }

         var10000 = var1;
      }

      if (!var2) {
         if (var10000 instanceof FurnaceBlockEntity) {
            boolean var9 = this.X.getValue();
            if (var2) {
               return var9;
            }

            if (var9) {
               return true;
            }
         }

         var10000 = var1;
      }

      if (!var2) {
         if (var10000 instanceof BlastFurnaceBlockEntity) {
            boolean var10 = this.b.getValue();
            if (var2) {
               return var10;
            }

            if (var10) {
               return true;
            }
         }

         var10000 = var1;
      }

      if (!var2) {
         if (var10000 instanceof SmokerBlockEntity) {
            boolean var11 = this.B.getValue();
            if (var2) {
               return var11;
            }

            if (var11) {
               return true;
            }
         }

         var10000 = var1;
      }

      if (!var2) {
         if (var10000 instanceof CrafterBlockEntity) {
            boolean var12 = this.g.getValue();
            if (var2) {
               return var12;
            }

            if (var12) {
               return true;
            }
         }

         var10000 = var1;
      }

      if (!var2) {
         if (var10000 instanceof BrewingStandBlockEntity) {
            boolean var13 = this.d.getValue();
            if (var2) {
               return var13;
            }

            if (var13) {
               return true;
            }
         }

         var10000 = var1;
      }

      if (!var2) {
         if (var10000 instanceof BeehiveBlockEntity) {
            boolean var14 = this.J.getValue();
            if (var2) {
               return var14;
            }

            if (var14) {
               return true;
            }
         }

         var10000 = var1;
      }

      if (!var2) {
         if (var10000 instanceof DecoratedPotBlockEntity) {
            boolean var15 = this.y.getValue();
            if (var2) {
               return var15;
            }

            if (var15) {
               return true;
            }
         }

         var10000 = var1;
      }

      if (!var2) {
         if (var10000 instanceof ChiseledBookShelfBlockEntity) {
            boolean var16 = this.e.getValue();
            if (var2) {
               return var16;
            }

            if (var16) {
               return true;
            }
         }

         var10000 = var1;
      }

      if (!var2) {
         if (!(var10000 instanceof JukeboxBlockEntity)) {
            return false;
         }

         var10000 = this.l.getValue();
      }

      boolean var17 = (Boolean)var10000;
      return var2 ? var17 : var17;
   }

   @Override
   public void onTick() {
      boolean var1 = wm.h;
      op var10000 = this;
      if (!var1) {
         if (!this.isInGame()) {
            return;
         }

         var10000 = this;
      }

      np var2 = var10000.r();
      np var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.tick(this.j);
   }

   @com.larp.l
   private void P() {
      boolean var1 = wm.h;
      op var10000 = this;
      if (!var1) {
         if (!this.isRuntimeActive()) {
            return;
         }

         var10000 = this;
      }

      if (!var1) {
         if (!var10000.isInGame()) {
            return;
         }

         var10000 = this;
      }

      np var2 = var10000.r();
      np var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.draw(this.j);
   }

   private void l(GuiGraphicsExtractor var1, DeltaTracker var2) {
      boolean var3 = wm.h;
      op var10000 = this;
      if (!var3) {
         if (!this.N.getValue()) {
            return;
         }

         var10000 = this;
      }

      if (!var3) {
         if (!var10000.isRuntimeActive()) {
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

      np var4 = var10000.r();
      np var6 = var4;
      if (!var3) {
         if (var4 == null) {
            return;
         }

         var6 = var4;
      }

      boolean var7 = var6.scanned(mc.level);
      if (!var3) {
         if (!var7) {
            return;
         }

         var7 = mc.gameRenderer.gameRenderState().guiRenderState.isHudHidden;
      }

      if (!var7) {
         var1 = h4.Q(var1, true, false);
         if (!var3) {
            if (var1 == null) {
               return;
            }

            var4.renderLabels(this.j, var1);
         }
      }
   }

   private np r() {
      boolean var1 = wm.h;
      np var2;
      if (c) {
         var2 = P;
         if (!var1) {
            if (P == null) {
               return null;
            }

            var2 = P.get();
         }

         var2 = var2;
      } else {
         var2 = this.n;
      }

      return var2;
   }

   private np G() {
      boolean var1 = wm.h;
      np var2;
      if (c) {
         var2 = q;
         if (!var1) {
            if (q == null) {
               return null;
            }

            var2 = q.get();
         }

         var2 = var2;
      } else {
         var2 = this.n;
      }

      return var2;
   }

   public static void W(Supplier<np> var0, Supplier<np> var1) {
      if (!c) {
         throw new IllegalStateException("The streamed StorageESP host requires its bootstrap marker");
      }

      P = Objects.requireNonNull(var0);
      q = Objects.requireNonNull(var1);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }
}
