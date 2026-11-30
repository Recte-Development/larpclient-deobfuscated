package com.larpclient;

import java.io.BufferedInputStream;
import java.io.DataInputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.zip.GZIPInputStream;

public final class st {
   static final int a = 256;
   static final int O = 67108864;
   private static  String b;

   private st() {
   }

   public static st.m F(InputStream var0) throws IOException {
      FilterInputStream var11;
      label22: {
         BufferedInputStream var2;
         label21: {
            boolean var10000 = hu.g.T;
            var2 = new BufferedInputStream(var0);
            var2.mark(2);
            boolean var1 = var10000;
            int var3 = var2.read();
            int var4 = var2.read();
            var2.reset();
            int var10 = var3;
            if (!var1) {
               if (var3 != 31) {
                  break label21;
               }

               var10 = var4;
            }

            if (var10 == 139) {
               var11 = new GZIPInputStream(var2);
               break label22;
            }
         }

         var11 = var2;
      }

      FilterInputStream var5 = var11;
      DataInputStream var6 = new DataInputStream(var5);
      int var7 = var6.readUnsignedByte();
      if (var7 != 10) {
         throw new IOException("not an NBT file (the first tag is type " + var7 + ", not a compound)");
      }

      String var8 = var6.readUTF();
      Map var9 = (Map)l(var6, 10, 0);
      return new st.m(var8, var9);
   }

   private static Object l(DataInputStream var0, int var1, int var2) throws IOException {
      boolean var3 = hu.g.T;
      int var10000 = var2;
      if (!var3) {
         if (var2 > 256) {
            throw new IOException(b);
         }

         var10000 = var1;
      }

      if (!var3) {
         switch (var10000) {
            case 1:
               var10000 = var0.readByte();
               break;
            case 2:
               return var0.readShort();
            case 3:
               return var0.readInt();
            case 4:
               return var0.readLong();
            case 5:
               return var0.readFloat();
            case 6:
               return var0.readDouble();
            case 7:
               byte[] var11 = new byte[F(var0)];
               var0.readFully(var11);
               return var11;
            case 8:
               return var0.readUTF();
            case 9:
               int var10 = var0.readUnsignedByte();
               int var14 = F(var0);
               ArrayList var15 = new ArrayList(Math.min(var14, 4096));
               int var7 = 0;

               while (var7 < var14) {
                  if (var3) {
                     return var15;
                  }

                  var15.add(l(var0, var10, var2 + 1));
                  var7++;
                  if (var3) {
                     break;
                  }
               }

               return var15;
            case 10:
               LinkedHashMap var9 = new LinkedHashMap();

               do {
                  int var13 = var0.readUnsignedByte();
                  if (var13 == 0) {
                     break;
                  }

                  String var6 = var0.readUTF();
                  var9.put(var6, l(var0, var13, var2 + 1));
               } while (!var3);

               return var9;
            case 11:
               int[] var8 = new int[F(var0)];
               int var12 = 0;

               while (var12 < var8.length) {
                  if (var3) {
                     return var8;
                  }

                  var8[var12] = var0.readInt();
                  var12++;
                  if (var3) {
                     break;
                  }
               }

               return var8;
            case 12:
               long[] var4 = new long[F(var0)];
               int var5 = 0;

               while (var5 < var4.length) {
                  if (var3) {
                     return var4;
                  }

                  var4[var5] = var0.readLong();
                  var5++;
                  if (var3) {
                     break;
                  }
               }

               return var4;
            default:
               throw new IOException("unknown NBT tag type " + var1);
         }
      }

      return Byte.valueOf((byte)var10000);
   }

   private static int F(DataInputStream var0) throws IOException {
      int var10000 = (com.larpclient.DecompiledValues.integer(hu.g.T));
      int var2 = var0.readInt();
      boolean var1 = com.larpclient.DecompiledValues.bool(var10000);
      var10000 = var2;
      if (!var1) {
         if (var2 < 0) {
            throw new IOException("NBT array length " + var2 + " is out of range");
         }

         var10000 = var2;
      }

      if (!var1) {
         if (var10000 > 67108864) {
            throw new IOException("NBT array length " + var2 + " is out of range");
         }

         var10000 = var2;
      }

      return var10000;
   }

   public static Map<String, Object> U(Map<String, Object> var0, String var1) {
      boolean var2;
      Map var5;
      label25: {
         var2 = hu.g.T;
         var5 = var0;
         if (!var2) {
            if (var0 == null) {
               var5 = null;
               break label25;
            }

            var5 = var0;
         }

         var5 = (Map)var5.get(var1);
      }

      Object var3 = var5;
      var5 = (Map)var3;
      if (!var2) {
         if (!(var3 instanceof Map)) {
            return Map.of();
         }

         var5 = (Map)var3;
      }

      return var5;
   }

   public static boolean r(Map<String, Object> var0, String var1) {
      boolean var2 = hu.g.T;
      Map var10000 = var0;
      if (!var2) {
         if (var0 == null) {
            return false;
         }

         var10000 = var0;
      }

      boolean var3 = var10000.containsKey(var1);
      return var2 ? var3 : var3;
   }

   public static int s(Map<String, Object> var0, String var1, int var2) {
      boolean var3;
      Map var6;
      label25: {
         var3 = hu.g.T;
         var6 = var0;
         if (!var3) {
            if (var0 == null) {
               var6 = null;
               break label25;
            }

            var6 = var0;
         }

         var6 = (Map)var6.get(var1);
      }

      Object var4 = var6;
      Object var7 = var4;
      if (!var3) {
         if (!(var4 instanceof Number)) {
            return var2;
         }

         var7 = var4;
      }

      Number var5 = (Number)var7;
      return var5.intValue();
   }

   public static String o(Map<String, Object> var0, String var1, String var2) {
      boolean var3;
      Map var6;
      label25: {
         var3 = hu.g.T;
         var6 = var0;
         if (!var3) {
            if (var0 == null) {
               var6 = null;
               break label25;
            }

            var6 = var0;
         }

         var6 = (Map)var6.get(var1);
      }

      Object var4 = var6;
      Object var7 = var4;
      if (!var3) {
         if (!(var4 instanceof String)) {
            return var2;
         }

         var7 = var4;
      }

      return (String)var7;
   }

   public static List<Object> r$ListObject(Map<String, Object> var0, String var1) {
      boolean var2;
      Map var5;
      label25: {
         var2 = hu.g.T;
         var5 = var0;
         if (!var2) {
            if (var0 == null) {
               var5 = null;
               break label25;
            }

            var5 = var0;
         }

         var5 = (Map)var5.get(var1);
      }

      Object var3 = var5;
      Object var6 = var3;
      if (!var2) {
         if (!(var3 instanceof List)) {
            return List.of();
         }

         var6 = var3;
      }

      return (List<Object>)var6;
   }

   public static long[] N(Map<String, Object> var0, String var1) {
      boolean var2;
      Map var5;
      label25: {
         var2 = hu.g.T;
         var5 = var0;
         if (!var2) {
            if (var0 == null) {
               var5 = null;
               break label25;
            }

            var5 = var0;
         }

         var5 = (Map)var5.get(var1);
      }

      Object var3 = var5;
      byte var6 = (byte)(com.larpclient.DecompiledValues.byteValue(var3 instanceof long[]));
      if (!var2) {
         if (var6 != 0) {
            return (long[])var3;
         }

         var6 = 0;
      }

      return new long[var6];
   }

   public static byte[] D(Map<String, Object> var0, String var1) {
      boolean var2;
      Map var5;
      label25: {
         var2 = hu.g.T;
         var5 = var0;
         if (!var2) {
            if (var0 == null) {
               var5 = null;
               break label25;
            }

            var5 = var0;
         }

         var5 = (Map)var5.get(var1);
      }

      Object var3 = var5;
      byte var6 = (byte)(com.larpclient.DecompiledValues.byteValue(var3 instanceof byte[]));
      if (!var2) {
         if (var6 != 0) {
            return (byte[])var3;
         }

         var6 = 0;
      }

      return new byte[var6];
   }

   public static int[] y(Map<String, Object> var0, String var1) {
      boolean var2;
      Map var5;
      label25: {
         var2 = hu.g.T;
         var5 = var0;
         if (!var2) {
            if (var0 == null) {
               var5 = null;
               break label25;
            }

            var5 = var0;
         }

         var5 = (Map)var5.get(var1);
      }

      Object var3 = var5;
      byte var6 = (byte)(com.larpclient.DecompiledValues.byteValue(var3 instanceof int[]));
      if (!var2) {
         if (var6 != 0) {
            return (int[])var3;
         }

         var6 = 0;
      }

      return new int[var6];
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   public record m(String name, Map<String, Object> tag) {
   }
}
