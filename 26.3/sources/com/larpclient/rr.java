package com.larpclient;

import com.larpclient.module.Module;
import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;

public final class rr {
   public static final int U = 1280331057;
   public static final int K = 262144;
   public static final int F = 16384;
   public static final int a = 16384;
   private static final int u = 4;
   private static final int f = 8;
   private static final int W = 32;
   private static final float z = 8.0F;
   private static  float Q;
   private static  float[] q;
   private static  String[] b;
   private static  String[] c;

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static rr.p b(InputStream var0) throws IOException {
      java.util.zip.Inflater var29 = null;
      int var30 = 0;
      int var31 = 0;
      int var33 = 0;
      boolean var1 = k9.p;
      DataInputStream var10000 = var0;
      if (!var1) {
         if (var0 == null) {
            throw new IOException("Prop mesh missing");
         }

         var10000 = var0;
      }

      byte[] var2 = var10000.readNBytes(262145);
      int var26 = var2.length;
      if (!var1) {
         if (var26 > 262144) {
            throw new IOException("Invalid prop mesh size");
         }

         var26 = var2.length;
      }

      if (var26 >= 8) {
         DataInputStream var3 = new DataInputStream(new ByteArrayInputStream(var2, 0, 8));
         var10000 = var3;
         if (!var1) {
            if (var3.readInt() != 1280331057) {
               throw new IOException("Invalid prop mesh header");
            }

            var10000 = var3;
         }

         int var4 = var10000.readInt();
         int var28 = var4;
         if (!var1) {
            if (var4 < 1) {
               throw new IOException("Invalid prop mesh data size");
            }

            var28 = var4;
         }

         if (!var1) {
            if (var28 > 1048576) {
               throw new IOException("Invalid prop mesh data size");
            }

            var28 = var4;
         }

         byte[] var5 = new byte[var28];
         Inflater var6 = new Inflater();
         boolean var17 = false /* VF: Semaphore variable */;

         label362: {
            try {
               var17 = true;
               var6.setInput(var2, 8, var2.length - 8);
               int var7 = 0;

               label389: {
                  label390: {
                     label391: {
                        while (true) {
                           if (var7 < var4) {
                              var29 = var6;
                              if (var1) {
                                 break label391;
                              }

                              var30 = (var6.finished() ? 1 : 0);
                              if (var1) {
                                 break;
                              }

                              label349:
                              if (var30 == 0) {
                                 int var8 = var6.inflate(var5, var7, var4 - var7);
                                 if (!var1) {
                                    label345: {
                                       if (var8 == 0) {
                                          var30 = (var6.needsInput() ? 1 : 0);
                                          if (var1) {
                                             break;
                                          }

                                          if (var30 != 0) {
                                             break label349;
                                          }

                                          var31 = (var6.needsDictionary() ? 1 : 0);
                                          if (var1) {
                                             break label345;
                                          }

                                          if (var31 != 0) {
                                             break label349;
                                          }
                                       }

                                       var31 = var7 + var8;
                                    }

                                    var7 = var31;
                                 }

                                 if (!var1) {
                                    continue;
                                 }

                                 Module.Z = !Module.Z;
                              }
                           }

                           var30 = var7;
                           break;
                        }

                        if (var1) {
                           break label390;
                        }

                        if (var30 != var4) {
                           throw new IOException("Prop mesh data is truncated or has trailing data");
                        }

                        var29 = var6;
                     }

                     if (var1) {
                        break label389;
                     }

                     var30 = (var29.finished() ? 1 : 0);
                  }

                  if (var30 == 0) {
                     throw new IOException("Prop mesh data is truncated or has trailing data");
                  }

                  var29 = var6;
               }

               if (var1) {
                  var17 = false;
                  break label362;
               }

               if (var29.getRemaining() != 0) {
                  throw new IOException("Prop mesh data is truncated or has trailing data");
               }

               var17 = false;
            } catch (DataFormatException var18) {
               throw new IOException("Prop mesh data is corrupt", var18);
            } finally {
               if (var17) {
                  var6.end();
               }
            }

            var29 = var6;
         }

         var29.end();
         DataInputStream var20 = new DataInputStream(new ByteArrayInputStream(var5));
         int var21 = var20.readUnsignedByte();
         int var32 = var21;
         if (!var1) {
            if (var21 < 1) {
               throw new IOException("Invalid prop material count");
            }

            var32 = var21;
         }

         if (!var1) {
            if (var32 > 32) {
               throw new IOException("Invalid prop material count");
            }

            var32 = var21;
         }

         rr.c[] var9 = new rr.c[var32];
         int var10 = 0;

         while (true) {
            if (var10 < var21) {
               var33 = var20.readUnsignedByte();
               if (var1) {
                  break;
               }

               int var11 = var33;
               int var34 = var11;
               if (!var1) {
                  if (var11 > 3) {
                     throw new IOException("Invalid prop material");
                  }

                  var34 = var20.readUnsignedByte();
               }

               if (var34 != 0) {
                  throw new IOException("Invalid prop material");
               }

               var9[var10] = new rr.c(var11, S(var20.readFloat()), S(var20.readFloat()), S(var20.readFloat()), S(var20.readFloat()));
               var10++;
               if (!var1) {
                  continue;
               }
            }

            var10 = var20.readUnsignedByte();
            var33 = var10;
            break;
         }

         if (!var1) {
            if (var33 < 1) {
               throw new IOException("Invalid prop part count");
            }

            var33 = var10;
         }

         if (var33 <= 4) {
            ArrayList var22 = new ArrayList();
            int var12 = 0;
            int var13 = 0;

            while (true) {
               if (var13 < var10) {
                  var10000 = var20;
                  if (var1) {
                     break;
                  }

                  rr.t var14 = R(var20, var9);
                  if (!var1) {
                     var12 += var14.triangles();
                     if (var12 > 16384) {
                        throw new IOException("Prop mesh exceeds its triangle budget");
                     }

                     var22.add(var14);
                     var13++;
                  }

                  if (!var1) {
                     continue;
                  }
               }

               var10000 = var20;
               break;
            }

            if (var10000.read() != -1) {
               throw new IOException("Unexpected prop mesh trailer");
            } else {
               return new rr.p(List.copyOf(var22));
            }
         } else {
            throw new IOException("Invalid prop part count");
         }
      } else {
         throw new IOException("Invalid prop mesh size");
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   private static rr.t R(DataInputStream var0, rr.c[] var1) throws IOException {
      float var31 = 0;
      int[] var36 = null;
      int[] var37 = null;
      float[] var40 = null;
      int var10000 = (k9.p ? 1 : 0);
      int var3 = var0.readUnsignedByte();
      boolean var2 = (boolean)(var10000 != 0);
      var10000 = var3;
      if (!var2) {
         if (var3 > 1) {
            throw new IOException("Invalid prop part flags");
         }

         var10000 = var3;
      }

      if (!var2) {
         var10000 = var10000 == 1 ? 1 : 0;
      }

      int var4 = var10000;
      float[] var5 = new float[3];
      float[] var6 = new float[3];
      int var7 = 0;

      label344: {
         label345: {
            label336:
            while (true) {
               if (var7 < 3) {
                  float var10002 = A(var0.readFloat());
                  if (!var2) {
                     var5[var7] = var10002;
                     var7++;
                     if (!var2) {
                        continue;
                     }

                     var7 = 0;
                  } else {
                     var5[var7] = var10002;
                     if (!var2) {
                        var31 = var6[var7];
                        if (var2) {
                           break;
                        }

                        if (var31 < 0.0F) {
                           throw new IOException("Invalid prop part bounds");
                        }

                        var7++;
                     }

                     if (var2) {
                        if (var2) {
                           if (var4 < 3) {
                              throw new IOException("Invalid prop vertex count");
                           }

                           var10000 = var7;
                           break label344;
                        }

                        if (var4 == 0) {
                           var10000 = var0.readUnsignedShort();
                           if (var2) {
                              break label344;
                           }

                           var7 = var10000;
                           var10000 = var7;
                           break label345;
                        }

                        var31 = var5[0];
                        break;
                     }
                  }
               } else {
                  var7 = 0;
               }

               while (var7 < 3) {
                  var6[var7] = A(var0.readFloat()) - var5[var7];
                  if (!var2) {
                     var31 = var6[var7];
                     if (var2) {
                        break label336;
                     }

                     if (var31 < 0.0F) {
                        throw new IOException("Invalid prop part bounds");
                     }

                     var7++;
                  }

                  if (var2) {
                     if (var2) {
                        if (var4 < 3) {
                           throw new IOException("Invalid prop vertex count");
                        }

                        var10000 = var7;
                        break label344;
                     }

                     if (var4 == 0) {
                        var10000 = var0.readUnsignedShort();
                        if (var2) {
                           break label344;
                        }

                        var7 = var10000;
                        var10000 = var7;
                        break label345;
                     }

                     var31 = var5[0];
                     break label336;
                  }
               }

               if (var2) {
                  if (var4 < 3) {
                     throw new IOException("Invalid prop vertex count");
                  }

                  var10000 = var7;
                  break label344;
               }

               if (var4 == 0) {
                  var10000 = var0.readUnsignedShort();
                  if (var2) {
                     break label344;
                  }

                  var7 = var10000;
                  var10000 = var7;
                  break label345;
               }

               var31 = var5[0];
               break;
            }

            float var41;
            var10000 = (var41 = var31 - 0.0F) == 0.0F ? 0 : (var41 < 0.0F ? -1 : 1);
            if (!var2) {
               if (var10000 != 0) {
                  throw new IOException("A mirrored prop part must start at x = 0");
               }

               var10000 = var0.readUnsignedShort();
               if (var2) {
                  break label344;
               }

               var7 = var10000;
               var10000 = var7;
            }
         }

         if (var10000 < 3) {
            throw new IOException("Invalid prop vertex count");
         }

         var10000 = var7;
      }

      if (!var2) {
         if (var10000 > 16384) {
            throw new IOException("Invalid prop vertex count");
         }

         var10000 = 3;
      }

      int[][] var8 = new int[var10000][var7];
      int var9 = 0;

      while (true) {
         if (var9 < 3) {
            var10000 = 0;
            if (var2) {
               break;
            }

            int var10 = 0;
            int var11 = 0;

            label242: {
               while (var11 < var7) {
                  var8[var9][var11] = var10 = var10 + var0.readShort() & 65535;
                  if (var2) {
                     break label242;
                  }

                  var11++;
                  if (var2) {
                     break;
                  }
               }

               var9++;
            }

            if (!var2) {
               continue;
            }
         }

         var10000 = var7 * 3;
         break;
      }

      float[] var21 = new float[var10000];
      int var22 = 0;

      label355: {
         while (true) {
            if (var22 < var7) {
               if (var2) {
                  break;
               }

               int var23 = 0;

               label220: {
                  while (var23 < 3) {
                     var21[var22 * 3 + var23] = var5[var23] + var8[var23][var22] / 65535.0F * var6[var23];
                     if (var2) {
                        break label220;
                     }

                     var23++;
                     if (var2) {
                        break;
                     }
                  }

                  var22++;
               }

               if (!var2) {
                  continue;
               }
            }

            var10000 = var0.readUnsignedShort();
            if (var2) {
               break label355;
            }

            var22 = var10000;
            break;
         }

         if (var22 < 1) {
            throw new IOException("Invalid prop triangle count");
         }

         var10000 = var22;
      }

      if (!var2) {
         if (var10000 > 16384) {
            throw new IOException("Invalid prop triangle count");
         }

         var10000 = var22 * 3;
      }

      int[] var24 = new int[var10000];
      int var12 = 0;
      int var13 = 0;

      while (true) {
         if (var13 < var22) {
            int var14 = var12 + var0.readShort();
            int var15 = var14 + var0.readShort();
            int var16 = var14 + var0.readShort();
            var36 = new int[]{var14, var15, var16};
            if (var2) {
               break;
            }

            int[] var17 = var36;
            int var18 = var17.length;
            int var19 = 0;

            int var10001;
            label188: {
               while (var19 < var18) {
                  var37 = var17;
                  var10001 = var19;
                  if (var2) {
                     break label188;
                  }

                  int var20 = var17[var19];
                  var10000 = var20;
                  if (!var2) {
                     if (var20 < 0) {
                        throw new IOException("Prop triangle index out of range");
                     }

                     var10000 = var20;
                  }

                  if (var10000 >= var7) {
                     throw new IOException("Prop triangle index out of range");
                  }

                  var19++;
                  if (var2) {
                     break;
                  }
               }

               var24[var13 * 3] = var14;
               var24[var13 * 3 + 1] = var15;
               var37 = var24;
               var10001 = var13 * 3 + 2;
            }

            var37[var10001] = var16;
            var12 = var14;
            var13++;
            if (!var2) {
               continue;
            }
         }

         var36 = new int[var22];
         break;
      }

      int[] var25 = var36;
      int var26 = 0;

      while (true) {
         if (var26 < var22) {
            var25[var26] = var0.readUnsignedByte();
            if (!var2) {
               if (var2) {
                  break;
               }

               if (var25[var26] >= var1.length) {
                  throw new IOException("Prop triangle material out of range");
               }

               var26++;
            }

            if (!var2) {
               continue;
            }
         }

         var26 = var0.readUnsignedByte();
         break;
      }

      var10000 = var26;
      if (!var2) {
         if (var26 < 1) {
            throw new IOException("Invalid prop instance count");
         }

         var10000 = var26;
      }

      if (!var2) {
         if (var10000 > 8) {
            throw new IOException("Invalid prop instance count");
         }

         var10000 = var26;
      }

      float[][] var27 = new float[var10000][4];
      int var28 = 0;

      while (var28 < var26) {
         int var29 = 0;

         label140: {
            while (true) {
               if (var29 < 3) {
                  var40 = var27[var28];
                  if (var2) {
                     break;
                  }

                  var40[var29] = A(var0.readFloat());
                  var29++;
                  if (!var2) {
                     continue;
                  }
               }

               var29 = var0.readUnsignedByte();
               if (var2) {
                  break label140;
               }

               if (var29 > 1) {
                  throw new IOException("Invalid prop instance flags");
               }

               var40 = var27[var28];
               break;
            }

            var40[3] = var29;
            var28++;
         }

         if (var2) {
            break;
         }
      }

      return F(var21, var24, var25, var1, (boolean)(var4 != 0), var27);
   }

   private static rr.t F(float[] var0, int[] var1, int[] var2, rr.c[] var3, boolean var4, float[][] var5) throws IOException {
      int var7 = var0.length / 3;
      boolean var6 = k9.p;
      int var8 = var2.length;
      int var10000 = (var4 ? 1 : 0);
      if (!var6) {
         var10000 = (var4 ? 1 : 0) != 0 ? 2 : 1;
      }

      byte var9 = (byte)var10000;
      int var10 = var5.length * var9 * var8 * 3;
      float[] var11 = new float[var10 * 5];
      int[] var12 = new int[var10];
      int var13 = 0;
      int var14 = 0;

      label176:
      while (true) {
         var10000 = var14;

         label173:
         while (var10000 < var5.length) {
            int var15 = 0;

            while (var15 < var9) {
               var10000 = var15;
               if (var6) {
                  continue label173;
               }

               if (!var6) {
                  var10000 = var15 == 1 ? 1 : 0;
               }

               float var39;
               int var10001 = (var39 = var5[var14][3] - 1.0F) == 0.0F ? 0 : (var39 < 0.0F ? -1 : 1);
               if (!var6) {
                  var10001 = var10001 == 0 ? 1 : 0;
               }

               boolean var16 = var10000 != var10001;
               float var17 = var16 ? -1.0F : 1.0F;
               int var18 = 0;

               label165: {
                  while (var18 < var8) {
                     rr.c var19 = var3[var2[var18]];
                     if (var6) {
                        break label165;
                     }

                     int var20 = 0;

                     while (true) {
                        if (var20 < 3) {
                           if (var6) {
                              break;
                           }

                           var10001 = var18;
                           int var10002 = 3;
                           if (!var6) {
                              var10001 = var18 * 3;
                              var10002 = var16 ? (3 - var20) % 3 : var20;
                           }

                           int var21 = var1[var10001 + var10002];
                           float var22 = var0[var21 * 3];
                           float var23 = var0[var21 * 3 + 1];
                           float var24 = var0[var21 * 3 + 2];
                           int var25 = var13 * 5;
                           var11[var25] = var22 * var17 + var5[var14][0];
                           var11[var25 + 1] = var23 + var5[var14][1];
                           var11[var25 + 2] = var24 + var5[var14][2];

                           float var26 = switch (var19.kind) {
                              case 1 -> var24;
                              case 2 -> var24;
                              case 3 -> var22;
                              default -> 0.0F;
                           };

                           float var27 = switch (var19.kind) {
                              case 1 -> var23;
                              case 2 -> var22;
                              case 3 -> var23;
                              default -> 0.0F;
                           };
                           float var28 = var19.a * var26 + var19.b;
                           float var29 = var19.c * var27 + var19.d;
                           float var34 = var28;
                           if (!var6) {
                              if (!(var28 >= -1.0E-4F)) {
                                 throw new IOException("Prop texture coordinate outside the atlas");
                              }

                              var34 = var28;
                           }

                           label184: {
                              float var37 = 1.0001F;
                              if (!var6) {
                                 if (!(var34 <= 1.0001F)) {
                                    throw new IOException("Prop texture coordinate outside the atlas");
                                 }

                                 var34 = var29;
                                 if (var6) {
                                    break label184;
                                 }

                                 var37 = -1.0E-4F;
                              }

                              if (!(var34 >= var37)) {
                                 throw new IOException("Prop texture coordinate outside the atlas");
                              }

                              var34 = var29;
                           }

                           float var40;
                           var10000 = (var40 = var34 - 1.0001F) == 0.0F ? 0 : (var40 < 0.0F ? -1 : 1);
                           if (!var6) {
                              if (var10000 > 0) {
                                 throw new IOException("Prop texture coordinate outside the atlas");
                              }

                              var11[var25 + 3] = Math.clamp(var28, 0.0F, 1.0F);
                              var11[var25 + 4] = Math.clamp(var29, 0.0F, 1.0F);
                              var10000 = var15;
                           }

                           label129: {
                              label186: {
                                 if (!var6) {
                                    if (var10000 != 1) {
                                       break label186;
                                    }

                                    float var41;
                                    var10000 = (var41 = var22 - 0.0F) == 0.0F ? 0 : (var41 < 0.0F ? -1 : 1);
                                 }

                                 if (var6) {
                                    break label129;
                                 }

                                 if (var10000 == 0) {
                                    var10000 = 1;
                                    break label129;
                                 }
                              }

                              var10000 = 0;
                           }

                           int var30 = var10000;
                           var10002 = var14;
                           byte var10003 = var9;
                           if (!var6) {
                              var10002 = var14 * var9;
                              var10003 = (byte)(var30 != 0 ? 0 : var15);
                           }

                           var12[var13] = (var10002 + var10003) * var7 + var21;
                           var13++;
                           var20++;
                           if (!var6) {
                              continue;
                           }
                        }

                        var18++;
                        break;
                     }

                     if (var6) {
                        break;
                     }
                  }

                  var15++;
               }

               if (var6) {
                  break;
               }
            }

            var14++;
            if (!var6) {
               continue label176;
            }
            break;
         }

         return new rr.t(var11, m(var11, var12));
      }
   }

   private static int[] m(float[] var0, int[] var1) {
      int var3 = var1.length / 3;
      float[] var4 = new float[var3 * 3];
      int var10000 = (k9.p ? 1 : 0);
      HashMap var5 = new HashMap();
      int var6 = 0;
      boolean var2 = (boolean)(var10000 != 0);

      label81:
      while (true) {
         var10000 = var6;

         label78:
         while (var10000 < var3) {
            int var7 = var6 * 15;
            var10000 = var7 + 5;
            if (var2) {
               break label81;
            }

            int var8 = var10000;
            int var9 = var7 + 10;
            float var10 = var0[var8] - var0[var7];
            float var11 = var0[var8 + 1] - var0[var7 + 1];
            float var12 = var0[var8 + 2] - var0[var7 + 2];
            float var13 = var0[var9] - var0[var7];
            float var14 = var0[var9 + 1] - var0[var7 + 1];
            float var15 = var0[var9 + 2] - var0[var7 + 2];
            var4[var6 * 3] = var11 * var15 - var12 * var14;
            var4[var6 * 3 + 1] = var12 * var13 - var10 * var15;
            var4[var6 * 3 + 2] = var10 * var14 - var11 * var13;
            int var16 = 0;

            while (var16 < 3) {
               var10000 = var5.computeIfAbsent(var1[var6 * 3 + var16], var0x -> new ArrayList<>()).add(var6);
               if (var2) {
                  continue label78;
               }

               var16++;
               if (var2) {
                  break;
               }
            }

            var6++;
            if (!var2) {
               continue label81;
            }
            break;
         }

         var10000 = var1.length;
         break;
      }

      int[] var17 = new int[var10000];
      int var18 = 0;

      while (var18 < var3) {
         float[] var19 = V(var4[var18 * 3], var4[var18 * 3 + 1], var4[var18 * 3 + 2]);
         int var20 = 0;

         label56:
         while (true) {
            if (var20 < 3) {
               float var21 = 0.0F;
               float var22 = 0.0F;
               float var23 = 0.0F;
               if (var2) {
                  break;
               }

               for (int var26 : (List)var5.get(var1[var18 * 3 + var20])) {
                  if (var2) {
                     continue label56;
                  }

                  float[] var28 = V(var4[var26 * 3], var4[var26 * 3 + 1], var4[var26 * 3 + 2]);
                  float var32 = var28[0] * var19[0] + var28[1] * var19[1];
                  float[] var10001 = var28;
                  int var10002 = 2;
                  if (!var2) {
                     if (var32 + var28[2] * var19[2] < Q) {
                        continue;
                     }

                     var21 += var4[var26 * 3];
                     var22 += var4[var26 * 3 + 1];
                     var32 = var23;
                     var10001 = var4;
                     var10002 = var26 * 3 + 2;
                  }

                  var23 = var32 + var10001[var10002];
                  if (var2) {
                     break;
                  }
               }

               float[] var25 = V(var21, var22, var23);
               float var27 = 0.5F + 0.38F * Math.max(0.0F, var25[0] * q[0] + var25[1] * q[1] + var25[2] * q[2]) + 0.12F * (0.5F + 0.5F * var25[1]);
               int var29 = Math.round(255.0F * Math.min(1.0F, var27));
               var17[var18 * 3 + var20] = 0xFF000000 | var29 << 16 | var29 << 8 | var29;
               var20++;
               if (!var2) {
                  continue;
               }
            }

            var18++;
            break;
         }

         if (var2) {
            break;
         }
      }

      return var17;
   }

   private static float[] V(float var0, float var1, float var2) {
      float var3 = (float)Math.sqrt(var0 * var0 + var1 * var1 + var2 * var2);
      return var3 < 1.0E-12F ? new float[]{0.0F, 1.0F, 0.0F} : new float[]{var0 / var3, var1 / var3, var2 / var3};
   }

   private static float S(float var0) throws IOException {
      boolean var1 = k9.p;
      float var10000 = var0;
      if (!var1) {
         if (!Float.isFinite(var0)) {
            throw new IOException("Prop mesh value is not finite");
         }

         var10000 = var0;
      }

      return var10000;
   }

   private static float A(float var0) throws IOException {
      boolean var1 = k9.p;
      float var10000 = var0;
      if (!var1) {
         if (!Float.isFinite(var0)) {
            throw new IOException("Prop mesh coordinate out of range");
         }

         if (var1) {
            return var0;
         }

         var10000 = Math.abs(var0);
      }

      if (var10000 > 8.0F) {
         throw new IOException("Prop mesh coordinate out of range");
      } else {
         return var0;
      }
   }

   private rr() {
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   private record c(int kind, float a, float b, float c, float d) {
   }

   public record p(List<rr.t> parts) {
      public int triangles() {
         return this.parts.stream().mapToInt(rr.t::triangles).sum();
      }
   }

   public record t(float[] vertices, int[] colors) {
      public int triangles() {
         return this.colors.length / 3;
      }
   }
}
