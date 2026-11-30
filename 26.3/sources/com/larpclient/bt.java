package com.larpclient;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Locale;

final class bt {
   private static  String t;
   private static final long z = 1500000000L;
   private static Path y;
   private static  String[] a;
   private static  String[] b;

   private bt() {
   }

   static synchronized boolean S(String var0) {
      boolean var18 = false;
      int var1 = md.n.n;
      int var10000 = (com.larpclient.DecompiledValues.integer(G()));
      if (var1 == 0) {
         if (com.larpclient.DecompiledValues.bool(var10000)) {
            long var2 = System.nanoTime() + 1500000000L;

            try {
               bu var4 = bu.n(var2);

               boolean var15;
               label148: {
                  label149: {
                     int var14;
                     try {
                        label114: {
                           var4.h("org.kde.KWin", "/Scripting", "org.kde.kwin.Scripting", "unloadScript", var2, t);
                           y = Files.createTempFile("larp-streamproof-", ".js");
                           Files.writeString(y, m(var0), StandardCharsets.UTF_8);
                           List var5 = var4.h("org.kde.KWin", "/Scripting", "org.kde.kwin.Scripting", "loadScript", var2, y.toString(), t);
                           label113:
                           if (var1 == 0) {
                              if (var5 != null) {
                                 var10000 = var5.size();
                                 if (var1 != 0) {
                                    break label114;
                                 }

                                 if (var10000 == 1) {
                                    Object var7 = var5.getFirst();
                                    if (var1 != 0) {
                                       break label113;
                                    }

                                    if (var7 instanceof Long var6) {
                                       if (var1 != 0) {
                                          break label113;
                                       }

                                       if (var6 >= 0L) {
                                          label122: {
                                             label121: {
                                                bu var17 = var4;
                                                String var10001 = "org.kde.KWin";
                                                String var10002 = "/Scripting/Script" + var6;
                                                String var10003 = "org.kde.kwin.Script";
                                                String var10004 = "run";
                                                long var10005 = var2;
                                                String[] var10006 = new String[0];
                                                if (var1 == 0) {
                                                   if (var4.h(var10001, var10002, var10003, var10004, var2, var10006) != null) {
                                                      break label121;
                                                   }

                                                   var17 = var4;
                                                   var10001 = "org.kde.KWin";
                                                   var10002 = "/" + var6;
                                                   var10003 = "org.kde.kwin.Script";
                                                   var10004 = "run";
                                                   var10005 = var2;
                                                   var10006 = new String[0];
                                                }

                                                if (var17.h(var10001, var10002, var10003, var10004, var10005, var10006) == null) {
                                                   var18 = false;
                                                   break label122;
                                                }
                                             }

                                             var18 = true;
                                          }

                                          var7 = var18;
                                          if (var1 == 0) {
                                             if (!var7) {
                                                gw.C("StreamProof", "KWin loaded but did not run the screencast exclusion script");
                                                P(var4, var2);
                                                var15 = false;
                                                break label148;
                                             }

                                             gw.C("StreamProof", "KWin screencast exclusion script running ({}); needs Plasma 6.6 or newer to take effect", t);
                                          }

                                          var15 = true;
                                          break label149;
                                       }
                                    }
                                 }
                              }

                              gw.C("StreamProof", "KWin did not load the screencast exclusion script; full screen capture stays visible");
                              A();
                           }

                           var10000 = 0;
                        }

                        var14 = var10000;
                     } catch (Throwable var10) {
                        if (var1 == 0 && var4 != null) {
                           try {
                              var4.close();
                           } catch (Throwable var9) {
                              var10.addSuppressed(var9);
                           }
                        }

                        throw var10;
                     }

                     bu var21 = var4;
                     if (var1 == 0) {
                        if (var4 == null) {
                           return com.larpclient.DecompiledValues.bool(var14);
                        }

                        var21 = var4;
                     }

                     var21.close();
                     return com.larpclient.DecompiledValues.bool(var14);
                  }

                  bu var19 = var4;
                  if (var1 == 0) {
                     if (var4 == null) {
                        return var15;
                     }

                     var19 = var4;
                  }

                  var19.close();
                  return var15;
               }

               bu var20 = var4;
               if (var1 == 0) {
                  if (var4 == null) {
                     return var15;
                  }

                  var20 = var4;
               }

               var20.close();
               return var15;
            } catch (IOException | RuntimeException var11) {
               gw.C("StreamProof", "KWin screencast exclusion unavailable: {}", var11.getMessage());
               A();
               return false;
            } catch (InterruptedException var12) {
               Thread.currentThread().interrupt();
               A();
               return false;
            }
         }

         var10000 = 0;
      }

      return com.larpclient.DecompiledValues.bool(var10000);
   }

   static synchronized void J() {
      bu var10 = null;
      int var10000 = md.n.n;
      long var1 = System.nanoTime() + 1500000000L;
      int var0 = var10000;

      try {
         bu var3 = bu.n(var1);

         label47: {
            try {
               var10 = var3;
               if (var0 != 0) {
                  break label47;
               }

               P(var3, var1);
               gw.C("StreamProof", "KWin screencast exclusion script unloaded");
            } catch (Throwable var7) {
               if (var0 == 0 && var3 != null) {
                  try {
                     var3.close();
                  } catch (Throwable var6) {
                     var7.addSuppressed(var6);
                  }
               }

               throw var7;
            }

            if (var3 == null) {
               return;
            }

            var10 = var3;
         }

         var10.close();
      } catch (IOException | RuntimeException var8) {
         gw.b("StreamProof", "Could not unload the KWin screencast exclusion script: {}", var8.getMessage());
         A();
      } catch (InterruptedException var9) {
         Thread.currentThread().interrupt();
         A();
      }
   }

   private static void P(bu var0, long var1) throws IOException, InterruptedException {
      try {
         var0.h("org.kde.KWin", "/Scripting", "org.kde.kwin.Scripting", "unloadScript", var1, t);
      } finally {
         A();
      }
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   private static void A() {
      label22: {
         int var0 = md.n.n;
         Path var10000 = y;
         if (var0 == 0) {
            if (y == null) {
               return;
            }

            try {
               var10000 = y;
            } catch (IOException var3) {
               break label22;
            }
         }

         try {
            Files.deleteIfExists(var10000);
         } catch (IOException var2) {
         }
      }

      y = null;
   }

   private static boolean G() {
      int var10000 = md.n.n;
      String var1 = System.getenv("XDG_CURRENT_DESKTOP") + ":" + System.getenv("KDE_SESSION_VERSION");
      int var0 = var10000;
      boolean var2 = var1.toUpperCase(Locale.ROOT).contains("KDE");
      if (var0 == 0) {
         var2 = var2 || System.getenv("KDE_FULL_SESSION") != null;
      }

      return var2;
   }

   static String m(String var0) {
      String var1 = "\"" + var0.replace("\\", "\\\\").replace("\"", "\\\"") + "\"";
      return "function larpHide(w) { if (w && w.caption === "
         + var1
         + ") w.excludeFromCapture = true; }\n(workspace.windowList ? workspace.windowList() : workspace.stackingOrder).forEach(larpHide);\nworkspace.windowAdded.connect(larpHide);\n";
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
