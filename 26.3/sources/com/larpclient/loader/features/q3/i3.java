package com.larpclient.loader.features.q3;

import com.larpclient.gw;
import com.larpclient.hh;
import com.larpclient.kt;
import com.larpclient.qc;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.nio.channels.Channels;
import java.nio.channels.FileChannel;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Properties;
import java.util.Map.Entry;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.DispenserMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.DispenserBlock;
import net.minecraft.world.level.block.NoteBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.saveddata.maps.MapId;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;

public final class i3 {
   private static  i3 p;
   private final Map<String, kt> u = new LinkedHashMap<>();
   private final Map<String, Boolean> D = new HashMap<>();
   private String P;
   private int t = -1;
   private int v = -1;
   private int A;
   private int Y = -1;
   private String f;
   private boolean g;
   private boolean Q;
   private String H;
   private static  String[] a;
   private static  String[] b;

   private static Path v() {
      return rh.D("dispensers.properties");
   }

   private i3() {
      this.x$V();
   }

   public static i3 G() {
      return p;
   }

   public kt b() {
      boolean var1 = iq.Mk;
      Object var10000 = this;
      if (!var1) {
         if (this.P == null) {
            return null;
         }

         var10000 = this.u.get(this.P);
      }

      return (kt)var10000;
   }

   public kt x() {
      boolean var1 = iq.Mk;
      i3 var10000 = this;
      if (!var1) {
         if (this.g) {
            return kt.e;
         }

         var10000 = this;
      }

      return var10000.b();
   }

   public boolean M() {
      return this.Q;
   }

   public String E() {
      return this.P;
   }

   public int Z() {
      return this.t;
   }

   public boolean X(Minecraft var1, kt var2) {
      boolean var3 = iq.Mk;
      Minecraft var10000 = var1;
      if (!var3) {
         if (var1 == null) {
            return false;
         }

         var10000 = var1;
      }

      if (!var3) {
         if (var10000.player == null) {
            return false;
         }

         var10000 = var1;
      }

      if (!var3) {
         if (var10000.level == null) {
            return false;
         }

         var10000 = var1;
      }

      HitResult var5 = var10000.hitResult;
      boolean var9 = var5 instanceof BlockHitResult;
      if (var3) {
         return var9;
      }

      if (var9) {
         BlockHitResult var4 = (BlockHitResult)var5;
         if (!var3) {
            BlockPos var8 = var4.getBlockPos().immutable();
            BlockState var6 = var1.level.getBlockState(var8);
            boolean var10 = var6.getBlock() instanceof DispenserBlock;
            if (!var3) {
               if (var10) {
                  String var7 = this.E(var1, var8);
                  this.f = var7;
                  return this.u(var7, var2).success();
               }

               var10 = false;
            }

            return var10;
         }
      }

      return false;
   }

   public com.larpclient.loader.features.q3.i3.u L(Minecraft var1) {
      boolean var2 = iq.Mk;
      Minecraft var10000 = var1;
      if (!var2) {
         if (var1 == null) {
            return new com.larpclient.loader.features.q3.i3.u(false, "Look at a dispenser first.");
         }

         var10000 = var1;
      }

      if (!var2) {
         if (var10000.player == null) {
            return new com.larpclient.loader.features.q3.i3.u(false, "Look at a dispenser first.");
         }

         var10000 = var1;
      }

      if (!var2) {
         if (var10000.level == null) {
            return new com.larpclient.loader.features.q3.i3.u(false, "Look at a dispenser first.");
         }

         var10000 = var1;
      }

      HitResult var4 = var10000.hitResult;
      HitResult var5 = var4;
      if (!var2) {
         if (!(var4 instanceof BlockHitResult)) {
            return new com.larpclient.loader.features.q3.i3.u(false, "Look at a dispenser first.");
         }

         var5 = var4;
      }

      BlockHitResult var3 = (BlockHitResult)var5;
      return var1.level.getBlockState(var3.getBlockPos()).getBlock() instanceof DispenserBlock
         ? this.U(this.E(var1, var3.getBlockPos()))
         : new com.larpclient.loader.features.q3.i3.u(false, "Look at a dispenser first.");
   }

   public kt r(Minecraft var1) {
      boolean var2 = iq.Mk;
      Minecraft var10000 = var1;
      if (!var2) {
         if (var1 == null) {
            return null;
         }

         var10000 = var1;
      }

      if (!var2) {
         if (var10000.level == null) {
            return null;
         }

         var10000 = var1;
      }

      HitResult var4 = var10000.hitResult;
      HitResult var5 = var4;
      if (!var2) {
         if (!(var4 instanceof BlockHitResult)) {
            return null;
         }

         var5 = var4;
      }

      BlockHitResult var3 = (BlockHitResult)var5;
      Object var6 = var1.level.getBlockState(var3.getBlockPos());
      if (!var2) {
         if (!(var6.getBlock() instanceof DispenserBlock)) {
            return null;
         }

         var6 = this.u.get(this.E(var1, var3.getBlockPos()));
      }

      return (kt)var6;
   }

   public com.larpclient.loader.features.q3.i3.u h(Minecraft var1, kt var2) {
      boolean var3 = iq.Mk;
      Minecraft var10000 = var1;
      if (!var3) {
         if (var1 == null) {
            return new com.larpclient.loader.features.q3.i3.u(false, "Look at a dispenser first.");
         }

         var10000 = var1;
      }

      if (!var3) {
         if (var10000.player == null) {
            return new com.larpclient.loader.features.q3.i3.u(false, "Look at a dispenser first.");
         }

         var10000 = var1;
      }

      if (!var3) {
         if (var10000.level == null) {
            return new com.larpclient.loader.features.q3.i3.u(false, "Look at a dispenser first.");
         }

         var10000 = var1;
      }

      HitResult var5 = var10000.hitResult;
      HitResult var7 = var5;
      if (!var3) {
         if (!(var5 instanceof BlockHitResult)) {
            return new com.larpclient.loader.features.q3.i3.u(false, "Look at a dispenser first.");
         }

         var7 = var5;
      }

      BlockHitResult var4 = (BlockHitResult)var7;
      if (var1.level.getBlockState(var4.getBlockPos()).getBlock() instanceof DispenserBlock) {
         String var6 = this.E(var1, var4.getBlockPos());
         this.f = var6;
         this.Q = false;
         return this.u(var6, var2);
      } else {
         return new com.larpclient.loader.features.q3.i3.u(false, "Look at a dispenser first.");
      }
   }

   public void V() {
      this.D.clear();
      this.P = null;
      this.t = -1;
      this.Y = -1;
      this.A = 0;
      this.Q = false;
      this.g = false;
      this.H = null;
   }

   public Map<String, kt> U() {
      return Collections.unmodifiableMap(this.u);
   }

   public List<String> e(kt var1) {
      boolean var10000 = iq.Mk;
      ArrayList var3 = new ArrayList();
      boolean var2 = var10000;
      Minecraft var4 = Minecraft.getInstance();
      Minecraft var8 = var4;
      if (!var2) {
         if (var4 == null) {
            return var3;
         }

         var8 = var4;
      }

      if (var8.level != null && var1 != null) {
         String var5 = var4.level.dimension().identifier() + ";";

         for (Entry var7 : this.u.entrySet()) {
            label49: {
               Object var9 = var7;
               if (!var2) {
                  if (var7.getValue() != var1) {
                     break label49;
                  }

                  var9 = var7.getKey();
               }

               if (!var2 && ((String)var9).startsWith(var5)) {
                  var3.add((String)var7.getKey());
               }
            }

            if (var2) {
               break;
            }
         }

         return var3;
      } else {
         return var3;
      }
   }

   public com.larpclient.loader.features.q3.i3.u u(String var1, kt var2) {
      String var8 = null;
      boolean var3 = iq.Mk;
      if (var1 != null) {
         kt var10000 = var2;
         if (!var3) {
            if (var2 == null) {
               return new com.larpclient.loader.features.q3.i3.u(false, "Invalid dispenser assignment.");
            }

            var10000 = this.u.get(var1);
         }

         kt var4 = var10000;
         if (!var3) {
            if (var4 == var2) {
               boolean var6 = this.P();
               return new com.larpclient.loader.features.q3.i3.u(var6, var6 ? "This dispenser is set and saved as " + var2.j + "." : "This dispenser is set, but saving failed.");
            }

            this.u.put(var1, var2);
            this.f = var1;
            this.D.remove(var1);
         }

         if (!this.P()) {
            return new com.larpclient.loader.features.q3.i3.u(false, "Could not save dispenser assignment. Check the Larp log.");
         }

         label37: {
            var10000 = var4;
            if (!var3) {
               if (var4 == null) {
                  var8 = "Dispenser set to " + var2.j + ".";
                  break label37;
               }

               var10000 = var4;
            }

            var8 = "Dispenser moved from " + var10000.j + " to " + var2.j + ".";
         }

         String var5 = var8;
         if (J(var2)) {
            var5 = var5 + " Open it manually to refresh all item templates.";
         }

         return new com.larpclient.loader.features.q3.i3.u(true, var5);
      } else {
         return new com.larpclient.loader.features.q3.i3.u(false, "Invalid dispenser assignment.");
      }
   }

   public com.larpclient.loader.features.q3.i3.u U(String var1) {
      kt var2 = this.u.remove(var1);
      this.D.remove(var1);
      boolean var3 = this.P();
      return new com.larpclient.loader.features.q3.i3.u(
         var3, !var3 ? "Could not save dispenser assignment." : (var2 == null ? "This dispenser was not assigned." : "Removed " + var2.j + " dispenser.")
      );
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void o(Minecraft var1, DispenserMenu var2) {
      i3 var10 = null;
      kt var8 = null;
      boolean var3 = iq.Mk;
      Minecraft var10000 = var1;
      if (!var3) {
         if (var1 == null) {
            return;
         }

         var10000 = var1;
      }

      if (!var3) {
         if (var10000.player == null) {
            return;
         }

         var10000 = var1;
      }

      if (var10000.level != null && var2 != null) {
         boolean var6 = this.Q;
         if (!var3) {
            if (this.Q) {
               return;
            }

            var6 = in.L().isSwapActive();
         }

         if (!var6) {
            String var4;
            label120: {
               var4 = this.j(var1);
               Object var7 = var4;
               if (!var3) {
                  if (var4 == null) {
                     var8 = null;
                     break label120;
                  }

                  var7 = this.u.get(var4);
               }

               var8 = (kt)var7;
            }

            kt var5 = var8;
            if (var5 != null) {
               label113: {
                  int var9 = var2.containerId;
                  if (!var3) {
                     if (var2.containerId != this.Y) {
                        break label113;
                     }

                     var9 = (var4.equals(this.P) ? 1 : 0);
                  }

                  if (var9 != 0) {
                     return;
                  }
               }

               byte var10001;
               var10 = this;
               var10001 = 0;
               label107:
               if (!var3) {
                  this.g = false;
                  this.P = var4;
                  this.t = var2.containerId;
                  this.v = -1;
                  this.Y = var2.containerId;
                  var10 = this;
                  label105:
                  if (!J(var5)) {
                     kt var13 = var5;
                     if (!var3) {
                        if (var5 == kt.d) {
                           break label105;
                        }

                        var13 = var5;
                     }

                     if (!var3) {
                        if (var13 == kt.o) {
                           break label105;
                        }

                        var13 = var5;
                     }

                     if (iv.i(var13) == null) {
                        var10001 = 20;
                        break label107;
                     }
                  }

                  var10001 = 0;
               }

               var10.A = var10001;
               if (!var3) {
                  switch (com.larpclient.loader.features.q3.i3.a.D[var5.ordinal()]) {
                     case 1:
                     case 2:
                        in.q().setContainerContext(var4);
                        if (!var3) {
                           break;
                        }
                     case 3:
                        i0.v().setContainerContext(var4);
                        if (!var3) {
                           break;
                        }
                     case 4:
                        ix.J().setContainerContext(var4);
                        if (!var3) {
                           break;
                        }
                     case 5:
                     case 6:
                        iw.b().setContainerContext(var4);
                        if (!var3) {
                           break;
                        }
                     case 7:
                        ir.Q().setContainerContext(var4);
                        if (!var3) {
                           break;
                        }
                     case 8:
                        i7.d().P(var1, var2);
                  }

                  this.K(var1, var5);
               }

               kt var11 = var5;
               if (!var3) {
                  if (J(var5)) {
                     return;
                  }

                  var11 = var5;
               }

               if (!var3) {
                  if (var11 == kt.o) {
                     return;
                  }

                  var11 = var5;
               }

               if (iv.i(var11) == null) {
                  i3 var12 = this;
                  if (!var3) {
                     if (!this.v(var1, var2, var5)) {
                        return;
                     }

                     var12 = this;
                  }

                  var12.A = 0;
               }
            }
         }
      }
   }

   public void L$V(Minecraft var1) {
      int var14 = 0;
      i3 var19 = null;
      Entry var22 = null;
      label208: {
         boolean var2 = iq.Mk;
         Minecraft var10000 = var1;
         if (!var2) {
            if (var1 == null) {
               break label208;
            }

            var10000 = var1;
         }

         if (!var2) {
            if (var10000.player == null) {
               break label208;
            }

            var10000 = var1;
         }

         if (var10000.level != null) {
            i3 var12 = this;
            if (!var2) {
               this.C(var1);
               this.g(var1);
               if (this.Q) {
                  return;
               }

               var12 = this;
            }

            if (!var12.u.isEmpty()) {
               AbstractContainerMenu var4;
               label187: {
                  label186: {
                     label210: {
                        var4 = var1.player.containerMenu;
                        AbstractContainerMenu var13 = var4;
                        if (!var2) {
                           if (!(var4 instanceof DispenserMenu)) {
                              break label210;
                           }

                           var13 = var4;
                        }

                        DispenserMenu var3 = (DispenserMenu)var13;
                        var14 = var3.containerId;
                        if (var2) {
                           break label187;
                        }

                        if (var3.containerId == this.Y) {
                           break label186;
                        }

                        this.o(var1, var3);
                        if (!var2) {
                           break label186;
                        }
                     }

                     this.Y = -1;
                  }

                  var14 = this.A;
               }

               label172: {
                  label171: {
                     if (!var2) {
                        if (var14 <= 0) {
                           break label171;
                        }

                        var10000 = var1;
                        if (var2) {
                           break label172;
                        }

                        var4 = var1.player.containerMenu;
                        var14 = (var4 instanceof DispenserMenu ? 1 : 0);
                     }

                     label166:
                     if (var14 != 0) {
                        DispenserMenu var8 = (DispenserMenu)var4;
                        kt var16 = var8;
                        if (!var2) {
                           if (var8.containerId != this.t) {
                              break label166;
                           }

                           var16 = this.u.get(this.P);
                        }

                        label159: {
                           label213: {
                              kt var10 = var16;
                              var16 = var10;
                              if (!var2) {
                                 if (var10 == null) {
                                    break label213;
                                 }

                                 var16 = var10;
                              }

                              boolean var18 = J(var16);
                              if (!var2) {
                                 if (var18) {
                                    break label213;
                                 }

                                 var19 = this;
                                 if (var2) {
                                    break label159;
                                 }

                                 var18 = this.v(var1, var8, var10);
                              }

                              if (var18) {
                                 this.A = 0;
                                 if (!var2) {
                                    if (var10 != kt.T) {
                                       break label166;
                                    }

                                    hh.Q(
                                       "Blackjack",
                                       "Templates imported manually from " + this.P + " - registry now holds " + in.q().countTemplates() + " cards"
                                    );
                                 }

                                 if (!var2) {
                                    break label166;
                                 }
                              }
                           }

                           var19 = this;
                        }

                        var19.A--;
                     }
                  }

                  var10000 = var1;
               }

               String var9 = var10000.level.dimension().identifier() + ";";

               for (Entry var5 : new LinkedHashMap<>(this.u).entrySet()) {
                  String var6 = (String)var5.getKey();
                  if (var6.startsWith(var9)) {
                     BlockPos var7 = this.y(var6);
                     var10000 = var7;
                     if (!var2) {
                        if (var7 == null) {
                           continue;
                        }

                        var10000 = (Minecraft)var5.getValue();
                     }

                     label130: {
                        label216: {
                           if (!var2) {
                              if (var10000 == kt.K) {
                                 break label216;
                              }

                              var10000 = (Minecraft)var5.getValue();
                           }

                           label217: {
                              if (!var2) {
                                 if (var10000 == kt.T) {
                                    break label216;
                                 }

                                 var10000 = var5;
                                 if (var2) {
                                    break label217;
                                 }

                                 var10000 = (Minecraft)var5.getValue();
                              }

                              if (var10000 == kt.J) {
                                 break label216;
                              }

                              var10000 = (Minecraft)var5.getValue();
                           }

                           if (!var2) {
                              if (var10000 == kt.b) {
                                 break label216;
                              }

                              var10000 = (Minecraft)var5.getValue();
                           }

                           if (!var2) {
                              if (var10000 == kt.q) {
                                 break label216;
                              }

                              var10000 = (Minecraft)var5.getValue();
                           }

                           label219: {
                              if (!var2) {
                                 if (var10000 == kt.N) {
                                    break label216;
                                 }

                                 var22 = var5;
                                 if (var2) {
                                    break label219;
                                 }

                                 var10000 = (Minecraft)var5.getValue();
                              }

                              if (var10000 == kt.D) {
                                 break label216;
                              }

                              var22 = var5.getValue();
                           }

                           if (!J((kt)var22)) {
                              break label130;
                           }
                        }

                        this.t(var1, var7, var1.level.getBlockState(var7));
                        if (!var2) {
                           continue;
                        }
                     }

                     if (var2) {
                        break;
                     }
                  }
               }

               return;
            }

            return;
         }
      }

      this.Q = false;
      this.g = false;
   }

   private void C(Minecraft var1) {
      boolean var2 = iq.Mk;
      String var3 = var1.level.dimension().identifier().toString();
      if (!var2) {
         if (var3.equals(this.H)) {
            return;
         }

         this.D.clear();
         this.x$V();
      }

      this.H = var3;
   }

   public void t(Minecraft var1, BlockPos var2, BlockState var3) {
      boolean var15 = false;
      boolean var4 = iq.Mk;
      Minecraft var10000 = var1;
      if (!var4) {
         if (var1 == null) {
            return;
         }

         var10000 = var1;
      }

      if (!var4) {
         if (!var10000.isSameThread()) {
            return;
         }

         var10000 = var1;
      }

      if (!var4) {
         if (var10000.player == null) {
            return;
         }

         var10000 = var1;
      }

      if (var10000.level != null) {
         String var5;
         kt var6;
         label236: {
            label257: {
               this.C(var1);
               var5 = this.E(var1, var2);
               var6 = this.u.get(var5);
               kt var14 = var6;
               if (!var4) {
                  if (var6 == kt.T) {
                     break label257;
                  }

                  var14 = var6;
               }

               if (!var4) {
                  if (var14 == kt.J) {
                     break label257;
                  }

                  var14 = var6;
               }

               if (!var4) {
                  if (var14 == kt.K) {
                     break label257;
                  }

                  var14 = var6;
               }

               if (!var4) {
                  if (var14 == kt.b) {
                     break label257;
                  }

                  var14 = var6;
               }

               if (!var4) {
                  if (var14 == kt.q) {
                     break label257;
                  }

                  var14 = var6;
               }

               if (!var4) {
                  if (var14 == kt.N) {
                     break label257;
                  }

                  var14 = var6;
               }

               if (!var4) {
                  if (var14 == kt.D) {
                     break label257;
                  }

                  var14 = var6;
               }

               var15 = J(var14);
               if (var4) {
                  break label236;
               }

               if (!var15) {
                  return;
               }
            }

            var15 = var3.getBlock() instanceof DispenserBlock;
         }

         label196: {
            label258: {
               if (!var4) {
                  if (!var15) {
                     break label258;
                  }

                  var15 = this.c(var3);
               }

               if (var4) {
                  break label196;
               }

               if (var15) {
                  var15 = true;
                  break label196;
               }
            }

            var15 = false;
         }

         boolean var7 = var15;
         if (this.Z(var5, var7)) {
            i2 var8 = i2.D();
            if (!this.Q && var8 != null) {
               kt var16 = var6;
               if (!var4) {
                  if (J(var6)) {
                     boolean var19 = var8.L();
                     if (!var4) {
                        if (!var19) {
                           return;
                        }

                        var19 = r.w().V;
                     }

                     if (var19) {
                        boolean var13 = var6 == kt.Q;
                        hh.Q("Paper", (var13 ? "Host" : "Viewer") + " dispenser trigger detected at " + var5);
                        r.w().i(var1, var13, var2);
                        return;
                     }

                     return;
                  }

                  var16 = var6;
               }

               if (!var4) {
                  if (var16 == kt.T) {
                     in var12 = in.q();
                     if (!var4) {
                        if (!var12.isSwapActive()) {
                           var12.setContainerContext(var5);
                        }

                        ru.W().Q(var1, false);
                     }

                     return;
                  }

                  var16 = var6;
               }

               if (!var4) {
                  if (var16 == kt.J) {
                     n.y().N(var2, var3);
                     ru.W().Q(var1, true);
                     return;
                  }

                  var16 = var6;
               }

               label272: {
                  if (!var4) {
                     if (var16 == kt.b) {
                        break label272;
                     }

                     var16 = var6;
                  }

                  if (!var4) {
                     if (var16 == kt.q) {
                        break label272;
                     }

                     var16 = var6;
                  }

                  if (!var4) {
                     if (var16 == kt.N) {
                        ir var10 = ir.Q();
                        if (!var4) {
                           if (!var10.isSwapActive()) {
                              var10.setContainerContext(var5);
                           }

                           i4.Z().w(var1, var10);
                        }

                        return;
                     }

                     var16 = var6;
                  }

                  if (var16 == kt.D) {
                     i0.v().F();
                     return;
                  }

                  boolean var17 = var8.L();
                  if (!var4) {
                     if (!var17) {
                        return;
                     }

                     var17 = com.larpclient.loader.features.q3.b.x().F;
                  }

                  if (var17) {
                     ix var9 = ix.J();
                     if (!var4) {
                        if (var9.isSwapBusy()) {
                           return;
                        }

                        var9.setContainerContext(var5);
                        var9.Y(var1);
                     }

                     return;
                  }

                  return;
               }

               iw var11;
               label157: {
                  var11 = iw.b();
                  iw var18 = var11;
                  if (!var4) {
                     if (var11.isSwapActive()) {
                        break label157;
                     }

                     var18 = var11;
                  }

                  var18.setContainerContext(var5);
               }

               r7.m().t(var1, var11, var6 == kt.b ? com.larpclient.loader.features.q3.r7.w.o : com.larpclient.loader.features.q3.r7.w.c);
            }
         }
      }
   }

   public boolean u(kt var1) {
      boolean var2 = iq.Mk;
      i3 var10000 = this;
      if (!var2) {
         if (this.Q) {
            return false;
         }

         var10000 = this;
      }

      boolean var3 = var10000.e(var1).isEmpty();
      return var2 ? var3 : !var3;
   }

   private boolean Z(String var1, boolean var2) {
      boolean var10000 = iq.Mk;
      Boolean var4 = this.D.put(var1, var2);
      boolean var3 = var10000;
      var10000 = var2;
      if (!var3) {
         if (!var2) {
            return false;
         }

         var10000 = Boolean.TRUE.equals(var4);
      }

      return var3 ? var10000 : !var10000;
   }

   public String Y(kt var1) {
      Minecraft var11 = null;
      i3 var13 = null;
      boolean var10000 = iq.Mk;
      Minecraft var3 = Minecraft.getInstance();
      boolean var2 = var10000;
      Minecraft var10 = var3;
      if (!var2) {
         if (var3 == null) {
            return null;
         }

         var10 = var3;
      }

      if (var10.level != null && var1 != null) {
         String var4;
         label82: {
            String var5;
            var4 = var3.level.dimension().identifier() + ";";
            var5 = null;
            var11 = var3;
            label46:
            if (!var2) {
               if (var3.player != null) {
                  var11 = var3;
                  if (var2) {
                     break label46;
                  }

                  label53:
                  if (var3.player.containerMenu instanceof DispenserMenu var6) {
                     var10000 = (boolean)var6;
                     if (!var2) {
                        if (var6.containerId != this.t) {
                           break label53;
                        }

                        var13 = this;
                        if (var2) {
                           break label82;
                        }

                        var10000 = (boolean)this.u.get(this.P);
                     }

                     if (var10000 == var1) {
                        var13 = this;
                        break label82;
                     }
                  }
               }

               var11 = var3;
            }

            HitResult var9 = var11.hitResult;
            HitResult var14 = var9;
            if (!var2) {
               if (!(var9 instanceof BlockHitResult)) {
                  return this.d(var1, var4, var3.player == null ? null : new Vec3(var3.player.getX(), var3.player.getY(), var3.player.getZ()), var5);
               }

               var14 = var9;
            }

            BlockHitResult var7 = (BlockHitResult)var14;
            if (var7.getType() == Type.BLOCK) {
               var5 = this.E(var3, var7.getBlockPos());
            }

            return this.d(var1, var4, var3.player == null ? null : new Vec3(var3.player.getX(), var3.player.getY(), var3.player.getZ()), var5);
         }

         String var15 = var13.P;
         return this.d(var1, var4, var3.player == null ? null : new Vec3(var3.player.getX(), var3.player.getY(), var3.player.getZ()), var15);
      } else {
         return null;
      }
   }

   String d(kt var1, String var2, Vec3 var3, String var4) {
      double var16 = 0;
      double var18 = 0;
      String var6 = null;
      boolean var10000 = iq.Mk;
      double var7 = Double.MAX_VALUE;
      Iterator var9 = this.u.entrySet().iterator();
      boolean var5 = var10000;

      while (var9.hasNext()) {
         Entry var10 = (Entry)var9.next();
         String var14 = var10;
         if (!var5) {
            if (var10.getValue() != var1) {
               continue;
            }

            var14 = (String)var10.getKey();
         }

         if (var14.startsWith(var2)) {
            BlockPos var11 = this.y((String)var10.getKey());
            if (var11 != null) {
               label60: {
                  Vec3 var15 = var3;
                  if (!var5) {
                     if (var3 == null) {
                        var16 = 0.0;
                        break label60;
                     }

                     var15 = var3;
                  }

                  var16 = var15.distanceToSqr(Vec3.atCenterOf(var11));
               }

               double var12 = var16;
               var14 = (String)var10.getKey();
               if (!var5) {
                  if (var14.equals(var4) && var12 <= 64.0) {
                     return var4;
                  }

                  var14 = var6;
               }

               label53: {
                  if (!var5) {
                     label50: {
                        if (var14 != null) {
                           var18 = var12;
                           if (var5) {
                              break label50;
                           }

                           if (!(var12 < var7)) {
                              break label53;
                           }
                        }

                        var18 = var12;
                     }

                     var7 = var18;
                     var14 = (String)var10.getKey();
                  }

                  var6 = var14;
               }

               if (var5) {
                  break;
               }
            }
         }
      }

      return var6;
   }

   public BlockPos z(String var1) {
      return var1 == null ? null : this.y(var1);
   }

   public boolean j(kt var1, double var2) {
      int var10000 = (iq.Mk ? 1 : 0);
      Minecraft var5 = Minecraft.getInstance();
      boolean var4 = (var10000 != 0);
      Minecraft var9 = var5;
      if (!var4) {
         if (var5 == null) {
            return false;
         }

         var9 = var5;
      }

      if (!var4) {
         if (var9.player == null) {
            return false;
         }

         var9 = var5;
      }

      if (var9.level != null && var1 != null) {
         BlockPos var6 = this.W(var1);
         if (var6 == null) {
            return false;
         }

         double var7 = var5.player.distanceToSqr(var6.getX() + 0.5, var6.getY() + 0.5, var6.getZ() + 0.5);
         double var11;
         var10000 = (var11 = var7 - var2 * var2) == 0.0 ? 0 : (var11 < 0.0 ? -1 : 1);
         if (!var4) {
            var10000 = var10000 <= 0 ? 1 : 0;
         }

         return (var10000 != 0);
      } else {
         return false;
      }
   }

   public void Y(int var1) {
      i3 var14 = null;
      boolean var10000 = iq.Mk;
      Minecraft var3 = Minecraft.getInstance();
      boolean var2 = var10000;
      Minecraft var8 = var3;
      if (!var2) {
         if (var3 == null) {
            return;
         }

         var8 = var3;
      }

      if (var8.player != null && var1 == this.t) {
         AbstractContainerMenu var5 = var3.player.containerMenu;
         AbstractContainerMenu var9 = var5;
         if (!var2) {
            if (!(var5 instanceof DispenserMenu)) {
               return;
            }

            var9 = var5;
         }

         DispenserMenu var4 = (DispenserMenu)var9;
         kt var10 = var4;
         if (!var2) {
            if (var4.containerId != var1) {
               return;
            }

            var10 = this.u.get(this.P);
         }

         kt var7 = var10;
         var10 = var7;
         if (!var2) {
            if (var7 == kt.i) {
               ik.K().W(var3, var4, this.z(this.P));
            }

            var10 = var7;
         }

         iv var6 = iv.i(var10);
         if (!var2) {
            if (var6 == null) {
               label120: {
                  var10 = var7;
                  if (!var2) {
                     if (var7 == kt.d) {
                        break label120;
                     }

                     var10 = var7;
                  }

                  if (!var2) {
                     if (var10 == kt.o) {
                        break label120;
                     }

                     var10 = var7;
                  }

                  if (!var2) {
                     if (var10 == kt.e) {
                        i7.d().P(var3, var4);
                        return;
                     }

                     var10 = var7;
                  }

                  label109: {
                     int var13 = (J(var10) ? 1 : 0);
                     if (!var2) {
                        if (var13 == 0) {
                           return;
                        }

                        var14 = this;
                        if (var2) {
                           break label109;
                        }

                        var13 = this.v;
                     }

                     if (var13 == var1) {
                        return;
                     }

                     this.v = var1;
                     r.w().d(var3, var4);
                     var14 = this;
                  }

                  if (var14.v(var3, var4, var7)) {
                     hh.Q(
                        "Paper",
                        (var7 == kt.Q ? "Host" : "Viewer") + " templates refreshed from manually opened dispenser " + this.P
                     );
                  }

                  return;
               }

               this.v(var3, var4, var7);
               return;
            }

            var6.B(var3, var4, this.z(this.P));
         }
      }
   }

   public void w(int var1, int var2) {
      int var10000 = (iq.Mk ? 1 : 0);
      Minecraft var4 = Minecraft.getInstance();
      boolean var3 = (var10000 != 0);
      Minecraft var9 = var4;
      if (!var3) {
         if (var4 == null) {
            return;
         }

         var9 = var4;
      }

      if (var9.player != null) {
         var10000 = var1;
         if (!var3) {
            if (var1 != this.t) {
               return;
            }

            var10000 = var2;
         }

         if (!var3) {
            if (var10000 < 0) {
               return;
            }

            var10000 = var2;
         }

         if (var10000 < 9) {
            AbstractContainerMenu var6 = var4.player.containerMenu;
            AbstractContainerMenu var11 = var6;
            if (!var3) {
               if (!(var6 instanceof DispenserMenu)) {
                  return;
               }

               var11 = var6;
            }

            DispenserMenu var5 = (DispenserMenu)var11;
            var10000 = var5.containerId;
            if (!var3) {
               if (var5.containerId != var1) {
                  return;
               }

               var10000 = (J(this.b()) ? 1 : 0);
            }

            if (var10000 != 0) {
               ItemStack var8 = var5.getSlot(var2).getItem();
               if (!var8.isEmpty() && r.w().v(this.b() == kt.Q, var2, var8)) {
                  i2 var7 = i2.D();
                  i2 var13 = var7;
                  if (!var3) {
                     if (var7 == null) {
                        return;
                     }

                     var13 = var7;
                  }

                  var13.P();
               }

               return;
            }
         }
      }
   }

   private static boolean J(kt var0) {
      boolean var1 = iq.Mk;
      kt var10000 = var0;
      if (!var1) {
         if (var0 == kt.Q) {
            return true;
         }

         var10000 = var0;
      }

      return var10000 == kt.f;
   }

   private void K(Minecraft var1, kt var2) {
      int var10000 = (iq.Mk ? 1 : 0);
      i2 var4 = i2.D();
      boolean var3 = (var10000 != 0);
      if (var4 != null && var2 != null) {
         var10000 = (var4.L() ? 1 : 0);
         if (!var3) {
            if (var10000 == 0) {
               return;
            }

            var10000 = com.larpclient.loader.features.q3.i3.a.D[var2.ordinal()];
         }

         switch (var10000) {
            case 9:
            case 10:
               var4.u(qc.X);
               if (!var3) {
                  break;
               }
            case 11:
               var4.u(qc.j);
               if (!var3) {
                  break;
               }
            case 12:
               var4.u(qc.K);
               if (!var3) {
                  break;
               }
            case 1:
               var4.u(qc.u);
               if (!var3) {
                  break;
               }
            case 2:
               var4.u(qc.q);
               if (!var3) {
                  break;
               }
            case 3:
               var4.u(qc.W);
               if (!var3) {
                  break;
               }
            case 4:
               var4.u(qc.S);
               if (!var3) {
                  break;
               }
            case 5:
            case 6:
               var4.u(qc.F);
               if (!var3) {
                  break;
               }
            case 7:
               var4.u(qc.d);
               if (!var3) {
                  break;
               }
            case 8:
               var4.u(qc.E);
               if (!var3) {
                  break;
               }
            case 13:
               var4.u(qc.N);
               if (!var3) {
                  break;
               }
            case 14:
               var4.u(qc.l);
               if (!var3) {
                  break;
               }
            case 15:
               var4.u(qc.y);
         }
      }
   }

   private String j(Minecraft var1) {
      java.lang.String var18 = null;
      net.minecraft.resources.Identifier var20 = null;
      Minecraft var21 = null;
      String var22 = null;
      boolean var2;
      i3 var17;
      label96: {
         label99: {
            HitResult var4 = var1.hitResult;
            var2 = iq.Mk;
            HitResult var10000 = var4;
            if (!var2) {
               if (!(var4 instanceof BlockHitResult)) {
                  break label99;
               }

               var10000 = var4;
            }

            BlockHitResult var3 = (BlockHitResult)var10000;
            var17 = this;
            if (var2) {
               break label96;
            }

            String var14 = this.E(var1, var3.getBlockPos());
            if (var1.level.getBlockState(var3.getBlockPos()).getBlock() instanceof DispenserBlock) {
               return this.u.containsKey(var14) ? var14 : null;
            }
         }

         var17 = this;
      }

      var18 = var17.f;
      label86:
      if (!var2) {
         label84: {
            label83: {
               label82:
               if (var17.f != null) {
                  var17 = this;
                  if (!var2) {
                     if (!this.u.containsKey(this.f)) {
                        break label82;
                     }

                     var17 = this;
                  }

                  BlockPos var12 = var17.y(this.f);
                  var20 = var1.level.dimension().identifier();
                  if (var2) {
                     break label84;
                  }

                  String var15 = var20 + ";";
                  if (var12 != null) {
                     var18 = this.f;
                     if (var2) {
                        break label86;
                     }

                     if (this.f.startsWith(var15)) {
                        var21 = var1;
                        if (var2) {
                           break label83;
                        }

                        if (var1.player.distanceToSqr(var12.getX() + 0.5, var12.getY() + 0.5, var12.getZ() + 0.5) <= 64.0) {
                           return this.f;
                        }
                     }
                  }
               }

               var21 = var1;
            }

            var20 = var21.level.dimension().identifier();
         }

         var18 = var20 + ";";
      }

      String var13 = var18;
      String var16 = null;
      double var5 = 64.0;
      Iterator var7 = this.u.keySet().iterator();

      while (true) {
         if (var7.hasNext()) {
            var22 = (String)var7.next();
            if (var2) {
               break;
            }

            String var8 = var22;
            if (!var8.startsWith(var13)) {
               continue;
            }

            BlockPos var9 = this.y(var8);
            if (var9 == null) {
               continue;
            }

            label58: {
               double var10 = var1.player.distanceToSqr(var9.getX() + 0.5, var9.getY() + 0.5, var9.getZ() + 0.5);
               if (!var2) {
                  if (!(var10 < var5)) {
                     break label58;
                  }

                  var5 = var10;
               }

               var16 = var8;
            }

            if (!var2) {
               continue;
            }
         }

         var22 = var16;
         break;
      }

      return var22;
   }

   private void g(Minecraft var1) {
      boolean var11 = false;
      i3 var12 = null;
      String var13 = null;
      boolean var2 = iq.Mk;
      Minecraft var10000 = var1;
      if (!var2) {
         if (var1.gui.screen() != null) {
            return;
         }

         var10000 = var1;
      }

      HitResult var4 = var10000.hitResult;
      if (!var2) {
         if (var4 instanceof BlockHitResult var3) {
            if (var2) {
               return;
            }

            if (var3.getType() == Type.BLOCK) {
               Block var8 = var1.level.getBlockState(var3.getBlockPos()).getBlock();
               Block var9 = var8;
               if (!var2) {
                  if (var8 instanceof NoteBlock) {
                     this.g = true;
                     this.Q = false;
                     return;
                  }

                  var9 = var8;
               }

               if (!(var9 instanceof DispenserBlock)) {
                  this.Q = false;
                  return;
               }

               String var5;
               label80: {
                  label79: {
                     this.g = false;
                     var5 = this.E(var1, var3.getBlockPos());
                     n var6 = n.y();
                     n var10 = var6;
                     if (!var2) {
                        if (!var6.t()) {
                           break label79;
                        }

                        var10 = var6;
                     }

                     if (var10.w() && this.b() == kt.J) {
                        var11 = true;
                        break label80;
                     }
                  }

                  var11 = false;
               }

               boolean var10001;
               label70: {
                  label96: {
                     boolean var7 = var11;
                     var10001 = this.u.containsKey(var5);
                     if (!var2) {
                        if (var10001) {
                           break label96;
                        }

                        var10001 = var7;
                     }

                     if (var2) {
                        break label70;
                     }

                     if (!var10001) {
                        var10001 = true;
                        break label70;
                     }
                  }

                  var10001 = false;
               }

               label97: {
                  this.Q = var10001;
                  if (!var2) {
                     if (!this.u.containsKey(var5)) {
                        return;
                     }

                     var12 = this;
                     var13 = var5;
                     if (var2) {
                        break label97;
                     }

                     this.f = var5;
                  }

                  if (var5.equals(this.P)) {
                     return;
                  }

                  var12 = this;
                  var13 = var5;
               }

               var12.P = var13;
               this.t = -1;
               this.A = 0;
               return;
            }
         }

         this.Q = false;
      }
   }

   // $VF: Unable to simplify switch on enum
   // $VF: Could not properly define all variable types!
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private boolean v(Minecraft var1, DispenserMenu var2, kt var3) {
      boolean var4 = iq.Mk;

      int var5 = switch (com.larpclient.loader.features.q3.i3.a.D[var3.ordinal()]) {
         case 1 -> this.P(var2, in.q(), new int[]{1, 3, 4, 5, 6, 7, 8, 9, 10});
         case 2 -> n.y().Q();
         case 3 -> this.P(var2);
         case 4 -> this.E(var2, ix.J(), 9);
         case 5, 6 -> this.E(var2, iw.b(), 9);
         case 7 -> this.P(var2, ir.Q(), new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9});
         case 8, 12, 13, 14 -> 0;
         case 9 -> this.A(var2, true);
         case 10 -> this.A(var2, false);
         case 11 -> this.T(var2);
         case 15 -> this.c(var2);
         default -> throw new MatchException(null, null);
      };
      int var8 = var5;
      if (!var4) {
         if (var5 > 0) {
            label41: {
               i2 var6 = i2.D();
               i2 var9 = var6;
               if (!var4) {
                  if (var6 == null) {
                     break label41;
                  }

                  var9 = var6;
               }

               var9.P();
            }

            if (var3 == kt.o) {
               i_ var7 = i_.d();
               hh.Q(
                  "Russian Roulette",
                  "Loaded dispenser: normal="
                     + new ItemStack(var7.g).getHoverName().getString()
                     + ", trigger="
                     + new ItemStack(var7.u).getHoverName().getString()
               );
            }

            return true;
         }

         var8 = 0;
      }

      return (var8 != 0);
   }

   private int A(DispenserMenu var1, boolean var2) {
      net.minecraft.world.item.ItemStack var14 = null;
      ItemStack[] var4 = new ItemStack[9];
      byte var10000 = (byte)(iq.Mk ? 1 : 0);
      Arrays.fill(var4, ItemStack.EMPTY);
      int var5 = 0;
      boolean var3 = (var10000 != 0);
      int var6 = 0;
      Iterator var7 = var1.slots.iterator();

      while (true) {
         if (var7.hasNext()) {
            Slot var8 = (Slot)var7.next();
            if (var3) {
               break;
            }

            Slot var13 = var8;
            if (!var3) {
               if (!c(var8)) {
                  continue;
               }

               var13 = var8;
            }

            if (!var3) {
               if (var13.getContainerSlot() < 0) {
                  continue;
               }

               var13 = var8;
            }

            if (!var3) {
               if (var13.getContainerSlot() > 8) {
                  continue;
               }

               var13 = var8;
            }

            label114: {
               if (!var3) {
                  if (!var13.hasItem()) {
                     var14 = ItemStack.EMPTY;
                     break label114;
                  }

                  var13 = var8;
               }

               var14 = var13.getItem().copyWithCount(1);
            }

            ItemStack var9 = var14;
            var4[var8.getContainerSlot()] = var9;
            var5++;
            if (!var9.isEmpty()) {
               var6++;
            }

            if (!var3) {
               continue;
            }
         }

         if (var3) {
            return var5;
         }

         if (var5 >= 9) {
            if (var3) {
               return var6;
            }

            if (var6 > 0) {
               r var10 = r.w();
               byte var11 = 0;
               int var12 = 0;

               label87: {
                  while (true) {
                     if (var12 < var4.length) {
                        if (var3) {
                           break;
                        }

                        label132: {
                           var10000 = (byte)(var4[var12].isEmpty() ? 1 : 0);
                           if (!var3) {
                              if (var10000 != 0) {
                                 break label132;
                              }

                              var10000 = (byte)(var10.v(var2, var12, var4[var12]) ? 1 : 0);
                           }

                           if (!var3) {
                              if (var10000 == 0) {
                                 break label132;
                              }

                              var10000 = 1;
                           }

                           var11 = var10000;
                        }

                        var12++;
                        if (!var3) {
                           continue;
                        }
                     }

                     var10000 = var11;
                     if (var3) {
                        break label87;
                     }

                     if (var11 != 0) {
                        gw.C(
                           "Rig",
                           "Paper: learned {} items from the {} table ({})",
                           new Object[]{var6, var2 ? "host" : "viewer", var10.d() ? "shared by both tables" : "this table only"}
                        );
                     }
                     break;
                  }

                  var10000 = var11;
               }

               if (!var3) {
                  var10000 = (byte)(var10000 != 0 ? var6 : 0);
               }

               return var10000;
            }
         }
         break;
      }

      return 0;
   }

   private int T(DispenserMenu var1) {
      boolean var2 = iq.Mk;
      byte var10000 = (byte)(r4.u().l(Minecraft.getInstance(), this.z(this.P), var1) ? 1 : 0);
      if (!var2) {
         var10000 = (byte)(var10000 != 0 ? 9 : 0);
      }

      return var10000;
   }

   private int E(DispenserMenu var1, in var2, int var3) {
      int var5 = 0;
      boolean var4 = iq.Mk;
      Iterator var6 = var1.slots.iterator();

      while (true) {
         if (var6.hasNext()) {
            Slot var7 = (Slot)var6.next();
            if (var4) {
               break;
            }

            Slot var10000 = var7;
            if (!var4) {
               if (!c(var7)) {
                  continue;
               }

               var10000 = var7;
            }

            if (!var4) {
               if (!var10000.hasItem()) {
                  continue;
               }

               var10000 = var7;
            }

            if (!var4) {
               if (!var10000.getItem().is(Items.FILLED_MAP)) {
                  continue;
               }

               var10000 = var7;
            }

            ItemStack var8;
            MapId var9;
            int var10;
            label93: {
               label94: {
                  var8 = var10000.getItem();
                  var9 = (MapId)var8.getComponents().get(DataComponents.MAP_ID);
                  var10 = q(var8.getHoverName().getString(), var3);
                  int var12 = var10;
                  if (!var4) {
                     if (var10 >= 1) {
                        break label93;
                     }

                     var10000 = var7;
                     if (var4) {
                        break label94;
                     }

                     var12 = var7.getContainerSlot();
                  }

                  if (var12 < 0) {
                     break label93;
                  }

                  var10000 = var7;
               }

               int var14 = var10000.getContainerSlot();
               if (!var4) {
                  if (var14 >= var3) {
                     break label93;
                  }

                  var14 = var7.getContainerSlot() + 1;
               }

               var10 = var14;
            }

            label63:
            if (var9 != null) {
               int var15 = var10;
               if (!var4) {
                  if (var10 < 1) {
                     break label63;
                  }

                  var15 = var10;
               }

               if (!var4) {
                  if (var15 > var3) {
                     break label63;
                  }

                  var2.setTemplateForValue(var10, var9);
                  var15 = (var2 instanceof ix ? 1 : 0);
               }

               if (var15 != 0) {
                  String var11 = var8.getHoverName().getString().replaceAll("[\\p{Cntrl}]", " ");
                  hh.y(
                     "HigherLower Template import slot="
                        + var7.getContainerSlot()
                        + " mapId="
                        + var9.id()
                        + " displayedName="
                        + var11.substring(0, Math.min(var11.length(), 120))
                        + " chosenValue="
                        + var10
                  );
               }

               var5++;
            }

            if (!var4) {
               continue;
            }
         }

         var2.scanCurrentContainerTemplateSlots(Minecraft.getInstance());
         break;
      }

      return var5;
   }

   private int P(DispenserMenu var1) {
      Slot var11 = null;
      i0 var3 = i0.v();
      int var4 = 0;
      int var5 = 0;
      boolean var2 = iq.Mk;

      while (true) {
         if (var5 < 9) {
            if (var2) {
               break;
            }

            label80: {
               label79:
               if (var5 != 4) {
                  Slot var6 = null;
                  Iterator var10000 = var1.slots.iterator();

                  label76: {
                     label75:
                     while (true) {
                        Iterator var7 = var10000;

                        while (true) {
                           if (!var7.hasNext()) {
                              break label76;
                           }

                           var10000 = var7;
                           if (var2) {
                              break;
                           }

                           Slot var8 = (Slot)var7.next();
                           var11 = var8;
                           if (!var2) {
                              if (!c(var8)) {
                                 continue;
                              }

                              var11 = var8;
                           }

                           if (var2) {
                              break label75;
                           }

                           if (var11.getContainerSlot() == var5) {
                              var11 = var8;
                              break label75;
                           }
                        }
                     }

                     var6 = var11;
                  }

                  Object var12 = var6;
                  if (!var2) {
                     if (var6 == null) {
                        break label79;
                     }

                     var12 = var6;
                  }

                  if (!var2) {
                     if (!var12.hasItem()) {
                        break label79;
                     }

                     var12 = var6;
                  }

                  if (!var2) {
                     if (!var12.getItem().is(Items.FILLED_MAP)) {
                        break label79;
                     }

                     var12 = var6.getItem().getComponents().get(DataComponents.MAP_ID);
                  }

                  MapId var9 = (MapId)var12;
                  if (var2) {
                     break label80;
                  }

                  int var10 = var5 + 1;
                  if (var9 != null) {
                     var3.setTemplateForValue(var10, var9);
                     var4++;
                  }
               }

               var5++;
            }

            if (!var2) {
               continue;
            }
         }

         var3.scanCurrentContainerTemplateSlots(Minecraft.getInstance());
         var3.clearQueue();
         var3.R();
         break;
      }

      return var4;
   }

   private int P(DispenserMenu var1, in var2, int[] var3) {
      int var5 = 0;
      boolean var4 = iq.Mk;
      Iterator var6 = var1.slots.iterator();

      while (true) {
         if (var6.hasNext()) {
            Slot var7 = (Slot)var6.next();
            if (var4) {
               break;
            }

            Slot var10000 = var7;
            if (!var4) {
               if (!c(var7)) {
                  continue;
               }

               var10000 = var7;
            }

            if (!var4) {
               if (!var10000.hasItem()) {
                  continue;
               }

               var10000 = var7;
            }

            if (!var4) {
               if (!var10000.getItem().is(Items.FILLED_MAP)) {
                  continue;
               }

               var10000 = var7;
            }

            int var8 = var10000.getContainerSlot();
            int var10 = var8;
            if (!var4) {
               if (var8 < 0) {
                  continue;
               }

               var10 = var8;
            }

            if (var10 >= var3.length) {
               continue;
            }

            label48: {
               MapId var9 = (MapId)var7.getItem().getComponents().get(DataComponents.MAP_ID);
               if (!var4) {
                  if (var9 == null) {
                     break label48;
                  }

                  var2.setTemplateForValue(var3[var8], var9);
               }

               var5++;
            }

            if (!var4) {
               continue;
            }
         }

         var2.scanCurrentContainerTemplateSlots(Minecraft.getInstance());
         break;
      }

      return var5;
   }

   private int c(DispenserMenu var1) {
      boolean var2 = iq.Mk;
      byte var10000 = (byte)(i_.d().a(Minecraft.getInstance(), this.z(this.P), var1) ? 1 : 0);
      if (!var2) {
         var10000 = (byte)(var10000 != 0 ? 9 : 0);
      }

      return var10000;
   }

   private static boolean c(Slot var0) {
      boolean var1 = iq.Mk;
      Slot var10000 = var0;
      if (!var1) {
         if (var0 == null) {
            return false;
         }

         var10000 = var0;
      }

      return var1 ? var10000.container instanceof Inventory : !(var10000.container instanceof Inventory);
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   private static int q(String var0, int var1) {
      boolean var2 = iq.Mk;
      String var10000 = var0;
      if (!var2) {
         if (var0 == null) {
            return -1;
         }

         var10000 = var0.toLowerCase(Locale.ROOT);
      }

      String var3;
      label54: {
         var3 = var10000;
         var10000 = var3;
         String var10001 = ".*\\b(ace|a)\\b.*";
         if (!var2) {
            if (var3.matches(var10001)) {
               return 1;
            }

            var10000 = var3;
            if (var2) {
               break label54;
            }

            var10001 = ".*\\b(jack|queen|king|j|q|k)\\b.*";
         }

         if (var10000.matches(var10001)) {
            return Math.min(10, var1);
         }

         var10000 = "(?<!\\d)(10|[1-9])(?!\\d)";
      }

      Matcher var4 = Pattern.compile(var10000).matcher(var3);
      Matcher var9 = var4;
      label37:
      if (var2) {
         try {
            int var5 = Integer.parseInt(var9.group(1));
            int var10 = var5;
            if (!var2) {
               var10 = var5 <= var1 ? var5 : -1;
            }

            return var10;
         } catch (NumberFormatException var6) {
            return -1;
         }
      } else {
         if (!var4.find()) {
            return -1;
         }

         try {
            var9 = var4;
            break label37;
         } catch (NumberFormatException var7) {
            return -1;
         }
      }
   }

   private boolean c(BlockState var1) {
      boolean var2 = iq.Mk;
      BlockState var10000 = var1;
      if (!var2) {
         if (var1 == null) {
            return false;
         }

         var10000 = var1;
      }

      BooleanProperty var10001 = BlockStateProperties.TRIGGERED;
      if (!var2) {
         if (!var10000.hasProperty(BlockStateProperties.TRIGGERED)) {
            return false;
         }

         var10000 = var1;
         var10001 = BlockStateProperties.TRIGGERED;
      }

      boolean var3 = (Boolean)var10000.getValue(var10001);
      return var2 ? var3 : var3;
   }

   public String E(Minecraft var1, BlockPos var2) {
      return var1.level.dimension().identifier() + ";" + var2.getX() + ";" + var2.getY() + ";" + var2.getZ();
   }

   private BlockPos y(String var1) {
      try {
         String[] var2 = var1.split(";");
         return var2.length == 4 ? new BlockPos(Integer.parseInt(var2[1]), Integer.parseInt(var2[2]), Integer.parseInt(var2[3])) : null;
      } catch (Exception var3) {
         return null;
      }
   }

   public BlockPos W(kt var1) {
      return this.z(this.Y(var1));
   }

   private void x$V() {
      if (v() != null && Files.exists(v())) {
         Properties var1 = new Properties();

         try (BufferedReader var2 = Files.newBufferedReader(v())) {
            var1.load(var2);
            LinkedHashMap var3 = new LinkedHashMap();

            for (String var5 : var1.stringPropertyNames()) {
               kt var6 = kt.l(var1.getProperty(var5));
               if (var6 != null) {
                  var3.put(var5, var6);
               }
            }

            this.u.clear();
            this.u.putAll(var3);
         } catch (Exception var9) {
            gw.b("Rig", "Could not load dispenser assignments from {}: {}", new Object[]{v(), var9.getMessage()});
         }
      }
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   private boolean P() {
      boolean var28 = false;
      boolean var1 = iq.Mk;
      if (v() == null) {
         return false;
      }

      Properties var2 = new Properties();
      Iterator var3 = this.u.entrySet().iterator();

      while (true) {
         if (var3.hasNext()) {
            Entry var4 = (Entry)var3.next();
            var2.setProperty((String)var4.getKey(), ((kt)var4.getValue()).C);
            if (var1) {
               break;
            }

            if (!var1) {
               continue;
            }
         }

         try {
            Files.createDirectories(v().getParent());
            break;
         } catch (Exception var15) {
            gw.b("Rig", "Could not save dispenser assignments to {}: {}", new Object[]{v(), var15.getMessage()});
            return false;
         }
      }

      try {
         Path var20 = v().resolveSibling(v().getFileName() + ".tmp");
         FileChannel var21 = FileChannel.open(var20, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING, StandardOpenOption.WRITE);

         try {
            label155: {
               OutputStream var5 = Channels.newOutputStream(var21);

               try (OutputStreamWriter var6 = new OutputStreamWriter(var5, StandardCharsets.ISO_8859_1)) {
                  var2.store(var6, "Assigned casino game dispensers");
                  var6.flush();
                  var21.force(true);
               } catch (Throwable var16) {
                  if (!var1 && var5 != null) {
                     try {
                        var5.close();
                     } catch (Throwable var11) {
                        var16.addSuppressed(var11);
                     }
                  }

                  throw var16;
               }

               OutputStream var10000 = var5;
               if (!var1) {
                  if (var5 == null) {
                     break label155;
                  }

                  var10000 = var5;
               }

               var10000.close();
            }
         } catch (Throwable var18) {
            if (!var1 && var21 != null) {
               try {
                  var21.close();
               } catch (Throwable var10) {
                  var18.addSuppressed(var10);
               }
            }

            throw var18;
         }

         label132: {
            FileChannel var26 = var21;
            if (!var1) {
               if (var21 == null) {
                  break label132;
               }

               var26 = var21;
            }

            var26.close();
         }

         try {
            Files.move(var20, v(), StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
         } catch (Exception var13) {
            Files.move(var20, v(), StandardCopyOption.REPLACE_EXISTING);
         }

         Properties var22 = new Properties();
         BufferedReader var23 = Files.newBufferedReader(v());

         Map var27;
         label158: {
            try {
               var27 = var22;
               if (var1) {
                  break label158;
               }

               var22.load(var23);
            } catch (Throwable var17) {
               if (!var1 && var23 != null) {
                  try {
                     var23.close();
                  } catch (Throwable var9) {
                     var17.addSuppressed(var9);
                  }
               }

               throw var17;
            }

            if (var23 != null) {
               var23.close();
            }

            var27 = this.u;
         }

         Iterator var24 = var27.entrySet().iterator();

         while (true) {
            if (var24.hasNext()) {
               Entry var25 = (Entry)var24.next();
               var28 = ((kt)var25.getValue()).C.equalsIgnoreCase(var22.getProperty((String)var25.getKey(), ""));
               if (var1) {
                  break;
               }

               if (!var28) {
                  throw new IOException("verification failed for " + (String)var25.getKey());
               }

               if (!var1) {
                  continue;
               }
            }

            var28 = true;
            break;
         }

         return var28;
      } catch (Exception var19) {
         gw.b("Rig", "Could not save dispenser assignments to {}: {}", new Object[]{v(), var19.getMessage()});
         return false;
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   public static class u { public u(Object... args) {} 
    public static java.lang.String message(Object... args) { return null; }

    public static <T> T success(Object... args) { return null; }
}
}
