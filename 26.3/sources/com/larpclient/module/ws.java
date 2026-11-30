package com.larpclient.module;

import com.larpclient.gw;
import com.larpclient.loader.un;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public final class ws extends Module {
   private static  boolean T;
   private static Supplier<un> x;
   private static Supplier<un> A;
   private static  String q;
   private static ws G;
   private final vp k;
   private final i K;
   private final vp R;
   private final i L;
   private final i N;
   private final i B;
   private final com.larpclient.module.q c;
   private final i z;
   private final com.larpclient.module.q s;
   private final un P;
   private final un.h r;
   private un V;
   private static  String[] a;
   private static  String[] b;

   public ws() {
      boolean var10000 = w8.S;
      super("Fake Player", "Spawns a fake player on your end to test combat and effects on", Category.PLAYER, -1);
      boolean var1 = var10000;
      this.k = this.addSetting(new vp("Name", "Name shown above the player", "LARPCLIENT_NPC").u(var0 -> {
         boolean var1x = w8.S;
         boolean var10000x = x3.H(var0);
         if (!var1x) {
            var10000x = !var10000x;
         }

         return var10000x;
      }, "Use 1 to 16 letters, digits or underscores").z("Name"));
      this.K = this.addSetting(new i("Skin", "Default is the vanilla skin, Yours mirrors your current skin, Player copies a Minecraft account", "Default", "Default", "Yours", "Player"));
      this.R = this.addSetting(new vp("Skin Player", "Username to copy; empty uses the Name", "").u(var0 -> {
         boolean var1x = w8.S;
         String var10000x = var0;
         if (!var1x) {
            if (var0.isEmpty()) {
               return false;
            }

            var10000x = var0;
         }

         boolean var2 = x3.H(var10000x);
         return var1x ? var2 : !var2;
      }, "Use 1 to 16 letters, digits or underscores").z("Same as Name"));
      this.L = this.addSetting(new ws.l("Main Hand", "Item held in the main hand", "minecraft:netherite_sword"));
      this.N = this.addSetting(new ws.l("Off Hand", "Item held in the off hand; a totem pops at low health", "minecraft:totem_of_undying"));
      this.B = this.addSetting(
         new i(
            "Armor",
            "Armor set worn by the player",
            "None",
            "None",
            "Leather",
            "Chainmail",
            "Iron",
            "Golden",
            "Copper",
            "Diamond",
            "Netherite"
         )
      );
      this.c = this.addSetting(new com.larpclient.module.q("Glint", "Show the enchantment shimmer on armor and held items", false));
      this.z = this.addSetting(new i("Facing", "Which way the player looks", "South", "South", "Spawn Direction", "Face You"));
      this.s = this.addSetting(new com.larpclient.module.q("Sneak", "Crouch in place", false));
      this.P = T ? null : new com.larpclient.loader.features.q8.m();
      this.r = new ws.y();
      G = this;
      this.R.N(() -> this.K.b("Player"));
      this.c.N(() -> {
         boolean var1x = w8.S;
         boolean var10000x = this.B.b("None");
         if (!var1x) {
            if (var10000x) {
               var10000x = this.L.b("minecraft:air");
               if (var1x) {
                  return var10000x;
               }

               if (var10000x) {
                  var10000x = this.N.b("minecraft:air");
                  if (var1x) {
                     return var10000x;
                  }

                  if (var10000x) {
                     return false;
                  }
               }
            }

            var10000x = true;
         }

         return var10000x;
      });
      this.k.h(var1x -> this.X());
      this.L.h(var1x -> this.q());
      this.N.h(var1x -> this.q());
      this.B.h(var1x -> this.q());
      this.c.h$V(var1x -> this.q());
      if (Module.Z) {
         w8.S = !var1;
      }
   }

   public List<p<?>> y() {
      return List.of(this.k, this.K, this.R);
   }

   public List<p<?>> w() {
      return List.of(this.L, this.N, this.B, this.c);
   }

   public List<p<?>> G() {
      return List.of(this.z, this.s);
   }

   @Override
   public Set<com.larpclient.module.y> getNetworkImpacts() {
      return Set.of(com.larpclient.module.y.Z);
   }

   @Override
   public String getStatus() {
      boolean var1 = w8.S;
      ws var10000 = this;
      if (!var1) {
         if (!this.K.b("Player")) {
            return "";
         }

         var10000 = this;
      }

      un var2 = var10000.M();
      un var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return "";
         }

         var3 = var2;
      }

      return var3.status();
   }

   public static void a(Entity var0) {
      ws var2 = G;
      boolean var1 = w8.S;
      ws var10000 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var10000 = var2;
      }

      if (!var1) {
         if (!var10000.isRuntimeActive()) {
            return;
         }

         var10000 = var2;
      }

      if (!var1) {
         if (var10000.V == null) {
            return;
         }

         var10000 = var2;
      }

      un var3 = var10000.M();
      un var4 = var3;
      if (!var1) {
         if (var3 != var2.V) {
            return;
         }

         var4 = var3;
      }

      var4.attacked(var0, var2.getPlayer());
   }

   @Override
   public void onEnable() {
      this.O();
      if (this.V == null) {
         gw.C("FakePlayer", "Enabled; the player spawns once its implementation attaches");
      }
   }

   @Override
   public void onDisable() {
      boolean var10000 = w8.S;
      un var2 = this.M();
      boolean var1 = var10000;
      this.V = null;
      un var3 = var2;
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
      boolean var1 = w8.S;
      LocalPlayer var2 = this.getPlayer();
      if (!var1) {
         if (var2 == null) {
            return;
         }

         this.O();
      }

      ws var10000 = this;
      if (!var1) {
         if (this.V == null) {
            return;
         }

         var10000 = this;
      }

      var10000.V.tick(var2, this.r);
   }

   private void O() {
      boolean var10000 = w8.S;
      un var2 = this.h();
      boolean var1 = var10000;
      LocalPlayer var3 = getMc().player;
      un var4 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var4 = var2;
      }

      if (var4 != this.V && var3 != null) {
         ws var5 = this;
         if (!var1) {
            if (this.V != null) {
               gw.C("FakePlayer", "Implementation replaced; spawning again");
               this.V.remove();
            }

            var5 = this;
         }

         var5.V = var2;
         var2.spawn(var3, this.r);
      }
   }

   private void X() {
      boolean var1 = w8.S;
      ws var10000 = this;
      if (!var1) {
         if (this.V == null) {
            return;
         }

         var10000 = this;
      }

      if (!var1) {
         if (!var10000.isRuntimeActive()) {
            return;
         }

         var10000 = this;
      }

      un var2 = var10000.M();
      un var3 = var2;
      if (!var1) {
         if (var2 != this.V) {
            return;
         }

         var3 = var2;
      }

      var3.rename(this.r);
   }

   private void q() {
      boolean var10000 = w8.S;
      un var2 = this.M();
      boolean var1 = var10000;
      un var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      if (!var1) {
         if (var3 != this.V) {
            return;
         }

         var3 = var2;
      }

      var3.equip(this.r);
   }

   private un h() {
      boolean var1 = w8.S;
      un var2;
      if (T) {
         var2 = x;
         if (!var1) {
            if (x == null) {
               return null;
            }

            var2 = x.get();
         }

         var2 = var2;
      } else {
         var2 = this.P;
      }

      return var2;
   }

   private un M() {
      boolean var1 = w8.S;
      un var2;
      if (T) {
         var2 = A;
         if (!var1) {
            if (A == null) {
               return null;
            }

            var2 = A.get();
         }

         var2 = var2;
      } else {
         var2 = this.P;
      }

      return var2;
   }

   public static void u(Supplier<un> var0, Supplier<un> var1) {
      if (!T) {
         throw new IllegalStateException("The streamed Fake Player host requires its bootstrap marker");
      }

      x = Objects.requireNonNull(var0);
      A = Objects.requireNonNull(var1);
   }

   private static Item W(String var0) {
      boolean var10000 = w8.S;
      Identifier var2 = Identifier.tryParse(var0);
      boolean var1 = var10000;
      Object var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return Items.AIR;
         }

         var3 = BuiltInRegistries.ITEM.getValue(var2);
      }

      return (Item)var3;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }

   private static final class l extends i {
      private static List<String> M;
      private final Map<String, ItemStack> e = new HashMap<>();
      private static  String[] c;
      private static  String[] d;

      l(String var1, String var2, String var3) {
         super(var1, var2, var3, u());
      }

      private static String[] u() {
         boolean var0 = w8.S;
         List var10000 = M;
         if (!var0) {
            if (M == null) {
               ArrayList var1 = new ArrayList();
               var1.add("minecraft:air");
               BuiltInRegistries.ITEM
                  .stream()
                  .filter(var0x -> var0x != Items.AIR)
                  .map(var0x -> BuiltInRegistries.ITEM.getKey(var0x).toString())
                  .sorted()
                  .forEach(var1::add);
               M = List.copyOf(var1);
            }

            var10000 = M;
         }

         return var10000.toArray(String[]::new);
      }

      @Override
      public boolean isSearchable() {
         return true;
      }

      @Override
      public String getModeLabel(String var1) {
         String var10000;
         label21: {
            boolean var2 = w8.S;
            var10000 = var1;
            String var10001 = "minecraft:air";
            if (!var2) {
               if (var1.equals(var10001)) {
                  return "Empty";
               }

               var10000 = var1;
               if (var2) {
                  break label21;
               }

               var10001 = "minecraft:";
            }

            var10000 = var10000.startsWith(var10001) ? var1.substring("minecraft:".length()) : var1;
         }

         String var3 = var10000;
         return Arrays.stream(var3.replace('_', ' ').split(" ")).map(var0 -> {
            boolean var1x = w8.S;
            String var10000x = var0;
            if (!var1x) {
               if (var0.isEmpty()) {
                  return (CharSequence)var0;
               }

               var10000x = var0;
            }

            return Character.toUpperCase(var10000x.charAt(0)) + var0.substring(1);
         }).collect(Collectors.joining(" "));
      }

      @Override
      public ItemStack getModeIcon(String var1) {
         boolean var10000 = w8.S;
         Item var3 = ws.W(var1);
         boolean var2 = var10000;
         Object var4 = var3;
         if (!var2) {
            if (var3 == Items.AIR) {
               return ItemStack.EMPTY;
            }

            var4 = var3;
         }

         if (!var2) {
            if (!var4.builtInRegistryHolder().areComponentsBound()) {
               this.e.clear();
               return ItemStack.EMPTY;
            }

            var4 = this.e.computeIfAbsent(var1, var1x -> var3.getDefaultInstance());
         }

         return (ItemStack)var4;
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static { /* Obfuscated string initialization removed. */ }

      private static String a(int var0, int var1) { return ""; }
   }

   private final class y implements un.h {
      @Override
      public String name() {
         return ws.this.k.getValue();
      }

      @Override
      public String skin() {
         return ws.this.K.getValue();
      }

      @Override
      public String skinPlayer() {
         return ws.this.R.getValue();
      }

      @Override
      public String mainHand() {
         return ws.this.L.getValue();
      }

      @Override
      public String offHand() {
         return ws.this.N.getValue();
      }

      @Override
      public String armor() {
         return ws.this.B.getValue();
      }

      @Override
      public boolean glint() {
         return ws.this.c.getValue();
      }

      @Override
      public String facing() {
         return ws.this.z.getValue();
      }

      @Override
      public boolean sneak() {
         return ws.this.s.getValue();
      }
   }
}
