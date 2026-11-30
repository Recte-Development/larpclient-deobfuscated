package com.larpclient.loader.features.q3;

import com.larpclient.hh;
import com.larpclient.qq;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.Minecraft;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.DispenserMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.saveddata.maps.MapId;

public final class r7 {
   private static  r7 s;
   private final List<Integer> I = new ArrayList<>();
   private final List<Integer> U = new ArrayList<>();
   private final Deque<com.larpclient.loader.features.q3.r7.w> F = new ArrayDeque<>();
   private final Map<Integer, Integer> a = new HashMap<>();
   private final Map<Integer, Integer> d = new HashMap<>();
   private Map<Integer, Integer> n = new HashMap<>();
   private int t = -1;
   private Map<Integer, Integer> H;
   private Map<String, Integer> Y = new HashMap<>();
   private r7.k O = r7.k.B;
   private int W;
   private int K = -1;
   private boolean y;
   private boolean R;
   private boolean Q;
   private boolean p;
   private final ArrayDeque<Integer> w = new ArrayDeque<>();
   private static  String[] b;
   private static  String[] c;

   private r7() {
   }

   public static r7 m() {
      return s;
   }

   public void t(Minecraft var1, iw var2, com.larpclient.loader.features.q3.r7.w var3) {
      r7 var7 = null;
      boolean var4;
      boolean var6;
      label93: {
         label92: {
            var6 = iq.Mk;
            qq.P(
               "DISP side="
                  + var3
                  + " roundActive="
                  + this.y
                  + " roundComplete="
                  + this.R
                  + " dealtCards="
                  + this.W
                  + " pending="
                  + this.F
                  + " target="
                  + this.O
                  + " enabled="
                  + iz.P().P
            );
            var4 = var6;
            r7 var5 = this;
            if (!var4) {
               if (this.y) {
                  var6 = this.R;
                  if (var4) {
                     break label93;
                  }

                  if (!this.R) {
                     break label92;
                  }
               }

               var5 = this;
            }

            var5.Y(var1);
         }

         var6 = var2.isSwapBusy();
      }

      label100: {
         if (!var4) {
            if (var6) {
               this.F.addLast(var3);
               return;
            }

            var7 = this;
            if (var4) {
               break label100;
            }

            var6 = this.p;
         }

         if (var6) {
            label73: {
               iw var8 = var2;
               if (!var4) {
                  if (!var2.hasQueuedForce()) {
                     var6 = this.w.isEmpty();
                     if (var4) {
                        break label73;
                     }

                     if (!var6) {
                        var2.queueForce(this.w.removeFirst());
                     }
                  }

                  var8 = var2;
               }

               var6 = var8.hasQueuedForce();
            }

            if (var6) {
               qq.P("PRESET draw side=" + var3 + " value=" + var2.getPendingValue() + " left=" + this.w);
               this.F.addLast(var3);
               return;
            }

            this.p = false;
            hh.Q("Baccarat", "Preset used up; the automatic plan resumes");
         }

         var7 = this;
      }

      label62:
      if (!var4) {
         var7.L(var2);
         if (iz.P().P) {
            var7 = this;
            if (var4) {
               break label62;
            }

            if (this.O != r7.k.B) {
               var7 = this;
               if (var4) {
                  break label62;
               }

               if (this.W >= 3) {
                  var7 = this;
                  if (var4) {
                     break label62;
                  }

                  if (this.o(var3) >= 1) {
                     this.K = this.l(var2, var3);
                     if (var4) {
                        return;
                     }

                     if (this.K >= 1) {
                        var2.queueForce(this.K);
                        this.Q = true;
                     }
                  }
               }
            }
         }

         var7 = this;
      }

      var7.F.addLast(var3);
   }

   public void P(Minecraft var1, iw var2, boolean var3) {
      r7 var13 = null;
      int var18 = 0;
      r7 var20 = null;
      boolean var4 = iq.Mk;
      label149:
      if (var3) {
         Minecraft var10000 = var1;
         if (!var4) {
            if (var1 == null) {
               break label149;
            }

            var10000 = var1;
         }

         if (var10000.player != null) {
            Map var5 = this.D(var1);
            Map var6 = this.j(var1);
            if (!var4) {
               if (this.H != null) {
                  label152: {
                     label153: {
                        boolean var12 = var2.isSwapBusy();
                        if (!var4) {
                           if (var12) {
                              qq.P("HOLD swapBusy=" + var2.isSwapActive() + " defer=" + var2.Z());
                              return;
                           }

                           var13 = this;
                           if (var4) {
                              break label153;
                           }

                           var12 = this.y;
                        }

                        label155: {
                           if (var12) {
                              var13 = this;
                              if (var4) {
                                 break label153;
                              }

                              if (!this.F.isEmpty()) {
                                 label123:
                                 for (Object var14 : var5.entrySet()) {
                                    Entry var8 = (Entry)var14;
                                    if (var4) {
                                       break label155;
                                    }

                                    int var9 = Math.max(0, (Integer)var8.getValue() - this.H.getOrDefault(var8.getKey(), 0));

                                    while (var9-- > 0) {
                                       r7 var16 = this;
                                       if (!var4) {
                                          if (var4) {
                                             continue label123;
                                          }

                                          if (this.F.isEmpty()) {
                                             break;
                                          }

                                          var16 = this;
                                       }

                                       int var10;
                                       label115: {
                                          label160: {
                                             var10 = var16.t(var1, var2, (Integer)var8.getKey(), var6);
                                             var16 = this;
                                             if (!var4) {
                                                if (!this.Q) {
                                                   break label160;
                                                }

                                                var16 = this;
                                             }

                                             var18 = var16.K;
                                             if (!var4) {
                                                if (var16.K < 1) {
                                                   break label160;
                                                }

                                                var18 = var10;
                                             }

                                             if (var4) {
                                                break label115;
                                             }

                                             if (var18 < 1) {
                                                var18 = this.K;
                                                break label115;
                                             }
                                          }

                                          var18 = var10;
                                       }

                                       label99: {
                                          int var11 = var18;
                                          var10000 = var8;
                                          if (!var4) {
                                             qq.P(
                                                "TICK mapId="
                                                   + var8.getKey()
                                                   + " physical="
                                                   + var10
                                                   + " chosen="
                                                   + var11
                                                   + " pending="
                                                   + this.F
                                                   + " prev="
                                                   + this.H.getOrDefault(var8.getKey(), 0)
                                                   + " cur="
                                                   + var8.getValue()
                                             );
                                             if (var11 >= 1 && var11 <= 9) {
                                                this.N(this.F.removeFirst(), var11, (Integer)var8.getKey());
                                                if (!var4) {
                                                   break label99;
                                                }
                                             }

                                             var10000 = (Minecraft)var8.getKey();
                                          }

                                          qq.P("DROPPED mapId=" + var10000 + " value=" + var11 + " (consumed added but pending side not removed)");
                                       }

                                       if (var4) {
                                          break;
                                       }
                                    }

                                    if (var4) {
                                       break;
                                    }
                                 }
                              }
                           }

                           this.H = new HashMap<>(var5);
                           var20 = this;
                           if (var4) {
                              break label152;
                           }

                           this.Y = new HashMap<>(var6);
                        }

                        var13 = this;
                     }

                     if (var13.W <= 0) {
                        return;
                     }

                     var20 = this;
                  }

                  if (!var4) {
                     if (!var20.D$Z(var1)) {
                        return;
                     }

                     var20 = this;
                  }

                  var20.V(var2, var5);
                  return;
               }

               this.H = new HashMap<>(var5);
               this.Y = new HashMap<>(var6);
            }

            return;
         }
      }

      this.y(var2);
   }

   public void j(iw var1) {
      this.L(var1);

      this.O = switch (this.O) {
         case B -> r7.k.d;
         case d -> r7.k.U;
         case U -> r7.k.B;
      };
   }

   public void d(String var1, iw var2) {
      int var7 = 0;
      boolean var3 = iq.Mk;
      String var10000 = var1;
      if (!var3) {
         if (var1 == null) {
            return;
         }

         var10000 = var1.trim().toLowerCase(Locale.ROOT);
      }

      String var5 = var10000;
      byte var6 = -1;
      var7 = var5.hashCode();
      label61:
      if (!var3) {
         switch (var7) {
            case -985752863:
               var7 = (byte)(var5.equals("player") ? 1 : 0);
               if (var3) {
                  break label61;
               }

               if (var7 == 0) {
                  break;
               }

               var6 = 0;
               if (!var3) {
                  break;
               }
            case -1396345879:
               var7 = (byte)(var5.equals("banker") ? 1 : 0);
               if (var3) {
                  break label61;
               }

               if (var7 == 0) {
                  break;
               }

               var6 = 1;
               if (!var3) {
                  break;
               }
            case 109935:
               var7 = (byte)(var5.equals("off") ? 1 : 0);
               if (var3) {
                  break label61;
               }

               if (var7 != 0) {
                  var6 = 2;
               }
         }

         var7 = var6;
      }
      r7.k var4 = switch (var7) {
         case 0 -> r7.k.d;
         case 1 -> r7.k.U;
         case 2 -> r7.k.B;
         default -> null;
      };
      r7.k var9 = var4;
      if (!var3) {
         if (var4 == null) {
            return;
         }

         var9 = var4;
      }

      if (var9 != this.O) {
         this.L(var2);
         this.O = var4;
      }
   }

   private void Y(Minecraft var1) {
      iw.b().t();
      boolean var10000 = iq.Mk;
      this.I.clear();
      this.U.clear();
      boolean var2 = var10000;
      this.a.clear();
      this.d.clear();
      this.n.clear();
      this.t = -1;
      this.W = 0;
      this.K = -1;
      this.F.clear();
      this.y = true;
      this.R = false;
      this.Q = false;
      Minecraft var3 = var1;
      if (!var2) {
         if (var1 == null) {
            return;
         }

         var3 = var1;
      }

      if (var3.player != null) {
         this.H = this.D(var1);
         this.Y = this.j(var1);
      }
   }

   private void N(com.larpclient.loader.features.q3.r7.w var1, int var2, int var3) {
      label17: {
         label16: {
            boolean var4 = iq.Mk;
            iw.b().J(var2, var3);
            if (!var4) {
               qq.P("RECORD side=" + var1 + " value=" + var2 + " mapId=" + var3 + " player=" + this.I + " banker=" + this.U);
               if (var1 != ((com.larpclient.loader.features.q3.r7.w)null).o) {
                  break label16;
               }

               this.I.add(var2);
            }

            if (!var4) {
               break label17;
            }
         }

         this.U.add(var2);
      }

      this.a.merge(var3, 1, Integer::sum);
      this.W++;
      this.R = this.I();
      this.Q = false;
      this.K = -1;
   }

   private boolean I() {
      boolean var1 = iq.Mk;
      int var10000 = this.I.size();
      if (!var1) {
         label123:
         if (var10000 >= 2) {
            List var6 = this.U;
            if (!var1) {
               if (this.U.size() < 2) {
                  break label123;
               }

               var6 = this.I;
            }

            int var2;
            int var3;
            var2 = y(var6);
            var3 = y(this.U);
            var10000 = this.I.size();
            label113:
            if (!var1) {
               if (var10000 == 2) {
                  var10000 = this.U.size();
                  if (var1) {
                     break label113;
                  }

                  if (var10000 == 2) {
                     var10000 = var2;
                     if (!var1) {
                        label75:
                        if (var2 < 8) {
                           var10000 = var3;
                           if (!var1) {
                              if (var3 >= 8) {
                                 break label75;
                              }

                              var10000 = var2;
                           }

                           if (!var1) {
                              if (var10000 <= 5) {
                                 return false;
                              }

                              var10000 = var3;
                           }

                           if (var1) {
                              return (var10000 != 0);
                           }

                           if (var10000 > 5) {
                              return true;
                           }

                           return false;
                        }

                        var10000 = 1;
                     }

                     return (var10000 != 0);
                  }
               }

               var10000 = this.I.size();
            }

            label106:
            if (!var1) {
               if (var10000 < 3) {
                  var10000 = var2;
                  if (var1) {
                     break label106;
                  }

                  if (var2 <= 5) {
                     var10000 = 0;
                     break label106;
                  }
               }

               var10000 = 1;
            }

            int var4;
            var4 = var10000;
            var10000 = this.U.size();
            label98:
            if (!var1) {
               if (var10000 < 3) {
                  var10000 = var3;
                  if (var1) {
                     break label98;
                  }

                  if (var3 <= 5) {
                     var10000 = 0;
                     break label98;
                  }
               }

               var10000 = 1;
            }

            int var5 = var10000;
            var10000 = var4;
            if (!var1) {
               if (var4 == 0) {
                  return false;
               }

               var10000 = var5;
            }

            if (var1) {
               return (var10000 != 0);
            }

            if (var10000 != 0) {
               return true;
            }

            return false;
         }

         var10000 = 0;
      }

      return (var10000 != 0);
   }

   private int o(com.larpclient.loader.features.q3.r7.w var1) {
      return var1 == ((com.larpclient.loader.features.q3.r7.w)null).o ? this.I.size() : this.U.size();
   }

   private int l(iw var1, com.larpclient.loader.features.q3.r7.w var2) {
      ArrayList var11 = null;
      int var4 = Integer.MIN_VALUE;
      int var10000 = (iq.Mk ? 1 : 0);
      ArrayList var5 = new ArrayList();
      ArrayList var6 = new ArrayList();
      ArrayList var7 = new ArrayList();
      boolean var3 = (var10000 != 0);
      int var8 = 1;

      label86: {
         while (true) {
            if (var8 <= 9) {
               if (var3) {
                  break;
               }

               label68:
               if (var1.getTemplateForValue(var8) != null) {
                  int var9;
                  label78: {
                     label93: {
                        var9 = this.o(var1, var2, var8);
                        var10000 = var9;
                        if (!var3) {
                           if (var9 >= 100) {
                              var6.add(var8);
                              if (!var3) {
                                 break label93;
                              }
                           }

                           var10000 = var9;
                        }

                        if (var3) {
                           break label78;
                        }

                        if (var10000 == 50) {
                           var7.add(var8);
                        }
                     }

                     var10000 = var9;
                  }

                  if (!var3) {
                     if (var10000 > var4) {
                        var4 = var9;
                        var5.clear();
                        var5.add(var8);
                        if (!var3) {
                           break label68;
                        }
                     }

                     var10000 = var9;
                  }

                  if (!var3 && var10000 == var4) {
                     var5.add(var8);
                  }
               }

               var8++;
               if (!var3) {
                  continue;
               }
            }

            var11 = var6;
            if (var3) {
               break label86;
            }

            if (!var6.isEmpty()) {
               return (Integer)var6.get(ThreadLocalRandom.current().nextInt(var6.size()));
            }
            break;
         }

         var11 = var7;
      }

      if (!var3) {
         if (!var11.isEmpty()) {
            return (Integer)var7.get(ThreadLocalRandom.current().nextInt(var7.size()));
         }

         var11 = var5;
      }

      if (!var3) {
         if (var11.isEmpty()) {
            return -1;
         }

         var11 = var5.get(ThreadLocalRandom.current().nextInt(var5.size()));
      }

      return (Integer)var11;
   }

   private int o(iw var1, com.larpclient.loader.features.q3.r7.w var2, int var3) {
      boolean var4;
      ArrayList var5;
      ArrayList var6;
      label58: {
         label57: {
            boolean var10000 = iq.Mk;
            var5 = new ArrayList<>(this.I);
            var4 = var10000;
            var6 = new ArrayList<>(this.U);
            if (!var4) {
               if (var2 != ((com.larpclient.loader.features.q3.r7.w)null).o) {
                  break label57;
               }

               var5.add(var3);
            }

            if (!var4) {
               break label58;
            }
         }

         var6.add(var3);
      }

      int var7 = this.z(var1, var5, var6);
      int var9 = var5.size();
      if (!var4) {
         if (var9 == 2) {
            var9 = var6.size();
            if (var4) {
               return var9;
            }

            label45:
            if (var9 == 2) {
               int var8;
               label62: {
                  var8 = this.O == r7.k.d ? y(var5) - y(var6) : y(var6) - y(var5);
                  com.larpclient.loader.features.q3.r7.w var10 = var2;
                  if (!var4) {
                     if (var2 == ((com.larpclient.loader.features.q3.r7.w)null).o && this.O == ((r7.k)null).d) {
                        break label62;
                     }

                     var10 = var2;
                  }

                  if (var10 != ((com.larpclient.loader.features.q3.r7.w)null).c || this.O != ((r7.k)null).U) {
                     break label45;
                  }
               }

               if (var4) {
                  return var8;
               }

               if (var8 > 0) {
                  var7 += 1000 + var8;
               }
            }
         }

         var9 = var7;
      }

      return var9;
   }

   private int z(iw var1, List<Integer> var2, List<Integer> var3) {
      List<Integer> var9 = null;
      boolean var4 = iq.Mk;
      int var10000 = var2.size();
      if (!var4) {
         label92:
         if (var10000 >= 2) {
            List var7 = var3;
            if (!var4) {
               if (var3.size() < 2) {
                  break label92;
               }

               var7 = var2;
            }

            int var5 = y(var7);
            int var6 = y(var3);
            var10000 = var2.size();
            if (!var4) {
               label80: {
                  if (var10000 == 2) {
                     var9 = var3;
                     if (var4) {
                        break label80;
                     }

                     if (var3.size() == 2) {
                        var10000 = var5;
                        if (!var4) {
                           label60:
                           if (var5 < 8) {
                              var10000 = var6;
                              if (!var4) {
                                 if (var6 >= 8) {
                                    break label60;
                                 }

                                 var10000 = var5;
                              }

                              if (!var4) {
                                 if (var10000 <= 5) {
                                    return this.j(var1, var2, var3, ((com.larpclient.loader.features.q3.r7.w)null).o);
                                 }

                                 var10000 = var6;
                              }

                              if (!var4) {
                                 if (var10000 <= 5) {
                                    return this.j(var1, var2, var3, ((com.larpclient.loader.features.q3.r7.w)null).c);
                                 }

                                 var10000 = this.O(var5, var6);
                              }

                              return var10000;
                           }

                           var10000 = this.O(var5, var6);
                        }

                        return var10000;
                     }
                  }

                  var9 = var2;
               }

               var10000 = var9.size();
            }

            if (!var4) {
               if (var10000 >= 3) {
                  var10000 = var3.size();
                  if (var4) {
                     return var10000;
                  }

                  if (var10000 == 2) {
                     if (var4) {
                        return var6;
                     }

                     if (var6 <= 5) {
                        return this.j(var1, var2, var3, ((com.larpclient.loader.features.q3.r7.w)null).c);
                     }
                  }
               }

               var10000 = this.O(var5, var6);
            }

            return var10000;
         }

         var10000 = this.O(y(var2), y(var3));
      }

      return var10000;
   }

   private int j(iw var1, List<Integer> var2, List<Integer> var3, com.larpclient.loader.features.q3.r7.w var4) {
      int var6 = Integer.MIN_VALUE;
      int var7 = 1;
      boolean var5 = iq.Mk;

      while (true) {
         if (var7 <= 9) {
            if (var5) {
               break;
            }

            if (var1.getTemplateForValue(var7) != null) {
               ArrayList var8;
               ArrayList var9;
               label38: {
                  label37: {
                     var8 = new ArrayList(var2);
                     var9 = new ArrayList(var3);
                     if (!var5) {
                        if (var4 != ((com.larpclient.loader.features.q3.r7.w)null).o) {
                           break label37;
                        }

                        var8.add(var7);
                     }

                     if (!var5) {
                        break label38;
                     }
                  }

                  var9.add(var7);
               }

               var6 = Math.max(var6, this.z(var1, var8, var9));
            }

            var7++;
            if (!var5) {
               continue;
            }
         }

         if (var5) {
            return var6;
         }

         if (var6 == Integer.MIN_VALUE) {
            return this.O(y(var2), y(var3));
         }
         break;
      }

      return var6;
   }

   private int O(int var1, int var2) {
      boolean var3 = iq.Mk;
      int var4 = this.O == r7.k.d ? var1 - var2 : var2 - var1;
      int var10000 = var4;
      if (!var3) {
         if (var4 > 0) {
            return 100 + var4;
         }

         var10000 = var4;
      }

      if (!var3) {
         if (var10000 == 0) {
            return 50;
         }

         var10000 = var4;
      }

      return var10000;
   }

   public boolean D(iw var1, int var2, int var3) {
      boolean var4 = iq.Mk;
      if (this.O != r7.k.B) {
         if (var4) {
            return (var2 != 0);
         }

         if (var2 >= 1) {
            if (var4) {
               return (var3 != 0);
            }

            if (var3 >= 1) {
               com.larpclient.loader.features.q3.r7.w var5 = this.F.peekFirst();
               if (var5 == null) {
                  return true;
               }

               int var6;
               int var7;
               int var9;
               label47: {
                  label46: {
                     label61: {
                        var6 = this.o(var1, var5, var2);
                        var7 = this.o(var1, var5, var3);
                        var9 = var6;
                        if (!var4) {
                           if (var6 >= 100) {
                              break label61;
                           }

                           var9 = var7;
                        }

                        if (var4) {
                           break label47;
                        }

                        if (var9 >= 100) {
                           break label46;
                        }

                        var9 = var6;
                        if (!var4) {
                           if (var6 >= 50) {
                              break label61;
                           }

                           var9 = var7;
                        }

                        if (var4) {
                           break label47;
                        }

                        if (var9 == 50) {
                           break label46;
                        }
                     }

                     var9 = 0;
                     break label47;
                  }

                  var9 = 1;
               }

               int var8 = var9;
               qq.P(
                  "SWAP_DECISION side="
                     + var5
                     + " target="
                     + this.O
                     + " real="
                     + var2
                     + " armed="
                     + var3
                     + " realScore="
                     + var6
                     + " armedScore="
                     + var7
                     + " swap="
                     + var8
               );
               return (var8 != 0);
            }
         }
      }

      return true;
   }

   public boolean p(iw var1, int[] var2) {
      r7 var10 = null;
      iw var9 = null;
      boolean var3 = iq.Mk;
      if (var1 != null) {
         int[] var10000 = var2;
         if (!var3) {
            if (var2 == null) {
               return false;
            }

            var10000 = (var2 ? 1 : 0);
         }

         int var8 = var10000.length;
         if (!var3) {
            if (var8 == 0) {
               return false;
            }

            var8 = (var1.isSwapBusy() ? 1 : 0);
         }

         if (!var3) {
            if (var8 == 0) {
               this.L(var1);
               int[] var4 = var2;
               int var5 = var4.length;
               int var6 = 0;

               label54: {
                  while (true) {
                     if (var6 < var5) {
                        int var7 = var4[var6];
                        if (!var3) {
                           var9 = var1;
                           if (var3) {
                              break;
                           }

                           if (var1.getTemplateForValue(var7) != null) {
                              this.w.addLast(var7);
                           }

                           var6++;
                        }

                        if (!var3) {
                           continue;
                        }
                     }

                     var10 = this;
                     if (var3) {
                        break label54;
                     }

                     if (this.w.isEmpty()) {
                        return false;
                     }

                     var9 = var1;
                     break;
                  }

                  var9.queueForce(this.w.removeFirst());
                  this.p = var1.hasQueuedForce();
                  var10 = this;
               }

               if (!var3) {
                  if (!var10.p) {
                     this.w.clear();
                  }

                  var10 = this;
               }

               return var10.p;
            }

            var8 = 0;
         }

         return (var8 != 0);
      } else {
         return false;
      }
   }

   public String X() {
      boolean var1 = iq.Mk;
      if (!this.p) {
         return "";
      }

      StringBuilder var2 = new StringBuilder();
      int var3 = iw.b().getPendingValue();
      if (var3 >= 1) {
         var2.append(var3);
      }

      Iterator var4 = this.w.iterator();

      StringBuilder var10000;
      while (true) {
         if (var4.hasNext()) {
            int var5 = (Integer)var4.next();
            var10000 = var2;
            if (var1) {
               break;
            }

            var2.append(var2.isEmpty() ? "" : " ").append(var5);
            if (!var1) {
               continue;
            }
         }

         var10000 = var2;
         break;
      }

      return var10000.toString();
   }

   private void L(iw var1) {
      boolean var10000 = iq.Mk;
      this.p = false;
      boolean var2 = var10000;
      r7 var3 = this;
      if (!var2) {
         this.w.clear();
         if (var1 != null) {
            var1.clearQueue();
         }

         this.Q = false;
         var3 = this;
      }

      var3.K = -1;
   }

   private void y(iw var1) {
      var1.t();
      this.L(var1);
      this.I.clear();
      this.U.clear();
      this.a.clear();
      this.d.clear();
      this.n.clear();
      this.t = -1;
      this.H = null;
      this.Y.clear();
      this.F.clear();
      this.W = 0;
      this.y = false;
      this.R = false;
   }

   private Map<Integer, Integer> D(Minecraft var1) {
      boolean var10000 = iq.Mk;
      HashMap var3 = new HashMap();
      boolean var2 = var10000;
      int var4 = 0;

      while (true) {
         if (var4 < var1.player.getInventory().getContainerSize()) {
            M(var3, var1.player.getInventory().getItem(var4));
            if (var2) {
               break;
            }

            var4++;
            if (!var2) {
               continue;
            }
         }

         if (var1.player.containerMenu != null) {
            M(var3, var1.player.containerMenu.getCarried());
         }
         break;
      }

      return var3;
   }

   private static void M(Map<Integer, Integer> var0, ItemStack var1) {
      boolean var2 = iq.Mk;
      Object var10000 = var1;
      if (!var2) {
         if (var1 == null) {
            return;
         }

         var10000 = var1;
      }

      if (!var2) {
         if (var10000.isEmpty()) {
            return;
         }

         var10000 = var1;
      }

      if (!var2) {
         if (!var10000.is(Items.FILLED_MAP)) {
            return;
         }

         var10000 = var1.getComponents().get(DataComponents.MAP_ID);
      }

      MapId var3 = (MapId)var10000;
      if (!var2 && var3 != null) {
         var0.merge(var3.id(), var1.getCount(), Integer::sum);
      }
   }

   private Map<String, Integer> j(Minecraft var1) {
      boolean var10000 = iq.Mk;
      HashMap var3 = new HashMap();
      boolean var2 = var10000;
      int var4 = 0;

      while (var4 < var1.player.getInventory().getContainerSize()) {
         ItemStack var5 = var1.player.getInventory().getItem(var4);
         label40:
         if (!var2) {
            label38:
            if (var5 != null) {
               Object var7 = var5;
               if (!var2) {
                  if (var5.isEmpty()) {
                     break label38;
                  }

                  var7 = var5;
               }

               if (!var2) {
                  if (!var7.is(Items.FILLED_MAP)) {
                     break label38;
                  }

                  var7 = var5.getComponents().get(DataComponents.MAP_ID);
               }

               MapId var6 = (MapId)var7;
               if (var2) {
                  break label40;
               }

               if (var6 != null) {
                  var3.put("inventory[" + var4 + "]#" + var6.id(), var5.getCount());
               }
            }

            var4++;
         }

         if (var2) {
            break;
         }
      }

      return var3;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   private int t(Minecraft var1, iw var2, int var3, Map<String, Integer> var4) {
      int var6 = 0;
      boolean var5 = iq.Mk;

      ItemStack var10000;
      while (true) {
         if (var6 < var1.player.getInventory().getContainerSize()) {
            var10000 = var1.player.getInventory().getItem(var6);
            if (var5) {
               break;
            }

            ItemStack var7 = var10000;
            label85:
            if (!var5) {
               label103:
               if (var7 != null) {
                  Object var13 = var7;
                  if (!var5) {
                     if (var7.isEmpty()) {
                        break label103;
                     }

                     var13 = var7;
                  }

                  if (!var5) {
                     if (!var13.is(Items.FILLED_MAP)) {
                        break label103;
                     }

                     var13 = var7.getComponents().get(DataComponents.MAP_ID);
                  }

                  MapId var8 = (MapId)var13;
                  if (var5) {
                     break label85;
                  }

                  String var9 = "inventory[" + var6 + "]";
                  String var10 = var9 + "#" + var3;
                  label91:
                  if (var8 != null) {
                     var13 = var8;
                     if (!var5) {
                        if (var8.id() != var3) {
                           break label91;
                        }

                        var13 = var4.getOrDefault(var10, 0);
                     }

                     int var15 = (Integer)var13;
                     if (var5) {
                        return var15;
                     }

                     if (var15 > this.Y.getOrDefault(var10, 0)) {
                        return var2.z(var9, var7);
                     }
                  }
               }

               var6++;
            }

            if (!var5) {
               continue;
            }

            var6 = 0;
         } else {
            var6 = 0;
         }

         if (var6 >= var1.player.getInventory().getContainerSize()) {
            return -1;
         }

         var10000 = var1.player.getInventory().getItem(var6);
         break;
      }

      while (true) {
         ItemStack var11 = var10000;
         label79:
         if (!var5) {
            label77:
            if (var11 != null) {
               Object var16 = var11;
               if (!var5) {
                  if (var11.isEmpty()) {
                     break label77;
                  }

                  var16 = var11;
               }

               if (!var5) {
                  if (!var16.is(Items.FILLED_MAP)) {
                     break label77;
                  }

                  var16 = var11.getComponents().get(DataComponents.MAP_ID);
               }

               MapId var12 = (MapId)var16;
               if (var5) {
                  break label79;
               }

               if (var12 != null) {
                  int var17 = var12.id();
                  if (var5) {
                     return var17;
                  }

                  if (var17 == var3) {
                     return var2.z("inventory[" + var6 + "]", var11);
                  }
               }
            }

            var6++;
         }

         if (var5 || var6 >= var1.player.getInventory().getContainerSize()) {
            return -1;
         }

         var10000 = var1.player.getInventory().getItem(var6);
      }
   }

   private boolean D$Z(Minecraft var1) {

      int var16 = 0;
      boolean var2 = iq.Mk;
      AbstractContainerMenu var4 = var1.player.containerMenu;
      if (!var2) {
         if (var4 instanceof DispenserMenu var3 && !var2) {
            HashMap var8 = new HashMap();
            Iterator var5 = var3.slots.iterator();

            while (true) {
               if (var5.hasNext()) {
                  Slot var6 = (Slot)var5.next();
                  if (var2) {
                     break;
                  }

                  Slot var10000 = var6;
                  if (!var2) {
                     if (var6 == null) {
                        continue;
                     }

                     var10000 = var6;
                  }

                  if (var10000.container instanceof Inventory) {
                     continue;
                  }

                  M(var8, var6.getItem());
                  if (!var2) {
                     continue;
                  }
               }

               if (var2) {
                  return (var3.containerId != 0);
               }

               if (var3.containerId != this.t) {
                  this.t = var3.containerId;
                  this.n = var8;
                  return false;
               }
               break;
            }

            var5 = var8.entrySet().iterator();

            Iterator var14;
            while (true) {
               if (var5.hasNext()) {
                  var14 = var5;
                  if (var2) {
                     break;
                  }

                  Entry var11 = (Entry)var5.next();
                  int var15 = (this.a.containsKey(var11.getKey()) ? 1 : 0);
                  if (!var2) {
                     if (var15 == 0) {
                        continue;
                     }

                     var15 = Math.max(0, (Integer)var11.getValue() - this.n.getOrDefault(var11.getKey(), 0));
                  }

                  int var7 = var15;
                  if (var7 > 0) {
                     this.d.merge((Integer)var11.getKey(), var7, Integer::sum);
                  }

                  if (!var2) {
                     continue;
                  }
               }

               this.n = var8;
               var14 = this.a.entrySet().iterator();
               break;
            }

            var5 = var14;

            while (true) {
               if (var5.hasNext()) {
                  Entry var12 = (Entry)var5.next();
                  var16 = this.d.getOrDefault(var12.getKey(), 0);
                  if (var2) {
                     break;
                  }

                  if (var2) {
                     return (boolean)(var16 != 0);
                  }

                  if (var16 < (Integer)var12.getValue()) {
                     return false;
                  }

                  if (!var2) {
                     continue;
                  }
               }

               var16 = 1;
               break;
            }

            return (boolean)(var16 != 0);
         }

         this.t = -1;
         this.n.clear();
      }

      return false;
   }

   private void V(iw var1, Map<Integer, Integer> var2) {
      this.L(var1);
      this.I.clear();
      this.U.clear();
      this.a.clear();
      this.d.clear();
      this.n.clear();
      this.t = -1;
      this.F.clear();
      this.W = 0;
      this.y = false;
      this.R = false;
      this.H = new HashMap<>(var2);
      this.Y = this.j(Minecraft.getInstance());
   }

   private static int y(List<Integer> var0) {

      int var2 = 0;
      boolean var1 = iq.Mk;
      Iterator var3 = var0.iterator();

      int var10000;
      while (true) {
         if (var3.hasNext()) {
            var10000 = (Integer)var3.next();
            if (var1) {
               break;
            }

            int var4 = var10000;
            var2 += var4;
            if (!var1) {
               continue;
            }
         }

         var10000 = Math.floorMod(var2, 10);
         break;
      }

      return var10000;
   }

   public int H() {
      return y(this.I);
   }

   public int g() {
      return y(this.U);
   }

   public int e() {
      return this.K;
   }

   public int Q() {
      return this.W;
   }

   public String v() {
      return this.O.name().toLowerCase(Locale.ROOT);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   private enum k {
      B(),
      d(),
      U();

      // $VF: Irreducible bytecode was duplicated to produce valid code
      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      
   }

   public enum w { c, o }
}
