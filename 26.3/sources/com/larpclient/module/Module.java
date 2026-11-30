package com.larpclient.module;

import com.larpclient.gw;
import com.larpclient.q_;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;

public abstract class Module {
   private final String name;
   private final String description;
   private final Category category;
   private int keyBind;
   private boolean enabled;
   private boolean pendingEnable;
   private boolean heldByBind;
   private i keybindMode;
   private final List<p<?>> settings;
   protected static Minecraft mc;
   public static boolean Z;
   private static  String[] ab;
   private static  String[] bb;

   protected static Minecraft getMc() {
      int var0 = Category.o;
      Minecraft var10000 = mc;
      if (var0 == 0) {
         if (mc == null) {
            mc = Minecraft.getInstance();
         }

         var10000 = mc;
      }

      return var10000;
   }

   public Module(String var1, String var2, Category var3, int var4) {
      int var10000 = Category.o;
      this.settings = new ArrayList<>();
      this.name = var1;
      int var5 = var10000;
      this.description = var2;
      this.category = var3;
      this.keyBind = var4;
      this.enabled = false;
      if (Z) {
         Category.o = ++var5;
      }
   }

   public void toggle() {
      int var1 = Category.o;
      Module var10000 = this;
      if (var1 == 0) {
         if (this.enabled) {
            this.disable();
            if (var1 == 0) {
               return;
            }
         }

         var10000 = this;
      }

      var10000.enable();
   }

   public void enable() {
      int var1 = Category.o;
      Module var10000 = this;
      if (var1 == 0) {
         if (this.enabled) {
            return;
         }

         this.enabled = true;
         this.pendingEnable = true;
         this.activatePending();
         var10000 = this;
      }

      if (var10000.enabled) {
         gw.C("Module", "Enabled {}", this.name);
      }
   }

   public void activatePending() {
      byte var6 = 0;
      byte var7 = 0;
      int var1 = Category.o;
      Module var10000 = this;
      if (var1 == 0) {
         if (!this.enabled) {
            return;
         }

         var10000 = this;
      }

      if (var1 == 0) {
         if (!var10000.pendingEnable) {
            return;
         }

         var10000 = this;
      }

      byte var2;
      label104: {
         label117: {
            var2 = (byte)(com.larpclient.DecompiledValues.byteValue(var10000.isOperational()));
            var6 = var2;
            if (var1 == 0) {
               if (var2 == 0) {
                  break label117;
               }

               var6 = (byte)(this.isInGame() ? 1 : 0);
            }

            if (var1 != 0) {
               break label104;
            }

            if (var6 != 0) {
               var6 = 1;
               break label104;
            }
         }

         var6 = 0;
      }

      byte var3;
      label93: {
         label92: {
            label118: {
               var3 = var6;
               var7 = var3;
               if (var1 == 0) {
                  if (var3 == 0) {
                     break label118;
                  }

                  var7 = (byte)(getMc().player.isAlive() ? 1 : 0);
               }

               if (var1 != 0) {
                  break label93;
               }

               if (var7 != 0) {
                  break label92;
               }

               var7 = (byte)(this.canActivateWhileDead() ? 1 : 0);
               if (var1 != 0) {
                  break label93;
               }

               if (var7 != 0) {
                  break label92;
               }
            }

            var7 = 0;
            break label93;
         }

         var7 = 1;
      }

      byte var4 = var7;
      int var8 = (com.larpclient.DecompiledValues.integer(this.enabled));
      if (var1 == 0) {
         var8 = this.enabled ? 1 : 0;
      }

      int var10001 = (com.larpclient.DecompiledValues.integer(this.pendingEnable));
      if (var1 == 0) {
         var10001 = this.pendingEnable ? 2 : 0;
      }

      int var9 = var8 | var10001;
      byte var12 = var2;
      if (var1 == 0) {
         var12 = (byte)(var2 != 0 ? 4 : 0);
      }

      int var10 = var9 | var12;
      var12 = var3;
      if (var1 == 0) {
         var12 = (byte)(var3 != 0 ? 8 : 0);
      }

      int var11 = var10 | var12;
      var12 = var4;
      if (var1 == 0) {
         var12 = (byte)(var4 != 0 ? 16 : 0);
      }

      int var5 = var11 | var12;
      if (var1 == 0) {
         if (!com.larp.z.y(var5)) {
            return;
         }

         this.invokeActivation();
      }
   }

   private void invokeActivation() {
      this.pendingEnable = false;

      try {
         this.onEnable();
      } catch (com.larp.z.m var4) {
         this.pendingEnable = true;
         gw.a(a(11234, 2328), "Deferred {} activation until authorization renews", this.name);
      } catch (RuntimeException var5) {
         this.enabled = false;

         try {
            this.onDisable();
         } catch (RuntimeException var3) {
            var5.addSuppressed(var3);
         }

         gw.F("Module", "Enable failed: " + this.name, var5);
      }
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public void disable() {
      label32: {
         Module var10000;
         label34: {
            int var1 = Category.o;
            var10000 = this;
            boolean var10001 = false;
            if (var1 == 0) {
               this.heldByBind = false;
               if (!this.enabled) {
                  return;
               }

               var10000 = this;
               if (var1 != 0) {
                  break label34;
               }

               var10001 = false;
            }

            var10000.enabled = var10001;

            try {
               if (this.pendingEnable) {
                  break label32;
               }

               var10000 = this;
            } catch (RuntimeException var4) {
               gw.F("Module", "Disable failed: " + this.name, var4);
               break label32;
            }
         }

         try {
            var10000.onDisable();
         } catch (RuntimeException var3) {
            gw.F("Module", "Disable failed: " + this.name, var3);
         }
      }

      this.pendingEnable = false;
      gw.C("Module", "Disabled {}", this.name);
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public void suspendForDisconnect() {
      int var1 = Category.o;
      Module var10000 = this;
      if (var1 == 0) {
         if (this.heldByBind) {
            this.disable();
            return;
         }

         var10000 = this;
      }

      if (var1 == 0) {
         if (!var10000.enabled) {
            return;
         }

         var10000 = this;
      }

      label36: {
         if (var1 == 0) {
            if (var10000.pendingEnable) {
               return;
            }

            try {
               var10000 = this;
            } catch (RuntimeException var4) {
               gw.F("Module", "Disconnect cleanup failed: " + this.name, var4);
               break label36;
            }
         }

         try {
            var10000.onDisable();
         } catch (RuntimeException var3) {
            gw.F("Module", "Disconnect cleanup failed: " + this.name, var3);
         }
      }

      this.pendingEnable = true;
   }

   protected boolean canActivateWhileDead() {
      return false;
   }

   public void onEnable() {
   }

   public void onDisable() {
   }

   public void onTick() {
   }

   public boolean allowsScreenInteractions() {
      return false;
   }

   public boolean allowsDetachedCamera() {
      return false;
   }

   public Module.q getTickPhase() {
      return Module.q.C;
   }

   protected <T extends p<?>> T addSetting(T var1) {
      this.settings.add(var1);
      return (T)var1;
   }

   public List<p<?>> getSettings() {
      return this.settings;
   }

   public boolean hasSettings() {
      int var1 = Category.o;
      boolean var10000 = this.settings.isEmpty();
      if (var1 == 0) {
         var10000 = !var10000;
      }

      return var10000;
   }

   protected LocalPlayer getPlayer() {
      int var10000 = Category.o;
      Minecraft var2 = getMc();
      int var1 = var10000;
      Minecraft var3 = var2;
      if (var1 == 0) {
         if (var2 == null) {
            return null;
         }

         var3 = var2;
      }

      return var3.player;
   }

   protected boolean isInGame() {
      int var10000 = Category.o;
      Minecraft var2 = getMc();
      int var1 = var10000;
      Minecraft var3 = var2;
      if (var1 == 0) {
         if (var2 == null) {
            return false;
         }

         var3 = var2;
      }

      if (var1 == 0) {
         if (var3.player == null) {
            return false;
         }

         var3 = var2;
      }

      return var3.level != null;
   }

   public String getName() {
      return this.name;
   }

   public String getDisplayName() {
      return this.name;
   }

   public List<String> getSearchAliases() {
      return List.of();
   }

   public String getDescription() {
      return this.description;
   }

   public Category getCategory() {
      return this.category;
   }

   public int getKeyBind() {
      return this.keyBind;
   }

   public void setKeyBind(int var1) {
      if (var1 != this.keyBind) {
         this.endHeldBind("Keybind changed");
      }

      this.keyBind = var1;
   }

   public final void offerHoldKeybind() {
      int var1 = Category.o;
      Module var10000 = this;
      if (var1 == 0) {
         if (this.keybindMode() != null) {
            return;
         }

         this.keybindMode = this.addSetting(new i("Keybind Mode", "Toggle switches the module with each press; Hold keeps it on only while the key is held", "Toggle", "Toggle", "Hold"));
         var10000 = this;
      }

      var10000.keybindMode.h(var1x -> this.endHeldBind("Keybind Mode changed"));
   }

   public i keybindMode() {
      return this.keybindMode;
   }

   public boolean holdsKeybind() {
      int var1 = Category.o;
      Module var10000 = this;
      if (var1 == 0) {
         if (this.keybindMode == null) {
            return false;
         }

         var10000 = this;
      }

      boolean var2 = var10000.keybindMode.b("Hold");
      return var1 != 0 ? var2 : var2;
   }

   public boolean activateHeldBind() {
      int var10000 = Category.o;
      Minecraft var2 = getMc();
      int var1 = var10000;
      boolean var4 = this.holdsKeybind();
      if (var1 == 0) {
         label50:
         if (var4) {
            Minecraft var5 = var2;
            if (var1 == 0) {
               if (var2 == null) {
                  break label50;
               }

               var5 = var2;
            }

            if (var1 == 0) {
               if (var5.getWindow() == null) {
                  break label50;
               }

               var5 = var2;
            }

            var4 = q_.i(var5.getWindow().handle(), this.keyBind);
            if (var1 == 0) {
               if (!var4) {
                  break label50;
               }

               var4 = this.enabled;
            }

            boolean var3 = var4;
            if (var1 == 0) {
               this.heldByBind = true;
               if (var3) {
                  gw.a("Input", "{} shortcut now holds the enabled module", this.name);
                  return false;
               }

               this.enable();
            }

            Module var7 = this;
            if (var1 == 0) {
               if (!this.enabled) {
                  this.heldByBind = false;
               }

               var7 = this;
            }

            return var7.enabled;
         }

         var4 = false;
      }

      return var4;
   }

   public void validateHeldBind() {
      int var1 = Category.o;
      Module var10000 = this;
      if (var1 == 0) {
         if (!this.heldByBind) {
            return;
         }

         var10000 = this;
      }

      if (var1 == 0) {
         if (var10000.enabled) {
            Minecraft var2 = getMc();
            String var3 = null;
            if (!this.holdsKeybind()) {
               var3 = "Keybind Mode changed";
            } else {
               label85: {
                  label95: {
                     Minecraft var4 = var2;
                     if (var1 == 0) {
                        if (var2.player == null) {
                           break label95;
                        }

                        var4 = var2;
                     }

                     if (var1 == 0) {
                        if (var4.level == null) {
                           break label95;
                        }

                        var4 = var2;
                     }

                     if (var1 == 0) {
                        if (!var4.player.isAlive()) {
                           break label95;
                        }

                        var4 = var2;
                     }

                     label96: {
                        if (var1 == 0) {
                           if (var4.gui.screen() != null) {
                              break label96;
                           }

                           var4 = var2;
                        }

                        if (var1 == 0) {
                           if (var4.gui.overlay() != null) {
                              break label96;
                           }

                           var4 = var2;
                        }

                        boolean var5 = var4.isWindowActive();
                        if (var1 == 0) {
                           if (!var5) {
                              var3 = "window lost focus";
                              break label85;
                           }

                           var5 = com.larpclient.auth.v.I();
                        }

                        if (var1 == 0) {
                           if (!var5) {
                              var3 = "authorization unavailable";
                              break label85;
                           }

                           var5 = q_.i(var2.getWindow().handle(), this.keyBind);
                        }

                        if (!var5) {
                           var3 = "key released";
                        }
                        break label85;
                     }

                     var3 = "screen opened";
                     break label85;
                  }

                  var3 = "no live player";
               }
            }

            if (var3 != null) {
               this.endHeldBind(var3);
            }

            return;
         }

         var10000 = this;
      }

      var10000.heldByBind = false;
   }

   private void endHeldBind(String var1) {
      int var2 = Category.o;
      Module var10000 = this;
      if (var2 == 0) {
         if (!this.heldByBind) {
            return;
         }

         gw.a("Input", "{} hold ended: {}", this.name, var1);
         var10000 = this;
      }

      var10000.disable();
   }

   public boolean isEnabledPreference() {
      int var1 = Category.o;
      Module var10000 = this;
      if (var1 == 0) {
         if (!this.enabled) {
            return false;
         }

         var10000 = this;
      }

      return var1 != 0 ? var10000.heldByBind : !var10000.heldByBind;
   }

   public boolean isRuntimeActive() {
      int var1 = Category.o;
      Module var10000 = this;
      if (var1 == 0) {
         if (!this.isOperational()) {
            return false;
         }

         var10000 = this;
      }

      return var1 != 0 ? var10000.pendingEnable : !var10000.pendingEnable;
   }

   public boolean isOperational() {
      int var1 = Category.o;
      Module var10000 = this;
      if (var1 == 0) {
         if (!this.enabled) {
            return false;
         }

         var10000 = this;
      }

      boolean var2 = n.Q(var10000);
      return var1 != 0 ? var2 : var2;
   }

   public String getStatus() {
      return "";
   }

   public Set<y> getCurrentNetworkImpacts() {
      return this.getNetworkImpacts();
   }

   public Set<y> getNetworkImpacts() {
      return Set.of();
   }

   public boolean isEnabled() {
      return this.enabled;
   }

   public void setEnabled(boolean var1) {
      int var2 = Category.o;
      if (var1) {
         this.enable();
         if (var2 == 0) {
            return;
         }
      }

      this.disable();
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   public enum q {
      Q(),
      w(),
      C(),
      N();

      // $VF: Irreducible bytecode was duplicated to produce valid code
      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      
   }
}
