package com.larpclient.loader.features.q8;

import com.larpclient.gw;
import com.larpclient.loader.ne;
import com.larpclient.module.x1;
import com.mojang.authlib.GameProfile;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.function.Supplier;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.player.RemotePlayer;
import net.minecraft.util.Mth;
import net.minecraft.util.Util;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.player.PlayerSkin;
import net.minecraft.world.phys.Vec3;

public final class jh implements ne {
   private static  UUID[] g;
   private static  int[] V;
   private static final long H = 600000000L;
   private static final byte D = 127;
   private static final double K = 12.0;
   private static final double I = 0.35;
   private final jh.y[] Y = new jh.y[]{new jh.y(0), new jh.y(1)};
   private com.larpclient.loader.ne.v d;
   private float c;
   private boolean X;
   private static  String[] a;
   private static  String[] b;

   private static Minecraft l() {
      return Minecraft.getInstance();
   }

   public String status(com.larpclient.loader.ne.v var1) {
      java.lang.String var7 = null;
      int var2 = __$h.e;
      jh var10000 = this;
      if (var2 == 0) {
         if (this.X) {
            return "Dancing";
         }

         var10000 = this;
      }

      jh.y[] var3 = var10000.Y;
      int var4 = var3.length;
      int var5 = 0;

      while (true) {
         if (var5 < var4) {
            jh.y var6 = var3[var5];
            if (var2 == 0) {
               var7 = var6.c;
               if (var2 != 0) {
                  break;
               }

               if (!var6.c.isEmpty()) {
                  return var6.c;
               }

               var5++;
            }

            if (var2 == 0) {
               continue;
            }
         }

         var7 = var1.behavior();
         break;
      }

      return var7;
   }

   public boolean isFriend(String var1) {
      jh.y[] var3 = this.Y;
      int var2 = __$h.e;
      int var4 = var3.length;
      int var5 = 0;

      boolean var10000;
      while (true) {
         if (var5 < var4) {
            jh.y var6 = var3[var5];
            if (var2 == 0) {
               if (var6.U != null) {
                  var10000 = var6.U.getGameProfile().name().equals(var1);
                  if (var2 != 0) {
                     break;
                  }

                  if (var10000) {
                     var10000 = true;
                     break;
                  }
               }

               var5++;
            }

            if (var2 == 0) {
               continue;
            }
         }

         return false;
      }

      return var10000;
   }

   public boolean owns(Object var1) {
      jh.y[] var3 = this.Y;
      int var4 = var3.length;
      int var2 = __$h.e;
      int var5 = 0;

      while (var5 < var4) {
         jh.y var6 = var3[var5];
         if (var2 == 0) {
            if (var6.U != null && var6.U == var1) {
               return true;
            }

            var5++;
         }

         if (var2 != 0) {
            break;
         }
      }

      return false;
   }

   public void spawn(LocalPlayer var1, com.larpclient.loader.ne.v var2) {
      this.d = var2;
      this.c = var1.getYRot();
      this.X = false;
      jh.y[] var4 = this.Y;
      int var5 = var4.length;
      int var6 = 0;
      int var3 = __$h.e;

      while (true) {
         if (var6 < var5) {
            jh.y var7 = var4[var6];
            var7.C(var1);
            var7.w = var7.o();
            var7.N = System.nanoTime() - 600000000L;
            if (var3 != 0) {
               break;
            }

            var6++;
            if (var3 == 0) {
               continue;
            }
         }

         gw.a("FakeFriends", "Spawned {} and {} ({}, spacing {})", new Object[]{var2.name(0), var2.name(1), var2.behavior(), var2.spacing()});
         break;
      }
   }

   public void remove() {
      jh.y[] var2 = this.Y;
      int var3 = var2.length;
      int var4 = 0;
      int var1 = __$h.e;

      while (true) {
         if (var4 < var3) {
            jh.y var5 = var2[var4];
            if (var1 != 0) {
               break;
            }

            var5.i();
            var4++;
            if (var1 == 0) {
               continue;
            }
         }

         this.X = false;
         gw.a("FakeFriends", "Removed", new Object[0]);
         break;
      }
   }

   public void rename(int var1, LocalPlayer var2, com.larpclient.loader.ne.v var3) {
      this.d = var3;
      this.Y[var1].b(var2);
   }

   public void tick(LocalPlayer var1, ClientLevel var2, com.larpclient.loader.ne.v var3) {
      int var13 = 0;
      jh.y var15 = null;
      jh.y var16 = null;
      int var10000 = __$h.e;
      this.d = var3;
      int var4 = var10000;
      if (var1 != null && var2 != null) {
         x1 var5;
         label102: {
            var5 = x1.h();
            label101:
            if (var3.copyEmotes()) {
               x1 var12 = var5;
               if (var4 == 0) {
                  if (var5 == null) {
                     break label101;
                  }

                  var12 = var5;
               }

               if (var4 == 0) {
                  if (!var12.isRuntimeActive()) {
                     break label101;
                  }

                  var12 = var5;
               }

               var13 = (var12.k() ? 1 : 0);
               if (var4 != 0) {
                  break label102;
               }

               if (var13 != 0) {
                  var13 = 1;
                  break label102;
               }
            }

            var13 = 0;
         }

         byte var6 = var13;
         byte var14 = var6;
         if (var4 == 0) {
            if (var6 != (byte)(this.X ? 1 : 0)) {
               this.X = (var6 != 0);
               gw.a("FakeFriends", var6 != 0 ? "Dancing along with {}" : "Emote over, back to {}", new Object[]{var6 != 0 ? var5.J() : var3.behavior()});
            }

            double var17;
            var14 = (byte)((var17 = var1.getDeltaMovement().horizontalDistanceSqr() - 0.001) == 0.0 ? 0 : (var17 < 0.0 ? -1 : 1));
         }

         if (var4 == 0) {
            var14 = (byte)(var14 > 0 ? 1 : 0);
         }

         byte var7 = var14;
         this.c = Mth.rotLerp(var7 != 0 ? 0.25F : 0.08F, this.c, var1.getYRot());

         for (jh.y var11 : this.Y) {
            label81: {
               label80: {
                  label79: {
                     if (var4 == 0) {
                        if (var11.U != null) {
                           var15 = var11;
                           if (var4 != 0) {
                              break label79;
                           }

                           if (!var11.U.isRemoved()) {
                              var16 = var11;
                              if (var4 != 0) {
                                 break label81;
                              }

                              if (var11.U.level() == var2) {
                                 break label80;
                              }
                           }
                        }

                        gw.a("FakeFriends", "Respawning {} in the current level", new Object[]{var3.name(var11.h)});
                     }

                     var15 = var11;
                  }

                  var15.C(var1);
               }

               var11.Z(var1);
               var16 = var11;
            }

            var16.Z();
            if (var4 != 0) {
               break;
            }
         }
      }
   }

   private boolean z() {
      return this.d.behavior().equalsIgnoreCase("Follow");
   }

   private Vec3 T(LocalPlayer var1, int var2) {
      int var3 = __$h.e;
      int var10000 = var2;
      if (var3 == 0) {
         var10000 = var2 == 0 ? 1 : -1;
      }

      double var4 = var10000 * this.d.spacing();
      float var6 = this.c * (float) (Math.PI / 180.0);
      double var7 = Mth.cos(var6);
      double var9 = Mth.sin(var6);
      double var11 = -Mth.sin(var6);
      double var13 = Mth.cos(var6);
      Vec3 var15 = new Vec3(var1.getX() + var7 * var4 - var11 * 0.35, var1.getY(), var1.getZ() + var9 * var4 - var13 * 0.35);
      Vec3 var16 = e.Z(var1, var15);
      Vec3 var20 = var16;
      if (var3 == 0) {
         if (var16 == null) {
            double var17 = 0.35 + this.d.spacing() * (var2 + 1);
            Vec3 var19 = e.Z(var1, new Vec3(var1.getX() - var11 * var17, var1.getY(), var1.getZ() - var13 * var17));
            Vec3 var21 = var19;
            if (var3 == 0) {
               var21 = var19 != null ? var19 : var15;
            }

            return var21;
         }

         var20 = var16;
      }

      return var20;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   private final class y {
      final int h;
      jh.y.q U;
      float I;
      boolean M;
      Supplier<PlayerSkin> s;
      String w = "";
      String t = "";
      String c = "";
      long N;
      long V;
      private static  String[] a;
      private static  String[] b;

      y(int var2) {
         this.h = var2;
      }

      String A() {
         return jh.this.d.name(this.h);
      }

      void C(LocalPlayer var1) {
         label18: {
            int var2 = __$h.e;
            jh.y var10000 = this;
            if (var2 == 0) {
               if (this.U == null) {
                  break label18;
               }

               var10000 = this;
            }

            var10000.U.discard();
         }

         ClientLevel var3 = jh.l().level;
         jh.y.q var4 = new jh.y.q(var3, new GameProfile(jh.g[this.h], this.A()));
         var4.setId(jh.V[this.h]);
         Vec3 var5 = jh.this.T(var1, this.h);
         float var6 = jh.this.z() ? var1.getYRot() : var1.getYRot() + 180.0F;
         var4.snapTo(var5.x, var5.y, var5.z, var6, 0.0F);
         var4.setYHeadRot(var6);
         var4.setYBodyRot(var6);
         this.U = var4;
         this.M = false;
         var3.addEntity(var4);
      }

      void b(LocalPlayer var1) {
         int var2 = __$h.e;
         jh.y var10000 = this;
         if (var2 == 0) {
            if (this.U == null) {
               return;
            }

            var10000 = this;
         }

         jh.y.q var3 = var10000.U;
         if (var2 == 0) {
            if (var1 == null) {
               return;
            }

            this.C(var1);
            this.U.snapTo(var3.getX(), var3.getY(), var3.getZ(), var3.getYRot(), var3.getXRot());
            this.U.setOldPosAndRot();
            this.U.setYHeadRot(var3.getYHeadRot());
            this.U.setYBodyRot(var3.yBodyRot);
            gw.a(a(2035, -11587), "Friend {} renamed to {}", new Object[]{this.h + 1, this.A()});
         }
      }

      void i() {
         int var1 = __$h.e;
         jh.y var10000 = this;
         if (var1 == 0) {
            if (this.U != null) {
               this.U.discard();
            }

            this.U = null;
            this.V++;
            this.s = null;
            this.t = "";
            var10000 = this;
         }

         var10000.c = "";
      }

      void Z(LocalPlayer var1) {
         jh.y.q var3;
         label79: {
            int var2;
            jh.y var6;
            label80: {
               var3 = this.U;
               var2 = __$h.e;
               var3.H(jh.this.d.skin().equalsIgnoreCase("Yours") ? var1 : null);
               jh var10000 = jh.this;
               if (var2 == 0) {
                  if (jh.this.X) {
                     var6 = this;
                     if (var2 == 0) {
                        if (!this.M) {
                           this.I = jh.this.z() ? var1.getYRot() : var3.getYRot();
                        }

                        this.M = true;
                        var3.moveOrInterpolateTo(var3.position(), this.I, 0.0F);
                        var3.lerpHeadTo(this.I, 3);
                        var3.setYBodyRot(this.I);
                        var6 = this;
                     }

                     var6.Y(false);
                     return;
                  }

                  this.M = false;
                  var6 = this;
                  if (var2 != 0) {
                     break label80;
                  }

                  var10000 = jh.this;
               }

               if (!var10000.z()) {
                  break label79;
               }

               var6 = this;
            }

            label63: {
               Vec3 var4 = jh.this.T(var1, this.h);
               jh.y.q var7 = var3;
               if (var2 == 0) {
                  if (var3.position().distanceToSqr(var4) > 144.0) {
                     var3.getInterpolation().cancel();
                     var3.snapTo(var4.x, var4.y, var4.z, var1.getYRot(), var1.getXRot());
                     var3.setOldPosAndRot();
                     if (var2 == 0) {
                        break label63;
                     }
                  }

                  var7 = var3;
               }

               var7.moveOrInterpolateTo(var4, var1.getYRot(), var1.getXRot());
            }

            boolean var10001;
            label56: {
               label82: {
                  var3.lerpHeadTo(var1.getYHeadRot(), 3);
                  var10001 = jh.this.d.copySneak();
                  if (var2 == 0) {
                     if (!var10001) {
                        break label82;
                     }

                     var10001 = var1.isShiftKeyDown();
                  }

                  if (var2 != 0) {
                     break label56;
                  }

                  if (var10001) {
                     var10001 = true;
                     break label56;
                  }
               }

               var10001 = false;
            }

            this.Y(var10001);
            if (var2 == 0) {
               return;
            }
         }

         float var5 = e.q(var3, var1);
         var3.moveOrInterpolateTo(var3.position(), var5, e.A(var3, var1));
         var3.lerpHeadTo(var5, 3);
         this.Y(false);
      }

      void Y(boolean var1) {
         this.U.setShiftKeyDown(var1);
         this.U.setPose(var1 ? Pose.CROUCHING : Pose.STANDING);
      }

      String o() {
         int var1 = __$h.e;
         jh.y var10000 = this;
         if (var1 == 0) {
            if (!jh.this.d.skin().equalsIgnoreCase("From Names")) {
               return "";
            }

            var10000 = this;
         }

         return var10000.A();
      }

      void Z() {
      long var10 = 0;
         int var10000 = __$h.e;
         String var2 = this.o();
         int var1 = var10000;
         long var3 = System.nanoTime();
         String var8 = var2;
         if (var1 == 0) {
            if (!var2.equals(this.w)) {
               this.w = var2;
               this.N = var3;
            }

            var8 = var2;
         }

         label43: {
            byte var9 = (byte)(var8.equals(this.t) ? 1 : 0);
            if (var1 == 0) {
               if (var9 != 0) {
                  return;
               }

               var10 = var3;
               if (var1 != 0) {
                  break label43;
               }

               long var12;
               var9 = (byte)((var12 = var3 - this.N - 600000000L) == 0L ? 0 : (var12 < 0L ? -1 : 1));
            }

            if (var9 < 0) {
               return;
            }

            var10 = ++this.V;
         }

         long var5 = var10;
         jh.y var11 = this;
         if (var1 == 0) {
            this.t = var2;
            this.s = null;
            this.c = "";
            if (var2.isEmpty()) {
               return;
            }

            var11 = this;
         }

         var11.c = "Looking up " + var2 + "...";
         Minecraft var7 = jh.l();
         CompletableFuture.<Optional>supplyAsync(() -> var7.services().profileResolver().fetchByName(var2), Util.nonCriticalIoPool())
            .whenComplete((var5x, var6) -> var7.execute(() -> this.S(var5, var2, var5x, var6)));
      }

      void S(long var1, String var3, Optional<GameProfile> var4, Throwable var5) {
         int var6 = __$h.e;
         if (var1 == this.V) {
            if (var5 != null) {
               this.c = "Skin lookup failed for " + var3;
               gw.F("FakeFriends", "Skin lookup for " + var3 + " failed; default skin kept", var5);
               if (var6 == 0) {
                  return;
               }
            }

            if (var4.isEmpty()) {
               this.c = "No player named " + var3;
               gw.b("FakeFriends", "No profile for {}; default skin kept", new Object[]{var3});
               if (var6 == 0) {
                  return;
               }
            }

            this.s = jh.l().getSkinManager().createLookup((GameProfile)var4.get(), false);
            this.c = "";
            gw.C("FakeFriends", "Friend {} copies the skin of {}", new Object[]{this.h + 1, ((GameProfile)var4.get()).name()});
         }
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static { /* Obfuscated string initialization removed. */ }

      private static String a(int var0, int var1) { return ""; }

      private final class q extends RemotePlayer {
         private static  String[] a;
         private static  String[] b;

         q(ClientLevel var2, GameProfile var3) {
            super(var2, var3);
         }

         public PlayerSkin getSkin() {
            int var10000 = __$h.e;
            LocalPlayer var2 = jh.l().player;
            int var1 = var10000;
            jh.y var3 = y.this;
            if (var1 == 0) {
               if (jh.this.d.skin().equalsIgnoreCase("Yours")) {
                  if (var1 != 0) {
                     return var2.getSkin();
                  }

                  if (var2 != null) {
                     return var2.getSkin();
                  }
               }

               if (var1 != 0) {
                  return super.getSkin();
               }

               var3 = y.this;
            }

            if (jh.this.d.skin().equalsIgnoreCase("From Names")) {
               if (var1 != 0) {
                  return super.getSkin();
               }

               if (y.this.s != null) {
                  return y.this.s.get();
               }
            }

            return super.getSkin();
         }

         public boolean isPickable() {
            return false;
         }

         public boolean isAttackable() {
            return false;
         }

         public boolean isPushable() {
            return false;
         }

         public void push(Entity var1) {
         }

         protected void pushEntities() {
         }

         void H(LocalPlayer var1) {

            int var2;
            byte var4;
            label24: {
               var2 = __$h.e;
               Object var10000 = var1;
               if (var2 == 0) {
                  if (var1 == null) {
                     var4 = 127;
                     break label24;
                  }

                  var10000 = var1.getEntityData().get(DATA_PLAYER_MODE_CUSTOMISATION);
               }

               var4 = (Byte)var10000;
            }

            byte var3 = var4;
            jh.y.q var5 = this;
            if (var2 == 0) {
               if ((Byte)this.getEntityData().get(DATA_PLAYER_MODE_CUSTOMISATION) == var3) {
                  return;
               }

               var5 = this;
            }

            var5.getEntityData().set(DATA_PLAYER_MODE_CUSTOMISATION, var3);
         }

         // $VF: Irreducible bytecode was duplicated to produce valid code
         static { /* Obfuscated string initialization removed. */ }

         private static String a(int var0, int var1) { return ""; }
      }
   }
}
