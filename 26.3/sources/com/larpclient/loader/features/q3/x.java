package com.larpclient.loader.features.q3;

import com.larpclient.loader.n8;
import com.larpclient.loader.nf;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;

public final class x implements nf {
   private final ry C = new ry();

   public n8 engine() {
      return this.C;
   }

   public boolean hasXMap() {
      return i7.d().c();
   }

   public void storeHeldXMap() {
      i7.d().w();
   }

   public void clearXMap() {
      i7.d().j();
   }

   public void setXMapId(int var1) {
      i.j().Y(var1);
   }

   public void bindNoteBlock(BlockPos var1) {
      i7.d().s(Minecraft.getInstance(), var1);
   }

   public int noteBlockCount() {
      return i.j().e();
   }

   public void setTarget(String var1) {
      i7.d().z(var1);
   }

   public void close() {
      this.C.close();
   }
}
