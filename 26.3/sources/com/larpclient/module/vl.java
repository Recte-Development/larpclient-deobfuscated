package com.larpclient.module;

import com.larpclient.qm;
import com.larpclient.loader.nk;
import io.netty.channel.ChannelFutureListener;
import java.util.Objects;
import java.util.Set;
import java.util.function.Supplier;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderEvents;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderEvents.BeforeGizmos;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.gizmos.GizmoStyle;
import net.minecraft.gizmos.Gizmos;
import net.minecraft.network.Connection;
import net.minecraft.network.PacketListener;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.PacketUtils;
import net.minecraft.network.protocol.common.ClientboundCustomPayloadPacket;
import net.minecraft.network.protocol.common.ClientboundDisconnectPacket;
import net.minecraft.network.protocol.common.ClientboundKeepAlivePacket;
import net.minecraft.network.protocol.game.ClientboundChunkBatchFinishedPacket;
import net.minecraft.network.protocol.game.ClientboundChunkBatchStartPacket;
import net.minecraft.network.protocol.game.ClientboundDebugSamplePacket;
import net.minecraft.network.protocol.game.ClientboundLowDiskSpaceWarningPacket;
import net.minecraft.network.protocol.game.ClientboundPlayerCombatEndPacket;
import net.minecraft.network.protocol.game.ClientboundPlayerCombatEnterPacket;
import net.minecraft.network.protocol.ping.ClientboundPongResponsePacket;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.AABB;

public final class vl extends Module {
   private static vl M;
   private final i Q = this.addSetting(new i("Version", "Packet delay algorithm", "New", "Old", "New"));
   private final z H = this.addSetting(new z("Range Min", "Lower bound of the box distance to the target", 1.0, 0.0, 10.0, 0.1));
   private final z h = this.addSetting(new z("Range Max", "Upper bound of the box distance to the target", 3.0, 0.0, 10.0, 0.1));
   private final z j = this.addSetting(new z("Delay Min", "Shortest hold window in milliseconds", 280.0, 0.0, 2000.0, 1.0));
   private final z C = this.addSetting(new z("Delay Max", "Longest hold window in milliseconds", 480.0, 0.0, 2000.0, 1.0));
   private final z t = this.addSetting(new z("Next Backtrack Delay Min", "Shortest wait before the next window in milliseconds", 0.0, 0.0, 2000.0, 1.0));
   private final z n = this.addSetting(new z("Next Backtrack Delay Max", "Longest wait before the next window in milliseconds", 10.0, 0.0, 2000.0, 1.0));
   private final z K;
   private final z J;
   private final com.larpclient.module.q R;
   private final z e;
   private final i V;
   private final z D;
   private final com.larpclient.module.q w;
   private final z P;
   final i x;
   final f o;
   final f F;
   final com.larpclient.module.q v;
   final com.larpclient.module.q E;
   final com.larpclient.module.q l;
   private final com.larpclient.module.q a;
   private final z f;
   private final z i;
   private final z Y;
   private final com.larpclient.module.q b;
   final nk.m X;
   private static  boolean z;
   private static Supplier<nk> s;
   private static Supplier<nk> p;
   nk L;
   private nk T;
   private volatile int S;
   private static  String[] c;
   private static  String[] d;

   public vl() {
      com.larpclient.module.p[] var12 = null;
      com.larpclient.module.p[] var13 = null;
      super("Backtrack", "Keeps players at an older position for a moment so you can still hit them", Category.COMBAT, -1);
      boolean var10000 = v4.d;
      this.K = this.addSetting(new z("Tracking Buffer", "Keep windows available after the target leaves range, in milliseconds", 500.0, 0.0, 2000.0, 1.0));
      this.J = this.addSetting(new z("Chance", "Chance that an attack allows windows, in percent", 50.0, 0.0, 100.0, 1.0));
      this.R = this.addSetting(new com.larpclient.module.q("Pause On Hurt Time", "Skip windows while the target is hurt", false));
      boolean var1 = var10000;
      this.e = this.addSetting(new z("Hurt Time", "Target hurt time that pauses windows", 3.0, 0.0, 10.0, 1.0));
      this.V = this.addSetting(new i("Target Mode", "Use the attacked entity or the nearest one in range", "Attack", "Attack", "Range"));
      this.D = this.addSetting(new z("Time Since Last Attack", "How long an attack keeps windows available, in milliseconds", 1000.0, 0.0, 5000.0, 1.0));
      this.w = this.addSetting(new com.larpclient.module.q("Release Out Of Reach", "Release held packets as soon as the target's server position is too far to hit", true));
      this.P = this.addSetting(new z("Release Distance", "Server position distance from your eyes that releases held packets. Vanilla ignores hits past 6", 6.0, 1.0, 10.0, 0.1));
      this.x = this.addSetting(new i("ESP", "Draw the target's server position", "Box", "Box", "Wireframe", "Fill", "None"));
      this.o = this.addSetting(new f("Color", "Server position box color", -1));
      if (!var1) {
         this.F = this.addSetting(new f("Gradient", "Second ESP color, blended toward the top", -6862849));
         this.v = this.addSetting(new com.larpclient.module.q("Ghost Model", "Draw a hologram of the target at its server position", true));
         this.E = this.addSetting(new com.larpclient.module.q("Tether", "Link the displayed target to its server position", true));
         this.l = this.addSetting(new com.larpclient.module.q("Bloom", "Glow pass for the ESP", true));
         this.a = this.addSetting(new com.larpclient.module.q("Through Walls", "Keep a faint outline visible behind blocks", true));
         this.f = this.addSetting(new z("New Range Min", "Lower bound of the distance to the target player", 0.0, 0.0, 10.0, 0.01));
         this.i = this.addSetting(new z("New Range Max", "Upper bound of the distance to the target player", 10.0, 0.0, 10.0, 0.01));
         this.Y = this.addSetting(new z("New Delay", "How long each held update waits, in milliseconds", 15000.0, 0.0, 15000.0, 1.0));
         this.b = this.addSetting(new com.larpclient.module.q("Only Attack", "Release held updates when the target moves closer", true));
         this.X = new nk.m(
            this,
            this.Q,
            this.H,
            this.h,
            this.j,
            this.C,
            this.t,
            this.n,
            this.K,
            this.J,
            this.R,
            this.e,
            this.V,
            this.D,
            this.w,
            this.P,
            this.f,
            this.i,
            this.Y,
            this.b
         );
         M = this;
         if (!z) {
            this.L = new com.larpclient.loader.features.q2.c();
         }

         this.H.P(this.h).R("Range");
         this.j.P(this.C).R("Delay");
         this.t.P(this.n).R("Next Backtrack Delay");
         this.f.P(this.i).R("New Range");
         this.K.P("ms");
         this.J.P("%");
         this.e.P("");
         this.D.P("ms").R("Last Attack Time To Work");
         this.Y.P("ms");
      }

      p[] var2 = new p[]{this.H, this.h, this.j, this.C, this.t, this.n, this.K, this.J, this.R, this.V, this.D};
      int var3 = var2.length;
      int var4 = 0;

      while (true) {
         if (var4 < var3) {
            var12 = var2;
            if (var1) {
               break;
            }

            p var5 = var2[var4];
            var5.N(() -> this.Q.b("Old"));
            var4++;
            if (!var1) {
               continue;
            }

            Module.Z = !Module.Z;
         }

         this.e.N(() -> {
            boolean var1x = v4.d;
            Object var10000x = this.Q;
            if (!var1x) {
               if (!this.Q.b("Old")) {
                  return false;
               }

               var10000x = this.R.getValue();
            }

            boolean var2x = (Boolean)var10000x;
            return var1x ? var2x : var2x;
         });
         this.P.N(this.w::getValue);
         var2 = new p[]{this.o, this.F, this.v, this.E, this.l, this.a};
         var12 = var2;
         break;
      }

      var3 = var12.length;
      var4 = 0;

      while (true) {
         if (var4 < var3) {
            var13 = var2;
            if (var1) {
               break;
            }

            p var10 = var2[var4];
            var10.N(() -> {
               boolean var1x = v4.d;
               boolean var10000x = this.x.b("None");
               if (!var1x) {
                  var10000x = !var10000x;
               }

               return var10000x;
            });
            var4++;
            if (!var1) {
               continue;
            }
         }

         var2 = new p[]{this.f, this.i, this.Y, this.b};
         var13 = var2;
         break;
      }

      var3 = var13.length;
      var4 = 0;

      while (true) {
         if (var4 < var3) {
            p var11 = var2[var4];
            if (var1) {
               break;
            }

            var11.N(() -> this.Q.b("New"));
            var4++;
            if (!var1) {
               continue;
            }
         }

         LevelRenderEvents.BEFORE_GIZMOS.register((BeforeGizmos)var1x -> this.J());
         break;
      }
   }

   @Override
   public Set<y> getNetworkImpacts() {
      return Set.of(y.U);
   }

   @Override
   public String getStatus() {
      net.minecraft.world.entity.Entity var6 = null;
      boolean var1 = v4.d;
      vl var10000 = this;
      if (!var1) {
         if (!this.isRuntimeActive()) {
            return "Inactive";
         }

         var10000 = this;
      }

      nk var2;
      label36: {
         var2 = var10000.f();
         nk var5 = var2;
         if (!var1) {
            if (var2 == null) {
               var6 = null;
               break label36;
            }

            var5 = var2;
         }

         var6 = var5.target();
      }

      Entity var3 = var6;
      if (var3 == null) {
         return "Waiting for target";
      }

      int var4 = var2.held();
      String var7 = var3.getName().getString();
      int var10001 = var4;
      if (!var1) {
         if (var4 <= 0) {
            return "Tracking " + var7 + "";
         }

         var10001 = var4;
      }

      return "Tracking " + var7 + " · " + var10001 + " held";
   }

   @Override
   public void onEnable() {
      boolean var1 = v4.d;
      nk var2 = this.f();
      if (!var1) {
         if (var2 != null) {
            var2.enable(this.X);
         }

         this.T = var2;
         qm.f(this);
         this.O();
      }
   }

   @Override
   public void onDisable() {
      boolean var10000 = v4.d;
      this.S = 0;
      boolean var1 = var10000;
      nk var2 = this.f();
      if (!var1) {
         if (var2 != null) {
            var2.disable(this.X);
         }

         qm.f(this);
      }
   }

   private void O() {
      int var10001;
      boolean var10000 = v4.d;
      nk var2 = this.f();
      boolean var1 = var10000;
      var10001 = (this.isRuntimeActive() ? 1 : 0);
      label22:
      if (!var1) {
         label19:
         if (var10001 != 0) {
            nk var3 = var2;
            if (!var1) {
               if (var2 == null) {
                  break label19;
               }

               var3 = var2;
            }

            var10001 = var3.routing(this.X);
            break label22;
         }

         var10001 = 0;
      }

      this.S = var10001;
   }

   public static void a(Packet<?> var0, PacketListener var1) {
      Packet<?> var10 = null;
      net.minecraft.network.PacketListener var7 = null;
      vl var3 = M;
      boolean var2 = v4.d;
      vl var10000 = var3;
      if (!var2) {
         if (var3 == null) {
            return;
         }

         var10000 = var3;
      }

      label77: {
         int var6 = var10000.S;
         if (!var2) {
            if (var10000.S == 0) {
               return;
            }

            var7 = var1;
            if (var2) {
               break label77;
            }

            var6 = (var1 instanceof ClientPacketListener ? 1 : 0);
         }

         if (var6 == 0) {
            return;
         }

         var7 = var1;
      }

      ClientPacketListener var4 = (ClientPacketListener)var7;
      if (!var2) {
         Minecraft var5 = getMc();
         Minecraft var8 = var5;
         if (!var2) {
            if (var5 == null) {
               return;
            }

            var8 = var5;
         }

         int var9 = (var8.isSameThread() ? 1 : 0);
         if (!var2) {
            if (var9 != 0) {
               return;
            }

            var9 = var3.S;
         }

         label44: {
            label43: {
               if (!var2) {
                  if (var9 == 1) {
                     if (!X(var0)) {
                        return;
                     }
                     break label43;
                  }

                  var10 = var0;
                  if (var2) {
                     break label44;
                  }

                  var9 = (var0 instanceof ClientboundDisconnectPacket ? 1 : 0);
               }

               if (var9 == 0) {
                  return;
               }
            }

            var10 = var0;
         }

         PacketUtils.ensureRunningOnSameThread(var10, var4, var5.packetProcessor());
      }
   }

   static boolean X(Packet<?> var0) {
      boolean var1 = v4.d;
      boolean var10000 = var0 instanceof ClientboundKeepAlivePacket;
      if (!var1) {
         if (!var10000) {
            var10000 = var0 instanceof ClientboundDisconnectPacket;
            if (var1) {
               return var10000;
            }

            if (!var10000) {
               var10000 = var0 instanceof ClientboundCustomPayloadPacket;
               if (var1) {
                  return var10000;
               }

               if (!var10000) {
                  var10000 = var0 instanceof ClientboundChunkBatchStartPacket;
                  if (var1) {
                     return var10000;
                  }

                  if (!var10000) {
                     var10000 = var0 instanceof ClientboundChunkBatchFinishedPacket;
                     if (var1) {
                        return var10000;
                     }

                     if (!var10000) {
                        var10000 = var0 instanceof ClientboundDebugSamplePacket;
                        if (var1) {
                           return var10000;
                        }

                        if (!var10000) {
                           var10000 = var0 instanceof ClientboundLowDiskSpaceWarningPacket;
                           if (var1) {
                              return var10000;
                           }

                           if (!var10000) {
                              var10000 = var0 instanceof ClientboundPlayerCombatEnterPacket;
                              if (var1) {
                                 return var10000;
                              }

                              if (!var10000) {
                                 var10000 = var0 instanceof ClientboundPlayerCombatEndPacket;
                                 if (var1) {
                                    return var10000;
                                 }

                                 if (!var10000) {
                                    var10000 = var0 instanceof ClientboundPongResponsePacket;
                                    if (var1) {
                                       return var10000;
                                    }

                                    if (!var10000) {
                                       return false;
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }
         }

         var10000 = true;
      }

      return var10000;
   }

   public static boolean o() {
      boolean var0;
      nk var3;
      label33: {
         vl var1 = M;
         var0 = v4.d;
         vl var10000 = var1;
         if (!var0) {
            if (var1 == null) {
               var3 = null;
               break label33;
            }

            var10000 = var1;
         }

         var3 = var10000.f();
      }

      nk var2 = var3;
      var3 = var2;
      if (!var0) {
         if (var2 == null) {
            return false;
         }

         var3 = var2;
      }

      boolean var5 = var3.holding();
      return var0 ? var5 : var5;
   }

   public static boolean O$Z() {
      boolean var0;
      nk var3;
      label33: {
         vl var1 = M;
         var0 = v4.d;
         vl var10000 = var1;
         if (!var0) {
            if (var1 == null) {
               var3 = null;
               break label33;
            }

            var10000 = var1;
         }

         var3 = var10000.f();
      }

      nk var2 = var3;
      var3 = var2;
      if (!var0) {
         if (var2 == null) {
            return false;
         }

         var3 = var2;
      }

      boolean var5 = var3.replaying();
      return var0 ? var5 : var5;
   }

   public static boolean c(Packet<?> param0, PacketListener param1, Runnable param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.IndexOutOfBoundsException: Index 0 out of bounds for length 0
      //   at java.base/jdk.internal.util.Preconditions.outOfBounds(Preconditions.java:100)
      //   at java.base/jdk.internal.util.Preconditions.outOfBoundsCheckIndex(Preconditions.java:106)
      //   at java.base/jdk.internal.util.Preconditions.checkIndex(Preconditions.java:302)
      //   at java.base/java.util.Objects.checkIndex(Objects.java:385)
      //   at java.base/java.util.ArrayList.remove(ArrayList.java:551)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.removeExceptionInstructionsEx(FinallyProcessor.java:1058)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.insertSemaphore(FinallyProcessor.java:351)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.iterateGraph(FinallyProcessor.java:98)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:185)
      //
      // Bytecode:
      // 00: getstatic com/larpclient/module/v4.d Z
      // 03: getstatic com/larpclient/module/vl.M Lcom/larpclient/module/vl;
      // 06: astore 4
      // 08: invokestatic com/larpclient/module/vl.getMc ()Lnet/minecraft/client/Minecraft;
      // 0b: astore 5
      // 0d: istore 3
      // 0e: aload 4
      // 10: ifnull 54
      // 13: invokestatic com/larpclient/module/vl.O ()Z
      // 16: iload 3
      // 17: ifne 55
      // 1a: ifne 54
      // 1d: aload 5
      // 1f: invokevirtual net/minecraft/client/Minecraft.isSameThread ()Z
      // 22: iload 3
      // 23: ifne 55
      // 26: ifeq 54
      // 29: aload 0
      // 2a: instanceof net/minecraft/network/protocol/game/ClientboundBundlePacket
      // 2d: iload 3
      // 2e: ifne 55
      // 31: ifne 54
      // 34: aload 1
      // 35: instanceof net/minecraft/client/multiplayer/ClientPacketListener
      // 38: iload 3
      // 39: ifne 55
      // 3c: ifeq 54
      // 3f: aload 1
      // 40: aload 5
      // 42: invokevirtual net/minecraft/client/Minecraft.getConnection ()Lnet/minecraft/client/multiplayer/ClientPacketListener;
      // 45: if_acmpne 54
      // 48: aload 4
      // 4a: iload 3
      // 4b: ifne 58
      // 4e: invokevirtual com/larpclient/module/vl.isRuntimeActive ()Z
      // 51: ifne 56
      // 54: bipush 0
      // 55: ireturn
      // 56: aload 4
      // 58: invokevirtual com/larpclient/module/vl.t ()Lcom/larpclient/loader/nk;
      // 5b: astore 6
      // 5d: aload 6
      // 5f: iload 3
      // 60: ifne 68
      // 63: ifnull 7f
      // 66: aload 6
      // 68: aload 4
      // 6a: getfield com/larpclient/module/vl.X Lcom/larpclient/loader/nk$m;
      // 6d: aload 0
      // 6e: aload 2
      // 6f: invokeinterface com/larpclient/loader/nk.receive (Lcom/larpclient/loader/nk$m;Lnet/minecraft/network/protocol/Packet;Ljava/lang/Runnable;)Z 4
      // 74: iload 3
      // 75: ifne 7c
      // 78: ifeq 7f
      // 7b: bipush 1
      // 7c: goto 80
      // 7f: bipush 0
      // 80: istore 7
      // 82: aload 4
      // 84: invokevirtual com/larpclient/module/vl.O ()V
      // 87: iload 7
      // 89: ireturn
      // 8a: astore 8
      // 8c: aload 4
      // 8e: invokevirtual com/larpclient/module/vl.O ()V
      // 91: aload 8
      // 93: athrow
      // try (38 -> 58): 62 null
      // try (62 -> 63): 62 null
   }

   public static boolean o(Connection var0, Packet<?> var1, ChannelFutureListener var2, boolean var3) {
      vl var5 = M;
      boolean var4 = v4.d;
      Minecraft var6 = getMc();
      if (var5 != null) {
         boolean var10000 = O$Z();
         if (var4) {
            return var10000;
         }

         if (!var10000) {
            Minecraft var8 = var6;
            if (!var4) {
               if (var6 == null) {
                  return false;
               }

               var8 = var6;
            }

            var10000 = var8.isSameThread();
            if (var4) {
               return var10000;
            }

            if (var10000) {
               var10000 = var5.isRuntimeActive();
               if (var4) {
                  return var10000;
               }

               if (var10000) {
                  Minecraft var9 = var6;
                  if (!var4) {
                     if (var6.player == null) {
                        return false;
                     }

                     var9 = var6;
                  }

                  label86: {
                     if (!var4) {
                        if (var9.level == null) {
                           return false;
                        }

                        var9 = var6;
                        if (var4) {
                           break label86;
                        }
                     }

                     if (var9.getConnection() == null) {
                        return false;
                     }

                     var9 = var6;
                  }

                  var10000 = var9.isLocalServer();
                  if (var4) {
                     return var10000;
                  }

                  if (!var10000 && var0 == var6.getConnection().getConnection()) {
                     nk var7 = var5.t$nk();
                     nk var10 = var7;
                     if (!var4) {
                        if (var7 == null) {
                           return false;
                        }

                        var10 = var7;
                     }

                     var10000 = var10.holdOutgoing(var5.X, var0, var1, var2, var3);
                     if (var4) {
                        return var10000;
                     }

                     if (var10000) {
                        return true;
                     }

                     return false;
                  }
               }
            }
         }
      }

      return false;
   }

   public static boolean t() {
      boolean var0;
      nk var3;
      label33: {
         vl var1 = M;
         var0 = v4.d;
         vl var10000 = var1;
         if (!var0) {
            if (var1 == null) {
               var3 = null;
               break label33;
            }

            var10000 = var1;
         }

         var3 = var10000.f();
      }

      nk var2 = var3;
      var3 = var2;
      if (!var0) {
         if (var2 == null) {
            return false;
         }

         var3 = var2;
      }

      boolean var5 = var3.releasingPongs();
      return var0 ? var5 : var5;
   }

   public static void I(Entity param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.IndexOutOfBoundsException: Index 0 out of bounds for length 0
      //   at java.base/jdk.internal.util.Preconditions.outOfBounds(Preconditions.java:100)
      //   at java.base/jdk.internal.util.Preconditions.outOfBoundsCheckIndex(Preconditions.java:106)
      //   at java.base/jdk.internal.util.Preconditions.checkIndex(Preconditions.java:302)
      //   at java.base/java.util.Objects.checkIndex(Objects.java:385)
      //   at java.base/java.util.ArrayList.remove(ArrayList.java:551)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.removeExceptionInstructionsEx(FinallyProcessor.java:1058)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.insertSemaphore(FinallyProcessor.java:351)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.iterateGraph(FinallyProcessor.java:98)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:185)
      //
      // Bytecode:
      // 00: getstatic com/larpclient/module/v4.d Z
      // 03: getstatic com/larpclient/module/vl.M Lcom/larpclient/module/vl;
      // 06: astore 2
      // 07: istore 1
      // 08: aload 2
      // 09: ifnull 26
      // 0c: aload 0
      // 0d: ifnull 26
      // 10: aload 2
      // 11: iload 1
      // 12: ifne 1c
      // 15: invokevirtual com/larpclient/module/vl.isRuntimeActive ()Z
      // 18: ifeq 26
      // 1b: aload 2
      // 1c: iload 1
      // 1d: ifne 28
      // 20: invokevirtual com/larpclient/module/vl.isInGame ()Z
      // 23: ifne 27
      // 26: return
      // 27: aload 2
      // 28: invokevirtual com/larpclient/module/vl.t ()Lcom/larpclient/loader/nk;
      // 2b: astore 3
      // 2c: iload 1
      // 2d: ifne 43
      // 30: aload 3
      // 31: ifnull 3f
      // 34: aload 3
      // 35: aload 2
      // 36: getfield com/larpclient/module/vl.X Lcom/larpclient/loader/nk$m;
      // 39: aload 0
      // 3a: invokeinterface com/larpclient/loader/nk.attacked (Lcom/larpclient/loader/nk$m;Lnet/minecraft/world/entity/Entity;)V 3
      // 3f: aload 2
      // 40: invokevirtual com/larpclient/module/vl.O ()V
      // 43: goto 4f
      // 46: astore 4
      // 48: aload 2
      // 49: invokevirtual com/larpclient/module/vl.O ()V
      // 4c: aload 4
      // 4e: athrow
      // 4f: return
      // try (19 -> 31): 34 null
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void onTick() {
      boolean var1 = v4.d;
      boolean var5 = false /* VF: Semaphore variable */;

      try {
         var5 = true;
         nk var2 = this.t$nk();
         if (var1) {
            var5 = false;
            return;
         }

         if (var2 != null) {
            var2.tick(this.X);
            var5 = false;
         } else {
            var5 = false;
         }
      } finally {
         if (var5) {
            this.O();
         }
      }

      this.O();
   }

   private nk t$nk() {
      boolean var1 = v4.d;
      if (!z) {
         return this.p();
      }

      nk var3;
      label31: {
         var3 = s;
         if (!var1) {
            if (s == null) {
               var3 = null;
               break label31;
            }

            var3 = s.get();
         }

         var3 = var3;
      }

      nk var2 = var3;
      var3 = var2;
      if (!var1) {
         if (var2 != null) {
            if (var1) {
               return var2;
            }

            if (var2 != this.T) {
               this.T = var2;
               var2.enable(this.X);
            }
         }

         var3 = var2;
      }

      return var3;
   }

   private nk f() {
      boolean var1 = v4.d;
      nk var2;
      if (z) {
         var2 = p;
         if (!var1) {
            if (p == null) {
               return null;
            }

            var2 = p.get();
         }

         var2 = var2;
      } else {
         var2 = this.p();
      }

      return var2;
   }

   private nk p() {
      boolean var1 = v4.d;
      vl var10000 = this;
      if (!var1) {
         if (this.L == null) {
            this.L = new com.larpclient.loader.features.q2.c();
         }

         var10000 = this;
      }

      return var10000.L;
   }

   public static void d(Supplier<nk> var0, Supplier<nk> var1) {
      if (!z) {
         throw new IllegalStateException("The streamed Backtrack host requires its bootstrap marker");
      }

      s = Objects.requireNonNull(var0);
      p = Objects.requireNonNull(var1);
   }

   private void J() {
      com.larpclient.module.vl var23 = null;
      int var25 = 0;
      boolean var1;
      nk var2;
      Entity var13;
      label123: {
         boolean var10000 = v4.d;
         var2 = this.f();
         var1 = var10000;
         nk var12 = var2;
         if (!var1) {
            if (var2 == null) {
               var13 = null;
               break label123;
            }

            var12 = var2;
         }

         var13 = var12.target();
      }

      Entity var3 = var13;
      vl var14 = this;
      if (!var1) {
         if (!this.isRuntimeActive()) {
            return;
         }

         var14 = this;
      }

      if (var14.isInGame() && var3 != null) {
         boolean var15 = this.x.b("None");
         if (!var1) {
            if (var15) {
               return;
            }

            var15 = qm.e();
         }

         boolean var4 = var15;
         AABB var5 = var4 ? qm.H(this, var3) : null;
         AABB var16 = var5;
         if (!var1) {
            var16 = var5 != null ? var5 : var2.serverBox(this.X);
         }

         AABB var6 = var16;
         Object var17 = var6;
         if (!var1) {
            if (var6 == null) {
               return;
            }

            var17 = this.o.getValue();
         }

         int var7;
         label128: {
            var7 = (Integer)var17 & 16777215;
            int var18 = (var4 ? 1 : 0);
            if (!var1) {
               if (!var4) {
                  label92: {
                     var18 = (this.x.b("Fill") ? 1 : 0);
                     if (!var1) {
                        if (var18 != 0) {
                           var18 = 0;
                           break label92;
                        }

                        var18 = -520093696;
                     }

                     var18 |= var7;
                  }

                  int var8;
                  label86: {
                     var8 = var18;
                     var18 = (this.x.b("Wireframe") ? 1 : 0);
                     if (!var1) {
                        if (var18 != 0) {
                           var18 = 0;
                           break label86;
                        }

                        var18 = 754974720;
                     }

                     var18 |= var7;
                  }

                  int var9 = var18;
                  Gizmos.cuboid(var6, GizmoStyle.strokeAndFill(var8, 1.0F, var9)).setAlwaysOnTop();
                  if (!var1) {
                     return;
                  }
               }

               var23 = this;
               if (var1) {
                  break label128;
               }

               var18 = this.a.getValue();
            }

            if (!(var18 != 0)) {
               return;
            }

            var23 = this;
         }

         label71: {
            int var24 = (var23.x.b("Fill") ? 1 : 0);
            if (!var1) {
               if (var24 != 0) {
                  var25 = 0;
                  break label71;
               }

               var24 = 1174405120;
            }

            var25 = var24 | var7;
         }

         int var10 = var25;
         byte var26 = (byte)(this.x.b("Fill") ? 1 : 0);
         if (!var1) {
            var26 = (byte)(var26 != 0 ? 503316480 | var7 : 0);
         }

         byte var11 = var26;
         Gizmos.cuboid(var6, GizmoStyle.strokeAndFill(var10, 1.0F, var11)).setAlwaysOnTop();
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }
}
