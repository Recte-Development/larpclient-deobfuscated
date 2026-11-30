package com.larpclient.module;

import com.larpclient.bb;
import com.larpclient.gw;
import com.larpclient.loader.ud;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.function.Supplier;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientChunkEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientChunkEvents.Unload;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderEvents;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderEvents.BeforeGizmos;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.network.protocol.game.ClientboundLightUpdatePacketData;

public final class d1 extends Module {
   private static  boolean p;
   private static Supplier<ud> r;
   private static Supplier<ud> X;
   private final z l = this.addSetting(new z("Opacity", "Opacity of detected chunk volumes", 140.0, 10.0, 255.0, 1.0));
   private final z J = this.addSetting(new z("Sensitivity", "Minimum nearby anomalous chunks required for a discovery", 1.0, 1.0, 5.0, 1.0));
   private final com.larpclient.module.q G = this.addSetting(new com.larpclient.module.q("HUD Notification", "Show a local discovery notification", true));
   private final com.larpclient.module.q s = this.addSetting(new com.larpclient.module.q("Sound Notification", "Play the source note-block chime on a discovery", true));
   private final com.larpclient.module.q S = this.addSetting(new com.larpclient.module.q("Chat Notifications", "Write discoveries to local chat", true));
   private final com.larpclient.module.q m = this.addSetting(new com.larpclient.module.q("Show Coords", "Include representative chunk-center coordinates in chat", true));
   private final com.larpclient.module.q V = this.addSetting(new com.larpclient.module.q("Show Tracers", "Draw camera-to-discovery lines", false));
   private final z f = this.addSetting(new z("Tracers Alpha", "Opacity of camera-to-discovery lines", 70.0, 0.0, 255.0, 1.0));
   private final f i = this.addSetting(new f("Highlight Color", "Detected chunk and tracer color; source blue by default", -14122241));
   private final ud w;
   private final d1.m j;
   private static d1 B;
   private static final int E = 4096;
   private static final long y = 16777216L;
   private static final int Y = 2048;
   private final ArrayDeque<d1.a> g;
   private final byte[][] e;
   private ClientLevel b;
   private long U;
   private boolean h;
   private static  String[] a;
   private static  String[] c;

   public d1() {
      super("Motion Scanner", "Looks for weird skylight patterns below sea level", Category.RENDER, -1);
      this.w = p ? null : new com.larpclient.loader.features.q8.v();
      this.j = new d1.m();
      this.g = new ArrayDeque<>();
      this.e = new byte[256][];
      B = this;
      this.f.N(this.V::getValue);
      this.m.N(this.S::getValue);
      this.J.h(var1 -> {
         int var10000 = vf.L;
         ud var3 = this.D();
         int var2 = var10000;
         ud var4 = var3;
         if (var2 == 0) {
            if (var3 == null) {
               return;
            }

            var4 = var3;
         }

         var4.sensitivityChanged();
      });
      ClientChunkEvents.CHUNK_UNLOAD.register((Unload)(var1, var2) -> {
         int var3 = vf.L;
         if (var1 == this.b) {
            this.M(var2.getPos().x(), var2.getPos().z());
         }

         ud var4 = this.D();
         ud var10000 = var4;
         if (var3 == 0) {
            if (var4 == null) {
               return;
            }

            var10000 = var4;
         }

         var10000.unload(var1, var2);
      });
      LevelRenderEvents.BEFORE_GIZMOS.register((BeforeGizmos)var1 -> this.f());
   }

   public List<p<?>> W() {
      return List.of(this.J);
   }

   public List<p<?>> Q() {
      return List.of(this.G, this.s, this.S, this.m);
   }

   public List<p<?>> v() {
      return List.of(this.l, this.i, this.V, this.f);
   }

   private void J(ClientLevel var1) {
      label16: {
         int var10000 = vf.L;
         this.P();
         int var2 = var10000;
         ud var3 = this.D();
         if (var2 == 0) {
            if (var3 == null) {
               break label16;
            }

            var3.reset(this.j, var1);
         }

         if (var2 == 0) {
            return;
         }
      }

      com.larpclient.bb.J(this.getName());
   }

   @Override
   public void onEnable() {
      this.J(getMc().level);
      gw.C(b(26420, 31649), "Motion Scanner active: explicit zeroed sky-light sections below Y 62, cluster threshold {}", this.J.getValue());
   }

   @Override
   public void onDisable() {
      Object[] var3;
      int var4;
      String var10000;
      String var10001;
      label14: {
         this.P();
         int var10002 = vf.L;
         ud var2 = this.D();
         int var1 = var10002;
         var10000 = "BaseFinding";
         var10001 = "Motion Scanner cleanup: {} tracked chunks";
         var3 = new Object[1];
         ud var10005 = var2;
         if (var1 == 0) {
            if (var2 == null) {
               var4 = 0;
               break label14;
            }

            var10005 = var2;
         }

         var4 = var10005.tracked();
      }

      var3[0] = var4;
      gw.a(var10000, var10001, var3);
      this.J(null);
   }

   public static void M(ClientLevel var0, int var1, int var2, ClientboundLightUpdatePacketData var3) {
      d1 var5 = B;
      int var4 = vf.L;
      d1 var10000 = var5;
      if (var4 == 0) {
         if (var5 == null) {
            return;
         }

         var10000 = var5;
      }

      if (var10000.isRuntimeActive() && var0 != null && var3 != null) {
         Minecraft var6 = getMc();
         Minecraft var8 = var6;
         if (var4 == 0) {
            if (!var6.isSameThread()) {
               return;
            }

            var8 = var6;
         }

         if (var4 == 0) {
            if (var8.level != var0) {
               return;
            }

            var8 = var6;
         }

         if (var4 == 0) {
            if (var8.player == null) {
               return;
            }

            var8 = var6;
         }

         if (!(var8.player.getY() < 0.0)) {
            ud var7 = var5.I();
            if (var4 == 0) {
               if (var7 == null) {
                  var5.z(var0, var1, var2, var3);
                  return;
               }

               var5.d(var7);
               var7.capture(var5.j, var0, var1, var2, var3.skyYMask(), var3.emptySkyYMask(), var3.skyUpdates());
            }
         }
      }
   }

   @Override
   public void onTick() {
      int var1 = vf.L;
      d1 var10000 = this;
      if (var1 == 0) {
         if (!this.isInGame()) {
            return;
         }

         var10000 = this;
      }

      ud var2 = var10000.I();
      if (var1 == 0) {
         if (var2 == null) {
            return;
         }

         this.d(var2);
         var2.tick(this.j);
      }
   }

   private void z(ClientLevel var1, int var2, int var3, ClientboundLightUpdatePacketData var4) {
      com.larpclient.module.d1 var10 = null;
      com.larpclient.module.d1 var11 = null;
      int var5 = vf.L;
      ClientLevel var10000 = var1;
      if (var5 == 0) {
         if (var1 != this.b) {
            this.P();
            this.b = var1;
         }

         var10000 = var1;
      }

      if (var10000.getChunkSource().getChunkNow(var2, var3) != null) {
         ArrayList var6 = new ArrayList();

         for (byte[] var8 : var4.skyUpdates()) {
            var6.add(var8 == null ? null : this.y(var8));
            if (var5 != 0) {
               break;
            }
         }

         d1.a var9 = new d1.a(var2, var3, (BitSet)var4.skyYMask().clone(), (BitSet)var4.emptySkyYMask().clone(), Collections.unmodifiableList(var6));
         this.g.addLast(var9);
         this.U = this.U + this.l(var9);

         do {
            label65: {
               label66: {
                  if (this.g.size() <= 4096) {
                     var10 = this;
                     if (var5 != 0 || var5 != 0) {
                        break label66;
                     }

                     if (this.U <= 16777216L) {
                        break;
                     }
                  }

                  var11 = this;
                  if (var5 != 0) {
                     break label65;
                  }

                  this.U = this.U - this.l(this.g.removeFirst());
                  var10 = this;
               }

               if (!var10.h) {
                  gw.b("BaseFinding", "Motion Scanner held {} light packets before the feature loaded; older chunks wait for a later light update", this.g.size());
               }

               var11 = this;
            }

            var11.h = true;
         } while (var5 == 0);
      }
   }

   private byte[] y(byte[] var1) {
      int var2 = vf.L;
      byte[] var10000 = var1;
      if (var2 == 0) {
         if (var1.length != 2048) {
            return (byte[])var1.clone();
         }

         var10000 = var1;
      }

      byte var3 = var10000[0];
      byte[] var4 = var1;
      int var5 = var4.length;
      int var6 = 0;

      while (true) {
         if (var6 < var5) {
            var10000 = var4;
            if (var2 != 0) {
               break;
            }

            byte var7 = var4[var6];
            if (var2 == 0) {
               if (var7 != var3) {
                  return (byte[])var1.clone();
               }

               var6++;
            }

            if (var2 == 0) {
               continue;
            }
         }

         if (var2 != 0) {
            return this.e[var3 & 0xFF];
         }

         var10000 = this.e[var3 & 0xFF];
         break;
      }

      if (var10000 == null) {
         this.e[var3 & 0xFF] = (byte[])var1.clone();
      }

      return this.e[var3 & 0xFF];
   }

   private long l(d1.a var1) {
      long var3 = 0L;
      int var2 = vf.L;

      for (byte[] var6 : var1.skyArrays()) {
         label39: {
            byte[] var10000 = var6;
            if (var2 == 0) {
               if (var6 == null) {
                  break label39;
               }

               var10000 = var6;
            }

            label25: {
               if (var2 == 0) {
                  if (var10000.length != 2048) {
                     break label25;
                  }

                  var10000 = this.e[var6[0] & 0xFF];
               }

               if (var10000 == var6) {
                  break label39;
               }
            }

            var3 += var6.length;
         }

         if (var2 != 0) {
            break;
         }
      }

      return var3;
   }

   private void d(ud var1) {
      int var2 = vf.L;
      d1 var10000 = this;
      if (var2 == 0) {
         if (this.g.isEmpty()) {
            return;
         }

         var10000 = this;
      }

      ClientLevel var3 = var10000.b;
      int var4 = this.g.size();
      if (var2 == 0) {
         if (var3 == getMc().level) {
            while (!this.g.isEmpty()) {
               if (var2 != 0) {
                  return;
               }

               d1.a var5 = this.g.removeFirst();
               var1.capture(this.j, var3, var5.x(), var5.z(), var5.skyMask(), var5.emptySkyMask(), var5.skyArrays());
               if (var2 != 0) {
                  break;
               }
            }
         }

         gw.a("BaseFinding", "Motion Scanner handed {} light packets held before the feature loaded", var4);
         this.P();
      }
   }

   private void M(int var1, int var2) {
      this.g.removeIf(var3 -> {
         int var4;
         int var10000;
         label30: {
            label33: {
               var4 = vf.L;
               var10000 = var3.x();
               if (var4 == 0) {
                  if (var10000 != var1) {
                     break label33;
                  }

                  var10000 = var3.z();
               }

               if (var4 != 0) {
                  break label30;
               }

               if (var10000 == var2) {
                  var10000 = 1;
                  break label30;
               }
            }

            var10000 = 0;
         }

         int var5 = var10000;
         var10000 = var5;
         if (var4 == 0) {
            if (var5 != 0) {
               this.U = this.U - this.l(var3);
            }

            var10000 = var5;
         }

         return (boolean)(var10000 != 0);
      });
   }

   private void P() {
      this.g.clear();
      this.U = 0L;
      this.b = null;
      this.h = false;
   }

   private void f() {
      int var1 = vf.L;
      d1 var10000 = this;
      if (var1 == 0) {
         if (!this.isRuntimeActive()) {
            return;
         }

         var10000 = this;
      }

      if (var1 == 0) {
         if (!var10000.isInGame()) {
            return;
         }

         var10000 = this;
      }

      ud var2 = var10000.I();
      ud var3 = var2;
      if (var1 == 0) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.draw(this.j);
   }

   @Override
   public String getStatus() {
      int var10000 = vf.L;
      ud var2 = this.D();
      int var1 = var10000;
      ud var3 = var2;
      if (var1 == 0) {
         if (var2 == null) {
            return 0 + " discoveries";
         }

         var3 = var2;
      }

      return var3.discoveries() + " discoveries";
   }

   private ud I() {
      int var1 = vf.L;
      ud var2;
      if (p) {
         var2 = r;
         if (var1 == 0) {
            if (r == null) {
               return null;
            }

            var2 = r.get();
         }

         var2 = var2;
      } else {
         var2 = this.w;
      }

      return var2;
   }

   private ud D() {
      int var1 = vf.L;
      ud var2;
      if (p) {
         var2 = X;
         if (var1 == 0) {
            if (X == null) {
               return null;
            }

            var2 = X.get();
         }

         var2 = var2;
      } else {
         var2 = this.w;
      }

      return var2;
   }

   public static void l(Supplier<ud> var0, Supplier<ud> var1) {
      if (!p) {
         throw new IllegalStateException("The streamed Motion Scanner host requires its bootstrap marker");
      }

      r = Objects.requireNonNull(var0);
      X = Objects.requireNonNull(var1);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }

   private record a(int x, int z, BitSet skyMask, BitSet emptySkyMask, List<byte[]> skyArrays) {
   }

   private final class m implements ud.e {
      @Override
      public int sensitivity() {
         return d1.this.J.getValue().intValue();
      }

      @Override
      public boolean hudNotification() {
         return d1.this.G.getValue();
      }

      @Override
      public boolean soundNotification() {
         return d1.this.s.getValue();
      }

      @Override
      public boolean chatNotifications() {
         return d1.this.S.getValue();
      }

      @Override
      public boolean showCoords() {
         return d1.this.m.getValue();
      }

      @Override
      public boolean showTracers() {
         return d1.this.V.getValue();
      }

      @Override
      public double tracerAlpha() {
         return d1.this.f.getValue();
      }

      @Override
      public int highlightColor() {
         return d1.this.i.getValue();
      }

      @Override
      public int opacity() {
         return d1.this.l.getValue().intValue();
      }

      @Override
      public void alert(String var1) {
         com.larpclient.bb.C(d1.this.getName(), var1);
      }

      @Override
      public void dismissAlerts() {
         com.larpclient.bb.J(d1.this.getName());
      }
   }
}
