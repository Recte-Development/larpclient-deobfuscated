package com.larpclient;

import com.larpclient.module.Module;
import java.util.Locale;

public record af(String id, String name, int x, int y, int z, String dimension, int color, boolean visible) {
   public static final int MAX_NAME = 32;
   public static final int HORIZONTAL_LIMIT = 30000000;
   public static final int VERTICAL_LIMIT = 4096;
   public static final String OVERWORLD = "minecraft:overworld";
   private static  String[] a;
   private static  String[] b;

   public af(String id, String name, int x, int y, int z, String dimension, int color, boolean visible) {
      int var10000 = (com.larpclient.DecompiledValues.integer(ge.T));
      
      boolean var9 = com.larpclient.DecompiledValues.bool(var10000);
      String var11 = id;
      if (!var9) {
         if (id == null) {
            throw new IllegalArgumentException("Waypoint without an id");
         }

         var11 = id;
      }

      if (!var9) {
         if (var11.isBlank()) {
            throw new IllegalArgumentException("Waypoint without an id");
         }

         var11 = name;
      }

      if (!var9) {
         if (var11 == null) {
            throw new IllegalArgumentException("Invalid waypoint name");
         }

         var11 = name;
      }

      if (!var9) {
         if (var11.isBlank()) {
            throw new IllegalArgumentException("Invalid waypoint name");
         }

         var11 = name;
      }

      if (!var9) {
         if (var11.length() > 32) {
            throw new IllegalArgumentException("Invalid waypoint name");
         }

         var11 = name;
      }

      var10000 = (com.larpclient.DecompiledValues.integer(var11.equals(cleanName(name))));
      if (!var9) {
         if (var10000 == 0) {
            throw new IllegalArgumentException("Invalid waypoint name");
         }

         var10000 = Math.abs(x);
      }

      label104: {
         if (!var9) {
            if (var10000 > 30000000) {
               throw new IllegalArgumentException("Waypoint outside the world");
            }

            var10000 = z;
            if (var9) {
               break label104;
            }

            var10000 = Math.abs(z);
         }

         if (var10000 > 30000000) {
            throw new IllegalArgumentException("Waypoint outside the world");
         }

         var10000 = Math.abs(y);
      }

      if (var10000 <= 4096) {
         String var14 = dimension;
         if (!var9) {
            if (dimension == null) {
               throw new IllegalArgumentException("Waypoint without a dimension");
            }

            var14 = dimension;
         }

         var10000 = (com.larpclient.DecompiledValues.integer(var14.isBlank()));
         if (!var9) {
            if (var10000 != 0) {
               throw new IllegalArgumentException("Waypoint without a dimension");
            }

            var10000 = color | 0xFF000000;
         }

         color = var10000;
         this.id = id;
         this.name = name;
         this.x = x;
         this.y = y;
         this.z = z;
         this.dimension = dimension;
         this.color = color;
         this.visible = visible;
         if (Module.Z) {
            ge.T = !var9;
         }
      } else {
         throw new IllegalArgumentException("Waypoint outside the world");
      }
   }

   public af withVisible(boolean var1) {
      return new af(this.id, this.name, this.x, this.y, this.z, this.dimension, this.color, var1);
   }

   public af edited(String var1, pf.w var2, int var3) {
      return new af(this.id, var1, var2.x(), var2.y(), var2.z(), this.dimension, var3, this.visible);
   }

   public pf.w position() {
      return new pf.w(this.x, this.y, this.z);
   }

   public static String cleanName(String var0) {
      boolean var1 = ge.T;
      String var10000 = var0;
      if (!var1) {
         if (var0 != null) {
            StringBuilder var2 = new StringBuilder();
            var0.codePoints().filter(var0x -> {
               boolean var1x = ge.T;
               int var10000x = var0x;
               if (!var1x) {
                  if (Character.isISOControl(var0x)) {
                     return false;
                  }

                  var10000x = var0x;
               }

               return (boolean)(var1x ? (var10000x != 0) : var10000x != 167);
            }).forEach(var1x -> {
               boolean var2x = ge.T;
               if (!var2x && var2.length() + Character.charCount(var1x) <= 32) {
                  var2.appendCodePoint(var1x);
               }
            });
            return var2.toString().strip();
         }

         var10000 = "";
      }

      return var10000;
   }

   public static String dimensionLabel(String var0) {
      boolean var1;
      int var10000;
      String var2 = var0;
      var1 = ge.T;
      byte var3 = -1;
      var10000 = var2.hashCode();
      label48:
      if (!var1) {
         switch (var10000) {
            case 1104210353:
               var10000 = (com.larpclient.DecompiledValues.integer(var2.equals("minecraft:overworld")));
               if (var1) {
                  break label48;
               }

               if (var10000 == 0) {
                  break;
               }

               var3 = 0;
               if (!var1) {
                  break;
               }
            case -1526768685:
               var10000 = (com.larpclient.DecompiledValues.integer(var2.equals("minecraft:the_nether")));
               if (var1) {
                  break label48;
               }

               if (var10000 == 0) {
                  break;
               }

               var3 = 1;
               if (!var1) {
                  break;
               }
            case 1731133248:
               var10000 = (com.larpclient.DecompiledValues.integer(var2.equals("minecraft:the_end")));
               if (var1) {
                  break label48;
               }

               if (var10000 != 0) {
                  var3 = 2;
               }
         }

         var10000 = var3;
      }
      return switch (var10000) {
         case 0 -> "Overworld";
         case 1 -> "Nether";
         case 2 -> "The End";
         default -> {
            String var4 = var0.substring(var0.indexOf(58) + 1).replace('_', ' ');
            yield var4;
            if (!var1) {
               yield var4.isEmpty() ? var0 : var4.substring(0, 1).toUpperCase(Locale.ROOT) + var4.substring(1);
            }
         }
      };
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
