package com.larpclient.loader.features.q8;

import com.larpclient.gb;
import com.larpclient.gu;
import com.larpclient.gw;
import com.larpclient.ht;
import com.larpclient.q2;
import com.larpclient.qo;
import com.larpclient.ri;
import com.larpclient.loader.ni;
import com.larpclient.m5.t;
import com.mojang.blaze3d.systems.RenderSystem;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Set;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityAttachment;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Vector3f;

public final class bg implements ni {
   private final Set<Integer> f = new HashSet<>();
   private static final int b = -15;
   private static final int i = 4;
   private static final int M = 3;
   private static final int D = 4;
   private static final float l = 0.75F;
   private static final float S = 13.0F;
   private static final int o = -15329768;
   private static final int H = -1;
   private static final int E = -4934470;
   private static final int C = -41892;
   private static  String[] a;
   private static  String[] c;

   public void clear() {
      this.f.clear();
   }

   public boolean drew(int var1) {
      return this.f.contains(var1);
   }

   private static boolean S(com.larpclient.loader.ni.d var0, boolean var1, boolean var2) {

      int var3 = __$h.e;
      boolean var10000 = var1;
      if (var3 == 0) {
         if (!var1) {
            return (Boolean)var0.players().getValue();
         }

         var10000 = (Boolean)var0.self().getValue();
      }

      if (var3 == 0) {
         if (var10000) {
            if (var3 != 0) {
               return var2;
            }

            if (var2) {
               return true;
            }
         }

         var10000 = false;
      }

      return var10000;
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void render(com.larpclient.loader.ni.d var1, GuiGraphicsExtractor var2, float var3) {
      float var59 = 0;
      Minecraft var5 = Minecraft.getInstance();
      long var6 = q2.W();
      Camera var8 = var5.gameRenderer.mainCamera();
      Vec3 var9 = var8.position();
      Matrix4f var10 = var8.getViewRotationProjectionMatrix(new Matrix4f());
      Vector3f var11 = var8.rotation().transform(new Vector3f(0.0F, 0.025F * ((Double)var1.scale().getValue()).floatValue(), 0.0F));
      int var10000 = __$h.e;
      int var12 = var5.getWindow().getGuiScaledWidth();
      int var13 = var5.getWindow().getGuiScaledHeight();
      boolean var14 = RenderSystem.getDevice().getDeviceInfo().isZZeroToOne();
      int var15 = 0;
      Iterator var16 = var5.level.entitiesForRendering().iterator();
      int var4 = var10000;

      label523:
      while (var16.hasNext()) {
         Object var56 = var16.next();

         label518:
         while (true) {
            Entity var17 = (Entity)var56;
            if (var4 != 0) {
               return;
            }

            Entity var57 = var17;
            if (var4 == 0) {
               if (!(var17 instanceof LivingEntity)) {
                  continue label523;
               }

               var57 = var17;
            }

            LivingEntity var18 = (LivingEntity)var57;
            Object var58 = var18;
            if (var4 == 0) {
               if (!var18.isAlive() && var4 == 0) {
                  continue label523;
               }

               var58 = var17;
            }

            label530: {
               if (var4 == 0) {
                  if (var58 instanceof Player) {
                     if (!S(var1, var17 == var5.player, var8.isDetached())) {
                        continue label523;
                     }
                     break label530;
                  }

                  var58 = var17;
               }

               if (var4 == 0) {
                  if (var58 instanceof Enemy) {
                     if (!(Boolean)var1.mobs().getValue()) {
                        continue label523;
                     }
                     break label530;
                  }

                  var58 = var17;
               }

               if (var4 == 0) {
                  if (!(var58 instanceof Animal)) {
                     continue label523;
                  }

                  var58 = var1.animals().getValue();
               }

               if (!(Boolean)var58) {
                  continue label523;
               }
            }

            double var19 = var5.player.distanceTo(var17);
            if (var19 > (Double)var1.range().getValue()) {
               continue label523;
            }

            Vec3 var21;
            Vec3 var22;
            double var63;
            label454: {
               var21 = var17.getPosition(var3);
               var22 = var17.getAttachments().getNullable(EntityAttachment.NAME_TAG, 0, var17.getYRot(var3));
               var59 = var17.getBbHeight();
               Vec3 var10001 = var22;
               if (var4 == 0) {
                  if (var22 == null) {
                     var63 = 0.0;
                     break label454;
                  }

                  var10001 = var22;
               }

               var63 = var10001.y;
            }

            double var23;
            label460: {
               var23 = Math.max(var59, var63);
               Vec3 var64 = var22;
               if (var4 == 0) {
                  if (var22 == null) {
                     var63 = 0.0;
                     break label460;
                  }

                  var64 = var22;
               }

               var63 = var64.x;
            }

            double var66;
            double var10002;
            label466: {
               var10002 = var23 + (Double)var1.height().getValue();
               Vec3 var10003 = var22;
               if (var4 == 0) {
                  if (var22 == null) {
                     var66 = 0.0;
                     break label466;
                  }

                  var10003 = var22;
               }

               var66 = var10003.z;
            }

            t var25 = com.larpclient.m5.n(var21.add(var63, var10002, var66), var9, var10, var11, var12, var13, var14);
            if (var4 == 0) {
               if (var25 == null) {
                  continue label523;
               }

               var15++;
            }

            int var60 = var15;
            if (var4 == 0) {
               if (var15 > 128) {
                  break label523;
               }

               var60 = (Boolean)var1.health().getValue();
            }

            String var26 = var60 != 0 ? String.format(Locale.ROOT, "%.1f", ht.w(var18)) : null;
            String var27 = var1.distance().getValue() && var17 != var5.player ? (int)var19 + "m" : null;
            var2.pose().pushMatrix();
            boolean var41 = false /* VF: Semaphore variable */;

            label515: {
               try {
                  var41 = true;
                  var2.pose().translate(var25.x(), var25.y()).scale(var25.scale());
                  MutableComponent var28 = Component.empty()
                     .append(ri.S(ri.S(gu.N(var17.getUUID(), var17.getName().getString()), 160, com.larpclient.ri.j.P), com.larpclient.ri.j.P));
                  Object var61 = var26;
                  if (var4 == 0) {
                     if (var26 != null) {
                        var28.append(h(" [", -4934470)).append(h(var26, -41892)).append(h("]", -4934470));
                     }

                     var61 = var27;
                  }

                  if (var4 == 0) {
                     if (var61 != null) {
                        var28.append(h(" " + var27, -4934470));
                     }

                     var61 = var1.background().getValue();
                  }

                  byte var62 = (Boolean)var61;
                  if (var4 == 0) {
                     var62 = (byte)(var62 != 0 ? gb.n(-15329768, (Double)var1.opacity().getValue()) : 0);
                  }

                  byte var29 = var62;
                  V(var2, var28, -15, -1, var29);
                  if (var4 != 0) {
                     var41 = false;
                     break;
                  }

                  if ((Boolean)var1.items().getValue()) {
                     ArrayList var30 = new ArrayList(6);
                     EquipmentSlot[] var31 = new EquipmentSlot[]{
                        EquipmentSlot.MAINHAND, EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET, EquipmentSlot.OFFHAND
                     };
                     int var32 = var31.length;
                     int var33 = 0;

                     label508:
                     while (true) {
                        if (var33 < var32) {
                           var56 = var31;
                           if (var4 != 0) {
                              var41 = false;
                              continue label518;
                           }

                           EquipmentSlot var34 = var31[var33];
                           ItemStack var35 = var18.getItemBySlot(var34);
                           if (var4 == 0) {
                              if (!var35.isEmpty()) {
                                 var30.add(var35);
                              }

                              var33++;
                           }

                           if (var4 == 0) {
                              continue;
                           }
                        }

                        float var48 = -32.0F;
                        var32 = 0;

                        while (true) {
                           if (var32 >= var30.size()) {
                              break label508;
                           }

                           var2.pose().pushMatrix();
                           if (var4 != 0) {
                              var41 = false;
                              break label518;
                           }

                           try {
                              var2.pose().translate((var32 - (var30.size() - 1) / 2.0F) * 13.0F - 6.0F, var48).scale(0.75F);
                              var2.item(var18, (ItemStack)var30.get(var32), 0, 0, var17.getId());
                           } finally {
                              var2.pose().popMatrix();
                           }

                           var32++;
                           if (var4 != 0) {
                              break label508;
                           }
                        }
                     }
                  }

                  this.f.add(var17.getId());
                  var41 = false;
                  break label515;
               } catch (RuntimeException var46) {
                  gw.f("Render", "Nametag submission failed", var46);
                  var41 = false;
               } finally {
                  if (var41) {
                     var2.pose().popMatrix();
                  }
               }

               var2.pose().popMatrix();
               break;
            }

            var2.pose().popMatrix();
            break;
         }

         if (var4 != 0) {
            break;
         }
      }

      q2.h("Nametags", var6);
   }

   private static MutableComponent h(String var0, int var1) {
      return ri.S(var0, com.larpclient.ri.j.e).copy().withColor(var1 & 16777215);
   }

   private static void V(GuiGraphicsExtractor var0, Component var1, int var2, int var3, int var4) {
      Font var6 = Minecraft.getInstance().font;
      int var10000 = __$h.e;
      int var7 = var6.width(var1);
      int var5 = var10000;
      int var8 = -var7 / 2;
      if (var4 != 0) {
         qo.g(var0, var8 - 4, var2 - 3, var7 + 8, 15.0F, 4.0F, var4);
      }

      int var10006 = var4;
      if (var5 == 0) {
         var10006 = var4 == 0 ? 1 : 0;
      }

      var0.text(var6, var1, var8, var2, var3, (var10006 != 0));
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
