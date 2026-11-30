package com.larpclient.module;

import com.larpclient.g9;
import com.larpclient.gl;
import com.larpclient.gw;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.core.ClientAsset.Texture;
import net.minecraft.world.entity.player.PlayerSkin;

public final class wv extends Module {
   private static wv A;
   private final i D = this.addSetting(new i("Cape", "Official cape to wear. Only your client shows it", "MineCon 2011", g9.o()) {
      @Override
      public boolean isSearchable() {
         return true;
      }

      @Override
      public String getModeLabel(String var1) {
         return g9.o(var1);
      }

      @Override
      public int drawModeIcon(GuiGraphicsExtractor var1, String var2, int var3, int var4) {
         boolean var10000 = wm.h;
         g9.f var6 = g9.D(var2);
         boolean var5 = var10000;
         g9.f var8 = var6;
         if (!var5) {
            if (var6 == null) {
               return 0;
            }

            var8 = var6;
         }

         label23: {
            Texture var7 = gl.w(var8);
            if (!var5) {
               if (var7 == null) {
                  break label23;
               }

               var1.blit(RenderPipelines.GUI_TEXTURED, var7.texturePath(), var3 + 4, var4, 1.0F, 1.0F, 10, 16, 10, 16, 64, 32);
            }

            if (!var5) {
               return 18;
            }
         }

         var1.fill(var3 + 4, var4, var3 + 14, var4 + 16, 822083583);
         return 18;
      }
   });
   private volatile Texture T;
   private long V;
   private long W;
   private volatile String p = "Choose a cape";
   private static  String[] a;
   private static  String[] b;

   public wv() {
      super("Capes", "Wear any official cape, like the MineCon ones. Only you can see it", Category.VISUALS, -1);
      A = this;
      this.D.h(var1 -> {
         boolean var2 = wm.h;
         wv var10000 = this;
         if (!var2) {
            if (!this.isRuntimeActive()) {
               return;
            }

            var10000 = this;
         }

         var10000.O();
      });
   }

   public static wv v() {
      return A;
   }

   @Override
   public String getStatus() {
      return this.p;
   }

   @Override
   public void onEnable() {
      this.O();
   }

   @Override
   public void onTick() {
      boolean var1 = wm.h;
      long var10000 = this.W;
      if (!var1) {
         if (this.W == 0L) {
            return;
         }

         var10000 = System.nanoTime();
      }

      if (var10000 >= this.W) {
         this.O();
      }
   }

   @Override
   public void onDisable() {
      this.V++;
      this.T = null;
      this.W = 0L;
      this.p = "Original cape restored";
      gw.C("Capes", "Disabled; original cape restored");
   }

   private void O() {
      this.W = 0L;
      boolean var10000 = wm.h;
      long var2 = ++this.V;
      boolean var1 = var10000;
      g9.f var4 = g9.D(this.D.getValue());
      g9.f var6 = var4;
      if (!var1) {
         if (var4 == null) {
            this.T = null;
            this.p = "Choose a cape";
            return;
         }

         var6 = var4;
      }

      CompletableFuture var5 = gl.I(var6);
      if (!var1) {
         if (var5.isDone()) {
            if (var1) {
               return;
            }

            if (!var5.isCompletedExceptionally()) {
               this.T = (Texture)var5.join();
               this.p = var4.label();
               return;
            }
         }

         this.p = "Loading " + var4.label() + "...";
         var5.whenCompleteAsync((var4x, var5x) -> {
            boolean var6x = wm.h;
            long var7;
            int var10000x = (var7 = var2 - this.V) == 0L ? 0 : (var7 < 0L ? -1 : 1);
            if (!var6x) {
               if (var10000x != 0) {
                  return;
               }

               var10000x = (this.isRuntimeActive() ? 1 : 0);
            }

            if (var10000x != 0) {
               if (var5x != null) {
                  this.p = "Could not load " + var4.label() + ". Retrying in 30 seconds";
                  this.W = System.nanoTime() + 30000000000L;
               } else {
                  this.T = var4x;
                  this.p = var4.label();
                  gw.C("Capes", "Wearing {}", var4.label());
               }
            }
         }, getMc());
      }
   }

   public PlayerSkin v(PlayerSkin var1) {
      net.minecraft.core.ClientAsset.Texture var7 = null;
      boolean var2 = wm.h;
      PlayerSkin var10000 = var1;
      if (!var2) {
         label36:
         if (var1 != null) {
            Object var5 = this;
            if (!var2) {
               if (!this.isOperational()) {
                  break label36;
               }

               var5 = this.D.getValue();
            }

            label26: {
               g9.f var3 = g9.D((String)var5);
               g9.f var6 = var3;
               if (!var2) {
                  if (var3 == null) {
                     var7 = null;
                     break label26;
                  }

                  var6 = var3;
               }

               var7 = gl.w(var6);
            }

            Texture var4 = var7;
            return var4 == null ? var1 : new PlayerSkin(var1.body(), var4, null, var1.model(), var1.secure());
         }

         var10000 = var1;
      }

      return var10000;
   }

   public PlayerSkin M(UUID var1, PlayerSkin var2) {
      Texture var4 = this.T;
      boolean var3 = wm.h;
      if (var4 != null) {
         if (var3) {
            return var2;
         }

         if (var2 != null && this.isRuntimeActive() && mc.player != null && var1.equals(mc.player.getUUID())) {
            return new PlayerSkin(var2.body(), var4, null, var2.model(), var2.secure());
         }
      }

      return var2;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }
}
