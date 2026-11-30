package com.larpclient;

public record al(int zenith, int horizon) {
   private static  String[] a;
   private static  String[] b;

   public static al of(String var0, int var1, float var2) {
      int var10000;
      String var4 = var0;
      int var3 = gw.v;
      byte var5 = -1;
      var10000 = var4.hashCode();
      label87:
      if (var3 == 0) {
         switch (var10000) {
            case 80774569:
               var10000 = (com.larpclient.DecompiledValues.integer(var4.equals("Theme")));
               if (var3 != 0) {
                  break label87;
               }

               if (var10000 == 0) {
                  break;
               }

               var5 = 0;
               if (var3 == 0) {
                  break;
               }
            case -1807305034:
               var10000 = (com.larpclient.DecompiledValues.integer(var4.equals("Sunset")));
               if (var3 != 0) {
                  break label87;
               }

               if (var10000 == 0) {
                  break;
               }

               var5 = 1;
               if (var3 == 0) {
                  break;
               }
            case 76007646:
               var10000 = (com.larpclient.DecompiledValues.integer(var4.equals("Ocean")));
               if (var3 != 0) {
                  break label87;
               }

               if (var10000 == 0) {
                  break;
               }

               var5 = 2;
               if (var3 == 0) {
                  break;
               }
            case -1893076004:
               var10000 = (com.larpclient.DecompiledValues.integer(var4.equals("Purple")));
               if (var3 != 0) {
                  break label87;
               }

               if (var10000 == 0) {
                  break;
               }

               var5 = 3;
               if (var3 == 0) {
                  break;
               }
            case 82033:
               var10000 = (com.larpclient.DecompiledValues.integer(var4.equals("Red")));
               if (var3 != 0) {
                  break label87;
               }

               if (var10000 == 0) {
                  break;
               }

               var5 = 4;
               if (var3 == 0) {
                  break;
               }
            case 64266207:
               var10000 = (com.larpclient.DecompiledValues.integer(var4.equals("Black")));
               if (var3 != 0) {
                  break label87;
               }

               if (var10000 == 0) {
                  break;
               }

               var5 = 5;
               if (var3 == 0) {
                  break;
               }
            case -1656737386:
               var10000 = (com.larpclient.DecompiledValues.integer(var4.equals("Rainbow")));
               if (var3 != 0) {
                  break label87;
               }

               if (var10000 == 0) {
                  break;
               }

               var5 = 6;
               if (var3 == 0) {
                  break;
               }
            case 2029746065:
               var10000 = (com.larpclient.DecompiledValues.integer(var4.equals("Custom")));
               if (var3 != 0) {
                  break label87;
               }

               if (var10000 != 0) {
                  var5 = 7;
               }
         }

         var10000 = var5;
      }
      return switch (var10000) {
         case 0 -> new al(gb.o(-16315882, mk.W, 0.16), gb.o(-15263703, mk.x, 0.48));
         case 1 -> new al(-14609097, -3245717);
         case 2 -> new al(-16378327, -12349780);
         case 3 -> new al(-15725786, -8955221);
         case 4 -> new al(-14678256, -5486497);
         case 5 -> new al(-16645368, -15460316);
         case 6 -> new al(gb.C(var2, 0.65F, 0.13F), gb.C(var2, 0.42F, 0.58F));
         case 7 -> new al(gb.o(-16579055, var1 | 0xFF000000, 0.2), var1 | 0xFF000000);
         default -> new al(-16446431, -12758401);
      };
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
