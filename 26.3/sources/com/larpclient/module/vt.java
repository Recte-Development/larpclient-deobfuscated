package com.larpclient.module;

import com.larpclient.gf;
import com.larpclient.qe;
import com.larpclient.loader.u_;
import com.larpclient.loader.features.q2.b6;
import java.util.Objects;
import java.util.Set;
import java.util.function.Supplier;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.world.entity.player.Input;

public final class vt extends Module {
   private static vt c;
   public static final double L = 35.0;
   private final z A = this.addSetting(new z("Drop Height", "How high above the target the elytra comes off at the end of the dive. Only the fall after that counts for the smash, so higher hits harder", 25.0, 8.0, 60.0, 1.0));
   private final z u = this.addSetting(new z("Min Rockets", "Stop when fewer plain rockets than this are left in your hotbar. Your offhand keeps its totem", 3.0, 1.0, 32.0, 1.0));
   private final gf q = new gf();
   private final u_.y e = new u_.y() {
      @Override
      public Module module() {
         return vt.this;
      }

      @Override
      public z dropHeight() {
         return vt.this.A;
      }

      @Override
      public z minRockets() {
         return vt.this.u;
      }

      @Override
      public gf returnTurn() {
         return vt.this.q;
      }

      @Override
      public void status(String var1) {
         vt.this.b = var1;
      }

      @Override
      public void finalStatus(String var1) {
         vt.this.z = var1;
      }

      @Override
      public String takeInterruption() {
         String var1 = vt.this.g;
         vt.this.g = null;
         return var1;
      }

      @Override
      public void interrupted(String var1) {
         vt.this.g = var1;
      }
   };
   private static  boolean f;
   private static Supplier<u_> O;
   private static Supplier<u_> d;
   private u_ m;
   private u_ j;
   private boolean i;
   private String b = "";
   private String g;
   private String z;
   private static  String[] a;
   private static  String[] h;

   public vt() {
      super("Elytra Mace", "Flies up on your elytra, drops onto the nearest enemy and smashes them with your mace, then flies back up and repeats until they die", Category.COMBAT, -1);
      c = this;
   }

   public static vt j() {
      return c;
   }

   @Override
   public Set<y> getNetworkImpacts() {
      return Set.of(y.M, y.U);
   }

   @Override
   public Module.q getTickPhase() {
      return Module.q.w;
   }

   @Override
   public boolean allowsScreenInteractions() {
      boolean var1 = v4.d;
      Minecraft var10000 = mc;
      if (!var1) {
         if (mc == null) {
            return true;
         }

         var10000 = mc;
      }

      boolean var2 = var10000.gui.screen() instanceof AbstractContainerScreen;
      return var1 ? var2 : !var2;
   }

   @Override
   public String getStatus() {
      boolean var1 = v4.d;
      vt var10000 = this;
      if (!var1) {
         if (!this.isEnabled()) {
            var10000 = this;
            if (!var1) {
               if (this.z == null) {
                  return "";
               }

               var10000 = this;
            }

            return var10000.z;
         }

         var10000 = this;
      }

      return var10000.b;
   }

   public vt.a W() {
      boolean var10000 = v4.d;
      u_ var2 = this.U();
      boolean var1 = var10000;
      u_ var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return vt.a.Z;
         }

         var3 = var2;
      }

      return var3.state();
   }

   public boolean l() {
      boolean var10000 = v4.d;
      u_ var2 = this.U();
      boolean var1 = var10000;
      u_ var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return false;
         }

         var3 = var2;
      }

      var10000 = var3.running();
      return var1 ? var10000 : var10000;
   }

   public int E() {
      boolean var10000 = v4.d;
      u_ var2 = this.U();
      boolean var1 = var10000;
      u_ var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return 0;
         }

         var3 = var2;
      }

      return var3.cycles();
   }

   public int x() {
      boolean var10000 = v4.d;
      u_ var2 = this.U();
      boolean var1 = var10000;
      u_ var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return 0;
         }

         var3 = var2;
      }

      return var3.smashes();
   }

   public int z() {
      boolean var10000 = v4.d;
      u_ var2 = this.U();
      boolean var1 = var10000;
      u_ var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return 0;
         }

         var3 = var2;
      }

      return var3.plainHits();
   }

   @Override
   public void onEnable() {
      boolean var10000 = v4.d;
      this.z = null;
      boolean var1 = var10000;
      vt var2 = this;
      if (!var1) {
         this.i = false;
         if (this.i() != null) {
            return;
         }

         var2 = this;
      }

      var2.b = "Waiting for the feature to load";
   }

   @Override
   public void onDisable() {
      boolean var1 = v4.d;
      u_ var2 = this.U();
      if (!var1) {
         if (var2 != null) {
            var2.disable();
         }

         this.i = false;
      }
   }

   @Override
   public void onTick() {
      boolean var1 = v4.d;
      u_ var2 = this.i();
      if (!var1) {
         if (var2 != null) {
            if (this.isRuntimeActive()) {
               var2.tick();
            }

            return;
         }

         this.b = "Waiting for the feature to load";
      }
   }

   private u_ i() {
      boolean var1;
      u_ var2;
      label71: {
         var1 = v4.d;
         if (f) {
            u_ var3;
            label65: {
               var3 = O;
               if (!var1) {
                  if (O == null) {
                     var3 = null;
                     break label65;
                  }

                  var3 = O.get();
               }

               var3 = var3;
            }

            var2 = var3;
            if (!var1) {
               break label71;
            }
         }

         vt var4 = this;
         if (!var1) {
            if (this.m == null) {
               this.m = new b6();
            }

            var4 = this;
         }

         var2 = var4.m;
      }

      u_ var5;
      var5 = var2;
      label57:
      if (!var1) {
         if (var2 != this.j) {
            this.j = var2;
            this.i = false;
            var5 = var2;
            if (var1) {
               break label57;
            }

            if (var2 != null) {
               var2.attach(this.e);
            }
         }

         var5 = var2;
      }

      if (!var1) {
         label47:
         if (var5 != null) {
            vt var6 = this;
            if (!var1) {
               if (this.i) {
                  break label47;
               }

               var6 = this;
            }

            if (!var1) {
               if (!var6.isRuntimeActive()) {
                  break label47;
               }

               var6 = this;
            }

            var6.i = true;
            var2.enable();
         }

         var5 = var2;
      }

      return var5;
   }

   private u_ U() {
      boolean var1;
      u_ var3;
      var1 = v4.d;
      label36:
      if (f) {
         var3 = d;
         if (!var1) {
            if (d == null) {
               var3 = null;
               break label36;
            }

            var3 = d.get();
         }

         var3 = var3;
      } else {
         var3 = this.m;
      }

      u_ var2 = var3;
      var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return null;
         }

         var3 = var2;
      }

      if (var1) {
         return var3;
      } else {
         return var3 == this.j ? var2 : null;
      }
   }

   public static void k(Supplier<u_> var0, Supplier<u_> var1) {
      if (!f) {
         throw new IllegalStateException("The streamed Elytra Mace host requires its bootstrap marker");
      }

      O = Objects.requireNonNull(var0);
      d = Objects.requireNonNull(var1);
   }

   public boolean h() {
      boolean var10000 = v4.d;
      u_ var2 = this.U();
      boolean var1 = var10000;
      u_ var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return false;
         }

         var3 = var2;
      }

      var10000 = var3.running();
      if (!var1) {
         if (!var10000) {
            return false;
         }

         var10000 = this.isRuntimeActive();
      }

      return var1 ? var10000 : var10000;
   }

   public gf B() {
      return this.q;
   }

   public double A() {
      return 35.0;
   }

   public static Input c() {
      vt var1 = c;
      boolean var0 = v4.d;
      Minecraft var2 = Minecraft.getInstance();
      vt var10000 = var1;
      if (!var0) {
         if (var1 == null) {
            return null;
         }

         var10000 = var1;
      }

      u_ var3 = var10000.U();
      u_ var4 = var3;
      if (!var0) {
         if (var3 == null) {
            return null;
         }

         var4 = var3;
      }

      boolean var5 = var4.running();
      if (!var0) {
         if (!var5) {
            return null;
         }

         var5 = var1.isRuntimeActive();
      }

      return var5 && var2.player != null && !qe.q() ? var3.steeringKeys(var2) : null;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }

   public enum a {
      Z(),
      b(),
      E(),
      H(),
      t(),
      T();

      // $VF: Irreducible bytecode was duplicated to produce valid code
      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      
   }
}
