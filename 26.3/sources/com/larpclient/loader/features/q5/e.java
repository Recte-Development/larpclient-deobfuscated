package com.larpclient.loader.features.q5;

import com.larpclient.ek;
import com.larpclient.gf;
import com.larpclient.gw;
import com.larpclient.h_;
import com.larpclient.m3;
import com.larpclient.pd;
import com.larpclient.q7;
import com.larpclient.qe;
import com.larpclient.rj;
import com.larpclient.loader.pq;
import com.larpclient.loader.features.q5.f.w;
import com.larpclient.mixin.CombatMinecraftAccessor;
import com.larpclient.mixin.LungeGameModeAccessor;
import com.larpclient.module.Module;
import com.larpclient.module.v6;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.component.DataComponents;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.projectile.hurtingprojectile.windcharge.WindCharge;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.UseCooldown;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.ClipContext.Block;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;

public final class e implements pq {
   private static final int O = 40;
   private static final int u = 30;
   private static Map<String, Integer> D;
   private Module q;
   private Minecraft f;
   private com.larpclient.module.h n;
   private com.larpclient.module.i p;
   private com.larpclient.module.i t;
   private com.larpclient.module.q e;
   private com.larpclient.module.q j;
   private com.larpclient.module.z Y;
   private com.larpclient.module.z x;
   private gf T;
   private m3 w;
   private boolean R;
   private e.i m = e.i.d;
   private boolean l;
   private LocalPlayer v;
   private ClientLevel i;
   private com.larpclient.loader.features.q5.f.o L;
   private long k;
   private long o = Long.MIN_VALUE;
   private int b;
   private int B;
   private double z;
   private double c;
   private double y;
   private boolean G;
   private float h;
   private float a;
   private final Set<Integer> r = new HashSet<>();
   private int U;
   private String F = "Set a Hop Bind";
   private int V;
   public static boolean d;
   private static  String[] g;
   private static  String[] s;

   public void attach(com.larpclient.loader.pq.o var1) {
      boolean var2 = d;
      e var10000 = this;
      if (!var2) {
         if (this.q != null) {
            return;
         }

         this.q = var1.module();
         this.f = Minecraft.getInstance();
         this.n = var1.bind();
         this.p = var1.direction();
         this.t = var1.jump();
         this.e = var1.swapBack();
         this.Y = var1.turnSpeed();
         this.x = var1.returnSpeed();
         this.j = var1.humanize();
         this.T = var1.aim();
         var10000 = this;
      }

      var10000.w = new m3(this.q);
   }

   public String status() {
      return this.F;
   }

   public boolean wantsView() {
      boolean var1 = d;
      e var10000 = this;
      if (!var1) {
         if (this.v == null) {
            return false;
         }

         var10000 = this;
      }

      if (!var1) {
         if (var10000.v != this.f.player) {
            return false;
         }

         var10000 = this;
      }

      if (!var1) {
         if (var10000.i != this.f.level) {
            return false;
         }

         var10000 = this;
      }

      if (!var1) {
         if (var10000.m == e.i.Z) {
            return true;
         }

         var10000 = this;
      }

      long var3;
      int var2 = (var3 = var10000.k - this.o) == 0L ? 0 : (var3 < 0L ? -1 : 1);
      return (boolean)(var1 ? (var2 != 0) : (var2 == 0));
   }

   public void press() {
      this.l = true;
   }

   private boolean P() {
      boolean var1 = d;
      e var10000 = this;
      if (!var1) {
         if (this.f == null) {
            return false;
         }

         var10000 = this;
      }

      if (!var1) {
         if (var10000.f.player == null) {
            return false;
         }

         var10000 = this;
      }

      return var10000.f.level != null;
   }

   public void tick() {

      boolean var1 = d;
      e var10000 = this;
      if (!var1) {
         if (!this.P()) {
            this.cancel("Waiting for a world");
            return;
         }

         var10000 = this;
      }

      label129: {
         label130: {
            label123: {
               if (!var1) {
                  if (var10000.v == this.f.player) {
                     var10000 = this;
                     if (var1) {
                        break label130;
                     }

                     if (this.i == this.f.level) {
                        break label123;
                     }
                  }

                  this.cancel("World changed");
                  this.v = this.f.player;
                  this.i = this.f.level;
                  var10000 = this;
               }

               var10000.B = 0;
            }

            var10000 = this;
            if (var1) {
               break label129;
            }

            this.k++;
            var10000 = this;
         }

         if (var10000.B > 0) {
            this.U();
         }

         var10000 = this;
      }

      label110:
      if (!var1) {
         if (var10000.m != e.i.Z) {
            var10000 = this;
            if (var1) {
               break label110;
            }

            if (this.w.k()) {
               var10000 = this;
               if (var1) {
                  break label110;
               }

               if (this.k > this.o) {
                  this.b();
               }
            }
         }

         var10000 = this;
      }

      byte var2 = (byte)((byte)(var10000.l ? 1 : 0) ? 1 : 0);
      this.l = false;
      var10000 = this;
      if (!var1) {
         if (this.m == e.i.d) {
            label131: {
               int var9 = var2;
               if (!var1) {
                  if (var2 != 0) {
                     this.c();
                     if (!var1) {
                        return;
                     }
                  }

                  var10000 = this;
                  if (var1) {
                     break label131;
                  }

                  var9 = (Integer)this.n.getValue();
               }

               if (var9 >= 0) {
                  return;
               }

               var10000 = this;
            }

            var10000.F = "Set a Hop Bind";
            return;
         }

         var10000 = this;
      }

      if (!var1) {
         if (var10000.m == e.i.e) {
            this.V();
            return;
         }

         var10000 = this;
      }

      String var3 = var10000.i();
      if (!var1) {
         if (var3 == null) {
            com.larpclient.loader.features.q5.f.o var4 = com.larpclient.loader.features.q5.f.b(
               this.v.position(), this.v.getEyeHeight(), this.v.getDeltaMovement(), this.v.onGround(), this.r(), this.i()[0], this.d(), this::R
            );
            if (!var1) {
               if (var4 == null) {
                  this.cancel("No ground close enough for a boost");
                  return;
               }

               this.L = var4;
               this.q();
               q7.j(this.q, this::g, () -> {
                  boolean var1x = d;
                  e var10000x = this;
                  if (!var1x) {
                     if (this.m != e.i.Z) {
                        return false;
                     }

                     var10000x = this;
                  }

                  if (!var1x) {
                     if (var10000x.i() != null) {
                        return false;
                     }

                     var10000x = this;
                  }

                  if (!var1x) {
                     if (!var10000x.E()) {
                        return false;
                     }

                     var10000x = this;
                  }

                  boolean var2x = var10000x.O();
                  return var1x ? var2x : var2x;
               });
            }

            var10000 = this;
            int var10001 = this.V;
            if (!var1) {
               if (++this.V <= 30) {
                  return;
               }

               var10000 = this;
               var10001 = (((this.O() ? 1 : 0) != 0) ? 1 : 0);
            }

            var10000.cancel(var10001 != 0 ? "The throw could not go out" : "The turn did not reach a throw angle in time");
            return;
         }

         this.cancel(var3);
      }
   }

   private void c() {
      boolean var10000 = d;
      String var2 = this.i();
      boolean var1 = var10000;
      String var7 = var2;
      if (!var1) {
         if (var2 == null) {
            var2 = this.N();
         }

         var7 = var2;
      }

      if (!var1) {
         if (var7 == null) {
            LocalPlayer var3;
            float var4;
            label59: {
               label68: {
                  var3 = this.v;
                  var4 = this.i()[0];
                  var10000 = this.t.b("Off");
                  if (!var1) {
                     if (var10000) {
                        break label68;
                     }

                     var10000 = var3.onGround();
                  }

                  if (var1) {
                     break label59;
                  }

                  if (var10000) {
                     var10000 = true;
                     break label59;
                  }
               }

               var10000 = false;
            }

            boolean var5 = var10000;
            e var9 = this;
            if (!var1) {
               this.L = com.larpclient.loader.features.q5.f.b(
                  var3.position(), var3.getEyeHeight(), var3.getDeltaMovement(), var3.onGround(), this.r(), var4, this.d(), this::R
               );
               if (this.L == null) {
                  this.F = "No ground close enough for a boost";
                  gw.C("WindHop", "Hop refused: no burst within {} blocks of you", new Object[]{2.4});
                  return;
               }

               this.m = e.i.Z;
               var9 = this;
            }

            var9.V = 0;
            ThreadLocalRandom var6 = ThreadLocalRandom.current();
            this.h = this.d() ? (float)(var6.nextDouble() * 6.0 - 3.0) : 0.0F;
            this.a = this.d() ? (float)(var6.nextDouble() * 4.0 - 2.0) : (float)(-(var6.nextDouble() * 3.0));
            this.T.mark();
            this.W();
            String var10 = "WindHop";
            String var10001 = "Hop: {}, best throw yaw {} pitch {}, burst after {} ticks at {}, predicted push {} up {} along ({} blocks/tick), jump {}; turn {}/tick, return {}/tick, humanize {}";
            Object[] var10002 = new Object[]{
               this.p.getValue(),
               L(this.L.yaw()),
               L(this.L.pitch()),
               this.L.ticks(),
               n(this.L.burst()),
               L(this.L.push().y),
               L(Math.hypot(this.L.push().x, this.L.push().z)),
               null,
               null,
               null,
               null,
               null
            };
            Object[] var10003 = var10002;
            byte var10004 = 7;
            Object var10005 = this.L.push();
            if (!var1) {
               var10002[7] = L(var10005.length());
               var10003 = var10002;
               var10004 = 8;
               var10005 = var5 ? this.t.getValue() : "none";
            }

            var10003[var10004] = var10005;
            var10002[9] = ((Double)this.Y.getValue()).intValue();
            var10002[10] = ((Double)this.x.getValue()).intValue();
            var10002[11] = this.j.getValue();
            gw.C(var10, var10001, var10002);
            this.q();
            q7.j(this.q, this::g, () -> {
               boolean var1x = d;
               e var10000x = this;
               if (!var1x) {
                  if (this.m != e.i.Z) {
                     return false;
                  }

                  var10000x = this;
               }

               if (!var1x) {
                  if (var10000x.i() != null) {
                     return false;
                  }

                  var10000x = this;
               }

               if (!var1x) {
                  if (!var10000x.E()) {
                     return false;
                  }

                  var10000x = this;
               }

               boolean var2x = var10000x.O();
               return var1x ? var2x : var2x;
            });
            return;
         }

         this.F = var2;
         var7 = "WindHop";
      }

      gw.C(var7, "Hop refused: {}", new Object[]{var2});
   }

   private boolean d() {
      return this.p.b("Forward");
   }

   private boolean r() {
      boolean var1 = d;
      e var10000 = this;
      if (!var1) {
         if (!this.t.b("With Throw")) {
            return false;
         }

         var10000 = this;
      }

      boolean var2 = var10000.v.onGround();
      return var1 ? var2 : var2;
   }

   private com.larpclient.loader.features.q5.f.o x() {
      return com.larpclient.loader.features.q5.f.h(
         this.v.position(), this.v.getEyeHeight(), this.v.getDeltaMovement(), this.v.onGround(), this.r(), this.v.getYRot(), this.v.getXRot(), this::R
      );
   }

   private boolean O() {
      return com.larpclient.loader.features.q5.f.A(this.L, this.x(), this.i()[0], this.d());
   }

   private float[] D() {
      boolean var1 = d;
      byte var10000 = (byte)((byte)(this.d() ? 1 : 0) ? 1 : 0);
      if (!var1) {
         if (var10000 == 0) {
            return new float[]{this.v.getYRot(), Math.min(90.0F, this.L.pitch() + this.a)};
         }

         var10000 = 2;
      }

      float[] var2 = new float[var10000];
      var2[0] = this.L.yaw() + this.h;
      var2[1] = Mth.clamp(this.L.pitch() + this.a, -90.0F, 90.0F);
      return var2;
   }

   private void W() {
      e var4 = null;
      int var10000 = (d ? 1 : 0);
      int var2 = rj.g(Items.WIND_CHARGE, true);
      boolean var1 = (var10000 != 0);
      var10000 = var2;
      if (!var1) {
         if (var2 < 0) {
            return;
         }

         var10000 = var2;
      }

      label42: {
         if (!var1) {
            if (var10000 == this.v.getInventory().getSelectedSlot()) {
               return;
            }

            var4 = this;
            if (var1) {
               break label42;
            }

            var10000 = (this.w.h(this.v, var2) ? 1 : 0);
         }

         if (var10000 == 0) {
            return;
         }

         var4 = this;
      }

      Minecraft var5 = var4.f;
      if (!var1) {
         if (var4.f.gameMode == null) {
            return;
         }

         var5 = this.f;
      }

      ((LungeGameModeAccessor)var5.gameMode).larpSyncCarriedItem();
   }

   private w R(Vec3 var1, Vec3 var2) {
      BlockHitResult var3 = this.i.clip(new ClipContext(var1, var2, Block.COLLIDER, Fluid.NONE, this.v));
      return var3.getType() == Type.MISS ? null : new w(var3.getLocation(), Vec3.atLowerCornerOf(var3.getDirection().getUnitVec3i()));
   }

   private void q() {
      if (q7.i(this.q)) {
         qe.k(com.larpclient.qe.i.v);
         if (qe.E() == com.larpclient.qe.i.v) {
            float[] var1 = this.D();
            float[] var2 = this.T.Y(this.v.getYRot(), this.v.getXRot(), var1[0], var1[1], (Double)this.Y.getValue(), (Boolean)this.j.getValue());
            h_.S(this.q, com.larpclient.h_.d.f, var2[0], var2[1], 1.0);
         }
      }
   }

   private void g() {

      boolean var12 = false;
      boolean var16 = false;
      LocalPlayer var2 = this.v;
      boolean var1 = d;
      com.larpclient.loader.features.q5.f.o var3 = this.x();
      e var10000 = this;
      if (!var1) {
         if (this.m != e.i.Z) {
            return;
         }

         var10000 = this;
      }

      if (!var1) {
         if (!com.larpclient.loader.features.q5.f.A(var10000.L, var3, this.i()[0], this.d())) {
            return;
         }

         var10000 = this;
      }

      label136: {
         label149: {
            var12 = var10000.t.b("Off");
            if (!var1) {
               if (var12) {
                  break label149;
               }

               var12 = var2.onGround();
            }

            if (var1) {
               break label136;
            }

            if (var12) {
               var12 = true;
               break label136;
            }
         }

         var12 = false;
      }

      boolean var4 = var12;
      if (!var1) {
         if (this.t.b("With Throw") && var4) {
            var2.jumpFromGround();
         }

         this.r.clear();
      }

      Iterator var5 = this.f.level.entitiesForRendering().iterator();

      label124: {
         while (true) {
            if (var5.hasNext()) {
               Entity var6 = (Entity)var5.next();
               if (var1) {
                  break;
               }

               label118: {
                  Entity var13 = var6;
                  if (!var1) {
                     if (!(var6 instanceof WindCharge)) {
                        break label118;
                     }

                     var13 = var6;
                  }

                  WindCharge var7 = (WindCharge)var13;
                  if (var7.getOwner() == var2) {
                     this.r.add(var7.getId());
                  }
               }

               if (!var1) {
                  continue;
               }
            }

            var10000 = this;
            if (var1) {
               break label124;
            }

            if (!this.n()) {
               this.cancel("The wind charge throw was rejected");
               return;
            }

            this.o = this.k;
            this.U = -1;
            this.z = this.c = var2.getY();
            this.y = var2.getDeltaMovement().y;
            this.G = false;
            this.B = 40;
            break;
         }

         var10000 = this;
      }

      int var10;
      label106: {
         label152: {
            label104: {
               String var9 = var10000.Y();
               var10 = D.getOrDefault(var9, 0);
               this.b = com.larpclient.loader.features.q5.f.T(var3.ticks(), this.U(), var10);
               com.larpclient.module.i var15 = this.t;
               if (!var1) {
                  label101: {
                     if (this.t.b("Timed")) {
                        var16 = var4;
                        if (var1) {
                           break label104;
                        }

                        if (var4) {
                           var10000 = this;
                           if (var1) {
                              break label101;
                           }

                           if (this.b > 0) {
                              this.m = e.i.e;
                              this.F = "Wind charge thrown; jump in " + this.b + " ticks";
                              if (!var1) {
                                 break label106;
                              }
                           }
                        }
                     }

                     var10000 = this;
                  }

                  if (var1) {
                     break label152;
                  }

                  var15 = var10000.t;
               }

               var16 = var15.b("Timed");
            }

            if (var16 && var4) {
               var2.jumpFromGround();
            }

            this.m = e.i.d;
            var10000 = this;
         }

         var10000.F = "Wind charge thrown";
      }

      double var11 = com.larpclient.loader.features.q5.f.A(this.L, this.i()[0], this.d());
      String var18 = "WindHop";
      String var10001 = "Thrown at yaw {} pitch {} ({} of the best push) after a turn of {}; jump {} ({} ticks from {}), round trip {} ticks";
      Object[] var10002 = new Object[8];
      Object[] var10003 = var10002;
      byte var10004 = 0;
      String var10005 = L(var2.getYRot());
      if (!var1) {
         var10002[0] = var10005;
         var10002[1] = L(var2.getXRot());
         var10003 = var10002;
         var10004 = 2;
         var10005 = var11 > 0.0
            ? String.format(Locale.ROOT, "%.0f%%", 100.0 * com.larpclient.loader.features.q5.f.A(var3, this.i()[0], this.d()) / var11)
            : "?";
      }

      var10003[var10004] = var10005;
      var10003 = var10002;
      var10004 = 3;
      var10005 = this.T;
      if (!var1) {
         var10002[3] = this.T.summary();
         var10003 = var10002;
         var10004 = 4;
         var10005 = (String)(var4 ? this.t.getValue() : "none");
      }

      var10003[var10004] = var10005;
      var10002[5] = this.b;
      var10002[6] = var10 > 0 ? "measured hops" : "ping";
      var10002[7] = this.U();
      gw.C(var18, var10001, var10002);
   }

   private void V() {
      e var2;
      label39: {
         boolean var1 = d;
         var2 = this;
         if (!var1) {
            if (this.k - this.o < this.b) {
               return;
            }

            var2 = this;
            if (var1) {
               break label39;
            }

            this.m = e.i.d;
            var2 = this;
         }

         if (var2.v.onGround()) {
            var2 = this;
            if (var1) {
               break label39;
            }

            if (!this.G) {
               this.v.jumpFromGround();
               this.F = "Jumped for the burst";
               if (!var1) {
                  return;
               }
            }
         }

         var2 = this;
      }

      var2.F = this.G ? "The push came before the jump" : "Left the ground before the jump";
   }

   private void U() {
      int var13 = 0;
      String var15 = null;
      String var17 = null;
      boolean var1;
      LocalPlayer var2;
      label119: {
         var2 = this.v;
         var1 = d;
         e var10000 = this;
         if (!var1) {
            if (this.U >= 0) {
               break label119;
            }

            var10000 = this;
         }

         for (Entity var5 : var10000.f.level.entitiesForRendering()) {
            label107: {
               Entity var11 = var5;
               if (!var1) {
                  if (!(var5 instanceof WindCharge)) {
                     break label107;
                  }

                  var11 = var5;
               }

               WindCharge var3 = (WindCharge)var11;
               label102:
               if (var3.getOwner() == var2) {
                  var10000 = this;
                  if (!var1) {
                     if (this.r.contains(var3.getId())) {
                        break label102;
                     }

                     var10000 = this;
                  }

                  var10000.U = (int)(this.k - this.o);
                  if (!var1) {
                     break;
                  }
               }
            }

            if (var1) {
               break;
            }
         }
      }

      e var14;
      label121: {
         label89: {
            double var8 = var2.getDeltaMovement().y;
            if (!var1) {
               if (!this.G) {
                  double var20;
                  var13 = (var20 = var8 - this.y - 0.5) == 0.0 ? 0 : (var20 < 0.0 ? -1 : 1);
                  if (var1) {
                     break label89;
                  }

                  if (var13 > 0) {
                     this.G = true;
                     int var9 = (int)(this.k - this.o);
                     D.put(this.Y(), var9);
                     gw.C("WindHop", "Push arrived {} ticks after the throw: vertical speed {} to {}", new Object[]{var9, L(this.y), L(var8)});
                  }
               }

               var14 = this;
               if (var1) {
                  break label121;
               }

               this.y = var8;
               this.c = Math.max(this.c, var2.getY());
            }

            var13 = --this.B;
         }

         if (var13 > 0) {
            return;
         }

         var14 = this;
      }

      label78: {
         if (!var1) {
            if (var14.U >= 0) {
               var15 = "your wind charge appeared " + this.U + " ticks after the throw";
               break label78;
            }

            var14 = this;
         }

         var15 = var14.G ? "the burst pushed you, so the server spawned the throw" : "no wind charge from you was seen and nothing pushed you: the server may not have spawned the throw (an anticheat or plugin may have cancelled it), or it burst between two ticks and missed you";
      }

      String var10;
      label72: {
         label71: {
            var10 = var15;
            var14 = this;
            if (!var1) {
               if (this.G) {
                  break label71;
               }

               var14 = this;
            }

            if (var14.U >= 0) {
               var17 = "; no push seen, so the burst missed you or this server changes wind charge knockback";
               break label72;
            }
         }

         var17 = "";
      }

      String var6 = var17;
      String var7 = pd.F();
      String var18 = "WindHop";
      String var10001 = "Hop result: rose {} blocks; {}{}; server {}";
      Object[] var10002 = new Object[4];
      Object[] var10003 = var10002;
      byte var10004 = 0;
      String var10005 = L(this.c - this.z);
      if (!var1) {
         var10002[0] = var10005;
         var10002[1] = var10;
         var10002[2] = var6;
         var10003 = var10002;
         var10004 = 3;
         var10005 = var7 == null ? "singleplayer" : var7;
      }

      var10003[var10004] = var10005;
      gw.C(var18, var10001, var10002);
      var14 = this;
      if (!var1) {
         if (this.m != e.i.d) {
            return;
         }

         var14 = this;
      }

      var14.F = String.format(Locale.ROOT, "Hopped %.1f blocks", this.c - this.z);
   }

   private String i() {
      boolean var3 = false;
      boolean var1 = d;
      if (q7.n()) {
         e var10000 = this;
         if (!var1) {
            if (this.f.gui.screen() != null) {
               return "Paused: a screen is open";
            }

            var10000 = this;
         }

         if (!var10000.f.isWindowActive()) {
            return "Paused: the window lost focus";
         }

         label82: {
            label83: {
               label84: {
                  com.larpclient.qe.i var2 = qe.E$qei();
                  if (!var1) {
                     if (var2 == com.larpclient.qe.i.v) {
                        break label84;
                     }

                     var2 = com.larpclient.qe.i.v;
                  }

                  var3 = qe.R(var2);
                  if (var1) {
                     break label83;
                  }

                  if (!var3) {
                     return "Paused: Freecam, Freelook or a pearl catch holds the view";
                  }
               }

               var10000 = this;
               if (var1) {
                  break label82;
               }

               var3 = this.v.isPassenger();
            }

            if (var3) {
               return "Not while riding";
            }

            var10000 = this;
         }

         if (!var1) {
            if (var10000.v.isInWater()) {
               return "Not in water or lava";
            }

            var10000 = this;
         }

         LocalPlayer var5 = var10000.v;
         if (!var1) {
            if (var10000.v.isEyeInFluid(FluidTags.WATER)) {
               return "Not in water or lava";
            }

            if (var1) {
               return this.v.isFallFlying() ? "Not while gliding" : null;
            }

            var5 = this.v;
         }

         if (var5.isInLava()) {
            return "Not in water or lava";
         } else {
            return this.v.isFallFlying() ? "Not while gliding" : null;
         }
      } else {
         return "Paused: a screen is open";
      }
   }

   private String N() {
      java.util.Locale var7 = null;
      boolean var1 = d;
      int var10000 = (this.v.isUsingItem() ? 1 : 0);
      if (!var1) {
         if (var10000 != 0) {
            return "Stop using your item first";
         }

         var10000 = (v6.Q() ? 1 : 0);
      }

      if (!var1) {
         if (var10000 != 0) {
            return "Paused while Kill Aura lowers your shield";
         }

         var10000 = rj.g(Items.WIND_CHARGE, true);
      }

      int var2 = var10000;
      if (var2 == -1) {
         return "No wind charges in your hotbar or hands";
      }

      ItemStack var3 = this.i(var2);
      if (!var3.isItemEnabled(this.i.enabledFeatures())) {
         return "Wind charges are disabled here";
      }

      float var4 = this.v.getCooldowns().getCooldownPercent(var3, 0.0F);
      float var9;
      var10000 = (var9 = var4 - 0.0F) == 0.0F ? 0 : (var9 < 0.0F ? -1 : 1);
      if (!var1) {
         if (var10000 > 0) {
            int var8;
            String var10001;
            Object[] var10002;
            label45: {
               UseCooldown var5 = (UseCooldown)var3.get(DataComponents.USE_COOLDOWN);
               var7 = Locale.ROOT;
               var10001 = "Wind charge cooling down (%.2f s)";
               var10002 = new Object[1];
               UseCooldown var10006 = var5;
               if (!var1) {
                  if (var5 == null) {
                     var8 = 10;
                     break label45;
                  }

                  var10006 = var5;
               }

               var8 = var10006.ticks();
            }

            var10002[0] = var4 * var8 / 20.0;
            return String.format(var7, var10001, var10002);
         }

         var10000 = var2;
      }

      if (!var1) {
         if (var10000 < 0) {
            return null;
         }

         var10000 = var2;
      }

      if (!var1) {
         if (var10000 == this.v.getInventory().getSelectedSlot()) {
            return null;
         }

         var10000 = (m3.W(this.q) ? 1 : 0);
      }

      return var10000 == 0 ? "Hotbar busy" : null;
   }

   private ItemStack i(int var1) {
      return var1 == -2 ? this.v.getOffhandItem() : this.v.getInventory().getItem(var1);
   }

   private boolean E() {
      int var10000 = (d ? 1 : 0);
      int var2 = rj.g(Items.WIND_CHARGE, true);
      boolean var1 = (var10000 != 0);
      var10000 = var2;
      if (!var1) {
         if (var2 == -1) {
            return false;
         }

         var10000 = (this.v.getCooldowns().isOnCooldown(this.i(var2)) ? 1 : 0);
      }

      if (!var1) {
         if (var10000 != 0) {
            return false;
         }

         var10000 = (v6.Q() ? 1 : 0);
      }

      if (!var1) {
         if (var10000 != 0) {
            return false;
         }

         var10000 = var2;
      }

      if (var1) {
         return (var10000 != 0);
      }

      if (var10000 == -2) {
         return true;
      }

      if (var1) {
         return (var2 != 0);
      }

      if (var2 == this.v.getInventory().getSelectedSlot()) {
         return true;
      }

      boolean var4 = m3.W(this.q);
      return var1 ? var4 : var4;
   }

   private boolean n() {
      e var7 = null;
      int var10000 = (d ? 1 : 0);
      int var2 = rj.g(Items.WIND_CHARGE, true);
      boolean var1 = (var10000 != 0);
      var10000 = var2;
      if (!var1) {
         if (var2 == -1) {
            return false;
         }

         var10000 = var2;
      }

      InteractionHand var3;
      var3 = var10000 == -2 ? InteractionHand.OFF_HAND : InteractionHand.MAIN_HAND;
      var10000 = var2;
      label43:
      if (!var1) {
         label41: {
            if (var2 >= 0) {
               var10000 = var2;
               if (var1) {
                  break label43;
               }

               if (var2 != this.v.getInventory().getSelectedSlot()) {
                  var7 = this;
                  if (var1) {
                     break label41;
                  }

                  if (!this.w.h(this.v, var2)) {
                     return false;
                  }
               }
            }

            var7 = this;
         }

         var10000 = (var7.f.gameMode.useItem(this.v, var3).consumesAction() ? 1 : 0);
      }

      int var4 = var10000;
      var10000 = var4;
      if (!var1) {
         if (var4 != 0) {
            ek.m(this.v, var3);
            ((CombatMinecraftAccessor)this.f).larpUseDelay(4);
         }

         var10000 = var4;
      }

      return (var10000 != 0);
   }

   private void b() {
      int var3 = 0;
      boolean var1 = d;
      e var10000 = this;
      if (!var1) {
         if (!this.w.k()) {
            return;
         }

         var10000 = this;
      }

      label43: {
         if (!var1) {
            if (var10000.v == null) {
               var3 = -1;
               break label43;
            }

            var10000 = this;
         }

         var3 = var10000.v.getInventory().getSelectedSlot();
      }

      int var2 = var3;
      var10000 = this;
      if (!var1) {
         this.w.g(this.f, (Boolean)this.e.getValue());
         if (this.v == null) {
            return;
         }

         var10000 = this;
      }

      if (!var1) {
         if (var10000.v != this.f.player) {
            return;
         }

         var10000 = this;
      }

      if (var10000.f.gameMode != null && var2 != this.v.getInventory().getSelectedSlot()) {
         ((LungeGameModeAccessor)this.f.gameMode).larpSyncCarriedItem();
      }
   }

   private float[] i$F() {
      boolean var1 = d;
      byte var10000 = (byte)(qe.s() ? 1 : 0);
      if (!var1) {
         if (var10000 != 0) {
            return qe.Q(qe.H(), qe.x(), this.f.options.getCameraType().isMirrored());
         }

         var10000 = 2;
      }

      float[] var2 = new float[var10000];
      var2[0] = this.v.getYRot();
      var2[1] = this.v.getXRot();
      return var2;
   }

   private int U$I() {
      ClientPacketListener var1 = this.f.getConnection();
      PlayerInfo var2 = var1 != null && this.v != null ? var1.getPlayerInfo(this.v.getUUID()) : null;
      return var2 == null ? 0 : Math.max(0, Math.round(var2.getLatency() / 50.0F));
   }

   private String Y() {
      boolean var10000 = d;
      ServerData var2 = this.f.getCurrentServer();
      boolean var1 = var10000;
      ServerData var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return this.f.hasSingleplayerServer() ? "singleplayer" : "this server";
         }

         var3 = var2;
      }

      return var3.ip;
   }

   public void cancel(String var1) {
      boolean var2 = d;
      boolean var3 = this.m != e.i.d;
      e var10000 = this;
      if (!var2) {
         q7.y(this.q);
         this.b();
         this.m = e.i.d;
         qe.T(com.larpclient.qe.i.v, this.T, (Double)this.x.getValue(), (Boolean)this.j.getValue());
         if (!var3) {
            return;
         }

         var10000 = this;
      }

      var10000.F = var1;
      gw.C("WindHop", "Hop cancelled: {}", new Object[]{var1});
   }

   private static String L(double var0) {
      return String.format(Locale.ROOT, "%.2f", var0);
   }

   private static String n(Vec3 var0) {
      return String.format(Locale.ROOT, "(%.1f, %.1f, %.1f)", var0.x, var0.y, var0.z);
   }

   public void enable() {
      this.R = true;
      this.v = null;
      this.i = null;
      this.m = e.i.d;
      this.o = Long.MIN_VALUE;
      this.B = 0;
      this.F = this.n.getValue() < 0 ? "Set a Hop Bind" : "Ready";
      gw.C(
         "WindHop",
         "Enabled; direction={}, jump={}, swap back={}, turn speed={}, return speed={}, humanize={}",
         new Object[]{
            this.p.getValue(),
            this.t.getValue(),
            this.e.getValue(),
            ((Double)this.Y.getValue()).intValue(),
            ((Double)this.x.getValue()).intValue(),
            this.j.getValue()
         }
      );
   }

   public void disable() {
      boolean var1 = d;
      e var10000 = this;
      if (!var1) {
         if (!this.R) {
            return;
         }

         this.R = false;
         this.cancel("Disabled");
         this.v = null;
         var10000 = this;
      }

      var10000.i = null;
      gw.C("WindHop", "Disabled; pending throw and view released", new Object[0]);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   private enum i {
      d(),
      Z(),
      e();

      // $VF: Irreducible bytecode was duplicated to produce valid code
      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      
   }
}
