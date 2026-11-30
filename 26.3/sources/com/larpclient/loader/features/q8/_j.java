package com.larpclient.loader.features.q8;

import com.larpclient.gw;
import com.larpclient.loader.features.q8._j.o;
import com.mojang.blaze3d.platform.NativeImage;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Iterator;
import javax.imageio.ImageIO;
import javax.imageio.ImageReader;
import javax.imageio.stream.ImageInputStream;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.MipmapStrategy;
import net.minecraft.client.renderer.texture.ReloadableTexture;
import net.minecraft.client.renderer.texture.TextureContents;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.resources.metadata.texture.TextureMetadataSection;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.resources.ResourceManager;

public final class _j {
   public static  Identifier a;
   static final int T = 4096;
   static final int m = 512;
   static final int A = 16777216;
   private static  _j.c j;
   private static  _j.c G;
   private static com.larpclient.loader.features.q8._j.n D;
   private static boolean r;
   private static TextureManager e;
   private static  String[] b;
   private static  String[] c;

   private _j() {
   }

   public static o X(int var0, boolean var1) {
      int var2;
      label53: {
         var2 = __$h.e;
         boolean var10000 = r;
         if (var2 == 0) {
            if (r) {
               break label53;
            }

            var10000 = true;
         }

         r = var10000;
         D = Y();
      }

      if (D == null) {
         return null;
      }

      label46: {
         TextureManager var3 = Minecraft.getInstance().getTextureManager();
         if (var2 == 0) {
            if (var3 == e) {
               break label46;
            }

            j.d = G.d = null;
            j.p = G.p = -1;
         }

         e = var3;
      }

      _j.c var4 = var1 ? G : j;
      int var5 = Math.clamp(var0, 1, 512);
      int var6 = A(D, var5);
      _j.k var10 = var4.d;
      if (var2 == 0) {
         if (var4.d != null && var6 == var4.p) {
            return new o(var4.v, var4.d.W.width(), var4.d.W.height());
         }

         var10 = new _j.k(var4.v, E(D, var5));
      }

      _j.k var7 = var10;

      try {
         e.registerAndLoad(var4.v, var7);
      } catch (RuntimeException var9) {
         var7.close();
         D = null;
         j.F(e);
         G.F(e);
         gw.F("Crosshair", "Image upload failed; using Star of David until the module is re-enabled", var9);
         return null;
      }

      var4.d = var7;
      var4.p = var6;
      gw.a("Crosshair", "Prepared image at {}x{} for {} pixels", new Object[]{var7.W.width(), var7.W.height(), var5});
      return new o(var4.v, var4.d.W.width(), var4.d.W.height());
   }

   public static void x() {
      label15: {
         r = false;
         int var10000 = __$h.e;
         D = null;
         int var0 = var10000;
         _j.c var2 = j;
         if (var0 == 0) {
            if (j.d != null) {
               break label15;
            }

            var2 = G;
         }

         if (var2.d == null) {
            return;
         }
      }

      TextureManager var1 = Minecraft.getInstance().getTextureManager();
      j.F(var1);
      G.F(var1);
   }

   private static com.larpclient.loader.features.q8._j.n Y() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic com/larpclient/loader/features/q8/__$h.e I
      // 03: invokestatic net/minecraft/client/Minecraft.getInstance ()Lnet/minecraft/client/Minecraft;
      // 06: invokevirtual net/minecraft/client/Minecraft.getResourceManager ()Lnet/minecraft/server/packs/resources/ResourceManager;
      // 09: getstatic com/larpclient/loader/features/q8/_j.a Lnet/minecraft/resources/Identifier;
      // 0c: invokeinterface net/minecraft/server/packs/resources/ResourceManager.getResource (Lnet/minecraft/resources/Identifier;)Ljava/util/Optional; 2
      // 11: astore 1
      // 12: istore 0
      // 13: aload 1
      // 14: iload 0
      // 15: ifne 43
      // 18: invokevirtual java/util/Optional.isEmpty ()Z
      // 1b: ifeq 3f
      // 1e: sipush 30091
      // 21: sipush 8740
      // 24: invokestatic com/larpclient/loader/features/q8/_j.a (II)Ljava/lang/String;
      // 27: sipush 30086
      // 2a: sipush 24621
      // 2d: invokestatic com/larpclient/loader/features/q8/_j.a (II)Ljava/lang/String;
      // 30: bipush 1
      // 31: anewarray 4
      // 34: dup
      // 35: bipush 0
      // 36: getstatic com/larpclient/loader/features/q8/_j.a Lnet/minecraft/resources/Identifier;
      // 39: aastore
      // 3a: invokestatic com/larpclient/gw.b (Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)V
      // 3d: aconst_null
      // 3e: areturn
      // 3f: aload 1
      // 40: invokevirtual java/util/Optional.get ()Ljava/lang/Object;
      // 43: checkcast net/minecraft/server/packs/resources/Resource
      // 46: invokevirtual net/minecraft/server/packs/resources/Resource.open ()Ljava/io/InputStream;
      // 49: astore 2
      // 4a: aload 2
      // 4b: invokestatic com/larpclient/loader/features/q8/_j.C (Ljava/io/InputStream;)Lcom/larpclient/loader/features/q8/_j$w;
      // 4e: astore 3
      // 4f: sipush 30088
      // 52: sipush 9983
      // 55: invokestatic com/larpclient/loader/features/q8/_j.a (II)Ljava/lang/String;
      // 58: sipush 30082
      // 5b: sipush 615
      // 5e: invokestatic com/larpclient/loader/features/q8/_j.a (II)Ljava/lang/String;
      // 61: bipush 4
      // 62: anewarray 4
      // 65: dup
      // 66: bipush 0
      // 67: getstatic com/larpclient/loader/features/q8/_j.a Lnet/minecraft/resources/Identifier;
      // 6a: aastore
      // 6b: dup
      // 6c: bipush 1
      // 6d: aload 3
      // 6e: invokevirtual com/larpclient/loader/features/q8/_j$w.original ()Ljava/lang/String;
      // 71: aastore
      // 72: dup
      // 73: bipush 2
      // 74: aload 3
      // 75: invokevirtual com/larpclient/loader/features/q8/_j$w.picture ()Lcom/larpclient/loader/features/q8/_j$n;
      // 78: invokevirtual com/larpclient/loader/features/q8/_j$n.width ()I
      // 7b: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 7e: aastore
      // 7f: dup
      // 80: bipush 3
      // 81: aload 3
      // 82: invokevirtual com/larpclient/loader/features/q8/_j$w.picture ()Lcom/larpclient/loader/features/q8/_j$n;
      // 85: invokevirtual com/larpclient/loader/features/q8/_j$n.height ()I
      // 88: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 8b: aastore
      // 8c: invokestatic com/larpclient/gw.C (Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)V
      // 8f: aload 3
      // 90: invokevirtual com/larpclient/loader/features/q8/_j$w.picture ()Lcom/larpclient/loader/features/q8/_j$n;
      // 93: astore 4
      // 95: aload 2
      // 96: iload 0
      // 97: ifne 9e
      // 9a: ifnull a1
      // 9d: aload 2
      // 9e: invokevirtual java/io/InputStream.close ()V
      // a1: aload 4
      // a3: areturn
      // a4: astore 3
      // a5: iload 0
      // a6: ifne b1
      // a9: aload 2
      // aa: ifnull bc
      // ad: aload 2
      // ae: invokevirtual java/io/InputStream.close ()V
      // b1: goto bc
      // b4: astore 4
      // b6: aload 3
      // b7: aload 4
      // b9: invokevirtual java/lang/Throwable.addSuppressed (Ljava/lang/Throwable;)V
      // bc: aload 3
      // bd: athrow
      // be: astore 2
      // bf: sipush 30088
      // c2: sipush 9983
      // c5: invokestatic com/larpclient/loader/features/q8/_j.a (II)Ljava/lang/String;
      // c8: sipush 30089
      // cb: sipush 13856
      // ce: invokestatic com/larpclient/loader/features/q8/_j.a (II)Ljava/lang/String;
      // d1: bipush 2
      // d2: anewarray 4
      // d5: dup
      // d6: bipush 0
      // d7: getstatic com/larpclient/loader/features/q8/_j.a Lnet/minecraft/resources/Identifier;
      // da: aastore
      // db: dup
      // dc: bipush 1
      // dd: aload 2
      // de: invokevirtual java/lang/Exception.toString ()Ljava/lang/String;
      // e1: aastore
      // e2: invokestatic com/larpclient/gw.b (Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)V
      // e5: aconst_null
      // e6: areturn
      // try (32 -> 70): 78 java/lang/Throwable
      // try (83 -> 85): 86 java/lang/Throwable
      // try (27 -> 76): 92 java/io/IOException
      // try (27 -> 76): 92 java/lang/RuntimeException
      // try (78 -> 92): 92 java/io/IOException
      // try (78 -> 92): 92 java/lang/RuntimeException
   }

   public static com.larpclient.loader.features.q8._j.w C(InputStream var0) throws IOException {
      int var10000 = __$h.e;
      byte[] var2 = var0.readNBytes(16777217);
      int var1 = var10000;
      if (var2.length > 16777216) {
         throw new IOException("file is larger than 16 MB");
      }

      ImageInputStream var4 = ImageIO.createImageInputStream(new ByteArrayInputStream(var2));

      BufferedImage var3;
      try {
         Iterator var5 = ImageIO.getImageReaders(var4);
         ImageReader var19 = var5;
         if (var1 == 0) {
            if (!var5.hasNext()) {
               throw new IOException("not a PNG image");
            }

            var19 = (ImageReader)var5.next();
         }

         ImageReader var6 = var19;

         try {
            var6.setInput(var4);
            var19 = var6;
            if (var1 == 0) {
               if (!var6.getFormatName().equalsIgnoreCase("png")) {
                  throw new IOException("expected PNG, found " + var6.getFormatName());
               }

               var19 = var6;
            }

            int var7 = var19.getWidth(0);
            int var8 = var6.getHeight(0);
            int var21 = var7;
            if (var1 == 0) {
               if (var7 > 4096) {
                  throw new IOException(var7 + "x" + var8 + " is too large; use at most 4096 pixels per side");
               }

               var21 = var8;
            }

            if (var21 > 4096) {
               throw new IOException(var7 + "x" + var8 + " is too large; use at most 4096 pixels per side");
            }

            var3 = var6.read(0);
         } finally {
            var6.dispose();
         }
      } catch (Throwable var15) {
         if (var1 == 0 && var4 != null) {
            try {
               var4.close();
            } catch (Throwable var13) {
               var15.addSuppressed(var13);
            }
         }

         throw var15;
      }

      label119: {
         ImageInputStream var22 = var4;
         if (var1 == 0) {
            if (var4 == null) {
               break label119;
            }

            var22 = var4;
         }

         var22.close();
      }

      int var16 = var3.getWidth();
      int var17 = var3.getHeight();
      com.larpclient.loader.features.q8._j.n var18 = new com.larpclient.loader.features.q8._j.n(var16, var17, var3.getRGB(0, 0, var16, var17, null, 0, var16));

      while (Math.max(var18.width(), var18.height()) > 512) {
         var18 = D(var18);
         if (var1 != 0) {
            break;
         }
      }

      return new com.larpclient.loader.features.q8._j.w(g(var18), var16 + "x" + var17);
   }

   public static int A(com.larpclient.loader.features.q8._j.n var0, int var1) {
      int var10000 = __$h.e;
      int var3 = 0;
      int var4 = Math.max(var0.width(), var0.height());
      int var2 = var10000;
      int var5 = Math.min(var0.width(), var0.height());

      while (true) {
         if (var4 >= var1 * 2) {
            var10000 = var5;
            if (var2 != 0 || var2 != 0) {
               break;
            }

            if (var5 > 1) {
               var3++;
               var4 = Math.max(1, var4 / 2);
               var5 = Math.max(1, var5 / 2);
               if (var2 == 0) {
                  continue;
               }
            }
         }

         var10000 = var3;
         break;
      }

      return var10000;
   }

   public static com.larpclient.loader.features.q8._j.n E(com.larpclient.loader.features.q8._j.n var0, int var1) {
      com.larpclient.loader.features.q8._j.n var5 = null;
      com.larpclient.loader.features.q8._j.n var3 = var0;
      int var10000 = __$h.e;
      int var4 = A(var0, var1);
      int var2 = var10000;

      while (true) {
         if (var4 > 0) {
            var5 = D(var3);
            if (var2 != 0) {
               break;
            }

            var3 = var5;
            var4--;
            if (var2 == 0) {
               continue;
            }
         }

         var5 = var3;
         break;
      }

      if (var2 == 0) {
         if (var5 == var0) {
            return var0;
         }

         var5 = var3;
      }

      return g(var5);
   }

   private static com.larpclient.loader.features.q8._j.n D(com.larpclient.loader.features.q8._j.n var0) {
      int var10000 = __$h.e;
      int var2 = Math.max(1, var0.width() / 2);
      int var3 = Math.max(1, var0.height() / 2);
      int[] var4 = new int[var2 * var3];
      int var1 = var10000;
      int var5 = 0;

      while (var5 < var3) {
         int var6 = 0;

         label64: {
            label63:
            do {
               var10000 = var6;

               long var7;
               long var9;
               long var11;
               long var13;
               label60:
               while (true) {
                  if (var10000 >= var2) {
                     break label63;
                  }

                  var7 = 0L;
                  var9 = 0L;
                  if (var1 != 0) {
                     break label64;
                  }

                  var11 = 0L;
                  var13 = 0L;
                  int var15 = 0;

                  while (true) {
                     if (var15 >= 2) {
                        break label60;
                     }

                     var10000 = 0;
                     if (var1 != 0) {
                        break;
                     }

                     int var16 = 0;

                     while (var16 < 2) {
                        if (var1 != 0) {
                           return var0;
                        }

                        int var17 = var0.pixels()[Math.min(var5 * 2 + var15, var0.height() - 1) * var0.width() + Math.min(var6 * 2 + var16, var0.width() - 1)];
                        int var18 = var17 >>> 24;
                        var7 += var18;
                        var9 += (var17 >> 16 & 0xFF) * var18;
                        var11 += (var17 >> 8 & 0xFF) * var18;
                        var13 += (var17 & 0xFF) * var18;
                        var16++;
                        if (var1 != 0) {
                           break;
                        }
                     }

                     var15++;
                     if (var1 != 0) {
                        break label60;
                     }
                  }
               }

               int var21;
               int var10001;
               label42: {
                  var10001 = var5 * var2 + var6;
                  long var10002 = var7;
                  if (var1 == 0) {
                     if (var7 == 0L) {
                        var21 = 0;
                        break label42;
                     }

                     var10002 = Math.round(var7 / 4.0);
                  }

                  var21 = (int)var10002 << 24 | (int)(var9 / var7) << 16 | (int)(var11 / var7) << 8 | (int)(var13 / var7);
               }

               var4[var10001] = var21;
               var6++;
            } while (var1 == 0);

            var5++;
         }

         if (var1 != 0) {
            break;
         }
      }

      return new com.larpclient.loader.features.q8._j.n(var2, var3, var4);
   }

   private static com.larpclient.loader.features.q8._j.n g(com.larpclient.loader.features.q8._j.n var0) {
      int var10000 = __$h.e;
      int var2 = var0.width();
      int var1 = var10000;
      int var3 = var0.height();
      int[] var4 = (int[])var0.pixels().clone();
      int var5 = 0;

      label130:
      while (true) {
         var10000 = var5;

         label128:
         while (var10000 < var3) {
            int var6 = 0;

            label125:
            while (true) {
               var10000 = var6;

               label123:
               while (true) {
                  if (var10000 >= var2) {
                     break label125;
                  }

                  var10000 = var0.pixels()[var5 * var2 + var6];
                  if (var1 != 0) {
                     continue label128;
                  }

                  label136: {
                     if (var1 == 0) {
                        if (var10000 >>> 24 != 0) {
                           break label136;
                        }

                        var10000 = 0;
                     }

                     int var7 = var10000;

                     while (var7 < 4) {
                        var10000 = var6;
                        if (var1 != 0) {
                           continue label123;
                        }

                        int var10001;
                        label111: {
                           var10001 = var7;
                           if (var1 == 0) {
                              if (var7 == 0) {
                                 var10001 = -1;
                                 break label111;
                              }

                              var10001 = var7;
                           }

                           if (var1 == 0) {
                              var10001 = var10001 == 1 ? 1 : 0;
                           }
                        }

                        int var8;
                        label105: {
                           var8 = var6 + var10001;
                           var10001 = var7;
                           if (var1 == 0) {
                              if (var7 == 2) {
                                 var10001 = -1;
                                 break label105;
                              }

                              var10001 = var7;
                           }

                           if (var1 == 0) {
                              var10001 = var10001 == 3 ? 1 : 0;
                           }
                        }

                        int var9 = var5 + var10001;
                        label99:
                        if (var1 == 0) {
                           label97:
                           if (var8 >= 0) {
                              var10000 = var9;
                              if (var1 == 0) {
                                 if (var9 < 0) {
                                    break label97;
                                 }

                                 var10000 = var8;
                              }

                              if (var1 == 0) {
                                 if (var10000 >= var2) {
                                    break label97;
                                 }

                                 var10000 = var9;
                              }

                              if (var1 == 0) {
                                 if (var10000 >= var3) {
                                    break label97;
                                 }

                                 var10000 = var0.pixels()[var9 * var2 + var8];
                              }

                              int var10 = var10000;
                              if (var1 != 0) {
                                 break label99;
                              }

                              if (var10 >>> 24 != 0) {
                                 var4[var5 * var2 + var6] = var10 & 16777215;
                                 if (var1 == 0) {
                                    break;
                                 }
                              }
                           }

                           var7++;
                        }

                        if (var1 != 0) {
                           break;
                        }
                     }
                  }

                  var6++;
                  if (var1 != 0) {
                     break label125;
                  }
                  break;
               }
            }

            var5++;
            if (var1 != 0) {
               return new com.larpclient.loader.features.q8._j.n(var2, var3, var4);
            }
            continue label130;
         }

         return new com.larpclient.loader.features.q8._j.n(var2, var3, var4);
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   private static final class c {
      final Identifier v;
      _j.k d;
      int p = -1;
      private static  String a;

      c(String var1) {
         this.v = Identifier.fromNamespaceAndPath(a, "crosshair/image-" + var1);
      }

      void F(TextureManager var1) {
         int var2 = __$h.e;
         _j.c var10000 = this;
         if (var2 == 0) {
            if (this.d != null) {
               var1.release(this.v);
               this.d = null;
            }

            var10000 = this;
         }

         var10000.p = -1;
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static { /* Obfuscated string initialization removed. */ }
   }

   private static final class k extends ReloadableTexture {
      final com.larpclient.loader.features.q8._j.n W;

      k(Identifier var1, com.larpclient.loader.features.q8._j.n var2) {
         super(var1);
         this.W = var2;
      }

      public TextureContents loadContents(ResourceManager var1) {
         int var10000 = __$h.e;
         NativeImage var3 = new NativeImage(this.W.width(), this.W.height(), false);
         int var2 = var10000;

         try {
            int var4 = 0;

            while (var4 < this.W.height()) {
               int var5 = 0;

               while (true) {
                  if (var5 < this.W.width()) {
                     var3.setPixel(var5, var4, this.W.pixels()[var4 * this.W.width() + var5]);
                     if (var2 != 0) {
                        break;
                     }

                     var5++;
                     if (var2 == 0) {
                        continue;
                     }
                  }

                  var4++;
                  break;
               }

               if (var2 != 0) {
                  break;
               }
            }

            return new TextureContents(var3, new TextureMetadataSection(true, true, MipmapStrategy.MEAN, 0.0F));
         } catch (RuntimeException var6) {
            var3.close();
            throw var6;
         }
      }
   }

   public static class n { public n(Object... args) {} 
    public static int width(Object... args) { return 0; }

    public static int height(Object... args) { return 0; }

    public static int pixels(Object... args) { return 0; }
}

   public static class o { public o(Object... args) {} 
    public static int width(Object... args) { return 0; }

    public static int height(Object... args) { return 0; }

    public static int id(Object... args) { return 0; }
}

   public static class w { public w(Object... args) {} }
}
