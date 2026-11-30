package com.larpclient.loader.features.q3;

import com.larpclient.hh;
import com.larpclient.kt;
import com.larpclient.sv;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.Minecraft;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.decoration.ItemFrame;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.saveddata.maps.MapId;

public final class ru {
   private static  ru g;
   private static  sv k;
   private final List<List<Integer>> M = new ArrayList<>();
   private final List<Integer> W = new ArrayList<>();
   private int n = 1;
   private int E;
   private ru.n U;
   private int c = -1;
   private Map<Integer, Integer> N;
   private Map<Integer, Integer> f = new HashMap<>();
   private Map<Integer, Integer> l = new HashMap<>();
   private int b;
   private ru.n H = ((ru.n)null).P;
   private final long G = System.currentTimeMillis();
   private int B;
   private int Y;
   private int D;
   private boolean P;
   private boolean v;
   private boolean o = true;
   private boolean j;
   private long z;
   private int h;
   private int r = -1;
   private static  String[] a;
   private static  String[] d;

   private ru() {
   }

   public static ru W() {
      return g;
   }

   public void N(boolean var1) {
      this.j = var1;
   }

   public void X(Minecraft var1) {
      this.Q(var1, false);
   }

   public void Q(Minecraft var1, boolean var2) {
      boolean var3 = iq.Mk;
      ru var10000 = this;
      if (!var3) {
         if (!this.P) {
            in.q().t();
            this.M.clear();
            if (var3) {
               return;
            }

            this.W.clear();
            this.h = 0;
            this.r = -1;
            this.c = -1;
            this.B = 0;
            this.Y = 0;
            this.P = true;
            this.v = var2;
            label24:
            if (this.N == null) {
               Minecraft var4 = var1;
               if (!var3) {
                  if (var1 == null) {
                     break label24;
                  }

                  var4 = var1;
               }

               if (var4.player != null) {
                  this.N = this.u(var1);
                  this.f = new HashMap<>(this.N);
                  this.l = new HashMap<>(this.N);
                  this.b = 0;
               }
            }
         }

         var10000 = this;
      }

      var10000.D++;
   }

   public void k(Minecraft var1, in var2, boolean var3) {
      com.larpclient.sv var25 = null;
      java.lang.String var29 = null;
      int var26 = 0;
      int var22 = 0;
      ru var24 = null;
      ru var27 = null;
      boolean var4 = iq.Mk;
      label269:
      if (var3) {
         Minecraft var10000 = var1;
         if (!var4) {
            if (var1 == null) {
               break label269;
            }

            var10000 = var1;
         }

         if (var10000.player != null) {
            label261: {
               in var16 = var2;
               if (!var4) {
                  if (var2 == null) {
                     break label261;
                  }

                  var16 = var2;
               }

               if (var16.isSwapBusy()) {
                  return;
               }
            }

            Map var5;
            label255: {
               label254: {
                  var5 = this.u(var1);
                  if (!var4) {
                     if (var5.equals(this.l)) {
                        break label254;
                     }

                     this.l = new HashMap<>(var5);
                     this.b = 0;
                  }

                  if (!var4) {
                     break label255;
                  }
               }

               this.b++;
            }

            ru var17 = this;
            if (!var4) {
               if (this.N == null) {
                  this.N = new HashMap<>(var5);
                  this.f = new HashMap<>(var5);
                  this.l = new HashMap<>(var5);
                  return;
               }

               var17 = this;
            }

            if (!var4) {
               if (!var17.P) {
                  this.N = new HashMap<>(var5);
                  this.f = new HashMap<>(var5);
                  this.l = new HashMap<>(var5);
                  this.B = 0;
                  this.Y = 0;
                  return;
               }

               var17 = this;
            }

            int var6 = var17.a(var5);
            ru var18 = this;
            if (!var4) {
               label213:
               if (this.b >= 2) {
                  int var19 = var6;
                  ru var10001 = this;
                  if (!var4) {
                     if (var6 <= this.B) {
                        break label213;
                     }

                     var19 = var6;
                     var10001 = this;
                  }

                  int var7 = var19 - var10001.B;
                  int var8 = Math.min(var7, this.D);
                  int var20 = var7;
                  if (!var4) {
                     if (var7 > var8) {
                        hh.y("BJ hand ignored duplicate map-count rise=" + var7 + " activations=" + this.D);
                     }

                     var20 = var8;
                  }

                  if (!var4) {
                     if (var20 == 0) {
                        break label213;
                     }

                     var20 = 0;
                  }

                  int var9 = var20;

                  for (Entry var11 : var5.entrySet()) {
                     if (var4) {
                        break label213;
                     }

                     int var12 = Math.max(0, (Integer)var11.getValue() - this.f.getOrDefault(var11.getKey(), 0));

                     while (true) {
                        if (var12-- > 0) {
                           var22 = var9;
                           if (var4 || var4) {
                              break;
                           }

                           if (var9 < var8) {
                              label230: {
                                 int var13 = this.z(var1, var2, (Integer)var11.getKey());
                                 int var23 = var13;
                                 if (!var4) {
                                    if (var13 < 1) {
                                       break label230;
                                    }

                                    var23 = var13;
                                 }

                                 if (var23 <= 10) {
                                    var2.J(var13, (Integer)var11.getKey());
                                    this.D(var13);
                                    this.D--;
                                    var9++;
                                    this.f.merge((Integer)var11.getKey(), 1, Integer::sum);
                                 }
                              }

                              if (!var4) {
                                 continue;
                              }
                           }
                        }

                        var22 = var9;
                        break;
                     }

                     if (var22 >= var8 || var4) {
                        break;
                     }
                  }

                  if (var9 > 0) {
                     this.B += var9;
                  }
               }

               var18 = this;
            }

            int var28;
            label199: {
               label275: {
                  var28 = var6;
                  if (!var4) {
                     if (var6 > 0) {
                        break label275;
                     }

                     var28 = (com.larpclient.loader.features.q3.n.y().w() ? 1 : 0);
                  }

                  if (var4) {
                     break label199;
                  }

                  if (var28 == 0) {
                     var28 = this.Y + 1;
                     break label199;
                  }
               }

               var28 = 0;
            }

            var18.Y = var28;
            var24 = this;
            label188:
            if (!var4) {
               if (this.h > 0) {
                  var24 = this;
                  if (var4) {
                     break label188;
                  }

                  if (this.Y >= 1) {
                     var24 = this;
                     if (var4) {
                        break label188;
                     }

                     if (this.Y % 5 == 1) {
                        Object[] var10002;
                        Object[] var10003;
                        byte var10004;
                        int var10005;
                        label180: {
                           label276: {
                              var25 = k;
                              var29 = a(-9136, -20915);
                              var10002 = new Object[]{this.n(), null, null, null, null};
                              var10003 = var10002;
                              var10004 = 1;
                              var10005 = this.h;
                              if (!var4) {
                                 var10002[1] = this.h;
                                 var10002[2] = var6;
                                 var10002[3] = this.Y;
                                 var10003 = var10002;
                                 var10004 = 4;
                                 if (var2 == null) {
                                    break label276;
                                 }

                                 var10005 = (var2.isSwapBusy() ? 1 : 0);
                              }

                              if (var4) {
                                 break label180;
                              }

                              if (var10005 != 0) {
                                 var10005 = 1;
                                 break label180;
                              }
                           }

                           var10005 = 0;
                        }

                        var10003[var10004] = Boolean.valueOf((var10005 != 0));
                        var25.Q(var29, var10002);
                     }
                  }
               }

               var24 = this;
            }

            var26 = var24.h;
            label166:
            if (!var4) {
               if (var24.h > 0) {
                  var26 = this.Y;
                  if (var4) {
                     break label166;
                  }

                  label162:
                  if (this.Y >= 6) {
                     k.Q(a(-9128, 27344), new Object[]{this.n()});
                     this.M.clear();
                     this.W.clear();
                     this.h = 0;
                     this.r = -1;
                     this.c = -1;
                     this.N = new HashMap<>(var5);
                     this.f = new HashMap<>(var5);
                     if (!var4) {
                        this.l = new HashMap<>(var5);
                        this.B = 0;
                        this.Y = 0;
                        this.D = 0;
                        this.P = false;
                        if (this.H == ((ru.n)null).P) {
                           var26 = this.E;
                           if (var4) {
                              break label166;
                           }

                           if (this.E == 0) {
                              break label162;
                           }
                        }

                        this.H = ((ru.n)null).P;
                        this.E = 0;
                     }

                     hh.Q(a(-9152, 11734), a(-9121, 2323));
                  }
               }

               var26 = (com.larpclient.loader.features.q3.n.y().t() ? 1 : 0);
            }

            if (!var4) {
               if (var26 != 0) {
                  this.r();
               }

               var26 = this.n * 2 + 1;
            }

            label149: {
               label148: {
                  int var14 = var26;
                  if (!var4) {
                     if (this.h >= var14) {
                        var27 = this;
                        if (var4) {
                           break label148;
                        }

                        if (this.H == ((ru.n)null).i) {
                           label143: {
                              int[] var15 = this.M(var2);
                              if (!var4) {
                                 if (var15 == null) {
                                    this.r = -1;
                                    this.c = -1;
                                    if (!var4) {
                                       break label143;
                                    }
                                 }

                                 this.r = var15[0];
                              }

                              this.c = var15[1];
                           }

                           if (!var4) {
                              break label149;
                           }
                        }
                     }

                     this.r = -1;
                  }

                  var27 = this;
               }

               var27.c = -1;
            }

            this.t(var2);
            return;
         }
      }

      this.i();
   }

   public boolean u(int var1, int var2) {
      boolean var3 = iq.Mk;
      ru var10000 = this;
      if (!var3) {
         if (this.H != ((ru.n)null).i) {
            return true;
         }

         var10000 = this;
      }

      if (!var3) {
         if (var10000.M.isEmpty()) {
            return true;
         }

         var10000 = this;
      }

      int var4 = var10000.n();
      int var6 = var4;
      if (!var3) {
         if (var4 < 0) {
            return false;
         }

         var6 = var4;
      }

      if (!var3) {
         if (var6 >= 2) {
            if (var3) {
               return (var1 != 0);
            }

            label64:
            if (var1 >= 1) {
               int var7 = var2;
               if (!var3) {
                  if (var2 < 1) {
                     break label64;
                  }

                  var7 = G(this.W, var1).total;
               }

               int var5 = var7;
               int var8 = var5;
               if (!var3) {
                  if (var5 >= 17) {
                     if (var3) {
                        return (var5 != 0);
                     }

                     if (var5 <= 21) {
                        if (var3) {
                           return (var5 != 0);
                        }

                        if (var5 > var4) {
                           return false;
                        }
                     }
                  }

                  var8 = 1;
               }

               return (var8 != 0);
            }
         }

         var6 = 1;
      }

      return (var6 != 0);
   }

   private void t(in var1) {
      int var8 = 0;
      ru var5 = null;
      boolean var2 = iq.Mk;
      in var10000 = var1;
      if (!var2) {
         if (var1 == null) {
            return;
         }

         var10000 = var1;
      }

      label84: {
         boolean var4 = var10000.isSwapBusy();
         if (!var2) {
            if (var4) {
               return;
            }

            var5 = this;
            if (var2) {
               break label84;
            }

            var4 = this.j;
         }

         if (!var4) {
            return;
         }

         var5 = this;
      }

      label86: {
         int var6 = var5.r;
         if (!var2) {
            if (var5.r >= 1) {
               label89: {
                  int var3 = var1.getPendingValue();
                  if (!var2) {
                     label56: {
                        if (var3 == this.r) {
                           var10000 = var1;
                           if (var2) {
                              break label56;
                           }

                           if (var1.getQueuedValueAt(1) == this.c) {
                              break label89;
                           }
                        }

                        var10000 = var1;
                     }

                     var10000.queueForceSequence(this.r, this.c);
                  }

                  Serializable var10;
                  label48: {
                     var8 = this.n();
                     ru var10001 = this;
                     if (!var2) {
                        if (this.c >= 1) {
                           var10 = this.r + "->" + this.c;
                           break label48;
                        }

                        var10001 = this;
                     }

                     var10 = var10001.r;
                  }

                  hh.y("SRIG " + var8 + " armed plan rec=" + var10);
               }

               if (!var2) {
                  return;
               }
            }

            var10000 = var1;
            if (var2) {
               break label86;
            }

            var6 = (var1.hasQueuedForce() ? 1 : 0);
         }

         if (var6 == 0) {
            return;
         }

         var10000 = var1;
      }

      var10000.clearQueue();
      hh.y("SRIG " + this.n() + " cleared plan (no recommendation)");
   }

   private void D(int var1) {
      ru var4 = null;
      label48: {
         int var3 = this.n;
         boolean var2 = iq.Mk;
         int var10000 = this.h;
         if (!var2) {
            if (this.h < var3) {
               this.J(this.h, var1);
               if (!var2) {
                  break label48;
               }
            }

            var10000 = this.h;
         }

         label49: {
            if (!var2) {
               if (var10000 == var3) {
                  this.W.add(var1);
                  if (!var2) {
                     break label48;
                  }
               }

               var4 = this;
               if (var2) {
                  break label49;
               }

               var10000 = this.h;
            }

            if (var10000 <= var3 * 2) {
               this.J(this.h - var3 - 1, var1);
               if (!var2) {
                  break label48;
               }
            }

            var4 = this;
         }

         if (!var2) {
            if (var4.H == ((ru.n)null).P) {
               this.J(this.E, var1);
               if (!var2) {
                  break label48;
               }
            }

            var4 = this;
         }

         var4.W.add(var1);
      }

      this.h++;
   }

   private void J(int var1, int var2) {
      boolean var3 = iq.Mk;

      while (true) {
         if (this.M.size() <= var1) {
            if (var3) {
               break;
            }

            this.M.add(new ArrayList<>());
            if (!var3) {
               continue;
            }
         }

         this.M.get(var1).add(var2);
         break;
      }
   }

   private int[] M(in param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic com/larpclient/loader/features/q3/iq.Mk Z
      // 003: istore 2
      // 004: aload 0
      // 005: getfield com/larpclient/loader/features/q3/ru.H Lcom/larpclient/loader/features/q3/ru$n;
      // 008: getstatic com/larpclient/loader/features/q3/ru$n.i Lcom/larpclient/loader/features/q3/ru$n;
      // 00b: if_acmpne 012
      // 00e: bipush 1
      // 00f: goto 013
      // 012: bipush 0
      // 013: istore 3
      // 014: iload 3
      // 015: ifeq 01f
      // 018: aload 0
      // 019: getfield com/larpclient/loader/features/q3/ru.W Ljava/util/List;
      // 01c: goto 023
      // 01f: aload 0
      // 020: invokevirtual com/larpclient/loader/features/q3/ru.e ()Ljava/util/List;
      // 023: astore 4
      // 025: aload 4
      // 027: invokeinterface java/util/List.isEmpty ()Z 1
      // 02c: iload 2
      // 02d: ifne 036
      // 030: ifeq 035
      // 033: aconst_null
      // 034: areturn
      // 035: iload 3
      // 036: iload 2
      // 037: ifne 041
      // 03a: ifeq 044
      // 03d: aload 0
      // 03e: invokevirtual com/larpclient/loader/features/q3/ru.n ()I
      // 041: goto 04e
      // 044: aload 0
      // 045: getfield com/larpclient/loader/features/q3/ru.W Ljava/util/List;
      // 048: invokestatic com/larpclient/loader/features/q3/ru.a (Ljava/util/List;)Lcom/larpclient/loader/features/q3/ru$k;
      // 04b: getfield com/larpclient/loader/features/q3/ru$k.total I
      // 04e: istore 5
      // 050: iload 3
      // 051: iload 2
      // 052: ifne 064
      // 055: ifeq 063
      // 058: iload 5
      // 05a: iload 2
      // 05b: ifne 064
      // 05e: ifge 063
      // 061: aconst_null
      // 062: areturn
      // 063: iload 3
      // 064: iload 2
      // 065: ifne 07f
      // 068: ifeq 07e
      // 06b: aload 4
      // 06d: invokestatic com/larpclient/loader/features/q3/ru.a (Ljava/util/List;)Lcom/larpclient/loader/features/q3/ru$k;
      // 070: getfield com/larpclient/loader/features/q3/ru$k.total I
      // 073: iload 2
      // 074: ifne 07f
      // 077: bipush 17
      // 079: if_icmplt 07e
      // 07c: aconst_null
      // 07d: areturn
      // 07e: bipush -1
      // 07f: istore 6
      // 081: bipush -1
      // 082: istore 7
      // 084: bipush 1
      // 085: istore 8
      // 087: iload 8
      // 089: bipush 10
      // 08b: if_icmpgt 0fe
      // 08e: aload 1
      // 08f: iload 8
      // 091: iload 2
      // 092: ifne 201
      // 095: invokevirtual com/larpclient/loader/features/q3/in.getTemplateForValue (I)Lnet/minecraft/world/level/saveddata/maps/MapId;
      // 098: ifnonnull 09e
      // 09b: goto 0f7
      // 09e: aload 4
      // 0a0: iload 8
      // 0a2: invokestatic com/larpclient/loader/features/q3/ru.G (Ljava/util/List;I)Lcom/larpclient/loader/features/q3/ru$k;
      // 0a5: getfield com/larpclient/loader/features/q3/ru$k.total I
      // 0a8: istore 9
      // 0aa: iload 2
      // 0ab: ifne 0fa
      // 0ae: iload 9
      // 0b0: bipush 21
      // 0b2: if_icmpgt 0f7
      // 0b5: iload 9
      // 0b7: iload 2
      // 0b8: ifne 0c5
      // 0bb: bipush 17
      // 0bd: if_icmpge 0c3
      // 0c0: goto 0f7
      // 0c3: iload 9
      // 0c5: iload 2
      // 0c6: ifne 0e1
      // 0c9: iload 5
      // 0cb: if_icmple 0df
      // 0ce: iload 6
      // 0d0: iload 2
      // 0d1: ifne 0e1
      // 0d4: ifge 0df
      // 0d7: iload 8
      // 0d9: istore 6
      // 0db: iload 2
      // 0dc: ifeq 0f7
      // 0df: iload 9
      // 0e1: iload 2
      // 0e2: ifne 0ec
      // 0e5: iload 5
      // 0e7: if_icmpne 0f7
      // 0ea: iload 7
      // 0ec: iload 2
      // 0ed: ifne 0f5
      // 0f0: ifge 0f7
      // 0f3: iload 8
      // 0f5: istore 7
      // 0f7: iinc 8 1
      // 0fa: iload 2
      // 0fb: ifeq 087
      // 0fe: iload 6
      // 100: iload 2
      // 101: ifne 116
      // 104: bipush 1
      // 105: if_icmplt 115
      // 108: bipush 2
      // 109: newarray 10
      // 10b: dup
      // 10c: bipush 0
      // 10d: iload 6
      // 10f: iastore
      // 110: dup
      // 111: bipush 1
      // 112: bipush -1
      // 113: iastore
      // 114: areturn
      // 115: bipush 1
      // 116: istore 8
      // 118: iload 8
      // 11a: bipush 10
      // 11c: if_icmpgt 1d9
      // 11f: iload 2
      // 120: ifne 1f0
      // 123: aload 1
      // 124: iload 8
      // 126: invokevirtual com/larpclient/loader/features/q3/in.getTemplateForValue (I)Lnet/minecraft/world/level/saveddata/maps/MapId;
      // 129: ifnonnull 12f
      // 12c: goto 1d2
      // 12f: aload 4
      // 131: iload 8
      // 133: invokestatic com/larpclient/loader/features/q3/ru.G (Ljava/util/List;I)Lcom/larpclient/loader/features/q3/ru$k;
      // 136: getfield com/larpclient/loader/features/q3/ru$k.total I
      // 139: istore 9
      // 13b: iload 9
      // 13d: iload 2
      // 13e: ifne 14a
      // 141: bipush 21
      // 143: if_icmple 149
      // 146: goto 1d2
      // 149: iload 3
      // 14a: iload 2
      // 14b: ifne 153
      // 14e: ifeq 15b
      // 151: iload 9
      // 153: bipush 17
      // 155: if_icmplt 15b
      // 158: goto 1d2
      // 15b: new java/util/ArrayList
      // 15e: dup
      // 15f: aload 4
      // 161: invokespecial java/util/ArrayList.<init> (Ljava/util/Collection;)V
      // 164: astore 10
      // 166: aload 10
      // 168: iload 8
      // 16a: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 16d: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 172: pop
      // 173: bipush 1
      // 174: istore 11
      // 176: iload 11
      // 178: bipush 10
      // 17a: if_icmpgt 1d2
      // 17d: aload 1
      // 17e: iload 11
      // 180: iload 2
      // 181: ifne 201
      // 184: invokevirtual com/larpclient/loader/features/q3/in.getTemplateForValue (I)Lnet/minecraft/world/level/saveddata/maps/MapId;
      // 187: ifnonnull 18d
      // 18a: goto 1cb
      // 18d: aload 10
      // 18f: iload 11
      // 191: invokestatic com/larpclient/loader/features/q3/ru.G (Ljava/util/List;I)Lcom/larpclient/loader/features/q3/ru$k;
      // 194: getfield com/larpclient/loader/features/q3/ru$k.total I
      // 197: istore 12
      // 199: iload 2
      // 19a: ifne 1ce
      // 19d: iload 12
      // 19f: bipush 21
      // 1a1: if_icmpgt 1cb
      // 1a4: iload 12
      // 1a6: iload 2
      // 1a7: ifne 1b4
      // 1aa: bipush 17
      // 1ac: if_icmpge 1b2
      // 1af: goto 1cb
      // 1b2: iload 12
      // 1b4: iload 2
      // 1b5: ifne 1be
      // 1b8: iload 5
      // 1ba: if_icmple 1cb
      // 1bd: bipush 2
      // 1be: newarray 10
      // 1c0: dup
      // 1c1: bipush 0
      // 1c2: iload 8
      // 1c4: iastore
      // 1c5: dup
      // 1c6: bipush 1
      // 1c7: iload 11
      // 1c9: iastore
      // 1ca: areturn
      // 1cb: iinc 11 1
      // 1ce: iload 2
      // 1cf: ifeq 176
      // 1d2: iinc 8 1
      // 1d5: iload 2
      // 1d6: ifeq 118
      // 1d9: iload 7
      // 1db: iload 2
      // 1dc: ifne 1f1
      // 1df: bipush 1
      // 1e0: if_icmplt 1f0
      // 1e3: bipush 2
      // 1e4: newarray 10
      // 1e6: dup
      // 1e7: bipush 0
      // 1e8: iload 7
      // 1ea: iastore
      // 1eb: dup
      // 1ec: bipush 1
      // 1ed: bipush -1
      // 1ee: iastore
      // 1ef: areturn
      // 1f0: bipush 1
      // 1f1: istore 8
      // 1f3: iload 8
      // 1f5: bipush 10
      // 1f7: if_icmpgt 2b4
      // 1fa: iload 2
      // 1fb: ifne 2c8
      // 1fe: aload 1
      // 1ff: iload 8
      // 201: invokevirtual com/larpclient/loader/features/q3/in.getTemplateForValue (I)Lnet/minecraft/world/level/saveddata/maps/MapId;
      // 204: ifnonnull 20a
      // 207: goto 2ad
      // 20a: aload 4
      // 20c: iload 8
      // 20e: invokestatic com/larpclient/loader/features/q3/ru.G (Ljava/util/List;I)Lcom/larpclient/loader/features/q3/ru$k;
      // 211: getfield com/larpclient/loader/features/q3/ru$k.total I
      // 214: istore 9
      // 216: iload 9
      // 218: iload 2
      // 219: ifne 225
      // 21c: bipush 21
      // 21e: if_icmple 224
      // 221: goto 2ad
      // 224: iload 3
      // 225: iload 2
      // 226: ifne 22e
      // 229: ifeq 236
      // 22c: iload 9
      // 22e: bipush 17
      // 230: if_icmplt 236
      // 233: goto 2ad
      // 236: new java/util/ArrayList
      // 239: dup
      // 23a: aload 4
      // 23c: invokespecial java/util/ArrayList.<init> (Ljava/util/Collection;)V
      // 23f: astore 10
      // 241: aload 10
      // 243: iload 8
      // 245: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 248: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 24d: pop
      // 24e: bipush 1
      // 24f: istore 11
      // 251: iload 11
      // 253: bipush 10
      // 255: if_icmpgt 2ad
      // 258: iload 2
      // 259: ifne 2b0
      // 25c: aload 1
      // 25d: iload 11
      // 25f: invokevirtual com/larpclient/loader/features/q3/in.getTemplateForValue (I)Lnet/minecraft/world/level/saveddata/maps/MapId;
      // 262: ifnonnull 268
      // 265: goto 2a6
      // 268: aload 10
      // 26a: iload 11
      // 26c: invokestatic com/larpclient/loader/features/q3/ru.G (Ljava/util/List;I)Lcom/larpclient/loader/features/q3/ru$k;
      // 26f: getfield com/larpclient/loader/features/q3/ru$k.total I
      // 272: istore 12
      // 274: iload 2
      // 275: ifne 2a9
      // 278: iload 12
      // 27a: bipush 21
      // 27c: if_icmpgt 2a6
      // 27f: iload 12
      // 281: iload 2
      // 282: ifne 28f
      // 285: bipush 17
      // 287: if_icmpge 28d
      // 28a: goto 2a6
      // 28d: iload 12
      // 28f: iload 2
      // 290: ifne 299
      // 293: iload 5
      // 295: if_icmpne 2a6
      // 298: bipush 2
      // 299: newarray 10
      // 29b: dup
      // 29c: bipush 0
      // 29d: iload 8
      // 29f: iastore
      // 2a0: dup
      // 2a1: bipush 1
      // 2a2: iload 11
      // 2a4: iastore
      // 2a5: areturn
      // 2a6: iinc 11 1
      // 2a9: iload 2
      // 2aa: ifeq 251
      // 2ad: iinc 8 1
      // 2b0: iload 2
      // 2b1: ifeq 1f3
      // 2b4: iload 3
      // 2b5: iload 2
      // 2b6: ifne 2c5
      // 2b9: ifeq 2c8
      // 2bc: aload 0
      // 2bd: aload 1
      // 2be: aload 4
      // 2c0: iload 5
      // 2c2: invokevirtual com/larpclient/loader/features/q3/ru.R (Lcom/larpclient/loader/features/q3/in;Ljava/util/List;I)I
      // 2c5: goto 2d1
      // 2c8: aload 0
      // 2c9: aload 1
      // 2ca: aload 4
      // 2cc: iload 5
      // 2ce: invokevirtual com/larpclient/loader/features/q3/ru.q (Lcom/larpclient/loader/features/q3/in;Ljava/util/List;I)I
      // 2d1: istore 8
      // 2d3: iload 8
      // 2d5: iload 2
      // 2d6: ifne 2de
      // 2d9: bipush 1
      // 2da: if_icmplt 2ec
      // 2dd: bipush 2
      // 2de: newarray 10
      // 2e0: dup
      // 2e1: bipush 0
      // 2e2: iload 8
      // 2e4: iastore
      // 2e5: dup
      // 2e6: bipush 1
      // 2e7: bipush -1
      // 2e8: iastore
      // 2e9: goto 2ed
      // 2ec: aconst_null
      // 2ed: areturn
   }

   private List<Integer> e() {
      boolean var1 = iq.Mk;
      Object var10000 = this;
      if (!var1) {
         if (this.E < 0) {
            return new ArrayList<>();
         }

         var10000 = this;
      }

      if (!var1) {
         if (((ru)var10000).E >= this.M.size()) {
            return new ArrayList<>();
         }

         var10000 = this.M.get(this.E);
      }

      return (List<Integer>)var10000;
   }

   private int q(in var1, List<Integer> var2, int var3) {
      in var9 = null;
      int var10000 = (iq.Mk ? 1 : 0);
      ArrayList var5 = new ArrayList();
      boolean var4 = (var10000 != 0);
      ArrayList var6 = new ArrayList();
      int var7 = 1;

      while (true) {
         if (var7 <= 10) {
            var9 = var1;
            if (var4) {
               break;
            }

            label61:
            if (var1.getTemplateForValue(var7) != null) {
               int var8 = G(var2, var7).total;
               var10000 = var8;
               if (!var4) {
                  if (var8 > 21) {
                     break label61;
                  }

                  var10000 = var8;
               }

               if (!var4) {
                  if (var10000 > var3) {
                     var5.add(var7);
                     if (!var4) {
                        break label61;
                     }
                  }

                  var10000 = var8;
               }

               if (!var4 && var10000 == var3) {
                  var6.add(var7);
               }
            }

            var7++;
            if (!var4) {
               continue;
            }
         }

         ArrayList var11 = var5;
         if (!var4) {
            if (!var5.isEmpty()) {
               return (Integer)var5.get(ThreadLocalRandom.current().nextInt(var5.size()));
            }

            var11 = var6;
         }

         var10000 = (var11.isEmpty() ? 1 : 0);
         if (!var4) {
            if (var10000 == 0) {
               var9 = var6.get(ThreadLocalRandom.current().nextInt(var6.size()));
               break;
            }

            var10000 = this.r(var1, var2);
         }

         return var10000;
      }

      return (Integer)var9;
   }

   private int Z() {
      int var10000 = (iq.Mk ? 1 : 0);
      int var2 = 0;
      Iterator var3 = this.M.iterator();
      boolean var1 = (var10000 != 0);

      while (true) {
         if (var3.hasNext()) {
            List var4 = (List)var3.next();
            var10000 = var2;
            if (var1) {
               break;
            }

            var2 = Math.max(var2, a(var4).total);
            if (!var1) {
               continue;
            }
         }

         var10000 = var2;
         break;
      }

      return var10000;
   }

   private void r() {
      int var2 = -1;
      int var3 = 0;
      boolean var1 = iq.Mk;

      int var10000;
      while (true) {
         if (var3 < this.n) {
            var10000 = var2;
            if (var1 || var1) {
               break;
            }

            if (var2 < 0) {
               label49: {
                  var10000 = var3;
                  label48:
                  if (!var1) {
                     if (var3 < this.M.size()) {
                        var10000 = a(this.M.get(var3)).total;
                        if (var1) {
                           break label48;
                        }

                        if (var10000 >= 17) {
                           break label49;
                        }
                     }

                     var10000 = var3;
                  }

                  var2 = var10000;
               }

               var3++;
               if (!var1) {
                  continue;
               }
            }
         }

         var10000 = var2;
         break;
      }

      if (var10000 >= 0) {
         this.E = var2;
      }

      ru.n var5;
      label33: {
         ru var10001 = this;
         if (!var1) {
            if (this.U == null) {
               var5 = var2 < 0 ? ((ru.n)null).i : ((ru.n)null).P;
               break label33;
            }

            var10001 = this;
         }

         var5 = var10001.U;
      }

      this.H = var5;
   }

   private int n() {
      int var2 = -1;
      int var10000 = (iq.Mk ? 1 : 0);
      Iterator var3 = this.M.iterator();
      boolean var1 = (var10000 != 0);

      while (true) {
         if (var3.hasNext()) {
            List var4 = (List)var3.next();
            var10000 = a(var4).total;
            if (var1) {
               break;
            }

            label21: {
               int var5 = var10000;
               var10000 = var5;
               if (!var1) {
                  if (var5 > 21) {
                     break label21;
                  }

                  var10000 = Math.max(var2, var5);
               }

               var2 = var10000;
            }

            if (!var1) {
               continue;
            }
         }

         var10000 = var2;
         break;
      }

      return var10000;
   }

   private int R(in var1, List<Integer> var2, int var3) {
      Integer var22 = null;
      ArrayList var24 = null;
      int var10000 = (iq.Mk ? 1 : 0);
      int var5 = a(var2).total;
      boolean var4 = (var10000 != 0);
      var10000 = var5;
      if (!var4) {
         if (var5 < 17) {
            ArrayList var6 = new ArrayList();
            ArrayList var7 = new ArrayList();
            int var8 = 1;

            label180: {
               while (true) {
                  if (var8 <= 10) {
                     if (var4) {
                        break;
                     }

                     label174: {
                        if (var1.getTemplateForValue(var8) != null) {
                           int var9 = G(var2, var8).total;
                           if (var4) {
                              break label174;
                           }

                           label171:
                           if (var9 <= 21) {
                              var10000 = var9;
                              if (!var4) {
                                 if (var9 < 17) {
                                    break label171;
                                 }

                                 var10000 = var9;
                              }

                              if (!var4) {
                                 if (var10000 > var3) {
                                    int var10 = 0;

                                    while (var10 < 6) {
                                       if (var4) {
                                          return (Integer)var6.get(var8);
                                       }

                                       var6.add(var8);
                                       var10++;
                                       if (var4) {
                                          break;
                                       }
                                    }

                                    if (!var4) {
                                       break label171;
                                    }
                                 }

                                 var10000 = var9;
                              }

                              if (!var4 && var10000 == var3) {
                                 var7.add(var8);
                              }
                           }
                        }

                        var8++;
                     }

                     if (!var4) {
                        continue;
                     }
                  }

                  var10000 = (var6.isEmpty() ? 1 : 0);
                  if (var4) {
                     break label180;
                  }

                  if (var10000 == 0) {
                     Iterator var13 = var7.iterator();

                     while (true) {
                        if (var13.hasNext()) {
                           var22 = (Integer)var13.next();
                           if (var4) {
                              break;
                           }

                           int var15 = var22;
                           var6.add(var15);
                           if (!var4) {
                              continue;
                           }
                        }

                        var22 = (Integer)var6.get(ThreadLocalRandom.current().nextInt(var6.size()));
                        break;
                     }

                     return var22;
                  }
                  break;
               }

               var10000 = var5;
            }

            if (!var4) {
               label134: {
                  label133:
                  if (var10000 < 17) {
                     ArrayList var14 = new ArrayList();
                     int var16 = 1;

                     while (var16 <= 10) {
                        if (var4) {
                           break label133;
                        }

                        if (var1.getTemplateForValue(var16) != null) {
                           label199: {
                              int var17 = G(var2, var16).total;
                              var10000 = var17;
                              if (!var4) {
                                 if (var17 == 16) {
                                    var10000 = 6;
                                    break label199;
                                 }

                                 var10000 = var17;
                              }

                              if (!var4) {
                                 if (var10000 == 15) {
                                    var10000 = 4;
                                    break label199;
                                 }

                                 var10000 = var17;
                              }

                              if (!var4) {
                                 var10000 = var10000 == 14 ? 2 : 0;
                              }
                           }

                           int var11 = var10000;
                           int var12 = 0;

                           while (var12 < var11) {
                              if (var4) {
                                 return (Integer)var14.get(var16);
                              }

                              var14.add(var16);
                              var12++;
                              if (var4) {
                                 break;
                              }
                           }
                        }

                        var16++;
                        if (var4) {
                           break;
                        }
                     }

                     var24 = var14;
                     if (var4) {
                        break label134;
                     }

                     if (!var14.isEmpty()) {
                        return (Integer)var14.get(ThreadLocalRandom.current().nextInt(var14.size()));
                     }
                  }

                  var24 = var7;
               }

               var10000 = (var24.isEmpty() ? 1 : 0);
            }

            if (!var4) {
               if (var10000 == 0) {
                  return (Integer)var7.get(ThreadLocalRandom.current().nextInt(var7.size()));
               }

               var10000 = this.r(var1, var2);
            }

            return var10000;
         }

         var10000 = -1;
      }

      return var10000;
   }

   private int r(in var1, List<Integer> var2) {
      int var4 = -1;
      int var5 = -1;
      int var6 = 1;
      boolean var3 = iq.Mk;

      while (var6 <= 10) {
         label30: {
            if (var1.getTemplateForValue(var6) != null) {
               int var7 = G(var2, var6).total;
               if (var3) {
                  break label30;
               }

               label27:
               if (var7 <= 21) {
                  int var10000 = var7;
                  if (!var3) {
                     if (var7 <= var5) {
                        break label27;
                     }

                     var5 = var7;
                     var10000 = var6;
                  }

                  var4 = var10000;
               }
            }

            var6++;
         }

         if (var3) {
            break;
         }
      }

      return var4;
   }

   private Map<Integer, Integer> u(Minecraft var1) {
      Minecraft var12 = null;
      HashMap var3 = new HashMap();
      boolean var10000 = iq.Mk;
      com.larpclient.loader.features.q3.n var4 = com.larpclient.loader.features.q3.n.y();
      int var5 = 0;
      boolean var2 = var10000;

      while (true) {
         if (var5 < var1.player.getInventory().getContainerSize()) {
            var12 = var1;
            if (var2) {
               break;
            }

            ItemStack var6 = var1.player.getInventory().getItem(var5);
            int var7 = var4.z(var5, var6);
            if (!var2) {
               if (var7 < var6.getCount()) {
                  this.e(var3, var7 == 0 ? var6 : var6.copyWithCount(var6.getCount() - var7));
               }

               var5++;
            }

            if (!var2) {
               continue;
            }
         }

         var12 = var1;
         break;
      }

      if (!var2) {
         if (var12.level == null) {
            return var3;
         }

         var12 = var1;
      }

      for (Entity var10 : var12.level.entitiesForRendering()) {
         label75: {
            Entity var13 = var10;
            if (!var2) {
               if (var10 instanceof ItemFrame var11) {
                  this.e(var3, var11.getItem());
                  if (!var2) {
                     break label75;
                  }
               }

               var13 = var10;
            }

            if (!var2) {
               if (!(var13 instanceof ItemEntity)) {
                  break label75;
               }

               var13 = var10;
            }

            ItemEntity var8 = (ItemEntity)var13;
            this.e(var3, var8.getItem());
         }

         if (var2) {
            break;
         }
      }

      return var3;
   }

   private void e(Map<Integer, Integer> var1, ItemStack var2) {
      boolean var3 = iq.Mk;
      Object var10000 = var2;
      if (!var3) {
         if (var2 == null) {
            return;
         }

         var10000 = var2;
      }

      if (!var3) {
         if (var10000.isEmpty()) {
            return;
         }

         var10000 = var2;
      }

      if (!var3) {
         if (!var10000.is(Items.FILLED_MAP)) {
            return;
         }

         var10000 = var2.getComponents().get(DataComponents.MAP_ID);
      }

      MapId var4 = (MapId)var10000;
      if (var4 != null && !var3 && this.k(var4) >= 1) {
         var1.merge(var4.id(), var2.getCount(), Integer::sum);
      }
   }

   private int k(MapId var1) {
      int var10000 = (iq.Mk ? 1 : 0);
      com.larpclient.loader.features.q3.n var3 = com.larpclient.loader.features.q3.n.y();
      boolean var2 = (var10000 != 0);
      var10000 = (this.v ? 1 : 0);
      if (!var2) {
         if (this.v) {
            byte var5 = (byte)(var3.Q() ? 1 : 0);
            if (var2) {
               return var5;
            }

            if (var5 != 0) {
               return var3.M(var1.id());
            }
         }

         var10000 = in.q().I(var1);
      }

      return var10000;
   }

   private int z(Minecraft var1, in var2, int var3) {
      ItemFrame var12 = null;
      int var5 = 0;
      boolean var4 = iq.Mk;

      ItemStack var6;
      MapId var7;
      int var13;
      label164: {
         ItemStack var8;
         MapId var9;
         label178: {
            while (true) {
               if (var5 < var1.player.getInventory().getContainerSize()) {
                  var6 = var1.player.getInventory().getItem(var5);
                  if (var4) {
                     break;
                  }

                  label138:
                  if (!var4) {
                     label149:
                     if (var6 != null) {
                        Object var10000 = var6;
                        if (!var4) {
                           if (var6.isEmpty()) {
                              break label149;
                           }

                           var10000 = var6;
                        }

                        if (!var4) {
                           if (!var10000.is(Items.FILLED_MAP)) {
                              break label149;
                           }

                           var10000 = var6.getComponents().get(DataComponents.MAP_ID);
                        }

                        var7 = (MapId)var10000;
                        if (var4) {
                           break label138;
                        }

                        if (var7 != null) {
                           var13 = var7.id();
                           if (var4) {
                              break label164;
                           }

                           if (var13 == var3) {
                              var13 = (i3.G().u(kt.J) ? 1 : 0);
                              break label164;
                           }
                        }
                     }

                     var5++;
                  }

                  if (!var4) {
                     continue;
                  }
               }

               Minecraft var14 = var1;
               if (!var4) {
                  if (var1.level == null) {
                     break;
                  }

                  var14 = var1;
               }

               for (Entity var11 : var14.level.entitiesForRendering()) {
                  Entity var15 = var11;
                  if (!var4) {
                     byte var16 = (byte)(var11 instanceof ItemFrame ? 1 : 0);
                     if (var4) {
                        return var16;
                     }

                     if (var16 == 0) {
                        continue;
                     }

                     var15 = var11;
                  }

                  var12 = (ItemFrame)var15;
                  var8 = var12.getItem();
                  Object var17 = var8;
                  if (!var4) {
                     if (var8 == null) {
                        continue;
                     }

                     var17 = var8;
                  }

                  if (!var4) {
                     if (var17.isEmpty()) {
                        continue;
                     }

                     var17 = var8;
                  }

                  if (!var4) {
                     if (!var17.is(Items.FILLED_MAP)) {
                        continue;
                     }

                     var17 = var8.getComponents().get(DataComponents.MAP_ID);
                  }

                  label171: {
                     var9 = (MapId)var17;
                     MapId var18 = var9;
                     if (!var4) {
                        if (var9 == null) {
                           break label171;
                        }

                        var18 = var9;
                     }

                     var13 = var18.id();
                     if (var4) {
                        break label178;
                     }

                     if (var13 == var3) {
                        var13 = (i3.G().u(kt.J) ? 1 : 0);
                        break label178;
                     }
                  }

                  if (var4) {
                     return -1;
                  }
               }

               return -1;
            }

            return -1;
         }

         if (!var4) {
            if (var13 != 0) {
               return this.k(var9);
            }

            var13 = (com.larpclient.loader.features.q3.n.y().t() ? 1 : 0);
         }

         if (!var4) {
            if (var13 != 0) {
               return var2.I(var9);
            }

            var13 = var2.z("item_frame[" + var12.getId() + "]", var8);
         }

         return var13;
      }

      if (!var4) {
         if (var13 != 0) {
            return this.k(var7);
         }

         var13 = (com.larpclient.loader.features.q3.n.y().t() ? 1 : 0);
      }

      if (!var4) {
         if (var13 != 0) {
            return var2.I(var7);
         }

         var13 = var2.z("inventory[" + var5 + "]", var6);
      }

      return var13;
   }

   private int a(Map<Integer, Integer> var1) {
      int var10000 = (iq.Mk ? 1 : 0);
      int var3 = 0;
      Iterator var4 = var1.entrySet().iterator();
      boolean var2 = (var10000 != 0);

      while (true) {
         if (var4.hasNext()) {
            Entry var5 = (Entry)var4.next();
            var10000 = var3;
            if (var2) {
               break;
            }

            var3 += Math.max(0, (Integer)var5.getValue() - this.N.getOrDefault(var5.getKey(), 0));
            if (!var2) {
               continue;
            }
         }

         var10000 = var3;
         break;
      }

      return var10000;
   }

   private void i() {
      in.q().t();
      this.M.clear();
      this.W.clear();
      this.N = null;
      this.f.clear();
      this.l.clear();
      this.b = 0;
      this.B = 0;
      this.Y = 0;
      this.D = 0;
      this.P = false;
      this.v = false;
      this.h = 0;
      this.r = -1;
      this.c = -1;
   }

   public int v() {
      return this.Z();
   }

   public int O() {
      return a(this.W).total;
   }

   public boolean Y() {
      return this.H == ((ru.n)null).i;
   }

   public int L(boolean[] var1) {
      boolean var2 = iq.Mk;
      int var10000 = (this.Y() ? 1 : 0);
      if (!var2) {
         if (var10000 == 0) {
            if (var2) {
               return this.h;
            }

            label42:
            if (this.h >= this.n * 2 + 1) {
               ru var5 = this;
               if (!var2) {
                  if (this.D > 0) {
                     break label42;
                  }

                  var5 = this;
               }

               List var3 = var5.e();
               int var4 = a(var3).total;
               var10000 = var4;
               if (!var2) {
                  if (var4 < 12) {
                     return -1;
                  }

                  var10000 = var4;
               }

               if (var2) {
                  return var10000;
               }

               if (var10000 < 17) {
                  return p(var3, var1);
               }

               return -1;
            }
         }

         var10000 = -1;
      }

      return var10000;
   }

   public boolean q(int var1, int var2) {
      return H(this.e(), var1, var2);
   }

   public static boolean H(List<Integer> var0, int var1, int var2) {
      boolean var3 = iq.Mk;
      int var10000 = (var0.isEmpty() ? 1 : 0);
      if (!var3) {
         if (var10000 == 0) {
            if (var3) {
               return (var1 != 0);
            }

            if (var1 >= 1) {
               if (var3) {
                  return (var1 != 0);
               }

               if (var1 <= 10) {
                  if (var3) {
                     return (var2 != 0);
                  }

                  label56:
                  if (var2 >= 1) {
                     var10000 = var2;
                     if (!var3) {
                        if (var2 > 10) {
                           break label56;
                        }

                        var10000 = G(var0, var1).total;
                     }

                     int var4 = var10000;
                     int var5 = G(var0, var2).total;
                     var10000 = var5;
                     if (!var3) {
                        if (var5 > 21) {
                           return false;
                        }

                        var10000 = var4;
                     }

                     if (var3) {
                        return (var10000 != 0);
                     }

                     if (var10000 < 17) {
                        return true;
                     }

                     if (var3) {
                        return (var5 != 0);
                     }

                     if (var5 >= 17) {
                        return true;
                     }

                     return false;
                  }
               }
            }
         }

         var10000 = 0;
      }

      return (var10000 != 0);
   }

   public static int p(List<Integer> var0, boolean[] var1) {
      ArrayList var10 = null;
      boolean var2 = iq.Mk;
      int var10000 = (var0.isEmpty() ? 1 : 0);
      if (!var2) {
         if (var10000 == 0) {
            var10000 = var1.length;
            if (var2) {
               return var10000;
            }

            if (var10000 >= 11) {
               ArrayList var3 = new ArrayList();
               ArrayList var4 = new ArrayList();
               int var5 = 1;

               label75: {
                  while (true) {
                     if (var5 <= 10) {
                        var10000 = (var1[var5] ? 1 : 0);
                        if (var2) {
                           break;
                        }

                        label89: {
                           if (!var2) {
                              if (var10000 == 0) {
                                 break label89;
                              }

                              var10000 = G(var0, var5).total;
                           }

                           int var6 = var10000;
                           var10000 = var6;
                           label67:
                           if (!var2) {
                              if (var6 >= 17) {
                                 var10000 = var6;
                                 if (var2) {
                                    break label67;
                                 }

                                 if (var6 <= 21) {
                                    var3.add(var5);
                                    if (!var2) {
                                       break label89;
                                    }
                                 }
                              }

                              var10000 = var6;
                           }

                           if (!var2 && var10000 < 17) {
                              var4.add(var5);
                           }
                        }

                        var5++;
                        if (!var2) {
                           continue;
                        }
                     }

                     var10 = var3;
                     if (var2) {
                        break label75;
                     }

                     var10000 = (var3.isEmpty() ? 1 : 0);
                     break;
                  }

                  var10 = var10000 != 0 ? var4 : var3;
               }

               ArrayList var7 = var10;
               Object var11 = var7;
               if (!var2) {
                  if (var7.isEmpty()) {
                     return -1;
                  }

                  var11 = var7.get(ThreadLocalRandom.current().nextInt(var7.size()));
               }

               return (Integer)var11;
            }
         }

         var10000 = -1;
      }

      return var10000;
   }

   public int H(boolean[] var1) {
      boolean var2 = iq.Mk;
      int var10000 = (this.Y() ? 1 : 0);
      if (!var2) {
         if (var10000 != 0) {
            if (var2) {
               return this.h;
            }

            label47:
            if (this.h >= this.n * 2 + 1) {
               var10000 = this.D;
               if (!var2) {
                  if (this.D > 0) {
                     break label47;
                  }

                  var10000 = 0;
               }

               int var3 = var10000;
               Iterator var4 = this.M.iterator();

               while (true) {
                  if (var4.hasNext()) {
                     List var5 = (List)var4.next();
                     var10000 = a(var5).total;
                     if (var2) {
                        break;
                     }

                     label30: {
                        int var6 = var10000;
                        var10000 = var6;
                        if (!var2) {
                           if (var6 > 21) {
                              break label30;
                           }

                           var10000 = Math.max(var3, var6);
                        }

                        var3 = var10000;
                     }

                     if (!var2) {
                        continue;
                     }
                  }

                  var10000 = b(var3, this.W, var1);
                  break;
               }

               return var10000;
            }
         }

         var10000 = -1;
      }

      return var10000;
   }

   public static int b(int var0, List<Integer> var1, boolean[] var2) {
      boolean[] var23 = null;
      boolean[] var29 = null;
      int var10000 = (iq.Mk ? 1 : 0);
      int var4 = a(var1).total;
      boolean var3 = (var10000 != 0);
      var10000 = var0;
      if (!var3) {
         if (var0 >= 2) {
            if (var3) {
               return var0;
            }

            if (var0 <= 21) {
               int var35 = (var1.isEmpty() ? 1 : 0);
               if (var3) {
                  return var35;
               }

               if (var35 == 0) {
                  var35 = var2.length;
                  if (var3) {
                     return var35;
                  }

                  label240:
                  if (var35 >= 11) {
                     var35 = var4;
                     if (!var3) {
                        if (var4 >= 17) {
                           break label240;
                        }

                        var35 = var0;
                     }

                     label257: {
                        if (!var3) {
                           if (var35 < 18) {
                              break label257;
                           }

                           var35 = 1;
                        }

                        int var5 = var35;

                        while (var5 <= 10) {
                           label259: {
                              var35 = (var2[var5] ? 1 : 0);
                              if (!var3) {
                                 if (var35 == 0) {
                                    break label259;
                                 }

                                 var35 = G(var1, var5).total;
                              }

                              if (var3) {
                                 return var35;
                              }

                              if (var35 == 17) {
                                 return var5;
                              }
                           }

                           var5++;
                           if (var3) {
                              break;
                           }
                        }
                     }

                     ArrayList var17 = new ArrayList();
                     int var6 = ((-1 != 0) ? 1 : 0);
                     int var7 = 21;
                     int var8 = 1;

                     label203: {
                        while (true) {
                           if (var8 <= 10) {
                              var23 = var2;
                              if (var3) {
                                 break;
                              }

                              label261: {
                                 var35 = (var2[var8] ? 1 : 0);
                                 if (!var3) {
                                    if (var35 == 0) {
                                       break label261;
                                    }

                                    var35 = G(var1, var8).total;
                                 }

                                 int var9 = var35;
                                 var35 = var9;
                                 if (!var3) {
                                    if (var9 > var7) {
                                       var6 = var8;
                                       var7 = var9;
                                    }

                                    var35 = var9;
                                 }

                                 if (!var3 && var35 >= 24) {
                                    var17.add(var8);
                                 }
                              }

                              var8++;
                              if (!var3) {
                                 continue;
                              }
                           }

                           var23 = var17;
                           if (!var3) {
                              if (var17.isEmpty()) {
                                 var35 = var6;
                                 break label203;
                              }

                              var23 = var17.get(ThreadLocalRandom.current().nextInt(var17.size()));
                           }
                           break;
                        }

                        var35 = (Integer)var23;
                     }

                     var8 = var35;
                     var35 = var8;
                     label167:
                     if (!var3) {
                        if (var8 > 0) {
                           if (var3) {
                              return var4;
                           }

                           if (var4 < 12) {
                              return var8;
                           }

                           var35 = var4;
                           if (var3) {
                              break label167;
                           }

                           if (var4 > 15) {
                              return var8;
                           }
                        }

                        var35 = -1;
                     }

                     int var19 = var35;
                     int var10 = -1;
                     ArrayList var11 = new ArrayList();
                     ArrayList var12 = new ArrayList();
                     boolean[] var13 = (boolean[])var2.clone();
                     int var14 = 1;

                     while (true) {
                        if (var14 <= 10) {
                           var29 = var13;
                           if (var3) {
                              break;
                           }

                           label267: {
                              var35 = (var13[var14] ? 1 : 0);
                              if (!var3) {
                                 if (var35 == 0) {
                                    break label267;
                                 }

                                 var35 = G(var1, var14).total;
                              }

                              int var15 = var35;
                              if (!var3) {
                                 if (var15 >= 17) {
                                    break label267;
                                 }

                                 var13[var14] = false;
                              }

                              label268: {
                                 ArrayList var16 = new ArrayList(var1);
                                 var35 = (var16.add(var14) ? 1 : 0);
                                 if (!var3) {
                                    if (!D(var16, var13)) {
                                       break label268;
                                    }

                                    var35 = var15;
                                 }

                                 if (!var3) {
                                    if (var35 >= 12) {
                                       var11.add(var14);
                                    }

                                    var35 = var15;
                                 }

                                 if (!var3) {
                                    if (var35 > var4) {
                                       var12.add(var14);
                                    }

                                    var35 = var15;
                                 }

                                 if (!var3) {
                                    if (var35 <= var10) {
                                       break label268;
                                    }

                                    var19 = var14;
                                    var35 = var15;
                                 }

                                 var10 = var35;
                              }

                              var13[var14] = true;
                           }

                           var14++;
                           if (!var3) {
                              continue;
                           }
                        }

                        var35 = var8;
                        if (!var3) {
                           if (var8 > 0) {
                              var35 = (var12.isEmpty() ? 1 : 0);
                              if (!var3) {
                                 if (var35 == 0) {
                                    byte var37 = (byte)(ThreadLocalRandom.current().nextBoolean() ? 1 : 0);
                                    if (var3) {
                                       return var37;
                                    }

                                    if (var37 != 0) {
                                       return (Integer)var12.get(ThreadLocalRandom.current().nextInt(var12.size()));
                                    }
                                 }

                                 var35 = var8;
                              }

                              return var35;
                           }

                           var29 = var11;
                           if (var3) {
                              break;
                           }

                           var35 = (var11.isEmpty() ? 1 : 0);
                        }

                        if (var35 != 0) {
                           return var19;
                        }

                        var29 = var11.get(ThreadLocalRandom.current().nextInt(var11.size()));
                        break;
                     }

                     return (Integer)var29;
                  }
               }
            }
         }

         var10000 = ((-1 != 0) ? 1 : 0);
      }

      return var10000;
   }

   private static boolean D(List<Integer> var0, boolean[] var1) {
      int var3 = 1;
      boolean var2 = iq.Mk;

      int var10000;
      while (true) {
         if (var3 <= 10) {
            var10000 = (var1[var3] ? 1 : 0);
            if (var2) {
               break;
            }

            label40: {
               label50: {
                  if (!var2) {
                     if (var10000 == 0) {
                        break label50;
                     }

                     var10000 = G(var0, var3).total;
                  }

                  int var4 = var10000;
                  var10000 = var4;
                  if (!var2) {
                     if (var4 > 21) {
                        return true;
                     }

                     var10000 = var4;
                  }

                  if (var10000 < 17) {
                     var1[var3] = false;
                     ArrayList var5 = new ArrayList(var0);
                     if (var2) {
                        break label40;
                     }

                     var5.add(var3);
                     boolean var6 = D(var5, var1);
                     var1[var3] = true;
                     if (var6) {
                        return true;
                     }
                  }
               }

               var3++;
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

   public boolean E() {
      boolean var10000 = iq.Mk;
      Iterator var2 = this.M.iterator();
      boolean var1 = var10000;

      while (true) {
         if (var2.hasNext()) {
            List var3 = (List)var2.next();
            var10000 = a(var3).soft;
            if (var1) {
               break;
            }

            if (var1) {
               return var10000;
            }

            if (var10000) {
               return true;
            }

            if (!var1) {
               continue;
            }
         }

         var10000 = false;
         break;
      }

      return var10000;
   }

   public boolean J() {
      return a(this.W).soft;
   }

   public int A() {
      return this.n;
   }

   public int i(int var1) {
      boolean var2 = iq.Mk;
      int var10000 = var1;
      if (!var2) {
         label20:
         if (var1 >= 0) {
            var10000 = var1;
            if (!var2) {
               if (var1 >= this.M.size()) {
                  break label20;
               }

               var10000 = a(this.M.get(var1)).total;
            }

            return var10000;
         }

         var10000 = 0;
      }

      return var10000;
   }

   public int L(int var1) {
      boolean var2 = iq.Mk;
      int var10000 = var1;
      if (!var2) {
         label28:
         if (var1 >= 0) {
            var10000 = var1;
            if (!var2) {
               if (var1 >= this.M.size()) {
                  break label28;
               }

               var10000 = (a(this.M.get(var1)).soft ? 1 : 0);
            }

            if (!var2) {
               var10000 = var10000 != 0 ? 1 : 0;
            }

            return var10000;
         }

         var10000 = 0;
      }

      return var10000;
   }

   public void z(int var1) {
      boolean var2 = iq.Mk;
      int var3 = Math.max(1, Math.min(3, var1));
      if (!var2) {
         if (this.n == var3) {
            return;
         }

         this.n = var3;
         this.i();
         this.E = 0;
      }
   }

   public void N() {
      boolean var10000 = iq.Mk;
      this.r = -1;
      boolean var1 = var10000;
      ru var3 = this;
      if (!var1) {
         this.c = -1;
         if (this.H == ((ru.n)null).i) {
            this.H = ((ru.n)null).P;
            this.E = 0;
            if (!var1) {
               return;
            }
         }

         var3 = this;
      }

      int var2;
      label20: {
         var2 = var3.E + 1;
         if (!var1) {
            if (var2 < this.n) {
               break label20;
            }

            this.H = ((ru.n)null).i;
         }

         if (!var1) {
            return;
         }
      }

      this.E = var2;
   }

   public void X(String var1) {
      boolean var2 = iq.Mk;
      String var10000 = a(-9135, 25810);
      if (!var2) {
         if (var10000.equalsIgnoreCase(var1)) {
            this.H = ((ru.n)null).i;
            if (!var2) {
               return;
            }
         }

         var10000 = a(-9130, -3943);
      }

      if (var10000.equalsIgnoreCase(var1)) {
         this.H = ((ru.n)null).P;
         this.E = 0;
      }
   }

   public void L$V(int var1) {
      boolean var2;
      ru.n var3;
      int var5;
      label28: {
         var2 = iq.Mk;
         var3 = var1 < 0 ? ((ru.n)null).i : ((ru.n)null).P;
         var5 = var1;
         if (!var2) {
            if (var1 < 0) {
               var5 = this.E;
               break label28;
            }

            var5 = var1;
         }

         var5 = Math.min(var5, this.n - 1);
      }

      int var4 = var5;
      if (!var2) {
         if (var3 == this.H && var4 == this.E) {
            return;
         }

         this.H = var3;
         this.E = var4;
         this.r = -1;
         this.c = -1;
      }
   }

   public int N$I() {
      boolean var1 = iq.Mk;
      ru var10000 = this;
      if (!var1) {
         if (this.H == ((ru.n)null).i) {
            return -1;
         }

         var10000 = this;
      }

      return var10000.E;
   }

   public void o(String var1) {
      ru.n var3;
      label17: {
         boolean var2 = iq.Mk;
         String var10001 = a(-9122, -177);
         String var10002 = var1;
         if (!var2) {
            if (var10001.equalsIgnoreCase(var1)) {
               var3 = ((ru.n)null).P;
               break label17;
            }

            var10001 = a(-9123, 14268);
            var10002 = var1;
         }

         var3 = var10001.equalsIgnoreCase(var10002) ? ((ru.n)null).i : null;
      }

      this.U = var3;
   }

   public boolean C() {
      return this.U == null;
   }

   public String a() {
      boolean var1 = iq.Mk;
      ru var10000 = this;
      if (!var1) {
         if (this.H == ((ru.n)null).i) {
            return a(-9134, -24287);
         }

         var10000 = this;
      }

      if (!var1) {
         if (var10000.n == 1) {
            return a(-9132, -28856);
         }

         var10000 = this;
      }

      return "Hand " + (var10000.E + 1);
   }

   public String D$String(int var1) {
      boolean var2 = iq.Mk;
      int var10000 = var1;
      if (!var2) {
         if (var1 < 0) {
            ru var4 = this;
            if (!var2) {
               if (this.W.isEmpty()) {
                  return "-";
               }

               var4 = this;
            }

            return T(var4.W);
         }

         var10000 = (var1 ? 1 : 0);
      }

      if (!var2) {
         if (var10000 >= this.M.size()) {
            return "-";
         }

         Object var3 = this.M.get(var1);
         if (var2) {
            return T((List<Integer>)var3);
         }

         var10000 = (((List)var3).isEmpty() ? 1 : 0);
      }

      return var10000 != 0 ? "-" : T(this.M.get(var1));
   }

   private static String T(List<Integer> var0) {
      boolean var10000 = iq.Mk;
      com.larpclient.loader.features.q3.ru.k var2 = a(var0);
      boolean var1 = var10000;
      com.larpclient.loader.features.q3.ru.k var10001 = var2;
      if (!var1) {
         if (var2.total > 21) {
            return var2.total + a(-9129, -26474);
         }

         var10001 = var2;
      }

      return var2.total + (var10001.soft ? a(-9131, 6627) : "");
   }

   public String C$String() {
      return switch (this.H) {
         case P -> "HAND " + (this.E + 1);
         case i -> a(-9126, 29600);
      };
   }

   public String n$String() {
      return switch (this.H) {
         case P -> "hand-" + this.E;
         case i -> a(-9123, 14268);
      };
   }

   public int L() {
      return this.r;
   }

   public int l() {
      return this.c;
   }

   public String q() {
      boolean var1 = iq.Mk;
      ru var10000 = this;
      if (!var1) {
         if (this.r < 1) {
            return a(-9127, 25421);
         }

         var10000 = this;
      }

      return var10000.B();
   }

   public String J$String() {
      boolean var1 = iq.Mk;
      ru var10000 = this;
      if (!var1) {
         if (this.r < 1) {
            return a(-9151, 26639);
         }

         var10000 = this;
      }

      return var10000.B();
   }

   private String B() {
      StringBuilder var1 = new StringBuilder(T(this.r));
      if (this.c >= 1) {
         var1.append(a(-9125, 5109)).append(T(this.c));
      }

      return var1.toString();
   }

   private static String T(int var0) {
      boolean var1 = iq.Mk;
      int var10000 = var0;
      if (!var1) {
         switch (var0) {
            case 1:
               return "A";
            case 10:
               return a(-9124, -19463);
            default:
               var10000 = var0;
         }
      }

      return String.valueOf(var10000);
   }

   public int d() {
      return this.h;
   }

   public int a$I() {
      return this.D;
   }

   public boolean R() {
      return this.o;
   }

   private static com.larpclient.loader.features.q3.ru.k G(List<Integer> var0, int var1) {
      ArrayList var2 = new ArrayList(var0);
      var2.add(var1);
      return a(var2);
   }

   private static com.larpclient.loader.features.q3.ru.k a(List<Integer> var0) {
      int var2 = 0;
      int var10000 = (iq.Mk ? 1 : 0);
      int var3 = 0;
      Iterator var4 = var0.iterator();
      boolean var1 = (var10000 != 0);

      while (var4.hasNext()) {
         int var5 = (Integer)var4.next();
         if (var1) {
            return new com.larpclient.loader.features.q3.ru.k(var2, var3 > 0);
         }

         label36: {
            var10000 = var5;
            if (!var1) {
               if (var5 == 1) {
                  var3++;
                  var2 += 11;
                  if (!var1) {
                     break label36;
                  }
               }

               var10000 = var2 + Math.min(10, Math.max(2, var5));
            }

            var2 = var10000;
         }

         if (var1) {
            break;
         }
      }

      while (var2 > 21 && var3 > 0) {
         var2 -= 10;
         var3--;
         if (var1) {
            return new com.larpclient.loader.features.q3.ru.k(var2, var3 > 0);
         }
      }

      return new com.larpclient.loader.features.q3.ru.k(var2, var3 > 0);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   private enum n {
      P(),
      i();

      // $VF: Irreducible bytecode was duplicated to produce valid code
      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      
   }

   public static class k { public k(Object... args) {} 
    public static int total = 0;

    public static boolean soft = false;
}
}
