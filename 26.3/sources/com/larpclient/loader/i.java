package com.larpclient.loader;

import com.larpclient.q6;
import java.util.Map;
import java.util.Set;
import net.minecraft.world.level.block.Block;

public interface i extends AutoCloseable {
   String a = "Base Blocks";

   void reset();

   void scan(i.z var1, Set<Block> var2);

   void render(i.z var1);

   @Override
   default void close() {
      this.reset();
   }

   record z(
      com.larpclient.module.z range,
      com.larpclient.module.z maxOres,
      com.larpclient.module.q oreColors,
      com.larpclient.module.q labels,
      com.larpclient.module.i overlayStyle,
      q6 style,
      Map<Block, Integer> colors,
      Map<Block, String> groups
   ) {
   }
}
