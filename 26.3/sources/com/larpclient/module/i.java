package com.larpclient.module;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.world.item.ItemStack;

public class i extends p<String> {
   private List<String> G;
   public static boolean T;
   private static  String a;

   public i(String var1, String var2, String var3, String... var4) {
      super(var1, var2, var3);
      this.G = List.of(var4);
   }

   public boolean acceptsValue(String var1) {
      return this.G.contains(var1);
   }

   public void setValue(String var1) {
      int var2 = p.E;
      i var10000 = this;
      if (var2 == 0) {
         if (!this.G.contains(var1)) {
            throw new IllegalArgumentException("Unknown mode: " + var1);
         }

         var10000 = this;
      }

      var10000.setValue(var1);
   }

   public void G(List<String> var1) {
      int var2 = p.E;
      ArrayList var3 = new ArrayList(var1);
      if (var2 == 0) {
         if (!var3.contains(this.getValue())) {
            var3.add(this.getValue());
         }

         this.G = List.copyOf(var3);
      }
   }

   public List<String> e() {
      return this.G;
   }

   public List<String> getVisibleModes() {
      return this.e();
   }

   public ItemStack getModeIcon(String var1) {
      return ItemStack.EMPTY;
   }

   public int drawModeIcon(GuiGraphicsExtractor var1, String var2, int var3, int var4) {
      return 0;
   }

   public int previewSize() {
      return 0;
   }

   public void drawPreview(GuiGraphicsExtractor var1, String var2, int var3, int var4, int var5) {
   }

   public boolean isSearchable() {
      return false;
   }

   public String getModeLabel(String var1) {
      return var1;
   }

   public List<String> m(String var1) {
      int var10000 = p.E;
      String var3 = var1.strip().toLowerCase(Locale.ROOT).replace('_', ' ');
      int var2 = var10000;
      String var5 = var3;
      if (var2 == 0) {
         if (var3.isEmpty()) {
            return this.getVisibleModes();
         }

         var5 = var3;
      }

      String[] var4 = var5.split(a);
      return this.getVisibleModes().stream().filter(var2x -> {
         String var3x = (this.getModeLabel(var2x) + " " + var2x).toLowerCase(Locale.ROOT).replace('_', ' ');
         return Arrays.stream(var4).allMatch(var3x::contains);
      }).sorted(Comparator.comparingInt(var2x -> {
         int var3x = p.E;
         byte var10000x = (byte)(com.larpclient.DecompiledValues.byteValue(this.getModeLabel(var2x).toLowerCase(Locale.ROOT).replace('_', ' ').equals(var3)));
         if (var3x == 0) {
            var10000x = (byte)(var10000x != 0 ? 0 : 1);
         }

         return var10000x;
      })).toList();
   }

   public void b() {
      List var1 = this.getVisibleModes();
      int var2 = var1.indexOf(this.getValue());
      int var3 = (var2 + 1) % var1.size();
      this.setValue((String)var1.get(var3));
   }

   public void h() {
      List var1 = this.getVisibleModes();
      int var2 = var1.indexOf(this.getValue());
      int var3 = (var2 - 1 + var1.size()) % var1.size();
      this.setValue((String)var1.get(var3));
   }

   public boolean b(String var1) {
      return this.getValue().equalsIgnoreCase(var1);
   }

   @Override
   public String getValueAsString() {
      return this.getValue();
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }
}
