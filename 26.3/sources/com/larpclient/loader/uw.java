package com.larpclient.loader;

import com.larpclient.hu;
import com.larpclient.sg;
import com.larpclient.module.vp;
import java.util.Collection;
import java.util.List;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.entity.player.Input;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.Vec3;

public interface uw extends AutoCloseable {
   void attach(sg var1, uw.k var2);

   void enable(Runnable var1);

   void disable(Runnable var1);

   void turnOff(Runnable var1);

   void tick();

   void clientTick();

   void draw();

   void cornerChanged();

   String startBlockSet(Collection<BlockPos> var1, String var2);

   boolean stopBlockSet(String var1);

   boolean miningBlockSet();

   int blockSetLeft();

   boolean pickDrill(ItemStack var1);

   boolean pickingDrill();

   boolean selectingArea();

   void selectClick(int var1);

   void beforePositionCorrection(LocalPlayer var1);

   void onPositionCorrection(LocalPlayer var1);

   boolean aimsAtOpenFaces(BlockPos var1);

   boolean aimsAtFaceCentre(BlockPos var1);

   void digFinished(BlockPos var1);

   boolean aimFaceAllowed(BlockPos var1, Direction var2);

   boolean trustsSupport(BlockPos var1);

   void aimAt(Vec3 var1, float var2);

   void aimPlacement(float var1, float var2);

   Input steeringKeys();

   List<hu.v> commands();

   String summary();

   String detail();

   List<hu.t> settingGroups();

   hu.h status();

   hu.g hudCard();

   int layerIndex();

   String phaseName();

   @Override
   void close();

   record k(
      vp corner1,
      vp corner2,
      vp drillName,
      com.larpclient.module.z layerHeight,
      com.larpclient.module.z passWidth,
      com.larpclient.module.z reach,
      com.larpclient.module.q sweepLeftovers,
      com.larpclient.module.q sprint,
      com.larpclient.module.q placeBlocks,
      com.larpclient.module.q autoEat,
      com.larpclient.module.z gappleAfterLosing,
      com.larpclient.module.q xpRepair,
      com.larpclient.module.z repairAt,
      com.larpclient.module.q showArea,
      com.larpclient.module.q showPath,
      com.larpclient.module.q pauseInGui,
      com.larpclient.module.q notifyWhenDone,
      com.larpclient.module.q showProgress,
      com.larpclient.module.q collectDrops,
      com.larpclient.module.h selectKey,
      com.larpclient.module.q autoTool,
      com.larpclient.module.i drillCut,
      com.larpclient.module.q crouch,
      com.larpclient.module.z cameraSpeed
   ) {
   }
}
