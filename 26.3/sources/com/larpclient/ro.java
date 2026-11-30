package com.larpclient;

import com.larpclient.module.Module;
import java.util.List;
import java.util.Set;
import java.util.function.Supplier;
import net.minecraft.client.gui.screens.Screen;

interface ro {
   ro s = new ro() {};

   default boolean clientTool(Module var1) {
      return false;
   }

   default boolean donutRig(Module var1) {
      return false;
   }

   default boolean companion(Module var1) {
      return false;
   }

   default String section(Module var1) {
      return "";
   }

   default void groups(Module var1, List<mr.w> var2, Set<com.larpclient.module.p<?>> var3) {
   }

   default List<mr.w> trailingGroups(Module var1) {
      return List.of();
   }

   default boolean widePage(Module var1) {
      return false;
   }

   default boolean standingPicture(ab var1) {
      return false;
   }

   default void placePicture(ab var1, int var2, int var3, int var4, int var5) {
   }

   default ro.r page(Module var1) {
      return null;
   }

   interface p {
      Screen screen();

      void text(String var1);

      void text(Supplier<String> var1);

      am command(String var1, Runnable var2);

      void add(ab var1);

      void rebuild();
   }

   interface r {
      default void select() {
      }

      default void beforeSettings(ro.p var1) {
      }

      default boolean setting(ro.p var1, com.larpclient.module.p<?> var2) {
         return false;
      }

      default void afterSettings(ro.p var1) {
      }

      default void reset() {
      }

      default void tick() {
      }
   }
}
