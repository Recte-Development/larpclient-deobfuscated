package com.larpclient;

import com.mojang.blaze3d.platform.NativeImage;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.client.Minecraft;
import net.minecraft.client.color.block.BlockTintSource;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.block.dispatch.BlockStateModel;
import net.minecraft.client.renderer.block.dispatch.BlockStateModelPart;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.client.resources.model.geometry.BakedQuad;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.resources.Resource;
import net.minecraft.util.RandomSource;
import net.minecraft.util.Util;
import net.minecraft.world.level.EmptyBlockGetter;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.MapColor;

public final class aa extends ab {
   static final int F = 0;
   static final int t = 1;
   static final int o = 2;
   static final int Y = 3;
   static final int I = 4;
   static int[] E;
   static int[] X;
   private static  int[] e;
   static final int B = 2000000;
   static final int m = 104;
   static final int l = 6;
   static final int Z = 14;
   static final int c = 46;
   private static final int r = -6643287;
   private static final int D = -2630430;
   static final int W = -4598820;
   private static  Identifier b;
   private static int a;
   private static Object V;
   private static Object L;
   private static aa.x u;
   private static CompletableFuture<aa.x> U;
   private static boolean K;
   private final s4 z;
   private int k;
   private static Map<Identifier, Optional<int[]>> w;
   private static pl i;
   private static boolean f;
   private static  Direction[] P;
   private static  String[] d;
   private static  String[] g;

   public aa(s4 var1) {
      this.z = var1;
      this.x = 46;
   }

   @Override
   public void bounds(int var1, int var2, int var3) {
      int var5;
      label17: {
         boolean var10000 = hu.g.T;
         super.bounds(var1, var2, var3);
         boolean var4 = var10000;
         aa var10001 = this;
         if (!var4) {
            if (this.k > 0) {
               var5 = this.k;
               break label17;
            }

            var10001 = this;
         }

         var5 = var10001.z.S() == null ? 46 : 130;
      }

      this.x = var5;
   }

   public void X(int var1, int var2, int var3, int var4) {
      aa var10000;
      int var10001;
      label22: {
         label24: {
            boolean var5 = hu.g.T;
            var10000 = this;
            var10001 = 0;
            if (!var5) {
               this.k = Math.max(0, var4);
               this.bounds(var1, var2, var3);
               var10000 = this;
               if (var3 <= 0) {
                  break label24;
               }

               var10001 = var4;
            }

            if (var5) {
               break label22;
            }

            if (var10001 > 0) {
               var10001 = 1;
               break label22;
            }
         }

         var10001 = 0;
      }

      var10000.C = com.larpclient.DecompiledValues.bool(var10001);
   }

   private int s() {
      boolean var1 = hu.g.T;
      int var10000 = this.k;
      if (!var1) {
         var10000 = this.k > 0 ? Math.max(24, this.k - 12 - 42 - 4) : 104;
      }

      return var10000;
   }

   @Override
   public void render(GuiGraphicsExtractor var1, int var2, int var3) {
      int var10000 = (com.larpclient.DecompiledValues.integer(hu.g.T));
      pl var5 = this.z.S();
      boolean var4 = com.larpclient.DecompiledValues.bool(var10000);
      int var6 = this.s();
      if (!var4) {
         if (var5 != null) {
            String var11;
            String var12;
            int var19;
            double var20;
            label113: {
               label121: {
                  var19 = Math.max(1, this.y - 12);
                  var20 = Math.max(1, Minecraft.getInstance().getWindow().getGuiScale());
                  aa.n var10 = new aa.n(var5, a, (int)Math.round(var19 * var20), (int)Math.round(var6 * var20));
                  N(var10, var5);
                  var11 = var5.i() + " x " + var5.I() + " x " + var5.w() + ", " + String.format(Locale.ROOT, "%,d", var5.P()) + " blocks";
                  var12 = var5.p() + ", " + var11;
                  var10000 = (byte)u;
                  if (!var4) {
                     if (u == null) {
                        break label121;
                     }

                     var10000 = (byte)V;
                  }

                  Object var15 = var10000;
                  Object var31 = var15;
                  if (!var4) {
                     if (!(var15 instanceof aa.n)) {
                        break label121;
                     }

                     var31 = var15;
                  }

                  aa.n var14 = (aa.n)var31;
                  if (var14.schematic() == var5) {
                     var10000 = (byte)1;
                     break label113;
                  }
               }

               var10000 = (byte)0;
            }

            byte var13 = var10000;
            var10000 = this.k;
            if (!var4) {
               if (this.k > 0) {
                  int var34 = var13;
                  if (!var4) {
                     var34 = var13 != 0 ? (int)Math.round(u.width() / var20) : 0;
                  }

                  byte var23 = (byte)var34;
                  var34 = var13;
                  if (!var4) {
                     var34 = (byte)(var13 != 0 ? (int)Math.round(u.height() / var20) : 14);
                  }

                  int var26;
                  var26 = var34;
                  var34 = var13;
                  label82:
                  if (!var4) {
                     if (var13 != 0) {
                        var34 = u.group();
                        if (var4) {
                           break label82;
                        }

                        if (var34 > 1) {
                           var11 = var11 + ", 1 cube is " + u.group();
                        }
                     }

                     var34 = 48;
                  }

                  int var29;
                  label75: {
                     label74: {
                        int var28 = var34;
                        var29 = this.p + Math.max(6, (this.x - var26 - var28) / 2);
                        if (!var4) {
                           if (var13 == 0) {
                              break label74;
                           }

                           var1.blit(
                              RenderPipelines.GUI_TEXTURED,
                              b,
                              this.H + (this.y - var23) / 2,
                              var29,
                              0.0F,
                              0.0F,
                              var23,
                              var26,
                              u.width(),
                              u.height(),
                              u.width(),
                              u.height()
                           );
                        }

                        if (!var4) {
                           break label75;
                        }
                     }

                     this.s(var1, "Drawing the preview", var29, -6643287, ri.r.d);
                  }

                  int var18 = var29 + var26 + 6;
                  this.s(var1, var5.p(), var18, -2630430, ri.r.S);
                  this.s(var1, var11, var18 + 14, -6643287, ri.r.d);
                  this.s(var1, "Click to turn", var18 + 28, -6643287, ri.r.d);
                  return;
               }

               var10000 = var13;
            }

            label98: {
               label123: {
                  if (!var4) {
                     if (var10000 == 0) {
                        break label123;
                     }

                     var10000 = (int)Math.round(u.width() / var20);
                  }

                  int var21 = var10000;
                  int var24 = (int)Math.round(u.height() / var20);
                  int var16 = this.H + 6 + (var19 - var21) / 2;
                  int var17 = this.p + 6 + (var6 - var24) / 2;
                  var1.blit(RenderPipelines.GUI_TEXTURED, b, var16, var17, 0.0F, 0.0F, var21, var24, u.width(), u.height(), u.width(), u.height());
                  if (u.group() > 1) {
                     var12 = var12 + ", 1 cube is " + u.group() + " blocks";
                  }

                  if (!var4) {
                     break label98;
                  }
               }

               ri.W(var1, "Drawing the preview", this.H + 6 + 2, this.p + 6 + 52 - 4, -6643287, ri.r.d);
            }

            int var22 = this.p + 6 + 104 + 3;
            String var25 = "Click to turn";
            int var27 = ri.p(var25, ri.r.d);
            ri.W(var1, ri.m(var12, Math.max(1, this.y - 18 - var27), ri.r.d), this.H + 6 + 2, var22, -2630430, ri.r.d);
            ri.W(var1, var25, this.H + this.y - 6 - var27, var22, -6643287, ri.r.d);
            return;
         }

         w();
      }

      int var7 = ri.r.S.p();
      String var8 = this.k > 0 ? "Choose a file under Schematic" : "Choose a file in the list above";
      if (!var4) {
         if (this.k > 0) {
            int var9 = this.p + this.x / 2 - var7;
            this.s(var1, this.z.K(), var9, -2630430, ri.r.S);
            this.s(var1, var8, var9 + var7 + 4, -6643287, ri.r.d);
            return;
         }

         ri.W(var1, ri.m(this.z.K(), this.y - 12, ri.r.S), this.H + 6 + 2, this.p + 6 + 2, -2630430, ri.r.S);
         ri.W(var1, ri.m(var8, this.y - 12, ri.r.d), this.H + 6 + 2, this.p + 6 + 6 + var7, -6643287, ri.r.d);
      }
   }

   private void s(GuiGraphicsExtractor var1, String var2, int var3, int var4, ri.r var5) {
      String var6 = ri.m(var2, Math.max(1, this.y - 12), var5);
      ri.W(var1, var6, this.H + (this.y - ri.p(var6, var5)) / 2, var3, var4, var5);
   }

   @Override
   public boolean click(double var1, double var3, int var5) {
      boolean var6 = hu.g.T;
      int var10000 = var5;
      if (!var6) {
         label27:
         if (var5 == 0) {
            aa var7 = this;
            if (!var6) {
               if (this.z.S() == null) {
                  break label27;
               }

               var7 = this;
            }

            boolean var8 = var7.contains(var1, var3);
            if (!var6) {
               if (!var8) {
                  break label27;
               }

               a = (a + 1) % 4;
               bf.b(bf.z.x);
               var8 = true;
            }

            return var8;
         }

         var10000 = 0;
      }

      return com.larpclient.DecompiledValues.bool(var10000);
   }

   private static void N(aa.n var0, pl var1) {
      boolean var2;
      boolean var7;
      label81: {
         label84: {
            var2 = hu.g.T;
            CompletableFuture var10000 = U;
            if (!var2) {
               if (U == null) {
                  break label84;
               }

               var10000 = U;
            }

            var7 = var10000.isDone();
            if (var2) {
               break label81;
            }

            if (var7) {
               aa.x var3 = null;

               try {
                  var3 = U.join();
               } catch (RuntimeException var5) {
                  gw.b("Auto Builder", "Schematic preview failed: {}", var5.toString());
               }

               label71: {
                  var7 = (boolean)var3;
                  label70:
                  if (!var2) {
                     if (var3 != null) {
                        var7 = (boolean)var3;
                        if (var2) {
                           break label70;
                        }

                        if (var3.width() > 0) {
                           var7 = (boolean)var3;
                           if (var2) {
                              break label70;
                           }

                           if (var3.height() > 0) {
                              V(var3, L);
                              if (!var2) {
                                 break label71;
                              }
                           }
                        }
                     }

                     u = null;
                     var7 = (boolean)L;
                  }

                  V = var7;
               }

               U = null;
            }
         }

         var7 = var0.equals(V);
      }

      if (!var7) {
         CompletableFuture var9 = U;
         if (!var2) {
            if (U != null && var0.equals(L)) {
               return;
            }

            var9 = U;
         }

         if (var9 == null) {
            int[] var6 = k(var1);
            aa.u[] var4 = F(var1);
            if (!var2) {
               if (i != var1) {
                  w.clear();
                  i = var1;
               }

               L = var0;
               U = CompletableFuture.supplyAsync(() -> Y(var1, var6, O(var4), var0.view(), var0.width(), var0.height()), Util.backgroundExecutor());
            }
         }
      }
   }

   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   private static aa.u[] F(pl var0) {
      List var2 = var0.A();
      boolean var10000 = hu.g.T;
      aa.u[] var3 = new aa.u[var2.size()];
      int var4 = 0;
      boolean var1 = var10000;

      while (var4 < var3.length) {
         label43: {
            BlockState var5;
            label42: {
               try {
                  label51: {
                     var5 = gx.e((String)var2.get(var4));
                     BlockState var8 = var5;
                     if (!var1) {
                        if (var5 == null) {
                           break label51;
                        }

                        var8 = var5;
                     }

                     if (!var1) {
                        if (var8.isAir()) {
                           break label51;
                        }

                        var8 = var5;
                     }

                     if (!var8.liquid()) {
                        break label42;
                     }
                  }
               } catch (RuntimeException var7) {
                  break label43;
               }

               if (!var1) {
                  break label43;
               }
            }

            try {
               var3[var4] = s(var5);
            } catch (RuntimeException var6) {
            }
         }

         var4++;
         if (var1) {
            break;
         }
      }

      return var3;
   }

   private static aa.u s(BlockState var0) {
      int var10000 = (com.larpclient.DecompiledValues.integer(hu.g.T));
      Minecraft var2 = Minecraft.getInstance();
      Identifier[] var3 = new Identifier[5];
      int[] var4 = new int[]{-1, -1, -1, -1, -1};
      BlockStateModel var6 = var2.getModelManager().getBlockStateModelSet().get(var0);
      boolean var1 = com.larpclient.DecompiledValues.bool(var10000);
      ArrayList var7 = new ArrayList();
      var6.collectParts(RandomSource.create(42L), var7);
      Identifier var5 = var6.particleMaterial().sprite().contents().name();
      Iterator var8 = var7.iterator();

      label93:
      while (true) {
         if (var8.hasNext()) {
            BlockStateModelPart var19 = (BlockStateModelPart)var8.next();

            label88:
            while (true) {
               BlockStateModelPart var9 = var19;
               Direction[] var10 = P;
               var10000 = var10.length;
               if (var1) {
                  break label93;
               }

               int var11 = var10000;
               int var12 = 0;

               while (true) {
                  if (var12 >= var11) {
                     break label88;
                  }

                  Direction var13 = var10[var12];
                  var19 = var9;
                  if (var1) {
                     break;
                  }

                  Iterator var14 = var9.getQuads(var13).iterator();

                  label83: {
                     label82:
                     while (true) {
                        var10000 = (com.larpclient.DecompiledValues.integer(var14.hasNext()));

                        BakedQuad var15;
                        do {
                           if (var10000 == 0) {
                              break label82;
                           }

                           var15 = (BakedQuad)var14.next();
                           var10000 = M(var15.direction());
                        } while (var1);

                        int var16 = var10000;
                        if (var1) {
                           break label83;
                        }

                        if (var16 >= 0) {
                           Identifier[] var22 = var3;
                           if (!var1) {
                              if (var3[var16] != null) {
                                 continue;
                              }

                              var22 = var3;
                           }

                           var22[var16] = var15.materialInfo().sprite().contents().name();
                           var4[var16] = var15.materialInfo().tintIndex();
                           if (var1) {
                              break;
                           }
                        }
                     }

                     var12++;
                  }

                  if (var1) {
                     break label88;
                  }
               }
            }

            if (!var1) {
               continue;
            }
         }

         var10000 = 5;
         break;
      }

      int[] var17 = new int[var10000];
      int var18 = 0;

      while (var18 < 5) {
         label49: {
            Identifier[] var23 = var3;
            if (!var1) {
               if (var3[var18] != null) {
                  break label49;
               }

               var23 = var3;
            }

            var23[var18] = var5;
         }

         int var10002 = var4[var18];
         if (!var1) {
            var10002 = var10002 < 0 ? -1 : k(var0, var4[var18]);
         }

         var17[var18] = var10002;
         var18++;
         if (var1) {
            break;
         }
      }

      return new aa.u(var3, var17);
   }

   private static int k(BlockState var0, int var1) {
      boolean var2 = hu.g.T;

      try {
         BlockTintSource var3 = Minecraft.getInstance().getBlockColors().getTintSource(var0, var1);
         BlockTintSource var10000 = var3;
         if (!var2) {
            if (var3 == null) {
               return -1;
            }

            var10000 = var3;
         }

         return var10000.color(var0);
      } catch (RuntimeException var4) {
         return -1;
      }
   }

   private static int M(Direction var0) {
      boolean var1 = hu.g.T;
      Direction var10000 = var0;
      if (!var1) {
         if (var0 == Direction.UP) {
            return 0;
         }

         var10000 = var0;
      }

      if (!var1) {
         if (var10000 == Direction.NORTH) {
            return 1;
         }

         var10000 = var0;
      }

      if (!var1) {
         if (var10000 == Direction.SOUTH) {
            return 2;
         }

         var10000 = var0;
      }

      if (!var1) {
         if (var10000 == Direction.EAST) {
            return 3;
         }

         var10000 = var0;
      }

      return var10000 == Direction.WEST ? 4 : -1;
   }

   private static aa.p[] O(aa.u[] var0) {
      int var10000 = (com.larpclient.DecompiledValues.integer(hu.g.T));
      aa.p[] var2 = new aa.p[var0.length];
      boolean var1 = com.larpclient.DecompiledValues.bool(var10000);
      int var3 = 0;

      while (var3 < var0.length) {
         label67: {
            aa.u var4 = var0[var3];
            if (var4 != null) {
               int[][] var5 = new int[5][];
               int[] var6 = new int[5];
               boolean var7 = false;
               boolean var8 = true;
               int var9 = 0;

               label63:
               do {
                  var10000 = var9;

                  label60:
                  while (true) {
                     if (var10000 >= 5) {
                        break label63;
                     }

                     int[] var10 = d(var4.sprites()[var9]);
                     if (var1) {
                        break label67;
                     }

                     if (!var1) {
                        if (var10 == null) {
                           var8 = false;
                           if (!var1) {
                              break label63;
                           }
                        }

                        var6[var9] = (int)Math.round(Math.sqrt(var10.length));
                        var5[var9] = var10;
                     }

                     int[] var11 = var10;
                     int var12 = var11.length;
                     int var13 = 0;

                     while (true) {
                        if (var13 >= var12) {
                           break label60;
                        }

                        int var14 = var11[var13];
                        if (!var1) {
                           var10000 = var14 >>> 24;
                           if (var1) {
                              break;
                           }

                           if (var10000 < 128) {
                              var7 = true;
                              if (!var1) {
                                 break label60;
                              }
                           }

                           var13++;
                        }

                        if (var1) {
                           break label60;
                        }
                     }
                  }

                  var9++;
               } while (!var1);

               if (var8) {
                  var2[var3] = new aa.p(var5, var6, var4.tints(), var7);
               }
            }

            var3++;
         }

         if (var1) {
            break;
         }
      }

      return var2;
   }

   private static int[] d(Identifier var0) {
      boolean var1 = hu.g.T;
      Object var10000 = var0;
      if (!var1) {
         if (var0 == null) {
            return null;
         }

         var10000 = w.computeIfAbsent(var0, var0x -> {
            boolean var10000x = hu.g.T;
            Identifier var2 = Identifier.fromNamespaceAndPath(var0x.getNamespace(), "textures/" + var0x.getPath() + ".png");
            boolean var1x = var10000x;

            try {
               Optional var3 = Minecraft.getInstance().getResourceManager().getResource(var2);
               Object var17 = var3;
               if (!var1x) {
                  if (var3.isEmpty()) {
                     return Optional.empty();
                  }

                  var17 = var3.get();
               }

               InputStream var4 = ((Resource)var17).open();

               Optional var15;
               label171: {
                  Optional var16;
                  try {
                     label161: {
                        NativeImage var5 = NativeImage.read(var4);

                        label162: {
                           try {
                              label163: {
                                 int var6 = Math.min(var5.getWidth(), var5.getHeight());
                                 int var18 = var6;
                                 if (!var1x) {
                                    if (var6 <= 0) {
                                       break label163;
                                    }

                                    var18 = var6;
                                 }

                                 if (!var1x) {
                                    if (var18 > 512) {
                                       break label163;
                                    }

                                    var18 = var6 * var6;
                                 }

                                 int[] var7 = new int[var18];
                                 int var8 = 0;

                                 while (var8 < var6) {
                                    int var9 = 0;

                                    while (true) {
                                       if (var9 < var6) {
                                          var7[var8 * var6 + var9] = var5.getPixel(var9, var8);
                                          if (var1x) {
                                             break;
                                          }

                                          var9++;
                                          if (!var1x) {
                                             continue;
                                          }
                                       }

                                       var8++;
                                       break;
                                    }

                                    if (var1x) {
                                       break;
                                    }
                                 }

                                 var16 = Optional.of(var7);
                                 break label162;
                              }

                              var15 = Optional.empty();
                           } catch (Throwable var12) {
                              if (!var1x && var5 != null) {
                                 try {
                                    var5.close();
                                 } catch (Throwable var11) {
                                    var12.addSuppressed(var11);
                                 }
                              }

                              throw var12;
                           }

                           NativeImage var21 = var5;
                           if (!var1x) {
                              if (var5 == null) {
                                 break label171;
                              }

                              var21 = var5;
                           }

                           var21.close();
                           break label171;
                        }

                        NativeImage var19 = var5;
                        if (!var1x) {
                           if (var5 == null) {
                              break label161;
                           }

                           var19 = var5;
                        }

                        var19.close();
                     }
                  } catch (Throwable var13) {
                     if (!var1x && var4 != null) {
                        try {
                           var4.close();
                        } catch (Throwable var10) {
                           var13.addSuppressed(var10);
                        }
                     }

                     throw var13;
                  }

                  InputStream var20 = var4;
                  if (!var1x) {
                     if (var4 == null) {
                        return var16;
                     }

                     var20 = var4;
                  }

                  var20.close();
                  return var16;
               }

               InputStream var22 = var4;
               if (!var1x) {
                  if (var4 == null) {
                     return var15;
                  }

                  var22 = var4;
               }

               var22.close();
               return var15;
            } catch (IOException | RuntimeException var14) {
               if (!var1x) {
                  if (f) {
                     return Optional.empty();
                  }

                  f = true;
               }

               gw.b("Auto Builder", "Schematic preview could not read {}: {}; drawing map colors for it", var2, var14.toString());
               return Optional.empty();
            }
         }).orElse(null);
      }

      return (int[])var10000;
   }

   private static void V(aa.x var0, Object var1) {
      boolean var10000 = hu.g.T;
      NativeImage var3 = new NativeImage(var0.width(), var0.height(), false);
      int var4 = 0;
      boolean var2 = var10000;

      while (true) {
         if (var4 < var0.height()) {
            if (var2) {
               break;
            }

            int var5 = 0;

            label27: {
               while (var5 < var0.width()) {
                  var3.setPixel(var5, var4, var0.pixels()[var4 * var0.width() + var5]);
                  if (var2) {
                     break label27;
                  }

                  var5++;
                  if (var2) {
                     break;
                  }
               }

               var4++;
            }

            if (!var2) {
               continue;
            }
         }

         Minecraft.getInstance().getTextureManager().register(b, new DynamicTexture(b::toString, var3));
         K = true;
         u = var0;
         V = var1;
         break;
      }
   }

   private static void w() {
      boolean var0;
      label21: {
         var0 = hu.g.T;
         CompletableFuture var10000 = U;
         if (!var0) {
            if (U == null) {
               break label21;
            }

            var10000 = U;
         }

         var10000.cancel(false);
         U = null;
         L = null;
      }

      boolean var1 = K;
      if (!var0) {
         if (!K) {
            return;
         }

         Minecraft.getInstance().getTextureManager().release(b);
         var1 = false;
      }

      K = var1;
      u = null;
      V = null;
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   private static int[] k(pl var0) {
      BlockState var10 = null;
      boolean var10000 = hu.g.T;
      List var2 = var0.A();
      int[] var3 = new int[var2.size()];
      boolean var1 = var10000;
      int var4 = 0;

      while (var4 < var3.length) {
         label48: {
            label47: {
               BlockState var5;
               label46: {
                  try {
                     label56: {
                        var5 = gx.e((String)var2.get(var4));
                        var10 = var5;
                        if (!var1) {
                           if (var5 == null) {
                              break label56;
                           }

                           var10 = var5;
                        }

                        if (var1) {
                           break label47;
                        }

                        if (!var10.isAir()) {
                           break label46;
                        }
                     }
                  } catch (RuntimeException var9) {
                     var3[var4] = -8355712;
                     break label48;
                  }

                  if (!var1) {
                     break label48;
                  }
               }

               try {
                  var10 = var5;
               } catch (RuntimeException var8) {
                  var3[var4] = -8355712;
                  break label48;
               }
            }

            try {
               MapColor var6 = var10.getMapColor(EmptyBlockGetter.INSTANCE, BlockPos.ZERO);
               var3[var4] = var6 == MapColor.NONE ? -4598820 : 0xFF000000 | var6.col;
            } catch (RuntimeException var7) {
               var3[var4] = -8355712;
            }
         }

         var4++;
         if (var1) {
            break;
         }
      }

      return var3;
   }

   public static aa.x L(pl var0, int[] var1, int var2, int var3, int var4) {
      return Y(var0, var1, null, var2, var3, var4);
   }

   static aa.x Y(pl var0, int[] var1, aa.p[] var2, int var3, int var4, int var5) {
      com.larpclient.aa.p var72 = null;
      int[] var70 = null;
      boolean var6 = hu.g.T;
      int var10000 = var0.P();
      if (!var6) {
         if (var10000 == 0) {
            return new aa.x(0, 0, new int[0], 1);
         }

         var10000 = var4;
      }

      if (!var6) {
         if (var10000 < 4) {
            return new aa.x(0, 0, new int[0], 1);
         }

         var10000 = var5;
      }

      label380: {
         if (!var6) {
            if (var10000 < 4) {
               return new aa.x(0, 0, new int[0], 1);
            }

            var10000 = var3;
            if (var6) {
               break label380;
            }

            var10000 = var3 & 1;
         }

         var10000 = var10000 == 1 ? 1 : 0;
      }

      int var7 = var10000;
      int var8 = var0.i();
      int var9 = var0.I();
      int var10 = var0.w();
      var10000 = var7;
      if (!var6) {
         var10000 = var7 != 0 ? var10 : var8;
      }

      int var11 = var10000;
      var10000 = var7;
      if (!var6) {
         var10000 = var7 != 0 ? var8 : var10;
      }

      int var12 = var10000;
      int var13 = 1;

      do {
         long var14 = M(var11, var13);
         long var16 = M(var9, var13);
         long var18 = M(var12, var13);
         label363:
         if ((var14 + var18) * 2L <= var4) {
            long var63 = var14 + var18 + var16 * 2L;
            if (!var6) {
               if (var63 > var5) {
                  break label363;
               }

               var63 = var14 * var16 * var18;
            }

            if (var63 <= 2000000L) {
               break;
            }
         }

         var13++;
      } while (!var6);

      int var49 = M(var11, var13);
      int var15 = M(var9, var13);
      int var50 = M(var12, var13);
      int var17 = 1;

      label352: {
         int var10001;
         while (true) {
            if (var17 < 48) {
               var10000 = var49 + var50;
               var10001 = var17;
               if (var6) {
                  break;
               }

               var10000 *= var17 + 1;
               var10001 = 2;
               if (var6) {
                  break;
               }

               if (var10000 * 2 <= var4) {
                  var10000 = (var49 + var50) * (var17 + 1);
                  if (var6) {
                     break label352;
                  }

                  if (var10000 + var15 * (var17 + 1) * 2 <= var5) {
                     var17++;
                     if (!var6) {
                        continue;
                     }
                  }
               }
            }

            var10000 = var49 * var15;
            var10001 = var50;
            break;
         }

         var10000 *= var10001;
      }

      int[] var51 = new int[var10000];
      int var19 = 0;

      int var20;
      while (true) {
         if (var19 < var0.P()) {
            var20 = var0.i(var19);
            if (var6) {
               break;
            }

            label390: {
               var10000 = var1[var20];
               if (!var6) {
                  if (var10000 == 0) {
                     break label390;
                  }

                  var10000 = var0.F(var19) - var0.K();
               }

               int var22;
               int var24;
               int var25;
               label328: {
                  int var21 = var10000;
                  var22 = var0.Q(var19) - var0.x();
                  int var23 = var0.C(var19) - var0.n();
                  var10000 = var3;
                  if (!var6) {
                     switch (var3 & 3) {
                        case 1:
                           var24 = var10 - 1 - var23;
                           var25 = var21;
                           if (!var6) {
                              break label328;
                           }
                        case 2:
                           var24 = var8 - 1 - var21;
                           var25 = var10 - 1 - var23;
                           if (!var6) {
                              break label328;
                           }
                        case 3:
                           var24 = var23;
                           var25 = var8 - 1 - var21;
                           if (!var6) {
                              break label328;
                           }
                        default:
                           var10000 = var21;
                     }
                  }

                  var24 = var10000;
                  var25 = var23;
               }

               var51[(var22 / var13 * var50 + var25 / var13) * var49 + var24 / var13] = var20 + 1;
            }

            var19++;
            if (!var6) {
               continue;
            }
         }

         var19 = (var49 + var50) * var17 * 2;
         var20 = (var49 + var50) * var17 + var15 * var17 * 2;
         break;
      }

      int[] var52 = new int[var19 * var20];
      int[] var53 = new int[var52.length];
      Arrays.fill(var53, -1);
      byte[] var54 = U(var17);
      int var55 = var17 * 4;
      int var56 = Math.max(1, 2 * var17);
      IdentityHashMap var26 = new IdentityHashMap();
      int var27 = 0;

      while (var27 < var15) {
         int var28 = 0;

         while (true) {
            if (var28 < var50) {
               if (var6) {
                  break;
               }

               int var29 = 0;

               label304: {
                  while (var29 < var49) {
                     int var30 = var51[(var27 * var50 + var28) * var49 + var29];
                     if (var6) {
                        break label304;
                     }

                     label300: {
                        label394: {
                           var10000 = var30;
                           if (!var6) {
                              if (var30 == 0) {
                                 break label394;
                              }

                              var10000 = var30 - 1;
                           }

                           int var31;
                           label293: {
                              int var32;
                              var31 = var10000;
                              var32 = var1[var31];
                              var10000 = var27;
                              label292:
                              if (!var6) {
                                 if (var27 + 1 < var15) {
                                    var70 = var51;
                                    if (var6) {
                                       break label293;
                                    }

                                    if (f(var51[((var27 + 1) * var50 + var28) * var49 + var29], var2)) {
                                       var10000 = var29;
                                       if (var6) {
                                          break label292;
                                       }

                                       if (var29 + 1 < var49) {
                                          var70 = var51;
                                          if (var6) {
                                             break label293;
                                          }

                                          if (f(var51[(var27 * var50 + var28) * var49 + var29 + 1], var2)) {
                                             var10000 = var28;
                                             if (var6) {
                                                break label292;
                                             }

                                             if (var28 + 1 < var50) {
                                                var70 = var51;
                                                if (var6) {
                                                   break label293;
                                                }

                                                if (f(var51[(var27 * var50 + var28 + 1) * var49 + var29], var2)) {
                                                   break label394;
                                                }
                                             }
                                          }
                                       }
                                    }
                                 }

                                 var10000 = 6;
                              }

                              var70 = new int[var10000];
                              var70[0] = var32;
                              var70[1] = E(var32, 80);
                              var70[2] = E(var32, 64);
                              var70[3] = E(var32, 88);
                              var70[4] = E(var32, 71);
                              var70[5] = E(var32, 57);
                           }

                           int[] var33;
                           label270: {
                              var33 = var70;
                              aa.p[] var71 = var2;
                              if (!var6) {
                                 if (var2 == null) {
                                    var72 = null;
                                    break label270;
                                 }

                                 var71 = var2;
                              }

                              var72 = var71[var31];
                           }

                           aa.p var34;
                           int[][] var35;
                           int[] var36;
                           int var37;
                           int var38;
                           label264: {
                              var34 = var72;
                              var35 = null;
                              var36 = null;
                              if (var34 != null) {
                                 var35 = new int[5][];
                                 var36 = new int[5];
                                 var37 = 0;

                                 while (var37 < 5) {
                                    var38 = var34.sizes()[var37];
                                    var10000 = Math.min(var38, var56);
                                    if (var6) {
                                       break label264;
                                    }

                                    int var39 = var10000;
                                    int[] var40 = var34.pixels()[var37];
                                    var35[var37] = var39 == var38 ? var40 : var26.computeIfAbsent(var40, var2x -> x(var2x, var38, var39));
                                    var36[var37] = var39;
                                    var37++;
                                    if (var6) {
                                       break;
                                    }
                                 }
                              }

                              var37 = (var29 - var28 + var50 - 1) * 2 * var17;
                              var38 = (var29 + var28) * var17 + (var15 - 1 - var27) * 2 * var17;
                              var10000 = var29 + var27 + var28;
                           }

                           int var57 = var10000;
                           int var58 = 0;

                           while (var58 < var55) {
                              if (var6) {
                                 break label300;
                              }

                              int var41 = 0;

                              label248: {
                                 while (var41 < var55) {
                                    byte var42 = var54[var58 * var55 + var41];
                                    if (var6) {
                                       break label248;
                                    }

                                    label244: {
                                       label398: {
                                          var10000 = var42;
                                          if (!var6) {
                                             if (var42 == 0) {
                                                break label398;
                                             }

                                             var10000 = var37 + var41;
                                          }

                                          int var43 = var10000;
                                          if (var6) {
                                             break label244;
                                          }

                                          int var44 = var38 + var58;
                                          label237:
                                          if (var43 >= 0) {
                                             var10000 = var44;
                                             if (!var6) {
                                                if (var44 < 0) {
                                                   break label237;
                                                }

                                                var10000 = var43;
                                             }

                                             if (!var6) {
                                                if (var10000 >= var19) {
                                                   break label237;
                                                }

                                                var10000 = var44;
                                             }

                                             if (!var6) {
                                                if (var10000 >= var20) {
                                                   break label237;
                                                }

                                                var10000 = var44 * var19 + var43;
                                             }

                                             int var45 = var10000;
                                             label221:
                                             if (var57 >= var53[var45]) {
                                                int var59;
                                                label219: {
                                                   if (var35 != null) {
                                                      int var47;
                                                      label216: {
                                                         var47 = (var42 - 1) % 3;
                                                         var10000 = var47;
                                                         if (!var6) {
                                                            if (var47 == 0) {
                                                               var10000 = 0;
                                                               break label216;
                                                            }

                                                            var10000 = var47;
                                                         }

                                                         if (!var6) {
                                                            var10000 = var10000 == 1 ? E[var3 & 3] : X[var3 & 3];
                                                         }
                                                      }

                                                      int var48 = var10000;
                                                      var59 = n(var35[var48], var36[var48], var47, var41 + 0.5, var58 + 0.5, var17);
                                                      var10000 = var59;
                                                      if (!var6) {
                                                         if (var59 >>> 24 < 128) {
                                                            break label221;
                                                         }

                                                         var10000 = a(var59, var34.tints()[var48]);
                                                      }

                                                      int var78 = e[var47];
                                                      byte var10002 = var42;
                                                      if (!var6) {
                                                         var10002 = (byte)(var42 > 3 ? 88 : 100);
                                                      }

                                                      var59 = E(var10000, var78 * var10002 / 100);
                                                      if (!var6) {
                                                         break label219;
                                                      }
                                                   }

                                                   var59 = var33[var42 - 1];
                                                }

                                                var53[var45] = var57;
                                                var52[var45] = var59;
                                             }
                                          }
                                       }

                                       var41++;
                                    }

                                    if (var6) {
                                       break;
                                    }
                                 }

                                 var58++;
                              }

                              if (var6) {
                                 break;
                              }
                           }
                        }

                        var29++;
                     }

                     if (var6) {
                        break;
                     }
                  }

                  var28++;
               }

               if (!var6) {
                  continue;
               }
            }

            var27++;
            break;
         }

         if (var6) {
            break;
         }
      }

      return new aa.x(var19, var20, var52, var13);
   }

   private static boolean f(int var0, aa.p[] var1) {
      com.larpclient.aa.p var5 = null;
      boolean var2 = hu.g.T;
      int var10000 = var0;
      if (!var2) {
         if (var0 != 0) {
            label37: {
               aa.p[] var4 = var1;
               if (!var2) {
                  if (var1 == null) {
                     var5 = null;
                     break label37;
                  }

                  var4 = var1;
               }

               var5 = var4[var0 - 1];
            }

            aa.p var3 = var5;
            aa.p var6 = var3;
            if (!var2) {
               if (var3 == null) {
                  return true;
               }

               var6 = var3;
            }

            boolean var7 = var6.seeThrough();
            if (var2) {
               return var7;
            }

            if (var7) {
               return false;
            }

            return true;
         }

         var10000 = 0;
      }

      return com.larpclient.DecompiledValues.bool(var10000);
   }

   static int n(int[] var0, int var1, int var2, double var3, double var5, int var7) {
      double var9;
      double var11;
      label23: {
         boolean var8 = hu.g.T;
         int var10000 = var2;
         if (!var8) {
            if (var2 == 0) {
               double var13 = (var3 - 2 * var7) / (4.0 * var7);
               double var15 = var5 / (2.0 * var7);
               var9 = var15 + var13;
               var11 = var15 - var13;
               if (!var8) {
                  break label23;
               }
            }

            var10000 = var2;
         }

         if (var10000 == 1) {
            var9 = var3 / (2.0 * var7);
            var11 = (var5 - (var7 + var3 / 2.0)) / (2.0 * var7);
            if (!var8) {
               break label23;
            }
         }

         var9 = (var3 - 2 * var7) / (2.0 * var7);
         var11 = (var5 - (2 * var7 - (var3 - 2 * var7) / 2.0)) / (2.0 * var7);
      }

      int var17 = Math.clamp((int)Math.floor(var9 * var1), 0, var1 - 1);
      int var14 = Math.clamp((int)Math.floor(var11 * var1), 0, var1 - 1);
      return var0[var14 * var1 + var17];
   }

   static int[] x(int[] var0, int var1, int var2) {
      long var24 = 0;
      int[] var4 = new int[var2 * var2];
      int var5 = 0;
      boolean var3 = hu.g.T;

      label65:
      while (true) {
         int var10000 = var5;

         label63:
         while (var10000 < var2) {
            int var6 = 0;

            while (var6 < var2) {
               int var7 = var6 * var1 / var2;
               var10000 = var7 + 1;
               if (var3) {
                  continue label63;
               }

               int var8 = Math.max(var10000, (var6 + 1) * var1 / var2);
               int var9 = var5 * var1 / var2;
               int var10 = Math.max(var9 + 1, (var5 + 1) * var1 / var2);
               long var11 = 0L;
               long var13 = 0L;
               long var15 = 0L;
               long var17 = 0L;
               int var19 = 0;
               int var20 = var9;

               label57: {
                  label56: {
                     long var10001;
                     label55:
                     while (true) {
                        if (var20 < var10) {
                           if (var3) {
                              break label56;
                           }

                           int var21 = var7;

                           while (var21 < var8) {
                              int var22 = var0[var20 * var1 + var21];
                              int var23 = var22 >>> 24;
                              var11 += var23;
                              var13 += (long)(var22 >> 16 & 0xFF) * var23;
                              var24 = var15;
                              var10001 = (long)(var22 >> 8 & 0xFF) * var23;
                              if (var3) {
                                 break label55;
                              }

                              var15 += var10001;
                              var17 += (long)(var22 & 0xFF) * var23;
                              var19++;
                              var21++;
                              if (var3) {
                                 break;
                              }
                           }

                           var20++;
                           if (!var3) {
                              continue;
                           }
                        }

                        var24 = var11;
                        var10001 = 0L;
                        break;
                     }

                     if (var24 == var10001) {
                        break label57;
                     }
                  }

                  var4[var5 * var2 + var6] = (int)(var11 / var19) << 24 | (int)(var13 / var11) << 16 | (int)(var15 / var11) << 8 | (int)(var17 / var11);
               }

               var6++;
               if (var3) {
                  break;
               }
            }

            var5++;
            if (var3) {
               return var4;
            }
            continue label65;
         }

         return var4;
      }
   }

   static int a(int var0, int var1) {
      boolean var2 = hu.g.T;
      int var10000 = var1;
      if (!var2) {
         if (var1 == -1) {
            return var0;
         }

         var10000 = (var0 >> 16 & 0xFF) * (var1 >> 16 & 0xFF) / 255;
      }

      int var3 = var10000;
      int var4 = (var0 >> 8 & 0xFF) * (var1 >> 8 & 0xFF) / 255;
      int var5 = (var0 & 0xFF) * (var1 & 0xFF) / 255;
      return var0 & 0xFF000000 | var3 << 16 | var4 << 8 | var5;
   }

   static byte[] U(int var0) {
      int var19 = 0;
      int var15 = 0;
      int var16 = 0;
      int var17 = 0;
      int var2 = var0 * 4;
      boolean var1 = hu.g.T;
      byte[] var3 = new byte[var2 * var2];
      int var4 = 0;

      while (var4 < var2) {
         int var5 = 0;

         while (true) {
            if (var5 < var2) {
               double var6 = var5 + 0.5;
               double var8 = var4 + 0.5;
               int var10 = 0;
               double var12 = Math.abs(var6 - 2 * var0) / (2 * var0) + Math.abs(var8 - var0) / var0;
               if (var1) {
                  break;
               }

               int var11;
               label166: {
                  double var20;
                  double var10000;
                  label151: {
                     label167: {
                        var10000 = var12;
                        var20 = 1.0;
                        if (!var1) {
                           if (var12 <= 1.0) {
                              int var14 = 1;
                              if (!var1) {
                                 var10 = 1;
                                 var14 = (1.0 - var12) * var0 < 0.9 ? 1 : 0;
                              }

                              var11 = var14;
                              if (!var1) {
                                 break label166;
                              }
                           }

                           var10000 = var6;
                           var19 = 2 * var0;
                           if (var1) {
                              break label167;
                           }

                           var20 = var19;
                        }

                        label143: {
                           if (var10000 < var20) {
                              var10000 = var8;
                              var20 = var0;
                              if (var1) {
                                 break label151;
                              }

                              if (var8 >= var20 + var6 / 2.0) {
                                 var10000 = var8;
                                 if (var1) {
                                    break label143;
                                 }

                                 if (var8 <= 3 * var0 + var6 / 2.0) {
                                    var15 = 2;
                                    label135:
                                    if (!var1) {
                                       var10 = 2;
                                       if (!(var6 < 1.0)) {
                                          double var21;
                                          var15 = (var21 = var8 - (var0 + var6 / 2.0) - 1.0) == 0.0 ? 0 : (var21 < 0.0 ? -1 : 1);
                                          if (var1) {
                                             break label135;
                                          }

                                          if (var15 >= 0) {
                                             var15 = 3 * var0;
                                             if (var1) {
                                                break label135;
                                             }

                                             if (!(var15 + var6 / 2.0 - var8 < 1.0)) {
                                                var15 = 0;
                                                break label135;
                                             }
                                          }
                                       }

                                       var15 = 1;
                                    }

                                    var11 = var15;
                                    if (!var1) {
                                       break label166;
                                    }
                                 }
                              }
                           }

                           var10000 = var6;
                        }

                        var19 = 2 * var0;
                     }

                     var20 = var19;
                  }

                  double var22;
                  var16 = (var22 = var10000 - var20) == 0.0 ? 0 : (var22 < 0.0 ? -1 : 1);
                  label120:
                  if (!var1) {
                     if (var16 >= 0) {
                        double var23;
                        var16 = (var23 = var8 - (2 * var0 - (var6 - 2 * var0) / 2.0)) == 0.0 ? 0 : (var23 < 0.0 ? -1 : 1);
                        if (var1) {
                           break label120;
                        }

                        if (var16 >= 0) {
                           double var24;
                           var16 = (var24 = var8 - (4 * var0 - (var6 - 2 * var0) / 2.0)) == 0.0 ? 0 : (var24 < 0.0 ? -1 : 1);
                           if (var1) {
                              break label120;
                           }

                           if (var16 <= 0) {
                              var17 = 3;
                              label111:
                              if (!var1) {
                                 var10 = 3;
                                 if (!(var6 > var2 - 1)) {
                                    double var25;
                                    var17 = (var25 = var8 - (2 * var0 - (var6 - 2 * var0) / 2.0) - 1.0) == 0.0 ? 0 : (var25 < 0.0 ? -1 : 1);
                                    if (var1) {
                                       break label111;
                                    }

                                    if (var17 >= 0) {
                                       var17 = 4 * var0;
                                       if (var1) {
                                          break label111;
                                       }

                                       if (!(var17 - (var6 - 2 * var0) / 2.0 - var8 < 1.0)) {
                                          var17 = 0;
                                          break label111;
                                       }
                                    }
                                 }

                                 var17 = 1;
                              }

                              var11 = var17;
                              if (!var1) {
                                 break label166;
                              }
                           }
                        }
                     }

                     var16 = 0;
                  }

                  var11 = var16;
               }

               label171: {
                  int var18 = var10;
                  if (!var1) {
                     if (var10 == 0) {
                        break label171;
                     }

                     var18 = var11;
                  }

                  if (!var1) {
                     if (var18 == 0) {
                        break label171;
                     }

                     var18 = var0;
                  }

                  if (!var1) {
                     if (var18 < 2) {
                        break label171;
                     }

                     var18 = (byte)(var10 + 3);
                  }

                  var10 = var18;
               }

               var3[var4 * var2 + var5] = (byte)var10;
               var5++;
               if (!var1) {
                  continue;
               }
            }

            var4++;
            break;
         }

         if (var1) {
            break;
         }
      }

      return var3;
   }

   static int E(int var0, int var1) {
      int var2 = (var0 >> 16 & 0xFF) * var1 / 100;
      int var3 = (var0 >> 8 & 0xFF) * var1 / 100;
      int var4 = (var0 & 0xFF) * var1 / 100;
      return var0 & 0xFF000000 | var2 << 16 | var3 << 8 | var4;
   }

   private static int M(int var0, int var1) {
      return (var0 + var1 - 1) / var1;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }

   private record n(pl schematic, int view, int width, int height) {
   }

   record p(int[][] pixels, int[] sizes, int[] tints, boolean seeThrough) {
   }

   record u(Identifier[] sprites, int[] tints) {
   }

   public record x(int width, int height, int[] pixels, int group) {
   }
}
