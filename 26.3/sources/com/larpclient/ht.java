package com.larpclient;

import com.larpclient.module.Module;
import java.util.Locale;
import java.util.regex.Pattern;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.scores.DisplaySlot;
import net.minecraft.world.scores.Objective;
import net.minecraft.world.scores.ReadOnlyScoreInfo;
import net.minecraft.world.scores.Scoreboard;
import net.minecraft.world.scores.criteria.ObjectiveCriteria.RenderType;

public final class ht {
   private static  Pattern N;
   private static  ht.j t;
   private static  ht.j z;
   private static boolean h;
   public static boolean c;
   private static  String[] a;
   private static  String[] b;

   private ht() {
   }

   public static float w(LivingEntity var0) {
      int var10000 = (com.larpclient.DecompiledValues.integer(c));
      float var2 = var0.getHealth();
      boolean var1 = com.larpclient.DecompiledValues.bool(var10000);
      LivingEntity var6 = var0;
      if (!var1) {
         if (!(var0 instanceof Player)) {
            return var2;
         }

         var6 = var0;
      }

      Player var3 = (Player)var6;
      Player var7 = var3;
      if (!var1) {
         if (var3 == Minecraft.getInstance().player) {
            return var2;
         }

         var7 = var3;
      }

      int var4 = a(var7);
      if (var4 <= 0) {
         return var2;
      }

      label56: {
         float var5 = Math.max(0.0F, var0.getAbsorptionAmount());
         double var8 = var4;
         float var10001 = var2;
         if (!var1) {
            if (Math.abs(var8 - Math.ceil(var2)) <= 1.0) {
               return var2;
            }

            var10000 = var4;
            if (var1) {
               break label56;
            }

            var8 = var4;
            var10001 = var2 + var5;
         }

         if (Math.abs(var8 - Math.ceil(var10001)) <= 1.0) {
            return var2;
         }

         var10000 = (com.larpclient.DecompiledValues.integer(h));
      }

      if (!var1) {
         if (var10000 == 0) {
            h = true;
            gw.C(a(-29498, -1826), a(-29499, 19113), var2, var4);
         }

         var10000 = var4;
      }

      return Math.min(var10000, Math.max(1.0F, var0.getMaxHealth()));
   }

   public static double R(LivingEntity var0) {
      boolean var1 = c;
      double var10000 = Math.clamp(w(var0) / Math.max(1.0F, var0.getMaxHealth()), 0.0F, 1.0F);
      if (Module.Z) {
         c = !var1;
      }

      return var10000;
   }

   private static int a(Player var0) {
      int var10000 = (com.larpclient.DecompiledValues.integer(c));
      ClientLevel var2 = Minecraft.getInstance().level;
      boolean var1 = com.larpclient.DecompiledValues.bool(var10000);
      ClientLevel var5 = var2;
      if (!var1) {
         if (var2 == null) {
            return -1;
         }

         var5 = var2;
      }

      Scoreboard var3 = var5.getScoreboard();
      int var4 = F(var3, var3.getDisplayObjective(DisplaySlot.BELOW_NAME), t, var0);
      var10000 = var4;
      if (!var1) {
         var10000 = var4 > 0 ? var4 : F(var3, var3.getDisplayObjective(DisplaySlot.LIST), z, var0);
      }

      return var10000;
   }

   private static int F(Scoreboard var0, Objective var1, ht.j var2, Player var3) {
      boolean var4 = c;
      if (var1 != null) {
         byte var10000 = (byte)(com.larpclient.DecompiledValues.byteValue(var2.o(var1)));
         if (var4) {
            return var10000;
         }

         if (var10000 != 0) {
            ReadOnlyScoreInfo var5 = var0.getPlayerScoreInfo(var3, var1);
            ReadOnlyScoreInfo var6 = var5;
            if (!var4) {
               if (var5 == null) {
                  return -1;
               }

               var6 = var5;
            }

            return var6.value();
         }
      }

      return -1;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   private static final class j {
      private Objective H;
      private Component m;
      private boolean U;
      private static  String a;

      boolean o(Objective var1) {
      Component var5 = null;
         boolean var2 = ht.c;
         Objective var10000 = var1;
         if (!var2) {
            if (var1.getRenderType() == RenderType.HEARTS) {
               return true;
            }

            var10000 = var1;
         }

         Component var3;
         label47: {
            var3 = var10000.getDisplayName();
            if (var1 == this.H) {
               var5 = var3;
               if (var2) {
                  break label47;
               }

               if (var3 == this.m) {
                  return this.U;
               }
            }

            var5 = var3;
         }

         boolean var10001;
         String var4 = var5.getString().toLowerCase(Locale.ROOT);
         this.H = var1;
         this.m = var3;
         var10001 = var4.contains("❤");
         label41:
         if (!var2) {
            if (!var10001) {
               var10001 = var4.contains("♥");
               if (var2) {
                  break label41;
               }

               if (!var10001) {
                  var10001 = var4.contains(a);
                  if (var2) {
                     break label41;
                  }

                  if (!var10001) {
                     var10001 = ht.N.matcher(var4).find();
                     if (var2) {
                        break label41;
                     }

                     if (!var10001) {
                        var10001 = false;
                        break label41;
                     }
                  }
               }
            }

            var10001 = true;
         }

         this.U = var10001;
         return this.U;
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static { /* Obfuscated string initialization removed. */ }
   }
}
