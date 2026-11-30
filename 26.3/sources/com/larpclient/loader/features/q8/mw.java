package com.larpclient.loader.features.q8;

import com.larpclient.loader.fm;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.world.phys.Vec3;

public final class mw {
   public static  List<String> X;
   private static  String[] a;
   private static  String[] b;

   public static int p(String var0) {
      return fm.j(var0);
   }

   public static boolean H(String var0) {
      return fm.a(var0);
   }

   public static boolean W(String var0) {
      return fm.c(var0);
   }

   public static ParticleOptions q(String var0) {
      int var10000;
      String var2 = var0;
      int var1 = __$h.e;
      byte var3 = -1;
      var10000 = var2.hashCode();
      label69:
      if (var1 == 0) {
         switch (var10000) {
            case 65203733:
               var10000 = (var2.equals("Cloud") ? 1 : 0);
               if (var1 != 0) {
                  break label69;
               }

               if (var10000 == 0) {
                  break;
               }

               var3 = 0;
               if (var1 == 0) {
                  break;
               }
            case 55838914:
               var10000 = (var2.equals("End Rod") ? 1 : 0);
               if (var1 != 0) {
                  break label69;
               }

               if (var10000 == 0) {
                  break;
               }

               var3 = 1;
               if (var1 == 0) {
                  break;
               }
            case 2108922:
               var10000 = (var2.equals("Crit") ? 1 : 0);
               if (var1 != 0) {
                  break label69;
               }

               if (var10000 == 0) {
                  break;
               }

               var3 = 2;
               if (var1 == 0) {
                  break;
               }
            case 67960595:
               var10000 = (var2.equals("Flame") ? 1 : 0);
               if (var1 != 0) {
                  break label69;
               }

               if (var10000 == 0) {
                  break;
               }

               var3 = 3;
               if (var1 == 0) {
                  break;
               }
            case -2094112058:
               var10000 = (var2.equals("Soul Flame") ? 1 : 0);
               if (var1 != 0) {
                  break label69;
               }

               if (var10000 == 0) {
                  break;
               }

               var3 = 4;
               if (var1 == 0) {
                  break;
               }
            case -1114675514:
               var10000 = (var2.equals("Happy Villager") ? 1 : 0);
               if (var1 != 0) {
                  break label69;
               }

               if (var10000 != 0) {
                  var3 = 5;
               }
         }

         var10000 = var3;
      }
      return switch (var10000) {
         case 0 -> ParticleTypes.CLOUD;
         case 1 -> ParticleTypes.END_ROD;
         case 2 -> ParticleTypes.CRIT;
         case 3 -> ParticleTypes.FLAME;
         case 4 -> ParticleTypes.SOUL_FIRE_FLAME;
         case 5 -> ParticleTypes.HAPPY_VILLAGER;
         default -> null;
      };
   }

   public static List<Vec3> D(Vec3 var0, double var1, int var3) {
      ArrayList var10 = null;
      int var10000 = __$h.e;
      int var5 = Math.clamp(var3, 4, 64);
      ArrayList var6 = new ArrayList(var5);
      int var4 = var10000;
      int var7 = 0;

      while (true) {
         if (var7 < var5) {
            double var8 = (Math.PI * 2) * var7 / var5;
            var10 = var6;
            if (var4 != 0) {
               break;
            }

            var6.add(var0.add(Math.cos(var8) * var1, 0.05, Math.sin(var8) * var1));
            var7++;
            if (var4 == 0) {
               continue;
            }
         }

         var10 = List.copyOf(var6);
         break;
      }

      return var10;
   }

   private mw() {
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   public static final class j {
      private final ArrayList<mw.z> Q = new ArrayList<>();

      public void q(mw.z var1) {
         int var2 = __$h.e;
         ArrayList var10000 = this.Q;
         if (var2 == 0) {
            if (this.Q.size() == 6) {
               this.Q.removeFirst();
            }

            var10000 = this.Q;
         }

         var10000.add(var1);
      }

      public void H(double var1, double var3) {
         this.Q.removeIf(var4 -> {
            int var5 = __$h.e;
            double var6;
            int var10000 = (var6 = var1 - var4.born() - var3) == 0.0 ? 0 : (var6 < 0.0 ? -1 : 1);
            if (var5 == 0) {
               var10000 = var10000 >= 0 ? 1 : 0;
            }

            return (var10000 != 0);
         });
      }

      public List<mw.z> N() {
         return Collections.unmodifiableList(this.Q);
      }

      public void L() {
         this.Q.clear();
      }
   }

   public record z(Vec3 source, double born, float seed) {
   }
}
