package com.larpclient.module;

import com.larpclient.gw;
import com.larpclient.loader.uo;
import com.larpclient.loader.features.q8.bw;
import com.mojang.blaze3d.Blaze3D;
import java.nio.ByteBuffer;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.function.Supplier;
import java.util.stream.Stream;
import net.minecraft.world.entity.player.PlayerSkin;

public final class x3 extends Module {
   public static final String G = "Select a skin or enter a username";
   private static  boolean g;
   private static Supplier<uo> z;
   private static Supplier<uo> o;
   private static x3 e;
   private static  ExecutorService d;
   private final i y = this.addSetting(new i(b(17649, -22461), b(17637, 29047), b(17656, -4435), b(17656, -4435), b(17644, -31165)) {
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
               var10000 = x3.y(var1);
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
            if (!this.e().contains(var1) && x3.y(var1)) {
               ArrayList var3 = new ArrayList<>(this.e());
               var3.add(var1);
               this.G(var3);
            }

            var10000 = this;
         }

         var10000.setValue(var1);
      }
   });
   private final i q = this.addSetting(new i(b(17660, -27966), b(17642, 6143), b(17646, 5509), b(17645, -11612), b(17652, 21772), b(17650, -15208)));
   private final vp a = this.addSetting(new vp(b(17636, -24383), b(17662, 23427), ""));
   private final uo V;
   private final uo.n Y;
   private boolean R;
   private static  String[] b;
   private static  String[] c;

   public x3() {
      super(b(17657, -4705), b(17640, 21411), Category.VISUALS, -1);
      this.V = g ? null : new bw();
      this.Y = new x3.k();
      e = this;
      this.y.N(() -> this.a.getValue().isBlank());
      this.q.N(() -> {
         boolean var1 = wm.h;
         boolean var10000 = this.y.b(b(17656, -4435));
         if (!var1) {
            if (var10000) {
               var10000 = this.a.getValue().isBlank();
               if (var1) {
                  return var10000;
               }

               if (var10000) {
                  return false;
               }
            }

            var10000 = true;
         }

         return var10000;
      });
      this.y.h(var1 -> {
         boolean var2;
         label23: {
            boolean var10000 = wm.h;
            uo var3 = this.g();
            var2 = var10000;
            uo var4 = var3;
            if (!var2) {
               if (var3 == null) {
                  break label23;
               }

               var4 = var3;
            }

            var4.chosen();
         }

         x3 var5 = this;
         if (!var2) {
            if (!this.f()) {
               return;
            }

            var5 = this;
         }

         var5.z();
      });
      this.a.h(var1 -> {
         boolean var10000 = wm.h;
         uo var3 = this.g();
         boolean var2 = var10000;
         uo var4 = var3;
         if (!var2) {
            if (var3 == null) {
               return;
            }

            var4 = var3;
         }

         var4.edited(var1);
      });
   }

   public static x3 O() {
      return e;
   }

   private Path I() {
      return mc.gameDirectory.toPath().resolve(b(17635, -26668));
   }

   @Override
   public String getStatus() {
      boolean var10000 = wm.h;
      uo var2 = this.g();
      boolean var1 = var10000;
      uo var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return b(17647, 11343);
         }

         var3 = var2;
      }

      return var3.status();
   }

   public void s() {
      Path var1 = this.I();
      d.execute(() -> {
         try {
            Files.createDirectories(var1);
            mc.execute(() -> Blaze3D.openPath(var1));
         } catch (Exception var3) {
            this.I(b(17651, 15334));
            gw.F(b(17659, -18248), b(17602, -18381), var3);
         }
      });
   }

   public void O$V() {
      Path var1 = this.I();
      d.execute(() -> {
         boolean var2 = wm.h;

         try {
            Files.createDirectories(var1);
            Stream var4 = Files.list(var1);

            List var3;
            label34: {
               try {
                  var3 = var4.filter(var0 -> {
                     boolean var1xx = wm.h;
                     Path var10000 = var0;
                     if (!var1xx) {
                        if (!Files.isRegularFile(var0)) {
                           return false;
                        }

                        var10000 = var0.getFileName();
                     }

                     boolean var2x = var10000.toString().toLowerCase(Locale.ROOT).endsWith(b(17655, -17309));
                     return var1xx ? var2x : var2x;
                  }).map(var0 -> var0.getFileName().toString()).filter(var0 -> {
                     boolean var1xx = wm.h;
                     int var10000 = var0.length();
                     if (!var1xx) {
                        var10000 = var10000 <= 128 ? 1 : 0;
                     }

                     return (boolean)(var10000 != 0);
                  }).sorted(String.CASE_INSENSITIVE_ORDER).limit(256L).toList();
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

            ArrayList var10 = new ArrayList<>(List.of(b(17653, -5575), b(17639, 1382)));
            var10.addAll(var3);
            mc.execute(() -> this.y.G(var10));
         } catch (Exception var9) {
            this.I(b(17661, 9756));
            gw.F(b(17643, 15900), b(17654, 1208), var9);
         }
      });
   }

   private void I(String var1) {
      mc.execute(() -> {
         boolean var10000 = wm.h;
         uo var3 = this.g();
         boolean var2 = var10000;
         uo var4 = var3;
         if (!var2) {
            if (var3 == null) {
               return;
            }

            var4 = var3;
         }

         var4.report(var1);
      });
   }

   @Override
   public void onEnable() {
      boolean var1 = wm.h;
      uo var2 = this.g();
      if (!var1) {
         if (var2 != null) {
            var2.forget(false);
         }

         this.O$V();
         this.z();
      }
   }

   @Override
   public void onDisable() {
      boolean var1 = wm.h;
      uo var2 = this.g();
      if (!var1) {
         if (var2 != null) {
            var2.restore();
         }

         gw.C(b(17643, 15900), b(17634, -14778));
      }
   }

   @Override
   public void onTick() {
      boolean var10000 = wm.h;
      uo var2 = this.L();
      boolean var1 = var10000;
      uo var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.tick(this.Y);
   }

   public void z() {
      boolean var1 = wm.h;
      x3 var10000 = this;
      if (!var1) {
         if (!this.f()) {
            return;
         }

         var10000 = this;
      }

      uo var2 = var10000.L();
      uo var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.applySelection(this.Y);
   }

   public static boolean y(String var0) {
      boolean var1 = wm.h;
      String var10000 = var0;
      if (!var1) {
         if (var0 == null) {
            return false;
         }

         var10000 = var0;
      }

      if (!var1) {
         if (var10000.length() > 128) {
            return false;
         }

         var10000 = var0;
      }

      if (!var1) {
         if (var10000.length() <= 4) {
            return false;
         }

         var10000 = var0;
      }

      label65: {
         label66: {
            String var10001 = "/";
            if (!var1) {
               if (var10000.contains("/")) {
                  return false;
               }

               var10000 = var0;
               if (var1) {
                  break label66;
               }

               var10001 = "\\";
            }

            if (var10000.contains(var10001)) {
               return false;
            }

            var10000 = var0;
            if (var1) {
               break label65;
            }
         }

         if (!var10000.codePoints().noneMatch(Character::isISOControl)) {
            return false;
         }

         var10000 = var0.toLowerCase(Locale.ROOT);
      }

      boolean var2 = var10000.endsWith(b(17663, 8976));
      return var1 ? var2 : var2;
   }

   public static boolean H(String var0) {
      boolean var1 = wm.h;
      String var10000 = var0;
      if (!var1) {
         if (var0 == null) {
            return false;
         }

         var10000 = var0;
      }

      boolean var2 = var10000.matches(b(17601, 25295));
      return var1 ? var2 : var2;
   }

   public static void k(byte[] var0) {
      java.nio.ByteBuffer var8 = null;
      boolean var1;
      byte[] var5;
      label74: {
         var1 = wm.h;
         int var10000 = var0.length;
         if (!var1) {
            if (var10000 < 33) {
               throw new IllegalArgumentException(b(17641, 18337));
            }

            var5 = var0;
            if (var1) {
               break label74;
            }

            var10000 = var0.length;
         }

         if (var10000 > 131072) {
            throw new IllegalArgumentException(b(17641, 18337));
         }

         var5 = var0;
      }

      ByteBuffer var2 = ByteBuffer.wrap(var5);
      ByteBuffer var6 = var2;
      if (!var1) {
         if (var2.getLong() != -8552249625308161526L) {
            throw new IllegalArgumentException(b(17658, 12649));
         }

         var6 = var2;
      }

      label77: {
         int var7 = var6.getInt();
         if (!var1) {
            if (var7 != 13) {
               throw new IllegalArgumentException(b(17658, 12649));
            }

            var8 = var2;
            if (var1) {
               break label77;
            }

            var7 = var2.getInt();
         }

         if (var7 != 1229472850) {
            throw new IllegalArgumentException(b(17658, 12649));
         }

         var8 = var2;
      }

      int var3 = var8.getInt();
      int var4 = var2.getInt();
      int var9 = var3;
      if (!var1) {
         if (var3 != 64) {
            throw new IllegalArgumentException(b(17633, -28704));
         }

         var9 = var4;
      }

      if (!var1) {
         if (var9 == 32) {
            return;
         }

         var9 = var4;
      }

      if (var9 != 64) {
         throw new IllegalArgumentException(b(17633, -28704));
      }
   }

   private boolean f() {
      boolean var1 = wm.h;
      boolean var10000 = this.isRuntimeActive();
      if (!var1) {
         if (!var10000) {
            x3 var2 = this;
            if (!var1) {
               if (!this.R) {
                  return false;
               }

               var2 = this;
            }

            var10000 = var2.isOperational();
            if (var1) {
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

   public PlayerSkin N(PlayerSkin var1) {
      com.larpclient.loader.uo var10 = null;
      boolean var2;
      uo var3;
      x3 var4;
      label116: {
         boolean var10000 = wm.h;
         var3 = this.g();
         var2 = var10000;
         if (var1 != null) {
            var4 = this;
            if (var2) {
               break label116;
            }

            if (!this.isRuntimeActive()) {
               var4 = this;
               break label116;
            }
         }

         uo var5 = var3;
         if (!var2) {
            if (var3 == null) {
               return var1;
            }

            var5 = var3;
         }

         return var5.replace(var1, this.Y);
      }

      if (!var2) {
         if (!var4.isOperational()) {
            label75: {
               var4 = this;
               if (!var2) {
                  if (!this.R) {
                     var10 = var3;
                     if (!var2) {
                        if (var3 == null) {
                           return var1;
                        }

                        var10 = var3;
                     }

                     if (var2) {
                        break label75;
                     }

                     if (!var10.holdsTexture()) {
                        return var1;
                     }
                  }

                  var4 = this;
               }

               var4.R = false;
               var10 = var3;
            }

            label61: {
               if (!var2) {
                  if (var10 == null) {
                     break label61;
                  }

                  var10 = var3;
               }

               var10.release();
            }

            gw.a(b(17643, 15900), b(17632, 23435));
            return var1;
         }

         var4 = this;
      }

      label111: {
         if (!var2) {
            if (var4.R) {
               break label111;
            }

            var4 = this;
         }

         label85: {
            var4.R = true;
            uo var7 = var3;
            if (!var2) {
               if (var3 == null) {
                  break label85;
               }

               var7 = var3;
            }

            var7.forget(true);
         }

         gw.a(b(17643, 15900), b(17600, 2364));
      }

      uo var8 = var3;
      if (!var2) {
         if (var3 == null) {
            var3 = this.L();
         }

         var8 = var3;
      }

      if (!var2) {
         if (var8 == null) {
            return var1;
         }

         var3.tick(this.Y);
         var8 = var3;
      }

      return var8.replace(var1, this.Y);
   }

   public PlayerSkin h(UUID var1, PlayerSkin var2) {
      boolean var3 = wm.h;
      if (this.isRuntimeActive()) {
         if (var3) {
            return var2;
         }

         if (var2 != null && mc.player != null && var1.equals(mc.player.getUUID())) {
            uo var4 = this.g();
            uo var5 = var4;
            if (!var3) {
               if (var4 == null) {
                  return var2;
               }

               var5 = var4;
            }

            return var5.replace(var2, this.Y);
         }
      }

      return var2;
   }

   private uo L() {
      boolean var1 = wm.h;
      uo var2;
      if (g) {
         var2 = z;
         if (!var1) {
            if (z == null) {
               return null;
            }

            var2 = z.get();
         }

         var2 = var2;
      } else {
         var2 = this.V;
      }

      return var2;
   }

   private uo g() {
      boolean var1 = wm.h;
      uo var2;
      if (g) {
         var2 = o;
         if (!var1) {
            if (o == null) {
               return null;
            }

            var2 = o.get();
         }

         var2 = var2;
      } else {
         var2 = this.V;
      }

      return var2;
   }

   public static void S(Supplier<uo> var0, Supplier<uo> var1) {
      if (!g) {
         throw new IllegalStateException(b(17603, -6083));
      }

      z = Objects.requireNonNull(var0);
      o = Objects.requireNonNull(var1);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }

   private final class k implements uo.n {
      @Override
      public String skin() {
         return x3.this.y.getValue();
      }

      @Override
      public String model() {
         return x3.this.q.getValue();
      }

      @Override
      public String copyPlayer() {
         return x3.this.a.getValue();
      }

      @Override
      public boolean loading() {
         return x3.this.f();
      }

      @Override
      public Path folder() {
         return x3.this.I();
      }

      @Override
      public Executor worker() {
         return x3.d;
      }
   }
}
