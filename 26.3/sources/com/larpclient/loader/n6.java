package com.larpclient.loader;

import com.larpclient.hu;
import com.larpclient.s4;
import com.larpclient.module.vp;
import java.util.List;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Input;
import net.minecraft.world.phys.Vec3;

public interface n6 extends AutoCloseable {
   void attach(s4 var1, n6.c var2);

   void enable(Runnable var1);

   void disable(Runnable var1);

   void turnOff(Runnable var1);

   void tick();

   void clientTick();

   void chat(Component var1);

   void draw();

   void schematicChanged();

   void placementChanged();

   void aimAt(Vec3 var1, float var2);

   void aimPlacement(float var1, float var2);

   boolean wantsView();

   Input steeringKeys();

   List<hu.v> commands();

   String summary();

   String detail();

   List<hu.t> settingGroups();

   void panelTick();

   hu.h status();

   hu.g hudCard();

   com.larpclient.pl previewSchematic();

   String previewEmpty();

   boolean running();

   int placedCount();

   com.larpclient.pl schematic();

   String loadError();

   boolean loading();

   int[] counts();

   @Override
   void close();

   record c(
      vp schematicName,
      vp origin,
      com.larpclient.module.i rotation,
      com.larpclient.module.i mirror,
      com.larpclient.module.q autoMove,
      com.larpclient.module.q sprint,
      com.larpclient.module.q safeSneak,
      com.larpclient.module.q refillHotbar,
      com.larpclient.module.z reach,
      com.larpclient.module.z placeDelay,
      com.larpclient.module.q autoEat,
      com.larpclient.module.q showPreview,
      com.larpclient.module.q showCorrect,
      com.larpclient.module.z previewRange,
      com.larpclient.module.q showPath,
      com.larpclient.module.q statusCard,
      com.larpclient.module.q notifyWhenDone,
      com.larpclient.module.q pauseInGui,
      com.larpclient.module.q pillars,
      com.larpclient.module.z pillarHeight,
      com.larpclient.module.i pillarBlock,
      com.larpclient.module.q restock,
      com.larpclient.module.q putBack,
      com.larpclient.module.h markKey,
      vp restockMarks,
      com.larpclient.module.z restockDistance,
      com.larpclient.module.q showRestock,
      com.larpclient.module.q staffStop,
      com.larpclient.module.z staffRange,
      com.larpclient.module.z logOffDelay,
      vp logOffMessage,
      com.larpclient.module.q buy,
      com.larpclient.module.z maxPerItem,
      com.larpclient.module.z maxPerBuy,
      com.larpclient.module.z maxSpend,
      com.larpclient.module.i placementMode,
      com.larpclient.module.q followRecording,
      com.larpclient.module.q relogOnGhosts,
      List<vp> moreMarks,
      vp customPillar,
      com.larpclient.module.q stashShulkers
   ) {
   
    public static boolean O = false;

    public static int q(Object... args) { return 0; }

    public static int z = 0;

    public static int W = 0;

    public static int T = 0;

    public static int q = 0;

    public static java.lang.String D = null;

    public static java.lang.String f = null;

    public static boolean V(Object... args) { return false; }

    public static java.util.ArrayList Y = null;

    public static <T> T u(Object... args) { return null; }

    public static boolean N(Object... args) { return false; }

    public static net.minecraft.world.level.block.state.BlockState t(Object... args) { return null; }

    public static java.lang.Object o = null;

    public static int y = 0;

    public static int[] e = null;

    public static com.larpclient.loader.features.q0.q.m f(Object... args) { return null; }

    public static int S = 0;

    public static int d = 0;

    public static int m = 0;

    public static boolean I = false;

    public static <T> T Z(Object... args) { return null; }

    public static net.minecraft.world.level.block.state.BlockState[] Q = null;

    public static int C(Object... args) { return 0; }

    public static com.larpclient.pl.f N = null;

    public static int[] k = null;

    public static java.lang.Object v = null;
}
}
