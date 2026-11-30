package com.larpclient;

import java.util.Optional;
import java.util.Map.Entry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.Property;

public final class gx {
   private gx() {
   }

   public static BlockState e(String var0) {
      boolean var10000 = hu.g.T;
      Identifier var2 = Identifier.tryParse(pl.j(var0));
      boolean var1 = var10000;
      if (var2 == null) {
         return null;
      }

      Optional var3 = BuiltInRegistries.BLOCK.getOptional(var2);
      Object var9 = var3;
      if (!var1) {
         if (var3.isEmpty()) {
            return null;
         }

         var9 = var3.get();
      }

      BlockState var4 = ((Block)var9).defaultBlockState();
      StateDefinition var5 = ((Block)var3.get()).getStateDefinition();

      for (Entry var7 : pl.i(var0).entrySet()) {
         Property var8 = var5.getProperty((String)var7.getKey());
         if (var8 != null) {
            var4 = g(var4, var8, (String)var7.getValue());
         }

         if (var1) {
            break;
         }
      }

      return var4;
   }

   private static <T extends Comparable<T>> BlockState g(BlockState var0, Property<T> var1, String var2) {
      return var1.getValue(var2).map(var2x -> (BlockState)var0.setValue(var1, var2x)).orElse(var0);
   }
}
