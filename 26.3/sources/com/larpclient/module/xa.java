package com.larpclient.module;

import com.larpclient.gw;
import com.larpclient.rm;
import com.larpclient.loader.ng;
import com.larpclient.loader.features.q8._9;
import com.mojang.blaze3d.vertex.PoseStack;
import java.util.List;
import java.util.Objects;
import java.util.function.Predicate;
import java.util.function.Supplier;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.network.protocol.game.ClientboundAnimatePacket;
import net.minecraft.network.protocol.game.ClientboundDamageEventPacket;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;

public final class xa extends Module {
   private static  boolean a;
   private static Supplier<ng> F;
   private static Supplier<ng> T;
   private static xa I;
   private final z j = this.addSetting(new z("Size", "Damage text size", 1.0, 0.5, 2.5, 0.1));
   private final z R = this.addSetting(new z("Life Time", "Marker lifetime in milliseconds", 1000.0, 300.0, 2500.0, 100.0));
   private final com.larpclient.module.q i = this.addSetting(new com.larpclient.module.q("Self Damage", "Show your own health loss", true));
   private final com.larpclient.module.q J = this.addSetting(new com.larpclient.module.q("Friend Hits", "Show damage attributed to friends", true));
   private final i y = this.addSetting(new i("Color", "Color by damage or a chosen tint", "Damage", "Damage", "Custom"));
   private final f l = this.addSetting(new f("Custom Color", "Chosen damage marker tint", -48060));
   private final ng c;
   private final Predicate<Entity> N;
   private static  String[] b;
   private static  String[] d;

   public xa() {
      super("Damage Markers", "Shows floating numbers for damage you deal and health you lose", Category.VISUALS, -1);
      this.c = a ? null : new _9();
      this.N = this::O;
      I = this;
      this.l.N(() -> this.y.b("Custom"));
   }

   public static xa N() {
      return I;
   }

   public List<p<?>> o() {
      return List.of(this.i, this.J);
   }

   public List<p<?>> N$Listp() {
      return List.of(this.j, this.R, this.y, this.l);
   }

   @Override
   public void onEnable() {
      this.g();
      gw.C(b(-3587, 6311), "Enabled; observed health loss, 8-block trigger range, 256 marker budget");
   }

   @Override
   public void onDisable() {
      this.g();
   }

   public void g() {
      boolean var10000 = wm.h;
      ng var2 = this.D();
      boolean var1 = var10000;
      ng var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.clear();
   }

   private boolean O(Entity var1) {
      boolean var2 = wm.h;
      boolean var10000 = var1 instanceof Player;
      if (!var2) {
         if (var10000) {
            w0 var3 = rm.O(w0.class);
            w0 var4 = var3;
            if (!var2) {
               if (var3 == null) {
                  return false;
               }

               var4 = var3;
            }

            var10000 = var4.p(var1.getName().getString());
            if (var2) {
               return var10000;
            }

            if (var10000) {
               return true;
            }

            return false;
         }

         var10000 = false;
      }

      return var10000;
   }

   private ng B() {
      boolean var1 = wm.h;
      xa var10000 = this;
      if (!var1) {
         if (!this.isRuntimeActive()) {
            return null;
         }

         var10000 = this;
      }

      if (!var1) {
         if (!var10000.isInGame()) {
            return null;
         }

         var10000 = this;
      }

      ng var2 = var10000.a();
      ng var3 = var2;
      if (!var1) {
         if (var2 != null) {
            var2.bind(getMc().level, this.getPlayer());
         }

         var3 = var2;
      }

      return var3;
   }

   public void s(Entity var1) {
      boolean var10000 = wm.h;
      ng var3 = this.B();
      boolean var2 = var10000;
      if (var3 != null) {
         Entity var5 = var1;
         if (!var2) {
            if (!(var1 instanceof LivingEntity)) {
               return;
            }

            var5 = var1;
         }

         LivingEntity var4 = (LivingEntity)var5;
         if (!var2) {
            if (var1 == this.getPlayer()) {
               return;
            }

            var3.attack(var4);
         }
      }
   }

   public void Z(ClientboundDamageEventPacket var1) {
      boolean var10000 = wm.h;
      ng var3 = this.B();
      boolean var2 = var10000;
      ng var4 = var3;
      if (!var2) {
         if (var3 == null) {
            return;
         }

         var4 = var3;
      }

      var4.damage(getMc().level, this.getPlayer(), var1, this.i.getValue(), this.J.getValue(), this.N);
   }

   public void A(ClientboundAnimatePacket var1) {
      boolean var10000 = wm.h;
      ng var3 = this.B();
      boolean var2 = var10000;
      Object var4 = var3;
      if (!var2) {
         if (var3 == null) {
            return;
         }

         var4 = this.J.getValue();
      }

      if ((Boolean)var4) {
         var3.animation(getMc().level, var1, this.N);
      }
   }

   @Override
   public void onTick() {
      boolean var1 = wm.h;
      ng var2 = this.B();
      if (!var1) {
         if (var2 == null) {
            this.g();
            return;
         }

         var2.tick(getMc().level, this.getPlayer(), this.i.getValue(), this.J.getValue(), this.R.getValue() / 1000.0, this.N);
      }
   }

   public void J(CameraRenderState var1) {
      boolean var10000 = wm.h;
      ng var3 = this.B();
      boolean var2 = var10000;
      ng var4 = var3;
      if (!var2) {
         if (var3 == null) {
            return;
         }

         var4 = var3;
      }

      var4.prepare(var1, this.j.getValue(), this.y.b("Custom"), this.l.getValue());
   }

   public void w(PoseStack var1, CameraRenderState var2) {
      boolean var3 = wm.h;
      xa var10000 = this;
      if (!var3) {
         if (!this.isRuntimeActive()) {
            return;
         }

         var10000 = this;
      }

      ng var4 = var10000.a();
      ng var5 = var4;
      if (!var3) {
         if (var4 == null) {
            return;
         }

         var5 = var4;
      }

      var5.render(var1, var2, getMc().level);
   }

   public void c() {
      boolean var10000 = wm.h;
      ng var2 = this.D();
      boolean var1 = var10000;
      ng var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.endFrame();
   }

   private ng a() {
      boolean var1 = wm.h;
      ng var2;
      if (a) {
         var2 = F;
         if (!var1) {
            if (F == null) {
               return null;
            }

            var2 = F.get();
         }

         var2 = var2;
      } else {
         var2 = this.c;
      }

      return var2;
   }

   private ng D() {
      boolean var1 = wm.h;
      ng var2;
      if (a) {
         var2 = T;
         if (!var1) {
            if (T == null) {
               return null;
            }

            var2 = T.get();
         }

         var2 = var2;
      } else {
         var2 = this.c;
      }

      return var2;
   }

   public static void Y(Supplier<ng> var0, Supplier<ng> var1) {
      if (!a) {
         throw new IllegalStateException("The streamed Damage Markers host requires its bootstrap marker");
      }

      F = Objects.requireNonNull(var0);
      T = Objects.requireNonNull(var1);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }
}
