package com.larpclient.loader.features.q8;

import com.larpclient.gw;
import com.larpclient.pw;
import com.larpclient.h1.a;
import com.larpclient.loader.pl;
import com.larpclient.loader.features.q8.n.o;
import com.mojang.blaze3d.platform.NativeImage;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Map.Entry;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.material.MapColor;

public final class n implements pl {
   private static final long p = 30000000000L;
   private final Map<Integer, o> R = new HashMap<>();
   private final Map<Integer, String> d = new HashMap<>();
   private final Map<Integer, String> U = new HashMap<>();
   private final Map<Integer, Long> i = new HashMap<>();
   private long u;
   private String F;
   private int[] l;
   private static  String[] a;
   private static  String[] b;

   public Identifier texture(int var1) {
      int var2 = __$h.e;
      o var10000 = this;
      if (var2 == 0) {
         if (this.R.isEmpty()) {
            return null;
         }

         var10000 = this.R.get(var1);
      }

      o var3 = var10000;
      var10000 = var3;
      if (var2 == 0) {
         if (var3 == null) {
            return null;
         }

         var10000 = var3;
      }

      return var10000.id();
   }

   public int shownCount() {
      return this.R.size();
   }

   public boolean shown(int var1) {
      return this.R.containsKey(var1);
   }

   public boolean loading(int var1) {
      return this.d.containsKey(var1);
   }

   public String problem(int var1) {
      return this.U.get(var1);
   }

   public void forget(int var1) {
      this.U.remove(var1);
      this.i.remove(var1);
   }

   public void remove(int var1) {
      this.f(var1);
      this.forget(var1);
   }

   public void sync(com.larpclient.loader.pl.f var1) {
      Iterator var18 = null;
      int var2;
      String var3;
      String var16;
      int var10000 = __$h.e;
      var3 = var1.world();
      var2 = var10000;
      var16 = var3;
      label108:
      if (var2 == 0) {
         if (!Objects.equals(var3, this.F)) {
            this.releaseAll();
            this.F = var3;
            var16 = var3;
            if (var2 != 0) {
               break label108;
            }

            if (var3 != null) {
               gw.a("Maparts", "Showing maparts for a new server or world", new Object[0]);
            }
         }

         var16 = var3;
      }

      if (var16 != null) {
         com.larpclient.loader.pl.f var17 = var1;
         if (var2 == 0) {
            if (!var1.runtimeActive()) {
               return;
            }

            var17 = var1;
         }

         List var4 = var17.stored(var3);
         HashMap var5 = new HashMap();
         Iterator var6 = var4.iterator();

         while (true) {
            if (var6.hasNext()) {
               var18 = var6;
               if (var2 != 0) {
                  break;
               }

               pw var7 = (pw)var6.next();
               if (var2 == 0 && var7.visible()) {
                  var5.put(var7.mapId(), Q(var1, var7));
               }

               if (var2 == 0) {
                  continue;
               }
            }

            var18 = List.copyOf(this.R.keySet()).iterator();
            break;
         }

         var6 = var18;

         while (true) {
            if (var6.hasNext()) {
               Integer var14 = (Integer)var6.next();
               o var8 = this.R.get(var14);
               if (var2 != 0) {
                  break;
               }

               if (!var8.source().equals(var5.get(var14))) {
                  this.f(var14);
               }

               if (var2 == 0) {
                  continue;
               }
            }

            this.d.keySet().removeIf(var2x -> {
               int var3x = __$h.e;
               boolean var10000x = Objects.equals(this.d.get(var2x), var5.get(var2x));
               if (var3x == 0) {
                  var10000x = !var10000x;
               }

               return var10000x;
            });
            break;
         }

         long var13 = System.nanoTime();

         for (Entry var9 : var5.entrySet()) {
            int var10 = (Integer)var9.getKey();
            Object var19 = this.R;
            if (var2 == 0) {
               if (this.R.containsKey(var10)) {
                  continue;
               }

               var19 = var9.getValue();
            }

            if (var2 == 0) {
               if (((String)var19).equals(this.d.get(var10))) {
                  continue;
               }

               var19 = this.i.get(var10);
            }

            Long var11 = (Long)var19;
            if (var2 == 0) {
               if (var11 != null && var13 < var11) {
                  continue;
               }

               var4.stream().filter(var1x -> {
                  int var2x = __$h.e;
                  int var10000x = var1x.mapId();
                  if (var2x == 0) {
                     var10000x = var10000x == var10 ? 1 : 0;
                  }

                  return (var10000x != 0);
               }).findFirst().ifPresent(var2x -> this.S(var1, var2x));
            }

            if (var2 != 0) {
               break;
            }
         }
      }
   }

   private static String Q(com.larpclient.loader.pl.f var0, pw var1) {
      return var1.image() + "\u001f" + var1.fit() + "\u001f" + var0.style() + "\u001f" + var0.dither();
   }

   private void S(com.larpclient.loader.pl.f var1, pw var2) {
      java.util.Map<java.lang.Integer,java.lang.String> var7xx = null;
      String var3 = Q(var1, var2);
      int var4 = var2.mapId();
      long var5 = ++this.u;
      this.d.put(var4, var3);
      this.U.remove(var4);
      boolean var7 = var1.style().equalsIgnoreCase("Map Colors");
      boolean var8 = var1.dither();
      int[] var9 = var7 ? this.c() : null;
      a var10 = com.larpclient.h1.a.M(var2.fit());
      Path var11 = Path.of(var2.image());
      Minecraft var12 = Minecraft.getInstance();
      var1.background(() -> {
         int var12x = __$h.e;

         try {
            long var13 = System.nanoTime();
            InputStream var16 = Files.newInputStream(var11);

            byte[] var15;
            label38: {
               try {
                  var15 = var16.readNBytes(33554433);
                  if (var12x != 0) {
                     break label38;
                  }
               } catch (Throwable var21) {
                  if (var12x == 0 && var16 != null) {
                     try {
                        var16.close();
                     } catch (Throwable var20) {
                        var21.addSuppressed(var20);
                     }
                  }

                  throw var21;
               }

               if (var16 != null) {
                  var16.close();
               }
            }

            int[] var23 = bv.X(bv.M(var15), var10);
            if (var7) {
               var23 = bv.k(var23, var9, var8);
            }

            int[] var17 = var23;
            long var18 = (System.nanoTime() - var13) / 1000000L;
            var12.execute(() -> this.X(var1, var4, var3, var5, var17, var18));
         } catch (Exception | OutOfMemoryError var22) {
            var12.execute(() -> {
               int var4xx = __$h.e;
               if (var4xx == 0) {
                  if (!var3.equals(this.d.get(var4))) {
                     return;
                  }

                  this.d.remove(var4);
               }

               String var6x;
               label36: {
                  Throwable var10000 = var22;
                  if (var4xx == 0) {
                     if (var22 instanceof NoSuchFileException) {
                        var6x = "file missing";
                        break label36;
                     }

                     var10000 = var22;
                  }

                  var6x = var10000.getMessage();
               }

               Integer var10001;
               String var10002;
               String var5xx = var6x;
               var7xx = this.U;
               var10001 = var4;
               var10002 = var5xx;
               label30:
               if (var4xx == 0) {
                  if (var5xx != null) {
                     var10002 = var5xx;
                     if (var4xx != 0) {
                        break label30;
                     }

                     if (!var5xx.isBlank()) {
                        var10002 = var5xx;
                        break label30;
                     }
                  }

                  var10002 = "could not load";
               }

               var7xx.put(var10001, var10002);
               this.i.put(var4, System.nanoTime() + 30000000000L);
               gw.b("Maparts", "Could not load the picture for map #{}; the server's map stays, retry in 30 s: {}", new Object[]{var4, var22.toString()});
            });
         }
      });
   }

   private void X(com.larpclient.loader.pl.f var1, int var2, String var3, long var4, int[] var6, long var7) {
      int var9 = __$h.e;
      if (var9 == 0) {
         if (!var3.equals(this.d.get(var2))) {
            return;
         }

         this.d.remove(var2);
      }

      if (var1.runtimeActive()) {
         Minecraft var10 = Minecraft.getInstance();
         NativeImage var11 = null;

         try {
            var11 = new NativeImage(128, 128, false);
            int var12 = 0;

            while (var12 < 128) {
               int var13 = 0;

               label50: {
                  while (var13 < 128) {
                     var11.setPixel(var13, var12, var6[var12 * 128 + var13]);
                     if (var9 != 0) {
                        break label50;
                     }

                     var13++;
                     if (var9 != 0) {
                        break;
                     }
                  }

                  var12++;
               }

               if (var9 != 0) {
                  break;
               }
            }

            DynamicTexture var15 = new DynamicTexture(() -> "Larp mapart " + var2, var11);
            var11 = null;
            Identifier var16 = Identifier.fromNamespaceAndPath(a(-8849, -16278), "mapart/" + var2 + "/" + var4);
            var10.getTextureManager().register(var16, var15);
            this.f(var2);
            this.R.put(var2, new o(var16, var3));
            this.i.remove(var2);
            gw.C("Maparts", "Showing a {} picture on map #{}; prepared in {} ms", new Object[]{var1.style(), var2, var7});
         } catch (RuntimeException var14) {
            if (var9 == 0) {
               if (var11 != null) {
                  var11.close();
               }

               this.U.put(var2, "could not upload");
               this.i.put(var2, System.nanoTime() + 30000000000L);
            }

            gw.F("Maparts", "Texture upload failed for map #" + var2 + "; the server's map stays", var14);
         }
      }
   }

   private void f(int var1) {
      o var2 = this.R.remove(var1);
      if (var2 != null) {
         Minecraft.getInstance().getTextureManager().release(var2.id());
      }
   }

   public void releaseAll() {
      int var10000 = __$h.e;
      Iterator var2 = List.copyOf(this.R.keySet()).iterator();
      int var1 = var10000;

      while (true) {
         if (var2.hasNext()) {
            Integer var3 = (Integer)var2.next();
            if (var1 != 0) {
               break;
            }

            this.f(var3);
            if (var1 == 0) {
               continue;
            }
         }

         this.d.clear();
         this.U.clear();
         this.i.clear();
         break;
      }
   }

   public void reloadAll(com.larpclient.loader.pl.f var1, String var2) {
      int var3;
      n var10000;
      var3 = __$h.e;
      var10000 = this;
      label27:
      if (var3 == 0) {
         if (this.R.isEmpty()) {
            var10000 = this;
            if (var3 != 0) {
               break label27;
            }

            if (this.d.isEmpty()) {
               return;
            }
         }

         gw.a("Maparts", "Reloading maparts: {}", new Object[]{var2});
         var10000 = this;
      }

      if (var3 == 0) {
         var10000.releaseAll();
         if (!var1.runtimeActive()) {
            return;
         }

         var10000 = this;
      }

      var10000.sync(var1);
   }

   private int[] c() {
      int var1 = __$h.e;
      n var10000 = this;
      if (var1 == 0) {
         if (this.l == null) {
            ArrayList var2 = new ArrayList();
            int var3 = 1;

            label69:
            while (true) {
               int var7 = var3;

               label66:
               while (var7 < 64) {
                  label79: {
                     MapColor var4;
                     try {
                        var4 = MapColor.byId(var3);
                        if (var1 != 0) {
                           return this.l;
                        }
                     } catch (RuntimeException var6) {
                        break label79;
                     }

                     MapColor var8 = var4;
                     if (var1 == 0) {
                        if (var4 == null) {
                           break label79;
                        }

                        var8 = var4;
                     }

                     if (var1 == 0) {
                        if (var8 == MapColor.NONE) {
                           break label79;
                        }

                        var8 = var4;
                     }

                     int var9 = var8.id;
                     if (var1 == 0) {
                        if (var8.id != var3) {
                           break label79;
                        }

                        var9 = 0;
                     }

                     int var5 = var9;

                     while (var5 < 3) {
                        var7 = (var2.add(MapColor.getColorFromPackedId(var3 * 4 + var5) | 0xFF000000) ? 1 : 0);
                        if (var1 != 0) {
                           continue label66;
                        }

                        var5++;
                        if (var1 != 0) {
                           break;
                        }
                     }
                  }

                  var3++;
                  if (var1 == 0) {
                     continue label69;
                  }
                  break;
               }

               this.l = var2.stream().mapToInt(Integer::intValue).toArray();
               return this.l;
            }
         }

         var10000 = this;
      }

      return var10000.l;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   public static class o { public o(Object... args) {} 
    public static int id(Object... args) { return 0; }

    public static boolean source(Object... args) { return false; }
}
}
