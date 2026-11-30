package com.larpclient.loader;

import com.larpclient.gw;
import com.mojang.blaze3d.platform.NativeImage;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import java.io.IOException;
import java.util.Arrays;
import java.util.Objects;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.fabricmc.fabric.api.client.command.v2.ClientCommands;
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents.ClientStopping;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.VanillaHudElements;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;

public final class PrismPilot implements ClientModInitializer {
   private static PrismPilot.i U;
   private static  String P;
   private static  Identifier c;
   private static  Identifier O;
   private fw<PrismPilot.c> x;
   private ScheduledThreadPoolExecutor y;
   private ClientLevel J;
   private boolean X;
   private static  String[] a;
   private static  String[] b;

   public static void b(PrismPilot.i var0) {
      U = Objects.requireNonNull(var0);
   }

   public void onInitializeClient() {
      if (com.larpclient.auth.a.N()) {
         ClientCommandRegistrationCallback.EVENT
            .register(
               (ClientCommandRegistrationCallback)(var1, var2) -> var1.register(
                  (LiteralArgumentBuilder)ClientCommands.literal("larpprism").executes(var1x -> {
                     int var2x;
                     label42: {
                        var2x = fw.x;
                        PrismPilot.i var10000 = U;
                        if (var2x == 0) {
                           if (U == null) {
                              boolean var10001 = this.X;
                              if (var2x == 0) {
                                 var10001 = !this.X;
                              }

                              this.X = var10001;
                              if (var2x == 0) {
                                 break label42;
                              }
                           }

                           var10000 = U;
                        }

                        var10000.toggle();
                     }

                     Object var3;
                     var3 = this;
                     label34:
                     if (var2x == 0) {
                        if (!this.t()) {
                           var3 = this;
                           if (var2x != 0) {
                              break label34;
                           }

                           if (this.x != null) {
                              this.x.p(false);
                           }
                        }

                        var3 = var1x.getSource();
                     }

                     ((FabricClientCommandSource)var3).sendFeedback(Component.literal(this.t() ? "Prism enabled. LarpClient downloads the feature when your Larp account is active." : "Prism disabled."));
                     return 1;
                  })
               )
            );
         ClientTickEvents.END_CLIENT_TICK.register(this::O);
         ClientLifecycleEvents.CLIENT_STOPPING.register((ClientStopping)var1 -> {
            int var2 = fw.x;
            boolean var5 = false /* VF: Semaphore variable */;

            PrismPilot var11;
            label66: {
               try {
                  var5 = true;
                  var11 = this;
                  if (var2 != 0) {
                     var5 = false;
                     break label66;
                  }

                  if (this.x != null) {
                     this.x.close();
                     var5 = false;
                  } else {
                     var5 = false;
                  }
               } finally {
                  if (var5) {
                     label53: {
                        var11 = this;
                        if (var2 == 0) {
                           if (this.y == null) {
                              break label53;
                           }

                           var11 = this;
                        }

                        var11.y.shutdownNow();
                     }
                  }
               }

               var11 = this;
            }

            if (var2 == 0) {
               if (var11.y == null) {
                  return;
               }

               var11 = this;
            }

            var11.y.shutdownNow();
         });
         HudElementRegistry.attachElementBefore(VanillaHudElements.CHAT, c, (var1, var2) -> this.c(var1));
      }
   }

   private void O(Minecraft var1) {
      int var2 = fw.x;
      PrismPilot var10000 = this;
      if (var2 == 0) {
         if (this.x == null) {
            if (!this.t() || var1.level == null) {
               return;
            }

            this.y = new ScheduledThreadPoolExecutor(1, var0 -> {
               Thread var1x = new Thread(var0, "Larp-prism-delivery");
               var1x.setDaemon(true);
               return var1x;
            });
            this.y.setRemoveOnCancelPolicy(true);
            this.x = new fw<>("prism-hud", this.y, com.larpclient.auth.a::u, com.larpclient.auth.a::H, PrismPilot::e, PrismPilot::S);
         }

         var10000 = this;
      }

      if (var2 == 0) {
         if (var10000.J != var1.level) {
            this.x.p(false);
            this.J = var1.level;
         }

         var10000 = this;
      }

      boolean var4;
      label34: {
         label33: {
            PrismPilot var10001 = this;
            if (var2 == 0) {
               if (!this.t()) {
                  break label33;
               }

               var10001 = this;
            }

            if (var10001.J != null && var1.player != null) {
               var4 = true;
               break label34;
            }
         }

         var4 = false;
      }

      var10000.x.p(var4);
   }

   private boolean t() {
      int var1 = fw.x;
      PrismPilot.i var10000 = U;
      if (var1 == 0) {
         if (U == null) {
            return this.X;
         }

         var10000 = U;
      }

      return var10000.enabled();
   }

   private static PrismPilot.c e(u6 var0) throws IOException, ReflectiveOperationException {
      int var10000 = fw.x;
      uh var2 = var0.z(uh.class);
      int var1 = var10000;
      int[] var3 = uh.o(var2);

      try {
         int[] var15 = var3;
         if (var1 == 0) {
            if (var3 == null) {
               throw new IOException("Unexpected Prism artwork size");
            }

            var15 = var3;
         }

         if (var15.length == 1024) {
            TextureManager var4 = Minecraft.getInstance().getTextureManager();
            NativeImage var5 = new NativeImage(32, 32, false);
            DynamicTexture var6 = null;

            try {
               int var7 = 0;

               while (var7 < 32) {
                  int var8 = 0;

                  label127: {
                     while (var8 < 32) {
                        if (var1 != 0) {
                           break label127;
                        }

                        var5.setPixel(var8, var7, var3[var7 * 32 + var8]);
                        var8++;
                        if (var1 != 0) {
                           break;
                        }
                     }

                     var7++;
                  }

                  if (var1 != 0) {
                     break;
                  }
               }

               var6 = new DynamicTexture(O::toString, var5);
               var4.register(O, var6);
            } catch (RuntimeException | LinkageError var12) {
               DynamicTexture var16 = var6;
               if (var1 == 0) {
                  if (var6 == null) {
                     var5.close();
                     if (var1 == 0) {
                        throw var12;
                     }
                  }

                  var16 = var6;
               }

               var16.close();
               throw var12;
            }

            gw.C("Prism", "Artwork loaded");
            return new PrismPilot.c(var4);
         } else {
            throw new IOException("Unexpected Prism artwork size");
         }
      } finally {
         label106: {
            int[] var14 = var3;
            if (var1 == 0) {
               if (var3 == null) {
                  break label106;
               }

               var14 = var3;
            }

            Arrays.fill(var14, 0);
         }
      }
   }

   private void c(GuiGraphicsExtractor var1) {
      int var2 = fw.x;
      PrismPilot var10000 = this;
      if (var2 == 0) {
         if (!this.t()) {
            return;
         }

         var10000 = this;
      }

      if (var2 == 0) {
         if (var10000.x == null) {
            return;
         }

         var10000 = this;
      }

      if (var2 == 0) {
         if (var10000.J == null) {
            return;
         }

         var10000 = this;
      }

      if (var2 == 0) {
         if (var10000.J != Minecraft.getInstance().level) {
            return;
         }

         var10000 = this;
      }

      if (var10000.x.l() != null) {
         byte var3 = 22;
         var1.blit(RenderPipelines.GUI_TEXTURED, O, 8, 24, 0.0F, 0.0F, var3, var3, 32, 32, 32, 32);
      }
   }

   private static void S(fw.g var0) {
      int var10000 = fw.x;
      gw.F("Prism", "Feature loading failed at " + var0.stage(), var0.cause());
      int var1 = var10000;
      Minecraft var2 = Minecraft.getInstance();
      if (var0.stage() != fw.o.W) {
         Minecraft var3 = var2;
         if (var1 == 0) {
            if (var2.player == null) {
               return;
            }

            var3 = var2;
         }

         var3.gui.chatListener().handleSystemMessage(Component.literal("Prism is unavailable. Toggle it to retry."), false);
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   private record c(TextureManager manager) implements AutoCloseable {
      private static  String[] a;
      private static  String[] b;

      @Override
      public void close() {
         this.manager.release(PrismPilot.O);
         gw.C(a(-28475, 29674), "Artwork released");
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static { /* Obfuscated string initialization removed. */ }

      private static String a(int var0, int var1) { return ""; }
   }

   public interface i {
      boolean enabled();

      void toggle();
   }
}
