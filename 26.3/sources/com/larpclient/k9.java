package com.larpclient;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.larpclient.module.Module;
import java.io.Reader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.TreeSet;
import java.util.Map.Entry;

public final class k9 {
   public static final int j = 0;
   public static final int Z = 1;
   public static final int Q = 2;
   public static final int u = 3;
   public static final int s = 4;
   public static final int X = 5;
   public static final int T = 6;
   public static final int o = 7;
   public static final int I = 8;
   public static final int V = 9;
   public static final int U = 10;
   public static  int f;
   private static  String[] l;
   private static  float[][] x;
   public final String D;
   public final String M;
   public final int d;
   public final int L;
   public final int c;
   public final int t;
   public final boolean r;
   private final boolean B;
   private final k9.x[] F;
   private final Set<String> y;
   public static boolean p;
   private static  String[] a;
   private static  String[] b;

   private k9(String var1, String var2, int var3, int var4, int var5, boolean var6, int var7, boolean var8) {
      this.F = new k9.x[f];
      this.y = new TreeSet<>();
      this.D = var1;
      this.M = var2;
      this.d = var3;
      this.L = var4;
      this.c = var5;
      this.r = var6;
      this.t = var7;
      this.B = var8;
   }

   public static k9 i(Reader var0, k9.n var1) {
      java.lang.String var43 = null;
      int var30 = 0;
      int var32 = 0;
      int var35 = 0;
      boolean var41 = false;
      float var53 = 0;
      boolean var10000 = p;
      JsonObject var3 = JsonParser.parseReader(var0).getAsJsonObject();
      boolean var2 = var10000;
      Object var29 = var3;
      if (!var2) {
         if (!var3.has(a(13385, -21229))) {
            throw new IllegalArgumentException(a(13425, -26606));
         }

         var29 = var3;
      }

      label365: {
         if (!var2) {
            if (!var29.has(a(13376, -27914))) {
               var30 = 1;
               break label365;
            }

            var29 = var3.get(a(13402, 19513));
         }

         var30 = var29.getAsInt();
      }

      int var4 = var30;
      if (var4 > 3) {
         throw new IllegalArgumentException("Unsupported emote version " + var4);
      }

      JsonObject var5;
      label358: {
         var5 = var3.getAsJsonObject(a(13384, 14827));
         var29 = var5;
         if (!var2) {
            if (!var5.has(a(13398, 11020))) {
               var32 = 0;
               break label358;
            }

            var29 = var5.get(a(13378, 30821));
         }

         var32 = var29.getAsInt();
      }

      int var6;
      int var7;
      label352: {
         label369: {
            label370: {
               var6 = var32;
               var7 = var5.get(a(13401, -31903)).getAsInt();
               int var33 = var7;
               if (!var2) {
                  if (var7 <= 0) {
                     throw new IllegalArgumentException(a(13434, 6898));
                  }

                  var29 = var5;
                  if (var2) {
                     break label370;
                  }

                  var33 = (com.larpclient.DecompiledValues.integer(var5.has(a(13382, 1592))));
               }

               if (var33 == 0) {
                  break label369;
               }

               var29 = var5;
            }

            if (!var2) {
               if (!var29.has(a(13379, -4615))) {
                  break label369;
               }

               var29 = var5.get(a(13405, -18551));
            }

            var35 = var29.getAsBoolean();
            if (var2) {
               break label352;
            }

            if (var35 != 0) {
               var35 = 1;
               break label352;
            }
         }

         var35 = 0;
      }

      byte var8 = var35;
      int var36 = var8;
      if (!var2) {
         var36 = var8 != 0 ? var5.get(a(13424, -7666)).getAsInt() : 0;
      }

      int var9;
      label330: {
         var9 = var36;
         Object var37 = var5;
         if (!var2) {
            if (!var5.has(a(13437, -32167))) {
               var36 = var7;
               break label330;
            }

            var37 = var5.get(a(13403, 17687));
         }

         var36 = var37.getAsInt();
      }

      int var10;
      label324: {
         var10 = var36;
         if (!var2) {
            if (var1 == null) {
               break label324;
            }

            var8 = 1;
            var9 = var1.returnTick();
            var7 = var1.endTick();
         }

         var10 = var7 + 1;
      }

      var36 = var8;
      label316:
      if (!var2) {
         if (var8 != 0) {
            var36 = var9;
            if (!var2) {
               if (var9 < 0) {
                  throw new IllegalArgumentException(a(13427, 31273));
               }

               var36 = var9;
            }

            if (var2) {
               break label316;
            }

            if (var36 > var7) {
               throw new IllegalArgumentException(a(13427, 31273));
            }
         }

         var36 = (com.larpclient.DecompiledValues.integer(var5.has(a(13390, 17797))));
      }

      label302:
      if (!var2) {
         if (var36 != 0) {
            var36 = (com.larpclient.DecompiledValues.integer(var5.get(a(13399, 9898)).getAsBoolean()));
            if (var2) {
               break label302;
            }

            if (var36 == 0) {
               var36 = 0;
               break label302;
            }
         }

         var36 = 1;
      }

      int var11;
      label294: {
         label375: {
            var11 = var36;
            JsonObject var40 = var5;
            String var10001 = a(13407, 6441);
            if (!var2) {
               if (!var5.has(var10001)) {
                  break label375;
               }

               var40 = var5;
               var10001 = a(13436, 14360);
            }

            var41 = var40.get(var10001).getAsBoolean();
            if (var2) {
               break label294;
            }

            if (var41) {
               var41 = true;
               break label294;
            }
         }

         var41 = false;
      }

      boolean var12 = var41;
      k9 var13 = com.larpclient.DecompiledValues.bool(new k9(N(var3, a(13393, 17237)), N(var3, a(13395, 31716)), var6, var7, var10, (var8 != 0), var9, var12));

      label282:
      for (JsonElement var15 : var5.getAsJsonArray(a(13388, 16661))) {
         JsonObject var16;
         int var17;
         label279: {
            var16 = var15.getAsJsonObject();
            var17 = var16.get(a(13406, 1867)).getAsInt();
            Object var42 = var16;
            if (!var2) {
               if (!var16.has(a(13396, -3015))) {
                  var43 = a(13380, -17751);
                  break label279;
               }

               var42 = var16.get(a(13439, -9915));
            }

            var43 = var42.getAsString();
         }

         k9.t var18;
         label273: {
            var18 = ((k9.t)null).M(var43);
            if (!var2) {
               if (var18 != null) {
                  break label273;
               }

               var13.y.add("easing " + var16.get(a(13439, -9915)).getAsString());
            }

            var18 = ((k9.t)null).u;
         }

         label267: {
            JsonObject var44 = var16;
            String var54 = a(13389, 32275);
            if (!var2) {
               if (!var16.has(var54)) {
                  var36 = 0;
                  break label267;
               }

               var44 = var16;
               var54 = a(13383, -2791);
            }

            var36 = var44.get(var54).getAsInt();
         }

         int var19 = var36;
         Iterator var20 = var16.entrySet().iterator();

         label261:
         while (true) {
            if (var20.hasNext()) {
               Entry var21 = (Entry)var20.next();
               if (var2) {
                  break;
               }

               Object var46 = var21;
               if (!var2) {
                  if (!((JsonElement)var21.getValue()).isJsonObject()) {
                     continue;
                  }

                  var46 = var21.getKey();
               }

               k9.l var22 = A((String)var46, var4);
               var46 = var22;
               if (!var2) {
                  if (var22 == null) {
                     var13.y.add((String)var21.getKey());
                     if (!var2) {
                        continue;
                     }
                  }

                  var46 = var21.getValue();
               }

               for (Entry var24 : ((JsonElement)var46).getAsJsonObject().entrySet()) {
                  if (var2) {
                     continue label261;
                  }

                  int var25;
                  label253: {
                     label252: {
                        var25 = Arrays.asList(l).indexOf(var24.getKey());
                        label251:
                        if (!var2) {
                           label248:
                           if (var25 >= 0) {
                              int var48 = var25;
                              if (!var2) {
                                 if (var25 == 6) {
                                    boolean var49 = u(var22);
                                    if (var2) {
                                       break label251;
                                    }

                                    if (!var49) {
                                       break label248;
                                    }
                                 }

                                 var48 = var25;
                              }

                              if (var48 < 7) {
                                 break label252;
                              }

                              var46 = var22;
                              if (var2) {
                                 break label253;
                              }

                              if (var22 == k9.l.z) {
                                 break label252;
                              }

                              if (var2) {
                                 break label251;
                              }

                              if (var25 == 7) {
                                 var46 = var22;
                                 if (var2) {
                                    break label253;
                                 }

                                 if (var22 == k9.l.D) {
                                    break label252;
                                 }
                              }
                           }

                           var13.y.add((String)var21.getKey() + "." + (String)var24.getKey());
                        }

                        if (!var2) {
                           continue;
                        }
                     }

                     var46 = var24.getValue();
                  }

                  float var26 = ((JsonElement)var46).getAsFloat();
                  int var51 = (com.larpclient.DecompiledValues.integer(Float.isNaN(var26)));
                  if (!var2) {
                     if (var51 != 0) {
                        throw new IllegalArgumentException(a(13428, 15600));
                     }

                     var51 = var25;
                  }

                  label222: {
                     label380: {
                        if (!var2) {
                           if (var51 >= 3) {
                              var51 = var25;
                              if (var2) {
                                 break label222;
                              }

                              if (var25 <= 6) {
                                 break label380;
                              }
                           }

                           var51 = var25;
                        }

                        if (var2) {
                           break label222;
                        }

                        if (var51 != 8) {
                           var51 = 0;
                           break label222;
                        }
                     }

                     var51 = 1;
                  }

                  int var27 = var51;
                  var51 = var27;
                  label208:
                  if (!var2) {
                     if (var27 != 0) {
                        var51 = var11;
                        if (var2) {
                           break label208;
                        }

                        if (var11 != 0) {
                           var26 *= (float) (Math.PI / 180.0);
                        }
                     }

                     var51 = var27;
                  }

                  label201: {
                     label200: {
                        if (!var2) {
                           if (var51 == 0) {
                              break label200;
                           }

                           var51 = var19;
                        }

                        if (var51 != 0) {
                           var53 = var26 + (float)((Math.PI * 2) * var19);
                           break label201;
                        }
                     }

                     var53 = var26;
                  }

                  float var28 = var53;
                  var13.y(var22, var25).I(var17, var26, var28, var18);
                  if (var2) {
                     break;
                  }
               }

               if (!var2) {
                  continue;
               }
            }

            if (var2) {
               break label282;
            }
            break;
         }
      }

      if (Module.Z) {
         p = !var2;
      }

      return var13;
   }

   private static String N(JsonObject var0, String var1) {
      boolean var2 = p;
      Object var10000 = var0;
      if (!var2) {
         if (!var0.has(var1)) {
            return "";
         }

         if (var2) {
            return var0.getAsString();
         }

         var10000 = var0.get(var1);
      }

      return var10000.isJsonPrimitive() ? var0.get(var1).getAsString() : "";
   }

   private static k9.l A(String var0, int var1) {
      int var10000;
      String var3 = var0;
      byte var4 = -1;
      boolean var2 = p;
      var10000 = var3.hashCode();
      label99:
      if (!var2) {
         switch (var10000) {
            case 3198432:
               var10000 = (com.larpclient.DecompiledValues.integer(var3.equals(a(13391, 20269))));
               if (var2) {
                  break label99;
               }

               if (var10000 == 0) {
                  break;
               }

               var4 = 0;
               if (!var2) {
                  break;
               }
            case 110548467:
               var10000 = (com.larpclient.DecompiledValues.integer(var3.equals(a(13435, 27745))));
               if (var2) {
                  break label99;
               }

               if (var10000 == 0) {
                  break;
               }

               var4 = 1;
               if (!var2) {
                  break;
               }
            case 3029410:
               var10000 = (com.larpclient.DecompiledValues.integer(var3.equals(a(13404, -29957))));
               if (var2) {
                  break label99;
               }

               if (var10000 == 0) {
                  break;
               }

               var4 = 2;
               if (!var2) {
                  break;
               }
            case -1436108128:
               var10000 = (com.larpclient.DecompiledValues.integer(var3.equals(a(13387, -24528))));
               if (var2) {
                  break label99;
               }

               if (var10000 == 0) {
                  break;
               }

               var4 = 3;
               if (!var2) {
                  break;
               }
            case 55414997:
               var10000 = (com.larpclient.DecompiledValues.integer(var3.equals(a(13438, -19151))));
               if (var2) {
                  break label99;
               }

               if (var10000 == 0) {
                  break;
               }

               var4 = 4;
               if (!var2) {
                  break;
               }
            case -1436097966:
               var10000 = (com.larpclient.DecompiledValues.integer(var3.equals(a(13394, -25588))));
               if (var2) {
                  break label99;
               }

               if (var10000 == 0) {
                  break;
               }

               var4 = 5;
               if (!var2) {
                  break;
               }
            case 55425159:
               var10000 = (com.larpclient.DecompiledValues.integer(var3.equals(a(13433, 21300))));
               if (var2) {
                  break label99;
               }

               if (var10000 == 0) {
                  break;
               }

               var4 = 6;
               if (!var2) {
                  break;
               }
            case 3449699:
               var10000 = (com.larpclient.DecompiledValues.integer(var3.equals(a(13426, 2580))));
               if (var2) {
                  break label99;
               }

               if (var10000 == 0) {
                  break;
               }

               var4 = 7;
               if (!var2) {
                  break;
               }
            case 3565976:
               var10000 = (com.larpclient.DecompiledValues.integer(var3.equals(a(13381, -27157))));
               if (var2) {
                  break label99;
               }

               if (var10000 != 0) {
                  var4 = 8;
               }
         }

         var10000 = var4;
      }
      return switch (var10000) {
         case 0 -> k9.l.i;
         case 1 -> var1 < 3 ? k9.l.Q : k9.l.c;
         case 2 -> k9.l.Q;
         case 3 -> k9.l.p;
         case 4 -> k9.l.S;
         case 5 -> k9.l.I;
         case 6 -> k9.l.F;
         case 7 -> k9.l.z;
         case 8 -> k9.l.D;
         default -> null;
      };
   }

   public static boolean u(k9.l var0) {
      boolean var1 = p;
      k9.l var10000 = var0;
      if (!var1) {
         if (var0 == k9.l.p) {
            return true;
         }

         var10000 = var0;
      }

      if (!var1) {
         if (var10000 == k9.l.S) {
            return true;
         }

         var10000 = var0;
      }

      if (!var1) {
         if (var10000 == k9.l.I) {
            return true;
         }

         var10000 = var0;
      }

      return var10000 == k9.l.F;
   }

   private k9.x y(k9.l var1, int var2) {
      boolean var10000 = p;
      int var4 = var1.ordinal() * 10 + var2;
      boolean var3 = var10000;
      k9 var5 = this;
      if (!var3) {
         if (this.F[var4] == null) {
            this.F[var4] = new k9.x(var2 < 3 ? x[var1.ordinal()][var2] : (var2 == 7 ? 1.0F : 0.0F));
         }

         var5 = this;
      }

      return var5.F[var4];
   }

   public Set<String> s() {
      return Set.copyOf(this.y);
   }

   public boolean f(k9.l var1, int var2) {
      return this.F[var1.ordinal() * 10 + var2] != null;
   }

   public int L(int var1) {
      boolean var2 = p;
      int var10000 = (com.larpclient.DecompiledValues.integer(this.r));
      if (!var2) {
         label20:
         if (this.r) {
            var10000 = var1;
            if (!var2) {
               if (var1 <= this.L) {
                  break label20;
               }

               var10000 = this.t + (var1 - this.L - 1) % (this.L - this.t + 1);
            }

            return var10000;
         }

         var10000 = var1;
      }

      return var10000;
   }

   public boolean V(int var1) {
      boolean var2 = p;
      int var10000 = (com.larpclient.DecompiledValues.integer(this.r));
      if (!var2) {
         if (!this.r) {
            return false;
         }

         var10000 = var1;
      }

      return (boolean)(var2 ? (var10000 != 0) : var10000 > this.L);
   }

   public float S(int var1, float var2) {
      boolean var3 = p;
      k9 var10000 = this;
      if (!var3) {
         if (!this.r) {
            return 0.0F;
         }

         var10000 = this;
      }

      return (var10000.L(var1) + var2 - this.t) / (this.L - this.t + 1);
   }

   public boolean C(int var1) {
      boolean var2 = p;
      int var10000 = (com.larpclient.DecompiledValues.integer(this.r));
      if (!var2) {
         if (this.r) {
            return false;
         }

         var10000 = var1;
      }

      return (boolean)(var2 ? (var10000 != 0) : var10000 >= this.c);
   }

   public void J(int var1, float var2, float[] var3) {
      int var5 = this.L(var1);
      boolean var6 = this.V(var1);
      int var7 = 0;
      boolean var4 = p;

      while (var7 < f) {
         float var8;
         label20: {
            k9 var10002 = this;
            if (!var4) {
               if (this.F[var7] == null) {
                  var8 = Float.NaN;
                  break label20;
               }

               var10002 = this;
            }

            var8 = var10002.j(this.F[var7], var5, var2, var6);
         }

         var3[var7] = var8;
         var7++;
         if (var4) {
            break;
         }
      }
   }

   private float j(k9.x var1, int var2, float var3, boolean var4) {
      boolean var10000 = false;
      k9.q var20 = null;
      k9 var21 = null;
      k9.q var23 = null;
      List var6 = var1.k;
      int var7 = this.L - this.t + 1;
      k9.q var8 = null;
      k9.q var9 = null;
      boolean var5 = p;
      int var10 = 0;
      int var11 = 0;
      int var12 = var6.size() - 1;

      while (var12 >= 0) {
         k9.q var13 = (k9.q)var6.get(var12);
         if (!var5) {
            k9.q var18;
            label169: {
               label138:
               if (var13.tick <= var2) {
                  var10000 = this.r;
                  label151:
                  if (!var5) {
                     if (this.r) {
                        var10000 = var13.tick;
                        if (var5) {
                           break label151;
                        }

                        if (var13.tick > this.L) {
                           break label138;
                        }
                     }

                     var10000 = var4;
                  }

                  label144: {
                     if (!var5) {
                        if (var10000 == false) {
                           break label144;
                        }

                        var18 = var13;
                        if (var5) {
                           break label169;
                        }

                        var10000 = var13.tick;
                     }

                     if ((var10000 ? 1 : 0) < this.t) {
                        break label138;
                     }
                  }

                  var18 = var13;
                  break label169;
               }

               var12--;
               continue;
            }

            var8 = var18;
            var10 = var13.tick;
            break;
         }
      }

      for (k9.q var16 : var6) {
         int var19 = var16.tick;
         if (!var5) {
            if (var16.tick <= var2) {
               continue;
            }

            var19 = (com.larpclient.DecompiledValues.integer(this.r));
         }

         label121: {
            label120: {
               if (!var5) {
                  if (var19 == 0) {
                     break label120;
                  }

                  var20 = var16;
                  if (var5) {
                     break label121;
                  }

                  var19 = var16.tick;
               }

               if (var19 > this.L) {
                  continue;
               }
            }

            var20 = var16;
         }

         var9 = var20;
         var11 = var16.tick;
         break;
      }

      int var22;
      label104: {
         var21 = this;
         label103:
         if (!var5) {
            if (this.r && var8 == null) {
               var22 = (byte)(com.larpclient.DecompiledValues.byteValue(var4));
               if (var5) {
                  break label104;
               }

               if (var4 != false) {
                  var21 = this;
                  if (var5) {
                     break label103;
                  }

                  var8 = this.V(var6);
                  if (var8 != null) {
                     var10 = var8.tick - var7;
                  }
               }
            }

            var21 = this;
         }

         var22 = (byte)(var21.r ? 1 : 0);
      }

      label91: {
         if (var22 != 0) {
            var23 = var9;
            if (var5) {
               break label91;
            }

            if (var9 == null) {
               var23 = this.d(var6);
               if (var5) {
                  break label91;
               }

               var9 = var23;
               if (var9 != null) {
                  var11 = var9.tick + var7;
               }
            }
         }

         var23 = var8;
      }

      if (!var5) {
         if (var23 == null) {
            var8 = new k9.q(this.d, var1.h, var1.h, ((k9.t)null).u);
            var10 = this.d;
         }

         var23 = var9;
      }

      if (!var5) {
         if (var23 != null) {
            var22 = var11;
            if (!var5) {
               if (var11 <= var10) {
                  return var8.depart;
               }

               var22 = var2;
            }

            float var15 = Math.clamp((var22 + var3 - var10) / (var11 - var10), 0.0F, 1.0F);
            float var17 = (this.B ? var9.ease : var8.ease).r(var15);
            return var8.depart + (var9.arrive - var8.depart) * var17;
         }

         var23 = var8;
      }

      return var23.depart;
   }

   private k9.q d(List<k9.q> var1) {
      int var10000 = (com.larpclient.DecompiledValues.integer(p));
      Iterator var3 = var1.iterator();
      boolean var2 = com.larpclient.DecompiledValues.bool(var10000);

      while (var3.hasNext()) {
         label28: {
            k9.q var4 = (k9.q)var3.next();
            var10000 = var4.tick;
            if (!var2) {
               if (var4.tick < this.t) {
                  break label28;
               }

               if (var2) {
                  return var4;
               }

               var10000 = var4.tick;
            }

            if (var10000 <= this.L) {
               return var4;
            }
         }

         if (var2) {
            break;
         }
      }

      return null;
   }

   private k9.q V(List<k9.q> var1) {
      k9.q var5 = null;
      boolean var10000 = p;
      int var3 = var1.size() - 1;
      boolean var2 = var10000;

      while (true) {
         if (var3 >= 0) {
            k9.q var4 = (k9.q)var1.get(var3);
            if (!var2) {
               if (var4.tick >= this.t) {
                  var5 = var4;
                  if (var2) {
                     break;
                  }

                  if (var4.tick <= this.L) {
                     var5 = var4;
                     break;
                  }
               }

               var3--;
            }

            if (!var2) {
               continue;
            }
         }

         return null;
      }

      return var5;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   public enum l {
      i(),
      c(),
      p(),
      S(),
      I(),
      F(),
      Q(),
      z(),
      D();

      // $VF: Irreducible bytecode was duplicated to produce valid code
      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      
   }

   public record n(int returnTick, int endTick) {
   }

   private record q(int tick, float arrive, float depart, k9.t ease) {
   }

   public enum t {
      u(),
      l(),
      N(),
      b(),
      O(),
      I(),
      h(),
      A(),
      d(),
      q(),
      t(),
      J(),
      C(),
      T(),
      Z(),
      y(),
      n(),
      G(),
      F(),
      e(),
      o(),
      Y(),
      H(),
      w(),
      i(),
      k(),
      a(),
      U(),
      K(),
      S(),
      R(),
      Q();

      private static  String[] c;
      private static  String[] f;

      static k9.t M(String var0) {
         boolean var10000 = k9.p;
         String var2 = var0.toUpperCase(Locale.ROOT).replace("_", "");
         boolean var1 = var10000;
         if (var2.equals("STEP")) {
            return l;
         }

         k9.t[] var3 = values();
         int var4 = var3.length;
         int var5 = 0;

         while (var5 < var4) {
            k9.t var6 = var3[var5];
            if (!var1) {
               if (var6.name().equals(var2)) {
                  return var6;
               }

               var5++;
            }

            if (var1) {
               break;
            }
         }

         return null;
      }

      public float r(float var1) {
         double var3 = var1;
         double var5 = 1.70158;
         double var7 = var5 * 1.525;
         double var9 = var5 + 1.0;
         double var11 = Math.PI * 2.0 / 3.0;
         boolean var2 = k9.p;
         double var13 = Math.PI * 4.0 / 9.0;
         int var10000 = this.ordinal();
         if (!var2) {
            switch (var10000) {
               case 0:
                  return (float)var3;
               case 1:
                  return 0.0F;
               case 2:
                  return (float)(1.0 - Math.cos(var3 * Math.PI / 2.0));
               case 3:
                  return (float)Math.sin(var3 * Math.PI / 2.0);
               case 4:
                  return (float)(-(Math.cos(Math.PI * var3) - 1.0) / 2.0);
               case 5:
                  return (float)(var3 * var3);
               case 6:
                  return (float)(1.0 - (1.0 - var3) * (1.0 - var3));
               case 7:
                  double var32 = var3;
                  if (!var2) {
                     if (var3 < 0.5) {
                        return (float)(2.0 * var3 * var3);
                     }

                     var32 = 1.0 - Math.pow(-2.0 * var3 + 2.0, 2.0) / 2.0;
                  }

                  return (float)var32;
               case 8:
                  return (float)(var3 * var3 * var3);
               case 9:
                  return (float)(1.0 - Math.pow(1.0 - var3, 3.0));
               case 10:
                  double var31 = var3;
                  if (!var2) {
                     if (var3 < 0.5) {
                        return (float)(4.0 * var3 * var3 * var3);
                     }

                     var31 = 1.0 - Math.pow(-2.0 * var3 + 2.0, 3.0) / 2.0;
                  }

                  return (float)var31;
               case 11:
                  return (float)Math.pow(var3, 4.0);
               case 12:
                  return (float)(1.0 - Math.pow(1.0 - var3, 4.0));
               case 13:
                  double var30 = var3;
                  if (!var2) {
                     if (var3 < 0.5) {
                        return (float)(8.0 * Math.pow(var3, 4.0));
                     }

                     var30 = 1.0 - Math.pow(-2.0 * var3 + 2.0, 4.0) / 2.0;
                  }

                  return (float)var30;
               case 14:
                  return (float)Math.pow(var3, 5.0);
               case 15:
                  return (float)(1.0 - Math.pow(1.0 - var3, 5.0));
               case 16:
                  double var29 = var3;
                  if (!var2) {
                     if (var3 < 0.5) {
                        return (float)(16.0 * Math.pow(var3, 5.0));
                     }

                     var29 = 1.0 - Math.pow(-2.0 * var3 + 2.0, 5.0) / 2.0;
                  }

                  return (float)var29;
               case 17:
                  double var28 = var3;
                  if (!var2) {
                     if (var3 == 0.0) {
                        return 0.0F;
                     }

                     var28 = Math.pow(2.0, 10.0 * var3 - 10.0);
                  }

                  return (float)var28;
               case 18:
                  double var27 = var3;
                  if (!var2) {
                     if (var3 == 1.0) {
                        return 1.0F;
                     }

                     var27 = 1.0 - Math.pow(2.0, -10.0 * var3);
                  }

                  return (float)var27;
               case 19:
                  double var25 = var3;
                  if (!var2) {
                     label184:
                     if (var3 != 0.0) {
                        double var26 = var3;
                        if (!var2) {
                           if (var3 == 1.0) {
                              break label184;
                           }

                           var26 = var3;
                        }

                        if (!var2) {
                           if (var26 < 0.5) {
                              return (float)(Math.pow(2.0, 20.0 * var3 - 10.0) / 2.0);
                           }

                           var26 = (2.0 - Math.pow(2.0, -20.0 * var3 + 10.0)) / 2.0;
                        }

                        return (float)var26;
                     }

                     var25 = var3;
                  }

                  return (float)var25;
               case 20:
                  return (float)(1.0 - Math.sqrt(1.0 - var3 * var3));
               case 21:
                  return (float)Math.sqrt(1.0 - Math.pow(var3 - 1.0, 2.0));
               case 22:
                  double var24 = var3;
                  if (!var2) {
                     if (var3 < 0.5) {
                        return (float)((1.0 - Math.sqrt(1.0 - Math.pow(2.0 * var3, 2.0))) / 2.0);
                     }

                     var24 = (Math.sqrt(1.0 - Math.pow(-2.0 * var3 + 2.0, 2.0)) + 1.0) / 2.0;
                  }

                  return (float)var24;
               case 23:
                  return (float)(var9 * var3 * var3 * var3 - var5 * var3 * var3);
               case 24:
                  return (float)(1.0 + var9 * Math.pow(var3 - 1.0, 3.0) + var5 * Math.pow(var3 - 1.0, 2.0));
               case 25:
                  double var23 = var3;
                  if (!var2) {
                     if (var3 < 0.5) {
                        return (float)(Math.pow(2.0 * var3, 2.0) * ((var7 + 1.0) * 2.0 * var3 - var7) / 2.0);
                     }

                     var23 = (Math.pow(2.0 * var3 - 2.0, 2.0) * ((var7 + 1.0) * (var3 * 2.0 - 2.0) + var7) + 2.0) / 2.0;
                  }

                  return (float)var23;
               case 26:
                  double var21 = var3;
                  if (!var2) {
                     label155:
                     if (var3 != 0.0) {
                        double var22 = var3;
                        if (!var2) {
                           if (var3 == 1.0) {
                              break label155;
                           }

                           var22 = -Math.pow(2.0, 10.0 * var3 - 10.0) * Math.sin((var3 * 10.0 - 10.75) * var11);
                        }

                        return (float)var22;
                     }

                     var21 = var3;
                  }

                  return (float)var21;
               case 27:
                  double var19 = var3;
                  if (!var2) {
                     label141:
                     if (var3 != 0.0) {
                        double var20 = var3;
                        if (!var2) {
                           if (var3 == 1.0) {
                              break label141;
                           }

                           var20 = Math.pow(2.0, -10.0 * var3) * Math.sin((var3 * 10.0 - 0.75) * var11) + 1.0;
                        }

                        return (float)var20;
                     }

                     var19 = var3;
                  }

                  return (float)var19;
               case 28:
                  double var17 = var3;
                  if (!var2) {
                     label127:
                     if (var3 != 0.0) {
                        double var18 = var3;
                        if (!var2) {
                           if (var3 == 1.0) {
                              break label127;
                           }

                           var18 = var3;
                        }

                        if (!var2) {
                           if (var18 < 0.5) {
                              return (float)(-(Math.pow(2.0, 20.0 * var3 - 10.0) * Math.sin((20.0 * var3 - 11.125) * var13)) / 2.0);
                           }

                           var18 = Math.pow(2.0, -20.0 * var3 + 10.0) * Math.sin((20.0 * var3 - 11.125) * var13) / 2.0 + 1.0;
                        }

                        return (float)var18;
                     }

                     var17 = var3;
                  }

                  return (float)var17;
               case 29:
                  return (float)(1.0 - D(1.0 - var3));
               case 30:
                  return (float)D(var3);
               case 31:
                  if (var2) {
                     return (float)var3;
                  }

                  double var33;
                  var10000 = (var33 = var3 - 0.5) == 0.0 ? 0 : (var33 < 0.0 ? -1 : 1);
                  break;
               default:
                  throw new MatchException(null, null);
            }
         }

         return var10000 < 0 ? (float)((1.0 - D(1.0 - 2.0 * var3)) / 2.0) : (float)((1.0 + D(2.0 * var3 - 1.0)) / 2.0);
      }

      private static double D(double var0) {
         double var3 = 7.5625;
         boolean var2 = k9.p;
         double var5 = 2.75;
         double var10000 = var0;
         double var10001 = 1.0;
         if (!var2) {
            if (var0 < 1.0 / var5) {
               return var3 * var0 * var0;
            }

            var10000 = var0;
            var10001 = 2.0 / var5;
         }

         if (!var2) {
            if (var10000 < var10001) {
               double var9;
               return var3 * (var9 = var0 - 1.5 / var5) * var9 + 0.75;
            }

            var10000 = var0;
            if (var2) {
               return var0 + 2.5;
            }

            var10001 = 2.5 / var5;
         }

         double var7;
         double var8;
         return var10000 < var10001 ? var3 * (var8 = var0 - 2.25 / var5) * var8 + 0.9375 : var3 * (var7 = var0 - 2.625 / var5) * var7 + 0.984375;
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      

      private static String a(int var0, int var1) { return ""; }
   }

   private static final class x {
      final float h;
      final List<k9.q> k = new ArrayList<>();

      x(float var1) {
         this.h = var1;
      }

      void I(int var1, float var2, float var3, k9.t var4) {
      java.util.List<com.larpclient.k9.q> var7 = null;
         int var6 = 0;
         boolean var5 = k9.p;

         int var10000;
         while (true) {
            if (var6 < this.k.size()) {
               var10000 = this.k.get(var6).tick;
               if (var5 || var5) {
                  break;
               }

               if (var10000 < var1) {
                  var6++;
                  if (!var5) {
                     continue;
                  }
               }
            }

            var10000 = var6;
            break;
         }

         label31: {
            label30: {
               if (!var5) {
                  if (var10000 >= this.k.size()) {
                     break label30;
                  }

                  var7 = this.k;
                  if (var5) {
                     break label31;
                  }

                  var10000 = this.k.get(var6).tick;
               }

               if (var10000 == var1) {
                  this.k.set(var6, new k9.q(var1, this.k.get(var6).arrive, var3, var4));
                  if (!var5) {
                     return;
                  }
               }
            }

            var7 = this.k;
         }

         var7.add(var6, new k9.q(var1, var2, var3, var4));
      }
   }
}
