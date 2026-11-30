package com.larpclient.module;

import com.larpclient.gw;
import com.larpclient.pj;
import com.larpclient.q5;
import com.larpclient.rh;
import com.larpclient.rm;
import com.larpclient.rx;
import com.larpclient.loader.pn;
import com.larpclient.loader.features.q3.rz;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.function.Supplier;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.ContainerScreen;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ChestMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.BundleContents;
import net.minecraft.world.item.component.ItemContainerContents;
import net.minecraft.world.item.enchantment.ItemEnchantments;

public final class v3 extends Module {
   private static v3 J;
   private final vp O = this.addSetting(new vp(b(-3255, -30801), b(-3208, 31116), b(-3217, -26121)));
   private final z S = this.y(b(-3209, -23888), b(-3229, -30011), 1);
   private final z U = this.y(b(-3212, 26774), b(-3219, 3060), 3);
   private final z q;
   private final z H;
   private final z o;
   private final com.larpclient.module.q C;
   private final com.larpclient.module.q R;
   private final com.larpclient.module.q W;
   private final com.larpclient.module.q s;
   private final i u;
   private final com.larpclient.module.q i;
   private final com.larpclient.module.q E;
   private final com.larpclient.module.q y;
   private final com.larpclient.module.q v;
   private final vp f;
   private final vp A;
   private final List<vp> G;
   private final List<vp> M;
   private long c;
   private q5.t X;
   private static  boolean L;
   private static Supplier<pn> F;
   private static Supplier<pn> D;
   private pn d;
   private pn P;
   private boolean b;
   private final pn.y n;
   private static  String[] a;
   private static  String[] e;

   public v3() {
      v3 var5 = null;
      super(b(-3227, 4010), b(-3218, 18607), Category.PLAYER, -1);
      int var10000 = vf.L;
      this.q = this.y(b(-3204, -13478), b(-3252, 16781), 1);
      this.H = this.y(b(-3263, 25828), b(-3201, -22032), 3);
      this.o = this.y(b(-3210, 15066), b(-3253, 25852), 3);
      this.C = this.Z(b(-3254, -26378), b(-3213, 5465), true);
      this.R = this.Z(b(-3251, 4235), b(-3262, -14453), true);
      this.W = this.Z(b(-3205, 8918), b(-3224, 23429), true);
      this.s = this.Z(b(-3216, -26578), b(-3249, 11579), true);
      this.u = this.addSetting(new i(b(-3250, -19135), b(-3256, 9130), q5.I.getFirst(), q5.I.toArray(String[]::new)));
      int var1 = var10000;
      this.i = this.Z(b(-3207, -10924), b(-3264, 7843), true);
      this.E = this.Z(b(-3215, -27993), b(-3222, 29168), true);
      this.y = this.Z(b(-3230, -31711), b(-3211, 864), true);
      this.v = this.Z(b(-3261, -28806), b(-3223, -30964), true);
      this.f = this.b(b(-3232, 4041), "1");
      this.A = this.b(b(-3231, 16157), "");
      this.G = new ArrayList<>();
      this.M = new ArrayList<>();
      this.n = new pn.y() {
         @Override
         public Module module() {
            return v3.this;
         }

         @Override
         public boolean inGame() {
            return v3.this.isInGame();
         }

         @Override
         public q5.t policy() {
            return v3.this.r();
         }

         @Override
         public long selectionRevision() {
            return v3.this.c;
         }

         @Override
         public ChestMenu sellMenu() {
            return v3.this.i();
         }

         @Override
         public String menuTitle() {
            return v3.this.O.getValue();
         }

         @Override
         public String itemMode() {
            return v3.this.u.getValue();
         }

         @Override
         public int minCycle() {
            return v3.this.S.getValue().intValue();
         }

         @Override
         public int maxCycle() {
            return v3.this.U.getValue().intValue();
         }

         @Override
         public int openWait() {
            return v3.this.o.getValue().intValue();
         }

         @Override
         public boolean randomize() {
            return v3.this.C.getValue();
         }

         @Override
         public boolean messages() {
            return v3.this.R.getValue();
         }

         @Override
         public boolean stats() {
            return v3.this.W.getValue();
         }
      };
      J = this;
      this.q.N(() -> false);
      this.H.N(() -> false);
      this.s.N(() -> false);
      int var2 = 0;

      while (true) {
         if (var2 < 32) {
            var5 = this;
            if (var1 != 0) {
               break;
            }

            this.G.add(this.b(q5.B(var2), ""));
            this.M.add(this.b(q5.X(var2), ""));
            var2++;
            if (var1 == 0) {
               continue;
            }
         }

         var5 = this;
         break;
      }

      for (p var3 : var5.getSettings()) {
         if (q5.G().contains(var3.P())) {
            this.C(var3);
         }

         if (var1 != 0) {
            break;
         }
      }
   }

   private void C(p var1) {
      var1.h(var1x -> {
         this.X = null;
         this.c++;
      });
   }

   private vp b(String var1, String var2) {
      vp var3 = this.addSetting(new vp(var1, b(-3221, -16322), var2));
      var3.N(() -> false);
      return var3;
   }

   private z y(String var1, String var2, int var3) {
      return this.addSetting(new z(var1, var2, var3, 0.0, 20.0, 1.0));
   }

   private com.larpclient.module.q Z(String var1, String var2, boolean var3) {
      return this.addSetting(new com.larpclient.module.q(var1, var2, var3));
   }

   public List<p<?>> w() {
      return List.of(this.O, this.o);
   }

   public List<p<?>> V() {
      return List.of(this.S, this.U, this.q, this.H, this.C);
   }

   public List<p<?>> L() {
      return List.of(this.R, this.W, this.s);
   }

   public List<p<?>> G() {
      return List.of(this.u, this.i, this.E, this.y, this.v);
   }

   public q5.t r() {
      int var1 = vf.L;
      v3 var10000 = this;
      if (var1 == 0) {
         label19:
         if (this.X == null) {
            LinkedHashMap var2 = new LinkedHashMap();

            for (p var4 : this.getSettings()) {
               if (var1 != 0) {
                  break label19;
               }

               if (var1 == 0 && q5.G().contains(var4.P())) {
                  var2.put(var4.P(), var4.getValue());
               }

               if (var1 != 0) {
                  break;
               }
            }

            this.X = q5.T(var2);
         }

         var10000 = this;
      }

      return var10000.X;
   }

   public String w$String() {
      int var10000 = vf.L;
      q5.t var2 = this.r();
      int var1 = var10000;
      q5.t var5 = var2;
      if (var1 == 0) {
         if (!var2.error().isEmpty()) {
            return var2.error();
         }

         var5 = var2;
      }

      long var3 = var5.selected().stream().filter(var0 -> {
         int var1x = vf.L;
         boolean var10000x = BuiltInRegistries.ITEM.containsKey(Identifier.parse(var0));
         if (var1x == 0) {
            var10000x = !var10000x;
         }

         return var10000x;
      }).count();
      String var6 = var2.mode();
      int var10001 = var2.selected().size();
      int var10002 = var2.excluded().size();
      long var10003 = var3;
      if (var1 == 0) {
         if (var3 == 0L) {
            return var6 + ": " + var10001 + " selected, " + var10002 + " excluded" + "" + (var2.needsSelection() ? b(-3228, 16786) : "");
         }

         var10003 = var3;
      }

      return var6
         + ": "
         + var10001
         + " selected, "
         + var10002
         + " excluded"
         + ", "
         + var10003
         + " unavailable"
         + (var2.needsSelection() ? b(-3228, 16786) : "");
   }

   public Set<String> m(boolean var1) {
      return var1 ? this.r().excluded() : this.r().selected();
   }

   public void p(boolean var1, Collection<String> var2) {
      vp var11 = null;
      int var10000 = vf.L;
      List var4 = q5.H(var2);
      int var3 = var10000;
      List var5 = var1 ? this.M : this.G;
      byte var10 = (byte)(this.r().error().isEmpty() ? 1 : 0);
      if (var3 == 0) {
         if (var10 == 0) {
            this.u.setValue(q5.I.getFirst());
            Iterator var6 = this.G.iterator();

            while (true) {
               if (var6.hasNext()) {
                  vp var7 = (vp)var6.next();
                  if (var3 != 0) {
                     break;
                  }

                  var7.I("");
                  if (var3 == 0) {
                     continue;
                  }
               }

               var6 = this.M.iterator();
               break;
            }

            while (true) {
               if (var6.hasNext()) {
                  vp var9 = (vp)var6.next();
                  if (var3 != 0) {
                     break;
                  }

                  var9.I("");
                  if (var3 == 0) {
                     continue;
                  }
               }

               this.i.setValue(true);
               this.E.setValue(true);
               this.y.setValue(true);
               break;
            }

            this.v.setValue(true);
         }

         var10 = 0;
      }

      int var8 = var10;

      while (true) {
         if (var8 < var5.size()) {
            var11 = (vp)var5.get(var8);
            if (var3 != 0) {
               break;
            }

            var11.I(var8 < var4.size() ? (String)var4.get(var8) : "");
            var8++;
            if (var3 == 0) {
               continue;
            }
         }

         this.f.I("1");
         var11 = this.A;
         break;
      }

      var11.I("");
   }

   public void a(Screen var1, boolean var2) {
      getMc().gui.setScreen(new pj(var1, this, var2));
   }

   public void J(boolean var1) {
      int var2 = vf.L;
      boolean var10000 = this.isInGame();
      if (var2 == 0) {
         if (!var10000) {
            throw new IllegalArgumentException(b(-3220, -12636));
         }

         var10000 = mc.player.getMainHandItem().isEmpty();
      }

      if (!var10000) {
         LinkedHashSet var3 = new LinkedHashSet<>(this.m(var1));
         var3.add(j(mc.player.getMainHandItem()));
         this.p(var1, var3);
         this.l();
      } else {
         throw new IllegalArgumentException(b(-3220, -12636));
      }
   }

   public void p(boolean var1) {
      this.p(var1, Set.of());
      this.l();
   }

   public void l() {
      rm.L();
   }

   @Override
   public Set<y> getNetworkImpacts() {
      return Set.of(com.larpclient.module.y.U);
   }

   @Override
   public String getStatus() {
      int var1 = vf.L;
      v3 var10000 = this;
      if (var1 == 0) {
         if (!this.isRuntimeActive()) {
            return b(-3226, -24444);
         }

         var10000 = this;
      }

      q5.t var2 = var10000.r();
      q5.t var4 = var2;
      if (var1 == 0) {
         if (!var2.error().isEmpty()) {
            return b(-3202, 3406);
         }

         var4 = var2;
      }

      if (var4.needsSelection()) {
         return b(-3206, 5946);
      }

      pn var3 = this.N();
      pn var5 = var3;
      if (var1 == 0) {
         if (var3 == null) {
            return b(-3225, 19133);
         }

         var5 = var3;
      }

      return var5.status();
   }

   @Override
   public void onEnable() {
      if (this.U() == null) {
         gw.C(b(-3214, -25282), b(-3257, 25289));
      }
   }

   @Override
   public void onDisable() {
      int var1 = vf.L;
      pn var2 = this.N();
      if (var1 == 0) {
         if (var2 != null) {
            var2.disable();
         }

         this.b = false;
      }
   }

   @Override
   public void onTick() {
      pn var1 = this.U();
      if (var1 != null && this.isRuntimeActive()) {
         var1.tick();
      }
   }

   private pn U() {
      int var1;
      pn var2;
      label71: {
         var1 = vf.L;
         if (L) {
            pn var3;
            label65: {
               var3 = F;
               if (var1 == 0) {
                  if (F == null) {
                     var3 = null;
                     break label65;
                  }

                  var3 = F.get();
               }

               var3 = var3;
            }

            var2 = var3;
            if (var1 == 0) {
               break label71;
            }
         }

         v3 var4 = this;
         if (var1 == 0) {
            if (this.d == null) {
               this.d = new rz();
            }

            var4 = this;
         }

         var2 = var4.d;
      }

      pn var5;
      var5 = var2;
      label57:
      if (var1 == 0) {
         if (var2 != this.P) {
            this.P = var2;
            this.b = false;
            var5 = var2;
            if (var1 != 0) {
               break label57;
            }

            if (var2 != null) {
               var2.attach(this.n);
            }
         }

         var5 = var2;
      }

      if (var1 == 0) {
         label47:
         if (var5 != null) {
            v3 var6 = this;
            if (var1 == 0) {
               if (this.b) {
                  break label47;
               }

               var6 = this;
            }

            if (var1 == 0) {
               if (!var6.isRuntimeActive()) {
                  break label47;
               }

               var6 = this;
            }

            var6.b = true;
            var2.enable();
         }

         var5 = var2;
      }

      return var5;
   }

   private pn N() {
      int var1;
      pn var3;
      var1 = vf.L;
      label36:
      if (L) {
         var3 = D;
         if (var1 == 0) {
            if (D == null) {
               var3 = null;
               break label36;
            }

            var3 = D.get();
         }

         var3 = var3;
      } else {
         var3 = this.d;
      }

      pn var2 = var3;
      var3 = var2;
      if (var1 == 0) {
         if (var2 == null) {
            return null;
         }

         var3 = var2;
      }

      if (var1 != 0) {
         return var3;
      } else {
         return var3 == this.P ? var2 : null;
      }
   }

   public static void G(Supplier<pn> var0, Supplier<pn> var1) {
      if (!L) {
         throw new IllegalStateException(b(-3258, -21683));
      }

      F = Objects.requireNonNull(var0);
      D = Objects.requireNonNull(var1);
   }

   public static q5.u h(ItemStack var0, int var1) {
      ItemEnchantments var5;
      int var8;
      label52: {
         label55: {
            int var2;
            BundleContents var4;
            label56: {
               var8 = vf.L;
               ItemContainerContents var3 = (ItemContainerContents)var0.get(DataComponents.CONTAINER);
               var2 = var8;
               var4 = (BundleContents)var0.get(DataComponents.BUNDLE_CONTENTS);
               var5 = (ItemEnchantments)var0.get(DataComponents.STORED_ENCHANTMENTS);
               ItemContainerContents var7 = var3;
               if (var2 == 0) {
                  if (var3 == null) {
                     break label56;
                  }

                  var7 = var3;
               }

               var8 = (var7.nonEmptyItems().iterator().hasNext() ? 1 : 0);
               if (var2 != 0) {
                  break label52;
               }

               if (var8 != 0) {
                  break label55;
               }
            }

            label57: {
               BundleContents var9 = var4;
               if (var2 == 0) {
                  if (var4 == null) {
                     break label57;
                  }

                  var9 = var4;
               }

               var8 = (var9.isEmpty() ? 1 : 0);
               if (var2 != 0) {
                  break label52;
               }

               if ((var8 == 0)) {
                  break label55;
               }
            }

            var8 = 0;
            break label52;
         }

         var8 = 1;
      }

      boolean var6 = (var8 != 0);
      return new q5.u(j$String(var0), var0.getCount(), var1, var0.has(DataComponents.CUSTOM_NAME), var0.isEnchanted() || var5 != null && !var5.isEmpty(), var6);
   }

   public static rx.z j(ItemStack var0) {
      ItemStack var1 = var0.copy();
      var1.remove(DataComponents.LORE);
      return new rx.z(j$String(var1), var1.getComponents());
   }

   private static String j$String(ItemStack var0) {
      return BuiltInRegistries.ITEM.getKey(var0.getItem()).toString();
   }

   private ChestMenu i() {
      int var10000 = vf.L;
      Screen var4 = mc.gui.screen();
      int var1 = var10000;
      Screen var6 = var4;
      if (var1 == 0) {
         if (!(var4 instanceof ContainerScreen)) {
            return null;
         }

         var6 = var4;
      }

      ContainerScreen var2 = (ContainerScreen)var6;
      AbstractContainerMenu var5 = mc.player.containerMenu;
      AbstractContainerMenu var7 = var5;
      if (var1 == 0) {
         if (!(var5 instanceof ChestMenu)) {
            return null;
         }

         var7 = var5;
      }

      ChestMenu var3 = (ChestMenu)var7;
      ContainerScreen var8 = var2;
      if (var1 == 0) {
         if (var2.getMenu() != var3) {
            return null;
         }

         var8 = var2;
      }

      return rh.U(var8.getTitle().getString(), this.O.getValue()) ? var3 : null;
   }

   public static boolean v(ChestMenu var0) {
      int var1 = vf.L;
      v3 var10000 = J;
      if (var1 == 0) {
         if (J == null) {
            return false;
         }

         var10000 = J;
      }

      if (var1 == 0) {
         if (!var10000.isRuntimeActive()) {
            return false;
         }

         var10000 = J;
      }

      if (var1 == 0) {
         if (!var10000.isInGame()) {
            return false;
         }

         var10000 = J;
      }

      return var10000.i() == var0;
   }

   public static void O(int var0) {
      v3 var2 = J;
      int var1 = vf.L;
      v3 var10000 = var2;
      if (var1 == 0) {
         if (var2 == null) {
            return;
         }

         var10000 = var2;
      }

      if (var1 == 0) {
         if (!var10000.isRuntimeActive()) {
            return;
         }

         var10000 = var2;
      }

      pn var3 = var10000.N();
      pn var4 = var3;
      if (var1 == 0) {
         if (var3 == null) {
            return;
         }

         var4 = var3;
      }

      var4.serverClosed(var0);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }
}
