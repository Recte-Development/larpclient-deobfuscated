package com.larpclient.loader;

import com.larpclient.b3;
import com.larpclient.bm;
import com.larpclient.bo;
import com.larpclient.bs;
import com.larpclient.es;
import com.larpclient.gg;
import com.larpclient.gk;
import com.larpclient.gw;
import com.larpclient.h_;
import com.larpclient.m_;
import com.larpclient.ma;
import com.larpclient.q4;
import com.larpclient.q7;
import com.larpclient.q_;
import com.larpclient.qe;
import com.larpclient.r2;
import com.larpclient.ri;
import com.larpclient.rp;
import com.larpclient.account.MicrosoftAccounts;
import com.larpclient.module.Module;
import com.larpclient.module.o1;
import com.larpclient.module.ob;
import com.larpclient.module.oj;
import com.larpclient.module.ot;
import com.larpclient.module.v1;
import com.larpclient.module.vg;
import com.larpclient.module.vr;
import com.larpclient.module.wf;
import com.larpclient.module.wg;
import com.larpclient.module.xj;
import com.larpclient.module.xz;
import com.larpclient.update.UpdateRuntime;
import com.mojang.blaze3d.platform.InputConstants.Key;
import com.mojang.blaze3d.platform.InputConstants.Type;
import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents.ClientStopping;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents.AfterInit;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents.Remove;
import net.fabricmc.fabric.api.resource.v1.ResourceLoader;
import net.fabricmc.fabric.api.resource.v1.reloader.SimpleReloadListener;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.KeyMapping.Category;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.resources.PreparableReloadListener.SharedState;

public final class pv extends com.larpclient.module.m {
   private static pv T;
   private static int h;
   private final o1 K;
   private final xj M;
   private final Module o = new pv.g();
   private final es D = new es();
   private final gg<Module> c = new gg<>(349);
   private final gg<com.larpclient.w.f> S = new gg<>(349);
   private final bm N;
   private final b3 L;
   private final nj Z;
   private boolean z;
   private boolean F;
   private static  KeyMapping u;
   private final ot.n n = new ot.n();
   private List<Module> f;
   private static  String[] a;
   private static  String[] b;

   private pv() {
      this.register(this.o);
      com.larpclient.module.t.R(this::register, () -> {});
      this.K = this.n(o1.class);
      this.M = this.n(xj.class);
      this.M.setEnabled(true);
      u5.B(this);
      String var1 = a(-26126, -25139);
      String var2 = "larp-client";
      if (pv.class.getResource("/larp-loader-staging.marker") != null) {
         var1 = var1 + "-staging";
      }

      Path var3 = FabricLoader.getInstance().getConfigDir();
      bm.k(var3.resolve(var1), var3.resolve(var2));
      this.N = new bm(var3.resolve(var1), this.E());
      this.N.R();
      ot.y(this.N.I().s);
      MicrosoftAccounts.INSTANCE.start(Minecraft.getInstance());
      gw.C(a(-26142, -2218), "Account switching, token sign-in and the server proxy are available");
      this.L = new b3(this.N.I().Y);
      nm.D(this.M);
      com.larpclient.t.i().Y();
      com.larpclient.module.g.K();
      com.larpclient.module.l.o();
      ResourceLoader.get(PackType.CLIENT_RESOURCES)
         .registerReloadListener(Identifier.fromNamespaceAndPath("larp-client", "loader-ui"), new SimpleReloadListener<Boolean>() {
            protected Boolean prepare(SharedState var1) {
               return Boolean.TRUE;
            }

            protected void Z(Boolean var1, SharedState var2x) {
               pv.i();
            }
         });
      PrismPilot.b(new PrismPilot.i() {
         @Override
         public boolean enabled() {
            return pv.this.o.isRuntimeActive();
         }

         @Override
         public void toggle() {
            pv.this.o.toggle();
            pv.this.g();
         }
      });
      this.Z = new nj(this);
      T = this;
      UpdateRuntime.startLoader();
      r2.L();
      com.larpclient.mo.G();
      ClientTickEvents.END_CLIENT_TICK.register(this::A);
      ScreenEvents.AFTER_INIT.register((AfterInit)(var0, var1x, var2x, var3x) -> {
         int var4 = fw.x;
         Screen var10000 = var1x;
         if (var4 == 0) {
            if (!(var1x instanceof com.larpclient.p1)) {
               return;
            }

            var10000 = var1x;
         }

         ScreenEvents.remove(var10000).register((Remove)var0x -> gw.C("GUI", "ClickGUI closed"));
      });
      ClientLifecycleEvents.CLIENT_STOPPING.register((ClientStopping)var1x -> {
         this.L.close();
         this.g();
         com.larpclient.mz.B();
         this.E().forEach(Module::suspendForDisconnect);
         ma.U();
         MicrosoftAccounts.INSTANCE.stop();
         UpdateRuntime.stop();
      });
   }

   @Override
   protected void register(Module var1) {
      label13: {
         int var2 = fw.x;
         Module var10000 = var1;
         if (var2 == 0) {
            if (q4.L(var1) != q4.g) {
               break label13;
            }

            var10000 = var1;
         }

         var10000.offerHoldKeybind();
      }

      super.register(var1);
   }

   public static void z() {
      int var0 = fw.x;
      pv var10000 = T;
      if (var0 == 0) {
         if (T != null) {
            return;
         }

         var10000 = new pv();
      }

      T = var10000;
   }

   public static pv Z() {
      return T;
   }

   public o1 Y() {
      return this.K;
   }

   public xj G() {
      return this.M;
   }

   public bm f() {
      return this.N;
   }

   public b3 X() {
      return this.L;
   }

   public String w(Module var1) {
      return var1 == this.M ? nm.c() : this.Z.s(var1);
   }

   public boolean K() {
      return this.Z.y();
   }

   public List<Module> S() {
      int var1 = fw.x;
      if (!ot.g()) {
         return this.E();
      }

      pv var10000 = this;
      if (var1 == 0) {
         if (this.f == null) {
            this.f = this.E().stream().filter(ot::a).toList();
         }

         var10000 = this;
      }

      return var10000.f;
   }

   public static boolean G(int var0) {
      com.larpclient.loader.pv var8 = null;
      int var10000 = fw.x;
      pv var2 = T;
      Minecraft var3 = Minecraft.getInstance();
      int var1 = var10000;
      Screen var4 = var3.gui.screen();
      boolean var5 = var3.gui.overlay() != null;
      if (var2 == null) {
         return false;
      }

      boolean var6 = var5;
      if (var1 == 0) {
         if (!var5) {
            var6 = u5.t();
            if (var1 != 0) {
               return var6;
            }

            label51:
            if (!var6) {
               label70: {
                  var6 = ot.r(var4);
                  if (var1 == 0) {
                     if (!var6) {
                        break label51;
                     }

                     var8 = var2;
                     if (var1 != 0) {
                        break label70;
                     }

                     var6 = var2.n.A(var0, var2.N.I().H, System.nanoTime() / 1000000L);
                  }

                  if (!var6) {
                     return false;
                  }

                  var8 = var2;
               }

               boolean var10001 = ot.g();
               if (var1 == 0) {
                  var10001 = !var10001;
               }

               var8.I(var10001);

               while (var3.options.keyCommand.consumeClick()) {
               }

               return true;
            }
         }

         var2.n.u();
         var6 = false;
      }

      return var6;
   }

   public void I(boolean var1) {
      int var2 = fw.x;
      boolean var10000 = var1;
      if (var2 == 0) {
         if (var1 == ot.g()) {
            return;
         }

         ot.y(var1);
         var10000 = var1;
      }

      label88: {
         if (var10000) {
            ArrayList var3 = new ArrayList();

            label84: {
               for (Module var5 : this.E()) {
                  if (var2 != 0) {
                     break label84;
                  }

                  Module var9 = var5;
                  if (var2 == 0) {
                     if (!ot.K(var5)) {
                        continue;
                     }

                     var9 = var5;
                  }

                  if (var2 == 0) {
                     if (!var9.isEnabled()) {
                        continue;
                     }

                     var9 = var5;
                  }

                  var9.suspendForDisconnect();
                  var3.add(var5.getName());
                  if (var2 != 0) {
                     break;
                  }
               }

               rp.a();
               qe.J();
               h_.W();
               q7.V$V();
               m_.o();
               gw.C(a(-26131, 20179), "On; suspended {} and kept their preferences", var3);
            }

            if (var2 == 0) {
               break label88;
            }
         }

         gw.C("Legit mode", "Off; enabled modules resume on the next tick");
      }

      this.N.I().s = var1;

      try {
         this.N.T();
      } catch (IOException var6) {
         gw.F("Legit mode", "The Legit mode choice could not be saved; it applies until restart", var6);
      }

      label62: {
         label61: {
            this.c.y$V();
            this.S.y();
            Minecraft var7 = Minecraft.getInstance();
            Screen var8 = var7.gui.screen();
            if (var2 == 0) {
               if (!(var8 instanceof ChatScreen)) {
                  var10000 = var8 instanceof com.larpclient.p1;
                  if (var2 != 0) {
                     break label62;
                  }

                  if (!var10000) {
                     break label61;
                  }
               }

               var7.gui.setScreen(null);
            }

            if (var2 == 0) {
               break label62;
            }
         }

         oj.J();
      }

      if (var1) {
         com.larpclient.t.i().V();
         if (var2 == 0) {
            return;
         }
      }

      com.larpclient.t.i().r("Legit mode", false);
   }

   public static int s() {
      return h;
   }

   public static void i() {
      h++;
      bo.Q();
      ri.g();
   }

   public void B(Screen var1) {
      String var4;
      String var10000;
      String var10001;
      Object[] var10002;
      label14: {
         int var2 = fw.x;
         var10000 = a(-26121, -27439);
         var10001 = "ClickGUI opened {} with {} Loader modules";
         var10002 = new Object[2];
         Screen var10005 = var1;
         if (var2 == 0) {
            if (var1 == null) {
               var4 = "in game";
               break label14;
            }

            var10005 = var1;
         }

         var4 = "over " + var10005.getClass().getSimpleName();
      }

      var10002[0] = var4;
      var10002[1] = this.E().size();
      gw.C(var10000, var10001, var10002);
      com.larpclient.p1 var3 = new com.larpclient.p1(var1);
      Minecraft.getInstance().gui.setScreen(var3);
   }

   public static int z$I() {
      int var0 = fw.x;
      Key var1 = KeyMappingHelper.getBoundKeyOf(u);
      int var10000 = -1;
      if (var0 == 0) {
         switch (var1.getType()) {
            case KEYBOARD:
               var10000 = gk.V(var1.getValue());
               break;
            case MOUSE:
               var10000 = q_.o(gk.M(var1.getValue()));
               break;
            default:
               var10000 = -1;
         }
      }

      return var10000;
   }

   public static void v(int var0) {
      int var1 = fw.x;
      int var10000 = var0;
      if (var1 == 0) {
         if (var0 < -1) {
            return;
         }

         var10000 = var0;
      }

      if (var10000 <= 348) {
         u.setKey(q_.J(var0) ? Type.MOUSE.getOrCreate(gk.o(q_.W(var0))) : Type.KEYBOARD.getOrCreate(gk.D(var0)));
         u.setDown(false);
         KeyMapping.resetMapping();

         while (u.consumeClick()) {
         }

         Minecraft.getInstance().options.save();
         gw.C("Input", "ClickUI shortcut changed to {}", u.getTranslatedKeyMessage().getString());
      }
   }

   public void g() {
      try {
         this.N.E();
      } catch (IOException var2) {
         gw.F("Loader", "Could not save module preferences", var2);
      }
   }

   public static void l(int var0) {
      net.minecraft.client.Minecraft var4 = null;
      int var1 = fw.x;
      if (T != null) {
         int var10000 = (u5.t() ? 1 : 0);
         if (var1 == 0) {
            if (var10000 != 0) {
               T.c.e(var0);
               T.S.e(var0);
               return;
            }

            T.c.q(var0);
            T.S.q(var0);
            var10000 = var0;
         }

         label74: {
            label73: {
               if (var1 == 0) {
                  if (var10000 == -1) {
                     break label73;
                  }

                  var10000 = var0;
               }

               if (var10000 == z$I()) {
                  var4 = Minecraft.getInstance();
                  if (var1 != 0) {
                     break label74;
                  }

                  if (var4.gui.screen() == null) {
                     T.F = true;
                  }
               }
            }

            var4 = Minecraft.getInstance();
         }

         Minecraft var2 = var4;
         if (com.larpclient.auth.v.I()) {
            Minecraft var5 = var2;
            if (var1 == 0) {
               if (var2.player == null) {
                  return;
               }

               var5 = var2;
            }

            if (var1 == 0) {
               if (var5.gui.screen() != null) {
                  return;
               }

               var5 = var2;
            }

            if (var1 == 0) {
               if (var5.gui.overlay() != null) {
                  return;
               }

               var5 = var2;
            }

            var10000 = (var5.isWindowActive() ? 1 : 0);
            if (var1 == 0) {
               if (var10000 == 0) {
                  return;
               }

               vr.l(var0);
               var10000 = var0;
            }

            u5.N(var10000);
            ob var3 = ob.G();
            ob var7 = var3;
            if (var1 == 0) {
               if (var3 == null) {
                  return;
               }

               var7 = var3;
            }

            var7.J(var0);
         }
      }
   }

   public static void U(int var0) {
      int var10000 = fw.x;
      bs.F(var0);
      wf.i(var0);
      wg.n(var0);
      int var1 = var10000;
      int var2 = q_.o(var0);
      if (var2 != -1 && T != null) {
         var10000 = (u5.W() ? 1 : 0);
         if (var1 == 0) {
            if (var10000 != 0) {
               T.c.e(var2);
               T.S.e(var2);
               if (var1 == 0) {
                  return;
               }
            }

            var10000 = var2;
         }

         l(var10000);
      }
   }

   private void W(Minecraft var1) {
      boolean var6 = false;
      int var2;
      boolean var3;
      boolean var7;
      label57: {
         label60: {
            int var10000 = fw.x;
            var3 = com.larpclient.auth.v.I();
            var2 = var10000;
            Minecraft var10003 = var1;
            if (var2 == 0) {
               if (var1.player == null) {
                  break label60;
               }

               var10003 = var1;
            }

            var7 = var10003.player.isAlive();
            if (var2 != 0) {
               break label57;
            }

            if (var7) {
               var7 = true;
               break label57;
            }
         }

         var7 = false;
      }

      pv var5;
      label46: {
         label45: {
            label61: {
               label43: {
                  boolean var4 = this.D.n(var1.player, var1.level, var7);
                  if (var2 == 0) {
                     if (!var4) {
                        var5 = this;
                        if (var2 != 0) {
                           break label46;
                        }

                        if (!this.z) {
                           break label45;
                        }

                        var6 = var3;
                        if (var2 != 0) {
                           break label43;
                        }

                        if (var3) {
                           break label45;
                        }
                     }

                     this.E().forEach(Module::suspendForDisconnect);
                     if (var2 != 0) {
                        break label61;
                     }
                  }

                  var6 = var4;
               }

               if (var6) {
                  u5.q();
               }

               rp.a();
               qe.J();
               h_.W();
               q7.V$V();
            }

            m_.o();
         }

         var5 = this;
      }

      var5.z = var3;
   }

   public static boolean j() {
      int var0 = fw.x;
      pv var10000 = T;
      if (var0 == 0) {
         if (T == null) {
            return false;
         }

         var10000 = T;
      }

      var10000.W(Minecraft.getInstance());
      return true;
   }

   public static void c() {
      int var0 = fw.x;
      pv var10000 = T;
      if (var0 == 0) {
         if (T == null) {
            return;
         }

         var10000 = T;
      }

      var10000.L(Minecraft.getInstance());
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   private void L(Minecraft var1) {
      int var2;
      int var10000 = fw.x;
      this.W(var1);
      var2 = var10000;
      h_.W();
      label90:
      if (var2 == 0) {
         q7.M();
         qe.E();
         if (this.z) {
            for (Module var4 : this.E()) {
               if (var2 != 0) {
                  break label90;
               }

               var4.activatePending();
               if (var2 != 0) {
                  break;
               }
            }
         }

         u5.G();
      }

      Module.q[] var14 = Module.q.values();
      int var15 = var14.length;
      int var5 = 0;

      while (var5 < var15) {
         Module.q var6 = var14[var5];
         Iterator var7 = this.E().iterator();

         while (true) {
            if (var7.hasNext()) {
               Module var8 = (Module)var7.next();
               if (var2 != 0) {
                  break;
               }

               Module var16 = var8;
               if (var2 == 0) {
                  if (!var8.isRuntimeActive()) {
                     continue;
                  }

                  var16 = var8;
               }

               if (var2 == 0) {
                  if (var16.getTickPhase() != var6) {
                     continue;
                  }

                  var16 = var8;
               }

               label65: {
                  if (var2 == 0) {
                     if (u5.I(var16) && u5.f()) {
                        continue;
                     }

                     try {
                        var16 = var8;
                     } catch (com.larp.z.m var12) {
                        var8.suspendForDisconnect();
                        break label65;
                     } catch (RuntimeException var13) {
                        gw.F("Module", "Tick failed. Disabling " + var8.getName(), var13);
                        var8.disable();
                        break label65;
                     }
                  }

                  try {
                     var16.onTick();
                  } catch (com.larp.z.m var10) {
                     var8.suspendForDisconnect();
                  } catch (RuntimeException var11) {
                     gw.F("Module", "Tick failed. Disabling " + var8.getName(), var11);
                     var8.disable();
                  }
               }

               if (var2 == 0) {
                  continue;
               }
            }

            if (var6 == Module.q.w) {
               qe.Q();
               h_.k();
            }

            var5++;
            break;
         }

         if (var2 != 0) {
            break;
         }
      }
   }

   private void A(Minecraft var1) {
      com.larpclient.loader.pv var19 = null;
      com.larpclient.loader.pv var20 = null;
      int var10000 = fw.x;
      u5.l();
      int var2 = var10000;
      xz.n();
      this.W(var1);
      boolean var3 = this.z;
      u5.d(var1);
      v1.u();
      vg.x();
      u5.w();
      this.L.F(var1);
      u5.h(var1);
      Iterator var4 = this.E().iterator();

      while (true) {
         if (var4.hasNext()) {
            label212: {
               Module var5 = (Module)var4.next();
               Module var17 = var5;
               if (var2 == 0) {
                  var5.validateHeldBind();
                  if (var2 != 0) {
                     break;
                  }

                  if (!var3) {
                     break label212;
                  }

                  var17 = var5;
               }

               var17.activatePending();
            }

            if (var2 == 0) {
               continue;
            }
         }

         this.Z.L(var1);
         break;
      }

      com.larpclient.mz.B();

      while (u.consumeClick()) {
      }

      boolean var10 = this.F;
      if (var2 == 0) {
         this.F = false;
         label194:
         if (var10 && var3) {
            Minecraft var18 = var1;
            if (var2 == 0) {
               if (var1.player == null) {
                  break label194;
               }

               var18 = var1;
            }

            if (var2 == 0) {
               if (var18.gui.overlay() != null) {
                  break label194;
               }

               var18 = var1;
            }

            if (var18.gui.screen() == null && !u5.k()) {
               this.B(null);
            }
         }

         this.c.h();
      }

      Iterator var11 = this.E().iterator();

      while (true) {
         if (var11.hasNext()) {
            Module var6 = (Module)var11.next();
            var19 = this;
            if (var2 != 0) {
               break;
            }

            this.c.b(var6, var6.getKeyBind(), q_.i(var1.getWindow().handle(), var6.getKeyBind()));
            if (var2 == 0) {
               continue;
            }
         }

         var19 = this;
         break;
      }

      List var12 = var19.c.u();
      this.S.h();
      Iterator var13 = this.N.G().I(this.E()).iterator();

      while (true) {
         if (var13.hasNext()) {
            com.larpclient.w.f var7 = (com.larpclient.w.f)var13.next();
            var20 = this;
            if (var2 != 0) {
               break;
            }

            this.S.b(var7, var7.code(), q_.i(var1.getWindow().handle(), var7.code()));
            if (var2 == 0) {
               continue;
            }
         }

         var20 = this;
         break;
      }

      List var14 = var20.S.u();
      if (var3) {
         Minecraft var21 = var1;
         if (var2 == 0) {
            if (var1.player == null) {
               return;
            }

            var21 = var1;
         }

         if (var2 == 0) {
            if (!var21.player.isAlive()) {
               return;
            }

            var21 = var1;
         }

         if (var2 == 0) {
            if (var21.gui.screen() != null) {
               return;
            }

            var21 = var1;
         }

         if (var2 == 0) {
            if (var21.gui.overlay() != null) {
               return;
            }

            var21 = var1;
         }

         boolean var22 = var21.isWindowActive();
         if (var2 == 0) {
            if (!var22) {
               return;
            }

            var22 = u5.t();
         }

         if (!var22) {
            Iterator var15 = var12.iterator();

            while (true) {
               if (var15.hasNext()) {
                  Module var8 = (Module)var15.next();
                  if (var2 != 0) {
                     break;
                  }

                  label225: {
                     Module var23 = var8;
                     if (var2 == 0) {
                        if (u5.W(var8)) {
                           if (!u5.V(var8)) {
                              continue;
                           }
                           break label225;
                        }

                        var23 = var8;
                     }

                     label127:
                     if (var2 == 0) {
                        if (var23 instanceof xz) {
                           var23 = var8;
                           if (var2 != 0) {
                              break label127;
                           }

                           xz var9 = (xz)var8;
                           if (var9.q()) {
                              if (!var9.R()) {
                                 continue;
                              }
                              break label225;
                           }
                        }

                        var23 = var8;
                     }

                     if (var2 == 0) {
                        if (var23.holdsKeybind()) {
                           if (!var8.activateHeldBind()) {
                              continue;
                           }
                           break label225;
                        }

                        var23 = var8;
                     }

                     var23.toggle();
                  }

                  com.larpclient.t.i().r(var8.getDisplayName(), var8.isEnabled());
                  if (var2 == 0) {
                     continue;
                  }
               }

               var15 = var14.iterator();
               break;
            }

            while (true) {
               if (var15.hasNext()) {
                  com.larpclient.w.f var16 = (com.larpclient.w.f)var15.next();
                  A(var16);
                  if (var2 != 0) {
                     break;
                  }

                  if (var2 == 0) {
                     continue;
                  }
               }

               List var24 = var12;
               if (var2 == 0) {
                  if (!var12.isEmpty()) {
                     break;
                  }

                  var24 = var14;
               }

               if (var24.isEmpty()) {
                  return;
               }
               break;
            }

            this.g();
            return;
         }
      }
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   private static void A(com.larpclient.w.f var0) {
      int var10000 = fw.x;
      com.larpclient.module.p var2 = var0.setting();
      int var1 = var10000;
      String var3 = var0.module().getDisplayName() + " " + var2.getDisplayName();
      com.larpclient.module.p var8 = var2;
      if (var1 != 0) {
         try {
            label44: {
               if (var1 == 0) {
                  if (var8 instanceof com.larpclient.module.q) {
                     com.larpclient.module.q var4 = (com.larpclient.module.q)var2;
                     var4.L();
                     com.larpclient.t.i().r(var3, var4.getValue());
                     if (var1 == 0) {
                        break label44;
                     }
                  }

                  var8 = var2;
               }

               if (var1 == 0) {
                  if (!(var8 instanceof com.larpclient.module.i)) {
                     break label44;
                  }

                  var8 = var2;
               }

               com.larpclient.module.i var5 = (com.larpclient.module.i)var8;
               var5.b();
               com.larpclient.t.i().H(var5.getModeLabel(var5.getValue()), var3, com.larpclient.t.c.L, 2000L);
            }

            gw.a("Input", "Setting shortcut changed {} to {}", var3, var2.getValueAsString());
         } catch (RuntimeException var6) {
            gw.b("Input", "Setting shortcut for {} was rejected: {}", var3, var6.toString());
         }
      } else if (!var2.r()) {
         gw.a("Input", "Setting shortcut {} skipped while the setting is hidden", var3);
      } else {
         label38:
         try {
            var8 = var2;
            break label38;
         } catch (RuntimeException var7) {
            gw.b("Input", "Setting shortcut for {} was rejected: {}", var3, var7.toString());
         }
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   private static final class g extends Module {
      private static  String[] a;
      private static  String[] b;

      g() {
         super("Prism", "Draws the signed Prism artwork on your HUD", com.larpclient.module.Category.RENDER, -1);
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static { /* Obfuscated string initialization removed. */ }

      private static String b(int var0, int var1) { return ""; }
   }
}
