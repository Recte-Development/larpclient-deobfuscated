package com.larpclient;

public final class h9 extends RuntimeException {
   private final int F;
   private final String j;
   private static  String[] a;
   private static  String[] b;

   public h9(int var1, String var2) {
      super(p(var1, var2));
      this.F = var1;
      this.j = var2;
   }

   public int l() {
      return this.F;
   }

   public String i() {
      return this.j;
   }

   private static String p(int var0, String var1) {
      int var2 = rd.E;
      String var10000 = var1;
      String var10001 = "TIMEOUT";
      if (var2 == 0) {
         if (var1.equals(var10001)) {
            return "Larp took too long to respond. Try again shortly.";
         }

         var10000 = var1;
         var10001 = "NETWORK";
      }

      if (var2 == 0) {
         if (var10000.equals(var10001)) {
            return "Could not reach Larp. Check your connection and try again.";
         }

         var10000 = var1;
         var10001 = "INVALID_RESPONSE";
      }

      int var3 = (com.larpclient.DecompiledValues.integer(var10000.equals(var10001)));
      if (var2 == 0) {
         if (var3 != 0) {
            return "Larp returned an invalid response. No changes were applied.";
         }

         var3 = var0;
      }
      return switch (var3) {
         case 400 -> "This data is not supported by the platform. Its module manifest or profile schema may need updating.";
         case 401 -> "Your Larp session is no longer valid. Re-authenticate from the Larp login screen.";
         case 403 -> "You do not have access to this feature.";
         case 404 -> "No item was found. The share code may be invalid or revoked.";
         case 409 -> {
            yield var1;
            if (var2 == 0) {
               if (var1.equals("REVISION_CONFLICT")) {
                  yield "This cloud item changed. It has been refreshed; review it before trying again.";
               }

               yield var1;
            }

            if (var2 == 0) {
               yield var10000.equals("DISCORD_LIMIT") ? "You already have the most configs posted in Discord. Turn one off first, or use Share to just copy the code." : "The operation conflicts with a server limit or the item's current state.";
            }
         }
         case 413 -> "The config or report is too large.";
         case 429 -> "Too many requests. Try again shortly.";
         case 503 -> "Larp authentication is temporarily unavailable.";
         case 507 -> "Larp's storage is full. Try again later.";
         default -> "Larp's service could not complete the request.";
      };
   }

   public static h9 m() {
      return new h9(0, "INVALID_RESPONSE");
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
