package com.larpclient.module;

import com.larpclient.gw;
import com.larpclient.loader.p8;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.function.BiPredicate;
import java.util.function.BooleanSupplier;
import java.util.function.Supplier;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.world.entity.Avatar;
import net.minecraft.world.entity.player.Player;

public final class wy extends Module {
   public static final double B = 0.25;
   public static final double v = 2.5;
   private static  boolean t;
   private static Supplier<p8> o;
   private static Supplier<p8> T;
   private static BooleanSupplier N;
   private static BiPredicate<Object, float[]> X;
   private static  float[] I;
   private static volatile wy W;
   public final com.larpclient.module.q D = this.addSetting(new com.larpclient.module.q(b(27838, 21506), b(27827, 23004), true));
   public final com.larpclient.module.q J = this.addSetting(new com.larpclient.module.q(b(27812, -15369), b(27826, 32031), false));
   public final com.larpclient.module.q p = this.addSetting(new com.larpclient.module.q(b(27832, -22695), b(27815, 12604), true));
   public final z w = this.addSetting(new z(b(27834, 3119), b(27816, -9960), 1.0, 0.5, 2.5, 0.05));
   public final com.larpclient.module.q c = this.addSetting(new com.larpclient.module.q(b(27828, -7306), b(27836, 13827), true));
   public final z u = this.addSetting(new z(b(27819, -17387), b(27818, -30715), 1.0, 0.5, 2.5, 0.05));
   public final com.larpclient.module.q m = this.addSetting(new com.larpclient.module.q(b(27837, -271), b(27784, 29927), true));
   public final z s = this.addSetting(new z(b(27809, -1159), b(27825, -733), 1.0, 0.25, 2.5, 0.05));
   private final p8 b;
   private static  String[] a;
   private static  String[] d;

   public wy() {
      super(b(27832, -22695), b(27824, -14689), Category.RENDER, -1);
      this.b = t ? null : new com.larpclient.loader.features.q8.q();
      W = this;
      this.w.R(b(27817, -22776));
      this.w.N(this.p::getValue);
      this.u.N(this.c::getValue);
      this.s.N(this.m::getValue);
      this.D.h(var0 -> gw.C(b(27832, -22695), b(27823, 25100), var0));
      this.J.h(var0 -> gw.C(b(27832, -22695), b(27811, -4417), var0));
      this.p.h(var0 -> gw.C(b(27832, -22695), b(27835, -1185), var0));
      this.w.h(var0 -> gw.C(b(27832, -22695), b(27808, -9929), var0));
      this.c.h(var0 -> gw.C(b(27832, -22695), b(27813, 501), var0));
      this.u.h(var0 -> gw.C(b(27832, -22695), b(27831, 28455), var0));
      this.m.h(var0 -> gw.C(b(27832, -22695), b(27810, -6906), var0));
      this.s.h(var0 -> gw.C(b(27832, -22695), b(27839, -24659), var0));
   }

   public static wy X() {
      return W;
   }

   @Override
   public String getDisplayName() {
      return b(27833, -22183);
   }

   @Override
   public List<String> getSearchAliases() {
      return List.of(b(27786, 28607), b(27791, -22287), b(27830, -16100), b(27821, -15894), b(27785, 24721), b(27787, 10809));
   }

   @Override
   public void onEnable() {
      gw.C(
         b(27822, 8958),
         b(27829, 15093),
         this.D.getValue(),
         this.J.getValue(),
         this.p.getValue(),
         this.w.getValue(),
         this.c.getValue(),
         this.u.getValue(),
         this.m.getValue(),
         this.s.getValue()
      );
   }

   public float W(Avatar var1) {
      boolean var2;
      wy var3;
      label32: {
         var2 = wm.h;
         Object var10000 = this;
         if (!var2) {
            if (!this.isRuntimeActive()) {
               return 0.0F;
            }

            var3 = this;
            if (var2) {
               break label32;
            }

            var10000 = this.p.getValue();
         }

         if (!(Boolean)var10000) {
            return 0.0F;
         }

         var3 = this;
      }

      if (!var2) {
         if (!var3.Y(var1)) {
            return 0.0F;
         }

         var3 = this;
      }

      return d(var3.w);
   }

   public float o(Avatar var1) {
      boolean var2;
      wy var3;
      label32: {
         var2 = wm.h;
         Object var10000 = this;
         if (!var2) {
            if (!this.isRuntimeActive()) {
               return 0.0F;
            }

            var3 = this;
            if (var2) {
               break label32;
            }

            var10000 = this.c.getValue();
         }

         if (!(Boolean)var10000) {
            return 0.0F;
         }

         var3 = this;
      }

      if (!var2) {
         if (!var3.Y(var1)) {
            return 0.0F;
         }

         var3 = this;
      }

      return d(var3.u);
   }

   public float W() {
      boolean var1 = wm.h;
      Object var10000 = this;
      if (!var1) {
         if (!this.isRuntimeActive()) {
            return 0.0F;
         }

         var10000 = this.m.getValue();
      }

      if (!var1) {
         if (!(Boolean)var10000) {
            return 0.0F;
         }

         var10000 = this.s.getValue();
      }

      return (float)Math.clamp((Double)var10000, 0.25, 2.5);
   }

   public float j() {
      boolean var1 = wm.h;
      Object var10000 = this;
      if (!var1) {
         if (!this.isOperational()) {
            return 0.0F;
         }

         var10000 = this.D.getValue();
      }

      if (!var1) {
         if (!(Boolean)var10000) {
            return 0.0F;
         }

         if (var1) {
            return d(this.w);
         }

         var10000 = this.p.getValue();
      }

      return !(Boolean)var10000 ? 0.0F : d(this.w);
   }

   public float e() {
      boolean var1 = wm.h;
      Object var10000 = this;
      if (!var1) {
         if (!this.isOperational()) {
            return 0.0F;
         }

         var10000 = this.D.getValue();
      }

      if (!var1) {
         if (!(Boolean)var10000) {
            return 0.0F;
         }

         if (var1) {
            return d(this.u);
         }

         var10000 = this.c.getValue();
      }

      return !(Boolean)var10000 ? 0.0F : d(this.u);
   }

   public float v() {
      boolean var1 = wm.h;
      Object var10000 = this;
      if (!var1) {
         if (!this.isOperational()) {
            return 0.0F;
         }

         var10000 = this.m.getValue();
      }

      if (!var1) {
         if (!(Boolean)var10000) {
            return 0.0F;
         }

         var10000 = this.s.getValue();
      }

      return (float)Math.clamp((Double)var10000, 0.25, 2.5);
   }

   private static float d(z var0) {
      return (float)Math.clamp(var0.getValue(), 0.5, 2.5);
   }

   private static float y(float var0) {
      boolean var1 = wm.h;
      float var10000 = var0;
      if (!var1) {
         if (var0 <= 0.0F) {
            return 0.0F;
         }

         var10000 = var0;
      }

      return (float)Math.clamp(var10000, 0.5, 2.5);
   }

   private boolean Y(Avatar var1) {

      net.minecraft.world.entity.Avatar var7 = null;
      boolean var2;
      Object var5;
      boolean var10000 = wm.h;
      Minecraft var3 = getMc();
      var2 = var10000;
      var5 = var3;
      label45:
      if (!var2) {
         if (var3 != null) {
            var5 = var1;
            if (var2) {
               break label45;
            }

            if (var1 == var3.player) {
               return this.D.getValue();
            }
         }

         var5 = this.J.getValue();
      }

      label49: {
         var10000 = (Boolean)var5;
         if (!var2) {
            if (!var10000) {
               return false;
            }

            var7 = var1;
            if (var2) {
               break label49;
            }

            var10000 = var1 instanceof Player;
         }

         if (!var10000) {
            return false;
         }

         var7 = var1;
      }

      Player var4 = (Player)var7;
      var10000 = var4.isSpectator();
      return var2 ? var10000 : !var10000;
   }

   public static void N(Object var0, int var1) {
      boolean var2 = wm.h;
      Object var10000 = var0;
      if (!var2) {
         if (!(var0 instanceof PlayerModel)) {
            return;
         }

         var10000 = var0;
      }

      if (!var2) {
         if (!(var10000 instanceof p8.v)) {
            return;
         }

         var10000 = var0;
      }

      p8.v var3 = (p8.v)var10000;
      var3.larp$boobsKind(var1);
   }

   public static void B(Avatar var0, AvatarRenderState var1, float var2) {
      float var12 = 0;
      p8.d var4 = (p8.d)var1;
      var4.larp$boobs(0.0F);
      var4.larp$butt(0.0F);
      float[] var5 = var4.larp$motion();
      Arrays.fill(var5, 0.0F);
      wy var6 = W;
      boolean var3 = wm.h;
      if (var6 != null) {
         float var7;
         float var8;
         float var9;
         label69: {
            wy var13;
            label73: {
               boolean var10000 = X.test(var0, I);
               if (!var3) {
                  if (var10000) {
                     label63: {
                        var7 = y(I[0]);
                        var8 = y(I[1]);
                        float[] var11 = I;
                        byte var10001 = 2;
                        if (!var3) {
                           if (!(I[2] > 0.0F)) {
                              var12 = 0.0F;
                              break label63;
                           }

                           var11 = I;
                           var10001 = 2;
                        }

                        var12 = (float)Math.clamp(var11[var10001], 0.25, 2.5);
                     }

                     var9 = var12;
                     if (!var3) {
                        break label69;
                     }
                  }

                  var13 = var6;
                  if (var3) {
                     break label73;
                  }

                  var10000 = var6.isEnabled();
               }

               if (!var10000) {
                  return;
               }

               var13 = var6;
            }

            var7 = var13.W(var0);
            var8 = var6.o(var0);
            var9 = -1.0F;
         }

         label50: {
            float var14 = var7;
            float var15 = 0.0F;
            if (!var3) {
               if (!(var7 <= 0.0F)) {
                  break label50;
               }

               var14 = var8;
               var15 = 0.0F;
            }

            if (var14 <= var15) {
               return;
            }
         }

         p8 var10 = var6.V();
         if (!var3) {
            if (var10 == null) {
               return;
            }

            var4.larp$boobs(var7);
            var4.larp$butt(var8);
         }

         float var10005 = var9;
         if (!var3) {
            var10005 = var9 < 0.0F ? var6.W() : var9;
         }

         var10.motion(var0, var1, var2, var8, var10005, var5);
      }
   }

   public static void N(BooleanSupplier var0, BiPredicate<Object, float[]> var1) {
      if (var0 != null && var1 != null) {
         BooleanSupplier var2 = N;
         N = () -> {
            boolean var2x = wm.h;
            boolean var10000 = var2.getAsBoolean();
            if (!var2x) {
               if (!var10000) {
                  var10000 = var0.getAsBoolean();
                  if (var2x) {
                     return var10000;
                  }

                  if (!var10000) {
                     return false;
                  }
               }

               var10000 = true;
            }

            return var10000;
         };
         X = X.or(var1);
      }
   }

   public static boolean P() {
      return N.getAsBoolean();
   }

   public static Object f(PlayerModel var0, Object var1, int var2, float var3, float var4, float[] var5) {
      boolean var6;
      var6 = wm.h;
      label54:
      if (var1 == null) {
         float var9;
         float var10001;
         label68: {
            int var10000 = var2;
            if (!var6) {
               if (var2 == 0) {
                  return null;
               }

               var9 = var3;
               var10001 = 0.0F;
               if (var6) {
                  break label68;
               }

               float var16;
               var10000 = (var16 = var3 - 0.0F) == 0.0F ? 0 : (var16 < 0.0F ? -1 : 1);
            }

            if (var10000 > 0) {
               break label54;
            }

            var9 = var4;
            var10001 = 0.0F;
         }

         if (var9 <= var10001) {
            return null;
         }
      }

      wy var7 = W;
      p8 var10 = var7;
      if (!var6) {
         if (var7 != null) {
            label42: {
               label41: {
                  float var11 = var3;
                  float var15 = 0.0F;
                  if (!var6) {
                     if (var3 > 0.0F) {
                        break label41;
                     }

                     var11 = var4;
                     var15 = 0.0F;
                  }

                  if (!(var11 > var15)) {
                     var10 = var7.M();
                     break label42;
                  }
               }

               var10 = var7.V();
            }

            p8 var8 = var10;
            var10 = var8;
            if (!var6) {
               if (var8 == null) {
                  return var1;
               }

               var10 = var8;
            }

            return var10.apply(var0, var1, var2, var3, var4, var5);
         }

         var10 = (p8)var1;
      }

      return var10;
   }

   public static Object B(ModelPart var0, ModelPart var1, ModelPart var2, AvatarRenderState var3, Object var4) {
      boolean var5;
      wy var6;
      boolean var11;
      label83: {
         label86: {
            var6 = W;
            var5 = wm.h;
            wy var10000 = var6;
            if (!var5) {
               if (var6 == null) {
                  break label86;
               }

               var10000 = var6;
            }

            var11 = var10000.isEnabled();
            if (var5) {
               break label83;
            }

            if (var11) {
               var11 = true;
               break label83;
            }
         }

         var11 = false;
      }

      float var8;
      float var9;
      boolean var7 = var11;
      var8 = var7 ? var6.j() : 0.0F;
      var9 = var7 ? var6.e() : 0.0F;
      label71:
      if (var4 == null) {
         float var12 = var8;
         float var10001 = 0.0F;
         if (!var5) {
            if (!(var8 <= 0.0F)) {
               break label71;
            }

            var12 = var9;
            var10001 = 0.0F;
         }

         if (var12 <= var10001) {
            return null;
         }
      }

      p8 var13;
      if (var6 == null) {
         var13 = null;
      } else {
         label63: {
            label62: {
               float var14 = var8;
               if (!var5) {
                  if (var8 > 0.0F) {
                     break label62;
                  }

                  var14 = var9;
               }

               if (!(var14 > 0.0F)) {
                  var13 = var6.M();
                  break label63;
               }
            }

            var13 = var6.V();
         }
      }

      p8 var10 = var13;
      p8 var15 = var10;
      if (!var5) {
         if (var10 == null) {
            return var4;
         }

         var15 = var10;
      }

      float var10008 = var9;
      if (!var5) {
         var10008 = var9 > 0.0F ? var6.v() : 0.0F;
      }

      return var15.preview(var0, var1, var2, var3, var4, var8, var9, var10008);
   }

   private p8 V() {
      boolean var1 = wm.h;
      p8 var2;
      if (t) {
         var2 = o;
         if (!var1) {
            if (o == null) {
               return null;
            }

            var2 = o.get();
         }

         var2 = var2;
      } else {
         var2 = this.b;
      }

      return var2;
   }

   private p8 M() {
      boolean var1 = wm.h;
      p8 var2;
      if (t) {
         var2 = T;
         if (!var1) {
            if (T == null) {
               return null;
            }

            var2 = T.get();
         }

         var2 = var2;
      } else {
         var2 = this.b;
      }

      return var2;
   }

   public static void c(Supplier<p8> var0, Supplier<p8> var1) {
      if (!t) {
         throw new IllegalStateException(b(27814, 30163));
      }

      o = Objects.requireNonNull(var0);
      T = Objects.requireNonNull(var1);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }
}
