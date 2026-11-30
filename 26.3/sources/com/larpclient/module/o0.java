package com.larpclient.module;

import com.larpclient.gw;
import com.larpclient.q6;
import com.larpclient.loader.features.q8._4;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.function.BooleanSupplier;
import java.util.function.Supplier;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents.EndTick;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderContext;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderEvents;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.Minecraft;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;

public class o0 extends Module {
   private static  boolean A;
   private static Supplier<com.larpclient.loader.i> c;
   private static Supplier<com.larpclient.loader.i> w;
   private static volatile o0 b;
   private static Map<Block, Integer> D;
   private static Map<Block, String> j;
   private static  String R;
   private static volatile boolean W;
   private static volatile String M;
   private static volatile Set<Block> q;
   private static volatile boolean T;
   private final i y = this.addSetting(new i("Mode", "XRay rendering mode", "Both", "See Through", "ESP Outline", "Both"));
   private final z E = this.addSetting(new z("Range", "Scan radius", 32.0, 8.0, 64.0, 4.0));
   private final Map<String, com.larpclient.module.q> e = new LinkedHashMap<>();
   private final q6 Q;
   private final com.larpclient.module.q p;
   private final com.larpclient.module.q S;
   private final i z;
   private final z s;
   private final com.larpclient.loader.i.z B;
   private final com.larpclient.loader.i r;
   private Set<Block> I;
   private int C;
   private static  String[] a;
   private static  String[] d;

   private static void Q(String var0, int var1, Block... var2) {
      for (Block var6 : var2) {
         D.put(var6, var1);
         j.put(var6, var0);
      }
   }

   public o0() {
      com.larpclient.module.o0 var7 = null;
      super("XRay", "Lets you see ores through blocks", Category.RENDER, -1);
      o0 var2 = this;
      this.Q = new q6(var1x -> var2.addSetting(var1x));
      boolean var10000 = wm.h;
      this.p = this.addSetting(new com.larpclient.module.q("Ore Colors", "Color each marker by what it is", true));
      this.S = this.addSetting(new com.larpclient.module.q("Labels", "Name, vein size and distance above each vein", true));
      boolean var1 = var10000;
      this.z = this.addSetting(new i("Overlay Style", "Ore marker shape", "Box", "Box", "Corners", "Filled"));
      this.s = this.addSetting(new z("Max Ores", "Nearest ore markers retained", 512.0, 64.0, 2048.0, 64.0));
      this.B = new com.larpclient.loader.i.z(this.E, this.s, this.p, this.S, this.z, this.Q, D, j);
      this.r = A ? null : new _4();
      this.I = Set.of();
      this.C = -1;
      Set var5 = Set.of(b(30009, -10379), "Copper", "Quartz");
      Iterator var3 = new LinkedHashSet<>(j.values()).iterator();

      while (true) {
         if (var3.hasNext()) {
            String var4 = (String)var3.next();
            var7 = this;
            if (var1) {
               break;
            }

            this.e.put(var4, this.addSetting(new com.larpclient.module.q(var4, "Show " + var4.toLowerCase(Locale.ROOT), !var5.contains(var4))));
            if (!var1) {
               continue;
            }
         }

         var7 = this;
         break;
      }

      BooleanSupplier var6 = () -> {
         boolean var1x = wm.h;
         boolean var10000x = this.y.b("See Through");
         if (!var1x) {
            var10000x = !var10000x;
         }

         return var10000x;
      };
      this.E.N(var6);
      this.s.N(var6);
      this.z.N(var6);
      this.p.N(var6);
      this.S.N(var6);
      this.Q.k(() -> {
         boolean var2x = wm.h;
         Object var10000x = var6;
         if (!var2x) {
            if (!var6.getAsBoolean()) {
               return false;
            }

            var10000x = this.p.getValue();
         }

         boolean var3x = (Boolean)var10000x;
         return var2x ? var3x : !var3x;
      }, var6, var6, () -> {
         boolean var2x = wm.h;
         boolean var10000x = var6.getAsBoolean();
         if (!var2x) {
            if (!var10000x) {
               return false;
            }

            var10000x = this.z.b("Filled");
         }

         return var2x ? var10000x : var10000x;
      });
      this.C();
      LevelRenderEvents.BEFORE_GIZMOS.register(this::X);
      ClientTickEvents.END_CLIENT_TICK.register((EndTick)var0 -> q());
      b = this;
   }

   @Override
   public void onEnable() {
      boolean var1 = wm.h;
      String var10000 = this.y.getValue();
      if (!var1) {
         M = var10000;
         this.C();
         W = true;
         q();
         this.L$V();
         if (u()) {
            this.x();
         }

         var10000 = FabricLoader.getInstance()
            .getModContainer("sodium")
            .map(var0 -> "Sodium " + var0.getMetadata().getVersion().getFriendlyString())
            .orElse("vanilla");
      }

      String var2 = var10000;
      gw.C("XRay", "Enabled in {} mode, {} block types shown, {} terrain", M, q.size(), var2);
   }

   public List<p<?>> S() {
      return List.of(this.y, this.z, this.E);
   }

   public List<p<?>> k() {
      return List.copyOf(this.e.values());
   }

   public List<p<?>> a() {
      ArrayList var1 = new ArrayList<>(List.of(this.p, this.S));
      var1.addAll(this.Q.l());
      var1.addAll(this.Q.f());
      var1.addAll(this.Q.P());
      return List.copyOf(var1);
   }

   public List<p<?>> L() {
      return List.of(this.s);
   }

   @Override
   public void onDisable() {
      W = false;
      q();
      this.L$V();
      this.x();
   }

   @Override
   public void onTick() {
      boolean var1 = wm.h;
      Object var10000 = this;
      if (!var1) {
         if (!this.isInGame()) {
            return;
         }

         var10000 = this.y.getValue();
      }

      String var2 = (String)var10000;
      boolean var3 = u();
      boolean var4 = this.C();
      boolean var7 = var2.equals(M);
      if (!var1) {
         if (!var7) {
            M = var2;
            this.L$V();
         }

         var7 = u();
      }

      label58: {
         label57: {
            boolean var5 = var7;
            if (!var1) {
               U(var5);
               if (var3 == var5) {
                  var7 = var4;
                  if (var1) {
                     break label58;
                  }

                  if (!var4) {
                     break label57;
                  }

                  var7 = var5;
                  if (var1) {
                     break label58;
                  }

                  if (!var5) {
                     break label57;
                  }
               }

               gw.a("XRay", "Rebuilding terrain: mode {}, filters changed {}", M, var4);
            }

            this.x();
         }

         var7 = n();
      }

      if (var7) {
         label40: {
            com.larpclient.loader.i var6 = this.Z();
            com.larpclient.loader.i var9 = var6;
            if (!var1) {
               if (var6 == null) {
                  break label40;
               }

               var9 = var6;
            }

            var9.scan(this.B, this.I);
         }

         if (!var1) {
            return;
         }
      }

      this.L$V();
   }

   private boolean C() {
      int var2 = 0;
      int var3 = 0;
      boolean var1 = wm.h;
      Iterator var4 = this.e.values().iterator();

      while (true) {
         if (var4.hasNext()) {
            com.larpclient.module.q var5 = (com.larpclient.module.q)var4.next();
            if (!var1) {
               if (var1) {
                  break;
               }

               if (var5.getValue()) {
                  var2 |= 1 << var3;
               }

               var3++;
            }

            if (!var1) {
               continue;
            }
         }

         if (var1) {
            return (boolean)(var2 != 0);
         }

         if (var2 == this.C) {
            return false;
         }

         this.C = var2;
         break;
      }

      HashSet var9 = new HashSet();
      HashSet var10 = new HashSet();
      Iterator var6 = D.keySet().iterator();

      while (true) {
         if (var6.hasNext()) {
            Block var7 = (Block)var6.next();
            String var8 = j.get(var7);
            if (var1) {
               break;
            }

            label76: {
               Object var11 = var8;
               if (!var1) {
                  if (var8 == null) {
                     var9.add(var7);
                     if (!var1) {
                        break label76;
                     }
                  }

                  var11 = this.e.get(var8).getValue();
               }

               if (!var1 && (Boolean)var11) {
                  var9.add(var7);
                  var10.add(var7);
               }
            }

            if (!var1) {
               continue;
            }
         }

         q = Set.copyOf(var9);
         this.I = Set.copyOf(var10);
         this.L$V();
         break;
      }

      return true;
   }

   private void L$V() {
      boolean var10000 = wm.h;
      com.larpclient.loader.i var2 = this.B();
      boolean var1 = var10000;
      com.larpclient.loader.i var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.reset();
   }

   private void X(LevelRenderContext var1) {
      boolean var2 = wm.h;
      o0 var10000 = this;
      if (!var2) {
         if (!this.isOperational()) {
            return;
         }

         var10000 = this;
      }

      boolean var4 = var10000.isInGame();
      if (!var2) {
         if (!var4) {
            return;
         }

         var4 = n();
      }

      if (var4) {
         com.larpclient.loader.i var3 = this.Z();
         com.larpclient.loader.i var5 = var3;
         if (!var2) {
            if (var3 == null) {
               return;
            }

            var5 = var3;
         }

         var5.render(this.B);
      }
   }

   private void x() {
      boolean var1 = wm.h;
      Minecraft var10000 = mc;
      if (!var1) {
         if (mc.level == null) {
            return;
         }

         var10000 = mc;
      }

      if (!var1) {
         if (var10000.levelExtractor == null) {
            return;
         }

         var10000 = mc;
      }

      var10000.levelExtractor.allChanged();
   }

   private static void q() {
      U(u());
   }

   private static void U(boolean var0) {
      boolean var1 = wm.h;
      boolean var10000 = var0;
      if (!var1) {
         if (var0 == T) {
            return;
         }

         var10000 = var0;
      }

      T = var10000;
      gw.a("XRay", "Terrain see-through {} for chunk rebuilds", var0 ? "admitted" : "withdrawn");
   }

   private com.larpclient.loader.i Z() {
      boolean var1 = wm.h;
      com.larpclient.loader.i var2;
      if (A) {
         var2 = c;
         if (!var1) {
            if (c == null) {
               return null;
            }

            var2 = c.get();
         }

         var2 = var2;
      } else {
         var2 = this.r;
      }

      return var2;
   }

   private com.larpclient.loader.i B() {
      boolean var1 = wm.h;
      com.larpclient.loader.i var2;
      if (A) {
         var2 = w;
         if (!var1) {
            if (w == null) {
               return null;
            }

            var2 = w.get();
         }

         var2 = var2;
      } else {
         var2 = this.r;
      }

      return var2;
   }

   public static void m(Supplier<com.larpclient.loader.i> var0, Supplier<com.larpclient.loader.i> var1) {
      if (!A) {
         throw new IllegalStateException("The streamed XRay host requires its bootstrap marker");
      }

      c = Objects.requireNonNull(var0);
      w = Objects.requireNonNull(var1);
   }

   public static boolean g() {
      return W;
   }

   public static boolean u() {
      boolean var0 = wm.h;
      boolean var10000 = W;
      if (!var0) {
         if (!W) {
            return false;
         }

         var10000 = M.equals("See Through");
      }

      if (var0) {
         return var10000;
      }

      if (var10000) {
         return true;
      }

      var10000 = M.equals("Both");
      return var0 ? var10000 : var10000;
   }

   public static boolean s() {
      return T;
   }

   public static boolean n() {
      boolean var0 = wm.h;
      boolean var10000 = W;
      if (!var0) {
         if (!W) {
            return false;
         }

         var10000 = M.equals("ESP Outline");
      }

      if (var0) {
         return var10000;
      }

      if (var10000) {
         return true;
      }

      var10000 = M.equals("Both");
      return var0 ? var10000 : var10000;
   }

   public static boolean p(Block var0) {
      return q.contains(var0);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }
}
