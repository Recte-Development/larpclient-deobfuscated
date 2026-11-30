package com.larpclient.loader.features.q8;

import com.larpclient.gw;
import com.larpclient.hp;
import com.larpclient.q_;
import com.larpclient.loader.fs;
import com.larpclient.module.w1;
import com.larpclient.module.x1;
import com.mojang.authlib.GameProfile;
import com.mojang.blaze3d.vertex.PoseStack;
import java.util.Arrays;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Supplier;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.player.RemotePlayer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.core.ClientAsset.ResourceTexture;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.util.Util;
import net.minecraft.world.entity.Avatar;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.PlayerModelType;
import net.minecraft.world.entity.player.PlayerSkin;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.joml.Quaternionf;
import org.joml.Vector3f;

public final class m5 implements fs {
   private static  UUID Z;
   private static final int Sb = -2000000003;
   private static Map<String, PlayerSkin> Sv;
   private static final long y = 600000000L;
   private static final byte h = 127;
   private static final double j = 12.0;
   private static final double D = 0.9;
   private static final double S = 0.55;
   static final double v = 0.32;
   private static final double d = 0.95;
   private static final double P = 0.2;
   private static final int Si = 20;
   private static final int g = 100;
   private static final int So = 5;
   private static final int n = 40;
   private static final double Sf = 0.54;
   private static final double z = 0.28;
   private static final int L = 8;
   private static  String f;
   private static  com.larpclient.k9.l[] V;
   private static final int G = 16748487;
   public static final float W = 1.3F;
   public static final float x = 0.16F;
   public static final float Y = 1.2F;
   public static final float X = 1.72F;
   public static final float q = 0.2F;
   public static final float S0 = 1.05F;
   private static final float N = 0.45F;
   private static final float l = -0.12F;
   private static final float S4 = 0.08F;
   private static final float Q = 0.045F;
   private static final float H = 0.16F;
   private static  String[] SS;
   private static  String[] B;
   private static  String[] S3;
   private static  String[] K;
   private static  String[] b;
   private final RandomSource C = RandomSource.create();
   private com.larpclient.loader.fs.s m;
   private m5.f U;
   private m5.p E = ((m5.p)null).l;
   private float I;
   private float e;
   private float J;
   private int u;
   private int Sd;
   private int SW;
   private int M;
   private int k;
   private boolean p;
   private boolean T;
   private boolean Sg;
   private boolean R;
   private Vec3 a;
   private boolean A;
   private LocalPlayer c;
   private Vec3 r;
   private Vec3 i;
   private float s;
   private int F;
   private Supplier<PlayerSkin> Sj;
   private String o = "";
   private String O = "";
   private String SV = "";
   private long w;
   private long t;
   private static  String[] ab;
   private static  String[] bb;

   private static Minecraft C() {
      return Minecraft.getInstance();
   }

   public String status() {
      int var1 = __$h.e;
      m5 var10000 = this;
      if (var1 == 0) {
         if (!this.SV.isEmpty()) {
            return this.SV;
         }

         var10000 = this;
      }

      if (var1 == 0) {
         if (var10000.Sg) {
            return "Dancing";
         }

         var10000 = this;
      }

      if (var1 == 0) {
         switch (var10000.E) {
            case l:
               var10000 = this;
               break;
            case V:
               return "Coming for a hug";
            case P:
            case E:
               return "Hugging";
            case r:
               return "Walking in front";
            case K:
            case g:
               return "Cracking Girlfriend";
            default:
               throw new MatchException(null, null);
         }
      }

      return var10000.u <= 0 ? "Wants a hug" : "Following";
   }

   public boolean isGirlfriend(String var1) {
      int var2 = __$h.e;
      m5 var10000 = this;
      if (var2 == 0) {
         if (this.U == null) {
            return false;
         }

         var10000 = this;
      }

      boolean var3 = var10000.U.getGameProfile().name().equals(var1);
      return var2 != 0 ? var3 : var3;
   }

   public boolean owns(Object var1) {
      int var2 = __$h.e;
      m5 var10000 = this;
      if (var2 == 0) {
         if (this.U == null) {
            return false;
         }

         var10000 = this;
      }

      return var10000.U == var1;
   }

   public void spawn(LocalPlayer var1, com.larpclient.loader.fs.s var2) {
      this.m = var2;
      this.I = var1.getYRot();
      this.E = ((m5.p)null).l;
      this.SW = this.Sd = 0;
      this.p = this.Sg = this.R = false;
      this.T = d(var2.hugKey());
      this.A = d(var2.crackingKey());
      this.u = this.d();
      this.k = this.T();
      this.S(var1);
      this.o = this.K();
      this.w = System.nanoTime() - 600000000L;
      this.V(SS);
      gw.a("FakeGirlfriend", "Spawned {} (skin {}, height {}%, first hug in {} ticks)", new Object[]{var2.name(), var2.skin(), Math.round(var2.height()), this.u});
   }

   public void remove() {
      int var1 = __$h.e;
      m5 var10000 = this;
      if (var1 == 0) {
         if (this.U != null) {
            this.U.discard();
         }

         this.U = null;
         this.E = ((m5.p)null).l;
         this.Sg = false;
         this.o();
         this.t++;
         this.Sj = null;
         this.O = "";
         var10000 = this;
      }

      var10000.SV = "";
      gw.a("FakeGirlfriend", "Removed", new Object[0]);
   }

   public void tick(LocalPlayer var1, ClientLevel var2, com.larpclient.loader.fs.s var3) {
      m5 var13 = null;
      m5 var14 = null;
      boolean var15 = false;
      m5 var16 = null;
      int var19 = 0;
      int var22 = 0;
      m5 var26 = null;
      int var10000 = __$h.e;
      this.m = var3;
      int var4 = var10000;
      if (var1 != null && var2 != null) {
         label318: {
            label317: {
               var13 = this;
               label316:
               if (var4 == 0) {
                  if (this.U != null) {
                     var13 = this;
                     if (var4 != 0) {
                        break label316;
                     }

                     if (!this.U.isRemoved()) {
                        var14 = this;
                        if (var4 != 0) {
                           break label318;
                        }

                        if (this.U.level() == var2) {
                           break label317;
                        }
                     }
                  }

                  gw.a("FakeGirlfriend", "Respawning {} in the current level", new Object[]{var3.name()});
                  var13 = this;
               }

               var13.S(var1);
            }

            var14 = this;
         }

         boolean var5;
         boolean var6;
         boolean var7;
         label302: {
            label324: {
               var14.d();
               var5 = d(var3.hugKey());
               var6 = d(var3.crackingKey());
               var7 = C().gui.screen() == null;
               var15 = var6;
               if (var4 == 0) {
                  if (!var6) {
                     break label324;
                  }

                  var15 = this.A;
               }

               if (var4 == 0) {
                  if (var15) {
                     break label324;
                  }

                  var15 = var7;
               }

               if (var4 != 0) {
                  break label302;
               }

               if (var15) {
                  var15 = true;
                  break label302;
               }
            }

            var15 = false;
         }

         boolean var8 = var15;
         if (var4 == 0) {
            label284: {
               if (var5) {
                  var16 = this;
                  if (var4 != 0) {
                     break label284;
                  }

                  label281:
                  if (!this.T) {
                     boolean var17 = var7;
                     if (var4 == 0) {
                        if (!var7) {
                           break label281;
                        }

                        var17 = var8;
                     }

                     if (!var17) {
                        this.q();
                     }
                  }
               }

               this.T = var5;
               var16 = this;
            }

            var16.A = var6;
         }

         x1 var9;
         label272: {
            label325: {
               var9 = x1.h();
               x1 var18 = var9;
               if (var4 == 0) {
                  if (var9 == null) {
                     break label325;
                  }

                  var18 = var9;
               }

               if (var4 == 0) {
                  if (!var18.isRuntimeActive()) {
                     break label325;
                  }

                  var18 = var9;
               }

               var19 = (var18.k() ? 1 : 0);
               if (var4 != 0) {
                  break label272;
               }

               if (var19 != 0) {
                  var19 = 1;
                  break label272;
               }
            }

            var19 = 0;
         }

         int var10;
         label256: {
            label326: {
               var10 = var19;
               LocalPlayer var20 = this.c;
               if (var4 == 0) {
                  if (this.c == null) {
                     break label326;
                  }

                  var20 = var1;
               }

               label327: {
                  if (var4 == 0) {
                     if (var20 != this.c) {
                        break label327;
                     }

                     var20 = var1;
                  }

                  if (var4 == 0) {
                     if (!var20.isAlive()) {
                        break label327;
                     }

                     var20 = var1;
                  }

                  double var30;
                  var10000 = (var30 = var20.position().distanceToSqr(this.r) - 144.0) == 0.0 ? 0 : (var30 < 0.0 ? -1 : 1);
                  if (var4 != 0) {
                     break label256;
                  }

                  if (var10000 <= 0) {
                     break label326;
                  }
               }

               this.p(((m5.p)null).l, "animation context changed");
            }

            var10000 = (var3.copyEmotes() ? 1 : 0);
         }

         label233: {
            label232: {
               if (var4 == 0) {
                  if (var10000 == 0) {
                     break label232;
                  }

                  var10000 = var10;
               }

               if (var10000 != 0 && this.c == null) {
                  var22 = 1;
                  break label233;
               }
            }

            var22 = 0;
         }

         byte var11 = var22;
         int var23 = var11;
         if (var4 == 0) {
            if (var11 != (byte)(this.Sg ? 1 : 0)) {
               this.Sg = (var11 != 0);
               gw.a("FakeGirlfriend", var11 != 0 ? "Dancing along with {}" : "Emote over, back to {}", new Object[]{var11 != 0 ? var9.J() : "following"});
            }

            double var31;
            var23 = (var31 = var1.getDeltaMovement().horizontalDistanceSqr() - 0.001) == 0.0 ? 0 : (var31 < 0.0 ? -1 : 1);
         }

         if (var4 == 0) {
            var23 = var23 > 0 ? 1 : 0;
         }

         byte var12;
         int var10001;
         var12 = (byte)var23;
         var10001 = var12;
         label220:
         if (var4 == 0) {
            if (var12 == 0) {
               var10001 = (var1.onGround() ? 1 : 0);
               if (var4 != 0) {
                  break label220;
               }

               if (var10001 != 0) {
                  var10001 = (var1.isUsingItem() ? 1 : 0);
                  if (var4 != 0) {
                     break label220;
                  }

                  label211:
                  if (var10001 == 0) {
                     var10001 = (var1.isPassenger() ? 1 : 0);
                     if (var4 == 0) {
                        if (var10001 != 0) {
                           break label211;
                        }

                        var10001 = this.Sd;
                     }

                     var10001 += 1;
                     break label220;
                  }
               }
            }

            var10001 = 0;
         }

         this.Sd = var10001;
         this.I = Mth.rotLerp(var12 != 0 ? 0.25F : 0.08F, this.I, var1.getYRot());
         this.U.x();
         m5 var24 = this;
         if (var4 == 0) {
            if (this.Sg) {
               m5 var28 = this;
               if (var4 == 0) {
                  if (this.E != ((m5.p)null).l) {
                     this.p(((m5.p)null).l, "emote started");
                  }

                  var28 = this;
               }

               var28.M$V(var1);
               return;
            }

            var24 = this;
         }

         label199: {
            label198: {
               label197: {
                  label196: {
                     label195: {
                        label194: {
                           label193: {
                              label192: {
                                 label191:
                                 if (var4 == 0) {
                                    var24.R = false;
                                    if (var8) {
                                       var23 = var10;
                                       if (var4 != 0) {
                                          break label192;
                                       }

                                       if (var10 == 0) {
                                          var24 = this;
                                          if (var4 != 0) {
                                             break label191;
                                          }

                                          if (this.c == null) {
                                             this.v(var1);
                                          }
                                       }
                                    }

                                    var26 = this;
                                    if (var4 != 0) {
                                       break label193;
                                    }

                                    this.SW++;
                                    var24 = this;
                                 }

                                 var23 = var24.E.ordinal();
                              }

                              switch (var23) {
                                 case 0:
                                    var26 = this;
                                    break;
                                 case 1:
                                    break label194;
                                 case 2:
                                    break label195;
                                 case 3:
                                    break label196;
                                 case 4:
                                    break label197;
                                 case 5:
                                    break label198;
                                 case 6:
                                    break label199;
                                 default:
                                    return;
                              }
                           }

                           var26.U(var1, (var12 != 0));
                           if (var4 == 0) {
                              return;
                           }
                        }

                        this.m(var1);
                        if (var4 == 0) {
                           return;
                        }
                     }

                     this.P(var1);
                     if (var4 == 0) {
                        return;
                     }
                  }

                  this.y(var1);
                  if (var4 == 0) {
                     return;
                  }
               }

               this.N(var1);
               if (var4 == 0) {
                  return;
               }
            }

            this.j(var1);
            if (var4 == 0) {
               return;
            }
         }

         m5 var27 = this;
         if (var4 == 0) {
            if (this.SW < 5) {
               return;
            }

            var27 = this;
         }

         var27.p(((m5.p)null).l, "animation released");
      }
   }

   public void hugEveryChanged(com.larpclient.loader.fs.s var1) {
      this.m = var1;
      this.u = Math.min(this.u, this.d());
   }

   private static boolean d(int var0) {
      int var10000 = __$h.e;
      Minecraft var2 = C();
      int var1 = var10000;
      if (q_.l(var0)) {
         Minecraft var3 = var2;
         if (var1 == 0) {
            if (var2.getWindow() == null) {
               return false;
            }

            var3 = var2;
         }

         if (var1 == 0) {
            if (!var3.isWindowActive()) {
               return false;
            }

            var3 = var2;
         }

         boolean var4 = q_.i(var3.getWindow().handle(), var0);
         if (var1 != 0) {
            return var4;
         }

         if (var4) {
            return true;
         }
      }

      return false;
   }

   private void q() {
      int var1 = __$h.e;
      m5 var10000 = this;
      if (var1 == 0) {
         if (this.E != ((m5.p)null).l) {
            return;
         }

         var10000 = this;
      }

      if (var1 == 0) {
         if (var10000.Sg) {
            return;
         }

         this.u = 0;
         var10000 = this;
      }

      var10000.p = true;
      gw.a("FakeGirlfriend", "Hug asked for with the key", new Object[0]);
   }

   private int d() {
      int var1 = (int)Math.round(this.m.hugEvery() * 20.0);
      return Math.max(20, var1 + this.C.nextInt(var1 / 2 + 1) - var1 / 4);
   }

   private int T() {
      return 1800 + this.C.nextInt(1800);
   }

   private void p(m5.p var1, String var2) {
      m5 var4;
      label25: {
         int var3 = __$h.e;
         var4 = this;
         if (var3 == 0) {
            if (this.E == var1) {
               return;
            }

            gw.a("FakeGirlfriend", "{} -> {} after {} ticks: {}", new Object[]{this.E, var1, this.SW, var2});
            var4 = this;
            if (var3 != 0) {
               break label25;
            }

            this.E = var1;
            var4 = this;
         }

         var4.SW = 0;
         if (var1 != ((m5.p)null).l) {
            return;
         }

         var4 = this;
      }

      var4.o();
   }

   private void U(LocalPlayer var1, boolean var2) {
      int var3;
      label113: {
         int var10000 = __$h.e;
         Vec3 var4 = this.o(var1);
         var3 = var10000;
         double var14;
         var10000 = (var14 = this.U.position().distanceToSqr(var4) - 144.0) == 0.0 ? 0 : (var14 < 0.0 ? -1 : 1);
         if (var3 == 0) {
            if (var10000 > 0) {
               this.U.getInterpolation().cancel();
               this.U.snapTo(var4.x, var4.y, var4.z, var1.getYRot(), 0.0F);
               this.U.setOldPosAndRot();
               if (var3 == 0) {
                  break label113;
               }
            }

            var10000 = (var2 ? 1 : 0);
         }

         float var5 = var10000 != 0 ? var1.getYRot() : com.larpclient.loader.features.q8.e.q(this.U, var1);
         this.U.moveOrInterpolateTo(var4, var5, var2 != false ? 0.0F : com.larpclient.loader.features.q8.e.A(this.U, var1));
      }

      this.U.lerpHeadTo(var2 != false ? var1.getYHeadRot() : com.larpclient.loader.features.q8.e.q(this.U, var1), 3);
      m5 var12 = this;
      if (var3 == 0) {
         this.J(var1.isShiftKeyDown());
         if (this.u > 0) {
            this.u--;
         }

         var12 = this;
      }

      if (var3 == 0) {
         if (var12.M > 0) {
            this.M--;
         }

         var12 = this;
      }

      if (var3 == 0) {
         if (--var12.k <= 0) {
            this.k = this.T();
            this.V(b);
         }

         var12 = this;
      }

      if (var3 == 0) {
         if (var12.u > 0) {
            return;
         }

         var12 = this;
      }

      if (var3 == 0) {
         if (var12.M > 0) {
            return;
         }

         var12 = this;
      }

      int var10001 = (this.p ? 1 : 0);
      if (var3 == 0) {
         var10001 = this.p ? 1 : 20;
      }

      if (var12.Sd >= var10001) {
         Vec3 var10 = null;
         float[] var6 = new float[]{0.0F, 90.0F, -90.0F, 180.0F};
         int var7 = var6.length;
         int var8 = 0;

         while (true) {
            label83:
            if (var8 < var7) {
               float var9 = var6[var8];
               if (var3 == 0) {
                  var10 = i(var1, var1.getYRot() + var9);
                  if (var3 != 0) {
                     break;
                  }

                  if (var10 != null) {
                     this.e = var1.getYRot() + var9;
                     if (var3 == 0) {
                        break label83;
                     }
                  }

                  var8++;
               }

               if (var3 == 0) {
                  continue;
               }
            }

            if (var10 == null) {
               this.M = 40;
               gw.a("FakeGirlfriend", "No room to hug here; trying again in {} ticks", new Object[]{40});
               return;
            }

            this.a = this.U.position();
            this.p = false;
            this.V(B);
            this.p(((m5.p)null).V, "wants a hug");
            break;
         }
      }
   }

   private void m(LocalPlayer var1) {
      float var14 = 0;
      int var2 = __$h.e;
      m5 var10000 = this;
      if (var2 == 0) {
         if (this.Sd != 0) {
            Vec3 var3;
            label96: {
               var3 = i(var1, this.e);
               if (var2 == 0) {
                  if (var3 != null) {
                     var10000 = this;
                     if (var2 != 0) {
                        break label96;
                     }

                     if (this.SW <= 100) {
                        Vec3 var4 = var3.subtract(this.a);
                        double var5 = var4.length();
                        double var16;
                        int var12 = (var16 = var5 - 0.2) == 0.0 ? 0 : (var16 < 0.0 ? -1 : 1);
                        if (var2 == 0) {
                           var12 = var12 <= 0 ? 1 : 0;
                        }

                        int var7 = var12;
                        Vec3 var8 = var7 != 0 ? var3 : this.a.add(var4.scale(0.2 / var5));
                        Vec3 var9 = var7 != 0 ? null : com.larpclient.loader.features.q8.e.Z(var1, var8);
                        Vec3 var10001 = var9;
                        if (var2 == 0) {
                           var10001 = var9 != null ? var9 : var8;
                        }

                        label84: {
                           this.a = var10001;
                           double var13 = var5;
                           if (var2 == 0) {
                              if (!(var5 > 1.0E-4)) {
                                 var14 = this.U.getYRot();
                                 break label84;
                              }

                              var13 = Mth.atan2(var4.z, var4.x) * 180.0F / (float)Math.PI;
                           }

                           var14 = (float)var13 - 90.0F;
                        }

                        float var10 = var14;
                        this.U.moveOrInterpolateTo(this.a, var7 != 0 ? com.larpclient.loader.features.q8.e.q(this.U, var1) : var10, 0.0F);
                        var10000 = this;
                        if (var2 == 0) {
                           this.U.lerpHeadTo(com.larpclient.loader.features.q8.e.q(this.U, var1), 3);
                           this.J(false);
                           if (var7 == 0) {
                              return;
                           }

                           var10000 = this;
                        }

                        if (var2 == 0) {
                           if (!(var10000.U.position().distanceToSqr(var3) < 0.0025000000000000005)) {
                              return;
                           }

                           var10000 = this;
                        }

                        if (var2 == 0) {
                           if (var10000.m.hearts()) {
                              this.f(var1, 3);
                           }

                           var10000 = this;
                        }

                        var10000.p(((m5.p)null).P, "reached you");
                        return;
                     }
                  }

                  this.M = 40;
               }

               var10000 = this;
            }

            var10000.p(((m5.p)null).l, var3 == null ? "hug spot blocked" : "could not reach you");
            return;
         }

         this.M = 40;
         var10000 = this;
      }

      var10000.p(((m5.p)null).l, "you moved");
   }

   private void P(LocalPlayer var1) {
      int var2 = __$h.e;
      m5 var10000 = this;
      if (var2 == 0) {
         this.B(var1);
         if (h(var1.position(), this.U.position()) > 0.95) {
            this.V(K);
            this.j("you walked away");
            return;
         }

         var10000 = this;
      }

      label34:
      if (var2 == 0) {
         if (var10000.m.hearts()) {
            var10000 = this;
            if (var2 != 0) {
               break label34;
            }

            if (this.SW % 6 == 0) {
               this.f(var1, 1);
            }
         }

         var10000 = this;
      }

      if (var2 == 0) {
         if (var10000.SW < Math.round(this.m.hugLength() * 20.0)) {
            return;
         }

         this.V(S3);
         var10000 = this;
      }

      var10000.j("hug finished");
   }

   private void j(String var1) {
      this.u = this.d();
      this.p(((m5.p)null).E, var1);
   }

   private void y(LocalPlayer var1) {
      int var2 = __$h.e;
      m5 var10000 = this;
      if (var2 == 0) {
         this.B(var1);
         if (this.SW < 5) {
            return;
         }

         var10000 = this;
      }

      var10000.p(((m5.p)null).l, "let go");
   }

   private void B(LocalPlayer var1) {
      float var2 = com.larpclient.loader.features.q8.e.q(this.U, var1);
      this.U.moveOrInterpolateTo(this.U.position(), var2, com.larpclient.loader.features.q8.e.A(this.U, var1));
      this.U.lerpHeadTo(var2, 2);
      this.U.setYBodyRot(var2);
      this.J(false);
   }

   private void v(LocalPlayer var1) {
      m5 var8 = null;
      m5 var9 = null;
      int var2 = __$h.e;
      LocalPlayer var10000 = var1;
      if (var2 == 0) {
         if (!M(var1)) {
            gw.a("FakeGirlfriend", "Cracking Girlfriend needs a standing player", new Object[0]);
            return;
         }

         var10000 = var1;
      }

      Vec3 var3 = var10000.position();
      float var4 = var1.getYRot();
      float var5 = var4 * (float) (Math.PI / 180.0);
      Vec3 var6 = var3.add(-Mth.sin(var5) * 0.54, 0.0, Mth.cos(var5) * 0.54);
      m5 var7 = this;
      if (var2 == 0) {
         if (!this.s(var3, var6)) {
            gw.a("FakeGirlfriend", "No room in front for Cracking Girlfriend", new Object[0]);
            return;
         }

         var7 = this;
      }

      label44: {
         label43: {
            label50: {
               if (var2 == 0) {
                  if (var7.U.position().distanceToSqr(var6) > 144.0) {
                     return;
                  }

                  var8 = this;
                  if (var2 != 0) {
                     break label50;
                  }

                  this.c = var1;
                  this.r = var3;
                  this.i = var6;
                  this.s = var4;
                  this.a = this.U.position();
                  var7 = this;
               }

               if (var7.E != ((m5.p)null).V) {
                  var9 = this;
                  if (var2 != 0) {
                     break label44;
                  }

                  if (this.E != ((m5.p)null).P) {
                     break label43;
                  }
               }

               var8 = this;
            }

            var8.u = this.d();
         }

         this.M = Math.max(this.M, 40);
         var9 = this;
      }

      var9.p(((m5.p)null).r, "Cracking Girlfriend key pressed");
   }

   private static boolean M(LocalPlayer var0) {
      int var1 = __$h.e;
      LocalPlayer var10000 = var0;
      if (var1 == 0) {
         if (!var0.onGround()) {
            return false;
         }

         var10000 = var0;
      }

      if (var1 == 0) {
         if (var10000.getPose() != Pose.STANDING) {
            return false;
         }

         var10000 = var0;
      }

      if (var1 == 0) {
         if (var10000.isPassenger()) {
            return false;
         }

         var10000 = var0;
      }

      boolean var2 = var10000.isUsingItem();
      return var1 != 0 ? var2 : !var2;
   }

   private boolean s(Vec3 var1, Vec3 var2) {
      AABB var4 = this.U.getDimensions(Pose.STANDING).makeBoundingBox(var2.x, var2.y, var2.z);
      int var10000 = __$h.e;
      Vec3 var5 = var2.subtract(var1).scale(1.6666666666666665);
      int var3 = var10000;
      Iterable var6 = this.U.level().getBlockCollisions(this.U, var4.move(0.0, -0.05, 0.0));
      if (var3 == 0) {
         if (!var6.iterator().hasNext()) {
            return false;
         }

         var6 = this.U.level().getBlockCollisions(this.U, var4.expandTowards(var5));
      }

      boolean var7 = var6.iterator().hasNext();
      return var3 != 0 ? var7 : !var7;
   }

   private boolean D(LocalPlayer var1) {
      int var10000 = __$h.e;
      double var3 = var1.getX() - this.r.x;
      int var2 = var10000;
      double var5 = var1.getZ() - this.r.z;
      double var8;
      var10000 = (var8 = var3 * var3 + var5 * var5 - 0.07840000000000001) == 0.0 ? 0 : (var8 < 0.0 ? -1 : 1);
      if (var2 == 0) {
         var10000 = var10000 > 0 ? 1 : 0;
      }

      return (var10000 != 0);
   }

   private void N(LocalPlayer var1) {
      m5 var10000;
      int var2 = __$h.e;
      var10000 = this;
      label72:
      if (var2 == 0) {
         if (this.SW <= 100) {
            var10000 = this;
            if (var2 != 0) {
               break label72;
            }

            label79:
            if (!this.D(var1)) {
               var10000 = this;
               if (var2 == 0) {
                  if (!this.s(this.r, this.i)) {
                     break label79;
                  }

                  var10000 = this;
               }

               Vec3 var3 = var10000.i.subtract(this.a);
               double var4 = var3.length();
               double var13;
               int var10 = (var13 = var4 - 0.2) == 0.0 ? 0 : (var13 < 0.0 ? -1 : 1);
               if (var2 == 0) {
                  var10 = var10 <= 0 ? 1 : 0;
               }

               int var6;
               label67: {
                  var6 = var10;
                  if (var6 == 0) {
                     Vec3 var7 = com.larpclient.loader.features.q8.e.Z(var1, this.a.add(var3.scale(0.2 / var4)));
                     if (var2 == 0) {
                        if (var7 == null) {
                           this.p(((m5.p)null).l, "approach blocked");
                           return;
                        }

                        this.a = var7;
                     }

                     if (var2 == 0) {
                        break label67;
                     }
                  }

                  this.a = this.i;
               }

               label90: {
                  float var8 = var6 != 0 ? this.s : (float)(Mth.atan2(var3.z, var3.x) * 180.0F / (float)Math.PI) - 90.0F;
                  m5.f var11 = this.U;
                  if (var2 == 0) {
                     this.U.moveOrInterpolateTo(this.a, var8, 0.0F);
                     this.U.lerpHeadTo(var8, 3);
                     this.J(false);
                     if (var6 == 0) {
                        return;
                     }

                     var10000 = this;
                     if (var2 != 0) {
                        break label90;
                     }

                     var11 = this.U;
                  }

                  if (!(var11.position().distanceToSqr(this.i) < 0.0025000000000000005)) {
                     return;
                  }

                  var10000 = this;
               }

               if (var2 == 0) {
                  if (!(Math.abs(Mth.wrapDegrees(var10000.s - this.U.getYRot())) < 12.0F)) {
                     return;
                  }

                  this.U.setYBodyRot(this.s);
                  var10000 = this;
               }

               var10000.p(((m5.p)null).K, "reached you");
               return;
            }
         }

         var10000 = this;
      }

      var10000.p(((m5.p)null).l, "approach interrupted");
   }

   private void j(LocalPlayer var1) {
      int var2 = __$h.e;
      m5 var10000 = this;
      if (var2 == 0) {
         if (this.SW >= 13) {
            this.SW -= 8;
         }

         var10000 = this;
      }

      if (var2 == 0) {
         if (!var10000.D(var1)) {
            return;
         }

         this.F = this.SW;
         var10000 = this;
      }

      var10000.p(((m5.p)null).g, "you moved away");
   }

   private void o() {
      this.c = null;
      this.r = null;
      this.i = null;
   }

   private void M$V(LocalPlayer var1) {
      int var2 = __$h.e;
      m5 var10000 = this;
      if (var2 == 0) {
         if (!this.R) {
            this.J = var1.getYRot();
         }

         this.R = true;
         this.U.moveOrInterpolateTo(this.U.position(), this.J, 0.0F);
         this.U.lerpHeadTo(this.J, 3);
         this.U.setYBodyRot(this.J);
         var10000 = this;
      }

      var10000.J(false);
   }

   private void J(boolean var1) {
      this.U.setShiftKeyDown(var1);
      this.U.setPose(var1 ? Pose.CROUCHING : Pose.STANDING);
   }

   private Vec3 o(LocalPlayer var1) {
      float var3 = this.I * (float) (Math.PI / 180.0);
      double var4 = Mth.cos(var3);
      double var6 = Mth.sin(var3);
      int var10000 = __$h.e;
      double var8 = -Mth.sin(var3);
      double var10 = Mth.cos(var3);
      int var2 = var10000;
      double[] var12 = new double[]{0.9, -0.9, 0.0};
      int var13 = var12.length;
      int var14 = 0;

      while (var14 < var13) {
         double var15 = var12[var14];
         double var20 = var15;
         if (var2 == 0) {
            var20 = var15 == 0.0 ? 1.4500000000000002 : 0.55;
         }

         double var17 = var20;
         Vec3 var19 = com.larpclient.loader.features.q8.e.Z(
            var1, new Vec3(var1.getX() + var4 * var15 - var8 * var17, var1.getY(), var1.getZ() + var6 * var15 - var10 * var17)
         );
         if (var2 == 0) {
            if (var19 != null) {
               return var19;
            }

            var14++;
         }

         if (var2 != 0) {
            break;
         }
      }

      return new Vec3(var1.getX() + var4 * 0.9 - var8 * 0.55, var1.getY(), var1.getZ() + var6 * 0.9 - var10 * 0.55);
   }

   private static Vec3 i(LocalPlayer var0, float var1) {
      float var3 = var1 * (float) (Math.PI / 180.0);
      int var2 = __$h.e;
      Vec3 var4 = new Vec3(var0.getX() - Mth.sin(var3) * 0.32, var0.getY(), var0.getZ() + Mth.cos(var3) * 0.32);
      Vec3 var5 = com.larpclient.loader.features.q8.e.Z(var0, var4);
      Vec3 var10000 = var5;
      if (var2 == 0) {
         if (var5 == null) {
            return null;
         }

         var10000 = var5;
      }

      if (var2 != 0) {
         return var10000;
      } else {
         return Math.abs(var10000.y - var0.getY()) < 0.05 ? var5 : null;
      }
   }

   private static double h(Vec3 var0, Vec3 var1) {
      double var2 = var0.x - var1.x;
      double var4 = var0.z - var1.z;
      return Math.sqrt(var2 * var2 + var4 * var4);
   }

   private void f(LocalPlayer var1, int var2) {
      ClientLevel var4 = C().level;
      int var10000 = __$h.e;
      double var5 = (var1.getX() + this.U.getX()) / 2.0;
      double var7 = (var1.getZ() + this.U.getZ()) / 2.0;
      double var9 = Math.max(var1.getEyeY(), this.U.getEyeY()) + 0.45;
      int var11 = 0;
      int var3 = var10000;

      while (var11 < var2) {
         var4.addParticle(
            ParticleTypes.HEART,
            var5 + (this.C.nextDouble() - 0.5) * 0.6,
            var9 + this.C.nextDouble() * 0.25,
            var7 + (this.C.nextDouble() - 0.5) * 0.6,
            0.0,
            0.02,
            0.0
         );
         var11++;
         if (var3 != 0) {
            break;
         }
      }
   }

   private void V(String[] var1) {
      LocalPlayer var2 = C().player;
      if (this.m.messages() && var2 != null) {
         String var3 = var1[this.C.nextInt(var1.length)];
         var2.sendSystemMessage(Component.literal("<").append(Component.literal(this.m.name()).withColor(16748487)).append(Component.literal("> " + var3)));
      }
   }

   private void S(LocalPlayer var1) {
      int var2;
      label21: {
         var2 = __$h.e;
         m5 var10000 = this;
         if (var2 == 0) {
            if (this.U == null) {
               break label21;
            }

            var10000 = this;
         }

         var10000.U.discard();
      }

      ClientLevel var3 = C().level;
      m5.f var4 = new m5.f(var3, new GameProfile(Z, this.m.name()));
      var4.setId(-2000000003);
      Vec3 var5 = this.o(var1);
      var4.snapTo(var5.x, var5.y, var5.z, var1.getYRot(), 0.0F);
      var4.setYHeadRot(var1.getYRot());
      if (var2 == 0) {
         var4.setYBodyRot(var1.getYRot());
         this.U = var4;
         this.resize(this.m);
         this.R = false;
         if (this.E != ((m5.p)null).l) {
            this.p(((m5.p)null).l, "respawned");
         }

         var3.addEntity(var4);
      }
   }

   public void rename(LocalPlayer var1, com.larpclient.loader.fs.s var2) {
      int var3 = __$h.e;
      m5 var10000 = this;
      if (var3 == 0) {
         this.m = var2;
         if (this.U == null) {
            return;
         }

         var10000 = this;
      }

      m5.f var4 = var10000.U;
      if (var3 == 0) {
         if (var1 == null) {
            return;
         }

         this.S(var1);
         this.U.snapTo(var4.getX(), var4.getY(), var4.getZ(), var4.getYRot(), var4.getXRot());
         this.U.setOldPosAndRot();
         this.U.setYHeadRot(var4.getYHeadRot());
         this.U.setYBodyRot(var4.yBodyRot);
         gw.a("FakeGirlfriend", "Renamed to {}", new Object[]{var2.name()});
      }
   }

   public void resize(com.larpclient.loader.fs.s var1) {
      int var10000 = __$h.e;
      this.m = var1;
      int var2 = var10000;
      m5 var4 = this;
      if (var2 == 0) {
         if (this.U == null) {
            return;
         }

         var4 = this;
      }

      AttributeInstance var3 = var4.U.getAttribute(Attributes.SCALE);
      AttributeInstance var5 = var3;
      if (var2 == 0) {
         if (var3 == null) {
            return;
         }

         var5 = var3;
      }

      var5.setBaseValue(var1.height() / 100.0);
   }

   private String K() {
      int var1 = __$h.e;
      m5 var10000 = this;
      if (var1 == 0) {
         if (!this.m.skin().equalsIgnoreCase("From Name")) {
            return "";
         }

         var10000 = this;
      }

      return var10000.m.name();
   }

   private void d$V() {
      long var10 = 0;
      int var10000 = __$h.e;
      String var2 = this.K();
      int var1 = var10000;
      long var3 = System.nanoTime();
      String var8 = var2;
      m5 var10001 = this;
      if (var1 == 0) {
         if (!var2.equals(this.o)) {
            this.o = var2;
            this.w = var3;
         }

         var8 = var2;
         var10001 = this;
      }

      label43: {
         byte var9 = (byte)(var8.equals(var10001.O) ? 1 : 0);
         if (var1 == 0) {
            if (var9 != 0) {
               return;
            }

            var10 = var3;
            if (var1 != 0) {
               break label43;
            }

            long var11;
            var9 = (byte)((var11 = var3 - this.w - 600000000L) == 0L ? 0 : (var11 < 0L ? -1 : 1));
         }

         if (var9 < 0) {
            return;
         }

         var10 = ++this.t;
      }

      long var5 = var10;
      this.O = var2;
      if (var1 == 0) {
         this.Sj = null;
         this.SV = "";
         if (var2.isEmpty()) {
            return;
         }

         this.SV = "Looking up " + var2 + "...";
      }

      Minecraft var7 = C();
      CompletableFuture.<Optional>supplyAsync(() -> var7.services().profileResolver().fetchByName(var2), Util.nonCriticalIoPool())
         .whenComplete((var5x, var6) -> var7.execute(() -> this.j(var5, var2, var5x, var6)));
   }

   private void j(long var1, String var3, Optional<GameProfile> var4, Throwable var5) {
      int var6 = __$h.e;
      if (var1 == this.t) {
         if (var5 != null) {
            this.SV = "Skin lookup failed for " + var3;
            gw.F("FakeGirlfriend", "Skin lookup for " + var3 + " failed; " + w1.a[0] + " kept", var5);
            if (var6 == 0) {
               return;
            }
         }

         if (var4.isEmpty()) {
            this.SV = "No player named " + var3;
            gw.b("FakeGirlfriend", "No profile for {}; {} kept", new Object[]{var3, w1.a[0]});
            if (var6 == 0) {
               return;
            }
         }

         this.Sj = C().getSkinManager().createLookup((GameProfile)var4.get(), false);
         this.SV = "";
         gw.C("FakeGirlfriend", "Copying the skin of {}", new Object[]{((GameProfile)var4.get()).name()});
      }
   }

   public static PlayerSkin x(String var0) {
      return Sv.computeIfAbsent(
         var0,
         var0x -> new PlayerSkin(
            new ResourceTexture(Identifier.withDefaultNamespace("entity/player/slim/" + var0x.toLowerCase(Locale.ROOT))),
            null,
            null,
            PlayerModelType.SLIM,
            true
         )
      );
   }

   private float E(float var1) {
      float var2 = switch (this.E) {
         case P -> Math.min(1.0F, (this.SW + var1) / 5.0F);
         case E -> 1.0F - Math.min(1.0F, (this.SW + var1) / 5.0F);
         default -> 0.0F;
      };
      return C(var2);
   }

   public void extract(Avatar var1, AvatarRenderState var2, float var3, com.larpclient.loader.fs.s var4) {
      int var5 = __$h.e;
      float[] var10000 = (float[])this.U;
      if (var5 == 0) {
         if (this.U == null) {
            return;
         }

         var10000 = (float[])var1;
      }

      boolean var6 = var10000 == this.U;
      LocalPlayer var7 = C().player;
      var10000 = this.c;
      if (var5 == 0) {
         if (this.c == null) {
            label69: {
               if (!var6 && var1 == var7) {
                  var10000 = var4.hugBack();
                  if (var5 != 0) {
                     break label69;
                  }

                  if (var10000) {
                     var10000 = true;
                     break label69;
                  }
               }

               var10000 = false;
            }

            label61: {
               boolean var8 = (boolean)var10000;
               var10000 = var6;
               if (var5 == 0) {
                  if (var6) {
                     break label61;
                  }

                  var10000 = var8;
               }

               if (!var10000) {
                  return;
               }
            }

            float var9 = this.E(var3);
            if (var9 <= 0.0F) {
               return;
            }

            hp var10;
            float[] var11;
            label54: {
               var10 = (hp)var2;
               var11 = var10.larp$emoteSample();
               var10000 = var11;
               float var10001 = Float.NaN;
               if (var5 == 0) {
                  Arrays.fill(var11, Float.NaN);
                  if (var6) {
                     d(var11, 1.3F, 0.16F, 1.2F);
                     J(var11, com.larpclient.k9.l.i, 3, -0.12F);
                     J(var11, com.larpclient.k9.l.i, 4, 0.45F);
                     J(var11, com.larpclient.k9.l.i, 5, 0.08F);
                     if (var5 == 0) {
                        break label54;
                     }
                  }

                  var10000 = var11;
                  var10001 = 1.72F;
               }

               d(var10000, var10001, 0.2F, 1.05F);
               r(var2, com.larpclient.loader.features.q8.e.q(var7, this.U), var9);
            }

            float var12 = Mth.sin((this.SW + var3) * 0.16F) * 0.045F;
            J(var11, com.larpclient.k9.l.Q, 5, var6 ? var12 : -var12);
            var10.larp$setEmoteWeight(var9);
            var10.larp$setEmoteProp(null, 0.0F);
            return;
         }

         var10000 = var7;
      }

      if (var10000 == this.c && (var6 || var1 == var7)) {
         this.l(var2, var3, var6);
      }
   }

   private void l(AvatarRenderState var1, float var2, boolean var3) {
      float var28 = 0;
      int var4 = __$h.e;
      int var5 = this.E == ((m5.p)null).g ? 1 : 0;
      int var10000 = var5;
      if (var4 == 0) {
         if (var5 == 0 && this.E != ((m5.p)null).K) {
            return;
         }

         var10000 = var5;
      }

      label86: {
         if (var4 == 0) {
            if (var10000 != 0) {
               var28 = this.F;
               break label86;
            }

            var10000 = this.SW;
         }

         var28 = var10000 + var2;
      }

      float var6 = var28;
      float var29 = var6;
      float var10001 = 5.0F;
      if (var4 == 0) {
         var29 = Math.min(var6, 5.0F);
         var10001 = var5 != 0 ? this.SW + var2 : 0.0F;
      }

      float var7 = var29 - var10001;
      float var8 = C(var7 / 5.0F);
      if (!(var8 <= 0.0F)) {
         hp var9;
         float var11;
         label77: {
            label90: {
               var9 = (hp)var1;
               float[] var10 = var9.larp$emoteSample();
               Arrays.fill(var10, Float.NaN);
               var11 = var6 * (float) (Math.PI * 2) / 8.0F;
               float var12 = 0.5F - 0.5F * Mth.cos(var11);
               float var13 = var12 * var12;
               if (var4 == 0) {
                  if (var3) {
                     float var14 = 1.07F + 0.23F * var13;
                     float var15 = (1.0F - Mth.cos(var14 * var8)) / var8;
                     float var16 = Mth.sin(var14 * var8) / var8;
                     float var17 = 12.0F * var15;
                     float var18 = -12.0F * var16;
                     J(var10, com.larpclient.k9.l.c, 1, var17);
                     J(var10, com.larpclient.k9.l.c, 2, var18);
                     J(var10, com.larpclient.k9.l.c, 3, var14);
                     J(var10, com.larpclient.k9.l.i, 1, var17);
                     J(var10, com.larpclient.k9.l.i, 2, var18);
                     J(var10, com.larpclient.k9.l.i, 3, 0.65F);

                     for (com.larpclient.k9.l var22 : V) {
                        J(var10, var22, 1, 2.0F + 10.0F * var15);
                        J(var10, var22, 2, -10.0F * var16);
                        J(var10, var22, 3, -0.24F - 0.2F * var13);
                        if (var4 != 0) {
                           break label77;
                        }

                        J(var10, var22, 6, -0.35F);
                        if (var4 != 0) {
                           break;
                        }
                     }

                     float var27 = 0.29F + 0.075F * var13;
                     J(var10, com.larpclient.k9.l.I, 5, var27);
                     J(var10, com.larpclient.k9.l.F, 5, -var27);
                     J(var10, com.larpclient.k9.l.I, 6, 0.15F + 0.12F * var13);
                     J(var10, com.larpclient.k9.l.F, 6, 0.15F + 0.12F * var13);
                     J(var10, com.larpclient.k9.l.Q, 1, -0.05F - 0.035F * var13);
                     J(var10, com.larpclient.k9.l.Q, 2, -0.09F * var13);
                     if (var4 == 0) {
                        break label90;
                     }
                  }

                  J(var10, com.larpclient.k9.l.Q, 1, -0.04F + 0.065F * var13);
                  J(var10, com.larpclient.k9.l.Q, 2, -0.025F - 0.32F * var13);
                  J(var10, com.larpclient.k9.l.Q, 3, -0.04F - 0.19F * var13);
               }

               for (com.larpclient.k9.l var26 : V) {
                  J(var10, var26, 3, -0.37F - 0.24F * var13);
                  J(var10, var26, 6, -0.23F - 0.2F * var13);
                  if (var4 != 0) {
                     break label77;
                  }

                  if (var4 != 0) {
                     break;
                  }
               }
            }

            r(var1, this.s, var8);
            var9.larp$setEmoteWeight(var8);
         }

         var9.larp$setEmoteProp(var3 ? null : "cracking-silicone", var11);
      }
   }

   public void submitProp(AvatarRenderState param1, PoseStack param2, SubmitNodeCollector param3, int param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.IndexOutOfBoundsException: Index 0 out of bounds for length 0
      //   at java.base/jdk.internal.util.Preconditions.outOfBounds(Preconditions.java:100)
      //   at java.base/jdk.internal.util.Preconditions.outOfBoundsCheckIndex(Preconditions.java:106)
      //   at java.base/jdk.internal.util.Preconditions.checkIndex(Preconditions.java:302)
      //   at java.base/java.util.Objects.checkIndex(Objects.java:365)
      //   at java.base/java.util.ArrayList.remove(ArrayList.java:552)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.removeExceptionInstructionsEx(FinallyProcessor.java:1058)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.insertSemaphore(FinallyProcessor.java:351)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.iterateGraph(FinallyProcessor.java:98)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:185)
      //
      // Bytecode:
      // 000: sipush -25468
      // 003: getstatic com/larpclient/loader/features/q8/__$h.e I
      // 006: aload 1
      // 007: checkcast com/larpclient/hp
      // 00a: astore 6
      // 00c: istore 5
      // 00e: sipush 21787
      // 011: invokestatic com/larpclient/loader/features/q8/m5.a (II)Ljava/lang/String;
      // 014: aload 6
      // 016: invokeinterface com/larpclient/hp.larp$emoteProp ()Ljava/lang/String; 1
      // 01b: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 01e: iload 5
      // 020: ifne 02a
      // 023: ifeq 02d
      // 026: aload 1
      // 027: getfield net/minecraft/client/renderer/entity/state/AvatarRenderState.isInvisible Z
      // 02a: ifeq 02e
      // 02d: return
      // 02e: invokestatic com/larpclient/module/xm.N ()Lcom/larpclient/module/xm;
      // 031: astore 7
      // 033: aload 7
      // 035: iload 5
      // 037: ifne 03f
      // 03a: ifnull 047
      // 03d: aload 7
      // 03f: aload 1
      // 040: invokevirtual com/larpclient/module/xm.I (Lnet/minecraft/client/renderer/entity/state/EntityRenderState;)Z
      // 043: ifeq 047
      // 046: return
      // 047: aload 6
      // 049: invokeinterface com/larpclient/hp.larp$emoteWeight ()F 1
      // 04e: fstore 8
      // 050: iload 5
      // 052: ifne 062
      // 055: fload 8
      // 057: ldc_w 0.001
      // 05a: fcmpg
      // 05b: ifge 05f
      // 05e: return
      // 05f: invokestatic com/larpclient/loader/features/q8/b0.N ()V
      // 062: getstatic com/larpclient/loader/pt.M Lcom/larpclient/loader/pt;
      // 065: invokestatic com/larpclient/loader/features/q8/b0.e (Lcom/larpclient/loader/pt;)Lcom/larpclient/loader/features/q8/bh;
      // 068: astore 9
      // 06a: iload 5
      // 06c: ifne 093
      // 06f: aload 9
      // 071: ifnonnull 075
      // 074: return
      // 075: aload 2
      // 076: invokevirtual com/mojang/blaze3d/vertex/PoseStack.pushPose ()V
      // 079: aload 2
      // 07a: fconst_0
      // 07b: ldc_w 0.75
      // 07e: ldc_w -0.09
      // 081: invokevirtual com/mojang/blaze3d/vertex/PoseStack.translate (FFF)V
      // 084: aload 2
      // 085: getstatic com/mojang/math/Axis.XP Lcom/mojang/math/Axis;
      // 088: ldc_w -90.0
      // 08b: invokeinterface com/mojang/math/Axis.rotationDegrees (F)Lorg/joml/Quaternionf; 2
      // 090: invokestatic com/larpclient/rc.q (Lcom/mojang/blaze3d/vertex/PoseStack;Lorg/joml/Quaternionfc;)V
      // 093: ldc_w 0.68
      // 096: fload 8
      // 098: fmul
      // 099: fstore 10
      // 09b: aload 2
      // 09c: fload 10
      // 09e: fload 10
      // 0a0: fload 10
      // 0a2: invokevirtual com/mojang/blaze3d/vertex/PoseStack.scale (FFF)V
      // 0a5: new org/joml/Vector2f
      // 0a8: dup
      // 0a9: fconst_0
      // 0aa: ldc_w 0.24
      // 0ad: aload 6
      // 0af: invokeinterface com/larpclient/hp.larp$emoteCycle ()F 1
      // 0b4: f2d
      // 0b5: invokestatic net/minecraft/util/Mth.sin (D)F
      // 0b8: fmul
      // 0b9: invokespecial org/joml/Vector2f.<init> (FF)V
      // 0bc: astore 11
      // 0be: aload 9
      // 0c0: invokevirtual com/larpclient/loader/features/q8/bh.parts ()Ljava/util/List;
      // 0c3: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 0c8: astore 12
      // 0ca: aload 12
      // 0cc: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 0d1: ifeq 0f6
      // 0d4: aload 12
      // 0d6: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 0db: checkcast com/larpclient/loader/features/q8/bh$x
      // 0de: astore 13
      // 0e0: iload 5
      // 0e2: aload 13
      // 0e4: aload 2
      // 0e5: aload 3
      // 0e6: iload 4
      // 0e8: bipush 1
      // 0e9: aload 11
      // 0eb: invokestatic com/larpclient/loader/features/q8/bf.r (Lcom/larpclient/loader/features/q8/bh$x;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;IILorg/joml/Vector2f;)V
      // 0ee: ifne 0fa
      // 0f1: iload 5
      // 0f3: ifeq 0ca
      // 0f6: aload 2
      // 0f7: invokevirtual com/mojang/blaze3d/vertex/PoseStack.popPose ()V
      // 0fa: goto 106
      // 0fd: astore 14
      // 0ff: aload 2
      // 100: invokevirtual com/mojang/blaze3d/vertex/PoseStack.popPose ()V
      // 103: aload 14
      // 105: athrow
      // 106: return
      // try (50 -> 102): 105 null
      // try (105 -> 106): 105 null
   }

   private static float C(float var0) {
      float var1 = Mth.clamp(var0, 0.0F, 1.0F);
      return var1 * var1 * (3.0F - 2.0F * var1);
   }

   private static void r(AvatarRenderState var0, float var1, float var2) {
      float var3 = Mth.wrapDegrees(var1 - var0.bodyRot) * var2;
      var0.bodyRot += var3;
      var0.yRot = Mth.clamp(Mth.wrapDegrees(var0.yRot - var3), -75.0F, 75.0F);
   }

   private static void J(float[] var0, com.larpclient.k9.l var1, int var2, float var3) {
      var0[var1.ordinal() * 10 + var2] = var3;
   }

   private static void d(float[] var0, float var1, float var2, float var3) {
      boolean[] var5 = new boolean[]{true, false};
      int var6 = var5.length;
      int var4 = __$h.e;
      int var7 = 0;

      while (var7 < var6) {
         boolean var8 = var5[var7];
         float[] var9 = m(var8, var1, var2);
         com.larpclient.k9.l var10 = var8 ? com.larpclient.k9.l.p : com.larpclient.k9.l.S;
         J(var0, var10, 3, var9[0]);
         J(var0, var10, 4, var9[1]);
         J(var0, var10, 5, var9[2]);
         J(var0, var10, 6, var3);
         var7++;
         if (var4 != 0) {
            break;
         }
      }
   }

   public static float[] m(boolean var0, float var1, float var2) {
      float var3 = var0 ? 1.0F : -1.0F;
      Quaternionf var4 = new Quaternionf().rotateY(var3 * var2).rotateX(-var1).rotateY(var3 * (float) (Math.PI / 2));
      Vector3f var5 = var4.getEulerAnglesZYX(new Vector3f());
      return new float[]{var5.x, var5.y, var5.z};
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   private final class f extends RemotePlayer {
      private static  String a;

      f(ClientLevel var2, GameProfile var3) {
         super(var2, var3);
      }

      public PlayerSkin getSkin() {
         int var1 = __$h.e;
         m5.f var10000 = this;
         if (var1 == 0) {
            if (m5.this.m.skin().equalsIgnoreCase(a)) {
               Object var2 = m5.this;
               if (var1 == 0) {
                  if (m5.this.Sj == null) {
                     return m5.x(w1.a[0]);
                  }

                  var2 = m5.this.Sj.get();
               }

               return (PlayerSkin)var2;
            }

            var10000 = this;
         }

         return m5.x(m5.this.m.skin());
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

      void x() {
         int var1 = __$h.e;
         SynchedEntityData var10000 = this.getEntityData();
         if (var1 == 0) {
            if ((Byte)var10000.get(DATA_PLAYER_MODE_CUSTOMISATION) == 127) {
               return;
            }

            var10000 = this.getEntityData();
         }

         var10000.set(DATA_PLAYER_MODE_CUSTOMISATION, (byte)127);
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static { /* Obfuscated string initialization removed. */ }
   }

   enum p {
      l(),
      V(),
      P(),
      E(),
      r(),
      K(),
      g();

      // $VF: Irreducible bytecode was duplicated to produce valid code
      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      
   }
}
