package com.larpclient;

import com.larpclient.module.v3;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

public final class pj extends pa {
   private final Screen r;
   private final v3 F;
   private final boolean Y;
   private final LinkedHashSet<String> y;
   private final List<pj.t> p;
   private final List<ab> a;
   private List<pj.t> V;
   private a_ t;
   private am M;
   private am j;
   private am x;
   private am c;
   private am z;
   private am A;
   private am w;
   private String E;
   private String b;
   private boolean H;
   private boolean I;
   private int R;
   private int N;
   private int X;
   private int u;
   private int P;
   private int l;
   private int W;
   private int O;
   private int Z;
   private Set<String> o;
   private Map<String, Integer> C;
   private final sk D;
   private static  String[] d;
   private static  String[] e;

   public pj(Screen var1, v3 var2, boolean var3) {
      boolean var4 = mz.Y;
      super(var3 ? a(27097, 9365) : a(27081, 1327));
      this.p = new ArrayList<>();
      this.a = new ArrayList<>();
      this.V = List.of();
      this.E = "";
      this.b = "";
      this.o = Set.of();
      this.C = Map.of();
      this.D = new sk(0.0);
      this.r = var1;
      this.F = var2;
      this.Y = var3;
      this.y = new LinkedHashSet<>(var2.m(var3));
      Iterator var5 = BuiltInRegistries.ITEM.iterator();

      while (true) {
         if (var5.hasNext()) {
            Item var6 = (Item)var5.next();
            ItemStack var7 = new ItemStack(var6);
            if (var4) {
               break;
            }

            if (var7.isEmpty()) {
               continue;
            }

            String var8 = BuiltInRegistries.ITEM.getKey(var6).toString();
            String var9 = var7.getHoverName().getString();
            this.p.add(new pj.t(var8, var9, var7, (var9 + " " + var8).toLowerCase(Locale.ROOT).replace('_', ' ')));
            if (!var4) {
               continue;
            }
         }

         var5 = this.y.iterator();
         break;
      }

      while (true) {
         if (var5.hasNext()) {
            String var10 = (String)var5.next();
            if (var4) {
               break;
            }

            label37: {
               List var10000 = this.p;
               if (!var4) {
                  if (!this.p.stream().noneMatch(var1x -> var1x.id.equals(var10))) {
                     break label37;
                  }

                  var10000 = this.p;
               }

               var10000.add(new pj.t(var10, var10 + " (unavailable)", ItemStack.EMPTY, var10.replace('_', ' ')));
            }

            if (!var4) {
               continue;
            }
         }

         this.p.sort(Comparator.comparing(pj.t::name, String.CASE_INSENSITIVE_ORDER).thenComparing(pj.t::id));
         this.Z();
         this.D.L(1.0, 200);
         break;
      }

      gw.a(a(27099, -20573), a(27085, -14225), var3 ? a(27098, -5470) : a(27077, -25698), this.y.size());
   }

   private void Z() {
      boolean var1 = mz.Y;
      HashSet var2 = new HashSet();
      if (!var1) {
         pj var10000;
         label31: {
            if (this.minecraft.player != null) {
               int var3 = 0;

               while (var3 < 36) {
                  var10000 = this;
                  if (var1) {
                     break label31;
                  }

                  ItemStack var4 = this.minecraft.player.getInventory().getItem(var3);
                  if (!var1) {
                     if (!var4.isEmpty()) {
                        var2.add(BuiltInRegistries.ITEM.getKey(var4.getItem()).toString());
                     }

                     var3++;
                  }

                  if (var1) {
                     break;
                  }
               }
            }

            var10000 = this;
         }

         var10000.o = Set.copyOf(var2);
      }
   }

   protected void init() {
      this.i();
      boolean var10000 = mz.Y;
      this.a.clear();
      this.X = Math.max(1, Math.min(700, this.width - 24));
      boolean var1 = var10000;
      this.u = Math.max(1, Math.min(500, this.height - 20));
      this.R = (this.width - this.X) / 2;
      pj var5 = this;
      int var10001 = this.height - this.u;
      if (!var1) {
         this.N = var10001 / 2;
         var5 = this;
         var10001 = this.X >= 440 ? 2 : 1;
      }

      var5.W = var10001;
      this.P = this.N + 111;
      this.l = this.N + this.u - 66;
      this.O = Math.max(1, (this.l - this.P) / 34);
      this.t = new a_(a(27079, -6709), var1x -> {
         this.E = var1x;
         this.Z = 0;
         this.X();
      }, 96);
      this.t.h = this.E;
      this.t.bounds(this.R + 12, this.N + 40, this.X - 24);
      this.t.x = 24;
      this.s.add(this.t);
      this.M = this.G(a(27078, -31862), () -> {
         boolean var10000x = mz.Y;
         this.Z();
         boolean var1x = var10000x;
         boolean var10001x = this.H;
         if (!var1x) {
            var10001x = !this.H;
         }

         this.H = var10001x;
         this.Z = 0;
         this.X();
      });
      this.j = this.G(a(27080, -21350), () -> {
         boolean var1x = mz.Y;
         boolean var10001x = this.I;
         if (!var1x) {
            var10001x = !this.I;
         }

         this.I = var10001x;
         this.Z = 0;
         this.X();
      });
      this.x = this.G(a(27074, -979), () -> {
         pj var10000x;
         boolean var1x = mz.Y;
         var10000x = this;
         label17:
         if (!var1x) {
            if (this.minecraft.player != null) {
               var10000x = this;
               if (var1x) {
                  break label17;
               }

               if (!this.minecraft.player.getMainHandItem().isEmpty()) {
                  String var2x = BuiltInRegistries.ITEM.getKey(this.minecraft.player.getMainHandItem().getItem()).toString();
                  this.J(() -> {
                     LinkedHashSet var2xx = new LinkedHashSet<>(this.y);
                     var2xx.add(var2x);
                     this.E(var2xx);
                  });
                  return;
               }
            }

            var10000x = this;
         }

         var10000x.b = a(27083, 2841);
      });
      this.c = this.G(a(27084, 13288), () -> this.J(() -> {
         LinkedHashSet var1x = new LinkedHashSet<>(this.y);
         this.V.forEach(var1xx -> var1x.add(var1xx.id));
         this.E(var1x);
      }));
      this.z = this.G(a(27082, -26364), () -> this.J(this.y::clear));
      this.A = this.G(a(27072, 21814), this::onClose);
      this.w = this.G(a(27100, -28214), () -> {
         try {
            this.F.p(this.Y, this.y);
            this.F.l();
            gw.a(a(27087, 2493), a(27075, -17004), this.Y ? a(27102, 3712) : a(27096, -19440), this.y.size());
            this.minecraft.gui.setScreen(this.r);
         } catch (IllegalArgumentException var2x) {
            this.b = var2x.getMessage();
         }
      });
      this.w.m = true;
      int var2 = (this.X - 32) / 3;
      this.M.bounds(this.R + 12, this.N + 73, var2);
      this.j.bounds(this.R + 16 + var2, this.N + 73, var2);
      this.x.bounds(this.R + 20 + var2 * 2, this.N + 73, var2);
      int var3 = this.N + this.u - 31;
      int var4 = (this.X - 36) / 4;
      this.c.bounds(this.R + 12, var3, var4);
      this.z.bounds(this.R + 16 + var4, var3, var4);
      this.A.bounds(this.R + 20 + var4 * 2, var3, var4);
      this.w.bounds(this.R + 24 + var4 * 3, var3, var4);
      this.X();
      this.k = this.t;
      this.t.G = true;
   }

   private am G(String var1, Runnable var2) {
      am var3 = new am(var1, var2);
      this.s.add(var3);
      return var3;
   }

   private void E(Collection<String> var1) {
      List var2 = q5.H(var1);
      this.y.clear();
      this.y.addAll(var2);
   }

   private void J(Runnable var1) {
      try {
         var1.run();
         this.b = "";
         this.X();
      } catch (IllegalArgumentException var3) {
         this.b = var3.getMessage();
      }
   }

   private void X() {
      String[] var1 = this.E.strip().toLowerCase(Locale.ROOT).replace('_', ' ').split(a(27101, 14681));
      this.V = this.p.stream().filter(var1x -> {
         boolean var2 = mz.Y;
         boolean var10000 = this.H;
         if (!var2) {
            if (this.H) {
               var10000 = this.o.contains(var1x.id);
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
      }).filter(var1x -> {
         boolean var2 = mz.Y;
         boolean var10000 = this.I;
         if (!var2) {
            if (this.I) {
               var10000 = this.y.contains(var1x.id);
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
         boolean var10000 = this.y.contains(var1x.id);
         if (!var2) {
            var10000 = !var10000;
         }

         return var10000;
      })).toList();
      this.Z = Math.clamp(this.Z, 0, Math.max(0, (this.V.size() + this.W - 1) / this.W - this.O));
      this.M.D = this.H;
      this.j.D = this.I;
      this.r();
      this.o();
   }

   private void r() {
      boolean var10000 = mz.Y;
      q5.t var2 = this.F.r();
      boolean var1 = var10000;
      var10000 = var2.error().isEmpty();
      if (!var1) {
         var10000 = !var10000;
      }

      boolean var3 = var10000;
      q5.t var4 = new q5.t(
         var3 ? q5.I.getFirst() : var2.mode(),
         this.Y ? var2.selected() : this.y,
         this.Y ? this.y : var2.excluded(),
         var3 || var2.hotbar(),
         var3 || var2.named(),
         var3 || var2.enchanted(),
         var3 || var2.filled(),
         ""
      );
      HashMap var5 = new HashMap();
      if (!var1) {
         if (this.minecraft.player != null) {
            int var6 = 0;

            while (var6 < 36) {
               if (var1) {
                  return;
               }

               q5.u var7 = v3.h(this.minecraft.player.getInventory().getItem(var6), var6);
               if (!var1) {
                  if (var4.eligible(var7)) {
                     var5.merge(var7.id(), 1, Integer::sum);
                  }

                  var6++;
               }

               if (var1) {
                  break;
               }
            }
         }

         this.C = Map.copyOf(var5);
      }
   }

   private void o() {
      java.util.List<com.larpclient.ab> var6 = null;
      boolean var1 = mz.Y;
      pj var10000 = this;
      if (!var1) {
         label27: {
            if (this.k != null) {
               var6 = this.a;
               if (var1) {
                  break label27;
               }

               if (this.a.contains(this.k)) {
                  this.k.blur();
                  this.k = null;
               }
            }

            this.s.removeAll(this.a);
            var6 = this.a;
         }

         var6.clear();
         var10000 = this;
      }

      int var2 = (var10000.X - 28) / this.W;
      int var3 = this.Z * this.W;

      while (var3 < Math.min(this.V.size(), (this.Z + this.O) * this.W)) {
         pj.u var4 = new pj.u(this.V.get(var3));
         int var5 = var3 - this.Z * this.W;
         var4.bounds(this.R + 12 + var5 % this.W * var2, this.P + var5 / this.W * 34, var2 - 4);
         var4.x = 30;
         this.a.add(var4);
         this.s.add(var4);
         var3++;
         if (var1) {
            break;
         }
      }
   }

   public void extractRenderState(GuiGraphicsExtractor param1, int param2, int param3, float param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.IndexOutOfBoundsException: Index 0 out of bounds for length 0
      //   at java.base/jdk.internal.util.Preconditions.outOfBounds(Preconditions.java:100)
      //   at java.base/jdk.internal.util.Preconditions.outOfBoundsCheckIndex(Preconditions.java:106)
      //   at java.base/jdk.internal.util.Preconditions.checkIndex(Preconditions.java:302)
      //   at java.base/java.util.Objects.checkIndex(Objects.java:385)
      //   at java.base/java.util.ArrayList.remove(ArrayList.java:551)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.removeExceptionInstructionsEx(FinallyProcessor.java:1058)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.insertSemaphore(FinallyProcessor.java:351)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.iterateGraph(FinallyProcessor.java:98)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:185)
      //
      // Bytecode:
      // 000: aload 0
      // 001: getfield com/larpclient/pj.D Lcom/larpclient/sk;
      // 004: dconst_1
      // 005: sipush 200
      // 008: invokevirtual com/larpclient/sk.L (DI)D
      // 00b: dstore 6
      // 00d: getstatic com/larpclient/mz.Y Z
      // 010: aload 1
      // 011: bipush 0
      // 012: bipush 0
      // 013: aload 0
      // 014: getfield com/larpclient/pj.width I
      // 017: aload 0
      // 018: getfield com/larpclient/pj.height I
      // 01b: ldc_w -1609560044
      // 01e: invokestatic com/larpclient/qo.M (Lnet/minecraft/client/gui/GuiGraphicsExtractor;IIIII)V
      // 021: dload 6
      // 023: invokestatic com/larpclient/g5.C (D)Lcom/larpclient/g5;
      // 026: astore 8
      // 028: istore 5
      // 02a: aload 1
      // 02b: aload 0
      // 02c: getfield com/larpclient/pj.R I
      // 02f: aload 0
      // 030: getfield com/larpclient/pj.N I
      // 033: aload 0
      // 034: getfield com/larpclient/pj.X I
      // 037: aload 0
      // 038: getfield com/larpclient/pj.u I
      // 03b: getstatic com/larpclient/mk.u I
      // 03e: getstatic com/larpclient/mk.l I
      // 041: ldc2_w 0.6
      // 044: invokestatic com/larpclient/hm.g (Lnet/minecraft/client/gui/GuiGraphicsExtractor;IIIIIID)V
      // 047: aload 1
      // 048: aload 0
      // 049: getfield com/larpclient/pj.Y Z
      // 04c: ifeq 05b
      // 04f: sipush 27086
      // 052: sipush -22934
      // 055: invokestatic com/larpclient/pj.a (II)Ljava/lang/String;
      // 058: goto 064
      // 05b: sipush 27103
      // 05e: sipush 32426
      // 061: invokestatic com/larpclient/pj.a (II)Ljava/lang/String;
      // 064: aload 0
      // 065: getfield com/larpclient/pj.R I
      // 068: bipush 12
      // 06a: iadd
      // 06b: aload 0
      // 06c: getfield com/larpclient/pj.N I
      // 06f: bipush 12
      // 071: iadd
      // 072: getstatic com/larpclient/mk.a I
      // 075: getstatic com/larpclient/ri$r.l Lcom/larpclient/ri$r;
      // 078: invokestatic com/larpclient/ri.W (Lnet/minecraft/client/gui/GuiGraphicsExtractor;Ljava/lang/String;IIILcom/larpclient/ri$r;)V
      // 07b: aload 0
      // 07c: getfield com/larpclient/pj.y Ljava/util/LinkedHashSet;
      // 07f: invokevirtual java/util/LinkedHashSet.size ()I
      // 082: invokedynamic makeConcatWithConstants (I)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001 / 32" ]
      // 087: astore 9
      // 089: aload 1
      // 08a: aload 9
      // 08c: aload 0
      // 08d: getfield com/larpclient/pj.R I
      // 090: aload 0
      // 091: getfield com/larpclient/pj.X I
      // 094: iadd
      // 095: bipush 12
      // 097: isub
      // 098: aload 9
      // 09a: invokestatic com/larpclient/ri.J (Ljava/lang/String;)I
      // 09d: isub
      // 09e: aload 0
      // 09f: getfield com/larpclient/pj.N I
      // 0a2: bipush 16
      // 0a4: iadd
      // 0a5: getstatic com/larpclient/mk.D I
      // 0a8: invokestatic com/larpclient/ri.N (Lnet/minecraft/client/gui/GuiGraphicsExtractor;Ljava/lang/String;III)V
      // 0ab: aload 0
      // 0ac: getfield com/larpclient/pj.s Ljava/util/List;
      // 0af: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 0b4: astore 10
      // 0b6: aload 10
      // 0b8: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 0bd: ifeq 0ec
      // 0c0: aload 10
      // 0c2: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 0c7: iload 5
      // 0c9: ifne 127
      // 0cc: checkcast com/larpclient/ab
      // 0cf: astore 11
      // 0d1: aload 0
      // 0d2: getfield com/larpclient/pj.a Ljava/util/List;
      // 0d5: aload 11
      // 0d7: invokeinterface java/util/List.contains (Ljava/lang/Object;)Z 2
      // 0dc: ifne 0e7
      // 0df: aload 11
      // 0e1: aload 1
      // 0e2: iload 2
      // 0e3: iload 3
      // 0e4: invokevirtual com/larpclient/ab.render (Lnet/minecraft/client/gui/GuiGraphicsExtractor;II)V
      // 0e7: iload 5
      // 0e9: ifeq 0b6
      // 0ec: aload 1
      // 0ed: aload 0
      // 0ee: getfield com/larpclient/pj.R I
      // 0f1: bipush 8
      // 0f3: iadd
      // 0f4: aload 0
      // 0f5: getfield com/larpclient/pj.P I
      // 0f8: aload 0
      // 0f9: getfield com/larpclient/pj.R I
      // 0fc: aload 0
      // 0fd: getfield com/larpclient/pj.X I
      // 100: iadd
      // 101: bipush 8
      // 103: isub
      // 104: aload 0
      // 105: getfield com/larpclient/pj.l I
      // 108: invokevirtual net/minecraft/client/gui/GuiGraphicsExtractor.enableScissor (IIII)V
      // 10b: aload 0
      // 10c: getfield com/larpclient/pj.a Ljava/util/List;
      // 10f: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 114: astore 10
      // 116: aload 10
      // 118: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 11d: ifeq 13e
      // 120: aload 10
      // 122: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 127: checkcast com/larpclient/ab
      // 12a: astore 11
      // 12c: iload 5
      // 12e: ifne 142
      // 131: aload 11
      // 133: aload 1
      // 134: iload 2
      // 135: iload 3
      // 136: invokevirtual com/larpclient/ab.render (Lnet/minecraft/client/gui/GuiGraphicsExtractor;II)V
      // 139: iload 5
      // 13b: ifeq 116
      // 13e: aload 1
      // 13f: invokevirtual net/minecraft/client/gui/GuiGraphicsExtractor.disableScissor ()V
      // 142: goto 14e
      // 145: astore 12
      // 147: aload 1
      // 148: invokevirtual net/minecraft/client/gui/GuiGraphicsExtractor.disableScissor ()V
      // 14b: aload 12
      // 14d: athrow
      // 14e: aload 0
      // 14f: getfield com/larpclient/pj.V Ljava/util/List;
      // 152: iload 5
      // 154: ifne 181
      // 157: invokeinterface java/util/List.isEmpty ()Z 1
      // 15c: ifeq 17d
      // 15f: aload 1
      // 160: sipush 27076
      // 163: sipush -7820
      // 166: invokestatic com/larpclient/pj.a (II)Ljava/lang/String;
      // 169: aload 0
      // 16a: getfield com/larpclient/pj.R I
      // 16d: bipush 16
      // 16f: iadd
      // 170: aload 0
      // 171: getfield com/larpclient/pj.P I
      // 174: bipush 12
      // 176: iadd
      // 177: getstatic com/larpclient/mk.D I
      // 17a: invokestatic com/larpclient/ri.N (Lnet/minecraft/client/gui/GuiGraphicsExtractor;Ljava/lang/String;III)V
      // 17d: aload 0
      // 17e: getfield com/larpclient/pj.V Ljava/util/List;
      // 181: invokeinterface java/util/List.size ()I 1
      // 186: aload 0
      // 187: getfield com/larpclient/pj.W I
      // 18a: iadd
      // 18b: bipush 1
      // 18c: isub
      // 18d: aload 0
      // 18e: getfield com/larpclient/pj.W I
      // 191: idiv
      // 192: bipush 34
      // 194: imul
      // 195: istore 10
      // 197: aload 1
      // 198: aload 0
      // 199: getfield com/larpclient/pj.R I
      // 19c: aload 0
      // 19d: getfield com/larpclient/pj.X I
      // 1a0: iadd
      // 1a1: bipush 7
      // 1a3: isub
      // 1a4: aload 0
      // 1a5: getfield com/larpclient/pj.P I
      // 1a8: bipush 1
      // 1a9: aload 0
      // 1aa: getfield com/larpclient/pj.l I
      // 1ad: aload 0
      // 1ae: getfield com/larpclient/pj.P I
      // 1b1: isub
      // 1b2: invokestatic java/lang/Math.max (II)I
      // 1b5: iload 10
      // 1b7: aload 0
      // 1b8: getfield com/larpclient/pj.Z I
      // 1bb: bipush 34
      // 1bd: imul
      // 1be: invokestatic com/larpclient/hm.R (Lnet/minecraft/client/gui/GuiGraphicsExtractor;IIIII)V
      // 1c1: aload 0
      // 1c2: iload 5
      // 1c4: ifne 1d8
      // 1c7: getfield com/larpclient/pj.b Ljava/lang/String;
      // 1ca: invokevirtual java/lang/String.isEmpty ()Z
      // 1cd: ifne 1d7
      // 1d0: aload 0
      // 1d1: getfield com/larpclient/pj.b Ljava/lang/String;
      // 1d4: goto 202
      // 1d7: aload 0
      // 1d8: getfield com/larpclient/pj.V Ljava/util/List;
      // 1db: invokeinterface java/util/List.size ()I 1
      // 1e0: aload 0
      // 1e1: getfield com/larpclient/pj.C Ljava/util/Map;
      // 1e4: invokeinterface java/util/Map.values ()Ljava/util/Collection; 1
      // 1e9: invokeinterface java/util/Collection.stream ()Ljava/util/stream/Stream; 1
      // 1ee: invokedynamic applyAsInt ()Ljava/util/function/ToIntFunction; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)I, java/lang/Integer.intValue ()I, (Ljava/lang/Integer;)I ]
      // 1f3: invokeinterface java/util/stream/Stream.mapToInt (Ljava/util/function/ToIntFunction;)Ljava/util/stream/IntStream; 2
      // 1f8: invokeinterface java/util/stream/IntStream.sum ()I 1
      // 1fd: invokedynamic makeConcatWithConstants (II)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001 results, \u0001 eligible inventory stacks. Escape cancels." ]
      // 202: astore 11
      // 204: aload 1
      // 205: aload 11
      // 207: aload 0
      // 208: getfield com/larpclient/pj.X I
      // 20b: bipush 24
      // 20d: isub
      // 20e: getstatic com/larpclient/ri$r.d Lcom/larpclient/ri$r;
      // 211: invokestatic com/larpclient/ri.m (Ljava/lang/String;ILcom/larpclient/ri$r;)Ljava/lang/String;
      // 214: aload 0
      // 215: getfield com/larpclient/pj.R I
      // 218: bipush 12
      // 21a: iadd
      // 21b: aload 0
      // 21c: getfield com/larpclient/pj.N I
      // 21f: aload 0
      // 220: getfield com/larpclient/pj.u I
      // 223: iadd
      // 224: bipush 50
      // 226: iload 5
      // 228: ifne 239
      // 22b: isub
      // 22c: aload 0
      // 22d: getfield com/larpclient/pj.b Ljava/lang/String;
      // 230: invokevirtual java/lang/String.isEmpty ()Z
      // 233: ifeq 23c
      // 236: getstatic com/larpclient/mk.D I
      // 239: goto 23f
      // 23c: sipush -24915
      // 23f: getstatic com/larpclient/ri$r.d Lcom/larpclient/ri$r;
      // 242: invokestatic com/larpclient/ri.W (Lnet/minecraft/client/gui/GuiGraphicsExtractor;Ljava/lang/String;IIILcom/larpclient/ri$r;)V
      // 245: iload 5
      // 247: ifne 254
      // 24a: aload 8
      // 24c: ifnull 277
      // 24f: aload 8
      // 251: invokevirtual com/larpclient/g5.close ()V
      // 254: goto 277
      // 257: astore 9
      // 259: iload 5
      // 25b: ifne 268
      // 25e: aload 8
      // 260: ifnull 274
      // 263: aload 8
      // 265: invokevirtual com/larpclient/g5.close ()V
      // 268: goto 274
      // 26b: astore 10
      // 26d: aload 9
      // 26f: aload 10
      // 271: invokevirtual java/lang/Throwable.addSuppressed (Ljava/lang/Throwable;)V
      // 274: aload 9
      // 276: athrow
      // 277: return
      // try (120 -> 140): 143 null
      // try (143 -> 144): 143 null
      // try (20 -> 258): 263 java/lang/Throwable
      // try (268 -> 270): 271 java/lang/Throwable
   }

   @Override
   protected boolean accepts(ab var1, double var2, double var4) {
      boolean var6 = mz.Y;
      pj var10000 = this;
      if (!var6) {
         if (!super.accepts(var1, var2, var4)) {
            return false;
         }

         var10000 = this;
      }

      byte var7 = (byte)(var10000.a.contains(var1) ? 1 : 0);
      if (var6) {
         return (boolean)(var7 != 0);
      }

      if (var7 == 0) {
         return true;
      }

      double var8 = var4;
      pj var10001 = this;
      if (!var6) {
         if (!(var4 >= this.P)) {
            return false;
         }

         var8 = var4;
         var10001 = this;
      }

      double var9;
      int var10 = (var9 = var8 - var10001.l) == 0.0 ? 0 : (var9 < 0.0 ? -1 : 1);
      return (boolean)(var6 ? (var10 != 0) : var10 < 0);
   }

   @Override
   public boolean mouseClicked(MouseButtonEvent var1, boolean var2) {
      return super.mouseClicked(var1, var2);
   }

   public boolean mouseScrolled(double var1, double var3, double var5, double var7) {
      boolean var9 = mz.Y;
      double var11;
      int var10000 = (var11 = var1 - this.R) == 0.0 ? 0 : (var11 < 0.0 ? -1 : 1);
      if (!var9) {
         if (var10000 >= 0) {
            double var12;
            var10000 = (var12 = var1 - (this.R + this.X)) == 0.0 ? 0 : (var12 < 0.0 ? -1 : 1);
            if (var9) {
               return (boolean)(var10000 != 0);
            }

            if (var10000 < 0) {
               double var13;
               var10000 = (var13 = var3 - this.P) == 0.0 ? 0 : (var13 < 0.0 ? -1 : 1);
               if (var9) {
                  return (boolean)(var10000 != 0);
               }

               label26:
               if (var10000 >= 0) {
                  double var14;
                  var10000 = (var14 = var3 - this.l) == 0.0 ? 0 : (var14 < 0.0 ? -1 : 1);
                  if (!var9) {
                     if (var10000 >= 0) {
                        break label26;
                     }

                     this.Z = this.Z - (int)Math.signum(var7) * 2;
                     this.X();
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
      net.minecraft.client.input.KeyEvent var6 = null;
      net.minecraft.client.input.KeyEvent var8 = null;
      boolean var2 = mz.Y;
      int var10000 = gk.t(var1);
      if (!var2) {
         if (var10000 != 256) {
            label97: {
               pj var3 = this;
               if (!var2) {
                  if (this.k != this.t) {
                     KeyEvent var4 = var1;
                     if (!var2) {
                        if (gk.t(var1) == 266) {
                           break label97;
                        }

                        var4 = var1;
                     }

                     label86: {
                        var10000 = gk.t(var4);
                        if (!var2) {
                           if (var10000 == 267) {
                              break label97;
                           }

                           var6 = var1;
                           if (var2) {
                              break label86;
                           }

                           var10000 = gk.t(var1);
                        }

                        if (var10000 == 264) {
                           break label97;
                        }

                        var6 = var1;
                     }

                     var10000 = gk.t(var6);
                     if (var2) {
                        return (boolean)(var10000 != 0);
                     }

                     if (var10000 == 265) {
                        break label97;
                     }
                  }

                  var3 = this;
               }

               return var3.keyPressed(var1);
            }

            int var9;
            int var10001;
            label50: {
               label88: {
                  var10001 = this.Z;
                  var9 = gk.t(var1);
                  if (!var2) {
                     if (var9 == 266) {
                        var9 = -this.O;
                        break label50;
                     }

                     var8 = var1;
                     if (var2) {
                        break label88;
                     }

                     var9 = gk.t(var1);
                  }

                  if (var9 == 267) {
                     var9 = this.O;
                     break label50;
                  }

                  var8 = var1;
               }

               var9 = gk.t(var8);
               if (!var2) {
                  var9 = var9 == 264 ? 1 : -1;
               }
            }

            this.Z = var10001 + var9;
            this.X();
            return true;
         }

         this.onClose();
         var10000 = 1;
      }

      return (boolean)(var10000 != 0);
   }

   public void onClose() {
      gw.a(a(27087, 2493), a(27073, 8142));
      this.minecraft.gui.setScreen(this.r);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   private record t(String id, String name, ItemStack icon, String search) {
   }

   private final class u extends ab {
      private final pj.t Q;
      private final sk Z = new sk(0.0);
      private static  String[] a;
      private static  String[] b;

      u(pj.t var2) {
         this.Q = var2;
      }

      @Override
      public void render(GuiGraphicsExtractor var1, int var2, int var3) {
      java.lang.String var11 = null;
      java.lang.String var14 = null;
         boolean var4;
         byte var5;
         double var12;
         label101: {
            label100: {
               boolean var10000 = mz.Y;
               var5 = (byte)(pj.this.y.contains(this.Q.id) ? 1 : 0);
               var4 = var10000;
               pj.u var10001 = this;
               if (!var4) {
                  if (this.contains(var2, var3)) {
                     break label100;
                  }

                  var10001 = this;
               }

               if (!var10001.G) {
                  var12 = 0.0;
                  break label101;
               }
            }

            var12 = 1.0;
         }

         double var6 = this.Z.L(var12, 160);
         byte var10006 = var5;
         if (!var4) {
            var10006 = (byte)(var5 != 0 ? mk.c : mk.P);
         }

         hm.O(var1, this.H, this.p, this.y, this.x, mk.v, gb.o(var10006, mk.N, var6 * 0.6));
         if (!var4) {
            if (!this.Q.icon.isEmpty()) {
               var1.item(this.Q.icon, this.H + 7, this.p + 7);
            }

            ri.N(var1, ri.G(this.Q.name, this.y - 54), this.H + 29, this.p + 5, mk.a);
            ri.W(var1, ri.m(this.Q.id, this.y - 54, ri.r.d), this.H + 29, this.p + 18, mk.D, ri.r.d);
         }

         pj.u var10;
         label104: {
            byte var9 = var5;
            if (!var4) {
               if (var5 != 0) {
                  ri.N(var1, "+", this.H + this.y - 15, this.p + 10, mk.T(this.H));
               }

               var10 = this;
               if (var4) {
                  break label104;
               }

               var9 = (byte)(this.G ? 1 : 0);
            }

            if (var9 != 0) {
               var10 = this;
               if (var4) {
                  break label104;
               }

               if (this.S) {
                  hm.B(var1, this.H, this.p, this.y, this.x, mk.v);
               }
            }

            var10 = this;
         }

         if (!var4) {
            if (!var10.contains(var2, var3)) {
               return;
            }

            var10 = this;
         }

         label71: {
            var11 = var10.Q.id;
            Object var13 = pj.this;
            if (!var4) {
               if (!pj.this.o.contains(this.Q.id)) {
                  var14 = "";
                  break label71;
               }

               var13 = pj.this.C.getOrDefault(this.Q.id, 0);
            }

            var14 = " | " + var13 + " eligible inventory stacks";
         }

         boolean var10003 = pj.this.Y;
         if (!var4) {
            var10003 = !pj.this.Y;
         }

         String var15;
         label64: {
            boolean var10002 = pj.this.F.m(var10003).contains(this.Q.id);
            if (!var4) {
               if (!var10002) {
                  var15 = "";
                  break label64;
               }

               var10002 = pj.this.Y;
            }

            var15 = var10002 ? " | Also selected for selling; exclusion wins" : " | Excluded from selling";
         }

         String var8 = var11 + var14 + var15;
         var1.setTooltipForNextFrame(Component.literal(var8), var2, var3);
      }

      private void e() {
         boolean var2 = this.S;
         boolean var10000 = mz.Y;
         pj.this.J(() -> {
            boolean var1x = mz.Y;
            LinkedHashSet var2x = new LinkedHashSet<>(pj.this.y);
            if (!var1x) {
               if (!var2x.remove(this.Q.id)) {
                  var2x.add(this.Q.id);
               }

               pj.this.E(var2x);
            }
         });
         boolean var1 = var10000;
         Iterator var3 = pj.this.a.iterator();

         while (true) {
            label34:
            if (var3.hasNext()) {
               ab var4 = (ab)var3.next();
               if (var1) {
                  break;
               }

               label41: {
                  ab var6 = var4;
                  if (!var1) {
                     if (!(var4 instanceof pj.u)) {
                        break label41;
                     }

                     var6 = var4;
                  }

                  pj.u var5 = (pj.u)var6;
                  if (!var1) {
                     if (!var5.Q.id.equals(this.Q.id)) {
                        break label41;
                     }

                     pj.this.k = var5;
                     var5.G = true;
                     var5.S = var2;
                  }

                  if (!var1) {
                     break label34;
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
         boolean var6 = mz.Y;
         int var10000 = var5;
         if (!var6) {
            label20:
            if (var5 == 0) {
               pj.u var7 = this;
               if (!var6) {
                  if (!this.contains(var1, var3)) {
                     break label20;
                  }

                  var7 = this;
               }

               var7.e();
               return true;
            }

            var10000 = 0;
         }

         return (boolean)(var10000 != 0);
      }

      @Override
      public boolean key(int var1) {
         boolean var2 = mz.Y;
         int var10000 = (this.G ? 1 : 0);
         if (!var2) {
            label19:
            if (this.G) {
               var10000 = var1;
               if (!var2) {
                  if (var1 != 257) {
                     if (var2) {
                        return (boolean)(var1 != 0);
                     }

                     if (var1 != 32) {
                        break label19;
                     }
                  }

                  this.e();
                  var10000 = 1;
               }

               return (boolean)(var10000 != 0);
            }

            var10000 = 0;
         }

         return (boolean)(var10000 != 0);
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static { /* Obfuscated string initialization removed. */ }

      private static String a(int var0, int var1) { return ""; }
   }
}
