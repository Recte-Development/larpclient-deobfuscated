package com.larpclient.loader.features.q8;

import com.larpclient.gw;
import com.larpclient.k_;
import com.larpclient.module.xp;
import com.mojang.renderpearl.api.commands.RenderPass;
import com.mojang.renderpearl.api.pipeline.RenderPipeline;
import java.io.IOException;
import java.nio.ByteBuffer;
import org.lwjgl.system.MemoryStack;

public abstract class m4 implements js {
   private final RenderPipeline z;
   private boolean h;
   protected double d;
   protected double C;
   private static  String[] b;
   private static  String[] c;

   protected m4(String var1, String... var2) {
      this.z = _0.q(var1, var2);
   }

   public final RenderPipeline V() {
      return this.z;
   }

   @Override
   public final void render(jx var1) throws IOException {
      int var2 = __$h.e;
      m4 var10000 = this;
      if (var2 == 0) {
         if (!this.h) {
            com.larpclient.bg.V(this.z);
            this.load(var1);
            this.h = true;
            gw.C(a(-24069, -20368), "Shader compiled and resources ready: {}", new Object[]{k_.L(this.z)});
         }

         var10000 = this;
      }

      var10000.advance(var1);
      MemoryStack var3 = MemoryStack.stackPush();

      try {
         ByteBuffer var4 = var3.calloc(160);
         this.write(var1, var4);
         if (var2 != 0) {
            return;
         }

         var4.position(0).limit(160);
         var1.s.J(var1, this, var4);
      } catch (Throwable var7) {
         if (var2 == 0 && var3 != null) {
            try {
               var3.close();
            } catch (Throwable var6) {
               var7.addSuppressed(var6);
            }
         }

         throw var7;
      }

      if (var3 != null) {
         var3.close();
      }
   }

   protected void advance(jx var1) {
      this.d = this.d + var1.f * var1.L.Z();
      this.C = (this.C + var1.f * Math.toRadians(var1.L.V())) % (Math.PI * 2);
   }

   protected void load(jx var1) throws IOException {
   }

   public void bindTextures(RenderPass var1) {
   }

   protected abstract void write(jx var1, ByteBuffer var2);

   protected void n(jx var1, ByteBuffer var2) {
      this.f(var1, var2, 1.0F, 1.0F);
   }

   protected void f(jx var1, ByteBuffer var2, float var3, float var4) {
      xp var5 = var1.L;
      K(var2, var5.q().zenith());
      K(var2, var5.q().horizon());
      k(var2, (float)this.d, (float)this.C, var5.N(), var5.y() ? 1.0F : 0.0F);
      k(var2, var5.m$F() * var3, var5.z() * var4, 0.0F, var5.U());
      K(var2, var5.r());
      K(var2, var5.d$I());
   }

   protected static void k(ByteBuffer var0, float var1, float var2, float var3, float var4) {
      var0.putFloat(var1).putFloat(var2).putFloat(var3).putFloat(var4);
   }

   protected static void K(ByteBuffer var0, int var1) {
      k(var0, (var1 >> 16 & 0xFF) / 255.0F, (var1 >> 8 & 0xFF) / 255.0F, (var1 & 0xFF) / 255.0F, 1.0F);
   }

   @Override
   public final void reload() {
      this.close();
   }

   @Override
   public void close() {
      this.h = false;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
