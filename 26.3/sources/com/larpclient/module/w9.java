package com.larpclient.module;

import com.google.gson.JsonObject;
import com.larpclient.ag;
import com.larpclient.gw;
import com.larpclient.q0;
import com.larpclient.loader.n7;
import com.larpclient.loader.features.q3.rk;
import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.Minecraft;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.EntityBlock;

public final class w9 extends Module {
   private static  List<String> X;
   private static  boolean T;
   private static Supplier<n7> H;
   private static Supplier<n7> V;
   private static w9 e;
   private static volatile n7 j;
   private static  n7 p;
   private n7 n;
   private final i[] K = new i[3];
   public final z d;
   public final com.larpclient.module.q E;
   private final Map<String, z> M;
   private boolean a;
   private String o;
   private String x;
   private final Path t;
   private static  String[] b;
   private static  String[] c;

   private Path A() {
      boolean var1 = w8.S;
      Path var10000 = this.t;
      if (!var1) {
         if (this.t != null) {
            return this.t;
         }

         var10000 = FabricLoader.getInstance().getConfigDir();
      }

      return var10000.resolve("larp-client/fake-spawner-local.json");
   }

   public w9() {
      this(null);
   }

   public w9(Path var1) {
      super("Fake Spawner", "Makes blocks look like spawners. Looting them buys the real items through /shop", Category.PLAYER, -1);
      boolean var10000 = w8.S;
      this.d = this.addSetting(new z("Preview Count", "Count for a standalone menu preview", 1.0, 1.0, 5000.0, 1.0));
      this.E = this.addSetting(new com.larpclient.module.q("Enchant Glint", "Show an enchantment glint on spawner items", false));
      boolean var2 = var10000;
      this.M = new LinkedHashMap<>();
      this.o = "\u00a7dSpawner";
      this.x = "";
      this.t = var1;
      e = this;
      String[] var3 = H();

      for (final ag var7 : ag.values()) {
         this.K[var7.ordinal()] = new i(var7.n + " Block", "Use a different ordinary block for each mob type", var7 == ag.O ? "minecraft:cobblestone" : "None", var3) {
            private final Map<String, ItemStack> C = new HashMap<>();
            private boolean A;
            private static  String[] c;
            private static  String[] d;

            @Override
            public String getDisplayName() {
               return switch (var7) {
                  case O -> "Skeleton";
                  case I -> "Iron";
                  case y -> "Piglin";
               };
            }

            @Override
            public List<String> getVisibleModes() {
               boolean var1x = w8.S;
               List var10000x = w9.X;
               if (!var1x) {
                  if (!w9.X.contains(this.getValue())) {
                     ArrayList var2x = new ArrayList<>(w9.X);
                     var2x.add(this.getValue());
                     return List.copyOf(var2x);
                  }

                  var10000x = w9.X;
               }

               return var10000x;
            }

            @Override
            public ItemStack getModeIcon(String var1) {
               boolean var2x = w8.S;
               String var10000x = var1;
               if (!var2x) {
                  if (var1.equals("None")) {
                     return ItemStack.EMPTY;
                  }

                  var10000x = var1;
               }

               Item var3x = w9.Z(var10000x);
               boolean var4 = var3x.builtInRegistryHolder().areComponentsBound();
               if (!var2x) {
                  if (!var4) {
                     this.C.clear();
                     if (!var2x) {
                        if (!this.A) {
                           gw.a("FakeSpawner", "Block icons deferred until item components are bound; text selection remains available");
                        }

                        this.A = true;
                     }

                     return ItemStack.EMPTY;
                  }

                  if (var2x) {
                     return (ItemStack)this;
                  }

                  var4 = this.A;
               }

               if (var4) {
                  gw.a("FakeSpawner", "Item components ready; block icons resumed");
               }

               this.A = false;
               return this.C.computeIfAbsent(var1, var1x -> var3.getDefaultInstance());
            }

            @Override
            public boolean isSearchable() {
               return true;
            }

            @Override
            public String getModeLabel(String var1) {
               boolean var2x = w8.S;
               String var10000x = var1;
               if (!var2x) {
                  var10000x = var1.startsWith("minecraft:") ? var1.substring("minecraft:".length()) : var1;
               }

               String var3x = var10000x;
               return Arrays.stream(var3x.replace('_', ' ').split(" ")).map(var0 -> {
                  boolean var1x = w8.S;
                  String var10000xx = var0;
                  if (!var1x) {
                     if (var0.isEmpty()) {
                        return (CharSequence)var0;
                     }

                     var10000xx = var0;
                  }

                  return Character.toUpperCase(var10000xx.charAt(0)) + var0.substring(1);
               }).collect(Collectors.joining(" "));
            }

            @Override
            public void setValue(String var1) {
               boolean var2x = w8.S;
               if (!var1.equals("None")) {
                  i[] var3x = w9.this.K;
                  int var4 = var3x.length;
                  int var5 = 0;

                  while (var5 < var4) {
                     i var6 = var3x[var5];
                     if (var2x) {
                        return;
                     }

                     if (!var2x) {
                        label32:
                        if (var6 != null) {
                           Object var10000x = var6;
                           if (!var2x) {
                              if (var6 == this) {
                                 break label32;
                              }

                              var10000x = var6.getValue();
                           }

                           if (((String)var10000x).equals(var1)) {
                              throw new IllegalArgumentException("Each spawner type needs a different backing block");
                           }
                        }

                        var5++;
                     }

                     if (var2x) {
                        break;
                     }
                  }
               }

               super.setValue(var1);
            }

            // $VF: Irreducible bytecode was duplicated to produce valid code
            static { /* Obfuscated string initialization removed. */ }

            private static String a(int var0, int var1x) { return ""; }
         };
         this.K[var7.ordinal()].h(var1x -> this.S());
         if (var2) {
            break;
         }
      }

      Iterator var8 = List.of("bone", "arrow", "iron_ingot", "rotten_flesh", "gold_nugget").iterator();

      while (true) {
         if (var8.hasNext()) {
            String var9 = (String)var8.next();
            z var10 = new z(var9.replace('_', ' ') + " Unit Price", "Cosmetic worth per item; -1 uses server order/API prices", -1.0, -1.0, 1.0E12, 0.01);
            var10.h(var1x -> this.S());
            if (var2) {
               break;
            }

            this.M.put("minecraft:" + var9, var10);
            if (!var2) {
               continue;
            }
         }

         if (var1 != null) {
            this.i();
         }
         break;
      }
   }

   private static String[] H() {
      ArrayList var0 = new ArrayList();
      var0.add("None");
      BuiltInRegistries.ITEM.stream().filter(var0x -> {
         boolean var1 = w8.S;
         Item var10000 = var0x;
         if (!var1) {
            if (!(var0x instanceof BlockItem)) {
               return false;
            }

            var10000 = var0x;
         }

         BlockItem var2 = (BlockItem)var10000;
         Z var3 = var2;
         if (!var1) {
            if (var2.getBlock() instanceof EntityBlock) {
               return false;
            }

            var3 = var0x;
         }

         if (var3 != Items.SPAWNER) {
            var3 = var2.getBlock().defaultBlockState().isAir();
            if (var1) {
               return var4;
            }

            if (!var4) {
               return true;
            }
         }

         return false;
      }).map(var0x -> BuiltInRegistries.ITEM.getKey(var0x).toString()).sorted().forEach(var0::add);
      return var0.toArray(String[]::new);
   }

   public static w9 W() {
      return e;
   }

   public static Item Z(String var0) {
      Item var7 = null;
      boolean var1;
      Identifier var5;
      label54: {
         var1 = w8.S;
         String var10000 = var0;
         if (!var1) {
            if (var0 == null) {
               var5 = null;
               break label54;
            }

            var10000 = var0;
         }

         var5 = Identifier.tryParse(var10000);
      }

      label48: {
         Identifier var2 = var5;
         Object var6 = var2;
         if (!var1) {
            if (var2 == null) {
               var7 = Items.COBBLESTONE;
               break label48;
            }

            var6 = BuiltInRegistries.ITEM.getValue(var2);
         }

         var7 = (Item)var6;
      }

      Item var3 = var7;
      Item var8 = var3;
      if (!var1) {
         if (var3 instanceof BlockItem) {
            if (var1) {
               return var3;
            }

            BlockItem var4 = (BlockItem)var3;
            if (var3 != Items.AIR) {
               if (var1) {
                  return var4;
               }

               if (!var4.getBlock().defaultBlockState().isAir()) {
                  if (var1) {
                     return var4;
                  }

                  if (!(var4.getBlock() instanceof EntityBlock)) {
                     if (var1) {
                        return var4;
                     }

                     if (var4.getBlock() != Blocks.SPAWNER) {
                        return var3;
                     }
                  }
               }
            }
         }

         var8 = Items.COBBLESTONE;
      }

      return var8;
   }

   public n7 h() {
      boolean var1;
      n7 var3;
      var1 = w8.S;
      label31:
      if (T) {
         var3 = H;
         if (!var1) {
            if (H == null) {
               var3 = null;
               break label31;
            }

            var3 = H.get();
         }

         var3 = var3;
      } else {
         var3 = p;
      }

      n7 var2 = var3;
      var3 = var2;
      if (!var1) {
         if (var2 != null) {
            if (var1) {
               return var2;
            }

            if (var2 != this.n) {
               this.n = var2;
               gw.C("FakeSpawner", "Spawner disguise attached");
            }
         }

         var3 = var2;
      }

      return var3;
   }

   public n7 P() {
      boolean var1 = w8.S;
      n7 var2;
      if (T) {
         var2 = V;
         if (!var1) {
            if (V == null) {
               return null;
            }

            var2 = V.get();
         }

         var2 = var2;
      } else {
         var2 = p;
      }

      return var2;
   }

   public static n7 j() {
      com.larpclient.loader.n7 var6 = null;
      w9 var5 = null;
      boolean var0 = w8.S;
      if (!T) {
         return p;
      }

      w9 var1 = e;
      if (var1 == null) {
         return null;
      }

      Minecraft var2 = Minecraft.getInstance();
      Minecraft var10000 = var2;
      if (!var0) {
         if (var2 == null) {
            return j;
         }

         var10000 = var2;
      }

      label37: {
         label46: {
            boolean var4 = var10000.isSameThread();
            if (!var0) {
               if (!var4) {
                  return j;
               }

               var5 = var1;
               if (var0) {
                  break label46;
               }

               var4 = var1.isEnabled();
            }

            if (!var4) {
               var6 = null;
               break label37;
            }

            var5 = var1;
         }

         var6 = var5.h();
      }

      n7 var3 = var6;
      j = var3;
      return var3;
   }

   public static void H$V() {
      j = null;
   }

   public static void K(Supplier<n7> var0, Supplier<n7> var1) {
      if (!T) {
         throw new IllegalStateException("The streamed FakeSpawner host requires its bootstrap marker");
      }

      H = Objects.requireNonNull(var0);
      V = Objects.requireNonNull(var1);
   }

   public String A(int var1) {
      boolean var10000 = w8.S;
      String var3 = this.K[var1].getValue();
      boolean var2 = var10000;
      String var4 = var3;
      if (!var2) {
         var4 = var3.equals("None") ? "" : var3;
      }

      return var4;
   }

   public String L() {
      return this.A(0);
   }

   public int Y() {
      return this.d.getValue().intValue();
   }

   public String D() {
      return this.o;
   }

   public boolean m() {
      return this.E.getValue();
   }

   public Double W(String var1) {
      boolean var10000 = w8.S;
      z var3 = this.M.get(var1);
      boolean var2 = var10000;
      Object var4 = var3;
      if (!var2) {
         if (var3 == null) {
            return null;
         }

         if (var2) {
            return (Double)var3;
         }

         var4 = var3.getValue();
      }

      return (Double)var4 < 0.0 ? null : var3.getValue();
   }

   public String z() {
      return this.x;
   }

   public void w(String var1) {
      String var3;
      label14: {
         boolean var2 = w8.S;
         var3 = var1;
         if (!var2) {
            if (var1 == null) {
               var3 = "";
               break label14;
            }

            var3 = var1;
         }

         var3 = var3.trim();
      }

      this.x = var3;
   }

   public String k() {
      return this.o;
   }

   public void B(String var1) {
      boolean var2 = w8.S;
      String var10001 = var1;
      if (!var2) {
         var10001 = var1 == null ? "\u00a7dSpawner" : var1;
      }

      this.o = var10001;
      this.S();
   }

   public void S() {
      boolean var1 = w8.S;
      if (!this.a) {
         JsonObject var2 = new JsonObject();
         var2.addProperty("itemName", this.o);
         var2.addProperty("apiKey", this.x);
         ag[] var3 = ag.values();
         int var4 = var3.length;
         int var5 = 0;

         JsonObject var10000;
         while (true) {
            if (var5 < var4) {
               ag var6 = var3[var5];
               var10000 = var2;
               if (var1) {
                  break;
               }

               var2.addProperty(var6.name() + "Block", this.K[var6.ordinal()].getValue());
               var5++;
               if (!var1) {
                  continue;
               }
            }

            var10000 = new JsonObject();
            break;
         }

         JsonObject var8 = var10000;
         this.M.forEach((var1x, var2x) -> var8.addProperty(var1x, var2x.getValue()));
         var2.add("prices", var8);

         try {
            q0.k(this.A(), var2.toString());
         } catch (IOException var7) {
            gw.F("FakeSpawner", "Local preference save failed", var7);
         }
      }
   }

   public void i() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic com/larpclient/module/w8.S Z
      // 003: istore 1
      // 004: aload 0
      // 005: iload 1
      // 006: ifne 01d
      // 009: invokevirtual com/larpclient/module/w9.A ()Ljava/nio/file/Path;
      // 00c: bipush 0
      // 00d: anewarray 511
      // 010: invokestatic java/nio/file/Files.exists (Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z
      // 013: ifne 017
      // 016: return
      // 017: aload 0
      // 018: bipush 1
      // 019: putfield com/larpclient/module/w9.a Z
      // 01c: aload 0
      // 01d: invokevirtual com/larpclient/module/w9.A ()Ljava/nio/file/Path;
      // 020: invokestatic com/larpclient/q0.k (Ljava/nio/file/Path;)Lcom/google/gson/JsonObject;
      // 023: astore 2
      // 024: aload 0
      // 025: getfield com/larpclient/module/w9.K [Lcom/larpclient/module/i;
      // 028: astore 3
      // 029: aload 3
      // 02a: arraylength
      // 02b: istore 4
      // 02d: bipush 0
      // 02e: istore 5
      // 030: iload 5
      // 032: iload 4
      // 034: if_icmpge 056
      // 037: aload 3
      // 038: iload 5
      // 03a: aaload
      // 03b: astore 6
      // 03d: iload 1
      // 03e: ifne 159
      // 041: aload 6
      // 043: sipush -28033
      // 046: sipush 6455
      // 049: invokestatic com/larpclient/module/w9.b (II)Ljava/lang/String;
      // 04c: invokevirtual com/larpclient/module/i.setValue (Ljava/lang/String;)V
      // 04f: iload 1
      // 050: iinc 5 1
      // 053: ifeq 030
      // 056: invokestatic com/larpclient/ag.values ()[Lcom/larpclient/ag;
      // 059: astore 3
      // 05a: aload 3
      // 05b: arraylength
      // 05c: istore 4
      // 05e: bipush 0
      // 05f: istore 5
      // 061: iload 5
      // 063: iload 4
      // 065: if_icmpge 0b9
      // 068: aload 3
      // 069: iload 5
      // 06b: aaload
      // 06c: astore 6
      // 06e: iload 1
      // 06f: aload 6
      // 071: invokevirtual com/larpclient/ag.name ()Ljava/lang/String;
      // 074: invokedynamic makeConcatWithConstants (Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001Block" ]
      // 079: astore 7
      // 07b: ifne 0a1
      // 07e: aload 2
      // 07f: iload 1
      // 080: ifne 0ba
      // 083: aload 7
      // 085: invokevirtual com/google/gson/JsonObject.has (Ljava/lang/String;)Z
      // 088: ifeq 0a5
      // 08b: aload 0
      // 08c: getfield com/larpclient/module/w9.K [Lcom/larpclient/module/i;
      // 08f: aload 6
      // 091: invokevirtual com/larpclient/ag.ordinal ()I
      // 094: aaload
      // 095: aload 2
      // 096: aload 7
      // 098: invokevirtual com/google/gson/JsonObject.get (Ljava/lang/String;)Lcom/google/gson/JsonElement;
      // 09b: invokevirtual com/google/gson/JsonElement.getAsString ()Ljava/lang/String;
      // 09e: invokevirtual com/larpclient/module/i.setValue (Ljava/lang/String;)V
      // 0a1: iload 1
      // 0a2: ifeq 0b2
      // 0a5: aload 0
      // 0a6: getfield com/larpclient/module/w9.K [Lcom/larpclient/module/i;
      // 0a9: aload 6
      // 0ab: invokevirtual com/larpclient/ag.ordinal ()I
      // 0ae: aaload
      // 0af: invokevirtual com/larpclient/module/i.K ()V
      // 0b2: iinc 5 1
      // 0b5: iload 1
      // 0b6: ifeq 061
      // 0b9: aload 2
      // 0ba: sipush -28038
      // 0bd: sipush -21984
      // 0c0: invokestatic com/larpclient/module/w9.b (II)Ljava/lang/String;
      // 0c3: iload 1
      // 0c4: ifne 0ea
      // 0c7: invokevirtual com/google/gson/JsonObject.has (Ljava/lang/String;)Z
      // 0ca: ifeq 0dc
      // 0cd: aload 0
      // 0ce: getfield com/larpclient/module/w9.M Ljava/util/Map;
      // 0d1: aload 2
      // 0d2: invokedynamic accept (Lcom/google/gson/JsonObject;)Ljava/util/function/BiConsumer; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;Ljava/lang/Object;)V, com/larpclient/module/w9.Y (Lcom/google/gson/JsonObject;Ljava/lang/String;Lcom/larpclient/module/z;)V, (Ljava/lang/String;Lcom/larpclient/module/z;)V ]
      // 0d7: invokeinterface java/util/Map.forEach (Ljava/util/function/BiConsumer;)V 2
      // 0dc: aload 2
      // 0dd: iload 1
      // 0de: ifne 105
      // 0e1: sipush -28065
      // 0e4: sipush 16985
      // 0e7: invokestatic com/larpclient/module/w9.b (II)Ljava/lang/String;
      // 0ea: invokevirtual com/google/gson/JsonObject.has (Ljava/lang/String;)Z
      // 0ed: ifeq 104
      // 0f0: aload 0
      // 0f1: aload 2
      // 0f2: sipush -28065
      // 0f5: sipush 16985
      // 0f8: invokestatic com/larpclient/module/w9.b (II)Ljava/lang/String;
      // 0fb: invokevirtual com/google/gson/JsonObject.get (Ljava/lang/String;)Lcom/google/gson/JsonElement;
      // 0fe: invokevirtual com/google/gson/JsonElement.getAsString ()Ljava/lang/String;
      // 101: putfield com/larpclient/module/w9.o Ljava/lang/String;
      // 104: aload 2
      // 105: sipush -28075
      // 108: sipush -6442
      // 10b: invokestatic com/larpclient/module/w9.b (II)Ljava/lang/String;
      // 10e: invokevirtual com/google/gson/JsonObject.has (Ljava/lang/String;)Z
      // 111: ifeq 128
      // 114: aload 0
      // 115: aload 2
      // 116: sipush -28075
      // 119: sipush -6442
      // 11c: invokestatic com/larpclient/module/w9.b (II)Ljava/lang/String;
      // 11f: invokevirtual com/google/gson/JsonObject.get (Ljava/lang/String;)Lcom/google/gson/JsonElement;
      // 122: invokevirtual com/google/gson/JsonElement.getAsString ()Ljava/lang/String;
      // 125: putfield com/larpclient/module/w9.x Ljava/lang/String;
      // 128: aload 0
      // 129: bipush 0
      // 12a: putfield com/larpclient/module/w9.a Z
      // 12d: goto 159
      // 130: astore 2
      // 131: sipush -28062
      // 134: sipush 4699
      // 137: invokestatic com/larpclient/module/w9.b (II)Ljava/lang/String;
      // 13a: sipush -28048
      // 13d: sipush 28210
      // 140: invokestatic com/larpclient/module/w9.b (II)Ljava/lang/String;
      // 143: aload 2
      // 144: invokestatic com/larpclient/gw.F (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V
      // 147: aload 0
      // 148: bipush 0
      // 149: putfield com/larpclient/module/w9.a Z
      // 14c: goto 159
      // 14f: astore 8
      // 151: aload 0
      // 152: bipush 0
      // 153: putfield com/larpclient/module/w9.a Z
      // 156: aload 8
      // 158: athrow
      // 159: return
      // try (14 -> 133): 137 java/lang/Exception
      // try (14 -> 133): 150 null
      // try (137 -> 146): 150 null
      // try (150 -> 151): 150 null
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void V() {
      boolean var10000 = w8.S;
      this.a = true;
      boolean var1 = var10000;
      boolean var8 = false /* VF: Semaphore variable */;

      label86: {
         try {
            var8 = true;
            i[] var2 = this.K;
            int var3 = var2.length;
            int var4 = 0;

            while (true) {
               if (var4 < var3) {
                  i var5 = var2[var4];
                  var5.setValue("None");
                  if (var1) {
                     break;
                  }

                  var4++;
                  if (!var1) {
                     continue;
                  }
               }

               var2 = this.K;
               var3 = var2.length;
               break;
            }

            var4 = 0;

            while (var4 < var3) {
               i var13 = var2[var4];
               var13.K();
               var4++;
               if (var1) {
                  break;
               }
            }

            Iterator var10 = this.M.values().iterator();

            while (true) {
               if (var10.hasNext()) {
                  z var11 = (z)var10.next();
                  if (var1) {
                     var8 = false;
                     break label86;
                  }

                  var11.K();
                  if (!var1) {
                     continue;
                  }

                  var8 = false;
                  break;
               }

               var8 = false;
               break;
            }
         } finally {
            if (var8) {
               this.a = false;
            }
         }

         this.a = false;
      }

      this.S();
   }

   public List<p<?>> a() {
      return List.of(this.K);
   }

   public List<p<?>> i$Listp() {
      return List.of(this.d, this.E);
   }

   public List<p<?>> b() {
      return List.copyOf(this.M.values());
   }

   @Override
   public Set<y> getNetworkImpacts() {
      return Set.of(y.Z, y.U);
   }

   @Override
   public void onEnable() {
      label17: {
         label16: {
            boolean var10000 = w8.S;
            this.i();
            boolean var1 = var10000;
            n7 var2 = this.h();
            if (!var1) {
               if (var2 == null) {
                  break label16;
               }

               var2.enable();
            }

            if (!var1) {
               break label17;
            }
         }

         gw.C("FakeSpawner", "Enabled before its implementation attached; piles start on the first tick that has it");
      }

      gw.C("FakeSpawner", "Active: {} / {} / {}; withdrawal purchases validate raw server lore", this.A(0), this.A(1), this.A(2));
      gw.a("FakeSpawner", "Inventory clicks predict against real backing reservations; compact block choices show native icons and retain saved legacy selections");
   }

   @Override
   public void onTick() {
      boolean var10000 = w8.S;
      n7 var2 = this.h();
      boolean var1 = var10000;
      n7 var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.tick(getMc());
   }

   @Override
   public void onDisable() {
      boolean var1 = w8.S;
      n7 var2 = this.P();
      if (!var1) {
         if (var2 != null) {
            try {
               var2.release();
            } catch (RuntimeException var4) {
               gw.F("FakeSpawner", "Runtime release failed at disable; saved piles retained", var4);
            }
         }

         j = null;
         gw.C("FakeSpawner", "Runtime released; saved piles retained for matching world/player restoration");
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }
}
