package com.larpclient.loader.features.q5;

import com.larpclient.gw;
import com.larpclient.p7;
import com.larpclient.qe;
import com.larpclient.loader.pr;
import com.larpclient.loader.pr.w;
import com.larpclient.mixin.FreecamConnectionAccessor;
import com.larpclient.module.d7;
import com.larpclient.module.w8;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientChunkCache;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.player.Input;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.phys.Vec3;

public final class q implements pr {
   private final v S = new v();
   private w C;
   private LocalPlayer T;
   private ClientLevel y;
   private v.r Z;
   private boolean R;
   private boolean m;
   private static  String[] a;
   private static  String[] b;

   public void start(w var1) {
      this.C = var1;
      Minecraft var2 = var1.client();
      this.T = var2.player;
      this.y = var2.level;
      boolean var3 = p7.R();
      qe.k(com.larpclient.qe.i.D);
      this.S.y(var3 ? w8.t() : v.q(w8.t(), this.T.input.keyPresses), this.Z(), var1.keepWalking());
      this.p(true, var3);
      this.w();
      this.z();
      gw.C("Freecam", "Detached camera acquired; activation={}, speed={}, smooth={}, carry={}, body keys={}", new Object[]{var1.activation(), var1.speed(), var1.smooth(), var1.keepWalking(), var1.keysMoveBody()});
      gw.a("Freecam", "Terrain visibility starts from loaded columns in view, including across unloaded camera chunks", new Object[0]);
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void stop(w var1) {
      q var19 = null;
      q var20 = null;
      this.C = var1;
      boolean var10000 = e.d;
      Minecraft var3 = var1.client();
      boolean var2 = var10000;
      boolean var7 = false /* VF: Semaphore variable */;

      label145: {
         try {
            var7 = true;
            var19 = this;
            label117:
            if (!var2) {
               if (this.y != null) {
                  var19 = this;
                  if (var2) {
                     break label117;
                  }

                  if (this.T != null) {
                     ChunkPos var4 = this.T.chunkPosition();
                     this.y.getChunkSource().updateViewCenter(var4.x(), var4.z());
                     this.y.getChunkSource().updateViewRadius(this.x());
                  }
               }

               var19 = this;
            }

            if (var2) {
               var7 = false;
               break label145;
            }

            if (var19.T == var3.player) {
               var19 = this;
               if (var2) {
                  var7 = false;
                  break label145;
               }

               if (this.y == var3.level) {
                  var19 = this;
                  if (var2) {
                     var7 = false;
                     break label145;
                  }

                  if (this.T != null) {
                     var19 = this;
                     if (var2) {
                        var7 = false;
                        break label145;
                     }

                     if (this.T.isAlive()) {
                        var20 = this;
                        label133:
                        if (!var2) {
                           if (this.R) {
                              var20 = this;
                              if (var2) {
                                 break label133;
                              }

                              if (this.T.getAbilities().mayfly) {
                                 var20 = this;
                                 if (var2) {
                                    break label133;
                                 }

                                 if (!this.T.getAbilities().flying) {
                                    this.T.getAbilities().flying = this.m;
                                 }
                              }
                           }

                           var20 = this;
                        }

                        var20.T.input.keyPresses = Input.EMPTY;
                        var7 = false;
                     } else {
                        var7 = false;
                     }
                  } else {
                     var7 = false;
                  }
               } else {
                  var7 = false;
               }
            } else {
               var7 = false;
            }
         } finally {
            if (var7) {
               if (!var2) {
                  this.R = false;
                  this.T = null;
                  this.y = null;
                  this.Z = null;
                  this.S.P();
                  qe.i(com.larpclient.qe.i.D);
                  if (var3.level != null) {
                     var3.levelRenderer.sectionOcclusionGraph().invalidate();
                  }

                  gw.C("Freecam", "Released camera, body input and chunk view", new Object[0]);
               }
            }
         }

         this.R = false;
         this.T = null;
         this.y = null;
         this.Z = null;
         var19 = this;
      }

      var19.S.P();
      if (!var2) {
         qe.i(com.larpclient.qe.i.D);
         if (var3.level != null) {
            var3.levelRenderer.sectionOcclusionGraph().invalidate();
         }

         gw.C("Freecam", "Released camera, body input and chunk view", new Object[0]);
      }
   }

   public void close() {
      boolean var1 = e.d;
      q var10000 = this;
      if (!var1) {
         if (this.C == null) {
            return;
         }

         var10000 = this;
      }

      if (!var1) {
         if (var10000.T == null) {
            return;
         }

         var10000 = this;
      }

      var10000.stop(this.C);
   }

   public void tick(w var1) {
      label15: {
         boolean var10000 = e.d;
         this.C = var1;
         boolean var2 = var10000;
         qe.k(com.larpclient.qe.i.D);
         this.p(false, false);
         this.w();
         double var3 = var1.guidedSpeed();
         double var5 = var3;
         if (!var2) {
            if (var3 > 0.0) {
               qe.w(var3 / 20.0, 1.0, false);
               if (!var2) {
                  break label15;
               }
            }

            var5 = this.S.d(var1.speed(), var1.resetScroll());
         }

         qe.w(var5, var1.vertical(), var1.smooth());
      }

      this.z();
   }

   public boolean sessionChanged(Minecraft var1) {
      boolean var2 = e.d;
      q var10000 = this;
      if (!var2) {
         if (this.T == null) {
            return false;
         }

         var10000 = this;
      }

      if (!var2) {
         if (var10000.T != var1.player) {
            return true;
         }

         var10000 = this;
      }

      return var10000.y != var1.level;
   }

   public Vec3 step(float var1, Input var2, double var3, double var5, boolean var7) {
      return v.u(var1, var2, var3, var5, var7);
   }

   public Input bodyInput(Input var1, boolean var2) {
      return this.S.L(var1, var2);
   }

   public Input previewBodyInput(Input var1, boolean var2) {
      return this.S.b(var1, var2);
   }

   public Vec2 moveVector(Input var1) {
      return v.K(var1);
   }

   public boolean scroll(double var1, double var3, boolean var5) {
      return this.S.w(var1, var3, var5);
   }

   public double speed(double var1, boolean var3) {
      return this.S.d(var1, var3);
   }

   public double guidedScroll(double var1, double var3) {
      return v.V(var1, var3);
   }

   public void resetScroll() {
      this.S.t();
   }

   public void clearWalking() {
      this.S.S();
   }

   public void serverAbilities() {
      this.R = false;
   }

   private boolean Z() {
      boolean var1 = e.d;
      LocalPlayer var10000 = this.T;
      if (!var1) {
         if (!this.T.isShiftKeyDown()) {
            return false;
         }

         var10000 = this.T;
      }

      boolean var2 = d7.k(var10000);
      return var1 ? var2 : !var2;
   }

   private void p(boolean var1, boolean var2) {
      boolean var3 = e.d;
      if (this.T != null) {
         float var4;
         boolean var10000;
         var4 = d7.a();
         var10000 = var2;
         label39:
         if (!var3) {
            if (!var2) {
               var10000 = Float.isNaN(var4);
               if (var3) {
                  break label39;
               }

               if (var10000) {
                  var10000 = false;
                  break label39;
               }
            }

            var10000 = true;
         }

         boolean var5 = var10000;
         v var6 = this.S;
         Input var10001 = var5 ? w8.t() : v.q(w8.t(), this.T.input.keyPresses);
         boolean var10002 = this.C.keepWalking();
         boolean var10003 = this.C.keysMoveBody();
         boolean var10004 = this.Z();
         Vec2 var10005 = var5 ? Vec2.ZERO : new Vec2(this.T.xxa, this.T.zza);
         Vec3 var10006 = this.T.getDeltaMovement();
         float var10007 = var4;
         if (!var3) {
            var10007 = Float.isNaN(var4) ? this.T.getYRot() : var4;
         }

         var6.A(var10001, var10002, var10003, var10004, var10005, var10006, var10007, var1);
      }
   }

   private void w() {
      boolean var1 = e.d;
      q var10000 = this;
      if (!var1) {
         if (this.T == null) {
            return;
         }

         var10000 = this;
      }

      if (!var1) {
         if (!var10000.T.getAbilities().mayfly) {
            return;
         }

         var10000 = this;
      }

      if (!var1) {
         if (!var10000.R) {
            this.m = this.T.getAbilities().flying;
            this.R = true;
         }

         var10000 = this;
      }

      var10000.T.getAbilities().flying = false;
   }

   private void z() {
      boolean var1 = e.d;
      q var10000 = this;
      if (!var1) {
         if (this.y == null) {
            return;
         }

         var10000 = this;
      }

      if (!var1) {
         if (var10000.T == null) {
            return;
         }

         var10000 = this;
      }

      ChunkPos var2 = var10000.T.chunkPosition();
      v.r var3 = v.X(qe.h(1.0F), var2.x(), var2.z(), this.C.chunks(), this.x());
      ClientChunkCache var4 = this.y.getChunkSource();
      var4.updateViewCenter(var3.x(), var3.z());
      if (!var1) {
         var4.updateViewRadius(var3.radius());
         if (var3.equals(this.Z)) {
            return;
         }

         this.C.client().levelRenderer.sectionOcclusionGraph().invalidate();
      }

      this.Z = var3;
   }

   private int x() {
      boolean var1 = e.d;
      q var10000 = this;
      if (!var1) {
         if (this.T == null) {
            return this.C.client().options.getEffectiveRenderDistance();
         }

         var10000 = this;
      }

      return ((FreecamConnectionAccessor)var10000.T.connection).larpServerChunkRadius();
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
