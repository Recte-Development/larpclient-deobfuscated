package com.larpclient;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

public final class gv {
   public static final int C = 45;
   public static final int h = 32;
   private static  String[] a;
   private static  String[] b;

   private gv() {
   }

   public static gv.a A(String var0) {
      int var7 = 0;
      int var1;
      String var6;
      label63: {
         int var10000 = q5.n;
         String var2 = l(var0);
         var1 = var10000;
         var6 = var2;
         String var10001 = "orders (page";
         if (var1 == 0) {
            if (var2.startsWith(var10001)) {
               return gv.a.i;
            }

            var6 = var2;
            if (var1 != 0) {
               break label63;
            }

            var10001 = "orders ->";
         }

         if (!var6.startsWith(var10001)) {
            return gv.a.b;
         }

         var6 = var2.substring("orders ->".length()).trim();
      }

      String var3 = var6;
      String var4 = var3;
      byte var5 = -1;
      var7 = var4.hashCode();
      label53:
      if (var1 == 0) {
         switch (var7) {
            case -1306260622:
               var7 = (byte)(var4.equals("your orders") ? 1 : 0);
               if (var1 != 0) {
                  break label53;
               }

               if (var7 == 0) {
                  break;
               }

               var5 = 0;
               if (var1 == 0) {
                  break;
               }
            case 474995128:
               var7 = (byte)(var4.equals("edit order") ? 1 : 0);
               if (var1 != 0) {
                  break label53;
               }

               if (var7 == 0) {
                  break;
               }

               var5 = 1;
               if (var1 == 0) {
                  break;
               }
            case 1378440522:
               var7 = (byte)(var4.equals("collect items") ? 1 : 0);
               if (var1 != 0) {
                  break label53;
               }

               if (var7 != 0) {
                  var5 = 2;
               }
         }

         var7 = var5;
      }
      return switch (var7) {
         case 0 -> gv.a.A;
         case 1 -> gv.a.m;
         case 2 -> gv.a.r;
         default -> gv.a.b;
      };
   }

   public static gv.p d(String var0, String var1) {
      int var10000 = q5.n;
      String var3 = l(var1);
      int var2 = var10000;
      String var4 = var3;
      if (var2 == 0) {
         if (var3.equals("sell")) {
            return gv.p.F;
         }

         var4 = var3;
      }

      String var10001 = "sell";
      if (var2 == 0) {
         if (var4.contains(var10001)) {
            return gv.p.F;
         }

         var4 = "minecraft:emerald";
         var10001 = var0;
      }

      label90: {
         if (var2 == 0) {
            if (var4.equals(var10001)) {
               return gv.p.F;
            }

            var4 = "minecraft:chest";
            if (var2 != 0) {
               break label90;
            }

            var10001 = var0;
         }

         if (var4.equals(var10001)) {
            var4 = var3;
            if (var2 != 0) {
               break label90;
            }

            if (var3.equals("your orders")) {
               return gv.p.R;
            }
         }

         var4 = "minecraft:chest";
      }

      label92: {
         var10001 = var0;
         if (var2 == 0) {
            label61: {
               if (var4.equals(var0)) {
                  var4 = var3;
                  if (var2 != 0) {
                     break label61;
                  }

                  if (var3.equals("collect")) {
                     return gv.p.m;
                  }
               }

               var4 = "minecraft:dropper";
            }

            if (var2 != 0) {
               break label92;
            }

            var10001 = var0;
         }

         if (var4.equals(var10001)) {
            var4 = var3;
            if (var2 != 0) {
               break label92;
            }

            if (var3.equals("drop")) {
               return gv.p.W;
            }
         }

         var4 = "minecraft:arrow";
      }

      if (var2 == 0) {
         if (!var4.equals(var0)) {
            return gv.p.N;
         }

         var4 = var3;
      }

      return var4.equals("next page") ? gv.p.q : gv.p.N;
   }

   public static boolean D(String var0, String var1, List<String> var2) {
      int var3 = q5.n;
      boolean var10000 = var0.equals(var1);
      if (var3 == 0) {
         if (var10000) {
            Iterator var4 = var2.iterator();

            while (true) {
               if (var4.hasNext()) {
                  String var5 = (String)var4.next();
                  var10000 = l(var5).endsWith("delivered");
                  if (var3 != 0) {
                     break;
                  }

                  if (var3 != 0) {
                     return var10000;
                  }

                  if (var10000) {
                     return true;
                  }

                  if (var3 == 0) {
                     continue;
                  }
               }

               var10000 = false;
               break;
            }

            return var10000;
         }

         var10000 = false;
      }

      return var10000;
   }

   public static String L(String var0) {
      int var1;
      String var3;
      label41: {
         var1 = q5.n;
         var3 = var0;
         if (var1 == 0) {
            if (var0 == null) {
               var3 = "";
               break label41;
            }

            var3 = var0.trim().toLowerCase(Locale.ROOT);
         }

         var3 = var3.replace(' ', '_');
      }

      String var2 = var3;
      var3 = var2;
      if (var1 == 0) {
         if (var2.isEmpty()) {
            return "";
         }

         var3 = var2;
      }

      if (var1 == 0) {
         if (!var3.matches("([a-z0-9_.-]+:)?[a-z0-9_./-]+")) {
            return "";
         }

         var3 = var2;
      }

      if (var1 == 0) {
         if (var3.contains(":")) {
            return var2;
         }

         var3 = var2;
      }

      return "minecraft:" + var3;
   }

   public static List<gv.d> r(gv.d var0, gv.d var1) {
      int var10000 = q5.n;
      int var3 = Math.abs(var0.x() - var1.x());
      int var2 = var10000;
      int var4 = Math.abs(var0.y() - var1.y());
      int var5 = Math.abs(var0.z() - var1.z());
      var10000 = var3;
      if (var2 == 0) {
         if (var3 >= 32) {
            return List.of();
         }

         var10000 = var4;
      }

      if (var2 == 0) {
         if (var10000 >= 32) {
            return List.of();
         }

         var10000 = var5;
      }

      if (var2 == 0) {
         if (var10000 >= 32) {
            return List.of();
         }

         var10000 = Integer.signum(var1.x() - var0.x());
      }

      int var6 = var10000;
      int var7 = Integer.signum(var1.y() - var0.y());
      int var8 = Integer.signum(var1.z() - var0.z());
      ArrayList var9 = new ArrayList((var3 + 1) * (var4 + 1) * (var5 + 1));
      int var10 = 0;

      label56:
      while (true) {
         var10000 = var10;

         label54:
         while (var10000 <= var4) {
            int var11 = 0;

            label51:
            while (true) {
               var10000 = var11;

               label49:
               while (true) {
                  if (var10000 > var3) {
                     break label51;
                  }

                  var10000 = 0;
                  if (var2 != 0) {
                     continue label54;
                  }

                  int var12 = 0;

                  while (var12 <= var5) {
                     var10000 = (com.larpclient.DecompiledValues.integer(var9.add(new gv.d(var0.x() + var6 * var11, var0.y() + var7 * var10, var0.z() + var8 * var12))));
                     if (var2 != 0) {
                        continue label49;
                     }

                     var12++;
                     if (var2 != 0) {
                        break;
                     }
                  }

                  var11++;
                  if (var2 != 0) {
                     break label51;
                  }
                  break;
               }
            }

            var10++;
            if (var2 != 0) {
               return List.copyOf(var9);
            }
            continue label56;
         }

         return List.copyOf(var9);
      }
   }

   public static String l(String var0) {
      int var1 = q5.n;
      String var10000 = var0;
      if (var1 == 0) {
         if (var0 == null) {
            return "";
         }

         var10000 = var0.replaceAll("\u00a7.", "").trim().toLowerCase(Locale.ROOT);
      }

      return var10000;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   public enum a {
      i(),
      A(),
      m(),
      r(),
      b();

      // $VF: Irreducible bytecode was duplicated to produce valid code
      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      
   }

   public record d(int x, int y, int z) {
   }

   public enum p {
      R(),
      m(),
      W(),
      q(),
      F(),
      N();

      // $VF: Irreducible bytecode was duplicated to produce valid code
      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      
   }
}
