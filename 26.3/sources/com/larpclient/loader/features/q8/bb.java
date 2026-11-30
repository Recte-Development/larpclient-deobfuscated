package com.larpclient.loader.features.q8;

import com.larpclient.hx;
import com.larpclient.module.wf;
import java.awt.BasicStroke;
import java.awt.Font;
import java.awt.FontFormatException;
import java.awt.Shape;
import java.awt.font.FontRenderContext;
import java.awt.geom.AffineTransform;
import java.awt.geom.Area;
import java.awt.geom.PathIterator;
import java.awt.geom.Rectangle2D;
import java.awt.geom.Path2D.Double;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

public final class bb {
   public static final String b = "Draw Your Own";
   public static  List<String> J;
   private static final double t = 7.0;
   public static final double n = 0.65;
   public static final double G = 1.0;
   public static final double V = 0.5;
   public static final double F = 8.0;
   private static final int A = 8;
   static final String L = "/assets/larp-client/font/semibold.ttf";
   private static Shape Y;
   private final bb.d o;
   private final double c;
   private final double E;
   private final double a;
   private final boolean I;
   private final Area i;
   private static  String[] d;
   private static  String[] e;

   public bb(bb.d var1) {
      long var13 = 0;
      int var16 = 0;
      int var2;
      double var3;
      long var5;
      double var11;
      label80: {
         int var10000 = __$h.e;
         this.o = var1;
         var3 = var1.scale;
         var5 = Math.max(1L, Math.round(var1.thickness * var3));
         var2 = var10000;
         double var17;
         int var10001 = (var17 = var3 - 1.0) == 0.0 ? 0 : (var17 < 0.0 ? -1 : 1);
         if (var2 == 0) {
            if (var10001 >= 0) {
               var11 = var5 / var3;
               break label80;
            }

            var10001 = var1.thickness;
         }

         var11 = var10001;
      }

      long var9;
      label73: {
         label72: {
            double var7;
            label71: {
               this.c = var11;
               this.E = var1.outline ? Math.min(1.0, Math.max(1L, Math.round(0.65 * var3)) / var3) : 0.0;
               var7 = var1.size / 7.0;
               var9 = (long)Math.floor(var7 * var3 + 1.0E-9);
               double var18;
               int var12 = (var18 = var3 - 1.0) == 0.0 ? 0 : (var18 < 0.0 ? -1 : 1);
               if (var2 == 0) {
                  if (var12 < 0) {
                     break label71;
                  }

                  var13 = var9;
                  if (var2 != 0) {
                     break label72;
                  }

                  long var19;
                  var12 = (var19 = var9 - 1L) == 0L ? 0 : (var19 < 0L ? -1 : 1);
               }

               if (var12 >= 0) {
                  var13 = var9;
                  break label72;
               }
            }

            var11 = var7;
            break label73;
         }

         var11 = var13 / var3;
      }

      label60: {
         label84: {
            this.a = var11;
            String var15 = var1.style;
            if (var2 == 0) {
               if (y(var1.style)) {
                  long var20;
                  var16 = (var20 = var5 % 2L - 1L) == 0L ? 0 : (var20 < 0L ? -1 : 1);
                  if (var2 != 0) {
                     break label60;
                  }

                  if (var16 == 0) {
                     break label84;
                  }
               }

               var15 = "Draw Your Own";
            }

            label85: {
               var16 = (var15.equals(var1.style) ? 1 : 0);
               if (var2 == 0) {
                  if (var16 == 0) {
                     break label85;
                  }

                  double var21;
                  var16 = (var21 = var3 - 1.0) == 0.0 ? 0 : (var21 < 0.0 ? -1 : 1);
               }

               if (var2 == 0) {
                  if (var16 < 0) {
                     break label85;
                  }

                  long var22;
                  var16 = (var22 = var9 % 2L - 1L) == 0L ? 0 : (var22 < 0L ? -1 : 1);
               }

               if (var2 != 0) {
                  break label60;
               }

               if (var16 == 0) {
                  break label84;
               }
            }

            var16 = 0;
            break label60;
         }

         var16 = 1;
      }

      this.I = (boolean)(var16 != 0);
      this.i = this.A();
   }

   public static boolean y(String var0) {
      return wf.P.contains(var0);
   }

   public static double C(double var0) {
      return Math.clamp(Math.round(var0 * 8.0) / 8.0, 0.5, 8.0);
   }

   public static int O(int var0, int var1, boolean var2) {
      int var3 = __$h.e;
      double var10000 = var0;
      double var10001 = var1;
      if (var3 == 0) {
         var10000 = Math.max(var10000 + var10001 / 2.0, var0 / 2.0 + var1);
         var10001 = var2 ? 1.0 : 0.0;
      }

      return (int)Math.ceil(var10000 + var10001 + 1.0);
   }

   public static int A(String var0, int var1, int var2, boolean var3) {
      int var4 = __$h.e;
      int var10000 = ("Draw Your Own".equals(var0) ? 1 : 0);
      if (var4 == 0) {
         if (var10000 != 0) {
            double var5 = 7.5 * var1 / 7.0;
            double var10001 = 2.0;
            if (var4 == 0) {
               var5 *= Math.sqrt(2.0);
               var10001 = var3 ? 1.0 : 0.0;
            }

            return (int)Math.ceil(var5 + var10001 + 1.0);
         }

         var10000 = O(var1, var2, var3);
      }

      return var10000;
   }

   public boolean b(double var1, double var3) {
      return this.i.contains(var1, var3);
   }

   private double c(double var1) {
      int var3 = __$h.e;
      bb var10000 = this;
      if (var3 == 0) {
         if (this.o.scale < 1.0) {
            return var1;
         }

         var10000 = this;
      }

      double var4 = var10000.I ? 0.5 : 0.0;
      return (Math.round(var1 * this.o.scale - var4) + var4) / this.o.scale;
   }

   private Area A() {
      double var22 = 0;
      int var1;
      double var2;
      int var10000;
      var2 = this.o.size;
      var1 = __$h.e;
      String var4 = this.o.style;
      byte var5 = -1;
      var10000 = var4.hashCode();
      label103:
      if (var1 == 0) {
         switch (var10000) {
            case -439793479:
               var10000 = (var4.equals("Star of David") ? 1 : 0);
               if (var1 != 0) {
                  break label103;
               }

               if (var10000 == 0) {
                  break;
               }

               var5 = 0;
               if (var1 == 0) {
                  break;
               }
            case 1729:
               var10000 = (var4.equals("67") ? 1 : 0);
               if (var1 != 0) {
                  break label103;
               }

               if (var10000 == 0) {
                  break;
               }

               var5 = 1;
               if (var1 == 0) {
                  break;
               }
            case 610014549:
               var10000 = (var4.equals("Draw Your Own") ? 1 : 0);
               if (var1 != 0) {
                  break label103;
               }

               if (var10000 == 0) {
                  break;
               }

               var5 = 2;
               if (var1 == 0) {
                  break;
               }
            case 65382432:
               var10000 = (var4.equals("Cross") ? 1 : 0);
               if (var1 != 0) {
                  break label103;
               }

               if (var10000 == 0) {
                  break;
               }

               var5 = 3;
               if (var1 == 0) {
                  break;
               }
            case 68905:
               var10000 = (var4.equals("Dot") ? 1 : 0);
               if (var1 != 0) {
                  break label103;
               }

               if (var10000 == 0) {
                  break;
               }

               var5 = 4;
               if (var1 == 0) {
                  break;
               }
            case 69599270:
               var10000 = (var4.equals("Heart") ? 1 : 0);
               if (var1 != 0) {
                  break label103;
               }

               if (var10000 == 0) {
                  break;
               }

               var5 = 5;
               if (var1 == 0) {
                  break;
               }
            case 2587250:
               var10000 = (var4.equals("Star") ? 1 : 0);
               if (var1 != 0) {
                  break label103;
               }

               if (var10000 == 0) {
                  break;
               }

               var5 = 6;
               if (var1 == 0) {
                  break;
               }
            case 65382551:
               var10000 = (var4.equals("Crown") ? 1 : 0);
               if (var1 != 0) {
                  break label103;
               }

               if (var10000 != 0) {
                  var5 = 7;
               }
         }

         var10000 = var5;
      }
      return switch (var10000) {
         case 0 -> {
            double var17 = Math.max(var2 - this.c, var2 / 2.0) / 2.0;
            double var18 = Math.floor(var17 * this.o.scale) / this.o.scale;
            var22 = this.o.scale;
            label56:
            if (var1 == 0) {
               if (!(this.o.scale < 1.0)) {
                  var22 = var18;
                  if (var1 != 0) {
                     break label56;
                  }

                  if (!(var18 <= 0.0)) {
                     var22 = var18;
                     break label56;
                  }
               }

               var22 = var17;
            }

            double var19 = var22;
            double var20 = 2.0 * var19;
            double var14 = var20 * Math.sqrt(3.0) / 2.0;
            Double var16 = new Double();
            var16.moveTo(0.0, -var20);
            var16.lineTo(var14, var19);
            var16.lineTo(-var14, var19);
            var16.closePath();
            var16.moveTo(0.0, var20);
            var16.lineTo(-var14, -var19);
            var16.lineTo(var14, -var19);
            var16.closePath();
            yield new Area(new BasicStroke((float)this.c, 0, 0, 10.0F).createStrokedShape(var16));
         }
         case 1 -> f(m(), var2);
         case 2 -> this.U();
         case 3 -> {
            double var6 = this.c(Math.max(1.0, var2 * 0.3));
            double var8 = this.c / 2.0;
            double var10 = this.c(var2);
            Area var12 = new Area(new java.awt.geom.Rectangle2D.Double(-var10, -var8, var10 - var6, this.c));
            var12.add(new Area(new java.awt.geom.Rectangle2D.Double(var6, -var8, var10 - var6, this.c)));
            var12.add(new Area(new java.awt.geom.Rectangle2D.Double(-var8, var6, this.c, var10 - var6)));
            var12.add(new Area(new java.awt.geom.Rectangle2D.Double(-var8, -var10, this.c, var10 - var6)));
            yield var12;
         }
         case 4 -> p(Math.max(1.0, var2 / 3.0));
         case 5 -> f(T(), var2);
         case 6 -> f(I(), var2);
         case 7 -> f(L(), var2);
         default -> throw new IllegalStateException(this.o.style);
      };
   }

   private Area U() {
      int var9 = 0;
      Area var2 = new Area();
      double var3 = -15.0 * this.a / 2.0;
      int var5 = 0;
      int var1 = __$h.e;

      while (var5 < 15) {
         int var6 = 0;

         while (true) {
            if (var6 < 15) {
               if (var1 != 0) {
                  break;
               }

               bb var10000 = this;

               label55: {
                  label54:
                  while (true) {
                     int var8 = (var10000.o.drawing.V(var6, var5) ? 1 : 0);
                     if (var1 == 0) {
                        if (var8 == 0) {
                           break label55;
                        }

                        var8 = var6;
                     }

                     int var7 = var8;

                     while (var7 + 1 < 15) {
                        var10000 = this;
                        if (var1 != 0) {
                           continue label54;
                        }

                        var9 = (this.o.drawing.V(var7 + 1, var5) ? 1 : 0);
                        if (var1 != 0) {
                           break label54;
                        }

                        if (var9 == 0) {
                           break;
                        }

                        var7++;
                        if (var1 != 0) {
                           break;
                        }
                     }

                     var2.add(new Area(new java.awt.geom.Rectangle2D.Double(var3 + var6 * this.a, var3 + var5 * this.a, (var7 - var6 + 1) * this.a, this.a)));
                     var9 = var7;
                     break;
                  }

                  var6 = var9;
               }

               var6++;
               if (var1 == 0) {
                  continue;
               }
            }

            var5++;
            break;
         }

         if (var1 != 0) {
            break;
         }
      }

      return var2;
   }

   private static Area p(double var0) {
      return new Area(new java.awt.geom.Ellipse2D.Double(-var0, -var0, 2.0 * var0, 2.0 * var0));
   }

   private static Double h(double... var0) {
      Double var2 = new Double();
      int var10000 = __$h.e;
      var2.moveTo(var0[0], var0[1]);
      int var1 = var10000;
      byte var3 = 2;

      while (true) {
         if (var3 < var0.length) {
            var2.lineTo(var0[var3], var0[var3 + 1]);
            if (var1 != 0) {
               break;
            }

            var3 += 2;
            if (var1 == 0) {
               continue;
            }
         }

         var2.closePath();
         break;
      }

      return var2;
   }

   private static Area f(Shape var0, double var1) {
      Rectangle2D var4 = var0.getBounds2D();
      Area var5 = new Area(var0).createTransformedArea(AffineTransform.getTranslateInstance(-var4.getCenterX(), -var4.getCenterY()));
      double var6 = 0.0;
      double[] var8 = new double[6];
      int var10000 = __$h.e;
      PathIterator var9 = var5.getPathIterator(null, 0.001);
      int var3 = var10000;

      while (!var9.isDone()) {
         PathIterator var10 = var9;
         if (var3 == 0) {
            if (var9.currentSegment(var8) != 4) {
               var6 = Math.max(var6, Math.hypot(var8[0], var8[1]));
            }

            var10 = var9;
         }

         var10.next();
         if (var3 != 0) {
            break;
         }
      }

      return var5.createTransformedArea(AffineTransform.getScaleInstance(var1 / var6, var1 / var6));
   }

   private static Shape T() {
      int var10000 = __$h.e;
      Double var1 = new Double();
      int var2 = 0;
      int var0 = var10000;

      while (true) {
         if (var2 < 160) {
            double var3 = var2 * 2 * Math.PI / 160.0;
            if (var0 != 0) {
               break;
            }

            label25: {
               double var7;
               double var9;
               label24: {
                  double var5 = Math.sin(var3);
                  var7 = 16.0 * var5 * var5 * var5;
                  var9 = -(13.0 * Math.cos(var3) - 5.0 * Math.cos(2.0 * var3) - 2.0 * Math.cos(3.0 * var3) - Math.cos(4.0 * var3));
                  if (var0 == 0) {
                     if (var2 != 0) {
                        break label24;
                     }

                     var1.moveTo(var7, var9);
                  }

                  if (var0 == 0) {
                     break label25;
                  }
               }

               var1.lineTo(var7, var9);
            }

            var2++;
            if (var0 == 0) {
               continue;
            }
         }

         var1.closePath();
         break;
      }

      return var1;
   }

   private static Shape I() {
      double[] var1 = new double[20];
      int var2 = 0;
      int var0 = __$h.e;

      while (var2 < 10) {
         double var3 = (-Math.PI / 2) + var2 * Math.PI / 5.0;
         double var5 = var2 % 2 == 0 ? 1.0 : 0.46;
         var1[var2 * 2] = Math.cos(var3) * var5;
         var1[var2 * 2 + 1] = Math.sin(var3) * var5;
         var2++;
         if (var0 != 0) {
            break;
         }
      }

      return h(var1);
   }

   private static Shape L() {
      Area var1 = new Area(h(-0.9, 0.45, -0.9, -0.4, -0.45, 0.05, 0.0, -0.62, 0.45, 0.05, 0.9, -0.4, 0.9, 0.45));
      var1.add(new Area(new java.awt.geom.Rectangle2D.Double(-0.9, 0.55, 1.8, 0.32)));
      double[][] var2 = new double[][]{{-0.9, -0.5}, {0.0, -0.72}, {0.9, -0.5}};
      int var0 = __$h.e;
      int var3 = var2.length;
      int var4 = 0;

      Area var10000;
      while (true) {
         if (var4 < var3) {
            double[] var5 = var2[var4];
            var10000 = var1;
            if (var0 != 0) {
               break;
            }

            var1.add(new Area(new java.awt.geom.Ellipse2D.Double(var5[0] - 0.14, var5[1] - 0.14, 0.28, 0.28)));
            var4++;
            if (var0 == 0) {
               continue;
            }
         }

         var10000 = var1;
         break;
      }

      return var10000;
   }

   static synchronized Shape m() {
      int var0 = __$h.e;
      Shape var10000 = Y;
      if (var0 == 0) {
         if (Y == null) {
            try {
               InputStream var1 = bb.class.getResourceAsStream("/assets/larp-client/font/semibold.ttf");

               Shape var3;
               try {
                  if (var1 == null) {
                     throw new IllegalStateException("Missing /assets/larp-client/font/semibold.ttf");
                  }

                  Font var2 = Font.createFont(0, var1).deriveFont(100.0F);
                  var3 = Y = var2.createGlyphVector(new FontRenderContext(null, true, true), "67").getOutline();
               } catch (Throwable var5) {
                  if (var0 == 0 && var1 != null) {
                     try {
                        var1.close();
                     } catch (Throwable var4) {
                        var5.addSuppressed(var4);
                     }
                  }

                  throw var5;
               }

               InputStream var7 = var1;
               if (var0 == 0) {
                  if (var1 == null) {
                     return var3;
                  }

                  var7 = var1;
               }

               var7.close();
               return var3;
            } catch (IOException | FontFormatException var6) {
               throw new IllegalStateException("Could not read the 67 font", var6);
            }
         }

         var10000 = Y;
      }

      return var10000;
   }

   public bb.r k() {
      int var1;
      double var2;
      double var16;
      label40: {
         var2 = this.o.scale;
         var1 = __$h.e;
         int var10000 = ("Draw Your Own".equals(this.o.style) ? 1 : 0);
         if (var1 == 0) {
            if (var10000 != 0) {
               var16 = 15.0 * this.a / 2.0;
               break label40;
            }

            var10000 = this.o.size;
         }

         var16 = Math.max(var10000 + this.c / 2.0, this.o.size / 2.0 + this.c);
      }

      double var4 = var16 + this.E;
      int var6 = (int)Math.ceil(var4 * var2) + 2;
      int var17 = 2;
      int var10001 = var6;
      if (var1 == 0) {
         var17 = 2 * var6;
         var10001 = this.I ? 1 : 0;
      }

      int var7 = var17 + var10001;
      int var8 = var7;
      float[] var9 = this.z(this.i, var7, var8);
      float[] var10 = var9;
      double var19;
      int var18 = (var19 = this.E - 0.0) == 0.0 ? 0 : (var19 < 0.0 ? -1 : 1);
      if (var1 == 0) {
         if (var18 > 0) {
            Area var11 = new Area(this.i);
            var11.add(new Area(new BasicStroke((float)(2.0 * this.E), 1, 1).createStrokedShape(this.i)));
            var10 = this.z(var11, var7, var8);
         }

         var18 = var7 * var8 * 2;
      }

      int[] var15 = new int[var18];
      int var12 = 0;

      while (var12 < var7 * var8) {
         int var13 = a(var9[var12]);
         int var14 = Math.max(var13, a(var10[var12]));
         var15[var12] = var13 << 24 | 16777215;
         var15[var7 * var8 + var12] = var14 - var13 << 24 | 16777215;
         var12++;
         if (var1 != 0) {
            break;
         }
      }

      return new bb.r(var7, var8, var2, var15);
   }

   private static int a(float var0) {
      return Math.round(Math.clamp(var0, 0.0F, 1.0F) * 255.0F);
   }

   private float[] z(Area var1, int var2, int var3) {
      int var10000 = __$h.e;
      AffineTransform var5 = new AffineTransform();
      int var4 = var10000;
      var5.translate(var2 / 2.0, var3 / 2.0);
      var5.scale(this.o.scale, this.o.scale);
      PathIterator var6 = var1.getPathIterator(var5, 0.02);
      var10000 = var6.getWindingRule();
      if (var4 == 0) {
         var10000 = var10000 == 0 ? 1 : 0;
      }

      int var7 = var10000;
      ArrayList var8 = new ArrayList();
      double[] var9 = new double[6];
      double var10 = 0.0;
      double var12 = 0.0;
      double var14 = 0.0;
      double var16 = 0.0;

      while (true) {
         if (!var6.isDone()) {
            var10000 = var6.currentSegment(var9);
            if (var4 != 0) {
               break;
            }

            switch (var10000) {
               case 0:
                  var10 = var14 = var9[0];
                  var12 = var16 = var9[1];
                  if (var4 == 0) {
                     break;
                  }
               case 1:
                  r(var8, var14, var16, var9[0], var9[1]);
                  var14 = var9[0];
                  var16 = var9[1];
                  if (var4 == 0) {
                     break;
                  }
               case 4:
                  r(var8, var14, var16, var10, var12);
                  var14 = var10;
                  var16 = var12;
                  if (var4 != 0) {
                     throw new IllegalStateException("Unflattened crosshair segment");
                  }
                  break;
               case 2:
               case 3:
               default:
                  throw new IllegalStateException("Unflattened crosshair segment");
            }

            var6.next();
            if (var4 == 0) {
               continue;
            }
         }

         var10000 = var2 * var3;
         break;
      }

      float[] var18 = new float[var10000];
      double[] var19 = new double[var8.size()];
      int[] var20 = new int[var8.size()];
      Integer[] var21 = new Integer[var8.size()];
      int var22 = 0;

      while (var22 < var3 * 8) {
         double var34 = (var22 + 0.5) / 8.0;

         int var25;
         label111:
         while (true) {
            double var23 = var34;
            var25 = 0;
            Iterator var26 = var8.iterator();

            while (true) {
               if (!var26.hasNext()) {
                  break label111;
               }

               double[] var27 = (double[])var26.next();
               var34 = var23;
               if (var4 != 0) {
                  break;
               }

               double var10001 = var27[1];
               if (var4 == 0) {
                  if (var23 < var10001) {
                     continue;
                  }

                  var34 = var23;
                  var10001 = var27[3];
               }

               if (!(var34 >= var10001)) {
                  var19[var25] = var27[0] + (var23 - var27[1]) / (var27[3] - var27[1]) * (var27[2] - var27[0]);
                  var20[var25] = (int)var27[4];
                  var21[var25] = var25++;
                  if (var4 != 0) {
                     break label111;
                  }
               }
            }
         }

         label95: {
            label141: {
               var10000 = var25;
               if (var4 == 0) {
                  if (var25 < 2) {
                     break label141;
                  }

                  Arrays.sort(var21, 0, var25, (var1x, var2x) -> java.lang.Double.compare(var19[var1x], var19[var2x]));
                  var10000 = 0;
               }

               int var30 = var10000;
               int var31 = var22 / 8 * var2;
               int var28 = 0;

               while (var28 < var25 - 1) {
                  if (var4 != 0) {
                     break label95;
                  }

                  label85: {
                     var10000 = var30;
                     if (var4 == 0) {
                        var30 += var20[var21[var28]];
                        if (var7 != 0) {
                           var10000 = var30;
                           if (var4 == 0) {
                              var10000 = (var30 & 1) != 0 ? 1 : 0;
                           }
                           break label85;
                        }

                        var10000 = var30;
                     }

                     if (var4 == 0) {
                        var10000 = var10000 != 0 ? 1 : 0;
                     }
                  }

                  int var29 = var10000;
                  if (var4 == 0) {
                     if (var29 != 0) {
                        y(var18, var31, var2, var19[var21[var28]], var19[var21[var28 + 1]]);
                     }

                     var28++;
                  }

                  if (var4 != 0) {
                     break;
                  }
               }
            }

            var22++;
         }

         if (var4 != 0) {
            break;
         }
      }

      return var18;
   }

   private static void r(List<double[]> var0, double var1, double var3, double var5, double var7) {
      int var9 = __$h.e;
      if (var3 != var7) {
         double[] var10;
         label17: {
            double var11;
            int var10001 = (var11 = var3 - var7) == 0.0 ? 0 : (var11 < 0.0 ? -1 : 1);
            if (var9 == 0) {
               if (var10001 < 0) {
                  var10 = new double[]{var1, var3, var5, var7, 1.0};
                  break label17;
               }

               var10001 = 5;
            }

            var10 = new double[var10001];
            var10[0] = var5;
            var10[1] = var7;
            var10[2] = var1;
            var10[3] = var3;
            var10[4] = -1.0;
         }

         var0.add(var10);
      }
   }

   private static void y(float[] var0, int var1, int var2, double var3, double var5) {
      var3 = Math.max(0.0, var3);
      int var10000 = __$h.e;
      var5 = Math.min(var2, var5);
      int var7 = var10000;
      if (!(var5 <= var3)) {
         float var8 = 0.125F;
         int var9 = (int)var3;
         int var10 = Math.min(var2 - 1, (int)Math.ceil(var5) - 1);
         int var11 = var9;

         while (var11 <= var10) {
            var0[var1 + var11] = var0[var1 + var11] + (float)(Math.min(var5, var11 + 1) - Math.max(var3, var11)) * var8;
            var11++;
            if (var7 != 0) {
               break;
            }
         }
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   public record d(String style, int size, int thickness, boolean outline, double scale, hx drawing) {
      private static  String[] a;
      private static  String[] b;

      public d(String style, int size, int thickness, boolean outline, double scale, hx drawing) {
      double var10 = 0;
      java.lang.String var12 = null;
         int var10000 = __$h.e;
         
         int var8 = var10000;
         var10000 = (bb.J.contains(style) ? 1 : 0);
         if (var8 == 0) {
            if (var10000 == 0) {
               throw new IllegalArgumentException("Invalid crosshair geometry");
            }

            var10000 = size;
         }

         if (var8 == 0) {
            if (var10000 < 2) {
               throw new IllegalArgumentException("Invalid crosshair geometry");
            }

            var10000 = size;
         }

         if (var8 == 0) {
            if (var10000 > 24) {
               throw new IllegalArgumentException("Invalid crosshair geometry");
            }

            var10000 = thickness;
         }

         if (var8 == 0) {
            if (var10000 < 1) {
               throw new IllegalArgumentException("Invalid crosshair geometry");
            }

            var10000 = thickness;
         }

         label75: {
            if (var8 == 0) {
               if (var10000 > 5) {
                  throw new IllegalArgumentException("Invalid crosshair geometry");
               }

               var10 = scale;
               if (var8 != 0) {
                  break label75;
               }

               double var13;
               var10000 = (var13 = scale - 0.5) == 0.0 ? 0 : (var13 < 0.0 ? -1 : 1);
            }

            if (var10000 < 0) {
               throw new IllegalArgumentException("Invalid crosshair geometry");
            }

            var10 = scale;
         }

         label77: {
            double var14;
            var10000 = (var14 = var10 - 8.0) == 0.0 ? 0 : (var14 < 0.0 ? -1 : 1);
            if (var8 == 0) {
               if (var10000 > 0) {
                  throw new IllegalArgumentException("Invalid crosshair geometry");
               }

               var12 = "Draw Your Own";
               if (var8 != 0) {
                  break label77;
               }

               var10000 = (var12.equals(style) ? 1 : 0);
            }

            if (var10000 != 0 && drawing == null) {
               throw new IllegalArgumentException("Invalid crosshair geometry");
            }

            var12 = "Draw Your Own";
         }

         if (!var12.equals(style)) {
            drawing = null;
         }

         this.style = style;
         this.size = size;
         this.thickness = thickness;
         this.outline = outline;
         this.scale = scale;
         this.drawing = drawing;
      }

      public d(String var1, int var2, int var3, boolean var4, double var5) {
         this(var1, var2, var3, var4, var5, "Draw Your Own".equals(var1) ? hx.u : null);
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static { /* Obfuscated string initialization removed. */ }

      private static String a(int var0, int var1) { return ""; }
   }

   public record r(int width, int height, double scale, int[] pixels) {
   }
}
