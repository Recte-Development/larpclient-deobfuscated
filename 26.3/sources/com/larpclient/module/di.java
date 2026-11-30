package com.larpclient.module;

import com.larpclient.gw;
import com.larpclient.loader.fl;
import com.larpclient.loader.features.q3.r5;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.function.Supplier;

public final class di extends Module {
   private static  boolean T;
   private static Supplier<fl> m;
   private static Supplier<fl> k;
   private final z B = this.addSetting(new z("Home Slot", "Numbered home to delete and set again", 1.0, 1.0, 5.0, 1.0));
   private final com.larpclient.module.q R = this.addSetting(new com.larpclient.module.q("Chat Feedback", "Confirm when the replacement command is sent", true));
   private final fl.f D = new fl.f() {
      @Override
      public Module module() {
         return di.this;
      }

      @Override
      public boolean inGame() {
         return di.this.isInGame();
      }

      @Override
      public int homeSlot() {
         return di.this.B.getValue().intValue();
      }

      @Override
      public boolean feedback() {
         return di.this.R.getValue();
      }
   };
   private fl A;
   private fl c;
   private boolean x;
   private static  String[] a;
   private static  String[] b;

   public di() {
      super("Home Macro", "Deletes a numbered home and sets it again a second later", Category.PLAYER, -1);
   }

   @Override
   public String getDisplayName() {
      return "Home Macro";
   }

   public List<p<?>> v() {
      return List.of(this.B, this.R);
   }

   @Override
   public Set<y> getNetworkImpacts() {
      return Set.of(y.U);
   }

   @Override
   public String getStatus() {
      int var1;
      int var5;
      label25: {
         var5 = vf.L;
         fl var2 = this.Y();
         var1 = var5;
         fl var4 = var2;
         if (var1 == 0) {
            if (var2 == null) {
               var5 = 0;
               break label25;
            }

            var4 = var2;
         }

         var5 = var4.pendingSlot();
      }

      int var3 = var5;
      var5 = var3;
      if (var1 == 0) {
         if (var3 == 0) {
            return "";
         }

         var5 = var3;
      }

      return "Replacing Home " + var5;
   }

   @Override
   public void onEnable() {
      if (this.T() == null) {
         gw.C("HomeMacro", "Enabled; waiting for the delivered replacement to attach");
      }
   }

   @Override
   public void onTick() {
      fl var1 = this.T();
      if (var1 != null && this.isRuntimeActive()) {
         var1.tick();
      }
   }

   @Override
   public void onDisable() {
      int var1 = vf.L;
      fl var2 = this.Y();
      if (var1 == 0) {
         if (var2 != null) {
            var2.disable();
         }

         this.x = false;
      }
   }

   private fl T() {
      boolean var8 = false;
      int var1;
      fl var2;
      label99: {
         var1 = vf.L;
         if (T) {
            fl var4;
            label93: {
               var4 = m;
               if (var1 == 0) {
                  if (m == null) {
                     var4 = null;
                     break label93;
                  }

                  var4 = m.get();
               }

               var4 = var4;
            }

            var2 = var4;
            if (var1 == 0) {
               break label99;
            }
         }

         di var5 = this;
         if (var1 == 0) {
            if (this.A == null) {
               this.A = new r5();
            }

            var5 = this;
         }

         var2 = var5.A;
      }

      fl var6;
      var6 = var2;
      label71:
      if (var1 == 0) {
         if (var2 != this.c) {
            label80: {
               label79: {
                  di var7 = this;
                  if (var1 == 0) {
                     if (!this.x) {
                        break label79;
                     }

                     var7 = this;
                  }

                  if (var7.c != null) {
                     var8 = true;
                     break label80;
                  }
               }

               var8 = false;
            }

            boolean var3 = var8;
            if (var1 != 0) {
               return null;
            }

            this.c = var2;
            this.x = false;
            if (var3) {
               gw.C("HomeMacro", "Replacement interrupted when its delivered instance closed; turning off");
               this.c = null;
               this.disable();
               return null;
            }

            var6 = var2;
            if (var1 != 0) {
               break label71;
            }

            if (var2 != null) {
               var2.attach(this.D);
            }
         }

         var6 = var2;
      }

      if (var1 == 0) {
         label57:
         if (var6 != null) {
            di var9 = this;
            if (var1 == 0) {
               if (this.x) {
                  break label57;
               }

               var9 = this;
            }

            if (var1 == 0) {
               if (!var9.isRuntimeActive()) {
                  break label57;
               }

               var9 = this;
            }

            var9.x = true;
            var2.enable();
         }

         var6 = var2;
      }

      return var6;
   }

   private fl Y() {
      int var1;
      fl var3;
      var1 = vf.L;
      label36:
      if (T) {
         var3 = k;
         if (var1 == 0) {
            if (k == null) {
               var3 = null;
               break label36;
            }

            var3 = k.get();
         }

         var3 = var3;
      } else {
         var3 = this.A;
      }

      fl var2 = var3;
      var3 = var2;
      if (var1 == 0) {
         if (var2 == null) {
            return null;
         }

         var3 = var2;
      }

      if (var1 != 0) {
         return var3;
      } else {
         return var3 == this.c ? var2 : null;
      }
   }

   public static void Q(Supplier<fl> var0, Supplier<fl> var1) {
      if (!T) {
         throw new IllegalStateException("The streamed Home Macro host requires its bootstrap marker");
      }

      m = Objects.requireNonNull(var0);
      k = Objects.requireNonNull(var1);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }
}
