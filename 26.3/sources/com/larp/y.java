package com.larp;

import com.larpclient.module.Module;
import com.sun.jna.NativeLibrary;
import com.sun.jna.platform.win32.Kernel32;
import com.sun.management.HotSpotDiagnosticMXBean;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.lang.management.ManagementFactory;
import java.net.JarURLConnection;
import java.net.URI;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.HexFormat;
import java.util.Iterator;
import java.util.Locale;
import java.util.Set;
import java.util.jar.JarFile;
import java.util.jar.Manifest;
import java.util.regex.Pattern;
import java.util.stream.Stream;

public final class y {
   private static  String Y;
   private static final int U = 1048576;
   private static  String q;
   private static  Pattern f;
   private static volatile Set<Path> Z;
   private static  String[] a;
   private static  String[] b;

   private y() {
   }

   static boolean B(boolean var0) {
      int var1 = z.f;
      boolean var10000 = var0;
      if (var1 == 0) {
         var10000 = y(var0) == null;
      }

      return var10000;
   }

   public static String y(boolean var0) {
      int var10000 = z.f;
      y.j var2 = j(var0);
      int var1 = var10000;
      y.j var3 = var2;
      if (var1 == 0) {
         if (var2 == null) {
            return null;
         }

         var3 = var2;
      }

      return var3.message();
   }

   public static y.j j(boolean var0) {
      String var16 = null;
      boolean var29 = false;
      boolean var30 = false;
      int var1 = z.f;

      try {
         String var2 = null;
         Path var3 = null;
         Iterator var4 = ManagementFactory.getRuntimeMXBean().getInputArguments().iterator();

         String var10000;
         while (true) {
            if (var4.hasNext()) {
               var10000 = (String)var4.next();
               if (var1 != 0) {
                  break;
               }

               label342: {
                  String var5;
                  String var6;
                  label343: {
                     var5 = var10000;
                     var6 = var5.toLowerCase(Locale.ROOT);
                     var10000 = var6;
                     String var10001 = a(6853, -16209);
                     if (var1 == 0) {
                        if (var6.startsWith(var10001)) {
                           String var7 = var5.substring(a(6897, -9792).length());
                           var10000 = var2;
                           if (var1 == 0) {
                              if (var2 != null) {
                                 return new y.j(
                                    "A second Java agent ("
                                       + p(var7)
                                       + ") is loaded next to the Modrinth App agent. Remove extra -javaagent arguments and restart.",
                                    y.t.K
                                 );
                              }

                              var10000 = U$String(var7);
                           }

                           String var8 = var10000;
                           var10000 = var8;
                           if (var1 == 0) {
                              if (var8 == null) {
                                 return new y.j(
                                    "Java agent " + p(var7) + " is not allowed. Remove -javaagent from the Java arguments and restart.",
                                    p(var7).equalsIgnoreCase(a(6893, -6736)) ? null : y.t.K
                                 );
                              }

                              var10000 = a(6905, -192);
                           }

                           if (var1 == 0) {
                              if (!var10000.equals(var8)) {
                                 return new y.j(
                                    "This Modrinth App launcher agent (theseus.jar SHA-256 "
                                       + var8
                                       + ") is not a verified version. Update Modrinth App to 0.23.1 and restart. Other Java agents are not allowed.",
                                    null
                                 );
                              }

                              var2 = var8;
                              var10000 = l(var7);
                           }

                           var3 = Path.of(var10000).toRealPath();
                           if (var1 == 0) {
                              break label342;
                           }
                        }

                        var10000 = var6;
                        if (var1 != 0) {
                           break label343;
                        }

                        var10001 = a(6887, -1630);
                     }

                     if (var10000.startsWith(var10001)) {
                        return new y.j("Native agent " + n(var5) + " is not allowed. Remove it from the Java arguments and restart.", y.t.f);
                     }

                     var10000 = var6;
                  }

                  String var39 = a(6848, -10840);
                  if (var1 == 0) {
                     if (var10000.startsWith(var39)) {
                        return new y.j("Native agent " + n(var5) + " is not allowed. Remove it from the Java arguments and restart.", y.t.f);
                     }

                     var10000 = var6;
                     var39 = a(6885, -23882);
                  }

                  if (var10000.startsWith(var39)) {
                     return new y.j("Native agent " + n(var5) + " is not allowed. Remove it from the Java arguments and restart.", y.t.f);
                  }
               }

               if (var1 == 0) {
                  continue;
               }
            }

            var10000 = System.getProperty(a(6883, 6644), "").toLowerCase(Locale.ROOT);
            break;
         }

         boolean var17;
         boolean var18;
         var16 = var10000;
         var17 = var16.startsWith(a(6854, 20309));
         var18 = var16.equals(a(6876, -30423));
         var29 = var17;
         label300:
         if (var1 == 0) {
            if (var17) {
               var29 = v();
               if (var1 != 0) {
                  break label300;
               }

               if (var29) {
                  return a();
               }
            }

            var29 = var18;
         }

         label292:
         if (var1 == 0) {
            if (var29) {
               var29 = J();
               if (var1 != 0) {
                  break label292;
               }

               if (var29) {
                  return a();
               }
            }

            var29 = G();
         }

         if (var1 == 0) {
            var29 = !var29;
         }

         boolean var19;
         var19 = var29;
         var30 = var19;
         label280:
         if (var1 == 0) {
            label278:
            if (var19) {
               label349: {
                  var10000 = var2;
                  if (var1 == 0) {
                     if (var2 != null) {
                        break label349;
                     }

                     var10000 = var16;
                  }

                  var30 = var10000.startsWith(a(6904, -26129));
                  if (var1 != 0) {
                     break label280;
                  }

                  if (!var30) {
                     break label278;
                  }
               }

               if (var18) {
                  return new y.j(a(6879, -32065), null);
               }

               String var20 = x(var3);
               if (var20 != null) {
                  return new y.j("A Java agent (" + var20 + ") was loaded after startup. Close tools that attach Java agents and restart.", y.t.K);
               }
            }

            var30 = var17;
         }

         if (var1 == 0) {
            if (var30) {
               y.j var21 = a(var2 != null, var0);
               if (var1 != 0) {
                  return var21;
               }

               if (var21 != null) {
                  return var21;
               }

               boolean var33 = var0;
               if (var1 == 0) {
                  if (!var0) {
                     return var21;
                  }

                  var33 = var19;
               }

               String var9 = var33 ? O() : null;
               if (var9 != null) {
                  return new y.j("Native agent " + var9 + " was loaded after startup. Close tools that attach agents and restart.", y.t.f);
               }

               if (var1 == 0) {
                  return null;
               }
            }

            var30 = var18;
         }

         if (!var30) {
            return null;
         }

         boolean var22 = var2 != null;
         Stream var23 = Files.lines(Path.of(a(6873, 30691)));

         y.j var25;
         label386: {
            label387: {
               label388: {
                  try {
                     Iterator var10 = var23.iterator();

                     while (var10.hasNext()) {
                        if (var1 != 0) {
                           return null;
                        }

                        String var11 = (String)var10.next();
                        boolean var34 = var11.contains(a(6862, -28715));
                        if (var1 == 0) {
                           if (var34) {
                              var25 = c();
                              break label386;
                           }

                           var34 = var22;
                        }

                        label233:
                        if (var1 == 0) {
                           if (!var34) {
                              var34 = var11.contains(a(6855, -6786));
                              if (var1 != 0) {
                                 break label233;
                              }

                              if (var34) {
                                 var25 = T();
                                 break label387;
                              }
                           }

                           var34 = f.matcher(var11).find();
                        }

                        if (var34) {
                           var25 = f();
                           break label388;
                        }

                        if (var1 != 0) {
                           break;
                        }
                     }
                  } catch (Throwable var14) {
                     if (var1 == 0 && var23 != null) {
                        try {
                           var23.close();
                        } catch (Throwable var13) {
                           var14.addSuppressed(var13);
                        }
                     }

                     throw var14;
                  }

                  Stream var38 = var23;
                  if (var1 == 0) {
                     if (var23 == null) {
                        return null;
                     }

                     var38 = var23;
                  }

                  var38.close();
                  return null;
               }

               Stream var36 = var23;
               if (var1 == 0) {
                  if (var23 == null) {
                     return var25;
                  }

                  var36 = var23;
               }

               var36.close();
               return var25;
            }

            Stream var35 = var23;
            if (var1 == 0) {
               if (var23 == null) {
                  return var25;
               }

               var35 = var23;
            }

            var35.close();
            return var25;
         }

         Stream var37 = var23;
         if (var1 == 0) {
            if (var23 == null) {
               return var25;
            }

            var37 = var23;
         }

         var37.close();
         return var25;
      } catch (IOException | NoSuchAlgorithmException | RuntimeException | LinkageError var15) {
         return b(var15);
      }
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public static y.j z() {
      int var0 = z.f;
      boolean var10000 = System.getProperty(a(6882, -22212), "").toLowerCase(Locale.ROOT).startsWith(a(6858, 15545));
      label27:
      if (var0 != 0) {
         label36: {
            try {
               if (var0 != 0) {
                  break label36;
               }

               if (var10000) {
                  return a();
               }
            } catch (RuntimeException | LinkageError var5) {
               return b(var5);
            }

            try {
               var10000 = ManagementFactory.getRuntimeMXBean()
                  .getInputArguments()
                  .stream()
                  .anyMatch(var0x -> var0x.regionMatches(true, 0, a(6897, -9792), 0, 11));
            } catch (RuntimeException | LinkageError var3) {
               return b(var3);
            }
         }

         try {
            boolean var1 = var10000;
            return a(var1, true);
         } catch (RuntimeException | LinkageError var2) {
            return b(var2);
         }
      } else {
         if (!var10000) {
            return null;
         }

         try {
            var10000 = v();
            break label27;
         } catch (RuntimeException | LinkageError var4) {
            return b(var4);
         }
      }
   }

   private static y.j a(boolean var0, boolean var1) {
      Kernel32 var3 = Kernel32.INSTANCE;
      int var10000 = z.f;
      String[] var4 = new String[]{a(6871, 23995), a(6908, 6120), a(6903, 15539), a(6868, 2095), a(6872, -4648)};
      int var5 = var4.length;
      int var6 = 0;
      int var2 = var10000;

      while (true) {
         if (var6 < var5) {
            String var7 = var4[var6];
            if (var2 == 0) {
               if (var2 != 0) {
                  break;
               }

               if (var3.GetModuleHandle(var7) != null) {
                  return f();
               }

               var6++;
            }

            if (var2 == 0) {
               continue;
            }
         }

         if (!var1) {
            return null;
         }
         break;
      }

      if (var3.GetModuleHandle(a(6889, -27316)) != null) {
         return c();
      } else {
         return !var0 && var3.GetModuleHandle(a(6881, 1430)) != null ? T() : null;
      }
   }

   private static boolean v() {
      int var0 = z.f;
      int var10000 = NativeLibrary.getInstance(a(6864, 6987)).getFunction(a(6901, 21219)).invokeInt(new Object[0]);
      if (var0 == 0) {
         var10000 = var10000 != 0 ? 1 : 0;
      }

      return com.larpclient.DecompiledValues.bool(var10000);
   }

   private static boolean J() throws IOException {
      int var10000 = z.f;
      BufferedReader var1 = Files.newBufferedReader(Path.of(a(6890, -29785)));
      int var0 = var10000;

      int var3;
      label78: {
         String var2;
         try {
            while ((var2 = var1.readLine()) != null) {
               String var6 = var2;

               while (var6.startsWith(a(6909, -17268))) {
                  var6 = var2.substring(a(6884, -31907).length());
                  if (var0 == 0) {
                     var10000 = Integer.parseInt(var6.strip());
                     if (var0 == 0) {
                        var10000 = var10000 != 0 ? 1 : 0;
                     }

                     var3 = var10000;
                     break label78;
                  }
               }
            }
         } catch (Throwable var5) {
            if (var0 == 0 && var1 != null) {
               try {
                  var1.close();
               } catch (Throwable var4) {
                  var5.addSuppressed(var4);
               }
            }

            throw var5;
         }

         BufferedReader var9 = var1;
         if (var0 == 0) {
            if (var1 == null) {
               throw new IOException(a(6910, 15702));
            }

            var9 = var1;
         }

         var9.close();
         throw new IOException(a(6910, 15702));
      }

      BufferedReader var8 = var1;
      if (var0 == 0) {
         if (var1 == null) {
            return com.larpclient.DecompiledValues.bool(var3);
         }

         var8 = var1;
      }

      var8.close();
      return com.larpclient.DecompiledValues.bool(var3);
   }

   private static y.j b(Throwable var0) {
      return new y.j("The Java/native agents check could not run (" + var0.getClass().getSimpleName() + "). Restart, and report this if it repeats.", null);
   }

   private static y.j a() {
      return new y.j(a(6891, -30064), y.t.x);
   }

   private static y.j f() {
      return new y.j(a(6863, -13547), y.t.I);
   }

   private static y.j c() {
      return new y.j(a(6866, 29918), y.t.x);
   }

   private static y.j T() {
      return new y.j(a(6851, 30358), y.t.K);
   }

   private static String p(String var0) {
      String var3;
      String var5;
      label37: {
         String var10001;
         label38: {
            int var10000 = z.f;
            int var2 = var0.indexOf(61);
            int var1 = var10000;
            var3 = var2 >= 0 ? var0.substring(0, var2) : var0;
            var5 = var3;
            if (var1 == 0) {
               if (var3.length() > 1) {
                  var5 = var3;
                  var10001 = "\"";
                  if (var1 != 0) {
                     break label38;
                  }

                  if (var3.startsWith("\"")) {
                     var3 = var3.substring(1);
                  }
               }

               var5 = var3;
            }

            if (var1 != 0) {
               break label37;
            }

            var10001 = "\"";
         }

         if (var5.endsWith(var10001)) {
            var3 = var3.substring(0, var3.length() - 1);
         }

         var5 = var3;
      }

      int var4 = Math.max(var5.lastIndexOf(47), var3.lastIndexOf(92));
      return var3.substring(var4 + 1);
   }

   private static String n(String var0) {
      int var1 = var0.indexOf(58);
      return var1 >= 0 ? p(var0.substring(var1 + 1)) : var0;
   }

   private static String l(String var0) {
      int var1 = z.f;
      String var10000 = var0;
      if (var1 == 0) {
         if (var0.length() <= 2) {
            return var0;
         }

         var10000 = var0;
      }

      String var10001 = "\"";
      if (var1 == 0) {
         if (!var10000.startsWith("\"")) {
            return var0;
         }

         var10000 = var0;
         if (var1 != 0) {
            return var0;
         }

         var10001 = "\"";
      }

      return var10000.endsWith(var10001) ? var0.substring(1, var0.length() - 1) : var0;
   }

   private static Set<Path> R() {
      Set<Path> var1 = Z;
      int var0 = z.f;
      Set var10000 = var1;
      if (var0 == 0) {
         if (var1 == null) {
            var1 = new HashSet();

            for (String var5 : System.getProperty(a(6878, -31453), "").split(File.pathSeparator)) {
               if (var0 == 0 && !var5.isEmpty()) {
                  try {
                     var1.add(Path.of(var5).toRealPath());
                  } catch (IOException | RuntimeException var7) {
                  }
               }

               if (var0 != 0) {
                  break;
               }
            }

            return Z = Set.copyOf(var1);
         }

         var10000 = var1;
      }

      return var10000;
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   static String x(Path var0) throws IOException {
      String var19 = null;
      int var10000 = z.f;
      Set var2 = R();
      int var1 = var10000;
      Enumeration var3 = ClassLoader.getSystemClassLoader().getResources(a(6899, 23491));

      while (var3.hasMoreElements()) {
         URL var4 = (URL)var3.nextElement();
         String var17 = a(6894, 14325);
         if (var1 == 0) {
            if (!var17.equals(var4.getProtocol())) {
               continue;
            }

            var17 = var4.getPath();
         }

         label125: {
            String var5 = var17;
            int var6 = var5.indexOf(a(6892, -11750));
            var10000 = var6;
            if (var1 == 0) {
               if (var6 < 0) {
                  continue;
               }

               var19 = var5;
               if (var1 != 0) {
                  break label125;
               }

               var10000 = (com.larpclient.DecompiledValues.integer(var5.startsWith(a(6865, 15790))));
            }

            if (var10000 == 0) {
               continue;
            }

            try {
               var19 = var5.substring(0, var6);
            } catch (IOException | RuntimeException var14) {
               throw new IOException(a(6861, -1561), var14);
            }
         }

         Path var7;
         try {
            var7 = Path.of(URI.create(var19)).toRealPath();
         } catch (IOException | RuntimeException var13) {
            throw new IOException(a(6861, -1561), var13);
         }

         boolean var20 = var2.contains(var7);
         if (var1 == 0) {
            if (var20) {
               continue;
            }

            var20 = var7.equals(var0);
         }

         if (!var20) {
            JarURLConnection var8 = (JarURLConnection)var4.openConnection();
            var8.setUseCaches(false);
            JarFile var9 = var8.getJarFile();

            String var11;
            label127: {
               try {
                  label128: {
                     Manifest var10 = var9.getManifest();
                     Manifest var21 = var10;
                     if (var1 == 0) {
                        if (var10 == null) {
                           break label128;
                        }

                        var21 = var10;
                     }

                     String var22 = var21.getMainAttributes().getValue(a(6859, -3773));
                     if (var1 == 0) {
                        if (var22 == null) {
                           break label128;
                        }

                        var22 = String.valueOf(var7.getFileName());
                     }

                     var11 = var22;
                     break label127;
                  }
               } catch (Throwable var15) {
                  if (var1 == 0 && var9 != null) {
                     try {
                        var9.close();
                     } catch (Throwable var12) {
                        var15.addSuppressed(var12);
                     }
                  }

                  throw var15;
               }

               label89: {
                  JarFile var24 = var9;
                  if (var1 == 0) {
                     if (var9 == null) {
                        break label89;
                     }

                     var24 = var9;
                  }

                  var24.close();
               }

               if (var1 == 0) {
                  continue;
               }
               break;
            }

            JarFile var23 = var9;
            if (var1 == 0) {
               if (var9 == null) {
                  return var11;
               }

               var23 = var9;
            }

            var23.close();
            return var11;
         }
      }

      if (Module.Z) {
         z.f = ++var1;
      }

      return null;
   }

   static String O() throws IOException {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: sipush 6911
      // 003: sipush -14919
      // 006: invokestatic com/larp/y.a (II)Ljava/lang/String;
      // 009: invokestatic com/sun/jna/NativeLibrary.getInstance (Ljava/lang/String;)Lcom/sun/jna/NativeLibrary;
      // 00c: astore 1
      // 00d: aload 1
      // 00e: sipush 6857
      // 011: sipush 5390
      // 014: invokestatic com/larp/y.a (II)Ljava/lang/String;
      // 017: invokevirtual com/sun/jna/NativeLibrary.getFunction (Ljava/lang/String;)Lcom/sun/jna/Function;
      // 01a: astore 2
      // 01b: aload 1
      // 01c: sipush 6849
      // 01f: sipush 5433
      // 022: invokestatic com/larp/y.a (II)Ljava/lang/String;
      // 025: invokevirtual com/sun/jna/NativeLibrary.getFunction (Ljava/lang/String;)Lcom/sun/jna/Function;
      // 028: astore 3
      // 029: aload 1
      // 02a: sipush 6898
      // 02d: sipush -2978
      // 030: invokestatic com/larp/y.a (II)Ljava/lang/String;
      // 033: invokevirtual com/sun/jna/NativeLibrary.getFunction (Ljava/lang/String;)Lcom/sun/jna/Function;
      // 036: astore 4
      // 038: getstatic com/larp/z.f I
      // 03b: ldc2_w -1
      // 03e: invokestatic com/sun/jna/Pointer.createConstant (J)Lcom/sun/jna/Pointer;
      // 041: astore 5
      // 043: sipush 512
      // 046: istore 6
      // 048: istore 0
      // 049: new com/sun/jna/Memory
      // 04c: dup
      // 04d: iload 6
      // 04f: i2l
      // 050: getstatic com/sun/jna/Native.POINTER_SIZE I
      // 053: i2l
      // 054: lmul
      // 055: invokespecial com/sun/jna/Memory.<init> (J)V
      // 058: astore 8
      // 05a: new com/sun/jna/Memory
      // 05d: dup
      // 05e: ldc2_w 4
      // 061: invokespecial com/sun/jna/Memory.<init> (J)V
      // 064: astore 9
      // 066: aload 2
      // 067: bipush 4
      // 068: anewarray 4
      // 06b: dup
      // 06c: bipush 0
      // 06d: aload 5
      // 06f: aastore
      // 070: dup
      // 071: bipush 1
      // 072: aload 8
      // 074: aastore
      // 075: dup
      // 076: bipush 2
      // 077: iload 6
      // 079: getstatic com/sun/jna/Native.POINTER_SIZE I
      // 07c: imul
      // 07d: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 080: aastore
      // 081: dup
      // 082: bipush 3
      // 083: aload 9
      // 085: aastore
      // 086: invokevirtual com/sun/jna/Function.invokeInt ([Ljava/lang/Object;)I
      // 089: ifne 09c
      // 08c: new java/io/IOException
      // 08f: dup
      // 090: invokestatic com/sun/jna/Native.getLastError ()I
      // 093: invokedynamic makeConcatWithConstants (I)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "EnumProcessModules failed: \u0001" ]
      // 098: invokespecial java/io/IOException.<init> (Ljava/lang/String;)V
      // 09b: athrow
      // 09c: aload 9
      // 09e: lconst_0
      // 09f: invokevirtual com/sun/jna/Memory.getInt (J)I
      // 0a2: getstatic com/sun/jna/Native.POINTER_SIZE I
      // 0a5: idiv
      // 0a6: istore 10
      // 0a8: iload 0
      // 0a9: ifne 0e5
      // 0ac: iload 10
      // 0ae: iload 6
      // 0b0: if_icmpgt 0d9
      // 0b3: aload 8
      // 0b5: lconst_0
      // 0b6: iload 10
      // 0b8: invokevirtual com/sun/jna/Memory.getPointerArray (JI)[Lcom/sun/jna/Pointer;
      // 0bb: astore 7
      // 0bd: iload 0
      // 0be: aload 9
      // 0c0: invokevirtual com/sun/jna/Memory.close ()V
      // 0c3: aload 8
      // 0c5: invokevirtual com/sun/jna/Memory.close ()V
      // 0c8: ifeq 11f
      // 0cb: getstatic com/larpclient/module/Module.Z Z
      // 0ce: ifeq 0d5
      // 0d1: bipush 0
      // 0d2: goto 0d6
      // 0d5: bipush 1
      // 0d6: putstatic com/larpclient/module/Module.Z Z
      // 0d9: iload 10
      // 0db: bipush 64
      // 0dd: iadd
      // 0de: istore 6
      // 0e0: aload 9
      // 0e2: invokevirtual com/sun/jna/Memory.close ()V
      // 0e5: goto 0fe
      // 0e8: astore 10
      // 0ea: aload 9
      // 0ec: invokevirtual com/sun/jna/Memory.close ()V
      // 0ef: goto 0fb
      // 0f2: astore 11
      // 0f4: aload 10
      // 0f6: aload 11
      // 0f8: invokevirtual java/lang/Throwable.addSuppressed (Ljava/lang/Throwable;)V
      // 0fb: aload 10
      // 0fd: athrow
      // 0fe: aload 8
      // 100: invokevirtual com/sun/jna/Memory.close ()V
      // 103: goto 11c
      // 106: astore 9
      // 108: aload 8
      // 10a: invokevirtual com/sun/jna/Memory.close ()V
      // 10d: goto 119
      // 110: astore 10
      // 112: aload 9
      // 114: aload 10
      // 116: invokevirtual java/lang/Throwable.addSuppressed (Ljava/lang/Throwable;)V
      // 119: aload 9
      // 11b: athrow
      // 11c: goto 049
      // 11f: sipush 6867
      // 122: sipush -1451
      // 125: invokestatic com/larp/y.a (II)Ljava/lang/String;
      // 128: invokestatic java/lang/System.getProperty (Ljava/lang/String;)Ljava/lang/String;
      // 12b: bipush 2
      // 12c: anewarray 57
      // 12f: dup
      // 130: bipush 0
      // 131: sipush 6906
      // 134: sipush -31878
      // 137: invokestatic com/larp/y.a (II)Ljava/lang/String;
      // 13a: aastore
      // 13b: dup
      // 13c: bipush 1
      // 13d: sipush 6869
      // 140: sipush -7150
      // 143: invokestatic com/larp/y.a (II)Ljava/lang/String;
      // 146: aastore
      // 147: invokestatic java/nio/file/Path.of (Ljava/lang/String;[Ljava/lang/String;)Ljava/nio/file/Path;
      // 14a: astore 8
      // 14c: aload 7
      // 14e: astore 9
      // 150: aload 9
      // 152: arraylength
      // 153: istore 10
      // 155: bipush 0
      // 156: istore 11
      // 158: iload 11
      // 15a: iload 10
      // 15c: if_icmpge 27d
      // 15f: aload 9
      // 161: iload 11
      // 163: aaload
      // 164: astore 12
      // 166: iload 0
      // 167: ifne 279
      // 16a: aload 12
      // 16c: ifnull 276
      // 16f: aload 4
      // 171: bipush 2
      // 172: anewarray 4
      // 175: dup
      // 176: bipush 0
      // 177: aload 12
      // 179: aastore
      // 17a: dup
      // 17b: bipush 1
      // 17c: sipush 6850
      // 17f: sipush -4110
      // 182: invokestatic com/larp/y.a (II)Ljava/lang/String;
      // 185: aastore
      // 186: invokevirtual com/sun/jna/Function.invokePointer ([Ljava/lang/Object;)Lcom/sun/jna/Pointer;
      // 189: ifnonnull 18f
      // 18c: goto 276
      // 18f: new com/sun/jna/Memory
      // 192: dup
      // 193: ldc2_w 65536
      // 196: invokespecial com/sun/jna/Memory.<init> (J)V
      // 199: astore 14
      // 19b: aload 3
      // 19c: bipush 4
      // 19d: anewarray 4
      // 1a0: dup
      // 1a1: bipush 0
      // 1a2: aload 5
      // 1a4: aastore
      // 1a5: dup
      // 1a6: bipush 1
      // 1a7: aload 12
      // 1a9: aastore
      // 1aa: dup
      // 1ab: bipush 2
      // 1ac: aload 14
      // 1ae: aastore
      // 1af: dup
      // 1b0: bipush 3
      // 1b1: ldc_w 32768
      // 1b4: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1b7: aastore
      // 1b8: invokevirtual com/sun/jna/Function.invokeInt ([Ljava/lang/Object;)I
      // 1bb: istore 15
      // 1bd: iload 15
      // 1bf: ifgt 1d5
      // 1c2: sipush 6907
      // 1c5: sipush 5335
      // 1c8: invokestatic com/larp/y.a (II)Ljava/lang/String;
      // 1cb: astore 16
      // 1cd: aload 14
      // 1cf: invokevirtual com/sun/jna/Memory.close ()V
      // 1d2: aload 16
      // 1d4: areturn
      // 1d5: new java/lang/String
      // 1d8: dup
      // 1d9: aload 14
      // 1db: lconst_0
      // 1dc: iload 15
      // 1de: invokevirtual com/sun/jna/Memory.getCharArray (JI)[C
      // 1e1: invokespecial java/lang/String.<init> ([C)V
      // 1e4: bipush 0
      // 1e5: anewarray 57
      // 1e8: invokestatic java/nio/file/Path.of (Ljava/lang/String;[Ljava/lang/String;)Ljava/nio/file/Path;
      // 1eb: astore 13
      // 1ed: aload 14
      // 1ef: invokevirtual com/sun/jna/Memory.close ()V
      // 1f2: goto 20b
      // 1f5: astore 15
      // 1f7: aload 14
      // 1f9: invokevirtual com/sun/jna/Memory.close ()V
      // 1fc: goto 208
      // 1ff: astore 16
      // 201: aload 15
      // 203: aload 16
      // 205: invokevirtual java/lang/Throwable.addSuppressed (Ljava/lang/Throwable;)V
      // 208: aload 15
      // 20a: athrow
      // 20b: aload 13
      // 20d: invokeinterface java/nio/file/Path.getFileName ()Ljava/nio/file/Path; 1
      // 212: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 215: getstatic java/util/Locale.ROOT Ljava/util/Locale;
      // 218: invokevirtual java/lang/String.toLowerCase (Ljava/util/Locale;)Ljava/lang/String;
      // 21b: astore 14
      // 21d: aload 14
      // 21f: iload 0
      // 220: ifne 237
      // 223: sipush 6875
      // 226: sipush -19164
      // 229: invokestatic com/larp/y.a (II)Ljava/lang/String;
      // 22c: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 22f: ifeq 235
      // 232: goto 276
      // 235: aload 14
      // 237: iload 0
      // 238: ifne 275
      // 23b: sipush 6869
      // 23e: sipush -7150
      // 241: invokestatic com/larp/y.a (II)Ljava/lang/String;
      // 244: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 247: ifeq 26b
      // 24a: aload 8
      // 24c: iload 0
      // 24d: ifne 272
      // 250: bipush 0
      // 251: anewarray 168
      // 254: invokestatic java/nio/file/Files.exists (Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z
      // 257: ifeq 26b
      // 25a: aload 13
      // 25c: iload 0
      // 25d: ifne 272
      // 260: aload 8
      // 262: invokestatic java/nio/file/Files.isSameFile (Ljava/nio/file/Path;Ljava/nio/file/Path;)Z
      // 265: ifeq 26b
      // 268: goto 276
      // 26b: aload 13
      // 26d: invokeinterface java/nio/file/Path.getFileName ()Ljava/nio/file/Path; 1
      // 272: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 275: areturn
      // 276: iinc 11 1
      // 279: iload 0
      // 27a: ifeq 158
      // 27d: aconst_null
      // 27e: areturn
      // try (44 -> 91): 109 java/lang/Throwable
      // try (102 -> 106): 109 java/lang/Throwable
      // try (110 -> 112): 113 java/lang/Throwable
      // try (39 -> 93): 122 java/lang/Throwable
      // try (102 -> 119): 122 java/lang/Throwable
      // try (123 -> 125): 126 java/lang/Throwable
      // try (192 -> 220): 238 java/lang/Throwable
      // try (224 -> 235): 238 java/lang/Throwable
      // try (239 -> 241): 242 java/lang/Throwable
   }

   private static boolean G() {
      int var10000 = z.f;
      HotSpotDiagnosticMXBean var1 = ManagementFactory.getPlatformMXBean(HotSpotDiagnosticMXBean.class);
      int var0 = var10000;
      HotSpotDiagnosticMXBean var2 = var1;
      if (var0 == 0) {
         if (var1 == null) {
            return false;
         }

         var2 = var1;
      }

      boolean var3 = var2.getVMOption(a(6870, -28762)).getValue().equals(a(6874, 24394));
      if (var0 != 0) {
         return var3;
      }

      if (var3) {
         return true;
      }

      var3 = var1.getVMOption(a(6900, -30416)).getValue().equals(a(6886, -18418));
      return var0 != 0 ? var3 : var3;
   }

   static boolean U(String var0) throws IOException, NoSuchAlgorithmException {
      return a(6877, -7229).equals(U(var0));
   }

   private static String U$String(String var0) throws IOException, NoSuchAlgorithmException {
      int var1;
      Path var12;
      label126: {
         int var10000 = z.f;
         Path var2 = Path.of(l(var0));
         var1 = var10000;
         var12 = var2;
         if (var1 == 0) {
            if (var2.getFileName() == null) {
               return null;
            }

            var12 = var2;
            if (var1 != 0) {
               break label126;
            }

            var12 = var2.getFileName();
         }

         if (!var12.toString().equalsIgnoreCase(a(6888, 5444))) {
            return null;
         }

         var12 = var2.toRealPath();
      }

      Path var3 = var12;
      Path var4 = var3.getParent();
      var12 = var3;
      if (var1 == 0) {
         if (!var3.getFileName().toString().equalsIgnoreCase(a(6888, 5444))) {
            return null;
         }

         var12 = var4;
      }

      label129: {
         label130: {
            if (var1 == 0) {
               if (var12 == null) {
                  return null;
               }

               var12 = var4;
               if (var1 != 0) {
                  break label130;
               }

               var12 = var4.getFileName();
            }

            if (!var12.toString().matches(a(6880, -10669))) {
               return null;
            }

            var12 = var4;
            if (var1 != 0) {
               break label129;
            }

            var12 = var4.getParent();
         }

         if (var12 == null) {
            return null;
         }

         var12 = var4.getParent();
      }

      if (var1 == 0) {
         if (!Files.isSameFile(var12, Path.of(System.getProperty(a(6896, -20314))))) {
            return null;
         }

         var12 = var3;
      }

      OpenOption[] var10001 = new LinkOption[1];
      OpenOption[] var10002 = var10001;
      byte var10003 = 0;
      LinkOption var10004 = LinkOption.NOFOLLOW_LINKS;
      if (var1 == 0) {
         var10001[0] = LinkOption.NOFOLLOW_LINKS;
         if (!Files.isRegularFile(var12, (LinkOption[])var10001)) {
            return null;
         }

         var12 = var3;
         var10001 = new OpenOption[1];
         var10002 = var10001;
         var10003 = 0;
         var10004 = LinkOption.NOFOLLOW_LINKS;
      }

      var10002[var10003] = var10004;
      InputStream var5 = Files.newInputStream(var12, var10001);

      String var10;
      label146: {
         try {
            byte[] var6 = var5.readNBytes(1048577);
            if (var6.length > 1048576) {
               var10 = null;
               break label146;
            }

            var10 = HexFormat.of().formatHex(MessageDigest.getInstance(a(6895, 9483)).digest(var6));
         } catch (Throwable var9) {
            if (var1 == 0 && var5 != null) {
               try {
                  var5.close();
               } catch (Throwable var8) {
                  var9.addSuppressed(var8);
               }
            }

            throw var9;
         }

         InputStream var16 = var5;
         if (var1 == 0) {
            if (var5 == null) {
               return var10;
            }

            var16 = var5;
         }

         var16.close();
         return var10;
      }

      InputStream var17 = var5;
      if (var1 == 0) {
         if (var5 == null) {
            return var10;
         }

         var17 = var5;
      }

      var17.close();
      return var10;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   public record j(String message, y.t finding) {
   }

   public enum t {
      K(),
      f(),
      x(),
      I();

      // $VF: Irreducible bytecode was duplicated to produce valid code
      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      
   }
}
