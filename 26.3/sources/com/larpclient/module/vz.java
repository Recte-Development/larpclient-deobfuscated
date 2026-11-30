package com.larpclient.module;

import com.larpclient.gw;
import com.larpclient.q7;
import com.larpclient.rj;
import com.larpclient.loader.features.q2.b2;
import java.util.Objects;
import java.util.Set;
import java.util.function.Supplier;
import net.minecraft.client.Minecraft;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;

public final class vz extends Module {
   private static vz M;
   private final z O = this.addSetting(new z("Delay", "Ticks between executed anchor steps", 0.0, 0.0, 20.0, 1.0));
   private final com.larpclient.module.q F = this.addSetting(new com.larpclient.module.q("Safe Anchor", "Place an obsidian shield between you and the anchor before detonation", false));
   private final com.larpclient.module.q S = this.addSetting(new com.larpclient.module.q("Air Replace", "Replace the removed anchor once after detonation", false));
   private final z Q = this.addSetting(new z("Range", "Reach capped by native block interaction distance", 4.1, 1.0, 6.0, 0.1));
   private final i R = this.addSetting(new i("Rotation", "Visible turns the real view; Crosshair waits for your aim", "Visible", "Visible", "Crosshair"));
   private final com.larpclient.module.q u = this.addSetting(new com.larpclient.module.q("Auto Switch", "Use hotbar items and restore the selected slot after each step", true));
   private static  boolean e;
   private static Supplier<com.larpclient.loader.d> l;
   private static Supplier<com.larpclient.loader.d> h;
   private com.larpclient.loader.d B;
   private final vz.s K = new vz.s();
   private boolean i;
   private String C = "Aim at an anchor and press Use";
   private static  String[] a;
   private static  String[] b;

   public vz() {
      super("AnchorTap", "Charges and blows up an anchor when you press use", Category.COMBAT, -1);
      M = this;
   }

   public static boolean N() {
      vz var1 = M;
      boolean var0 = v4.d;
      vz var10000 = var1;
      if (!var0) {
         if (var1 == null) {
            return false;
         }

         var10000 = var1;
      }

      boolean var5 = var10000.isRuntimeActive();
      if (var0) {
         return var5;
      }

      if (var5) {
         boolean var11 = q7.n();
         if (var0) {
            return var11;
         }

         if (var11) {
            com.larpclient.loader.d var2 = var1.m();
            com.larpclient.loader.d var6 = var2;
            if (!var0) {
               if (var2 == null) {
                  return false;
               }

               var6 = var2;
            }

            boolean var7 = var6.active();
            if (!var0) {
               if (!var7) {
                  HitResult var4 = mc.hitResult;
                  HitResult var8 = var4;
                  if (!var0) {
                     if (!(var4 instanceof BlockHitResult)) {
                        return false;
                     }

                     var8 = var4;
                  }

                  BlockHitResult var3 = (BlockHitResult)var8;
                  Minecraft var9 = mc;
                  if (!var0) {
                     if (!mc.options.keyUse.isDown()) {
                        return false;
                     }

                     var9 = mc;
                  }

                  boolean var10 = var9.level.getBlockState(var3.getBlockPos()).is(Blocks.RESPAWN_ANCHOR);
                  if (var0) {
                     return var10;
                  }

                  if (var10) {
                     return true;
                  }

                  return false;
               }

               var7 = true;
            }

            return var7;
         }
      }

      return false;
   }

   @Override
   public String getStatus() {
      return this.C;
   }

   @Override
   public Module.q getTickPhase() {
      return Module.q.w;
   }

   @Override
   public Set<y> getNetworkImpacts() {
      return Set.of(y.U);
   }

   @Override
   public void onTick() {
      boolean var6 = false;
      boolean var1 = v4.d;
      vz var10000 = this;
      if (!var1) {
         rj.A(this);
         label47:
         if (q7.n()) {
            Minecraft var5 = mc;
            if (!var1) {
               if (!mc.isWindowActive()) {
                  break label47;
               }

               var5 = mc;
            }

            boolean var2;
            label37: {
               label54: {
                  var2 = var5.options.keyUse.isDown();
                  var6 = var2;
                  if (!var1) {
                     if (!var2) {
                        break label54;
                     }

                     var6 = this.i;
                  }

                  if (var1) {
                     break label37;
                  }

                  if (!var6) {
                     var6 = true;
                     break label37;
                  }
               }

               var6 = false;
            }

            boolean var3 = var6;
            this.i = var2;
            com.larpclient.loader.d var4 = this.j();
            if (!var1) {
               if (var4 == null) {
                  this.G("Waiting for the feature to load");
                  return;
               }

               var4.tick(this.K, var3);
            }

            return;
         }

         var10000 = this;
      }

      var10000.G("Anchor interaction suspended");
   }

   private com.larpclient.loader.d j() {
      boolean var1 = v4.d;
      if (!e) {
         vz var3 = this;
         if (!var1) {
            if (this.B == null) {
               this.B = new b2();
            }

            var3 = this;
         }

         return var3.B;
      } else {
         Object var10000 = l;
         if (!var1) {
            if (l == null) {
               return null;
            }

            var10000 = l.get();
         }

         return (com.larpclient.loader.d)var10000;
      }
   }

   private com.larpclient.loader.d m() {
      boolean var1 = v4.d;
      com.larpclient.loader.d var2;
      if (e) {
         var2 = h;
         if (!var1) {
            if (h == null) {
               return null;
            }

            var2 = h.get();
         }

         var2 = var2;
      } else {
         var2 = this.j();
      }

      return var2;
   }

   public static void m(Supplier<com.larpclient.loader.d> var0, Supplier<com.larpclient.loader.d> var1) {
      if (!e) {
         throw new IllegalStateException("The streamed AnchorTap host requires its bootstrap marker");
      }

      l = Objects.requireNonNull(var0);
      h = Objects.requireNonNull(var1);
   }

   private void G(String var1) {
      boolean var2 = v4.d;
      com.larpclient.loader.d var3 = this.m();
      if (!var2) {
         if (var3 != null) {
            var3.clear(this.K, var1);
            return;
         }

         rj.A(this);
         this.C = var1;
      }
   }

   @Override
   public void onEnable() {
      boolean var2;
      label22: {
         label24: {
            boolean var1 = v4.d;
            Minecraft var10001 = mc;
            if (!var1) {
               if (mc.player == null) {
                  break label24;
               }

               var10001 = mc;
            }

            var2 = var10001.options.keyUse.isDown();
            if (var1) {
               break label22;
            }

            if (var2) {
               var2 = true;
               break label22;
            }
         }

         var2 = false;
      }

      this.i = var2;
      this.G("Aim at an anchor and press Use");
      gw.a("AnchorTap", "Anchor use handler active");
   }

   @Override
   public void onDisable() {
      this.G("Anchor intents cleared");
      this.i = false;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }

   private final class s implements com.larpclient.loader.d.f {
      private static  String a;

      @Override
      public Module module() {
         return vz.this;
      }

      @Override
      public int delay() {
         return vz.this.O.getValue().intValue();
      }

      @Override
      public boolean safeAnchor() {
         return vz.this.F.getValue();
      }

      @Override
      public boolean airReplace() {
         return vz.this.S.getValue();
      }

      @Override
      public double range() {
         return vz.this.Q.getValue();
      }

      @Override
      public boolean visible() {
         return vz.this.R.b(a);
      }

      @Override
      public boolean autoSwitch() {
         return vz.this.u.getValue();
      }

      @Override
      public void status(String var1) {
         vz.this.C = var1;
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static { /* Obfuscated string initialization removed. */ }
   }
}
