package com.larpclient.loader;

import net.minecraft.core.BlockPos;

public interface nf extends fd {
   boolean hasXMap();

   void storeHeldXMap();

   void clearXMap();

   void setXMapId(int var1);

   void bindNoteBlock(BlockPos var1);

   int noteBlockCount();

   void setTarget(String var1);
}
