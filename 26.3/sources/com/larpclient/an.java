package com.larpclient;

import com.mojang.renderpearl.api.pipeline.RenderPipeline;
import com.mojang.renderpearl.api.pipeline.ShaderSource;
import com.mojang.renderpearl.api.pipeline.ShaderType;
import com.mojang.renderpearl.api.pipeline.ShaderSource.CachedIncludeSource;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.resources.Identifier;
import org.jspecify.annotations.Nullable;
import org.lwjgl.util.shaderc.ShadercIncludeResult;

public final class an {
   private static  String N;
   private static  Pattern f;
   private static  Pattern o;
   private static  Pattern r;
   private static  Pattern s;
   private static  String[] a;
   private static  String[] b;

   public static ShaderSource o(RenderPipeline var0, ShaderSource var1) {
      Map var2 = var0.getShaders();
      return var2.values().stream().noneMatch(var0x -> "larp-client".equals(var0x.getNamespace()))
         ? var1
         : new an.y(var1, (Identifier)var2.get(ShaderType.VERTEX));
   }

   private static String p(String var0, ShaderType var1, Map<String, Integer> var2, Identifier var3) {

      java.lang.String var14 = null;
      ShaderType var17 = null;
      int var10000 = (com.larpclient.DecompiledValues.integer(g3.b));
      LinkedHashMap var5 = new LinkedHashMap<>(Map.of("in", 0, "out", 0));
      boolean var4 = com.larpclient.DecompiledValues.bool(var10000);
      if (var1 == ShaderType.FRAGMENT && !var4 && !var2.isEmpty()) {
         var5.put("in", var2.values().stream().mapToInt(Integer::intValue).max().orElse(-1) + 4);
      }

      Matcher var6 = r.matcher(var0);
      StringBuilder var7 = new StringBuilder();

      while (true) {
         if (var6.find()) {
            String var8 = var6.group(3);
            var14 = var6.group(4);
            if (var4) {
               break;
            }

            String var9;
            String var10;
            label73: {
               var9 = var14;
               var10 = var6.group(5);
               Matcher var15 = var6;
               if (!var4) {
                  if (var6.group(7) == null) {
                     var10000 = 1;
                     break label73;
                  }

                  var15 = var6;
               }

               var10000 = Integer.parseInt(var15.group(7));
            }

            int var13;
            label90: {
               int var12;
               int var11 = var10000;
               var12 = z(var9) * var11;
               var17 = var1;
               label66:
               if (!var4) {
                  if (var1 == ShaderType.FRAGMENT) {
                     var17 = var8;
                     if (var4) {
                        break label66;
                     }

                     if (var8.equals("in")) {
                        var17 = var2;
                        if (var4) {
                           break label66;
                        }

                        if (var2.containsKey(var10)) {
                           var13 = (Integer)var2.get(var10);
                           if (!var4) {
                              break label90;
                           }
                        }
                     }
                  }

                  var17 = var5.get(var8);
               }

               var13 = (Integer)var17;
               var5.put(var8, var13 + var12);
               label54:
               if (var1 == ShaderType.FRAGMENT) {
                  boolean var18 = var8.equals("in");
                  if (!var4) {
                     if (!var18) {
                        break label54;
                     }

                     var18 = var2.isEmpty();
                  }

                  if (!var18) {
                     gw.b("Shader", var3 + " reads " + var10 + " which its vertex shader does not write");
                  }
               }
            }

            String var19;
            String var10002;
            String var10004;
            label47: {
               var10002 = var6.group(1);
               var10004 = var6.group(2);
               Matcher var10008 = var6;
               if (!var4) {
                  if (var6.group(6) == null) {
                     var19 = "";
                     break label47;
                  }

                  var10008 = var6;
               }

               var19 = var10008.group(6);
            }

            var6.appendReplacement(
               var7, Matcher.quoteReplacement(var10002 + "layout(location = " + var13 + ") " + var10004 + var8 + " " + var9 + " " + var10 + var19 + ";")
            );
            if (!var4) {
               continue;
            }
         }

         var6.appendTail(var7);
         var14 = var7.toString();
         break;
      }

      return var14;
   }

   private static int z(String var0) {
      boolean var1;
      int var10000;
      String var2 = var0;
      var1 = g3.b;
      byte var3 = -1;
      var10000 = var2.hashCode();
      label69:
      if (!var1) {
         switch (var10000) {
            case 3344082:
               var10000 = (com.larpclient.DecompiledValues.integer(var2.equals("mat2")));
               if (var1) {
                  break label69;
               }

               if (var10000 == 0) {
                  break;
               }

               var3 = 0;
               if (!var1) {
                  break;
               }
            case 95696182:
               var10000 = (com.larpclient.DecompiledValues.integer(var2.equals("dmat2")));
               if (var1) {
                  break label69;
               }

               if (var10000 == 0) {
                  break;
               }

               var3 = 1;
               if (!var1) {
                  break;
               }
            case 3344083:
               var10000 = (com.larpclient.DecompiledValues.integer(var2.equals("mat3")));
               if (var1) {
                  break label69;
               }

               if (var10000 == 0) {
                  break;
               }

               var3 = 2;
               if (!var1) {
                  break;
               }
            case 95696183:
               var10000 = (com.larpclient.DecompiledValues.integer(var2.equals("dmat3")));
               if (var1) {
                  break label69;
               }

               if (var10000 == 0) {
                  break;
               }

               var3 = 3;
               if (!var1) {
                  break;
               }
            case 3344084:
               var10000 = (com.larpclient.DecompiledValues.integer(var2.equals("mat4")));
               if (var1) {
                  break label69;
               }

               if (var10000 == 0) {
                  break;
               }

               var3 = 4;
               if (!var1) {
                  break;
               }
            case 95696184:
               var10000 = (com.larpclient.DecompiledValues.integer(var2.equals("dmat4")));
               if (var1) {
                  break label69;
               }

               if (var10000 != 0) {
                  var3 = 5;
               }
         }

         var10000 = var3;
      }

      if (!var1) {
         switch (var10000) {
            case 0:
            case 1:
               var10000 = 2;
               break;
            case 2:
            case 3:
               var10000 = 3;
               break;
            case 4:
            case 5:
               var10000 = 4;
               break;
            default:
               var10000 = 1;
         }
      }

      return var10000;
   }

   private an() {
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   private record y(ShaderSource source, @Nullable Identifier vertex) implements ShaderSource {
      private static  String[] a;
      private static  String[] b;

      public @Nullable String getShader(Identifier var1, ShaderType var2) {
      com.larpclient.an.y var8 = null;
      java.util.Map<java.lang.Object,java.lang.Object> var9 = null;
         boolean var10000 = g3.b;
         String var4 = this.source.getShader(var1, var2);
         boolean var3 = var10000;
         String var7 = var4;
         if (!var3) {
            if (var4 != null) {
               String var10 = "larp-client";
               if (var3) {
                  return var10;
               }

               if (var10.equals(var1.getNamespace())) {
                  try {
                     label28: {
                        label27: {
                           if (var2 == ShaderType.FRAGMENT) {
                              var8 = this;
                              if (var3) {
                                 break label27;
                              }

                              if (this.vertex != null) {
                                 var8 = this;
                                 break label27;
                              }
                           }

                           var9 = Map.of();
                           break label28;
                        }

                        var9 = var8.vertexOutputs(this.vertex);
                     }

                     Map var5 = var9;
                     return this.convert(var1, var4, var2, var5);
                  } catch (RuntimeException var6) {
                     gw.F("Shader", "26.3 shader conversion failed for " + var1 + "; compiling the original text", var6);
                     return var4;
                  }
               }
            }

            var7 = var4;
         }

         return var7;
      }

      private Map<String, Integer> vertexOutputs(Identifier var1) {
      HashMap var7 = null;
         boolean var10000 = g3.b;
         String var3 = this.source.getShader(var1, ShaderType.VERTEX);
         boolean var2 = var10000;
         String var6 = var3;
         if (!var2) {
            if (var3 == null) {
               return Map.of();
            }

            var6 = "larp-client";
         }

         label34: {
            if (!var2) {
               if (!var6.equals(var1.getNamespace())) {
                  break label34;
               }

               var6 = this.convert(var1, var3, ShaderType.VERTEX, Map.of());
            }

            var3 = var6;
         }

         HashMap var4 = new HashMap();
         Matcher var5 = an.s.matcher(var3);

         while (true) {
            if (var5.find()) {
               var7 = var4;
               if (var2) {
                  break;
               }

               var4.put(var5.group(2), Integer.parseInt(var5.group(1)));
               if (!var2) {
                  continue;
               }
            }

            var7 = var4;
            break;
         }

         return var7;
      }

      private @Nullable String includeText(Identifier var1) {
         boolean var10000 = g3.b;
         CachedIncludeSource var3 = this.source.getInclude(var1);
         boolean var2 = var10000;
         CachedIncludeSource var4 = var3;
         if (!var2) {
            if (var3 == null) {
               return this.source.getShader(var1, ShaderType.FRAGMENT);
            }

            var4 = var3;
         }

         return ShadercIncludeResult.create(var4.includeResultPtr()).contentString();
      }

      public @Nullable CachedIncludeSource getInclude(Identifier var1) {
         return this.source.getInclude(var1);
      }

      public void close() {
      }

      private String convert(Identifier var1, String var2, ShaderType var3, Map<String, Integer> var4) {
         String var5 = this.inline(var2, new HashSet<>());
         Matcher var6 = an.o.matcher(var5);
         String var7 = a(-24923, 19426);
         var5 = var6.find() ? var5.substring(0, var6.start()) + var7 + var5.substring(var6.end()) : var7 + var5;
         var5 = var5.replaceAll("\\bgl_VertexID\\b", "gl_VertexIndex").replaceAll("\\bgl_InstanceID\\b", "gl_InstanceIndex");
         return an.p(var5, var3, var4, var1);
      }

      private String inline(String var1, Set<Identifier> var2) {
         boolean var10000 = g3.b;
         Matcher var4 = an.f.matcher(var1);
         boolean var3 = var10000;
         StringBuilder var5 = new StringBuilder();

         while (true) {
            if (var4.find()) {
               Identifier var6 = Identifier.parse(var4.group(1));
               if (var3) {
                  break;
               }

               String var7;
               label46: {
                  var10000 = "larp-client".equals(var6.getNamespace());
                  if (!var3) {
                     if (!var10000) {
                        var7 = "#include <" + var6 + ">";
                        if (!var3) {
                           break label46;
                        }
                     }

                     var10000 = var2.add(var6);
                  }

                  if (!var10000) {
                     var7 = "";
                     if (!var3) {
                        break label46;
                     }
                  }

                  String var8 = this.includeText(var6);
                  String var10 = var8;
                  if (!var3) {
                     if (var8 == null) {
                        throw new IllegalStateException("Missing Larp include " + var6);
                     }

                     var10 = an.o.matcher(this.inline(var8, var2)).replaceAll("");
                  }

                  var7 = var10;
               }

               var4.appendReplacement(var5, Matcher.quoteReplacement(var7));
               if (!var3) {
                  continue;
               }
            }

            var4.appendTail(var5);
            break;
         }

         return var5.toString();
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static { /* Obfuscated string initialization removed. */ }

      private static String a(int var0, int var1) { return ""; }
   }
}
