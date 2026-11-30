package com.larpclient;

import com.mojang.authlib.GameProfile;
import java.util.function.Supplier;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.PlayerFaceExtractor;
import net.minecraft.client.resources.DefaultPlayerSkin;
import net.minecraft.world.entity.player.PlayerSkin;

public final class kv {
   private static final long t = 10000000000L;
   private Supplier<PlayerSkin> R;
   private GameProfile Z;
   private int Y = -1;
   private PlayerSkin I;
   private long j = -1L;
   private static  String[] a;
   private static  String[] b;

   public PlayerSkin r() {
      kv var6 = null;
      GameProfile var7 = null;
      int var1;
      Object var8;
      label55: {
         label54: {
            Minecraft var2;
            label58: {
               int var3;
               GameProfile var4;
               label59: {
                  int var10000 = p4.J;
                  var2 = Minecraft.getInstance();
                  var3 = bk.U;
                  var1 = var10000;
                  var4 = var2.getGameProfile();
                  var6 = this;
                  if (var1 == 0) {
                     if (this.R != null) {
                        var7 = var4;
                        if (var1 != 0) {
                           break label59;
                        }

                        if (var4.equals(this.Z)) {
                           var8 = this;
                           if (var1 != 0) {
                              break label55;
                           }

                           if (this.Y == var3) {
                              break label54;
                           }
                        }
                     }

                     var6 = this;
                  }

                  if (var1 != 0) {
                     break label58;
                  }

                  var7 = var6.Z;
               }

               if (var7 != null) {
                  var6 = this;
                  if (var1 != 0) {
                     break label58;
                  }

                  if (!this.Z.id().equals(var4.id())) {
                     this.I = DefaultPlayerSkin.get(var4);
                     this.j = System.nanoTime();
                     gw.C("Accounts", "Game account changed; menu skin lookup restarted, native fallback shown until the texture loads");
                  }
               }

               this.Z = var4;
               this.Y = var3;
               var6 = this;
            }

            var6.R = var2.getSkinManager().createLookup(this.Z, false);
         }

         var8 = this.R.get();
      }

      PlayerSkin var5 = (PlayerSkin)var8;
      kv var9 = this;
      if (var1 == 0) {
         if (this.j < 0L) {
            return var5;
         }

         var9 = this;
      }

      var9.D(var5);
      return var5;
   }

   private void D(PlayerSkin var1) {
      int var10000 = p4.J;
      long var3 = System.nanoTime() - this.j;
      int var2 = var10000;
      byte var5 = (byte)(com.larpclient.DecompiledValues.byteValue(var1.equals(this.I)));
      if (var2 == 0) {
         if (var5 == 0) {
            gw.C("Accounts", "Switched account skin ready after {} ms", var3 / 1000000L);
            this.j = -1L;
            if (var2 == 0) {
               return;
            }
         }

         long var6;
         var5 = (byte)((var6 = var3 - 10000000000L) == 0L ? 0 : (var6 < 0L ? -1 : 1));
      }

      if (var5 > 0) {
         gw.b("Accounts", "Switched account still shows the default skin after {} s; it has no custom skin or the skin service is unavailable", var3 / 1000000000L);
         this.j = -1L;
      }
   }

   public void S(GuiGraphicsExtractor var1, int var2, int var3, int var4) {
      PlayerFaceExtractor.extractRenderState(var1, this.r(), var2, var3, var4, g5.q(-1));
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
