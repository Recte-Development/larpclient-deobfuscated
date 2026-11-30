package com.larpclient.loader.features.q8;

import com.larpclient.bo;
import com.larpclient.gb;
import com.larpclient.gw;
import com.larpclient.module.w3;
import java.util.LinkedHashMap;
import java.util.function.Consumer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.ChatComponent.ChatGraphicsAccess;
import net.minecraft.client.multiplayer.chat.GuiMessageTag;
import net.minecraft.client.multiplayer.chat.GuiMessage.Line;
import net.minecraft.client.multiplayer.chat.GuiMessageTag.Icon;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.util.Mth;
import org.joml.Matrix3x2f;

final class _o implements ChatGraphicsAccess {
   final bs i;
   private final ChatGraphicsAccess E;
   private final GuiGraphicsExtractor p;
   private final boolean a;
   private final String C;
   private final String O;
   private final double F;
   private final float z;
   private boolean s;
   private boolean w;
   private float e = 1.0F;
   private float A = Float.MAX_VALUE;
   private float Y = -Float.MAX_VALUE;
   private float l = Float.MAX_VALUE;
   private float G = -Float.MAX_VALUE;
   private float V;
   private final LinkedHashMap<Object, float[]> H = new LinkedHashMap<>();
   private static  String[] b;
   private static  String[] c;

   _o(bs var1, ChatGraphicsAccess var2, GuiGraphicsExtractor var3) {
      this.i = var1;
      this.E = var2;
      this.p = var3;
      this.a = w3.q();
      this.C = w3.R();
      this.O = w3.S();
      this.F = w3.O();
      this.z = Math.clamp(w3.B(), 0.0F, 1.0F);
   }

   public void updatePose(Consumer<Matrix3x2f> var1) {
      int var2 = __$h.e;
      ChatGraphicsAccess var10000 = this;
      if (var2 == 0) {
         if (this.s) {
            this.E.updatePose(var1);
            return;
         }

         this.s = true;
         var10000 = this.E;
      }

      var10000.updatePose(var2x -> {
         var1.accept(var2x);
         this.w(var2x);
      });
   }

   private void w(Matrix3x2f var1) {
      int var10000 = __$h.e;
      Minecraft var3 = Minecraft.getInstance();
      float var4 = (float)Math.max(0.01, (Double)var3.options.chatScale().get());
      float var5 = w3.t();
      int var2 = var10000;
      this.e = 1.0F / (var4 * var5);
      var10000 = (this.a ? 1 : 0);
      if (var2 == 0) {
         if (!this.a) {
            return;
         }

         var10000 = Mth.floor((var3.getWindow().getGuiScaledHeight() - 40) / var4);
      }

      float var6 = var10000;
      var1.translate(w3.v() / var4, -w3.W() / var4);
      var1.translate(0.0F, var6).scale(var5).translate(0.0F, -var6);
   }

   private float g() {
      Line var1 = this.i.f;
      if (var1 == null) {
         return 1.0F;
      }

      Minecraft var2 = Minecraft.getInstance();
      float var3 = var2.gui.hud.getGuiTicks() - var1.addedTime() + var2.getDeltaTracker().getGameTimeDeltaPartialTick(false);
      return bs.o(var3, this.O, this.F);
   }

   public void fill(int var1, int var2, int var3, int var4, int var5) {
      com.larpclient.loader.features.q8._o var10000 = null;
      java.lang.String var16 = null;
      com.larpclient.loader.features.q8._o var18 = null;
      java.lang.String var19 = null;
      int var6 = __$h.e;
      if (var1 != -4) {
         this.E.fill(var1, var2, var3, var4, var5);
      } else {
         float var8;
         float var10;
         int var17;
         label106: {
            label105: {
               float var7 = this.g();
               var8 = bs.L(var7, this.O);
               float var9 = bs.j(var7, this.O);
               var10 = Math.clamp(this.i.M, 0.0F, 1.0F) * var9;
               Line var11 = this.i.f;
               var10000 = this;
               label104:
               if (var6 == 0) {
                  if (this.a) {
                     var10000 = this;
                     if (var6 != 0) {
                        break label104;
                     }

                     label100:
                     if (this.p != null) {
                        label98: {
                           label111: {
                              String var10001;
                              var16 = this.C;
                              var10001 = "Panel";
                              label96:
                              if (var6 == 0) {
                                 if (!var16.equals(var10001)) {
                                    var16 = this.C;
                                    var10001 = "Bubbles";
                                    if (var6 != 0) {
                                       break label96;
                                    }

                                    if (!var16.equals(var10001)) {
                                       var17 = (w3.f() ? 1 : 0);
                                       if (var6 != 0) {
                                          break label106;
                                       }

                                       if (var17 == 0) {
                                          break label100;
                                       }
                                    }
                                 }

                                 var18 = this;
                                 if (var6 != 0) {
                                    break label111;
                                 }

                                 var16 = this.C;
                                 var10001 = "Panel";
                              }

                              if (!var16.equals(var10001)) {
                                 break label98;
                              }

                              this.A = Math.min(this.A, var1);
                              this.Y = Math.max(this.Y, var3);
                              this.l = Math.min(this.l, var2);
                              this.G = Math.max(this.G, var4);
                              var18 = this;
                           }

                           var18.V = Math.max(this.V, Math.clamp(this.i.M, 0.0F, 1.0F));
                        }

                        if (var11 != null) {
                           float var12 = Minecraft.getInstance().font.width(var11.content()) + 4;
                           float[] var13 = this.H.computeIfAbsent(this.P(var11), var4x -> new float[]{var1, var2, var1, var4, 0.0F, var8});
                           var13[1] = Math.min(var13[1], var2);
                           var13[3] = Math.max(var13[3], var4);
                           var13[2] = Math.min(var3, Math.max(var13[2], var12));
                           var13[4] = Math.max(var13[4], var10);
                        }

                        var19 = this.C;
                        if (var6 != 0) {
                           break label105;
                        }

                        if (!this.C.equals("Lines")) {
                           return;
                        }
                     }
                  }

                  var10000 = this;
               }

               var19 = var10000.C;
            }

            var17 = (var19.equals("None") ? 1 : 0);
         }

         if (var6 == 0) {
            if (var17 != 0) {
               boolean var21 = this.a;
               if (var6 == 0) {
                  if (this.a) {
                     return;
                  }

                  var21 = w3.f();
               }

               if (var21) {
                  this.b(var1, var2, var4, var10, Math.round(var8));
               }

               return;
            }

            var17 = Math.round(var8);
         }

         int var14 = var17;
         int var15 = Math.round(255.0F * this.z * var10);
         var17 = var15;
         if (var6 == 0) {
            if (var15 > 0) {
               this.E.fill(var1 + var14, var2, var3 + var14, var4, var15 << 24 | com.larpclient.mk.l & 16777215);
            }

            var17 = (this.a ? 1 : 0);
         }

         if (var6 == 0) {
            if (var17 != 0) {
               return;
            }

            var17 = (w3.f() ? 1 : 0);
         }

         if (var17 != 0) {
            this.b(var1, var2, var4, var10, var14);
         }
      }
   }

   private Object P(Line var1) {
      return var1.parent();
   }

   private void b(int var1, int var2, int var3, float var4, int var5) {
      int var6 = Math.round(220.0F * var4);
      if (var6 > 0) {
         this.E.fill(var1 + var5, var2, var1 + var5 + 1, var3, var6 << 24 | com.larpclient.mk.W & 16777215);
      }
   }

   public void L() {
      int var19 = 0;
      int var1;
      _o var15;
      label125: {
         var1 = __$h.e;
         var15 = this;
         if (var1 == 0) {
            if (this.w) {
               return;
            }

            var15 = this;
            if (var1 != 0) {
               break label125;
            }

            this.w = true;
            var15 = this;
         }

         if (!var15.a) {
            return;
         }

         var15 = this;
      }

      if (var15.p != null) {
         try {
            float var2;
            int var3;
            label109: {
               label108: {
                  var2 = w3.C() * this.e;
                  var3 = com.larpclient.mk.l & 16777215;
                  String var16 = this.C;
                  String var10001 = "Panel";
                  if (var1 == 0) {
                     label105: {
                        if (var16.equals(var10001)) {
                           var15 = this;
                           if (var1 != 0) {
                              break label105;
                           }

                           if (this.Y > this.A) {
                              var15 = this;
                              if (var1 != 0) {
                                 break label105;
                              }

                              if (this.G > this.l) {
                                 var15 = this;
                                 if (var1 != 0) {
                                    break label105;
                                 }

                                 if (this.V > 0.003F) {
                                    label96: {
                                       float var4 = this.H(this.l);
                                       float var5 = this.G - var4;
                                       bo.a(this.p, this.A, var4, this.Y - this.A, var5, var2, gb.n(0xFF000000 | var3, this.z * this.V));
                                       int var18 = (w3.h() ? 1 : 0);
                                       if (var1 == 0) {
                                          if (var18 == 0) {
                                             break label96;
                                          }

                                          var18 = gb.n(gb.o(com.larpclient.mk.j, com.larpclient.mk.W, 0.15), 0.8 * this.V);
                                       }

                                       int var6 = var18;
                                       bo.J(this.p, this.A, var4, this.Y - this.A, var5, var2, var6, var6);
                                    }

                                    if (var1 == 0) {
                                       break label108;
                                    }
                                 }
                              }
                           }
                        }

                        var15 = this;
                     }

                     if (var1 != 0) {
                        break label109;
                     }

                     var16 = var15.C;
                     var10001 = "Panel";
                  }

                  if (!var16.equals(var10001)) {
                     this.i.j = Float.NaN;
                  }
               }

               var15 = this;
            }

            for (float[] var13 : var15.H.values()) {
               float var14 = var13[0] + var13[5];
               float var7 = var13[1];
               float var8 = var13[2] - var13[0];
               float var9 = var13[3] - var13[1];
               if (var1 != 0) {
                  break;
               }

               float var10;
               var10 = var13[4];
               var19 = (this.C.equals("Bubbles") ? 1 : 0);
               label78:
               if (var1 == 0) {
                  if (var19 != 0) {
                     float var20;
                     var19 = (var20 = var8 - 0.0F) == 0.0F ? 0 : (var20 < 0.0F ? -1 : 1);
                     if (var1 != 0) {
                        break label78;
                     }

                     if (var19 > 0) {
                        float var21;
                        var19 = (var21 = var9 - 0.0F) == 0.0F ? 0 : (var21 < 0.0F ? -1 : 1);
                        if (var1 != 0) {
                           break label78;
                        }

                        if (var19 > 0) {
                           bo.a(this.p, var14, var7 + 0.5F, var8, var9 - 1.0F, Math.min(var2, (var9 - 1.0F) / 2.0F), gb.n(0xFF000000 | var3, this.z * var10));
                        }
                     }
                  }

                  var19 = (w3.f() ? 1 : 0);
               }

               label68: {
                  if (var1 == 0) {
                     if (var19 == 0) {
                        break label68;
                     }

                     float var22;
                     var19 = (var22 = var9 - 2.0F) == 0.0F ? 0 : (var22 < 0.0F ? -1 : 1);
                  }

                  if (var19 > 0) {
                     bo.a(
                        this.p,
                        var14 + 1.0F * this.e,
                        var7 + 1.0F,
                        1.5F * this.e,
                        var9 - 2.0F,
                        0.75F * this.e,
                        gb.n(com.larpclient.mk.W | 0xFF000000, 0.9 * var10)
                     );
                  }
               }

               if (var1 != 0) {
                  break;
               }
            }
         } catch (RuntimeException var11) {
            gw.f("CustomChat", "Chat panel draw failed; native line backgrounds stay hidden this frame", var11);
         }
      }
   }

   private float H(float var1) {
      int var10000 = __$h.e;
      long var3 = System.nanoTime();
      int var2 = var10000;
      float var5 = this.i.h == 0L ? 0.0F : Math.min(0.1F, (float)(var3 - this.i.h) / 1.0E9F);
      this.i.h = var3;
      bs var7 = this.i;
      if (var2 == 0) {
         if (!Float.isNaN(this.i.j) && !"None".equals(this.O)) {
            float var6 = 1.0F - (float)Math.exp(-var5 * 14.0F);
            this.i.j = this.i.j + (var1 - this.i.j) * var6;
            return this.i.j;
         }

         var7 = this.i;
      }

      return var7.j = var1;
   }

   public void h() {
      int var1 = __$h.e;
      _o var10000 = this;
      if (var1 == 0) {
         if (this.p == null) {
            return;
         }

         var10000 = this;
      }

      if (var1 == 0) {
         if (!(var10000.V <= 0.003F)) {
            return;
         }

         var10000 = this;
      }

      if (var1 == 0) {
         if (!var10000.H.isEmpty()) {
            return;
         }

         var10000 = this;
      }

      var10000.i.j = Float.NaN;
   }

   public boolean handleMessage(int var1, float var2, FormattedCharSequence var3) {
      float var5 = this.g();
      int var10000 = __$h.e;
      float var6 = bs.L(var5, this.O);
      int var4 = var10000;
      float var7 = bs.j(var5, this.O);
      if (var4 == 0) {
         if (var6 == 0.0F) {
            return this.E.handleMessage(var1, var2 * var7, var3);
         }

         this.E.updatePose(var1x -> var1x.translate(var6, 0.0F));
      }

      try {
         return this.E.handleMessage(var1, var2 * var7, var3);
      } finally {
         this.E.updatePose(var1x -> var1x.translate(-var6, 0.0F));
      }
   }

   public void handleTag(int var1, int var2, int var3, int var4, float var5, GuiMessageTag var6) {
      this.E.handleTag(var1, var2, var3, var4, var5, var6);
   }

   public void handleTagIcon(int var1, int var2, boolean var3, GuiMessageTag var4, Icon var5) {
      this.E.handleTagIcon(var1, var2, var3, var4, var5);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
