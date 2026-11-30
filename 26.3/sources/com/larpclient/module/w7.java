package com.larpclient.module;

import com.larpclient.gb;
import com.larpclient.gw;
import com.larpclient.h4;
import com.larpclient.pv;
import com.larpclient.q6;
import com.larpclient.rm;
import com.larpclient.loader.ft;
import com.larpclient.loader.features.q8.ji;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.Map.Entry;
import java.util.function.Supplier;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientChunkEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientChunkEvents.Load;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientChunkEvents.Unload;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderEvents;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderEvents.BeforeGizmos;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.EmptyBlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.HitResult.Type;

public final class w7 extends Module {
   public static final int i = 48;
   public static  int[] X;
   private static  boolean P;
   private static Supplier<ft> f;
   private static Supplier<ft> F;
   private static Map<Block, Integer> A;
   private static  List<String> y;
   private static volatile w7 x;
   private final List<vp> v = new ArrayList<>();
   private final com.larpclient.module.z V = this.addSetting(new com.larpclient.module.z(b(20238, 20957), b(20247, -7847), 96.0, 16.0, 256.0, 8.0));
   private final com.larpclient.module.z Y = this.addSetting(new com.larpclient.module.z(b(20226, -23194), b(20241, -8626), 1024.0, 64.0, 4096.0, 64.0));
   private final i U;
   private final com.larpclient.module.q o;
   private final com.larpclient.module.q T;
   private final com.larpclient.module.z E;
   private final com.larpclient.module.z l;
   private final com.larpclient.module.z u;
   private final com.larpclient.module.q a;
   private final com.larpclient.module.q j;
   private final com.larpclient.module.q Q;
   private final i z;
   private final com.larpclient.module.z S;
   private final com.larpclient.module.z I;
   private final q6 H;
   private final ft q;
   private final w7.z d;
   private Map<String, Integer> g;
   private Map<Block, Integer> h;
   private long B;
   private static boolean n;
   private static  String[] b;
   private static  String[] c;

   private static void B(int var0, Block... var1) {
      for (Block var5 : var1) {
         A.put(var5, var0);
      }
   }

   public w7() {
      com.larpclient.module.w7 var9 = null;
      java.util.Iterator var10 = null;
      super(b(20253, -11468), b(20286, 16988), Category.RENDER, -1);
      boolean var10000 = wm.h;
      this.U = this.addSetting(new i(b(20235, 16299), b(20287, 1856), b(20227, 512), b(20284, 4777), b(20251, -5151), b(20229, 8166), b(20262, -27786)));
      this.o = this.addSetting(new com.larpclient.module.q(b(20246, 13865), b(20239, -25290), true));
      this.T = this.addSetting(new com.larpclient.module.q(b(20277, -11510), b(20233, -15941), true));
      this.E = this.addSetting(new com.larpclient.module.z(b(20259, 4201), b(20274, -22884), 64.0, 16.0, 256.0, 8.0));
      this.l = this.addSetting(new com.larpclient.module.z(b(20230, -28180), b(20272, -16882), 32.0, 1.0, 128.0, 1.0));
      this.u = this.addSetting(new com.larpclient.module.z(b(20263, 4344), b(20283, -7138), 1.0, 0.5, 2.0, 0.1));
      this.a = this.addSetting(new com.larpclient.module.q(b(20264, -27528), b(20254, 26461), true));
      this.j = this.addSetting(new com.larpclient.module.q(b(20255, 14369), b(20269, -20044), true));
      this.Q = this.addSetting(new com.larpclient.module.q(b(20271, 13308), b(20276, 25141), false));
      boolean var1 = var10000;
      this.z = this.addSetting(new i(b(20225, -2149), b(20275, 15648), b(20232, -13345), b(20258, -20563), b(20261, 23394)));
      this.S = this.addSetting(new com.larpclient.module.z(b(20281, -6740), b(20249, 13622), 96.0, 16.0, 256.0, 8.0));
      this.I = this.addSetting(new com.larpclient.module.z(b(20228, 16833), b(20224, -5242), 16.0, 1.0, 128.0, 1.0));
      w7 var2 = this;
      this.H = new q6(var1x -> var2.addSetting(var1x));
      this.q = P ? null : new ji();
      this.d = new w7.z();
      int var4 = 0;

      while (true) {
         if (var4 < 48) {
            var9 = this;
            if (var1) {
               break;
            }

            vp var3 = this.addSetting(new vp(H(var4), b(20244, -22001), var4 < y.size() ? y.get(var4) : ""));
            var3.N(() -> false);
            var3.h(var1x -> this.T());
            this.v.add(var3);
            var4++;
            if (!var1) {
               continue;
            }
         }

         var9 = this;
         break;
      }

      Iterator var5 = List.of(var9.E, this.l, this.u, this.a, this.j).iterator();

      while (true) {
         if (var5.hasNext()) {
            var10 = var5;
            if (var1) {
               break;
            }

            p var7 = (p)var5.next();
            var7.N(this.T::getValue);
            if (!var1) {
               continue;
            }
         }

         var10 = List.of(this.z, this.S, this.I).iterator();
         break;
      }

      Iterator var6 = var10;

      label71: {
         while (true) {
            if (var6.hasNext()) {
               p var8 = (p)var6.next();
               var8.N(this.Q::getValue);
               if (var1) {
                  break;
               }

               if (!var1) {
                  continue;
               }
            }

            this.H.k(() -> {
               boolean var1x = wm.h;
               boolean var10000x = this.o.getValue();
               if (!var1x) {
                  var10000x = !var10000x;
               }

               return var10000x;
            }, () -> true, () -> true, () -> this.U.b(b(20284, 4777)));
            LevelRenderEvents.BEFORE_GIZMOS.register((BeforeGizmos)var1x -> this.F());
            ClientChunkEvents.CHUNK_LOAD.register((Load)(var1x, var2x) -> {
               boolean var3x = wm.h;
               w7 var10000x = this;
               if (!var3x) {
                  if (!this.isRuntimeActive()) {
                     return;
                  }

                  var10000x = this;
               }

               ft var4x = var10000x.B();
               ft var5x = var4x;
               if (!var3x) {
                  if (var4x == null) {
                     return;
                  }

                  var5x = var4x;
               }

               var5x.chunkLoaded(var1x, var2x);
            });
            ClientChunkEvents.CHUNK_UNLOAD.register((Unload)(var1x, var2x) -> {
               boolean var10000x = wm.h;
               ft var4x = this.B();
               boolean var3x = var10000x;
               ft var5x = var4x;
               if (!var3x) {
                  if (var4x == null) {
                     return;
                  }

                  var5x = var4x;
               }

               var5x.chunkUnloaded(var1x, var2x, this.isInGame());
            });
            if (var1) {
               break label71;
            }

            x = this;
            break;
         }

         if (n) {
            return;
         }

         n = true;
      }

      HudElementRegistry.addLast(Identifier.fromNamespaceAndPath(b(20256, -4968), b(20236, 10)), (var0, var1x) -> {
         w7 var3x = x;
         boolean var2x = wm.h;
         w7 var10000x = var3x;
         if (!var2x) {
            if (var3x == null) {
               return;
            }

            var10000x = var3x;
         }

         var10000x.o(var0, var1x);
      });
   }

   public static String H(int var0) {
      return "Block " + (var0 + 1);
   }

   @Override
   public Set<y> getNetworkImpacts() {
      return Set.of(com.larpclient.module.y.Z);
   }

   @Override
   public void onEnable() {
      boolean var1 = wm.h;
      ft var2 = this.B();
      if (!var1) {
         if (var2 != null) {
            var2.start(getMc().level);
         }

         gw.C(b(20250, 8227), b(20231, 6983), this.l().size(), this.V.getValue().intValue());
      }
   }

   @Override
   public void onDisable() {
      boolean var10000 = wm.h;
      ft var2 = this.B();
      boolean var1 = var10000;
      ft var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.stop();
   }

   @Override
   public void onTick() {
      boolean var1 = wm.h;
      w7 var10000 = this;
      if (!var1) {
         if (!this.isInGame()) {
            return;
         }

         var10000 = this;
      }

      ft var2 = var10000.n();
      ft var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.tick(this.d);
   }

   @com.larp.l
   private void F() {
      boolean var1 = wm.h;
      w7 var10000 = this;
      if (!var1) {
         if (!this.isRuntimeActive()) {
            return;
         }

         var10000 = this;
      }

      if (!var1) {
         if (!var10000.isInGame()) {
            return;
         }

         var10000 = this;
      }

      ft var2 = var10000.n();
      ft var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      if (!var1) {
         if (!var3.scanned(mc.level)) {
            return;
         }

         var3 = var2;
      }

      var3.draw(this.d);
   }

   private void o(GuiGraphicsExtractor var1, DeltaTracker var2) {
      boolean var3 = wm.h;
      w7 var10000 = this;
      if (!var3) {
         if (!this.T.getValue()) {
            return;
         }

         var10000 = this;
      }

      if (!var3) {
         if (!var10000.isRuntimeActive()) {
            return;
         }

         var10000 = this;
      }

      if (!var3) {
         if (!var10000.isInGame()) {
            return;
         }

         var10000 = this;
      }

      ft var4 = var10000.n();
      ft var6 = var4;
      if (!var3) {
         if (var4 == null) {
            return;
         }

         var6 = var4;
      }

      boolean var7 = var6.scanned(mc.level);
      if (!var3) {
         if (!var7) {
            return;
         }

         var7 = mc.gameRenderer.gameRenderState().guiRenderState.isHudHidden;
      }

      if (!var7) {
         var1 = h4.Q(var1, true, false);
         if (!var3) {
            if (var1 == null) {
               return;
            }

            var4.renderLabels(this.d, var1);
         }
      }
   }

   public static void I(ClientLevel var0, BlockPos var1, BlockState var2) {
      w7 var4 = x;
      boolean var3 = wm.h;
      w7 var10000 = var4;
      if (!var3) {
         if (var4 == null) {
            return;
         }

         var10000 = var4;
      }

      boolean var6 = var10000.isRuntimeActive();
      if (!var3) {
         if (!var6) {
            return;
         }

         var6 = getMc().isSameThread();
      }

      if (var6) {
         ft var5 = var4.B();
         ft var7 = var5;
         if (!var3) {
            if (var5 == null) {
               return;
            }

            var7 = var5;
         }

         var7.blockUpdate(var0, var1, var2);
      }
   }

   @Override
   public String getStatus() {
      boolean var1 = wm.h;
      w7 var10000 = this;
      if (!var1) {
         if (this.l().isEmpty()) {
            return b(20282, 30279);
         }

         var10000 = this;
      }

      ft var2 = var10000.B();
      if (var2 != null) {
         int var3 = (this.isRuntimeActive() ? 1 : 0);
         if (!var1) {
            if (var3 == 0) {
               return this.l().size() + " types";
            }

            var3 = var2.found();
         }

         return var3 + (var2.complete() ? b(20265, 20699) : b(20279, -29142));
      } else {
         return this.l().size() + " types";
      }
   }

   private void T() {
      this.g = null;
      this.h = null;
      this.B++;
   }

   public Map<String, Integer> y() {
      boolean var1 = wm.h;
      w7 var10000 = this;
      if (!var1) {
         label19:
         if (this.g == null) {
            LinkedHashMap var2 = new LinkedHashMap();

            for (vp var4 : this.v) {
               if (var1) {
                  break label19;
               }

               Entry var5 = E(var4.getValue());
               if (!var1 && var5 != null) {
                  var2.putIfAbsent((String)var5.getKey(), (Integer)var5.getValue());
               }

               if (var1) {
                  break;
               }
            }

            this.g = Collections.unmodifiableMap(var2);
         }

         var10000 = this;
      }

      return var10000.g;
   }

   public Map<Block, Integer> l() {

      boolean var1 = wm.h;
      w7 var10000 = this;
      if (!var1) {
         if (this.h == null) {
            LinkedHashMap var2 = new LinkedHashMap();
            this.y().forEach((var1x, var2x) -> {
               boolean var10000x = wm.h;
               Block var4 = B(var1x);
               boolean var3 = var10000x;
               Block var5 = var4;
               if (!var3) {
                  if (var4 == null) {
                     return;
                  }

                  var5 = var4;
               }

               if (!var5.defaultBlockState().isAir()) {
                  int var6;
                  label19: {
                     Integer var10002 = var2x;
                     if (!var3) {
                        if (var2x == 0) {
                           var6 = r(var4);
                           break label19;
                        }

                        var10002 = var2x;
                     }

                     var6 = var10002;
                  }

                  var2.putIfAbsent(var4, var6);
               }
            });
            this.h = Collections.unmodifiableMap(var2);
         }

         var10000 = this;
      }

      return var10000.h;
   }

   public void A(Map<String, Integer> var1) {
      boolean var2 = wm.h;
      if (var1.size() > 48) {
         throw new IllegalArgumentException(b(20267, 10879));
      }

      ArrayList var3 = new ArrayList();
      var1.forEach((var1x, var2x) -> {
         boolean var3x = wm.h;
         boolean var10000 = C(var1x);
         if (!var3x) {
            if (!var10000) {
               throw new IllegalArgumentException("Invalid block ID: " + var1x);
            }

            var3.add(f(var1x, var2x));
         }
      });
      int var4 = 0;

      while (true) {
         if (var4 < this.v.size()) {
            if (var2) {
               break;
            }

            String var5 = var4 < var3.size() ? (String)var3.get(var4) : "";
            if (!var2) {
               if (!this.v.get(var4).getValue().equals(var5)) {
                  this.v.get(var4).I(var5);
               }

               var4++;
            }

            if (!var2) {
               continue;
            }
         }

         rm.L();
         gw.a(b(20285, 24384), b(20266, 5212), var1.size());
         break;
      }
   }

   public String G() {
      boolean var1 = wm.h;
      if (this.isInGame()) {
         HitResult var3 = mc.hitResult;
         HitResult var10000 = var3;
         if (!var1) {
            if (!(var3 instanceof BlockHitResult)) {
               return b(20248, -22346);
            }

            var10000 = var3;
         }

         BlockHitResult var2 = (BlockHitResult)var10000;
         if (var2.getType() == Type.BLOCK) {
            Block var6 = mc.level.getBlockState(var2.getBlockPos()).getBlock();
            String var4 = BuiltInRegistries.BLOCK.getKey(var6).toString();
            LinkedHashMap var5 = new LinkedHashMap<>(this.y());
            LinkedHashMap var7 = var5;
            if (!var1) {
               if (var5.containsKey(var4)) {
                  return var6.getName().getString() + " is already selected.";
               }

               var7 = var5;
            }

            if (!var1) {
               if (var7.size() >= 48) {
                  return b(20260, 5070);
               }

               var5.put(var4, 0);
            }

            this.A(var5);
            return var6.getName().getString() + " added.";
         }
      }

      return b(20248, -22346);
   }

   public String g() {
      int var10000 = (wm.h ? 1 : 0);
      Map var2 = this.y();
      boolean var1 = (boolean)(var10000 != 0);
      if (var2.isEmpty()) {
         return b(20278, -32623);
      }

      ArrayList var3 = new ArrayList();
      int var4 = 0;

      for (String var6 : var2.keySet()) {
         label70: {
            Block var7;
            label61: {
               var7 = B(var6);
               if (!var1) {
                  if (var7 != null) {
                     break label61;
                  }

                  var4++;
               }

               if (!var1) {
                  break label70;
               }
            }

            ArrayList var9 = var3;
            if (!var1) {
               if (var3.size() >= 4) {
                  break label70;
               }

               var9 = var3;
            }

            var9.add(var7.getName().getString());
         }

         if (var1) {
            break;
         }
      }

      String var11;
      String var10001;
      String var10002;
      label44: {
         int var8 = var2.size() - var4 - var3.size();
         var10000 = var2.size();
         var10001 = var2.size() == 1 ? b(20273, -6853) : b(20234, 25950);
         var10002 = String.join(b(20268, -26595), var3);
         int var10003 = var8;
         if (!var1) {
            if (var8 <= 0) {
               var11 = "";
               break label44;
            }

            var10003 = var8;
         }

         var11 = " and " + var10003 + " more";
      }

      int var10004 = var4;
      if (!var1) {
         if (var4 <= 0) {
            return var10000 + var10001 + var10002 + var11 + "";
         }

         var10004 = var4;
      }

      return var10000 + var10001 + var10002 + var11 + ". " + var10004 + " unavailable in this game";
   }

   public void K(Screen var1) {
      getMc().gui.setScreen(new pv(var1, this));
   }

   public static boolean C(String var0) {
      boolean var1 = wm.h;
      String var10000 = var0;
      if (!var1) {
         if (var0 == null) {
            return false;
         }

         var10000 = var0;
      }

      if (!var1) {
         if (var10000.length() > 120) {
            return false;
         }

         var10000 = var0;
      }

      boolean var2 = var10000.matches(b(20242, 6407));
      return var1 ? var2 : var2;
   }

   public static Entry<String, Integer> E(String var0) {
      boolean var1 = wm.h;
      String var10000 = var0;
      if (!var1) {
         if (var0 == null) {
            return null;
         }

         var10000 = var0;
      }

      if (!var1) {
         if (var10000.isBlank()) {
            return null;
         }

         var10000 = var0.strip();
      }

      String var2 = var10000;
      int var3 = var2.indexOf(35);
      String var4 = var3 < 0 ? var2 : var2.substring(0, var3);
      byte var7 = (byte)(C(var4) ? 1 : 0);
      if (!var1) {
         if (var7 == 0) {
            return null;
         }

         var7 = 0;
      }

      int var5 = var7;
      if (var3 >= 0) {
         String var6 = var2.substring(var3 + 1);
         var10000 = var6;
         if (!var1) {
            if (!var6.matches(b(20243, 15831))) {
               return null;
            }

            var10000 = var6;
         }

         var5 = Integer.parseInt(var10000, 16);
      }

      return Map.entry(var4, var5);
   }

   public static String f(String var0, int var1) {
      return var1 == 0 ? var0 : var0 + "#" + String.format(Locale.ROOT, b(20270, -31422), var1 & 16777215);
   }

   public static Block B(String var0) {
      boolean var10000 = wm.h;
      Identifier var2 = Identifier.tryParse(var0);
      boolean var1 = var10000;
      Object var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return null;
         }

         var3 = BuiltInRegistries.BLOCK.getOptional(var2).orElse(null);
      }

      return (Block)var3;
   }

   public static int r(Block var0) {
      float var16 = 0;
      float var18 = 0;
      int var10000 = (wm.h ? 1 : 0);
      Integer var2 = A.get(var0);
      boolean var1 = (boolean)(var10000 != 0);
      Integer var13 = var2;
      if (!var1) {
         if (var2 == null) {
            int var3;
            try {
               var3 = var0.defaultBlockState().getMapColor(EmptyBlockGetter.INSTANCE, BlockPos.ZERO).col;
            } catch (RuntimeException var12) {
               var3 = 0;
            }

            var10000 = var3;
            if (!var1) {
               if (var3 == 0) {
                  return 12485631;
               }

               var10000 = var3 >> 16 & 0xFF;
            }

            float var7;
            float var9;
            label70: {
               float var4 = var10000 / 255.0F;
               float var5 = (var3 >> 8 & 0xFF) / 255.0F;
               float var6 = (var3 & 0xFF) / 255.0F;
               var7 = Math.max(var4, Math.max(var5, var6));
               float var8 = Math.min(var4, Math.min(var5, var6));
               var9 = var7 - var8;
               float var15 = var9;
               if (!var1) {
                  if (var9 == 0.0F) {
                     var16 = 0.0F;
                     break label70;
                  }

                  var15 = var7;
               }

               label71: {
                  float var10001 = var4;
                  if (!var1) {
                     if (var15 == var4) {
                        var16 = ((var5 - var6) / var9 % 6.0F + 6.0F) % 6.0F / 6.0F;
                        break label70;
                     }

                     var15 = var7;
                     if (var1) {
                        break label71;
                     }

                     var10001 = var5;
                  }

                  if (var15 == var10001) {
                     var16 = ((var6 - var4) / var9 + 2.0F) / 6.0F;
                     break label70;
                  }

                  var15 = (var4 - var5) / var9 + 4.0F;
               }

               var16 = var15 / 6.0F;
            }

            float var10;
            label45: {
               var10 = var16;
               float var17 = var7;
               if (!var1) {
                  if (var7 == 0.0F) {
                     var18 = 0.0F;
                     break label45;
                  }

                  var17 = var9;
               }

               var18 = var17 / var7;
            }

            float var11 = var18;
            return gb.C(var10, Math.min(1.0F, var11 * 1.15F), Math.max(0.78F, var7)) & 16777215;
         }

         var13 = var2;
      }

      return var13;
   }

   public List<p<?>> D() {
      return List.of(this.V, this.U, this.o);
   }

   public List<p<?>> I() {
      return List.of(this.T, this.E, this.l, this.u, this.a, this.j);
   }

   public List<p<?>> W() {
      return List.of(this.Q, this.z, this.S, this.I);
   }

   public List<p<?>> i() {
      ArrayList var1 = new ArrayList<>(this.H.l());
      var1.addAll(this.H.f());
      var1.addAll(this.H.P());
      return List.copyOf(var1);
   }

   public List<p<?>> j() {
      return List.of(this.Y);
   }

   public List<p<?>> l$Listp() {
      return List.copyOf(this.v);
   }

   private ft n() {
      boolean var1 = wm.h;
      ft var2;
      if (P) {
         var2 = f;
         if (!var1) {
            if (f == null) {
               return null;
            }

            var2 = f.get();
         }

         var2 = var2;
      } else {
         var2 = this.q;
      }

      return var2;
   }

   private ft B() {
      boolean var1 = wm.h;
      ft var2;
      if (P) {
         var2 = F;
         if (!var1) {
            if (F == null) {
               return null;
            }

            var2 = F.get();
         }

         var2 = var2;
      } else {
         var2 = this.q;
      }

      return var2;
   }

   public static void b(Supplier<ft> var0, Supplier<ft> var1) {
      if (!P) {
         throw new IllegalStateException(b(20280, 3007));
      }

      f = Objects.requireNonNull(var0);
      F = Objects.requireNonNull(var1);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }

   private final class z implements ft.v {
      @Override
      public Map<Block, Integer> targets() {
         return w7.this.l();
      }

      @Override
      public long selectionRevision() {
         return w7.this.B;
      }

      @Override
      public double range() {
         return w7.this.V.getValue();
      }

      @Override
      public int maxBlocks() {
         return w7.this.Y.getValue().intValue();
      }

      @Override
      public String mode() {
         return w7.this.U.getValue();
      }

      @Override
      public boolean blockColors() {
         return w7.this.o.getValue();
      }

      @Override
      public boolean labels() {
         return w7.this.T.getValue();
      }

      @Override
      public double labelRange() {
         return w7.this.E.getValue();
      }

      @Override
      public int labelLimit() {
         return w7.this.l.getValue().intValue();
      }

      @Override
      public float labelScale() {
         return w7.this.u.getValue().floatValue();
      }

      @Override
      public boolean labelIcons() {
         return w7.this.a.getValue();
      }

      @Override
      public boolean labelOverlap() {
         return w7.this.j.getValue();
      }

      @Override
      public boolean tracers() {
         return w7.this.Q.getValue();
      }

      @Override
      public String tracerOrigin() {
         return w7.this.z.getValue();
      }

      @Override
      public double tracerRange() {
         return w7.this.S.getValue();
      }

      @Override
      public int tracerLimit() {
         return w7.this.I.getValue().intValue();
      }

      @Override
      public q6 style() {
         return w7.this.H;
      }
   }
}
