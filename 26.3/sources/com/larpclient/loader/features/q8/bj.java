package com.larpclient.loader.features.q8;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.larpclient.go;
import com.larpclient.gw;
import com.larpclient.kr;
import com.larpclient.module.xu;
import com.mojang.blaze3d.platform.NativeImage;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.Base64;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import net.minecraft.client.Minecraft;

public final class bj implements com.larpclient.loader.p {
   private static  ExecutorService j;
   private static volatile long O;
   private final AtomicLong b = new AtomicLong();
   private volatile go c = go.EMPTY;
   private volatile String P = "";
   private boolean F;
   private final AtomicBoolean q = new AtomicBoolean();
   private static  String[] a;
   private static  String[] d;

   public boolean importing() {
      return this.q.get();
   }

   public String status() {
      return this.P;
   }

   public void report(String var1) {
      this.P = var1;
   }

   private static Path I() {
      return Minecraft.getInstance().gameDirectory.toPath().resolve("config/larp-appearance.json");
   }

   public go local() {
      return this.c;
   }

   public void activate() {
      gw.C("Appearance", "Local appearance enabled; multiplayer sharing is removed", new Object[0]);
      long var1 = this.b.incrementAndGet();
      j.execute(() -> {
         int var3 = __$h.e;

         try {
            go var4 = this.c;
            if (var3 == 0) {
               if (!this.F) {
                  label42: {
                     Path var5 = I();
                     Path var10000 = var5;
                     if (var3 == 0) {
                        if (!Files.exists(var5)) {
                           break label42;
                        }

                        var10000 = var5;
                     }

                     if (var3 == 0) {
                        if (Files.size(var10000) > 360000L) {
                           break label42;
                        }

                        var10000 = var5;
                     }

                     var4 = go.parse(JsonParser.parseString(Files.readString(var10000)).getAsJsonObject());
                  }

                  this.F = true;
               }

               this.Z(var4, var1, false);
            }
         } catch (Exception var6) {
            this.P = "Could not load appearance: " + var6.getMessage();
            gw.b(a(-29108, -12906), "Load stage failed; original textures kept: {}", new Object[]{var6.getMessage()});
         }
      });
   }

   public void deactivate() {
      this.b.incrementAndGet();
      com.larpclient.k.e();
      gw.a("Appearance", "Local appearance disabled; original textures restored", new Object[0]);
   }

   public void reset(String var1) {
      long var2 = this.b.incrementAndGet();
      j.execute(
         () -> {
            go var4 = this.c;
            this.c(
               new go(
                  !var1.equals("skin") && !var1.equals("all") ? var4.skin() : "",
                  !var1.equals("cape") && !var1.equals("all") ? var4.cape() : "",
                  var4.slim(),
                  !var1.equals("cape") && !var1.equals("all") ? var4.hideCape() : false,
                  !var1.equals("name") && !var1.equals("all") ? var4.name() : "",
                  new JsonObject()
               ),
               var2
            );
         }
      );
   }

   public void slim(boolean var1) {
      long var2 = this.b.incrementAndGet();
      j.execute(() -> {
         go var4 = this.c;
         this.c(new go(var4.skin(), var4.cape(), var1, var4.hideCape(), var4.name(), new JsonObject()), var2);
      });
   }

   public void select(String var1, boolean var2) {
      long var3 = this.b.incrementAndGet();
      this.P = "Loading PNG...";
      j.execute(
         () -> {
            int var5 = __$h.e;

            try {
               Path var6 = Path.of(var1);
               Path var10000 = var6;
               if (var5 == 0) {
                  if (Files.size(var6) > 131072L) {
                     throw new IllegalArgumentException("PNG exceeds 128 KiB");
                  }

                  var10000 = var6;
               }

               InputStream var8 = Files.newInputStream(var10000);

               byte[] var7;
               label70: {
                  try {
                     var7 = var8.readNBytes(131073);
                     if (var5 != 0) {
                        break label70;
                     }
                  } catch (Throwable var12) {
                     if (var5 == 0 && var8 != null) {
                        try {
                           var8.close();
                        } catch (Throwable var11) {
                           var12.addSuppressed(var11);
                        }
                     }

                     throw var12;
                  }

                  if (var8 != null) {
                     var8.close();
                  }

                  com.larpclient.mw.C(var7, var2);
               }

               String var14 = Base64.getEncoder().encodeToString(var7);
               go var9 = this.c;
               this.Z(
                  new go(var2 ? var14 : var9.skin(), var2 ? var9.cape() : var14, var9.slim(), var2 && var9.hideCape(), var9.name(), new JsonObject()),
                  var3,
                  true
               );
            } catch (Exception var13) {
               this.P = "Load failed: " + var13.getMessage();
            }
         }
      );
   }

   public void importUser(String var1) {
      JsonObject var19 = null;
      String var20 = null;
      bj var5 = null;
      int var2 = __$h.e;
      int var10000 = (var1.matches("[A-Za-z0-9_]{1,16}") ? 1 : 0);
      if (var2 == 0) {
         if (var10000 == 0) {
            this.P = "Enter a Minecraft username";
            return;
         }

         long var6;
         var10000 = (var6 = System.nanoTime() - O) == 0L ? 0 : (var6 < 0L ? -1 : 1);
      }

      label30: {
         label34: {
            if (var2 == 0) {
               if (var10000 < 0) {
                  break label30;
               }

               var5 = this;
               if (var2 != 0) {
                  break label34;
               }

               var10000 = (this.q.compareAndSet(false, true) ? 1 : 0);
            }

            if (var10000 == 0) {
               break label30;
            }

            O = System.nanoTime() + TimeUnit.SECONDS.toNanos(5L);
            var5 = this;
         }

         long var3 = var5.b.incrementAndGet();
         this.P = "Looking up " + var1 + "...";
         gw.C("Appearance", "Copying the appearance of {}", new Object[]{var1});
         j.execute(
            () -> {
               int var4 = __$h.e;

               try {
                  JsonObject var5x = kr.Q("https://api.mojang.com/users/profiles/minecraft/" + var1, 8192);
                  String var6x = var5x.get("id").getAsString();
                  String var10000x = var6x;
                  if (var4 == 0) {
                     if (!var6x.matches("[0-9a-fA-F]{32}")) {
                        throw new IllegalArgumentException("Invalid profile");
                     }

                     var10000x = "https://sessionserver.mojang.com/session/minecraft/profile/" + var6x;
                  }

                  JsonObject var7 = kr.Q(var10000x, 32768);
                  JsonObject var8 = null;

                  label151: {
                     for (JsonElement var10 : var7.getAsJsonArray("properties")) {
                        JsonObject var11 = var10.getAsJsonObject();
                        var19 = var11;
                        if (var4 != 0) {
                           break label151;
                        }

                        label147: {
                           String var10001 = "name";
                           if (var4 == 0) {
                              if (!var11.get(var10001).getAsString().equals("textures")) {
                                 break label147;
                              }

                              var19 = JsonParser.parseString(
                                    new String(Base64.getDecoder().decode(var11.get("value").getAsString()), StandardCharsets.UTF_8)
                                 )
                                 .getAsJsonObject();
                              var10001 = "textures";
                           }

                           var8 = var19.getAsJsonObject(var10001);
                        }

                        if (var4 != 0) {
                           break;
                        }
                     }

                     var19 = var8;
                  }

                  if (var4 == 0) {
                     if (var19 == null) {
                        throw new IllegalArgumentException("No public skin");
                     }

                     var19 = var8;
                  }

                  if (var4 == 0) {
                     if (!var19.has("SKIN")) {
                        throw new IllegalArgumentException("No public skin");
                     }

                     var19 = var8.getAsJsonObject("SKIN");
                  }

                  JsonObject var17;
                  label135: {
                     label175: {
                        var17 = var19;
                        var20 = var17.has("metadata");
                        if (var4 == 0) {
                           if (!var20) {
                              break label175;
                           }

                           var20 = "slim".equals(var17.getAsJsonObject("metadata").get("model").getAsString());
                        }

                        if (var4 != 0) {
                           break label135;
                        }

                        if (var20) {
                           var20 = true;
                           break label135;
                        }
                     }

                     var20 = false;
                  }

                  boolean var18 = var20;
                  this.Z(
                     new go(
                        x(var17, true),
                        var8.has("CAPE") ? x(var8.getAsJsonObject("CAPE"), false) : "",
                        var18,
                        !var8.has("CAPE"),
                        var5x.get("name").getAsString(),
                        new JsonObject()
                     ),
                     var3,
                     true
                  );
                  return;
               } catch (Exception var15) {
                  this.P = "Import failed: " + var15.getMessage();
                  gw.b("Appearance", "Import stage failed for {}; previous appearance kept: {}", new Object[]{var1, var15.getMessage()});
               } finally {
                  this.q.set(false);
               }
            }
         );
         return;
      }

      this.P = "Please wait before starting another lookup";
   }

   private static String x(JsonObject var0, boolean var1) throws Exception {
      int var10000 = __$h.e;
      String var3 = var0.get("url").getAsString().replace("http://", "https://");
      int var2 = var10000;
      String var5 = var3;
      if (var2 == 0) {
         if (!var3.matches("https://textures\\.minecraft\\.net/texture/[a-fA-F0-9]+")) {
            throw new IllegalArgumentException("Untrusted texture URL");
         }

         var5 = var3;
      }

      byte[] var4 = kr.I(var5, 131072);
      com.larpclient.mw.C(var4, var1);
      return Base64.getEncoder().encodeToString(var4);
   }

   private void c(go var1, long var2) {
      try {
         this.Z(var1, var2, true);
      } catch (Exception var5) {
         this.P = "Appearance failed: " + var5.getMessage();
      }
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   private void Z(go var1, long var2, boolean var4) throws Exception {
      com.mojang.blaze3d.platform.NativeImage var18 = null;
      int var10000 = __$h.e;
      NativeImage var6 = com.larpclient.mw.k(var1.skin(), true);
      int var5 = var10000;
      Object var7 = null;

      try {
         var7 = com.larpclient.mw.k(var1.cape(), false);
      } catch (Exception var10) {
         NativeImage var16 = var6;
         if (var5 == 0) {
            if (var6 == null) {
               throw var10;
            }

            var16 = var6;
         }

         var16.close();
         throw var10;
      }

      label95: {
         Exception var8;
         label89: {
            label82: {
               long var20;
               var10000 = (var20 = var2 - this.b.get()) == 0L ? 0 : (var20 < 0L ? -1 : 1);
               if (var5 == 0) {
                  if (var10000 != 0) {
                     NativeImage var19 = var6;
                     if (var5 == 0) {
                        if (var6 != null) {
                           var6.close();
                        }

                        var19 = (NativeImage)var7;
                     }

                     if (var5 == 0) {
                        if (var19 == null) {
                           return;
                        }

                        var19 = (NativeImage)var7;
                     }

                     var19.close();
                     return;
                  }

                  try {
                     var10000 = (var4 ? 1 : 0);
                  } catch (Exception var12) {
                     var8 = var12;
                     var18 = var6;
                     if (var5 != 0) {
                        break label89;
                     }
                     break label82;
                  }
               }

               try {
                  if (var10000 != 0) {
                     Path var14 = I();
                     Files.createDirectories(var14.getParent());
                     Path var9 = var14.resolveSibling(var14.getFileName() + ".tmp");
                     Files.writeString(var9, var1.json().toString());
                     Files.move(var9, var14, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
                  }
                  break label95;
               } catch (Exception var11) {
                  var8 = var11;
                  var18 = var6;
                  if (var5 != 0) {
                     break label89;
                  }
               }
            }

            if (var18 != null) {
               var6.close();
            }

            var18 = (NativeImage)var7;
         }

         if (var5 == 0) {
            if (var18 == null) {
               throw var8;
            }

            var18 = (NativeImage)var7;
         }

         var18.close();
         throw var8;
      }

      this.c = var1;
      NativeImage var15 = (NativeImage)var7;
      Minecraft.getInstance().execute(() -> {
         int var6x = __$h.e;
         if (var2 != this.b.get()) {
            NativeImage var9x = var6;
            if (var6x == 0) {
               if (var6 != null) {
                  var6.close();
               }

               var9x = var15;
            }

            if (var6x == 0) {
               if (var9x == null) {
                  return;
               }

               var9x = var15;
            }

            var9x.close();
         } else {
            label61: {
               label55: {
                  com.larpclient.k.e();
                  xu var7x = xu.i();
                  xu var10000x = var7x;
                  if (var6x == 0) {
                     if (var7x == null) {
                        break label55;
                     }

                     var10000x = var7x;
                  }

                  if (var10000x.isOperational()) {
                     com.larpclient.k.q = com.larpclient.k.R("own", var1, var6, var15);
                     if (var6x == 0) {
                        break label61;
                     }
                  }
               }

               NativeImage var8x = var6;
               if (var6x == 0) {
                  if (var6 != null) {
                     var6.close();
                  }

                  var8x = var15;
               }

               if (var6x == 0) {
                  if (var8x == null) {
                     break label61;
                  }

                  var8x = var15;
               }

               var8x.close();
            }

            this.P = "Appearance saved";
         }
      });
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
