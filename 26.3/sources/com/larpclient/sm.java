package com.larpclient;

import java.util.Arrays;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.input.CharacterEvent;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonInfo;

public final class sm {
   private static sm.k[] g = new sm.k[0];

   private sm() {
   }

   public static void Z(sm.k var0) {
      sm.k[] var2 = g;
      int var3 = var2.length;
      boolean var1 = mz.Y;
      int var4 = 0;

      sm.k[] var10000;
      while (true) {
         if (var4 < var3) {
            var10000 = var2;
            if (var1) {
               break;
            }

            sm.k var5 = var2[var4];
            if (!var1) {
               if (var5 == var0) {
                  return;
               }

               var4++;
            }

            if (!var1) {
               continue;
            }
         }

         var2 = Arrays.copyOf(g, g.length + 1);
         var2[g.length] = var0;
         var10000 = var2;
         break;
      }

      g = var10000;
   }

   public static boolean x() {
      sm.k[] var1 = g;
      int var2 = var1.length;
      boolean var0 = mz.Y;
      int var3 = 0;

      boolean var10000;
      while (true) {
         if (var3 < var2) {
            sm.k var4 = var1[var3];
            if (!var0) {
               var10000 = var4.typing();
               if (var0) {
                  break;
               }

               if (var10000) {
                  return true;
               }

               var3++;
            }

            if (!var0) {
               continue;
            }
         }

         var10000 = false;
         break;
      }

      return var10000;
   }

   public static String P() {
      sm.k[] var1 = g;
      int var2 = var1.length;
      int var3 = 0;
      boolean var0 = mz.Y;

      while (var3 < var2) {
         sm.k var4 = var1[var3];
         if (!var0) {
            if (var4.typing()) {
               return var4.inputName();
            }

            var3++;
         }

         if (var0) {
            break;
         }
      }

      return null;
   }

   public static boolean w(int var0, KeyEvent var1) {
      sm.k[] var3 = g;
      int var4 = var3.length;
      boolean var2 = mz.Y;
      int var5 = 0;

      boolean var10000;
      while (true) {
         if (var5 < var4) {
            sm.k var6 = var3[var5];
            if (!var2) {
               var10000 = var6.key(var0, var1);
               if (var2) {
                  break;
               }

               if (var10000) {
                  return true;
               }

               var5++;
            }

            if (!var2) {
               continue;
            }
         }

         var10000 = false;
         break;
      }

      return var10000;
   }

   public static boolean z(CharacterEvent var0) {
      sm.k[] var2 = g;
      int var3 = var2.length;
      int var4 = 0;
      boolean var1 = mz.Y;

      boolean var10000;
      while (true) {
         if (var4 < var3) {
            sm.k var5 = var2[var4];
            if (!var1) {
               var10000 = var5.character(var0);
               if (var1) {
                  break;
               }

               if (var10000) {
                  return true;
               }

               var4++;
            }

            if (!var1) {
               continue;
            }
         }

         var10000 = false;
         break;
      }

      return var10000;
   }

   public static boolean F(MouseButtonInfo var0, int var1) {
      boolean var3 = false;
      sm.k[] var4 = g;
      int var5 = var4.length;
      int var6 = 0;
      boolean var2 = mz.Y;

      boolean var10000;
      while (true) {
         if (var6 < var5) {
            sm.k var7 = var4[var6];
            var10000 = var3;
            if (var2) {
               break;
            }

            var3 |= var7.button(var0, var1);
            var6++;
            if (!var2) {
               continue;
            }
         }

         var10000 = var3;
         break;
      }

      return var10000;
   }

   public static boolean f() {
      sm.k[] var1 = g;
      boolean var0 = mz.Y;
      int var2 = var1.length;
      int var3 = 0;

      boolean var10000;
      while (true) {
         if (var3 < var2) {
            sm.k var4 = var1[var3];
            if (!var0) {
               var10000 = var4.pointed();
               if (var0) {
                  break;
               }

               if (var10000) {
                  return true;
               }

               var3++;
            }

            if (!var0) {
               continue;
            }
         }

         var10000 = false;
         break;
      }

      return var10000;
   }

   public static void o(GuiGraphicsExtractor var0, float var1) {
      sm.k[] var3 = g;
      int var4 = var3.length;
      boolean var2 = mz.Y;
      int var5 = 0;

      while (var5 < var4) {
         sm.k var6 = var3[var5];
         var6.extract(var0, var1);
         var5++;
         if (var2) {
            break;
         }
      }
   }

   public interface k {
      String inputName();

      boolean typing();

      boolean key(int var1, KeyEvent var2);

      boolean character(CharacterEvent var1);

      boolean button(MouseButtonInfo var1, int var2);

      boolean pointed();

      void extract(GuiGraphicsExtractor var1, float var2);
   }
}
