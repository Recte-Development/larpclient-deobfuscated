package com.larpclient;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.mojang.blaze3d.platform.NativeImage;
import com.mojang.blaze3d.platform.NativeImage.Format;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.renderpearl.api.GpuFormat;
import com.mojang.renderpearl.api.device.GpuDevice;
import com.mojang.renderpearl.api.pipeline.RenderPipeline;
import com.mojang.renderpearl.api.textures.FilterMode;
import com.mojang.renderpearl.api.textures.GpuSampler;
import com.mojang.renderpearl.api.textures.GpuTexture;
import com.mojang.renderpearl.api.textures.GpuTextureView;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.navigation.ScreenRectangle;
import net.minecraft.client.gui.render.TextureSetup;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.state.gui.GuiElementRenderState;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.resources.Resource;
import net.minecraft.server.packs.resources.ResourceManager;
import org.joml.Matrix3x2fStack;
import org.joml.Matrix3x2fc;
import org.lwjgl.CLongBuffer;
import org.lwjgl.PointerBuffer;
import org.lwjgl.system.MemoryStack;
import org.lwjgl.system.MemoryUtil;
public final class ma {
   private static final int h = 65544;
   private static final int x = 512;
   private static final int O = 6;
   private static final int D = 4;
   private static final int g = 63;
   private static long u;
   private static  List<ByteBuffer> G;
   private static Map<ri.j, ma.q> f;
   private static Map<Long, ma.k> k;
   private static Map<Long, Float> H;
   private static Map<Long, Boolean> T;
   private static  List<GpuTexture> j;
   private static  List<GpuTextureView> b;
   private static  List<GpuTexture> C;
   private static  List<GpuTextureView> e;
   private static int K;
   private static int R;
   private static int c;
   private static Map<Long, Integer> J;
   private static int d;
   private static boolean p;
   private static boolean L;
   private static  String[] a;
   private static  String[] i;

   private ma() {
   }

   static boolean a(ri.j var0, String var1) {
      int var9 = 0;
      int var2 = gw.v;
      boolean var10000 = var0.name().startsWith(a(23119, -2843));
      if (var2 == 0) {
         if (var10000 && Minecraft.getInstance() != null) {
            var10000 = o();
            if (var2 == 0) {
               if (var10000) {
                  var10000 = var1.isEmpty();
                  if (var2 != 0) {
                     return var10000;
                  }

                  label58:
                  if (!var10000) {
                     Object var7 = var1;
                     if (var2 == 0) {
                        if (var1.indexOf(167) >= 0) {
                           break label58;
                        }

                        var7 = f.get(var0);
                     }

                     ma.q var3 = (ma.q)var7;
                     if (var3 == null) {
                        return false;
                     }

                     int var4 = 0;

                     while (true) {
                        if (var4 < var1.length()) {
                           int var5 = var1.codePointAt(var4);
                           if (var2 != 0) {
                              return (boolean)(var4 != 0);
                           }

                           var9 = var4 + Character.charCount(var5);
                           if (var2 != 0) {
                              break;
                           }

                           var4 = var9;
                           if (A(var3, var5) == 0) {
                              return false;
                           }

                           if (var2 == 0) {
                              continue;
                           }
                        }

                        var9 = 1;
                        break;
                     }

                     return (boolean)(var9 != 0);
                  }
               }

               var10000 = false;
            }

            return var10000;
         }

         var10000 = false;
      }

      return var10000;
   }

   static int I(String var0, ri.j var1) {
      return (int)Math.ceil(z(var0, var1));
   }

   static float z(String var0, ri.j var1) {
      float var7 = 0;
      int var10000 = gw.v;
      ma.q var3 = f.get(var1);
      float var4 = 0.0F;
      int var2 = var10000;
      int var5 = 0;

      while (true) {
         if (var5 < var0.length()) {
            int var6 = var0.codePointAt(var5);
            var5 += Character.charCount(var6);
            var7 = var4;
            if (var2 != 0) {
               break;
            }

            var4 += W(var3, var6);
            if (var2 == 0) {
               continue;
            }
         }

         var7 = var4;
         break;
      }

      return var7;
   }

   static boolean C(GuiGraphicsExtractor var0, String var1, int var2, int var3, int var4, ri.j var5) {
      return a(var0, var1, var2, var3, var4, var5, 0, 0.0F);
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   static boolean a(GuiGraphicsExtractor var0, String var1, int var2, int var3, int var4, ri.j var5, int var6, float var7) {
      com.larpclient.ma.t var21 = null;
      int var8 = gw.v;
      Object var10000 = var5;
      label52:
      if (var8 != 0) {
         label90: {
            ma.q var9;
            label85: {
               ma.t var19;
               try {
                  label78: {
                     var9 = (ma.q)var10000;
                     int var20 = var6;
                     if (var8 == 0) {
                        if (var6 >>> 24 == 0) {
                           break label78;
                        }

                        float var22;
                        var20 = (var22 = var7 - 0.0F) == 0.0F ? 0 : (var22 < 0.0F ? -1 : 1);
                     }

                     if (var20 > 0) {
                        break label85;
                     }
                  }

                  var19 = x(var0, var1, var2, var3, var9, 0.0F, false);
                  if (var8 != 0) {
                     break label90;
                  }

                  if (var19 == null) {
                     return false;
                  }
               } catch (RuntimeException var18) {
                  B(a(23115, 29868), var18);
                  return false;
               }

               try {
                  var19.emit(var0, var4);
                  break label90;
               } catch (RuntimeException var13) {
                  B(a(23115, 29868), var13);
                  return false;
               }
            }

            label67: {
               ma.t var10;
               ma.t var11;
               try {
                  var10 = x(var0, var1, var2, var3, var9, var7, false);
                  var11 = var10 == null ? null : x(var0, var1, var2, var3, var9, 0.0F, false);
                  var21 = var10;
                  if (var8 == 0) {
                     if (var10 == null) {
                        return false;
                     }

                     var21 = var11;
                  }

                  if (var8 != 0) {
                     break label67;
                  }

                  if (var21 == null) {
                     return false;
                  }
               } catch (RuntimeException var17) {
                  B(a(23115, 29868), var17);
                  return false;
               }

               try {
                  var10.emit(var0, var6);
                  var21 = var11;
               } catch (RuntimeException var15) {
                  B(a(23115, 29868), var15);
                  return false;
               }
            }

            try {
               var21.emit(var0, var4);
               return true;
            } catch (RuntimeException var14) {
               B(a(23115, 29868), var14);
               return false;
            }
         }

         try {
            return true;
         } catch (RuntimeException var12) {
            B(a(23115, 29868), var12);
            return false;
         }
      } else {
         if (!a(var5, var1)) {
            return false;
         }

         try {
            var10000 = f.get(var5);
            break label52;
         } catch (RuntimeException var16) {
            B(a(23115, 29868), var16);
            return false;
         }
      }
   }

   static boolean j(GuiGraphicsExtractor var0, String var1, int var2, int var3, int var4, ri.j var5, float var6) {
      int var7 = gw.v;
      int var10000 = var4;
      if (var7 == 0) {
         if (var4 >>> 24 != 0) {
            float var10;
            var10000 = (var10 = var6 - 0.0F) == 0.0F ? 0 : (var10 < 0.0F ? -1 : 1);
            if (var7 != 0) {
               return (boolean)(var10000 != 0);
            }

            if (var10000 > 0) {
               byte var12 = (byte)(a(var5, var1) ? 1 : 0);
               if (var7 != 0) {
                  return (boolean)(var12 != 0);
               }

               if (var12 != 0) {
                  try {
                     ma.t var8 = x(var0, var1, var2, var3, f.get(var5), var6, true);
                     if (var7 == 0) {
                        if (var8 == null) {
                           return false;
                        }

                        var8.emit(var0, var4);
                     }

                     return true;
                  } catch (RuntimeException var9) {
                     B(a(23112, -9759), var9);
                     return false;
                  }
               }
            }
         }

         var10000 = 0;
      }

      return (boolean)(var10000 != 0);
   }

   private static ma.t x(GuiGraphicsExtractor var0, String var1, int var2, int var3, ma.q var4, float var5, boolean var6) {
      int var7 = gw.v;
      if (L) {
         Z();
      }

      Matrix3x2fStack var8;
      float var9;
      byte var37;
      label134: {
         label138: {
            var8 = var0.pose();
            var9 = Minecraft.getInstance().getWindow().getGuiScale();
            float var10000 = var8.m01();
            if (var7 == 0) {
               if (var10000 != 0.0F) {
                  break label138;
               }

               var10000 = var8.m10();
            }

            if (var7 == 0) {
               if (var10000 != 0.0F) {
                  break label138;
               }

               var10000 = var8.m00();
            }

            if (var7 == 0) {
               if (!(var10000 > 0.0F)) {
                  break label138;
               }

               var10000 = Math.abs(var8.m00() - var8.m11());
            }

            float var43;
            var37 = (var43 = var10000 - 1.0E-4F) == 0.0F ? 0 : (var43 < 0.0F ? -1 : 1);
            if (var7 == 0) {
               if (var37 >= 0) {
                  break label138;
               }

               var37 = (byte)(me.q() ? 1 : 0);
            }

            if (var7 != 0) {
               break label134;
            }

            if (var37 == 0) {
               var37 = 1;
               break label134;
            }
         }

         var37 = 0;
      }

      byte var10;
      int var42;
      label107: {
         var10 = (byte)var37;
         float var11 = var10 != 0 ? var8.m00() : (float)Math.sqrt(Math.abs(var8.m00() * var8.m11() - var8.m01() * var8.m10()));
         float var12 = var11 * var9;
         var42 = var10;
         if (var7 == 0) {
            if (var10 != 0) {
               var42 = Math.round(var4.size * var12 * 4.0F) * 16;
               break label107;
            }

            var42 = Math.round(var4.size * var12);
         }

         var42 *= 64;
      }

      int var13;
      float var14;
      int var15;
      label101: {
         var13 = Math.max(64, var42);
         var14 = var13 / 64.0F / var4.size;
         var15 = Math.clamp(Math.round(var5 * var14 * 4.0F), 0, 63);
         float var44;
         var37 = (var44 = var5 - 0.0F) == 0.0F ? 0 : (var44 < 0.0F ? -1 : 1);
         if (var7 == 0) {
            if (var37 <= 0) {
               break label101;
            }

            var37 = Math.max(1, var15);
         }

         var15 = var37;
      }

      HashMap var16 = new HashMap();
      var37 = var10;
      if (var7 == 0) {
         if (var10 != 0) {
            float var17 = (var8.m00() * (var2 + var4.shiftX) + var8.m20()) * var9;
            float var18 = Math.round((var8.m11() * (var3 + 7 + var4.shiftY) + var8.m21()) * var9);
            int var19 = 0;

            while (var19 < var1.length()) {
               int var20 = var1.codePointAt(var19);
               var19 += Character.charCount(var20);
               float var21 = (float)Math.floor(var17);
               int var22 = Math.min(3, (int)((var17 - var21) * 4.0F));
               if (var7 != 0) {
                  return new ma.t(var16, (boolean)(var10 != 0));
               }

               ma.k var23 = Z(var4, var13, var20, var22, var15, var6);
               ma.k var40 = var23;
               if (var7 == 0) {
                  if (var23 == null) {
                     return null;
                  }

                  var40 = var23;
               }

               if (!var40.empty()) {
                  float var24 = (var21 + var23.left) / var9;
                  float var25 = (var18 - var23.top) / var9;
                  float var26 = var24 + var23.width / var9;
                  float var27 = var25 + var23.height / var9;
                  var16.computeIfAbsent(var23.page, var0x -> new ArrayList<>()).add(o(var23, var24, var25, var24, var27, var26, var27, var26, var25));
               }

               var17 += W(var4, var20) * var14;
               if (var7 != 0) {
                  break;
               }
            }

            if (var7 == 0) {
               return new ma.t(var16, (boolean)(var10 != 0));
            }
         }

         var37 = var2;
      }

      float var28 = var37 + var4.shiftX;
      float var29 = var3 + 7 + var4.shiftY;
      int var30 = 0;

      while (var30 < var1.length()) {
         int var31 = var1.codePointAt(var30);
         var30 += Character.charCount(var31);
         ma.k var32 = Z(var4, var13, var31, 0, var15, var6);
         ma.k var41 = var32;
         if (var7 == 0) {
            if (var32 == null) {
               return null;
            }

            var41 = var32;
         }

         if (!var41.empty()) {
            float var33 = var28 + var32.left / var14;
            float var34 = var29 - var32.top / var14;
            float var35 = var33 + var32.width / var14;
            float var36 = var34 + var32.height / var14;
            var16.computeIfAbsent(var32.page, var0x -> new ArrayList<>())
               .add(
                  o(
                     var32,
                     y(var8, var33, var34),
                     R(var8, var33, var34),
                     y(var8, var33, var36),
                     R(var8, var33, var36),
                     y(var8, var35, var36),
                     R(var8, var35, var36),
                     y(var8, var35, var34),
                     R(var8, var35, var34)
                  )
               );
         }

         var28 += W(var4, var31);
         if (var7 != 0) {
            break;
         }
      }

      return new ma.t(var16, (boolean)(var10 != 0));
   }

   private static float y(Matrix3x2fc var0, float var1, float var2) {
      return var0.m00() * var1 + var0.m10() * var2 + var0.m20();
   }

   private static float R(Matrix3x2fc var0, float var1, float var2) {
      return var0.m01() * var1 + var0.m11() * var2 + var0.m21();
   }

   private static float[] o(ma.k var0, float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      return new float[]{
         var1, var2, var3, var4, var5, var6, var7, var8, var0.u / 512.0F, var0.v / 512.0F, (var0.u + var0.width) / 512.0F, (var0.v + var0.height) / 512.0F
      };
   }

   private static int A(ma.q var0, int var1) {

      long var3 = (long)var0.index << 32 | var1;
      int var2 = gw.v;
      Boolean var5 = T.get(var3);
      Boolean var10000 = var5;
      if (var2 == 0) {
         if (var5 == null) {
            int var8 = FreeType.FT_Get_Char_Index(var0.face, var1);
            if (var2 == 0) {
               var8 = var8 != 0 ? 1 : 0;
            }

            int var6 = var8;
            T.put(var3, Boolean.valueOf((boolean)(var6 != 0)));
            int var9 = var6;
            if (var2 == 0) {
               var9 = var6 != 0 ? 1 : 0;
            }

            return var9;
         }

         var10000 = var5;
      }

      byte var7 = var10000;
      if (var2 == 0) {
         var7 = (byte)(var7 != 0 ? 1 : 0);
      }

      return var7;
   }

   private static float W(ma.q var0, int var1) {
      long var3 = (long)var0.index << 32 | var1;
      int var2 = gw.v;
      Float var5 = H.get(var3);
      Float var10000 = var5;
      if (var2 == 0) {
         if (var5 == null) {
            MemoryStack var7 = MemoryStack.stackPush();

            float var6;
            try {
               CLongBuffer var8 = var7.mallocCLong(1);
               int var9 = FreeType.FT_Get_Char_Index(var0.face, var1);
               K(FreeType.FT_Get_Advance(var0.face, var9, 1, var8), a(23110, -5329));
               var6 = (float)var8.get(0) * var0.size / var0.unitsPerEm;
               if (var2 != 0) {
                  return var6;
               }
            } catch (Throwable var11) {
               if (var2 == 0 && var7 != null) {
                  try {
                     var7.close();
                  } catch (Throwable var10) {
                     var11.addSuppressed(var10);
                  }
               }

               throw var11;
            }

            if (var7 != null) {
               var7.close();
            }

            H.put(var3, var6);
            return var6;
         }

         var10000 = var5;
      }

      return var10000;
   }

   private static ma.k Z(ma.q var0, int var1, int var2, int var3, int var4, boolean var5) {
      com.larpclient.ma.e var23 = null;
      int var25 = 0;
      int var6 = gw.v;
      long var7 = (long)var0.index << 60 | (var5 ? 4503599627370496L : 0L) | (long)(var1 & 1048575) << 32 | (long)var4 << 26 | (long)var3 << 24 | var2;
      ma.k var9 = k.get(var7);
      ma.k var10000 = var9;
      if (var6 == 0) {
         if (var9 == null) {
            ma.k var11;
            label117: {
               ma.e var10;
               label107: {
                  label106: {
                     label118: {
                        var10 = x(var0, var1, var2, var3);
                        var23 = var10;
                        if (var6 == 0) {
                           if (var10.width == 0) {
                              break label118;
                           }

                           var23 = var10;
                        }

                        if (var6 != 0) {
                           break label107;
                        }

                        if (var23.height != 0) {
                           break label106;
                        }
                     }

                     var11 = new ma.k(0, 0, 0, 0, 0, 0, 0);
                     if (var6 == 0) {
                        break label117;
                     }
                  }

                  var23 = var10;
               }

               int[] var12;
               float var13;
               label94: {
                  var12 = var23.coverage;
                  var13 = var4 / 4.0F;
                  int var24 = var4;
                  if (var6 == 0) {
                     if (var4 == 0) {
                        var25 = 0;
                        break label94;
                     }

                     var24 = (int)Math.ceil(var13);
                  }

                  var25 = var24 + 1;
               }

               int var14 = var25;
               int var15 = var10.width + var14 * 2;
               int var16 = var10.height + var14 * 2;
               int var26 = var14;
               if (var6 == 0) {
                  if (var14 > 0) {
                     var12 = g(var12, var10.width, var10.height, var14, var13, var5);
                  }

                  var26 = var15 + 2;
               }

               int[] var17 = w(var26, var16 + 2);
               if (var6 != 0) {
                  return null;
               }

               if (var17 == null) {
                  L = true;
                  return null;
               }

               NativeImage var18 = new NativeImage(Format.RGBA, var15 + 2, var16 + 2, true);

               try {
                  int var19 = 0;

                  while (var19 < var16) {
                     int var20 = 0;

                     label71: {
                        while (var20 < var15) {
                           var18.setPixel(var20 + 1, var19 + 1, var12[var19 * var15 + var20] << 24 | 16777215);
                           if (var6 != 0) {
                              break label71;
                           }

                           var20++;
                           if (var6 != 0) {
                              break;
                           }
                        }

                        var19++;
                     }

                     if (var6 != 0) {
                        break;
                     }
                  }

                  RenderSystem.getDevice().createCommandEncoder().writeToTexture(j.get(var17[0]), var18, 0, 0, var17[1], var17[2]);
               } catch (Throwable var22) {
                  try {
                     var18.close();
                  } catch (Throwable var21) {
                     var22.addSuppressed(var21);
                  }

                  throw var22;
               }

               var18.close();
               var11 = new ma.k(var17[0], var17[1] + 1, var17[2] + 1, var15, var16, var10.left - var14, var10.top + var14);
            }

            k.put(var7, var11);
            return var11;
         }

         var10000 = var9;
      }

      return var10000;
   }

   private static ma.e x(ma.q var0, int var1, int var2, int var3) {



      int var4;
      label108: {
         var4 = gw.v;
         Integer var5 = J.get(var0.face.address());
         if (var4 == 0) {
            if (var5 != null && (var4 != 0 || var5 == var1)) {
               break label108;
            }

            K(FreeType.FT_Set_Char_Size(var0.face, 0L, var1, 72, 72), a(23131, -13850));
         }

         J.put(var0.face.address(), var1);
      }

      MemoryStack var6 = MemoryStack.stackPush();

      ma.e var19;
      label121: {
         ma.e var20;
         try {
            FT_GlyphSlot var8;
            FT_Bitmap var9;
            int var10;
            int var11;
            int var10000;
            label77: {
               label114: {
                  FT_Vector var7 = FT_Vector.malloc(var6).x(var3 * 64 / 4).y(0L);
                  FreeType.FT_Set_Transform(var0.face, null, var7);
                  K(FreeType.FT_Load_Glyph(var0.face, FreeType.FT_Get_Char_Index(var0.face, var2), 65544), a(23105, 13289));
                  var8 = var0.face.glyph();
                  K(FreeType.FT_Render_Glyph(var8, 1), a(23114, 10839));
                  var9 = var8.bitmap();
                  var10 = var9.width();
                  var11 = var9.rows();
                  var10000 = var10;
                  if (var4 == 0) {
                     if (var10 == 0) {
                        break label114;
                     }

                     var10000 = var11;
                  }

                  if (var4 != 0) {
                     break label77;
                  }

                  if (var10000 != 0) {
                     var10000 = var9.pitch();
                     break label77;
                  }
               }

               var19 = new ma.e(new int[0], 0, 0, 0, 0);
               break label121;
            }

            int var12 = var10000;
            ByteBuffer var13 = var9.buffer(Math.abs(var12) * var11);
            int[] var14 = new int[var10 * var11];
            int var15 = 0;

            while (var15 < var11) {
               int var16 = 0;

               while (true) {
                  if (var16 < var10) {
                     var14[var15 * var10 + var16] = var13.get(var15 * var12 + var16) & 255;
                     if (var4 != 0) {
                        break;
                     }

                     var16++;
                     if (var4 == 0) {
                        continue;
                     }
                  }

                  var15++;
                  break;
               }

               if (var4 != 0) {
                  break;
               }
            }

            var20 = new ma.e(var14, var10, var11, var8.bitmap_left(), var8.bitmap_top());
         } catch (Throwable var18) {
            if (var4 == 0 && var6 != null) {
               try {
                  var6.close();
               } catch (Throwable var17) {
                  var18.addSuppressed(var17);
               }
            }

            throw var18;
         }

         MemoryStack var21 = var6;
         if (var4 == 0) {
            if (var6 == null) {
               return var20;
            }

            var21 = var6;
         }

         var21.close();
         return var20;
      }

      MemoryStack var22 = var6;
      if (var4 == 0) {
         if (var6 == null) {
            return var19;
         }

         var22 = var6;
      }

      var22.close();
      return var19;
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   static ma.a V(String var0, ri.j var1, float var2, int var3) {
      int var36 = 0;
      int var4 = gw.v;
      Object var10000 = var1;
      label112:
      if (var4 != 0) {
         float var7;
         ArrayList var10;
         ArrayList var11;
         int var12;
         int var13;
         int var16;
         label110: {
            int var14;
            int var15;
            try {
               ma.q var5 = (ma.q)var10000;
               int var6 = Math.max(64, Math.round(var5.size * var2 * 4.0F) * 16);
               var7 = var6 / 64.0F / var5.size;
               float var8 = var5.shiftX * var7;
               int var9 = Math.round((7.0F + var5.shiftY) * var7);
               var10 = new ArrayList();
               var11 = new ArrayList();
               var12 = Integer.MAX_VALUE;
               var13 = Integer.MAX_VALUE;
               var14 = Integer.MIN_VALUE;
               var15 = Integer.MIN_VALUE;
               var16 = 0;

               label99: {
                  while (var16 < var0.length()) {
                     int var17 = var0.codePointAt(var16);
                     var16 += Character.charCount(var17);
                     float var18 = (float)Math.floor(var8);
                     var36 = 3;
                     if (var4 != 0) {
                        break label99;
                     }

                     int var19 = Math.min(3, (int)((var8 - var18) * 4.0F));
                     ma.e var20 = x(var5, var6, var17, var19);
                     if (var4 == 0) {
                        label92:
                        if (var20.width > 0) {
                           int var37 = var20.height;
                           if (var4 == 0) {
                              if (var20.height <= 0) {
                                 break label92;
                              }

                              var37 = (int)var18 + var20.left;
                           }

                           int var21 = var37;
                           int var22 = var9 - var20.top;
                           var10.add(var20);
                           var11.add(new int[]{var21, var22});
                           var12 = Math.min(var12, var21);
                           var13 = Math.min(var13, var22);
                           var14 = Math.max(var14, var21 + var20.width);
                           var15 = Math.max(var15, var22 + var20.height);
                        }

                        var8 += W(var5, var17) * var7;
                     }

                     if (var4 != 0) {
                        break;
                     }
                  }

                  var36 = (var10.isEmpty() ? 1 : 0);
               }

               if (var4 != 0) {
                  break label110;
               }

               if (var36 != 0) {
                  return null;
               }
            } catch (RuntimeException var29) {
               B(a(23115, 29868), var29);
               return null;
            }

            try {
               var16 = var14 - var12 + var3 * 2;
               var36 = var15 - var13 + var3 * 2;
            } catch (RuntimeException var26) {
               B(a(23115, 29868), var26);
               return null;
            }
         }

         try {
            int var30 = var36;
            int[] var31 = new int[var16 * var30];
            int var32 = 0;

            label77:
            while (true) {
               int var38 = var32;

               label75:
               while (var38 < var10.size()) {
                  ma.e var33 = (ma.e)var10.get(var32);
                  int var34 = ((int[])var11.get(var32))[0] - var12 + var3;
                  int var35 = ((int[])var11.get(var32))[1] - var13 + var3;
                  int var23 = 0;

                  while (var23 < var33.height) {
                     var38 = 0;
                     if (var4 != 0) {
                        continue label75;
                     }

                     int var24 = 0;

                     while (true) {
                        if (var24 < var33.width) {
                           int var25 = (var35 + var23) * var16 + var34 + var24;
                           var31[var25] = Math.max(var31[var25], var33.coverage[var23 * var33.width + var24]);
                           if (var4 != 0) {
                              break;
                           }

                           var24++;
                           if (var4 == 0) {
                              continue;
                           }
                        }

                        var23++;
                        break;
                     }

                     if (var4 != 0) {
                        break;
                     }
                  }

                  var32++;
                  if (var4 != 0) {
                     return new ma.a(var31, var16, var30, (var12 - var3) / var7, (var13 - var3) / var7, var7);
                  }
                  continue label77;
               }

               return new ma.a(var31, var16, var30, (var12 - var3) / var7, (var13 - var3) / var7, var7);
            }
         } catch (RuntimeException var28) {
            B(a(23115, 29868), var28);
            return null;
         }
      } else {
         if (!a(var1, var0)) {
            return null;
         }

         try {
            var10000 = f.get(var1);
            break label112;
         } catch (RuntimeException var27) {
            B(a(23115, 29868), var27);
            return null;
         }
      }
   }

   public static int[] M(int[] var0, int var1, int var2, int var3, float var4) {
      return g(var0, var1, var2, var3, var4, false);
   }

   public static int[] g(int[] var0, int var1, int var2, int var3, float var4, boolean var5) {
      int var7 = var1 + var3 * 2;
      int var6 = gw.v;
      int var8 = var2 + var3 * 2;
      int[] var9 = new int[var7 * var8];
      int var10 = (int)Math.ceil(var4 + 0.5F);
      float[] var11 = new float[(var10 * 2 + 1) * (var10 * 2 + 1)];
      int var12 = -var10;

      int var10000;
      while (true) {
         if (var12 <= var10) {
            var10000 = var10;
            if (var6 != 0) {
               break;
            }

            int var13 = -var10;

            label138: {
               while (var13 <= var10) {
                  if (var6 != 0) {
                     break label138;
                  }

                  var11[(var12 + var10) * (var10 * 2 + 1) + var13 + var10] = var5
                     ? (float)Math.pow(Math.clamp(1.0 - Math.sqrt(var13 * var13 + var12 * var12) / (var4 + 0.5), 0.0, 1.0), 1.1)
                     : Math.clamp(var4 + 0.5F - (float)Math.sqrt(var13 * var13 + var12 * var12), 0.0F, 1.0F);
                  var13++;
                  if (var6 != 0) {
                     break;
                  }
               }

               var12++;
            }

            if (var6 == 0) {
               continue;
            }
         }

         var10000 = 0;
         break;
      }

      var12 = var10000;

      while (var12 < var8) {
         int var23 = 0;

         while (true) {
            if (var23 < var7) {
               int var14 = var23 - var3;
               int var15 = var12 - var3;
               if (var6 != 0) {
                  break;
               }

               float var24 = 0.0F;

               float var16;
               label114:
               while (true) {
                  var16 = var24;
                  int var17 = -var10;

                  while (true) {
                     var10000 = var17;

                     label109: {
                        label108:
                        while (true) {
                           if (var10000 > var10) {
                              break label114;
                           }

                           var24 = var16;
                           if (var6 != 0) {
                              continue label114;
                           }

                           float var29;
                           var10000 = (var29 = var16 - 255.0F) == 0.0F ? 0 : (var29 < 0.0F ? -1 : 1);
                           if (var6 == 0) {
                              if (var10000 >= 0) {
                                 break label114;
                              }

                              var10000 = var15 + var17;
                           }

                           int var18 = var10000;
                           if (var6 != 0) {
                              break label109;
                           }

                           if (var18 < 0) {
                              break;
                           }

                           var10000 = var18;
                           if (var6 == 0) {
                              if (var18 >= var2) {
                                 break;
                              }

                              var10000 = -var10;
                           }

                           int var19 = var10000;

                           while (true) {
                              if (var19 > var10) {
                                 break label108;
                              }

                              var10000 = var14 + var19;
                              if (var6 != 0) {
                                 break;
                              }

                              int var20 = var10000;
                              label103:
                              if (var6 == 0) {
                                 label101:
                                 if (var20 >= 0) {
                                    var10000 = var20;
                                    if (var6 == 0) {
                                       if (var20 >= var1) {
                                          break label101;
                                       }

                                       var10000 = var0[var18 * var1 + var20];
                                    }

                                    float var21 = var10000 * var11[(var17 + var10) * (var10 * 2 + 1) + var19 + var10];
                                    if (var6 != 0) {
                                       break label103;
                                    }

                                    if (var21 > var16) {
                                       var16 = var21;
                                    }
                                 }

                                 var19++;
                              }

                              if (var6 != 0) {
                                 break label108;
                              }
                           }
                        }

                        var17++;
                     }

                     if (var6 != 0) {
                        break label114;
                     }
                  }
               }

               var9[var12 * var7 + var23] = Math.round(var16);
               var23++;
               if (var6 == 0) {
                  continue;
               }
            }

            var12++;
            break;
         }

         if (var6 != 0) {
            break;
         }
      }

      return var9;
   }

   private static int[] w(int var0, int var1) {
      int var5;
      label37: {
         int var10001;
         label38: {
            int var2 = gw.v;
            var5 = (j.isEmpty() ? 1 : 0);
            if (var2 == 0) {
               if (var5 != 0) {
                  V();
               }

               var5 = c;
               var10001 = var0;
               if (var2 != 0) {
                  break label38;
               }

               var5 = c + var0;
            }

            if (var5 > 512) {
               K = K + R;
               c = 0;
               R = 0;
            }

            var5 = K;
            if (var2 != 0) {
               break label37;
            }

            var5 = K + var1;
            var10001 = 512;
         }

         if (var5 > var10001) {
            if (j.size() >= 6) {
               return null;
            }

            V();
         }

         var5 = 3;
      }

      int[] var6 = new int[var5];
      var6[0] = j.size() - 1;
      var6[1] = c;
      var6[2] = K;
      int[] var3 = var6;
      c += var0;
      R = Math.max(R, var1);
      return var3;
   }

   private static void V() {
      GpuDevice var0 = RenderSystem.getDevice();
      GpuTexture var1 = var0.createTexture(() -> "Larp ClickGUI text " + j.size(), 5, GpuFormat.RGBA8_UNORM, 512, 512, 1, 1);
      j.add(var1);
      b.add(var0.createTextureView(var1));
      R = 0;
      K = 0;
      c = 0;
      gw.a(a(23111, 1557), a(23108, -5605), j.size());
   }

   private static void Z() {
      L = false;
      k.clear();
      int var0 = j.size();
      w();
      gw.C(a(23116, 592), a(23134, 7454), var0);
   }

   private static void w() {
      e.addAll(b);
      C.addAll(j);
      b.clear();
      j.clear();
      R = 0;
      K = 0;
      c = 0;
   }

   public static void I() {
      label16: {
         int var0 = gw.v;
         List var10000 = e;
         if (var0 == 0) {
            if (!e.isEmpty()) {
               break label16;
            }

            var10000 = C;
         }

         if (var10000.isEmpty()) {
            return;
         }
      }

      n();
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   private static void n() {
      int var10000 = gw.v;
      Iterator var1 = e.iterator();
      int var0 = var10000;

      label35:
      while (true) {
         if (var1.hasNext()) {
            GpuTextureView var5 = (GpuTextureView)var1.next();
            if (var0 == 0) {
               GpuTextureView var2 = var5;
               var2.close();
               if (var0 == 0) {
                  continue;
               }

               var1 = C.iterator();
            } else {
               GpuTexture var3 = (GpuTexture)var5;
               if (var0 != 0) {
                  return;
               }

               var3.close();
               if (var0 != 0) {
                  break;
               }
            }
         } else {
            var1 = C.iterator();
         }

         while (true) {
            if (!var1.hasNext()) {
               break label35;
            }

            GpuTexture var4 = (GpuTexture)var1.next();
            if (var0 != 0) {
               return;
            }

            var4.close();
            if (var0 != 0) {
               break label35;
            }
         }
      }

      gw.a(a(23116, 592), a(23117, -17588), C.size());
      e.clear();
      C.clear();
   }

   private static boolean o() {
      int var0 = gw.v;
      int var10000 = d;
      if (var0 == 0) {
         if (d != me.Z()) {
            L();
            d = me.Z();
            p = false;

            try {
               m();
            } catch (RuntimeException | IOException var2) {
               B(a(23118, 32258), var2);
            }
         }

         var10000 = (p ? 1 : 0);
      }

      if (var0 == 0) {
         if (var10000 != 0) {
            return false;
         }

         var10000 = (f.isEmpty() ? 1 : 0);
      }

      return (boolean)(var0 != 0 ? (var10000 != 0) : var10000 == 0);
   }

   private static void m() throws IOException {
      java.lang.String var32 = null;
      int var10000 = gw.v;
      ResourceManager var1 = Minecraft.getInstance().getResourceManager();
      MemoryStack var2 = MemoryStack.stackPush();
      int var0 = var10000;

      label141: {
         try {
            PointerBuffer var3 = var2.mallocPointer(1);
            if (var0 != 0) {
               break label141;
            }

            K(FreeType.FT_Init_FreeType(var3), a(23129, 10764));
            u = var3.get(0);
         } catch (Throwable var24) {
            if (var0 == 0 && var2 != null) {
               try {
                  var2.close();
               } catch (Throwable var20) {
                  var24.addSuppressed(var20);
               }
            }

            throw var24;
         }

         if (var2 != null) {
            var2.close();
         }
      }

      HashMap var25 = new HashMap();
      ri.j[] var26 = ri.j.values();
      int var4 = var26.length;
      int var5 = 0;

      while (true) {
         if (var5 < var4) {
            label145: {
               ri.j var6 = var26[var5];
               ri.j var31 = var6;
               if (var0 == 0) {
                  var32 = var6.name();
                  if (var0 != 0) {
                     break;
                  }

                  if (!var32.startsWith(a(23128, 4816))) {
                     break label145;
                  }

                  var31 = var6;
               }

               String var7 = var31.name().toLowerCase(Locale.ROOT);
               Resource var8 = var1.getResourceOrThrow(Identifier.fromNamespaceAndPath(a(23113, 13874), "font/" + var7 + ".json"));
               InputStreamReader var10 = new InputStreamReader(var8.open(), StandardCharsets.UTF_8);

               JsonObject var9;
               try {
                  var9 = JsonParser.parseReader(var10).getAsJsonObject().getAsJsonArray(a(23106, 28525)).get(0).getAsJsonObject();
               } catch (Throwable var21) {
                  try {
                     var10.close();
                  } catch (Throwable var19) {
                     var21.addSuppressed(var19);
                  }

                  throw var21;
               }

               FT_Face var11;
               var10.close();
               Identifier var27 = Identifier.parse(var9.get(a(23104, 24211)).getAsString());
               var11 = (FT_Face)var25.get(var27.toString());
               label126:
               if (var11 == null) {
                  InputStream var13 = var1.getResourceOrThrow(var27.withPrefix(a(23135, -29897))).open();

                  byte[] var12;
                  label123: {
                     try {
                        var12 = var13.readAllBytes();
                        if (var0 != 0) {
                           break label123;
                        }
                     } catch (Throwable var23) {
                        if (var0 == 0 && var13 != null) {
                           try {
                              var13.close();
                           } catch (Throwable var18) {
                              var23.addSuppressed(var18);
                           }
                        }

                        throw var23;
                     }

                     if (var13 != null) {
                        var13.close();
                     }
                  }

                  ByteBuffer var29 = MemoryUtil.memAlloc(var12.length).put(var12).flip();
                  G.add(var29);
                  MemoryStack var14 = MemoryStack.stackPush();

                  try {
                     PointerBuffer var15 = var14.mallocPointer(1);
                     K(FreeType.FT_New_Memory_Face(u, var29, 0L, var15), "face " + var27);
                     FT_Face var33 = FT_Face.create(var15.get(0));
                     if (var0 != 0) {
                        break label126;
                     }

                     var11 = var33;
                  } catch (Throwable var22) {
                     if (var0 == 0 && var14 != null) {
                        try {
                           var14.close();
                        } catch (Throwable var17) {
                           var22.addSuppressed(var17);
                        }
                     }

                     throw var22;
                  }

                  if (var14 != null) {
                     var14.close();
                  }

                  var25.put(var27.toString(), var11);
               }

               JsonArray var28 = var9.getAsJsonArray(a(23107, -14046));
               int var30 = f.size();
               f.put(
                  var6,
                  new ma.q(
                     var30,
                     var11,
                     var9.get(a(23109, 29533)).getAsFloat(),
                     var28 == null ? 0.0F : var28.get(0).getAsFloat(),
                     var28 == null ? 0.0F : var28.get(1).getAsFloat(),
                     var11.units_per_EM()
                  )
               );
            }

            var5++;
            if (var0 == 0) {
               continue;
            }
         }

         var32 = a(23116, 592);
         break;
      }

      gw.C(var32, a(23130, 2390), f.size(), var25.size());
   }

   private static void K(int var0, String var1) {
      if (var0 != 0) {
         throw new IllegalStateException("FreeType " + var1 + " failed with error " + var0);
      }
   }

   private static void B(String var0, Exception var1) {
      p = true;
      gw.F(a(23116, 592), var0, var1);
      L();
   }

   public static void U() {
      L();
      n();
   }

   private static void L() {
      w();
      k.clear();
      int var10000 = gw.v;
      H.clear();
      T.clear();
      J.clear();
      HashSet var1 = new HashSet();
      int var0 = var10000;
      Iterator var2 = f.values().iterator();

      label50: {
         label54: {
            while (true) {
               if (var2.hasNext()) {
                  ma.q var3 = (ma.q)var2.next();
                  if (var0 != 0) {
                     break;
                  }

                  if (var0 == 0 && var1.add(var3.face.address())) {
                     FreeType.FT_Done_Face(var3.face);
                  }

                  if (var0 == 0) {
                     continue;
                  }
               }

               f.clear();
               if (var0 != 0) {
                  break label54;
               }
               break;
            }

            if (u == 0L) {
               break label50;
            }

            FreeType.FT_Done_FreeType(u);
         }

         u = 0L;
      }

      var2 = G.iterator();

      while (true) {
         if (var2.hasNext()) {
            ByteBuffer var5 = (ByteBuffer)var2.next();
            if (var0 != 0) {
               break;
            }

            MemoryUtil.memFree(var5);
            if (var0 == 0) {
               continue;
            }
         }

         G.clear();
         break;
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   record a(int[] alpha, int width, int height, float originX, float originY, float perUnit) {
   }

   private record e(int[] coverage, int width, int height, int left, int top) {
   }

   private record j(TextureSetup textureSetup, List<float[]> quads, int color, ScreenRectangle scissorArea, ScreenRectangle bounds)
      implements GuiElementRenderState {
      public RenderPipeline pipeline() {
         return RenderPipelines.GUI_TEXTURED;
      }

      public void buildVertices(VertexConsumer var1) {
         int var10000 = gw.v;
         Iterator var3 = this.quads.iterator();
         int var2 = var10000;

         while (var3.hasNext()) {
            float[] var4 = (float[])var3.next();
            var1.addVertex(var4[0], var4[1], 0.0F).setUv(var4[8], var4[9]).setColor(this.color);
            var1.addVertex(var4[2], var4[3], 0.0F).setUv(var4[8], var4[11]).setColor(this.color);
            var1.addVertex(var4[4], var4[5], 0.0F).setUv(var4[10], var4[11]).setColor(this.color);
            var1.addVertex(var4[6], var4[7], 0.0F).setUv(var4[10], var4[9]).setColor(this.color);
            if (var2 != 0) {
               break;
            }
         }
      }
   }

   private record k(int page, int u, int v, int width, int height, int left, int top) {
      boolean empty() {
         int var1 = gw.v;
         int var10000 = this.width;
         if (var1 == 0) {
            if (this.width != 0) {
               if (var1 != 0) {
                  return (boolean)(this.height != 0);
               }

               if (this.height != 0) {
                  return false;
               }
            }

            var10000 = 1;
         }

         return (boolean)(var10000 != 0);
      }
   }

   private record q(int index, FT_Face face, float size, float shiftX, float shiftY, int unitsPerEm) {
   }

   private record t(Map<Integer, List<float[]>> quads, boolean upright) {
      void emit(GuiGraphicsExtractor var1, int var2) {
      float var18 = 0;
         int var3 = gw.v;
         GpuSampler var4 = RenderSystem.getSamplerCache().getClampToEdge(this.upright ? FilterMode.NEAREST : FilterMode.LINEAR);

         for (Entry var6 : this.quads.entrySet()) {
            float var7 = Float.MAX_VALUE;
            float var8 = Float.MAX_VALUE;
            float var9 = -Float.MAX_VALUE;
            float var10 = -Float.MAX_VALUE;
            Object var10000 = var6.getValue();

            label50:
            while (true) {
               Iterator var11 = ((List)var10000).iterator();

               label47:
               while (var11.hasNext()) {
                  var10000 = (float[])var11.next();
                  if (var3 != 0) {
                     continue label50;
                  }

                  Object var12 = var10000;
                  int var13 = 0;

                  while (true) {
                     if (var13 < 4) {
                        var18 = var7;
                        if (var3 != 0) {
                           break label50;
                        }

                        var7 = Math.min(var7, (float)((Object[])var12)[var13 * 2]);
                        var9 = Math.max(var9, (float)((Object[])var12)[var13 * 2]);
                        var8 = Math.min(var8, (float)((Object[])var12)[var13 * 2 + 1]);
                        var10 = Math.max(var10, (float)((Object[])var12)[var13 * 2 + 1]);
                        var13++;
                        if (var3 == 0) {
                           continue;
                        }
                     }

                     if (var3 != 0) {
                        break label47;
                     }
                     break;
                  }
               }

               var18 = var7;
               break;
            }

            int var15 = (int)Math.floor(var18);
            int var16 = (int)Math.floor(var8);
            ScreenRectangle var17 = new ScreenRectangle(var15, var16, (int)Math.ceil(var9) - var15 + 1, (int)Math.ceil(var10) - var16 + 1);
            ScreenRectangle var14 = com.larpclient.MinecraftPrivateAccess.scissorPeek(var1);
            com.larpclient.MinecraftPrivateAccess.guiRenderState(var1)
               .addGuiElement(
                  new ma.j(
                     TextureSetup.singleTexture(ma.b.get((Integer)var6.getKey()), var4),
                     List.copyOf((Collection<? extends float[]>)var6.getValue()),
                     var2,
                     var14,
                     var14 == null ? var17 : var14.intersection(var17)
                  )
               );
            if (var3 != 0) {
               break;
            }
         }
      }
   }

   // Optional native API unavailable in the keyless compile classpath.
   public static class FT_Bitmap { public static <T> T buffer(Object... args) {return null;}
public static <T> T get(Object... args) {return null;}
public static <T> T getAsJsonArray(Object... args) {return null;}
public static <T> T pitch(Object... args) {return null;}
public static <T> T rows(Object... args) {return null;}
public static <T> T width(Object... args) {return null;}
 }

   // Optional native API unavailable in the keyless compile classpath.
   public static class FT_Face { public static <T> T add(Object... args) {return null;}
public static <T> T addSuppressed(Object... args) {return null;}
public static <T> T address(Object... args) {return null;}
public static FT_Face create(Object... args) {return new FT_Face();}
public static <T> T get(Object... args) {return null;}
public static <T> T glyph(Object... args) {return null;}
public static <T> T hasNext(Object... args) {return null;}
public static <T> T next(Object... args) {return null;}
public static <T> T units_per_EM(Object... args) {return null;}
 }

   // Optional native API unavailable in the keyless compile classpath.
   public static class FT_GlyphSlot { public static <T> T bitmap(Object... args) {return null;}
public static <T> T bitmap_left(Object... args) {return null;}
public static <T> T bitmap_top(Object... args) {return null;}
public static <T> T emit(Object... args) {return null;}
public static <T> T get(Object... args) {return null;}
public static <T> T m00(Object... args) {return null;}
public static <T> T m01(Object... args) {return null;}
public static <T> T m10(Object... args) {return null;}
public static <T> T m11(Object... args) {return null;}
public static <T> T m20(Object... args) {return null;}
public static <T> T m21(Object... args) {return null;}
public static <T> T open(Object... args) {return null;}
 }

   // Optional native API unavailable in the keyless compile classpath.
   public static class FT_Vector { public static <T> T close(Object... args) {return null;}
public static FT_Vector malloc(Object... args) {return new FT_Vector();}
public static <T> T mallocCLong(Object... args) {return null;}
 }

   // Optional native API unavailable in the keyless compile classpath.
   public static class FreeType { public static <T> T FT_Done_Face(Object... args) {return null;}
public static <T> T FT_Done_FreeType(Object... args) {return null;}
public static <T> T FT_Get_Advance(Object... args) {return null;}
public static <T> T FT_Get_Char_Index(Object... args) {return null;}
public static <T> T FT_Init_FreeType(Object... args) {return null;}
public static <T> T FT_Load_Glyph(Object... args) {return null;}
public static <T> T FT_New_Memory_Face(Object... args) {return null;}
public static <T> T FT_Render_Glyph(Object... args) {return null;}
public static <T> T FT_Set_Char_Size(Object... args) {return null;}
public static <T> T FT_Set_Transform(Object... args) {return null;}
 }
}
