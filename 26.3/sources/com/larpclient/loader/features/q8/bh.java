package com.larpclient.loader.features.q8;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonParser;
import com.larpclient.rc;
import com.mojang.blaze3d.vertex.PoseStack;
import java.io.BufferedInputStream;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.function.IntBinaryOperator;
import org.joml.Quaternionf;

public record bh(List<bh.x> parts, float scale, bh.a root, bh.a arm, bh.a armFit) {
   private static final int MAGIC = 1263422769;
   private static final int MAX_METADATA = 1048576;
   private static  String[] a;
   private static  String[] b;

   public static int vertexIndex(int var0, int var1) {
      int var2 = __$h.e;
      int var10000 = var0;
      if (var2 == 0) {
         if (var0 >= 0) {
            return var1;
         }

         var10000 = var1;
      }

      if (var2 != 0) {
         return var10000;
      } else {
         return var10000 != 0 ? 4 - var1 : var1;
      }
   }

   private static void apply(PoseStack var0, float[][] var1, float[] var2, int var3, float var4, int var5) {
      int var10000 = __$h.e;
      float var7 = Math.clamp(var4, 0.0F, 1.0F) * (var1.length - 1);
      int var8 = Math.min((int)var7, Math.max(0, var1.length - 2));
      int var6 = var10000;
      float var9 = var7 - var8;
      float[] var10 = var1[var8];
      float[] var11 = var1[Math.min(var8 + 1, var1.length - 1)];
      Quaternionf var12 = new Quaternionf(var10[3], var10[4], var10[5], var10[6]).slerp(new Quaternionf(var11[3], var11[4], var11[5], var11[6]), var9);
      var10000 = var3;
      if (var6 == 0) {
         if (var3 == 2) {
            label35: {
               label52: {
                  float var19 = Math.min(var7, var1.length - 1 - var7);
                  float var23 = var19;
                  if (var6 == 0) {
                     if (!(var19 < 1.0F)) {
                        break label52;
                     }

                     var23 = Math.clamp(var19, 0.0F, 1.0F);
                  }

                  float var20 = var23;
                  float[] var15 = var7 < 1.0F ? var1[0] : var1[var1.length - 1];
                  float var16 = 1.0F - var20 * var20 * (3.0F - 2.0F * var20);
                  Quaternionf var17 = new Quaternionf(var15[3], var15[4], var15[5], var15[6]).invert().mul(new Quaternionf(var2[3], var2[4], var2[5], var2[6]));
                  var12.mul(new Quaternionf().slerp(var17, var16));
                  var0.translate(
                     var5 * (var10[0] + (var11[0] - var10[0]) * var9 + (var2[0] - var15[0]) * var16),
                     var10[1] + (var11[1] - var10[1]) * var9 + (var2[1] - var15[1]) * var16,
                     var10[2] + (var11[2] - var10[2]) * var9 + (var2[2] - var15[2]) * var16
                  );
                  if (var6 == 0) {
                     break label35;
                  }
               }

               var0.translate(
                  var5 * (var10[0] + (var11[0] - var10[0]) * var9), var10[1] + (var11[1] - var10[1]) * var9, var10[2] + (var11[2] - var10[2]) * var9
               );
            }

            rc.q(var0, new Quaternionf(var12.x, var5 * var12.y, var5 * var12.z, var12.w));
            return;
         }

         var10000 = var3;
      }

      float var13;
      label46: {
         label45: {
            var13 = var10000 == 0 ? 1.0F : Math.clamp((1.0F - var4) / 0.08F, 0.0F, 1.0F);
            var10000 = var3;
            if (var6 == 0) {
               if (var3 == 2) {
                  break label45;
               }

               var10000 = var3;
            }

            if (var10000 != 3) {
               break label46;
            }
         }

         var13 *= Math.clamp(var4 / 0.06F, 0.0F, 1.0F);
      }

      var13 = var13 * var13 * (3.0F - 2.0F * var13);
      Quaternionf var14 = new Quaternionf(var2[3], var2[4], var2[5], var2[6]).slerp(var12, var13);
      var0.translate(
         var5 * (var2[0] + (var10[0] + (var11[0] - var10[0]) * var9 - var2[0]) * var13),
         var2[1] + (var10[1] + (var11[1] - var10[1]) * var9 - var2[1]) * var13,
         var2[2] + (var10[2] + (var11[2] - var10[2]) * var9 - var2[2]) * var13
      );
      rc.q(var0, new Quaternionf(var14.x, var5 * var14.y, var5 * var14.z, var14.w));
   }

   private static bh.a motion(JsonObject var0) throws IOException {
      return new bh.a(track(var0, "idle"), track(var0, "equip"), track(var0, "inspect"), track(var0, "attack"));
   }

   public bh shaded(int var1, int var2, IntBinaryOperator var3) {
      int var10000 = __$h.e;
      ArrayList var5 = new ArrayList(this.parts.size());
      int var4 = var10000;

      for (bh.x var7 : this.parts) {
         bh.x var20 = var7;
         if (var4 == 0) {
            if (!var7.tint()) {
               var5.add(var7);
               if (var4 == 0) {
                  continue;
               }
            }

            var20 = var7;
         }

         float[] var8 = var20.vertices();
         var10000 = var8.length;
         byte var10001 = 8;

         float[] var9;
         label51:
         while (true) {
            var9 = new float[var10000 / var10001];
            int var10 = 0;

            while (true) {
               if (var10 >= var9.length) {
                  break label51;
               }

               var10000 = var10;
               var10001 = 8;
               if (var4 != 0) {
                  break;
               }

               int var11 = var10 * 8;
               int var12 = var3.applyAsInt(Math.clamp((int)(var8[var11 + 3] * var1), 0, var1 - 1), Math.clamp((int)(var8[var11 + 4] * var2), 0, var2 - 1));
               var9[var10] = 0.2126F * (var12 >>> 16 & 0xFF) + 0.7152F * (var12 >>> 8 & 0xFF) + 0.0722F * (var12 & 0xFF);
               var10++;
               if (var4 != 0) {
                  break label51;
               }
            }
         }

         float[] var17 = (float[])var9.clone();
         Arrays.sort(var17);
         float var22 = 1.0F;
         float var23 = var17[(int)((var17.length - 1) * 0.95)];

         label41:
         while (true) {
            float var18 = Math.max(var22, var23);
            int[] var19 = new int[var9.length];
            int var13 = 0;

            while (var13 < var19.length) {
               float var14 = Math.abs(var8[var13 * 8 + 7]);
               var22 = 0.58F + 0.42F * var14 * var14 * var14;
               var23 = 0.84F;
               if (var4 != 0) {
                  continue label41;
               }

               float var15 = var22 * (0.84F + 0.16F * Math.clamp(var9[var13] / var18, 0.0F, 1.0F));
               int var16 = Math.clamp(Math.round(255.0F * var15), 0, 255);
               var19[var13] = 0xFF000000 | var16 << 16 | var16 << 8 | var16;
               var13++;
               if (var4 != 0) {
                  break;
               }
            }

            var5.add(
               new bh.x(
                  var7.name(), var7.x(), var7.y(), var7.z(), var8, var7.finishUv(), var7.finishWave(), var19, true, var7.equip(), var7.inspect(), var7.attack()
               )
            );
            if (var4 != 0) {
               return new bh(List.copyOf(var5), this.scale, this.root, this.arm, this.armFit);
            }
            break;
         }
      }

      return new bh(List.copyOf(var5), this.scale, this.root, this.arm, this.armFit);
   }

   private static float[] finishUv(float[] var0) {
      float[] var10 = null;
      float var2 = Float.POSITIVE_INFINITY;
      float var3 = Float.NEGATIVE_INFINITY;
      float var4 = Float.POSITIVE_INFINITY;
      float var5 = Float.NEGATIVE_INFINITY;
      int var1 = __$h.e;
      byte var6 = 0;

      float var10000;
      float var10001;
      while (true) {
         if (var6 < var0.length) {
            var2 = Math.min(var2, var0[var6]);
            var3 = Math.max(var3, var0[var6]);
            var4 = Math.min(var4, var0[var6 + 1]);
            var10000 = var5;
            var10001 = var0[var6 + 1];
            if (var1 != 0) {
               break;
            }

            var5 = Math.max(var5, var10001);
            var6 += 8;
            if (var1 == 0) {
               continue;
            }
         }

         var10000 = 1.0E-4F;
         var10001 = Math.max(var3 - var2, var5 - var4);
         break;
      }

      float var9 = Math.max(var10000, var10001);
      float[] var7 = new float[var0.length / 4];
      byte var8 = 0;

      while (true) {
         if (var8 < var0.length) {
            var10 = var7;
            if (var1 != 0) {
               break;
            }

            var7[var8 / 4] = (var0[var8] - var2) / var9;
            var7[var8 / 4 + 1] = (var0[var8 + 1] - var4) / var9;
            var8 += 8;
            if (var1 == 0) {
               continue;
            }
         }

         var10 = var7;
         break;
      }

      return var10;
   }

   private static float[] finishWave(float[] var0) {
      float[] var2 = new float[var0.length * 2];
      byte var3 = 0;
      int var1 = __$h.e;

      float[] var10000;
      while (true) {
         if (var3 < var0.length) {
            float var4 = var0[var3];
            float var5 = var0[var3 + 1];
            float var6 = var5 * 7.0F;
            float var7 = var5 * 23.0F + var4 * 11.0F;
            var2[var3 * 2] = (float)Math.sin(var6);
            var10000 = var2;
            if (var1 != 0) {
               break;
            }

            var2[var3 * 2 + 1] = (float)Math.cos(var6);
            var2[var3 * 2 + 2] = (float)Math.sin(var7);
            var2[var3 * 2 + 3] = (float)Math.cos(var7);
            var3 += 2;
            if (var1 == 0) {
               continue;
            }
         }

         var10000 = var2;
         break;
      }

      return var10000;
   }

   private static float[][] track(JsonObject var0, String var1) throws IOException {
      float[][] var12 = null;
      int var10000 = __$h.e;
      JsonArray var3 = var0.getAsJsonArray(var1);
      int var2 = var10000;
      var10000 = var3.size();
      int var10001 = (var1.equals("idle") ? 1 : 0);
      if (var2 == 0) {
         var10001 = var10001 != 0 ? 1 : 2;
      }

      if (var10000 >= var10001) {
         var10000 = var3.size();
         if (var2 == 0) {
            if (var10000 > 600) {
               throw new IOException("Invalid track length");
            }

            var10000 = var3.size();
         }

         float[][] var4 = new float[var10000][7];
         int var5 = 0;

         while (var5 < var4.length) {
            JsonArray var6 = var3.get(var5).getAsJsonArray();
            var10000 = var6.size();
            if (var2 == 0) {
               if (var10000 != 7) {
                  throw new IOException("Invalid transform");
               }

               var10000 = 0;
            }

            int var7 = var10000;

            while (true) {
               if (var7 < 7) {
                  var12 = var4;
                  var10001 = var5;
                  if (var2 != 0) {
                     break;
                  }

                  var4[var5][var7] = var6.get(var7).getAsFloat();
                  float[] var13 = var4[var5];
                  var10001 = var7;
                  if (var2 == 0) {
                     if (!Float.isFinite(var13[var7])) {
                        throw new IOException("Invalid transform value");
                     }

                     var13 = var4[var5];
                     var10001 = var7;
                  }

                  if (Math.abs(var13[var10001]) > 4.0F) {
                     throw new IOException("Invalid transform value");
                  }

                  var7++;
                  if (var2 == 0) {
                     continue;
                  }
               }

               var12 = var4;
               var10001 = var5;
               break;
            }

            float[] var8 = var12[var10001];
            if (var2 == 0) {
               if (Math.abs(var8[3] * var8[3] + var8[4] * var8[4] + var8[5] * var8[5] + var8[6] * var8[6] - 1.0F) > 0.001) {
                  throw new IOException("Invalid rotation");
               }

               var5++;
            }

            if (var2 != 0) {
               break;
            }
         }

         return var4;
      } else {
         throw new IOException("Invalid track length");
      }
   }

   public static bh read(InputStream var0) throws IOException {
      float var32 = 0;
      int var31 = 0;
      int var34 = 0;
      HashSet var35 = null;
      HashSet var36 = null;
      int var1 = __$h.e;
      if (var0 == null) {
         throw new IOException("Missing knife mesh");
      }

      try (DataInputStream var2 = new DataInputStream(new BufferedInputStream(var0))) {
         JsonObject var5;
         ArrayList var7;
         label287: {
            DataInputStream var10000 = var2;
            if (var1 == 0) {
               if (var2.readInt() != 1263422769) {
                  throw new IOException("Invalid knife mesh header");
               }

               var10000 = var2;
            }

            int var3 = var10000.readInt();
            int var26 = var3;
            if (var1 == 0) {
               if (var3 < 2) {
                  throw new IOException("Invalid knife metadata length");
               }

               var26 = var3;
            }

            if (var26 <= 1048576) {
               byte[] var4 = var2.readNBytes(var3);
               if (var4.length != var3) {
                  throw new EOFException("Truncated knife metadata");
               }

               int var6;
               label138: {
                  var5 = JsonParser.parseString(new String(var4, StandardCharsets.UTF_8)).getAsJsonObject();
                  var6 = var5.get("version").getAsInt();
                  int var27 = var6;
                  if (var1 == 0) {
                     if (var6 == 3) {
                        break label138;
                     }

                     var27 = var6;
                  }

                  if (var27 != 4) {
                     throw new IOException("Unsupported mesh version");
                  }
               }

               var7 = new ArrayList();
               HashSet var8 = new HashSet();
               Iterator var9 = var5.getAsJsonArray("parts").iterator();

               label201: {
                  while (true) {
                     if (var9.hasNext()) {
                        JsonElement var10 = (JsonElement)var9.next();
                        JsonObject var11 = var10.getAsJsonObject();
                        if (var1 != 0) {
                           break;
                        }

                        String var12 = var11.get("name").getAsString();
                        boolean var28 = (var6 == 4
                              ? Set.of("body", "case", "swivel")
                              : Set.of("body", "safe", "blade", "bite", "latch"))
                           .contains(var12);
                        if (var1 == 0) {
                           if (!var28) {
                              throw new IOException("Invalid or duplicate knife part: " + var12);
                           }

                           var28 = var8.add(var12);
                        }

                        if (!var28) {
                           throw new IOException("Invalid or duplicate knife part: " + var12);
                        }

                        JsonArray var13 = var11.getAsJsonArray("pivot");
                        Object var29 = var13;
                        if (var1 == 0) {
                           if (var13.size() != 3) {
                              throw new IOException("Invalid pivot");
                           }

                           var29 = var11.get("vertices");
                        }

                        int var14;
                        label258: {
                           var14 = var29.getAsInt();
                           int var30 = var14;
                           if (var1 == 0) {
                              if (var14 <= 0) {
                                 throw new IOException("Invalid quad count");
                              }

                              var31 = var14;
                              if (var1 != 0) {
                                 break label258;
                              }

                              var30 = var14 % 32;
                           }

                           if (var30 != 0) {
                              throw new IOException("Invalid quad count");
                           }

                           var31 = var14;
                        }

                        if (var1 == 0) {
                           if (var31 > 2000000) {
                              throw new IOException("Invalid quad count");
                           }

                           var31 = var14;
                        }

                        float[] var15 = new float[var31];
                        int var16 = 0;

                        label174: {
                           while (true) {
                              if (var16 < var15.length) {
                                 var15[var16] = var2.readFloat();
                                 var32 = var15[var16];
                                 if (var1 != 0) {
                                    break label174;
                                 }

                                 if (var1 == 0) {
                                    if (!Float.isFinite(var32)) {
                                       break;
                                    }

                                    var32 = Math.abs(var15[var16]);
                                 }

                                 if (var32 > 4.0F) {
                                    break;
                                 }

                                 var16++;
                                 if (var1 == 0) {
                                    continue;
                                 }
                              }

                              var32 = var13.get(0).getAsFloat();
                              break label174;
                           }

                           throw new IOException("Invalid vertex");
                        }

                        float var25 = var32;
                        float var17 = var13.get(1).getAsFloat();
                        float var18 = var13.get(2).getAsFloat();
                        float var33 = var25 + var17;
                        if (var1 == 0) {
                           if (!Float.isFinite(var33 + var18)) {
                              throw new IOException("Invalid pivot coordinate");
                           }

                           var33 = Math.max(Math.abs(var25), Math.max(Math.abs(var17), Math.abs(var18)));
                        }

                        if (var33 > 2.0F) {
                           throw new IOException("Invalid pivot coordinate");
                        }

                        float[] var19 = finishUv(var15);
                        var7.add(
                           new bh.x(
                              var12,
                              var25,
                              var17,
                              var18,
                              var15,
                              var19,
                              finishWave(var19),
                              white(var15.length / 8),
                              var11.get("tint").getAsBoolean(),
                              track(var11, "equip"),
                              track(var11, "inspect"),
                              track(var11, "attack")
                           )
                        );
                        if (var1 == 0) {
                           continue;
                        }
                     }

                     var34 = var2.read();
                     if (var1 != 0) {
                        break label201;
                     }

                     if (var34 != -1) {
                        throw new IOException("Unexpected knife mesh trailer");
                     }
                     break;
                  }

                  var34 = var6;
               }

               String var10001;
               String var10002;
               label261: {
                  if (var1 == 0) {
                     if (var34 == 4) {
                        label263: {
                           var36 = var8;
                           Set var38 = Set.of("body", "case");
                           if (var1 == 0) {
                              if (var8.equals(var38)) {
                                 break label287;
                              }

                              var36 = var8;
                              if (var1 != 0) {
                                 break label263;
                              }

                              var38 = Set.of("body", "swivel");
                           }

                           if (var36.equals(var38)) {
                              break label287;
                           }

                           var36 = var8;
                        }

                        if (var36.equals(Set.of("body"))) {
                           throw new IOException("Incomplete knife assembly");
                        }

                        throw new IOException("Incomplete knife assembly");
                     }

                     var35 = var8;
                     var10001 = "body";
                     var10002 = "blade";
                     if (var1 != 0) {
                        break label261;
                     }

                     var34 = (var8.equals(Set.of(var10001, var10002)) ? 1 : 0);
                  }

                  if (var34 != 0) {
                     break label287;
                  }

                  var35 = var8;
                  var10001 = "safe";
                  var10002 = "blade";
               }

               if (var35.equals(Set.of(var10001, var10002, "bite", "latch"))) {
                  break label287;
               }

               throw new IOException("Incomplete knife assembly");
            }

            throw new IOException("Invalid knife metadata length");
         }

         float var23 = var5.get("scale").getAsFloat();
         float var37 = var23;
         if (var1 == 0) {
            if (!Float.isFinite(var23)) {
               throw new IOException("Invalid source scale");
            }

            var37 = var23;
         }

         if (var1 == 0) {
            if (var37 < 0.1F) {
               throw new IOException("Invalid source scale");
            }

            var37 = var23;
         }

         if (!(var37 > 2.0F)) {
            return new bh(
               List.copyOf(var7),
               var23,
               motion(var5.getAsJsonObject("root")),
               motion(var5.getAsJsonObject("arm")),
               var5.has("arm_fit") ? fit(var5.getAsJsonObject("arm_fit")) : null
            );
         } else {
            throw new IOException("Invalid source scale");
         }
      } catch (JsonParseException | IllegalArgumentException | IllegalStateException | UnsupportedOperationException | NullPointerException var22) {
         throw new IOException("Malformed knife mesh", var22);
      }
   }

   public bh sharing(bh var1, String var2) throws IOException {
      int var3 = __$h.e;
      Object var10000 = var1;
      if (var3 == 0) {
         if (var1 == null) {
            throw new IOException("Missing owner of shared knife part " + var2);
         }

         var10000 = var1.parts()
            .stream()
            .filter(var1x -> var1x.name().equals(var2))
            .findFirst()
            .orElseThrow(() -> new IOException("Missing shared knife part " + var2));
      }

      bh.x var4 = (bh.x)var10000;
      if (this.parts.stream().anyMatch(var1x -> var1x.name().equals(var2))) {
         throw new IOException("Duplicate shared knife part " + var2);
      }

      ArrayList var5 = new ArrayList<>(this.parts);
      var5.add(var4);
      return new bh(List.copyOf(var5), this.scale, this.root, this.arm, this.armFit);
   }

   private static int[] white(int var0) {
      int[] var1 = new int[var0];
      Arrays.fill(var1, -1);
      return var1;
   }

   private static bh.a fit(JsonObject var0) throws IOException {
      float[] var12 = null;
      bh.a var2 = motion(var0);
      int var10000 = __$h.e;
      float[][][] var3 = new float[][][]{var2.idle(), var2.equip(), var2.inspect(), var2.attack()};
      int var4 = var3.length;
      int var1 = var10000;
      int var5 = 0;

      while (var5 < var4) {
         float[][] var6 = var3[var5];

         label60: {
            for (float[] var10 : var6) {
               if (var1 != 0) {
                  break label60;
               }

               label71: {
                  float var11 = var10[0] * var10[0];
                  float var10001 = var10[1] * var10[1];
                  if (var1 == 0) {
                     if (var11 + var10001 + var10[2] * var10[2] > 0.0484F) {
                        throw new IOException("Invalid native arm clearance offset");
                     }

                     var12 = var10;
                     if (var1 != 0) {
                        break label71;
                     }

                     var11 = var10[3];
                     var10001 = 0.0F;
                  }

                  if (var11 != var10001) {
                     throw new IOException("Invalid native arm clearance offset");
                  }

                  var12 = var10;
               }

               if (var1 == 0) {
                  if (var12[4] != 0.0F) {
                     throw new IOException("Invalid native arm clearance offset");
                  }

                  var12 = var10;
               }

               byte var13 = 5;
               if (var1 == 0) {
                  if (var12[5] != 0.0F) {
                     throw new IOException("Invalid native arm clearance offset");
                  }

                  var12 = var10;
                  var13 = 6;
               }

               if (var12[var13] != 1.0F) {
                  throw new IOException("Invalid native arm clearance offset");
               }

               if (var1 != 0) {
                  break;
               }
            }

            var5++;
         }

         if (var1 != 0) {
            break;
         }
      }

      return var2;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   public record a(float[][] idle, float[][] equip, float[][] inspect, float[][] attack) {
      public void transform(PoseStack var1, int var2, float var3, int var4) {
         float[][] var5 = switch (var2) {
            case 1 -> this.equip;
            case 2 -> this.inspect;
            case 3 -> this.attack;
            default -> this.idle;
         };
         bh.apply(var1, var5, this.idle[0], var2, var3, var4);
      }

      public void translate(PoseStack var1, int var2, float var3, int var4) {
         float[][] var5 = switch (var2) {
            case 1 -> this.equip;
            case 2 -> this.inspect;
            case 3 -> this.attack;
            default -> this.idle;
         };
         float var6 = Math.clamp(var3, 0.0F, 1.0F) * (var5.length - 1);
         int var7 = (int)var6;
         float var8 = var6 - var7;
         float[] var9 = var5[var7];
         float[] var10 = var5[Math.min(var7 + 1, var5.length - 1)];
         var1.translate(var4 * (var9[0] + (var10[0] - var9[0]) * var8), var9[1] + (var10[1] - var9[1]) * var8, var9[2] + (var10[2] - var9[2]) * var8);
      }
   }

   public record x(
      String name,
      float x,
      float y,
      float z,
      float[] vertices,
      float[] finishUv,
      float[] finishWave,
      int[] finishColor,
      boolean tint,
      float[][] equip,
      float[][] inspect,
      float[][] attack
   ) {
      public void transform(PoseStack var1, int var2, float var3, int var4) {
         int var5 = __$h.e;
         int var10000 = var2;
         if (var5 == 0) {
            if (var2 == 0) {
               return;
            }

            var10000 = var2;
         }
         float[][] var6 = switch (var10000) {
            case 1 -> this.equip;
            case 2 -> this.inspect;
            default -> this.attack;
         };
         bh.apply(var1, var6, new float[]{0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.0F}, var2, var3, var4);
      }
   }
}
