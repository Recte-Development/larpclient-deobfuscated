package com.larpclient.loader.features.q8;

import com.larpclient.loader.p8;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.world.entity.Avatar;

public final class q implements p8 {
   private final Set<x> e = Collections.newSetFromMap(new WeakHashMap<>());

   public void motion(Avatar var1, AvatarRenderState var2, float var3, float var4, float var5, float[] var6) {
      x.b(var1, var2, var3, var4, var5, var6);
   }

   public Object apply(PlayerModel var1, Object var2, int var3, float var4, float var5, float[] var6) {
      int var7 = __$h.e;
      Object var10002 = var2;
      if (var7 == 0) {
         if (!(var2 instanceof x)) {
            return this.F(x.a(var1, null, var3, var4, var5, var6));
         }

         var10002 = var2;
      }

      x var8 = (x)var10002;
      return this.F(x.a(var1, var8, var3, var4, var5, var6));
   }

   public Object preview(ModelPart var1, ModelPart var2, ModelPart var3, AvatarRenderState var4, Object var5, float var6, float var7, float var8) {
      int var9 = __$h.e;
      Object var10005 = var5;
      if (var9 == 0) {
         if (!(var5 instanceof x)) {
            return this.F(x.R(var1, var2, var3, var4, null, var6, var7, var8));
         }

         var10005 = var5;
      }

      x var10 = (x)var10005;
      return this.F(x.R(var1, var2, var3, var4, var10, var6, var7, var8));
   }

   public void close() {
      int var10000 = __$h.e;
      Iterator var2 = this.e.iterator();
      int var1 = var10000;

      while (true) {
         if (var2.hasNext()) {
            x var3 = (x)var2.next();
            if (var1 != 0) {
               break;
            }

            var3.Q();
            if (var1 == 0) {
               continue;
            }
         }

         this.e.clear();
         break;
      }
   }

   private x F(x var1) {
      int var2 = __$h.e;
      x var10000 = var1;
      if (var2 == 0) {
         if (var1 != null) {
            if (var2 != 0) {
               return var1;
            }

            if (var1.P != this) {
               var1.P = this;
               this.e.add(var1);
            }
         }

         var10000 = var1;
      }

      return var10000;
   }
}
