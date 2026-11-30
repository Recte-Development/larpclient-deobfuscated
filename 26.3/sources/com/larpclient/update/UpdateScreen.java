package com.larpclient.update;

import com.larp.updater.UpdateManifest;
import com.larpclient.bo;
import com.larpclient.gk;
import com.larpclient.hm;
import com.larpclient.ri;
import com.larpclient.module.Module;
import java.time.Instant;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.util.FormattedCharSequence;

public final class UpdateScreen extends Screen {
   private final Screen parent;
   private UpdateLayout.Dialog layout;
   private Button primary;
   private Button secondary;
   private Button skip;
   private Button automatic;
   private int scroll;
   private List<FormattedCharSequence> lines = List.of();
   private String renderedNotes = "";
   private final UpdateConsentKeys consentKeys = new UpdateConsentKeys();
   private static  String[] a;
   private static  String[] b;

   public UpdateScreen(Screen var1) {
      super(Component.literal("Client updates"));
      this.parent = var1;
   }

   protected void init() {
      this.consentKeys.begin(var1x -> gk.A(this.minecraft.getWindow(), var1x));
      this.layout = UpdateLayout.dialog(this.width, this.height);
      int var2 = this.layout.x() + 12;
      int var3 = this.layout.width() - 24;
      int var4 = this.layout.actionsY();
      byte var5 = 6;
      int var6 = Math.max(1, (var3 - var5) / 2);
      this.primary = this.button("Check for updates", var2, var4, var6, 22, UpdateRuntime::primary);
      this.secondary = this.button("Official downloads", var2 + var6 + var5, var4, Math.max(1, var3 - var6 - var5), 22, UpdateRuntime::secondary);
      int var10000 = UpdateService.M;
      this.skip = this.button("Skip this release", var2, var4 + 24, var6, 22, () -> {
         if (UpdateRuntime.skip()) {
            this.onClose();
         }
      });
      int var1 = var10000;
      this.button("Later", var2 + var6 + var5, var4 + 24, Math.max(1, var3 - var6 - var5), 22, this::onClose);
      this.automatic = this.button("Automatic checks", var2, var4 + 48, Math.max(1, var3), 20, () -> {
         int var0 = UpdateService.M;
         boolean var10000x = UpdateRuntime.preferences().d;
         if (var0 == 0) {
            var10000x = !var10000x;
         }

         UpdateRuntime.automatic(var10000x);
      });
      this.sync();
      if (Module.Z) {
         UpdateService.M = ++var1;
      }
   }

   private Button button(String var1, int var2, int var3, int var4, int var5, Runnable var6) {
      return (Button)this.addRenderableWidget(
         new Button(var2, var3, var4, var5, Component.literal(var1), var1x -> var6.run(), var0 -> (MutableComponent)var0.get()) {
            public void onClick(MouseButtonEvent var1, boolean var2x) {
               if (!var2x) {
                  super.onClick(var1, false);
               }
            }

            protected void extractContents(GuiGraphicsExtractor var1, int var2x, int var3x, float var4x) {
               int var5x;
               int var8;
               label36: {
                  var8 = UpdateService.M;
                  byte var6x = (byte)(this.isHoveredOrFocused() ? 1 : 0);
                  var5x = var8;
                  var8 = (this.active ? 1 : 0);
                  if (var5x == 0) {
                     if (!this.active) {
                        var8 = -15132391;
                        break label36;
                     }

                     var8 = var6x;
                  }

                  if (var5x == 0) {
                     var8 = var8 != 0 ? -13224394 : -14474461;
                  }
               }

               int var7 = var8;
               GuiGraphicsExtractor var9 = var1;
               if (var5x == 0) {
                  bo.a(var1, this.getX(), this.getY(), this.getWidth(), this.getHeight(), 3.0F, var7);
                  if (this.isFocused()) {
                     hm.B(var1, this.getX(), this.getY(), this.getWidth(), this.getHeight(), 3);
                  }

                  var9 = var1;
               }

               String var10001 = ri.u(this.getMessage().getString(), this.getWidth() - 12);
               int var10002 = this.getX() + this.getWidth() / 2;
               int var10003 = this.getY();
               int var10004 = this.getHeight() - 9;
               if (var5x == 0) {
                  var10003 += var10004 / 2;
                  var10004 = this.active ? -1842205 : -8947849;
               }

               ri.M(var9, var10001, var10002, var10003, var10004);
            }
         }
      );
   }

   private void sync() {
      int var1;
      UpdateService.Snapshot var6;
      label34: {
         int var10000 = UpdateService.M;
         UpdateService var2 = UpdateRuntime.service();
         var1 = var10000;
         UpdateService var5 = var2;
         if (var1 == 0) {
            if (var2 == null) {
               var6 = null;
               break label34;
            }

            var5 = var2;
         }

         var6 = var5.snapshot();
      }

      boolean var7;
      label28: {
         label27: {
            UpdateService.Snapshot var3 = var6;
            this.primary.setMessage(Component.literal(UpdateRuntime.primaryLabel()));
            this.primary.active = UpdateRuntime.primaryEnabled();
            this.secondary.setMessage(Component.literal(UpdateRuntime.secondaryLabel()));
            this.secondary.active = UpdateRuntime.secondaryEnabled();
            UpdateService.Snapshot var10001 = var3;
            if (var1 == 0) {
               if (var3 == null) {
                  break label27;
               }

               var10001 = var3;
            }

            if (var10001.state() == UpdateService.State.AVAILABLE) {
               var7 = true;
               break label28;
            }
         }

         var7 = false;
      }

      this.skip.visible = var7;
      this.skip.active = this.skip.visible;
      boolean var4 = UpdateRuntime.preferences().d;
      this.automatic.setMessage(Component.literal("Automatic checks: " + (var4 ? "On" : "Off")));
   }

   public void tick() {
      this.consentKeys.reconcile(var1 -> gk.A(this.minecraft.getWindow(), var1));
      this.sync();
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void extractRenderState(GuiGraphicsExtractor var1, int var2, int var3, float var4) {
      java.lang.String var30 = null;
      java.lang.String var33 = null;
      java.lang.String var32 = null;
      int var35 = 0;
      int var5;
      int var6;
      int var7;
      int var8;
      UpdateService var9;
      UpdateService.Snapshot var28;
      label190: {
         this.sync();
         var6 = this.layout.x();
         var7 = this.layout.y();
         var8 = this.layout.width();
         int var10000 = UpdateService.M;
         bo.a(var1, var6, var7, var8, this.layout.height(), 7.0F, -182904551);
         ri.N(var1, "Client updates", var6 + 14, var7 + 13, -1447447, ri.j.M);
         var9 = UpdateRuntime.service();
         var5 = var10000;
         UpdateService var27 = var9;
         if (var5 == 0) {
            if (var9 == null) {
               var28 = null;
               break label190;
            }

            var27 = var9;
         }

         var28 = var27.snapshot();
      }

      UpdateService.Snapshot var10;
      label184: {
         var10 = var28;
         UpdateService var29 = var9;
         if (var5 == 0) {
            if (var9 == null) {
               var30 = "Larp Client";
               break label184;
            }

            var29 = var9;
         }

         var30 = var29.identity().edition() + " / Minecraft " + var9.identity().minecraft() + " / " + var9.identity().channel();
      }

      label193: {
         String var11 = var30;
         ri.G(var1, ri.u(var11, var8 - 28), var6 + 14, var7 + 29, -5592406);
         UpdateService var31 = var9;
         if (var5 == 0) {
            if (var9 == null) {
               var33 = "";
               break label193;
            }

            var31 = var9;
         }

         String var38;
         label172: {
            var32 = var31.identity().version();
            UpdateService.Snapshot var10001 = var10;
            if (var5 == 0) {
               if (var10.release() == null) {
                  var38 = "";
                  break label172;
               }

               var10001 = var10;
            }

            var38 = "  |  Release " + var10001.release().version();
         }

         var33 = "Installed " + var32 + var38;
      }

      String var12 = var33;
      ri.G(var1, ri.u(var12, var8 - 28), var6 + 14, var7 + 45, -3487030);
      String var13 = this.notes(var9, var10);
      int var34 = (var13.equals(this.renderedNotes) ? 1 : 0);
      if (var5 == 0) {
         if (var34 == 0) {
            this.renderedNotes = var13;
            this.lines = this.minecraft.font.split(ri.S(var13, ri.j.e), Math.max(1, var8 - 36));
            this.scroll = 0;
         }

         var34 = Math.max(0, this.lines.size() * 11 - this.layout.textHeight());
      }

      int var14 = var34;
      this.scroll = Math.clamp(this.scroll, 0, var14);
      var1.enableScissor(var6 + 12, this.layout.textTop(), var6 + var8 - 12, this.layout.textBottom());
      boolean var19 = false /* VF: Semaphore variable */;

      label163: {
         int var39;
         label194: {
            int var15;
            try {
               var19 = true;
               var15 = Math.max(0, this.scroll / 11);

               while (true) {
                  if (var15 < this.lines.size()) {
                     var35 = this.layout.textTop();
                     var39 = var15 * 11;
                     if (var5 != 0) {
                        var19 = false;
                        break label194;
                     }

                     if (var35 + var39 - this.scroll < this.layout.textBottom()) {
                        var1.text(this.minecraft.font, this.lines.get(var15), var6 + 16, this.layout.textTop() + var15 * 11 - this.scroll, -4473925, false);
                        var15++;
                        if (var5 == 0) {
                           continue;
                        }

                        Module.Z = !Module.Z;
                        var19 = false;
                        break;
                     }

                     var19 = false;
                     break;
                  }

                  var19 = false;
                  break;
               }
            } finally {
               if (var19) {
                  var1.disableScissor();
               }
            }

            label147: {
               var1.disableScissor();
               int var36 = var14;
               if (var5 == 0) {
                  if (var14 <= 0) {
                     break label147;
                  }

                  var15 = this.layout.textHeight();
                  var36 = Math.max(12, var15 * var15 / (this.lines.size() * 11));
               }

               int var16 = var36;
               int var17 = this.layout.textTop() + (var15 - var16) * this.scroll / var14;
               var1.fill(var6 + var8 - 10, var17, var6 + var8 - 8, var17 + var16, -8947849);
            }

            var28 = var10;
            if (var5 == 0) {
               if (var10 == null) {
                  break label163;
               }

               var28 = var10;
            }

            if (var5 == 0) {
               if (var28.state() != UpdateService.State.DOWNLOADING) {
                  break label163;
               }

               var28 = var10;
            }

            if (var28.release() == null) {
               break label163;
            }

            var35 = var8;
            var39 = 28;
         }

         int var21 = (int)((var35 - var39) * Math.min(1.0, (double)var10.downloaded() / var10.release().size()));
         var1.fill(var6 + 14, this.layout.actionsY() - 8, var6 + var8 - 14, this.layout.actionsY() - 5, -13092808);
         var1.fill(var6 + 14, this.layout.actionsY() - 8, var6 + 14 + var21, this.layout.actionsY() - 5, -3552823);
      }

      super.extractRenderState(var1, var2, var3, var4);
   }

   private String notes(UpdateService var1, UpdateService.Snapshot var2) {
      com.larpclient.update.UpdateService.Snapshot var10 = null;
      int var10000 = UpdateService.M;
      String var4 = UpdateRuntime.retirementMessage();
      int var3 = var10000;
      if (var1 == null) {
         String var12 = var4;
         if (var3 == 0) {
            var12 = var4.isEmpty() ? UpdateRuntime.unavailable() : var4;
         }

         return var12;
      } else {
         StringBuilder var5;
         label80: {
            var5 = new StringBuilder();
            String var9 = var4;
            if (var3 == 0) {
               if (!var4.isEmpty()) {
                  var5.append(var4).append("\n\n");
               }

               var5.append(var2.message());
               var10 = var2;
               if (var3 != 0) {
                  break label80;
               }

               var9 = var2.installedNotice();
            }

            if (!var9.isEmpty()) {
               var5.append("\n\nSuccessfully loaded this installed build: ").append(var1.identity().version()).append('.');
            }

            var10 = var2;
         }

         if (var3 == 0) {
            if (var10.release() != null) {
               UpdateManifest.Release var6 = var2.release();
               var5.append("\n\n").append(var6.title()).append("\n").append(var6.summary());
               Iterator var7 = var6.notes().iterator();

               while (true) {
                  if (var7.hasNext()) {
                     String var8 = (String)var7.next();
                     if (var3 != 0) {
                        break;
                     }

                     var5.append("\n\n\u2022 ").append(var8);
                     if (var3 == 0) {
                        continue;
                     }
                  }

                  var5.append("\n\n")
                     .append(String.format(Locale.ROOT, "%.1f MiB", var6.size() / 1048576.0))
                     .append(" / Java ")
                     .append(var6.minimumJava())
                     .append("+ / Fabric ")
                     .append(var6.minimumLoader())
                     .append("+");
                  break;
               }
            }

            var10 = var2;
         }

         label54: {
            if (!var10.installable()) {
               var5.append("\n\nThis client can update itself on Windows and Linux when its JAR is directly in the instance's mods folder. Otherwise, use the official download page and replace the mod after Minecraft closes.");
               if (var3 == 0) {
                  break label54;
               }
            }

            var5.append("\n\nUpdate downloads and verifies this exact signed release. It installs when you close Minecraft, and the approval lasts 24 hours.");
         }

         UpdateService.Snapshot var11 = var2;
         if (var3 == 0) {
            if (var2.checkedAt() > 0L) {
               var5.append("\n\nLast successful check: ").append(Instant.ofEpochSecond(var2.checkedAt())).append('.');
            }

            var11 = var2;
         }

         if (var11.cached()) {
            var5.append("\n\nCached release details. An expired manifest cannot authorize installation.");
         }

         return var5.toString();
      }
   }

   public boolean mouseScrolled(double var1, double var3, double var5, double var7) {
      int var9 = UpdateService.M;
      double var10;
      int var10000 = (var10 = var1 - (this.layout.x() + 12)) == 0.0 ? 0 : (var10 < 0.0 ? -1 : 1);
      if (var9 == 0) {
         if (var10000 >= 0) {
            double var11;
            var10000 = (var11 = var1 - (this.layout.x() + this.layout.width() - 12)) == 0.0 ? 0 : (var11 < 0.0 ? -1 : 1);
            if (var9 != 0) {
               return (boolean)(var10000 != 0);
            }

            if (var10000 < 0) {
               double var12;
               var10000 = (var12 = var3 - this.layout.textTop()) == 0.0 ? 0 : (var12 < 0.0 ? -1 : 1);
               if (var9 != 0) {
                  return (boolean)(var10000 != 0);
               }

               if (var10000 >= 0) {
                  double var13;
                  var10000 = (var13 = var3 - this.layout.textBottom()) == 0.0 ? 0 : (var13 < 0.0 ? -1 : 1);
                  if (var9 != 0) {
                     return (boolean)(var10000 != 0);
                  }

                  if (var10000 < 0) {
                     this.scroll = Math.clamp(this.scroll - (int)(var7 * 22.0), 0, Math.max(0, this.lines.size() * 11 - this.layout.textHeight()));
                     return true;
                  }
               }
            }
         }

         var10000 = (super.mouseScrolled(var1, var3, var5, var7) ? 1 : 0);
      }

      return (boolean)(var10000 != 0);
   }

   public boolean keyPressed(KeyEvent var1) {
      int var10000 = UpdateService.M;
      int var3 = gk.t(var1);
      int var2 = var10000;
      var10000 = var3;
      if (var2 == 0) {
         if (var3 == 256) {
            this.onClose();
            return true;
         }

         var10000 = var3;
      }

      label58: {
         if (var2 == 0) {
            if (var10000 == 267) {
               break label58;
            }

            var10000 = var3;
         }

         if (var2 == 0) {
            if (var10000 == 266) {
               break label58;
            }

            if (var2 != 0) {
               return super.keyPressed(var1);
            }

            var10000 = (this.consentKeys.press(var3) ? 1 : 0);
         }

         if (var10000 == 0) {
            return true;
         }

         return super.keyPressed(var1);
      }

      int var10002 = var3;
      if (var2 == 0) {
         var10002 = var3 == 267 ? 1 : -1;
      }

      this.scroll = Math.clamp(this.scroll + var10002 * this.layout.textHeight(), 0, Math.max(0, this.lines.size() * 11 - this.layout.textHeight()));
      return true;
   }

   public boolean keyReleased(KeyEvent var1) {
      this.consentKeys.release(gk.t(var1));
      return super.keyReleased(var1);
   }

   public void onClose() {
      UpdateRuntime.later();
      this.minecraft.gui.setScreen(this.parent);
   }

   public boolean isPauseScreen() {
      return false;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
