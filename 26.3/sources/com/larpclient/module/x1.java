package com.larpclient.module;

import com.larpclient.g5;
import com.larpclient.gw;
import com.larpclient.hp;
import com.larpclient.kb;
import com.larpclient.q_;
import com.larpclient.sd;
import com.larpclient.loader.features.q8._6;
import com.mojang.blaze3d.vertex.PoseStack;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.function.Predicate;
import java.util.function.Supplier;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.world.entity.Avatar;

public final class x1 extends Module {
   private static  boolean H;
   private static Supplier<com.larpclient.loader.e> F;
   private static Supplier<com.larpclient.loader.e> x;
   private static x1 n;
   private static Predicate<Object> d;
   public final h G = this.addSetting(new h(b(18737, 27333), b(18742, 13146), 66));
   private final i[] l = new i[]{
      this.addSetting(new x1.b(b(18746, -19505), b(18699, -2556), b(18701, 20123))),
      this.addSetting(new x1.b(b(18744, 21657), b(18732, -6579), b(18696, 24684))),
      this.addSetting(new x1.b(b(18735, -17250), b(18747, 15313), b(18748, 16687))),
      this.addSetting(new x1.b(b(18724, 20204), b(18703, 24156), b(18733, -3530))),
      this.addSetting(new x1.b(b(18698, 21991), b(18743, -18015), b(18741, 11890))),
      this.addSetting(new x1.b(b(18734, 19149), b(18723, -26211), b(18750, 29825))),
      this.addSetting(new x1.b(b(18740, -12953), b(18702, 27965), b(18720, 1679))),
      this.addSetting(new x1.b(b(18731, 24880), b(18727, -12334), b(18729, -4053)))
   };
   public final com.larpclient.module.q y = this.addSetting(new com.larpclient.module.q(b(18749, -25929), b(18722, -10192), true));
   public final z t = this.addSetting(new z(b(18700, 6506), b(18697, -11322), 0.3, 0.0, 1.0, 0.05) {
      @Override
      public String getEditValueAsString() {
         return Long.toString(Math.round(this.getValue() * 100.0));
      }

      @Override
      public String getValueAsString() {
         return this.getEditValueAsString() + "%";
      }

      @Override
      public void setFromEditString(String var1) {
         this.Q(Double.parseDouble(var1.trim().replace("%", "")) / 100.0);
      }
   });
   private boolean p;
   private final com.larpclient.loader.e b;
   private static  String[] a;
   private static  String[] c;

   public x1() {
      super(b(18738, -6379), b(18751, -6130), Category.RENDER, -1);
      this.b = H ? null : new _6();
      n = this;
   }

   public static x1 h() {
      return n;
   }

   @Override
   public Set<y> getNetworkImpacts() {
      return Set.of(com.larpclient.module.y.Z);
   }

   public List<String> I() {
      return Arrays.stream(this.l).map(p::getValue).toList();
   }

   public int n() {
      return this.G.getValue();
   }

   public boolean K() {
      boolean var10000 = wm.h;
      com.larpclient.loader.e var2 = this.d();
      boolean var1 = var10000;
      com.larpclient.loader.e var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return false;
         }

         var3 = var2;
      }

      var10000 = var3.playing();
      return var1 ? var10000 : var10000;
   }

   public boolean k() {
      boolean var10000 = wm.h;
      com.larpclient.loader.e var2 = this.d();
      boolean var1 = var10000;
      com.larpclient.loader.e var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return false;
         }

         var3 = var2;
      }

      var10000 = var3.emoting();
      return var1 ? var10000 : var10000;
   }

   public boolean V() {
      boolean var1 = wm.h;
      x1 var10000 = this;
      if (!var1) {
         if (!this.K()) {
            return false;
         }

         var10000 = this;
      }

      boolean var2 = var10000.u();
      return var1 ? var2 : var2;
   }

   private boolean u() {
      boolean var10000 = wm.h;
      com.larpclient.loader.e var2 = this.d();
      boolean var1 = var10000;
      com.larpclient.loader.e var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return false;
         }

         var3 = var2;
      }

      var10000 = var3.idle();
      return var1 ? var10000 : var10000;
   }

   private boolean Y() {
      boolean var1 = wm.h;
      boolean var10000 = this.isRuntimeActive();
      if (!var1) {
         if (!var10000) {
            x0 var2 = x0.b();
            if (this.u()) {
               x0 var3 = var2;
               if (!var1) {
                  if (var2 == null) {
                     return false;
                  }

                  var3 = var2;
               }

               var10000 = var3.isRuntimeActive();
               if (var1) {
                  return var10000;
               }

               if (var10000) {
                  return true;
               }
            }

            return false;
         }

         var10000 = true;
      }

      return var10000;
   }

   public boolean x(com.larpclient.p.a var1) {
      boolean var2;
      x1 var4;
      label53: {
         var2 = wm.h;
         if (var1 != null) {
            boolean var10000 = this.k();
            if (var2) {
               return var10000;
            }

            if (!var10000) {
               var4 = this;
               if (var2) {
                  break label53;
               }

               if (this.isInGame()) {
                  var4 = this;
                  break label53;
               }
            }
         }

         return false;
      }

      com.larpclient.loader.e var3 = var4.q$comlarpclientloadere();
      com.larpclient.loader.e var5 = var3;
      if (!var2) {
         if (var3 == null) {
            return false;
         }

         var5 = var3;
      }

      boolean var6 = var5.startIdle(var1);
      return var2 ? var6 : var6;
   }

   public void q() {
      boolean var1 = wm.h;
      x1 var10000 = this;
      if (!var1) {
         if (!this.u()) {
            return;
         }

         var10000 = this;
      }

      if (!var1) {
         if (var10000.isRuntimeActive()) {
            return;
         }

         var10000 = this;
      }

      var10000.i$V();
   }

   public void f(String var1) {
      boolean var10000 = wm.h;
      com.larpclient.loader.e var3 = this.d();
      boolean var2 = var10000;
      com.larpclient.loader.e var5 = var3;
      if (!var2) {
         if (var3 == null) {
            return;
         }

         var5 = var3;
      }

      if (!var2) {
         if (!var5.emoting()) {
            return;
         }

         var5 = var3;
      }

      if (var5.idle()) {
         label33: {
            x0 var4 = x0.b();
            if (!var2) {
               if (!this.isRuntimeActive()) {
                  x0 var6 = var4;
                  if (!var2) {
                     if (var4 == null) {
                        break label33;
                     }

                     var6 = var4;
                  }

                  if (!var6.isRuntimeActive()) {
                     break label33;
                  }
               }

               var3.stop(var1);
            }

            if (!var2) {
               return;
            }
         }

         var3.end(var1);
      }
   }

   public static void W(Predicate<Object> var0) {
      boolean var1 = wm.h;
      Predicate var10000 = var0;
      if (!var1) {
         if (var0 == null) {
            return;
         }

         var10000 = d.or(var0);
      }

      d = var10000;
   }

   public String J() {
      boolean var10000 = wm.h;
      com.larpclient.loader.e var2 = this.d();
      boolean var1 = var10000;
      com.larpclient.loader.e var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return "";
         }

         var3 = var2;
      }

      if (var1) {
         return var3.label();
      } else {
         return var3.playing() ? var2.label() : "";
      }
   }

   @Override
   public void onEnable() {
      this.p = this.i();
      gw.a(b(18726, 29786), b(18725, 1696), this.G.getValue(), this.I());
   }

   @Override
   public void onDisable() {
      boolean var1;
      label42: {
         boolean var10000 = wm.h;
         Screen var3 = getMc().gui.screen();
         var1 = var10000;
         Screen var6 = var3;
         if (!var1) {
            if (!(var3 instanceof kb)) {
               break label42;
            }

            var6 = var3;
         }

         kb var2 = (kb)var6;
         var2.onClose();
      }

      x0 var4 = x0.b();
      x1 var7 = this;
      if (!var1) {
         label33:
         if (this.u()) {
            x0 var8 = var4;
            if (!var1) {
               if (var4 == null) {
                  break label33;
               }

               var8 = var4;
            }

            if (var8.isRuntimeActive()) {
               return;
            }
         }

         var7 = this;
      }

      com.larpclient.loader.e var5 = var7.d();
      com.larpclient.loader.e var9 = var5;
      if (!var1) {
         if (var5 == null) {
            return;
         }

         var9 = var5;
      }

      var9.end(b(18728, -11379));
   }

   @Override
   public void onTick() {
      x1 var4 = null;
      boolean var10000 = wm.h;
      Minecraft var2 = getMc();
      boolean var1 = var10000;
      boolean var3 = this.i();
      if (!var1) {
         label56: {
            if (var3) {
               var4 = this;
               if (var1) {
                  break label56;
               }

               label53:
               if (!this.p) {
                  Minecraft var5 = var2;
                  if (!var1) {
                     if (var2.gui.screen() != null) {
                        break label53;
                     }

                     var5 = var2;
                  }

                  label61: {
                     if (!var1) {
                        if (var5.gui.overlay() != null) {
                           break label53;
                        }

                        var5 = var2;
                        if (var1) {
                           break label61;
                        }
                     }

                     if (!var5.isWindowActive()) {
                        break label53;
                     }

                     var5 = var2;
                  }

                  if (!var1) {
                     if (var5.player == null) {
                        break label53;
                     }

                     var5 = var2;
                  }

                  if (!var1) {
                     if (!var5.player.isAlive()) {
                        break label53;
                     }

                     var5 = var2;
                  }

                  var5.gui.setScreen(new kb(this));
                  gw.a(b(18738, -6379), b(18739, 24415));
               }
            }

            this.p = var3;
            var4 = this;
         }

         var4.i();
      }
   }

   private boolean i() {
      boolean var10000 = wm.h;
      Minecraft var2 = getMc();
      boolean var1 = var10000;
      Minecraft var3 = var2;
      if (!var1) {
         if (var2.getWindow() == null) {
            return false;
         }

         var3 = var2;
      }

      var10000 = q_.i(var3.getWindow().handle(), this.G.getValue());
      return var1 ? var10000 : var10000;
   }

   public void C(int var1) {
      x1 var5 = null;
      boolean var2 = wm.h;
      int var10000 = var1;
      if (!var2) {
         if (var1 < 0) {
            return;
         }

         var10000 = var1;
      }

      label54: {
         if (!var2) {
            if (var10000 >= this.l.length) {
               return;
            }

            var5 = this;
            if (var2) {
               break label54;
            }

            var10000 = (this.isRuntimeActive() ? 1 : 0);
         }

         if (var10000 == 0) {
            return;
         }

         var5 = this;
      }

      if (!var2) {
         if (!((x1)var5).isInGame()) {
            return;
         }

         var5 = this.l[var1].getValue();
      }

      com.larpclient.p.a var3 = com.larpclient.p.H((String)var5);
      com.larpclient.loader.e var4 = var3 == null ? null : this.q$comlarpclientloadere();
      com.larpclient.loader.e var6 = var4;
      if (!var2) {
         if (var4 == null) {
            return;
         }

         var6 = var4;
      }

      var6.play(var3, var1, this.y.getValue(), this.t::getValue);
   }

   public void K(String var1) {
      boolean var10000 = wm.h;
      com.larpclient.loader.e var3 = this.d();
      boolean var2 = var10000;
      com.larpclient.loader.e var4 = var3;
      if (!var2) {
         if (var3 == null) {
            return;
         }

         var4 = var3;
      }

      var4.stop(var1);
   }

   private void i$V() {
      boolean var10000 = wm.h;
      com.larpclient.loader.e var2 = this.q$comlarpclientloadere();
      boolean var1 = var10000;
      com.larpclient.loader.e var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.tick();
   }

   public static void j(Avatar var0, AvatarRenderState var1, float var2) {
      boolean var13 = false;
      boolean var3;
      hp var4;
      x1 var5;
      boolean var6;
      com.larpclient.loader.e var10;
      label94: {
         var4 = (hp)var1;
         var3 = wm.h;
         var5 = n;
         var6 = var0 == getMc().player;
         x1 var10000 = var5;
         if (!var3) {
            if (var5 == null) {
               var10 = null;
               break label94;
            }

            var10000 = var5;
         }

         var10 = var10000.d();
      }

      com.larpclient.loader.e var7 = var10;
      if (!var3) {
         label74:
         if (var7 != null) {
            boolean var11 = var7.emoting();
            if (!var3) {
               if (!var11) {
                  break label74;
               }

               var11 = var5.Y();
            }

            if (!var3) {
               if (!var11) {
                  break label74;
               }

               var11 = var6;
            }

            label80:
            if (!var3) {
               if (!var11) {
                  var11 = d.test(var0);
                  if (var3) {
                     break label80;
                  }

                  if (!var11) {
                     break label74;
                  }
               }

               var11 = false;
            }

            boolean var8 = var11;
            if (!var3) {
               if (var6) {
                  label57: {
                     label102: {
                        Screen var9 = getMc().gui.screen();
                        Screen var12 = var9;
                        if (!var3) {
                           if (var9 == null) {
                              break label102;
                           }

                           var12 = var9;
                        }

                        var13 = var12 instanceof ChatScreen;
                        if (var3) {
                           break label57;
                        }

                        if (!var13) {
                           var13 = var9 instanceof kb;
                           if (var3) {
                              break label57;
                           }

                           if (!var13) {
                              var13 = false;
                              break label57;
                           }
                        }
                     }

                     var13 = true;
                  }

                  var8 = var13;
               }

               var7.extract(var1, var2, var6, var8);
            }

            return;
         }

         var4.larp$setEmoteWeight(0.0F);
         var4.larp$setEmoteProp(null, 0.0F);
      }
   }

   public static void b() {
      boolean var0;
      com.larpclient.loader.e var3;
      label24: {
         x1 var1 = n;
         var0 = wm.h;
         x1 var10000 = var1;
         if (!var0) {
            if (var1 == null) {
               var3 = null;
               break label24;
            }

            var10000 = var1;
         }

         var3 = var10000.d();
      }

      com.larpclient.loader.e var2 = var3;
      var3 = var2;
      if (!var0) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.clearProps();
   }

   public static void j(float var0) {
      boolean var1;
      x1 var2;
      com.larpclient.loader.e var4;
      label24: {
         var2 = n;
         var1 = wm.h;
         x1 var10000 = var2;
         if (!var1) {
            if (var2 == null) {
               var4 = null;
               break label24;
            }

            var10000 = var2;
         }

         var4 = var10000.d();
      }

      com.larpclient.loader.e var3 = var4;
      var4 = var3;
      if (!var1) {
         if (var3 == null) {
            return;
         }

         var4 = var3;
      }

      var4.prepareProps(var0, var2.Y());
   }

   public static void A(sd var0, boolean var1) {
      boolean var2;
      com.larpclient.loader.e var5;
      label24: {
         x1 var3 = n;
         var2 = wm.h;
         x1 var10000 = var3;
         if (!var2) {
            if (var3 == null) {
               var5 = null;
               break label24;
            }

            var10000 = var3;
         }

         var5 = var10000.d();
      }

      com.larpclient.loader.e var4 = var5;
      var5 = var4;
      if (!var2) {
         if (var4 == null) {
            return;
         }

         var5 = var4;
      }

      var5.renderProps(var0, var1);
   }

   public static boolean s(PlayerModel var0, AvatarRenderState var1, PoseStack var2, SubmitNodeCollector var3, int var4) {
      boolean var5;
      com.larpclient.loader.e var8;
      label33: {
         x1 var6 = n;
         var5 = wm.h;
         x1 var10000 = var6;
         if (!var5) {
            if (var6 == null) {
               var8 = null;
               break label33;
            }

            var10000 = var6;
         }

         var8 = var10000.d();
      }

      com.larpclient.loader.e var7 = var8;
      var8 = var7;
      if (!var5) {
         if (var7 == null) {
            return false;
         }

         var8 = var7;
      }

      boolean var10 = var8.handProp(var0, var1, var2, var3, var4);
      return var5 ? var10 : var10;
   }

   public static boolean R(AvatarRenderState var0) {
      boolean var1 = wm.h;
      AvatarRenderState var10000 = var0;
      if (!var1) {
         if (!(var0 instanceof hp)) {
            return false;
         }

         var10000 = var0;
      }

      hp var2 = (hp)var10000;
      float var4;
      int var3 = (var4 = var2.larp$emoteWeight() - 0.0F) == 0.0F ? 0 : (var4 < 0.0F ? -1 : 1);
      return (boolean)(var1 ? (var3 != 0) : var3 > 0);
   }

   @Override
   public String getStatus() {
      boolean var1 = wm.h;
      Object var10000 = this;
      if (!var1) {
         if (!this.isRuntimeActive()) {
            return b(18736, 4722);
         }

         var10000 = this.G.getValue();
      }

      int var2 = (Integer)var10000;
      int var3 = (this.K() ? 1 : 0);
      if (!var1) {
         if (var3 != 0) {
            return this.J();
         }

         var3 = var2;
      }

      if (!var1) {
         if (var3 < 0) {
            return b(18721, 1437);
         }

         var3 = var2;
      }

      return "Hold " + q_.R(var3);
   }

   private com.larpclient.loader.e q$comlarpclientloadere() {
      boolean var1 = wm.h;
      com.larpclient.loader.e var2;
      if (H) {
         var2 = F;
         if (!var1) {
            if (F == null) {
               return null;
            }

            var2 = F.get();
         }

         var2 = var2;
      } else {
         var2 = this.b;
      }

      return var2;
   }

   private com.larpclient.loader.e d() {
      boolean var1 = wm.h;
      com.larpclient.loader.e var2;
      if (H) {
         var2 = x;
         if (!var1) {
            if (x == null) {
               return null;
            }

            var2 = x.get();
         }

         var2 = var2;
      } else {
         var2 = this.b;
      }

      return var2;
   }

   public static void C(Supplier<com.larpclient.loader.e> var0, Supplier<com.larpclient.loader.e> var1) {
      if (!H) {
         throw new IllegalStateException(b(18730, -13769));
      }

      F = Objects.requireNonNull(var0);
      x = Objects.requireNonNull(var1);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }

   static final class b extends i {
      b(String var1, String var2, String var3) {
         this(var1, var2, var3, com.larpclient.p.p());
      }

      b(String var1, String var2, String var3, String[] var4) {
         super(var1, var2, var3, var4);
      }

      @Override
      public int previewSize() {
         return 44;
      }

      @Override
      public void drawPreview(GuiGraphicsExtractor var1, String var2, int var3, int var4, int var5) {
         com.larpclient.p.a var6 = com.larpclient.p.H(var2);
         if (var6 != null) {
            short var7 = 192;
            var1.blit(RenderPipelines.GUI_TEXTURED, var6.icon(), var3, var4, 0.0F, 0.0F, var5, var5, var7, var7, var7, var7, g5.q(-1));
         }
      }
   }
}
