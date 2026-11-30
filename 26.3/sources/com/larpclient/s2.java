package com.larpclient;

import com.larpclient.module.Category;
import com.larpclient.module.Module;
import java.io.File;
import java.nio.ByteBuffer;
import java.nio.file.Files;
import java.nio.file.InvalidPathException;
import java.nio.file.Path;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.function.Consumer;
import java.util.function.Supplier;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.client.server.IntegratedServer;
import net.minecraft.core.component.DataComponents;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.decoration.ItemFrame;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.saveddata.maps.MapId;
import net.minecraft.world.level.storage.LevelResource;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import org.lwjgl.system.MemoryUtil;

public final class s2 extends Module {
   private static  boolean W;
   private static Supplier<com.larpclient.loader.pl> P;
   private static Supplier<com.larpclient.loader.pl> x;
   private static s2 J;
   private static  ExecutorService C;
   private final com.larpclient.module.i Y;
   private final com.larpclient.module.q I;
   private final com.larpclient.module.q E;
   private a9 h;
   private final rw G;
   private final com.larpclient.loader.pl e;
   private final s2.k B;
   private Object T;
   private String M;
   private volatile boolean d;
   public static boolean Q;
   private static  String[] a;
   private static  String[] b;

   public s2() {
      super(b(3903, 2382), b(3894, 1029), Category.VISUALS, -1);
      boolean var10000 = Q;
      this.Y = this.addSetting(new com.larpclient.module.i(b(3881, 32037), b(3846, -11173), b(3896, -27444), b(3879, -9545), b(3898, 1221)));
      this.I = this.addSetting(new com.larpclient.module.q(b(3885, -5535), b(3873, 28444), true));
      this.E = this.addSetting(new com.larpclient.module.q(b(3843, -16622), b(3886, 20823), true));
      this.G = new rw();
      boolean var1 = var10000;
      this.e = W ? null : new com.larpclient.loader.features.q8.n();
      this.B = new s2.k();
      J = this;
      this.I.N(() -> this.Y.b(b(3897, -7183)));
      this.Y.h(var1x -> this.y(b(3882, 13579)));
      this.I.h(var1x -> this.y(b(3878, -9574)));
      if (var1) {
         Module.Z = !Module.Z;
      }
   }

   public static s2 u() {
      return J;
   }

   public List<com.larpclient.module.p<?>> q() {
      return List.of(this.Y, this.I, this.E);
   }

   public static Identifier j(int var0) {
      s2 var2 = J;
      boolean var1 = Q;
      s2 var10000 = var2;
      if (!var1) {
         if (var2 == null) {
            return null;
         }

         var10000 = var2;
      }

      if (!var1) {
         if (!var10000.isRuntimeActive()) {
            return null;
         }

         var10000 = var2;
      }

      com.larpclient.loader.pl var3 = var10000.d();
      com.larpclient.loader.pl var4 = var3;
      if (!var1) {
         if (var3 == null) {
            return null;
         }

         var4 = var3;
      }

      return var4.texture(var0);
   }

   public static boolean S(int var0) {
      s2 var2 = J;
      boolean var1 = Q;
      Object var10000 = var2;
      if (!var1) {
         if (var2 == null) {
            return false;
         }

         var10000 = var2.E.getValue();
      }

      int var3 = (Boolean)var10000;
      if (!var1) {
         if (var3 == 0) {
            return false;
         }

         var3 = var0;
      }

      return (boolean)(var1 ? (var3 != 0) : j(var3) != null);
   }

   @Override
   public String getStatus() {
      long var6 = 0;
      boolean var1 = Q;
      s2 var10000 = this;
      if (!var1) {
         if (!this.isInGame()) {
            return b(3847, 20271);
         }

         var10000 = this;
      }

      label37: {
         com.larpclient.loader.pl var2 = var10000.a();
         com.larpclient.loader.pl var5 = var2;
         if (!var1) {
            if (var2 == null) {
               var6 = 0L;
               break label37;
            }

            var5 = var2;
         }

         var6 = var5.shownCount();
      }

      long var3 = var6;
      long var7 = var3;
      if (!var1) {
         if (var3 == 0L) {
            return b(3842, -10529);
         }

         var7 = var3;
      }

      return var7 + (var3 == 1L ? b(3891, 31620) : b(3884, -18324));
   }

   @Override
   public void onEnable() {
      this.k();
      gw.C(b(3850, 16859), b(3876, -28199), this.Y.getValue(), this.I.getValue(), this.E.getValue());
   }

   @Override
   public void onDisable() {
      this.m();
      gw.a(b(3850, 16859), b(3874, 29937));
   }

   @Override
   public void onTick() {
      this.k();
   }

   private a9 t() {
      boolean var1 = Q;
      s2 var10000 = this;
      if (!var1) {
         if (this.h == null) {
            this.h = new a9(FabricLoader.getInstance().getConfigDir().resolve(b(3893, -9773)).resolve(b(3877, -8490)));
         }

         var10000 = this;
      }

      return var10000.h;
   }

   public String N() {
      java.lang.String var7 = null;
      boolean var1 = Q;
      s2 var10000 = this;
      if (!var1) {
         if (this.isInGame()) {
            Minecraft var5 = mc;
            if (!var1) {
               if (mc.level == this.T) {
                  return this.M;
               }

               this.T = mc.level;
               var5 = mc;
            }

            label50: {
               IntegratedServer var2 = var5.getSingleplayerServer();
               if (!var1) {
                  if (var2 == null) {
                     break label50;
                  }

                  this.M = "world:" + var2.getWorldPath(LevelResource.ROOT).normalize().getFileName();
               }

               if (!var1) {
                  return this.M;
               }
            }

            label42: {
               label63: {
                  ServerData var3 = mc.getCurrentServer();
                  ServerData var6 = var3;
                  if (!var1) {
                     if (var3 == null) {
                        break label63;
                     }

                     var6 = var3;
                  }

                  var7 = var6.ip;
                  if (var1) {
                     break label42;
                  }

                  label35:
                  if (var6.ip != null) {
                     ServerData var8 = var3;
                     if (!var1) {
                        if (var3.ip.isBlank()) {
                           break label35;
                        }

                        var8 = var3;
                     }

                     var7 = var8.ip.strip();
                     break label42;
                  }
               }

               var7 = b(3890, -11323);
            }

            String var4 = var7;
            this.M = "server:" + var4.toLowerCase(Locale.ROOT);
            return this.M;
         }

         this.T = null;
         var10000 = this;
      }

      var10000.M = null;
      return null;
   }

   public boolean o() {
      return this.isInGame() && mc.getSingleplayerServer() == null;
   }

   public List<pw> K() {
      String var1 = this.N();
      return var1 == null ? List.of() : this.t().z(var1);
   }

   public String V() {
      return this.t().F();
   }

   public rw n() {
      this.G.O(this.N());
      return this.G;
   }

   public String A(pw var1) {
      boolean var2;
      String var3;
      s2 var7;
      label53: {
         boolean var10000 = Q;
         var3 = var1.fileName() + " · " + var1.fit();
         var2 = var10000;
         boolean var6 = var1.visible();
         if (!var2) {
            if (!var6) {
               return var3 + " · hidden";
            }

            var7 = this;
            if (var2) {
               break label53;
            }

            var6 = this.isEnabled();
         }

         if (!var6) {
            return var3 + " · module off";
         }

         var7 = this;
      }

      com.larpclient.loader.pl var4 = var7.a();
      com.larpclient.loader.pl var8 = var4;
      if (!var2) {
         if (var4 == null) {
            return var3;
         }

         var8 = var4;
      }

      String var5 = var8.problem(var1.mapId());
      String var9 = var5;
      if (!var2) {
         if (var5 == null) {
            com.larpclient.loader.pl var10 = var4;
            if (!var2) {
               if (var4.loading(var1.mapId())) {
                  return var3 + " · loading";
               }

               var10 = var4;
            }

            return var10.shown(var1.mapId()) ? var3 + " · shown" : var3;
         }

         var9 = var3 + " · " + var5;
      }

      return var9;
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public String B(String var1, String var2, String var3, Integer var4) {
      Integer var19 = null;
      int var10000 = (com.larpclient.DecompiledValues.integer(Q));
      String var6 = this.N();
      boolean var5 = com.larpclient.DecompiledValues.bool(var10000);
      String var18 = var6;
      label58:
      if (var5) {
         int var7;
         String var8;
         Optional var9;
         label96: {
            try {
               var7 = pw.parseId(var18);
               var8 = j(var2);
               var9 = this.t().r(var6, var7);
               var19 = var4;
               if (var5) {
                  break label96;
               }

               label92:
               if (var4 == null) {
                  var10000 = (com.larpclient.DecompiledValues.integer(var9.isPresent()));
                  if (!var5) {
                     if (var10000 == 0) {
                        break label92;
                     }

                     var10000 = var7;
                  }

                  return "Map #" + var10000 + " already has a mapart; open it in the list to change it";
               }
            } catch (IllegalArgumentException var17) {
               return var17.getMessage();
            }

            try {
               var19 = var4;
            } catch (IllegalArgumentException var13) {
               return var13.getMessage();
            }
         }

         label82: {
            try {
               if (var5) {
                  break label82;
               }

               if (var19 != null) {
                  var19 = var4;
                  if (var5) {
                     break label82;
                  }

                  if (var4 != var7) {
                     var19 = var9;
                     if (var5) {
                        break label82;
                     }

                     if (var9.isPresent()) {
                        return "Map #" + var7 + " already has a mapart";
                     }
                  }
               }
            } catch (IllegalArgumentException var16) {
               return var16.getMessage();
            }

            try {
               var19 = var9.map(pw::visible).orElse(true);
            } catch (IllegalArgumentException var12) {
               return var12.getMessage();
            }
         }

         try {
            boolean var10 = (Boolean)var19;
            if (!var5) {
               if (var4 != null && !var5 && var4 != var7) {
                  this.t().j(var6, var4);
               }

               this.t().f(var6, new pw(var7, var8, var3, var10));
            }

            com.larpclient.loader.pl var11 = this.a();
            if (!var5) {
               if (var11 != null) {
                  var11.forget(var7);
               }

               gw.C(b(3850, 16859), b(3841, -25633), var7, h1.a.M(var3).J);
               this.k();
            }

            return this.t().F();
         } catch (IllegalArgumentException var15) {
            return var15.getMessage();
         }
      } else {
         if (var6 == null) {
            return b(3902, 15941);
         }

         try {
            var18 = var1;
            break label58;
         } catch (IllegalArgumentException var14) {
            return var14.getMessage();
         }
      }
   }

   public void q(int var1, boolean var2) {
      boolean var3 = Q;
      String var4 = this.N();
      if (!var3) {
         if (var4 == null) {
            return;
         }

         this.t().r(var4, var1).ifPresent(var3x -> this.t().f(var4, var3x.withVisible(var2)));
         this.k();
      }
   }

   public void g(int var1) {
      boolean var10000 = Q;
      String var3 = this.N();
      boolean var2 = var10000;
      if (var3 != null) {
         s2 var5 = this;
         if (!var2) {
            if (!this.t().j(var3, var1)) {
               return;
            }

            var5 = this;
         }

         com.larpclient.loader.pl var4 = var5.a();
         if (!var2) {
            if (var4 != null) {
               var4.remove(var1);
            }

            gw.C(b(3850, 16859), b(3840, 26363), var1);
         }
      }
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   private static String j(String var0) {
      boolean var1;
      String var7;
      label74: {
         var1 = Q;
         var7 = var0;
         if (!var1) {
            if (var0 == null) {
               var7 = "";
               break label74;
            }

            var7 = var0;
         }

         var7 = var7.strip();
      }

      String var2;
      var2 = var7;
      var7 = var2;
      label68:
      if (!var1) {
         if (var2.length() >= 2) {
            var7 = var2;
            if (var1) {
               break label68;
            }

            if (var2.startsWith("\"")) {
               var7 = var2;
               if (var1) {
                  break label68;
               }

               if (var2.endsWith("\"")) {
                  var2 = var2.substring(1, var2.length() - 1);
               }
            }
         }

         var7 = var2;
      }

      label57:
      if (var1) {
         Path var3;
         try {
            var3 = Path.of(var7).toAbsolutePath().normalize();
         } catch (InvalidPathException var5) {
            throw new IllegalArgumentException(b(3845, -8552));
         }

         Path var9 = var3;
         if (!var1) {
            if (!h1.w(var3.toString())) {
               throw new IllegalArgumentException(b(3887, -30804));
            }

            var9 = var3;
         }

         if (!var1) {
            if (!Files.isRegularFile(var9)) {
               throw new IllegalArgumentException(b(3889, -23941));
            }

            var9 = var3;
         }

         if (!var1) {
            if (var9.toString().length() > 1024) {
               throw new IllegalArgumentException(b(3901, 30744));
            }

            var9 = var3;
         }

         return var9.toString();
      } else {
         if (var7.isEmpty()) {
            throw new IllegalArgumentException(b(3900, 2543));
         }

         try {
            var7 = var2;
            break label57;
         } catch (InvalidPathException var6) {
            throw new IllegalArgumentException(b(3845, -8552));
         }
      }
   }

   public String M() {
      boolean var1 = Q;
      s2 var10000 = this;
      if (!var1) {
         if (!this.isInGame()) {
            return "";
         }

         var10000 = this;
      }

      Iterator var2 = List.of(var10000.getPlayer().getMainHandItem(), this.getPlayer().getOffhandItem()).iterator();

      while (true) {
         if (var2.hasNext()) {
            ItemStack var3 = (ItemStack)var2.next();
            String var4 = H(var3);
            if (var1) {
               break;
            }

            if (var1) {
               return var4;
            }

            if (var4 != null) {
               return var4;
            }

            if (!var1) {
               continue;
            }
         }

         HitResult var7 = mc.hitResult;
         HitResult var11 = var7;
         if (!var1) {
            if (!(var7 instanceof EntityHitResult)) {
               break;
            }

            var11 = var7;
         }

         EntityHitResult var5 = (EntityHitResult)var11;
         Entity var8 = var5.getEntity();
         Entity var12 = var8;
         if (!var1) {
            if (!(var8 instanceof ItemFrame)) {
               break;
            }

            var12 = var8;
         }

         ItemFrame var6 = (ItemFrame)var12;
         String var13 = H(var6.getItem());
         if (var1) {
            return var13;
         }

         String var9 = var13;
         if (var9 != null) {
            return var9;
         }
         break;
      }

      return "";
   }

   private static String H(ItemStack var0) {
      boolean var1;
      MapId var3;
      label34: {
         label37: {
            var1 = Q;
            Object var10000 = var0;
            if (!var1) {
               if (var0 == null) {
                  break label37;
               }

               var10000 = var0;
            }

            if (!var1) {
               if (var10000.isEmpty()) {
                  break label37;
               }

               var10000 = var0.get(DataComponents.MAP_ID);
            }

            var3 = (MapId)var10000;
            break label34;
         }

         var3 = null;
      }

      MapId var2 = var3;
      var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return null;
         }

         var3 = var2;
      }

      return Integer.toString(var3.id());
   }

   public boolean l() {
      return this.d;
   }

   public void m(String var1, Consumer<String> var2) {
      String var5 = null;
      boolean var3 = Q;
      s2 var10000 = this;
      if (!var3) {
         if (this.d) {
            return;
         }

         var10000 = this;
      }

      var10000.d = true;
      var5 = var1;
      label29:
      if (!var3) {
         label26:
         if (var1 != null) {
            String var6 = var1;
            if (!var3) {
               if (var1.isBlank()) {
                  break label26;
               }

               var6 = var1;
            }

            var5 = var6.strip();
            break label29;
         }

         var5 = System.getProperty(b(3883, -14709)) + File.separator;
      }

      String var4 = var5;
      mc.execute(() -> this.E(var4, var2));
   }

   private void E(String var1, Consumer<String> var2) {
      Buffer var3 = SDL_DialogFileFilter.calloc(1);
      ByteBuffer var4 = MemoryUtil.memUTF8(b(3844, -25399));
      ByteBuffer var5 = MemoryUtil.memUTF8(b(3872, -20584));
      ((SDL_DialogFileFilter)var3.get(0)).set(var4, var5);
      SDL_DialogFileCallback[] var6 = new SDL_DialogFileCallback[1];
      Runnable var7 = () -> {
         label13: {
            boolean var4x = Q;
            SDL_DialogFileCallback[] var10000 = var6;
            if (!var4x) {
               if (var6[0] == null) {
                  break label13;
               }

               var10000 = var6;
            }

            var10000[0].free();
         }

         var3.free();
         MemoryUtil.memFree(var4);
         MemoryUtil.memFree(var5);
      };
      var6[0] = SDL_DialogFileCallback.create((var3x, var5x, var7x) -> {
         String var9x;
         label25: {
            var9x = null;
            boolean var8 = Q;
            long var10000 = var5x;
            if (!var8) {
               if (var5x == 0L) {
                  gw.b(b(3850, 16859), b(3888, -13019), SDLError.SDL_GetError());
                  if (!var8) {
                     break label25;
                  }
               }

               var10000 = MemoryUtil.memGetAddress(var5x);
            }

            long var10 = var10000;
            var10000 = var10;
            if (!var8) {
               if (var10 == 0L) {
                  break label25;
               }

               var10000 = var10;
            }

            var9x = MemoryUtil.memUTF8(var10000);
         }

         String var12 = var9x;
         mc.schedule(() -> {
            this.d = false;
            boolean var10000x = Q;
            var7.run();
            boolean var4x = var10000x;
            String var5xx = var12;
            if (!var4x) {
               if (var12 == null) {
                  return;
               }

               var5xx = var12;
            }

            if (!var5xx.isBlank()) {
               var2.accept(var12);
            }
         });
      });

      try {
         SDLDialog.SDL_ShowOpenFileDialog(var6[0], 0L, mc.getWindow().handle(), var3, var1, false);
      } catch (LinkageError | RuntimeException var9) {
         gw.b(b(3895, -12080), b(3892, -9113), var9.toString());
         this.d = false;
         var7.run();
      }
   }

   private void k() {
      boolean var10000 = Q;
      com.larpclient.loader.pl var2 = this.d();
      boolean var1 = var10000;
      com.larpclient.loader.pl var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.sync(this.B);
   }

   private void m() {
      boolean var10000 = Q;
      com.larpclient.loader.pl var2 = this.a();
      boolean var1 = var10000;
      com.larpclient.loader.pl var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.releaseAll();
   }

   private void y(String var1) {
      boolean var10000 = Q;
      com.larpclient.loader.pl var3 = this.a();
      boolean var2 = var10000;
      com.larpclient.loader.pl var4 = var3;
      if (!var2) {
         if (var3 == null) {
            return;
         }

         var4 = var3;
      }

      var4.reloadAll(this.B, var1);
   }

   private com.larpclient.loader.pl d() {
      boolean var1 = Q;
      com.larpclient.loader.pl var2;
      if (W) {
         var2 = P;
         if (!var1) {
            if (P == null) {
               return null;
            }

            var2 = P.get();
         }

         var2 = var2;
      } else {
         var2 = this.e;
      }

      return var2;
   }

   private com.larpclient.loader.pl a() {
      boolean var1 = Q;
      com.larpclient.loader.pl var2;
      if (W) {
         var2 = x;
         if (!var1) {
            if (x == null) {
               return null;
            }

            var2 = x.get();
         }

         var2 = var2;
      } else {
         var2 = this.e;
      }

      return var2;
   }

   public static void H(Supplier<com.larpclient.loader.pl> var0, Supplier<com.larpclient.loader.pl> var1) {
      if (!W) {
         throw new IllegalStateException(b(3875, 4850));
      }

      P = Objects.requireNonNull(var0);
      x = Objects.requireNonNull(var1);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }

   private final class k implements com.larpclient.loader.pl.f {
      @Override
      public boolean runtimeActive() {
         return s2.this.isRuntimeActive();
      }

      @Override
      public String world() {
         return s2.this.N();
      }

      @Override
      public List<pw> stored(String var1) {
         return s2.this.t().z(var1);
      }

      @Override
      public String style() {
         return s2.this.Y.getValue();
      }

      @Override
      public boolean dither() {
         return s2.this.I.getValue();
      }

      @Override
      public void background(Runnable var1) {
         s2.C.execute(var1);
      }
   }

   // Optional native API unavailable in the keyless compile classpath.
   public static class Buffer { public SDL_DialogFileFilter get(int n){return new SDL_DialogFileFilter();} public void free(){} }

   // Optional native API unavailable in the keyless compile classpath.
   public static class SDLDialog { public static <T> T SDL_ShowOpenFileDialog(Object... args) {return null;}
 }

   // Optional native API unavailable in the keyless compile classpath.
   public static class SDLError { public static <T> T SDL_GetError(Object... args) {return null;}
 }

   // Optional native API unavailable in the keyless compile classpath.
   public static class SDL_DialogFileCallback { public interface Callback {void invoke(long a,long b,int c);} public static SDL_DialogFileCallback create(Callback cb){return new SDL_DialogFileCallback();} public void free() {} }

   // Optional native API unavailable in the keyless compile classpath.
   public static class SDL_DialogFileFilter { public static Buffer calloc(int n){return new Buffer();} public SDL_DialogFileFilter set(Object... a){return this;} }
}
