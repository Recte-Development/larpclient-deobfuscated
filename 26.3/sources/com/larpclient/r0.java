package com.larpclient;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

public final class r0 {
   public static final int P = 76;
   public static final int i = 26;
   public static final int p = 300;
   public static final int g = 200;
   public static final int I = 1;
   public static final int j = -2893858;
   public static final int r = -8616812;
   private final ArrayDeque<ko> D = new ArrayDeque<>();
   private final StringBuilder S = new StringBuilder();
   private String F = a(-27120, 1001);
   private String x = a(-27115, 22948);
   private String n = "";
   private int B;
   private int s;
   private r0.d C;
   private int X = -1;
   public static boolean R;
   private static  String[] a;
   private static  String[] b;

   public void S(String var1, String var2) {
      boolean var10000 = R;
      String var4 = P(var1, a(-27116, 27183));
      boolean var3 = var10000;
      String var5 = P(var2, a(-27113, 4761));
      if (!var3) {
         if (var4.equals(this.F) && var5.equals(this.x)) {
            return;
         }

         this.F = var4;
         this.x = var5;
         this.s++;
      }
   }

   public static String P(String var0, String var1) {
      boolean var2 = R;
      String var10000 = var0;
      if (!var2) {
         if (var0 != null) {
            StringBuilder var3 = new StringBuilder();
            var0.strip().toLowerCase(Locale.ROOT).codePoints().filter(var0x -> {
               boolean var1x = R;
               int var10000x = var0x;
               if (!var1x) {
                  if (var0x >= 128) {
                     return false;
                  }

                  if (var1x) {
                     return com.larpclient.DecompiledValues.bool(var0x);
                  }

                  var10000x = (com.larpclient.DecompiledValues.integer(Character.isLetterOrDigit(var0x)));
               }

               if (var10000x != 0) {
                  return true;
               } else if (var1x) {
                  return com.larpclient.DecompiledValues.bool(var0x);
               } else if (var0x == 46) {
                  return true;
               } else if (var1x) {
                  return com.larpclient.DecompiledValues.bool(var0x);
               } else if (var0x == 45) {
                  return true;
               } else {
                  return (boolean)(var1x ? (var0x != 0) : var0x == 95);
               }
            }).limit(24L).forEach(var3::appendCodePoint);
            StringBuilder var4 = var3;
            if (!var2) {
               if (var3.isEmpty()) {
                  return var1;
               }

               var4 = var3;
            }

            return var4.toString();
         }

         var10000 = var1;
      }

      return var10000;
   }

   public String C() {
      return this.F;
   }

   public String m() {
      return this.x;
   }

   public void S() {
      this.D.clear();
      this.S.setLength(0);
      this.B = 0;
      this.s++;
   }

   public ko p() {
      return new ko().b("[", -2893858).b(this.F + "@" + this.x, 1).b(a(-27117, 10638), -2893858);
   }

   public void c(String var1) {
      java.lang.String var7 = null;
      StringBuilder var6 = null;
      boolean var2 = R;
      if (var1 != null) {
         StringBuilder var3 = new StringBuilder();
         var1.codePoints().filter(var0 -> {
            boolean var1x = R;
            int var10000x = var0;
            if (!var1x) {
               if (var0 < 32) {
                  return false;
               }

               var10000x = var0;
            }

            if (!var1x) {
               if (var10000x >= 65536) {
                  return false;
               }

               var10000x = var0;
            }

            if (!var1x) {
               if (var10000x == 127) {
                  return false;
               }

               if (var1x) {
                  return var0 == 0;
               }

               var10000x = (com.larpclient.DecompiledValues.integer(Character.isISOControl(var0)));
            }

            if (var10000x != 0) {
               return false;
            } else {
               return (boolean)(var1x ? (var0 != 0) : Character.isSurrogate((char)var0) == false);
            }
         }).forEach(var3::appendCodePoint);
         int var4 = 200 - this.S.length();
         int var10000 = (com.larpclient.DecompiledValues.integer(var3.isEmpty()));
         if (!var2) {
            if (var10000 != 0) {
               return;
            }

            var10000 = var4;
         }

         label35: {
            label42: {
               if (!var2) {
                  if (var10000 <= 0) {
                     return;
                  }

                  var6 = var3;
                  if (var2) {
                     break label42;
                  }

                  var10000 = var3.length();
               }

               if (var10000 > var4) {
                  var7 = var3.substring(0, var4);
                  break label35;
               }

               var6 = var3;
            }

            var7 = var6.toString();
         }

         String var5 = var7;
         this.S.insert(this.B, var5);
         this.B = this.B + var5.length();
         this.s++;
      }
   }

   public void b() {
      boolean var1 = R;
      r0 var10000 = this;
      if (!var1) {
         if (this.B <= 0) {
            return;
         }

         this.S.deleteCharAt(--this.B);
         var10000 = this;
      }

      var10000.s++;
   }

   public void i() {
      boolean var1 = R;
      r0 var10000 = this;
      if (!var1) {
         if (this.B >= this.S.length()) {
            return;
         }

         this.S.deleteCharAt(this.B);
         var10000 = this;
      }

      var10000.s++;
   }

   public void N() {
      boolean var1 = R;
      r0 var10000 = this;
      if (!var1) {
         if (this.B <= 0) {
            return;
         }

         this.B--;
         var10000 = this;
      }

      var10000.s++;
   }

   public void v() {
      boolean var1 = R;
      r0 var10000 = this;
      if (!var1) {
         if (this.B >= this.S.length()) {
            return;
         }

         this.B++;
         var10000 = this;
      }

      var10000.s++;
   }

   public void Z() {
      this.B = 0;
      this.s++;
   }

   public void l() {
      this.B = this.S.length();
      this.s++;
   }

   public void z() {
      boolean var1 = R;
      r0 var10000 = this;
      if (!var1) {
         if (this.n.isEmpty()) {
            return;
         }

         this.S.setLength(0);
         this.S.append(this.n);
         this.B = this.S.length();
         var10000 = this;
      }

      var10000.s++;
   }

   public void T() {
      this.a(this.p().b(this.S.toString(), -2893858).b(a(-27114, 21854), -2893858));
      this.S.setLength(0);
      this.B = 0;
   }

   public void O() {
      this.S.delete(0, this.B);
      this.B = 0;
      this.s++;
   }

   public void L() {
      this.D.clear();
      this.s++;
   }

   public void d() {
      String var2 = this.S.toString();
      boolean var10000 = R;
      this.a(this.p().b(var2, -2893858));
      this.S.setLength(0);
      boolean var1 = var10000;
      this.B = 0;
      String var3 = var2.strip();
      if (!var1) {
         if (var3.isEmpty()) {
            return;
         }

         this.n = var3;
      }

      String var4 = var3.split(a(-27118, -2817), 2)[0];
      String var8 = var4;
      if (!var1) {
         if (var4.equals(a(-27119, -16275))) {
            for (ko var6 : com.larpclient.r.k(this.F, this.x)) {
               if (var1) {
                  return;
               }

               this.a(var6);
               if (var1) {
                  break;
               }
            }

            if (!var1) {
               return;
            }
         }

         var8 = var4;
      }

      if (!var1) {
         var8 = var8.length() > 40 ? var4.substring(0, 40) : var4;
      }

      String var7 = var8;
      this.a(ko.A("bash: " + var7 + ": command not found", -2893858));
   }

   public String H() {
      return this.S.toString();
   }

   public int y() {
      return this.B;
   }

   public r0.d D() {
      int var16 = 0;
      boolean var15 = false;

      boolean var1;
      r0 var10000;
      var1 = R;
      var10000 = this;
      label100:
      if (!var1) {
         if (this.C != null) {
            var10000 = this;
            if (var1) {
               break label100;
            }

            if (this.X == this.s) {
               return this.C;
            }
         }

         var10000 = this;
      }

      ko var2 = var10000.p();
      int var3 = var2.Q() + this.B;
      var2.b(this.S.toString(), -2893858);
      List var4 = var2.C(76);
      if (!var1 && var3 / 76 >= var4.size()) {
         var4.add(ko.S());
      }

      ArrayList var5 = new ArrayList(26);
      int var6 = 26 - var4.size();
      Iterator var7 = this.D.descendingIterator();
      ArrayList var8 = new ArrayList();

      label86:
      while (true) {
         int var14 = var6;

         label83:
         while (var14 > 0) {
            var15 = var7.hasNext();
            if (var1 || var1) {
               break label86;
            }

            if (var15 == false) {
               break;
            }

            List var9 = ((ko)var7.next()).C(76);
            int var10 = var9.size() - 1;

            while (var10 >= 0) {
               var14 = var6;
               if (var1) {
                  continue label83;
               }

               if (!var1) {
                  if (var6 <= 0) {
                     break;
                  }

                  var8.add((ko)var9.get(var10));
               }

               var10--;
               var6--;
               if (var1) {
                  break;
               }
            }

            if (!var1) {
               continue label86;
            }
            break;
         }

         var15 = (var8.size() - 1 != 0);
         break;
      }

      int var12 = (var15 ? 1 : 0);

      while (true) {
         if (var12 >= 0) {
            var16 = (var5.add((ko)var8.get(var12)) ? 1 : 0);
            if (var1) {
               break;
            }

            var12--;
            if (!var1) {
               continue;
            }
         }

         var12 = Math.max(0, var4.size() - 26);
         var16 = var5.size() + var3 / 76 - var12;
         break;
      }

      int var13 = var16;
      int var11 = var12;

      while (true) {
         if (var11 < var4.size()) {
            var5.add((ko)var4.get(var11));
            if (var1) {
               break;
            }

            var11++;
            if (!var1) {
               continue;
            }
         }

         this.C = new r0.d(List.copyOf(var5), var13, var3 % 76);
         this.X = this.s;
         break;
      }

      return this.C;
   }

   private void a(ko var1) {
      r0 var3 = null;
      boolean var10000 = R;
      this.D.addLast(var1);
      boolean var2 = var10000;

      while (true) {
         if (this.D.size() > 300) {
            var3 = this;
            if (var2) {
               break;
            }

            this.D.removeFirst();
            if (!var2) {
               continue;
            }
         }

         var3 = this;
         break;
      }

      var3.s++;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   public record d(List<ko> rows, int cursorRow, int cursorColumn) {
   }
}
