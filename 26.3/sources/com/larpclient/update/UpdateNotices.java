package com.larpclient.update;

final class UpdateNotices {
   private static  String a;

   private UpdateNotices() {
   }

   static String key(UpdateService.Snapshot var0, String var1, String var2) {
      int var3 = UpdateService.M;
      UpdateService.Snapshot var10000 = var0;
      if (var3 == 0) {
         if (var0 == null) {
            return "";
         }

         var10000 = var0;
      }

      label116: {
         label90:
         if (var3 == 0) {
            if (var10000.state() != UpdateService.State.QUEUED) {
               var10000 = var0;
               if (var3 != 0) {
                  break label90;
               }

               if (var0.state() != UpdateService.State.READY) {
                  var10000 = var0;
                  if (var3 != 0) {
                     break label116;
                  }

                  if (var0.state() != UpdateService.State.DOWNLOADING) {
                     var10000 = var0;
                     break label116;
                  }
               }
            }

            var10000 = var0;
         }

         if (var3 == 0) {
            if (var10000.release() == null) {
               return "pending:" + "";
            }

            var10000 = var0;
         }

         return "pending:" + var10000.release().releaseId();
      }

      label59:
      if (var3 == 0) {
         if (!var10000.installedNotice().isEmpty()) {
            if (var3 != 0) {
               return "installed:" + var0.installedNotice();
            }

            if (!var0.installedNotice().equals(var1)) {
               return "installed:" + var0.installedNotice();
            }

            var10000 = var0;
            if (var3 != 0) {
               break label59;
            }

            if (var0.installedNotice().equals(var2)) {
               return "installed:" + var0.installedNotice();
            }
         }

         var10000 = var0;
      }

      if (var3 == 0) {
         if (var10000.state() != UpdateService.State.AVAILABLE) {
            return "";
         }

         var10000 = var0;
      }

      if (var3 != 0) {
         return "release:" + var10000.release().releaseId();
      } else {
         return var10000.release() != null ? "release:" + var0.release().releaseId() : "";
      }
   }

   static boolean visible(String var0, String var1, String var2) {
      int var3 = UpdateService.M;
      String var10000 = var0;
      if (var3 == 0) {
         if (var0.isEmpty()) {
            return false;
         }

         var10000 = var0;
      }

      String var10001 = var1;
      if (var3 == 0) {
         if (var10000.equals(var1)) {
            return false;
         }

         var10000 = var0;
         var10001 = a;
      }

      boolean var4 = var10000.startsWith(var10001);
      if (var3 != 0) {
         return var4;
      }

      if (!var4) {
         return true;
      }

      boolean var5 = var0.substring(8).equals(var2);
      return var3 != 0 ? var5 : !var5;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }
}
