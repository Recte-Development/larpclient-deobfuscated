package com.larpclient.loader.features.q8;

import com.larpclient.loader.p3;
import com.larpclient.module.w3;
import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.WeakHashMap;
import java.util.function.Predicate;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.ChatComponent.ChatGraphicsAccess;
import net.minecraft.client.multiplayer.chat.GuiMessage;
import net.minecraft.client.multiplayer.chat.GuiMessage.Line;
import net.minecraft.network.chat.FontDescription;
import net.minecraft.network.chat.FormattedText;
import net.minecraft.network.chat.Style;
import net.minecraft.network.chat.FontDescription.Resource;
import net.minecraft.resources.Identifier;

public final class bs implements p3 {
   private static  FontDescription L;
   private final Map<GuiMessage, bs.s> I = new WeakHashMap<>();
   GuiGraphicsExtractor i;
   Line f;
   float M = 1.0F;
   float j = Float.NaN;
   long h;
   private static  String[] a;
   private static  String[] b;

   public void arrive(w3 var1, GuiMessage var2, List<GuiMessage> var3, List<Line> var4) {
      ArrayList var14 = null;
      int var10000 = __$h.e;
      String var6 = var2.content().getString();
      int var5 = var10000;
      int var7 = 1;
      if (var5 == 0) {
         if ((Boolean)var1.z.getValue()) {
            if (var5 != 0) {
               return;
            }

            if (!var6.isBlank()) {
               ArrayList var8 = new ArrayList();
               int var9 = ((Double)var1.g.getValue()).intValue();
               int var10 = 0;

               label43: {
                  while (var10 < Math.min(var9, var3.size())) {
                     var14 = var8;
                     if (var5 != 0) {
                        break label43;
                     }

                     var8.add(this.G((GuiMessage)var3.get(var10)));
                     var10++;
                     if (var5 != 0) {
                        break;
                     }
                  }

                  var14 = var8;
               }

               if (var5 != 0) {
                  return;
               }

               var10 = J(var14, var6, var9);
               if (var10 >= 0) {
                  label31: {
                     GuiMessage var11 = (GuiMessage)var3.remove(var10);
                     var4.removeIf(var1x -> var1x.parent() == var11);
                     bs.s var12 = this.I.remove(var11);
                     bs.s var15 = var12;
                     if (var5 == 0) {
                        if (var12 == null) {
                           var10000 = 1;
                           break label31;
                        }

                        var15 = var12;
                     }

                     var10000 = var15.count();
                  }

                  var7 = var10000 + 1;
               }
            }
         }

         this.I.put(var2, new bs.s(var6, var7, System.currentTimeMillis()));
      }
   }

   private String G(GuiMessage var1) {
      int var10000 = __$h.e;
      bs.s var3 = this.I.get(var1);
      int var2 = var10000;
      bs.s var4 = var3;
      if (var2 == 0) {
         if (var3 == null) {
            return var1.content().getString();
         }

         var4 = var3;
      }

      return var4.base();
   }

   public FormattedText display(w3 var1, GuiMessage var2, FormattedText var3) {
      int var11 = 0;
      net.minecraft.network.chat.FontDescription var14 = null;
      ArrayList var10 = null;
      bs.s var9 = null;
      int var4;
      FormattedText var12;
      label70: {
         label73: {
            ArrayList var6;
            label74: {
               label75: {
                  bs.s var5;
                  label66: {
                     int var10000 = __$h.e;
                     var5 = this.I.get(var2);
                     var4 = var10000;
                     var6 = new ArrayList(3);
                     if (var4 == 0) {
                        if ((Boolean)var1.I.getValue()) {
                           var9 = var5;
                           if (var4 != 0) {
                              break label66;
                           }

                           if (var5 != null) {
                              var6.add(
                                 FormattedText.of(
                                    "[" + p(var5.time(), (String)var1.d.getValue(), ZoneId.systemDefault()) + "] ",
                                    Style.EMPTY.withColor(com.larpclient.mk.D & 16777215)
                                 )
                              );
                           }
                        }

                        var10 = var6;
                        if (var4 != 0) {
                           break label75;
                        }

                        var6.add(var3);
                     }

                     var9 = var5;
                  }

                  if (var9 != null) {
                     var11 = var5.count();
                     if (var4 != 0) {
                        break label74;
                     }

                     if (var11 > 1) {
                        var6.add(FormattedText.of(T(var5.count()), Style.EMPTY.withColor(com.larpclient.mk.W & 16777215)));
                     }
                  }

                  var10 = var6;
               }

               if (var4 != 0) {
                  break label73;
               }

               var11 = var10.size();
            }

            if (var11 == 1) {
               var12 = var3;
               break label70;
            }

            var10 = var6;
         }

         var12 = FormattedText.composite(var10);
      }

      FormattedText var7;
      label44: {
         label43: {
            var7 = var12;
            boolean var13 = w3.q();
            if (var4 == 0) {
               if (!var13) {
                  break label43;
               }

               var13 = var1.F.b("Inter");
            }

            if (var13) {
               var14 = L;
               break label44;
            }
         }

         var14 = null;
      }

      FontDescription var8 = var14;
      return var8 == null ? var7 : W(var7, var8);
   }

   public ChatGraphicsAccess wrap(ChatGraphicsAccess var1) {
      int var2 = __$h.e;
      ChatGraphicsAccess var10000 = var1;
      if (var2 == 0) {
         var10000 = var1 instanceof _o ? var1 : new _o(this, var1, this.i);
      }

      return var10000;
   }

   public void frame(GuiGraphicsExtractor var1) {
      this.i = var1;
   }

   public void line(Line var1, float var2) {
      this.f = var1;
      this.M = var2;
   }

   public void endLine() {
      this.f = null;
   }

   public void flush(ChatGraphicsAccess var1) {
      int var2 = __$h.e;
      _o var10000 = var1;
      if (var2 == 0) {
         if (!(var1 instanceof _o)) {
            return;
         }

         var10000 = var1;
      }

      _o var3 = var10000;
      var10000 = var3;
      if (var2 == 0) {
         if (var3.i != this) {
            return;
         }

         var10000 = var3;
      }

      var10000.L();
   }

   public void finish(ChatGraphicsAccess var1) {
      int var2 = __$h.e;
      _o var10000 = var1;
      if (var2 == 0) {
         if (!(var1 instanceof _o)) {
            return;
         }

         var10000 = var1;
      }

      _o var3 = var10000;
      var10000 = var3;
      if (var2 == 0) {
         if (var3.i != this) {
            return;
         }

         var10000 = var3;
      }

      var10000.h();
   }

   public void clear() {
      this.I.clear();
      this.i = null;
      this.f = null;
      this.M = 1.0F;
      this.j = Float.NaN;
      this.h = 0L;
   }

   public static FormattedText W(FormattedText var0, FontDescription var1) {
      ArrayList var2 = new ArrayList();
      var0.visit((var2x, var3) -> {
         int var7;
         label21: {
            var7 = __$h.e;
            FontDescription var5 = var2x.getFont();
            int var4 = var7;
            if (var5 != null) {
               var7 = (FontDescription.DEFAULT.equals(var5) ? 1 : 0);
               if (var4 != 0) {
                  break label21;
               }

               if ((var7 == 0)) {
                  var7 = 0;
                  break label21;
               }
            }

            var7 = 1;
         }

         boolean var6 = (var7 != 0);
         var2.add(FormattedText.of(var3, var6 ? var2x.withFont(var1) : var2x));
         return Optional.empty();
      }, Style.EMPTY);
      return FormattedText.composite(var2);
   }

   public static int J(List<String> var0, String var1, int var2) {
      int var7 = 0;
      int var3 = __$h.e;
      String var10000 = var1;
      if (var3 == 0) {
         if (var1 == null) {
            return -1;
         }

         var10000 = var1;
      }

      int var6 = (var10000.isBlank() ? 1 : 0);
      if (var3 == 0) {
         if (var6 != 0) {
            return -1;
         }

         var6 = Math.min(Math.clamp(var2, 1, 50), var0.size());
      }

      int var4 = var6;
      int var5 = 0;

      while (true) {
         if (var5 < var4) {
            var7 = (var1.equals(var0.get(var5)) ? 1 : 0);
            if (var3 != 0) {
               break;
            }

            if (var3 != 0) {
               return var7;
            }

            if (var7 != 0) {
               return var5;
            }

            var5++;
            if (var3 == 0) {
               continue;
            }
         }

         var7 = -1;
         break;
      }

      return var7;
   }

   public static String T(int var0) {
      return " [x" + var0 + "]";
   }

   public static <T> void M(List<T> var0, int var1, Predicate<T> var2) {
      int var4 = -1;
      int var5 = -1;
      int var3 = __$h.e;
      int var6 = var0.size();
      int var7 = 0;

      while (true) {
         label47:
         if (var7 < var0.size()) {
            if (var3 != 0) {
               break;
            }

            label54: {
               int var10000 = (var2.test(var0.get(var7)) ? 1 : 0);
               if (var3 == 0) {
                  if (var10000 == 0) {
                     break label54;
                  }

                  var10000 = ++var4;
               }

               if (var3 == 0) {
                  if (var10000 == var1) {
                     var5 = var7;
                     if (var3 == 0) {
                        break label54;
                     }
                  }

                  var10000 = var4;
               }

               if (var3 == 0) {
                  if (var10000 != var1 + 1) {
                     break label54;
                  }

                  var10000 = var7;
               }

               var6 = var10000;
               if (var3 == 0) {
                  break label47;
               }
            }

            var7++;
            if (var3 == 0) {
               continue;
            }
         }

         if (var5 >= 0) {
            var0.subList(var5, var6).clear();
         }
         break;
      }
   }

   public static String o(String var0) {
      int var10000;
      String var2 = var0;
      byte var3 = -1;
      int var1 = __$h.e;
      var10000 = var2.hashCode();
      label33:
      if (var1 == 0) {
         switch (var10000) {
            case -2126457984:
               var10000 = (var2.equals("HH:mm:ss") ? 1 : 0);
               if (var1 != 0) {
                  break label33;
               }

               if (var10000 == 0) {
                  break;
               }

               var3 = 0;
               if (var1 == 0) {
                  break;
               }
            case -1260618317:
               var10000 = (var2.equals("h:mm a") ? 1 : 0);
               if (var1 != 0) {
                  break label33;
               }

               if (var10000 != 0) {
                  var3 = 1;
               }
         }

         var10000 = var3;
      }
      return switch (var10000) {
         case 0 -> "HH:mm:ss";
         case 1 -> "h:mm a";
         default -> "HH:mm";
      };
   }

   public static String p(long var0, String var2, ZoneId var3) {
      return DateTimeFormatter.ofPattern(o(var2), Locale.ROOT).withZone(var3).format(Instant.ofEpochMilli(var0));
   }

   public static float o(float var0, String var1, double var2) {
      if ("None".equals(var1)) {
         return 1.0F;
      }

      float var4 = (float)Math.max(1.0, 8.0 / Math.max(0.2, var2));
      float var5 = Math.clamp(var0 / var4, 0.0F, 1.0F);
      return 1.0F - (1.0F - var5) * (1.0F - var5) * (1.0F - var5);
   }

   public static float L(float var0, String var1) {
      return var1.startsWith("Slide") ? -(1.0F - var0) * 40.0F : 0.0F;
   }

   public static float j(float var0, String var1) {
      int var2 = __$h.e;
      String var10000 = var1;
      if (var2 == 0) {
         if (var1.contains("Fade")) {
            return var0;
         }

         var10000 = "Slide";
      }

      return !var10000.equals(var1) ? 1.0F : var0;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   private record s(String base, int count, long time) {
   }
}
