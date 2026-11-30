package com.larpclient.loader.features.q8;

import net.minecraft.world.phys.AABB;

public record bt(int storage, int utilities, int crafted, int altered, int dedicated, int sampleY, String clue, AABB bounds, int enderChests) {
   public static  bt EMPTY;
   private static  String[] a;
   private static  String[] b;

   public bt(int var1, int var2, int var3, int var4, int var5, int var6, String var7, AABB var8) {
      this(var1, var2, var3, var4, var5, var6, var7, var8, 0);
   }

   public bt(int var1, int var2, int var3, int var4, int var5, int var6, String var7) {
      this(var1, var2, var3, var4, var5, var6, var7, null);
   }

   public boolean qualifies(String var1, int var2, int var3) {
      return this.qualifies(var1, var2, var3, 1);
   }

   public boolean qualifies(String var1, int var2, int var3, int var4) {
      bt var7 = null;
      int var5 = __$h.e;
      int var10000 = this.dedicated;
      if (var5 == 0) {
         label84:
         if (this.dedicated <= this.enderChests) {
            var10000 = this.enderChests;
            if (var5 == 0) {
               if (this.enderChests >= var4) {
                  break label84;
               }

               var10000 = (var1.equals("Conservative") ? 1 : 0);
            }

            if (var5 == 0) {
               if (var10000 != 0) {
                  return false;
               }

               var10000 = this.storage;
            }

            label73:
            if (var5 == 0) {
               if (var10000 >= var2) {
                  var10000 = this.utilities;
                  if (var5 != 0) {
                     break label73;
                  }

                  if (this.utilities >= var3) {
                     return true;
                  }
               }

               var10000 = (var1.equals("Broad") ? 1 : 0);
            }

            label92: {
               if (var5 == 0) {
                  if (var10000 == 0) {
                     return false;
                  }

                  var7 = this;
                  if (var5 != 0) {
                     break label92;
                  }

                  var10000 = this.storage;
               }

               if (var10000 < Math.max(2, var2 / 2)) {
                  return false;
               }

               var7 = this;
            }

            if (var5 != 0) {
               return (boolean)(var7.utilities != 0);
            }

            if (var7.utilities > 0) {
               return true;
            }

            if (var5 != 0) {
               return (this.crafted != 0);
            }

            if (this.crafted >= 16) {
               return true;
            }

            if (var5 != 0) {
               return (this.altered != 0);
            }

            if (this.altered >= 4) {
               return true;
            }

            return false;
         }

         var10000 = 1;
      }

      return (var10000 != 0);
   }

   public int weight() {
      return Math.min(this.dedicated, 8) * 32
         + Math.min(this.storage, 32) * 3
         + Math.min(this.utilities, 16) * 2
         + Math.min(this.crafted, 32) / 4
         + Math.min(this.altered, 8);
   }

   public String counts() {
      String var2 = this.storage + " storage, " + this.utilities + " utility";
      int var1 = __$h.e;
      bt var3 = this;
      if (var1 == 0) {
         if (this.enderChests > 0) {
            var2 = var2 + ", " + this.enderChests + " ender chests";
         }

         var3 = this;
      }

      if (var1 == 0) {
         if (var3.crafted > 0) {
            var2 = var2 + ", " + this.crafted + " crafted";
         }

         var3 = this;
      }

      if (var3.altered > 0) {
         var2 = var2 + ", " + this.altered + " terrain clues";
      }

      return var2;
   }

   public String describe() {
      int var1 = __$h.e;
      bt var10000 = this;
      if (var1 == 0) {
         if (this.dedicated <= 0) {
            return "Possible build \u00b7 " + this.counts() + " · Y:" + this.sampleY;
         }

         var10000 = this;
      }

      return var10000.clue + " · " + this.counts() + " · Y:" + this.sampleY;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
