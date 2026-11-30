package com.larpclient;

import com.larpclient.module.Module;
import com.larpclient.module.wx;
import com.mojang.blaze3d.vertex.PoseStack;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Map.Entry;
import java.util.function.Consumer;
import net.fabricmc.fabric.api.client.rendering.v1.RenderStateDataKey;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelExtractionContext;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.state.level.LevelRenderState;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.Shapes;

public final class bd implements hy {
   private static  ms u;
   private static  as o;
   private static Map<bd.y, List<bd.x>> T;
   private static  ae.p x;
   private static  ae.p S;
   private static final double V = 0.53;
   private static final float h = 2.0F;
   private static final float H = 0.5F;
   private static final double M = 4.0;
   private static final int K = 12;
   private static final double A = 0.5;
   private static final int b = 40;
   private static final double d = 0.25;
   private static final double c = 0.8;
   private static final double p = 1.4;
   private static final double P = 0.35;
   private final Module J;
   private final com.larpclient.module.q X;
   private final com.larpclient.module.q G;
   private final com.larpclient.module.z v;
   private final pr C;
   private List<BlockPos> z;
   private Object y;
   private Object e;
   private int m;
   private final com.larpclient.module.i E;
   private final com.larpclient.module.i q;
   private final com.larpclient.module.i s;
   private final com.larpclient.module.f R;
   private final com.larpclient.module.z Y;
   private final com.larpclient.module.z W;
   private final com.larpclient.module.q Q;
   private final com.larpclient.module.z O;
   private final com.larpclient.module.z g;
   private final com.larpclient.module.z n;
   private final com.larpclient.module.z j;
   private final List<com.larpclient.module.p<?>> U;
   private final pr i;
   private final double L;
   private final RenderStateDataKey<bd.b> a;
   private String r;
   private List<BlockPos> F;
   private Object N;
   private Object Z;
   private Object I;
   private Object f;
   private int l;
   private int t;
   private Vec3 w;
   private static  Comparator<bd.x> B;
   private static  String[] D;
   private static  String[] ab;

   public static bd k(Module var0) {
      int var1 = pr.v;
      Module var10000 = var0;
      if (var1 == 0) {
         if (var0 instanceof bd.k var5) {
            return var5.placementHighlight();
         }

         var10000 = var0;
      }

      if (var1 == 0) {
         if (!(var10000 instanceof hy.v)) {
            return null;
         }

         var10000 = var0;
      }

      hy.v var3 = (hy.v)var10000;
      hy var4 = var3.placementPreview();
      if (var1 != 0) {
         return (bd)var4;
      } else {
         return var4 instanceof bd ? (bd)var4 : null;
      }
   }

   public bd(Module var1, Consumer<com.larpclient.module.p<?>> var2) {
      this(var1, var2, -1.0, -1.0, false);
   }

   public bd(Module var1, Consumer<com.larpclient.module.p<?>> var2, double var3, double var5) {
      this(var1, var2, var3, var5, false);
   }

   public bd(Module var1, Consumer<com.larpclient.module.p<?>> var2, double var3, double var5, boolean var7) {
      this(var1, var2, var3, var5, var7, false);
   }

   public static bd m(Module var0, Consumer<com.larpclient.module.p<?>> var1, double var2, double var4) {
      return new bd(var0, var1, var2, var4, false, true);
   }

   private bd(Module var1, Consumer<com.larpclient.module.p<?>> var2, double var3, double var5, boolean var7, boolean var8) {

      ArrayList var15 = null;
      bd var18 = null;
      bd var19 = null;
      String var22 = null;
      int var10000 = pr.v;
      super();
      int var9 = var10000;
      bd var13 = this;
      com.larpclient.module.q var10001 = new com.larpclient.module.q("Highlight", "Show the next placement with a soft block outline", true);
      if (var9 == 0) {
         this.X = var10001;
         this.z = List.of();
         this.s = new com.larpclient.module.i("Highlight Color Mode", "Follow your theme or choose a custom color", "Theme", "Theme", "Custom");
         this.R = new com.larpclient.module.f("Highlight Color", "Custom placement highlight color", mk.W);
         this.Y = t("Highlight Opacity", "Box visibility; Galaxy boxes stay see-through", 0.85, 0.1, 1.0, 0.05);
         this.W = new com.larpclient.module.z("Highlight Thickness", "Outline width in blocks", 0.015, 0.005, 0.04, 0.005) {
            private static  String d;

            @Override
            public String getValueAsString() {
               return String.format(Locale.ROOT, d, this.getValue());
            }

            // $VF: Irreducible bytecode was duplicated to produce valid code
            static { /* Obfuscated string initialization removed. */ }
         };
         this.Q = new com.larpclient.module.q("Highlight Fill", "Subtle tint inside the placement box", true);
         this.O = t("Highlight Fill Opacity", "Keep the scene visible through the fill", 0.08, 0.01, 0.3, 0.01);
         this.g = t("Highlight Glow", "Soft edge halo and shared quality-controlled bloom", 0.65, 0.0, 1.5, 0.05);
         this.F = List.of();
         this.t = -1;
         this.J = var1;
         var13 = this;
         var10001 = var8 ? new com.larpclient.module.q("Highlight Cage", "Show every remaining trap block faintly around the next one", true) : null;
      }

      var13.G = var10001;
      this.v = var8 ? t("Highlight Cage Opacity", "Visibility of the remaining trap blocks", 0.3, 0.05, 0.8, 0.05) : null;
      this.C = var8 ? new pr(40) : null;
      this.E = var7 ? new com.larpclient.module.i("Highlight Style", "Galaxy fills the box with the Chams Galaxy sky inside a gradient outline; Outline draws a thin glowing edge", "Galaxy", "Galaxy", "Outline") : null;
      this.q = var7 ? new com.larpclient.module.i("Highlight Galaxy Look", "Chams copies the Chams colors, outline, glow and speed; Own uses the highlight color and glow", "Chams", "Chams", "Own") : null;
      this.i = var7 ? new pr(12) : new pr();
      this.L = var7 ? 0.5 : 1.0;
      this.n = var3 < 0.0 ? null : b("Highlight Hold", "Seconds to retain the previous placement box", var3, 0.0, 3.0);
      this.j = var5 < 0.0 ? null : b("Highlight Fade", "Seconds for the previous box to fade out", var5, 0.1, 2.0);
      ArrayList var10 = new ArrayList();
      var10.add(this.X);
      bd var14 = this;
      if (var9 == 0) {
         if (this.G != null) {
            var10.add(this.G);
            var10.add(this.v);
         }

         var14 = this;
      }

      label144: {
         if (var9 == 0) {
            if (var14.E != null) {
               var10.add(this.E);
               var10.add(this.q);
            }

            var15 = var10;
            if (var9 != 0) {
               break label144;
            }

            var10.addAll(List.of(this.s, this.R, this.Y, this.W, this.Q, this.O, this.g));
            var14 = this;
         }

         if (var14.n != null) {
            var10.add(this.n);
            var10.add(this.j);
         }

         this.U = List.copyOf(var10);
         this.a = RenderStateDataKey.create(() -> var1.getName() + " placement highlight");
         this.U.forEach(var2);
         var15 = this.U;
      }

      Iterator var11 = var15.iterator();

      label146: {
         label129: {
            while (true) {
               if (var11.hasNext()) {
                  com.larpclient.module.p var16 = (com.larpclient.module.p)var11.next();
                  if (var9 != 0) {
                     break;
                  }

                  label121: {
                     com.larpclient.module.p var12 = var16;
                     com.larpclient.module.p var17 = var12;
                     bd var20 = this;
                     if (var9 == 0) {
                        if (var12 == this.X) {
                           break label121;
                        }

                        var17 = var12;
                        var20 = this;
                     }

                     var17.N(var20.X::getValue);
                  }

                  if (var9 == 0) {
                     continue;
                  }
               }

               var18 = this;
               if (var9 == 0) {
                  if (this.q != null) {
                     this.q.N(() -> {
                        int var1x = pr.v;
                        bd var10000x = this;
                        if (var1x == 0) {
                           if (!this.X.getValue()) {
                              return false;
                           }

                           var10000x = this;
                        }

                        boolean var2x = var10000x.l();
                        return var1x != 0 ? var2x : var2x;
                     });
                  }

                  var18 = this;
               }

               if (var9 != 0) {
                  break label129;
               }

               if (var18.v != null) {
                  this.v.N(() -> {
                     int var1x = pr.v;
                     Boolean var10000x = this.X.getValue();
                     if (var1x == 0) {
                        if (!var10000x) {
                           return false;
                        }

                        var10000x = this.G.getValue();
                     }

                     boolean var2x = var10000x;
                     return var1x != 0 ? var2x : var2x;
                  });
               }

               this.s.N(() -> {
                  int var1x = pr.v;
                  bd var10000x = this;
                  if (var1x == 0) {
                     if (!this.X.getValue()) {
                        return false;
                     }

                     var10000x = this;
                  }

                  boolean var2x = var10000x.m();
                  return var1x != 0 ? var2x : !var2x;
               });
               this.R.N(() -> {
                  int var1x = pr.v;
                  bd var10000x = this;
                  if (var1x == 0) {
                     if (!this.X.getValue()) {
                        return false;
                     }

                     var10000x = this;
                  }

                  if (var1x == 0) {
                     if (var10000x.m()) {
                        return false;
                     }

                     var10000x = this;
                  }

                  boolean var2x = var10000x.s.b("Custom");
                  return var1x != 0 ? var2x : var2x;
               });
               this.g.N(() -> {
                  int var1x = pr.v;
                  bd var10000x = this;
                  if (var1x == 0) {
                     if (!this.X.getValue()) {
                        return false;
                     }

                     var10000x = this;
                  }

                  boolean var2x = var10000x.m();
                  return var1x != 0 ? var2x : !var2x;
               });
               this.W.N(() -> {
                  int var1x = pr.v;
                  bd var10000x = this;
                  if (var1x == 0) {
                     if (!this.X.getValue()) {
                        return false;
                     }

                     var10000x = this;
                  }

                  boolean var2x = var10000x.l();
                  return var1x != 0 ? var2x : !var2x;
               });
               this.Q.N(() -> {
                  int var1x = pr.v;
                  bd var10000x = this;
                  if (var1x == 0) {
                     if (!this.X.getValue()) {
                        return false;
                     }

                     var10000x = this;
                  }

                  boolean var2x = var10000x.l();
                  return var1x != 0 ? var2x : !var2x;
               });
               var19 = this;
               if (var9 != 0) {
                  break label146;
               }

               this.O.N(() -> {
                  int var1x = pr.v;
                  Object var10000x = this;
                  if (var1x == 0) {
                     if (!this.X.getValue()) {
                        return false;
                     }

                     var10000x = this;
                  }

                  if (var1x == 0) {
                     if (((bd)var10000x).l()) {
                        return false;
                     }

                     var10000x = this.Q.getValue();
                  }

                  boolean var2x = (Boolean)var10000x;
                  return var1x != 0 ? var2x : var2x;
               });
               this.X.h(var1x -> this.clear());
               break;
            }

            var18 = this;
         }

         if (var18.E != null) {
            this.E.h(var2x -> {
               int var3x = pr.v;
               String var10000x = var2x;
               if (var3x == 0) {
                  if (var2x.equals(this.r)) {
                     return;
                  }

                  this.r = var2x;
                  this.clear();
                  var10000x = var1.getName();
               }

               gw.C(var10000x, "Highlight style: {}", var2x);
            });
         }

         var19 = this;
      }

      label105: {
         Object var21 = this;
         if (var9 == 0) {
            if (this.E == null) {
               var22 = null;
               break label105;
            }

            var21 = this.E.getValue();
         }

         var22 = (String)var21;
      }

      var19.r = var22;
   }

   @Override
   public boolean enabled() {
      return this.X.getValue();
   }

   public boolean l() {
      int var1 = pr.v;
      bd var10000 = this;
      if (var1 == 0) {
         if (this.E == null) {
            return false;
         }

         var10000 = this;
      }

      boolean var2 = var10000.E.b("Galaxy");
      return var1 != 0 ? var2 : var2;
   }

   public boolean m() {
      int var1 = pr.v;
      bd var10000 = this;
      if (var1 == 0) {
         if (!this.l()) {
            return false;
         }

         var10000 = this;
      }

      boolean var2 = var10000.q.b("Chams");
      return var1 != 0 ? var2 : var2;
   }

   public String y() {
      return this.J.getName() + " highlight";
   }

   public List<com.larpclient.module.p<?>> C() {
      return this.U;
   }

   @Override
   public void select(BlockPos var1) {
      this.select(var1, null);
   }

   @Override
   public void select(BlockPos var1, BlockPos var2) {
      int var3;
      Minecraft var4;
      label77: {
         BlockPos var10000;
         label73: {
            label72: {
               var3 = pr.v;
               var4 = Minecraft.getInstance();
               if (var3 == 0) {
                  if (this.X.getValue()) {
                     var10000 = var1;
                     if (var3 != 0) {
                        break label73;
                     }

                     if (var1 != null) {
                        break label72;
                     }

                     var10000 = var2;
                     if (var3 != 0) {
                        break label73;
                     }

                     if (var2 != null) {
                        break label72;
                     }
                  }

                  this.F = List.of();
               }

               if (var3 == 0) {
                  break label77;
               }
            }

            var10000 = var1;
         }

         label79: {
            label80: {
               if (var3 == 0) {
                  if (var10000 == null) {
                     break label80;
                  }

                  var10000 = var2;
               }

               if (var3 == 0) {
                  if (var10000 == null) {
                     break label80;
                  }

                  var10000 = var2;
               }

               if (!var10000.equals(var1)) {
                  break label79;
               }
            }

            BlockPos var10001 = var1;
            if (var3 == 0) {
               var10001 = var1 != null ? var1 : var2;
            }

            this.F = List.of(var10001.immutable());
            if (var3 == 0) {
               break label77;
            }
         }

         this.F = List.of(var1.immutable(), var2.immutable());
      }

      int var6;
      label39: {
         this.N = var4.level;
         this.Z = var4.player;
         Minecraft var5 = var4;
         if (var3 == 0) {
            if (var4.player == null) {
               var6 = 0;
               break label39;
            }

            var5 = var4;
         }

         var6 = var5.player.tickCount;
      }

      this.l = var6;
   }

   @Override
   public void plan(Collection<BlockPos> var1) {
      int var7 = 0;
      int var2 = pr.v;
      if (this.C != null) {
         Minecraft var3;
         List var5;
         label40: {
            label44: {
               var3 = Minecraft.getInstance();
               Object var10001 = this;
               if (var2 == 0) {
                  if (!this.X.getValue()) {
                     break label44;
                  }

                  var10001 = this.G.getValue();
               }

               label34:
               if ((Boolean)var10001) {
                  Collection var4 = var1;
                  if (var2 == 0) {
                     if (var1 == null) {
                        break label34;
                     }

                     var4 = var1;
                  }

                  var5 = var4.stream().filter(Objects::nonNull).map(BlockPos::immutable).distinct().limit(40L).toList();
                  break label40;
               }
            }

            var5 = List.of();
         }

         label26: {
            this.z = var5;
            this.y = var3.level;
            this.e = var3.player;
            Minecraft var6 = var3;
            if (var2 == 0) {
               if (var3.player == null) {
                  var7 = 0;
                  break label26;
               }

               var6 = var3;
            }

            var7 = var6.player.tickCount;
         }

         this.m = var7;
      }
   }

   @Override
   public void clear() {
      this.F = List.of();
      int var10000 = pr.v;
      this.N = this.Z = this.I = this.f = null;
      int var1 = var10000;
      this.z = List.of();
      bd var2 = this;
      if (var1 == 0) {
         this.y = this.e = null;
         this.w = null;
         this.i.x();
         if (this.C == null) {
            return;
         }

         var2 = this;
      }

      var2.C.x();
   }

   @Override
   public void onEnable() {
      Double var7 = null;
      Double var9 = null;
      int var1;
      String var3;
      String var5;
      String var10001;
      Object[] var10002;
      label80: {
         int var10000 = pr.v;
         this.clear();
         var1 = var10000;
         var3 = this.J.getName();
         var10001 = "Placement highlight {}; style={}, hold={} s, fade={} s, cage={}, theme/custom color, world-fixed fades, depth-tested";
         var10002 = new Object[]{this.X.getValue() ? "enabled" : "disabled", null, null, null, null};
         var5 = this;
         if (var1 == 0) {
            if (this.E == null) {
               var5 = "Outline";
               break label80;
            }

            var5 = this.E.getValue();
         }

         String var13;
         label70: {
            var5 = var5;
            var13 = this;
            if (var1 == 0) {
               if (!this.l()) {
                  var13 = "";
                  break label70;
               }

               var13 = this.q.getValue();
            }

            var13 = "/" + var13;
         }

         var5 = var5 + var13;
      }

      Object[] var10003;
      byte var10004;
      label64: {
         var10002[1] = var5;
         var10003 = var10002;
         var10004 = 2;
         Object var6 = this;
         if (var1 == 0) {
            if (this.n == null) {
               var7 = 0.06;
               break label64;
            }

            var6 = this.n.getValue();
         }

         var7 = (Double)var6;
      }

      label58: {
         Double var8 = var7;
         if (var1 == 0) {
            var10002[2] = var8;
            var10003 = var10002;
            var10004 = 3;
            if (this.j == null) {
               var9 = 0.18;
               break label58;
            }

            var8 = this.j.getValue();
         }

         var9 = var8;
      }

      label52: {
         label81: {
            var10003[var10004] = var9;
            Object var10 = this;
            if (var1 == 0) {
               if (this.G == null) {
                  var5 = "n/a";
                  break label52;
               }

               var11 = this.G;
               if (var1 != 0) {
                  break label81;
               }

               var10 = this.G.getValue();
            }

            if (!(Boolean)var10) {
               var5 = "off";
               break label52;
            }

            var11 = this.v.getValue();
         }

         var5 = "on at " + Math.round((Double)var11 * 100.0) + "%";
      }

      var10002[4] = var5;
      gw.C(var3, var10001, var10002);
      if (Module.Z) {
         pr.v = ++var1;
      }
   }

   public void y(LevelExtractionContext var1) {


      bd var24 = null;
      bd var28 = null;
      bd var30 = null;
      bd var32 = null;
      bd var34 = null;
      Double var38 = null;
      LevelRenderState var3 = var1.levelState();
      int var10000 = pr.v;
      var3.setData(this.a, null);
      int var2 = var10000;
      Minecraft var4 = Minecraft.getInstance();
      if (var2 == 0) {
         label270: {
            if (this.J.isRuntimeActive()) {
               var24 = this;
               if (var2 != 0) {
                  break label270;
               }

               label267:
               if (this.X.getValue()) {
                  Minecraft var25 = var4;
                  if (var2 == 0) {
                     if (var4.player == null) {
                        break label267;
                     }

                     var25 = var4;
                  }

                  if (var2 == 0) {
                     if (!var25.player.isAlive()) {
                        break label267;
                     }

                     var25 = var4;
                  }

                  if (var2 == 0) {
                     if (var25.gui.screen() != null) {
                        break label267;
                     }

                     var25 = var4;
                  }

                  if (var2 == 0) {
                     if (var25.gameRenderer.gameRenderState().guiRenderState.isHudHidden) {
                        break label267;
                     }

                     var25 = var4;
                  }

                  if (var25.isWindowActive()) {
                     Vec3 var5;
                     label242: {
                        label276: {
                           var5 = var1.camera().position();
                           bd var26 = this;
                           if (var2 == 0) {
                              if (this.w == null) {
                                 break label276;
                              }

                              var26 = this;
                           }

                           double var44;
                           var10000 = (var44 = var26.w.distanceTo(var5) - 8.0) == 0.0 ? 0 : (var44 < 0.0 ? -1 : 1);
                           if (var2 != 0) {
                              break label242;
                           }

                           if (var10000 > 0) {
                              var10000 = 1;
                              break label242;
                           }
                        }

                        var10000 = 0;
                     }

                     label231: {
                        label277: {
                           label278: {
                              label279: {
                                 int var6;
                                 label227: {
                                    var6 = var10000;
                                    if (var2 == 0) {
                                       if (this.I == var1.level()) {
                                          var28 = this;
                                          if (var2 != 0) {
                                             break label227;
                                          }

                                          if (this.f == var4.player) {
                                             var28 = this;
                                             if (var2 != 0) {
                                                break label227;
                                             }

                                             if (this.t == bk.U) {
                                                var10000 = var6;
                                                if (var2 != 0) {
                                                   break label278;
                                                }

                                                if (var6 == 0) {
                                                   break label279;
                                                }
                                             }
                                          }
                                       }

                                       this.i.x();
                                    }

                                    var28 = this;
                                 }

                                 label212: {
                                    if (var2 == 0) {
                                       if (var28.C == null) {
                                          break label212;
                                       }

                                       var28 = this;
                                    }

                                    var28.C.x();
                                 }

                                 if (var6 != 0) {
                                    this.F = List.of();
                                    this.z = List.of();
                                 }

                                 this.I = var1.level();
                                 this.f = var4.player;
                                 this.t = bk.U;
                              }

                              var30 = this;
                              if (var2 != 0) {
                                 break label277;
                              }

                              this.w = var5;
                              var10000 = (com.larpclient.DecompiledValues.integer(rj.Z(this.N, var4.level, this.Z, var4.player, this.l, var4.player.tickCount)));
                           }

                           if (var10000 == 0) {
                              var31 = List.of();
                              break label231;
                           }

                           var30 = this;
                        }

                        var31 = var30.F;
                     }

                     List var7;
                     double var8;
                     double var42;
                     label198: {
                        var7 = var31;
                        var8 = pt.S();
                        Object var10003 = this;
                        if (var2 == 0) {
                           if (this.n == null) {
                              var42 = 0.06;
                              break label198;
                           }

                           var10003 = this.n.getValue();
                        }

                        var42 = (Double)var10003;
                     }

                     double var43;
                     label192: {
                        Object var10004 = this;
                        if (var2 == 0) {
                           if (this.j == null) {
                              var43 = 0.18;
                              break label192;
                           }

                           var10004 = this.j.getValue();
                        }

                        var43 = (Double)var10004;
                     }

                     List var10;
                     List var11;
                     double var12;
                     label186: {
                        label185: {
                           var10 = this.i.F(var7, var8, var42, var43, this.L);
                           var11 = List.of();
                           var12 = 1.0;
                           var32 = this;
                           if (var2 == 0) {
                              if (this.C != null) {
                                 label180: {
                                    label179: {
                                       label178: {
                                          Object var33 = this.G;
                                          if (var2 == 0) {
                                             if (!this.G.getValue()) {
                                                break label178;
                                             }

                                             var34 = this;
                                             if (var2 != 0) {
                                                break label179;
                                             }

                                             var33 = this.y;
                                          }

                                          if (rj.Z(var33, var4.level, this.e, var4.player, this.m, var4.player.tickCount)) {
                                             var34 = this;
                                             break label179;
                                          }
                                       }

                                       var35 = List.of();
                                       break label180;
                                    }

                                    var35 = var34.z;
                                 }

                                 List var14 = var35;
                                 HashSet var15 = new HashSet();

                                 for (pr.f var17 : var10) {
                                    var32 = var15;
                                    if (var2 != 0) {
                                       break label185;
                                    }

                                    var15.add(var17.pos());
                                    if (var2 != 0) {
                                       break;
                                    }
                                 }

                                 var11 = this.C.F(var14, var8, 0.0, 0.25, 1.0).stream().filter(var1x -> {
                                    int var2x = pr.v;
                                    boolean var10000x = var15.contains(var1x.pos());
                                    if (var2x == 0) {
                                       var10000x = !var10000x;
                                    }

                                    return var10000x;
                                 }).toList();
                                 var12 = 1.0 + 0.35 * Math.sin(var8 * 2.0 * Math.PI / 1.4);
                              }

                              var32 = this;
                           }

                           if (var2 == 0) {
                              if (((bd)var32).s.b("Theme")) {
                                 var10000 = mk.W;
                                 break label186;
                              }

                              var32 = this.R.getValue();
                           }
                        }

                        var10000 = (Integer)var32;
                     }

                     int var21;
                     wx var22;
                     label150: {
                        var21 = var10000;
                        var22 = this.m() ? wx.l() : null;
                        Object var37 = var22;
                        if (var2 == 0) {
                           if (var22 == null) {
                              var38 = 0.5;
                              break label150;
                           }

                           var37 = var22.j.f.getValue();
                        }

                        var38 = (Double)var37;
                     }

                     double var23 = var38;
                     bd.l var39;
                     if (!this.l()) {
                        var39 = null;
                     } else {
                        label143: {
                           wx var40 = var22;
                           if (var2 == 0) {
                              if (var22 == null) {
                                 var39 = this.L(var21);
                                 break label143;
                              }

                              var40 = var22;
                           }

                           var39 = i(var40, this.Y.getValue());
                        }
                     }

                     bd.l var18;
                     float var19;
                     float var20;
                     label135: {
                        var18 = var39;
                        var19 = var18 != null ? x.x(var8, var23) : 0.0F;
                        var20 = var18 != null ? S.x(var8, var23 / 4.0) : 0.0F;
                        List var41 = var10;
                        if (var2 == 0) {
                           if (!var10.isEmpty()) {
                              break label135;
                           }

                           var41 = var11;
                        }

                        if (var41.isEmpty()) {
                           return;
                        }
                     }

                     var3.setData(
                        this.a,
                        new bd.b(
                           var10,
                           var11,
                           var7,
                           var21,
                           this.Y.getValue(),
                           this.v == null ? 0.0 : this.v.getValue(),
                           this.W.getValue(),
                           this.Q.getValue() ? this.O.getValue() : 0.0,
                           this.g.getValue(),
                           var12,
                           var18,
                           var5,
                           var4.player.getBoundingBox(),
                           var19,
                           var20
                        )
                     );
                     return;
                  }
               }
            }

            var24 = this;
         }

         var24.clear();
      }
   }

   private static bd.l i(wx var0, double var1) {
      ae var3 = var0.j;
      int var4 = 0xFF000000 | var3.Q.getValue();
      int var5 = 0xFF000000 | var3.x.getValue();
      return new bd.l(
         var4,
         var5,
         var3.Q.getValue(),
         var3.x.getValue(),
         var3.K.getValue().floatValue(),
         (float)(var1 * 0.53),
         var3.e.getValue().floatValue(),
         var3.h.getValue().floatValue(),
         var3.R.getValue().floatValue(),
         var0.P.getValue()
      );
   }

   private bd.l L(int var1) {
      int var2 = 0xFF000000 | var1;
      double var3 = (var1 >>> 24) / 255.0;
      double var5 = Math.clamp(this.g.getValue(), 0.0, 1.5);
      return new bd.l(
         var2,
         g(var2),
         var2,
         gb.o(var2, -1, 0.55),
         2.0F,
         (float)(this.Y.getValue() * 0.53 * var3),
         (float)Math.min(1.0, (this.Y.getValue() + 0.15) * var3),
         var5 > 0.0 ? (float)(6.0 + 14.0 * var5) : 0.0F,
         (float)Math.min(1.0, 0.35 + 0.6 * var5),
         1.0
      );
   }

   private bd.b U(LevelRenderState var1) {
      return (bd.b)var1.getData(this.a);
   }

   public boolean y(LevelRenderState var1) {
      int var10000 = pr.v;
      bd.b var3 = this.U(var1);
      int var2 = var10000;
      Object var4 = this.J;
      if (var2 == 0) {
         if (!this.J.isRuntimeActive()) {
            return false;
         }

         var4 = this.X.getValue();
      }

      if ((Boolean)var4) {
         bd.b var5 = var3;
         if (var2 == 0) {
            if (var3 == null) {
               return false;
            }

            var5 = var3;
         }

         if (var2 == 0) {
            if (var5.galaxy != null) {
               return false;
            }

            var5 = var3;
         }

         double var7;
         int var6 = (var7 = var5.glow - 0.0) == 0.0 ? 0 : (var7 < 0.0 ? -1 : 1);
         if (var2 != 0) {
            return com.larpclient.DecompiledValues.bool(var6);
         }

         if (var6 > 0) {
            return true;
         }
      }

      return false;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public void A(sd var1, boolean var2, LevelRenderState var3) {
      int var10000 = pr.v;
      bd.b var5 = this.U(var3);
      int var4 = var10000;
      Object var11 = this;
      if (var4 == 0) {
         if (!this.J.isRuntimeActive()) {
            return;
         }

         var11 = this.X.getValue();
      }

      if ((Boolean)var11) {
         bd.b var12 = var5;
         if (var4 == 0) {
            if (var5 == null) {
               return;
            }

            var12 = var5;
         }

         if (var12.galaxy == null) {
            label93: {
               byte var13 = (byte)(com.larpclient.DecompiledValues.byteValue(var2));
               if (var4 == 0) {
                  if (var2 == false) {
                     break label93;
                  }

                  double var22;
                  var13 = (byte)((var22 = var5.glow - 0.0) == 0.0 ? 0 : (var22 < 0.0 ? -1 : 1));
               }

               if (var13 <= 0) {
                  return;
               }
            }

            long var6;
            label78: {
               var6 = q2.W();
               if (var2 == false) {
                  Iterator var8 = var5.cage.iterator();

                  while (true) {
                     if (!var8.hasNext()) {
                        var8 = var5.boxes.iterator();
                        break;
                     }

                     pr.f var9 = (pr.f)var8.next();
                     ms var10002 = u;
                     AABB var10003 = new AABB(var9.pos()).inflate(0.002);
                     double var10004 = var9.alpha();
                     double var10007 = var5.width * 0.8;
                     if (var4 != 0) {
                        double var17;
                        label56: {
                           bd.b var10009 = var5;
                           if (var4 == 0) {
                              if (var5.current.contains(var9.pos())) {
                                 var17 = var5.glow * var5.pulse;
                                 break label56;
                              }

                              var10009 = var5;
                           }

                           var17 = var10009.glow;
                        }

                        r_.L(var1, false, var10002, var10003, var10004, var5.color, var5.cageOpacity, var10007, var5.fillOpacity, var17);
                        if (var4 != 0) {
                           break label78;
                        }
                        break;
                     }

                     r_.L(var1, false, var10002, var10003, var10004, var5.color, var5.cageOpacity, var10007, 0.0, 0.0);
                     if (var4 != 0) {
                        var8 = var5.boxes.iterator();
                        break;
                     }
                  }
               }

               for (pr.f var10 : var5.boxes) {
                  if (var4 != 0) {
                     return;
                  }

                  ms var14;
                  AABB var15;
                  double var16;
                  double var19;
                  label51: {
                     var14 = u;
                     var15 = new AABB(var10.pos()).inflate(0.002);
                     var16 = var10.alpha();
                     bd.b var18 = var5;
                     if (var4 == 0) {
                        if (var5.current.contains(var10.pos())) {
                           var19 = var5.glow * var5.pulse;
                           break label51;
                        }

                        var18 = var5;
                     }

                     var19 = var18.glow;
                  }

                  r_.L(var1, (boolean)var2, var14, var15, var16, var5.color, var5.opacity, var5.width, var5.fillOpacity, var19);
                  if (var4 != 0) {
                     break;
                  }
               }
            }

            q2.h(this.J.getName() + (var2 != false ? " highlight glow" : " highlight base"), var6);
            return;
         }
      }
   }

   public static void C$V() {
      T.clear();
   }

   public void i(LevelRenderState var1) {
      int var10000 = pr.v;
      bd.b var3 = this.U(var1);
      int var2 = var10000;
      Object var10 = this.J;
      if (var2 == 0) {
         if (!this.J.isRuntimeActive()) {
            return;
         }

         var10 = this.X.getValue();
      }

      if ((Boolean)var10) {
         bd.b var11 = var3;
         if (var2 == 0) {
            if (var3 == null) {
               return;
            }

            var11 = var3;
         }

         if (var2 == 0) {
            if (var11.galaxy == null) {
               return;
            }

            var11 = var3;
         }

         bd.l var4 = var11.galaxy;
         bd.y var5 = new bd.y(
            new ae.w(var4.line1, var4.line2, var4.lineWidth, 1.0F, var4.fill, var4.outline, var4.radius, var4.intensity, var3.outlinePhase, false),
            var4.primary,
            var4.space,
            var4.patternScale,
            var3.skyPhase
         );

         for (pr.f var7 : var3.boxes) {
            AABB var8 = new AABB(var7.pos());
            AABB var9 = var8.inflate(0.002);
            Object var12 = var9;
            if (var2 == 0) {
               if (var9.inflate(0.15).contains(var3.camera)) {
                  continue;
               }

               var12 = var8;
            }

            if (var2 == 0) {
               if (var12.intersects(var3.self)) {
                  continue;
               }

               var12 = T.computeIfAbsent(var5, var0 -> new ArrayList<>());
            }

            ((List)var12).add(new bd.x(var9.move(-var3.camera.x, -var3.camera.y, -var3.camera.z), var7.alpha()));
            if (var2 != 0) {
               break;
            }
         }
      }
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void T(PoseStack var0) {
      int var1 = pr.v;
      if (T.isEmpty()) {
         o.Y();
      } else {
         long var2 = q2.W();
         boolean var10 = false /* VF: Semaphore variable */;

         try {
            var10 = true;
            Iterator var4 = T.entrySet().iterator();

            while (true) {
               if (var4.hasNext()) {
                  Entry var5 = (Entry)var4.next();
                  bd.y var6 = (bd.y)var5.getKey();
                  List var7 = (List)var5.getValue();
                  var7.sort(B);
                  o.m((var3, var4x) -> {
                     k1.l(var6.space(), var6.patternScale(), var6.sky());
                     int var10000 = pr.v;
                     int var6x = 0;
                     Iterator var7x = var7.iterator();
                     int var5x = var10000;

                     while (true) {
                        if (var7x.hasNext()) {
                           bd.x var8 = (bd.x)var7x.next();
                           if (var5x != 0) {
                              break;
                           }

                           var6x += k1.r(var3, var0.last(), var4x, var8.bounds(), gb.b(var6.primary(), var8.alpha()));
                           if (var5x == 0) {
                              continue;
                           }
                        }

                        q2.U("PlacementHighlight galaxy faces", var6x);
                        break;
                     }
                  }, var6.style(), false, k1.a.V);
                  q2.U("PlacementHighlight galaxy boxes", var7.size());
                  if (var1 != 0) {
                     var10 = false;
                     return;
                  }

                  if (var1 == 0) {
                     continue;
                  }

                  var10 = false;
                  break;
               }

               var10 = false;
               break;
            }
         } finally {
            if (var10) {
               T.clear();
               q2.h(a(-20124, -2402), var2);
            }
         }

         T.clear();
         q2.h("PlacementHighlight galaxy", var2);
      }
   }

   public static void t() {
      T.clear();
      o.close();
   }

   private static int g(int var0) {
      return 0xFF000000 | (int)((var0 >> 16 & 0xFF) * 0.3) << 16 | (int)((var0 >> 8 & 0xFF) * 0.3) << 8 | (int)((var0 & 0xFF) * 0.3);
   }

   private static com.larpclient.module.z b(String var0, String var1, double var2, double var4, double var6) {
      return new com.larpclient.module.z(var0, var1, var2, var4, var6, 0.05) {
         @Override
         public String getValueAsString() {
            return this.getEditValueAsString() + " s";
         }
      };
   }

   private static com.larpclient.module.z t(String var0, String var1, double var2, double var4, double var6, double var8) {
      return new com.larpclient.module.z(var0, var1, var2, var4, var6, var8) {
         @Override
         public String getValueAsString() {
            return this.getEditValueAsString() + "%";
         }

         @Override
         public String getEditValueAsString() {
            return Long.toString(Math.round(this.getValue() * 100.0));
         }

         @Override
         public void setFromEditString(String var1) {
            this.Q(Double.parseDouble(var1) / 100.0);
         }
      };
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   private record b(
      List<pr.f> boxes,
      List<pr.f> cage,
      List<BlockPos> current,
      int color,
      double opacity,
      double cageOpacity,
      double width,
      double fillOpacity,
      double glow,
      double pulse,
      bd.l galaxy,
      Vec3 camera,
      AABB self,
      float outlinePhase,
      float skyPhase
   ) {
   }

   public interface k {
      bd placementHighlight();
   }

   private record l(
      int primary, int space, int line1, int line2, float lineWidth, float fill, float outline, float radius, float intensity, double patternScale
   ) {
   }

   private record x(AABB bounds, double alpha) {
   }

   private record y(ae.w style, int primary, int space, double patternScale, float sky) {
   }
}
