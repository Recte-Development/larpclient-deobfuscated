package com.larpclient.loader.features.q8;

import com.larpclient.gw;
import com.larpclient.loader.ud;
import java.util.BitSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.gizmos.GizmoStyle;
import net.minecraft.gizmos.Gizmos;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector3f;

public final class v implements ud {
   private final d q = new d();
   private Set<Long> f = Set.of();
   private ClientLevel F;
   private boolean m;
   private static  String[] a;
   private static  String[] b;

   public void reset(com.larpclient.loader.ud.e var1, ClientLevel var2) {
      this.Y(var2);
      var1.dismissAlerts();
   }

   private void Y(ClientLevel var1) {
      this.q.K();
      this.f = Set.of();
      this.m = false;
      this.F = var1;
   }

   public void close() {
      this.Y(null);
   }

   public int discoveries() {
      return this.f.size();
   }

   public int tracked() {
      return this.q.M();
   }

   public void sensitivityChanged() {
      this.m = true;
   }

   public void unload(ClientLevel var1, LevelChunk var2) {
      if (var1 == this.F) {
         this.q.h(var2.getPos().pack());
         this.m = true;
         this.f = this.q.m();
      }
   }

   public void capture(com.larpclient.loader.ud.e var1, ClientLevel var2, int var3, int var4, BitSet var5, BitSet var6, List<byte[]> var7) {
      int var8 = __$h.e;
      ClientLevel var10000 = this.F;
      if (var8 == 0) {
         if (this.F != var2) {
            this.reset(var1, var2);
         }

         var10000 = var2;
      }

      if (var10000.getChunkSource().getChunkNow(var3, var4) != null) {
         try {
            List var9 = var7.stream().map(d::J).toList();
            boolean var10 = this.q.a(var3, var4, var2.getSectionsCount(), var2.getMinSectionY(), var5, var6, var9);
            this.m |= var10;
         } catch (RuntimeException var11) {
            gw.f("BaseFinding", "Motion Scanner packet classification failed; later light updates can recover", var11);
         }
      }
   }

   public void tick(com.larpclient.loader.ud.e var1) {
      int var10000 = __$h.e;
      Minecraft var3 = Minecraft.getInstance();
      int var2 = var10000;
      v var8 = this;
      if (var2 == 0) {
         if (this.F != var3.level) {
            this.reset(var1, var3.level);
         }

         var8 = this;
      }

      var10000 = var8.q.W(var1x -> {
         ChunkPos var3x = ChunkPos.unpack(var1x);
         return this.F.getChunkSource().getChunkNow(var3x.x(), var3x.z()) != null;
      });
      if (var2 == 0) {
         if (var10000 != 0) {
            this.f = this.q.m();
         }

         double var10;
         var10000 = (var10 = var3.player.getY() - 0.0) == 0.0 ? 0 : (var10 < 0.0 ? -1 : 1);
      }

      if (var2 == 0) {
         if (var10000 < 0) {
            return;
         }

         var10000 = (this.m ? 1 : 0);
      }

      if (var10000 != 0) {
         ChunkPos var4 = var3.player.chunkPosition();
         Iterator var5 = this.q.R(var1.sensitivity(), var4.x(), var4.z()).iterator();

         while (true) {
            if (var5.hasNext()) {
               long var6 = (Long)var5.next();
               if (var2 != 0) {
                  break;
               }

               this.p(var1, var6);
               if (var2 == 0) {
                  continue;
               }
            }

            this.f = this.q.m();
            this.m = false;
            break;
         }
      }
   }

   private void p(com.larpclient.loader.ud.e var1, long var2) {
      net.minecraft.client.multiplayer.chat.ChatListener var9 = null;
      String var11 = null;
      int var10001 = __$h.e;
      Minecraft var5 = Minecraft.getInstance();
      int var4 = var10001;
      ChunkPos var6 = ChunkPos.unpack(var2);
      int var7 = var6.getMinBlockX() + 8;
      int var8 = var6.getMinBlockZ() + 8;
      gw.a(a(7648, 16445), "Motion Scanner discovery: chunk [{}, {}], center {}, {}", new Object[]{var6.x(), var6.z(), var7, var8});
      com.larpclient.loader.ud.e var10000 = var1;
      if (var4 == 0) {
         if (var1.soundNotification()) {
            var5.player.playSound((SoundEvent)SoundEvents.NOTE_BLOCK_CHIME.value(), 1.2F, 1.2F);
         }

         var10000 = var1;
      }

      if (var4 == 0) {
         if (var10000.chatNotifications()) {
            label37: {
               var9 = var5.gui.chatListener();
               var10001 = (var1.showCoords() ? 1 : 0);
               if (var4 == 0) {
                  if (var10001 == 0) {
                     var11 = "";
                     break label37;
                  }

                  var10001 = var7;
               }

               var11 = ": " + var10001 + ", " + var8;
            }

            var9.handleSystemMessage(Component.literal("(Motion Scanner) Base detected" + var11), false);
         }

         var10000 = var1;
      }

      if (var4 == 0) {
         if (!var10000.hudNotification()) {
            return;
         }

         var10000 = var1;
      }

      var10000.alert("Base detected");
   }

   public void draw(com.larpclient.loader.ud.e var1) {
      int var10000 = __$h.e;
      Minecraft var3 = Minecraft.getInstance();
      int var2 = var10000;
      if (this.F == var3.level) {
         ChunkPos var4 = var3.player.chunkPosition();
         int var5 = var1.highlightColor() & 16777215 | var1.opacity() << 24;
         Camera var6 = var3.gameRenderer.mainCamera();
         Vector3f var7 = new Vector3f(0.0F, 0.0F, -1.0F).rotate(var6.rotation());
         Vec3 var8 = var6.position().add(var7.x * 0.1, var7.y * 0.1, var7.z * 0.1);
         byte var9 = (byte)(var1.showTracers() ? 1 : 0);
         double var10 = var1.tracerAlpha();

         try {
            Iterator var12 = this.f.iterator();

            label55:
            while (true) {
               var10000 = (var12.hasNext() ? 1 : 0);

               ChunkPos var15;
               do {
                  if (var10000 == 0) {
                     return;
                  }

                  long var13 = (Long)var12.next();
                  if (var2 != 0) {
                     return;
                  }

                  var15 = ChunkPos.unpack(var13);
                  ChunkPos var19 = var15;
                  if (var2 == 0) {
                     if (Math.abs((long)var15.x() - var4.x()) > 17L) {
                        continue label55;
                     }

                     var19 = var15;
                  }

                  var10000 = var19.z();
               } while (var2 != 0);

               if (Math.abs((long)var10000 - var4.z()) <= 17L && this.F.getChunkSource().getChunkNow(var15.x(), var15.z()) != null) {
                  label50: {
                     AABB var16 = new AABB(var15.getMinBlockX(), -64.0, var15.getMinBlockZ(), var15.getMinBlockX() + 16, 320.0, var15.getMinBlockZ() + 16);
                     Gizmos.cuboid(var16, GizmoStyle.fill(var5)).setAlwaysOnTop();
                     byte var20 = var9;
                     if (var2 == 0) {
                        if (var9 == 0) {
                           break label50;
                        }

                        double var21;
                        var20 = (byte)((var21 = var10 - 0.0) == 0.0 ? 0 : (var21 < 0.0 ? -1 : 1));
                     }

                     if (var20 > 0) {
                        Gizmos.line(var8, var16.getCenter(), var5 & 16777215 | (int)var10 << 24, 1.0F).setAlwaysOnTop();
                     }
                  }

                  if (var2 != 0) {
                     break;
                  }
               }
            }
         } catch (RuntimeException var17) {
            gw.f("BaseFinding", "Motion Scanner render failed; evidence retained", var17);
         }
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
