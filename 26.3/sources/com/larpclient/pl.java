package com.larpclient;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.Map.Entry;
import java.util.stream.Stream;

public final class pl {
   static Set<String> i;
   public static final int Q = 4000000;
   private final String N;
   private final String T;
   private final List<String> f;
   private final int[] r;
   private final int[] B;
   private final int[] a;
   private final int[] p;
   private final List<pl.v> O;
   private final Map<Integer, Map<String, Object>> I;
   private final int h;
   private final int l;
   private final int k;
   private final int e;
   private final int H;
   private final int P;
   private static  String[] b;
   private static  String[] c;

   private pl(
      String var1, String var2, List<String> var3, int[] var4, int[] var5, int[] var6, int[] var7, List<pl.v> var8, Map<Integer, Map<String, Object>> var9
   ) {
      this.N = var1;
      this.T = var2;
      this.f = List.copyOf(var3);
      this.r = var4;
      this.B = var5;
      this.a = var6;
      this.p = var7;
      this.O = List.copyOf(var8);
      this.I = Map.copyOf(var9);
      int var11 = Integer.MAX_VALUE;
      int var12 = Integer.MAX_VALUE;
      int var13 = Integer.MAX_VALUE;
      int var14 = Integer.MIN_VALUE;
      int var15 = Integer.MIN_VALUE;
      int var16 = Integer.MIN_VALUE;
      int var17 = 0;
      boolean var10 = hu.g.T;

      while (true) {
         if (var17 < var4.length) {
            var11 = Math.min(var11, var4[var17]);
            if (var10) {
               break;
            }

            var12 = Math.min(var12, var5[var17]);
            var13 = Math.min(var13, var6[var17]);
            var14 = Math.max(var14, var4[var17]);
            var15 = Math.max(var15, var5[var17]);
            var16 = Math.max(var16, var6[var17]);
            var17++;
            if (!var10) {
               continue;
            }
         }

         label18: {
            int var10000 = var4.length;
            if (!var10) {
               if (var10000 != 0) {
                  break label18;
               }

               var10000 = var16 = 0;
               var15 = 0;
               var14 = 0;
               var13 = 0;
               var12 = 0;
            }

            var11 = var10000;
         }

         this.h = var11;
         this.l = var12;
         this.k = var13;
         this.e = var14;
         this.H = var15;
         this.P = var16;
         break;
      }
   }

   public String p() {
      return this.N;
   }

   public String M() {
      return this.T;
   }

   public List<String> A() {
      return this.f;
   }

   public List<pl.v> F() {
      return this.O;
   }

   public int P() {
      return this.r.length;
   }

   public int F(int var1) {
      return this.r[var1];
   }

   public int Q(int var1) {
      return this.B[var1];
   }

   public int C(int var1) {
      return this.a[var1];
   }

   public int i(int var1) {
      return this.p[var1];
   }

   public String W(int var1) {
      return this.f.get(this.p[var1]);
   }

   public Map<String, Object> o(int var1) {
      return this.I.get(var1);
   }

   public int[] o$I(int var1) {
      boolean var10000 = hu.g.T;
      Map var3 = this.I.get(var1);
      boolean var2 = var10000;
      Map var4 = var3;
      if (!var2) {
         if (var3 == null) {
            return new int[0];
         }

         var4 = var3;
      }

      return Arrays.stream(st.y(var4, "disabled_slots")).filter(var0 -> {
         boolean var1x = hu.g.T;
         int var10000x = var0;
         if (!var1x) {
            if (var0 < 0) {
               return false;
            }

            var10000x = var0;
         }

         return (boolean)(var1x ? (var10000x != 0) : var10000x < 9);
      }).distinct().sorted().toArray();
   }

   public int K() {
      return this.h;
   }

   public int x() {
      return this.l;
   }

   public int n() {
      return this.k;
   }

   public int v() {
      return this.e;
   }

   public int z() {
      return this.H;
   }

   public int m() {
      return this.P;
   }

   public int i() {
      boolean var1 = hu.g.T;
      pl var10000 = this;
      if (!var1) {
         if (this.r.length == 0) {
            return 0;
         }

         var10000 = this;
      }

      return var10000.e - this.h + 1;
   }

   public int I() {
      boolean var1 = hu.g.T;
      pl var10000 = this;
      if (!var1) {
         if (this.r.length == 0) {
            return 0;
         }

         var10000 = this;
      }

      return var10000.H - this.l + 1;
   }

   public int w() {
      boolean var1 = hu.g.T;
      pl var10000 = this;
      if (!var1) {
         if (this.r.length == 0) {
            return 0;
         }

         var10000 = this;
      }

      return var10000.P - this.k + 1;
   }

   public Map<String, Integer> v$MapStringInteger() {
      LinkedHashMap var11 = null;
      boolean var10000 = hu.g.T;
      HashMap var2 = new HashMap();
      int[] var3 = this.p;
      int var4 = var3.length;
      boolean var1 = var10000;
      int var5 = 0;

      while (var5 < var4) {
         int var6 = var3[var5];
         var2.merge(j(this.f.get(var6)), 1, Integer::sum);
         var5++;
         if (var1) {
            break;
         }
      }

      ArrayList var7 = new ArrayList(var2.entrySet());
      var7.sort((var0, var1x) -> {
         boolean var2x = hu.g.T;
         Object var10000x = var0.getValue();
         if (!var2x) {
            if (((Integer)var10000x).equals(var1x.getValue())) {
               return ((String)var0.getKey()).compareTo((String)var1x.getKey());
            }

            var10000x = var1x.getValue();
         }

         return (Integer)var10000x - (Integer)var0.getValue();
      });
      LinkedHashMap var8 = new LinkedHashMap();
      Iterator var9 = var7.iterator();

      while (true) {
         if (var9.hasNext()) {
            Entry var10 = (Entry)var9.next();
            var11 = var8;
            if (var1) {
               break;
            }

            var8.put((String)var10.getKey(), (Integer)var10.getValue());
            if (!var1) {
               continue;
            }
         }

         var11 = var8;
         break;
      }

      return var11;
   }

   public String R() {
      return String.format(Locale.ROOT, "%s, %d x %d x %d, %,d blocks", this.N, this.i(), this.I(), this.w(), this.P());
   }

   public static String j(String var0) {
      int var1 = var0.indexOf(91);
      return var1 < 0 ? var0 : var0.substring(0, var1);
   }

   public static Map<String, String> i(String var0) {
      int var10000 = (com.larpclient.DecompiledValues.integer(hu.g.T));
      TreeMap var2 = new TreeMap();
      boolean var1 = com.larpclient.DecompiledValues.bool(var10000);
      int var3 = var0.indexOf(91);
      int var4 = var0.lastIndexOf(93);
      var10000 = var3;
      if (!var1) {
         if (var3 < 0) {
            return var2;
         }

         var10000 = var4;
      }

      if (var10000 >= var3) {
         String[] var5 = var0.substring(var3 + 1, var4).split(",");
         int var6 = var5.length;
         int var7 = 0;

         while (var7 < var6) {
            String var8 = var5[var7];
            int var9 = var8.indexOf(61);
            if (!var1) {
               if (var9 > 0) {
                  var2.put(var8.substring(0, var9).trim(), var8.substring(var9 + 1).trim());
               }

               var7++;
            }

            if (var1) {
               break;
            }
         }

         return var2;
      } else {
         return var2;
      }
   }

   public static String T(String var0, Map<String, String> var1) {
      boolean var2;
      String var3;
      label43: {
         boolean var10000 = hu.g.T;
         var3 = var0.trim().toLowerCase(Locale.ROOT);
         var2 = var10000;
         String var9 = var3;
         if (!var2) {
            if (var3.contains(":")) {
               break label43;
            }

            var9 = "minecraft:" + var3;
         }

         var3 = var9;
      }

      Map var10 = var1;
      if (!var2) {
         if (var1 == null) {
            return var3;
         }

         var10 = var1;
      }

      if (!var10.isEmpty()) {
         TreeMap var4 = new TreeMap(var1);
         StringBuilder var5 = new StringBuilder(var3).append('[');
         boolean var6 = true;

         for (Entry var8 : var4.entrySet()) {
            if (!var2) {
               if (!var6) {
                  var5.append(',');
               }

               var6 = false;
               var5.append(((String)var8.getKey()).toLowerCase(Locale.ROOT)).append('=').append(((String)var8.getValue()).toLowerCase(Locale.ROOT));
            }

            if (var2) {
               break;
            }
         }

         return var5.append(']').toString();
      } else {
         return var3;
      }
   }

   public static String Y(String var0) {
      return T(j(var0), i(var0));
   }

   static boolean O(String var0) {
      return i.contains(j(var0));
   }

   public static pl N(Path var0) throws IOException {
      boolean var10000 = hu.g.T;
      String var2 = var0.getFileName().toString();
      boolean var1 = var10000;
      InputStream var3 = Files.newInputStream(var0);

      pl var4;
      try {
         var4 = X(var2, var3);
      } catch (Throwable var7) {
         if (!var1 && var3 != null) {
            try {
               var3.close();
            } catch (Throwable var6) {
               var7.addSuppressed(var6);
            }
         }

         throw var7;
      }

      InputStream var8 = var3;
      if (!var1) {
         if (var3 == null) {
            return var4;
         }

         var8 = var3;
      }

      var8.close();
      return var4;
   }

   public static pl X(String var0, InputStream var1) throws IOException {
      boolean var10000 = hu.g.T;
      String var3 = var0.toLowerCase(Locale.ROOT);
      String var4 = var0.replaceFirst("(?i)\\.(litematic|schematic|schem|nbt)$", "");
      boolean var2 = var10000;
      if (var3.endsWith(".schematic")) {
         throw new IOException("old .schematic files (MCEdit and WorldEdit before 1.13) are not supported; save it as .litematic or .schem");
      }

      st.m var5 = st.F(var1);
      String var6 = var3;
      if (!var2) {
         if (var3.endsWith(".litematic")) {
            return Y(var5.tag(), var4);
         }

         var6 = var3;
      }

      if (var6.endsWith(".schem")) {
         return x(var5, var4);
      } else {
         throw new IOException("unknown schematic type; use a .litematic or .schem file");
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public static pl Y(Map<String, Object> var0, String var1) throws IOException {
      boolean var2;
      String var4;
      label285: {
         boolean var10000 = hu.g.T;
         Map var3 = st.U(var0, "Metadata");
         var4 = st.o(var3, "Name", "");
         var2 = var10000;
         String var52 = var4;
         if (!var2) {
            if (!var4.isBlank()) {
               break label285;
            }

            var52 = var1;
         }

         var4 = var52;
      }

      Map var5 = st.U(var0, "Regions");
      if (var5.isEmpty()) {
         throw new IOException("this .litematic file has no regions");
      }

      pl.d var6 = new pl.d();
      ArrayList var7 = new ArrayList();
      Iterator var8 = var5.entrySet().iterator();

      label279:
      while (true) {
         boolean var53 = var8.hasNext();

         label276:
         while (var53) {
            Entry var9 = (Entry)var8.next();
            Object var54 = var9;
            if (!var2) {
               if (!(var9.getValue() instanceof Map)) {
                  continue label279;
               }

               var54 = var9.getValue();
            }

            int var19;
            int var20;
            int var21;
            int var22;
            int var23;
            int var24;
            int var44;
            label271:
            while (true) {
               Map var10 = (Map)var54;
               Map var11 = st.U(var10, "Position");
               Map var12 = st.U(var10, "Size");
               int var13 = st.s(var11, "x", 0);
               int var14 = st.s(var11, "y", 0);
               int var15 = st.s(var11, "z", 0);
               int var16 = st.s(var12, "x", 0);
               int var17 = st.s(var12, "y", 0);
               int var18 = st.s(var12, "z", 0);
               var19 = Math.abs(var16);
               var20 = Math.abs(var17);
               var21 = Math.abs(var18);
               int var55 = var19;
               if (!var2) {
                  if (var19 == 0) {
                     continue label279;
                  }

                  var55 = var20;
                  if (!var2) {
                     if (var20 == 0) {
                        continue label279;
                     }

                     var55 = var21;
                  }
               } else if (!var2) {
                  if (var19 == 0) {
                     continue label279;
                  }

                  var55 = var21;
               }

               label293: {
                  if (!var2) {
                     if (var55 == 0) {
                        continue label279;
                     }

                     var55 = var19;
                     if (var2) {
                        break label293;
                     }

                     long var67;
                     var55 = (var67 = (long)var19 * var20 * var21 - 4000000L) == 0L ? 0 : (var67 < 0L ? -1 : 1);
                  }

                  if (var55 > 0) {
                     throw new IOException("region " + (String)var9.getKey() + " is too big (" + var19 + " x " + var20 + " x " + var21 + ")");
                  }

                  var55 = var16;
               }

               if (!var2) {
                  var55 = var55 < 0 ? var13 + var16 + 1 : var13;
               }

               var22 = var55;
               var55 = var17;
               if (!var2) {
                  var55 = var17 < 0 ? var14 + var17 + 1 : var14;
               }

               var23 = var55;
               var55 = var18;
               if (!var2) {
                  var55 = var18 < 0 ? var15 + var18 + 1 : var15;
               }

               var24 = var55;
               List var25 = st.r(var10, "BlockStatePalette");
               List var59 = var25;
               if (!var2) {
                  if (var25.isEmpty()) {
                     throw new IOException("region " + (String)var9.getKey() + " has no block palette");
                  }

                  var59 = var25;
               }

               int[] var26 = new int[var59.size()];
               int var27 = 0;

               label295: {
                  while (var27 < var25.size()) {
                     var55 = (int)var25.get(var27);
                     if (var2) {
                        break label295;
                     }

                     Object var30 = var55;
                     Map var61;
                     if (!var2) {
                        var61 = var30 instanceof Map var29 ? var29 : Map.of();
                     } else {
                        Map var39 = (Map)var30;
                        var61 = var39;
                     }

                     Map var28 = var61;
                     TreeMap var40 = new TreeMap();

                     for (Entry var31 : st.U(var28, "Properties").entrySet()) {
                        Object var33 = var31.getValue();
                        var55 = (int)var33;
                        if (var2) {
                           break label295;
                        }

                        if (!var2) {
                           if (var33 instanceof String var32) {
                              var40.put((String)var31.getKey(), var32);
                           }
                        } else {
                           String var45 = (String)var33;
                           var40.put((String)var31.getKey(), var45);
                        }

                        if (var2) {
                           break;
                        }
                     }

                     String var43 = T(st.o(var28, "Name", "minecraft:air"), var40);
                     byte var10002 = (byte)(com.larpclient.DecompiledValues.byteValue(O(var43)));
                     if (!var2) {
                        var10002 = (byte)(var10002 != 0 ? -1 : var6.I(var43));
                     }

                     var26[var27] = var10002;
                     var27++;
                     if (var2) {
                        break;
                     }
                  }

                  long[] var37 = st.N(var10, "BlockStates");
                  int var38 = Math.max(2, 32 - Integer.numberOfLeadingZeros(Math.max(1, var25.size() - 1)));
                  long var41 = (long)var19 * var20 * var21;
                  var55 = var37.length;
                  if (!var2) {
                     if (var55 < (var41 * var38 + 63L) / 64L) {
                        throw new IOException("region " + (String)var9.getKey() + " has too little block data");
                     }

                     var55 = 0;
                  }

                  var44 = var55;
                  int var46 = 0;
                  var55 = var46;

                  label251:
                  while (true) {
                     if (var55 >= var20) {
                        var47 = ((com.larpclient.st)null).r(var10, "TileEntities").iterator();
                        if (!var47.hasNext()) {
                           break label271;
                        }
                        break;
                     }

                     var53 = false;
                     if (var2) {
                        continue label276;
                     }

                     int var48 = 0;
                     var55 = var48;
                     int var10001 = var21;

                     label248:
                     while (var55 < var10001) {
                        var55 = 0;
                        if (var2) {
                           continue label251;
                        }

                        int var34 = 0;

                        while (var34 < var19) {
                           var55 = (var46 * var21 + var48) * var19;
                           var10001 = var34;
                           if (var2) {
                              continue label248;
                           }

                           int var35 = var55 + var34;
                           int var36 = (int)i(var37, var38, var35);
                           var55 = var36;
                           if (!var2) {
                              if (var36 < 0) {
                                 throw new IOException("region " + (String)var9.getKey() + " points outside its palette");
                              }

                              var55 = var36;
                           }

                           if (!var2) {
                              if (var55 >= var26.length) {
                                 throw new IOException("region " + (String)var9.getKey() + " points outside its palette");
                              }

                              var55 = var26[var36];
                           }

                           if (var55 >= 0) {
                              var6.o(var22 + var34, var23 + var46, var24 + var48, var26[var36]);
                              var44++;
                           }

                           var34++;
                           if (var2) {
                              break;
                           }
                        }

                        var48++;
                        if (var2) {
                           break;
                        }

                        var55 = var48;
                        var10001 = var21;
                     }

                     var46++;
                     if (var2) {
                        var47 = ((com.larpclient.st)null).r(var10, "TileEntities").iterator();
                        if (!var47.hasNext()) {
                           break label271;
                        }
                        break;
                     }

                     var55 = var46;
                  }

                  while (true) {
                     var55 = (int)var47.next();
                     if (var2) {
                        break;
                     }

                     Object var49 = var55;
                     Object var66 = var49;
                     if (!var2) {
                        if (!(var49 instanceof Map)) {
                           if (var2 || !var47.hasNext()) {
                              break label271;
                           }
                           continue;
                        }

                        var66 = var49;
                     }

                     Map var50 = (Map)var66;
                     Map var51 = var50;
                     var6.A(var22 + st.s(var51, "x", 0), var23 + st.s(var51, "y", 0), var24 + st.s(var51, "z", 0), var51);
                     if (var2 || !var47.hasNext()) {
                        break label271;
                     }
                  }
               }

               if (!(var55 instanceof Map)) {
                  continue label279;
               }

               var54 = var9.getValue();
            }

            var7.add(new pl.v((String)var9.getKey(), var22, var23, var24, var19, var20, var21, var44));
            if (!var2) {
               continue label279;
            }
            break;
         }

         return var6.R(var4, "Litematica", var7);
      }
   }

   static long i(long[] var0, int var1, int var2) {
      long var3 = (long)var2 * var1;
      int var5 = (int)(var3 >> 6);
      int var6 = (int)((long)(var2 + 1) * var1 - 1L >> 6);
      int var7 = (int)(var3 & 63L);
      long var8 = (1L << var1) - 1L;
      return var5 == var6 ? var0[var5] >>> var7 & var8 : (var0[var5] >>> var7 | var0[var6] << 64 - var7) & var8;
   }

   public static pl x(st.m var0, String var1) throws IOException {
      int var10000 = (com.larpclient.DecompiledValues.integer(hu.g.T));
      Map var3 = var0.tag();
      boolean var2 = com.larpclient.DecompiledValues.bool(var10000);
      Map var38 = var3;
      if (!var2) {
         if (st.r(var3, "Schematic")) {
            var3 = st.U(var3, "Schematic");
         }

         var38 = var3;
      }

      int var4 = st.s(var38, "Version", 2);
      int var5 = st.s(var3, "Width", 0) & 65535;
      int var6 = st.s(var3, "Height", 0) & 65535;
      int var7 = st.s(var3, "Length", 0) & 65535;
      var10000 = var5;
      if (!var2) {
         if (var5 == 0) {
            throw new IOException("this .schem file has no size");
         }

         var10000 = var6;
      }

      if (!var2) {
         if (var10000 == 0) {
            throw new IOException("this .schem file has no size");
         }

         var10000 = var7;
      }

      label212: {
         if (!var2) {
            if (var10000 == 0) {
               throw new IOException("this .schem file has no size");
            }

            var10000 = var5;
            if (var2) {
               break label212;
            }

            long var53;
            var10000 = (var53 = (long)var5 * var6 * var7 - 4000000L) == 0L ? 0 : (var53 < 0L ? -1 : 1);
         }

         if (var10000 > 0) {
            throw new IOException("this .schem file is too big (" + var5 + " x " + var6 + " x " + var7 + ")");
         }

         var10000 = var4;
      }

      Map var8;
      byte[] var9;
      label188: {
         if (var10000 >= 3) {
            Map var10 = st.U(var3, "Blocks");
            var8 = st.U(var10, "Palette");
            var9 = st.D(var10, "Data");
            if (!var2) {
               break label188;
            }
         }

         var8 = st.U(var3, "Palette");
         var9 = st.D(var3, "BlockData");
      }

      if (var8.isEmpty()) {
         throw new IOException("this .schem file has no block palette");
      }

      pl.d var24 = new pl.d();
      HashMap var11 = new HashMap();

      for (Entry var13 : var8.entrySet()) {
         String var15 = (String)var13.getValue();
         Object var41 = var15;
         if (!var2) {
            if (!(var15 instanceof Number)) {
               continue;
            }

            var41 = var15;
         }

         Number var14 = (Number)var41;
         var15 = Y((String)var13.getKey());
         Integer var10001 = var14.intValue();
         byte var10002 = (byte)(com.larpclient.DecompiledValues.byteValue(O(var15)));
         if (!var2) {
            var10002 = (byte)(var10002 != 0 ? -1 : var24.I(var15));
         }

         var11.put(var10001, Integer.valueOf(var10002));
         if (var2) {
            break;
         }
      }

      String var25 = st.o(st.U(var3, "Metadata"), "Name", "");
      int var42 = (com.larpclient.DecompiledValues.integer(var25.isBlank()));
      if (!var2) {
         if (var42 != 0) {
            var25 = var1;
         }

         var42 = 0;
      }

      int var26 = var42;
      int var27 = 0;
      int var29 = 0;
      int var16 = var5 * var6 * var7;

      while (true) {
         if (var26 < var16) {
            var42 = var27;
            if (var2) {
               break;
            }

            if (!var2) {
               if (var27 >= var9.length) {
                  throw new IOException("this .schem file has too little block data");
               }

               var42 = 0;
            }

            int var17 = var42;
            byte var18 = 0;

            do {
               if (var27 >= var9.length) {
                  IOException var47 = new IOException("this .schem file ends inside a block id");
                  if (!var2) {
                     throw var47;
                  }

                  throw var47;
               }

               byte var19 = var9[var27++];
               var42 = var17 | (var19 & 127) << var18;
               if (!var2) {
                  var17 = var42;
                  if ((var19 & 128) == 0) {
                     break;
                  }

                  var18 += 7;
                  var42 = var18;
               }

               if (var42 > 28) {
                  throw new IOException("this .schem file has a broken block id");
               }
            } while (!var2);

            Integer var33 = (Integer)var11.get(var17);
            Integer var45 = var33;
            if (!var2) {
               if (var33 == null) {
                  throw new IOException("this .schem file uses a block id missing from its palette");
               }

               var45 = var33;
            }

            label164: {
               int var46 = var45;
               if (!var2) {
                  if (var46 < 0) {
                     break label164;
                  }

                  var46 = var26 / (var5 * var7);
               }

               int var20 = var46;
               int var21 = var26 % (var5 * var7);
               int var22 = var21 / var5;
               int var23 = var21 % var5;
               var24.o(var23, var20, var22, var33);
               var29++;
            }

            var26++;
            if (!var2) {
               continue;
            }
         }

         var42 = var4;
         break;
      }

      for (Object var34 : var42 >= 3 ? st.r(st.U(var3, "Blocks"), "BlockEntities") : st.r(var3, "BlockEntities")) {
         label219: {
            Object var48 = var34;
            if (!var2) {
               if (!(var34 instanceof Map)) {
                  break label219;
               }

               var48 = var34;
            }

            Map var35 = (Map)var48;
            Map var36 = var35;
            int[] var37 = st.y(var36, "Pos");
            if (var37.length != 3) {
               continue;
            }

            int var50;
            int var51;
            Map var52;
            int var10003;
            label125: {
               label124: {
                  var50 = var37[0];
                  var51 = var37[1];
                  var10003 = var37[2];
                  int var10004 = var4;
                  if (!var2) {
                     if (var4 < 3) {
                        break label124;
                     }

                     var52 = var36;
                     if (var2) {
                        break label125;
                     }

                     var10004 = (com.larpclient.DecompiledValues.integer(st.r(var36, "Data")));
                  }

                  if (var10004 != 0) {
                     var52 = st.U(var36, "Data");
                     break label125;
                  }
               }

               var52 = var36;
            }

            var24.A(var50, var51, var10003, var52);
         }

         if (var2) {
            break;
         }
      }

      pl.v var32 = new pl.v("Main", 0, 0, 0, var5, var6, var7, var29);
      return var24.R(var25, "Sponge v" + var4, List.of(var32));
   }

   public static List<String> w(Path var0) {
      boolean var1 = hu.g.T;
      if (!Files.isDirectory(var0)) {
         return List.of();
      }

      ArrayList var2 = new ArrayList();

      try {
         label48: {
            Stream var3 = Files.list(var0);

            Stream var10000;
            label49: {
               try {
                  var10000 = var3.filter(var0x -> Files.isRegularFile(var0x));
                  if (var1) {
                     break label49;
                  }

                  var10000.<String>map(var0x -> var0x.getFileName().toString()).filter(var0x -> {
                     boolean var10000x = hu.g.T;
                     String var2x = var0x.toLowerCase(Locale.ROOT);
                     boolean var1x = var10000x;
                     var10000x = var2x.endsWith(".litematic");
                     if (!var1x) {
                        if (!var10000x) {
                           var10000x = var2x.endsWith(".schem");
                           if (var1x) {
                              return var10000x;
                           }

                           if (!var10000x) {
                              var10000x = var2x.endsWith(".schematic");
                              if (var1x) {
                                 return var10000x;
                              }

                              if (!var10000x) {
                                 return false;
                              }
                           }
                        }

                        var10000x = true;
                     }

                     return var10000x;
                  }).forEach(var2::add);
               } catch (Throwable var7) {
                  if (!var1 && var3 != null) {
                     try {
                        var3.close();
                     } catch (Throwable var6) {
                        var7.addSuppressed(var6);
                     }
                  }

                  throw var7;
               }

               if (var3 == null) {
                  break label48;
               }

               var10000 = var3;
            }

            var10000.close();
         }
      } catch (IOException var8) {
         return List.of();
      }

      Collections.sort(var2, String.CASE_INSENSITIVE_ORDER);
      return var2;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   private static final class d {
      final List<String> Q = new ArrayList<>();
      final Map<String, Integer> i = new HashMap<>();
      final Map<Long, Integer> M = new HashMap<>();
      final Map<Long, Map<String, Object>> v = new HashMap<>();
      int[] w = new int[1024];
      int[] K = new int[1024];
      int[] c = new int[1024];
      int[] b = new int[1024];
      int N;
      private static  String[] a;
      private static  String[] d;

      int I(String var1) {
         return this.i.computeIfAbsent(var1, var1x -> {
            this.Q.add(var1x);
            return this.Q.size() - 1;
         });
      }

      void o(int var1, int var2, int var3, int var4) throws IOException {
         boolean var10000 = hu.g.T;
         long var6 = K(var1, var2, var3);
         boolean var5 = var10000;
         Integer var8 = this.M.get(var6);
         if (!var5) {
            if (var8 == null) {
               pl.d var10 = this;
               if (!var5) {
                  if (this.N >= 4000000) {
                     throw new IOException("this schematic has more than 4000000 blocks");
                  }

                  var10 = this;
               }

               if (!var5) {
                  if (var10.N == this.w.length) {
                     int var9 = this.w.length * 2;
                     this.w = Arrays.copyOf(this.w, var9);
                     this.K = Arrays.copyOf(this.K, var9);
                     this.c = Arrays.copyOf(this.c, var9);
                     this.b = Arrays.copyOf(this.b, var9);
                  }

                  this.w[this.N] = var1;
                  this.K[this.N] = var2;
                  this.c[this.N] = var3;
                  this.b[this.N] = var4;
                  this.M.put(var6, this.N++);
               }

               return;
            }

            this.b[var8] = var4;
         }
      }

      void A(int var1, int var2, int var3, Map<String, Object> var4) {
         this.v.put(K(var1, var2, var3), var4);
      }

      static long K(int var0, int var1, int var2) {
         return (long)(var0 & 67108863) << 38 | (long)(var2 & 67108863) << 12 | var1 & 4095;
      }

      pl R(String var1, String var2, List<pl.v> var3) throws IOException {
         boolean var4 = hu.g.T;
         if (this.N == 0) {
            throw new IOException("this schematic has no blocks");
         }

         HashMap var5 = new HashMap();

         for (Entry var7 : this.v.entrySet()) {
            Integer var8 = this.M.get(var7.getKey());
            if (!var4 && var8 != null) {
               var5.put(var8, (Map)var7.getValue());
            }

            if (var4) {
               break;
            }
         }

         return new pl(
            var1,
            var2,
            this.Q,
            Arrays.copyOf(this.w, this.N),
            Arrays.copyOf(this.K, this.N),
            Arrays.copyOf(this.c, this.N),
            Arrays.copyOf(this.b, this.N),
            var3,
            var5
         );
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static { /* Obfuscated string initialization removed. */ }

      private static String a(int var0, int var1) { return ""; }
   }

   public record f(int originX, int originY, int originZ, int rotation, pl.g mirror) {
      public f(int originX, int originY, int originZ, int rotation, pl.g mirror) {
         boolean var6 = hu.g.T;
         
         if (!var6) {
            rotation = Math.floorMod(rotation, 360) / 90 * 90;
            if (mirror == null) {
               mirror = pl.g.l;
            }

            this.originX = originX;
            this.originY = originY;
            this.originZ = originZ;
            this.rotation = rotation;
            this.mirror = mirror;
         }
      }

      public int[] world(int var1, int var2, int var3) {
         boolean var4;
         pl.f var7;
         label38: {
            label37: {
               var4 = hu.g.T;
               pl.g var10000 = this.mirror;
               if (!var4) {
                  if (this.mirror == pl.g.S) {
                     var1 = -var1;
                     if (!var4) {
                        break label37;
                     }
                  }

                  var7 = this;
                  if (var4) {
                     break label38;
                  }

                  var10000 = this.mirror;
               }

               if (var10000 == pl.g.e) {
                  var3 = -var3;
               }
            }

            var7 = this;
         }

         int var8 = var7.rotation;
         if (!var4) {
            switch (var7.rotation) {
               case 90:
                  int var5 = -var3;
                  int var6 = var1;
                  if (!var4) {
                     return new int[]{this.originX + var5, this.originY + var2, this.originZ + var6};
                  }
               case 180:
                  int var9 = -var1;
                  int var12 = -var3;
                  if (!var4) {
                     return new int[]{this.originX + var9, this.originY + var2, this.originZ + var12};
                  }
               case 270:
                  int var10 = var3;
                  int var13 = -var1;
                  if (!var4) {
                     return new int[]{this.originX + var10, this.originY + var2, this.originZ + var13};
                  }
               default:
                  var8 = var1;
            }
         }

         int var11 = var8;
         int var14 = var3;
         return new int[]{this.originX + var11, this.originY + var2, this.originZ + var14};
      }

      public pl.f moved(int var1, int var2, int var3) {
         return new pl.f(this.originX + var1, this.originY + var2, this.originZ + var3, this.rotation, this.mirror);
      }

      public int[] bounds(pl var1) {
         int[] var2 = this.world(var1.K(), var1.x(), var1.n());
         int[] var3 = this.world(var1.v(), var1.z(), var1.m());
         return new int[]{
            Math.min(var2[0], var3[0]),
            Math.min(var2[1], var3[1]),
            Math.min(var2[2], var3[2]),
            Math.max(var2[0], var3[0]),
            Math.max(var2[1], var3[1]),
            Math.max(var2[2], var3[2])
         };
      }

      public String origin() {
         return this.originX + " " + this.originY + " " + this.originZ;
      }
   }

   public enum g {
      l(),
      S(),
      e();

      // $VF: Irreducible bytecode was duplicated to produce valid code
      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      
   }

   public record v(String name, int x, int y, int z, int sizeX, int sizeY, int sizeZ, int cells) {
   }
}
