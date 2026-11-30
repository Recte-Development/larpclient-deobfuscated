package com.larpclient;

import java.util.Locale;
import java.util.Objects;
import java.util.Set;
import java.util.function.Consumer;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.Style;
import net.minecraft.network.chat.TextColor;
import net.minecraft.network.chat.FontDescription.Resource;
import net.minecraft.resources.Identifier;
import net.minecraft.util.StringDecomposer;

public final class mv {
   private static  Set<String> O;
   private static  String p;
   private static final int Q = 128249;
   private static  String F;
   private static  String z;
   private final String D;
   private final Identifier K;
   private final TextColor x;
   private final boolean R;
   private final Component n;
   private final String U;
   private static  String[] a;
   private static  String[] b;

   public mv(String var1, TextColor var2, boolean var3) {
      this(var1, null, var2, var3);
   }

   public mv(String var1, Identifier var2, TextColor var3, boolean var4) {
      this.D = var1;
      this.K = var2;
      this.x = var3;
      this.R = var4;
      this.n = p(var1, var2);
      this.U = this.n.getString();
   }

   public String J() {
      return this.D;
   }

   public Identifier I() {
      return this.K;
   }

   public TextColor b() {
      return this.x;
   }

   public boolean S() {
      return this.R;
   }

   public Component G() {
      return this.n;
   }

   public String g() {
      return this.U;
   }

   public static String f(String var0) {
      String var5 = null;
      int var10000 = (com.larpclient.DecompiledValues.integer(h2.B));
      StringBuilder var2 = new StringBuilder(var0.length());
      int var3 = 0;
      boolean var1 = com.larpclient.DecompiledValues.bool(var10000);

      while (true) {
         if (var3 < var0.length()) {
            var5 = var0;
            if (var1) {
               break;
            }

            label36: {
               char var4;
               label35: {
                  label46: {
                     var4 = var0.charAt(var3);
                     var10000 = var4;
                     if (!var1) {
                        if (var4 != '&') {
                           break label35;
                        }

                        var10000 = var3;
                        if (var1) {
                           break label46;
                        }

                        var10000 = var3 + 1;
                     }

                     if (var10000 >= var0.length()) {
                        break label35;
                     }

                     var10000 = "0123456789abcdefklmnorABCDEFKLMNOR".indexOf(var0.charAt(var3 + 1));
                  }

                  if (var10000 >= 0) {
                     var2.append('§');
                     if (!var1) {
                        break label36;
                     }
                  }
               }

               var2.append(var4);
            }

            var3++;
            if (!var1) {
               continue;
            }
         }

         var5 = var2.toString();
         break;
      }

      return var5;
   }

   static MutableComponent p(String var0, Identifier var1) {
      MutableComponent var2 = Component.empty();
      StringBuilder var3 = new StringBuilder();
      Style[] var4 = new Style[]{Style.EMPTY};
      Resource var5 = var1 == null ? null : new Resource(var1);
      Consumer var6 = var3x -> var2.append(Component.literal(var3x).setStyle(var5 == null ? var4[0] : var4[0].withFont(var5)));
      StringDecomposer.iterateFormatted(var0, Style.EMPTY, (var3x, var4x, var5x) -> {
         boolean var6x = h2.B;
         boolean var10000 = var4x.equals(var4[0]);
         if (!var6x) {
            if (!var10000) {
               StringBuilder var7 = var3;
               if (!var6x) {
                  if (!var3.isEmpty()) {
                     var6.accept(var3.toString());
                  }

                  var7 = var3;
               }

               var7.setLength(0);
               var4[0] = var4x;
            }

            var3.appendCodePoint(var5x);
            var10000 = true;
         }

         return var10000;
      });
      if (!var3.isEmpty()) {
         var6.accept(var3.toString());
      }

      return var2;
   }

   int O(String var1, int var2, int var3) {
      String var12 = null;
      int var5 = var2;
      boolean var4 = h2.B;

      int var10000;
      while (true) {
         if (var5 > var3) {
            var10000 = var1.charAt(var5 - 1);
            if (var4 || var4) {
               break;
            }

            if (var10000 == 32) {
               var5--;
               if (!var4) {
                  continue;
               }
            }
         }

         var10000 = var5;
         break;
      }

      if (!var4) {
         if (var10000 != var3) {
            label133: {
               String var6 = this.U.strip();
               var12 = var6;
               label132:
               if (!var4) {
                  if (!var6.isEmpty()) {
                     var10000 = var5;
                     if (var4) {
                        break label133;
                     }

                     if (var5 - var6.length() >= var3) {
                        var12 = var1;
                        if (var4) {
                           break label132;
                        }

                        if (var1.startsWith(var6, var5 - var6.length())) {
                           return var5 - var6.length();
                        }
                     }
                  }

                  var12 = var1;
               }

               var10000 = var12.charAt(var5 - 1);
            }

            int var7 = var10000;
            var10000 = var7;
            if (!var4) {
               if (var7 == 93) {
                  int var11 = var1.lastIndexOf(91, var5 - 2);
                  var10000 = var11;
                  if (!var4) {
                     if (var11 >= var3) {
                        if (var4) {
                           return var5;
                        }

                        if (var5 - var11 <= 24) {
                           byte var20 = f(var1.substring(var11 + 1, var5 - 1));
                           if (var4) {
                              return var20;
                           }

                           if (var20 != 0) {
                              return var11;
                           }
                        }
                     }

                     var10000 = var2;
                  }

                  return var10000;
               }

               var10000 = var1.codePointBefore(var5);
            }

            int var8;
            int var9;
            label154: {
               var8 = var10000;
               var9 = Character.charCount(var8);
               var10000 = var5;
               int var10001 = var9;
               if (!var4) {
                  if (var5 - var9 < var3) {
                     return var2;
                  }

                  var10000 = var5;
                  if (var4) {
                     break label154;
                  }

                  var10000 = var5 - var9;
                  var10001 = var3;
               }

               if (var10000 != var10001) {
                  var10000 = var1.charAt(var5 - var9 - 1);
                  if (var4) {
                     break label154;
                  }

                  if (var10000 != 32) {
                     var10000 = 0;
                     break label154;
                  }
               }

               var10000 = 1;
            }

            int var10 = var10000;
            if (!var4) {
               if (var10 != 0) {
                  if (var4) {
                     return var8;
                  }

                  if (var8 == 128249) {
                     return var5 - var9;
                  }

                  var10000 = var8;
                  if (!var4) {
                     if (var8 <= 65535) {
                        var10000 = "\u2605\u2606\u2726\u2727\u272a\u272b\u272c\u272d\u272e\u272f\u2b50\u2730+".indexOf(var8);
                        if (var4) {
                           return var10000;
                        }

                        if (var10000 >= 0) {
                           return var5 - var9;
                        }
                     }

                     var10000 = var8;
                  }

                  if (var4) {
                     return var10000;
                  }

                  if (var10000 >= 57344) {
                     if (var4) {
                        return var8;
                     }

                     if (var8 <= 63743) {
                        return var5 - var9;
                     }
                  }
               }

               return var2;
            }

            return var10;
         }

         var10000 = var2;
      }

      return var10000;
   }

   static boolean f$Z(String var0) {
      int var10000 = (com.larpclient.DecompiledValues.integer(h2.B));
      StringBuilder var2 = new StringBuilder(var0.length());
      int var3 = 0;
      boolean var1 = com.larpclient.DecompiledValues.bool(var10000);

      while (true) {
         if (var3 < var0.length()) {
            char var4 = var0.charAt(var3);
            var10000 = "\u1d00\u0299\u1d04\u1d05\u1d07\ua730\u0262\u029c\u026a\u1d0a\u1d0b\u029f\u1d0d\u0274\u1d0f\u1d18\u01eb\u0280\ua731\u1d1b\u1d1c\u1d20\u1d21\u028f\u1d22".indexOf(var4);
            if (var1) {
               break;
            }

            int var5 = var10000;
            var10000 = var5;
            if (!var1) {
               if (var5 >= 0) {
                  var4 = "abcdefghijklmnopqrstuvwyz".charAt(var5);
               }

               var10000 = var4;
            }

            label55: {
               if (!var1) {
                  if (var10000 == 32) {
                     break label55;
                  }

                  var10000 = var4;
               }

               if (!var1) {
                  if (var10000 == 95) {
                     break label55;
                  }

                  var10000 = var4;
               }

               if (!var1) {
                  if (var10000 == 45) {
                     break label55;
                  }

                  var10000 = var4;
               }

               if (var10000 != 46) {
                  var2.append(var4);
               }
            }

            var3++;
            if (!var1) {
               continue;
            }
         }

         var10000 = (com.larpclient.DecompiledValues.integer(O.contains(var2.toString().toUpperCase(Locale.ROOT))));
         break;
      }

      return com.larpclient.DecompiledValues.bool(var10000);
   }

   @Override
   public boolean equals(Object var1) {
      boolean var2 = h2.B;
      mv var10000 = (mv)var1;
      if (!var2) {
         if (!(var1 instanceof mv)) {
            return false;
         }

         var10000 = (mv)var1;
      }

      mv var3 = var10000;
      var10000 = var3;
      if (!var2) {
         if (!var3.D.equals(this.D)) {
            return false;
         }

         var10000 = var3;
      }

      if (!var2) {
         if (!Objects.equals(var10000.K, this.K)) {
            return false;
         }

         var10000 = var3;
      }

      if (!var2) {
         if (!Objects.equals(var10000.x, this.x)) {
            return false;
         }

         var10000 = var3;
      }

      return var2 ? var10000.R : var10000.R == this.R;
   }

   @Override
   public int hashCode() {
      return Objects.hash(this.D, this.K, this.x, this.R);
   }

   @Override
   public String toString() {
      return this.U;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
