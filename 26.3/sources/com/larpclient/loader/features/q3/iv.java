package com.larpclient.loader.features.q3;

import com.larpclient.hh;
import com.larpclient.kt;
import com.larpclient.q3;
import com.larpclient.loader.features.q3.rg.s;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.inventory.DispenserMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.equipment.Equippable;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.DispenserBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;

public final class iv {
   public static  iv p;
   public static  iv f;
   private final boolean n;
   private final rg H = new rg();
   private final rj v = new rj();
   private final ItemStack[] i = new ItemStack[5];
   private int[] d = new int[9];
   private final Set<UUID> m = new HashSet<>();
   private final Set<UUID> D = new HashSet<>();
   private final Set<String> J = new HashSet<>();
   private BlockPos g;
   private ClientLevel e;
   private DispenserMenu k;
   private boolean O;
   private boolean C;
   private int L = 1;
   private int R;
   private String M = "Open the assigned dispenser to detect armor";
   private String Q = "";
   private static  String[] a;
   private static  String[] b;

   private void J(DispenserMenu var1, String var2) {
      java.lang.StringBuilder var9 = null;
      java.lang.String var7 = null;
      String var10 = null;
      StringBuilder var8 = null;
      boolean var10000 = iq.Mk;
      StringBuilder var4 = new StringBuilder();
      int var5 = 0;
      boolean var3 = var10000;

      while (true) {
         if (var5 < 9) {
            int var6 = this.H.f(var5);
            var8 = var4;
            if (var3) {
               break;
            }

            int var11;
            label38: {
               var9 = var4.append(" v").append(var5 + 1).append("->p").append(var6 + 1).append(" real=");
               iv var10001 = this;
               if (!var3) {
                  var9 = var9.append(this.w(var1.getSlot(var6).getItem())).append(" shown=");
                  if (var1.getSlot(var6).getItem().isEmpty()) {
                     var11 = -1;
                     break label38;
                  }

                  var10001 = this;
               }

               var11 = var10001.H.X("stock:" + var6, -1);
            }

            var9.append(var11);
            var5++;
            if (!var3) {
               continue;
            }
         }

         var8 = var4;
         break;
      }

      label29: {
         var7 = var8.toString();
         var10 = var2;
         label28:
         if (!var3) {
            if (var2.equals("snapshot")) {
               var10 = var7;
               if (var3) {
                  break label28;
               }

               if (var7.equals(this.Q)) {
                  break label29;
               }
            }

            var10 = this.K() + " " + var2 + " sync=" + var1.containerId + var7;
         }

         q3.z(var10);
      }

      this.Q = var7;
   }

   iv(boolean var1) {
      this.n = var1;
      Arrays.fill(this.i, ItemStack.EMPTY);
   }

   public static iv m() {
      boolean var0 = iq.Mk;
      iv var10000 = p;
      if (!var0) {
         var10000 = p.O ? p : f;
      }

      return var10000;
   }

   public static iv i(kt var0) {
      boolean var1 = iq.Mk;
      kt var10000 = var0;
      if (!var1) {
         if (var0 == kt.t) {
            return p;
         }

         var10000 = var0;
      }

      return var10000 == kt.H ? f : null;
   }

   private kt Q() {
      return this.n ? kt.t : kt.H;
   }

   public int J() {
      boolean var1 = iq.Mk;
      int var10000 = (this.n ? 1 : 0);
      if (!var1) {
         var10000 = this.n ? 3 : 4;
      }

      return var10000;
   }

   public boolean S() {
      return this.O;
   }

   public int H() {
      return this.L;
   }

   public String e() {
      return this.M;
   }

   public String K() {
      return this.n ? "Horse Racing" : "Armor Game";
   }

   public String k(int var1) {
      boolean var2 = iq.Mk;
      int var10000 = var1;
      if (!var2) {
         if (var1 < 1) {
            return "";
         }

         var10000 = var1;
      }

      if (!var2) {
         if (var10000 > this.J()) {
            return "";
         }

         if (var2) {
            return this.i[var1].getHoverName().getString();
         }

         var10000 = (this.i[var1].isEmpty() ? 1 : 0);
      }

      if (var10000 != 0) {
         byte var4 = (byte)(this.n ? 1 : 0);
         if (!var2) {
            if (this.n) {
               return "Horse " + var1;
            }

            var4 = 5;
         }

         String[] var5 = new String[var4];
         var5[0] = "";
         var5[1] = "Helmet";
         var5[2] = "Chestplate";
         var5[3] = "Leggings";
         var5[4] = "Boots";
         return var5[var1];
      } else {
         return this.i[var1].getHoverName().getString();
      }
   }

   public void n(int var1) {
      boolean var2 = iq.Mk;
      int var10000 = var1;
      if (!var2) {
         if (var1 < 1) {
            return;
         }

         var10000 = var1;
      }

      if (var10000 <= this.J()) {
         this.L = var1;
      }
   }

   public String U() {
      boolean var1 = iq.Mk;
      iv var10000 = this;
      if (!var1) {
         if (!this.O) {
            return "1";
         }

         var10000 = this;
      }

      if (!var1) {
         if (var10000.L == this.J()) {
            return "off";
         }

         var10000 = this;
      }

      return Integer.toString(var10000.L + 1);
   }

   public String T(int var1) {
      boolean var2 = iq.Mk;
      int var10000 = (this.n ? 1 : 0);
      if (!var2) {
         if (this.n) {
            return this.k(var1);
         }

         var10000 = var1;
      }
      return switch (var10000) {
         case 1 -> "Helmet";
         case 2 -> "Chestplate";
         case 3 -> "Leggings";
         case 4 -> "Boots";
         default -> "";
      };
   }

   public void B(boolean var1) {
      boolean var2 = iq.Mk;
      iv var10000 = this;
      if (!var2) {
         if (this.O == var1) {
            return;
         }

         this.O = var1;
         var10000 = this;
      }

      var10000.u(Minecraft.getInstance());
   }

   private boolean B() {
      boolean var1 = iq.Mk;
      iv var10000 = this;
      if (!var1) {
         if (this.g == null) {
            return false;
         }

         var10000 = this;
      }

      boolean var2 = var10000.i[1].isEmpty();
      return var1 ? var2 : !var2;
   }

   private static boolean S(ItemStack var0, ItemStack var1) {
      boolean var2 = iq.Mk;
      Object var10000 = var0;
      if (!var2) {
         if (var0.isEmpty()) {
            return false;
         }

         var10000 = var1;
      }

      if (!var2) {
         if (var10000.isEmpty()) {
            return false;
         }

         var10000 = var0;
      }

      if (!var2) {
         if (!var10000.is(var1.getItem())) {
            return false;
         }

         var10000 = var0.get(DataComponents.CUSTOM_NAME);
      }

      boolean var3 = Objects.equals(var10000, var1.get(DataComponents.CUSTOM_NAME));
      return var2 ? var3 : var3;
   }

   private int w(ItemStack var1) {
      int var3 = 1;
      boolean var2 = iq.Mk;

      byte var10000;
      while (true) {
         if (var3 <= this.J()) {
            var10000 = (byte)(S(var1, this.i[var3]) ? 1 : 0);
            if (var2) {
               break;
            }

            if (var2) {
               return var10000;
            }

            if (var10000 != 0) {
               return var3;
            }

            var3++;
            if (!var2) {
               continue;
            }
         }

         var10000 = -1;
         break;
      }

      return var10000;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   boolean i(ItemStack[] var1) {
      boolean var24 = false;
      ItemStack var21 = null;
      ItemStack[] var23 = null;
      ItemStack[] var26 = null;
      boolean var27 = false;
      int var10000 = (iq.Mk ? 1 : 0);
      ItemStack[] var3 = new ItemStack[5];
      boolean var2 = (var10000 != 0);
      Arrays.fill(var3, ItemStack.EMPTY);
      int[] var4 = new int[9];
      int var5 = 0;
      var10000 = var1.length;
      if (!var2) {
         if (var10000 != 9) {
            throw new IllegalArgumentException("Expected nine dispenser slots");
         }

         var10000 = 0;
      }

      int var6 = var10000;

      label268: {
         label261: {
            label269: {
               while (true) {
                  label257:
                  if (var6 < 9) {
                     ItemStack var7 = var1[var6];
                     if (var2) {
                        var6 = 1;
                        break;
                     }

                     var10000 = (this.n ? 1 : 0);
                     if (!var2) {
                        if (!this.n) {
                           if (!var2) {
                              if (var7.isEmpty()) {
                                 var6++;
                                 if (!var2) {
                                    continue;
                                 }
                                 break label257;
                              }

                              var10000 = var7.getCount();
                           } else {
                              var10000 = var7.getCount();
                           }
                        } else {
                           var10000 = var7.getCount();
                        }
                     }

                     if (!var2) {
                        if (var10000 != 1) {
                           throw new IllegalArgumentException(this.n ? "Use three horse armor types, three of each (one per slot)" : "Use one helmet, chestplate, leggings and boots");
                        }

                        var10000 = (this.n ? 1 : 0);
                     }

                     int var8;
                     label246: {
                        if (!var2) {
                           if (var10000 != 0) {
                              int var20 = (BuiltInRegistries.ITEM.getKey(var7.getItem()).getPath().endsWith("_horse_armor") ? 1 : 0);
                              if (!var2) {
                                 if (var20 == 0) {
                                    throw new IllegalArgumentException("Horse Racing requires horse armor");
                                 }

                                 var20 = 1;
                              }

                              var8 = var20;

                              label241: {
                                 while (var8 <= var5) {
                                    var21 = var7;
                                    if (var2) {
                                       break label269;
                                    }

                                    var20 = (S(var7, var3[var8]) ? 1 : 0);
                                    if (var2) {
                                       break label241;
                                    }

                                    if (var20 != 0) {
                                       var20 = var8;
                                       break label241;
                                    }

                                    var8++;
                                    if (var2) {
                                       var20 = var8;
                                       break label241;
                                    }
                                 }

                                 var20 = var8;
                              }

                              if (!var2) {
                                 if (var20 > 3) {
                                    throw new IllegalArgumentException("Use exactly three horse armor types");
                                 }

                                 var20 = Math.max(var5, var8);
                              }

                              var5 = var20;
                              if (!var2) {
                                 var23 = var3;
                                 break label246;
                              }

                              var10000 = m(var7);
                           } else {
                              var10000 = m(var7);
                           }
                        }

                        var8 = var10000;
                        if (!var2) {
                           if (var8 < 1) {
                              throw new IllegalArgumentException("Use one piece for each armor slot; leave other slots empty");
                           }

                           var23 = var3;
                           if (!var2) {
                              if (!var3[var8].isEmpty()) {
                                 throw new IllegalArgumentException("Use one piece for each armor slot; leave other slots empty");
                              }

                              var23 = var3;
                           }
                        } else {
                           if (var8 == 0) {
                              throw new IllegalArgumentException("Use one piece for each armor slot; leave other slots empty");
                           }

                           var23 = var3;
                        }
                     }

                     var23[var8] = var7.copyWithCount(1);
                     var4[var6] = var8;
                     var6++;
                     if (!var2) {
                        continue;
                     }
                  }

                  if (!var2) {
                     if (this.n) {
                        int[] var11 = Arrays.stream(var4).map(var0 -> var0 - 1).toArray();
                        rj.A(var11);
                        int[] var13 = new int[4];
                        byte var15 = 1;
                        int var9 = 1;

                        while (var9 <= 3) {
                           var13[var9] = this.w(var3[var9]);
                           if (!var2) {
                              if (var2) {
                                 var24 = Arrays.equals(var13, var4);
                                 break label268;
                              }

                              if (var13[var9] < 1) {
                                 var15 = 0;
                              }

                              var9++;
                           }

                           if (var2) {
                              break;
                           }
                        }

                        byte var25 = var15;
                        if (!var2) {
                           if (var15 == 0) {
                              break label261;
                           }

                           var25 = 5;
                        }

                        ItemStack[] var16 = new ItemStack[var25];
                        Arrays.fill(var16, ItemStack.EMPTY);
                        int var10 = 1;

                        while (true) {
                           if (var10 <= 3) {
                              var26 = var16;
                              if (var2) {
                                 break;
                              }

                              var16[var13[var10]] = var3[var10];
                              var10++;
                              if (!var2) {
                                 continue;
                              }
                           }

                           var10 = 0;

                           while (var10 < 9) {
                              var4[var10] = var13[var4[var10]];
                              if (var2) {
                                 break label261;
                              }

                              var10++;
                              if (var2) {
                                 break;
                              }
                           }

                           var26 = var16;
                           break;
                        }

                        var3 = (var26 ? 1 : 0);
                        break label261;
                     }

                     var6 = 1;
                  } else {
                     var6 = (this.n ? 1 : 0);
                  }
                  break;
               }

               if (var6 > 4) {
                  break label261;
               }

               var21 = var3[var6];
            }

            while (true) {
               var24 = var21.isEmpty();
               if (var2) {
                  break label268;
               }

               if (var24) {
                  throw new IllegalArgumentException("Armor Game needs all four armor pieces");
               }

               if (var2 || ++var6 > 4) {
                  break;
               }

               var21 = var3[var6];
            }
         }

         var24 = Arrays.equals(this.d, var4);
      }

      if (!var2) {
         var24 = !var24;
      }

      boolean var12 = var24;
      int var14 = 1;

      while (true) {
         if (var14 <= this.J()) {
            var27 = var12;
            if (var2) {
               break;
            }

            boolean var10001 = ItemStack.isSameItemSameComponents(this.i[var14], var3[var14]);
            if (!var2) {
               var10001 = !var10001;
            }

            var12 |= var10001;
            var14++;
            if (!var2) {
               continue;
            }
         }

         System.arraycopy(var3, 0, this.i, 0, 5);
         this.d = var4;
         var27 = var12;
         break;
      }

      return var27;
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public void B(Minecraft var1, DispenserMenu var2, BlockPos var3) {
      IllegalArgumentException var19 = null;
      ItemStack[] var23 = null;
      boolean var31 = false;
      int var33 = 0;
      int var34 = 0;
      ItemStack[] var35 = null;
      int var36 = 0;
      iv var38 = null;
      boolean var4 = iq.Mk;
      Minecraft var10000 = var1;
      if (!var4) {
         if (var1 == null) {
            return;
         }

         var10000 = var1;
      }

      if (var10000.player != null && var3 != null) {
         label226: {
            label237: {
               iv var30 = this;
               if (!var4) {
                  if (this.e != var1.level) {
                     break label237;
                  }

                  var30 = this;
               }

               var31 = Objects.equals(var30.g, var3);
               if (var4) {
                  break label226;
               }

               if (var31) {
                  var31 = false;
                  break label226;
               }
            }

            var31 = true;
         }

         boolean var5 = var31;
         if (!var4) {
            if (var5) {
               Arrays.fill(this.i, ItemStack.EMPTY);
               this.d = new int[9];
               this.g = var3;
               this.e = var1.level;
               this.u(var1);
            }

            this.k = var2;
         }

         ItemStack[] var6 = new ItemStack[9];
         int var7 = 0;

         label214: {
            while (true) {
               if (var7 < 9) {
                  var6[var7] = var2.getSlot(var7).getItem();
                  if (var4) {
                     break;
                  }

                  var7++;
                  if (!var4) {
                     continue;
                  }
               }

               iv var32 = this;
               if (!var4) {
                  if (!this.B()) {
                     break;
                  }

                  var32 = this;
               }

               var33 = (var32.H.J() ? 1 : 0);
               if (var4) {
                  break label214;
               }

               if (var33 != 0) {
                  var33 = 1;
                  break label214;
               }
               break;
            }

            var33 = 0;
         }

         var7 = var33;
         ItemStack[] var8 = var6;
         int var9 = var8.length;
         int var10 = 0;

         int var12;
         int var25;
         label193: {
            while (true) {
               if (var10 < var9) {
                  ItemStack var11 = var8[var10];
                  if (var4) {
                     break;
                  }

                  if (!var4) {
                     label175:
                     if (!var11.isEmpty()) {
                        var34 = var11.getCount();
                        label181:
                        if (!var4) {
                           if (var34 == 1) {
                              var34 = this.w(var11);
                              if (var4) {
                                 break label181;
                              }

                              if (var34 >= 1) {
                                 break label175;
                              }
                           }

                           var34 = 0;
                        }

                        var7 = var34;
                     }

                     var10++;
                  }

                  if (!var4) {
                     continue;
                  }
               }

               if (!var4) {
                  if (var7 != 0) {
                     this.t(var1);
                     var8 = var6;
                     var9 = var8.length;
                     var10 = 0;

                     while (true) {
                        if (var10 < var9) {
                           ItemStack var26 = var8[var10];
                           if (var4) {
                              break;
                           }

                           var12 = this.w(var26);
                           if (!var4) {
                              if (var12 > 0) {
                                 this.i[var12] = var26.copyWithCount(1);
                              }

                              var10++;
                           }

                           if (!var4) {
                              continue;
                           }
                        }

                        this.M = "Refreshed armor; retained displayed slots";
                        break;
                     }

                     return;
                  }

                  try {
                     this.i(var6);
                  } catch (IllegalArgumentException var17) {
                     var19 = var17;
                     var9 = (((this.B() ? 1 : 0) != 0) ? 1 : 0);
                     var23 = var6;
                     var25 = var23.length;
                     var12 = 0;
                     break label193;
                  }
               }

               try {
                  this.u(var1);
                  this.k = var2;
                  break;
               } catch (IllegalArgumentException var16) {
                  var19 = var16;
                  var9 = (((this.B() ? 1 : 0) != 0) ? 1 : 0);
                  var23 = var6;
                  var25 = var23.length;
                  var12 = 0;
                  break label193;
               }
            }

            try {
               this.M = "Detected " + (this.n ? "9 horse armor slots" : "4 armor pieces and their slots");
               hh.Q(this.K(), this.M);
               return;
            } catch (IllegalArgumentException var15) {
               var19 = var15;
               var9 = (this.B() ? 1 : 0);
               var23 = var6;
               var25 = var23.length;
               var12 = 0;
            }
         }

         while (true) {
            if (var12 < var25) {
               var35 = var23;
               if (var4) {
                  break;
               }

               ItemStack var13 = var23[var12];
               if (!var4) {
                  label145:
                  if (!var13.isEmpty()) {
                     var36 = var13.getCount();
                     label151:
                     if (!var4) {
                        if (var36 == 1) {
                           var36 = this.w(var13);
                           if (var4) {
                              break label151;
                           }

                           if (var36 >= 1) {
                              break label145;
                           }
                        }

                        var36 = 0;
                     }

                     var9 = var36;
                  }

                  var12++;
               }

               if (!var4) {
                  continue;
               }
            }

            int var37 = var9;
            if (!var4) {
               if (var9 == 0) {
                  this.M = var19.getMessage();
                  var35 = this.i;
                  break;
               }

               this.t(var1);
               var23 = var6;
               var25 = var23.length;
               var37 = 0;
            }

            var12 = var37;

            while (true) {
               if (var12 < var25) {
                  ItemStack var29 = var23[var12];
                  var38 = this;
                  if (var4) {
                     break;
                  }

                  int var14 = this.w(var29);
                  if (!var4) {
                     if (var14 > 0) {
                        this.i[var14] = var29.copyWithCount(1);
                     }

                     var12++;
                  }

                  if (!var4) {
                     continue;
                  }
               }

               var38 = this;
               break;
            }

            var38.M = "Tracking active round; detected occupied slots";
            return;
         }

         Arrays.fill(var35, ItemStack.EMPTY);
         this.d = new int[9];
         this.u(var1);
         hh.Q(this.K(), "Not ready: " + this.M);
      }
   }

   public void j(Minecraft var1) {
      boolean var2;
      iv var5;
      label56: {
         label59: {
            var2 = iq.Mk;
            Minecraft var10000 = var1;
            if (!var2) {
               if (var1 == null) {
                  break label59;
               }

               var10000 = var1;
            }

            ClientLevel var4 = var10000.level;
            if (!var2) {
               if (var10000.level == null) {
                  break label59;
               }

               var5 = this;
               if (var2) {
                  break label56;
               }

               var4 = this.e;
            }

            if (var4 == var1.level) {
               i3 var3 = i3.G();
               if (!var2) {
                  label38: {
                     if (this.g != null) {
                        var5 = this;
                        if (var2) {
                           break label38;
                        }

                        if (!Objects.equals(this.g, var3.W(this.Q()))) {
                           this.g = null;
                           Arrays.fill(this.i, ItemStack.EMPTY);
                           this.d = new int[9];
                           this.u(var1);
                        }
                     }

                     var5 = this;
                  }

                  var5.t(var1);
               }

               return;
            }
         }

         this.g = null;
         var5 = this;
      }

      ClientLevel var7;
      label32: {
         Minecraft var10001 = var1;
         if (!var2) {
            if (var1 == null) {
               var7 = null;
               break label32;
            }

            var10001 = (byte)(var1 ? 1 : 0);
         }

         var7 = var10001.level;
      }

      var5.e = var7;
      Arrays.fill(this.i, ItemStack.EMPTY);
      this.d = new int[9];
      this.u(var1);
   }

   private void u(Minecraft var1) {
      iv var10 = null;
      Minecraft var12 = null;
      Entity var15 = null;
      this.v.g();
      byte var10000 = (byte)(iq.Mk ? 1 : 0);
      this.H.l(this.d);
      this.m.clear();
      this.D.clear();
      boolean var2 = (var10000 != 0);
      this.J.clear();
      this.k = null;
      this.R = ThreadLocalRandom.current().nextInt(2520);
      Minecraft var9 = var1;
      if (!var2) {
         if (var1 == null) {
            return;
         }

         var9 = var1;
      }

      if (var9.player != null) {
         int var3 = 0;

         while (true) {
            if (var3 < 38) {
               var10 = this;
               if (var2) {
                  break;
               }

               label123: {
                  if (!var2) {
                     if (this.w(this.Z(var1, var3)) <= 0) {
                        break label123;
                     }

                     var10 = this;
                  }

                  var10.J.add("player:" + var3);
               }

               var3++;
               if (!var2) {
                  continue;
               }
            }

            var10 = this;
            break;
         }

         label114: {
            label140: {
               var10000 = (byte)(var10.n ? 1 : 0);
               if (!var2) {
                  if (var10.n != false) {
                     break label140;
                  }

                  var10000 = 1;
               }

               var3 = var10000;

               while (var3 <= 4) {
                  var12 = var1;
                  if (var2) {
                     break label114;
                  }

                  if (!var2 && !var1.player.getItemBySlot(r(var3)).isEmpty()) {
                     this.J.add("worn:" + var3);
                  }

                  var3++;
                  if (var2) {
                     break;
                  }
               }
            }

            var12 = var1;
         }

         if (!var2) {
            if (var12.level == null) {
               return;
            }

            var12 = var1;
         }

         label85:
         for (Object var13 : var12.level.entitiesForRendering()) {
            label144: {
               label145: {
                  Entity var4 = (Entity)var13;
                  boolean var14 = this.D.add(var4.getUUID());
                  if (!var2) {
                     if (this.n) {
                        break label144;
                     }

                     var15 = var4;
                     if (var2) {
                        break label145;
                     }

                     var14 = var4 instanceof ArmorStand;
                  }

                  if (!var14) {
                     break label144;
                  }

                  var15 = var4;
               }

               ArmorStand var5 = (ArmorStand)var15;
               int var6 = 1;

               while (var6 <= 4) {
                  ItemStack var16 = var5.getItemBySlot(r(var6));
                  if (var2) {
                     continue label85;
                  }

                  if (!var2 && !var16.isEmpty()) {
                     this.J.add("stand:" + var5.getUUID() + ":" + var6);
                  }

                  var6++;
                  if (var2) {
                     break;
                  }
               }
            }

            if (var2) {
               break;
            }
         }
      }
   }

   private ItemStack Z(Minecraft var1, int var2) {
      boolean var3 = iq.Mk;
      int var10000 = var2;
      if (!var3) {
         if (var2 < 36) {
            return var1.player.getInventory().getItem(var2);
         }

         var10000 = var2;
      }

      return var10000 == 36 ? var1.player.containerMenu.getCarried() : var1.player.getOffhandItem();
   }

   private DispenserMenu h(Minecraft var1) {
      boolean var10000 = iq.Mk;
      i3 var3 = i3.G();
      boolean var2 = var10000;
      Minecraft var4 = var1;
      if (!var2) {
         if (var1 == null) {
            return null;
         }

         var4 = var1;
      }

      if (var4.player != null) {
         var10000 = (boolean)this.k;
         if (!var2) {
            if (this.k == null) {
               return null;
            }

            var10000 = (boolean)var1.player.containerMenu;
         }

         if (var10000 == this.k) {
            i3 var6 = var3;
            if (!var2) {
               if (var3.Z() != this.k.containerId) {
                  return null;
               }

               var6 = var3;
            }

            if (var6.b() == this.Q()) {
               if (var2) {
                  return this.k;
               }

               if (Objects.equals(this.g, var3.z(var3.E()))) {
                  return this.k;
               }
            }
         }
      }

      return null;
   }

   private ItemStack z(ItemStack var1, int var2) {
      boolean var3 = iq.Mk;
      int var10000 = (var1.isEmpty() ? 1 : 0);
      if (!var3) {
         if (var10000 != 0) {
            return var1;
         }

         var10000 = var2;
      }

      if (!var3) {
         if (var10000 <= 0) {
            return var1;
         }

         var10000 = var2;
      }

      if (!var3) {
         if (var10000 > this.J()) {
            return var1;
         }

         if (var3 != false) {
            return this.i[var2].copyWithCount(var1.getCount());
         }

         var10000 = (this.i[var2].isEmpty() ? 1 : 0);
      }

      return var10000 == 0 ? this.i[var2].copyWithCount(var1.getCount()) : var1;
   }

   private void V(int var1, int var2) {
      hh.Q(this.K(), hh.F(this.k(var1), this.k(var2), true, true));
   }

   public ItemStack t(ItemStack var1) {
      ItemStack var8 = null;
      byte var10000 = (byte)(iq.Mk ? 1 : 0);
      Minecraft var3 = Minecraft.getInstance();
      boolean var2 = (var10000 != 0);
      iv var5 = this;
      if (!var2) {
         if (!this.O) {
            return var1;
         }

         var5 = this;
      }

      if (var5.B()) {
         Minecraft var6 = var3;
         if (!var2) {
            if (var3 == null) {
               return var1;
            }

            var6 = var3;
         }

         if (var6.player != null) {
            var10000 = (byte)(var1.isEmpty() ? 1 : 0);
            if (!var2) {
               if (var10000 != 0) {
                  return var1;
               }

               this.t(var3);
               var10000 = 0;
            }

            int var4 = var10000;

            while (true) {
               if (var4 < 38) {
                  var8 = var1;
                  if (var2) {
                     break;
                  }

                  if (var2) {
                     return var1;
                  }

                  if (var1 == this.Z(var3, var4)) {
                     return this.z(var1, this.H.X("player:" + var4, this.w(var1)));
                  }

                  var4++;
                  if (!var2) {
                     continue;
                  }
               }

               var8 = var1;
               break;
            }

            return var8;
         }
      }

      return var1;
   }

   public ItemStack i(ItemEntity var1, ItemStack var2) {
      boolean var3 = iq.Mk;
      iv var10000 = this;
      if (!var3) {
         if (!this.O) {
            return var2;
         }

         var10000 = this;
      }

      if (!var3) {
         if (!var10000.B()) {
            return var2;
         }

         if (var3) {
            return this.z(var2, this.H.X("world:" + var1.getUUID(), this.w(var2)));
         }

         this.t(Minecraft.getInstance());
         var10000 = this;
      }

      return !var10000.m.contains(var1.getUUID()) ? var2 : this.z(var2, this.H.X("world:" + var1.getUUID(), this.w(var2)));
   }

   public ItemStack i(Minecraft var1, Slot var2) {
      boolean var3 = iq.Mk;
      iv var10000 = this;
      if (!var3) {
         if (!this.O) {
            return null;
         }

         var10000 = this;
      }

      if (var10000.B() && var2 != null) {
         var10000 = this;
         if (!var3) {
            label71:
            if (!this.n) {
               Slot var9 = var2;
               if (!var3) {
                  if (var2.container != var1.player.getInventory()) {
                     break label71;
                  }

                  var9 = var2;
               }

               if (!var3) {
                  if (var9.getContainerSlot() < 36) {
                     break label71;
                  }

                  var9 = var2;
               }

               if (var9.getContainerSlot() <= 39) {
                  ItemStack[] var4 = this.M(var1);
                  ItemStack[] var10 = var4;
                  if (!var3) {
                     if (var4 == null) {
                        return null;
                     }

                     var10 = var4;
                  }

                  return var10[40 - var2.getContainerSlot()];
               }
            }

            var10000 = this;
         }

         DispenserMenu var7 = var10000.h(var1);
         if (var7 != null) {
            Slot var12 = var2;
            if (!var3) {
               if (var2.container == var1.player.getInventory()) {
                  return null;
               }

               var12 = var2;
            }

            if (!var3) {
               if (var12.getContainerSlot() < 0) {
                  return null;
               }

               var12 = var2;
            }

            int var13 = var12.getContainerSlot();
            if (!var3) {
               if (var13 > 8) {
                  return null;
               }

               this.t(var1);
               var13 = this.H.f(var2.getContainerSlot());
            }

            int var5 = var13;
            ItemStack var6 = var7.getSlot(var5).getItem();
            return this.z(var6, this.H.X("stock:" + var5, this.w(var6)));
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   public boolean v(Minecraft param1, int param2, int param3, int param4, ContainerInput param5) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.IndexOutOfBoundsException: Index -1 out of bounds for length 0
      //   at java.base/jdk.internal.util.Preconditions.outOfBounds(Preconditions.java:100)
      //   at java.base/jdk.internal.util.Preconditions.outOfBoundsCheckIndex(Preconditions.java:106)
      //   at java.base/jdk.internal.util.Preconditions.checkIndex(Preconditions.java:302)
      //   at java.base/java.util.Objects.checkIndex(Objects.java:365)
      //   at java.base/java.util.ArrayList.remove(ArrayList.java:552)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.removeExceptionInstructionsEx(FinallyProcessor.java:1065)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.verifyFinallyEx(FinallyProcessor.java:566)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.iterateGraph(FinallyProcessor.java:90)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:185)
      //
      // Bytecode:
      // 000: getstatic com/larpclient/loader/features/q3/iq.Mk Z
      // 003: istore 6
      // 005: aload 0
      // 006: getfield com/larpclient/loader/features/q3/iv.O Z
      // 009: iload 6
      // 00b: ifne 043
      // 00e: ifeq 042
      // 011: aload 0
      // 012: invokevirtual com/larpclient/loader/features/q3/iv.B ()Z
      // 015: iload 6
      // 017: ifne 043
      // 01a: ifeq 042
      // 01d: aload 0
      // 01e: getfield com/larpclient/loader/features/q3/iv.C Z
      // 021: iload 6
      // 023: ifne 043
      // 026: ifne 042
      // 029: iload 3
      // 02a: iload 6
      // 02c: ifne 043
      // 02f: iflt 042
      // 032: aload 1
      // 033: iload 6
      // 035: ifne 03c
      // 038: ifnull 042
      // 03b: aload 1
      // 03c: getfield net/minecraft/client/Minecraft.gameMode Lnet/minecraft/client/multiplayer/MultiPlayerGameMode;
      // 03f: ifnonnull 044
      // 042: bipush 0
      // 043: ireturn
      // 044: aload 0
      // 045: iload 6
      // 047: ifne 1f6
      // 04a: getfield com/larpclient/loader/features/q3/iv.n Z
      // 04d: ifne 1f5
      // 050: aload 1
      // 051: iload 6
      // 053: ifne 05d
      // 056: getfield net/minecraft/client/Minecraft.player Lnet/minecraft/client/player/LocalPlayer;
      // 059: ifnull 1f5
      // 05c: aload 1
      // 05d: getfield net/minecraft/client/Minecraft.player Lnet/minecraft/client/player/LocalPlayer;
      // 060: getfield net/minecraft/client/player/LocalPlayer.containerMenu Lnet/minecraft/world/inventory/AbstractContainerMenu;
      // 063: aload 1
      // 064: getfield net/minecraft/client/Minecraft.player Lnet/minecraft/client/player/LocalPlayer;
      // 067: getfield net/minecraft/client/player/LocalPlayer.inventoryMenu Lnet/minecraft/world/inventory/InventoryMenu;
      // 06a: if_acmpne 1f5
      // 06d: iload 2
      // 06e: iload 6
      // 070: ifne 081
      // 073: aload 1
      // 074: getfield net/minecraft/client/Minecraft.player Lnet/minecraft/client/player/LocalPlayer;
      // 077: getfield net/minecraft/client/player/LocalPlayer.inventoryMenu Lnet/minecraft/world/inventory/InventoryMenu;
      // 07a: getfield net/minecraft/world/inventory/InventoryMenu.containerId I
      // 07d: if_icmpne 1f5
      // 080: iload 3
      // 081: iload 6
      // 083: ifne 08b
      // 086: bipush 5
      // 087: if_icmplt 1f5
      // 08a: iload 3
      // 08b: iload 6
      // 08d: ifne 09d
      // 090: bipush 8
      // 092: if_icmpgt 1f5
      // 095: aload 0
      // 096: aload 1
      // 097: invokevirtual com/larpclient/loader/features/q3/iv.t (Lnet/minecraft/client/Minecraft;)V
      // 09a: iload 3
      // 09b: bipush 4
      // 09c: isub
      // 09d: istore 7
      // 09f: iload 7
      // 0a1: istore 8
      // 0a3: aload 1
      // 0a4: getfield net/minecraft/client/Minecraft.player Lnet/minecraft/client/player/LocalPlayer;
      // 0a7: getfield net/minecraft/client/player/LocalPlayer.containerMenu Lnet/minecraft/world/inventory/AbstractContainerMenu;
      // 0aa: invokevirtual net/minecraft/world/inventory/AbstractContainerMenu.getCarried ()Lnet/minecraft/world/item/ItemStack;
      // 0ad: astore 9
      // 0af: aload 9
      // 0b1: invokestatic com/larpclient/loader/features/q3/iv.m (Lnet/minecraft/world/item/ItemStack;)I
      // 0b4: istore 10
      // 0b6: aload 9
      // 0b8: invokevirtual net/minecraft/world/item/ItemStack.isEmpty ()Z
      // 0bb: iload 6
      // 0bd: ifne 13a
      // 0c0: ifne 139
      // 0c3: iload 10
      // 0c5: iload 6
      // 0c7: ifne 13a
      // 0ca: ifle 139
      // 0cd: iload 10
      // 0cf: iload 6
      // 0d1: ifne 13a
      // 0d4: iload 7
      // 0d6: if_icmpeq 139
      // 0d9: aload 0
      // 0da: getfield com/larpclient/loader/features/q3/iv.H Lcom/larpclient/loader/features/q3/rg;
      // 0dd: sipush 7183
      // 0e0: sipush 10424
      // 0e3: invokestatic com/larpclient/loader/features/q3/iv.a (II)Ljava/lang/String;
      // 0e6: iload 10
      // 0e8: invokevirtual com/larpclient/loader/features/q3/rg.X (Ljava/lang/String;I)I
      // 0eb: iload 6
      // 0ed: ifne 13a
      // 0f0: iload 7
      // 0f2: if_icmpne 139
      // 0f5: aload 1
      // 0f6: getfield net/minecraft/client/Minecraft.player Lnet/minecraft/client/player/LocalPlayer;
      // 0f9: iload 10
      // 0fb: invokestatic com/larpclient/loader/features/q3/iv.r (I)Lnet/minecraft/world/entity/EquipmentSlot;
      // 0fe: invokevirtual net/minecraft/client/player/LocalPlayer.getItemBySlot (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
      // 101: invokevirtual net/minecraft/world/item/ItemStack.isEmpty ()Z
      // 104: iload 6
      // 106: ifne 13a
      // 109: ifeq 139
      // 10c: aload 0
      // 10d: bipush 1
      // 10e: putfield com/larpclient/loader/features/q3/iv.C Z
      // 111: aload 1
      // 112: getfield net/minecraft/client/Minecraft.gameMode Lnet/minecraft/client/multiplayer/MultiPlayerGameMode;
      // 115: iload 2
      // 116: iload 10
      // 118: bipush 4
      // 119: iadd
      // 11a: iload 4
      // 11c: aload 5
      // 11e: aload 1
      // 11f: getfield net/minecraft/client/Minecraft.player Lnet/minecraft/client/player/LocalPlayer;
      // 122: invokevirtual net/minecraft/client/multiplayer/MultiPlayerGameMode.handleContainerInput (IIILnet/minecraft/world/inventory/ContainerInput;Lnet/minecraft/world/entity/player/Player;)V
      // 125: aload 0
      // 126: bipush 0
      // 127: putfield com/larpclient/loader/features/q3/iv.C Z
      // 12a: goto 137
      // 12d: astore 11
      // 12f: aload 0
      // 130: bipush 0
      // 131: putfield com/larpclient/loader/features/q3/iv.C Z
      // 134: aload 11
      // 136: athrow
      // 137: bipush 1
      // 138: ireturn
      // 139: bipush 1
      // 13a: istore 11
      // 13c: iload 11
      // 13e: bipush 4
      // 13f: if_icmpgt 189
      // 142: aload 1
      // 143: iload 6
      // 145: ifne 1c3
      // 148: getfield net/minecraft/client/Minecraft.player Lnet/minecraft/client/player/LocalPlayer;
      // 14b: iload 11
      // 14d: invokestatic com/larpclient/loader/features/q3/iv.r (I)Lnet/minecraft/world/entity/EquipmentSlot;
      // 150: invokevirtual net/minecraft/client/player/LocalPlayer.getItemBySlot (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
      // 153: invokevirtual net/minecraft/world/item/ItemStack.isEmpty ()Z
      // 156: iload 6
      // 158: ifne 16e
      // 15b: ifne 181
      // 15e: aload 0
      // 15f: getfield com/larpclient/loader/features/q3/iv.H Lcom/larpclient/loader/features/q3/rg;
      // 162: iload 11
      // 164: invokedynamic makeConcatWithConstants (I)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "worn:\u0001" ]
      // 169: iload 11
      // 16b: invokevirtual com/larpclient/loader/features/q3/rg.X (Ljava/lang/String;I)I
      // 16e: iload 6
      // 170: ifne 17a
      // 173: iload 7
      // 175: if_icmpne 181
      // 178: iload 11
      // 17a: istore 8
      // 17c: iload 6
      // 17e: ifeq 189
      // 181: iinc 11 1
      // 184: iload 6
      // 186: ifeq 13c
      // 189: iload 8
      // 18b: iload 6
      // 18d: ifne 1d1
      // 190: iload 7
      // 192: if_icmpeq 1c2
      // 195: aload 0
      // 196: bipush 1
      // 197: putfield com/larpclient/loader/features/q3/iv.C Z
      // 19a: aload 1
      // 19b: getfield net/minecraft/client/Minecraft.gameMode Lnet/minecraft/client/multiplayer/MultiPlayerGameMode;
      // 19e: iload 2
      // 19f: iload 8
      // 1a1: bipush 4
      // 1a2: iadd
      // 1a3: iload 4
      // 1a5: aload 5
      // 1a7: aload 1
      // 1a8: getfield net/minecraft/client/Minecraft.player Lnet/minecraft/client/player/LocalPlayer;
      // 1ab: invokevirtual net/minecraft/client/multiplayer/MultiPlayerGameMode.handleContainerInput (IIILnet/minecraft/world/inventory/ContainerInput;Lnet/minecraft/world/entity/player/Player;)V
      // 1ae: aload 0
      // 1af: bipush 0
      // 1b0: putfield com/larpclient/loader/features/q3/iv.C Z
      // 1b3: goto 1c0
      // 1b6: astore 12
      // 1b8: aload 0
      // 1b9: bipush 0
      // 1ba: putfield com/larpclient/loader/features/q3/iv.C Z
      // 1bd: aload 12
      // 1bf: athrow
      // 1c0: bipush 1
      // 1c1: ireturn
      // 1c2: aload 1
      // 1c3: getfield net/minecraft/client/Minecraft.player Lnet/minecraft/client/player/LocalPlayer;
      // 1c6: iload 7
      // 1c8: invokestatic com/larpclient/loader/features/q3/iv.r (I)Lnet/minecraft/world/entity/EquipmentSlot;
      // 1cb: invokevirtual net/minecraft/client/player/LocalPlayer.getItemBySlot (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
      // 1ce: invokevirtual net/minecraft/world/item/ItemStack.isEmpty ()Z
      // 1d1: iload 6
      // 1d3: ifne 1ee
      // 1d6: ifne 1f5
      // 1d9: aload 0
      // 1da: iload 6
      // 1dc: ifne 1f6
      // 1df: getfield com/larpclient/loader/features/q3/iv.H Lcom/larpclient/loader/features/q3/rg;
      // 1e2: iload 7
      // 1e4: invokedynamic makeConcatWithConstants (I)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "worn:\u0001" ]
      // 1e9: iload 7
      // 1eb: invokevirtual com/larpclient/loader/features/q3/rg.X (Ljava/lang/String;I)I
      // 1ee: iload 7
      // 1f0: if_icmpeq 1f5
      // 1f3: bipush 1
      // 1f4: ireturn
      // 1f5: aload 0
      // 1f6: aload 1
      // 1f7: invokevirtual com/larpclient/loader/features/q3/iv.h (Lnet/minecraft/client/Minecraft;)Lnet/minecraft/world/inventory/DispenserMenu;
      // 1fa: astore 7
      // 1fc: aload 7
      // 1fe: iload 6
      // 200: ifne 208
      // 203: ifnull 214
      // 206: aload 7
      // 208: getfield net/minecraft/world/inventory/DispenserMenu.containerId I
      // 20b: iload 6
      // 20d: ifne 217
      // 210: iload 2
      // 211: if_icmpeq 216
      // 214: bipush 0
      // 215: ireturn
      // 216: iload 3
      // 217: iload 6
      // 219: ifne 228
      // 21c: aload 7
      // 21e: getfield net/minecraft/world/inventory/DispenserMenu.slots Lnet/minecraft/core/NonNullList;
      // 221: invokevirtual net/minecraft/core/NonNullList.size ()I
      // 224: if_icmplt 229
      // 227: bipush 0
      // 228: ireturn
      // 229: aload 0
      // 22a: aload 1
      // 22b: invokevirtual com/larpclient/loader/features/q3/iv.t (Lnet/minecraft/client/Minecraft;)V
      // 22e: aload 5
      // 230: getstatic net/minecraft/world/inventory/ContainerInput.QUICK_MOVE Lnet/minecraft/world/inventory/ContainerInput;
      // 233: if_acmpne 39a
      // 236: aload 7
      // 238: iload 3
      // 239: invokevirtual net/minecraft/world/inventory/DispenserMenu.getSlot (I)Lnet/minecraft/world/inventory/Slot;
      // 23c: getfield net/minecraft/world/inventory/Slot.container Lnet/minecraft/world/Container;
      // 23f: aload 1
      // 240: getfield net/minecraft/client/Minecraft.player Lnet/minecraft/client/player/LocalPlayer;
      // 243: invokevirtual net/minecraft/client/player/LocalPlayer.getInventory ()Lnet/minecraft/world/entity/player/Inventory;
      // 246: if_acmpne 39a
      // 249: aload 0
      // 24a: getfield com/larpclient/loader/features/q3/iv.H Lcom/larpclient/loader/features/q3/rg;
      // 24d: aload 7
      // 24f: iload 3
      // 250: invokevirtual net/minecraft/world/inventory/DispenserMenu.getSlot (I)Lnet/minecraft/world/inventory/Slot;
      // 253: invokevirtual net/minecraft/world/inventory/Slot.getContainerSlot ()I
      // 256: invokedynamic makeConcatWithConstants (I)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "player:\u0001" ]
      // 25b: invokevirtual com/larpclient/loader/features/q3/rg.E (Ljava/lang/String;)I
      // 25e: iload 6
      // 260: ifne 39b
      // 263: istore 8
      // 265: iload 8
      // 267: iflt 39a
      // 26a: iload 8
      // 26c: iload 6
      // 26e: ifne 39b
      // 271: bipush 9
      // 273: if_icmpge 39a
      // 276: aload 7
      // 278: invokevirtual net/minecraft/world/inventory/DispenserMenu.getCarried ()Lnet/minecraft/world/item/ItemStack;
      // 27b: invokevirtual net/minecraft/world/item/ItemStack.isEmpty ()Z
      // 27e: iload 6
      // 280: ifne 2b1
      // 283: ifeq 2b0
      // 286: aload 7
      // 288: iload 8
      // 28a: invokevirtual net/minecraft/world/inventory/DispenserMenu.getSlot (I)Lnet/minecraft/world/inventory/Slot;
      // 28d: invokevirtual net/minecraft/world/inventory/Slot.getItem ()Lnet/minecraft/world/item/ItemStack;
      // 290: invokevirtual net/minecraft/world/item/ItemStack.isEmpty ()Z
      // 293: iload 6
      // 295: ifne 2b1
      // 298: ifeq 2b0
      // 29b: aload 7
      // 29d: iload 3
      // 29e: invokevirtual net/minecraft/world/inventory/DispenserMenu.getSlot (I)Lnet/minecraft/world/inventory/Slot;
      // 2a1: invokevirtual net/minecraft/world/inventory/Slot.getItem ()Lnet/minecraft/world/item/ItemStack;
      // 2a4: invokevirtual net/minecraft/world/item/ItemStack.getCount ()I
      // 2a7: iload 6
      // 2a9: ifne 2bb
      // 2ac: bipush 1
      // 2ad: if_icmpeq 2b2
      // 2b0: bipush 1
      // 2b1: ireturn
      // 2b2: aload 0
      // 2b3: iload 6
      // 2b5: ifne 317
      // 2b8: getfield com/larpclient/loader/features/q3/iv.n Z
      // 2bb: ifeq 308
      // 2be: bipush 0
      // 2bf: istore 9
      // 2c1: iload 9
      // 2c3: bipush 9
      // 2c5: if_icmpge 308
      // 2c8: aload 7
      // 2ca: aload 0
      // 2cb: getfield com/larpclient/loader/features/q3/iv.H Lcom/larpclient/loader/features/q3/rg;
      // 2ce: iload 9
      // 2d0: invokevirtual com/larpclient/loader/features/q3/rg.f (I)I
      // 2d3: invokevirtual net/minecraft/world/inventory/DispenserMenu.getSlot (I)Lnet/minecraft/world/inventory/Slot;
      // 2d6: iload 6
      // 2d8: ifne 321
      // 2db: invokevirtual net/minecraft/world/inventory/Slot.getItem ()Lnet/minecraft/world/item/ItemStack;
      // 2de: invokevirtual net/minecraft/world/item/ItemStack.isEmpty ()Z
      // 2e1: ifeq 300
      // 2e4: aload 0
      // 2e5: getfield com/larpclient/loader/features/q3/iv.H Lcom/larpclient/loader/features/q3/rg;
      // 2e8: aload 7
      // 2ea: iload 3
      // 2eb: invokevirtual net/minecraft/world/inventory/DispenserMenu.getSlot (I)Lnet/minecraft/world/inventory/Slot;
      // 2ee: invokevirtual net/minecraft/world/inventory/Slot.getContainerSlot ()I
      // 2f1: invokedynamic makeConcatWithConstants (I)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "player:\u0001" ]
      // 2f6: iload 9
      // 2f8: invokevirtual com/larpclient/loader/features/q3/rg.o (Ljava/lang/String;I)V
      // 2fb: iload 6
      // 2fd: ifeq 308
      // 300: iinc 9 1
      // 303: iload 6
      // 305: ifeq 2c1
      // 308: aload 0
      // 309: aload 7
      // 30b: iload 3
      // 30c: iload 8
      // 30e: invokedynamic makeConcatWithConstants (II)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "home-return source=\u0001 destination=\u0001" ]
      // 313: invokevirtual com/larpclient/loader/features/q3/iv.J (Lnet/minecraft/world/inventory/DispenserMenu;Ljava/lang/String;)V
      // 316: aload 0
      // 317: bipush 1
      // 318: putfield com/larpclient/loader/features/q3/iv.C Z
      // 31b: aload 7
      // 31d: iload 3
      // 31e: invokevirtual net/minecraft/world/inventory/DispenserMenu.getSlot (I)Lnet/minecraft/world/inventory/Slot;
      // 321: invokevirtual net/minecraft/world/inventory/Slot.getContainerSlot ()I
      // 324: istore 9
      // 326: iload 6
      // 328: ifne 36f
      // 32b: iload 9
      // 32d: bipush 9
      // 32f: if_icmpge 34a
      // 332: aload 1
      // 333: getfield net/minecraft/client/Minecraft.gameMode Lnet/minecraft/client/multiplayer/MultiPlayerGameMode;
      // 336: iload 2
      // 337: iload 8
      // 339: iload 9
      // 33b: getstatic net/minecraft/world/inventory/ContainerInput.SWAP Lnet/minecraft/world/inventory/ContainerInput;
      // 33e: aload 1
      // 33f: getfield net/minecraft/client/Minecraft.player Lnet/minecraft/client/player/LocalPlayer;
      // 342: invokevirtual net/minecraft/client/multiplayer/MultiPlayerGameMode.handleContainerInput (IIILnet/minecraft/world/inventory/ContainerInput;Lnet/minecraft/world/entity/player/Player;)V
      // 345: iload 6
      // 347: ifeq 381
      // 34a: aload 1
      // 34b: getfield net/minecraft/client/Minecraft.gameMode Lnet/minecraft/client/multiplayer/MultiPlayerGameMode;
      // 34e: iload 2
      // 34f: iload 3
      // 350: bipush 40
      // 352: getstatic net/minecraft/world/inventory/ContainerInput.SWAP Lnet/minecraft/world/inventory/ContainerInput;
      // 355: aload 1
      // 356: getfield net/minecraft/client/Minecraft.player Lnet/minecraft/client/player/LocalPlayer;
      // 359: invokevirtual net/minecraft/client/multiplayer/MultiPlayerGameMode.handleContainerInput (IIILnet/minecraft/world/inventory/ContainerInput;Lnet/minecraft/world/entity/player/Player;)V
      // 35c: aload 1
      // 35d: getfield net/minecraft/client/Minecraft.gameMode Lnet/minecraft/client/multiplayer/MultiPlayerGameMode;
      // 360: iload 2
      // 361: iload 8
      // 363: bipush 40
      // 365: getstatic net/minecraft/world/inventory/ContainerInput.SWAP Lnet/minecraft/world/inventory/ContainerInput;
      // 368: aload 1
      // 369: getfield net/minecraft/client/Minecraft.player Lnet/minecraft/client/player/LocalPlayer;
      // 36c: invokevirtual net/minecraft/client/multiplayer/MultiPlayerGameMode.handleContainerInput (IIILnet/minecraft/world/inventory/ContainerInput;Lnet/minecraft/world/entity/player/Player;)V
      // 36f: aload 1
      // 370: getfield net/minecraft/client/Minecraft.gameMode Lnet/minecraft/client/multiplayer/MultiPlayerGameMode;
      // 373: iload 2
      // 374: iload 3
      // 375: bipush 40
      // 377: getstatic net/minecraft/world/inventory/ContainerInput.SWAP Lnet/minecraft/world/inventory/ContainerInput;
      // 37a: aload 1
      // 37b: getfield net/minecraft/client/Minecraft.player Lnet/minecraft/client/player/LocalPlayer;
      // 37e: invokevirtual net/minecraft/client/multiplayer/MultiPlayerGameMode.handleContainerInput (IIILnet/minecraft/world/inventory/ContainerInput;Lnet/minecraft/world/entity/player/Player;)V
      // 381: aload 0
      // 382: bipush 0
      // 383: putfield com/larpclient/loader/features/q3/iv.C Z
      // 386: goto 393
      // 389: astore 13
      // 38b: aload 0
      // 38c: bipush 0
      // 38d: putfield com/larpclient/loader/features/q3/iv.C Z
      // 390: aload 13
      // 392: athrow
      // 393: aload 0
      // 394: aload 1
      // 395: invokevirtual com/larpclient/loader/features/q3/iv.t (Lnet/minecraft/client/Minecraft;)V
      // 398: bipush 1
      // 399: ireturn
      // 39a: iload 3
      // 39b: iload 6
      // 39d: ifne 3af
      // 3a0: bipush 8
      // 3a2: if_icmple 3a7
      // 3a5: bipush 0
      // 3a6: ireturn
      // 3a7: aload 0
      // 3a8: getfield com/larpclient/loader/features/q3/iv.H Lcom/larpclient/loader/features/q3/rg;
      // 3ab: iload 3
      // 3ac: invokevirtual com/larpclient/loader/features/q3/rg.f (I)I
      // 3af: istore 8
      // 3b1: iload 6
      // 3b3: ifne 3da
      // 3b6: iload 8
      // 3b8: iload 3
      // 3b9: if_icmpne 3be
      // 3bc: bipush 0
      // 3bd: ireturn
      // 3be: aload 0
      // 3bf: bipush 1
      // 3c0: putfield com/larpclient/loader/features/q3/iv.C Z
      // 3c3: aload 1
      // 3c4: getfield net/minecraft/client/Minecraft.gameMode Lnet/minecraft/client/multiplayer/MultiPlayerGameMode;
      // 3c7: iload 2
      // 3c8: iload 8
      // 3ca: iload 4
      // 3cc: aload 5
      // 3ce: aload 1
      // 3cf: getfield net/minecraft/client/Minecraft.player Lnet/minecraft/client/player/LocalPlayer;
      // 3d2: invokevirtual net/minecraft/client/multiplayer/MultiPlayerGameMode.handleContainerInput (IIILnet/minecraft/world/inventory/ContainerInput;Lnet/minecraft/world/entity/player/Player;)V
      // 3d5: aload 0
      // 3d6: bipush 0
      // 3d7: putfield com/larpclient/loader/features/q3/iv.C Z
      // 3da: goto 3e7
      // 3dd: astore 14
      // 3df: aload 0
      // 3e0: bipush 0
      // 3e1: putfield com/larpclient/loader/features/q3/iv.C Z
      // 3e4: aload 14
      // 3e6: athrow
      // 3e7: bipush 1
      // 3e8: ireturn
      // try (119 -> 130): 134 null
      // try (134 -> 135): 134 null
      // try (183 -> 194): 198 null
      // try (198 -> 199): 198 null
      // try (353 -> 401): 405 null
      // try (405 -> 406): 405 null
      // try (438 -> 447): 451 null
      // try (451 -> 452): 451 null
   }

   public void t(Minecraft var1) {
      net.minecraft.world.item.ItemStack var32 = null;
      BlockState var36 = null;
      Iterator var37 = null;
      byte var41 = 0;
      boolean var2 = iq.Mk;
      iv var10000 = this;
      if (!var2) {
         if (this.C) {
            return;
         }

         var10000 = this;
      }

      if (!var2) {
         if (!var10000.O) {
            return;
         }

         var10000 = this;
      }

      if (var10000.B()) {
         Minecraft var30 = var1;
         if (!var2) {
            if (var1 == null) {
               return;
            }

            var30 = var1;
         }

         if (!var2) {
            if (var30.player == null) {
               return;
            }

            var30 = var1;
         }

         if (var30.level != null) {
            LinkedHashMap var3;
            HashSet var4;
            DispenserMenu var5;
            int var6;
            label354: {
               var3 = new LinkedHashMap();
               var4 = new HashSet();
               var5 = this.h(var1);
               if (var5 != null) {
                  var6 = 0;

                  while (var6 < 9) {
                     var3.put("stock:" + var6, this.w(var5.getSlot(var6).getItem()));
                     if (var2) {
                        break label354;
                     }

                     var6++;
                     if (var2) {
                        break;
                     }
                  }
               }

               var6 = 0;
            }

            label342: {
               label341:
               while (true) {
                  if (var6 < 38) {
                     if (var2) {
                        break;
                     }

                     label336: {
                        int var31 = var6;
                        if (!var2) {
                           if (var6 < 36) {
                              var32 = var1.player.getInventory().getItem(var6);
                              break label336;
                           }

                           var31 = var6;
                        }

                        var32 = var31 == 36 ? var1.player.containerMenu.getCarried() : var1.player.getOffhandItem();
                     }

                     label330: {
                        label385: {
                           String var8;
                           label386: {
                              ItemStack var7 = var32;
                              var8 = "player:" + var6;
                              int var9 = this.w(var7);
                              int var33 = var9;
                              if (!var2) {
                                 if (var9 < 0) {
                                    this.J.remove(var8);
                                 }

                                 if (var2) {
                                    break label386;
                                 }

                                 var33 = (this.J.contains(var8) ? 1 : 0);
                              }

                              if (var33 != 0) {
                                 break label385;
                              }

                              var3.put(var8, var9);
                           }

                           if (var2) {
                              break label330;
                           }

                           if (var5 == null) {
                              var4.add(var8);
                           }
                        }

                        var6++;
                     }

                     if (!var2) {
                        continue;
                     }
                  }

                  var10000 = this;
                  if (var2) {
                     break label342;
                  }

                  if (!this.n) {
                     var6 = ((1 != 0) ? 1 : 0);

                     while (var6 <= 4) {
                        String var17 = "worn:" + var6;
                        var10000 = this;
                        if (var2) {
                           break label342;
                        }

                        label389: {
                           int var19 = this.w(var1.player.getItemBySlot(r(var6)));
                           int var35 = var19;
                           if (!var2) {
                              if (var19 < 1) {
                                 this.J.remove(var17);
                              }

                              if (var2) {
                                 break label389;
                              }

                              var35 = (this.J.contains(var17) ? 1 : 0);
                           }

                           if (var35 == 0) {
                              var3.put(var17, var19);
                           }
                        }

                        var6++;
                        if (var2) {
                           break label341;
                        }
                     }
                  }
                  break;
               }

               var10000 = this;
            }

            Vec3 var20;
            label288: {
               BlockPos var16 = var10000.g;
               BlockState var18 = var1.level.getBlockState(var16);
               var20 = Vec3.atCenterOf(var16);
               var36 = var18;
               label287:
               if (!var2) {
                  if (!var18.is(Blocks.DROPPER)) {
                     var36 = var18;
                     if (var2) {
                        break label287;
                     }

                     if (!var18.is(Blocks.DISPENSER)) {
                        break label288;
                     }
                  }

                  var36 = var18;
               }

               Direction var21 = (Direction)var36.getValue(DispenserBlock.FACING);
               var20 = var20.add(var21.getStepX() * 0.7, var21.getStepY() * 0.7, var21.getStepZ() * 0.7);
            }

            Iterator var22 = var1.level.entitiesForRendering().iterator();

            while (true) {
               if (var22.hasNext()) {
                  var37 = var22;
                  if (var2) {
                     break;
                  }

                  label393: {
                     Entity var10 = (Entity)var22.next();
                     Entity var38 = var10;
                     if (!var2) {
                        if (!(var10 instanceof ItemEntity)) {
                           break label393;
                        }

                        var38 = var10;
                     }

                     ItemEntity var11 = (ItemEntity)var38;
                     int var39 = (var11.isRemoved() ? 1 : 0);
                     if (!var2) {
                        if (var39 != 0) {
                           break label393;
                        }

                        var39 = this.w(var11.getItem());
                     }

                     if (!var2) {
                        if (var39 <= 0) {
                           break label393;
                        }

                        double var47;
                        var39 = (var47 = var11.distanceToSqr(var20) - 2.25) == 0.0 ? 0 : (var47 < 0.0 ? -1 : 1);
                     }

                     if (!var2) {
                        var39 = var39 <= 0 ? 1 : 0;
                     }

                     int var12;
                     label265: {
                        var12 = var39;
                        var10000 = this;
                        if (!var2) {
                           label261:
                           if (!this.D.contains(var11.getUUID()) && !var2) {
                              if (var12 == 0) {
                                 double var48;
                                 var41 = (byte)((var48 = var11.distanceToSqr(var1.player) - 9.0) == 0.0 ? 0 : (var48 < 0.0 ? -1 : 1));
                                 if (var2) {
                                    break label265;
                                 }

                                 if (var41 > 0) {
                                    break label261;
                                 }
                              }

                              this.m.add(var11.getUUID());
                           }

                           var10000 = this;
                        }

                        var41 = (byte)(var10000.m.contains(var11.getUUID()) ? 1 : 0);
                     }

                     if (var41 != 0) {
                        String var13 = "world:" + var11.getUUID();
                        var3.put(var13, this.w(var11.getItem()));
                        if (!var2 && var12 != 0) {
                           var4.add(var13);
                        }
                     }
                  }

                  if (!var2) {
                     continue;
                  }
               }

               label395: {
                  label232: {
                     label396: {
                        var10000 = this;
                        if (!var2) {
                           if (!this.n) {
                              label227:
                              for (Entity var27 : var1.level.entitiesForRendering()) {
                                 label398: {
                                    if (var2) {
                                       break label396;
                                    }

                                    Entity var43 = var27;
                                    if (!var2) {
                                       if (!(var27 instanceof ArmorStand)) {
                                          break label398;
                                       }

                                       var43 = var27;
                                    }

                                    ArmorStand var23 = (ArmorStand)var43;
                                    double var49;
                                    int var44 = (var49 = var23.distanceToSqr(var20) - 9.0) == 0.0 ? 0 : (var49 < 0.0 ? -1 : 1);
                                    if (!var2) {
                                       if (var44 >= 0) {
                                          break label398;
                                       }

                                       var44 = 1;
                                    }

                                    int var28 = (var44 ? 1 : 0);

                                    while (var28 <= 4) {
                                       String var29 = "stand:" + var23.getUUID() + ":" + var28;
                                       if (var2) {
                                          continue label227;
                                       }

                                       label220: {
                                          label400: {
                                             int var14 = this.w(var23.getItemBySlot(r(var28)));
                                             int var45 = var14;
                                             if (!var2) {
                                                if (var14 < 1) {
                                                   this.J.remove(var29);
                                                }

                                                if (var2) {
                                                   break label400;
                                                }

                                                var45 = (this.J.contains(var29) ? 1 : 0);
                                             }

                                             if (var45 != 0) {
                                                break label220;
                                             }

                                             var3.put(var29, var14);
                                          }

                                          var4.add(var29);
                                       }

                                       var28++;
                                       if (var2) {
                                          break;
                                       }
                                    }
                                 }

                                 if (var2) {
                                    break;
                                 }
                              }
                           }

                           var10000 = this;
                        }

                        if (var2) {
                           break label232;
                        }

                        if (var10000.n) {
                           this.H.Q(var3, var4, () -> this.v.A(this.L), this.R, var5 != null);
                           if (!var2) {
                              break label395;
                           }
                        }
                     }

                     var10000 = this;
                  }

                  var10000.H.q(var3, var4, this.L, this.R, var5 != null);
               }

               var10000 = this;
               label178:
               if (!var2) {
                  if (this.n && var5 != null) {
                     var10000 = this;
                     if (var2) {
                        break label178;
                     }

                     if (this.H.C()) {
                        this.v.g();
                     }
                  }

                  var10000 = this;
               }

               var37 = var10000.H.b().iterator();
               break;
            }

            var22 = var37;

            while (true) {
               if (var22.hasNext()) {
                  s var26 = (s)var22.next();
                  if (var2) {
                     break;
                  }

                  this.V(var26.actual(), var26.display());
                  if (!var2) {
                     continue;
                  }
               }

               if (var5 != null) {
                  this.J(var5, "snapshot");
               }
               break;
            }

            return;
         }
      }
   }

   private static EquipmentSlot r(int var0) {
      return switch (var0) {
         case 1 -> EquipmentSlot.HEAD;
         case 2 -> EquipmentSlot.CHEST;
         case 3 -> EquipmentSlot.LEGS;
         default -> EquipmentSlot.FEET;
      };
   }

   private static int m(ItemStack var0) {
      boolean var10000 = iq.Mk;
      Equippable var2 = (Equippable)var0.get(DataComponents.EQUIPPABLE);
      boolean var1 = var10000;
      if (var2 == null) {
         return -1;
      }

      int var3 = 1;

      while (var3 <= 4) {
         if (var2.slot() == r(var3)) {
            return var3;
         }

         var3++;
         if (var1) {
            break;
         }
      }

      return -1;
   }

   public ItemStack[] M(Minecraft var1) {
      boolean var2 = iq.Mk;
      iv var10000 = this;
      if (!var2) {
         if (this.n) {
            return null;
         }

         var10000 = this;
      }

      if (!var2) {
         if (!var10000.O) {
            return null;
         }

         var10000 = this;
      }

      if (var10000.B()) {
         Minecraft var7 = var1;
         if (!var2) {
            if (var1 == null) {
               return null;
            }

            var7 = var1;
         }

         if (var7.player != null) {
            this.t(var1);
            ItemStack[] var3 = new ItemStack[5];
            Arrays.fill(var3, ItemStack.EMPTY);
            int var4 = 1;

            while (var4 <= 4) {
               ItemStack var5 = var1.player.getItemBySlot(r(var4));
               int var6 = this.H.X("worn:" + var4, var4);
               if (!var2) {
                  if (!var5.isEmpty()) {
                     var3[var6] = var6 == var4 ? var5 : this.z(var5, var6);
                  }

                  var4++;
               }

               if (var2) {
                  break;
               }
            }

            return var3;
         }
      }

      return null;
   }

   public ItemStack[] V(ArmorStand var1) {
      boolean var2 = iq.Mk;
      iv var10000 = this;
      if (!var2) {
         if (!this.O) {
            return null;
         }

         var10000 = this;
      }

      if (!var2) {
         if (var10000.n) {
            return null;
         }

         var10000 = this;
      }

      byte var7 = (byte)(var10000.B() ? 1 : 0);
      if (!var2) {
         if (var7 == 0) {
            return null;
         }

         double var9;
         var7 = (byte)((var9 = var1.distanceToSqr(Vec3.atCenterOf(this.g)) - 16.0) == 0.0 ? 0 : (var9 < 0.0 ? -1 : 1));
      }

      if (!var2) {
         if (var7 > 0) {
            return null;
         }

         this.t(Minecraft.getInstance());
         var7 = 5;
      }

      ItemStack[] var3 = new ItemStack[var7];
      Arrays.fill(var3, ItemStack.EMPTY);
      int var4 = 1;

      while (var4 <= 4) {
         ItemStack var5 = var1.getItemBySlot(r(var4));
         int var6 = this.H.X("stand:" + var1.getUUID() + ":" + var4, var4);
         if (!var2) {
            if (!var5.isEmpty()) {
               int var10001 = this.w(var5);
               if (!var2) {
                  var10001 = var10001 > 0 ? var6 : var4;
               }

               ItemStack var8;
               label47: {
                  iv var10002 = this;
                  if (!var2) {
                     if (this.w(var5) <= 0) {
                        var8 = var5;
                        break label47;
                     }

                     var10002 = this;
                  }

                  var8 = var10002.z(var5, var6);
               }

               var3[var10001] = var8;
            }

            var4++;
         }

         if (var2) {
            break;
         }
      }

      return var3;
   }

   public EntityHitResult T(ArmorStand var1, EntityHitResult var2) {
      int var11 = 0;
      int var12 = 0;
      boolean var3 = iq.Mk;
      if (this.V(var1) == null) {
         return var2;
      }

      double var10000 = var2.getLocation().y;
      double var10001 = var1.getY();
      if (!var3) {
         var10000 -= var10001;
         var10001 = var1.isSmall() ? 0.5 : 1.0;
      }

      label86: {
         double var4 = var10000 / var10001;
         var10000 = var4;
         if (!var3) {
            if (var4 >= 1.6) {
               var11 = 1;
               break label86;
            }

            var10000 = var4;
         }

         var10001 = 0.9;
         if (!var3) {
            if (var10000 >= 0.9) {
               var11 = 2;
               break label86;
            }

            var10000 = var4;
            var10001 = 0.4;
         }

         double var15;
         var11 = (var15 = var10000 - var10001) == 0.0 ? 0 : (var15 < 0.0 ? -1 : 1);
         if (!var3) {
            var11 = var11 >= 0 ? 3 : 4;
         }
      }

      int var6 = var11;
      int var7 = 1;

      while (var7 <= 4) {
         label65: {
            label88: {
               var12 = (var1.getItemBySlot(r(var7)).isEmpty() ? 1 : 0);
               if (!var3) {
                  if (var12 != 0) {
                     break label88;
                  }

                  var12 = this.H.X("stand:" + var1.getUUID() + ":" + var7, var7);
               }

               if (var3) {
                  break label65;
               }

               if (var12 == var6) {
                  var12 = var7;
                  break label65;
               }
            }

            var7++;
            if (!var3) {
               continue;
            }
            break;
         }
         double var8 = switch (var12) {
            case 1 -> 1.75;
            case 2 -> 1.2;
            case 3 -> 0.65;
            default -> 0.15;
         };
         return new EntityHitResult(var1, new Vec3(var2.getLocation().x, var1.getY() + var8 * (var1.isSmall() ? 0.5 : 1.0), var2.getLocation().z));
      }

      return var2;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
