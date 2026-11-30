package com.larpclient.module;

import com.larpclient.ek;
import com.larpclient.gw;
import com.larpclient.loader.nr;
import com.larpclient.loader.pt;
import com.larpclient.loader.features.q8.mv;
import com.mojang.blaze3d.vertex.PoseStack;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.function.Supplier;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.core.Holder.Reference;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemStack;

public final class ob extends Module {
   public final i R = this.addSetting(
      new i(
         "Model",
         "First-person sword replacement",
         "Bayonet",
         "Bayonet",
         "Stiletto",
         "Butterfly",
         "Karambit",
         "Luxury Watch",
         "Ledger Nano S",
         pt.M.C
      ) {
         private static  String c;

         @Override
         public String getModeLabel(String var1) {
            boolean var2 = wm.h;
            String var10000 = pt.M.C;
            if (!var2) {
               var10000 = pt.M.C.equals(var1) ? c : var1;
            }

            return var10000;
         }

         // $VF: Irreducible bytecode was duplicated to produce valid code
         static { /* Obfuscated string initialization removed. */ }
      }
   );
   public final i w = this.addSetting(
      new i("Finish", "Moving galaxy colors on the blade", "Galaxy", "Galaxy", "Violet", "Rose", "Ice", "Steel")
   );
   public final z Y = this.addSetting(new z("Model Scale", "Size of the held model or watch case", 1.0, 0.7, 1.3, 0.05));
   public final z k = this.addSetting(new z("Hand X", "Horizontal hand offset", 0.0, -0.2, 0.2, 0.01));
   public final z S = this.addSetting(new z("Hand Y", "Vertical hand offset", 0.0, -0.2, 0.2, 0.01));
   public final z e = this.addSetting(new z("Hand Z", "Depth of the hand", 0.0, -0.2, 0.15, 0.01));
   public final h c = this.addSetting(new h("Inspect Key", "Inspect main-hand knife or watch, or offhand if main hand is not a sword", 71));
   public final z o = this.addSetting(new z("Inspect Speed", "2 matches the reference showcase tempo", 2.0, 0.5, 2.0, 0.05));
   public final com.larpclient.module.q W = this.addSetting(new com.larpclient.module.q("Idle Motion", "Subtle breathing motion", true));
   public final com.larpclient.module.q m = this.addSetting(new com.larpclient.module.q("Enchantment Glint", "Show enchantment shimmer on the model geometry", true));
   private final com.larpclient.module.q D = this.addSetting(new com.larpclient.module.q("Reset Defaults", "Restore all Sword Skins settings", false));
   private static  boolean j;
   private static Supplier<nr> l;
   private static Supplier<nr> r;
   private static ob G;
   private final nr Q;
   private static  String[] a;
   private static  String[] b;

   public ob() {
      super("Sword Models", "Replaces your first-person sword with a knife or novelty model", Category.VISUALS, -1);
      this.Q = j ? null : new mv();
      G = this;
      this.w.N(() -> {
         boolean var1 = wm.h;
         boolean var10000 = this.y().M();
         if (!var1) {
            var10000 = !var10000;
         }

         return var10000;
      });
      this.D.N(() -> false);
      this.c.N(() -> this.y().E());
      this.o.N(() -> this.y().E());
      this.W.N(() -> {
         boolean var1 = wm.h;
         boolean var10000 = this.y().M();
         if (!var1) {
            var10000 = !var10000;
         }

         return var10000;
      });
      this.m.N(() -> this.y() != pt.M);
      this.R.h(var1 -> this.p());
      this.D.h(var1 -> {
         boolean var2 = wm.h;
         if (var1) {
            for (p var4 : this.getSettings()) {
               var4.K();
               if (var2) {
                  return;
               }

               if (var2) {
                  break;
               }
            }

            this.p();
         }
      });
   }

   @Override
   public String getDisplayName() {
      return "Sword Skins";
   }

   @Override
   public List<String> getSearchAliases() {
      return List.of("CS:GO Swords", "Knives");
   }

   public static ob G() {
      return G;
   }

   public static boolean a(ItemStack var0) {
      boolean var1 = wm.h;
      ItemStack var10000 = var0;
      if (!var1) {
         if (var0 == null) {
            return false;
         }

         var10000 = var0;
      }

      if (!var1) {
         if (var10000.isEmpty()) {
            return false;
         }

         var10000 = var0;
      }

      boolean var2 = var10000.is(ItemTags.SWORDS);
      return var1 ? var2 : var2 || X(var0) != null;
   }

   private static Identifier X(ItemStack var0) {
      boolean var1 = wm.h;
      Object var10000 = var0;
      if (!var1) {
         if (var0.is(ItemTags.SWORDS)) {
            return null;
         }

         var10000 = var0.get(DataComponents.ITEM_MODEL);
      }

      Identifier var2 = (Identifier)var10000;
      if (var2 == null) {
         return null;
      }

      Optional var3 = BuiltInRegistries.ITEM.get(var2);
      var10000 = var3;
      if (!var1) {
         if (!var3.isPresent()) {
            return null;
         }

         var10000 = var3.get();
      }

      return ((Reference)var10000).is(ItemTags.SWORDS) ? var2 : null;
   }

   public static boolean Y(ItemStack var0) {
      return X(var0) != null;
   }

   public static boolean k(ItemStack var0, ItemStack var1) {
      boolean var2 = wm.h;
      ItemStack var10000 = var0;
      if (!var2) {
         if (!a(var0)) {
            return false;
         }

         var10000 = var1;
      }

      if (!var2) {
         if (!a(var10000)) {
            return false;
         }

         var10000 = var0;
      }

      boolean var3 = ItemStack.isSameItem(var10000, var1);
      if (var2) {
         return var3;
      }

      if (var3) {
         return true;
      }

      var10000 = var0;
      if (!var2) {
         if (X(var0) != null) {
            return true;
         }

         var10000 = var1;
      }

      return X(var10000) != null;
   }

   public pt y() {
      return pt.i(this.R.getValue());
   }

   public boolean u(ItemStack var1) {
      boolean var2 = wm.h;
      boolean var10000 = this.isOperational();
      if (!var2) {
         if (var10000) {
            var10000 = a(var1);
            if (var2) {
               return var10000;
            }

            if (var10000) {
               nr var3 = this.c();
               nr var4 = var3;
               if (!var2) {
                  if (var3 == null) {
                     return false;
                  }

                  var4 = var3;
               }

               var10000 = var4.available(this.y());
               if (var2) {
                  return var10000;
               }

               if (var10000) {
                  return true;
               }

               return false;
            }
         }

         var10000 = false;
      }

      return var10000;
   }

   public int V() {
      boolean var1;
      int var4;
      boolean var10000 = wm.h;
      String var2 = this.w.getValue();
      byte var3 = -1;
      var1 = var10000;
      var4 = var2.hashCode();
      label54:
      if (!var1) {
         switch (var4) {
            case -1732476769:
               var4 = (var2.equals("Violet") ? 1 : 0);
               if (var1) {
                  break label54;
               }

               if (var4 == 0) {
                  break;
               }

               var3 = 0;
               if (!var1) {
                  break;
               }
            case 2553199:
               var4 = (var2.equals("Rose") ? 1 : 0);
               if (var1) {
                  break label54;
               }

               if (var4 == 0) {
                  break;
               }

               var3 = 1;
               if (!var1) {
                  break;
               }
            case 73323:
               var4 = (var2.equals("Ice") ? 1 : 0);
               if (var1) {
                  break label54;
               }

               if (var4 == 0) {
                  break;
               }

               var3 = 2;
               if (!var1) {
                  break;
               }
            case 80208299:
               var4 = (var2.equals("Steel") ? 1 : 0);
               if (var1) {
                  break label54;
               }

               if (var4 != 0) {
                  var3 = 3;
               }
         }

         var4 = var3;
      }

      if (!var1) {
         switch (var4) {
            case 0:
               var4 = 1;
               break;
            case 1:
               var4 = 2;
               break;
            case 2:
               var4 = 3;
               break;
            case 3:
               var4 = 4;
               break;
            default:
               var4 = 0;
         }
      }

      return var4;
   }

   private void p() {
      boolean var10000 = wm.h;
      nr var2 = this.a();
      boolean var1 = var10000;
      nr var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.clear();
   }

   @Override
   public void onEnable() {
      boolean var1 = wm.h;
      nr var2 = this.a();
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var2.clear();
      }

      var2.forgetSwaps();
   }

   @Override
   public void onDisable() {
      this.p();
   }

   @Override
   public void onTick() {
      boolean var1 = wm.h;
      LocalPlayer var2 = this.getPlayer();
      if (!var1) {
         if (var2 != null) {
            nr var3 = this.c();
            nr var10000 = var3;
            if (!var1) {
               if (var3 == null) {
                  return;
               }

               var10000 = var3;
            }

            var10000.tick(var2);
            return;
         }

         this.p();
      }
   }

   public static boolean X(
      AbstractClientPlayer var0, InteractionHand var1, ItemStack var2, float var3, float var4, float var5, PoseStack var6, SubmitNodeCollector var7, int var8
   ) {
      ob var10 = G;
      boolean var9 = wm.h;
      ob var10000 = var10;
      if (!var9) {
         if (var10 == null) {
            return false;
         }

         var10000 = var10;
      }

      boolean var12 = var10000.isOperational();
      if (var9) {
         return var12;
      }

      if (var12) {
         boolean var16 = a(var2);
         if (var9) {
            return var16;
         }

         if (var16) {
            AbstractClientPlayer var13 = var0;
            if (!var9) {
               if (var0 != Minecraft.getInstance().player) {
                  return false;
               }

               var13 = var0;
            }

            boolean var17 = var13.isScoping();
            if (var9) {
               return var17;
            }

            if (!var17) {
               nr var11 = var10.c();
               nr var14 = var11;
               if (!var9) {
                  if (var11 == null) {
                     return false;
                  }

                  var14 = var11;
               }

               boolean var15 = var14.render(
                  var0,
                  var1,
                  var2,
                  var3,
                  var4,
                  var5,
                  var6,
                  var7,
                  var8,
                  new nr.m(
                     var10.y(),
                     var10.V(),
                     var10.Y.getValue().floatValue(),
                     var10.k.getValue().floatValue(),
                     var10.S.getValue().floatValue(),
                     var10.e.getValue().floatValue(),
                     var10.W.getValue(),
                     var10.m.getValue()
                  )
               );
               if (var9) {
                  return var15;
               }

               if (var15) {
                  return true;
               }

               return false;
            }
         }
      }

      return false;
   }

   public static void X() {
      boolean var0;
      nr var3;
      label24: {
         ob var1 = G;
         var0 = wm.h;
         ob var10000 = var1;
         if (!var0) {
            if (var1 == null) {
               var3 = null;
               break label24;
            }

            var10000 = var1;
         }

         var3 = var10000.a();
      }

      nr var2 = var3;
      var3 = var2;
      if (!var0) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.reload();
   }

   public boolean z(InteractionHand var1) {
      boolean var10000 = wm.h;
      nr var3 = this.c();
      boolean var2 = var10000;
      nr var4 = var3;
      if (!var2) {
         if (var3 == null) {
            return false;
         }

         var4 = var3;
      }

      var10000 = var4.inspect(var1, com.larpclient.pt.S(), this.o.getValue());
      return var2 ? var10000 : var10000;
   }

   public void J(int var1) {
      net.minecraft.client.player.LocalPlayer var12 = null;
      com.larpclient.module.ob var14 = null;
      boolean var2;
      Minecraft var3;
      int var9;
      label100: {
         label99: {
            var9 = (wm.h ? 1 : 0);
            var3 = getMc();
            var2 = var9;
            var9 = var1;
            if (!var2) {
               if (var1 != this.c.getValue()) {
                  break label99;
               }

               var9 = (this.isOperational() ? 1 : 0);
            }

            label94:
            if (var9 != 0) {
               Minecraft var8 = var3;
               if (!var2) {
                  if (var3.player == null) {
                     break label94;
                  }

                  var8 = var3;
               }

               label104: {
                  if (!var2) {
                     if (var8.gui.screen() != null) {
                        break label94;
                     }

                     var8 = var3;
                     if (var2) {
                        break label104;
                     }
                  }

                  if (!var8.isWindowActive()) {
                     break label94;
                  }

                  var8 = var3;
               }

               var9 = (var8.isPaused() ? 1 : 0);
               if (var2) {
                  break label100;
               }

               if (!(var9 != 0)) {
                  var9 = 1;
                  break label100;
               }
            }
         }

         var9 = 0;
      }

      boolean var4 = (boolean)(var9 != 0);
      if (var4) {
         LocalPlayer var5 = var3.player;
         InteractionHand var6 = a(var5.getMainHandItem()) ? InteractionHand.MAIN_HAND : InteractionHand.OFF_HAND;
         ob var10 = this;
         if (!var2) {
            if (!this.y().E()) {
               return;
            }

            var10 = this;
         }

         label106: {
            boolean var11 = var10.u(var5.getItemInHand(var6));
            if (!var2) {
               if (!var11) {
                  return;
               }

               var12 = var5;
               if (var2) {
                  break label106;
               }

               var11 = ek.K(var5);
            }

            if (var11) {
               return;
            }

            var12 = var5;
         }

         label108: {
            boolean var13 = var12.isUsingItem();
            if (!var2) {
               if (var13) {
                  return;
               }

               var14 = this;
               if (var2) {
                  break label108;
               }

               var13 = this.z(var6);
            }

            if (!var13) {
               return;
            }

            var14 = this;
         }

         if (var14.y() == pt.j) {
            gw.a("SwordModels", "Watch inspect started in {} at speed {}", var6, this.o.getValue());
         }
      }
   }

   private nr c() {
      boolean var1 = wm.h;
      nr var2;
      if (j) {
         var2 = l;
         if (!var1) {
            if (l == null) {
               return null;
            }

            var2 = l.get();
         }

         var2 = var2;
      } else {
         var2 = this.Q;
      }

      return var2;
   }

   private nr a() {
      boolean var1 = wm.h;
      nr var2;
      if (j) {
         var2 = r;
         if (!var1) {
            if (r == null) {
               return null;
            }

            var2 = r.get();
         }

         var2 = var2;
      } else {
         var2 = this.Q;
      }

      return var2;
   }

   public static void H(Supplier<nr> var0, Supplier<nr> var1) {
      if (!j) {
         throw new IllegalStateException("The streamed Sword Models host requires its bootstrap marker");
      }

      l = Objects.requireNonNull(var0);
      r = Objects.requireNonNull(var1);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }
}
