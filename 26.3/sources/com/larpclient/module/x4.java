package com.larpclient.module;

import com.larpclient.gb;
import com.larpclient.gw;
import com.larpclient.kz;
import com.larpclient.mz;
import com.larpclient.qo;
import com.larpclient.s8;
import com.larpclient.sh;
import com.larpclient.sk;
import com.mojang.blaze3d.Blaze3D;
import com.mojang.blaze3d.platform.NativeImage;
import com.mojang.blaze3d.platform.NativeImage.Format;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.IntBuffer;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Stream;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.resources.Identifier;
import org.lwjgl.stb.STBImage;
import org.lwjgl.system.MemoryStack;
import org.lwjgl.system.MemoryUtil;

public final class x4 extends Module {
   public static final String f = "config/larp-client/backgrounds";
   public static final String m = "None";
   private static final long I = 67108864L;
   private static final long g = 40000000L;
   private static final long r = 30000000000L;
   private static final int j = 8192;
   private static final int o = 256;
   private static x4 q;
   private static  ExecutorService T;
   private final i P = this.addSetting(new i(b(30536, 22126), b(30566, -3382), b(30571, 3822), b(30580, -21468)) {
      @Override
      public boolean isSearchable() {
         return true;
      }

      @Override
      public boolean acceptsValue(String var1) {
         boolean var2 = wm.h;
         boolean var10000 = super.acceptsValue(var1);
         if (!var2) {
            if (!var10000) {
               var10000 = x4.e(var1);
               if (var2) {
                  return var10000;
               }

               if (!var10000) {
                  return false;
               }
            }

            var10000 = true;
         }

         return var10000;
      }

      @Override
      public void setValue(String var1) {
         boolean var2 = wm.h;
         var var10000 = this;
         if (!var2) {
            if (!this.e().contains(var1) && x4.e(var1)) {
               ArrayList var3 = new ArrayList<>(this.e());
               var3.add(var1);
               this.G(var3);
            }

            var10000 = this;
         }

         var10000.setValue(var1);
      }
   });
   private final i B = this.addSetting(new i(b(30528, 31585), b(30542, -15881), b(30533, 14223), b(30532, 29560), b(30550, 22223), b(30539, -19274)));
   private final z V = this.addSetting(new z(b(30549, 12330), b(30538, -25469), 25.0, 0.0, 80.0, 1.0));
   private final i J = this.addSetting(new i(b(30554, 22825), b(30567, 15372), b(30556, 13172), b(30548, 12913), b(30546, 1149)));
   private final com.larpclient.module.q y = this.addSetting(new com.larpclient.module.q(b(30565, 24863), b(30572, 18323), false));
   private final AtomicLong d = new AtomicLong();
   private final sk i = new sk(0.0);
   private Identifier N;
   private int v;
   private int Y;
   private String t = "";
   private String O = "";
   private long n;
   private long a;
   private boolean S;
   private boolean w;
   private volatile String G = b(30569, -18521);
   private static  String[] b;
   private static  String[] c;

   public x4() {
      super(b(30561, 2705), b(30570, -17945), Category.VISUALS, -1);
      q = this;
      this.P.h(var1 -> {
         this.n = 0L;
         this.w = false;
         this.t = "";
      });
   }

   public static x4 u() {
      return q;
   }

   @Override
   public String getStatus() {
      return this.G;
   }

   private static Path J() {
      return getMc().gameDirectory.toPath().resolve(b(30558, 682));
   }

   public static boolean X(GuiGraphicsExtractor var0, int var1, int var2, double var3) {
      boolean var5 = wm.h;
      x4 var10000 = q;
      if (!var5) {
         if (q == null) {
            return false;
         }

         var10000 = q;
      }

      boolean var6 = var10000.u(var0, var1, var2, var3);
      return var5 ? var6 : var6;
   }

   public static boolean f() {
      boolean var0 = wm.h;
      Object var10000 = q;
      if (!var0) {
         if (q == null) {
            return false;
         }

         var10000 = q.y.getValue();
      }

      boolean var1 = (Boolean)var10000;
      return var0 ? var1 : var1;
   }

   private boolean u(GuiGraphicsExtractor var1, int var2, int var3, double var4) {
      com.larpclient.module.x4 var29 = null;
      com.larpclient.module.x4 var22 = null;
      boolean var6 = wm.h;
      Object var10000 = this;
      if (!var6) {
         if (!this.isOperational()) {
            x4 var30 = this;
            if (!var6) {
               if (this.N == null) {
                  boolean var31 = this.t.isEmpty();
                  if (var6) {
                     return var31;
                  }

                  if (var31) {
                     return false;
                  }
               }

               var30 = this;
            }

            var30.v(b(30552, 3499));
            return false;
         }

         var10000 = this;
      }

      if (!var6) {
         if (!((x4)var10000).S) {
            this.S = true;
            this.l();
         }

         var10000 = this.P.getValue();
      }

      String var7 = (String)var10000;
      int var21 = (var7.equals(b(30580, -21468)) ? 1 : 0);
      if (!var6) {
         if (var21 != 0) {
            label119: {
               label118: {
                  x4 var28 = this;
                  if (!var6) {
                     if (this.N == null) {
                        var29 = this;
                        if (var6) {
                           break label119;
                        }

                        if (this.t.isEmpty()) {
                           break label118;
                        }
                     }

                     var28 = this;
                  }

                  var28.v(b(30535, 19918));
               }

               var29 = this;
            }

            var29.G = b(30531, 1340);
            return false;
         }

         var21 = (this.w ? 1 : 0);
      }

      label192: {
         label193: {
            label194: {
               if (!var6) {
                  if (var21 == 0) {
                     var21 = (var7.equals(this.t) ? 1 : 0);
                     if (var6) {
                        break label193;
                     }

                     if (var21 != 0) {
                        break label194;
                     }
                  }

                  long var32;
                  var21 = (var32 = System.nanoTime() - this.n) == 0L ? 0 : (var32 < 0L ? -1 : 1);
               }

               if (var6) {
                  break label193;
               }

               if (var21 >= 0) {
                  this.Y(var7);
               }
            }

            var22 = this;
            if (var6) {
               break label192;
            }

            var21 = (this.J.b(b(30548, 12913)) ? 1 : 0);
         }

         if (var21 != 0) {
            boolean var23 = getMc().gui.screen() instanceof com.larpclient.c;
            if (var6) {
               return var23;
            }

            if (!var23) {
               return false;
            }
         }

         var22 = this;
      }

      if (var22.N != null) {
         if (var6) {
            return (boolean)(var2 != 0);
         }

         if (var2 > 0) {
            if (var6) {
               return (boolean)(var3 != 0);
            }

            if (var3 > 0) {
               kz var8 = mz.c();
               double var9 = (var8.a ? this.i.L(1.0, 260) : 1.0) * Math.clamp(var4, 0.0, 1.0);
               double var33;
               var21 = (var33 = var9 - 0.001) == 0.0 ? 0 : (var33 < 0.0 ? -1 : 1);
               if (!var6) {
                  if (var21 <= 0) {
                     return true;
                  }

                  var21 = gb.n(-1, var9);
               }

               int var11 = var21;

               try {
                  label200: {
                     String var12 = this.B.getValue();
                     byte var13 = -1;
                     var21 = var12.hashCode();
                     label129:
                     if (!var6) {
                        switch (var21) {
                           case -217219355:
                              var21 = (var12.equals(b(30575, 7868)) ? 1 : 0);
                              if (var6) {
                                 break label129;
                              }

                              if (var21 == 0) {
                                 break;
                              }

                              var13 = 0;
                              if (!var6) {
                                 break;
                              }
                           case 70641:
                              var21 = (var12.equals(b(30550, 22223)) ? 1 : 0);
                              if (var6) {
                                 break label129;
                              }

                              if (var21 != 0) {
                                 var13 = 1;
                              }
                        }

                        var21 = var13;
                     }

                     if (!var6) {
                        switch (var21) {
                           case 0:
                              var1.blit(RenderPipelines.GUI_TEXTURED, this.N, 0, 0, 0.0F, 0.0F, var2, var3, this.v, this.Y, this.v, this.Y, var11);
                              if (!var6) {
                                 break label200;
                              }
                           case 1:
                              double var14 = Math.min((double)var2 / this.v, (double)var3 / this.Y);
                              int var16 = Math.max(1, (int)Math.round(this.v * var14));
                              int var17 = Math.max(1, (int)Math.round(this.Y * var14));
                              var1.blit(
                                 RenderPipelines.GUI_TEXTURED,
                                 this.N,
                                 (var2 - var16) / 2,
                                 (var3 - var17) / 2,
                                 0.0F,
                                 0.0F,
                                 var16,
                                 var17,
                                 this.v,
                                 this.Y,
                                 this.v,
                                 this.Y,
                                 var11
                              );
                              if (!var6) {
                                 break label200;
                              }
                           default:
                              var21 = var2;
                        }
                     }

                     s8 var20 = s8.cover(var21, var3, this.v, this.Y, 1.0, 0.0, 0.0);
                     var1.blit(
                        RenderPipelines.GUI_TEXTURED, this.N, 0, 0, var20.u(), var20.v(), var2, var3, var20.width(), var20.height(), this.v, this.Y, var11
                     );
                  }
               } catch (RuntimeException var18) {
                  gw.F(b(30530, -25512), b(30562, -23351), var18);
                  this.v(b(30545, -23997));
                  this.t = var7;
                  this.w = true;
                  this.n = Long.MAX_VALUE;
                  this.G = "Could not draw " + var7;
                  return false;
               }

               double var19 = this.V.getValue() / 100.0 * var9;
               double var34;
               var21 = (var34 = var19 - 0.001) == 0.0 ? 0 : (var34 < 0.0 ? -1 : 1);
               if (!var6) {
                  if (var21 > 0) {
                     qo.M(var1, 0, 0, var2, var3, gb.n(-16777216, var19));
                  }

                  var21 = 1;
               }

               return (boolean)(var21 != 0);
            }
         }
      }

      return false;
   }

   public void o() {
      Path var1 = J();
      T.execute(() -> {
         try {
            Files.createDirectories(var1);
            getMc().execute(() -> Blaze3D.openPath(var1));
         } catch (Exception var3) {
            this.G = b(30547, -668);
            gw.F(b(30563, -26145), b(30568, 2953), var3);
         }
      });
   }

   public void k() {
      boolean var1 = wm.h;
      x4 var10000 = this;
      if (!var1) {
         if (this.a != 0L && System.nanoTime() - this.a < 1000000000L) {
            return;
         }

         var10000 = this;
      }

      var10000.l();
   }

   public void l() {
      this.a = System.nanoTime();
      Path var1 = J();
      T.execute(
         () -> {
            boolean var2 = wm.h;

            try {
               Files.createDirectories(var1);
               Stream var4 = Files.list(var1);

               List var3;
               label34: {
                  try {
                     var3 = var4.filter(var0 -> Files.isRegularFile(var0))
                        .map(var0 -> var0.getFileName().toString())
                        .filter(x4::e)
                        .sorted(String.CASE_INSENSITIVE_ORDER)
                        .limit(256L)
                        .toList();
                     if (var2) {
                        break label34;
                     }
                  } catch (Throwable var8) {
                     if (!var2 && var4 != null) {
                        try {
                           var4.close();
                        } catch (Throwable var7) {
                           var8.addSuppressed(var7);
                        }
                     }

                     throw var8;
                  }

                  if (var4 != null) {
                     var4.close();
                  }
               }

               ArrayList var10 = new ArrayList();
               var10.add(b(30580, -21468));
               var10.addAll(var3);
               getMc().execute(() -> {
                  x4 var4x;
                  label24: {
                     boolean var10000 = wm.h;
                     this.P.G(var10);
                     boolean var2x = var10000;
                     String var3x = this.t;
                     if (!var2x) {
                        if (!this.t.equals(this.P.getValue())) {
                           return;
                        }

                        var4x = this;
                        if (var2x) {
                           break label24;
                        }

                        var3x = this.t;
                     }

                     if (var3x.equals(b(30580, -21468))) {
                        return;
                     }

                     this.t = "";
                     this.w = false;
                     var4x = this;
                  }

                  var4x.n = 0L;
               });
               gw.C(b(30530, -25512), b(30581, -21692), var3.size());
            } catch (Exception var9) {
               this.G = b(30560, 10340);
               gw.F(b(30530, -25512), b(30574, -17222), var9);
            }
         }
      );
   }

   private void Y(String var1) {
      java.nio.file.Path var19 = null;
      this.t = var1;
      this.w = false;
      long var2 = this.d.incrementAndGet();
      this.G = "Loading " + var1;
      Path var4 = J();
      T.execute(() -> {
         boolean var10000 = wm.h;
         List var6 = List.of();
         boolean var5 = var10000;

         try {
            label63: {
               Path var7 = var4.resolve(var1).normalize();
               var10000 = e(var1);
               if (!var5) {
                  if (!var10000) {
                     throw new IOException(b(30551, 23055));
                  }

                  var19 = var4;
                  if (var5) {
                     break label63;
                  }

                  var10000 = var4.normalize().equals(var7.getParent());
               }

               if (!var10000) {
                  throw new IOException(b(30551, 23055));
               }

               var19 = var7;
            }

            InputStream var9 = Files.newInputStream(var19);

            byte[] var8;
            label41: {
               try {
                  var8 = var9.readNBytes(67108865);
                  if (var5) {
                     break label41;
                  }
               } catch (Throwable var15) {
                  if (!var5 && var9 != null) {
                     try {
                        var9.close();
                     } catch (Throwable var14) {
                        var15.addSuppressed(var14);
                     }
                  }

                  throw var15;
               }

               if (var9 != null) {
                  var9.close();
               }
            }

            long var17 = System.nanoTime();
            var6 = sh.s(R(var8));
            List var11 = var6;
            long var12 = (System.nanoTime() - var17) / 1000000L;
            getMc().execute(() -> this.V(var2, var1, var11, var12));
         } catch (Exception | OutOfMemoryError var16) {
            sh.L(new ArrayList<>(var6));
            getMc().execute(() -> {
               if (var2 == this.d.get()) {
                  this.w = true;
                  this.n = System.nanoTime() + 30000000000L;
                  this.G = "Could not load " + var1 + ": " + var16.getMessage();
                  gw.b(b(30530, -25512), b(30544, -13054), var1, var16.toString());
               }
            });
         }
      });
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void V(long var1, String var3, List<NativeImage> var4, long var5) {
      String var24 = null;
      boolean var7 = wm.h;
      boolean var14 = false /* VF: Semaphore variable */;

      label112: {
         label113: {
            try {
               var14 = true;
               long var25;
               int var10000 = (var25 = var1 - this.d.get()) == 0L ? 0 : (var25 < 0L ? -1 : 1);
               if (!var7) {
                  if (var10000 != 0) {
                     var14 = false;
                     break label112;
                  }

                  var10000 = (this.isOperational() ? 1 : 0);
               }

               label105: {
                  if (!var7) {
                     if (!(var10000 != 0)) {
                        var14 = false;
                        break label112;
                     }

                     var24 = var3;
                     if (var7) {
                        break label105;
                     }

                     var10000 = (var3.equals(this.P.getValue()) ? 1 : 0);
                  }

                  if (!(var10000 != 0)) {
                     var14 = false;
                     break label112;
                  }

                  var24 = var4.getFirst();
               }

               NativeImage var8 = (NativeImage)var24;
               Identifier var9 = Identifier.fromNamespaceAndPath(b(30559, 11245), "menu-wallpaper/" + var1);
               sh var10 = new sh("Larp menu background " + var3, var4);
               getMc().getTextureManager().register(var9, var10);
               if (var7) {
                  var14 = false;
                  return;
               }

               this.X();
               this.N = var9;
               this.v = var8.getWidth();
               this.Y = var8.getHeight();
               if (!var3.equals(this.O)) {
                  this.i.r(0.0);
               }

               this.O = var3;
               this.G = var3 + " (" + this.v + "x" + this.Y + ")";
               gw.C(b(30530, -25512), b(30573, 4278), var3, this.v, this.Y, var4.size(), var5);
               var14 = false;
               break label113;
            } catch (RuntimeException var15) {
               this.w = true;
               this.n = System.nanoTime() + 30000000000L;
               this.G = "Could not upload " + var3;
               gw.F(b(30530, -25512), b(30582, -27373), var15);
               var14 = false;
            } finally {
               if (var14) {
                  sh.L(new ArrayList<>(var4));
               }
            }

            sh.L(new ArrayList<>(var4));
            return;
         }

         sh.L(new ArrayList<>(var4));
         return;
      }

      sh.L(new ArrayList<>(var4));
   }

   private void v(String var1) {
      this.d.incrementAndGet();
      boolean var2 = this.N != null;
      this.X();
      this.t = this.O = "";
      this.w = false;
      this.n = 0L;
      if (var2) {
         gw.C(b(30530, -25512), b(30557, 2287), var1);
      }
   }

   private void X() {
      boolean var1 = wm.h;
      x4 var10000 = this;
      if (!var1) {
         if (this.N != null) {
            getMc().getTextureManager().release(this.N);
         }

         this.N = null;
         var10000 = this;
      }

      var10000.v = this.Y = 0;
   }

   @Override
   public void onDisable() {
      this.v(b(30541, -31994));
      this.G = b(30555, 10068);
   }

   public static boolean e(String var0) {
      boolean var1;
      String var4;
      label87: {
         var1 = wm.h;
         var4 = var0;
         if (!var1) {
            if (var0 == null) {
               return false;
            }

            var4 = var0;
         }

         int var3 = var4.length();
         if (var1) {
            return (boolean)(var3 != 0);
         }

         if (var3 > 4) {
            int var6 = var0.length();
            if (var1) {
               return (boolean)(var6 != 0);
            }

            if (var6 <= 128) {
               boolean var7 = var0.contains("/");
               if (var1) {
                  return var7;
               }

               if (!var7) {
                  boolean var8 = var0.contains("\\");
                  if (var1) {
                     return var8;
                  }

                  if (!var8) {
                     boolean var9 = var0.startsWith(".");
                     if (var1) {
                        return var9;
                     }

                     if (!var9) {
                        var4 = var0;
                        if (var1) {
                           break label87;
                        }

                        if (!var0.codePoints().anyMatch(Character::isISOControl)) {
                           var4 = var0.toLowerCase(Locale.ROOT);
                           break label87;
                        }
                     }
                  }
               }
            }
         }

         return false;
      }

      String var2 = var4;
      boolean var5 = var2.endsWith(b(30564, -17569));
      if (!var1) {
         if (!var5) {
            boolean var10 = var2.endsWith(b(30583, 6019));
            if (var1) {
               return var10;
            }

            if (!var10) {
               boolean var11 = var2.endsWith(b(30534, 4306));
               if (var1) {
                  return var11;
               }

               if (!var11) {
                  return false;
               }
            }
         }

         var5 = true;
      }

      return var5;
   }

   public static x4.f h(byte[] var0) throws IOException {
      int var3 = 0;
      boolean var1;
      byte[] var10000;
      var1 = wm.h;
      var10000 = var0;
      label46:
      if (!var1) {
         if (var0.length >= 8) {
            var10000 = var0;
            if (var1) {
               break label46;
            }

            if (ByteBuffer.wrap(var0).getLong() == -8552249625308161526L) {
               return x4.f.M;
            }
         }

         var10000 = var0;
      }

      int var2 = var10000.length;
      if (!var1) {
         if (var2 < 3) {
            throw new IOException(b(30537, 4016));
         }

         var2 = var0[0] & 255;
      }

      label50: {
         if (!var1) {
            if (var2 != 255) {
               throw new IOException(b(30537, 4016));
            }

            var3 = var0[1];
            if (var1) {
               break label50;
            }

            var2 = var3 & 0xFF;
         }

         if (var2 != 216) {
            throw new IOException(b(30537, 4016));
         }

         var3 = var0[2] & 255;
      }

      if (var3 == 255) {
         return x4.f.O;
      } else {
         throw new IOException(b(30537, 4016));
      }
   }

   public static void i(long var0, long var2, long var4) throws IOException {
      boolean var6 = wm.h;
      long var10000 = var0;
      if (!var6) {
         if (var0 > 67108864L) {
            throw new IOException(b(30540, 32076));
         }

         var10000 = var2;
      }

      if (!var6) {
         if (var10000 < 1L) {
            throw new IOException(b(30553, -18367));
         }

         var10000 = var4;
      }

      if (!var6) {
         if (var10000 < 1L) {
            throw new IOException(b(30553, -18367));
         }

         var10000 = var2;
      }

      label52: {
         long var10001 = 8192L;
         if (!var6) {
            if (var10000 > 8192L) {
               throw new IOException(b(30553, -18367));
            }

            var10000 = var4;
            if (var6) {
               break label52;
            }

            var10001 = 8192L;
         }

         if (var10000 > var10001) {
            throw new IOException(b(30553, -18367));
         }

         var10000 = var2 * var4;
      }

      if (var10000 > 40000000L) {
         throw new IOException(b(30553, -18367));
      }
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static NativeImage R(byte[] var0) throws IOException {
      java.nio.ByteBuffer var39 = null;
      boolean var1 = wm.h;
      byte[] var10000 = var0;
      if (!var1) {
         if (var0.length > 67108864L) {
            throw new IOException(b(30543, -22546));
         }

         var10000 = var0;
      }

      x4.f var2 = h(var10000);
      ByteBuffer var3 = MemoryUtil.memAlloc(var0.length);
      boolean var19 = false /* VF: Semaphore variable */;

      NativeImage var12;
      label207: {
         NativeImage var29;
         label191: {
            try {
               label199: {
                  var19 = true;
                  MemoryStack var4 = MemoryStack.stackPush();

                  label187: {
                     try {
                        var3.put(var0).flip();
                        IntBuffer var5 = var4.mallocInt(1);
                        IntBuffer var6 = var4.mallocInt(1);
                        IntBuffer var7 = var4.mallocInt(1);
                        if (!var1) {
                           if (!STBImage.stbi_info_from_memory(var3, var5, var6, var7)) {
                              throw new IOException("Unreadable image: " + STBImage.stbi_failure_reason());
                           }

                           i(var0.length, var5.get(0), var6.get(0));
                        }

                        if (var2 == x4.f.M) {
                           var29 = NativeImage.read(new ByteArrayInputStream(var0));
                           if (var1) {
                              var19 = false;
                              return var29;
                           }
                           break label187;
                        }

                        ByteBuffer var8 = STBImage.stbi_load_from_memory(var3, var5, var6, var7, 4);
                        if (var8 == null) {
                           throw new IOException("Unreadable JPEG: " + STBImage.stbi_failure_reason());
                        }

                        boolean var24 = false /* VF: Semaphore variable */;

                        try {
                           var24 = true;
                           int var9 = var5.get(0);
                           int var10 = var6.get(0);
                           NativeImage var11 = new NativeImage(Format.RGBA, var9, var10, false);
                           MemoryUtil.memCopy(MemoryUtil.memAddress(var8), var11.getPointer(), (long)var9 * var10 * 4L);
                           var12 = var11;
                           var24 = false;
                        } finally {
                           if (var24) {
                              STBImage.stbi_image_free(var8);
                           }
                        }

                        var39 = var8;
                        if (var1) {
                           var19 = false;
                           break label207;
                        }

                        STBImage.stbi_image_free(var8);
                     } catch (Throwable var27) {
                        if (!var1 && var4 != null) {
                           try {
                              var4.close();
                           } catch (Throwable var25) {
                              var27.addSuppressed(var25);
                           }
                        }

                        throw var27;
                     }

                     if (var4 != null) {
                        var4.close();
                        var19 = false;
                     } else {
                        var19 = false;
                     }
                     break label199;
                  }

                  if (var4 != null) {
                     var4.close();
                     var19 = false;
                  } else {
                     var19 = false;
                  }
                  break label191;
               }
            } finally {
               if (var19) {
                  MemoryUtil.memFree(var3);
               }
            }

            var39 = var3;
            break label207;
         }

         MemoryUtil.memFree(var3);
         return var29;
      }

      MemoryUtil.memFree(var39);
      return var12;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }

   public enum f {
      M(),
      O();

      // $VF: Irreducible bytecode was duplicated to produce valid code
      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      
   }
}
