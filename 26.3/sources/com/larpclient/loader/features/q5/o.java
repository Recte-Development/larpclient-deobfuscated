package com.larpclient.loader.features.q5;

import com.larpclient.pk;
import com.larpclient.loader.fp;
import com.larpclient.mixin.CreativeSearchAccessor;
import com.larpclient.mixin.RecipeBookScreenAccessor;
import com.larpclient.mixin.RecipeBookSearchAccessor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.Options;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.components.events.ContainerEventHandler;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screens.inventory.AbstractRecipeBookScreen;
import net.minecraft.client.gui.screens.inventory.CreativeModeInventoryScreen;
import net.minecraft.client.gui.screens.recipebook.RecipeBookComponent;

public final class o implements fp {
   private static final int a = 16;
   private final Set<KeyMapping> V = new LinkedHashSet<>();
   private static  String[] b;
   private static  String[] c;

   public void tick(com.larpclient.loader.fp.x var1, Screen var2) {
      boolean var3 = e.d;
      String var4 = o(var1, var2);
      if (!var3) {
         if (var4 == null) {
            List var5 = l(var1);
            Iterator var6 = List.copyOf(this.V).iterator();

            List var10000;
            while (true) {
               if (var6.hasNext()) {
                  label40: {
                     KeyMapping var7 = (KeyMapping)var6.next();
                     if (!var3) {
                        var10000 = var5;
                        if (var3) {
                           break;
                        }

                        if (var5.contains(var7)) {
                           break label40;
                        }

                        var7.setDown(false);
                     }

                     this.V.remove(var7);
                  }

                  if (!var3) {
                     continue;
                  }
               }

               var10000 = var5;
               break;
            }

            var6 = var10000.iterator();

            while (true) {
               if (var6.hasNext()) {
                  KeyMapping var9 = (KeyMapping)var6.next();
                  if (var3) {
                     break;
                  }

                  var9.setDown(pk.M(var9));
                  this.V.add(var9);
                  if (!var3) {
                     continue;
                  }
               }

               var1.report("Moving in inventory");
               break;
            }

            return;
         }

         this.release(var2);
         var1.report(var4);
      }
   }

   private static List<KeyMapping> l(com.larpclient.loader.fp.x var0) {
      Options var2 = Minecraft.getInstance().options;
      boolean var10000 = e.d;
      ArrayList var3 = new ArrayList<>(List.of(var2.keyUp, var2.keyDown, var2.keyLeft, var2.keyRight, var2.keyJump));
      boolean var1 = var10000;
      com.larpclient.loader.fp.x var4 = var0;
      if (!var1) {
         if (var0.sneak()) {
            var3.add(var2.keyShift);
         }

         var4 = var0;
      }

      if (!var1 && var4.sprint()) {
         var3.add(var2.keySprint);
      }

      return var3;
   }

   private static String o(com.larpclient.loader.fp.x var0, Screen var1) {
      boolean var10000 = e.d;
      String var3 = var0.blocked();
      boolean var2 = var10000;
      String var4 = var3;
      if (!var2) {
         if (var3 == null) {
            Screen var5 = var1;
            if (!var2) {
               if (!(var1 instanceof AbstractContainerScreen)) {
                  return "Waiting for an inventory";
               }

               var5 = var1;
            }

            if (c(var5)) {
               return "Paused while typing";
            }

            return null;
         }

         var4 = var3;
      }

      return var4;
   }

   public static boolean c(Screen var0) {
      RecipeBookComponent var18 = null;
      boolean var10000 = e.d;
      GuiEventListener var2 = var0.getFocused();
      boolean var1 = var10000;
      int var3 = 0;

      label109: {
         label113: {
            while (true) {
               label105:
               if (var3 < 16) {
                  GuiEventListener var14 = var2;
                  if (!var1) {
                     if (var2 == null) {
                        break label105;
                     }

                     var14 = var2;
                  }

                  if (!var1) {
                     if (var14 instanceof EditBox) {
                        EditBox var9 = (EditBox)var2;
                        return var9.canConsumeInput();
                     }

                     var14 = var2;
                  }

                  var10000 = var14 instanceof ContainerEventHandler;
                  if (var1) {
                     break;
                  }

                  label98:
                  if (var10000) {
                     ContainerEventHandler var4 = (ContainerEventHandler)var2;
                     GuiEventListener var5 = var4.getFocused();
                     if (!var1) {
                        if (var5 == var2) {
                           break label98;
                        }

                        var2 = var5;
                        var3++;
                     }

                     if (!var1) {
                        continue;
                     }
                  }
               }

               var10000 = (boolean)var0;
               if (var1) {
                  break label113;
               }

               var10000 = var0 instanceof CreativeModeInventoryScreen;
               break;
            }

            if (var10000) {
               var10000 = (boolean)((CreativeModeInventoryScreen)var0);
               if (var1) {
                  break label113;
               }

               Object var7 = var10000;
               if (((CreativeSearchAccessor)var7).larpSearchBox() instanceof EditBox var10) {
                  var10000 = var10.canConsumeInput();
                  if (var1) {
                     break label109;
                  }

                  if (var10000) {
                     return true;
                  }
               }
            }

            var10000 = (boolean)var0;
         }

         var10000 = var10000 instanceof AbstractRecipeBookScreen;
      }

      if (!var1) {
         if (var10000) {
            label117: {
               AbstractRecipeBookScreen var8 = (AbstractRecipeBookScreen)var0;
               RecipeBookComponent var11 = ((RecipeBookScreenAccessor)var8).larpRecipeBook();
               var18 = var11;
               if (!var1) {
                  if (var11 == null) {
                     return false;
                  }

                  var18 = var11;
                  if (var1) {
                     break label117;
                  }
               }

               if (!var18.isVisible()) {
                  return false;
               }

               var18 = var11;
            }

            EditBox var6 = ((RecipeBookSearchAccessor)var18).larpSearchBox();
            EditBox var19 = var6;
            if (!var1) {
               if (!(var6 instanceof EditBox)) {
                  return false;
               }

               var19 = var6;
            }

            EditBox var13 = var19;
            var10000 = var13.canConsumeInput();
            if (var1) {
               return var10000;
            }

            if (var10000) {
               return true;
            }

            return false;
         }

         var10000 = false;
      }

      return var10000;
   }

   public void release(Screen var1) {
      boolean var2 = e.d;
      o var10000 = this;
      if (!var2) {
         if (this.V.isEmpty()) {
            return;
         }

         var10000 = this;
      }

      Iterator var3 = var10000.V.iterator();

      while (true) {
         if (var3.hasNext()) {
            KeyMapping var4 = (KeyMapping)var3.next();
            if (var2) {
               break;
            }

            boolean var10001;
            label32: {
               if (var1 == null) {
                  var10001 = pk.M(var4);
                  if (var2) {
                     break label32;
                  }

                  if (var10001) {
                     var10001 = true;
                     break label32;
                  }
               }

               var10001 = false;
            }

            var4.setDown(var10001);
            if (!var2) {
               continue;
            }
         }

         this.V.clear();
         break;
      }
   }

   public void close() {
      if (!this.V.isEmpty()) {
         Minecraft var1 = Minecraft.getInstance();
         this.release(var1.gui.screen());
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
