package com.larpclient;

import java.util.Locale;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.client.resources.sounds.SoundInstance.Attenuation;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundSource;

public final class bf {
   private static long I;
   private static boolean a;
   private static  String[] b;
   private static  String[] c;

   private bf() {
   }

   public static SimpleSoundInstance s(bf.z var0) {
      return new SimpleSoundInstance(
         var0.f(), SoundSource.MASTER, var0.l, 1.0F, SoundInstance.createUnseededRandom(), false, 0, Attenuation.NONE, 0.0, 0.0, 0.0, true
      );
   }

   public static void b(bf.z var0) {
      boolean var1 = mz.Y;
      if (var0 != null) {
         Minecraft var2 = Minecraft.getInstance();
         if (me.v()) {
            if (var0 == bf.z.Z) {
               long var3 = System.nanoTime();
               long var10000 = var3;
               if (!var1) {
                  if (var3 - I < 40000000L) {
                     return;
                  }

                  var10000 = var3;
               }

               I = var10000;
            }

            try {
               var2.getSoundManager().play(s(var0));
            } catch (RuntimeException var5) {
               if (!var1) {
                  if (a) {
                     return;
                  }

                  a = true;
               }

               gw.F("GUI", "GUI sample playback failed; controls remain available", var5);
            }
         }
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   public enum z {
      V("open-gui", 0.8F),
      R("close-gui", 0.8F),
      x("buttonclick", 0.8F),
      Z("slider", 0.8F),
      C("searchtyping", 0.7F),
      K("switchcategory", 0.8F),
      t("switch-left", 0.8F),
      H("switch-right", 0.8F),
      v("settings-open", 0.8F),
      O("settings-close", 0.8F);

      public final String Q;
      public final float l;
      private static  String[] a;
      private static  String[] b;

      z(String var3, float var4) {
         this.Q = var3;
         this.l = var4;
      }

      public Identifier f() {
         return Identifier.fromNamespaceAndPath("larp-client", "gui." + this.name().toLowerCase(Locale.ROOT));
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      

      private static String a(int var0, int var1) { return ""; }
   
      z() { this("", 0); }
}
}
