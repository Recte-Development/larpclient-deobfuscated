package com.larpclient.loader.features.q8;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map.Entry;

public final class ms {
   public static final int T = 2048;
   public static final int A = 2048;
   public static final int s = 64;
   public static final long a = 600L;
   private final LinkedHashMap<Long, com.larpclient.loader.features.q8.ms.h> Q = new LinkedHashMap<>();
   private final ArrayDeque<com.larpclient.loader.features.q8.ms.b> W = new ArrayDeque<>();
   private long d = Long.MIN_VALUE;
   private int N;
   private long P;
   private long R;
   private long K;
   private long c;
   private long Z;
   private long O;
   private long J;
   private long e;
   private long o;
   private static  String[] b;
   private static  String[] f;

   public void i() {
      this.Q.clear();
      this.W.clear();
      this.d = Long.MIN_VALUE;
      this.N = 0;
      this.P = this.R = this.K = this.c = this.Z = this.O = this.J = this.e = this.o = 0L;
   }

   public void w() {
      this.P++;
   }

   public boolean a(long var1) {
      int var3 = __$h.e;
      ms var10000 = this;
      if (var3 == 0) {
         if (this.d != var1) {
            this.d = var1;
            this.N = 0;
         }

         var10000 = this;
      }

      int var4 = var10000.N;
      if (var3 == 0) {
         var4 = var10000.N < 2048 ? 1 : 0;
      }

      return (var4 != 0);
   }

   public void P(com.larpclient.loader.features.q8.ms.z var1, long var2) {
      int var4 = __$h.e;
      ms var10000 = this;
      long var10001 = this.O;
      long var10002 = Math.max(0L, var2);
      if (var4 == 0) {
         this.O = var10001 + var10002;
         if (var1 != com.larpclient.loader.features.q8.ms.z.c) {
            return;
         }

         var10000 = this;
         var10001 = this.R;
         var10002 = Math.max(0L, var2);
      }

      var10000.R = var10001 + var10002;
   }

   private void B(com.larpclient.loader.features.q8.ms.b var1) {
      int var2 = __$h.e;
      ms var10000 = this;
      if (var2 == 0) {
         if (this.W.size() == 64) {
            this.W.removeFirst();
            this.o++;
         }

         var10000 = this;
      }

      var10000.W.addLast(var1);
   }

   public void V(long var1, long var3, String var5, boolean var6, boolean var7, com.larpclient.loader.features.q8.ms.z var8, long var9) {
      boolean var15 = false;
      boolean var17 = false;
      int var11 = __$h.e;
      if (var8 == com.larpclient.loader.features.q8.ms.z.c) {
         this.R++;
      }

      com.larpclient.loader.features.q8.ms.h var10000 = this;
      if (var11 == 0) {
         if (!this.a(var9)) {
            this.O++;
            return;
         }

         this.N++;
         var10000 = this.Q.get(var1);
      }

      com.larpclient.loader.features.q8.ms.h var12 = var10000;
      var10000 = var12;
      if (var11 == 0) {
         if (var12 != null && var9 - (long)(var12.tick() ? 1 : 0) >= 600L) {
            this.Q.remove(var1);
            this.e++;
            var12 = null;
         }

         var10000 = var12;
      }

      label116: {
         if (var10000 == null) {
            var15 = var6;
            if (var11 != 0) {
               break label116;
            }

            if (!var6) {
               return;
            }
         }

         var15 = var6;
      }

      if (var15) {
         this.K++;
      }

      var10000 = var12;
      if (var11 == 0) {
         if (var12 == null && var6) {
            this.B(new com.larpclient.loader.features.q8.ms.b(var1, var3, a(-11329, -15628), var5, a(-11333, -10822), var8, var9));
         }

         var10000 = var12;
      }

      label107:
      if (var11 == 0) {
         if (var10000 != null) {
            var10000 = var12;
            if (var11 != 0) {
               break label107;
            }

            if (!var12.identity().equals(var5)) {
               String var13;
               label123: {
                  var17 = var12.clue();
                  label100:
                  if (var11 == 0) {
                     if (var17) {
                        var17 = var6;
                        if (var11 != 0) {
                           break label100;
                        }

                        if (!var6) {
                           if (var7) {
                              this.c++;
                              var13 = a(-11334, -7694);
                              if (var11 == 0) {
                                 break label123;
                              }
                           }

                           this.Z++;
                           var13 = a(-11336, -26670);
                           if (var11 == 0) {
                              break label123;
                           }
                        }
                     }

                     var17 = var6;
                  }

                  label124: {
                     if (var11 == 0) {
                        if (!var17) {
                           break label124;
                        }

                        var17 = var12.clue();
                     }

                     var13 = var17 ? a(-11330, -27575) : a(-11335, -24100);
                     if (var11 == 0) {
                        break label123;
                     }
                  }

                  var13 = null;
               }

               if (var13 != null) {
                  this.B(new com.larpclient.loader.features.q8.ms.b(var1, var3, var12.identity(), var5, var13, var8, var9));
               }
            }
         }

         var10000 = var12;
      }

      if (var11 == 0) {
         if (var10000 == null) {
            if (var11 != 0) {
               return;
            }

            if (this.Q.size() == 2048) {
               this.Q.remove(this.Q.keySet().iterator().next());
               this.J++;
            }
         }

         this.Q.put(var1, new com.larpclient.loader.features.q8.ms.h(var3, var5, var6, var9));
      }
   }

   public void h(long var1) {
      this.Q.values().removeIf(var3 -> {
         int var4 = __$h.e;
         long var5;
         int var10000 = (var5 = var1 - (long)(var3.tick() ? 1 : 0) - 600L) == 0L ? 0 : (var5 < 0L ? -1 : 1);
         if (var4 == 0) {
            if (var10000 < 0) {
               return false;
            }

            this.e++;
            var10000 = 1;
         }

         return (var10000 != 0);
      });
      this.W.removeIf(var3 -> {
         int var4 = __$h.e;
         long var5;
         int var10000 = (var5 = var1 - var3.tick() - 600L) == 0L ? 0 : (var5 < 0L ? -1 : 1);
         if (var4 == 0) {
            if (var10000 < 0) {
               return false;
            }

            this.o++;
            var10000 = 1;
         }

         return (var10000 != 0);
      });
   }

   public void E(long var1) {
      this.Q.values().removeIf(var2 -> {
         int var3 = __$h.e;
         long var4;
         int var10000 = (var4 = var2.chunk() - var1) == 0L ? 0 : (var4 < 0L ? -1 : 1);
         if (var3 == 0) {
            var10000 = ((var10000 == 0) ? 1 : 0);
         }

         return (var10000 != 0);
      });
      this.W.removeIf(var2 -> {
         int var3 = __$h.e;
         long var4;
         int var10000 = (var4 = var2.chunk() - var1) == 0L ? 0 : (var4 < 0L ? -1 : 1);
         if (var3 == 0) {
            var10000 = ((var10000 == 0) ? 1 : 0);
         }

         return (var10000 != 0);
      });
   }

   public List<Long> r(long var1) {
      return this.Q.entrySet().stream().filter(var2 -> {
         int var3 = __$h.e;
         long var4;
         int var10000 = (var4 = var2.getValue().chunk() - var1) == 0L ? 0 : (var4 < 0L ? -1 : 1);
         if (var3 == 0) {
            var10000 = ((var10000 == 0) ? 1 : 0);
         }

         return (var10000 != 0);
      }).map(Entry::getKey).toList();
   }

   public List<com.larpclient.loader.features.q8.ms.b> o(int var1) {
      int var10000 = __$h.e;
      ArrayList var3 = new ArrayList();
      int var4 = 0;
      int var2 = var10000;

      while (var4 < Math.max(0, var1)) {
         boolean var5 = this.W.isEmpty();
         if (var2 == 0) {
            if (var5) {
               break;
            }

            var3.add(this.W.removeFirst());
         }

         var4++;
         if (var2 != 0) {
            break;
         }
      }

      return List.copyOf(var3);
   }

   public com.larpclient.loader.features.q8.ms.q O() {
      return new com.larpclient.loader.features.q8.ms.q(this.P, this.R, this.K, this.c, this.Z, this.O, this.J, this.e, this.o, this.Q.size());
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   public static class b { public b(Object... args) {} 
    public static net.minecraft.core.BlockPos position(Object... args) { return null; }

    public static <T> T source(Object... args) { return null; }

    public static <T> T tick(Object... args) { return null; }

    public static <T> T before(Object... args) { return null; }

    public static <T> T after(Object... args) { return null; }

    public static <T> T transition(Object... args) { return null; }

    public static int chunk(Object... args) { return 0; }
}

   public static class h { public h(Object... args) {} 
    public static boolean tick(Object... args) { return false; }

    public static boolean identity(Object... args) { return false; }

    public static boolean clue(Object... args) { return false; }

    public static int chunk(Object... args) { return 0; }
}

   public static class q { public q(Object... args) {} 
    public static <T> T tracked(Object... args) { return null; }
}

   public enum z { a, c }
}
