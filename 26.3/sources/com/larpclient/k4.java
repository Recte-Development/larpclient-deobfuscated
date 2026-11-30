package com.larpclient;

import java.io.IOException;
import java.io.StringReader;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.StringJoiner;
import javax.xml.parsers.DocumentBuilderFactory;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;

public final class k4 implements a4 {
   private static  String v;
   private static  String W;
   private static final long K = 2000000000L;
   private static  String Y;
   private final mt o;
   private volatile bu O;
   private volatile Process g;
   private boolean V;
   private boolean E;
   private boolean h;
   private boolean c;
   private static  String[] a;
   private static  String[] b;

   public k4() {
      this(mt.W());
   }

   public k4(mt var1) {
      this.o = var1;
   }

   @Override
   public my read() throws IOException, InterruptedException {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.IndexOutOfBoundsException: Index 0 out of bounds for length 0
      //   at java.base/jdk.internal.util.Preconditions.outOfBounds(Preconditions.java:100)
      //   at java.base/jdk.internal.util.Preconditions.outOfBoundsCheckIndex(Preconditions.java:106)
      //   at java.base/jdk.internal.util.Preconditions.checkIndex(Preconditions.java:302)
      //   at java.base/java.util.Objects.checkIndex(Objects.java:385)
      //   at java.base/java.util.ArrayList.remove(ArrayList.java:551)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.removeExceptionInstructionsEx(FinallyProcessor.java:1058)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.insertSemaphore(FinallyProcessor.java:351)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.iterateGraph(FinallyProcessor.java:98)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:185)
      //
      // Bytecode:
      // 000: getstatic com/larpclient/m0.u I
      // 003: istore 1
      // 004: aload 0
      // 005: invokevirtual com/larpclient/k4.z ()Z
      // 008: ifeq 00d
      // 00b: aconst_null
      // 00c: areturn
      // 00d: invokestatic java/lang/System.nanoTime ()J
      // 010: ldc2_w 2000000000
      // 013: ladd
      // 014: lstore 2
      // 015: aload 0
      // 016: getfield com/larpclient/k4.O Lcom/larpclient/bu;
      // 019: astore 4
      // 01b: aload 4
      // 01d: iload 1
      // 01e: ifne 0c4
      // 021: ifnonnull 0c2
      // 024: lload 2
      // 025: invokestatic com/larpclient/bu.n (J)Lcom/larpclient/bu;
      // 028: astore 4
      // 02a: goto 066
      // 02d: astore 5
      // 02f: aload 0
      // 030: iload 1
      // 031: ifne 060
      // 034: getfield com/larpclient/k4.h Z
      // 037: ifne 05f
      // 03a: sipush 7484
      // 03d: bipush 25
      // 03f: invokestatic com/larpclient/k4.a (II)Ljava/lang/String;
      // 042: sipush 7469
      // 045: sipush 16668
      // 048: invokestatic com/larpclient/k4.a (II)Ljava/lang/String;
      // 04b: bipush 1
      // 04c: anewarray 4
      // 04f: dup
      // 050: bipush 0
      // 051: aload 5
      // 053: invokevirtual java/io/IOException.getMessage ()Ljava/lang/String;
      // 056: aastore
      // 057: invokestatic com/larpclient/gw.b (Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)V
      // 05a: aload 0
      // 05b: bipush 1
      // 05c: putfield com/larpclient/k4.h Z
      // 05f: aload 0
      // 060: aload 5
      // 062: invokevirtual com/larpclient/k4.o (Ljava/io/IOException;)Lcom/larpclient/my;
      // 065: areturn
      // 066: aload 0
      // 067: dup
      // 068: astore 5
      // 06a: iload 1
      // 06b: ifne 088
      // 06e: monitorenter
      // 06f: aload 0
      // 070: getfield com/larpclient/k4.V Z
      // 073: ifeq 080
      // 076: aload 4
      // 078: invokevirtual com/larpclient/bu.close ()V
      // 07b: aconst_null
      // 07c: aload 5
      // 07e: monitorexit
      // 07f: areturn
      // 080: aload 0
      // 081: aload 4
      // 083: putfield com/larpclient/k4.O Lcom/larpclient/bu;
      // 086: aload 5
      // 088: monitorexit
      // 089: goto 094
      // 08c: astore 6
      // 08e: aload 5
      // 090: monitorexit
      // 091: aload 6
      // 093: athrow
      // 094: aload 0
      // 095: iload 1
      // 096: ifne 0be
      // 099: getfield com/larpclient/k4.E Z
      // 09c: ifne 0bd
      // 09f: sipush 7436
      // 0a2: sipush -11440
      // 0a5: invokestatic com/larpclient/k4.a (II)Ljava/lang/String;
      // 0a8: sipush 7455
      // 0ab: sipush 12786
      // 0ae: invokestatic com/larpclient/k4.a (II)Ljava/lang/String;
      // 0b1: bipush 0
      // 0b2: anewarray 4
      // 0b5: invokestatic com/larpclient/gw.C (Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)V
      // 0b8: aload 0
      // 0b9: bipush 1
      // 0ba: putfield com/larpclient/k4.E Z
      // 0bd: aload 0
      // 0be: bipush 0
      // 0bf: putfield com/larpclient/k4.h Z
      // 0c2: aload 4
      // 0c4: lload 2
      // 0c5: aload 0
      // 0c6: getfield com/larpclient/k4.o Lcom/larpclient/mt;
      // 0c9: invokestatic com/larpclient/k4.C (Lcom/larpclient/bu;JLcom/larpclient/mt;)Lcom/larpclient/my;
      // 0cc: astore 5
      // 0ce: aload 5
      // 0d0: iload 1
      // 0d1: ifne 123
      // 0d4: ifnonnull 121
      // 0d7: aload 0
      // 0d8: getfield com/larpclient/k4.c Z
      // 0db: iload 1
      // 0dc: ifne 0fd
      // 0df: ifne 121
      // 0e2: sipush 7485
      // 0e5: sipush -14752
      // 0e8: invokestatic com/larpclient/k4.a (II)Ljava/lang/String;
      // 0eb: iload 1
      // 0ec: ifne 109
      // 0ef: bipush 0
      // 0f0: anewarray 120
      // 0f3: invokestatic java/nio/file/Path.of (Ljava/lang/String;[Ljava/lang/String;)Ljava/nio/file/Path;
      // 0f6: bipush 0
      // 0f7: anewarray 128
      // 0fa: invokestatic java/nio/file/Files.exists (Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z
      // 0fd: ifeq 121
      // 100: sipush 7436
      // 103: sipush -11440
      // 106: invokestatic com/larpclient/k4.a (II)Ljava/lang/String;
      // 109: aload 0
      // 10a: getfield com/larpclient/k4.o Lcom/larpclient/mt;
      // 10d: invokevirtual com/larpclient/mt.Z ()Ljava/lang/String;
      // 110: invokedynamic makeConcatWithConstants (Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "Flatpak launcher detected; if \u0001 is playing, allow its org.mpris.MediaPlayer2.* name with flatpak override --talk-name" ]
      // 115: bipush 0
      // 116: anewarray 4
      // 119: invokestatic com/larpclient/gw.C (Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)V
      // 11c: aload 0
      // 11d: bipush 1
      // 11e: putfield com/larpclient/k4.c Z
      // 121: aload 5
      // 123: areturn
      // 124: astore 5
      // 126: aload 0
      // 127: aload 4
      // 129: invokevirtual com/larpclient/k4.J (Lcom/larpclient/bu;)V
      // 12c: aload 5
      // 12e: iload 1
      // 12f: ifne 141
      // 132: instanceof java/lang/InterruptedException
      // 135: ifne 13f
      // 138: aload 0
      // 139: invokevirtual com/larpclient/k4.z ()Z
      // 13c: ifeq 142
      // 13f: aload 5
      // 141: athrow
      // 142: new java/io/IOException
      // 145: dup
      // 146: sipush 7425
      // 149: sipush 8186
      // 14c: invokestatic com/larpclient/k4.a (II)Ljava/lang/String;
      // 14f: aload 5
      // 151: invokespecial java/io/IOException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 154: athrow
      // 155: astore 5
      // 157: aload 0
      // 158: aload 4
      // 15a: invokevirtual com/larpclient/k4.J (Lcom/larpclient/bu;)V
      // 15d: aload 0
      // 15e: invokevirtual com/larpclient/k4.z ()Z
      // 161: ifeq 166
      // 164: aconst_null
      // 165: areturn
      // 166: new java/io/IOException
      // 169: dup
      // 16a: sipush 7450
      // 16d: sipush -24269
      // 170: invokestatic com/larpclient/k4.a (II)Ljava/lang/String;
      // 173: aload 5
      // 175: invokespecial java/io/IOException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 178: athrow
      // try (18 -> 21): 22 java/io/IOException
      // try (55 -> 63): 70 null
      // try (64 -> 69): 70 null
      // try (70 -> 73): 70 null
      // try (95 -> 136): 137 java/io/IOException
      // try (95 -> 136): 137 java/lang/InterruptedException
      // try (95 -> 136): 159 java/lang/RuntimeException
   }

   static my F(bu var0, long var1) throws IOException, InterruptedException {
      return C(var0, var1, mt.W());
   }

   static my C(bu var0, long var1, mt var3) throws IOException, InterruptedException {
      bu var21 = null;
      my var24 = null;
      int var10000 = m0.u;
      List var5 = var0.h("org.freedesktop.DBus", "/org/freedesktop/DBus", "org.freedesktop.DBus", "ListNames", var1);
      int var4 = var10000;
      List var17 = var5;
      if (var4 == 0) {
         if (var5 == null) {
            throw new IOException("D-Bus session returned invalid player names");
         }

         var17 = var5;
      }

      if (var4 == 0) {
         if (var17.size() != 1) {
            throw new IOException("D-Bus session returned invalid player names");
         }

         var17 = (List)var5.getFirst();
      }

      my var7 = var17;
      var17 = var7;
      if (var4 == 0) {
         if (!(var7 instanceof List)) {
            throw new IOException("D-Bus session returned invalid player names");
         }

         var17 = var7;
      }

      List var6 = (List)var17;
      if (var4 == 0) {
         var7 = null;
         boolean var8 = var3.T();
         List var9 = var6.stream().filter(var2 -> {
            int var3x = m0.u;
            String var10000x = (String)var2;
            if (var3x == 0) {
               if (!(var2 instanceof String)) {
                  return false;
               }

               var10000x = (String)var2;
            }

            String var4x = var10000x;
            var10000x = var4x;
            if (var3x == 0) {
               if (!var4x.startsWith("org.mpris.MediaPlayer2.")) {
                  return false;
               }

               var10000x = var4x;
            }

            int var6x = var10000x.length();
            if (var3x == 0) {
               if (var6x <= "org.mpris.MediaPlayer2.".length()) {
                  return false;
               }

               var6x = (com.larpclient.DecompiledValues.integer(var8));
            }

            if (var3x != 0) {
               return com.larpclient.DecompiledValues.bool(var6x);
            }

            if (var6x == 0) {
               return true;
            }

            boolean var7x = var3.z(var4x.substring("org.mpris.MediaPlayer2.".length()));
            return var3x != 0 ? var7x : var7x;
         }).sorted().toList();
         var17 = var9;
         if (var4 == 0) {
            if (var9.size() > 64) {
               var9 = var9.subList(0, 64);
            }

            var17 = var9;
         }

         for (Object var11 : var17) {
            label116: {
               label142: {
                  boolean var20 = var8;
                  if (var4 == 0) {
                     if (var8) {
                        break label142;
                     }

                     var20 = var3.z(((String)var11).substring("org.mpris.MediaPlayer2.".length()));
                  }

                  if (var4 == 0) {
                     if (var20) {
                        break label142;
                     }

                     var21 = var0;
                     if (var4 != 0) {
                        break label116;
                     }

                     var20 = P(var0, (String)var11, var1, var3);
                  }

                  if (!var20 && var4 == 0) {
                     continue;
                  }
               }

               var21 = var0;
            }

            List var12 = var21.h((String)var11, "/org/mpris/MediaPlayer2", "org.freedesktop.DBus.Properties", "GetAll", var1, "org.mpris.MediaPlayer2.Player");
            var17 = var12;
            if (var4 == 0) {
               if (var12 == null) {
                  continue;
               }

               var17 = var12;
            }

            if (var4 == 0) {
               if (var17.size() != 1) {
                  continue;
               }

               var17 = (List)var12.getFirst();
            }

            my var14 = var17;
            Object var23 = var14;
            if (var4 == 0) {
               if (!(var14 instanceof Map)) {
                  continue;
               }

               var23 = var14;
            }

            Map var13 = (Map)var23;
            var14 = A(var13, System.nanoTime());
            var24 = var14;
            label97:
            if (var4 == 0) {
               label95:
               if (var14 != null) {
                  my var25 = var7;
                  if (var4 == 0) {
                     if (var7 != null) {
                        var24 = var14;
                        if (var4 != 0) {
                           break label97;
                        }

                        if (!var14.playing()) {
                           break label95;
                        }

                        var24 = var7;
                        if (var4 != 0) {
                           break label97;
                        }

                        if (var7.playing()) {
                           break label95;
                        }
                     }

                     var25 = var14;
                  }

                  var7 = var25;
               }

               var24 = var7;
            }

            label80: {
               if (var4 == 0) {
                  if (var24 == null) {
                     break label80;
                  }

                  var24 = var7;
               }

               if (var24.playing()) {
                  break;
               }
            }

            if (var4 != 0) {
               break;
            }
         }

         return var7;
      } else {
         throw new IOException("D-Bus session returned invalid player names");
      }
   }

   static boolean h(String var0) {
      int var1 = m0.u;
      String var10000 = var0;
      if (var1 == 0) {
         if (!var0.startsWith("org.mpris.MediaPlayer2.")) {
            return false;
         }

         var10000 = var0.substring("org.mpris.MediaPlayer2.".length()).toLowerCase(Locale.ROOT);
      }

      boolean var2 = var10000.contains("spotify");
      return var1 != 0 ? var2 : var2;
   }

   private static boolean P(bu var0, String var1, long var2, mt var4) throws IOException, InterruptedException {
      int var10000 = m0.u;
      List var6 = var0.h(var1, "/org/mpris/MediaPlayer2", "org.freedesktop.DBus.Properties", "GetAll", var2, "org.mpris.MediaPlayer2");
      int var5 = var10000;
      List var9 = var6;
      if (var5 == 0) {
         if (var6 == null) {
            return false;
         }

         var9 = var6;
      }

      var10000 = var9.size();
      if (var5 != 0) {
         return com.larpclient.DecompiledValues.bool(var10000);
      }

      if (var10000 == 1) {
         Object var8 = var6.getFirst();
         boolean var11 = var8 instanceof Map;
         if (var5 != 0) {
            return var11;
         }

         if (var11) {
            Map var7 = (Map)var8;
            if (var5 == 0) {
               return var4.z(v(var7.get("Identity")), v(var7.get("DesktopEntry")));
            }
         }
      }

      return false;
   }

   static my A(Map<?, ?> var0, long var1) throws IOException {
      int var10000 = m0.u;
      String var5 = (String)var0.get("Metadata");
      int var3 = var10000;
      Object var14 = var5;
      if (var3 == 0) {
         if (!(var5 instanceof Map)) {
            return null;
         }

         var14 = var5;
      }

      Map var4 = (Map)var14;
      if (var3 == 0) {
         var5 = v(var4.get("xesam:title"));
         String var6 = v(var4.get("xesam:artist"));
         String var15 = var5;
         if (var3 == 0) {
            if (var5.isBlank()) {
               return null;
            }

            var15 = var6;
         }

         if (var3 == 0) {
            if (var15.isBlank()) {
               return null;
            }

            var15 = v(var4.get("xesam:album"));
         }

         String var7 = var15;
         String var8 = v(var4.get("mpris:trackid"));
         var15 = var5;
         if (var3 == 0) {
            if (var5.length() > 512) {
               throw new IOException("Oversized Spotify media metadata");
            }

            var15 = var6;
         }

         if (var3 == 0) {
            if (var15.length() > 512) {
               throw new IOException("Oversized Spotify media metadata");
            }

            var15 = var7;
         }

         int var17 = var15.length();
         if (var3 == 0) {
            if (var17 > 512) {
               throw new IOException("Oversized Spotify media metadata");
            }

            var17 = var8.length();
         }

         if (var17 <= 1024) {
            double var9 = Math.max(0.0, z(var4.get("mpris:length")));
            double var11 = Math.max(0.0, z(var0.get("Position")));
            double var18 = var9;
            if (var3 == 0) {
               if (!(var9 > 0.0)) {
                  return new my(var8, var5, var6, var7, var9, var11, "Playing".equals(var0.get("PlaybackStatus")), var1);
               }

               var18 = Math.min(var9, var11);
            }

            var11 = var18;
            return new my(var8, var5, var6, var7, var9, var11, "Playing".equals(var0.get("PlaybackStatus")), var1);
         } else {
            throw new IOException("Oversized Spotify media metadata");
         }
      } else {
         return null;
      }
   }

   private static String v(Object var0) {
      int var1 = m0.u;
      Object var10000 = var0;
      if (var1 == 0) {
         if (var0 instanceof String var7) {
            return var7.strip();
         }

         var10000 = var0;
      }

      if (var1 == 0) {
         if (!(var10000 instanceof List)) {
            return "";
         }

         var10000 = var0;
      }

      List var2 = (List)var10000;
      if (var1 == 0) {
         StringJoiner var3 = new StringJoiner(", ");

         for (Object var5 : var2) {
            label33: {
               var10000 = var5;
               if (var1 == 0) {
                  if (!(var5 instanceof String)) {
                     break label33;
                  }

                  var10000 = var5;
               }

               String var6 = (String)var10000;
               if (!var6.isBlank()) {
                  var3.add(var6.strip());
               }
            }

            if (var1 != 0) {
               break;
            }
         }

         return var3.toString();
      } else {
         return "";
      }
   }

   private static double z(Object var0) {
      int var1 = m0.u;
      Object var10000 = var0;
      if (var1 == 0) {
         if (var0 instanceof Double var3) {
            Double var5 = var3;
            if (var1 == 0) {
               if (!Double.isFinite(var3)) {
                  return 0.0;
               }

               var5 = var3;
            }

            return var5 / 1000000.0;
         }

         var10000 = var0;
      }

      if (var1 == 0) {
         if (!(var10000 instanceof Long)) {
            return 0.0;
         }

         var10000 = var0;
      }

      Long var2 = (Long)var10000;
      return var2.longValue() / 1000000.0;
   }

   private my o(IOException param1) throws IOException, InterruptedException {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic com/larpclient/m0.u I
      // 003: istore 2
      // 004: aload 0
      // 005: dup
      // 006: astore 4
      // 008: iload 2
      // 009: ifne 01a
      // 00c: monitorenter
      // 00d: aload 0
      // 00e: getfield com/larpclient/k4.V Z
      // 011: ifeq 019
      // 014: aconst_null
      // 015: aload 4
      // 017: monitorexit
      // 018: areturn
      // 019: aload 0
      // 01a: getfield com/larpclient/k4.o Lcom/larpclient/mt;
      // 01d: invokevirtual com/larpclient/mt.H ()Z
      // 020: ifeq 055
      // 023: sipush 7466
      // 026: bipush 106
      // 028: invokestatic com/larpclient/k4.a (II)Ljava/lang/String;
      // 02b: sipush 7462
      // 02e: sipush -25201
      // 031: invokestatic com/larpclient/k4.a (II)Ljava/lang/String;
      // 034: sipush 7439
      // 037: sipush -23845
      // 03a: invokestatic com/larpclient/k4.a (II)Ljava/lang/String;
      // 03d: sipush 7429
      // 040: sipush -2941
      // 043: invokestatic com/larpclient/k4.a (II)Ljava/lang/String;
      // 046: sipush 7430
      // 049: sipush -26375
      // 04c: invokestatic com/larpclient/k4.a (II)Ljava/lang/String;
      // 04f: invokestatic java/util/List.of (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/util/List;
      // 052: goto 085
      // 055: sipush 7467
      // 058: sipush 22115
      // 05b: invokestatic com/larpclient/k4.a (II)Ljava/lang/String;
      // 05e: sipush 7551
      // 061: sipush 13221
      // 064: invokestatic com/larpclient/k4.a (II)Ljava/lang/String;
      // 067: sipush 7427
      // 06a: sipush 15537
      // 06d: invokestatic com/larpclient/k4.a (II)Ljava/lang/String;
      // 070: sipush 7452
      // 073: sipush 31787
      // 076: invokestatic com/larpclient/k4.a (II)Ljava/lang/String;
      // 079: sipush 7470
      // 07c: sipush -30478
      // 07f: invokestatic com/larpclient/k4.a (II)Ljava/lang/String;
      // 082: invokestatic java/util/List.of (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/util/List;
      // 085: astore 5
      // 087: new java/lang/ProcessBuilder
      // 08a: dup
      // 08b: aload 5
      // 08d: invokespecial java/lang/ProcessBuilder.<init> (Ljava/util/List;)V
      // 090: getstatic java/lang/ProcessBuilder$Redirect.DISCARD Ljava/lang/ProcessBuilder$Redirect;
      // 093: invokevirtual java/lang/ProcessBuilder.redirectError (Ljava/lang/ProcessBuilder$Redirect;)Ljava/lang/ProcessBuilder;
      // 096: invokevirtual java/lang/ProcessBuilder.start ()Ljava/lang/Process;
      // 099: astore 3
      // 09a: aload 0
      // 09b: aload 3
      // 09c: putfield com/larpclient/k4.g Ljava/lang/Process;
      // 09f: aload 4
      // 0a1: monitorexit
      // 0a2: goto 0ad
      // 0a5: astore 6
      // 0a7: aload 4
      // 0a9: monitorexit
      // 0aa: aload 6
      // 0ac: athrow
      // 0ad: goto 0cf
      // 0b0: astore 4
      // 0b2: new java/io/IOException
      // 0b5: dup
      // 0b6: aload 1
      // 0b7: invokevirtual java/io/IOException.getMessage ()Ljava/lang/String;
      // 0ba: invokedynamic makeConcatWithConstants (Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "Spotify needs the desktop D-Bus session or playerctl (\u0001)" ]
      // 0bf: aload 4
      // 0c1: invokespecial java/io/IOException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 0c4: astore 5
      // 0c6: aload 5
      // 0c8: aload 1
      // 0c9: invokevirtual java/io/IOException.addSuppressed (Ljava/lang/Throwable;)V
      // 0cc: aload 5
      // 0ce: athrow
      // 0cf: aload 3
      // 0d0: invokedynamic get (Ljava/lang/Process;)Ljava/util/function/Supplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, com/larpclient/k4.R (Ljava/lang/Process;)[B, ()[B ]
      // 0d5: invokestatic java/util/concurrent/CompletableFuture.supplyAsync (Ljava/util/function/Supplier;)Ljava/util/concurrent/CompletableFuture;
      // 0d8: astore 4
      // 0da: aload 3
      // 0db: iload 2
      // 0dc: ifne 0fd
      // 0df: ldc2_w 2
      // 0e2: getstatic java/util/concurrent/TimeUnit.SECONDS Ljava/util/concurrent/TimeUnit;
      // 0e5: invokevirtual java/lang/Process.waitFor (JLjava/util/concurrent/TimeUnit;)Z
      // 0e8: ifne 0fc
      // 0eb: new java/io/IOException
      // 0ee: dup
      // 0ef: sipush 7451
      // 0f2: sipush -26587
      // 0f5: invokestatic com/larpclient/k4.a (II)Ljava/lang/String;
      // 0f8: invokespecial java/io/IOException.<init> (Ljava/lang/String;)V
      // 0fb: athrow
      // 0fc: aload 3
      // 0fd: iload 2
      // 0fe: ifne 120
      // 101: invokevirtual java/lang/Process.exitValue ()I
      // 104: ifeq 117
      // 107: aconst_null
      // 108: astore 5
      // 10a: aload 3
      // 10b: invokevirtual java/lang/Process.destroyForcibly ()Ljava/lang/Process;
      // 10e: pop
      // 10f: aload 0
      // 110: aconst_null
      // 111: putfield com/larpclient/k4.g Ljava/lang/Process;
      // 114: aload 5
      // 116: areturn
      // 117: aload 4
      // 119: lconst_1
      // 11a: getstatic java/util/concurrent/TimeUnit.SECONDS Ljava/util/concurrent/TimeUnit;
      // 11d: invokevirtual java/util/concurrent/CompletableFuture.get (JLjava/util/concurrent/TimeUnit;)Ljava/lang/Object;
      // 120: checkcast [B
      // 123: astore 5
      // 125: aload 5
      // 127: arraylength
      // 128: sipush 16384
      // 12b: if_icmple 13f
      // 12e: new java/io/IOException
      // 131: dup
      // 132: sipush 7464
      // 135: sipush -27470
      // 138: invokestatic com/larpclient/k4.a (II)Ljava/lang/String;
      // 13b: invokespecial java/io/IOException.<init> (Ljava/lang/String;)V
      // 13e: athrow
      // 13f: invokestatic java/lang/System.nanoTime ()J
      // 142: lstore 6
      // 144: aconst_null
      // 145: astore 8
      // 147: new java/lang/String
      // 14a: dup
      // 14b: aload 5
      // 14d: getstatic java/nio/charset/StandardCharsets.UTF_8 Ljava/nio/charset/Charset;
      // 150: invokespecial java/lang/String.<init> ([BLjava/nio/charset/Charset;)V
      // 153: invokevirtual java/lang/String.lines ()Ljava/util/stream/Stream;
      // 156: ldc2_w 32
      // 159: invokeinterface java/util/stream/Stream.limit (J)Ljava/util/stream/Stream; 3
      // 15e: invokeinterface java/util/stream/Stream.toList ()Ljava/util/List; 1
      // 163: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 168: astore 9
      // 16a: aload 9
      // 16c: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 171: ifeq 1e0
      // 174: aload 9
      // 176: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 17b: checkcast java/lang/String
      // 17e: astore 10
      // 180: aload 10
      // 182: invokevirtual java/lang/String.isBlank ()Z
      // 185: iload 2
      // 186: ifne 19f
      // 189: ifne 16a
      // 18c: aload 0
      // 18d: getfield com/larpclient/k4.o Lcom/larpclient/mt;
      // 190: bipush 1
      // 191: anewarray 120
      // 194: dup
      // 195: bipush 0
      // 196: aload 10
      // 198: invokestatic com/larpclient/k4.r (Ljava/lang/String;)Ljava/lang/String;
      // 19b: aastore
      // 19c: invokevirtual com/larpclient/mt.z ([Ljava/lang/String;)Z
      // 19f: ifne 1a5
      // 1a2: goto 16a
      // 1a5: aload 10
      // 1a7: lload 6
      // 1a9: invokestatic com/larpclient/k4.N (Ljava/lang/String;J)Lcom/larpclient/my;
      // 1ac: astore 11
      // 1ae: aload 11
      // 1b0: iload 2
      // 1b1: ifne 1b9
      // 1b4: ifnull 1dc
      // 1b7: aload 8
      // 1b9: iload 2
      // 1ba: ifne 1da
      // 1bd: ifnull 1d8
      // 1c0: aload 11
      // 1c2: iload 2
      // 1c3: ifne 1ce
      // 1c6: invokevirtual com/larpclient/my.playing ()Z
      // 1c9: ifeq 1dc
      // 1cc: aload 8
      // 1ce: iload 2
      // 1cf: ifne 1da
      // 1d2: invokevirtual com/larpclient/my.playing ()Z
      // 1d5: ifne 1dc
      // 1d8: aload 11
      // 1da: astore 8
      // 1dc: iload 2
      // 1dd: ifeq 16a
      // 1e0: aload 8
      // 1e2: astore 9
      // 1e4: aload 3
      // 1e5: invokevirtual java/lang/Process.destroyForcibly ()Ljava/lang/Process;
      // 1e8: pop
      // 1e9: aload 0
      // 1ea: aconst_null
      // 1eb: putfield com/larpclient/k4.g Ljava/lang/Process;
      // 1ee: aload 9
      // 1f0: areturn
      // 1f1: astore 4
      // 1f3: new java/io/IOException
      // 1f6: dup
      // 1f7: sipush 7442
      // 1fa: sipush 1515
      // 1fd: invokestatic com/larpclient/k4.a (II)Ljava/lang/String;
      // 200: aload 4
      // 202: invokespecial java/io/IOException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 205: athrow
      // 206: astore 12
      // 208: aload 3
      // 209: invokevirtual java/lang/Process.destroyForcibly ()Ljava/lang/Process;
      // 20c: pop
      // 20d: aload 0
      // 20e: aconst_null
      // 20f: putfield com/larpclient/k4.g Ljava/lang/Process;
      // 212: aload 12
      // 214: athrow
      // try (8 -> 14): 67 null
      // try (15 -> 66): 67 null
      // try (67 -> 70): 67 null
      // try (2 -> 14): 73 java/io/IOException
      // try (15 -> 72): 73 java/io/IOException
      // try (87 -> 112): 212 java/util/concurrent/ExecutionException
      // try (87 -> 112): 212 java/util/concurrent/TimeoutException
      // try (120 -> 204): 212 java/util/concurrent/ExecutionException
      // try (120 -> 204): 212 java/util/concurrent/TimeoutException
      // try (87 -> 112): 221 null
      // try (120 -> 204): 221 null
      // try (212 -> 222): 221 null
   }

   private static String r(String var0) {
      int var10000 = m0.u;
      int var2 = var0.indexOf("<player>");
      int var1 = var10000;
      int var3 = var0.indexOf("</player>");
      var10000 = var2;
      if (var1 == 0) {
         if (var2 < 0) {
            return "spotify";
         }

         var10000 = var3;
      }

      return var10000 >= var2 ? var0.substring(var2 + 8, var3) : "spotify";
   }

   public static my N(String var0, long var1) throws IOException {
      int var3 = m0.u;

      try {
         DocumentBuilderFactory var4 = DocumentBuilderFactory.newInstance();
         var4.setFeature("http://apache.org/xml/features/disallow-doctype-decl", true);
         var4.setFeature("http://xml.org/sax/features/external-general-entities", false);
         var4.setFeature("http://xml.org/sax/features/external-parameter-entities", false);
         Element var5 = var4.newDocumentBuilder().parse(new InputSource(new StringReader(var0))).getDocumentElement();
         String var6 = J(var5, "title");
         String var7 = J(var5, "artist");
         String var10000 = var6;
         if (var3 == 0) {
            if (var6.isBlank()) {
               return null;
            }

            var10000 = var7;
         }

         return !var10000.isBlank()
            ? new my(
               J(var5, "id"),
               var6,
               var7,
               J(var5, "album"),
               l(var5, "duration") / 1000000.0,
               l(var5, "position") / 1000000.0,
               J(var5, "status").equals("Playing"),
               var1
            )
            : null;
      } catch (Exception var8) {
         throw new IOException("Spotify returned invalid media metadata", var8);
      }
   }

   private static String J(Element var0, String var1) {
      int var10000 = m0.u;
      NodeList var3 = var0.getElementsByTagName(var1);
      int var2 = var10000;
      NodeList var4 = var3;
      if (var2 == 0) {
         if (var3.getLength() == 0) {
            return "";
         }

         var4 = var3;
      }

      return var4.item(0).getTextContent().strip();
   }

   private static double l(Element var0, String var1) {
      int var10000 = m0.u;
      String var3 = J(var0, var1);
      int var2 = var10000;
      String var4 = var3;
      if (var2 == 0) {
         if (var3.isEmpty()) {
            return 0.0;
         }

         var4 = var3;
      }

      return Double.parseDouble(var4);
   }

   private synchronized boolean z() {
      return this.V;
   }

   private synchronized void J(bu var1) {
      int var2 = m0.u;
      bu var10000 = this.O;
      if (var2 == 0) {
         if (this.O == var1) {
            this.O = null;
         }

         var10000 = var1;
      }

      var10000.close();
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void close() {
      k4 var4 = this;
      synchronized (this){} // $VF: monitorenter 
      int var1 = m0.u;
      boolean var7 = false /* VF: Semaphore variable */;

      bu var2;
      Process var3;
      try {
         var7 = true;
         this.V = true;
         var2 = this.O;
         this.O = null;
         var3 = this.g;
         // $VF: monitorexit
         var7 = false;
      } finally {
         if (var7) {
            // $VF: monitorexit
         }
      }

      label51: {
         bu var10000 = var2;
         if (var1 == 0) {
            if (var2 == null) {
               break label51;
            }

            var10000 = var2;
         }

         var10000.close();
      }

      if (var1 == 0 && var3 != null) {
         var3.destroyForcibly();
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
