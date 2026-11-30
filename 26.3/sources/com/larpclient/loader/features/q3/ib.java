package com.larpclient.loader.features.q3;

import com.larpclient.loader.j;
import com.larpclient.loader.n8;
import net.minecraft.client.Minecraft;

public final class ib implements j {
   private final ry D = new ry();

   public n8 engine() {
      return this.D;
   }

   public String handText(int var1) {
      return ru.W().D(var1);
   }

   public int countTemplates() {
      return in.q().countTemplates();
   }

   public void setHandCount(int var1) {
      ru.W().z(var1);
   }

   public void selectHand(int var1) {
      ru.W().L(var1);
   }

   public int selectedHand() {
      return ru.W().N();
   }

   public String planText() {
      return ru.W().J();
   }

   public boolean hasImportedTemplates() {
      return n.y().Q();
   }

   public String importHotbar() {
      return n.y().V(Minecraft.getInstance());
   }

   public boolean visibleScreen(Minecraft var1) {
      return n.y().s(var1);
   }

   public void setForceOnlySide(String var1) {
      ru.W().o(var1);
   }

   public void close() {
      this.D.close();
   }
}
