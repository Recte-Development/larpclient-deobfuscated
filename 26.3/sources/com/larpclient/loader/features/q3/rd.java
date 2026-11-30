package com.larpclient.loader.features.q3;

public final class rd {
   private final int[] e = new int[36];
   private final boolean[] s = new boolean[36];
   private long a = -1L;
   private long Z = -1L;
   private long L;
   private int[] U;
   private static  String[] b;
   private static  String[] c;

   public rd() {
      int var1 = 0;

      while (var1 < 36) {
         this.e[var1] = var1++;
      }
   }

   public int[] C(long var1, long var3) {
      boolean var5;
      int var10000;
      label46: {
         var5 = iq.Mk;
         if (this.U != null) {
            long var10;
            var10000 = (var10 = var1 - this.a) == 0L ? 0 : (var10 < 0L ? -1 : 1);
            if (var5) {
               break label46;
            }

            if (var10000 == 0) {
               long var11;
               var10000 = (var11 = var3 - this.Z) == 0L ? 0 : (var11 < 0L ? -1 : 1);
               if (var5) {
                  break label46;
               }

               if (var10000 == 0) {
                  return this.U;
               }
            }
         }

         var10000 = 36;
      }

      boolean[] var6 = new boolean[var10000];
      boolean[] var7 = new boolean[36];
      int var8 = 0;

      while (var8 < 36) {
         long var12;
         int var10002 = (var12 = (var1 & 1L << var8) - 0L) == 0L ? 0 : (var12 < 0L ? -1 : 1);
         if (!var5) {
            ;
         }

         var6[var8] = (var10002 != 0);
         long var13;
         var10002 = (var13 = (var3 & 1L << var8) - 0L) == 0L ? 0 : (var13 < 0L ? -1 : 1);
         if (!var5) {
            ;
         }

         var7[var8] = (var10002 != 0);
         var8++;
         if (var5) {
            break;
         }
      }

      this.k(var6, var7);
      this.a = var1;
      this.Z = var3;
      this.U = this.h(var7);
      this.L++;
      return this.U;
   }

   public long K() {
      return this.L;
   }

   public void V(int[] var1) {
      boolean var2 = iq.Mk;
      int[] var10000 = var1;
      if (!var2) {
         if (var1.length != 36) {
            throw new IllegalArgumentException("Expected 36 slots");
         }

         var10000 = var1;
      }

      System.arraycopy(var10000, 0, this.e, 0, 36);
      this.U = null;
   }

   public void k(boolean[] param1, boolean[] param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic com/larpclient/loader/features/q3/iq.Mk Z
      // 003: aload 0
      // 004: aconst_null
      // 005: putfield com/larpclient/loader/features/q3/rd.U [I
      // 008: istore 3
      // 009: aload 1
      // 00a: iload 3
      // 00b: ifne 015
      // 00e: arraylength
      // 00f: bipush 36
      // 011: if_icmpne 01f
      // 014: aload 2
      // 015: iload 3
      // 016: ifne 034
      // 019: arraylength
      // 01a: bipush 36
      // 01c: if_icmpeq 030
      // 01f: new java/lang/IllegalArgumentException
      // 022: dup
      // 023: sipush -8855
      // 026: sipush -32259
      // 029: invokestatic com/larpclient/loader/features/q3/rd.a (II)Ljava/lang/String;
      // 02c: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 02f: athrow
      // 030: bipush 36
      // 032: newarray 4
      // 034: astore 4
      // 036: bipush 0
      // 037: istore 5
      // 039: iload 5
      // 03b: bipush 36
      // 03d: if_icmpge 08e
      // 040: aload 0
      // 041: iload 3
      // 042: ifne 132
      // 045: getfield com/larpclient/loader/features/q3/rd.e [I
      // 048: iload 5
      // 04a: iaload
      // 04b: istore 6
      // 04d: iload 3
      // 04e: ifne 07d
      // 051: iload 6
      // 053: iflt 06d
      // 056: aload 2
      // 057: iload 3
      // 058: ifne 079
      // 05b: iload 6
      // 05d: baload
      // 05e: ifne 06d
      // 061: aload 4
      // 063: iload 3
      // 064: ifne 083
      // 067: iload 6
      // 069: baload
      // 06a: ifeq 081
      // 06d: aload 0
      // 06e: getfield com/larpclient/loader/features/q3/rd.e [I
      // 071: iload 5
      // 073: bipush -1
      // 074: iastore
      // 075: aload 0
      // 076: getfield com/larpclient/loader/features/q3/rd.s [Z
      // 079: iload 5
      // 07b: bipush 0
      // 07c: bastore
      // 07d: iload 3
      // 07e: ifeq 087
      // 081: aload 4
      // 083: iload 6
      // 085: bipush 1
      // 086: bastore
      // 087: iinc 5 1
      // 08a: iload 3
      // 08b: ifeq 039
      // 08e: bipush 0
      // 08f: istore 5
      // 091: iload 5
      // 093: bipush 9
      // 095: if_icmpge 10d
      // 098: aload 0
      // 099: getfield com/larpclient/loader/features/q3/rd.e [I
      // 09c: iload 5
      // 09e: iload 3
      // 09f: ifne 13b
      // 0a2: iaload
      // 0a3: iload 3
      // 0a4: ifne 0af
      // 0a7: iflt 0ad
      // 0aa: goto 106
      // 0ad: bipush 9
      // 0af: istore 6
      // 0b1: iload 6
      // 0b3: bipush 36
      // 0b5: if_icmpge 106
      // 0b8: iload 3
      // 0b9: ifne 109
      // 0bc: aload 0
      // 0bd: getfield com/larpclient/loader/features/q3/rd.e [I
      // 0c0: iload 6
      // 0c2: iaload
      // 0c3: istore 7
      // 0c5: iload 3
      // 0c6: ifne 102
      // 0c9: iload 7
      // 0cb: iflt 0ff
      // 0ce: aload 1
      // 0cf: iload 7
      // 0d1: iload 3
      // 0d2: ifne 0e3
      // 0d5: baload
      // 0d6: ifeq 0ff
      // 0d9: aload 0
      // 0da: iload 3
      // 0db: ifne 0f4
      // 0de: getfield com/larpclient/loader/features/q3/rd.s [Z
      // 0e1: iload 6
      // 0e3: baload
      // 0e4: ifeq 0ea
      // 0e7: goto 0ff
      // 0ea: aload 0
      // 0eb: getfield com/larpclient/loader/features/q3/rd.e [I
      // 0ee: iload 5
      // 0f0: iload 7
      // 0f2: iastore
      // 0f3: aload 0
      // 0f4: getfield com/larpclient/loader/features/q3/rd.e [I
      // 0f7: iload 6
      // 0f9: bipush -1
      // 0fa: iastore
      // 0fb: iload 3
      // 0fc: ifeq 106
      // 0ff: iinc 6 1
      // 102: iload 3
      // 103: ifeq 0b1
      // 106: iinc 5 1
      // 109: iload 3
      // 10a: ifeq 091
      // 10d: bipush 0
      // 10e: istore 5
      // 110: iload 5
      // 112: bipush 36
      // 114: if_icmpge 16c
      // 117: aload 2
      // 118: iload 5
      // 11a: iload 3
      // 11b: ifne 126
      // 11e: baload
      // 11f: ifne 165
      // 122: aload 4
      // 124: iload 5
      // 126: baload
      // 127: iload 3
      // 128: ifne 13c
      // 12b: ifeq 131
      // 12e: goto 165
      // 131: aload 0
      // 132: iload 3
      // 133: ifne 145
      // 136: getfield com/larpclient/loader/features/q3/rd.e [I
      // 139: iload 5
      // 13b: iaload
      // 13c: ifge 144
      // 13f: iload 5
      // 141: goto 148
      // 144: aload 0
      // 145: invokevirtual com/larpclient/loader/features/q3/rd.A ()I
      // 148: istore 6
      // 14a: iload 3
      // 14b: ifne 15f
      // 14e: iload 6
      // 150: ifge 156
      // 153: goto 16c
      // 156: aload 0
      // 157: getfield com/larpclient/loader/features/q3/rd.e [I
      // 15a: iload 6
      // 15c: iload 5
      // 15e: iastore
      // 15f: aload 4
      // 161: iload 5
      // 163: bipush 1
      // 164: bastore
      // 165: iinc 5 1
      // 168: iload 3
      // 169: ifeq 110
      // 16c: return
   }

   private int A() {
      int var2 = 0;
      boolean var1 = iq.Mk;

      int var10000;
      while (true) {
         if (var2 < 36) {
            var10000 = this.e[var2];
            if (var1) {
               break;
            }

            if (var1) {
               return var10000;
            }

            if (var10000 < 0) {
               return var2;
            }

            var2++;
            if (!var1) {
               continue;
            }
         }

         var10000 = -1;
         break;
      }

      return var10000;
   }

   public int[] h(boolean[] var1) {
      int[] var3 = (int[])this.e.clone();
      int var4 = 0;
      boolean var2 = iq.Mk;

      int[] var10000;
      while (true) {
         if (var4 < 36) {
            var10000 = var3;
            if (var2) {
               break;
            }

            label23: {
               int var5 = var3[var4];
               if (!var2) {
                  if (var5 < 0) {
                     break label23;
                  }

                  var5 = (var1[var3[var4]] ? 1 : 0);
               }

               if (var5 != 0) {
                  var3[var4] = -1;
               }
            }

            var4++;
            if (!var2) {
               continue;
            }
         }

         var10000 = var3;
         break;
      }

      return var10000;
   }

   public void O(int var1, int var2) {
      int[] var8 = null;
      rd var9 = null;
      boolean var3 = iq.Mk;
      int var10000 = var1;
      if (!var3) {
         if (var1 < 0) {
            return;
         }

         var10000 = var1;
      }

      if (!var3) {
         if (var10000 >= 36) {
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

      if (!var3) {
         if (var10000 >= 36) {
            return;
         }

         this.U = null;
         var10000 = this.e[var1];
      }

      int var4 = var10000;
      byte var5 = 0;
      int var6 = 0;

      while (true) {
         label83:
         if (var6 < 36) {
            var10000 = var6;
            if (var3) {
               break;
            }

            label80: {
               int var10001;
               label108: {
                  if (!var3) {
                     if (var6 == var1) {
                        break label80;
                     }

                     var8 = this.e;
                     var10001 = var6;
                     if (var3) {
                        break label108;
                     }

                     var10000 = this.e[var6];
                  }

                  if (var10000 != var2) {
                     break label80;
                  }

                  var8 = this.e;
                  var10001 = var6;
               }

               var8[var10001] = var4;
               this.s[var6] = false;
               var5 = 1;
               if (!var3) {
                  break label83;
               }
            }

            var6++;
            if (!var3) {
               continue;
            }
         }

         this.e[var1] = var2;
         this.s[var1] = true;
         var10000 = var5;
         break;
      }

      if (!var3) {
         if (var10000 != 0) {
            return;
         }

         var10000 = var4;
      }

      if (!var3) {
         if (var10000 < 0) {
            return;
         }

         var10000 = var4;
      }

      label111: {
         if (!var3) {
            if (var10000 == var2) {
               return;
            }

            var9 = this;
            if (var3) {
               break label111;
            }

            var6 = this.A();
            var10000 = var6;
         }

         if (var10000 < 0) {
            return;
         }

         this.e[var6] = var4;
         var9 = this;
      }

      var9.s[var6] = false;
   }

   public void x(int var1, int var2) {
      this.U = null;
      int var4 = 0;
      boolean var3 = iq.Mk;

      while (var4 < 36) {
         label37: {
            int[] var10000 = this.e;
            if (!var3) {
               if (this.e[var4] == var1) {
                  this.e[var4] = var2;
                  if (!var3) {
                     break label37;
                  }
               }

               var10000 = this.e;
            }

            if (!var3) {
               if (var10000[var4] != var2) {
                  break label37;
               }

               var10000 = this.e;
            }

            var10000[var4] = var1;
         }

         var4++;
         if (var3) {
            break;
         }
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
