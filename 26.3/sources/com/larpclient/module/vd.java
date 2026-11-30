package com.larpclient.module;

import com.larpclient.gw;
import com.larpclient.hh;
import com.larpclient.k2;
import com.larpclient.kt;
import com.larpclient.q_;
import com.larpclient.qc;
import com.larpclient.loader.fd;
import com.larpclient.loader.n8;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents.ClientStopping;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.DispenserBlock;

public abstract class vd extends Module {
   private static  boolean O;
   private static  List<vd> g;
   private static Map<Class<?>, Supplier<?>[]> S;
   private static n8 l;
   private static  Consumer<qc> W;
   private static boolean G;
   private static boolean x;
   protected static final String V = "Turn the game on to set it up";
   private final qc C;
   private final List<vd.h> n;
   private final Map<com.larpclient.module.h, Boolean> w;
   private final fd Y;
   private fd T;
   private final List<vd.w> q;
   private final List<Entry<String, kt>> f;
   public static boolean P;
   private static  String[] d;
   private static  String[] i;

   protected vd(String param1, String param2, qc param3) {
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
      // 00: getstatic com/larpclient/module/vd.P Z
      // 03: aload 0
      // 04: aload 1
      // 05: aload 2
      // 06: getstatic com/larpclient/module/Category.PLAYER Lcom/larpclient/module/Category;
      // 09: bipush -1
      // 0a: invokespecial com/larpclient/module/Module.<init> (Ljava/lang/String;Ljava/lang/String;Lcom/larpclient/module/Category;I)V
      // 0d: aload 0
      // 0e: new java/util/ArrayList
      // 11: dup
      // 12: invokespecial java/util/ArrayList.<init> ()V
      // 15: putfield com/larpclient/module/vd.n Ljava/util/List;
      // 18: aload 0
      // 19: new java/util/IdentityHashMap
      // 1c: dup
      // 1d: invokespecial java/util/IdentityHashMap.<init> ()V
      // 20: putfield com/larpclient/module/vd.w Ljava/util/Map;
      // 23: istore 4
      // 25: aload 0
      // 26: new java/util/ArrayList
      // 29: dup
      // 2a: invokespecial java/util/ArrayList.<init> ()V
      // 2d: iload 4
      // 2f: ifne 57
      // 32: putfield com/larpclient/module/vd.q Ljava/util/List;
      // 35: aload 0
      // 36: new java/util/ArrayList
      // 39: dup
      // 3a: invokespecial java/util/ArrayList.<init> ()V
      // 3d: putfield com/larpclient/module/vd.f Ljava/util/List;
      // 40: aload 0
      // 41: aload 3
      // 42: putfield com/larpclient/module/vd.C Lcom/larpclient/qc;
      // 45: aload 0
      // 46: getstatic com/larpclient/module/vd.O Z
      // 49: ifeq 50
      // 4c: aconst_null
      // 4d: goto 5a
      // 50: aload 0
      // 51: invokevirtual com/larpclient/module/vd.newLocalRig ()Lcom/larpclient/loader/fd;
      // 54: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 57: checkcast com/larpclient/loader/fd
      // 5a: putfield com/larpclient/module/vd.Y Lcom/larpclient/loader/fd;
      // 5d: iload 4
      // 5f: ifne af
      // 62: aload 0
      // 63: getfield com/larpclient/module/vd.Y Lcom/larpclient/loader/fd;
      // 66: ifnull a5
      // 69: ldc com/larpclient/module/vd
      // 6b: dup
      // 6c: astore 5
      // 6e: iload 4
      // 70: ifne 88
      // 73: monitorenter
      // 74: getstatic com/larpclient/module/vd.l Lcom/larpclient/loader/n8;
      // 77: ifnonnull 86
      // 7a: aload 0
      // 7b: getfield com/larpclient/module/vd.Y Lcom/larpclient/loader/fd;
      // 7e: invokeinterface com/larpclient/loader/fd.engine ()Lcom/larpclient/loader/n8; 1
      // 83: putstatic com/larpclient/module/vd.l Lcom/larpclient/loader/n8;
      // 86: aload 5
      // 88: monitorexit
      // 89: goto 94
      // 8c: astore 6
      // 8e: aload 5
      // 90: monitorexit
      // 91: aload 6
      // 93: athrow
      // 94: aload 0
      // 95: getfield com/larpclient/module/vd.Y Lcom/larpclient/loader/fd;
      // 98: invokeinterface com/larpclient/loader/fd.engine ()Lcom/larpclient/loader/n8; 1
      // 9d: getstatic com/larpclient/module/vd.W Ljava/util/function/Consumer;
      // a0: invokeinterface com/larpclient/loader/n8.addListener (Ljava/util/function/Consumer;)V 2
      // a5: getstatic com/larpclient/module/vd.g Ljava/util/List;
      // a8: aload 0
      // a9: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // ae: pop
      // af: return
      // try (54 -> 62): 63 null
      // try (63 -> 66): 63 null
   }

   protected abstract fd newLocalRig();

   protected static void l(Class<? extends vd> var0, Supplier<? extends fd> var1, Supplier<? extends fd> var2) {
      if (!O) {
         throw new IllegalStateException(b(-3010, 14526));
      }

      S.put(var0, new Supplier[]{Objects.requireNonNull(var1), Objects.requireNonNull(var2)});
   }

   private fd b(int var1) {
      boolean var10000 = P;
      Supplier[] var3 = S.get(this.getClass());
      boolean var2 = var10000;
      Object var4 = var3;
      if (!var2) {
         if (var3 == null) {
            return null;
         }

         var4 = var3[var1].get();
      }

      return (fd)var4;
   }

   protected fd H() {
      return O ? this.b(0) : this.Y;
   }

   protected fd U() {
      return O ? this.b(1) : this.Y;
   }

   protected n8 l() {
      boolean var10000 = P;
      fd var2 = this.H();
      boolean var1 = var10000;
      fd var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return null;
         }

         var3 = var2;
      }

      return var3.engine();
   }

   protected n8 T() {
      boolean var10000 = P;
      fd var2 = this.U();
      boolean var1 = var10000;
      fd var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return null;
         }

         var3 = var2;
      }

      return var3.engine();
   }

   public static n8 d() {
      boolean var0 = P;
      if (!O) {
         n8 var4 = l;
         n8 var6 = var4;
         if (!var0) {
            var6 = var4 != null ? var4 : D();
         }

         return var6;
      } else {
         Iterator var1 = g.iterator();

         n8 var5;
         while (true) {
            if (var1.hasNext()) {
               vd var2 = (vd)var1.next();
               vd var10000 = var2;
               if (!var0) {
                  if (!var2.isEnabled()) {
                     continue;
                  }

                  var10000 = var2;
               }

               n8 var3 = var10000.l();
               var5 = var3;
               if (var0) {
                  break;
               }

               if (var3 != null) {
                  var5 = var3;
                  break;
               }

               if (!var0) {
                  continue;
               }
            }

            return R();
         }

         return var5;
      }
   }

   private static synchronized n8 D() {
      boolean var0 = P;
      n8 var10000 = l;
      if (!var0) {
         if (l == null) {
            l = ((x.w)null).c().engine();
            l.addListener(W);
         }

         var10000 = l;
      }

      return var10000;
   }

   private static n8 R() {
      boolean var0 = P;
      if (!O) {
         return l;
      }

      Iterator var1 = g.iterator();

      n8 var10000;
      while (true) {
         if (var1.hasNext()) {
            vd var2 = (vd)var1.next();
            n8 var3 = var2.T();
            var10000 = var3;
            if (var0) {
               break;
            }

            if (var3 != null) {
               var10000 = var3;
               break;
            }

            if (!var0) {
               continue;
            }
         }

         return null;
      }

      return var10000;
   }

   public final qc f() {
      return this.C;
   }

   protected final com.larpclient.module.h u(String var1, String var2, Runnable var3) {
      return this.W(var1, var2, var3, false);
   }

   protected final com.larpclient.module.h W(String var1, String var2, Runnable var3, boolean var4) {
      com.larpclient.module.h var5 = this.addSetting(new com.larpclient.module.h(var1, var2, -1));
      this.n.add(new vd.h(var5, var3, var4));
      return var5;
   }

   protected final com.larpclient.module.h e(String var1, kt var2) {
      return this.u(var1, "Look at a dispenser and press to assign it as the " + var2.j + " table", () -> {
         String var5;
         label14: {
            boolean var10000 = P;
            n8 var3 = this.l();
            boolean var2x = var10000;
            n8 var4 = var3;
            if (!var2x) {
               if (var3 == null) {
                  var5 = b(-3027, 21481);
                  break label14;
               }

               var4 = var3;
            }

            var5 = var4.assignTargeted(var2);
         }

         Z(var5);
      });
   }

   public final List<vd.w> s() {
      return List.copyOf(this.q);
   }

   public final List<p<?>> m() {
      ArrayList var5 = null;
      boolean var10000 = P;
      ArrayList var2 = new ArrayList();
      boolean var1 = var10000;
      Iterator var3 = this.n.iterator();

      while (true) {
         if (var3.hasNext()) {
            vd.h var4 = (vd.h)var3.next();
            var5 = var2;
            if (var1) {
               break;
            }

            var2.add(var4.key());
            if (!var1) {
               continue;
            }
         }

         var5 = var2;
         break;
      }

      return var5;
   }

   protected final void K(String var1, Runnable var2) {
      this.q.add(new vd.w(var1, var2));
   }

   protected final void h(String var1, Runnable var2, Supplier<String> var3) {
      this.q.add(new vd.w(var1, var2, var3));
   }

   protected static String C(String var0, String var1) {
      boolean var2 = P;
      String var10000 = var0;
      if (!var2) {
         var10000 = var0.startsWith(b(-3033, -2523)) ? var0.substring(7) : var0;
      }

      String var3 = var10000;
      String var4 = Character.toUpperCase(var3.charAt(0)) + var3.substring(1) + " selected";
      var10000 = var1;
      if (!var2) {
         label26:
         if (var1 != null) {
            var10000 = var1;
            if (!var2) {
               if (var1.isBlank()) {
                  break label26;
               }

               var10000 = var4;
            }

            return var10000 + ": " + var1;
         }

         var10000 = var4;
      }

      return var10000;
   }

   protected final void i(String var1, kt var2) {
      boolean var3 = P;
      String var10000 = var1;
      if (!var3) {
         var10000 = var1.startsWith(b(-3052, 22721)) ? var1.substring(7) : var1;
      }

      String var4 = var10000;
      this.f.add(Map.entry(Character.toUpperCase(var4.charAt(0)) + var4.substring(1), var2));
      this.h(
         var1,
         () -> a.Q("Right-click the " + var2.j + " dispenser (Esc cancels)", var0 -> var0.getBlock() instanceof DispenserBlock, b(-3020, 32744), var2x -> {
            boolean var10000x = P;
            n8 var4x = this.l();
            boolean var3x = var10000x;
            n8 var5 = var4x;
            if (!var3x) {
               if (var4x == null) {
                  return b(-3032, 3316);
               }

               var5 = var4x;
            }

            return var5.assign(var2x, var2);
         }),
         () -> {
            boolean var3x;
            int var8;
            label29: {
               boolean var10000x = P;
               n8 var4x = this.l();
               var3x = var10000x;
               n8 var7 = var4x;
               if (!var3x) {
                  if (var4x == null) {
                     var8 = 0;
                     break label29;
                  }

                  var7 = var4x;
               }

               var8 = var7.assignedCount(var2);
            }

            int var5 = var8;
            if (var5 == 0) {
               return var1;
            }

            String var6 = C(var1, "");
            var8 = var5;
            if (!var3x) {
               if (var5 == 1) {
                  return var6;
               }

               var8 = var5;
            }

            return var8 + " " + var6.replace(b(-3014, 8304), b(-3031, -22296));
         }
      );
   }

   protected final void c() {
      this.K(b(-3054, -7105), () -> a.Q(b(-3015, 4802), var0 -> var0.getBlock() instanceof DispenserBlock, b(-3024, -29246), var1 -> {
         boolean var10000 = P;
         n8 var3 = this.l();
         boolean var2 = var10000;
         n8 var4 = var3;
         if (!var2) {
            if (var3 == null) {
               return b(-3027, 21481);
            }

            var4 = var3;
         }

         return var4.unassign(var1);
      }));
   }

   protected final void b(String var1, String var2, Predicate<ItemStack> var3, String var4, Function<ItemStack, String> var5) {
      this.K(var1, () -> a.O("Click the " + var2 + " in your inventory (Esc cancels)", var3, var4, var5));
   }

   protected final void r(String var1, String var2, Predicate<ItemStack> var3, String var4, Function<ItemStack, String> var5, Supplier<String> var6) {
      this.h(var1, () -> a.O("Click the " + var2 + " in your inventory (Esc cancels)", var3, var4, var5), () -> {
         boolean var10000 = P;
         String var3x = (String)var6.get();
         boolean var2x = var10000;
         String var4x = var3x;
         if (!var2x) {
            if (var3x == null) {
               return var1;
            }

            var4x = var1;
         }

         return C(var4x, var3x);
      });
   }

   protected final void r() {
      this.c();
      this.K(b(-3053, -23656), o2::O);
      this.K(b(-3049, 7416), vd::n);
   }

   public String F() {
      return b(-3038, -4300);
   }

   public static void n() {
      boolean var0;
      label37: {
         boolean var10000 = P;
         n8 var1 = d();
         var0 = var10000;
         n8 var4 = var1;
         if (!var0) {
            if (var1 == null) {
               break label37;
            }

            var4 = var1;
         }

         var4.panic();
      }

      Iterator var2 = g.iterator();

      while (true) {
         if (var2.hasNext()) {
            vd var3 = (vd)var2.next();
            if (var0) {
               break;
            }

            label25: {
               vd var5 = var3;
               if (!var0) {
                  if (!var3.isEnabled()) {
                     break label25;
                  }

                  var5 = var3;
               }

               var5.disable();
            }

            if (!var0) {
               continue;
            }
         }

         Z(b(-3030, -3810));
         break;
      }
   }

   public static vd L() {
      vd var1 = null;
      boolean var0 = P;
      Iterator var2 = g.iterator();

      vd var10000;
      while (true) {
         if (var2.hasNext()) {
            var10000 = (vd)var2.next();
            if (var0) {
               break;
            }

            vd var3 = var10000;
            var10000 = var3;
            if (!var0) {
               if (!var3.isEnabled()) {
                  continue;
               }

               var10000 = var3;
            }

            if (!var0) {
               if (var10000.C != qc.M) {
                  return var3;
               }

               var10000 = var3;
            }

            var1 = var10000;
            if (!var0) {
               continue;
            }
         }

         var10000 = var1;
         break;
      }

      return var10000;
   }

   public final List<String[]> U$ListString() {
      ArrayList var2;
      n8 var9;
      label84: {
         n8 var3;
         label87: {
            var2 = new ArrayList();
            boolean var10000 = P;
            var3 = this.l();
            boolean var1 = var10000;
            vd var8 = this;
            if (!var1) {
               if (this.C == qc.M) {
                  break label87;
               }

               var8 = this;
            }

            String var4 = var8.getStatus();
            String[] var10001 = new String[2];
            String[] var10002 = var10001;
            byte var10003 = 0;
            String var10004 = this.targetName();
            if (!var1) {
               var10001[0] = var10004;
               var10002 = var10001;
               var10003 = 1;
               var10004 = var4.isEmpty() ? "-" : var4;
            }

            var10002[var10003] = var10004;
            var2.add(var10001);
            var9 = var3;
            if (var1) {
               break label84;
            }

            if (var3 != null) {
               label89: {
                  var9 = var3;
                  if (!var1) {
                     if (var3.suspended()) {
                        var2.add(new String[]{b(-3009, -8987), b(-3023, 22229)});
                        if (!var1) {
                           break label89;
                        }
                     }

                     var9 = var3;
                  }

                  if (!var1 && var9.inventoryOwned()) {
                     var2.add(new String[]{b(-3051, 6718), b(-3039, -28105)});
                  }
               }

               for (Entry var6 : this.f) {
                  var9 = var3;
                  if (var1) {
                     break label84;
                  }

                  label91: {
                     int var7 = var3.assignedCount((kt)var6.getValue());
                     var10001 = new String[]{(String)var6.getKey(), null};
                     int var12 = var7;
                     if (!var1) {
                        if (var7 == 0) {
                           var10004 = b(-3019, 23809);
                           break label91;
                        }

                        var12 = var7;
                     }

                     if (!var1) {
                        if (var12 == 1) {
                           var10004 = b(-3040, -9551);
                           break label91;
                        }

                        var12 = var7;
                     }

                     var10004 = var12 + " selected";
                  }

                  var10001[1] = var10004;
                  var2.add(var10001);
                  if (var1) {
                     break;
                  }
               }
            }
         }

         var9 = var3;
      }

      if (var9 != null) {
         this.addHudRows(var2);
      }

      return var2;
   }

   protected String targetName() {
      return b(-3017, 3718);
   }

   protected void addHudRows(List<String[]> var1) {
   }

   public String setupSummary() {
      StringBuilder var6 = null;
      boolean var1 = P;
      Minecraft var10000 = getMc();
      if (!var1) {
         if (var10000 == null) {
            return b(-3018, -17084);
         }

         var10000 = getMc();
      }

      if (var10000.level != null) {
         n8 var2 = this.l();
         if (var2 == null) {
            return b(-3027, 21481);
         }

         StringBuilder var3 = new StringBuilder();
         Iterator var4 = this.f.iterator();

         while (true) {
            if (var4.hasNext()) {
               Entry var5 = (Entry)var4.next();
               if (!var1) {
                  var6 = var3;
                  if (var1) {
                     break;
                  }

                  if (!var3.isEmpty()) {
                     var3.append('\n');
                  }

                  var3.append(d(var2, (String)var5.getKey(), (kt)var5.getValue()));
               }

               if (!var1) {
                  continue;
               }
            }

            var6 = var3;
            break;
         }

         return var6.toString();
      } else {
         return b(-3018, -17084);
      }
   }

   protected static String d(n8 var0, String var1, kt var2) {
      int var10000 = (P ? 1 : 0);
      List var4 = var0.assignedPositions(var2);
      boolean var3 = (var10000 != 0);
      if (var4.isEmpty()) {
         return var1 + ": none selected";
      }

      StringBuilder var5 = new StringBuilder(var1).append(b(-3026, -9311));
      int var6 = 0;

      while (var6 < var4.size()) {
         BlockPos var7 = (BlockPos)var4.get(var6);
         var10000 = var6;
         if (!var3) {
            if (var6 > 0) {
               var5.append(b(-3037, 18350));
            }

            var10000 = var6;
         }

         if (var10000 == 3) {
            var5.append("+").append(var4.size() - 3).append(b(-3035, 10251));
            if (!var3) {
               break;
            }
         }

         var5.append(var7.getX()).append(" ").append(var7.getY()).append(" ").append(var7.getZ());
         var6++;
         if (var3) {
            break;
         }
      }

      return var5.toString();
   }

   protected static String q(Item var0) {
      boolean var1 = P;
      Item var10000 = var0;
      if (!var1) {
         if (var0.builtInRegistryHolder().areComponentsBound()) {
            return new ItemStack(var0).getHoverName().getString();
         }

         var10000 = var0;
      }

      return Component.translatable(var10000.getDescriptionId()).getString();
   }

   protected final com.larpclient.module.h w() {
      return this.u(b(-3036, -12849), b(-3022, -28001), () -> {
         String var4;
         label14: {
            boolean var10000 = P;
            n8 var2 = this.l();
            boolean var1 = var10000;
            n8 var3 = var2;
            if (!var1) {
               if (var2 == null) {
                  var4 = b(-3027, 21481);
                  break label14;
               }

               var3 = var2;
            }

            var4 = var3.unassignTargeted();
         }

         Z(var4);
      });
   }

   protected final com.larpclient.module.h b() {
      return this.u(b(-3012, -23790), b(-3028, 23129), o2::N);
   }

   protected final com.larpclient.module.h L$comlarpclientmoduleh() {
      return this.W(b(-3013, -10421), b(-3016, 7418), vd::n, true);
   }

   protected static void Z(String var0) {
      boolean var1 = P;
      String var10000 = var0;
      if (!var1) {
         if (var0 == null) {
            return;
         }

         var10000 = var0;
      }

      if (!var10000.isBlank()) {
         Minecraft var2 = Minecraft.getInstance();
         if (!var1) {
            label22:
            if (var2 != null) {
               Minecraft var3 = var2;
               if (!var1) {
                  if (var2.player == null) {
                     break label22;
                  }

                  var3 = var2;
               }

               var3.player.sendOverlayMessage(Component.literal(var0));
            }

            hh.Q(b(-3050, -16439), var0);
         }
      }
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static void V(qc var0) {
      vd var15 = null;
      boolean var1 = P;
      boolean var10000 = G;
      if (!var1) {
         if (G) {
            return;
         }

         var10000 = true;
      }

      G = var10000;
      boolean var7 = false /* VF: Semaphore variable */;

      try {
         var7 = true;
         Iterator var2 = g.iterator();

         while (true) {
            if (var2.hasNext()) {
               vd var3 = (vd)var2.next();
               if (var1) {
                  var7 = false;
                  return;
               }

               qc var13 = var3.C;
               if (!var1) {
                  if (var3.C == qc.M) {
                     continue;
                  }

                  var13 = var3.C;
               }

               label141: {
                  boolean var4 = var13 == var0;
                  var10000 = var4;
                  label122:
                  if (!var1) {
                     if (var4) {
                        var10000 = var3.isEnabled();
                        if (var1) {
                           break label122;
                        }

                        if (!var10000) {
                           var3.enable();
                           if (!var1) {
                              break label141;
                           }
                        }
                     }

                     var10000 = var4;
                  }

                  label142: {
                     if (!var1) {
                        if (var10000) {
                           break label141;
                        }

                        var15 = var3;
                        if (var1) {
                           break label142;
                        }

                        var10000 = var3.isEnabled();
                     }

                     if (!var10000) {
                        break label141;
                     }

                     var15 = var3;
                  }

                  var15.disable();
               }

               if (!var1) {
                  continue;
               }

               var7 = false;
               break;
            }

            var7 = false;
            break;
         }
      } finally {
         if (var7) {
            G = false;
         }
      }

      G = false;
   }

   private static synchronized void g() {
      boolean var0 = P;
      boolean var10000 = x;
      if (!var0) {
         if (x) {
            return;
         }

         var10000 = true;
      }

      x = var10000;
      ClientLifecycleEvents.CLIENT_STOPPING.register((ClientStopping)var0x -> {
         boolean var10000x = P;
         n8 var2 = R();
         boolean var1 = var10000x;
         n8 var3 = var2;
         if (!var1) {
            if (var2 == null) {
               return;
            }

            var3 = var2;
         }

         var3.stopping();
      });
      ClientTickEvents.END_CLIENT_TICK.register(k2::f);
   }

   @Override
   public void onEnable() {
      this.w.clear();
      this.T = null;
      this.n();
   }

   private n8 n$n8() {
      boolean var10000 = P;
      fd var2 = this.H();
      boolean var1 = var10000;
      fd var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return null;
         }

         var3 = var2;
      }

      if (!var1) {
         if (var3 != this.T) {
            vd var4 = this;
            if (!var1) {
               this.T = var2;
               if (O) {
                  gw.C(b(-3029, 31288), b(-3021, -23428), this.getName());
               }

               var4 = this;
            }

            var4.r(var2.engine());
         }

         var3 = var2;
      }

      return var3.engine();
   }

   protected void r(n8 var1) {
      boolean var2 = P;
      g();
      if (!var2) {
         var1.addListener(W);
         var1.init();
         this.applySettings();
         if (this.C == qc.M) {
            return;
         }

         var1.select(this.C);
      }

      gw.C(b(-3029, 31288), b(-3025, 1233), this.getName());
   }

   @Override
   public void onDisable() {
      n8 var2;
      n8 var3;
      boolean var10000 = P;
      this.w.clear();
      var2 = this.T();
      boolean var1 = var10000;
      var3 = var2;
      label29:
      if (!var1) {
         label27:
         if (var2 != null) {
            qc var4 = this.C;
            if (!var1) {
               if (this.C == qc.M) {
                  break label27;
               }

               var3 = var2;
               if (var1) {
                  break label29;
               }

               var4 = var2.active();
            }

            if (var4 == this.C) {
               var2.release();
               var2.resetTables();
               gw.C(b(-3029, 31288), b(-3056, -25030), this.getName());
            }
         }

         var3 = var2;
      }

      if (var3 != null) {
         this.v(var2);
      }

      this.T = null;
   }

   protected void v(n8 var1) {
   }

   protected abstract void applySettings();

   @Override
   public void onTick() {
      boolean var10000 = P;
      Minecraft var2 = getMc();
      boolean var1 = var10000;
      n8 var3 = this.n$n8();
      if (!var1) {
         if (var3 != null) {
            var3.tick(var2);
         }

         this.R(var2);
         this.afterTick(var2);
      }
   }

   protected void afterTick(Minecraft var1) {
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   private void R(Minecraft var1) {
      int var14 = 0;
      vd.h var16 = null;
      boolean var2 = P;
      Minecraft var10000 = var1;
      if (!var2) {
         if (var1.getWindow() == null) {
            return;
         }

         var10000 = var1;
      }

      int var3 = var10000.gui.screen() != null ? 1 : 0;
      long var4 = var1.getWindow().handle();

      for (vd.h var7 : this.n) {
         label86: {
            label94: {
               int var8 = var7.key().getValue();
               var14 = var8;
               if (!var2) {
                  if (var8 <= 0) {
                     break label94;
                  }

                  var14 = (((q_.i(var4, var8) ? 1 : 0) != 0) ? 1 : 0);
               }

               if (var2) {
                  break label86;
               }

               if (var14 != 0) {
                  var14 = 1;
                  break label86;
               }
            }

            var14 = 0;
         }

         int var9 = var14;
         byte var10 = this.w.getOrDefault(var7.key(), false);
         this.w.put(var7.key(), Boolean.valueOf((var9 != 0)));
         int var15 = var9;
         if (!var2) {
            if (var9 == 0) {
               continue;
            }

            var15 = var10;
         }

         if (!var2) {
            if (var15 != 0) {
               continue;
            }

            var15 = var3;
         }

         label72: {
            label71: {
               label70: {
                  if (!var2) {
                     if (var15 == 0) {
                        break label70;
                     }

                     var16 = var7;
                     if (var2) {
                        break label71;
                     }

                     var15 = (var7.inScreen() ? 1 : 0);
                  }

                  if (var15 == 0 && !this.screenAllowsBinds(var1)) {
                     continue;
                  }
               }

               try {
                  var16 = var7;
               } catch (RuntimeException var13) {
                  gw.F(b(-3011, 14008), this.getName() + " bind failed", var13);
                  break label72;
               }
            }

            try {
               var16.action().run();
            } catch (RuntimeException var12) {
               gw.F(b(-3011, 14008), this.getName() + " bind failed", var12);
            }
         }

         if (var2) {
            break;
         }
      }
   }

   protected boolean screenAllowsBinds(Minecraft var1) {
      return false;
   }

   @Override
   public String getStatus() {
      boolean var10000 = P;
      n8 var2 = this.l();
      boolean var1 = var10000;
      n8 var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return "";
         }

         var3 = var2;
      }

      if (var1) {
         return var3.targetLabel(this.C);
      } else {
         return var3.active() == this.C ? var2.targetLabel(this.C) : "";
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }

   private record h(com.larpclient.module.h key, Runnable action, boolean inScreen) {
   }

   public record w(String label, Runnable run, Supplier<String> current) {
      public w(String var1, Runnable var2) {
         this(var1, var2, () -> var1);
      }

      public String currentLabel() {
         boolean var1 = vd.P;

         try {
            String var2 = this.current.get();
            String var10000 = var2;
            if (!var1) {
               if (var2 != null) {
                  if (var1) {
                     return var2;
                  }

                  if (!var2.isBlank()) {
                     return var2;
                  }
               }

               var10000 = this.label;
            }

            return var10000;
         } catch (RuntimeException var3) {
            return this.label;
         }
      }
   }
}
