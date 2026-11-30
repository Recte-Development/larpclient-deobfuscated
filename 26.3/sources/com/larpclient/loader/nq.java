package com.larpclient.loader;

import java.util.function.BooleanSupplier;
import net.minecraft.client.player.LocalPlayer;

public interface nq extends AutoCloseable {
   void eat(LocalPlayer var1, BooleanSupplier var2, BooleanSupplier var3);

   void release();

   @Override
   default void close() {
      this.release();
   }
}
