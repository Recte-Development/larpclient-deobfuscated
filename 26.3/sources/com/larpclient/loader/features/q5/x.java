package com.larpclient.loader.features.q5;

import com.larpclient.bd;
import com.larpclient.gw;
import com.larpclient.h_;
import com.larpclient.p7;
import com.larpclient.pk;
import com.larpclient.qe;
import com.larpclient.rj;
import com.larpclient.loader.mz;
import com.larpclient.mixin.CombatLivingEntityAccessor;
import com.larpclient.module.Module;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.function.Predicate;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Input;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.FallingBlock;
import net.minecraft.world.level.block.TntBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.phys.Vec3;

public final class x implements mz {
   private com.larpclient.loader.mz.y Q;
   private BlockPos y;
   private BlockPos S;
   private float[] K;
   private int E;
   private int f;
   private int M;
   private int a;
   private int m;
   private boolean U;
   private String c = "Inactive";
   private String L = "";
   private long R;
   private int V;
   private int C;
   private int n;
   private int q;
   private int v;
   private int G;
   private int z;
   private float W = Float.NaN;
   private boolean B;
   private long h;
   private float x = Float.NaN;
   private float Y;
   private boolean s;
   private String Z = "";
   private boolean i;
   private boolean l;
   private boolean o;
   private double g;
   private int H;
   private long j;
   private static final double N = 0.026;
   private static  String[] b;
   private static  String[] d;

   public void attach(com.larpclient.loader.mz.y var1) {
      this.Q = var1;
   }

   private static Minecraft V() {
      return Minecraft.getInstance();
   }

   private String d() {
      return this.Q.module().getName();
   }

   public String status() {
      return this.c;
   }

   public void enable() {
      Minecraft var1 = V();
      this.e();
      this.M = 0;
      this.f = this.m = p.V(var1.player.getY());
      this.c = "Ready";
      this.L = "";
      this.R = 0L;
      this.V = this.C = this.n = this.H = this.q = this.v = this.G = this.z = 0;
      this.B = false;
      this.h = this.j = 0L;
      this.x = Float.NaN;
      this.s = false;
      this.i = false;
      this.Z = "";
      this.Q.highlight().onEnable();
   }

   public void disable() {
      x var3;
      label42: {
         label41: {
            label44: {
               boolean var1 = e.d;
               var3 = this;
               if (!var1) {
                  if (this.Q == null) {
                     return;
                  }

                  this.e();
                  this.M = 0;
                  this.c = "Inactive";
                  var3 = this;
                  if (var1) {
                     break label44;
                  }

                  this.B = false;
                  this.i = false;
                  var3 = this;
               }

               if (var3.V <= 0) {
                  var3 = this;
                  if (var1) {
                     break label44;
                  }

                  if (this.C <= 0) {
                     var3 = this;
                     if (var1) {
                        break label44;
                     }

                     if (this.n <= 0) {
                        var3 = this;
                        if (var1) {
                           break label42;
                        }

                        if (this.H <= 0) {
                           break label41;
                        }
                     }
                  }
               }

               var3 = this;
            }

            gw.C(var3.d(), "Disabled after {} placed blocks ({} mid-air, {} of those below the feet's layer to support the jump); clicks waited {} ticks for the look already sent; Safe Walk sneaked at a ledge {} times; walked off a ledge unsneaked {} times; the body faced straight back on {} of {} turned ticks (the rest alternate two key combinations to walk along your view)", new Object[]{this.V, this.q, this.v, this.C, this.n, this.H, this.z, this.G});
         }

         var3 = this;
      }

      gw.a(var3.d(), "Released placement, independent camera and ledge protection", new Object[0]);
   }

   public void settingChanged(boolean var1) {
      boolean var2 = e.d;
      x var10000 = this;
      if (!var2) {
         this.e();
         if (!var1) {
            return;
         }

         var10000 = this;
      }

      var10000.f = p.V(V().player.getY());
   }

   private void e() {
      this.y = this.S = null;
      this.K = null;
      this.E = 0;
      this.U = false;
      this.Q.highlight().clear();
      rj.A(this.Q.module());
      qe.i(com.larpclient.qe.i.Q);
      this.l("placement paused or ended");
   }

   public float heading() {
      return this.x;
   }

   public boolean ledgeSneaking() {
      return this.B;
   }

   public void outerCameraReleased() {
      this.l("the outer camera ended");
   }

   private void k() {
      boolean var10000 = e.d;
      Minecraft var2 = V();
      boolean var1 = var10000;
      this.x = var2.player.getYRot();
      this.Y = var2.player.getXRot();
      String var3 = qe.E() == com.larpclient.qe.i.D ? "Freecam" : "Freelook";
      x var4 = this;
      if (!var1) {
         if (!this.s) {
            this.s = true;
            gw.C(this.d(), "Bridging behind {}: the body turns to place while your keys keep walking toward {} degrees; it faces that way again when bridging pauses or the camera returns", new Object[]{var3, Math.round(Mth.wrapDegrees(this.x))});
            if (!var1) {
               return;
            }
         }

         var4 = this;
      }

      gw.a(var4.d(), "Holding walking heading {} behind {}", new Object[]{Math.round(Mth.wrapDegrees(this.x)), var3});
   }

   private void l(String var1) {
      net.minecraft.client.player.@org.jspecify.annotations.Nullable LocalPlayer var9 = null;
      boolean var2 = e.d;
      x var10000 = this;
      if (!var2) {
         if (Float.isNaN(this.x)) {
            return;
         }

         var10000 = this;
      }

      float var3;
      float var4;
      label46: {
         var3 = var10000.x;
         var4 = this.Y;
         this.x = Float.NaN;
         Minecraft var5 = V();
         Minecraft var8 = var5;
         if (!var2) {
            if (var5 == null) {
               var9 = null;
               break label46;
            }

            var8 = var5;
         }

         var9 = var8.player;
      }

      LocalPlayer var6 = var9;
      LocalPlayer var10 = var6;
      if (!var2) {
         if (var6 == null) {
            return;
         }

         var10 = var6;
      }

      if (!var2) {
         if (var10 != this.Q.player()) {
            return;
         }

         var10 = var6;
      }

      if (!var2) {
         if (!var10.isAlive()) {
            return;
         }

         var10 = var6;
      }

      float var7 = var10.getYRot() + Mth.wrapDegrees(var3 - var6.getYRot());
      var6.setYRot(var7);
      var6.setXRot(var4);
      var6.setYHeadRot(var7);
      var6.yRotO = var7;
      var6.xRotO = var4;
      gw.a(this.d(), "Body faces the walking heading again: {}", new Object[]{var1});
   }

   public boolean wantsView() {
      int var10000 = (e.d ? 1 : 0);
      Minecraft var2 = V();
      boolean var1 = (var10000 != 0);
      x var3 = this;
      if (!var1) {
         if (this.y != null) {
            return true;
         }

         var3 = this;
      }

      var10000 = (var3.U ? 1 : 0);
      if (!var1) {
         if (var3.U == false) {
            return false;
         }

         if (var1) {
            return var2.player.tickCount <= 3;
         }

         var10000 = var2.player.tickCount - this.a;
      }

      if (var10000 < 0) {
         return false;
      } else {
         return (boolean)(var1 ? (var2.player.tickCount != 0) : var2.player.tickCount - this.a <= 3);
      }
   }

   private float l() {
      return p.i(pk.d(), V().player.getYRot());
   }

   private Vec3 J() {
      LocalPlayer var2;
      Vec3 var3;
      double var7;
      Vec3 var10001;
      label14: {
         var2 = V().player;
         boolean var10000 = e.d;
         var3 = var2.getDeltaMovement();
         boolean var1 = var10000;
         var10001 = pk.d();
         LocalPlayer var10002 = var2;
         if (!var1) {
            if (!var2.onGround()) {
               var7 = 0.026;
               break label14;
            }

            var10002 = var2;
         }

         var7 = f(var10002);
      }

      Vec3 var4 = p.l(var3, var10001, var7);
      double var5 = p.Y(var3.y, var2.onGround(), var2.input.keyPresses.jump(), var2.getAttributeValue(Attributes.JUMP_STRENGTH));
      return var2.getEyePosition().add(var4.x, var5, var4.z);
   }

   private float[] k(BlockPos var1) {
      Minecraft var2 = V();
      Module var3 = this.Q.module();
      Vec3 var4 = this.J();
      double var5 = this.Q.range();
      this.W = this.l();
      return p.N(var1, var2.player.getEyePosition(), this.W, var2.player.getYRot(), var2.player.getXRot(), var5x -> {
         boolean var6 = e.d;
         Module var10000 = var3;
         if (!var6) {
            if (rj.A(var3, var1, var5x, var5) == null) {
               return false;
            }

            var10000 = var3;
         }

         return rj.T(var10000, var4, var1, var5x, var5) != null;
      }, var4x -> rj.A(var3, var1, var4x, var5) != null);
   }

   private float[] l(BlockPos var1, Direction var2, boolean var3) {
      Minecraft var4 = V();
      Module var5 = this.Q.module();
      BlockPos var6 = var1.relative(var2);
      Vec3 var7 = this.J();
      double var8 = this.Q.range();
      Predicate var10 = var5x -> {
         boolean var10000 = e.d;
         BlockHitResult var7x = rj.A(var5, var1, var5x, var8);
         boolean var6x = var10000;
         BlockHitResult var8x = var7x;
         if (!var6x) {
            if (var7x == null) {
               return false;
            }

            var8x = var7x;
         }

         return var8x.getDirection() == var2;
      };
      this.W = this.l();
      return p.Y(var1, var2, rj.D(var1, var2), var4.player.getEyePosition(), this.W, var4.player.getYRot(), var4.player.getXRot(), var7x -> {
         boolean var8x = e.d;
         if (var10.test(var7x)) {
            if (rj.T(var5, var7, var1, var7x, var8) != null) {
               return true;
            }

            boolean var10000 = p.n(var6, var7, var7x, var8);
            if (var8x) {
               return var10000;
            }

            if (var10000) {
               return true;
            }
         }

         return false;
      }, var10, var3);
   }

   private static double f(Player var0) {
      double var1 = var0.getAttributeValue(Attributes.MOVEMENT_SPEED);
      return var0.isSprinting() ? var1 : var1 * 1.3;
   }

   public void aim(float var1, float var2) {
      x var10 = null;
      boolean var3;
      Module var4;
      float[] var8;
      label65: {
         boolean var10000 = e.d;
         var4 = this.Q.module();
         var3 = var10000;
         x var7 = this;
         if (!var3) {
            if (this.S != null) {
               var8 = this.k(this.S);
               break label65;
            }

            var7 = this;
         }

         var8 = var7.K;
      }

      float[] var5;
      label59: {
         var5 = var8;
         if (!var3) {
            if (var5 == null) {
               break label59;
            }

            var1 = var5[0];
         }

         var2 = var5[1];
      }

      boolean var6 = this.Q.outerView();
      h_.S(var4, com.larpclient.h_.d.W, var1, var2, 1.0);
      boolean var9 = h_.P(com.larpclient.h_.d.W);
      if (!var3) {
         if (!var9) {
            this.U = false;
            if (!var6) {
               qe.i(com.larpclient.qe.i.Q);
            }

            return;
         }

         var9 = var6;
      }

      label52: {
         label51: {
            label68: {
               if (!var3) {
                  if (!var9) {
                     break label68;
                  }

                  var10 = this;
                  if (var3) {
                     break label52;
                  }

                  var9 = Float.isNaN(this.x);
               }

               if (!var9) {
                  break label51;
               }

               this.k();
               if (!var3) {
                  break label51;
               }
            }

            qe.k(com.larpclient.qe.i.Q);
         }

         this.U = true;
         this.a = V().player.tickCount;
         var10 = this;
      }

      var10.G++;
      if (var5 != null && Math.abs(Mth.wrapDegrees(var1 - this.W)) < 0.01F) {
         this.z++;
      }
   }

   public Input assistInput(LocalPlayer var1, Input var2, boolean var3, String var4) {
      float var18 = 0;
      x var16 = null;
      x var19 = null;
      boolean var5;
      int var14;
      label100: {
         label99: {
            var5 = e.d;
            boolean var10000 = var2.jump();
            if (!var5) {
               if (!var10000) {
                  break label99;
               }

               var14 = ((CombatLivingEntityAccessor)var1).larpNoJumpDelay();
               if (var5) {
                  break label100;
               }

               var10000 = p.d(var14);
            }

            if (var10000) {
               var14 = 1;
               break label100;
            }
         }

         var14 = 0;
      }

      int var6 = var14;
      var14 = (var3 ? 1 : 0);
      if (!var5) {
         if (var3 != false) {
            int var10001;
            this.i = true;
            var16 = this;
            var10001 = (var1.onGround() ? 1 : 0);
            label85:
            if (!var5) {
               this.l = (var10001 != 0);
               var16 = this;
               if (!var2.shift()) {
                  var10001 = var6;
                  if (var5) {
                     break label85;
                  }

                  if (var6 == 0) {
                     var10001 = 0;
                     break label85;
                  }
               }

               var10001 = 1;
            }

            var16.o = (var10001 != 0);
         }

         var14 = (var2.shift() ? 1 : 0);
      }

      label75: {
         if (!var5) {
            if (var14 != 0) {
               break label75;
            }

            var14 = var6;
         }

         if (var14 == 0 && var4 == null) {
            Vec2 var7;
            label61: {
               label60: {
                  var7 = var1.input.moveVector;
                  boolean var17 = p7.U();
                  if (!var5) {
                     if (!var17) {
                        break label60;
                     }

                     var17 = p7.R();
                  }

                  if (!var17) {
                     var18 = qe.F();
                     break label61;
                  }
               }

               var18 = var1.getYRot();
            }

            float var8 = var18;
            double var9 = Math.toRadians(var8);
            Vec3 var11 = new Vec3(var7.x * Math.cos(var9) - var7.y * Math.sin(var9), 0.0, var7.y * Math.cos(var9) + var7.x * Math.sin(var9));
            Vec3 var12 = p.l(var1.getDeltaMovement(), var11, f(var1));
            boolean var13 = p.K(var1.getBoundingBox(), var12, var1.maxUpStep(), var1x -> var1.level().noCollision(var1, var1x));
            this.Y(var13);
            this.Z = var13 ? "sneaked" : "the step looked safe";
            this.g = var12.horizontalDistance();
            return var13 ? new Input(var2.forward(), var2.backward(), var2.left(), var2.right(), var2.jump(), true, var2.sprint()) : var2;
         }
      }

      String var21;
      label69: {
         var19 = this;
         int var20 = 0;
         if (!var5) {
            this.B = false;
            var19 = this;
            if (var2.shift()) {
               var21 = "the body already sneaks";
               break label69;
            }

            var20 = var6;
         }

         var21 = var20 != 0 ? "a jump" : var4;
      }

      var19.Z = var21;
      return var2;
   }

   private void Y(boolean var1) {
      x var5;
      label26: {
         label25: {
            boolean var2 = e.d;
            boolean var10000 = var1;
            if (!var2) {
               if (!var1) {
                  break label25;
               }

               var5 = this;
               if (var2) {
                  break label26;
               }

               var10000 = this.B;
            }

            if (!var10000) {
               var5 = this;
               if (var2) {
                  break label26;
               }

               this.n++;
               long var3 = System.nanoTime();
               if (var3 - this.h >= 2000000000L) {
                  this.h = var3;
                  gw.C(this.d(), "Safe Walk sneaked at a ledge ({} times since enable); vanilla sneak keeps you on the edge until a block is placed", new Object[]{this.n});
               }
            }
         }

         var5 = this;
      }

      var5.B = var1;
   }

   public static boolean X(ItemStack var0, BlockGetter var1, BlockPos var2) {
      boolean var3 = e.d;
      boolean var10000 = var0.isEmpty();
      if (!var3) {
         if (!var10000) {
            Item var5 = var0.getItem();
            var10000 = var5 instanceof BlockItem;
            if (var3) {
               return var10000;
            }

            if (var10000) {
               BlockItem var4 = (BlockItem)var5;
               if (!var3) {
                  Block var7 = var4.getBlock();
                  BlockState var6 = var7.defaultBlockState();
                  Block var8 = var7;
                  if (!var3) {
                     if (var7 instanceof FallingBlock) {
                        return false;
                     }

                     var8 = var7;
                  }

                  if (!var3) {
                     if (var8 instanceof TntBlock) {
                        return false;
                     }

                     var8 = var7;
                  }

                  if (!var3) {
                     if (var8 == Blocks.MAGMA_BLOCK) {
                        return false;
                     }

                     var8 = var7;
                  }

                  if (!var3) {
                     if (var8 == Blocks.RESPAWN_ANCHOR) {
                        return false;
                     }

                     var8 = var7;
                  }

                  if (!var3) {
                     if (var8 == Blocks.CRAFTING_TABLE) {
                        return false;
                     }

                     var8 = var7;
                  }

                  if (!var3) {
                     if (var8 == Blocks.SMITHING_TABLE) {
                        return false;
                     }

                     var8 = var7;
                  }

                  if (!var3) {
                     if (var8 == Blocks.FLETCHING_TABLE) {
                        return false;
                     }

                     var8 = var7;
                  }

                  if (var8 != Blocks.NOTE_BLOCK) {
                     BlockState var9 = var6;
                     if (!var3) {
                        if (var6.hasBlockEntity()) {
                           return false;
                        }

                        var9 = var6;
                     }

                     var10000 = var9.isCollisionShapeFullBlock(var1, var2);
                     if (var3) {
                        return var10000;
                     }

                     if (var10000) {
                        return true;
                     }
                  }

                  return false;
               }
            }
         }

         var10000 = false;
      }

      return var10000;
   }

   private List<Item> c() {
      boolean var10000 = e.d;
      Minecraft var2 = V();
      boolean var1 = var10000;
      LinkedHashSet var3 = new LinkedHashSet();
      Inventory var4 = var2.player.getInventory();
      ItemStack var5 = var2.player.getMainHandItem();
      ItemStack var6 = var2.player.getOffhandItem();
      ItemStack var10 = var5;
      ClientLevel var10001 = var2.level;
      if (!var1) {
         if (X(var5, var2.level, var2.player.blockPosition())) {
            var3.add(var5.getItem());
         }

         var10 = var6;
         var10001 = var2.level;
      }

      var10000 = X(var10, var10001, var2.player.blockPosition());
      if (!var1) {
         if (var10000) {
            var3.add(var6.getItem());
         }

         var10000 = this.Q.autoSwitch();
      }

      if (var10000) {
         ArrayList var7 = new ArrayList();
         int var8 = 0;

         label41: {
            while (var8 < 9) {
               if (var1) {
                  break label41;
               }

               ItemStack var9 = var4.getItem(var8);
               if (!var1) {
                  if (X(var9, var2.level, var2.player.blockPosition())) {
                     var7.add(var9);
                  }

                  var8++;
               }

               if (var1) {
                  break;
               }
            }

            var7.sort(Comparator.comparingInt(ItemStack::getCount).reversed());
         }

         var7.forEach(var1x -> var3.add(var1x.getItem()));
      }

      return List.copyOf(var3);
   }

   private List<List<BlockPos>> Q() {
      boolean var1;
      Minecraft var2;
      Vec3 var6;
      List var7;
      AABB var10001;
      Vec3 var10002;
      label22: {
         boolean var10000 = e.d;
         var2 = V();
         var1 = var10000;
         Vec3 var3 = pk.d().scale(this.Q.lookAhead());
         Vec3 var4 = var2.player.getDeltaMovement().multiply(1.0, 0.0, 1.0);
         int var5 = p.V(var2.player.getY());
         var6 = var2.player.position();
         var10001 = var2.player.getBoundingBox();
         var10002 = var3.add(var4);
         int var10003 = (this.Q.keepHeight() ? 1 : 0);
         if (!var1) {
            if (var10003 != 0) {
               var7 = List.of(this.f);
               break label22;
            }

            var10003 = var5;
         }

         var7 = p.f(var10003, this.m);
      }

      boolean var10004 = var2.player.onGround();
      if (!var1) {
         var10004 = !var10004;
      }

      return p.U(var6, var10001, var10002, var7, var10004, rj::K, rj::b);
   }

   private boolean u(BlockPos var1) {
      return this.Q().stream().anyMatch(var1x -> var1x.contains(var1));
   }

   private void C(String var1) {
      byte var10000 = (byte)(e.d ? 1 : 0);
      this.c = var1;
      boolean var2 = (var10000 != 0);
      long var3 = System.nanoTime();
      var10000 = (byte)(var1.equals(this.L) ? 1 : 0);
      if (!var2) {
         if (var10000 != 0) {
            return;
         }

         long var6;
         var10000 = (byte)((var6 = var3 - this.R - 2000000000L) == 0L ? 0 : (var6 < 0L ? -1 : 1));
      }

      if (var10000 >= 0) {
         this.L = var1;
         this.R = var3;
         gw.a(this.d(), "{}; will retry when the current placement conditions permit", new Object[]{var1});
      }
   }

   private void X() {
      LocalPlayer var8 = null;
      boolean var1 = e.d;
      x var10000 = this;
      if (!var1) {
         if (!this.i) {
            return;
         }

         var10000 = this;
      }

      var10000.i = false;
      LocalPlayer var2 = V().player;
      LocalPlayer var5 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var5 = var2;
      }

      if (var5 == this.Q.player()) {
         var10000 = this;
         if (!var1) {
            if (!this.l) {
               return;
            }

            var10000 = this;
         }

         label91: {
            boolean var7 = var10000.o;
            if (!var1) {
               if (var10000.o) {
                  return;
               }

               var8 = var2;
               if (var1) {
                  break label91;
               }

               var7 = var2.onGround();
            }

            if (var7) {
               return;
            }

            var8 = var2;
         }

         label93: {
            double var12;
            int var9 = (var12 = var8.getDeltaMovement().y - 0.0) == 0.0 ? 0 : (var12 < 0.0 ? -1 : 1);
            if (!var1) {
               if (var9 >= 0) {
                  return;
               }

               var10000 = this;
               if (var1) {
                  break label93;
               }

               var9 = (this.Q.walking() ? 1 : 0);
            }

            if (var9 == 0) {
               return;
            }

            var10000 = this;
         }

         if (!var1) {
            if (var10000.Z.equals("Safe Walk is off")) {
               return;
            }

            var10000 = this;
         }

         var10000.H++;
         long var3 = System.nanoTime();
         if (!var1) {
            if (var3 - this.j < 2000000000L) {
               return;
            }

            this.j = var3;
         }

         String var11 = this.d();
         String var10001 = "Walked off a ledge without the Safe Walk sneak ({} times since enable): {}{}; camera={}, status={}";
         Object[] var10002 = new Object[]{this.H, null, null, null, null};
         Object[] var10003 = var10002;
         byte var10004 = 1;
         String var10005 = this.Z;
         if (!var1) {
            var10002[1] = this.Z;
            var10003 = var10002;
            var10004 = 2;
            var10005 = this.Z.equals("the step looked safe") ? String.format(Locale.ROOT, " (travel bound %.3f blocks)", this.g) : "";
         }

         var10003[var10004] = var10005;
         var10002[3] = qe.E();
         var10002[4] = this.c;
         gw.C(var11, var10001, var10002);
      }
   }

   public void tick() {
      List var34 = null;
      x var36 = null;
      int var10000 = (e.d ? 1 : 0);
      Minecraft var2 = V();
      boolean var1 = (var10000 != 0);
      Module var3 = this.Q.module();
      bd var4 = this.Q.highlight();
      x var28 = this;
      if (!var1) {
         this.X();
         if (var2.player.onGround()) {
            this.m = p.V(var2.player.getY());
         }

         var28 = this;
      }

      label187:
      if (!var1) {
         if (!Float.isNaN(var28.x)) {
            var28 = this;
            if (var1) {
               break label187;
            }

            if (!this.Q.outerView()) {
               this.l("the outer camera ended");
            }
         }

         var28 = this;
      }

      BlockPos var5 = var28.y;
      rj.A(var3);
      this.y = this.S = null;
      this.K = null;
      x var29 = this;
      if (!var1) {
         this.W = Float.NaN;
         if (!this.Q.ready()) {
            this.e();
            this.C("Paused: screen, movement, item use or another camera owns control");
            return;
         }

         var29 = this;
      }

      var10000 = (var29.Q.wantsFreeView() ? 1 : 0);
      if (!var1) {
         if (var10000 == 0) {
            qe.i(com.larpclient.qe.i.Q);
            this.l("no block to aim at");
         }

         var10000 = var2.player.tickCount;
      }

      if (var10000 < this.M) {
         var4.select(null);
         this.c = "Placement delay";
      } else {
         List var6 = this.c();
         List var31 = var6;
         if (!var1) {
            if (var6.isEmpty()) {
               this.e();
               this.C("No suitable blocks in held hands or hotbar");
               return;
            }

            var31 = this.Q();
         }

         List var7 = var31;
         ArrayList var8 = new ArrayList();
         double var9 = this.Q.range();
         boolean var11 = this.Q.autoSwitch();
         Iterator var12 = var7.iterator();

         label179:
         while (true) {
            Iterator var32 = var12;

            label176:
            while (var32.hasNext()) {
               Object var33 = var12.next();

               label173:
               while (true) {
                  var34 = (List)var33;
                  if (var1) {
                     break label179;
                  }

                  List var13 = var34;
                  Iterator var14 = var13.iterator();

                  while (true) {
                     if (!var14.hasNext()) {
                        break label173;
                     }

                     var32 = var14;
                     if (var1) {
                        continue label176;
                     }

                     BlockPos var15 = (BlockPos)var14.next();
                     if (rj.K(var15)) {
                        for (Item var17 : var6) {
                           var33 = var3;
                           if (var1) {
                              continue label173;
                           }

                           BlockHitResult var18 = rj.S(var3, var15, var17, var9, true, var11);
                           if (var18 != null) {
                              boolean var19 = rj.D(var3, var18.getBlockPos(), var9);
                              var8.add(new com.larpclient.loader.features.q5.x.a(var15, var17, var18.getBlockPos(), var18.getDirection(), var19));
                              if (var19) {
                                 break label176;
                              }
                              break;
                           }
                        }

                        if (var1) {
                           break label173;
                        }
                     }
                  }
               }

               if (var8.isEmpty() && !var1) {
                  continue label179;
               }
               break;
            }

            var34 = var8.stream().map(((com.larpclient.loader.features.q5.x)null).a::sentAim).toList();
            break;
         }

         int var37;
         label206: {
            int var20 = ((com.larpclient.loader.features.q5.p)null).Z(var34, var8.stream().map(((com.larpclient.loader.features.q5.x)null).a::pos).toList().indexOf(var5));
            label120:
            if (!var1) {
               int var26;
               label207: {
                  label128:
                  if (var20 >= 0) {
                     com.larpclient.loader.features.q5.x.a var21 = (com.larpclient.loader.features.q5.x.a)var8.get(var20);
                     BlockPos var23 = var21.pos();
                     float[] var35;
                     if (var21.sentAim()) {
                        BlockPos var10001 = var21.support();
                        Direction var10002 = var21.face();
                        int var10003 = this.E;
                        if (!var1) {
                           var10003 = this.E > 0 ? 1 : 0;
                        }

                        var35 = this.l(var10001, var10002, (var10003 != 0));
                     } else {
                        var35 = null;
                     }

                     label200: {
                        float[] var25 = var35;
                        var26 = var25 != null ? 1 : 0;
                        this.y = var23;
                        boolean var27 = rj.C(var3, var23, var21.item(), var9, true, var11, () -> {
                           boolean var2x = e.d;
                           boolean var10000x = this.Q.ready();
                           if (!var2x) {
                              if (!var10000x) {
                                 return false;
                              }

                              var10000x = var23.equals(this.y);
                           }

                           if (!var2x) {
                              if (!var10000x) {
                                 return false;
                              }

                              var10000x = this.u(var23);
                           }

                           return var2x ? var10000x : var10000x;
                        }, () -> var26, var3x -> {
                           boolean var4x = e.d;
                           x var10000x = this;
                           int var10001x = var2.player.tickCount;
                           if (!var4x) {
                              label27: {
                                 this.M = var2.player.tickCount + this.Q.delay() + 1;
                                 if (var3x) {
                                    var10000x = this;
                                    if (var4x) {
                                       break label27;
                                    }

                                    this.V++;
                                    if (!var2.player.onGround()) {
                                       var10000x = this;
                                       if (var4x) {
                                          break label27;
                                       }

                                       this.q++;
                                       if (var23.getY() < p.V(var2.player.getY())) {
                                          this.v++;
                                       }
                                    }
                                 }

                                 var10000x = this;
                              }

                              var10001x = var3x;
                           }

                           var10000x.c = var10001x != 0 ? "Bridging" : "Placement rejected; retrying";
                        });
                        if (!var1) {
                           if (!var27) {
                              this.y = null;
                              break label128;
                           }

                           var4.select(var23);
                           if (var1) {
                              break label200;
                           }
                        }

                        if (var26 != 0) {
                           this.K = var25;
                           this.E = 0;
                           if (!var1) {
                              break label207;
                           }
                        }

                        var36 = this;
                        var37 = this.C;
                        if (var1) {
                           break label206;
                        }

                        this.C++;
                        this.S = var21.support();
                     }

                     if (var21.sentAim()) {
                        this.E++;
                     }
                     break label207;
                  }

                  var4.select(null);
                  break label120;
               }

               var36 = this;
               var37 = var26;
               break label206;
            }

            BlockPos var22 = p.P(
               var7.stream().flatMap(Collection::stream).toList(),
               rj::K,
               rj::b,
               var4x -> rj.A(var3, var4x, Vec3.atCenterOf(var4x).subtract(var2.player.getEyePosition()), var9) != null
            );
            if (!var1) {
               if (var22 != null) {
                  this.S = var22;
                  float[] var24 = h_.J(var2.player.getEyePosition(), Vec3.atCenterOf(var22));
                  ((com.larpclient.rj.v)var3).aimPlacement(var24[0], var24[1]);
                  this.c = "Looking at the next support";
                  return;
               }

               this.C("Waiting for a reachable support face beneath your path");
            }

            return;
         }

         var36.c = var37 != 0 ? "Aiming at bridge block" : "Turning before the click";
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
