package com.larpclient.loader.features.q8;

import com.larpclient.g6;
import com.larpclient.gw;
import com.larpclient.ha;
import com.larpclient.k1;
import com.larpclient.pt;
import com.larpclient.q2;
import com.larpclient.rs;
import com.larpclient.rt;
import com.larpclient.sd;
import com.mojang.blaze3d.vertex.PoseStack;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.fabricmc.fabric.api.client.rendering.v1.RenderStateDataKey;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.network.protocol.game.ClientboundDamageEventPacket;
import net.minecraft.network.protocol.game.ClientboundEntityEventPacket;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.player.PlayerModelType;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector3f;

public final class jc implements com.larpclient.loader.l {
   private final rt X = new rt();
   private final mr M = new mr();
   private final ArrayList<jc.i> L = new ArrayList<>();
   private List<jc.y> o = List.of();
   private Object e;
   private Object D;
   private int K = -1;
   private int j = -1;
   private long u;
   private Vec3 H;
   private mz f;
   private CameraRenderState y;
   private static  RenderStateDataKey<com.larpclient.loader.features.q8.jc.b> F;
   private static  String[] a;
   private static  String[] b;

   public void clear() {
      this.X.w();
      int var10000 = __$h.e;
      this.L.clear();
      int var1 = var10000;
      this.o = List.of();
      this.M.E();
      if (var1 == 0) {
         if (this.f != null) {
            this.f.close();
            this.f = null;
         }

         this.y = null;
         this.e = this.D = null;
         this.H = null;
         this.K = -1;
      }
   }

   public void track(ClientLevel var1, LocalPlayer var2, int var3) {
      jc var5;
      label38: {
         label37: {
            int var4 = __$h.e;
            var5 = this;
            label36:
            if (var4 == 0) {
               if (this.e == var1) {
                  var5 = this;
                  if (var4 != 0) {
                     break label36;
                  }

                  if (this.D == var2) {
                     var5 = this;
                     if (var4 != 0) {
                        break label36;
                     }

                     if (this.K == var3) {
                        var5 = this;
                        if (var4 != 0) {
                           break label38;
                        }

                        if (this.H == null) {
                           break label37;
                        }

                        var5 = this;
                        if (var4 != 0) {
                           break label38;
                        }

                        if (!(this.H.distanceToSqr(var2.position()) > 256.0)) {
                           break label37;
                        }
                     }
                  }
               }

               this.clear();
               this.e = var1;
               this.D = var2;
               var5 = this;
            }

            var5.K = var3;
         }

         var5 = this;
      }

      var5.H = var2.position();
   }

   public void damage(ClientboundDamageEventPacket var1) {
      int var10000 = __$h.e;
      Minecraft var3 = Minecraft.getInstance();
      int var2 = var10000;
      Entity var4 = var3.level.getEntity(var1.entityId());
      Entity var5 = var4;
      if (var2 == 0) {
         if (!(var4 instanceof Player)) {
            return;
         }

         var5 = var4;
      }

      if (var5 != var3.player) {
         rt var6 = this.X;
         int var10002 = var1.sourceCauseId();
         if (var2 == 0) {
            var10002 = var10002 == var3.player.getId() ? 1 : 0;
         }

         var6.N(var4, (var10002 != 0), pt.i());
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public void entityEvent(ClientboundEntityEventPacket var1, com.larpclient.loader.l.r var2) {
      double var21 = 0;
      Minecraft var4 = Minecraft.getInstance();
      int var10000 = __$h.e;
      Entity var5 = var1.getEntity(var4.level);
      int var3 = var10000;
      Entity var19 = var5;
      if (var3 == 0) {
         if (!(var5 instanceof AbstractClientPlayer)) {
            return;
         }

         var19 = var5;
      }

      AbstractClientPlayer var6 = (AbstractClientPlayer)var19;
      if (var6 != var4.player) {
         int var20 = var1.getEventId();
         if (var3 == 0) {
            if (var20 == 35) {
               this.X.D(var6);
               this.L.removeIf(var1x -> var1x.S == var6);
               this.o = this.o.stream().filter(var1x -> var1x.owner.S != var6).toList();
               return;
            }

            var20 = var1.getEventId();
         }

         if (var3 == 0) {
            if (var20 != 3) {
               return;
            }

            var20 = (this.X.I(var6, pt.i()) ? 1 : 0);
         }

         label224: {
            if (var3 == 0) {
               if (var20 == 0) {
                  return;
               }

               var21 = var6.position().distanceToSqr(var4.player.position());
               if (var3 != 0) {
                  break label224;
               }

               double var31;
               var20 = (var31 = var21 - var2.distance() * var2.distance()) == 0.0 ? 0 : (var31 < 0.0 ? -1 : 1);
            }

            if (var20 > 0) {
               return;
            }

            var21 = pt.i();
         }

         double var7;
         com.larpclient.loader.features.q8.__.p var9;
         label197: {
            var7 = var21;
            var9 = this.d(var2.style());
            com.larpclient.loader.features.q8.__.p var22 = var9;
            if (var3 == 0) {
               if (var9 == com.larpclient.loader.features.q8.__.p.i) {
                  var20 = -19633;
                  break label197;
               }

               var22 = var9;
            }

            var20 = var22 == com.larpclient.loader.features.q8.__.p.H ? -5144321 : -10101505;
         }

         int var10;
         label191: {
            var10 = var20;
            com.larpclient.loader.features.q8.__.p var24 = var9;
            if (var3 == 0) {
               if (var9 == com.larpclient.loader.features.q8.__.p.i) {
                  var20 = -8915729;
                  break label191;
               }

               var24 = var9;
            }

            var20 = var24 == com.larpclient.loader.features.q8.__.p.H ? -8328705 : -32547;
         }

         int var11 = var20;
         com.larpclient.loader.features.q8.__.p var26 = var9;
         if (var3 == 0) {
            if (var9 == com.larpclient.loader.features.q8.__.p.n) {
               var10 = -8474625;
               var11 = -1444097;
            }

            var26 = var9;
         }

         label184: {
            label183: {
               label226: {
                  if (var3 == 0) {
                     if (var26 == com.larpclient.loader.features.q8.__.p.c) {
                        break label226;
                     }

                     var26 = var9;
                  }

                  if (var3 != 0) {
                     break label184;
                  }

                  if (var26 != com.larpclient.loader.features.q8.__.p.l) {
                     break label183;
                  }
               }

               var10 = -18594;
               var11 = -5188;
            }

            var26 = var9;
         }

         if (var3 == 0) {
            if (var26 == com.larpclient.loader.features.q8.__.p.W) {
               var10 = -22842;
               var11 = -3337;
            }

            var26 = var9;
         }

         if (var3 == 0) {
            if (var26 == com.larpclient.loader.features.q8.__.p.j) {
               var10 = -7938817;
               var11 = -1114881;
            }

            var26 = var9;
         }

         if (var26 == com.larpclient.loader.features.q8.__.p.E) {
            var10 = -13242230;
            var11 = -50360;
         }

         label227: {
            com.larpclient.loader.l.r var27 = var2;
            if (var3 == 0) {
               if (var2.colors().equals("Custom")) {
                  var10 = var2.primary();
                  var11 = var2.secondary();
                  if (var3 == 0) {
                     break label227;
                  }
               }

               var27 = var2;
            }

            var20 = (var27.colors().equals("Theme") ? 1 : 0);
            if (var3 == 0) {
               if (var20 == 0) {
                  break label227;
               }

               var10 = com.larpclient.mk.W;
               var20 = com.larpclient.mk.x;
            }

            var11 = var20;
         }

         long var12 = var6.getUUID().getMostSignificantBits() ^ var6.getUUID().getLeastSignificantBits() ^ ++this.u;
         double var14 = Math.toRadians(var6.yBodyRot);
         __ var16 = new __(var9, var6.position(), var14, var7, var12, var6.getSkin().model() == PlayerModelType.SLIM);
         List var17 = this.L.stream().filter(var0 -> {
            int var1x = __$h.e;
            boolean var10000x = var0.O();
            if (var1x == 0) {
               var10000x = !var10000x;
            }

            return var10000x;
         }).toList();
         var20 = var17.size();
         if (var3 == 0) {
            if (var20 >= 4) {
               ((jc.i)var17.getFirst()).l(var7);
               gw.a("KillFX", "Finisher limit reached; retiring the oldest ({}) over {}s", new Object[]{((jc.i)var17.getFirst()).U.W, 0.45});
            }

            var20 = this.L.size();
         }

         while (var20 >= 8) {
            this.L.removeFirst();
            if (var3 != 0) {
               break;
            }

            var20 = this.L.size();
         }

         jc.i var18;
         SoundEvent var30;
         label229: {
            var18 = new jc.i(var6, var16, var10, var11, var2.bloom(), var2.sound(), var2.volume());
            this.L.add(var18);
            com.larpclient.loader.features.q8.__.p var10002 = var9;
            if (var3 == 0) {
               if (var9 == com.larpclient.loader.features.q8.__.p.i) {
                  var30 = SoundEvents.FIRECHARGE_USE;
                  break label229;
               }

               var10002 = var9;
            }

            if (var3 == 0) {
               if (var10002 == com.larpclient.loader.features.q8.__.p.W) {
                  var30 = SoundEvents.CHERRY_LEAVES_BREAK;
                  break label229;
               }

               var10002 = var9;
            }

            if (var3 == 0) {
               if (var10002 == com.larpclient.loader.features.q8.__.p.j) {
                  var30 = SoundEvents.PLAYER_HURT_FREEZE;
                  break label229;
               }

               var10002 = var9;
            }

            if (var3 == 0) {
               if (var10002 == com.larpclient.loader.features.q8.__.p.E) {
                  var30 = (SoundEvent)SoundEvents.NOTE_BLOCK_CHIME.value();
                  break label229;
               }

               var10002 = var9;
            }

            if (var3 == 0) {
               if (var10002 == com.larpclient.loader.features.q8.__.p.l) {
                  var30 = SoundEvents.PLAYER_ATTACK_SWEEP;
                  break label229;
               }

               var10002 = var9;
            }

            var30 = var10002 == com.larpclient.loader.features.q8.__.p.c ? SoundEvents.IRON_GOLEM_ATTACK : SoundEvents.AMETHYST_BLOCK_RESONATE;
         }

         this.M(var18, var30, 0.8F);
         gw.a("KillFX", "Confirmed player death: id={}, style={}, source=recent observed server damage", new Object[]{var6.getId(), var9});
      }
   }

   private com.larpclient.loader.features.q8.__.p d(String var1) {
      int var2 = __$h.e;
      int var10000 = (var1.equals("Random") ? 1 : 0);
      if (var2 == 0) {
         if (var10000 == 0) {
            String var5 = var1;
            byte var6 = -1;
            var10000 = var5.hashCode();
            label99:
            if (var2 == 0) {
               switch (var10000) {
                  case 912993016:
                     var10000 = (var5.equals("Execution") ? 1 : 0);
                     if (var2 != 0) {
                        break label99;
                     }

                     if (var10000 == 0) {
                        break;
                     }

                     var6 = 0;
                     if (var2 == 0) {
                        break;
                     }
                  case -464067305:
                     var10000 = (var5.equals("Singularity") ? 1 : 0);
                     if (var2 != 0) {
                        break label99;
                     }

                     if (var10000 == 0) {
                        break;
                     }

                     var6 = 1;
                     if (var2 == 0) {
                        break;
                     }
                  case -439793479:
                     var10000 = (var5.equals("Star of David") ? 1 : 0);
                     if (var2 != 0) {
                        break label99;
                     }

                     if (var10000 == 0) {
                        break;
                     }

                     var6 = 2;
                     if (var2 == 0) {
                        break;
                     }
                  case -1929809824:
                     var10000 = (var5.equals("Tung Tung") ? 1 : 0);
                     if (var2 != 0) {
                        break label99;
                     }

                     if (var10000 == 0) {
                        break;
                     }

                     var6 = 3;
                     if (var2 == 0) {
                        break;
                     }
                  case -115085143:
                     var10000 = (var5.equals("Tung Tung Floss") ? 1 : 0);
                     if (var2 != 0) {
                        break label99;
                     }

                     if (var10000 == 0) {
                        break;
                     }

                     var6 = 4;
                     if (var2 == 0) {
                        break;
                     }
                  case -1825862521:
                     var10000 = (var5.equals("Sakura") ? 1 : 0);
                     if (var2 != 0) {
                        break label99;
                     }

                     if (var10000 == 0) {
                        break;
                     }

                     var6 = 5;
                     if (var2 == 0) {
                        break;
                     }
                  case -576022087:
                     var10000 = (var5.equals("Shatter") ? 1 : 0);
                     if (var2 != 0) {
                        break label99;
                     }

                     if (var10000 == 0) {
                        break;
                     }

                     var6 = 6;
                     if (var2 == 0) {
                        break;
                     }
                  case 621129377:
                     var10000 = (var5.equals("Rug Pull") ? 1 : 0);
                     if (var2 != 0) {
                        break label99;
                     }

                     if (var10000 != 0) {
                        var6 = 7;
                     }
               }

               var10000 = var6;
            }
            return switch (var10000) {
               case 0 -> com.larpclient.loader.features.q8.__.p.R;
               case 1 -> com.larpclient.loader.features.q8.__.p.H;
               case 2 -> com.larpclient.loader.features.q8.__.p.n;
               case 3 -> com.larpclient.loader.features.q8.__.p.c;
               case 4 -> com.larpclient.loader.features.q8.__.p.l;
               case 5 -> com.larpclient.loader.features.q8.__.p.W;
               case 6 -> com.larpclient.loader.features.q8.__.p.j;
               case 7 -> com.larpclient.loader.features.q8.__.p.E;
               default -> com.larpclient.loader.features.q8.__.p.i;
            };
         }

         var10000 = com.larpclient.loader.features.q8.__.p.values().length;
      }

      int var3 = var10000;
      int var4 = Math.floorMod(this.u * 31L + Double.doubleToLongBits(pt.i()), var3);
      if (var2 == 0) {
         if (var4 == this.j) {
            var4 = (var4 + 1) % var3;
         }

         this.j = var4;
      }

      return com.larpclient.loader.features.q8.__.p.values()[var4];
   }

   public void tick() {
      jc.i var10 = null;
      Minecraft var2 = Minecraft.getInstance();
      double var3 = pt.i();
      this.X.l(var3, var1x -> {
         int var2x = __$h.e;
         Entity var10000x = (Entity)var1x;
         if (var2x == 0) {
            if (!(var1x instanceof Entity)) {
               return false;
            }

            var10000x = (Entity)var1x;
         }

         Entity var3x = var10000x;
         var10000x = var3x;
         if (var2x == 0) {
            if (var3x.isRemoved()) {
               return false;
            }

            var10000x = var3x;
         }

         return var10000x.level() == var2.level;
      });
      int var10000 = __$h.e;
      this.L.removeIf(var2x -> {
         int var3x = __$h.e;
         byte var10000x = var2x.U.X(var3);
         if (var3x == 0) {
            if (var10000x == 0) {
               var10000x = (byte)(var2x.O() ? 1 : 0);
               if (var3x == 0) {
                  if (var10000x == 0) {
                     return false;
                  }

                  double var4;
                  var10000x = (byte)((var4 = var3 - var2x.u - 0.45) == 0.0 ? 0 : (var4 < 0.0 ? -1 : 1));
               }

               if (var3x != 0) {
                  return (var10000x != 0);
               }

               if (var10000x < 0) {
                  return false;
               }
            }

            var10000x = 1;
         }

         return (var10000x != 0);
      });
      int var1 = var10000;
      Iterator var5 = this.L.iterator();

      label68:
      while (true) {
         byte var9 = (byte)(var5.hasNext() ? 1 : 0);

         label66:
         while (var9 != 0) {
            jc.i var6;
            var6 = (jc.i)var5.next();
            var10 = var6;
            label63:
            if (var1 == 0) {
               if (var6.Q) {
                  var10 = var6;
                  if (var1 != 0) {
                     break label63;
                  }

                  if (!var6.S.isRemoved()) {
                     var10 = var6;
                     if (var1 != 0) {
                        break label63;
                     }

                     if (var6.S.isAlive()) {
                        var10 = var6;
                        if (var1 != 0) {
                           break label63;
                        }

                        if (!var6.O()) {
                           var6.l(var3);
                           gw.a("KillFX", "Victim id={} alive again; retiring its {} finisher", new Object[]{var6.S.getId(), var6.U.W});
                        }
                     }
                  }
               }

               var10 = var6;
            }

            boolean var10001 = var10.Q;
            boolean var10002 = var6.S.isAlive();
            if (var1 == 0) {
               var10002 = !var10002;
            }

            var10.Q = var10001 | var10002;
            var6.U.v(var3, (var1x, var2x) -> ha.t(var2.level, var1x, var2x));
            com.larpclient.loader.features.q8.jc.j[] var7 = P(var6.U.W);

            while (var6.q < var7.length) {
               double var11;
               var9 = (byte)((var11 = var3 - var6.U.s - var7[var6.q].time()) == 0.0 ? 0 : (var11 < 0.0 ? -1 : 1));
               if (var1 != 0) {
                  continue label66;
               }

               if (var9 < 0) {
                  break;
               }

               com.larpclient.loader.features.q8.jc.j var8 = var7[var6.q++];
               var6.t = true;
               if (!var6.O()) {
                  this.M(var6, var8.event(), var8.pitch());
               }

               if (var1 != 0) {
                  break;
               }
            }

            if (var1 != 0) {
               return;
            }
            continue label68;
         }

         return;
      }
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static com.larpclient.loader.features.q8.jc.j[] P(com.larpclient.loader.features.q8.__.p var0) {
      int var1 = __$h.e;
      int var10000 = com.larpclient.loader.features.q8.jc.m.g[var0.ordinal()];
      if (var1 == 0) {
         switch (var10000) {
            case 1:
               return new com.larpclient.loader.features.q8.jc.j[]{
                  new com.larpclient.loader.features.q8.jc.j(0.85, (SoundEvent)SoundEvents.TRIDENT_THUNDER.value(), 1.25F)
               };
            case 2:
               return new com.larpclient.loader.features.q8.jc.j[]{
                  new com.larpclient.loader.features.q8.jc.j(1.9, (SoundEvent)SoundEvents.RESPAWN_ANCHOR_DEPLETE.value(), 1.25F)
               };
            case 3:
               return new com.larpclient.loader.features.q8.jc.j[]{new com.larpclient.loader.features.q8.jc.j(1.62, SoundEvents.PLAYER_BIG_FALL, 1.25F)};
            case 4:
               return new com.larpclient.loader.features.q8.jc.j[]{new com.larpclient.loader.features.q8.jc.j(1.56, SoundEvents.ANVIL_LAND, 1.25F)};
            case 5:
               return new com.larpclient.loader.features.q8.jc.j[]{
                  new com.larpclient.loader.features.q8.jc.j(1.85, SoundEvents.AMETHYST_BLOCK_RESONATE, 1.25F)
               };
            case 6:
               return new com.larpclient.loader.features.q8.jc.j[]{new com.larpclient.loader.features.q8.jc.j(1.25, SoundEvents.BEACON_DEACTIVATE, 1.25F)};
            case 7:
               return new com.larpclient.loader.features.q8.jc.j[]{
                  new com.larpclient.loader.features.q8.jc.j(1.0, SoundEvents.BEACON_ACTIVATE, 1.4F),
                  new com.larpclient.loader.features.q8.jc.j(3.2, (SoundEvent)SoundEvents.BREEZE_WIND_CHARGE_BURST.value(), 1.1F),
                  new com.larpclient.loader.features.q8.jc.j(5.0, SoundEvents.AMETHYST_BLOCK_CHIME, 0.9F)
               };
            case 8:
               return new com.larpclient.loader.features.q8.jc.j[]{
                  new com.larpclient.loader.features.q8.jc.j(0.95, SoundEvents.AMETHYST_BLOCK_CHIME, 1.6F),
                  new com.larpclient.loader.features.q8.jc.j(1.32, SoundEvents.GLASS_BREAK, 0.75F),
                  new com.larpclient.loader.features.q8.jc.j(1.87, SoundEvents.AMETHYST_CLUSTER_FALL, 1.3F)
               };
            case 9:
               var10000 = 10;
               break;
            default:
               throw new MatchException(null, null);
         }
      }

      com.larpclient.loader.features.q8.jc.j[] var2 = new com.larpclient.loader.features.q8.jc.j[var10000];
      var2[0] = new com.larpclient.loader.features.q8.jc.j(0.7, (SoundEvent)SoundEvents.NOTE_BLOCK_CHIME.value(), 0.75F);
      var2[1] = new com.larpclient.loader.features.q8.jc.j(1.1, (SoundEvent)SoundEvents.NOTE_BLOCK_CHIME.value(), 0.9F);
      var2[2] = new com.larpclient.loader.features.q8.jc.j(1.45, (SoundEvent)SoundEvents.NOTE_BLOCK_CHIME.value(), 1.05F);
      var2[3] = new com.larpclient.loader.features.q8.jc.j(1.75, (SoundEvent)SoundEvents.NOTE_BLOCK_CHIME.value(), 1.25F);
      var2[4] = new com.larpclient.loader.features.q8.jc.j(2.0, (SoundEvent)SoundEvents.NOTE_BLOCK_CHIME.value(), 1.5F);
      var2[5] = new com.larpclient.loader.features.q8.jc.j(2.3, SoundEvents.EXPERIENCE_ORB_PICKUP, 1.6F);
      var2[6] = new com.larpclient.loader.features.q8.jc.j(2.6, (SoundEvent)SoundEvents.NOTE_BLOCK_BASS.value(), 0.5F);
      var2[7] = new com.larpclient.loader.features.q8.jc.j(2.64, (SoundEvent)SoundEvents.NOTE_BLOCK_DIDGERIDOO.value(), 0.5F);
      var2[8] = new com.larpclient.loader.features.q8.jc.j(2.82, SoundEvents.MACE_SMASH_GROUND_HEAVY, 0.8F);
      var2[9] = new com.larpclient.loader.features.q8.jc.j(3.25, SoundEvents.VILLAGER_NO, 0.85F);
      return var2;
   }

   private void M(jc.i var1, SoundEvent var2, float var3) {
      int var4 = __$h.e;
      jc.i var10000 = var1;
      if (var4 == 0) {
         if (!var1.v) {
            return;
         }

         var10000 = var1;
      }

      if (!(var10000.C <= 0.0) && Minecraft.getInstance().level != null) {
         Vec3 var5 = var1.U.q;
         float var10006 = (float)var1.C;
         Minecraft.getInstance().level.playLocalSound(var5.x, var5.y, var5.z, var2, SoundSource.PLAYERS, var10006, var3, false);
      }
   }

   public void endFrame() {
      int var1 = __$h.e;
      jc var10000 = this;
      if (var1 == 0) {
         if (this.f != null) {
            this.f.W();
         }

         this.y = null;
         var10000 = this;
      }

      var10000.o = List.of();
   }

   public void prepare(CameraRenderState var1, double var2) {
      java.lang.Object var29 = null;
      com.larpclient.loader.features.q8.__.p var24 = null;
      int var31 = 0;
      jc var34 = null;
      Vec3 var5 = var1.pos;
      int var4 = __$h.e;
      ArrayList var10000 = this.L;
      if (var4 == 0) {
         if (this.L.isEmpty()) {
            return;
         }

         var10000 = new ArrayList();
      }

      ArrayList var6 = var10000;
      Vector3f var7 = var1.orientation.transform(new Vector3f(1.0F, 0.0F, 0.0F));
      Vector3f var8 = var1.orientation.transform(new Vector3f(0.0F, 1.0F, 0.0F));
      Vec3 var9 = new Vec3(var7.x, var7.y, var7.z);
      Vec3 var10 = new Vec3(var8.x, var8.y, var8.z);
      this.M.b();
      ArrayList var11 = new ArrayList();
      Iterator var12 = this.L.iterator();

      while (true) {
         label170: {
            label162:
            while (true) {
               if (var12.hasNext()) {
                  jc.i var13 = (jc.i)var12.next();
                  if (var4 != 0) {
                     break;
                  }

                  jc.i var26 = var13;
                  if (var4 == 0) {
                     if (var13.U.q.distanceToSqr(var5) > var2 * var2) {
                        continue;
                     }

                     var26 = var13;
                  }

                  label173: {
                     if (var4 == 0) {
                        if (var26.O != null) {
                           break label173;
                        }

                        var26 = var13;
                     }

                     EntityRenderState var14 = k1.P(var26.S, 1.0F);
                     if (var4 != 0) {
                        continue;
                     }

                     if (!(var14 instanceof AvatarRenderState var15) || var4 != 0) {
                        gw.f("KillFX", "Native avatar snapshot unavailable; leaving original corpse visible", null);
                        continue;
                     }

                     var13.O = var15;
                  }

                  double var23;
                  label174: {
                     var23 = Math.max(0.0, pt.S() - var13.U.s);
                     jc.i var27 = var13;
                     if (var4 == 0) {
                        if (var13.U.W == com.larpclient.loader.features.q8.__.p.n) {
                           var29 = jg.P(jg.x(var13.U, var23), var5, var9, var10);
                           break label174;
                        }

                        var27 = var13;
                     }

                     __ var28 = var27.U;
                     if (var4 == 0) {
                        if (var27.U.l() == null) {
                           var29 = jg.U;
                           break label174;
                        }

                        var28 = var13.U;
                     }

                     var29 = var28.l().r(var5, ((com.larpclient.pt)null).S());
                  }

                  com.larpclient.loader.features.q8.jg.b var16;
                  __$h[] var17;
                  double var18;
                  label141: {
                     var16 = var29;
                     var17 = new __$h[6];
                     var18 = var13.u(pt.S());
                     if (var13.U.l() != null) {
                        jc var30 = this;
                        if (var4 == 0) {
                           if (this.f == null) {
                              this.f = new mz();
                           }

                           var30 = this;
                        }

                        var31 = (var30.f.f() ? 1 : 0);
                        if (var4 != 0) {
                           break label141;
                        }

                        if (var31 != 0) {
                           try {
                              var13.U.l().A(var16, var23, var18, this.f::S, var6);
                           } catch (RuntimeException var22) {
                              gw.f("KillFX", "Rug Pull chart labels failed; the chart continues without text", var22);
                           }
                        }
                     }

                     var31 = 0;
                  }

                  int var20 = var31;

                  while (var20 < var17.length) {
                     __$h var21 = var13.U.u(var20, var23, pt.d(), var16);
                     if (var4 != 0) {
                        continue label162;
                     }

                     var17[var20] = var18 >= 1.0
                        ? var21
                        : new __$h(
                           var21.position(),
                           var21.rx(),
                           var21.ry(),
                           var21.rz(),
                           var21.scale(),
                           var21.alpha() * var18,
                           var21.dissolve(),
                           var21.landed(),
                           var21.orientation(),
                           var21.stretch()
                        );
                     var20++;
                     if (var4 != 0) {
                        break;
                     }
                  }

                  com.larpclient.loader.features.q8.bz.p var25;
                  label177: {
                     var24 = null;
                     var25 = null;
                     if (var4 == 0) {
                        if (var13.U.W != com.larpclient.loader.features.q8.__.p.c) {
                           break label177;
                        }

                        rs.p();
                     }

                     jc.i var32 = var13;
                     if (var4 == 0) {
                        if (var13.z == null) {
                           var13.z = new _8(rs.d());
                           gw.a("KillFX", "Tung Tung ready: shared Sahur mesh, height={} blocks, articulated bat strike at {}s", new Object[]{3.6, 1.56});
                        }

                        var32 = var13;
                     }

                     var24 = var32.z.d(var13.U, var23, var5);
                  }

                  label178: {
                     jc.i var33 = var13;
                     if (var4 == 0) {
                        if (var13.U.W != com.larpclient.loader.features.q8.__.p.l) {
                           break label178;
                        }

                        rs.p();
                        var33 = var13;
                     }

                     if (var4 == 0) {
                        if (var33.r == null) {
                           var13.r = new bz(rs.d());
                           gw.a("KillFX", "Tung Tung Floss ready: articulated jump, landing at {}s, four Floss cycles, expiry={}s", new Object[]{1.62, 7.5});
                        }

                        var33 = var13;
                     }

                     var25 = var33.r.y(var13.U, var23, var5);
                  }

                  var11.add(new jc.y(var13, var13.O, var17, var23, var5, var16, var24, var25, this.K, var18));
                  if (var4 == 0) {
                     continue;
                  }
               }

               var34 = this;
               if (var4 != 0) {
                  break label170;
               }

               this.o = List.copyOf(var11);
               break;
            }

            if (this.f == null) {
               break;
            }

            this.f.Q(var6, var1);
            var34 = this;
         }

         var34.y = var1;
         break;
      }
   }

   public boolean hasFinishers() {
      int var1 = __$h.e;
      boolean var10000 = this.L.isEmpty();
      if (var1 == 0) {
         var10000 = !var10000;
      }

      return var10000;
   }

   public void tag(Entity var1, EntityRenderState var2) {
      int var3 = __$h.e;
      if (var1.level() == this.e) {
         Iterator var4 = this.L.iterator();

         while (true) {
            if (var4.hasNext()) {
               jc.i var5 = (jc.i)var4.next();
               if (var3 != 0) {
                  break;
               }

               if (var5.S == var1) {
                  var2.setData(F, new com.larpclient.loader.features.q8.jc.b(var1, this.e, this.K));
                  break;
               }

               if (var3 == 0) {
                  continue;
               }
            }

            return;
         }
      }
   }

   public boolean replaces(EntityRenderState var1, Object var2, int var3) {
      jc.y var13 = null;
      int var4;
      com.larpclient.loader.features.q8.jc.b var5;
      com.larpclient.loader.features.q8.jc.b var10;
      label91: {
         int var10000 = __$h.e;
         var5 = (com.larpclient.loader.features.q8.jc.b)var1.getData(F);
         var4 = var10000;
         var10 = var5;
         if (var4 == 0) {
            if (var5 == null) {
               return false;
            }

            var10 = var5;
            if (var4 != 0) {
               break label91;
            }

            var10 = (com.larpclient.loader.features.q8.jc.b)var5.world;
         }

         if (var10 != var2) {
            return false;
         }

         var10 = var5;
      }

      if (var4 != 0) {
         return (boolean)var10.generation;
      }

      if (var10.generation == var3) {
         for (jc.y var7 : this.o) {
            label56:
            if (var7.owner.S == var5.victim) {
               label96: {
                  int var12 = (this.L.contains(var7.owner) ? 1 : 0);
                  if (var4 == 0) {
                     if (var12 == 0) {
                        break label56;
                     }

                     var13 = var7;
                     if (var4 != 0) {
                        break label96;
                     }

                     var12 = var7.generation;
                  }

                  if (var12 != var5.generation) {
                     break label56;
                  }

                  var13 = var7;
               }

               double var16;
               int var14 = (var16 = var13.age - 0.25) == 0.0 ? 0 : (var16 < 0.0 ? -1 : 1);
               if (var4 != 0) {
                  return (var14 != 0);
               }

               if (var14 < 0) {
                  return true;
               }

               EntityRenderState var15 = var1;
               if (var4 == 0) {
                  if (!(var1 instanceof LivingEntityRenderState)) {
                     break label56;
                  }

                  var15 = var1;
               }

               LivingEntityRenderState var8 = (LivingEntityRenderState)var15;
               float var17;
               int var18 = (var17 = var8.deathTime - 0.0F) == 0.0F ? 0 : (var17 < 0.0F ? -1 : 1);
               if (var4 != 0) {
                  return (var18 != 0);
               }

               if (var18 > 0) {
                  return true;
               }
            }

            if (var4 != 0) {
               break;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   public boolean glowing() {
      return this.o.stream().anyMatch(var0 -> var0.owner.a);
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void render(sd var1, PoseStack var2, g6 var3, boolean var4) {
      int var10000 = __$h.e;
      long var6 = q2.W();
      int var5 = var10000;
      boolean var12 = false /* VF: Semaphore variable */;

      try {
         var12 = true;

         for (jc.y var9 : this.o) {
            if (var5 != 0) {
               var12 = false;
               return;
            }

            var10000 = var9.generation;
            if (var5 == 0) {
               if (var9.generation != com.larpclient.bk.U) {
                  continue;
               }

               var10000 = (var4 ? 1 : 0);
            }

            label127:
            if (var5 == 0) {
               if (var10000 != 0) {
                  var10000 = (var9.owner.a ? 1 : 0);
                  if (var5 != 0) {
                     break label127;
                  }

                  if (!var9.owner.a) {
                     continue;
                  }
               }

               this.M.u(var9.skin, var9.owner.U, var9.parts, var9.camera, var2, var3, var9.owner.L, (boolean)var4);
               var10000 = (var4 ? 1 : 0);
            }

            if (var5 == 0) {
               if (var10000 == 0 && var9.strike != null) {
                  rs.u(var2, var3, var9.strike.transform(), var9.strike.vertices(), var9.strike.colors(), var9.strike.opacity() * var9.fade);
               }

               var10000 = (var4 ? 1 : 0);
            }

            if (var10000 == 0 && var9.floss != null) {
               rs.u(var2, var3, var9.floss.transform(), var9.floss.vertices(), var9.floss.colors(), var9.floss.opacity() * var9.fade);
            }

            j9.W(var1, var9.owner.U, var9.parts, var9.age, var9.owner.L, var9.owner.m, (boolean)var4, var9.fade, var9.starPlane, var9.strike, var9.floss);
            if (var5 != 0) {
               break;
            }
         }

         label106:
         if (var4 == false) {
            jc var21 = this;
            if (var5 == 0) {
               if (this.f == null) {
                  var12 = false;
                  break label106;
               }

               var21 = this;
            }

            if (var5 == 0) {
               if (var21.y == null) {
                  var12 = false;
                  break label106;
               }

               var21 = this;
            }

            var21.f.G(var2, this.y, false, false, 1.0);
            var12 = false;
         } else {
            var12 = false;
         }
      } finally {
         if (var12) {
            q2.h("KillFX", var6);
         }
      }

      q2.h("KillFX", var6);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   private static final class i {
      final AbstractClientPlayer S;
      final __ U;
      final int L;
      final int m;
      final boolean a;
      final boolean v;
      final double C;
      AvatarRenderState O;
      _8 z;
      bz r;
      boolean t;
      boolean Q;
      int q;
      double u = Double.NaN;

      i(AbstractClientPlayer var1, __ var2, int var3, int var4, boolean var5, boolean var6, double var7) {
         this.S = var1;
         this.U = var2;
         this.L = var3;
         this.m = var4;
         this.a = var5;
         this.v = var6;
         this.C = var7;
      }

      boolean O() {
         int var1 = __$h.e;
         boolean var10000 = Double.isNaN(this.u);
         if (var1 == 0) {
            var10000 = !var10000;
         }

         return var10000;
      }

      void l(double var1) {
         int var3 = __$h.e;
         jc.i var10000 = this;
         if (var3 == 0) {
            if (this.O()) {
               return;
            }

            var10000 = this;
         }

         var10000.u = var1;
      }

      double u(double var1) {
         return this.O() ? 1.0 - __.I((var1 - this.u) / 0.45) : 1.0;
      }
   }

   private record y(
      jc.i owner,
      AvatarRenderState skin,
      __$h[] parts,
      double age,
      Vec3 camera,
      com.larpclient.loader.features.q8.jg.b starPlane,
      com.larpclient.loader.features.q8._8.u strike,
      com.larpclient.loader.features.q8.bz.p floss,
      int generation,
      double fade
   ) {
   }

   public static class b { public b(Object... args) {} 
    public static com.larpclient.loader.features.q8.jc.b world = null;
}

   public static class j { public j(Object... args) {} 
    public static byte time(Object... args) { return 0; }

    public static <T> T event(Object... args) { return null; }

    public static float pitch(Object... args) { return 0; }
}
}
