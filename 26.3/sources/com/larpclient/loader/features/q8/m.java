package com.larpclient.loader.features.q8;

import com.larpclient.gw;
import com.larpclient.loader.un;
import com.mojang.authlib.GameProfile;
import java.util.Iterator;
import java.util.Locale;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.function.Supplier;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.player.RemotePlayer;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;
import net.minecraft.util.Util;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.PlayerSkin;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;

public final class m implements un {
   private static  UUID b;
   private static final int G = -2000000000;
   private static final long c = 600000000L;
   private static final byte d = 127;
   private static  EquipmentSlot[] g;
   private static  String[] m;
   private com.larpclient.loader.un.h A;
   private m.n Y;
   private long V;
   private int h;
   private float W;
   private float e;
   private Supplier<PlayerSkin> f;
   private String M = "";
   private String F = "";
   private long K;
   private long U;
   private String I = "";
   private static  String[] a;
   private static  String[] i;

   private static Minecraft W() {
      return Minecraft.getInstance();
   }

   public String status() {
      return this.I;
   }

   public void spawn(LocalPlayer var1, com.larpclient.loader.un.h var2) {
      this.A = var2;
      this.W = var1.getYRot();
      this.e = var1.getXRot();
      this.H(var1.getX(), var1.getY(), var1.getZ());
      this.Y.setHealth(20.0F);
      this.Y.setAbsorptionAmount(0.0F);
      this.h = 0;
      this.M = this.f();
      this.K = System.nanoTime() - 600000000L;
      gw.a("FakePlayer", "Spawned {} at {} {} {}", new Object[]{var2.name(), var1.getX(), var1.getY(), var1.getZ()});
   }

   public void remove() {
      int var1 = __$h.e;
      m var10000 = this;
      if (var1 == 0) {
         if (this.Y != null) {
            this.Y.discard();
            gw.a("FakePlayer", "Removed", new Object[0]);
         }

         this.Y = null;
         this.U++;
         this.f = null;
         var10000 = this;
      }

      var10000.F = "";
   }

   public void tick(LocalPlayer var1, com.larpclient.loader.un.h var2) {
      com.larpclient.loader.features.q8.m.n var4 = null;
      int var3 = __$h.e;
      m var10000 = this;
      if (var3 == 0) {
         this.A = var2;
         if (var1 == null) {
            return;
         }

         var10000 = this;
      }

      LocalPlayer var10001;
      label46: {
         if (var3 == 0) {
            if (var10000.Y == null) {
               return;
            }

            this.U(var1);
            var4 = this.Y;
            var10001 = var1;
            if (var3 != 0) {
               break label46;
            }

            this.Y.setMainArm(var1.getMainArm());
            var10000 = this;
         }

         var4 = var10000.Y;
         var10001 = var2.skin().equalsIgnoreCase("Yours") ? var1 : null;
      }

      var4.Y(var10001);
      this.K();
      var10000 = this;
      if (var3 == 0) {
         if (this.h <= 0) {
            return;
         }

         var10000 = this;
      }

      if (var3 == 0) {
         if (--var10000.h % 20 != 0) {
            return;
         }

         var10000 = this;
      }

      var10000.Y.setHealth(Math.min(this.Y.getHealth() + 1.0F, 20.0F));
   }

   public void attacked(Entity var1, LocalPlayer var2) {
      int var3 = __$h.e;
      Object var10000 = this.Y;
      if (var3 == 0) {
         if (this.Y == null) {
            return;
         }

         var10000 = var1;
      }

      if (var10000 == this.Y) {
         this.x(var2);
      }
   }

   private void H(double var1, double var3, double var5) {
      ClientLevel var7 = W().level;
      m.n var8 = new m.n(var7, new GameProfile(b, this.A.name()));
      var8.setId(-2000000000);
      var8.snapTo(var1, var3, var5, 0.0F, 0.0F);
      this.Y = var8;
      this.equip(this.A);
      this.U(W().player);
      var7.addEntity(var8);
   }

   public void rename(com.larpclient.loader.un.h var1) {
      int var2 = __$h.e;
      m var10000 = this;
      if (var2 == 0) {
         this.A = var1;
         if (this.Y == null) {
            return;
         }

         var10000 = this;
      }

      m.n var3 = var10000.Y;
      var3.discard();
      this.H(var3.getX(), var3.getY(), var3.getZ());
      this.Y.setHealth(var3.getHealth());
      this.Y.setAbsorptionAmount(var3.getAbsorptionAmount());
      Iterator var4 = var3.getActiveEffects().iterator();

      while (true) {
         if (var4.hasNext()) {
            MobEffectInstance var5 = (MobEffectInstance)var4.next();
            this.Y.addEffect(new MobEffectInstance(var5));
            if (var2 != 0) {
               break;
            }

            if (var2 == 0) {
               continue;
            }
         }

         gw.a("FakePlayer", "Renamed to {}", new Object[]{var1.name()});
         break;
      }
   }

   public void equip(com.larpclient.loader.un.h var1) {
      int var10000 = __$h.e;
      this.A = var1;
      int var2 = var10000;
      m var5 = this;
      if (var2 == 0) {
         if (this.Y == null) {
            return;
         }

         this.Y.setItemInHand(InteractionHand.MAIN_HAND, this.k(s(var1.mainHand())));
         var5 = this;
      }

      var5.Y.setItemInHand(InteractionHand.OFF_HAND, this.k(s(var1.offHand())));
      String var3 = var1.armor().toLowerCase(Locale.ROOT);
      int var4 = 0;

      while (var4 < g.length) {
         this.Y.setItemSlot(g[var4], var1.armor().equalsIgnoreCase("None") ? ItemStack.EMPTY : this.k(s("minecraft:" + var3 + "_" + m[var4])));
         var4++;
         if (var2 != 0) {
            break;
         }
      }
   }

   private ItemStack k(Item var1) {
      int var2 = __$h.e;
      if (var1 == Items.AIR) {
         return ItemStack.EMPTY;
      }

      ItemStack var3 = new ItemStack(var1);
      if (var2 == 0 && this.A.glint()) {
         var3.set(DataComponents.ENCHANTMENT_GLINT_OVERRIDE, true);
      }

      return var3;
   }

   private static Item s(String var0) {
      int var10000 = __$h.e;
      Identifier var2 = Identifier.tryParse(var0);
      int var1 = var10000;
      Object var3 = var2;
      if (var1 == 0) {
         if (var2 == null) {
            return Items.AIR;
         }

         var3 = BuiltInRegistries.ITEM.getValue(var2);
      }

      return (Item)var3;
   }

   private void U(LocalPlayer var1) {
      m var11;
      label28: {
         float var3;
         float var4;
         label27: {
            var3 = 0.0F;
            var4 = 0.0F;
            int var2 = __$h.e;
            com.larpclient.loader.un.h var10000 = this.A;
            if (var2 == 0) {
               if (this.A.facing().equalsIgnoreCase("Spawn Direction")) {
                  var3 = this.W;
                  var4 = this.e;
                  if (var2 == 0) {
                     break label27;
                  }
               }

               var11 = this;
               if (var2 != 0) {
                  break label28;
               }

               var10000 = this.A;
            }

            if (var10000.facing().equalsIgnoreCase("Face You")) {
               double var5 = var1.getX() - this.Y.getX();
               double var7 = var1.getZ() - this.Y.getZ();
               double var9 = var1.getEyeY() - this.Y.getEyeY();
               var3 = (float)(Mth.atan2(var7, var5) * 180.0F / (float)Math.PI) - 90.0F;
               var4 = (float)(-(Mth.atan2(var9, Math.sqrt(var5 * var5 + var7 * var7)) * 180.0F / (float)Math.PI));
            }
         }

         this.Y.setYRot(var3);
         this.Y.setXRot(var4);
         this.Y.setYHeadRot(var3);
         this.Y.setYBodyRot(var3);
         this.Y.setShiftKeyDown(this.A.sneak());
         var11 = this;
      }

      var11.Y.setPose(this.A.sneak() ? Pose.CROUCHING : Pose.STANDING);
   }

   private String f() {
      int var1 = __$h.e;
      m var10000 = this;
      if (var1 == 0) {
         if (!this.A.skin().equalsIgnoreCase("Player")) {
            return "";
         }

         var10000 = this;
      }

      String var2 = var10000.A.skinPlayer().strip();
      String var3 = var2;
      if (var1 == 0) {
         var3 = var2.isEmpty() ? this.A.name() : var2;
      }

      return var3;
   }

   private void K() {
      long var10 = 0;
      int var10000 = __$h.e;
      String var2 = this.f();
      long var3 = System.nanoTime();
      int var1 = var10000;
      String var8 = var2;
      m var10001 = this;
      if (var1 == 0) {
         if (!var2.equals(this.M)) {
            this.M = var2;
            this.K = var3;
         }

         var8 = var2;
         var10001 = this;
      }

      label43: {
         byte var9 = (byte)(var8.equals(var10001.F) ? 1 : 0);
         if (var1 == 0) {
            if (var9 != 0) {
               return;
            }

            var10 = var3;
            if (var1 != 0) {
               break label43;
            }

            long var12;
            var9 = (byte)((var12 = var3 - this.K - 600000000L) == 0L ? 0 : (var12 < 0L ? -1 : 1));
         }

         if (var9 < 0) {
            return;
         }

         var10 = ++this.U;
      }

      long var5 = var10;
      m var11 = this;
      if (var1 == 0) {
         this.F = var2;
         this.f = null;
         if (var2.isEmpty()) {
            return;
         }

         var11 = this;
      }

      var11.I = "Looking up " + var2 + "...";
      Minecraft var7 = W();
      CompletableFuture.<Optional>supplyAsync(() -> var7.services().profileResolver().fetchByName(var2), Util.nonCriticalIoPool())
         .whenComplete((var5x, var6) -> var7.execute(() -> this.p(var5, var2, var5x, var6)));
   }

   private void p(long var1, String var3, Optional<GameProfile> var4, Throwable var5) {
      int var6 = __$h.e;
      if (var1 == this.U) {
         if (var5 != null) {
            this.I = "Skin lookup failed; showing the default skin";
            gw.F("FakePlayer", "Skin lookup for " + var3 + " failed; default skin kept", var5);
            if (var6 == 0) {
               return;
            }
         }

         if (var4.isEmpty()) {
            this.I = "No player named " + var3;
            gw.b("FakePlayer", "No profile for {}; default skin kept", new Object[]{var3});
            if (var6 == 0) {
               return;
            }
         }

         this.f = W().getSkinManager().createLookup((GameProfile)var4.get(), false);
         this.I = "Copied " + ((GameProfile)var4.get()).name();
         gw.C("FakePlayer", "Copying the skin of {}", new Object[]{((GameProfile)var4.get()).name()});
      }
   }

   private void x(LocalPlayer var1) {
      int var2 = __$h.e;
      LocalPlayer var10000 = var1;
      if (var2 == 0) {
         if (var1 == null) {
            return;
         }

         var10000 = var1;
      }

      if (!(var10000.distanceToSqr(this.Y) > 36.0)) {
         float var3 = this.y(var1);
         long var4 = System.currentTimeMillis();
         if (var2 == 0) {
            if (var4 - this.V >= 100L) {
               var1.playSound(V(var1) ? SoundEvents.PLAYER_ATTACK_CRIT : SoundEvents.PLAYER_ATTACK_STRONG, 1.0F, 1.0F);
               this.V = var4;
            }

            this.Q(var3);
         }
      }
   }

   private static boolean V(LocalPlayer var0) {
      int var1 = __$h.e;
      LocalPlayer var10000 = var0;
      if (var1 == 0) {
         if (!(var0.getDeltaMovement().y < -0.08)) {
            return false;
         }

         var10000 = var0;
      }

      if (var1 == 0) {
         if (var10000.onGround()) {
            return false;
         }

         var10000 = var0;
      }

      boolean var2 = var10000.isSprinting();
      return var1 != 0 ? var2 : !var2;
   }

   private float y(LocalPlayer var1) {
      int var10000 = __$h.e;
      float var3 = var1.getAttackStrengthScale(0.5F);
      float var4 = (float)(var1.getAttributeValue(Attributes.ATTACK_DAMAGE) * (0.2F + var3 * var3 * 0.8F));
      int var2 = var10000;
      LocalPlayer var7 = var1;
      if (var2 == 0) {
         if (V(var1)) {
            var4 *= 1.5F;
         }

         var7 = var1;
      }

      ItemStack var5 = var7.getMainHandItem();
      int var6 = var1.level()
         .registryAccess()
         .lookupOrThrow(Registries.ENCHANTMENT)
         .get(Enchantments.SHARPNESS)
         .map(var1x -> EnchantmentHelper.getItemEnchantmentLevel(var1x, var5))
         .orElse(0);
      return var6 > 0 ? var4 + 0.5F + 0.5F * var6 : var4;
   }

   private void Q(float var1) {
      com.larpclient.loader.features.q8.m.n var6 = null;
      m var7 = null;
      int var10000 = __$h.e;
      float var3 = this.Y.getAbsorptionAmount();
      int var2 = var10000;
      float var5 = var3;
      if (var2 == 0) {
         if (var3 > 0.0F) {
            float var4 = Math.min(var3, var1);
            this.Y.setAbsorptionAmount(var3 - var4);
            var1 -= var4;
         }

         var5 = var1;
      }

      label43: {
         label44: {
            if (var2 == 0) {
               if (var5 > 0.0F) {
                  this.Y.setHealth(Math.max(this.Y.getHealth() - var1, 0.5F));
               }

               this.Y.hurtTime = 10;
               this.Y.setInvulnerableTime(10);
               this.N(MobEffects.REGENERATION, 100, 900);
               this.N(MobEffects.ABSORPTION, 20, 100);
               var6 = this.Y;
               if (var2 != 0) {
                  break label44;
               }

               var5 = this.Y.getHealth();
            }

            if (!(var5 <= 1.0F)) {
               return;
            }

            var7 = this;
            if (var2 != 0) {
               break label43;
            }

            var6 = this.Y;
         }

         if (!var6.getOffhandItem().is(Items.TOTEM_OF_UNDYING)) {
            return;
         }

         var7 = this;
      }

      var7.B();
   }

   private void N(Holder<MobEffect> var1, int var2, int var3) {
      label25: {
         int var10000 = __$h.e;
         MobEffectInstance var5 = this.Y.getEffect(var1);
         int var4 = var10000;
         MobEffectInstance var6 = var5;
         if (var4 == 0) {
            if (var5 == null) {
               break label25;
            }

            var6 = var5;
         }

         if (var4 != 0 || var6.getDuration() >= var2) {
            return;
         }
      }

      this.Y.addEffect(new MobEffectInstance(var1, var3, 1));
   }

   private void B() {
      Minecraft var1 = W();
      var1.player.playSound(SoundEvents.TOTEM_USE, 1.0F, 1.0F);
      var1.particleEngine.createTrackingEmitter(this.Y, ParticleTypes.TOTEM_OF_UNDYING, 30);
      this.Y.removeAllEffects();
      this.Y.setHealth(4.0F);
      this.Y.setAbsorptionAmount(12.0F);
      this.h = 1400;
      gw.a("FakePlayer", "Totem popped", new Object[0]);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   private final class n extends RemotePlayer {
      private static  String[] a;
      private static  String[] b;

      n(ClientLevel var2, GameProfile var3) {
         super(var2, var3);
      }

      public PlayerSkin getSkin() {
         int var10000 = __$h.e;
         LocalPlayer var2 = com.larpclient.loader.features.q8.m.W().player;
         int var1 = var10000;
         com.larpclient.loader.un.h var3 = m.this.A;
         if (var1 == 0) {
            if (m.this.A.skin().equalsIgnoreCase("Yours")) {
               if (var1 != 0) {
                  return var2.getSkin();
               }

               if (var2 != null) {
                  return var2.getSkin();
               }
            }

            if (var1 != 0) {
               return super.getSkin();
            }

            var3 = m.this.A;
         }

         if (var3.skin().equalsIgnoreCase("Player")) {
            if (var1 != 0) {
               return super.getSkin();
            }

            if (m.this.f != null) {
               return m.this.f.get();
            }
         }

         return super.getSkin();
      }

      void Y(LocalPlayer var1) {

         int var2;
         byte var4;
         label24: {
            var2 = __$h.e;
            Object var10000 = var1;
            if (var2 == 0) {
               if (var1 == null) {
                  var4 = 127;
                  break label24;
               }

               var10000 = var1.getEntityData().get(DATA_PLAYER_MODE_CUSTOMISATION);
            }

            var4 = (Byte)var10000;
         }

         byte var3 = var4;
         SynchedEntityData var5 = this.getEntityData();
         if (var2 == 0) {
            if ((Byte)var5.get(DATA_PLAYER_MODE_CUSTOMISATION) == var3) {
               return;
            }

            var5 = this.getEntityData();
         }

         var5.set(DATA_PLAYER_MODE_CUSTOMISATION, var3);
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static { /* Obfuscated string initialization removed. */ }

      private static String a(int var0, int var1) { return ""; }
   }
}
