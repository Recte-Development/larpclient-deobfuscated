package com.larpclient;

import java.util.Collection;
import net.minecraft.core.BlockPos;

public interface hy {
   hy k = new hy() {
      @Override
      public boolean enabled() {
         return false;
      }

      @Override
      public void select(BlockPos var1) {
      }

      @Override
      public void select(BlockPos var1, BlockPos var2) {
      }

      @Override
      public void clear() {
      }

      @Override
      public void onEnable() {
      }
   };

   boolean enabled();

   void select(BlockPos var1);

   void select(BlockPos var1, BlockPos var2);

   default void plan(Collection<BlockPos> var1) {
   }

   void clear();

   void onEnable();

   interface v {
      hy placementPreview();
   }
}
