package com.larpclient;

import com.larpclient.module.Module;
import com.larpclient.module.w7;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult.Type;

public final class pv extends pa {
   private static final int C = 34;
   private static final int v = 22;
   private final Screen R;
   private final w7 H;
   private final LinkedHashMap<String, Integer> M;
   private final List<pv.b> z;
   private final List<ab> V;
   private List<pv.b> D;
   private a_ q;
   private am B;
   private am X;
   private am I;
   private am K;
   private am c;
   private am Y;
   private am Z;
   private String u;
   private String F;
   private boolean t;
   private int b;
   private int m;
   private int n;
   private int Q;
   private int E;
   private int O;
   private int W;
   private int l;
   private int d;
   private final sk o;
   private static  String[] a;
   private static  String[] e;

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public pv(Screen var1, w7 var2) {
      java.lang.Object var10 = null;
      super("Choose blocks");
      boolean var10000 = mz.Y;
      this.z = new ArrayList<>();
      this.V = new ArrayList<>();
      this.D = List.of();
      this.u = "";
      this.F = "";
      this.o = new sk(0.0);
      this.R = var1;
      this.H = var2;
      boolean var3 = var10000;
      this.M = new LinkedHashMap<>(var2.y());
      HashSet var4 = new HashSet();
      Iterator var5 = BuiltInRegistries.BLOCK.iterator();

      label61: {
         label60: {
            while (true) {
               if (var5.hasNext()) {
                  Block var6 = (Block)var5.next();
                  var10 = var6;
                  if (var3) {
                     break;
                  }

                  if (var6.defaultBlockState().isAir()) {
                     continue;
                  }

                  String var7 = BuiltInRegistries.BLOCK.getKey(var6).toString();
                  String var8 = var6.getName().getString();
                  var4.add(var7);
                  this.z.add(new pv.b(var7, var8, var6, new ItemStack(var6.asItem()), (var8 + " " + var7).toLowerCase(Locale.ROOT).replace('_', ' ')));
                  if (!var3) {
                     continue;
                  }

                  var5 = this.M.keySet().iterator();
               } else {
                  var5 = this.M.keySet().iterator();
               }

               if (!var5.hasNext()) {
                  break label60;
               }

               var10 = var5.next();
               break;
            }

            while (true) {
               String var9 = (String)var10;
               if (var3) {
                  break label61;
               }

               if (!var3 && !var4.contains(var9)) {
                  this.z.add(new pv.b(var9, var9 + " (unavailable)", null, ItemStack.EMPTY, var9.replace('_', ' ')));
               }

               if (var3 || !var5.hasNext()) {
                  break;
               }

               var10 = var5.next();
            }
         }

         this.z.sort(Comparator.comparing(pv.b::name, String.CASE_INSENSITIVE_ORDER).thenComparing(pv.b::id));
      }

      boolean var10001 = this.M.isEmpty();
      if (!var3) {
         var10001 = !var10001;
      }

      this.t = var10001;
      this.o.L(1.0, 200);
      gw.a(a(1779, -21611), "Opened Block ESP picker; draft size={}", this.M.size());
   }

   protected void init() {
      java.util.LinkedHashMap<java.lang.String,java.lang.Integer> var7 = null;
      boolean var10000 = mz.Y;
      this.i();
      boolean var1 = var10000;
      this.V.clear();
      this.n = Math.max(1, Math.min(700, this.width - 24));
      this.Q = Math.max(1, Math.min(500, this.height - 20));
      this.b = (this.width - this.n) / 2;
      pv var5 = this;
      int var10001 = this.height;
      if (!var1) {
         this.m = (this.height - this.Q) / 2;
         var5 = this;
         var10001 = this.n >= 440 ? 2 : 1;
      }

      var5.W = var10001;
      this.E = this.m + 111;
      this.O = this.m + this.Q - 66;
      this.l = Math.max(1, (this.O - this.E) / 34);
      this.q = new a_("Search blocks or namespace:block...", var1x -> {
         boolean var2x = mz.Y;
         this.u = var1x;
         if (!var2x) {
            this.d = 0;
            if (!var1x.isBlank()) {
               this.t = false;
            }

            this.Y();
         }
      }, 96);
      this.q.h = this.u;
      this.q.bounds(this.b + 12, this.m + 40, this.n - 24);
      this.q.x = 24;
      this.s.add(this.q);
      this.B = this.b("Selected", () -> {
         boolean var1x = mz.Y;
         boolean var10001x = this.t;
         if (!var1x) {
            var10001x = !this.t;
         }

         this.t = var10001x;
         this.d = 0;
         this.Y();
      });
      this.X = this.b("Add looked-at", () -> {
         pv var10000x;
         boolean var1x = mz.Y;
         var10000x = this;
         label24:
         if (!var1x) {
            if (this.minecraft.level != null) {
               var10000x = this;
               if (var1x) {
                  break label24;
               }

               if (this.minecraft.hitResult instanceof BlockHitResult var2x) {
                  if (var1x) {
                     return;
                  }

                  if (var2x.getType() == Type.BLOCK) {
                     Block var4x = this.minecraft.level.getBlockState(var2x.getBlockPos()).getBlock();
                     this.h(BuiltInRegistries.BLOCK.getKey(var4x).toString());
                     return;
                  }
               }
            }

            var10000x = this;
         }

         var10000x.F = "Look at a block first.";
      });
      this.I = this.b("Add all ores", () -> {
         boolean var10000x = mz.Y;
         Iterator var2x = this.z.iterator();
         boolean var1x = var10000x;

         while (true) {
            if (var2x.hasNext()) {
               pv.b var3x = (pv.b)var2x.next();
               if (var1x) {
                  break;
               }

               label79: {
                  pv.b var4x = var3x;
                  if (!var1x) {
                     if (var3x.block == null) {
                        break label79;
                     }

                     var4x = var3x;
                  }

                  String var5x = var4x.id;
                  String var10001x = "minecraft:";
                  if (!var1x) {
                     if (!var5x.startsWith(var10001x)) {
                        break label79;
                     }

                     var5x = var3x.id;
                     var10001x = "_ore";
                  }

                  label77: {
                     var10000x = var5x.endsWith(var10001x);
                     label58:
                     if (!var1x) {
                        if (!var10000x) {
                           var10000x = var3x.id.equals("minecraft:ancient_debris");
                           if (var1x) {
                              break label58;
                           }

                           if (!var10000x) {
                              break label79;
                           }
                        }

                        var7 = this.M;
                        if (var1x) {
                           break label77;
                        }

                        var10000x = this.M.containsKey(var3x.id);
                     }

                     if (var10000x || var1x) {
                        break label79;
                     }

                     var7 = this.M;
                  }

                  if (var7.size() < 48) {
                     this.M.put(var3x.id, 0);
                  }
               }

               if (!var1x) {
                  continue;
               }
            }

            this.F = this.M.size() >= 48 ? "Selection is full." : "";
            this.Y();
            break;
         }
      });
      this.K = this.b("Select results", () -> {
         boolean var10000x = mz.Y;
         Iterator var2x = this.D.iterator();
         boolean var1x = var10000x;

         while (true) {
            label24:
            if (var2x.hasNext()) {
               pv.b var3x = (pv.b)var2x.next();
               if (var1x) {
                  break;
               }

               if (!var1x) {
                  if (this.M.size() >= 48) {
                     this.F = "Selection is full; some results were not added.";
                     if (!var1x) {
                        break label24;
                     }
                  }

                  this.M.putIfAbsent(var3x.id, 0);
               }

               if (!var1x) {
                  continue;
               }
            }

            this.Y();
            break;
         }
      });
      this.c = this.b("Clear", () -> {
         this.M.clear();
         this.F = "";
         this.Y();
      });
      this.Y = this.b("Cancel", this::onClose);
      this.Z = this.b("Done", () -> {
         try {
            this.H.A(this.M);
            this.minecraft.gui.setScreen(this.R);
         } catch (IllegalArgumentException var2x) {
            this.F = var2x.getMessage();
         }
      });
      this.Z.m = true;
      int var2 = (this.n - 32) / 3;
      this.B.bounds(this.b + 12, this.m + 73, var2);
      this.X.bounds(this.b + 16 + var2, this.m + 73, var2);
      this.I.bounds(this.b + 20 + var2 * 2, this.m + 73, var2);
      int var3 = this.m + this.Q - 31;
      int var4 = (this.n - 36) / 4;
      this.K.bounds(this.b + 12, var3, var4);
      this.c.bounds(this.b + 16 + var4, var3, var4);
      this.Y.bounds(this.b + 20 + var4 * 2, var3, var4);
      this.Z.bounds(this.b + 24 + var4 * 3, var3, var4);
      this.Y();
      this.k = this.q;
      this.q.G = true;
      if (Module.Z) {
         mz.Y = !var1;
      }
   }

   private am b(String var1, Runnable var2) {
      am var3 = new am(var1, var2);
      this.s.add(var3);
      return var3;
   }

   private void h(String var1) {
      boolean var2 = mz.Y;
      pv var10000 = this;
      if (!var2) {
         if (this.M.containsKey(var1)) {
            this.F = "Already selected.";
            return;
         }

         var10000 = this;
      }

      if (!var2) {
         if (var10000.M.size() >= 48) {
            this.F = "Selection is full; remove a block first.";
            return;
         }

         this.M.put(var1, 0);
         this.F = "";
         var10000 = this;
      }

      var10000.Y();
   }

   private void Y() {
      String[] var1 = this.u.strip().toLowerCase(Locale.ROOT).replace('_', ' ').split("\\s+");
      this.D = this.z.stream().filter(var1x -> {
         boolean var2 = mz.Y;
         boolean var10000 = this.t;
         if (!var2) {
            if (this.t) {
               var10000 = this.M.containsKey(var1x.id);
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
      }).filter(var1x -> Arrays.stream(var1).allMatch(var1x.search::contains)).sorted(Comparator.comparing(var1x -> {
         boolean var2 = mz.Y;
         boolean var10000 = this.M.containsKey(var1x.id);
         if (!var2) {
            var10000 = !var10000;
         }

         return var10000;
      })).toList();
      this.d = Math.clamp(this.d, 0, Math.max(0, (this.D.size() + this.W - 1) / this.W - this.l));
      this.B.D = this.t;
      this.b();
   }

   private void b() {
      boolean var1;
      pv var10000;
      var1 = mz.Y;
      var10000 = this;
      label27:
      if (!var1) {
         if (this.k != null) {
            var10000 = this;
            if (var1) {
               break label27;
            }

            if (this.V.contains(this.k)) {
               this.k.blur();
               this.k = null;
            }
         }

         this.s.removeAll(this.V);
         this.V.clear();
         var10000 = this;
      }

      int var2 = (var10000.n - 28) / this.W;
      int var3 = this.d * this.W;

      while (var3 < Math.min(this.D.size(), (this.d + this.l) * this.W)) {
         pv.r var4 = new pv.r(this.D.get(var3));
         int var5 = var3 - this.d * this.W;
         var4.bounds(this.b + 12 + var5 % this.W * var2, this.E + var5 / this.W * 34, var2 - 4);
         var4.x = 30;
         this.V.add(var4);
         this.s.add(var4);
         var3++;
         if (var1) {
            break;
         }
      }
   }

   private int S(pv.b var1) {
      boolean var10000 = mz.Y;
      int var3 = this.M.getOrDefault(var1.id, 0);
      boolean var2 = var10000;
      int var10001 = var3;
      if (!var2) {
         if (var3 != 0) {
            var10001 = var3;
         } else {
            pv.b var4 = var1;
            if (!var2) {
               if (var1.block == null) {
                  return 0xFF000000 | 8421504;
               }

               var4 = var1;
            }

            var10001 = w7.r(var4.block);
         }
      }

      return 0xFF000000 | var10001;
   }

   private void v(pv.b var1, int var2) {
      int var4 = this.M.getOrDefault(var1.id, 0);
      int var5 = -1;
      boolean var3 = mz.Y;
      int var6 = 0;

      int var10000;
      while (true) {
         if (var6 < w7.X.length) {
            var10000 = w7.X[var6];
            if (var3) {
               break;
            }

            label29: {
               if (!var3) {
                  if (var10000 != var4) {
                     break label29;
                  }

                  var10000 = var6;
               }

               var5 = var10000;
            }

            var6++;
            if (!var3) {
               continue;
            }
         }

         var10000 = Math.floorMod(var5 + 1 + var2, w7.X.length + 1) - 1;
         break;
      }

      var6 = var10000;
      int var10002 = var6;
      if (!var3) {
         var10002 = var6 < 0 ? 0 : w7.X[var6];
      }

      this.M.put(var1.id, var10002);
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void extractRenderState(GuiGraphicsExtractor var1, int var2, int var3, float var4) {
      java.lang.String var30 = null;
      boolean var10000 = mz.Y;
      double var6 = this.o.L(1.0, 200);
      boolean var5 = var10000;
      qo.M(var1, 0, 0, this.width, this.height, -1609560044);
      g5 var8 = g5.C(var6);

      try {
         hm.g(var1, this.b, this.m, this.n, this.Q, mk.u, mk.l, 0.6);
         ri.W(var1, "Choose blocks", this.b + 12, this.m + 12, mk.a, ri.r.l);
         String var9 = this.M.size() + " / 48";
         ri.N(var1, var9, this.b + this.n - 12 - ri.J(var9), this.m + 16, mk.D);

         label136: {
            for (ab var11 : this.s) {
               if (var5) {
                  break label136;
               }

               if (!this.V.contains(var11)) {
                  var11.render(var1, var2, var3);
               }

               if (var5) {
                  break;
               }
            }

            var1.enableScissor(this.b + 8, this.E, this.b + this.n - 8, this.O);
         }

         boolean var16 = false /* VF: Semaphore variable */;

         label150: {
            try {
               var16 = true;
               Iterator var20 = this.V.iterator();

               while (true) {
                  if (var20.hasNext()) {
                     ab var22 = (ab)var20.next();
                     if (var5) {
                        var16 = false;
                        break label150;
                     }

                     var22.render(var1, var2, var3);
                     if (!var5) {
                        continue;
                     }

                     var16 = false;
                     break;
                  }

                  var16 = false;
                  break;
               }
            } finally {
               if (var16) {
                  var1.disableScissor();
               }
            }

            var1.disableScissor();
         }

         List var28 = this.D;
         if (!var5) {
            if (this.D.isEmpty()) {
               ri.N(var1, this.t ? "No blocks selected yet. Search to add some." : "No matching blocks", this.b + 16, this.E + 12, mk.D);
            }

            var28 = this.D;
         }

         label157: {
            int var21 = (var28.size() + this.W - 1) / this.W * 34;
            hm.R(var1, this.b + this.n - 7, this.E, Math.max(1, this.O - this.E), var21, this.d * 34);
            pv var29 = this;
            if (!var5) {
               if (!this.F.isEmpty()) {
                  var30 = this.F;
                  break label157;
               }

               var29 = this;
            }

            var30 = var29.D.size() + " results. Click a block to toggle it, click its swatch to change the color. Escape cancels.";
         }

         String var23 = var30;
         String var10001 = ri.m(var23, this.n - 24, ri.r.d);
         int var10002 = this.b + 12;
         int var10003 = this.m;
         int var10004 = this.Q;
         if (!var5) {
            var10003 = this.m + this.Q - 50;
            var10004 = this.F.isEmpty() ? mk.D : -24915;
         }

         ri.W(var1, var10001, var10002, var10003, var10004, ri.r.d);
         if (var5) {
            return;
         }
      } catch (Throwable var19) {
         if (!var5 && var8 != null) {
            try {
               var8.close();
            } catch (Throwable var17) {
               var19.addSuppressed(var17);
            }
         }

         throw var19;
      }

      if (var8 != null) {
         var8.close();
      }
   }

   @Override
   protected boolean accepts(ab var1, double var2, double var4) {
      boolean var6 = mz.Y;
      pv var10000 = this;
      if (!var6) {
         if (!super.accepts(var1, var2, var4)) {
            return false;
         }

         var10000 = this;
      }

      byte var7 = (byte)(var10000.V.contains(var1) ? 1 : 0);
      if (var6) {
         return (boolean)(var7 != 0);
      }

      if (var7 == 0) {
         return true;
      }

      double var8 = var4;
      int var10001 = this.E;
      if (!var6) {
         if (!(var4 >= this.E)) {
            return false;
         }

         var8 = var4;
         var10001 = this.O;
      }

      double var9;
      int var10 = (var9 = var8 - var10001) == 0.0 ? 0 : (var9 < 0.0 ? -1 : 1);
      return (boolean)(var6 ? (var10 != 0) : var10 < 0);
   }

   public boolean mouseScrolled(double var1, double var3, double var5, double var7) {
      boolean var9 = mz.Y;
      double var11;
      int var10000 = (var11 = var1 - this.b) == 0.0 ? 0 : (var11 < 0.0 ? -1 : 1);
      if (!var9) {
         if (var10000 >= 0) {
            double var12;
            var10000 = (var12 = var1 - (this.b + this.n)) == 0.0 ? 0 : (var12 < 0.0 ? -1 : 1);
            if (var9) {
               return (boolean)(var10000 != 0);
            }

            if (var10000 < 0) {
               double var13;
               var10000 = (var13 = var3 - this.E) == 0.0 ? 0 : (var13 < 0.0 ? -1 : 1);
               if (var9) {
                  return (boolean)(var10000 != 0);
               }

               label26:
               if (var10000 >= 0) {
                  double var14;
                  var10000 = (var14 = var3 - this.O) == 0.0 ? 0 : (var14 < 0.0 ? -1 : 1);
                  if (!var9) {
                     if (var10000 >= 0) {
                        break label26;
                     }

                     this.d = this.d - (int)Math.signum(var7) * 2;
                     this.Y();
                     var10000 = 1;
                  }

                  return (boolean)(var10000 != 0);
               }
            }
         }

         var10000 = 0;
      }

      return (boolean)(var10000 != 0);
   }

   @Override
   public boolean keyPressed(KeyEvent var1) {
      boolean var2 = mz.Y;
      int var3 = gk.t(var1);
      if (!var2) {
         if (var3 != 256) {
            label87: {
               pv var10000 = this;
               if (!var2) {
                  if (this.k != this.q) {
                     int var4 = var3;
                     if (!var2) {
                        if (var3 == 266) {
                           break label87;
                        }

                        var4 = var3;
                     }

                     if (!var2) {
                        if (var4 == 267) {
                           break label87;
                        }

                        var4 = var3;
                     }

                     if (!var2) {
                        if (var4 == 264) {
                           break label87;
                        }

                        var4 = var3;
                     }

                     if (var2) {
                        return (boolean)(var4 != 0);
                     }

                     if (var4 == 265) {
                        break label87;
                     }
                  }

                  var10000 = this;
               }

               return var10000.keyPressed(var1);
            }

            int var10002;
            label81: {
               var10002 = var3;
               if (!var2) {
                  if (var3 == 266) {
                     var10002 = -this.l;
                     break label81;
                  }

                  var10002 = var3;
               }

               if (!var2) {
                  if (var10002 == 267) {
                     var10002 = this.l;
                     break label81;
                  }

                  var10002 = var3;
               }

               if (!var2) {
                  var10002 = var10002 == 264 ? 1 : -1;
               }
            }

            this.d += var10002;
            this.Y();
            return true;
         }

         this.onClose();
      }

      return true;
   }

   public void onClose() {
      gw.a("ESP", "Block ESP picker draft discarded");
      this.minecraft.gui.setScreen(this.R);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   private record b(String id, String name, Block block, ItemStack icon, String search) {
   }

   private final class r extends ab {
      private final pv.b b;
      private final sk V = new sk(0.0);
      private static  String[] a;
      private static  String[] c;

      r(pv.b var2) {
         this.b = var2;
      }

      private boolean Y(double var1, double var3) {
         boolean var5;
         double var6;
         int var10001;
         byte var10002;
         label42: {
            var5 = mz.Y;
            byte var10000 = (byte)(pv.this.M.containsKey(this.b.id) ? 1 : 0);
            if (!var5) {
               if (var10000 == 0) {
                  return false;
               }

               var6 = var1;
               var10001 = this.H + this.y;
               var10002 = 22;
               if (var5) {
                  break label42;
               }

               double var8;
               var10000 = (byte)((var8 = var1 - (var10001 - 22 - 6)) == 0.0 ? 0 : (var8 < 0.0 ? -1 : 1));
            }

            if (var10000 < 0) {
               return false;
            }

            var6 = var1;
            var10001 = this.H + this.y;
            var10002 = 4;
         }

         double var9;
         int var7 = (var9 = var6 - (var10001 - var10002)) == 0.0 ? 0 : (var9 < 0.0 ? -1 : 1);
         if (!var5) {
            if (var7 >= 0) {
               return false;
            }

            var7 = (this.contains(var1, var3) ? 1 : 0);
         }

         return (boolean)(var5 ? (var7 != 0) : var7 != 0);
      }

      @Override
      public void render(GuiGraphicsExtractor var1, int var2, int var3) {
      int var15 = 0;
      com.larpclient.pv.r var17 = null;
      java.lang.String var18 = null;
         boolean var4;
         byte var5;
         double var19;
         label130: {
            label129: {
               boolean var10000 = mz.Y;
               var5 = (byte)(pv.this.M.containsKey(this.b.id) ? 1 : 0);
               var4 = var10000;
               pv.r var10001 = this;
               if (!var4) {
                  if (this.contains(var2, var3)) {
                     break label129;
                  }

                  var10001 = this;
               }

               if (!var10001.G) {
                  var19 = 0.0;
                  break label130;
               }
            }

            var19 = 1.0;
         }

         double var6 = this.V.L(var19, 160);
         GuiGraphicsExtractor var13 = var1;
         int var20 = this.H;
         int var10002 = this.p;
         int var10003 = this.y;
         int var10004 = this.x;
         int var10005 = mk.v;
         int var10006 = var5;
         if (!var4) {
            var10006 = var5 != 0 ? mk.c : mk.P;
         }

         label120: {
            var10006 = gb.o(var10006, mk.N, var6 * 0.6);
            if (!var4) {
               hm.O(var1, var20, var10002, var10003, var10004, var10005, var10006);
               if (!this.b.icon.isEmpty()) {
                  var1.item(this.b.icon, this.H + 7, this.p + 7);
                  if (!var4) {
                     break label120;
                  }
               }

               var13 = var1;
               var20 = this.H + 9;
               var10002 = this.p + 9;
               var10003 = 12;
               var10004 = 12;
               var10005 = 4;
               var10006 = pv.this.S(this.b);
            }

            hm.O(var13, var20, var10002, var10003, var10004, var10005, var10006);
         }

         int var14 = this.y;
         byte var21 = 54;
         if (!var4) {
            var14 = this.y - 54;
            var21 = (byte)(var5 != 0 ? 22 : 0);
         }

         label133: {
            int var8 = var14 - var21;
            ri.N(var1, ri.G(this.b.name, var8), this.H + 29, this.p + 5, mk.a);
            ri.W(var1, ri.m(this.b.id, var8, ri.r.d), this.H + 29, this.p + 18, mk.D, ri.r.d);
            var15 = var5;
            label111:
            if (!var4) {
               if (var5 != 0) {
                  int var9 = this.H + this.y - 22 - 4;
                  int var10 = this.p + (this.x - 14) / 2;
                  int var16 = pv.this.M.getOrDefault(this.b.id, 0);
                  if (!var4) {
                     var16 = var16 == 0 ? 1 : 0;
                  }

                  int var11 = var16;
                  hm.O(var1, var9, var10, 14, 14, 4, pv.this.S(this.b));
                  bo.J(var1, var9, var10, 14.0F, 14.0F, 4.0F, gb.b(mk.G, 1.6), gb.b(mk.I, 2.0));
                  var15 = (this.Y(var2, var3) ? 1 : 0);
                  if (!var4) {
                     if (var15 != 0) {
                        bo.M(var1, var9 - 2, var10 - 2, 18.0F, 18.0F, 6.0F, gb.n(mk.a, 0.8));
                     }

                     var15 = var11;
                  }

                  if (var4) {
                     break label111;
                  }

                  if (var15 != 0) {
                     ri.W(var1, "A", var9 + 16, var10 + 3, mk.D, ri.r.d);
                  }
               }

               var17 = this;
               if (var4) {
                  break label133;
               }

               var15 = (this.G ? 1 : 0);
            }

            if (var15 != 0) {
               var17 = this;
               if (var4) {
                  break label133;
               }

               if (this.S) {
                  hm.B(var1, this.H, this.p, this.y, this.x, mk.v);
               }
            }

            var17 = this;
         }

         label136: {
            label137: {
               int var22 = var2;
               if (!var4) {
                  if (!var17.contains(var2, var3)) {
                     return;
                  }

                  var17 = this;
                  if (var4) {
                     break label137;
                  }

                  var22 = var2;
               }

               if (var17.Y(var22, var3)) {
                  var18 = "Marker color: "
                     + (pv.this.M.getOrDefault(this.b.id, 0) == 0 ? "Auto" : String.format(Locale.ROOT, "#%06X", pv.this.M.get(this.b.id)))
                     + ". Click for the next color, right-click for the previous.";
                  break label136;
               }

               var17 = this;
            }

            var18 = var17.b.id + (var5 != 0 ? " | Selected" : "") + (this.b.block == null ? " | Not registered in this game" : "");
         }

         String var12 = var18;
         var1.setTooltipForNextFrame(Component.literal(var12), var2, var3);
      }

      private void I() {
         boolean var2 = this.S;
         boolean var1 = mz.Y;
         pv.r var10000 = this;
         if (!var1) {
            if (pv.this.M.remove(this.b.id) == null && !var1) {
               if (pv.this.M.size() >= 48) {
                  pv.this.F = "Selection is full; remove a block first.";
                  return;
               }

               pv.this.M.put(this.b.id, 0);
            }

            pv.this.F = "";
            pv.this.Y();
            var10000 = this;
         }

         Iterator var3 = pv.this.V.iterator();

         while (true) {
            label50:
            if (var3.hasNext()) {
               ab var4 = (ab)var3.next();
               if (var1) {
                  break;
               }

               label57: {
                  var10000 = var4;
                  if (!var1) {
                     if (!(var4 instanceof pv.r)) {
                        break label57;
                     }

                     var10000 = var4;
                  }

                  pv.r var5 = var10000;
                  if (!var1) {
                     if (!var5.b.id.equals(this.b.id)) {
                        break label57;
                     }

                     pv.this.k = var5;
                     var5.G = true;
                     var5.S = var2;
                  }

                  if (!var1) {
                     break label50;
                  }
               }

               if (!var1) {
                  continue;
               }
            }

            bf.b(bf.z.x);
            break;
         }
      }

      @Override
      public boolean click(double var1, double var3, int var5) {
      int var7 = 0;
         boolean var6 = mz.Y;
         pv.r var10000 = this;
         if (!var6) {
            if (!this.contains(var1, var3)) {
               return false;
            }

            var10000 = this;
         }

         label60: {
            var7 = (var10000.Y(var1, var3) ? 1 : 0);
            label49:
            if (!var6) {
               if (var7 != 0) {
                  var7 = var5;
                  if (!var6) {
                     if (var5 == 0) {
                        break label60;
                     }

                     var7 = var5;
                  }

                  if (var6) {
                     break label49;
                  }

                  if (var7 == 1) {
                     break label60;
                  }
               }

               var7 = var5;
            }

            if (!var6) {
               if (var7 != 0) {
                  return false;
               }

               this.I();
               var7 = 1;
            }

            return (boolean)(var7 != 0);
         }

         int var10002 = var5;
         if (!var6) {
            var10002 = var5 == 1 ? -2 : 0;
         }

         pv.this.v(this.b, var10002);
         bf.b(bf.z.x);
         return true;
      }

      @Override
      public boolean key(int var1) {
         boolean var2 = mz.Y;
         int var10000 = (this.G ? 1 : 0);
         if (!var2) {
            if (!this.G) {
               return false;
            }

            var10000 = var1;
         }

         if (!var2) {
            label42:
            if (var10000 != 257) {
               var10000 = var1;
               if (!var2) {
                  if (var1 == 32) {
                     break label42;
                  }

                  var10000 = var1;
               }

               if (!var2) {
                  if (var10000 == 67) {
                     boolean var4 = pv.this.M.containsKey(this.b.id);
                     if (var2) {
                        return var4;
                     }

                     if (var4) {
                        pv.this.v(this.b, 0);
                        return true;
                     }
                  }

                  var10000 = 0;
               }

               return (boolean)(var10000 != 0);
            }

            this.I();
            var10000 = 1;
         }

         return (boolean)(var10000 != 0);
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static { /* Obfuscated string initialization removed. */ }

      private static String a(int var0, int var1) { return ""; }
   }
}
