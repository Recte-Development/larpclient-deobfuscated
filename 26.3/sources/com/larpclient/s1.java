package com.larpclient;

import com.larpclient.module.Module;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.client.resources.sounds.SoundInstance.Attenuation;
import net.minecraft.client.sounds.SoundEngine.PlayResult;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundSource;

public final class s1 {
   private static  Identifier W;
   private static boolean L;
   private static  String[] a;
   private static  String[] b;

   private s1() {
   }

   public static SimpleSoundInstance p() {
      boolean var0 = ht.c;
      SimpleSoundInstance var10000 = new SimpleSoundInstance(
         W, SoundSource.MASTER, 1.0F, 1.0F, SoundInstance.createUnseededRandom(), false, 0, Attenuation.NONE, 0.0, 0.0, 0.0, true
      );
      if (var0) {
         Module.Z = !Module.Z;
      }

      return var10000;
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public static void u() {
      boolean var10000 = ht.c;
      Minecraft var1 = Minecraft.getInstance();
      boolean var0 = var10000;
      Minecraft var5 = var1;
      if (!var0) {
         if (var1 == null) {
            return;
         }

         var5 = var1;
      }

      if (!var0) {
         if (!var5.isSameThread()) {
            var1.execute(s1::u);
            return;
         }

         var5 = var1;
      }

      if (var0) {
         try {
            PlayResult var2 = var5.getSoundManager().play(p());
            if (!var0) {
               if (L) {
                  return;
               }

               L = true;
            }

            gw.C("ESP", "Notification sound uses Minecraft Master volume; playback={}", var2);
         } catch (RuntimeException var3) {
            gw.f("ESP", "Notification playback failed; alerts remain available, reload resources to retry", var3);
         }
      } else if (!(var5.options.getFinalSoundSourceVolume(SoundSource.MASTER) <= 0.0F)) {
         label41:
         try {
            var5 = var1;
            break label41;
         } catch (RuntimeException var4) {
            gw.f("ESP", "Notification playback failed; alerts remain available, reload resources to retry", var4);
         }
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
