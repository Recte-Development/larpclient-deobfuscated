package com.larpclient;

import com.larpclient.module.Module;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class hh {
   public static final int Q = 200;
   private static  DateTimeFormatter E;
   private static  Object c;
   private static  ArrayDeque<String> j;
   private static long V;
   public static int z;
   private static  String[] a;
   private static  String[] b;

   private hh() {
   }

   public static void y(int var0, int var1, int var2) {
      k("CARD", var0, var1, var2);
   }

   public static void k(String var0, int var1, int var2, int var3) {
      x(var0, var1, var2, var3, false);
   }

   public static void x(String var0, int var1, int var2, int var3, boolean var4) {
      int var5 = z;
      int var10000 = var1;
      if (var5 == 0) {
         if (var1 < 1) {
            return;
         }

         var10000 = var2;
      }

      if (var5 == 0) {
         if (var10000 < 1) {
            return;
         }

         var10000 = var3;
      }

      if (var10000 >= 0) {
         String var6 = J(var0);
         String var7 = F(N(var0, var1), N(var0, var2), true, var4);
         T("[" + LocalDateTime.now().format(E) + "] [" + var6 + "] " + var7 + "  (map " + var3 + ")");
      }
   }

   public static void Q(String var0, String var1) {
      int var2 = z;
      String var10000 = var1;
      if (var2 == 0) {
         if (var1 == null) {
            return;
         }

         var10000 = var1;
      }

      if (var2 == 0) {
         if (var10000.isBlank()) {
            return;
         }

         var10000 = "[" + LocalDateTime.now().format(E) + "] [" + J(var0) + "] " + var1.replace('\r', ' ').replace('\n', ' ');
      }

      T(var10000);
   }

   public static String N(String var0, int var1) {
      int var2 = z;
      int var10000 = (com.larpclient.DecompiledValues.integer(a(-3574, 14999).equals(J(var0))));
      if (var2 == 0) {
         if (var10000 != 0) {
            if (var2 != 0) {
               return Integer.toString(var1);
            }

            if (var1 == 1) {
               return "Ace";
            }
         }

         var10000 = var1;
      }

      return Integer.toString(var10000);
   }

   public static String F(String var0, String var1, boolean var2, boolean var3) {
      String var5 = null;
      int var4 = z;
      boolean var10000 = var2;
      if (var4 == 0) {
         if (!var2) {
            return "Unrigged - Real " + var0;
         }

         var10000 = var3;
      }

      if (var4 == 0) {
         String var10001;
         label66: {
            if (var10000) {
               var5 = var0;
               var10001 = var1;
               if (var4 != 0) {
                  break label66;
               }

               if (!var0.equals(var1)) {
                  String var6 = var0;
                  if (var4 == 0) {
                     var6 = var0.equals("Ace") ? "A" : var0;
                  }

                  var10001 = var1;
                  if (var4 == 0) {
                     var10001 = var1.equals("Ace") ? "A" : var1;
                  }

                  return "[visual] " + var6 + " -> " + var10001;
               }
            }

            var5 = var0;
            if (var4 != 0) {
               return "Real " + var0 + " -> " + (var3 ? "Spoofed " : "Rigged ") + var1;
            }

            var10001 = var1;
         }

         var10000 = var5.equals(var10001);
      }

      return var10000 ? "Real " + var0 : "Real " + var0 + " -> " + (var3 ? "Spoofed " : "Rigged ") + var1;
   }

   public static void y(String var0) {
      int var1 = z;
      String var10000 = var0;
      if (var1 == 0) {
         if (var0 == null) {
            return;
         }

         var10000 = var0;
      }

      if (var1 == 0) {
         if (var10000.isBlank()) {
            return;
         }

         var10000 = "Rig";
      }

      gw.a(var10000, "{}", var0);
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static List<String> i() {
      Object var1 = c;
      synchronized (c){} // $VF: monitorenter 
      int var0 = z;
      boolean var4 = false /* VF: Semaphore variable */;

      ArrayList var10000;
      try {
         var4 = true;
         var10000 = new ArrayList<>(j);
         // $VF: monitorexit
         var4 = false;
      } finally {
         if (var4) {
            // $VF: monitorexit
         }
      }

      if (Module.Z) {
         z = ++var0;
      }

      return var10000;
   }

   public static long d() {
      synchronized (c) {
         return V;
      }
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void t() {
      Object var1 = c;
      synchronized (c){} // $VF: monitorenter 
      int var0 = z;
      boolean var4 = false /* VF: Semaphore variable */;

      try {
         var4 = true;
         j.clear();
         V++;
         // $VF: monitorexit
         var4 = false;
      } finally {
         if (var4) {
            // $VF: monitorexit
         }
      }

      if (var0 != 0) {
         Module.Z = !Module.Z;
      }
   }

   private static String J(String var0) {
      int var1 = z;
      String var10000 = var0;
      if (var1 == 0) {
         label20:
         if (var0 != null) {
            var10000 = var0;
            if (var1 == 0) {
               if (var0.isBlank()) {
                  break label20;
               }

               var10000 = var0.trim().toUpperCase(Locale.ROOT).replace('_', ' ').replaceAll("[^A-Z0-9 /-]", "");
            }

            return var10000;
         }

         var10000 = "GAME";
      }

      return var10000;
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static void T(String var0) {
      Object var2 = c;
      synchronized (c){} // $VF: monitorenter 
      int var1 = z;
      boolean var5 = false /* VF: Semaphore variable */;

      try {
         var5 = true;
         j.addLast(var0);

         Object var10000;
         while (true) {
            if (j.size() > 200) {
               var10000 = j.removeFirst();
               if (var1 != 0) {
                  break;
               }

               if (var1 == 0) {
                  continue;
               }
            }

            V++;
            var10000 = var2;
            break;
         }

         // $VF: monitorexit
         var5 = false;
      } finally {
         if (var5) {
            // $VF: monitorexit
         }
      }

      gw.C("Rig", "{}", var0);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
