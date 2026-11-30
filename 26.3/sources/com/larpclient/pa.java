package com.larpclient;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.CharacterEvent;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;

public abstract class pa extends Screen implements ed {
   protected final List<ab> s = new ArrayList<>();
   protected ab k;
   protected ab G;

   protected pa(String var1) {
      super(Component.literal(var1));
   }

   protected void i() {
      boolean var10000 = ab.j;
      Iterator var2 = this.s.iterator();
      boolean var1 = var10000;

      while (true) {
         if (var2.hasNext()) {
            ab var3 = (ab)var2.next();
            if (var1) {
               break;
            }

            var3.blur();
            if (!var1) {
               continue;
            }
         }

         this.s.clear();
         this.k = this.G = null;
         break;
      }
   }

   protected boolean accepts(ab var1, double var2, double var4) {
      return var1.contains(var2, var4);
   }

   public boolean mouseClicked(MouseButtonEvent var1, boolean var2) {
      ab var6 = null;
      boolean var3;
      pa var10000;
      var3 = ab.j;
      var10000 = this;
      label74:
      if (!var3) {
         if (this.k != null) {
            var10000 = this;
            if (var3) {
               break label74;
            }

            if (this.k.captureMouse(gk.z(var1))) {
               return true;
            }
         }

         var10000 = this;
      }

      Iterator var4 = var10000.s.iterator();

      label77: {
         while (true) {
            if (var4.hasNext()) {
               var6 = (ab)var4.next();
               if (var3) {
                  break;
               }

               label80: {
                  ab var5 = var6;
                  var10000 = this;
                  if (!var3) {
                     if (!this.accepts(var5, var1.x(), var1.y())) {
                        break label80;
                     }

                     var10000 = this;
                  }

                  label57:
                  if (!var3) {
                     if (var10000.k != null) {
                        var10000 = this;
                        if (var3) {
                           break label57;
                        }

                        if (this.k != var5) {
                           this.k.blur();
                        }
                     }

                     var10000 = this;
                  }

                  var10000.k = var5;
                  if (var3) {
                     return true;
                  }

                  var5.G = true;
                  var5.S = false;
                  if (var5.click(var1.x(), var1.y(), gk.z(var1))) {
                     this.G = var5;
                     return true;
                  }
               }

               if (!var3) {
                  continue;
               }
            }

            var10000 = this;
            if (var3) {
               break label77;
            }

            var6 = this.k;
            break;
         }

         if (var6 != null) {
            this.k.blur();
         }

         var10000 = this;
      }

      var10000.k = null;
      return false;
   }

   public boolean mouseDragged(MouseButtonEvent var1, double var2, double var4) {
      boolean var6 = ab.j;
      pa var10000 = this;
      if (!var6) {
         if (this.G == null) {
            return false;
         }

         var10000 = this;
      }

      var10000.G.drag(var1.x(), var1.y());
      return true;
   }

   public boolean mouseReleased(MouseButtonEvent var1) {
      boolean var2 = ab.j;
      pa var10000 = this;
      if (!var2) {
         if (this.G != null) {
            this.G.release();
         }

         var10000 = this;
      }

      var10000.G = null;
      return true;
   }

   public boolean keyPressed(KeyEvent var1) {
      boolean var2;
      int var7;
      label95: {
         var2 = ab.j;
         var7 = gk.t(var1);
         if (!var2) {
            if (var7 != 258) {
               pa var13 = this;
               if (!var2) {
                  if (this.k != null) {
                     if (var2) {
                        return super.keyPressed(var1);
                     }

                     if (this.k.key(gk.t(var1))) {
                        return true;
                     }
                  }

                  var13 = this;
               }

               return var13.keyPressed(var1);
            }

            var7 = var1.modifiers();
            if (var2) {
               break label95;
            }

            var7 &= 1;
         }

         var7 = var7 != 0 ? -1 : 1;
      }

      int var3;
      label88: {
         var3 = var7;
         pa var8 = this;
         if (!var2) {
            if (this.k == null) {
               var7 = var3;
               if (!var2) {
                  var7 = var3 > 0 ? -1 : 0;
               }
               break label88;
            }

            var8 = this;
         }

         var7 = var8.s.indexOf(this.k);
      }

      int var4;
      label82: {
         var4 = var7;
         pa var10 = this;
         if (!var2) {
            if (this.k == null) {
               break label82;
            }

            var10 = this;
         }

         var10.k.blur();
      }

      int var5 = 0;

      while (true) {
         label73:
         if (var5 < this.s.size()) {
            var7 = var4 + var3;
            if (var2) {
               break;
            }

            var4 = Math.floorMod(var7, this.s.size());
            ab var6 = this.s.get(var4);
            if (!var2) {
               label67:
               if (var6.J) {
                  ab var12 = var6;
                  if (!var2) {
                     if (!var6.C) {
                        break label67;
                     }

                     this.k = var6;
                     var6.G = true;
                     var12 = var6;
                  }

                  var12.S = true;
                  this.focusChanged(var6);
                  if (!var2) {
                     break label73;
                  }
               }

               var5++;
            }

            if (!var2) {
               continue;
            }
         }

         var7 = 1;
         break;
      }

      return com.larpclient.DecompiledValues.bool(var7);
   }

   protected void focusChanged(ab var1) {
   }

   public boolean charTyped(CharacterEvent var1) {
      boolean var2 = ab.j;
      pa var10000 = this;
      if (!var2) {
         if (this.k == null) {
            return false;
         }

         var10000 = this;
      }

      boolean var3 = var10000.k.character(var1.codepoint());
      return var2 ? var3 : var3;
   }

   public boolean isPauseScreen() {
      return false;
   }
}
