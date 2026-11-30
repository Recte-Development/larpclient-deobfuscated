package com.larpclient.loader.features.q8;

import com.larpclient.al;
import com.larpclient.k_;
import com.larpclient.module.xp;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.renderpearl.api.commands.RenderPass;
import com.mojang.renderpearl.api.textures.FilterMode;
import java.io.IOException;
import java.nio.ByteBuffer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.SimpleTexture;
import net.minecraft.resources.Identifier;

public final class mb extends m4 {
   private static  Identifier R;
   private SimpleTexture E;
   private static  String[] a;
   private static  String[] e;

   public mb() {
      super("nebula", "NebulaClouds");
   }

   @Override
   protected void load(jx var1) throws IOException {
      this.E = new SimpleTexture(R);
      this.E.apply(this.E.loadContents(Minecraft.getInstance().getResourceManager()));
   }

   @Override
   protected void advance(jx var1) {
      this.d = this.d + var1.f * var1.L.A();
      this.C = (this.C + var1.f * Math.toRadians(var1.L.E())) % (Math.PI * 2);
   }

   @Override
   protected void write(jx var1, ByteBuffer var2) {
      xp var4 = var1.L;
      int var10000 = __$h.e;
      al var5 = var4.q();
      K(var2, var5.zenith());
      K(var2, var5.horizon());
      int var3 = var10000;
      k(var2, var4.x(), 0.0F, var4.m$F(), 0.0F);
      ByteBuffer var6 = var2;
      float var10001 = var4.v();
      if (var3 == 0) {
         k(var2, var10001, var4.f(), var4.s(), var4.z());
         k(var2, (float)this.d, (float)this.C, 0.0F, 0.0F);
         var6 = var2;
         var10001 = var4.c() ? 1.0F : 0.0F;
      }

      k(var6, var10001, var4.o(), var4.Q(), 0.0F);
      K(var2, var4.i());
   }

   @Override
   public void bindTextures(RenderPass var1) {
      k_.Q(var1, "NebulaClouds", this.E.getTextureView(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
   }

   @Override
   public void close() {
      int var1 = __$h.e;
      mb var10000 = this;
      if (var1 == 0) {
         super.close();
         if (this.E == null) {
            return;
         }

         this.E.close();
         var10000 = this;
      }

      var10000.E = null;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }
}
