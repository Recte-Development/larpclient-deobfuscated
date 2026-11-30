package com.larpclient.loader;

import com.larpclient.k7;
import com.larpclient.module.Module;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.network.protocol.game.ClientboundEntityEventPacket;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;

public interface pm extends AutoCloseable {
   void tick(pm.j var1);

   void prepare(pm.j var1);

   boolean holdsView(pm.j var1, LocalPlayer var2, ClientLevel var3);

   k7 returnTurn();

   void entityEvent(pm.j var1, ClientboundEntityEventPacket var2);

   void auraAttack(pm.j var1, LivingEntity var2);

   void localAttack(pm.j var1, Player var2, Entity var3);

   boolean yieldsKillAura(pm.j var1);

   void returnSlot(pm.j var1, boolean var2);

   void killPauseOff();

   void rotationChanged(pm.j var1);

   void reset(pm.j var1);

   void forget();

   @Override
   default void close() {
      this.forget();
   }

   interface j {
      Module module();

      boolean ready();

      boolean weaknessBlocksAttack();

      double targetRange();

      boolean players();

      boolean mobs();

      double minDamage();

      double maxSelf();

      boolean antiSuicide();

      double safetyMargin();

      double maxFriendDamage();

      double breakRange();

      boolean placeObsidian();

      boolean airborneOnly();

      double obsidianDelayMin();

      double obsidianDelayMax();

      double placeDelayMin();

      double placeDelayMax();

      double breakDelayMin();

      double breakDelayMax();

      boolean autoSwitch();

      double switchDelayMin();

      double switchDelayMax();

      boolean swapBack();

      double swapBackDelayMin();

      double swapBackDelayMax();

      boolean withAura();

      double comboDuration();

      boolean visible();

      double rotationSpeed();

      double maxTurn();

      boolean gcdFix();

      boolean humanize();

      double jitter();

      double speedVariation();

      double reactionDelayMin();

      double reactionDelayMax();

      boolean randomAim();

      double killPause();

      boolean debug();

      void highlight(BlockPos var1);

      void engage(LivingEntity var1);

      void status(String var1);
   }
}
