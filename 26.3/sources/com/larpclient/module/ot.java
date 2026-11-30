package com.larpclient.module;

import com.larpclient.p1;
import com.larpclient.s0;
import com.larpclient.s_;
import com.larpclient.sc;
import com.larpclient.sn;
import com.larpclient.so;
import com.larpclient.sr;
import com.larpclient.sx;
import java.util.Set;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.client.gui.screens.PauseScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screens.inventory.CreativeModeInventoryScreen;

public final class ot {
   public static final int q = 47;
   private static Set<Class<? extends Module>> C;
   private static volatile boolean f;
   private static  String a;

   private ot() {
   }

   public static boolean g() {
      return f;
   }

   public static void y(boolean var0) {
      f = var0;
   }

   public static boolean a(Module var0) {
      return C.contains(var0.getClass());
   }

   public static boolean K(Module var0) {
      int var1 = Category.o;
      boolean var10000 = f;
      if (var1 == 0) {
         if (!f) {
            return false;
         }

         var10000 = a(var0);
      }

      return var1 != 0 ? var10000 : !var10000;
   }

   public static boolean r(Screen var0) {
      int var1 = Category.o;
      Screen var10000 = var0;
      if (var1 == 0) {
         if (var0 == null) {
            return true;
         }

         var10000 = var0;
      }

      if (var1 == 0) {
         if (var10000 instanceof ChatScreen) {
            GuiEventListener var3 = var0.getFocused();
            GuiEventListener var8 = var3;
            if (var1 == 0) {
               if (!(var3 instanceof EditBox)) {
                  return false;
               }

               var8 = var3;
            }

            EditBox var4 = (EditBox)var8;
            boolean var9 = var4.getValue().matches(a);
            if (var1 != 0) {
               return var9;
            }

            if (var9) {
               return true;
            }

            return false;
         }

         var10000 = var0;
      }

      if (var1 == 0) {
         if (var10000 instanceof p1) {
            p1 var2 = (p1)var0;
            boolean var7 = var2.G();
            if (var1 == 0) {
               var7 = !var7;
            }

            return var7;
         }

         var10000 = var0;
      }

      boolean var5 = var10000 instanceof PauseScreen;
      if (var1 == 0) {
         if (!var5) {
            var10000 = var0;
            if (var1 == 0) {
               if (!(var0 instanceof AbstractContainerScreen)) {
                  return false;
               }

               var10000 = var0;
            }

            boolean var10 = var10000 instanceof CreativeModeInventoryScreen;
            if (var1 != 0) {
               return var10;
            }

            if (var10) {
               return false;
            }
         }

         var5 = true;
      }

      return var5;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   public static final class n {
      public static final long H = 400L;
      private int P;
      private long y;

      public boolean A(int var1, int var2, long var3) {
         int var5 = Category.o;
         int var10000 = var1;
         if (var5 == 0) {
            if (var1 == var2) {
               int var10001;
               label41: {
                  label62: {
                     var10001 = this.P;
                     if (var5 == 0) {
                        if (this.P <= 0) {
                           break label62;
                        }

                        long var6;
                        var10001 = (var6 = var3 - this.y - 400L) == 0L ? 0 : (var6 < 0L ? -1 : 1);
                     }

                     if (var5 != 0) {
                        break label41;
                     }

                     if (var10001 <= 0) {
                        var10001 = this.P + 1;
                        break label41;
                     }
                  }

                  var10001 = 1;
               }

               this.P = var10001;
               this.y = var3;
               if (var5 == 0) {
                  if (this.P < 3) {
                     return false;
                  }

                  this.P = 0;
               }

               return true;
            }

            var10000 = var1;
         }

         label63: {
            if (var5 == 0) {
               if (var10000 < 340) {
                  break label63;
               }

               var10000 = var1;
            }

            if (var5 != 0) {
               return (boolean)(var10000 != 0);
            }

            if (var10000 <= 347) {
               return false;
            }
         }

         this.P = 0;
         return false;
      }

      public void u() {
         this.P = 0;
      }
   }
}
