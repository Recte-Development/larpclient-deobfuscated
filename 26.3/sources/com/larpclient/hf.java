package com.larpclient;

import com.larpclient.module.Module;
import java.util.List;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.resources.Identifier;

public final class hf {
   public static final int c = 300;
   public static final int i = 20;
   static final int T = 44;
   static final int y = 10;
   static final int L = 13;
   static final long n = 380000000L;
   static final long U = 520000000L;
   static final long d = 150000000L;
   static final long u = 200000000L;
   static final double V = 1.6;
   private static final int e = -4671294;
   private static final int I = 805306368;
   private static  Identifier H;
   private static  hf.x Q;
   private final hf.j h = new hf.j(44.0F, 170.0F, 19.0F);
   private final hf.j p = new hf.j(14.0F, 170.0F, 19.0F);
   private final hf.j z = new hf.j(0.0F, 90.0F, 18.0F);
   private final hf.j f = new hf.j(0.0F, 120.0F, 20.0F);
   private hf.x k = hf.x.IDLE;
   private hf.x P = hf.x.IDLE;
   private hf.g o = hf.g.DEFAULT;
   private long J;
   private long t;
   private double S;
   private static  String[] a;
   private static  String[] b;

   static hf.x v(m0.t var0, long var1) {
      return g(var0, var1, hf.g.DEFAULT);
   }

   static hf.x g(m0.t var0, long var1, hf.g var3) {
      com.larpclient.gi var25 = null;
      int var26 = 0;
      java.lang.String var29 = null;
      int var4;
      my var23;
      label86: {
         var4 = m0.u;
         m0.t var10000 = var0;
         if (var4 == 0) {
            if (var0 == null) {
               var23 = null;
               break label86;
            }

            var10000 = var0;
         }

         var23 = var10000.playback();
      }

      my var5 = var23;
      if (var5 != null && var1 - var5.observedAt() <= 4000000000L) {
         String var6;
         label77: {
            var6 = var5.key();
            m0.t var24 = var0;
            if (var4 == 0) {
               if (var0.lyrics() == null) {
                  var25 = null;
                  break label77;
               }

               var24 = var0;
            }

            var25 = var24.lyrics().timed();
         }

         label71: {
            gi var7 = var25;
            double var8 = Math.max(0.0, var5.positionAt(var1) + var3.offset());
            if (var7 != null) {
               var26 = (var5.playing() ? 1 : 0);
               if (var4 != 0) {
                  break label71;
               }

               if (var26 != 0) {
                  var26 = var7.P(var8);
                  if (var4 != 0) {
                     break label71;
                  }

                  int var10 = var26;
                  String var11 = var7.Q(var10, var8);
                  if (!var11.isBlank()) {
                     double var12 = var7.y().get(var10).seconds();
                     double var14 = var10 + 1 < var7.y().size() ? var7.y().get(var10 + 1).seconds() : var5.duration();
                     double var16 = Math.clamp((var8 - var12) / Math.clamp(var14 - var12, 0.2, 18.0), 0.0, 1.0);
                     String var18 = "l" + var6 + "\u001f" + var10;
                     Object var27 = var3;
                     if (var4 == 0) {
                        if (var3.display() == ((hf.f)null).G) {
                           return new hf.x(hf.q.R, var11, var18, true, var16);
                        }

                        var27 = var7.y().get(var10);
                     }

                     List var19 = sq.N((gi.h)var27, Math.min(var14, var12 + 18.0));
                     int var20 = sq.v(var19, var8);
                     List var21 = var19.stream().map(sq.z::text).toList();
                     if (var3.display() == ((hf.f)null).y) {
                        return new hf.x(hf.q.R, var11, var18, true, var16, var21, var20, var11);
                     }

                     return new hf.x(hf.q.R, (String)var21.get(var20), var18 + "\u001f" + var20, true, 0.0, var21, var20, null);
                  }
               }
            }

            var26 = (var3.song() ? 1 : 0);
         }

         label62: {
            label91: {
               if (var4 == 0) {
                  if (var26 == 0) {
                     return hf.x.IDLE;
                  }

                  var23 = var5;
                  if (var4 != 0) {
                     break label91;
                  }

                  var26 = (var5.artist().isBlank() ? 1 : 0);
               }

               if (var26 != 0) {
                  var29 = var5.title();
                  break label62;
               }

               var23 = var5;
            }

            var29 = var23.title() + "  ·  " + var5.artist();
         }

         String var22 = var29;
         return new hf.x(hf.q.K, var22, "s" + var6, var5.playing(), 0.0);
      } else {
         return hf.x.IDLE;
      }
   }

   public void Q(hf.g var1) {
      this.o = var1;
   }

   public boolean t(m0.t var1, long var2) {
      int var4 = m0.u;
      if (g(var1, var2, this.o).kind == hf.q.z) {
         float var5;
         int var10000 = (var5 = this.f.M - 0.02F) == 0.0F ? 0 : (var5 < 0.0F ? -1 : 1);
         if (var4 != 0) {
            return com.larpclient.DecompiledValues.bool(var10000);
         }

         if (var10000 < 0) {
            return false;
         }
      }

      return true;
   }

   public void M() {
      this.k = this.P = hf.x.IDLE;
      this.h.M(44.0F);
      this.p.M(14.0F);
      this.z.M(0.0F);
      this.f.M(0.0F);
      this.J = this.t = 0L;
      this.S = 0.0;
   }

   public void P(GuiGraphicsExtractor var1, int var2, int var3, int var4, m0.t var5, long var6) {
      float var21 = 0;

      boolean var23 = false;
      int var8;
      float var9;
      hf var10000;
      label110: {
         label109: {
            hf.x var10;
            label114: {
               var8 = m0.u;
               var9 = this.t == 0L ? 0.0F : Math.min(0.05F, (float)(var6 - this.t) / 1.0E9F);
               this.t = var6;
               var10 = g(var5, var6, this.o);
               if (var8 == 0) {
                  if (var10.key.equals(this.k.key)) {
                     break label114;
                  }

                  this.P = this.k;
                  var10000 = this;
                  if (var8 != 0) {
                     break label110;
                  }

                  this.k = var10;
                  this.J = var6;
               }

               if (var10.kind != hf.q.R) {
                  break label109;
               }

               this.z.M(0.0F);
               if (var8 == 0) {
                  break label109;
               }
            }

            this.k = var10;
         }

         var10000 = this;
      }

      if (var8 == 0) {
         if (var10000.k.playing) {
            this.S = (this.S + var9 * 1.6 * Math.PI * 2.0) % (Math.PI * 2);
         }

         var10000 = this;
      }

      label94: {
         if (var8 == 0) {
            if (var10000.k.kind == hf.q.z) {
               var21 = 44.0F;
               break label94;
            }

            var10000 = this;
         }

         var21 = var10000.N(this.k, var4);
      }

      float var11 = var21;
      float var12 = this.f.e(this.k.kind == hf.q.z ? 0.0F : 1.0F, var9);
      float var13 = this.h.e(var11, var9);
      float var14 = this.p.e(this.k.kind == hf.q.z ? 14.0F : 20.0F, var9);
      if (!(var12 < 0.02F)) {
         label87: {
            label86: {
               var10000 = this;
               if (var8 == 0) {
                  if (this.o.display() != ((hf.f)null).J) {
                     break label86;
                  }

                  var10000 = this;
               }

               if (var10000.k.kind == hf.q.R) {
                  var23 = true;
                  break label87;
               }
            }

            var23 = false;
         }

         boolean var15;
         float var16;
         float var17;
         label116: {
            var15 = var23;
            var16 = V(Math.clamp((float)(var6 - this.J) / (float)(var15 ? 150000000L : 380000000L), 0.0F, 1.0F));
            var17 = 0.0F;
            var10000 = this;
            if (var8 == 0) {
               if (this.k.kind != hf.q.R) {
                  break label116;
               }

               var10000 = this;
            }

            float var18 = ai.z(var10000.k.text, 10.0) - (Math.round(var13) - 50);
            float var10001 = var18;
            if (var8 == 0) {
               var10001 = var18 <= 0.0F ? 0.0F : (float)Math.clamp(this.k.progress * (var18 + 30.0F) - 15.0, 0.0, var18);
            }

            var17 = this.z.e(var10001, var9);
         }

         float var20 = Math.clamp((float)(var6 - this.J) / (float)(var15 ? 200000000L : 520000000L), 0.0F, 1.0F);
         this.e(var1, var2, var3, var4, Math.max(12, Math.round(var13)), Math.max(8, Math.round(var14)), var12, var16, var20, var17, var6);
         if (Module.Z) {
            m0.u = ++var8;
         }
      }
   }

   public void W(GuiGraphicsExtractor var1, int var2, int var3, int var4, long var5) {
      hf.x var7 = this.k;
      this.k = Q;

      try {
         this.e(var1, var2, var3, var4, Math.round(this.N(Q, var4)), 20, 1.0F, 1.0F, 1.0F, 0.0F, var5);
      } finally {
         this.k = var7;
      }
   }

   private float N(hf.x var1, int var2) {
      int var3 = m0.u;
      byte var10001 = (byte)(com.larpclient.DecompiledValues.byteValue(this.o.logo()));
      if (var3 == 0) {
         var10001 = (byte)(var10001 != 0 ? 0 : 11);
      }

      int var10000 = 62 - var10001;
      var10001 = (byte)(com.larpclient.DecompiledValues.byteValue(this.o.equalizer()));
      if (var3 == 0) {
         var10001 = (byte)(var10001 != 0 ? 0 : 14);
      }

      int var4 = var10000 - var10001;
      float var5 = this.o.display() == ((hf.f)null).J && var1.kind == ((hf.q)null).R ? 70.0F : 110.0F;
      float var6 = 0.0F;
      hf.x var9 = var1;
      if (var3 == 0) {
         if (var1.measure != null) {
            var6 = ai.z(var1.measure, 10.0);
            if (var3 == 0) {
               return Math.clamp(var6 + var4, var5, Math.max(var5, var2));
            }
         }

         var9 = var1;
      }

      for (String var8 : var9.words) {
         if (var3 != 0) {
            return var6;
         }

         var6 = Math.max(var6, ai.z(var8, 10.0));
         if (var3 != 0) {
            break;
         }
      }

      return Math.clamp(var6 + var4, var5, Math.max(var5, var2));
   }

   private void e(GuiGraphicsExtractor var1, int var2, int var3, int var4, int var5, int var6, float var7, float var8, float var9, float var10, long var11) {
      int var14 = var2 + (var4 - var5) / 2;
      int var15 = var3 + (20 - var6) / 2;
      int var16 = var6 / 2;
      int var13 = m0.u;
      g5 var17 = g5.C(Math.clamp(var7, 0.0F, 1.0F));

      try {
         bo.g(var1, var14, var15, var5, var6, var16, 3.0F, 805306368, 805306368);
         hm.e(var1, var14, var15, var5, var6, var16);
         bo.a(var1, var14, var15, var5, var6, var16, r8.u());
         var1.enableScissor(var14 + 2, var15, var14 + var5 - 2, var15 + var6);

         try {
            label181: {
               double var38;
               label173: {
                  float var10000 = var8;
                  if (var13 == 0) {
                     if (var8 < 1.0F && this.P.kind != hf.q.z) {
                        var38 = 1.0F - var8;
                        if (var13 != 0) {
                           break label173;
                        }

                        g5 var18 = g5.C(var38 * 0.5);

                        try {
                           int var19 = Math.round(var8 * 3.0F);
                           this.g(var1, this.P, var14 - var19, var15, var5, var6, var11, 0.0F, 1.0F);
                           this.g(var1, this.P, var14 + var19, var15, var5, var6, var11, 0.0F, 1.0F);
                        } catch (Throwable var32) {
                           if (var13 == 0 && var18 != null) {
                              try {
                                 var18.close();
                              } catch (Throwable var31) {
                                 var32.addSuppressed(var31);
                              }
                           }

                           throw var32;
                        }

                        if (var18 != null) {
                           var18.close();
                        }
                     }

                     var10000 = var8;
                  }

                  var38 = var10000;
               }

               g5 var36 = g5.C(var38);

               try {
                  label162: {
                     hf var39 = this;
                     if (var13 == 0) {
                        if (this.k.kind == hf.q.z) {
                           double var37 = 0.5 + 0.5 * Math.sin(var11 / 9.0E8);
                           h(var1, var14 + var5 / 2.0F, var15 + var6 / 2.0F, 2.2F, gb.b(mk.W, 0.55 + 0.35 * var37));
                           if (var13 == 0) {
                              break label162;
                           }
                        }

                        var39 = this;
                     }

                     var39.g(var1, this.k, var14, var15, var5, var6, var11, var10, var9);
                  }
               } catch (Throwable var33) {
                  if (var13 == 0 && var36 != null) {
                     try {
                        var36.close();
                     } catch (Throwable var30) {
                        var33.addSuppressed(var30);
                     }
                  }

                  throw var33;
               }

               g5 var40 = var36;
               if (var13 == 0) {
                  if (var36 == null) {
                     break label181;
                  }

                  var40 = var36;
               }

               var40.close();
            }
         } finally {
            var1.disableScissor();
         }
      } catch (Throwable var35) {
         if (var13 == 0 && var17 != null) {
            try {
               var17.close();
            } catch (Throwable var29) {
               var35.addSuppressed(var29);
            }
         }

         throw var35;
      }

      g5 var41 = var17;
      if (var13 == 0) {
         if (var17 == null) {
            return;
         }

         var41 = var17;
      }

      var41.close();
   }

   private void g(GuiGraphicsExtractor var1, hf.x var2, int var3, int var4, int var5, int var6, long var7, float var9, float var10) {
      float var27 = 0;
      float var12 = var4 + var6 / 2.0F;
      int var11 = m0.u;
      hf var10000 = this;
      if (var11 == 0) {
         if (this.o.logo()) {
            this.T(var1, var3 + 12, var12);
         }

         var10000 = this;
      }

      int var23 = (com.larpclient.DecompiledValues.integer(var10000.o.equalizer()));
      if (var11 == 0) {
         if (var23 != 0) {
            y(var1, var3 + var5 - 22, var12, var2.playing, var7);
         }

         var23 = var3;
      }

      byte var10001 = (byte)(com.larpclient.DecompiledValues.byteValue(this.o.logo()));
      if (var11 == 0) {
         var10001 = (byte)(var10001 != 0 ? 23 : 12);
      }

      int var13 = var23 + var10001;
      var10001 = (byte)(com.larpclient.DecompiledValues.byteValue(this.o.logo()));
      if (var11 == 0) {
         var10001 = (byte)(var10001 != 0 ? 23 : 12);
      }

      int var24 = var5 - var10001;
      var10001 = (byte)(com.larpclient.DecompiledValues.byteValue(this.o.equalizer()));
      if (var11 == 0) {
         var10001 = (byte)(var10001 != 0 ? 27 : 13);
      }

      int var14;
      double var15;
      label156: {
         var14 = var24 - var10001;
         var15 = ai.I(var4, var6, 10.0);
         int var17 = this.o.color() | 0xFF000000;
         if (var11 == 0) {
            if (var2.kind != hf.q.R) {
               break label156;
            }

            var1.enableScissor(var13 - 1, var4, var13 + var14 + 1, var4 + var6);
         }

         try {
            label157: {
               hf.x var25 = var2;
               if (var11 == 0) {
                  if (var2.sung >= 0 && this.o.display() == ((hf.f)null).y) {
                     C(var1, var2, var13 - var9, var15, var17);
                     if (var11 == 0) {
                        break label157;
                     }
                  }

                  var25 = var2;
               }

               label136: {
                  int var26 = var25.sung;
                  if (var11 == 0) {
                     if (var25.sung >= 0) {
                        var27 = var13 + (var14 - ai.z(var2.text, 10.0)) / 2.0;
                        break label136;
                     }

                     var26 = var13;
                  }

                  var27 = var26 - var9;
               }

               double var18;
               label130: {
                  var18 = var27;
                  if (var11 == 0) {
                     if (!(var10 < 1.0F)) {
                        break label130;
                     }

                     j(var1, var2.text, var18, var15, var10, var17);
                  }

                  if (var11 == 0) {
                     break label157;
                  }
               }

               p3.w(var1, var2.text, var18, var15, 10.0, var17);
            }
         } finally {
            var1.disableScissor();
         }

         if (var11 == 0) {
            return;
         }
      }

      p3.w(var1, ai.z(var2.text, var14, 10.0), var13, var15, 10.0, -4671294);
   }

   private static void C(GuiGraphicsExtractor var0, hf.x var1, double var2, double var4, int var6) {
      int var10000 = m0.u;
      float var8 = ai.z(" ", 10.0);
      float var9 = 0.0F;
      int var10 = 0;
      int var7 = var10000;

      while (var10 < var1.words.size()) {
         String var11;
         int var12;
         double var10002;
         label20: {
            var11 = var1.words.get(var10);
            var10002 = var2 + var9;
            var12 = var10;
            if (var7 == 0) {
               if (var10 <= var1.sung) {
                  var12 = var6;
                  break label20;
               }

               var12 = var6;
            }

            var12 = gb.b(var12, 0.38);
         }

         p3.w(var0, var11, var10002, var4, 10.0, var12);
         var9 += ai.z(var11, 10.0) + var8;
         var10++;
         if (var7 != 0) {
            break;
         }
      }
   }

   private static void j(GuiGraphicsExtractor var0, String var1, double var2, double var4, float var6, int var7) {
      float var22 = 0;
      int var10000 = m0.u;
      float var9 = Math.max(1.0F, ai.z(var1, 10.0));
      float var10 = 0.0F;
      int var8 = var10000;
      int var11 = 0;

      while (var11 < var1.length()) {
         int var12 = var1.codePointAt(var11);
         String var13 = new String(Character.toChars(var12));
         float var14 = ai.z(var13, 10.0);
         float var15 = Math.clamp((var6 - (var10 + var14 / 2.0F) / var9 * 0.5F) / 0.5F, 0.0F, 1.0F);
         if (var8 == 0) {
            label51: {
               label50: {
                  if (var15 > 0.0F) {
                     var10000 = var12;
                     if (var8 != 0) {
                        break label51;
                     }

                     if (!Character.isWhitespace(var12)) {
                        var22 = var15;
                        if (var8 != 0) {
                           break label50;
                        }

                        g5 var16 = g5.C(var15);

                        try {
                           p3.w(var0, var13, var2 + var10, var4 + 4.0F * (1.0F - V(var15)), 10.0, var7);
                        } catch (Throwable var20) {
                           if (var8 == 0 && var16 != null) {
                              try {
                                 var16.close();
                              } catch (Throwable var19) {
                                 var20.addSuppressed(var19);
                              }
                           }

                           throw var20;
                        }

                        if (var16 != null) {
                           var16.close();
                        }
                     }
                  }

                  var22 = var10 + var14;
               }

               var10 = var22;
               var10000 = var11 + Character.charCount(var12);
            }

            var11 = var10000;
         }

         if (var8 != 0) {
            break;
         }
      }
   }

   private void T(GuiGraphicsExtractor var1, float var2, float var3) {
      int var4 = m0.u;
      var1.pose().pushMatrix();
      if (var4 == 0) {
         try {
            var1.pose().translate(var2, var3).rotate((float)this.S);
            if (!ai.c(var1, "logo", -6.5, -6.5, 13.0, -1)) {
               qo.I(var1, H, -6, -6, 13, 13, 64, 64);
            }
         } finally {
            var1.pose().popMatrix();
         }
      }
   }

   private static void y(GuiGraphicsExtractor var0, int var1, float var2, boolean var3, long var4) {
      double var7 = var4 / 1.0E9;
      int var9 = 0;
      int var6 = m0.u;

      while (var9 < 4) {
         float var10 = var3 ? (float)(3.0 + 5.0 * Math.abs(Math.sin(var7 * (2.6 + var9 * 1.1) + var9 * 1.7))) : 2.5F;
         var0.pose().pushMatrix();

         try {
            var0.pose().translate(var1 + var9 * 3.5F, var2 - var10 / 2.0F);
            bo.a(var0, 0.0F, 0.0F, 2.0F, Math.max(2, Math.round(var10)), 1.0F, gb.b(mk.W, 0.95));
         } finally {
            var0.pose().popMatrix();
         }

         var9++;
         if (var6 != 0) {
            break;
         }
      }
   }

   private static void h(GuiGraphicsExtractor var0, float var1, float var2, float var3, int var4) {
      var0.pose().pushMatrix();

      try {
         var0.pose().translate(var1, var2).scale(var3 / 8.0F, var3 / 8.0F);
         bo.a(var0, -8.0F, -8.0F, 16.0F, 16.0F, 8.0F, var4);
      } finally {
         var0.pose().popMatrix();
      }
   }

   static float V(float var0) {
      float var1 = 1.0F - var0;
      return 1.0F - var1 * var1 * var1;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   public enum f {
      G,
      J,
      y;

      public final String M;

      f(String var3) {
         this.M = var3;
      }

      public static hf.f L(String var0) {
         hf.f[] var2 = values();
         int var3 = var2.length;
         int var1 = m0.u;
         int var4 = 0;

         hf.f var10000;
         while (true) {
            if (var4 < var3) {
               var10000 = var2[var4];
               if (var1 != 0) {
                  break;
               }

               hf.f var5 = var10000;
               if (var1 == 0) {
                  if (var5.M.equals(var0)) {
                     return var5;
                  }

                  var4++;
               }

               if (var1 == 0) {
                  continue;
               }
            }

            var10000 = G;
            break;
         }

         return var10000;
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static { /* Obfuscated string initialization removed. */ }
   
      f() { this(""); }
}

   public record g(hf.f display, double offset, boolean song, boolean logo, boolean equalizer, int color) {
      public static final hf.g DEFAULT = new hf.g(((hf.f)null).G, 0.0, true, true, true, -1250068);
   }

   static final class j {
      float M;
      float z;
      final float A;
      final float j;

      j(float var1, float var2, float var3) {
         this.M = var1;
         this.A = var2;
         this.j = var3;
      }

      float e(float var1, float var2) {
      float var8 = 0;
         int var10000 = m0.u;
         int var4 = Math.max(1, (int)Math.ceil(var2 / 0.008F));
         int var3 = var10000;
         float var5 = var2 / var4;
         int var6 = 0;

         while (true) {
            if (var6 < var4) {
               var8 = this.A * (var1 - this.M);
               if (var3 != 0) {
                  break;
               }

               float var7 = var8 - this.j * this.z;
               this.z += var7 * var5;
               this.M = this.M + this.z * var5;
               var6++;
               if (var3 == 0) {
                  continue;
               }
            }

            var8 = this.M;
            break;
         }

         return var8;
      }

      void M(float var1) {
         this.M = var1;
         this.z = 0.0F;
      }
   }

   enum q {
      z(),
      K(),
      R();

      // $VF: Irreducible bytecode was duplicated to produce valid code
      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      
   }

   record x(hf.q kind, String text, String key, boolean playing, double progress, List<String> words, int sung, String measure) {
      static final hf.x IDLE = new hf.x(hf.q.z, "", "i", false, 0.0);

      x(hf.q var1, String var2, String var3, boolean var4, double var5) {
         this(var1, var2, var3, var4, var5, List.of(), -1, var2);
      }
   }
}
