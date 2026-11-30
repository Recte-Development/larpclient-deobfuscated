package com.larpclient.loader.features.q3;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.larpclient.ag;
import com.larpclient.at;
import com.larpclient.b_;
import com.larpclient.gk;
import com.larpclient.gw;
import com.larpclient.py;
import com.larpclient.q0;
import com.larpclient.loader.features.q3.iq.o;
import com.larpclient.module.w9;
import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import it.unimi.dsi.fastutil.longs.LongSet;
import it.unimi.dsi.fastutil.longs.LongSets;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screens.inventory.CreativeModeInventoryScreen.ItemPickerMenu;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.ParticleEngine;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.BlockPos.MutableBlockPos;
import net.minecraft.core.Holder.Reference;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.Style;
import net.minecraft.network.chat.TextColor;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.ItemTags;
import net.minecraft.util.Mth;
import net.minecraft.world.Container;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ChestMenu;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.component.ItemContainerContents;
import net.minecraft.world.item.component.ItemLore;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.item.enchantment.ItemEnchantments;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.ShulkerBoxBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.SpawnerBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.level.storage.LevelResource;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

public final class iq {
   private static  iq G;
   private static final int a = 45;
   private static  String b;
   private static final long n = 1800L;
   private static final long r = 650L;
   private static final int I = 64648;
   private static final int MS = 16711680;
   private static final double F = 75.0;
   private final Map<Long, Long> z = new HashMap<>();
   private final Map<Long, Map<Item, Integer>> MK = new HashMap<>();
   private final Map<Long, Integer> q = new ConcurrentHashMap<>();
   private final Set<Long> Z = ConcurrentHashMap.newKeySet();
   private final Map<Long, o> k = new HashMap<>();
   private final Map<Long, Deque<com.larpclient.loader.features.q3.iq.d>> K = new HashMap<>();
   private final Map<Integer, ItemStack> B = new HashMap<>();
   private final Map<Long, com.larpclient.loader.features.q3.iq.c> f = new HashMap<>();
   private volatile Map<Long, SpawnerBlockEntity> c = new ConcurrentHashMap<>();
   private final Long2ObjectMap<List<SpawnerBlockEntity>> Y = new Long2ObjectOpenHashMap();
   private final Map<Long, Long> U = new HashMap<>();
   private final Map<Long, Float> u = new HashMap<>();
   private final Map<Long, Integer> S = new HashMap<>();
   private int h;
   private final Set<Integer> E = new HashSet<>();
   private final Map<Integer, com.larpclient.loader.features.q3.iq.b> d = new HashMap<>();
   private BlockPos p;
   private int P = -1;
   private final Map<Long, Integer> s = new HashMap<>();
   private final Map<Long, Double> l = new HashMap<>();
   private final Map<Long, Integer> Q = new ConcurrentHashMap<>();
   private final Set<Long> W = new HashSet<>();
   private final Map<Item, Double> H = new HashMap<>();
   private final Set<Long> L = ConcurrentHashMap.newKeySet();
   private volatile Level Mf;
   private LocalPlayer A;
   private Item M;
   private String w;
   private volatile Map<Item, ag> V = Map.of();
   private volatile LongSet e = LongSets.EMPTY_SET;
   private volatile LongSet m = LongSets.EMPTY_SET;
   private final Map<Long, Long> X = new ConcurrentHashMap<>();
   private final Map<Long, ag> T = new ConcurrentHashMap<>();
   private final Map<Long, com.larpclient.loader.features.q3.iq.u> Mj = new HashMap<>();
   private final List<JsonElement> Mo = new ArrayList<>();
   private String j;
   private boolean C = true;
   private long x;
   private long O;
   private long g;
   private long R;
   private long o;
   private long i;
   private final Set<ItemStack> v = Collections.newSetFromMap(new IdentityHashMap<>());
   private final Set<ItemStack> N = Collections.newSetFromMap(new WeakHashMap<>());
   private InteractionHand D;
   private int y = -1;
   private int J = -1;
   private final Set<Long> Ms = ConcurrentHashMap.newKeySet();
   private long t;
   public static boolean Mk;
   private static  String[] ab;
   private static  String[] bb;

   private static Path O() {
      return FabricLoader.getInstance().getConfigDir().resolve(a(-17378, 4773));
   }

   void j(Container var1) {
      boolean var10000 = Mk;
      this.v.clear();
      boolean var2 = var10000;
      this.N.clear();
      int var3 = 0;

      while (var3 < var1.getContainerSize()) {
         ItemStack var4 = var1.getItem(var3);
         if (!var2) {
            if (!var4.isEmpty()) {
               this.v.add(var4);
            }

            var3++;
         }

         if (var2) {
            break;
         }
      }
   }

   public ItemStack f(ItemStack var1, ItemStack var2) {
      java.util.Set<net.minecraft.world.item.ItemStack> var4 = null;
      iq var5 = null;
      boolean var3 = Mk;
      ItemStack var10000 = var2;
      if (!var3) {
         label21:
         if (!var2.isEmpty()) {
            label38: {
               var4 = this.v;
               label30:
               if (!var3) {
                  if (!this.v.contains(var1)) {
                     var4 = this.N;
                     if (var3) {
                        break label30;
                     }

                     if (!this.N.contains(var1)) {
                        break label21;
                     }
                  }

                  var5 = this;
                  if (var3) {
                     break label38;
                  }

                  var4 = this.N;
               }

               var4.add(var2);
               if (!Boolean.getBoolean(a(-17360, -13930))) {
                  break label21;
               }

               var5 = this;
            }

            var5.o++;
         }

         var10000 = var2;
      }

      return var10000;
   }

   public void E() {
      boolean var10000 = Mk;
      Minecraft var2 = Minecraft.getInstance();
      boolean var1 = var10000;
      Minecraft var3 = var2;
      if (!var1) {
         if (!var2.isSameThread()) {
            return;
         }

         var3 = var2;
      }

      if (!var1) {
         if (var3.player == null) {
            return;
         }

         this.j(var2.player.getInventory());
         if (var1) {
            return;
         }

         var3 = var2;
      }

      if (!var3.player.containerMenu.getCarried().isEmpty()) {
         this.v.add(var2.player.containerMenu.getCarried());
      }

      com.larpclient.loader.features.q3.g.F();
   }

   public void h() {
      boolean var1 = Mk;
      iq var10000 = this;
      if (!var1) {
         this.b();
         if (!Boolean.getBoolean(a(-17352, 7889))) {
            return;
         }

         var10000 = this;
      }

      var10000.O++;
   }

   public void q(int var1, int var2) {
      if (Boolean.getBoolean(a(-17360, -13930))) {
         this.g += var1;
         this.R += var2;
      }
   }

   public boolean F(ItemStack var1) {
      boolean var2 = Mk;
      boolean var10000 = this.u();
      if (!var2) {
         if (var10000) {
            LocalPlayer var3 = Minecraft.getInstance().player;
            if (var3 != null) {
               ItemStack var4 = var1;
               if (!var2) {
                  if (var1 == var3.getMainHandItem()) {
                     var10000 = this.s$Z(var3.getInventory().getSelectedSlot());
                     if (var2) {
                        return var10000;
                     }

                     if (var10000) {
                        return true;
                     }
                  }

                  var4 = var1;
               }

               if (var4 == var3.getOffhandItem()) {
                  var10000 = this.s$Z(40);
                  if (var2) {
                     return var10000;
                  }

                  if (var10000) {
                     return true;
                  }
               }
            }

            return false;
         }

         var10000 = false;
      }

      return var10000;
   }

   public void V() {
      boolean var11 = false;
      boolean var9 = false;
      boolean var1 = Mk;
      Minecraft var2 = Minecraft.getInstance();
      if (!var1) {
         if (var2 != null && !var2.isSameThread()) {
            throw new IllegalStateException(a(-17395, -18067));
         }

         this.M();
         ra.E(a(-17407, -12073));
         com.larpclient.loader.features.q3.g.t();
         this.v.clear();
         this.N.clear();
         this.c = new ConcurrentHashMap<>();
         this.Y.clear();
         this.e = LongSets.EMPTY_SET;
         this.m = LongSets.EMPTY_SET;
         this.Mf = null;
         this.P = -1;
         this.D = null;
         this.J = -1;
         this.S.clear();
         this.h = 0;
         this.Ms.clear();
         this.E.clear();
         this.d.clear();
         this.s.clear();
         this.l.clear();
         this.Q.clear();
         this.W.clear();
         this.H.clear();
         this.L.clear();
      }

      Iterator var3 = new ArrayList<>(this.u.keySet()).iterator();

      iq var10000;
      while (true) {
         if (var3.hasNext()) {
            Long var4 = (Long)var3.next();
            var10000 = this;
            if (var1) {
               break;
            }

            this.k(BlockPos.of(var4));
            if (!var1) {
               continue;
            }

            in.Z = !in.Z;
         }

         var10000 = this;
         break;
      }

      var9 = var10000.q.isEmpty();
      label91:
      if (!var1) {
         if (var9) {
            var9 = this.Z.isEmpty();
            if (var1) {
               break label91;
            }

            if (var9) {
               var9 = false;
               break label91;
            }
         }

         var9 = true;
      }

      boolean var7 = var9;
      this.q.clear();
      this.T.clear();
      this.Mj.clear();
      this.Mo.clear();
      this.j = null;
      this.Z.clear();
      this.z.clear();
      this.MK.clear();
      this.k.clear();
      this.K.clear();
      this.B.clear();
      Iterator var8 = this.X.keySet().iterator();

      while (true) {
         if (var8.hasNext()) {
            long var5 = (Long)var8.next();
            if (var1) {
               break;
            }

            this.T(BlockPos.of(var5));
            if (!var1) {
               continue;
            }
         }

         this.X.clear();
         this.m = LongSets.EMPTY_SET;
         this.f.clear();
         this.u.clear();
         this.U.clear();
         this.p = null;
         this.A = null;
         this.M = null;
         break;
      }

      Minecraft var10 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var10 = var2;
      }

      label68: {
         label67: {
            if (!var1) {
               if (!(var10.gui.screen() instanceof ia)) {
                  var11 = var2.gui.screen() instanceof i5;
                  if (var1) {
                     break label68;
                  }

                  if (!var11) {
                     break label67;
                  }
               }

               var10 = var2;
            }

            var10.gui.setScreen(null);
         }

         var11 = var7;
      }

      if (var11) {
         Minecraft var12 = var2;
         if (!var1) {
            if (var2.level == null) {
               return;
            }

            var12 = var2;
         }

         var12.levelExtractor.allChanged();
      }
   }

   private void H() {
      net.minecraft.client.multiplayer.@org.jspecify.annotations.Nullable ClientLevel var14 = null;
      net.minecraft.client.player.@org.jspecify.annotations.Nullable LocalPlayer var16 = null;
      iq var17 = null;
      boolean var1;
      Minecraft var2;
      Minecraft var13;
      boolean var10000 = Mk;
      var2 = Minecraft.getInstance();
      var1 = var10000;
      var13 = var2;
      label115:
      if (!var1) {
         if (var2 != null) {
            var13 = var2;
            if (var1) {
               break label115;
            }

            if (!var2.isSameThread()) {
               throw new IllegalStateException(a(-17295, 398));
            }
         }

         var13 = var2;
      }

      label108: {
         if (!var1) {
            if (var13 == null) {
               var14 = null;
               break label108;
            }

            var13 = var2;
         }

         var14 = var13.level;
      }

      ClientLevel var3;
      label102: {
         var3 = var14;
         var13 = var2;
         if (!var1) {
            if (var2 == null) {
               var16 = null;
               break label102;
            }

            var13 = var2;
         }

         var16 = var13.player;
      }

      LocalPlayer var4 = var16;
      Item var5 = this.U();
      if (!var1) {
         label93: {
            if (var3 == this.Mf && var4 == this.A) {
               var17 = this;
               if (var1) {
                  break label93;
               }

               if (this.O().equals(this.w)) {
                  var17 = this;
                  if (var1) {
                     break label93;
                  }

                  if (this.u()) {
                     return;
                  }
               }
            }

            this.V();
            this.Mf = var3;
            this.A = var4;
            this.M = var5;
            var17 = this;
         }

         var17.w = this.O$String();
      }

      HashMap var6 = new HashMap();
      w9 var7 = w9.W();
      label60:
      if (!var1) {
         if (var7 != null) {
            ag[] var8 = ag.values();
            int var9 = var8.length;
            int var10 = 0;

            while (var10 < var9) {
               ag var11 = var8[var10];
               String var12 = var7.A(var11.ordinal());
               if (var1) {
                  break label60;
               }

               if (!var1) {
                  if (var12 != null && !var1 && !var12.isBlank()) {
                     var6.put(t(var12), var11);
                  }

                  var10++;
               }

               if (var1) {
                  break;
               }
            }
         }

         this.V = Map.copyOf(var6);
      }

      if (var3 != null && var4 != null) {
         iq var18 = this;
         if (!var1) {
            if (!this.u()) {
               return;
            }

            this.j = this.Q(var2);
            this.c();
            var18 = this;
         }

         var18.C = true;
      }
   }

   private String Q(Minecraft var1) {
      boolean var2;
      String var4;
      label37: {
         var2 = Mk;
         Minecraft var10000 = var1;
         if (!var2) {
            if (var1.getCurrentServer() != null) {
               var4 = var1.getCurrentServer().ip;
               break label37;
            }

            var10000 = var1;
         }

         if (!var2) {
            if (var10000.getSingleplayerServer() == null) {
               var4 = null;
               break label37;
            }

            var10000 = var1;
         }

         var4 = "singleplayer:" + var10000.getSingleplayerServer().getWorldPath(LevelResource.ROOT).toAbsolutePath().normalize();
      }

      String var3 = var4;
      var4 = var3;
      if (!var2) {
         if (var3 == null) {
            return null;
         }

         var4 = var3;
      }

      return var4 + "|" + var1.level.dimension().identifier() + "|" + var1.player.getUUID();
   }

   private void c() {
      boolean var1 = Mk;
      iq var10000 = this;
      if (!var1) {
         if (this.j == null) {
            return;
         }

         var10000 = this;
      }

      var10000.W(O());
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   private void W(Path var1) {
      JsonObject var29 = null;
      int var30 = 0;
      boolean var2 = Mk;
      if (this.j != null) {
         Path var10000 = var1;
         if (var2) {
            JsonObject var3;
            label176: {
               try {
                  label184: {
                     String var10001;
                     label173: {
                        var3 = q0.k(var10000);
                        var29 = var3;
                        label172:
                        if (!var2) {
                           if (var3.has(a(-17293, 2910))) {
                              var29 = var3;
                              var10001 = a(-17293, 2910);
                              if (var2) {
                                 break label173;
                              }

                              if (var3.get(var10001).isJsonObject()) {
                                 var29 = var3;
                                 if (var2) {
                                    break label172;
                                 }

                                 if (var3.getAsJsonObject(a(-17293, 2910)).has(this.j)) {
                                    for (JsonElement var5 : var3.getAsJsonObject(a(-17293, 2910)).getAsJsonArray(this.j)) {
                                       if (var2) {
                                          break label184;
                                       }

                                       this.Mo.add(var5.deepCopy());
                                       if (var2) {
                                          break;
                                       }
                                    }
                                 }
                              }
                           }

                           var29 = var3;
                        }

                        var10001 = this.j;
                     }

                     var30 = (var29.has(var10001) ? 1 : 0);
                     if (var2) {
                        break label176;
                     }

                     if (var30 == 0) {
                        return;
                     }
                  }
               } catch (Exception var23) {
                  gw.F(a(-17383, 26266), a(-17371, 6800), var23);
                  return;
               }

               try {
                  var30 = 0;
               } catch (Exception var19) {
                  gw.F(a(-17383, 26266), a(-17371, 6800), var19);
                  return;
               }
            }

            try {
               int var24 = var30;

               for (JsonElement var6 : var3.getAsJsonArray(this.j)) {
                  boolean var31 = var2;

                  try {
                     label212: {
                        if (var31) {
                           return;
                        }

                        JsonObject var7 = var6.getAsJsonObject();
                        long var8 = var7.get(a(-17288, 14705)).getAsLong();
                        ag var10 = ag.valueOf(var7.get(a(-17379, -1328)).getAsString());
                        int var11 = var7.get(a(-17297, -22592)).getAsInt();
                        JsonElement var32 = var7.get(a(-17388, -18800));

                        long var12;
                        ArrayList var14;
                        label103:
                        while (true) {
                           var12 = var32.getAsLong();
                           var14 = new ArrayList();
                           Iterator var15 = var7.getAsJsonArray(a(-17284, 27284)).iterator();

                           while (true) {
                              if (!var15.hasNext()) {
                                 break label103;
                              }

                              JsonElement var16 = (JsonElement)var15.next();
                              var32 = var16;
                              if (var2) {
                                 break;
                              }

                              JsonObject var17 = var16.getAsJsonObject();
                              var14.add(
                                 new com.larpclient.loader.features.q3.iq.z(
                                    var17.get(a(-17372, -5474)).getAsInt(),
                                    var17.get(a(-17291, -5485)).getAsString(),
                                    var17.get(a(-17404, -11834)).getAsInt(),
                                    var17.get(a(-17302, 21791)).getAsInt()
                                 )
                              );
                              if (var2) {
                                 break label103;
                              }
                           }
                        }

                        HashMap var26 = new HashMap();
                        int var33 = (var7.has(a(-17357, -11460)) ? 1 : 0);
                        if (!var2) {
                           if (var33 != 0) {
                              for (Entry var28 : var7.getAsJsonObject(a(-17292, -27875)).entrySet()) {
                                 if (var2) {
                                    throw new IllegalArgumentException(a(-17362, -15390));
                                 }

                                 int var18 = ((JsonElement)var28.getValue()).getAsInt();
                                 if (var18 > 0) {
                                    var26.put((String)var28.getKey(), var18);
                                 }

                                 if (var2) {
                                    break;
                                 }
                              }
                           }

                           var33 = var11;
                        }

                        if (!var2) {
                           if (var33 < 1) {
                              throw new IllegalArgumentException(a(-17362, -15390));
                           }

                           var33 = var11;
                        }

                        if (!var2) {
                           if (var33 > 100000) {
                              throw new IllegalArgumentException(a(-17362, -15390));
                           }

                           var33 = (var11 ? 1 : 0);
                        }

                        label123:
                        if (!var2) {
                           if (var33 > 1) {
                              var33 = (var14.isEmpty() ? 1 : 0);
                              if (var2) {
                                 break label123;
                              }

                              if (var33 != 0) {
                                 throw new IllegalArgumentException(a(-17362, -15390));
                              }
                           }

                           if (var2) {
                              break label212;
                           }

                           var33 = (this.Mj.containsKey(var8) ? 1 : 0);
                        }

                        if (var33 != 0) {
                           throw new IllegalArgumentException(a(-17362, -15390));
                        }

                        this.Mj.put(var8, new com.larpclient.loader.features.q3.iq.u(var8, var10, var11, var12, var14, var26));
                     }
                  } catch (RuntimeException var21) {
                     var24++;
                     this.Mo.add(var6.deepCopy());
                  }

                  if (var2) {
                     break;
                  }
               }

               if (var24 > 0) {
                  gw.b(a(-17383, 26266), a(-17345, 8791), new Object[]{var24});
               }
            } catch (Exception var22) {
               gw.F(a(-17383, 26266), a(-17371, 6800), var22);
            }
         } else if (Files.exists(var1)) {
            label85:
            try {
               var10000 = var1;
               break label85;
            } catch (Exception var20) {
               gw.F(a(-17383, 26266), a(-17371, 6800), var20);
            }
         }
      }
   }

   private void M() {
      boolean var1 = Mk;
      iq var10000 = this;
      if (!var1) {
         if (this.j == null) {
            return;
         }

         var10000 = this;
      }

      var10000.M(O());
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   // $VF: Irreducible bytecode has more than 5 nodes in sequence and was not entirely decomposed
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void M(Path var1) {

      iq var26 = null;
      boolean var2 = Mk;
      if (this.j != null) {
         try {
            JsonObject var22;
            label282: {
               Path var10000 = var1;
               if (!var2) {
                  if (!Files.exists(var1)) {
                     var22 = new JsonObject();
                     break label282;
                  }

                  var10000 = var1;
               }

               var22 = q0.k(var10000);
            }

            JsonObject var3;
            JsonArray var4;
            label289: {
               String var10001;
               label290: {
                  var3 = var22;
                  var4 = new JsonArray();
                  var22 = var3;
                  if (!var2) {
                     if (var3.has(this.j)) {
                        var22 = var3;
                        var10001 = this.j;
                        if (var2) {
                           break label290;
                        }

                        if (!var3.get(this.j).isJsonArray()) {
                           throw new IOException(a(-17402, 30970));
                        }
                     }

                     var22 = var3;
                  }

                  if (var2) {
                     break label289;
                  }

                  var10001 = a(-17369, 27348);
               }

               if (var22.has(var10001)) {
                  var22 = var3;
                  if (var2) {
                     break label289;
                  }

                  if (!var3.get(a(-17293, 2910)).isJsonObject()) {
                     throw new IOException(a(-17289, -10494));
                  }
               }

               var22 = var3;
            }

            if (!var2) {
               var22 = var22.has(a(-17293, 2910)) ? var3.getAsJsonObject(a(-17293, 2910)) : new JsonObject();
            }

            JsonObject var5;
            label259: {
               var5 = var22;
               var22 = var5;
               iq var31 = this;
               if (!var2) {
                  if (!var5.has(this.j)) {
                     break label259;
                  }

                  var22 = var5;
                  var31 = this;
               }

               if (!var22.get(var31.j).isJsonArray()) {
                  throw new IOException(a(-17310, -23180));
               }
            }

            JsonArray var6 = new JsonArray();
            Iterator var7 = this.Mo.iterator();

            label252: {
               long var9;
               Entry var17;
               label251:
               while (true) {
                  if (var7.hasNext()) {
                     JsonElement var25 = (JsonElement)var7.next();
                     if (var2) {
                        var17 = (Entry)var25;
                        var9 = (Long)var17.getKey();
                        if (var2) {
                           return;
                        }

                        var26 = this;
                        break;
                     }

                     JsonElement var8 = var25;
                     var6.add(var8.deepCopy());
                     if (!var2) {
                        continue;
                     }

                     if (!var6.isEmpty()) {
                        var5.add(this.j, var6);
                        var3.add(a(-17293, 2910), var5);
                     }

                     var7 = this.Mj.values().iterator();
                  } else {
                     if (!var6.isEmpty()) {
                        var5.add(this.j, var6);
                        var3.add(a(-17293, 2910), var5);
                     }

                     var7 = this.Mj.values().iterator();
                  }

                  while (var7.hasNext()) {
                     com.larpclient.loader.features.q3.iq.u var18 = (com.larpclient.loader.features.q3.iq.u)var7.next();
                     if (var2) {
                        var17 = (Entry)var4;
                        var9 = (Long)var17.getKey();
                        if (var2) {
                           return;
                        }

                        var26 = this;
                        break label251;
                     }

                     var4.add(var18.toJson());
                     if (var2) {
                        var7 = this.q.entrySet().iterator();
                        if (!var7.hasNext()) {
                           break label252;
                        }

                        var17 = (Entry)var7.next();
                        var9 = (Long)var17.getKey();
                        if (var2) {
                           return;
                        }

                        var26 = this;
                        break label251;
                     }
                  }

                  var7 = this.q.entrySet().iterator();
                  if (!var7.hasNext()) {
                     break label252;
                  }

                  var17 = (Entry)var7.next();
                  var9 = (Long)var17.getKey();
                  if (var2) {
                     return;
                  }

                  var26 = this;
                  break;
               }

               label239:
               while (true) {
                  Object var27 = var26.Mj;
                  if (!var2) {
                     if (var26.Mj.containsKey(var9)) {
                        if (!var7.hasNext()) {
                           break;
                        }

                        var17 = (Entry)var7.next();
                        var9 = (Long)var17.getKey();
                        if (var2) {
                           return;
                        }

                        var26 = this;
                        continue;
                     }

                     var27 = var17.getValue();
                  }

                  Deque var11;
                  if (!var2) {
                     if ((Integer)var27 < 1) {
                        if (!var7.hasNext()) {
                           break;
                        }

                        var17 = (Entry)var7.next();
                        var9 = (Long)var17.getKey();
                        if (var2) {
                           return;
                        }

                        var26 = this;
                        continue;
                     }

                     var11 = this.K.get(var9);
                     var27 = var11;
                     if (!var2) {
                        if (var11 == null) {
                           var11 = new ArrayDeque();
                        }

                        var27 = var17.getValue();
                     }
                  } else {
                     var11 = (Deque)var27;
                     var27 = var11;
                     if (!var2) {
                        if (var11 == null) {
                           var11 = new ArrayDeque();
                        }

                        var27 = var17.getValue();
                     }
                  }

                  ArrayList var12;
                  Iterator var13;
                  label299: {
                     int var29 = (Integer)var27;
                     if (!var2) {
                        if (var29 <= 1) {
                           var12 = new ArrayList();
                           var13 = var11.iterator();
                           break label299;
                        }

                        var29 = (var11.isEmpty() ? 1 : 0);
                     }

                     if (var29 != 0) {
                        if (!var7.hasNext()) {
                           break;
                        }

                        var17 = (Entry)var7.next();
                        var9 = (Long)var17.getKey();
                        if (var2) {
                           return;
                        }

                        var26 = this;
                        continue;
                     }

                     var12 = new ArrayList();
                     var13 = var11.iterator();
                  }

                  while (true) {
                     label225:
                     if (var13.hasNext()) {
                        com.larpclient.loader.features.q3.iq.d var14 = (com.larpclient.loader.features.q3.iq.d)var13.next();
                        var26 = this;
                        if (var2) {
                           break;
                        }

                        label303: {
                           ItemStack var15 = this.B.get(var14.preferredSlot);
                           if (!var2) {
                              if (var15 != null) {
                                 boolean var30 = var15.isEmpty();
                                 if (var2) {
                                    break label303;
                                 }

                                 if (!var30) {
                                    var12.add(
                                       new com.larpclient.loader.features.q3.iq.z(
                                          var14.preferredSlot,
                                          ((net.minecraft.core.registries.BuiltInRegistries)null).ITEM.getKey(var14.stack.getItem()).toString(),
                                          var14.stack.getCount(),
                                          var15.getCount()
                                       )
                                    );
                                    break label303;
                                 }

                                 var12.clear();
                              } else {
                                 var12.clear();
                              }
                           }

                           if (!var2) {
                              break label225;
                           }

                           var12.add(
                              new com.larpclient.loader.features.q3.iq.z(
                                 var14.preferredSlot, ((net.minecraft.core.registries.BuiltInRegistries)null).ITEM.getKey(var14.stack.getItem()).toString(), var14.stack.getCount(), var15.getCount()
                              )
                           );
                        }

                        if (!var2) {
                           continue;
                        }
                     }

                     if (!var2) {
                        if (var12.isEmpty()) {
                           if ((Integer)var17.getValue() == 1) {
                              HashMap var19 = new HashMap();
                              this.MK.getOrDefault(var9, Map.of()).forEach((var1x, var2x) -> var19.put(BuiltInRegistries.ITEM.getKey(var1x).toString(), var2x));
                              var4.add(
                                 new com.larpclient.loader.features.q3.iq.u(
                                       var9,
                                       this.s(BlockPos.of(var9)),
                                       (Integer)var17.getValue(),
                                       this.z.getOrDefault(var9, System.currentTimeMillis()),
                                       var12,
                                       var19
                                    )
                                    .toJson()
                              );
                              if (var2) {
                                 break label239;
                              }
                           } else if (var2) {
                              break label239;
                           }
                        } else {
                           HashMap var20 = new HashMap();
                           this.MK.getOrDefault(var9, Map.of()).forEach((var1x, var2x) -> var19.put(BuiltInRegistries.ITEM.getKey(var1x).toString(), var2x));
                           var4.add(
                              new com.larpclient.loader.features.q3.iq.u(
                                    var9,
                                    this.s(BlockPos.of(var9)),
                                    (Integer)var17.getValue(),
                                    this.z.getOrDefault(var9, System.currentTimeMillis()),
                                    var12,
                                    var20
                                 )
                                 .toJson()
                           );
                           if (var2) {
                              break label239;
                           }
                        }
                     } else if ((Integer)var12 == 1) {
                        HashMap var21 = new HashMap();
                        this.MK.getOrDefault(var9, Map.of()).forEach((var1x, var2x) -> var19.put(BuiltInRegistries.ITEM.getKey(var1x).toString(), var2x));
                        var4.add(
                           new com.larpclient.loader.features.q3.iq.u(
                                 var9,
                                 this.s(BlockPos.of(var9)),
                                 (Integer)var17.getValue(),
                                 this.z.getOrDefault(var9, System.currentTimeMillis()),
                                 var12,
                                 var21
                              )
                              .toJson()
                        );
                        if (var2) {
                           break label239;
                        }
                     } else if (var2) {
                        break label239;
                     }

                     if (!var7.hasNext()) {
                        break label239;
                     }

                     var17 = (Entry)var7.next();
                     var9 = (Long)var17.getKey();
                     if (var2) {
                        return;
                     }

                     var26 = this;
                     break;
                  }
               }
            }

            var3.add(this.j, var4);
            Files.createDirectories(var1.getParent());
            q0.k(var1, var3.toString());
         } catch (Exception var16) {
            gw.F(a(-17383, 26266), a(-17403, 22531), var16);
         }
      }
   }

   public void b() {
      this.C = true;
   }

   private void l(Minecraft var1) {
      net.minecraft.world.level.block.state.BlockState var22 = null;
      int var24 = 0;
      HashMap var25 = null;
      boolean var2 = Mk;
      iq var10000 = this;
      if (!var2) {
         if (!this.C) {
            return;
         }

         var10000 = this;
      }

      if (!var2) {
         if (var10000.Mj.isEmpty()) {
            return;
         }

         var10000 = this;
      }

      var10000.C = false;
      boolean var3 = false;
      Iterator var4 = new ArrayList<>(this.Mj.values()).iterator();

      while (true) {
         if (var4.hasNext()) {
            com.larpclient.loader.features.q3.iq.u var5 = (com.larpclient.loader.features.q3.iq.u)var4.next();
            if (var2) {
               break;
            }

            BlockPos var6 = BlockPos.of(var5.pos);
            ClientLevel var20 = var1.level;
            if (!var2) {
               if (!var1.level.hasChunkAt(var6)) {
                  continue;
               }

               var20 = var1.level;
            }

            label186: {
               label185: {
                  LevelChunk var7 = var20.getChunkAt(var6);
                  int var8 = var7.getSectionIndex(var6.getY());
                  int var21 = var8;
                  if (!var2) {
                     if (var8 < 0) {
                        break label185;
                     }

                     var21 = var8;
                  }

                  if (var21 < var7.getSections().length) {
                     var22 = var7.getSection(var8).getBlockState(var6.getX() & 15, var6.getY() & 15, var6.getZ() & 15);
                     break label186;
                  }
               }

               var22 = Blocks.AIR.defaultBlockState();
            }

            BlockState var9 = var22;
            if (this.k(var9.getBlock().asItem()) != var5.kind && !var2) {
               continue;
            }

            HashMap var10 = new HashMap();
            Iterator var11 = var5.backing.iterator();

            label176: {
               label175: {
                  int var10001;
                  label206: {
                     label173: {
                        while (true) {
                           label170:
                           if (var11.hasNext()) {
                              com.larpclient.loader.features.q3.iq.z var12 = (com.larpclient.loader.features.q3.iq.z)var11.next();
                              if (var2) {
                                 break label175;
                              }

                              label167: {
                                 label208: {
                                    com.larpclient.loader.features.q3.iq.z var23 = var12;
                                    if (!var2) {
                                       if (var12.slot >= 0) {
                                          var24 = var12.slot;
                                          if (var2) {
                                             break label167;
                                          }

                                          if (var12.slot < 36) {
                                             break label208;
                                          }
                                       }

                                       var23 = var12;
                                    }

                                    var24 = var23.slot;
                                    if (var2) {
                                       break label173;
                                    }

                                    if (var23.slot != 40) {
                                       break label170;
                                    }
                                 }

                                 var24 = var12.amount;
                              }

                              if (var2) {
                                 break label173;
                              }

                              if (var24 >= 1) {
                                 var24 = var12.reserved;
                                 if (var2) {
                                    break label173;
                                 }

                                 if (var12.reserved >= 1) {
                                    var24 = var12.amount;
                                    var10001 = var12.reserved;
                                    if (var2) {
                                       break label206;
                                    }

                                    if (var12.amount <= var12.reserved + 1) {
                                       var24 = var12.reserved;
                                       if (var2) {
                                          break label173;
                                       }

                                       if (var12.reserved <= 64) {
                                          var25 = var10;
                                          if (var2) {
                                             break;
                                          }

                                          if (!var10.containsKey(var12.slot) && !this.s(var12.slot)) {
                                             ItemStack var13 = var1.player.getInventory().getItem(var12.slot);
                                             var24 = (var13.isEmpty() ? 1 : 0);
                                             if (var2) {
                                                break label173;
                                             }

                                             if (var24 == 0) {
                                                var24 = var13.getCount();
                                                if (var2) {
                                                   break label173;
                                                }

                                                label140:
                                                if (var24 == var12.reserved) {
                                                   if (!var2) {
                                                      if (!BuiltInRegistries.ITEM.getKey(var13.getItem()).toString().equals(var12.item)) {
                                                         break label140;
                                                      }

                                                      var10.put(var12.slot, var13.copy());
                                                   }

                                                   if (!var2) {
                                                      continue;
                                                   }
                                                }
                                             }
                                          }
                                       }
                                    }
                                 }
                              }
                           }

                           var25 = var10;
                           break;
                        }

                        var24 = var25.size();
                     }

                     if (var2) {
                        break label176;
                     }

                     var10001 = var5.backing.size();
                  }

                  if (var24 != var10001 && !var2) {
                     continue;
                  }
               }

               var24 = var5.backing.stream().mapToInt(var0 -> Math.min(var0.amount, var0.reserved)).sum();
            }

            label116: {
               int var16 = var24;
               int var26 = var16;
               int var27 = var5.count;
               if (!var2) {
                  if (var16 == var5.count - 1) {
                     break label116;
                  }

                  var26 = var16;
                  var27 = var5.count;
               }

               if (var26 != var27) {
                  continue;
               }
            }

            ArrayDeque var17 = new ArrayDeque();
            com.larpclient.loader.features.q3.g.P();

            label109: {
               for (com.larpclient.loader.features.q3.iq.z var14 : var5.backing) {
                  ItemStack var15 = (ItemStack)var10.get(var14.slot);
                  if (var2) {
                     break label109;
                  }

                  this.B.put(var14.slot, var15);
                  var17.addLast(new com.larpclient.loader.features.q3.iq.d(var14.slot, var15.copyWithCount(Math.min(var14.amount, var14.reserved))));
                  if (var2) {
                     break;
                  }
               }

               this.K.put(var5.pos, var17);
               this.q.put(var5.pos, var5.count);
               this.T.put(var5.pos, var5.kind);
               this.z.put(var5.pos, var5.placedAt);
            }

            HashMap var19 = new HashMap();
            var5.purchased.forEach((var1x, var2x) -> {
               boolean var10000x = Mk;
               Identifier var4x = Identifier.tryParse(var1x);
               boolean var3x = var10000x;
               var10000x = (boolean)var4x;
               if (!var3x) {
                  if (var4x == null || var3x) {
                     return;
                  }

                  var10000x = (boolean)BuiltInRegistries.ITEM.getValue(var4x);
               }

               if (var10000x != Items.AIR) {
                  var19.put((Item)BuiltInRegistries.ITEM.getValue(var4x), var2x);
               }
            });
            if (!var2) {
               if (!var19.isEmpty()) {
                  this.MK.put(var5.pos, var19);
               }

               this.Mj.remove(var5.pos);
            }

            this.X(var5.pos);
            this.F(var1.level, var6);
            this.T(var6);
            com.larpclient.loader.features.q3.g.P();
            var3 = true;
            if (!var2) {
               continue;
            }
         }

         if (var3) {
            this.M();
         }
         break;
      }
   }

   private iq() {
   }

   public static iq N() {
      return G;
   }

   public boolean u() {
      boolean var10000 = Mk;
      w9 var2 = w9.W();
      boolean var1 = var10000;
      w9 var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return false;
         }

         var3 = var2;
      }

      if (!var1) {
         if (!var3.isEnabled()) {
            return false;
         }

         var3 = var2;
      }

      var10000 = var3.isRuntimeActive();
      return var1 ? var10000 : var10000;
   }

   public boolean I(ItemStack var1) {
      boolean var2 = Mk;
      iq var10000 = this;
      if (!var2) {
         if (!this.u()) {
            return false;
         }

         var10000 = this;
      }

      boolean var3 = var10000.l(var1);
      return var2 ? var3 : var3;
   }

   public boolean l(ItemStack var1) {
      boolean var2 = Mk;
      iq var10000 = this;
      if (!var2) {
         if (!this.p(var1)) {
            return false;
         }

         var10000 = this;
      }

      boolean var3 = var10000.v.contains(var1);
      if (var2) {
         return var3;
      }

      if (var3) {
         return true;
      }

      boolean var4 = this.N.contains(var1);
      if (var2) {
         return var4;
      }

      if (var4) {
         return true;
      }

      boolean var5 = b_.v(var1);
      return var2 ? var5 : var5;
   }

   private boolean p(ItemStack var1) {
      boolean var2 = Mk;
      ItemStack var10000 = var1;
      if (!var2) {
         if (var1 == null) {
            return false;
         }

         var10000 = var1;
      }

      if (!var2) {
         if (var10000.isEmpty()) {
            return false;
         }

         var10000 = var1;
      }

      return !i1.g(var10000) && this.k(var1.getItem()) != null;
   }

   private String O$String() {
      w9 var1 = w9.W();
      return var1.A(0) + "|" + var1.A(1) + "|" + var1.A(2);
   }

   public ag k(Item var1) {
      w9 var3 = w9.W();
      ag[] var4 = ag.values();
      int var5 = var4.length;
      int var6 = 0;
      boolean var2 = Mk;

      while (var6 < var5) {
         ag var7 = var4[var6];
         String var8 = var3.A(var7.ordinal());
         if (!var2) {
            if (var8 != null && !var8.isBlank() && var1 == t(var8)) {
               return var7;
            }

            var6++;
         }

         if (var2) {
            break;
         }
      }

      return null;
   }

   public ag s(BlockPos var1) {
      boolean var2 = Mk;
      Object var10000 = var1;
      if (!var2) {
         if (var1 == null) {
            return ag.O;
         }

         var10000 = this.T.getOrDefault(var1.asLong(), ag.O);
      }

      return (ag)var10000;
   }

   private Item k(long var1) {
      return t(w9.W().A(this.s(BlockPos.of(var1)).ordinal()));
   }

   public Item U() {
      boolean var10000 = Mk;
      w9 var2 = w9.W();
      boolean var1 = var10000;
      w9 var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return t((String)null);
         }

         var3 = var2;
      }

      return t(var3.L());
   }

   public static Item t(String var0) {
      return w9.Z(var0);
   }

   private Block y() {
      boolean var10000 = Mk;
      Item var3 = this.U();
      boolean var1 = var10000;
      Item var4 = var3;
      if (!var1) {
         if (!(var3 instanceof BlockItem)) {
            return Blocks.COBBLESTONE;
         }

         var4 = var3;
      }

      BlockItem var2 = (BlockItem)var4;
      return var2.getBlock();
   }

   public boolean u(BlockState var1) {
      boolean var2 = Mk;
      boolean var10000 = this.u();
      if (!var2) {
         if (var10000 && var1 != null) {
            if (this.k(var1.getBlock().asItem()) == null) {
               var10000 = var1.is(Blocks.SPAWNER);
               if (var2) {
                  return var10000;
               }

               if (!var10000) {
                  return false;
               }
            }

            return true;
         }

         var10000 = false;
      }

      return var10000;
   }

   public void s$V(BlockPos var1) {
      this.H();
      this.L.add(var1.asLong());
      this.q.remove(var1.asLong());
      this.X(var1.asLong());
      this.T(var1);
   }

   public BlockState T(BlockPos var1, BlockState var2) {
      return var1 == null ? var2 : this.S(var1.asLong(), var2);
   }

   public BlockState S(long var1, BlockState var3) {
      iq var9 = null;
      boolean var4;
      iq var7;
      label127: {
         var4 = Mk;
         var7 = this;
         if (!var4) {
            if (!this.e.contains(var1)) {
               return var3;
            }

            var7 = this;
         }

         if (var7.o()) {
            if (var4) {
               return var3;
            }

            if (var3 != null) {
               var7 = this;
               if (var4) {
                  break label127;
               }

               if (!this.Ms.contains(var1)) {
                  var7 = this;
                  break label127;
               }
            }
         }

         return var3;
      }

      if (!var4) {
         if (var7.Q.containsKey(var1)) {
            return Blocks.AIR.defaultBlockState();
         }

         var7 = this;
      }

      label128: {
         Set var8 = var7.L;
         if (!var4) {
            if (var7.L.contains(var1)) {
               return var3;
            }

            var9 = this;
            if (var4) {
               break label128;
            }

            var8 = this.Z;
         }

         if (var8.contains(var1)) {
            if (var4) {
               return var3;
            }

            if (var3.is(Blocks.SPAWNER)) {
               return Blocks.AIR.defaultBlockState();
            }

            var9 = this;
            if (var4) {
               break label128;
            }

            if (this.V.containsKey(var3.getBlock().asItem())) {
               return Blocks.AIR.defaultBlockState();
            }
         }

         var9 = this.q.getOrDefault(var1, 0);
      }

      int var5 = (Integer)var9;
      int var11 = var5;
      if (!var4) {
         if (var5 <= 0) {
            return var3;
         }

         if (var4) {
            return var3;
         }

         var11 = (var3.isAir() ? 1 : 0);
      }

      if (var11 == 0) {
         if (var4) {
            return var3;
         }

         if (!var3.is(Blocks.SPAWNER) && !this.V.containsKey(var3.getBlock().asItem())) {
            return var3;
         }
      }

      return Blocks.SPAWNER.defaultBlockState();
   }

   public boolean o() {
      boolean var1 = Mk;
      iq var10000 = this;
      if (!var1) {
         if (this.q.isEmpty()) {
            if (var1) {
               return !this.u() ? false : this.Mf == Minecraft.getInstance().level;
            }

            if (this.Z.isEmpty()) {
               if (var1) {
                  return !this.u() ? false : this.Mf == Minecraft.getInstance().level;
               }

               if (this.Q.isEmpty()) {
                  return false;
               }
            }
         }

         var10000 = this;
         if (var1) {
            return this.Mf == Minecraft.getInstance().level;
         }
      }

      return !var10000.u() ? false : this.Mf == Minecraft.getInstance().level;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   private void G() {
      LongOpenHashSet var2 = new LongOpenHashSet();
      boolean var10000 = Mk;
      Iterator var3 = this.q.keySet().iterator();
      boolean var1 = var10000;

      label73: {
         label72: {
            label71:
            while (true) {
               if (var3.hasNext()) {
                  long var12 = (Long)var3.next();
                  if (var1) {
                     long var8 = var12;
                     var2.add(var8);
                     if (var1) {
                        break label73;
                     }

                     if (var1) {
                        break label72;
                     }
                     break;
                  }

                  long var4 = var12;
                  var2.add(var4);
                  if (!var1) {
                     continue;
                  }

                  var3 = this.Z.iterator();
               }

               for (long var9 : this.Z) {
                  if (var1) {
                     var2.add(var9);
                     if (var1) {
                        break label73;
                     }

                     if (var1) {
                        break label72;
                     }
                     break label71;
                  }

                  var2.add(var9);
                  if (var1) {
                     break label71;
                  }
               }

               var3 = this.Q.keySet().iterator();
               break;
            }

            for (long var10 : this.Q.keySet()) {
               var2.add(var10);
               if (var1) {
                  break label73;
               }

               if (var1) {
                  break;
               }
            }
         }

         this.e = LongSets.unmodifiable(var2);
      }

      LongOpenHashSet var7 = new LongOpenHashSet();
      Iterator var11 = this.X.keySet().iterator();

      while (true) {
         if (var11.hasNext()) {
            long var5 = (Long)var11.next();
            var7.add(var5);
            if (var1) {
               break;
            }

            if (!var1) {
               continue;
            }
         }

         this.m = LongSets.unmodifiable(var7);
         break;
      }
   }

   public void P(BlockPos var1, BlockState var2) {

      java.lang.String var12 = null;
      net.minecraft.client.multiplayer.@org.jspecify.annotations.Nullable ClientLevel var33 = null;
      iq var16 = null;
      iq var17 = null;
      iq var22 = null;
      iq var23 = null;
      o var26 = null;
      iq var27 = null;
      iq var28 = null;
      iq var29 = null;
      int var10000 = (Mk ? 1 : 0);
      this.H();
      boolean var3 = (var10000 != 0);
      BlockPos var10 = var1;
      if (!var3) {
         if (var1 == null) {
            return;
         }

         var10 = var1;
      }

      long var4 = var10.asLong();
      iq var11 = this;
      if (!var3) {
         if (this.l(var4)) {
            String var35;
            String var10001;
            Object[] var10002;
            label263: {
               label262: {
                  this.h = 0;
                  this.T(var1);
                  var12 = a(-17383, 26266);
                  var10001 = a(-17405, 23942);
                  var10002 = new Object[3];
                  BlockState var10005 = var2;
                  if (!var3) {
                     if (var2 == null) {
                        break label262;
                     }

                     var10005 = var2;
                  }

                  if (var10005.isAir()) {
                     var35 = a(-17377, -7943);
                     break label263;
                  }
               }

               var35 = a(-17390, -14504);
            }

            var10002[0] = var35;
            var10002[1] = var1;
            var10002[2] = var2;
            gw.a(var12, var10001, var10002);
         }

         var11 = this;
      }

      label277: {
         Set var13 = var11.L;
         Long var30 = var4;
         if (!var3) {
            label238:
            if (var13.contains(var30)) {
               label280: {
                  BlockState var14 = var2;
                  if (!var3) {
                     if (var2 == null) {
                        break label280;
                     }

                     var14 = var2;
                  }

                  var10000 = (var14.isAir() ? 1 : 0);
                  if (var3) {
                     break label238;
                  }

                  if ((var10000 == 0)) {
                     return;
                  }
               }

               i8.k(var1);
               this.L.remove(var4);
            }

            var16 = this;
            if (var3) {
               break label277;
            }

            var13 = this.Z;
            var30 = var4;
         }

         if (var13.contains(var30)) {
            label233: {
               if (!var3) {
                  if (var2 != null) {
                     var17 = this;
                     if (var3) {
                        break label233;
                     }

                     if (this.u(var2)) {
                        this.h = 0;
                     }
                  }

                  this.f.put(var4, new com.larpclient.loader.features.q3.iq.c(var1.immutable(), System.currentTimeMillis() + 10000L));
               }

               this.Z.remove(var4);
               var17 = this;
            }

            var17.T(var1);
         }

         var16 = this.q.getOrDefault(var4, 0);
      }

      int var6;
      label222: {
         label281: {
            var6 = (Integer)var16;
            BlockState var18 = var2;
            if (!var3) {
               if (var2 == null) {
                  break label281;
               }

               var18 = var2;
            }

            var10000 = (var18.isAir() ? 1 : 0);
            if (var3) {
               break label222;
            }

            if (var10000 == 0) {
               iq var20 = this;
               if (!var3) {
                  if (!this.u()) {
                     return;
                  }

                  var20 = this;
               }

               if (!var3) {
                  if (var20.u(var2)) {
                     label208: {
                        label207: {
                           var10000 = var6;
                           if (!var3) {
                              if (var6 > 0) {
                                 break label207;
                              }

                              var22 = this;
                              if (var3) {
                                 break label208;
                              }

                              var10000 = (this.k.containsKey(var4) ? 1 : 0);
                           }

                           if (var10000 == 0) {
                              return;
                           }
                        }

                        var22 = this;
                     }

                     label198: {
                        ag var7 = var22.k(var2.getBlock().asItem());
                        if (!var3) {
                           if (var7 != null) {
                              var23 = this;
                              if (var3) {
                                 break label198;
                              }

                              if (this.T.put(var4, var7) != var7) {
                                 this.X(var4);
                              }
                           }

                           this.z.putIfAbsent(var4, System.currentTimeMillis());
                        }

                        var23 = this.k.remove(var4);
                     }

                     o var8;
                     label190: {
                        var8 = (o)var23;
                        Object var24 = var8;
                        if (!var3) {
                           if (var8 != null) {
                              var10000 = Math.max(1, var8.stackCount);
                              break label190;
                           }

                           var24 = this.q.getOrDefault(var4, 1);
                        }

                        var10000 = (Integer)var24;
                     }

                     int var9 = var10000;
                     this.q.put(var4, Math.max(1, var9));
                     String var31 = "track:" + var4;
                     String var10003 = a(-17290, 19963);
                     Object[] var10004 = new Object[]{var1, var2.getBlock(), null, null};
                     Object[] var36 = var10004;
                     byte var10006 = 2;
                     int var10007 = var9;
                     if (!var3) {
                        var10004[2] = var9;
                        var36 = var10004;
                        var10006 = 3;
                        var10007 = var8 != null ? 1 : 0;
                     }

                     var36[var10006] = Boolean.valueOf((var10007 != 0));
                     this.i(var31, 1500L, var10003, var10004);
                     var26 = var8;
                     label182:
                     if (!var3) {
                        if (var8 != null) {
                           var26 = var8;
                           if (var3) {
                              break label182;
                           }

                           if (var8.hiddenStack != null) {
                              this.C(var4, var8.hiddenStack, true);
                           }
                        }

                        var26 = var8;
                     }

                     if (var26 != null) {
                        this.M();
                     }

                     label174: {
                        Minecraft var32 = Minecraft.getInstance();
                        if (!var3) {
                           if (var32 == null) {
                              var33 = null;
                              break label174;
                           }

                           var32 = Minecraft.getInstance();
                        }

                        var33 = var32.level;
                     }

                     this.F(var33, var1);
                     if (var6 <= 0) {
                        this.T(var1);
                     }

                     if (!var3) {
                        return;
                     }
                  }

                  var20 = this;
               }

               var20.P(var1, null);
               if (!var3) {
                  return;
               }
            }
         }

         var10000 = var6;
      }

      if (!var3) {
         if (var10000 > 0) {
            this.Q(a(-17408, -17689), var1, var6, var2);
         }

         var10000 = var6;
      }

      label287: {
         label288: {
            label289: {
               label153: {
                  if (!var3) {
                     BlockPos var34;
                     label290: {
                        if (var10000 > 0) {
                           var27 = this;
                           var34 = var1;
                           if (var3) {
                              break label290;
                           }

                           if (!this.x(var1)) {
                              this.b(var1);
                              if (!var3) {
                                 break label153;
                              }
                           }
                        }

                        var27 = this;
                        if (var3) {
                           break label289;
                        }

                        var34 = var1;
                     }

                     var10000 = (var27.x(var34) ? 1 : 0);
                  }

                  if (var10000 != 0) {
                     this.K(var4, Integer.MAX_VALUE);
                     com.larpclient.loader.features.q3.g.F();
                     this.Q(a(-17384, 6490), var1);
                  }
               }

               this.z.remove(var4);
               var28 = this;
               if (var3) {
                  break label288;
               }

               this.MK.remove(var4);
               this.q.remove(var4);
               this.k.remove(var4);
               this.K.remove(var4);
               var27 = this;
            }

            var27.X(var4);
            if (var6 > 0) {
               this.T(var1);
            }

            var29 = this;
            if (var3) {
               break label287;
            }

            this.u.remove(var4);
            this.U.remove(var4);
            this.l.remove(var4);
            var28 = this;
         }

         var28.k(var1);
         if (!var1.equals(this.p)) {
            return;
         }

         var29 = this;
      }

      var29.p = null;
   }

   public void Q(BlockPos var1, ItemStack var2, int var3, boolean var4) {
      boolean var10000 = Mk;
      this.H();
      boolean var5 = var10000;
      if (this.u() && var1 != null) {
         Object var9 = this;
         if (!var5) {
            if (!this.l(var2)) {
               return;
            }

            var9 = this.Mj.remove(var1.asLong());
         }

         com.larpclient.loader.features.q3.iq.u var6 = (com.larpclient.loader.features.q3.iq.u)var9;
         if (!var5) {
            if (var6 != null) {
               this.Mo.add(var6.toJson());
               this.Q(a(-17358, -31612), var1);
            }

            this.T.put(var1.asLong(), this.k(var2.getItem()));
         }

         ItemStack var7 = var4 != false ? var2.copy() : ItemStack.EMPTY;
         byte var10 = (byte)(var4 ? 1 : 0);
         if (!var5) {
            var10 = (byte)(var4 != false ? var2.getCount() : 1);
         }

         byte var8 = var10;
         this.k.put(var1.asLong(), new o(var8, new com.larpclient.loader.features.q3.iq.d(var3, var7), System.currentTimeMillis()));
      }
   }

   public void c(BlockPos var1, BlockState var2) {
      boolean var10000 = Mk;
      this.H();
      o var4 = this.k.get(var1.asLong());
      boolean var3 = var10000;
      if (var4 != null) {
         iq var5 = this;
         if (!var3) {
            if (!this.u(var2)) {
               return;
            }

            this.Z.remove(var1.asLong());
            this.q.put(var1.asLong(), var4.stackCount);
            this.z.putIfAbsent(var1.asLong(), var4.createdAtMs);
            this.F(this.Mf, var1);
            var5 = this;
         }

         var5.T(var1);
      }
   }

   public void j() {
      boolean var10000 = Mk;
      Minecraft var2 = Minecraft.getInstance();
      boolean var1 = var10000;
      if (this.u() && var2.player != null) {
         for (Entry var4 : new ArrayList<>(this.k.entrySet())) {
            Object var6 = this;
            if (!var1) {
               if (!this.q.containsKey(var4.getKey())) {
                  continue;
               }

               var6 = var4.getValue();
            }

            o var5 = (o)var6;
            label36:
            if (!var1) {
               if (var5.hiddenStack != null) {
                  if (var1) {
                     break label36;
                  }

                  if (!var5.hiddenStack.stack.isEmpty()) {
                     this.C((Long)var4.getKey(), var5.hiddenStack, true);
                  }
               }

               this.q.put((Long)var4.getKey(), var5.stackCount);
            }

            if (var1) {
               break;
            }
         }
      }
   }

   public void R() {
      int var10000 = (Mk ? 1 : 0);
      Minecraft var2 = Minecraft.getInstance();
      boolean var1 = (var10000 != 0);
      Minecraft var6 = var2;
      if (!var1) {
         if (!var2.isSameThread()) {
            return;
         }

         var6 = var2;
      }

      if (var6.player != null && this.u()) {
         Minecraft var7 = var2;
         if (!var1) {
            if (var2.level != this.Mf) {
               return;
            }

            var7 = var2;
         }

         if (var7.player == this.A) {
            var10000 = (ra.L() ? 1 : 0);
            if (!var1) {
               if (var10000 != 0) {
                  return;
               }

               this.M(var2.player.getInventory());
               this.d.entrySet().removeIf(var1x -> {
                  int var10000x = (Mk ? 1 : 0);
                  ItemStack var3 = var2.player.getInventory().getItem(var1x.getKey());
                  boolean var2x = (var10000x != 0);
                  com.larpclient.loader.features.q3.iq.b var4x = var1x.getValue();
                  var10000x = var2.player.tickCount;
                  if (!var2x) {
                     label31:
                     if (var2.player.tickCount < var4x.expires) {
                        ItemStack var6x = var3;
                        if (!var2x) {
                           if (!var3.isEmpty()) {
                              byte var7x = var3.is(var4x.stack.getItem());
                              if (var2x) {
                                 return (var7x != 0);
                              }

                              if (var7x == 0) {
                                 break label31;
                              }
                           }

                           var6x = var3;
                        }

                        if (!var2x) {
                           if (!var6x.is(var4x.stack.getItem())) {
                              return false;
                           }

                           var6x = var3;
                        }

                        var10000x = var6x.getCount();
                        if (var2x) {
                           return (var10000x != 0);
                        }

                        if (var10000x < var4x.expected) {
                           return false;
                        }
                     }

                     var10000x = 1;
                  }

                  return (var10000x != 0);
               });
            }

            for (Entry var4 : this.B.entrySet()) {
               if (!this.k.values().stream().anyMatch(var1x -> {
                  boolean var2x = Mk;
                  o var10000x = var1x;
                  if (!var2x) {
                     if (var1x.hiddenStack == null) {
                        return false;
                     }

                     var10000x = var1x;
                  }

                  return (boolean)(var2x ? var10000x.hiddenStack.preferredSlot : var10000x.hiddenStack.preferredSlot == (Integer)var4.getKey());
               }) || var1) {
                  label75: {
                     ItemStack var5 = var2.player.getInventory().getItem((Integer)var4.getKey());
                     ItemStack var9 = var5;
                     if (!var1) {
                        if (!var5.is(((ItemStack)var4.getValue()).getItem())) {
                           break label75;
                        }

                        var9 = var5;
                     }

                     var10000 = var9.getCount();
                     if (!var1) {
                        if (var10000 <= ((ItemStack)var4.getValue()).getCount()) {
                           break label75;
                        }

                        var10000 = (this.Q((Integer)var4.getKey(), var5.getCount() - ((ItemStack)var4.getValue()).getCount()) ? 1 : 0);
                     }

                     if (var10000 != 0) {
                        break;
                     }
                  }

                  if (var1) {
                     break;
                  }
               }
            }

            return;
         }
      }
   }

   void M(Container var1) {

      ItemStack var16 = null;
      int var10000 = (Mk ? 1 : 0);
      Iterator var3 = this.B.entrySet().iterator();
      boolean var2 = (var10000 != 0);

      while (var3.hasNext()) {
         Entry var4;
         int var5;
         ItemStack var6;
         ItemStack var7;
         label104: {
            label112: {
               var4 = (Entry)var3.next();
               var5 = (Integer)var4.getKey();
               var6 = var1.getItem(var5);
               var7 = (ItemStack)var4.getValue();
               var16 = var6;
               ItemStack var10001 = var7;
               if (!var2) {
                  label100: {
                     if (var6.is(var7.getItem())) {
                        var16 = var6;
                        if (var2) {
                           break label100;
                        }

                        if (var6.getCount() >= var7.getCount()) {
                           this.t(var5, var6);
                           if (!var2) {
                              continue;
                           }
                        }
                     }

                     var16 = var6;
                  }

                  if (var2) {
                     break label112;
                  }

                  var10001 = var7;
               }

               if (!var16.is(var10001.getItem())) {
                  var10000 = 0;
                  break label104;
               }

               var16 = var6;
            }

            var10000 = var16.getCount();
         }

         int var8;
         int var9;
         label88: {
            label87: {
               var8 = var10000;
               var9 = var7.getCount() - var8;
               if (!var2) {
                  if (var8 != 0) {
                     break label87;
                  }

                  var3.remove();
               }

               if (!var2) {
                  break label88;
               }
            }

            var4.setValue(var6.copyWithCount(var8));
         }

         Iterator var10 = this.K.entrySet().iterator();

         while (true) {
            if (var10.hasNext()) {
               Entry var11 = (Entry)var10.next();
               if (var2) {
                  break;
               }

               ArrayDeque var12 = new ArrayDeque();

               label73: {
                  for (com.larpclient.loader.features.q3.iq.d var14 : (Deque)var11.getValue()) {
                     var10000 = var14.preferredSlot;
                     if (var2) {
                        break label73;
                     }

                     if (!var2) {
                        var10000 = var14.preferredSlot == var5 ? Math.min(var9, var14.stack.getCount()) : 0;
                     }

                     int var15 = var10000;
                     var10000 = var9;
                     int var20 = var15;
                     if (!var2) {
                        var9 -= var15;
                        if (var15 > 0) {
                           this.q.computeIfPresent((Long)var11.getKey(), (var1x, var2x) -> Math.max(1, var2x - var15));
                        }

                        var10000 = var14.stack.getCount();
                        var20 = var15;
                     }

                     if (var10000 > var20) {
                        var12.addLast(
                           new com.larpclient.loader.features.q3.iq.d(var14.preferredSlot, var14.stack.copyWithCount(var14.stack.getCount() - var15))
                        );
                     }

                     if (var2) {
                        break;
                     }
                  }

                  ((Deque)var11.getValue()).clear();
                  ((Deque)var11.getValue()).addAll(var12);
               }

               if (!var2) {
                  continue;
               }
            }

            gw.a(a(-17383, 26266), a(-17376, 6222), new Object[]{var5, BuiltInRegistries.ITEM.getKey(var7.getItem()), var7.getCount(), var8});
            com.larpclient.loader.features.q3.g.F();
            break;
         }

         if (var2) {
            break;
         }
      }
   }

   private boolean Q(int var1, int var2) {
      int var10000 = (Mk ? 1 : 0);
      Minecraft var4 = Minecraft.getInstance();
      int var5 = this.m$I();
      boolean var3 = (var10000 != 0);
      var10000 = var5;
      if (!var3) {
         if (var5 >= 0 && var4.player != null) {
            return ra.u(a(-17397, -5855), ra.m(var1, var5, var2, var4.player.getInventory().getItem(var1).getCount()), g::F, g::F);
         }

         var10000 = 0;
      }

      return (var10000 != 0);
   }

   public boolean x(BlockPos var1) {
      boolean var2 = Mk;
      if (var1 != null) {
         boolean var10000 = this.k.containsKey(var1.asLong());
         if (var2) {
            return var10000;
         }

         if (var10000) {
            return true;
         }
      }

      return false;
   }

   public boolean p(BlockPos var1) {
      boolean var2 = Mk;
      iq var10000 = this;
      if (!var2) {
         if (!this.u()) {
            return false;
         }

         var10000 = this;
      }

      if (var10000.Mf == Minecraft.getInstance().level && var1 != null) {
         boolean var3 = this.Z.contains(var1.asLong());
         if (var2) {
            return var3;
         }

         if (var3) {
            return true;
         }
      }

      return false;
   }

   public void G(InteractionHand var1) {
      boolean var2 = Mk;
      LocalPlayer var3 = Minecraft.getInstance().player;
      if (!var2) {
         if (var3 == null) {
            return;
         }

         this.D = var1;
         this.y = var3.getInventory().getSelectedSlot();
         this.J = var3.tickCount + 4;
      }
   }

   public boolean W(InteractionHand var1) {
      int var10000 = (((Mk ? 1 : 0) != 0) ? 1 : 0);
      LocalPlayer var3 = Minecraft.getInstance().player;
      boolean var2 = (var10000 != 0);
      if (this.u() && var3 == this.A && var1 == this.D) {
         var10000 = var3.tickCount;
         if (!var2) {
            if (var3.tickCount > this.J) {
               return false;
            }

            var10000 = var3.getInventory().getSelectedSlot();
         }

         if (!var2) {
            if (var10000 != this.y) {
               return false;
            }

            var10000 = (this.l(var3.getItemInHand(var1)) ? 1 : 0);
         }

         if (var2) {
            return (var10000 != 0);
         }

         if (var10000 != 0) {
            return true;
         }
      }

      return false;
   }

   public void p$V(BlockPos var1) {
      iq var5 = null;
      boolean var10000 = Mk;
      Minecraft var3 = Minecraft.getInstance();
      boolean var2 = var10000;
      if (this.u()) {
         var10000 = (boolean)var3;
         if (!var2) {
            if (var3.level == null) {
               return;
            }

            var10000 = (boolean)var3;
         }

         label38: {
            if (!var2) {
               if (!var10000.level.getBlockState(var1).isAir()) {
                  return;
               }

               var5 = this;
               if (var2) {
                  break label38;
               }

               var10000 = (boolean)this.X.put(var1.asLong(), var3.level.getGameTime() + 10L);
            }

            if (var10000 != null) {
               return;
            }

            var5 = this;
         }

         var5.T(var1);
      }
   }

   public BlockState F(BlockPos var1, BlockState var2) {
      return this.y(var1.asLong(), var2);
   }

   public BlockState y(long var1, BlockState var3) {
      boolean var4 = Mk;
      boolean var10000 = this.m.contains(var1);
      if (!var4) {
         if (!var10000) {
            return var3;
         }

         var10000 = var3.isAir();
      }

      if (!var4) {
         if (!var10000) {
            return var3;
         }

         if (var4) {
            return this.Mf == Minecraft.getInstance().level ? Blocks.SPAWNER.defaultBlockState() : var3;
         }

         var10000 = this.u();
      }

      if ((var10000 == false)) {
         return var3;
      } else {
         return this.Mf == Minecraft.getInstance().level ? Blocks.SPAWNER.defaultBlockState() : var3;
      }
   }

   public boolean R(BlockPos var1, ItemStack var2, int var3, boolean var4) {
      int var10000 = (Mk ? 1 : 0);
      this.H();
      boolean var5 = (var10000 != 0);
      var10000 = (this.u() ? 1 : 0);
      if (!var5) {
         if (var10000 && (var1 != null ? 1 : 0)) {
            var10000 = (this.x(var1) ? 1 : 0);
            if (var5) {
               return var10000;
            }

            if ((var10000 == 0)) {
               var10000 = this.u(var1);
               if (var5) {
                  return (var10000 != 0);
               }

               if (var10000 > 0) {
                  int var18 = (this.l(var2) ? 1 : 0);
                  if (var5) {
                     return (var18 != 0);
                  }

                  label62:
                  if (var18 != 0) {
                     iq var12 = this;
                     if (!var5) {
                        if (this.k(var2.getItem()) != this.s(var1)) {
                           break label62;
                        }

                        var12 = this;
                     }

                     var18 = var12.s(var3);
                     if (var5) {
                        return var18;
                     }

                     if ((var18 == 0)) {
                        var18 = (ra.L() ? 1 : 0);
                        if (var5) {
                           return (var18 != 0);
                        }

                        if (var18 == 0) {
                           long var6 = var1.asLong();
                           var18 = (var4 ? 1 : 0);
                           if (!var5) {
                              var18 = (byte)(var4 != false ? var2.getCount() : 1);
                           }

                           byte var8 = var18;
                           var18 = var8;
                           if (!var5) {
                              if (var8 < var2.getCount()) {
                                 int var9 = this.m$I();
                                 var18 = var9;
                                 if (!var5) {
                                    if (var9 >= 0) {
                                       Item var10 = var2.getItem();
                                       return ra.u(a(-17349, -29208), ra.m(var3, var9, var8, var2.getCount()), () -> {
                                          boolean var6x;
                                          ItemStack var8x;
                                          ItemStack var10x;
                                          label33: {
                                             boolean var10000x = Mk;
                                             Minecraft var7 = Minecraft.getInstance();
                                             var6x = var10000x;
                                             var8x = var7.player.getInventory().getItem(var9);
                                             boolean var9x = this.q.containsKey(var6);
                                             if (!var6x) {
                                                if (!var9x) {
                                                   return;
                                                }

                                                var10x = var8x;
                                                if (var6x) {
                                                   break label33;
                                                }

                                                var9x = var8x.is(var10);
                                             }

                                             if (!var9x) {
                                                return;
                                             }

                                             var10x = var8x;
                                          }

                                          if (!var6x && var10x.getCount() == var8) {
                                             this.h(var6, var9, var8x, var8);
                                          }
                                       }, g::F);
                                    }

                                    var18 = 0;
                                 }

                                 return (var18 != 0);
                              }

                              var18 = (((this.h(var6, var3, var2, var8) ? 1 : 0) != 0) ? 1 : 0);
                           }

                           return (var18 != 0);
                        }
                     }
                  }
               }
            }
         }

         var10000 = ((0 != 0) ? 1 : 0);
      }

      return var10000;
   }

   private boolean h(long var1, int var3, ItemStack var4, int var5) {
      boolean var6 = Mk;
      int var10000 = (this.C(var1, new com.larpclient.loader.features.q3.iq.d(var3, var4.copy()), false) ? 1 : 0);
      if (!var6) {
         if (var10000 == 0) {
            return false;
         }

         var10000 = (int)Math.min(2147483647L, (long)this.q.getOrDefault(var1, 1).intValue() + var5);
      }

      int var7 = var10000;
      this.q.put(var1, var7);
      this.z.putIfAbsent(var1, System.currentTimeMillis());
      this.U(Minecraft.getInstance().level, BlockPos.of(var1));
      this.k("You just added another spawner! There are now " + var7 + " spawners in the stack.");
      this.M();
      return true;
   }

   public boolean t() {
      boolean var10000 = Mk;
      LocalPlayer var2 = Minecraft.getInstance().player;
      boolean var1 = var10000;
      Object var5 = var2;
      if (!var1) {
         if (var2 == null) {
            return false;
         }

         var5 = var2;
      }

      if (!var1) {
         if (!var5.getMainHandItem().is(ItemTags.PICKAXES)) {
            return false;
         }

         var5 = (var2.getMainHandItem().get(DataComponents.ENCHANTMENTS) ? 1 : 0);
      }

      ItemEnchantments var3 = (ItemEnchantments)var5;
      Reference var4 = var2.level().registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.SILK_TOUCH);
      ItemEnchantments var6 = var3;
      if (!var1) {
         if (var3 == null) {
            return false;
         }

         var6 = var3;
      }

      int var7 = var6.getLevel(var4);
      return (boolean)(var1 ? (var7 != 0) : var7 > 0);
   }

   public boolean d(BlockPos var1, Direction var2) {
      int var10000 = (Mk ? 1 : 0);
      Minecraft var4 = Minecraft.getInstance();
      boolean var3 = (var10000 != 0);
      var10000 = (this.V(var1) ? 1 : 0);
      if (!var3) {
         if (var10000 != 0) {
            long var5 = var1.asLong();
            iq var15 = this;
            if (!var3) {
               if (this.Q.containsKey(var5)) {
                  return true;
               }

               var15 = this;
            }

            if (!var3) {
               if (var15.t()) {
                  this.s.remove(var5);
                  this.l.remove(var5);
                  this.W.remove(var5);
                  return false;
               }

               var15 = this;
            }

            var10000 = (var15.W.contains(var5) ? 1 : 0);
            if (!var3) {
               if (var10000 != 0) {
                  return true;
               }

               var10000 = var4.player.tickCount;
            }

            int var7 = var10000;
            long var8 = var1.asLong();
            Map var17 = this.S;
            Long var10001 = var8;
            if (!var3) {
               if (var17.getOrDefault(var10001, -1) == var7) {
                  return true;
               }

               this.S.put(var8, var7);
               var17 = this.s;
               var10001 = var5;
            }

            var17.computeIfAbsent(var10001, var1x -> var7);
            double var10 = var4.player.getAbilities().instabuild ? 1.0 : Blocks.SPAWNER.defaultBlockState().getDestroyProgress(var4.player, var4.level, var1);
            double var12 = Math.min(1.0, this.l.getOrDefault(var5, 0.0) + var10);
            this.l.put(var5, var12);
            this.N(var4, var1, var2, var12);
            double var19;
            var10000 = (var19 = var12 - 1.0) == 0.0 ? 0 : (var19 < 0.0 ? -1 : 1);
            if (!var3) {
               if (var10000 >= 0) {
                  this.s.remove(var5);
                  this.l.remove(var5);
                  this.W.add(var5);
                  this.Q.put(var5, var7 + 4);
                  this.k(var1);
                  this.E$V(var1, var2);
                  this.F(var1, true);
                  this.T(var1);
               }

               var10000 = 1;
            }

            return (var10000 != 0);
         }

         var10000 = ((0 != 0) ? 1 : 0);
      }

      return var10000;
   }

   private void S() {
      iq var10 = null;
      Minecraft var8 = null;
      boolean var10000 = Mk;
      Minecraft var2 = Minecraft.getInstance();
      Iterator var3 = new ArrayList<>(this.Q.entrySet()).iterator();
      boolean var1 = var10000;

      while (true) {
         if (var3.hasNext()) {
            Entry var4 = (Entry)var3.next();
            var8 = var2;
            if (var1) {
               break;
            }

            label49: {
               if (!var1) {
                  if (var2.player.tickCount < (Integer)var4.getValue()) {
                     break label49;
                  }

                  this.Q.remove(var4.getKey());
               }

               this.T(BlockPos.of((Long)var4.getKey()));
               this.k(a(-17375, -7008));
            }

            if (!var1) {
               continue;
            }
         }

         var8 = var2;
         break;
      }

      var10000 = var8.options.keyAttack.isDown();
      if (!var1) {
         if (!var10000) {
            var3 = this.s.keySet().iterator();

            while (true) {
               if (var3.hasNext()) {
                  long var7 = (Long)var3.next();
                  var10 = this;
                  if (var1) {
                     break;
                  }

                  this.k(BlockPos.of(var7));
                  if (!var1) {
                     continue;
                  }
               }

               this.s.clear();
               this.l.clear();
               var10 = this;
               break;
            }

            var10.W.clear();
            if ((var1 == false)) {
               return;
            }
         }

         this.s.keySet().removeIf(var2x -> {
            boolean var3x;
            int var10000x;
            HitResult var6x = var2.hitResult;
            var3x = Mk;
            var10000x = (var6x instanceof BlockHitResult ? 1 : 0);
            label26:
            if (!var3x) {
               if (var10000x != 0) {
                  BlockHitResult var5 = (BlockHitResult)var6x;
                  long var8x;
                  var10000x = (var8x = var5.getBlockPos().asLong() - var2x) == 0L ? 0 : (var8x < 0L ? -1 : 1);
                  if (var3x) {
                     break label26;
                  }

                  if ((var10000x == 0)) {
                     var10000x = 0;
                     break label26;
                  }
               }

               var10000x = 1;
            }

            int var4x = (var10000x ? 1 : 0);
            var10000x = var4x;
            if (!var3x) {
               if (var4x != 0) {
                  this.k(BlockPos.of(var2x));
               }

               var10000x = var4x;
            }

            return (var10000x != 0);
         });
      }
   }

   public boolean R(BlockPos var1) {
      boolean var2 = Mk;
      int var10000 = (this.d(var1, null) ? 1 : 0);
      if (!var2) {
         if ((var10000 == 0)) {
            Minecraft var3 = Minecraft.getInstance();
            var10000 = (this.u() ? 1 : 0);
            if (!var2) {
               label46:
               if (var10000 != 0) {
                  Minecraft var7 = var3;
                  if (!var2) {
                     if (var3 == null) {
                        break label46;
                     }

                     var7 = var3;
                  }

                  if (!var2) {
                     if (var7.level == null) {
                        break label46;
                     }

                     var7 = var3;
                  }

                  if (var7.player != null && var1 != null) {
                     var10000 = (this.u(var3.level.getBlockState(var1)) ? 1 : 0);
                     if (!var2) {
                        if (var10000 != 0) {
                           var10000 = this.u(var1);
                           if (var2) {
                              return (var10000 != 0);
                           }

                           if (var10000 > this.g()) {
                              long var4 = var1.asLong();
                              this.u.putIfAbsent(var4, 0.0F);
                              this.N(var3, var1, null, 0.0);
                              return true;
                           }
                        }

                        var10000 = ((0 != 0) ? 1 : 0);
                     }

                     return var10000;
                  }
               }

               var10000 = ((0 != 0) ? 1 : 0);
            }

            return var10000;
         }

         var10000 = 1;
      }

      return (var10000 != 0);
   }

   public boolean E(BlockPos var1, Direction var2) {
      BlockPos var11 = null;
      iq var12 = null;
      boolean var3 = Mk;
      int var10000 = (this.d(var1, var2) ? 1 : 0);
      if (!var3) {
         if ((var10000 == 0)) {
            label116: {
               Minecraft var4 = Minecraft.getInstance();
               label115:
               if (this.u()) {
                  Minecraft var10 = var4;
                  if (!var3) {
                     if (var4 == null) {
                        break label115;
                     }

                     var10 = var4;
                  }

                  if (!var3) {
                     if (var10.level == null) {
                        break label115;
                     }

                     var10 = var4;
                  }

                  if (var10.player != null) {
                     var11 = var1;
                     if (var3) {
                        break label116;
                     }

                     if (var1 != null) {
                        label92: {
                           label125: {
                              label126: {
                                 var12 = this;
                                 if (!var3) {
                                    if (this.V(var1)) {
                                       var10000 = var4.player.tickCount;
                                       if (var3) {
                                          break label126;
                                       }

                                       if (var4.player.tickCount < this.h) {
                                          return true;
                                       }
                                    }

                                    var12 = this;
                                 }

                                 if (var3) {
                                    break label125;
                                 }

                                 var10000 = (var12.u(var4.level.getBlockState(var1)) ? 1 : 0);
                              }

                              if (var10000 == 0) {
                                 break label92;
                              }

                              var12 = this;
                           }

                           if (var12.u(var1) > this.g()) {
                              long var5 = var1.asLong();
                              int var7 = var4.player.tickCount;
                              Integer var14 = this.S.getOrDefault(var5, -1);
                              if (!var3) {
                                 if (var14 == var7) {
                                    return true;
                                 }

                                 this.S.put(var5, var7);
                              }

                              float var8 = var4.player.getAbilities().instabuild
                                 ? 1.0F
                                 : Blocks.SPAWNER.defaultBlockState().getDestroyProgress(var4.player, var4.level, var1);
                              float var9 = Math.min(1.0F, this.u.getOrDefault(var5, 0.0F) + var8);
                              this.u.put(var5, var9);
                              this.N(var4, var1, var2, var9);
                              float var17;
                              int var15 = (var17 = var9 - 1.0F) == 0.0F ? 0 : (var17 < 0.0F ? -1 : 1);
                              if (!var3) {
                                 if (var15 >= 0) {
                                    iq var16 = this;
                                    if (!var3) {
                                       if (this.d(var1, this.g())) {
                                          this.h = var7 + 5;
                                          this.F(var1, true);
                                       }

                                       this.u.remove(var5);
                                       this.U.remove(var5);
                                       var16 = this;
                                    }

                                    var16.k(var1);
                                 }

                                 var15 = 1;
                              }

                              return (var15 != 0);
                           }
                        }

                        if (!var3) {
                           if (var1 == null) {
                              return false;
                           }

                           this.u.remove(var1.asLong());
                           this.U.remove(var1.asLong());
                        }

                        this.k(var1);
                        return false;
                     }
                  }
               }

               var11 = var1;
            }

            if (!var3) {
               if (var11 == null) {
                  return false;
               }

               this.u.remove(var1.asLong());
               this.U.remove(var1.asLong());
            }

            this.k(var1);
            return false;
         }

         var10000 = 1;
      }

      return (var10000 != 0);
   }

   public void b(BlockPos var1) {
      boolean var2 = Mk;
      BlockPos var10000 = var1;
      if (!var2) {
         if (var1 != null && this.L.contains(var1.asLong())) {
            i8.k(var1);
         }

         var10000 = var1;
      }

      if (!var2) {
         if (var10000 != null && !var2 && this.Z.contains(var1.asLong())) {
            this.f.put(var1.asLong(), new com.larpclient.loader.features.q3.iq.c(var1.immutable(), System.currentTimeMillis() + 10000L));
         }

         var10000 = var1;
      }

      if (var10000 != null) {
         Object var5 = this;
         if (!var2) {
            if (this.u(var1) <= 0) {
               return;
            }

            this.f.put(var1.asLong(), new com.larpclient.loader.features.q3.iq.c(var1.immutable(), System.currentTimeMillis() + 10000L));
            var5 = this.q.getOrDefault(var1.asLong(), 0);
         }

         int var3 = (Integer)var5;
         com.larpclient.loader.features.q3.iq.d var4 = this.K(var1.asLong(), var3);
         this.R(var1.asLong(), var3);
         this.C(new ItemStack(this.k(var1.asLong()), 1), 1);
         com.larpclient.loader.features.q3.g.F();
         this.u.remove(var1.asLong());
         this.U.remove(var1.asLong());
         this.k(var1);
      }
   }

   private int g() {
      byte var10000 = (byte)(Mk ? 1 : 0);
      Minecraft var2 = Minecraft.getInstance();
      boolean var1 = (var10000 != 0);
      Minecraft var3 = var2;
      if (!var1) {
         if (var2.player == null) {
            return 1;
         }

         var3 = var2;
      }

      var10000 = (byte)(var3.player.isShiftKeyDown() ? 1 : 0);
      if (var1) {
         return var10000;
      } else if (var10000 != 0) {
         return 64;
      } else {
         var10000 = (byte)(var2.options.keyShift.isDown() ? 1 : 0);
         if (var1) {
            return var10000;
         } else {
            return var10000 != 0 ? 64 : 1;
         }
      }
   }

   public boolean J(BlockPos var1) {
      return this.d(var1, 64);
   }

   private boolean d(BlockPos var1, int var2) {
      int var16 = 0;
      boolean var3 = Mk;
      iq var10000 = this;
      if (!var3) {
         if (this.x(var1)) {
            return false;
         }

         var10000 = this;
      }

      boolean var13 = var10000.V(var1);
      if (!var3) {
         if (var13) {
            long var4 = var1.asLong();
            int var6 = this.q.getOrDefault(var4, 0);
            int var14 = var6;
            if (!var3) {
               if (var6 <= 0) {
                  return false;
               }

               var14 = Math.min(var2, var6);
            }

            int var7;
            long var10001;
            label91: {
               label92: {
                  label93: {
                     var7 = var14;
                     Deque var8 = this.K.get(var4);
                     Deque var15 = var8;
                     if (!var3) {
                        if (var8 == null) {
                           break label93;
                        }

                        var15 = var8;
                     }

                     var16 = (var15.isEmpty() ? 1 : 0);
                     if (var3) {
                        break label92;
                     }

                     label73:
                     if (var16 == 0) {
                        ItemStack var9 = Minecraft.getInstance()
                           .player
                           .getInventory()
                           .getItem(((com.larpclient.loader.features.q3.iq.d)var8.getLast()).preferredSlot);
                        int var10 = 0;

                        for (com.larpclient.loader.features.q3.iq.d var12 : var8.reversed()) {
                           if (!var3) {
                              if (var3) {
                                 break label73;
                              }

                              if (!ItemStack.isSameItemSameComponents(var9, Minecraft.getInstance().player.getInventory().getItem(var12.preferredSlot))) {
                                 break;
                              }

                              var10 += var12.stack.getCount();
                           }

                           if (var3) {
                              break;
                           }
                        }

                        var16 = var10;
                        if (var3) {
                           break label92;
                        }

                        if (var10 < var7) {
                           var16 = var10;
                           if (var3) {
                              break label92;
                           }

                           if (var10 < var6 - 1) {
                              var7 = var10;
                           }
                        }
                     }
                  }

                  var10000 = this;
                  var10001 = var4;
                  if (var3) {
                     break label91;
                  }

                  var16 = (this.G(var4, var7) ? 1 : 0);
               }

               if (var16 == 0) {
                  return false;
               }

               var10000 = this;
               var10001 = var4;
            }

            var10000.R(var10001, var7);
            return true;
         }

         var13 = false;
      }

      return var13;
   }

   private void R(long var1, int var3) {
      BlockPos var6;
      Map var7;
      long var10001;
      label23: {
         label22: {
            boolean var10000 = Mk;
            int var5 = Math.max(0, this.q.getOrDefault(var1, 0) - var3);
            boolean var4 = var10000;
            var6 = BlockPos.of(var1);
            if (!var4) {
               if (var5 > 0) {
                  this.q.put(var1, var5);
                  this.z.put(var1, System.currentTimeMillis());
                  if (!var4) {
                     break label22;
                  }
               }

               this.Z.add(var1);
               this.q.remove(var1);
               this.k.remove(var1);
               this.z.remove(var1);
               var7 = this.MK;
               var10001 = var1;
               if (var4) {
                  break label23;
               }

               this.MK.remove(var1);
               this.K.remove(var1);
               this.X(var1);
               this.T(var6);
            }

            if (var6.equals(this.p)) {
               this.p = null;
            }
         }

         var7 = this.f;
         var10001 = var1;
      }

      var7.put(var10001, new com.larpclient.loader.features.q3.iq.c(var6.immutable(), System.currentTimeMillis() + 10000L));
      this.M();
   }

   public boolean V(BlockPos var1) {
      boolean var2 = Mk;
      BlockPos var10000 = var1;
      if (!var2) {
         if (var1 == null) {
            return false;
         }

         var10000 = var1;
      }

      long var3 = var10000.asLong();
      iq var5 = this;
      if (!var2) {
         if (this.q.getOrDefault(var3, 0) <= 0) {
            return false;
         }

         var5 = this;
      }

      if (!var2) {
         if (var5.Ms.contains(var3)) {
            return false;
         }

         var5 = this;
      }

      if (!var2) {
         if (var5.Mf != Minecraft.getInstance().level) {
            return false;
         }

         var5 = this;
      }

      boolean var6 = var5.u();
      return var2 ? var6 : var6;
   }

   public com.larpclient.loader.features.q3.iq.p y(BlockPos var1, SoundEvent var2, float var3, float var4) {
      boolean var5 = Mk;
      if (var1 != null && var2 != null) {
         iq var10000 = this;
         if (!var5) {
            if (!this.V(var1)) {
               return null;
            }

            var10000 = this;
         }

         BlockState var6 = ((BlockItem)var10000.k(var1.asLong())).getBlock().defaultBlockState();
         BlockState var9 = var6;
         if (!var5) {
            if (var6 == null) {
               return null;
            }

            var9 = var6;
         }

         SoundType var7 = var9.getSoundType();
         SoundType var8 = Blocks.SPAWNER.defaultBlockState().getSoundType();
         SoundEvent var10 = var2;
         SoundType var10001 = var7;
         if (!var5) {
            if (p(var2, var7.getPlaceSound())) {
               return new com.larpclient.loader.features.q3.iq.p(var8.getPlaceSound(), (var8.getVolume() + 1.0F) / 2.0F, var8.getPitch() * 0.8F);
            }

            var10 = var2;
            var10001 = var7;
         }

         if (!var5) {
            if (p(var10, var10001.getBreakSound())) {
               return new com.larpclient.loader.features.q3.iq.p(var8.getBreakSound(), (var8.getVolume() + 1.0F) / 2.0F, var8.getPitch() * 0.8F);
            }

            var10 = var2;
            var10001 = var7;
         }

         return p(var10, var10001.getHitSound())
            ? new com.larpclient.loader.features.q3.iq.p(var8.getHitSound(), (var8.getVolume() + 1.0F) / 8.0F, var8.getPitch() * 0.5F)
            : null;
      } else {
         return null;
      }
   }

   private static boolean p(SoundEvent var0, SoundEvent var1) {
      boolean var2 = Mk;
      SoundEvent var10000 = var0;
      if (!var2) {
         if (var0 == var1) {
            return true;
         }

         var10000 = var0;
      }

      boolean var3 = var10000.location().equals(var1.location());
      return var2 ? var3 : var3;
   }

   private void U(Level var1, BlockPos var2) {
      if (var1 != null && var2 != null && this.V(var2)) {
         SoundType var3 = Blocks.SPAWNER.defaultBlockState().getSoundType();
         var1.playLocalSound(
            var2.getX() + 0.5,
            var2.getY() + 0.5,
            var2.getZ() + 0.5,
            var3.getPlaceSound(),
            SoundSource.BLOCKS,
            (var3.getVolume() + 1.0F) / 2.0F,
            var3.getPitch() * 0.8F,
            false
         );
      }
   }

   private void F(BlockPos var1, boolean var2) {
      boolean var10000 = Mk;
      Minecraft var4 = Minecraft.getInstance();
      boolean var3 = var10000;
      Minecraft var6 = var4;
      if (!var3) {
         if (var4 == null) {
            return;
         }

         var6 = var4;
      }

      if (var6.level != null && var1 != null && this.V(var1)) {
         SoundType var5 = Blocks.SPAWNER.defaultBlockState().getSoundType();
         ClientLevel var7 = var4.level;
         double var10001 = var1.getX() + 0.5;
         double var10002 = var1.getY() + 0.5;
         double var10003 = var1.getZ() + 0.5;
         SoundEvent var10004 = var2 ? var5.getBreakSound() : var5.getHitSound();
         SoundSource var10005 = SoundSource.BLOCKS;
         float var10006 = var5.getVolume();
         float var10007 = 1.0F;
         if (!var3) {
            var10006 += 1.0F;
            var10007 = var2 ? 2.0F : 8.0F;
         }

         var7.playLocalSound(var10001, var10002, var10003, var10004, var10005, var10006 / var10007, var5.getPitch() * (var2 ? 0.8F : 0.5F), false);
      }
   }

   public BlockState V(BlockPos var1, BlockState var2) {
      return this.T(var1, var2);
   }

   public SpawnerBlockEntity F(Level var1, BlockPos var2) {
      Map var4 = this.c;
      boolean var3 = Mk;
      Level var10000 = var1;
      if (!var3) {
         if (var1 == null) {
            return null;
         }

         var10000 = var1;
      }

      if (var10000 == this.Mf) {
         iq var8 = this;
         if (!var3) {
            if (!this.V(var2)) {
               return null;
            }

            var8 = this;
         }

         if (!var8.Q.containsKey(var2.asLong())) {
            long var5 = var2.asLong();
            SpawnerBlockEntity var7 = (SpawnerBlockEntity)var4.get(var5);
            if (var7 == null) {
               Object var9 = Minecraft.getInstance();
               if (!var3) {
                  if (!var9.isSameThread()) {
                     return var4 == this.c && var1 == this.Mf && this.V(var2) ? var7 : null;
                  }

                  var7 = new SpawnerBlockEntity(var2.immutable(), Blocks.SPAWNER.defaultBlockState());
                  var7.setEntityId(this.s(var2).g, var1.getRandom());
                  var7.setLevel(var1);
                  var7.getSpawner().getOrCreateDisplayEntity(var1, var2);
                  var4.put(var5, var7);
                  var9 = this.Y.computeIfAbsent(ChunkPos.pack(var2.getX() >> 4, var2.getZ() >> 4), var0 -> new ArrayList());
               }

               ((List)var9).add(var7);
            }

            return var4 == this.c && var1 == this.Mf && this.V(var2) ? var7 : null;
         }
      }

      return null;
   }

   private void T(BlockPos var1) {
      boolean var10000 = Mk;
      this.G();
      Minecraft var3 = Minecraft.getInstance();
      boolean var2 = var10000;
      Minecraft var4 = var3;
      if (!var2) {
         if (var3 == null) {
            return;
         }

         var4 = var3;
      }

      if (!var2) {
         if (var4.level == null) {
            return;
         }

         var4 = var3;
      }

      if (!var2) {
         if (var4.level != this.Mf) {
            return;
         }

         this.x++;
         var4 = var3;
      }

      var4.levelExtractor.setBlocksDirty(var1.getX() - 1, var1.getY() - 1, var1.getZ() - 1, var1.getX() + 1, var1.getY() + 1, var1.getZ() + 1);
   }

   public Collection<SpawnerBlockEntity> t(Level var1) {
      boolean var2 = Mk;
      if (var1 == this.Mf) {
         if (var2) {
            return this.c.values();
         }

         if (this.u()) {
            return this.c.values();
         }
      }

      return List.of();
   }

   private void X(long var1) {
      boolean var10000 = Mk;
      SpawnerBlockEntity var4 = this.c.remove(var1);
      boolean var3 = var10000;
      SpawnerBlockEntity var9 = var4;
      if (!var3) {
         if (var4 == null) {
            return;
         }

         var9 = var4;
      }

      BlockPos var5 = var9.getBlockPos();
      long var6 = ChunkPos.pack(var5.getX() >> 4, var5.getZ() >> 4);
      List var8 = (List)this.Y.get(var6);
      if (!var3) {
         if (var8 == null || var3) {
            return;
         }

         var8.remove(var4);
      }

      if (var8.isEmpty()) {
         this.Y.remove(var6);
      }
   }

   public Collection<SpawnerBlockEntity> q(Level var1, Vec3 var2, int var3) {
      boolean var4 = Mk;
      if (var1 == this.Mf) {
         iq var10000 = this;
         if (!var4) {
            if (!this.u()) {
               return List.of();
            }

            var10000 = this;
         }

         if (!var10000.Y.isEmpty()) {
            ArrayList var5 = null;
            int var6 = Mth.floor(var2.x - var3) >> 4;
            int var7 = Mth.floor(var2.x + var3) >> 4;
            int var8 = Mth.floor(var2.z - var3) >> 4;
            int var9 = Mth.floor(var2.z + var3) >> 4;
            int var10 = var6;

            while (var10 <= var7) {
               int var11 = var8;

               while (true) {
                  if (var11 <= var9) {
                     List var12 = (List)this.Y.get(ChunkPos.pack(var10, var11));
                     if (var4) {
                        break;
                     }

                     if (!var4) {
                        if (var12 != null) {
                           ArrayList var13 = var5;
                           if (!var4) {
                              if (var5 == null) {
                                 var5 = new ArrayList();
                              }

                              var13 = var5;
                           }

                           var13.addAll(var12);
                        }

                        var11++;
                     }

                     if (!var4) {
                        continue;
                     }
                  }

                  var10++;
                  break;
               }

               if (var4) {
                  break;
               }
            }

            List var14 = var5;
            if (!var4) {
               var14 = var5 == null ? List.of() : var5;
            }

            return var14;
         }
      }

      return List.of();
   }

   public boolean J(BlockEntity var1) {
      boolean var2 = Mk;
      boolean var10000 = var1 instanceof SpawnerBlockEntity;
      if (!var2) {
         if (var10000) {
            SpawnerBlockEntity var3 = (SpawnerBlockEntity)var1;
            BlockPos var4 = var3.getBlockPos();
            Object var6 = var4;
            if (!var2) {
               if (var4 == null) {
                  return false;
               }

               var6 = this.c.get(var4.asLong());
            }

            SpawnerBlockEntity var5 = (SpawnerBlockEntity)var6;
            return var5 == var1;
         }

         var10000 = false;
      }

      return var10000;
   }

   public void D(String var1, BlockPos var2, BlockEntity var3) {
      boolean var4 = Mk;
      if (Boolean.getBoolean(a(-17360, -13930))) {
         if (var2 != null) {
            String var10001 = "request:" + var1 + ":" + var2.asLong();
            String var10003 = a(-17298, 14297);
            Object[] var10004 = new Object[4];
            Object[] var10005 = var10004;
            byte var10006 = 0;
            String var10007 = var1;
            if (!var4) {
               var10004[0] = var1;
               var10004[1] = var2;
               var10005 = var10004;
               var10006 = 2;
               var10007 = var3 != null ? var3.getClass().getSimpleName() : a(-17301, 25100);
            }

            var10005[var10006] = var10007;
            var10004[3] = this.u(var2);
            this.i(var10001, 1500L, var10003, var10004);
         }
      }
   }

   public void p(String var1, BlockPos var2, String var3) {
      boolean var4 = Mk;
      if (Boolean.getBoolean(a(-17360, -13930))) {
         if (var2 == null) {
            this.i("render:" + var1, 1500L, a(-17393, 19927), var1, var3);
            if (!var4) {
               return;
            }
         }

         this.i("render:" + var1 + ":" + var2.asLong(), 1500L, a(-17294, 12200), var1, var2, this.u(var2), var3);
      }
   }

   public void D(LevelChunk var1, Collection<BlockPos> var2) {
      int var10000 = (Mk ? 1 : 0);
      this.H();
      boolean var3 = (var10000 != 0);
      this.b();
      if (this.u()) {
         LevelChunk var19 = var1;
         if (!var3) {
            if (var1 == null) {
               return;
            }

            var19 = var1;
         }

         int var4 = var19.getPos().x();
         int var5 = var1.getPos().z();
         int var6 = var4 << 4;
         int var7 = var5 << 4;
         int var8 = var6 + 15;
         int var9 = var7 + 15;
         MutableBlockPos var10 = new MutableBlockPos();
         HashSet var11 = new HashSet<>(this.q.keySet());
         var11.addAll(this.Z);

         for (Long var13 : var11) {
            BlockPos var14 = BlockPos.of(var13);
            int var15 = var14.getX();
            if (var3) {
               return;
            }

            label83: {
               int var16 = var14.getZ();
               var10000 = var15;
               if (!var3) {
                  if (var15 < var6) {
                     break label83;
                  }

                  var10000 = var15;
               }

               if (!var3) {
                  if (var10000 > var8) {
                     break label83;
                  }

                  var10000 = var16;
               }

               if (!var3) {
                  if (var10000 < var7) {
                     break label83;
                  }

                  var10000 = var16;
               }

               if (!var3) {
                  if (var10000 > var9) {
                     break label83;
                  }

                  var10.set(var15, var14.getY(), var16);
                  var10000 = (var1.getLevel().isOutsideBuildHeight(var10) ? 1 : 0);
               }

               if (var10000 == 0) {
                  this.P(var10, var1.getSection(var1.getSectionIndex(var10.getY())).getBlockState(var10.getX() & 15, var10.getY() & 15, var10.getZ() & 15));
               }
            }

            if (var3) {
               break;
            }
         }

         if (var2 != null) {
            for (BlockPos var18 : new ArrayList(var2)) {
               if (var18 != null) {
                  this.P(var18, var1.getBlockState(var18));
               }

               if (var3) {
                  break;
               }
            }
         }
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public void N$V() {
      net.minecraft.client.multiplayer.@org.jspecify.annotations.Nullable ClientLevel var28 = null;
      java.lang.Object var35 = null;
      Iterator var31 = null;
      iq var33 = null;
      iq var37 = null;
      long var40 = 0;
      boolean var1 = Mk;
      long var2 = Boolean.getBoolean(a(-17360, -13930)) ? System.nanoTime() : 0L;
      this.H();
      Minecraft var4 = Minecraft.getInstance();
      if (!var1) {
         label329:
         if (var4 != null) {
            Minecraft var10000 = var4;
            if (!var1) {
               if (var4.level == null) {
                  break label329;
               }

               var10000 = var4;
            }

            label323:
            if (var10000.player != null) {
               iq var27 = this;
               if (!var1) {
                  if (!this.u()) {
                     break label323;
                  }

                  this.l(var4);
                  this.E();
                  var27 = this;
               }

               Iterator var5 = var27.X.entrySet().iterator();

               label311: {
                  label310: {
                     label338: {
                        while (true) {
                           if (var5.hasNext()) {
                              label304: {
                                 Entry var6 = (Entry)var5.next();
                                 if (!var1) {
                                    var28 = var4.level;
                                    if (var1) {
                                       break;
                                    }

                                    if (var4.level.getGameTime() < (Long)var6.getValue()) {
                                       break label304;
                                    }

                                    this.X.remove(var6.getKey());
                                 }

                                 this.T(BlockPos.of((Long)var6.getKey()));
                              }

                              if (!var1) {
                                 continue;
                              }
                           }

                           label341: {
                              this.S();
                              iq var29 = this;
                              if (!var1) {
                                 if (!this.f.isEmpty()) {
                                    break label341;
                                 }

                                 var29 = this;
                              }

                              if (!var1) {
                                 if (!var29.u.isEmpty()) {
                                    break label341;
                                 }

                                 var29 = this;
                              }

                              var30 = var29.Z;
                              if (var1) {
                                 break label310;
                              }

                              if (var29.Z.isEmpty()) {
                                 break label338;
                              }
                           }

                           var28 = var4.level;
                           break;
                        }

                        Iterator var16 = var28.entitiesForRendering().iterator();

                        while (var16.hasNext()) {
                           var31 = var16;
                           if (var1) {
                              break label311;
                           }

                           label279: {
                              Entity var7 = (Entity)var16.next();
                              Entity var32 = var7;
                              if (!var1) {
                                 if (!(var7 instanceof ItemEntity)) {
                                    break label279;
                                 }

                                 var32 = var7;
                              }

                              ItemEntity var9 = (ItemEntity)var32;
                              this.r(var9);
                           }

                           if (var1) {
                              break;
                           }
                        }
                     }

                     this.t$V();
                     this.f.entrySet().removeIf(var0 -> {
                        boolean var1x = Mk;
                        long var2x;
                        int var10000x = (var2x = var0.getValue().untilMs - System.currentTimeMillis()) == 0L ? 0 : (var2x < 0L ? -1 : 1);
                        if (!var1x) {
                           var10000x = var10000x < 0 ? 1 : 0;
                        }

                        return (var10000x != 0);
                     });
                     var30 = this.E;
                  }

                  var30.removeIf(var1x -> {
                     boolean var2x = Mk;
                     boolean var10000x = var4.level.getEntity(var1x) instanceof ItemEntity;
                     if (!var2x) {
                        var10000x = !var10000x;
                     }

                     return var10000x;
                  });
                  ra.w();
                  this.R();
                  var31 = new ArrayList<>(this.k.entrySet()).iterator();
               }

               var5 = var31;

               label345: {
                  label259: {
                     label258:
                     while (true) {
                        if (var5.hasNext()) {
                           Entry var17 = (Entry)var5.next();
                           var33 = this;
                           if (var1) {
                              break;
                           }

                           label253: {
                              byte var34 = (byte)(this.q.containsKey(var17.getKey()) ? 1 : 0);
                              if (!var1) {
                                 if (var34 != 0) {
                                    break label253;
                                 }

                                 long var43;
                                 var34 = (byte)((var43 = System.currentTimeMillis() - ((o)var17.getValue()).createdAtMs - 5000L) == 0L
                                    ? 0
                                    : (var43 < 0L ? -1 : 1));
                              }

                              if (var34 > 0) {
                                 this.P(BlockPos.of((Long)var17.getKey()), null);
                              }
                           }

                           if (!var1) {
                              continue;
                           }
                        }

                        if (!var4.options.keyAttack.isDown()) {
                           label244: {
                              for (Long var18 : new ArrayList<>(this.u.keySet())) {
                                 if (var1) {
                                    break label244;
                                 }

                                 this.k(BlockPos.of(var18));
                                 if (var1) {
                                    break;
                                 }
                              }

                              this.u.clear();
                           }

                           this.U.clear();
                        }

                        var5 = new ArrayList<>(this.u.keySet()).iterator();

                        label350: {
                           label232: {
                              while (true) {
                                 label229:
                                 if (var5.hasNext()) {
                                    var35 = var5.next();
                                    if (var1) {
                                       break;
                                    }

                                    Long var19 = (Long)var35;
                                    HitResult var8 = var4.hitResult;
                                    if (!var1) {
                                       if (var8 instanceof BlockHitResult) {
                                          if (var1) {
                                             if (!var1) {
                                                continue;
                                             }
                                             break label229;
                                          }

                                          BlockHitResult var22 = (BlockHitResult)var8;
                                          if (var22.getBlockPos().equals(BlockPos.of(var19))) {
                                             if (!var1) {
                                                continue;
                                             }
                                             break label229;
                                          }
                                       }

                                       this.k(BlockPos.of(var19));
                                       this.u.remove(var19);
                                    }

                                    this.U.remove(var19);
                                    if (!var1) {
                                       continue;
                                    }
                                 }

                                 label353: {
                                    var10000 = var4;
                                    if (!var1) {
                                       if (var4 == null) {
                                          break label353;
                                       }

                                       var10000 = var4;
                                    }

                                    if (!var1) {
                                       if (var10000.level == null) {
                                          break label353;
                                       }

                                       var10000 = var4;
                                    }

                                    if (var10000.player != null) {
                                       var37 = this;
                                       if (var1) {
                                          break label232;
                                       }

                                       if (this.u()) {
                                          var37 = this;
                                          break label232;
                                       }
                                    }
                                 }

                                 var5 = new ArrayList<>(this.u.keySet()).iterator();
                                 if (!var5.hasNext()) {
                                    break label350;
                                 }

                                 var35 = var5.next();
                                 break;
                              }

                              while (true) {
                                 Long var21 = (Long)var35;
                                 var33 = this;
                                 if (var1) {
                                    break label258;
                                 }

                                 this.k(BlockPos.of(var21));
                                 if (var1 || !var5.hasNext()) {
                                    break label350;
                                 }

                                 var35 = var5.next();
                              }
                           }

                           var5 = (byte)(var37.q(var4.level, var4.player.position(), 32).iterator() ? 1 : 0);

                           while (true) {
                              if (var5.hasNext()) {
                                 BlockEntity var20 = (BlockEntity)var5.next();
                                 if (var1) {
                                    break label259;
                                 }

                                 label357: {
                                    BlockEntity var38 = var20;
                                    if (!var1) {
                                       if (!(var20 instanceof SpawnerBlockEntity)) {
                                          break label357;
                                       }

                                       var38 = var20;
                                    }

                                    SpawnerBlockEntity var23 = (SpawnerBlockEntity)var38;
                                    label166:
                                    if (var23.getBlockPos() != null) {
                                       byte var39 = (byte)(var4.level.hasChunkAt(var23.getBlockPos()) ? 1 : 0);
                                       if (!var1) {
                                          if (var39 == 0) {
                                             break label166;
                                          }

                                          var39 = (byte)(this.V(var23.getBlockPos()) ? 1 : 0);
                                       }

                                       if (!var1) {
                                          if (var39 == 0) {
                                             break label166;
                                          }

                                          double var44;
                                          var39 = (byte)((var44 = var23.getBlockPos().distToCenterSqr(var4.player.position()) - 1024.0) == 0.0
                                             ? 0
                                             : (var44 < 0.0 ? -1 : 1));
                                       }

                                       if (var39 <= 0) {
                                          SpawnerBlockEntity.clientTick(var4.level, var23.getBlockPos(), var23.getBlockState(), var23);
                                       }
                                    }
                                 }

                                 if (!var1) {
                                    continue;
                                 }
                              }

                              long var14 = var4.level.getGameTime();
                              Iterator var24 = this.U(var4.player.blockPosition(), 16, 8).iterator();

                              while (true) {
                                 if (!var24.hasNext()) {
                                    break label259;
                                 }

                                 BlockPos var26 = (BlockPos)var24.next();
                                 long var10001 = var26.asLong();
                                 if (var1) {
                                    if (var14 == var10001) {
                                       return;
                                    }

                                    var40 = System.nanoTime() - var2;
                                    break label345;
                                 }

                                 if ((var14 + Math.floorMod(var10001, 3L)) % 20L == 0L) {
                                    this.c(var4.level, var26);
                                 }

                                 if (var1) {
                                    break label259;
                                 }
                              }
                           }
                        }

                        this.u.clear();
                        var33 = this;
                        break;
                     }

                     var33.U.clear();
                  }

                  var40 = var2;
                  if (!var1) {
                     if (var2 == 0L) {
                        return;
                     }

                     var40 = System.nanoTime() - var2;
                  }
               }

               long var15 = var40;
               long var25 = System.currentTimeMillis();
               long var41 = var25;
               long var42 = this.i;
               if (!var1) {
                  if (var25 >= this.i) {
                     this.i = var25 + 5000L;
                     this.Q(
                        a(-17398, 938),
                        this.q.size(),
                        this.B.size(),
                        com.larpclient.loader.features.q3.g.k(),
                        this.x,
                        this.O,
                        this.g,
                        this.R,
                        this.o,
                        var15 / 1000L
                     );
                  }

                  var41 = var15;
                  var42 = 5000000L;
               }

               if (var41 > var42) {
                  this.i(a(-17382, 20860), 2000L, a(-17399, 2075), var15 / 1000L, this.q.size(), this.B.size());
               }

               return;
            }
         }

         this.V();
      }
   }

   public int u(BlockPos var1) {
      boolean var2 = Mk;
      Object var10000 = this;
      if (!var2) {
         if (!this.V(var1)) {
            return 0;
         }

         var10000 = this.q.getOrDefault(var1.asLong(), 0);
      }

      return (Integer)var10000;
   }

   public List<BlockPos> U(BlockPos var1, int var2, int var3) {
      int var10000 = (Mk ? 1 : 0);
      ArrayList var5 = new ArrayList();
      boolean var4 = (var10000 != 0);
      if (this.u() && var1 != null) {
         var10000 = (this.q.isEmpty() ? 1 : 0);
         if (!var4) {
            if (var10000 != 0) {
               return var5;
            }

            var10000 = var1.getX();
         }

         int var6 = var10000;
         int var7 = var1.getY();
         int var8 = var1.getZ();

         for (SpawnerBlockEntity var10 : this.q(this.Mf, Vec3.atCenterOf(var1), var2 + 1)) {
            label70: {
               BlockPos var11;
               label71: {
                  label72: {
                     var11 = var10.getBlockPos();
                     var10000 = (this.V(var11) ? 1 : 0);
                     if (!var4) {
                        if (var10000 == 0) {
                           break label70;
                        }

                        var10000 = var11.getX() - var6;
                        if (var4) {
                           break label72;
                        }

                        var10000 = Math.abs(var10000);
                     }

                     if (var10000 > var2) {
                        break label70;
                     }

                     var10000 = var11.getY() - var7;
                     if (var4) {
                        break label71;
                     }

                     var10000 = Math.abs(var10000);
                  }

                  if (var10000 > var3) {
                     break label70;
                  }

                  var10000 = var11.getZ();
                  if (var4) {
                     break label70;
                  }

                  var10000 = Math.abs(var10000 - var8);
               }

               if (var10000 <= var2) {
                  var5.add(var11);
               }
            }

            if (var4) {
               break;
            }
         }

         return var5;
      } else {
         return var5;
      }
   }

   public boolean r(ItemEntity var1) {
      boolean var2 = Mk;
      int var10000 = (this.u() ? 1 : 0);
      if (!var2) {
         if (var10000 && (var1 != null ? 1 : 0)) {
            var10000 = (this.p(var1.getItem()) ? 1 : 0);
            if (var2) {
               return var10000;
            }

            if (var10000 != 0) {
               var10000 = (b_.s(var1.getItem()) ? 1 : 0);
               if (var2) {
                  return var10000;
               }

               if ((var10000 == 0)) {
                  long var3 = System.currentTimeMillis();
                  var10000 = (this.E.contains(var1.getId()) ? 1 : 0);
                  if (!var2) {
                     if ((var10000 == 0)) {
                        HashSet var5 = new HashSet<>(this.Z);
                        var5.addAll(this.u.keySet());
                        Iterator var6 = var5.iterator();

                        while (true) {
                           if (var6.hasNext()) {
                              long var7 = (Long)var6.next();
                              if (var2) {
                                 break;
                              }

                              BlockPos var9 = BlockPos.of(var7);
                              if (var2) {
                                 return true;
                              }

                              if (var1.distanceToSqr(var9.getX() + 0.5, var9.getY() + 0.5, var9.getZ() + 0.5) <= 4.84) {
                                 this.E.add(var1.getId());
                                 return true;
                              }

                              if (!var2) {
                                 continue;
                              }
                           }

                           this.f.entrySet().removeIf(var2x -> {
                              boolean var3x = Mk;
                              long var4;
                              int var10000x = (var4 = var2x.getValue().untilMs - var3) == 0L ? 0 : (var4 < 0L ? -1 : 1);
                              if (!var3x) {
                                 var10000x = var10000x < 0 ? 1 : 0;
                              }

                              return (var10000x != 0);
                           });
                           break;
                        }

                        var6 = this.f.values().iterator();

                        while (true) {
                           if (var6.hasNext()) {
                              com.larpclient.loader.features.q3.iq.c var15 = (com.larpclient.loader.features.q3.iq.c)var6.next();
                              var10000 = var15.pos.getX();
                              if (var2 != false) {
                                 break;
                              }

                              double var8 = var10000 + 0.5 - var1.getX();
                              double var10 = var15.pos.getY() + 0.5 - var1.getY();
                              double var12 = var15.pos.getZ() + 0.5 - var1.getZ();
                              if (var2) {
                                 return true;
                              }

                              if (var8 * var8 + var10 * var10 + var12 * var12 <= 4.840000000000001) {
                                 this.E.add(var1.getId());
                                 return true;
                              }

                              if (!var2) {
                                 continue;
                              }
                           }

                           var10000 = 0;
                           break;
                        }

                        return (var10000 != 0);
                     }

                     var10000 = ((1 != 0) ? 1 : 0);
                  }

                  return var10000;
               }
            }
         }

         var10000 = 0;
      }

      return (var10000 != 0);
   }

   public boolean T(ItemEntity var1) {
      return this.r(var1);
   }

   public ItemStack x(ItemStack var1) {
      boolean var2 = Mk;
      if (!this.I(var1)) {
         return var1;
      }

      ItemStack var3 = new ItemStack(Items.SPAWNER, var1.getCount());
      ItemStack var10000 = var3;
      if (!var2) {
         var3.set(DataComponents.CUSTOM_NAME, this.W(var1));
         var3.set(DataComponents.LORE, new ItemLore(List.of(s(this.k(var1.getItem()).n, ChatFormatting.YELLOW))));
         if (this.F()) {
            var3.set(DataComponents.ENCHANTMENT_GLINT_OVERRIDE, true);
         }

         var10000 = var3;
      }

      return var10000;
   }

   public ItemStack t(ItemStack var1) {
      return var1;
   }

   public boolean T(ItemStack var1) {
      iq var4 = null;
      boolean var2 = Mk;
      if (this.u()) {
         ItemStack var10000 = var1;
         if (!var2) {
            if (var1 == null) {
               return false;
            }

            var10000 = var1;
         }

         if (!var2) {
            if (var10000.isEmpty()) {
               return false;
            }

            var10000 = var1;
         }

         label52: {
            boolean var3 = i1.g(var10000);
            if (!var2) {
               if (var3) {
                  return false;
               }

               var4 = this;
               if (var2) {
                  break label52;
               }

               var3 = this.Y(var1);
            }

            if (!var3) {
               return false;
            }

            var4 = this;
         }

         long var6;
         int var5 = (var6 = var4.R(var1) - 0L) == 0L ? 0 : (var6 < 0L ? -1 : 1);
         if (var2) {
            return (var5 != 0);
         }

         if (var5 > 0) {
            return true;
         }
      }

      return false;
   }

   public Component j(long var1) {
      return s("~", ChatFormatting.DARK_GRAY).append(b(a(-17365, -28336), 65280)).append(s(this.t(var1), ChatFormatting.WHITE));
   }

   public Component X(ItemStack var1) {
      return this.R(this.v(var1));
   }

   public Component o(ItemStack var1) {
      long var2 = this.R(var1);
      long var4 = Math.max(1L, (var2 + 63L) / 64L);
      return s("Contains: " + var4 + " stack(s)", ChatFormatting.WHITE);
   }

   public Component S$Component() {
      return s(a(-17287, 28648), ChatFormatting.GOLD).append(s(a(-17389, -21125), ChatFormatting.GOLD)).append(s(a(-17380, 30935), ChatFormatting.WHITE));
   }

   public Component w() {
      return s(a(-17299, -9663), ChatFormatting.GOLD).append(s(a(-17406, -16309), ChatFormatting.GOLD)).append(s(a(-17400, -17373), ChatFormatting.WHITE));
   }

   public Component J() {
      return s(a(-17364, 1406), ChatFormatting.GOLD).append(s(a(-17389, -21125), ChatFormatting.GOLD)).append(s(a(-17356, 22885), ChatFormatting.WHITE));
   }

   public List<Component> p(ItemStack var1, boolean var2) {
      ArrayList var4 = new ArrayList();
      boolean var10000 = Mk;
      var4.add(var1.getHoverName());
      boolean var3 = var10000;
      var10000 = var4.add(this.X(var1));
      if (!var3) {
         if (!var2) {
            return var4;
         }

         var10000 = this.z(341);
      }

      boolean var5 = var10000;
      boolean var6 = this.z(340);
      boolean var7 = this.z(342);
      var10000 = var5;
      if (!var3) {
         if (var5) {
            return var4;
         }

         var10000 = var6;
      }

      label38:
      if (!var3) {
         if (var10000) {
            var10000 = var7;
            if (var3) {
               break label38;
            }

            if (var7) {
               var4.add(this.J());
               return var4;
            }
         }

         var10000 = var6;
      }

      if (!var3) {
         if (var10000) {
            var4.add(this.o(var1));
            var4.add(this.w());
            var4.add(this.J());
            return var4;
         }

         var4.add(this.o(var1));
         var4.add(this.S());
      }

      return var4;
   }

   public Component m() {
      String var5;
      label14: {
         boolean var10000 = Mk;
         w9 var2 = w9.W();
         boolean var1 = var10000;
         w9 var4 = var2;
         if (!var1) {
            if (var2 == null) {
               var5 = a(-17282, -14625);
               break label14;
            }

            var4 = var2;
         }

         var5 = var4.D();
      }

      String var3 = var5;
      return V(var3);
   }

   public Component W(ItemStack var1) {
      boolean var10000 = Mk;
      Component var3 = (Component)var1.get(DataComponents.CUSTOM_NAME);
      boolean var2 = var10000;
      Component var5 = var3;
      if (!var2) {
         if (var3 == null) {
            ag var4 = this.k(var1.getItem());
            return s(a(-17366, -4275), ChatFormatting.LIGHT_PURPLE);
         }

         var5 = var3;
      }

      return Component.literal(var5.getString()).withStyle(new ChatFormatting[]{ChatFormatting.WHITE, ChatFormatting.ITALIC});
   }

   public List<Component> k(int var1, boolean var2, boolean var3) {
      return this.B(new ItemStack(this.U(), var1), var2, var3);
   }

   public List<Component> B(ItemStack var1, boolean var2, boolean var3) {
      boolean var10000 = Mk;
      int var5 = var1.getCount();
      ArrayList var6 = new ArrayList();
      boolean var4 = var10000;
      ArrayList var7 = var6;
      if (!var4) {
         var6.add(s(this.k(var1.getItem()).n, ChatFormatting.YELLOW));
         if (var2) {
            var6.add(s("~", ChatFormatting.DARK_GRAY).append(b(a(-17365, -28336), 65280)).append(s(this.Q(var5), ChatFormatting.WHITE)));
         }

         if (var4) {
            return var6;
         }

         var6.add(Component.empty());
         var6.add(s(a(-17351, -11128), ChatFormatting.GRAY));
         var7 = var6;
      }

      var7.add(s(a(-17370, -1903), ChatFormatting.BLUE));
      if (var3) {
         var6.add(s(a(-17391, 9381), ChatFormatting.DARK_GRAY));
         var6.add(s(a(-17387, 23232), ChatFormatting.DARK_GRAY));
      }

      return var6;
   }

   public boolean l() {
      boolean var10000 = Mk;
      Minecraft var2 = Minecraft.getInstance();
      boolean var1 = var10000;
      Minecraft var6 = var2;
      if (!var1) {
         if (var2 == null) {
            return false;
         }

         var6 = var2;
      }

      Screen var4 = var6.gui.screen();
      var10000 = var4 instanceof AbstractContainerScreen;
      if (!var1) {
         if (var10000) {
            AbstractContainerScreen var3 = (AbstractContainerScreen)var4;
            Component var5 = var3.getTitle();
            Component var8 = var5;
            if (!var1) {
               if (var5 == null) {
                  return false;
               }

               var8 = var5;
            }

            return var8.getString().toLowerCase(Locale.ROOT).contains(a(-17373, 5121));
         }

         var10000 = false;
      }

      return var10000;
   }

   public boolean F() {
      boolean var10000 = Mk;
      w9 var2 = w9.W();
      boolean var1 = var10000;
      w9 var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return false;
         }

         var3 = var2;
      }

      var10000 = var3.m();
      return var1 ? var10000 : var10000;
   }

   public void y$V() {
      this.R$V(this.p);
   }

   public void R$V(BlockPos var1) {
      Map var18 = null;
      boolean var10000 = Mk;
      this.H();
      Minecraft var3 = Minecraft.getInstance();
      boolean var2 = var10000;
      if (this.u()) {
         Minecraft var16 = var3;
         if (!var2) {
            if (var3 == null) {
               return;
            }

            var16 = var3;
         }

         if (!var2) {
            if (var16.level == null) {
               return;
            }

            var16 = var3;
         }

         if (var16.player != null) {
            BlockPos var19;
            label44: {
               var19 = var1;
               if (!var2) {
                  if (var1 == null) {
                     var19 = null;
                     break label44;
                  }

                  var19 = var1;
               }

               var19 = var19.immutable();
            }

            int var6;
            ag var7;
            com.larpclient.loader.features.q3.iq.f var8;
            label38: {
               this.p = var19;
               long var4 = this.s$J(var1);
               var6 = (this.R(var1) ? 1 : 0);
               var7 = this.s(var1);
               var8 = this.m(var4, var6, var7);
               Object var17 = var1;
               if (!var2) {
                  if (var1 == null) {
                     var18 = Map.of();
                     break label38;
                  }

                  var17 = this.MK.getOrDefault(var1.asLong(), Map.of());
               }

               var18 = (Map)var17;
            }

            Map var9 = var18;
            var8 = new com.larpclient.loader.features.q3.iq.f(
               Math.max(0, var8.x - var9.getOrDefault(var7.r, 0) - rb.m(var7.r)),
               Math.max(0, var8.h - var9.getOrDefault(var7.V, 0) - rb.m(var7.V)),
               var8.V,
               var8.Y
            );
            String var10 = var6 + " " + I(var7.n.toLowerCase(Locale.ROOT) + " spawner" + (var6 == 1 ? "" : "s"));
            SimpleContainer var11 = new SimpleContainer(54);
            int var12 = 0;
            var12 = C(var11, var12, var7.r, var8.x);
            C(var11, var12, var7.V, var8.h);
            var11.setItem(
               48,
               G(
                  Items.GOLD_INGOT.getDefaultInstance(),
                  s(a(-17367, 14122), ChatFormatting.WHITE),
                  List.of(s(a(-17296, 29765), ChatFormatting.GRAY).withStyle(ChatFormatting.ITALIC))
               )
            );
            var11.setItem(49, G(var7.f(), L(var6 + " " + var7.n.toLowerCase(Locale.ROOT) + " spawner" + (var6 == 1 ? "" : "s"), 64648), this.V(var8, var7)));
            var11.setItem(
               50,
               G(
                  Items.DROPPER.getDefaultInstance(),
                  s(a(-17285, -796), ChatFormatting.WHITE),
                  List.of(s(a(-17392, 28759), ChatFormatting.GRAY).withStyle(ChatFormatting.ITALIC))
               )
            );
            ChestMenu var13 = new ChestMenu(MenuType.GENERIC_9x6, 0, var3.player.getInventory(), var11, 6);
            var3.gui.setScreen(new ia(var13, var3.player.getInventory(), Component.literal(var10), var1));
         }
      }
   }

   public void j(BlockPos var1, Item var2, int var3) {
      if (var1 != null && var2 != null && var3 > 0) {
         this.MK.computeIfAbsent(var1.asLong(), var0 -> new HashMap<>()).merge(var2, var3, Integer::sum);
      }
   }

   public long v(ItemStack var1) {
      ItemStack var6 = null;
      boolean var2;
      ItemStack var4;
      label61: {
         var2 = Mk;
         boolean var10000 = this.u();
         if (!var2) {
            if (!var10000) {
               return 0L;
            }

            var4 = var1;
            if (var2) {
               break label61;
            }

            var10000 = var1.isEmpty();
         }

         if (var10000) {
            return 0L;
         }

         var4 = var1;
      }

      boolean var5 = i1.g(var4);
      if (!var2) {
         if (var5) {
            return 0L;
         }

         var5 = this.p(var1);
      }

      label63: {
         if (!var2) {
            if (var5) {
               return var1.getCount() * 1000L;
            }

            var6 = var1;
            if (var2) {
               break label63;
            }

            var5 = ag.y(var1.getItem());
         }

         if (var5) {
            return this.R(var1.getItem(), var1.getCount());
         }

         var6 = var1.get(DataComponents.CONTAINER);
      }

      ItemContainerContents var3 = (ItemContainerContents)var6;
      ItemContainerContents var7 = var3;
      if (!var2) {
         if (var3 == null) {
            return 0L;
         }

         var7 = var3;
      }

      return var7.nonEmptyItemCopyStream().mapToLong(this::v).sum() * var1.getCount();
   }

   public Component R(long var1) {
      String var9 = null;
      boolean var3;
      double var7;
      label60: {
         var3 = Mk;
         long var10000 = var1;
         if (!var3) {
            if (var1 >= 1000000000L) {
               var7 = 1.0E9;
               break label60;
            }

            var10000 = var1;
         }

         long var10001 = 1000000L;
         if (!var3) {
            if (var10000 >= 1000000L) {
               var7 = 1000000.0;
               break label60;
            }

            var10000 = var1;
            var10001 = 1000L;
         }

         var7 = var10000 >= var10001 ? 1000.0 : 1.0;
      }

      double var4;
      label61: {
         var4 = var7;
         var7 = var4;
         if (!var3) {
            if (var4 == 1.0E9) {
               var9 = "B";
               break label61;
            }

            var7 = var4;
         }

         if (!var3) {
            if (var7 == 1000000.0) {
               var9 = "M";
               break label61;
            }

            var7 = var4;
         }

         var9 = var7 == 1000.0 ? "K" : "";
      }

      String var6 = var9;
      MutableComponent var10 = s("~", ChatFormatting.DARK_GRAY).append(b(a(-17355, 1589), 65280));
      double var11 = var1 / var4;
      double var12;
      int var10002 = (var12 = var4 - 1.0) == 0.0 ? 0 : (var12 < 0.0 ? -1 : 1);
      if (!var3) {
         var10002 = var10002 == 0 ? 0 : 1;
      }

      return var10.append(s(T(var11, var10002) + var6, ChatFormatting.WHITE));
   }

   public long N(int var1) {
      return this.R(Items.BONE, var1);
   }

   public long R(Item var1, int var2) {
      boolean var10000 = Mk;
      Double var4 = w9.W().W(BuiltInRegistries.ITEM.getKey(var1).toString());
      boolean var3 = var10000;
      Double var9 = var4;
      if (!var3) {
         if (var4 == null) {
            String var5 = BuiltInRegistries.ITEM.getKey(var1).getPath().replace('_', ' ');
            h var6 = com.larpclient.loader.features.q3.h.R();
            var6.b(var5, var0 -> {});
            double var7 = this.H.getOrDefault(var1, (double)var6.Z(var5));
            return Math.round(var7 * Math.max(0, var2));
         }

         var9 = var4;
      }

      return Math.round(var9 * Math.max(0, var2));
   }

   public void t$V() {
      Minecraft var19 = null;
      String var23 = null;
      boolean var10000 = Mk;
      Minecraft var2 = Minecraft.getInstance();
      boolean var1 = var10000;
      Minecraft var17 = var2;
      if (!var1) {
         if (var2.player == null) {
            return;
         }

         var17 = var2;
      }

      label165: {
         Gui var18 = var17.gui;
         if (!var1) {
            if (var17.gui.screen() == null) {
               return;
            }

            var19 = var2;
            if (var1) {
               break label165;
            }

            var18 = var2.gui;
         }

         if (!var18.screen().getTitle().getString().toLowerCase(Locale.ROOT).contains(a(-17354, -13186))) {
            return;
         }

         var19 = var2;
      }

      AbstractContainerMenu var3 = var19.player.containerMenu;
      HashMap var4 = new HashMap();
      Iterator var5 = var3.slots.iterator();

      label145:
      while (true) {
         if (var5.hasNext()) {
            Slot var6 = (Slot)var5.next();
            if (var1) {
               break;
            }

            Slot var20 = var6;
            if (!var1) {
               if (var6.container == var2.player.getInventory()) {
                  continue;
               }

               var20 = var6;
            }

            ItemStack var7 = var20.getItem();
            ItemLore var21 = var7;
            if (!var1) {
               if (!ag.y(var7.getItem())) {
                  continue;
               }

               var21 = (ItemLore)var7.get(DataComponents.LORE);
            }

            ItemLore var8 = var21;
            var21 = var8;
            if (!var1) {
               if (var8 == null) {
                  continue;
               }

               var21 = var8;
            }

            for (Component var10 : var21.lines()) {
               String var11 = var10.getString().toLowerCase(Locale.ROOT);
               if (var1) {
                  continue label145;
               }

               var23 = var11;
               label137:
               if (!var1) {
                  if (!var11.contains(a(-17385, -592))) {
                     var23 = var11;
                     if (var1) {
                        break label137;
                     }

                     if (!var11.contains(a(-17300, -24397))) {
                        var23 = (var11 ? 1 : 0);
                        if (var1) {
                           break label137;
                        }

                        if (!var11.contains(a(-17353, -25587))) {
                           continue;
                        }
                     }
                  }

                  var23 = a(-17394, -8365);
               }

               Matcher var12 = Pattern.compile(var23).matcher(var11);
               Matcher var24 = var12;
               if (!var1) {
                  if (!var12.find()) {
                     continue;
                  }

                  var24 = var12;
               }

               double var13;
               int var10001;
               var13 = Double.parseDouble(var24.group(1).replace(",", ""));
               String var15 = var12.group(2);
               byte var16 = ((-1 != 0) ? 1 : 0);
               var10001 = var15.hashCode();
               label126:
               if (!var1) {
                  switch (var10001) {
                     case 107:
                        var10001 = (var15.equals("k") ? 1 : 0);
                        if (var1) {
                           break label126;
                        }

                        if (var10001 == 0) {
                           break;
                        }

                        var16 = 0;
                        if (!var1) {
                           break;
                        }
                     case 109:
                        var10001 = (var15.equals("m") ? 1 : 0);
                        if (var1) {
                           break label126;
                        }

                        if (var10001 == 0) {
                           break;
                        }

                        var16 = 1;
                        if (!var1) {
                           break;
                        }
                     case 98:
                        var10001 = (var15.equals("b") ? 1 : 0);
                        if (var1) {
                           break label126;
                        }

                        if (var10001 != 0) {
                           var16 = 2;
                        }
                  }

                  var10001 = var16;
               }

               if (!var1) {
                  switch (var10001) {
                     case 0:
                        var10001 = 1000;
                        break;
                     case 1:
                        var10001 = 1000000;
                        break;
                     case 2:
                        var10001 = 1000000000;
                        break;
                     default:
                        var10001 = 1;
                  }
               }

               label106: {
                  double var25 = var13 * var10001;
                  if (!var1) {
                     var13 = var25;
                     if (!Double.isFinite(var13)) {
                        break label106;
                     }

                     var25 = var13;
                  }

                  if (var25 > 0.0) {
                     var4.merge(var7.getItem(), var13, Math::max);
                  }
               }

               if (var1) {
                  break;
               }
            }

            if (!var1) {
               continue;
            }
         }

         var4.forEach((var1x, var2x) -> this.H.merge(var1x, var2x, Math::max));
         break;
      }
   }

   public int Q() {
      return this.o(Items.BONE);
   }

   private boolean j(ItemStack var1) {
      boolean var2 = Mk;
      boolean var10000 = var1.has(DataComponents.CUSTOM_NAME);
      if (!var2) {
         if (!var10000) {
            w9 var3 = w9.W();
            ag[] var4 = ag.values();
            int var5 = var4.length;
            int var6 = 0;

            while (var6 < var5) {
               ag var7 = var4[var6];
               String var8 = var3.A(var7.ordinal());
               if (!var2) {
                  label36:
                  if (var8 != null) {
                     var10000 = var8.isBlank();
                     if (!var2) {
                        if (var10000) {
                           break label36;
                        }

                        var10000 = var1.is(var7.r);
                     }

                     if (var2) {
                        return var10000;
                     }

                     if (var10000) {
                        return true;
                     }
                  }

                  var6++;
               }

               if (var2) {
                  break;
               }
            }

            return false;
         }

         var10000 = false;
      }

      return var10000;
   }

   private int o(Item var1) {
      int var10000 = (Mk ? 1 : 0);
      Minecraft var3 = Minecraft.getInstance();
      boolean var2 = (var10000 != 0);
      var10000 = (this.u() ? 1 : 0);
      if (!var2) {
         if (var10000 != 0 && var3.player != null) {
            int var4 = -1;
            int var5 = 0;
            int var6 = 0;

            while (true) {
               if (var6 < 36) {
                  ItemStack var7 = var3.player.getInventory().getItem(var6);
                  if (!var2) {
                     var10000 = (var7.is(var1) ? 1 : 0);
                     if (var2) {
                        break;
                     }

                     label49:
                     if (var10000 != 0) {
                        ItemStack var10 = var7;
                        if (!var2) {
                           if (var7.has(DataComponents.CUSTOM_NAME)) {
                              break label49;
                           }

                           var10 = var7;
                        }

                        if (!var2) {
                           if (py.J(var10)) {
                              break label49;
                           }

                           var10 = var7;
                        }

                        if (!var2) {
                           if (var10.getCount() <= var5) {
                              break label49;
                           }

                           var4 = var6;
                           var10 = var7;
                        }

                        var5 = var10.getCount();
                     }

                     var6++;
                  }

                  if (!var2) {
                     continue;
                  }
               }

               var10000 = this.P = var4;
               break;
            }

            return var10000;
         }

         var10000 = (byte)-1;
      }

      return var10000;
   }

   public void s(int var1) {
   }

   public void H(AbstractContainerMenu var1, Slot var2) {
   }

   public void Z(Slot var1) {
   }

   public void P(BlockPos var1) {
      boolean var2 = Mk;
      if (var1 != null) {
         iq var10000 = this;
         if (!var2) {
            if (!this.o(var1.asLong())) {
               return;
            }

            this.k(var1);
            var10000 = this;
         }

         var10000.T(var1);
         gw.a(a(-17383, 26266), a(-17346, -5101), new Object[]{var1});
      }
   }

   boolean o(long var1) {
      boolean var3 = Mk;
      iq var10000 = this;
      if (!var3) {
         if (this.q.getOrDefault(var1, 0) <= 0) {
            return false;
         }

         var10000 = this;
      }

      boolean var4 = var10000.Ms.add(var1);
      return var3 ? var4 : var4;
   }

   boolean l(long var1) {
      return this.Ms.remove(var1);
   }

   public BlockState J(Level var1, BlockPos var2, BlockState var3) {
      Level var8 = null;
      boolean var4 = Mk;
      if (this.u()) {
         Object var10000 = var1;
         if (!var4) {
            if (var1 != this.Mf) {
               return var3;
            }

            var10000 = this.q.getOrDefault(var2.asLong(), 0);
         }

         label41: {
            int var7 = (Integer)var10000;
            if (!var4) {
               if (var7 <= 0) {
                  return var3;
               }

               var8 = var1;
               if (var4) {
                  break label41;
               }

               var7 = (var1 instanceof ClientLevel ? 1 : 0);
            }

            if (var7 == 0) {
               return var3;
            }

            var8 = var1;
         }

         ClientLevel var5 = (ClientLevel)var8;
         if (!var4) {
            if (var1.isOutsideBuildHeight(var2)) {
               return Blocks.AIR.defaultBlockState();
            }

            LevelChunk var6 = var5.getChunkAt(var2);
            return var6.getSection(var6.getSectionIndex(var2.getY())).getBlockState(var2.getX() & 15, var2.getY() & 15, var2.getZ() & 15);
         }
      }

      return var3;
   }

   public void a(Runnable var1) {
      boolean var2 = Mk;
      Minecraft var3 = Minecraft.getInstance();
      if (!var2) {
         label43:
         if (this.u()) {
            Minecraft var10000 = var3;
            if (!var2) {
               if (var3.player == null) {
                  break label43;
               }

               var10000 = var3;
            }

            if (var10000.isSameThread()) {
               try {
                  this.s(var3.player.getInventory(), var1);
               } finally {
                  this.E();
               }

               return;
            }
         }

         var1.run();
      }
   }

   void s(Container var1, Runnable var2) {
      try {
         var2.run();
      } finally {
         com.larpclient.loader.features.q3.g.F();
      }
   }

   private void t(int var1, ItemStack var2) {
      boolean var10000 = Mk;
      ItemStack var4 = this.B.get(var1);
      boolean var3 = var10000;
      ItemStack var10 = var4;
      if (!var3) {
         if (var4 == null) {
            return;
         }

         var10 = var2;
      }

      if (!var3) {
         if (!var10.is(var4.getItem())) {
            return;
         }

         var10 = var2;
      }

      if (!var3) {
         if (var10.getCount() < var4.getCount()) {
            return;
         }

         var10 = var2;
      }

      if (!var3) {
         if (ItemStack.isSameItemSameComponents(var10, var4)) {
            return;
         }

         this.B.put(var1, var2.copyWithCount(var4.getCount()));
      }

      for (Deque var6 : this.K.values()) {
         ArrayDeque var7 = new ArrayDeque();
         Iterator var8 = var6.iterator();

         while (true) {
            if (var8.hasNext()) {
               com.larpclient.loader.features.q3.iq.d var9 = (com.larpclient.loader.features.q3.iq.d)var8.next();
               if (var3) {
                  break;
               }

               com.larpclient.loader.features.q3.iq.d var10001;
               label51: {
                  label83: {
                     var10001 = var9;
                     if (!var3) {
                        if (var9.preferredSlot != var1) {
                           break label83;
                        }

                        var10001 = var9;
                     }

                     if (var3) {
                        break label51;
                     }

                     if (var10001.stack.is(var2.getItem())) {
                        var10001 = new com.larpclient.loader.features.q3.iq.d(var1, var2.copyWithCount(var9.stack.getCount()));
                        break label51;
                     }
                  }

                  var10001 = var9;
               }

               var7.addLast(var10001);
               if (!var3) {
                  continue;
               }
            }

            var6.clear();
            var6.addAll(var7);
            break;
         }

         if (var3) {
            break;
         }
      }
   }

   public boolean D(ItemStack var1) {
      boolean var2 = Mk;
      boolean var10000 = this.u();
      if ((var2 == false)) {
         if (!var10000) {
            return false;
         }

         var10000 = var1.isEmpty();
      }

      if (!var2) {
         if (var10000) {
            return false;
         }

         var10000 = this.B.values().stream().anyMatch(var1x -> ItemStack.isSameItemSameComponents(var1, var1x));
      }

      return var2 ? var10000 : var10000;
   }

   public boolean S(int var1, int var2, int var3, ContainerInput var4) {
      boolean var5 = Mk;
      int var10000 = (this.u() ? 1 : 0);
      if (!var5) {
         label46:
         if (var10000 != 0) {
            var10000 = (ra.r() ? 1 : 0);
            if (!var5) {
               if (var10000 != 0) {
                  break label46;
               }

               var10000 = (ra.L() ? 1 : 0);
            }

            if (!var5) {
               if ((var10000 == 0)) {
                  LocalPlayer var6 = Minecraft.getInstance().player;
                  LocalPlayer var8 = var6;
                  if (!var5) {
                     if (var6 == null) {
                        return true;
                     }

                     var8 = var6;
                  }

                  var10000 = var8.containerMenu.containerId;
                  if (!var5) {
                     if (var8.containerMenu.containerId != var1) {
                        return true;
                     }

                     var10000 = (this.i(var6.containerMenu, var2, var3, var4) ? 1 : 0);
                  }

                  return (var10000 != 0);
               }

               var10000 = ((0 != 0) ? 1 : 0);
            }

            return var10000;
         }

         var10000 = 1;
      }

      return (var10000 != 0);
   }

   public boolean i(AbstractContainerMenu var1, int var2, int var3, ContainerInput var4) {
      boolean var5 = Mk;
      int var10000 = (this.u() ? 1 : 0);
      if (!var5) {
         label126:
         if (var10000 != 0) {
            var10000 = (ra.r() ? 1 : 0);
            if (!var5) {
               if (var10000 != 0) {
                  break label126;
               }

               var10000 = (ra.L() ? 1 : 0);
            }

            if (!var5) {
               if ((var10000 == 0)) {
                  LocalPlayer var6 = Minecraft.getInstance().player;
                  if (var6 == null) {
                     return true;
                  }

                  label111: {
                     AbstractContainerMenu var9 = var1;
                     if (!var5) {
                        if (var1 == var6.containerMenu) {
                           break label111;
                        }

                        var9 = var1;
                     }

                     if (var9 != var6.inventoryMenu) {
                        return false;
                     }
                  }

                  label104: {
                     var10000 = var2;
                     if (!var5) {
                        if (var2 < 0) {
                           break label104;
                        }

                        var10000 = var2;
                     }

                     if (var10000 < var1.slots.size()) {
                        Slot var7 = var1.getSlot(var2);
                        label98:
                        if (var7.container == var6.getInventory()) {
                           int var11 = this.s(var7.getContainerSlot());
                           if (var5) {
                              return (var11 != 0);
                           }

                           if ((var11 == 0)) {
                              var11 = var7.getContainerSlot();
                              if (var5) {
                                 return (var11 != 0);
                              }

                              if (!rb.K(var11)) {
                                 byte var16 = (byte)(this.b(var7.getContainerSlot()) ? 1 : 0);
                                 if (var5) {
                                    return (var16 != 0);
                                 }

                                 if (var16 == 0) {
                                    break label98;
                                 }
                              }
                           }

                           return false;
                        }
                     }
                  }

                  ContainerInput var12 = var4;
                  if (!var5) {
                     if (var4 == ContainerInput.SWAP) {
                        byte var13 = this.s(var3);
                        if (var5) {
                           return (var13 != 0);
                        }

                        if (var13 != 0) {
                           return false;
                        }

                        if (var5 != false) {
                           return (var3 != 0);
                        }

                        if (rb.K(var3)) {
                           return false;
                        }

                        boolean var17 = this.b(var3);
                        if (var5 != false) {
                           return var17;
                        }

                        if (var17) {
                           return false;
                        }
                     }

                     var12 = var4;
                  }

                  if (var12 == ContainerInput.PICKUP_ALL) {
                     boolean var14 = this.D(var1.getCarried());
                     if (var5) {
                        return var14;
                     }

                     if (var14) {
                        return false;
                     }
                  }

                  return true;
               }

               var10000 = ((0 != 0) ? 1 : 0);
            }

            return var10000;
         }

         var10000 = 1;
      }

      return (var10000 != 0);
   }

   public void n(int var1, Runnable var2) {
      this.a(var2);
   }

   public boolean s(int var1, int var2) {
      boolean var10000 = Mk;
      Minecraft var4 = Minecraft.getInstance();
      boolean var3 = var10000;
      ItemStack var5 = this.B.get(var2);
      ItemStack var11 = var5;
      if (!var3) {
         if (var5 == null) {
            return false;
         }

         var11 = var5;
      }

      var10000 = var11.isEmpty();
      if (var3) {
         return var10000;
      }

      if (!var10000) {
         Minecraft var13 = var4;
         if (!var3) {
            if (var4.player == null) {
               return false;
            }

            var13 = var4;
         }

         if (var13.gameMode != null) {
            if (var3) {
               return (var1 != 0);
            }

            if (var1 >= 9) {
               if (var3) {
                  return (var1 != 0);
               }

               if (var1 < 36) {
                  var10000 = this.s$Z(var1);
                  if (var3) {
                     return var10000;
                  }

                  if (!var10000) {
                     var10000 = var4.player.inventoryMenu.getCarried().isEmpty();
                     if (var3) {
                        return var10000;
                     }

                     if (var10000 && var4.player.containerMenu == var4.player.inventoryMenu) {
                        label92: {
                           iq var15 = this;
                           if (!var3) {
                              if (!this.j(var4.player.getInventory().getItem(var1))) {
                                 break label92;
                              }

                              var15 = this;
                           }

                           var15.s$V(var2);
                        }

                        ra.K(() -> var4.gameMode.handleContainerInput(0, var1, var2, ContainerInput.SWAP, var4.player));
                        ItemStack var16 = var5;
                        if (!var3) {
                           if (var5 == null) {
                              return true;
                           }

                           var16 = var5;
                        }

                        var10000 = var16.isEmpty();
                        if (var3) {
                           return var10000;
                        }

                        if (!var10000) {
                           this.B.remove(var2);
                           this.B.put(var1, var5);

                           label76:
                           for (Object var18 : this.K.values()) {
                              label74:
                              while (true) {
                                 Deque var7 = (Deque)var18;
                                 if (var3) {
                                    return true;
                                 }

                                 ArrayDeque var8 = new ArrayDeque();
                                 Iterator var9 = var7.iterator();

                                 while (var9.hasNext()) {
                                    var18 = (com.larpclient.loader.features.q3.iq.d)var9.next();
                                    if (var3) {
                                       continue label74;
                                    }

                                    Object var10 = var18;
                                    Object var10001 = var10;
                                    if (!var3) {
                                       var10001 = ((com.larpclient.loader.features.q3.iq.d)var10).preferredSlot == var2
                                          ? new com.larpclient.loader.features.q3.iq.d(var1, ((com.larpclient.loader.features.q3.iq.d)var10).stack)
                                          : var10;
                                    }

                                    var8.addLast(var10001);
                                    if (var3) {
                                       break;
                                    }
                                 }

                                 var7.clear();
                                 var7.addAll(var8);
                                 if (var3) {
                                    break label76;
                                 }
                                 break;
                              }
                           }

                           com.larpclient.loader.features.q3.g.F();
                        }

                        return true;
                     }
                  }
               }
            }
         }

         return false;
      } else {
         return false;
      }
   }

   public boolean s$Z(int var1) {
      boolean var2 = Mk;
      iq var10000 = this;
      if (!var2) {
         if (!this.u()) {
            return false;
         }

         var10000 = this;
      }

      Map var3 = var10000.B;
      Integer var10001 = var1;
      if (!var2) {
         if (!var3.containsKey(var10001)) {
            return false;
         }

         var3 = this.B;
         var10001 = var1;
      }

      boolean var4 = ((ItemStack)var3.get(var10001)).isEmpty();
      return var2 ? var4 : !var4;
   }

   public int X(int var1, ItemStack var2) {
      byte var10000 = (byte)(Mk ? 1 : 0);
      ItemStack var4 = this.B.get(var1);
      boolean var3 = (var10000 != 0);
      if (this.u()) {
         ItemStack var5 = var4;
         if (!var3) {
            if (var4 == null) {
               return 0;
            }

            var5 = var2;
         }

         var10000 = (byte)(var5.is(var4.getItem()) ? 1 : 0);
         if (var3) {
            return var10000;
         }

         if (var10000 != 0) {
            return Math.max(0, var2.getCount() - var4.getCount());
         }
      }

      return 0;
   }

   public ItemStack j(int var1, ItemStack var2) {
      boolean var3 = Mk;
      iq var10000 = this;
      int var10001 = var1;
      if (!var3) {
         if (!this.s$Z(var1)) {
            return var2;
         }

         var10000 = this;
         var10001 = var1;
      }

      int var4 = var10000.X(var10001, var2);
      return var4 == 0 ? ItemStack.EMPTY : b_.P(var2.copyWithCount(var4));
   }

   public boolean y(AbstractContainerMenu var1, List<com.larpclient.loader.features.q3.ra.d> var2) {
      boolean var10000 = Mk;
      Minecraft var4 = Minecraft.getInstance();
      boolean var3 = var10000;
      if (var4.player != null && var1 == var4.player.inventoryMenu) {
         var10000 = var4.player.hasInfiniteMaterials();
         if (var3) {
            return var10000;
         }

         if (var10000) {
            var10000 = var4.player.containerMenu instanceof ItemPickerMenu;
            if (var3) {
               return var10000;
            }

            if (var10000) {
               this.a(() -> {
                  boolean var10000x = Mk;
                  Iterator var4x = var2.iterator();
                  boolean var3x = var10000x;

                  while (true) {
                     if (var4x.hasNext()) {
                        com.larpclient.loader.features.q3.ra.d var5x = (com.larpclient.loader.features.q3.ra.d)var4x.next();
                        var1.clicked(var5x.slot(), var5x.button(), var5x.type(), var4.player);
                        if (var3x) {
                           break;
                        }

                        if (!var3x) {
                           continue;
                        }
                     }

                     var1.broadcastChanges();
                     break;
                  }
               });
               return true;
            }
         }
      }

      return false;
   }

   public boolean k(AbstractContainerMenu var1, Slot var2, int var3) {
      boolean var4;
      Minecraft var5;
      int var14;
      label102: {
         boolean var10000 = Mk;
         var5 = Minecraft.getInstance();
         var4 = var10000;
         if (var5.player != null) {
            Slot var12 = var2;
            if (!var4) {
               if (var2 == null) {
                  return false;
               }

               var12 = var2;
            }

            if (var12.container == var5.player.getInventory()) {
               if (var4) {
                  return (var3 != 0);
               }

               if (var3 >= 0) {
                  var14 = var3;
                  if (var4) {
                     break label102;
                  }

                  if (var3 <= 1) {
                     var14 = var2.getContainerSlot();
                     break label102;
                  }
               }
            }
         }

         return false;
      }

      int var6 = var14;
      ItemStack var7 = var5.player.getInventory().getItem(var6);
      int var8 = this.X(var6, var7);
      var14 = var8;
      if (!var4) {
         label66:
         if (var8 != 0) {
            var14 = (var1.getCarried().isEmpty() ? 1 : 0);
            if (!var4) {
               if (var14 == 0) {
                  break label66;
               }

               var14 = var3;
            }

            label55: {
               if (!var4) {
                  if (var14 == 0) {
                     var14 = var8;
                     break label55;
                  }

                  var14 = var8 + 1;
               }

               var14 /= 2;
            }

            int var9 = var14;
            ArrayList var10 = new ArrayList();
            var10.add(new com.larpclient.loader.features.q3.ra.d(var2.index, 0, ContainerInput.PICKUP));
            int var11 = 0;

            while (true) {
               if (var11 < var7.getCount() - var9) {
                  var10.add(new com.larpclient.loader.features.q3.ra.d(var2.index, 1, ContainerInput.PICKUP));
                  if (var4) {
                     break;
                  }

                  var11++;
                  if (!var4) {
                     continue;
                  }
               }

               var11 = var7.getCount() - var8;
               if (var4) {
                  return true;
               }
               break;
            }

            if (this.y(var1, var10)) {
               gw.a(a(-17383, 26266), a(-17396, -30963), new Object[]{var6, var9, var11});
               return true;
            }

            ra.I(var1, a(-17368, -4959), var10, var7.copyWithCount(var9), g::F, g::F);
            return true;
         }

         var14 = 0;
      }

      return (var14 != 0);
   }

   private int m$I() {
      Inventory var2 = Minecraft.getInstance().player.getInventory();
      int var3 = 0;
      boolean var1 = Mk;

      byte var4;
      while (true) {
         if (var3 < 36) {
            label46: {
               iq var10000 = this;
               int var10001 = var3;
               if (!var1) {
                  var4 = this.s(var3);
                  if (var1) {
                     break;
                  }

                  if (var4 != 0) {
                     break label46;
                  }

                  var10000 = this;
                  var10001 = var3;
               }

               var4 = (byte)(var10000.b(var10001) ? 1 : 0);
               if (!var1) {
                  if (var4 != 0) {
                     break label46;
                  }

                  var4 = (byte)(var2.getItem(var3).isEmpty() ? 1 : 0);
               }

               if (var1) {
                  return var4;
               }

               if (var4 != 0) {
                  return var3;
               }
            }

            var3++;
            if (!var1) {
               continue;
            }
         }

         var4 = -1;
         break;
      }

      return var4;
   }

   public int d(int var1) {
      return this.M(Items.BONE, var1);
   }

   public int M(Item var1, int var2) {
      return rb.f(var1, var2);
   }

   public boolean E(ItemStack var1) {
      return false;
   }

   public boolean P() {
      boolean var1 = Mk;
      int var10000 = this.l(1);
      if (!var1) {
         var10000 = var10000 == 1 ? 1 : 0;
      }

      return (var10000 != 0);
   }

   public int l(int var1) {
      return this.f(Items.BONE, var1);
   }

   public int f(Item var1, int var2) {
      return this.M(var1, var2);
   }

   public boolean x(int var1) {
      boolean var2 = Mk;
      int var10000 = var1;
      if (!var2) {
         if (var1 != 48) {
            if (var2) {
               return (var1 != 0);
            }

            if (var1 != 50) {
               return false;
            }
         }

         var10000 = 1;
      }

      return (var10000 != 0);
   }

   public boolean S(Component var1, AbstractContainerMenu var2) {
      boolean var3 = Mk;
      if (var1 != null && var2 != null) {
         String var4 = var1.getString().toLowerCase(Locale.ROOT);
         int var10000 = (var4.contains(a(-17386, 12889)) ? 1 : 0);
         if (!var3) {
            if (var10000 == 0) {
               return false;
            }

            var10000 = var2.slots.size();
         }

         return (boolean)(var3 ? (var10000 != 0) : var10000 >= 72);
      } else {
         return false;
      }
   }

   public Component P(Component var1) {
      boolean var2 = Mk;
      Component var10000 = var1;
      if (!var2) {
         if (var1 == null) {
            return Component.literal(I(a(-17283, 9796)));
         }

         var10000 = var1;
      }

      return Component.literal(I(var10000.getString()));
   }

   public void P(Component var1, AbstractContainerMenu var2) {
      long var7 = 0;
      boolean var3 = Mk;
      iq var10000 = this;
      if (!var3) {
         if (!this.u()) {
            return;
         }

         var10000 = this;
      }

      if (var10000.S(var1, var2)) {
         long var4 = 0L;
         int var6 = 0;

         label44: {
            long var10001;
            while (true) {
               if (var6 < Math.max(0, var2.slots.size() - 36)) {
                  var7 = var4;
                  var10001 = this.v(var2.getSlot(var6).getItem());
                  if (var3) {
                     break;
                  }

                  var4 += var10001;
                  var6++;
                  if (!var3) {
                     continue;
                  }
               }

               var7 = var4;
               if (var3) {
                  break label44;
               }

               var10001 = 0L;
               break;
            }

            if (var7 <= var10001) {
               return;
            }

            var7 = var4;
         }

         com.larpclient.loader.features.q3.a.o(var7);
      }
   }

   private long s$J(BlockPos var1) {
      boolean var10000 = Mk;
      long var3 = System.currentTimeMillis();
      boolean var2 = var10000;
      Object var5 = var1;
      if (!var2) {
         if (var1 == null) {
            return var3;
         }

         var5 = this.z.computeIfAbsent(var1.asLong(), var2x -> var3);
      }

      return (Long)var5;
   }

   private int R$I(BlockPos var1) {
      return var1 == null ? Math.max(1, w9.W().Y()) : Math.max(1, this.q.getOrDefault(var1.asLong(), 1));
   }

   private com.larpclient.loader.features.q3.iq.f i(long var1, int var3) {
      return this.m(var1, var3, ag.O);
   }

   private com.larpclient.loader.features.q3.iq.f m(long var1, int var3, ag var4) {
      double var5 = this.G(var3);
      double var7 = var4.V == Items.AIR ? 0.0 : Math.max(0.15, var5 * 0.33);
      long var9 = Math.max(0L, System.currentTimeMillis() - var1);
      long var11 = var9 / 60000L;
      return new com.larpclient.loader.features.q3.iq.f(Math.max(0, (int)(var11 * var5)), Math.max(0, (int)(var11 * var7)), var5, var7);
   }

   private double G(int var1) {
      int var10000 = (Mk ? 1 : 0);
      int var3 = Math.max(1, var1);
      boolean var2 = (var10000 != 0);
      var10000 = var3;
      if (!var2) {
         if (var3 == 1) {
            return 1.9;
         }

         var10000 = var3;
      }

      if (!var2) {
         if (var10000 > 64) {
            return 124.5 + (var3 - 64) * 0.88671875;
         }

         var10000 = var3;
      }

      return var10000 * 1.9453125;
   }

   private static int C(SimpleContainer var0, int var1, Item var2, int var3) {
      int var10000 = (Mk ? 1 : 0);
      int var5 = Math.max(0, var3);
      boolean var4 = (var10000 != 0);

      while (true) {
         if (var5 > 0) {
            var10000 = var1;
            if (var4 || var4) {
               break;
            }

            if (var1 < 45) {
               int var6 = Math.min(64, var5);
               var0.setItem(var1++, new ItemStack(var2, var6));
               var5 -= var6;
               if (!var4) {
                  continue;
               }
            }
         }

         var10000 = var1;
         break;
      }

      return var10000;
   }

   private List<Component> V(com.larpclient.loader.features.q3.iq.f var1, ag var2) {
      boolean var3;
      int var4;
      int var5;
      label40: {
         var3 = Mk;
         var4 = var1 == null ? 0 : Math.max(0, var1.h);
         var5 = var1 == null ? 0 : Math.max(0, var1.x);
         int var10000 = var4;
         if (!var3) {
            if (var4 > 0) {
               break label40;
            }

            var10000 = var5;
         }

         if (var10000 <= 0) {
            return List.of(b(a(-17281, 12934), 64648));
         }
      }

      ArrayList var6 = new ArrayList();
      int var7 = var4;
      if (!var3) {
         if (var4 > 0) {
            var6.add(b(var4 + " ", 64648).append(var2.V.getName(new ItemStack(var2.V)).copy().withStyle(ChatFormatting.WHITE)));
         }

         var7 = var5;
      }

      if (!var3) {
         if (var7 > 0) {
            var6.add(b(var5 + " ", 64648).append(var2.r.getName(new ItemStack(var2.r)).copy().withStyle(ChatFormatting.WHITE)));
         }

         var6.add(b(a(-17363, 2825), 64648));
      }

      return var6;
   }

   private boolean G(long var1, int var3) {

      java.lang.Object var31 = null;
      boolean var4;
      Minecraft var5;
      Object var25;
      label204: {
         boolean var10000 = Mk;
         var5 = (Minecraft.getInstance() ? 1 : 0);
         var4 = var10000;
         if (var5.player != null) {
            var10000 = ra.L();
            if (var4) {
               return var10000;
            }

            if (!var10000) {
               Minecraft var24 = var5;
               if (!var4) {
                  if (var5.player.containerMenu != var5.player.inventoryMenu) {
                     return false;
                  }

                  var24 = var5;
               }

               var25 = var24.player.inventoryMenu;
               if (var4) {
                  break label204;
               }

               if (var24.player.inventoryMenu.getCarried().isEmpty()) {
                  var25 = this.K.get(var1);
                  break label204;
               }
            }
         }

         return false;
      }

      Deque var6 = (Deque)var25;
      if (!var4) {
         if (var6 != null) {
            int var26 = (var6.isEmpty() ? 1 : 0);
            if (var4) {
               return (var26 != 0);
            }

            if ((var26 == 0)) {
               LinkedHashMap var7 = new LinkedHashMap();
               int var8 = var3;
               Iterator var9 = var6.reversed().iterator();

               label206: {
                  while (true) {
                     if (var9.hasNext()) {
                        com.larpclient.loader.features.q3.iq.d var10 = (com.larpclient.loader.features.q3.iq.d)var9.next();
                        ItemStack var11 = var5.player.getInventory().getItem(var10.preferredSlot);
                        var26 = var11.is(var10.stack.getItem());
                        if (var4) {
                           break label206;
                        }

                        if (var4) {
                           return (var26 != 0);
                        }

                        if (var26 == 0) {
                           break;
                        }

                        var26 = var11.getCount();
                        com.larpclient.loader.features.q3.iq.d var10001 = var10;
                        if (!var4) {
                           if (var26 < var10.stack.getCount()) {
                              break;
                           }

                           var26 = var8;
                           var10001 = var10;
                        }

                        int var12 = Math.min(var26, var10001.stack.getCount());
                        var7.merge(var10.preferredSlot, var12, Integer::sum);
                        var8 -= var12;
                        if (var8 > 0 && !var4) {
                           continue;
                        }
                     }

                     var26 = var3 - var8;
                     break label206;
                  }

                  return false;
               }

               int var14 = var26;
               int var15 = -1;
               Iterator var16 = var7.entrySet().iterator();

               label131: {
                  while (true) {
                     label128:
                     if (var16.hasNext()) {
                        Entry var18 = (Entry)var16.next();
                        ItemStack var13 = this.B.get(var18.getKey());
                        if (var4) {
                           break;
                        }

                        label190: {
                           ItemStack var29 = var13;
                           if (!var4) {
                              if (var13 == null) {
                                 break label190;
                              }

                              var29 = var13;
                           }

                           label191: {
                              var26 = var29.getCount();
                              Integer var34 = (Integer)var18.getValue();
                              if (!var4) {
                                 if (var26 != var34) {
                                    break label190;
                                 }

                                 var31 = var5.player.getInventory();
                                 if (var4) {
                                    break label191;
                                 }

                                 var26 = var31.getItem((Integer)var18.getKey()).getCount();
                                 var34 = (Integer)var18.getValue();
                              }

                              if (var26 != var34) {
                                 break label190;
                              }

                              var31 = var18.getKey();
                           }

                           var15 = (Integer)var31;
                           if (!var4) {
                              break label128;
                           }
                        }

                        if (!var4) {
                           continue;
                        }
                     }

                     var26 = var15;
                     if (var4) {
                        break label131;
                     }

                     if (var15 < 0) {
                        var15 = this.m$I();
                     }
                     break;
                  }

                  var26 = (var15 ? 1 : 0);
               }

               if (!var4) {
                  if (var26 >= 0) {
                     ArrayList var17 = new ArrayList();
                     Iterator var19 = var7.entrySet().iterator();

                     label95: {
                        while (true) {
                           if (var19.hasNext()) {
                              Entry var21 = (Entry)var19.next();
                              if (!var4) {
                                 if (var4) {
                                    break;
                                 }

                                 if ((Integer)var21.getKey() == var15) {
                                    continue;
                                 }

                                 var17.addAll(
                                    ra.m(
                                       (Integer)var21.getKey(),
                                       var15,
                                       (Integer)var21.getValue(),
                                       var5.player.getInventory().getItem((Integer)var21.getKey()).getCount()
                                    )
                                 );
                              }

                              if (!var4) {
                                 continue;
                              }
                           }

                           var26 = (var17.isEmpty() ? 1 : 0);
                           if (var4) {
                              break label95;
                           }

                           if (var26 != 0) {
                              this.K(var1, var3);
                              if (!var4) {
                                 if (var8 > 0) {
                                    this.C(new ItemStack(this.k(var1), var8), var8);
                                 }

                                 com.larpclient.loader.features.q3.g.F();
                              }

                              return true;
                           }
                           break;
                        }

                        var26 = var15;
                     }

                     int var20 = var26;
                     int var22 = var8;
                     ra.u(a(-17350, -9003), var17, () -> {
                        boolean var10000x = Mk;
                        this.K(var1, var3);
                        boolean var7x = var10000x;
                        iq var8x = this;
                        if (!var7x) {
                           this.R(var1, var3);
                           if (var22 > 0) {
                              this.C(new ItemStack(this.k(var1), var22), var22);
                           }

                           this.F(BlockPos.of(var1), true);
                           com.larpclient.loader.features.q3.g.F();
                           var8x = this;
                        }

                        var8x.Q(a(-17361, -5542), var1, var20, var14, var22);
                     }, () -> this.R());
                     return false;
                  }

                  var26 = 0;
               }

               return (var26 != 0);
            }
         }

         this.C(new ItemStack(this.k(var1), var3), var3);
      }

      return true;
   }

   private void C(ItemStack var1, int var2) {
      com.larpclient.loader.features.q3.iq.b var10 = null;
      boolean var3 = Mk;
      int var10000 = var2;
      if (!var3) {
         if (var2 <= 0) {
            return;
         }

         var10000 = (var1.isEmpty() ? 1 : 0);
      }

      if (var10000 == 0) {
         Inventory var4 = Minecraft.getInstance().player.getInventory();
         int var5 = -1;
         int var6 = 0;

         label121: {
            while (true) {
               label118:
               if (var6 < 36) {
                  if (var3) {
                     break;
                  }

                  if (!this.s$Z(var6)) {
                     ItemStack var7;
                     var7 = var4.getItem(var6);
                     com.larpclient.loader.features.q3.iq.b var8 = this.d.get(var6);
                     var10 = var8;
                     label112:
                     if (!var3) {
                        if (var8 != null) {
                           var10 = var8;
                           if (var3) {
                              break label112;
                           }

                           if (ItemStack.isSameItemSameComponents(var8.stack, var1)) {
                              var10 = var8;
                              if (var3) {
                                 break label112;
                              }

                              if (var8.expected + var2 <= var1.getMaxStackSize()) {
                                 var5 = var6;
                                 if (!var3) {
                                    break label118;
                                 }
                              }
                           }
                        }

                        var10 = var8;
                     }

                     label103:
                     if (var10 == null) {
                        ItemStack var11 = var7;
                        if (!var3) {
                           if (var7.isEmpty()) {
                              break label103;
                           }

                           var11 = var7;
                        }

                        if (!var3) {
                           if (!ItemStack.isSameItemSameComponents(var11, var1)) {
                              break label103;
                           }

                           var11 = var7;
                        }

                        var10000 = var11.getCount();
                        if (!var3) {
                           if (var10000 + var2 > var7.getMaxStackSize()) {
                              break label103;
                           }

                           var10000 = var6;
                        }

                        var5 = var10000;
                        if (!var3) {
                           break label118;
                        }
                     }
                  }

                  var6++;
                  if (!var3) {
                     continue;
                  }
               }

               var10000 = var5;
               if (var3) {
                  break label121;
               }

               if (var5 < 0) {
                  var5 = this.m$I();
               }
               break;
            }

            var10000 = var5;
         }

         if (!var3) {
            if (var10000 < 0) {
               return;
            }

            var10000 = (var4.getItem(var5).isEmpty() ? 1 : 0);
         }

         label75: {
            label136: {
               if (!var3) {
                  if (var10000 == 0) {
                     break label136;
                  }

                  var10000 = (this.d.containsKey(var5) ? 1 : 0);
               }

               if (var3) {
                  break label75;
               }

               if (var10000 == 0) {
                  var10000 = com.larpclient.loader.features.q3.g.y();
                  break label75;
               }
            }

            var10000 = -1;
         }

         var6 = var10000;
         this.x(var5, var1, 0, var2);
         var10000 = var6;
         if (!var3) {
            if (var6 < 0) {
               return;
            }

            var10000 = var6;
         }

         com.larpclient.loader.features.q3.g.h(var10000, var5);
      }
   }

   private void x(int var1, ItemStack var2, int var3, int var4) {
      com.larpclient.loader.features.q3.iq.b var10000 = null;
      boolean var5 = Mk;
      if (var4 > 0) {
         int var9;
         label27: {
            int var7;
            label26: {
               label31: {
                  com.larpclient.loader.features.q3.iq.b var6 = this.d.get(var1);
                  var7 = Minecraft.getInstance().player.getInventory().getItem(var1).getCount();
                  var10000 = var6;
                  if (!var5) {
                     if (var6 == null) {
                        break label31;
                     }

                     var10000 = var6;
                  }

                  if (var5) {
                     break label26;
                  }

                  if (ItemStack.isSameItemSameComponents(var10000.stack, var2)) {
                     var10000 = var6;
                     break label26;
                  }
               }

               var9 = (var7 ? 1 : 0);
               break label27;
            }

            var9 = Math.max(var10000.expected + var3, var7);
         }

         int var8 = var9;
         this.d.put(var1, new com.larpclient.loader.features.q3.iq.b(var2.copyWithCount(1), var8 + var4, Minecraft.getInstance().player.tickCount + 100));
         com.larpclient.loader.features.q3.g.P();
      }
   }

   public boolean b(int var1) {
      return this.d.containsKey(var1);
   }

   public ItemStack U(int var1, ItemStack var2) {
      boolean var10000 = Mk;
      com.larpclient.loader.features.q3.iq.b var4 = this.d.get(var1);
      boolean var3 = var10000;
      if (var4 != null) {
         ItemStack var5 = var2;
         if (!var3) {
            if (!var2.isEmpty()) {
               return var2;
            }

            var5 = ((com.larpclient.b_)null).P(var4.stack.copyWithCount(var4.expected));
         }

         return var5;
      } else {
         return var2;
      }
   }

   private com.larpclient.loader.features.q3.iq.d K(long var1, int var3) {
      Deque var15 = null;
      ItemStack var18 = null;
      int var10000 = (Mk ? 1 : 0);
      Deque var5 = this.K.get(var1);
      boolean var4 = (var10000 != 0);
      Deque var13 = var5;
      if (!var4) {
         if (var5 == null) {
            return null;
         }

         var13 = var5;
      }

      var10000 = (var13.isEmpty() ? 1 : 0);
      if (!var4) {
         if (var10000 != 0) {
            return null;
         }

         var10000 = var3;
      }

      if (!var4) {
         if (var10000 <= 0) {
            return null;
         }

         var10000 = var3;
      }

      int var6 = var10000;
      int var7 = -1;
      ItemStack var8 = ItemStack.EMPTY;

      while (true) {
         if (var6 > 0) {
            var15 = var5;
            if (var4 || var4) {
               break;
            }

            if (!var5.isEmpty()) {
               label133: {
                  com.larpclient.loader.features.q3.iq.d var9 = (com.larpclient.loader.features.q3.iq.d)var5.removeLast();
                  com.larpclient.loader.features.q3.iq.d var16 = var9;
                  if (!var4) {
                     if (var9 == null) {
                        break label133;
                     }

                     var16 = var9;
                  }

                  if (!var4) {
                     if (var16.stack == null) {
                        break label133;
                     }

                     var16 = var9;
                  }

                  var10000 = var16.stack.isEmpty();
                  if (!var4) {
                     if (var10000 != 0) {
                        break label133;
                     }

                     var10000 = var7;
                  }

                  if (!var4) {
                     if (var10000 < 0) {
                        var7 = var9.preferredSlot;
                     }

                     var10000 = (var8.isEmpty() ? 1 : 0);
                  }

                  if (!var4) {
                     if (var10000 != 0) {
                        var8 = var9.stack.copy();
                     }

                     var10000 = Math.min(var6, var9.stack.getCount());
                  }

                  int var10;
                  label100: {
                     var10 = var10000;
                     ItemStack var11 = this.B.get(var9.preferredSlot);
                     if (!var4) {
                        if (var11 != null) {
                           var18 = var11;
                           if (var4) {
                              break label100;
                           }

                           label93:
                           if (ItemStack.isSameItemSameComponents(var11, var9.stack) && !var4) {
                              if (var11.getCount() <= var10) {
                                 this.B.remove(var9.preferredSlot);
                                 if (!var4) {
                                    break label93;
                                 }
                              }

                              this.B.put(var9.preferredSlot, var11.copyWithCount(var11.getCount() - var10));
                           }
                        }

                        var6 -= var10;
                     }

                     var18 = var9.stack;
                  }

                  int var12 = var18.getCount() - var10;
                  if (var12 > 0) {
                     var5.addLast(new com.larpclient.loader.features.q3.iq.d(var9.preferredSlot, var9.stack.copyWithCount(var12)));
                  }
               }

               if (!var4) {
                  continue;
               }
            }
         }

         var15 = var5;
         break;
      }

      boolean var19 = var15.isEmpty();
      if (!var4) {
         if (var19) {
            this.K.remove(var1);
         }

         var19 = var8.isEmpty();
      }

      return var19 ? null : new com.larpclient.loader.features.q3.iq.d(var7, var8.copyWithCount(var3));
   }

   private boolean C(long var1, com.larpclient.loader.features.q3.iq.d var3, boolean var4) {
      boolean var13 = false;
      boolean var5 = Mk;
      com.larpclient.loader.features.q3.iq.d var10000 = var3;
      if (!var5) {
         if (var3 == null) {
            return false;
         }

         var10000 = var3;
      }

      boolean var11 = var10000.stack.isEmpty();
      if (var5) {
         return var11;
      }

      if (!var11) {
         Minecraft var6 = Minecraft.getInstance();
         if (var6.player == null) {
            return false;
         }

         int var7 = var3.preferredSlot;
         int var12 = var7;
         if (!var5) {
            if (var7 >= 0) {
               if (var5) {
                  return (var7 != 0);
               }

               if (var7 < var6.player.getInventory().getContainerSize()) {
                  byte var16 = (byte)(this.B.containsKey(var7) ? 1 : 0);
                  if (var5) {
                     return (var16 != 0);
                  }

                  if (var16 == 0) {
                     ItemStack var8;
                     label69: {
                        int var9;
                        label97: {
                           var8 = var6.player.getInventory().getItem(var7);
                           var9 = var3.stack.getCount();
                           var13 = var4;
                           if (!var5) {
                              if (var4 == false) {
                                 break label97;
                              }

                              var13 = var6.player.hasInfiniteMaterials();
                           }

                           if (var5) {
                              break label69;
                           }

                           if (var13 == false) {
                              var13 = (var9 - 1 != 0);
                              break label69;
                           }
                        }

                        var13 = var9;
                     }

                     int var10 = (var13 ? 1 : 0);
                     int var14 = var10;
                     if (!var5) {
                        if (var10 <= 0) {
                           return true;
                        }

                        var14 = var8.is(var3.stack.getItem());
                     }

                     if (!var5) {
                        label54:
                        if (var14 != 0) {
                           Object var15 = var8;
                           if (!var5) {
                              if (var8.getCount() < var10) {
                                 break label54;
                              }

                              this.B.put(var7, var8.copyWithCount(var10));
                              var15 = this.K.computeIfAbsent(var1, var0 -> new ArrayDeque<>());
                           }

                           ((Deque)var15).addFirst(new com.larpclient.loader.features.q3.iq.d(var7, var8.copyWithCount(var10)));
                           com.larpclient.loader.features.q3.g.F();
                           gw.a(
                              a(-17303, 27092),
                              a(-17347, -31691),
                              new Object[]{var1, var7, BuiltInRegistries.ITEM.getKey(var8.getItem()), var10, var8.getCount()}
                           );
                           return true;
                        }

                        var14 = 0;
                     }

                     return (var14 != 0);
                  }
               }
            }

            var12 = 0;
         }

         return (var12 != 0);
      } else {
         return false;
      }
   }

   private void E$V(BlockPos var1, Direction var2) {
      boolean var10000 = Mk;
      Minecraft var4 = Minecraft.getInstance();
      boolean var3 = var10000;
      Minecraft var13 = var4;
      if (!var3) {
         if (var4 == null) {
            return;
         }

         var13 = var4;
      }

      if (!var3) {
         if (var13.particleEngine == null) {
            return;
         }

         var13 = var4;
      }

      if (var13.level != null) {
         BlockPos var14 = var1;
         if (!var3) {
            if (var1 == null) {
               return;
            }

            var14 = var1;
         }

         double var5;
         double var7;
         double var9;
         label34: {
            var5 = var14.getX() + 0.5;
            var7 = var1.getY() + 0.55;
            var9 = var1.getZ() + 0.5;
            if (!var3) {
               if (var2 == null) {
                  break label34;
               }

               var5 += var2.getStepX() * 0.42;
               var7 += var2.getStepY() * 0.42;
            }

            var9 += var2.getStepZ() * 0.42;
         }

         BlockParticleOption var11 = new BlockParticleOption(ParticleTypes.BLOCK, Blocks.SPAWNER.defaultBlockState());
         int var12 = 0;

         while (var12 < 1) {
            var4.particleEngine
               .createParticle(
                  var11,
                  var5,
                  var7,
                  var9,
                  (var4.level.getRandom().nextDouble() - 0.5) * 0.14,
                  var4.level.getRandom().nextDouble() * 0.12 + 0.02,
                  (var4.level.getRandom().nextDouble() - 0.5) * 0.14
               );
            var12++;
            if (var3) {
               break;
            }
         }
      }
   }

   private void N(Minecraft var1, BlockPos var2, Direction var3, double var4) {
      boolean var6 = Mk;
      Minecraft var10000 = var1;
      if (!var6) {
         if (var1 == null) {
            return;
         }

         var10000 = var1;
      }

      if (!var6) {
         if (var10000.player == null) {
            return;
         }

         var10000 = var1;
      }

      if (var10000.levelRenderer != null && var2 != null) {
         int var7 = Mth.clamp((int)(var4 * 10.0), 0, 9);
         var1.level.destroyBlockProgress(var1.player.getId(), var2, var7);
         if (var4 <= 0.0) {
            return;
         }

         long var8 = var2.asLong();
         long var10 = var1.player.tickCount;
         long var12 = this.U.getOrDefault(var8, 0L);
         if (!var6) {
            if (var10 - var12 < 4L) {
               return;
            }

            this.U.put(var8, var10);
            this.E$V(var2, var3);
         }

         this.F(var2, false);
      }
   }

   private void k(BlockPos var1) {
      boolean var10000 = Mk;
      Minecraft var3 = Minecraft.getInstance();
      boolean var2 = var10000;
      Minecraft var4 = var3;
      if (!var2) {
         if (var3 == null) {
            return;
         }

         var4 = var3;
      }

      if (!var2) {
         if (var4.player == null) {
            return;
         }

         var4 = var3;
      }

      if (var4.levelRenderer != null && var1 != null) {
         var3.level.destroyBlockProgress(var3.player.getId(), var1, -1);
      }
   }

   private void c(Level var1, BlockPos var2) {
      boolean var10000 = Mk;
      Minecraft var4 = Minecraft.getInstance();
      boolean var3 = var10000;
      Minecraft var11 = var4;
      if (!var3) {
         if (var4 == null) {
            return;
         }

         var11 = var4;
      }

      if (var11.particleEngine != null) {
         BlockPos var12 = var2;
         if (!var3) {
            if (var2 == null) {
               return;
            }

            var12 = var2;
         }

         double var5 = var12.getX() + 0.5 + (var1.getRandom().nextDouble() - 0.5) * 0.45;
         double var7 = var2.getY() + 0.35 + var1.getRandom().nextDouble() * 0.45;
         double var9 = var2.getZ() + 0.5 + (var1.getRandom().nextDouble() - 0.5) * 0.45;
         ParticleEngine var13 = var4.particleEngine;
         if (!var3) {
            var4.particleEngine.createParticle(ParticleTypes.FLAME, var5, var7, var9, 0.0, 0.006, 0.0);
            if (var1.getRandom().nextInt(4) != 0) {
               return;
            }

            var13 = var4.particleEngine;
         }

         var13.createParticle(ParticleTypes.SMOKE, var5, var7 + 0.02, var9, 0.0, 0.004, 0.0);
      }
   }

   private void k(String var1) {
      boolean var10000 = Mk;
      Minecraft var3 = Minecraft.getInstance();
      boolean var2 = var10000;
      Minecraft var4 = var3;
      if (!var2) {
         if (var3 == null) {
            return;
         }

         var4 = var3;
      }

      if (var4.player != null) {
         String var5 = var1;
         if (!var2) {
            if (var1 == null) {
               return;
            }

            var5 = var1;
         }

         if (!var2) {
            if (var5.isBlank()) {
               return;
            }

            at.b(b(var1, 16711680), false);
            var5 = var1;
         }

         at.b(b(var5, 16711680), true);
      }
   }

   private void Q(String var1, Object... var2) {
      boolean var3 = Mk;
      String var10000 = a(-17360, -13930);
      if (!var3) {
         if (!Boolean.getBoolean(var10000)) {
            return;
         }

         var10000 = a(-17383, 26266);
      }

      gw.a(var10000, var1, var2);
   }

   private void i(String var1, long var2, String var4, Object... var5) {
      boolean var6 = Mk;
      if (Boolean.getBoolean(a(-17360, -13930))) {
         long var7 = System.currentTimeMillis();
         if (!var6) {
            if (var7 < this.t) {
               return;
            }

            this.t = var7 + var2;
            this.Q(var4, var5);
         }
      }
   }

   private static ItemStack G(ItemStack var0, Component var1, List<Component> var2) {
      boolean var3 = Mk;
      ItemStack var10000 = var0;
      if (!var3) {
         var0.set(DataComponents.CUSTOM_NAME, var1);
         var0.set(DataComponents.RARITY, Rarity.COMMON);
         if (var2 != null && !var3 && !var2.isEmpty()) {
            var0.set(DataComponents.LORE, new ItemLore(var2));
         }

         var10000 = var0;
      }

      return var10000;
   }

   private static Component M(String var0, ChatFormatting var1) {
      return s(I(var0), var1);
   }

   private static MutableComponent s(String var0, ChatFormatting var1) {
      return Component.literal(var0).setStyle(Style.EMPTY.applyFormat(var1).withItalic(false));
   }

   private static Component L(String var0, int var1) {
      return b(I(var0), var1);
   }

   private static MutableComponent b(String var0, int var1) {
      return Component.literal(var0).setStyle(Style.EMPTY.withColor(TextColor.fromRgb(var1)).withItalic(false));
   }

   private static String I(String var0) {
      String var5 = null;
      char var10000 = Mk;
      StringBuilder var2 = new StringBuilder();
      int var3 = 0;
      boolean var1 = (boolean)(var10000 != 0);

      while (true) {
         if (var3 < var0.length()) {
            var5 = var0;
            if (var1) {
               break;
            }

            label52: {
               char var4;
               var4 = var0.charAt(var3);
               var10000 = var4;
               label41:
               if (!var1) {
                  if (var4 >= 'A') {
                     var10000 = var4;
                     if (var1) {
                        break label41;
                     }

                     if (var4 <= 'Z') {
                        var2.append(a(-17381, 21261).charAt(var4 - 'A'));
                        if (!var1) {
                           break label52;
                        }
                     }
                  }

                  var10000 = var4;
               }

               label34: {
                  if (!var1) {
                     if (var10000 < 'a') {
                        break label34;
                     }

                     var10000 = var4;
                  }

                  if (var10000 <= 'z') {
                     var2.append(a(-17374, 17067).charAt(var4 - 'a'));
                     if (!var1) {
                        break label52;
                     }
                  }
               }

               var2.append(var4);
            }

            var3++;
            if (!var1) {
               continue;
            }
         }

         var5 = var2.toString();
         break;
      }

      return var5;
   }

   private static String T(double var0, int var2) {
      String var5 = null;
      boolean var10000 = Mk;
      String var4 = String.format(Locale.US, "%." + var2 + "f", var0);
      boolean var3 = var10000;

      String var10001;
      label39: {
         while (true) {
            if (var4.contains(".")) {
               var5 = var4;
               if (var3) {
                  break;
               }

               var10001 = "0";
               if (var3) {
                  break label39;
               }

               if (var4.endsWith("0")) {
                  var4 = var4.substring(0, var4.length() - 1);
                  if (!var3) {
                     continue;
                  }
               }
            }

            var5 = var4;
            break;
         }

         if (var3) {
            return var5;
         }

         var10001 = ".";
      }

      if (var5.endsWith(var10001)) {
         var4 = var4.substring(0, var4.length() - 1);
      }

      return var4;
   }

   private static Component V(String var0) {
      char var9 = 0;
      boolean var1 = Mk;
      String var10000 = var0;
      if (!var1) {
         if (var0 == null) {
            return Component.empty();
         }

         var10000 = var0;
      }

      if (!var10000.isEmpty()) {
         MutableComponent var2 = Component.empty();
         Style var3 = Style.EMPTY.withItalic(false);
         StringBuilder var4 = new StringBuilder();
         int var5 = 0;

         while (true) {
            if (var5 < var0.length()) {
               if (var1) {
                  break;
               }

               label104: {
                  char var6;
                  label126: {
                     var6 = var0.charAt(var5);
                     var9 = var6;
                     label102:
                     if (!var1) {
                        if (var6 != 167) {
                           var9 = var6;
                           if (var1) {
                              break label102;
                           }

                           if (var6 != '&') {
                              break label126;
                           }
                        }

                        var9 = var5 + 1;
                     }

                     if (!var1) {
                        if (var9 >= var0.length()) {
                           break label126;
                        }

                        var9 = var6;
                     }

                     label74:
                     if (!var1) {
                        int var10001;
                        label86: {
                           label85: {
                              if (var9 == 38) {
                                 var9 = var5;
                                 if (var1) {
                                    break label74;
                                 }

                                 if (var5 + 7 < var0.length()) {
                                    var10000 = var0;
                                    if (var1) {
                                       break label85;
                                    }

                                    if (var0.charAt(var5 + 1) == '#') {
                                       var10000 = var0;
                                       var10001 = var5 + 2;
                                       if (var1) {
                                          break label86;
                                       }

                                       Integer var7 = G(var0.substring(var10001, var5 + 8));
                                       if (var7 != null) {
                                          o(var2, var4, var3);
                                          var3 = var3.withColor(TextColor.fromRgb(var7)).withItalic(false);
                                          var5 += 7;
                                          if (!var1) {
                                             break label104;
                                          }
                                       }
                                    }
                                 }
                              }

                              var10000 = var0;
                           }

                           var10001 = var5 + 1;
                        }

                        var9 = var10000.charAt(var10001);
                     }

                     label123: {
                        ChatFormatting var8;
                        label69: {
                           label124: {
                              var8 = ChatFormatting.getByCode((char)var9);
                              if (!var1) {
                                 if (var8 == null) {
                                    break label126;
                                 }

                                 o(var2, var4, var3);
                                 if (var1) {
                                    break label124;
                                 }
                              }

                              if (var8 != ChatFormatting.RESET) {
                                 break label69;
                              }

                              var3 = Style.EMPTY.withItalic(false);
                           }

                           if (!var1) {
                              break label123;
                           }
                        }

                        if (a(-17359, -19325).indexOf(Character.toLowerCase(var0.charAt(var5 + 1))) >= 0) {
                           var3 = Style.EMPTY.applyFormat(var8).withItalic(false);
                           if (!var1) {
                              break label123;
                           }
                        }

                        var3 = var3.applyFormat(var8).withItalic(false);
                     }

                     var5++;
                     if (!var1) {
                        break label104;
                     }
                  }

                  var4.append(var6);
               }

               var5++;
               if (!var1) {
                  continue;
               }
            }

            o(var2, var4, var3);
            break;
         }

         return var2;
      } else {
         return Component.empty();
      }
   }

   private static void o(MutableComponent var0, StringBuilder var1, Style var2) {
      boolean var3 = Mk;
      StringBuilder var10000 = var1;
      if (!var3) {
         if (var1.length() == 0) {
            return;
         }

         var0.append(Component.literal(var1.toString()).setStyle(var2));
         var10000 = var1;
      }

      var10000.setLength(0);
   }

   private static Integer G(String var0) {
      try {
         return Integer.parseInt(var0, 16);
      } catch (NumberFormatException var2) {
         return null;
      }
   }

   private String Q(long var1) {
      boolean var10000 = Mk;
      long var4 = Math.max(1L, var1);
      boolean var3 = var10000;
      double var6 = var4 * 1000.0;
      double var8 = var6;
      if (!var3) {
         if (var6 >= 1.0E9) {
            return T(var6 / 1.0E9, 1) + "B";
         }

         var8 = var6;
      }

      if (!var3) {
         if (var8 >= 1000000.0) {
            return T(var6 / 1000000.0, 1) + "M";
         }

         var8 = var6;
      }

      if (!var3) {
         if (var8 >= 1000.0) {
            return T(var6 / 1000.0, 1) + "K";
         }

         var8 = var6;
      }

      return T(var8, 0);
   }

   private String t(long var1) {
      long var4 = Math.max(1L, var1);
      double var6 = var4 * 1000.0 + 75.0;
      boolean var3 = Mk;
      double var10000 = var6;
      double var10001 = 1.0E9;
      if (!var3) {
         if (var6 >= 1.0E9) {
            return T(var6 / 1.0E9, 1) + "B";
         }

         var10000 = var6;
         var10001 = 1000000.0;
      }

      if (!var3) {
         if (var10000 >= var10001) {
            return T(var6 / 1000000.0, 1) + "M";
         }

         var10000 = var6;
         if (var3) {
            return T(var6, 0);
         }

         var10001 = 1000.0;
      }

      return var10000 >= var10001 ? T(var6 / 1000.0, 1) + "K" : T(var6, 0);
   }

   private boolean Y(ItemStack var1) {
      boolean var2 = Mk;
      ItemStack var10000 = var1;
      if (!var2) {
         if (var1 == null) {
            return false;
         }

         var10000 = var1;
      }

      if (!var2) {
         if (var10000.isEmpty()) {
            return false;
         }

         var10000 = var1;
      }

      Item var4 = var10000.getItem();
      boolean var5 = var4 instanceof BlockItem;
      if (!var2) {
         if (var5) {
            BlockItem var3 = (BlockItem)var4;
            boolean var6 = var3.getBlock() instanceof ShulkerBoxBlock;
            if (var2) {
               return var6;
            }

            if (var6) {
               return true;
            }
         }

         var5 = false;
      }

      return var5;
   }

   private long R(ItemStack var1) {
      boolean var2 = Mk;
      ItemStack var10000 = var1;
      if (!var2) {
         if (var1 == null) {
            return 0L;
         }

         var10000 = var1;
      }

      if (!var10000.isEmpty()) {
         long var3 = 0L;
         ItemContainerContents var5 = (ItemContainerContents)var1.get(DataComponents.CONTAINER);
         ItemContainerContents var8 = var5;
         if (!var2) {
            if (var5 == null) {
               return var3;
            }

            var8 = var5;
         }

         for (ItemStack var7 : var8.nonEmptyItemCopyStream().toList()) {
            label58: {
               var10000 = var7;
               if (!var2) {
                  if (var7 == null) {
                     break label58;
                  }

                  var10000 = var7;
               }

               boolean var10 = var10000.isEmpty();
               if (!var2) {
                  if (var10) {
                     break label58;
                  }

                  var10 = this.p(var7);
               }

               if (var10) {
                  var3 += var7.getCount();
               }
            }

            if (var2) {
               break;
            }
         }

         return var3;
      } else {
         return 0L;
      }
   }

   private int c(CompoundTag var1) {
      boolean var2 = Mk;
      CompoundTag var10000 = var1;
      if (!var2) {
         if (var1 == null) {
            return 0;
         }

         var10000 = var1;
      }

      if (!var2) {
         if (var10000.contains(a(-17304, -4344))) {
            return Math.max(0, var1.getIntOr(a(-17297, -22592), 0));
         }

         var10000 = var1;
      }

      byte var3 = (byte)(var10000.contains(a(-17348, 7815)) ? 1 : 0);
      if (!var2) {
         var3 = (byte)(var3 != 0 ? Math.max(0, var1.getIntOr(a(-17286, -12545), 0)) : 0);
      }

      return var3;
   }

   private boolean z(int var1) {
      boolean var10000 = Mk;
      Minecraft var3 = Minecraft.getInstance();
      boolean var2 = var10000;
      Minecraft var4 = var3;
      if (!var2) {
         if (var3 == null) {
            return false;
         }

         var4 = var3;
      }

      if (var2) {
         return gk.A(var4.getWindow(), var1);
      } else {
         return var4.getWindow() != null ? gk.A(var3.getWindow(), var1) : false;
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   public static class b { public b(Object... args) {} 
    public static byte stack = 0;

    public static int expected = 0;
}

   public static class c { public c(Object... args) {} 
    public static int untilMs = 0;

    public static double pos = 0;
}

   public static class d { public d(Object... args) {} 
    public static net.minecraft.world.item.ItemStack preferredSlot = null;

    public static int stack = 0;
}

   public static class f { public f(Object... args) {} 
    public static int x = 0;

    public static int h = 0;
}

   public static class o { public o(Object... args) {} 
    public static int stackCount = 0;

    public static byte createdAtMs = 0;
}

   public static class p { public p(Object... args) {} 
    public static <T> T event(Object... args) { return null; }

    public static <T> T volume(Object... args) { return null; }

    public static float pitch(Object... args) { return 0; }
}

   public static class u { public u(Object... args) {} 
    public static <T> T toJson(Object... args) { return null; }

    public static net.minecraft.core.BlockPos pos = null;

    public static java.util.Iterator backing = null;

    public static int count = 0;
}
}
