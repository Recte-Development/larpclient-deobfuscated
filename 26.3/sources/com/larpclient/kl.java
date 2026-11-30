package com.larpclient;

import com.larpclient.module.Module;
import com.larpclient.module.wm;
import com.larpclient.module.x9;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;
import net.minecraft.world.entity.Avatar;
import net.minecraft.world.item.ItemStack;

public final class kl {
   private static boolean n;
   private static  String[] a;
   private static  String[] b;

   private kl() {
   }

   public static void C(Avatar var0, AvatarRenderState var1) {
      com.larpclient.pb var13 = null;
      int var14 = 0;
      int var9 = 0;
      int var2;
      k6 var3;
      x9 var4;
      x9 var8;
      int var10000 = pb.z;
      var3 = (k6)var1;
      var3.larp$roblox(0, null);
      var2 = var10000;
      var4 = x9.T();
      var8 = var4;
      label96:
      if (var2 == 0) {
         if (var4 != null) {
            var8 = var4;
            if (var2 != 0) {
               break label96;
            }

            if (!var4.isEnabled()) {
               var4 = null;
            }
         }

         var8 = var4;
      }

      label89: {
         if (var2 == 0) {
            if (var8 == null) {
               var9 = 0;
               break label89;
            }

            var8 = var4;
         }

         var9 = var8.h(var0);
      }

      int var5;
      var5 = var9;
      wm var6 = wm.d();
      label83:
      if (var5 == 0) {
         wm var10 = var6;
         if (var2 == 0) {
            if (var6 == null) {
               break label83;
            }

            var10 = var6;
         }

         if (var2 == 0) {
            if (!var10.isEnabled()) {
               break label83;
            }

            var10 = var6;
         }

         byte var11 = (byte)(var10.u(var0.getId()) ? 1 : 0);
         if (var2 == 0) {
            if (var11 == 0) {
               break label83;
            }

            var11 = 1;
         }

         var5 = var11;
      }

      label66: {
         var8 = var4;
         if (var2 == 0) {
            if (var4 == null) {
               var13 = null;
               break label66;
            }

            var8 = var4;
         }

         var13 = var8.F(var0);
      }

      label60: {
         pb var7 = var13;
         if (var2 == 0) {
            if (var7 != null) {
               var14 = x9.a();
               if (var2 != 0) {
                  break label60;
               }

               if (var14 == 0) {
                  var7 = null;
               }
            }

            var3.larp$roblox(var5, var7);
         }

         var14 = var5;
      }

      if (var14 == 2) {
         A(var1);
      }

      if (var2 != 0) {
         Module.Z = !Module.Z;
      }
   }

   public static void A(HumanoidRenderState var0) {
      var0.headEquipment = ItemStack.EMPTY;
      var0.headItem.clear();
      var0.wornHeadType = null;
      var0.wornHeadProfile = null;
   }

   public static boolean Q(PlayerModel var0, boolean var1, int var2, pb var3) {
      int var4;
      int var10000;
      label73: {
         label76: {
            var4 = pb.z;
            var10000 = (var1 ? 1 : 0);
            if (var4 == 0) {
               if (var1 == false) {
                  break label76;
               }

               var10000 = var2;
            }

            if (var4 == 0) {
               if (var10000 == 0) {
                  break label76;
               }

               var10000 = (var0.head.visible ? 1 : 0);
            }

            if (var4 != 0) {
               break label73;
            }

            if (var10000 != 0) {
               var10000 = 1;
               break label73;
            }
         }

         var10000 = 0;
      }

      int var5;
      label57: {
         label77: {
            var5 = var10000;
            if (var4 == 0) {
               if (var5 == 0) {
                  break label57;
               }

               var0.head.visible = false;
               if (var4 != 0) {
                  break label77;
               }
            }

            if (n) {
               break label57;
            }

            n = true;
         }

         gw.C("Headless", "Skin model head hidden in the player render path");
      }

      pb var6 = var3;
      if (var4 == 0) {
         if (var3 == null) {
            return (var5 != 0);
         }

         var6 = var3;
      }

      if (var4 == 0) {
         if (var6.right()) {
            var0.rightLeg.visible = false;
         }

         var6 = var3;
      }

      boolean var7 = var6.left();
      if (var4 != 0) {
         return var7;
      }

      if (var7) {
         var0.leftLeg.visible = false;
      }

      return (var5 != 0);
   }

   public static void Q(AvatarRenderState var0) {
      ((k6)var0).larp$roblox(0, null);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
