package com.larpclient.module;

import com.larpclient.gu;
import com.larpclient.gw;
import com.larpclient.ho;
import com.larpclient.mk;
import com.larpclient.loader.n2;
import java.util.Objects;
import java.util.function.Supplier;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.Entity;

public final class wg extends Module {
   private static final int w = 12;
   private static  boolean T;
   private static Supplier<n2> M;
   private static wg D;
   private final i g = this.addSetting(new i("Trigger", "Which clicks start a pulse", "Both", "Both", "Left", "Right", "On Hit"));
   private final z z = this.addSetting(new z("Size", "Final ring radius", 14.0, 6.0, 40.0, 1.0));
   private final z H = this.addSetting(new z("Duration", "Milliseconds until the ring fades out", 350.0, 120.0, 1000.0, 10.0));
   private final z l = this.addSetting(new z("Thickness", "Ring width in screen pixels", 2.0, 2.0, 8.0, 2.0));
   private final com.larpclient.module.q W = this.addSetting(new com.larpclient.module.q("Theme Color", "Follow the interface accent color", true));
   private final f R = this.addSetting(new f("Color", "Ring color and opacity", -1));
   private final n2 U;
   private static  String[] a;
   private static  String[] b;

   public wg() {
      net.minecraft.client.Minecraft var17 = null;
      super("Click Pulse", "Shows a ring coming out of your crosshair when you click", Category.RENDER, -1);
      this.U = T ? null : new com.larpclient.loader.features.qa.z();
      D = this;
      this.R.N(() -> {
         boolean var1 = wm.h;
         boolean var10000 = this.W.getValue();
         if (!var1) {
            var10000 = !var10000;
         }

         return var10000;
      });
      this.g.h(var1 -> {
         this.M$V();
         gw.C(b(2629, 29953), "Trigger selected: {}", var1);
      });
      HudElementRegistry.addLast(Identifier.fromNamespaceAndPath(b(2632, -32083), "clickpulse"), (var1, var2) -> {
         boolean var10000 = wm.h;
         n2 var4 = this.M();
         boolean var3 = var10000;
         n2 var15 = var4;
         if (!var3) {
            if (var4 == null) {
               return;
            }

            var15 = var4;
         }

         if (!var15.idle()) {
            Minecraft var5 = getMc();
            if (!var3) {
               var1 = gu.i(var1);
               if (var1 == null) {
                  var4.clear();
                  return;
               }

               ho.Z(var1);
               if (var3) {
                  return;
               }
            }

            label148:
            if (this.isOperational()) {
               label178: {
                  var10000 = this.isInGame();
                  if (!var3) {
                     if (!var10000) {
                        break label148;
                     }

                     var17 = var5;
                     if (var3) {
                        break label178;
                     }

                     var10000 = var5.gameRenderer.gameRenderState().guiRenderState.isHudHidden;
                  }

                  if (var10000) {
                     break label148;
                  }

                  var17 = var5;
               }

               if (!var3) {
                  if (!var17.options.getCameraType().isFirstPerson()) {
                     break label148;
                  }

                  var17 = var5;
               }

               label154:
               if (!var3) {
                  if (var17.gui.screen() != null) {
                     var17 = var5;
                     if (var3) {
                        break label154;
                     }

                     if (var5.gui.screen().getClass() != ChatScreen.class) {
                        break label148;
                     }
                  }

                  var17 = var5;
               }

               int var6 = var17.getWindow().getGuiScaledWidth();
               int var7 = var5.getWindow().getGuiScaledHeight();
               ho.g var8 = ho.g("crosshair");
               if (!var3) {
                  label129:
                  if (gu.l()) {
                     ho.g var18 = var8;
                     if (!var3) {
                        if (var8.A()) {
                           break label129;
                        }

                        var8.T(var6, var7);
                        var8.t(var1, var8.Q(var6), var8.s(var7));
                        boolean var11 = false /* VF: Semaphore variable */;

                        try {
                           var11 = true;
                           this.k(var4, var1, var8.Q(var6) + var8.W / 2, var8.s(var7) + var8.R / 2);
                           var11 = false;
                        } finally {
                           if (var11) {
                              var8.j(var1);
                           }
                        }

                        var18 = var8;
                     }

                     var18.j(var1);
                     return;
                  }

                  this.k(var4, var1, (var6 - 15) / 2 + 7.5, (var7 - 15) / 2 + 7.5);
               }

               return;
            }

            var4.clear();
         }
      });
   }

   public static wg v() {
      return D;
   }

   @Override
   public void onEnable() {
      this.M$V();
   }

   @Override
   public void onDisable() {
      this.M$V();
   }

   public static void n(int var0) {
      com.larpclient.module.i var3 = null;
      int var5 = 0;
      wg var2 = D;
      boolean var1 = wm.h;
      if (var2 != null) {
         wg var4;
         label60: {
            label61: {
               label62: {
                  label63: {
                     int var10000 = var0;
                     if (!var1) {
                        if (var0 > 1) {
                           return;
                        }

                        var3 = var2.g;
                        if (var1) {
                           break label63;
                        }

                        var10000 = (var2.g.b("On Hit") ? 1 : 0);
                     }

                     if (var10000 != 0) {
                        return;
                     }

                     var4 = var2;
                     if (var1) {
                        break label62;
                     }

                     var3 = var2.g;
                  }

                  if (var3.b("Left")) {
                     var5 = var0;
                     if (var1) {
                        break label61;
                     }

                     if (var0 != 0) {
                        return;
                     }
                  }

                  var4 = var2;
               }

               if (var1) {
                  break label60;
               }

               var5 = (var4.g.b("Right") ? 1 : 0);
            }

            if (var5 != 0 && var0 != 1) {
               return;
            }

            var4 = var2;
         }

         var4.h();
      }
   }

   public void i(Entity var1) {
      boolean var2 = wm.h;
      if (var1 != null) {
         wg var10000 = this;
         if (!var2) {
            if (!this.g.b("On Hit")) {
               return;
            }

            var10000 = this;
         }

         var10000.h();
      }
   }

   public static void K(Supplier<n2> var0) {
      if (!T) {
         throw new IllegalStateException("The streamed Click Pulse host requires its bootstrap marker");
      }

      M = Objects.requireNonNull(var0);
   }

   private n2 M() {
      boolean var1 = wm.h;
      n2 var2;
      if (T) {
         var2 = M;
         if (!var1) {
            if (M == null) {
               return null;
            }

            var2 = M.get();
         }

         var2 = var2;
      } else {
         var2 = this.U;
      }

      return var2;
   }

   private void M$V() {
      boolean var10000 = wm.h;
      n2 var2 = this.M();
      boolean var1 = var10000;
      n2 var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.clear();
   }

   private void h() {
      boolean var1 = wm.h;
      if (this.isOperational()) {
         Minecraft var10000 = getMc();
         if (!var1) {
            if (var10000.player == null) {
               return;
            }

            var10000 = getMc();
         }

         if (var10000.gui.screen() == null) {
            n2 var2 = this.M();
            n2 var3 = var2;
            if (!var1) {
               if (var2 == null) {
                  return;
               }

               var3 = var2;
            }

            var3.queue(System.nanoTime(), 12);
            return;
         }
      }
   }

   private int c() {
      boolean var1 = wm.h;
      Object var10000 = this;
      if (!var1) {
         if (this.W.getValue()) {
            return mk.W | 0xFF000000;
         }

         var10000 = this.R.getValue();
      }

      return (Integer)var10000;
   }

   private void k(n2 var1, GuiGraphicsExtractor var2, double var3, double var5) {
      var1.draw(
         var2,
         var3,
         var5,
         System.nanoTime(),
         this.H.getValue() * 1000000.0,
         this.c(),
         this.z.getValue(),
         this.l.getValue().intValue(),
         getMc().getWindow().getGuiScale()
      );
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }
}
