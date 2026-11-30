package com.larpclient;

public record my(String id, String title, String artist, String album, double duration, double position, boolean playing, long observedAt) {
   private static  String a;

   public my(String id, String title, String artist, String album, double duration, double position, boolean playing, long observedAt) {
      java.lang.String var15 = null;
      double var17 = 0;
      int var10000 = m0.u;
      
      int var12 = var10000;
      String var13 = id;
      if (var12 == 0) {
         if (id == null) {
            throw new IllegalArgumentException(a);
         }

         var13 = title;
      }

      if (var12 == 0) {
         if (var13 == null) {
            throw new IllegalArgumentException(a);
         }

         var13 = artist;
      }

      if (var12 == 0) {
         if (var13 == null) {
            throw new IllegalArgumentException(a);
         }

         var13 = album;
      }

      if (var12 == 0) {
         if (var13 == null) {
            throw new IllegalArgumentException(a);
         }

         var13 = title;
      }

      label99: {
         var10000 = var13.length();
         if (var12 == 0) {
            if (var10000 > 512) {
               throw new IllegalArgumentException(a);
            }

            var15 = artist;
            if (var12 != 0) {
               break label99;
            }

            var10000 = artist.length();
         }

         if (var10000 > 512) {
            throw new IllegalArgumentException(a);
         }

         var15 = album;
      }

      var10000 = var15.length();
      if (var12 == 0) {
         if (var10000 > 512) {
            throw new IllegalArgumentException(a);
         }

         var10000 = id.length();
      }

      label101: {
         label102: {
            if (var12 == 0) {
               if (var10000 > 1024) {
                  throw new IllegalArgumentException(a);
               }

               var17 = duration;
               if (var12 != 0) {
                  break label102;
               }

               var10000 = (com.larpclient.DecompiledValues.integer(Double.isFinite(duration)));
            }

            if (var10000 == 0) {
               throw new IllegalArgumentException(a);
            }

            var17 = position;
            if (var12 != 0) {
               break label101;
            }
         }

         if (!Double.isFinite(var17)) {
            throw new IllegalArgumentException(a);
         }

         var17 = duration;
      }

      double var10001 = 0.0;
      if (var12 == 0) {
         if (var17 < 0.0) {
            throw new IllegalArgumentException(a);
         }

         var17 = position;
         var10001 = 0.0;
      }

      if (!(var17 < var10001)) {
         this.id = id;
         this.title = title;
         this.artist = artist;
         this.album = album;
         this.duration = duration;
         this.position = position;
         this.playing = playing;
         this.observedAt = observedAt;
      } else {
         throw new IllegalArgumentException(a);
      }
   }

   public String key() {
      return this.title + "\u001f" + this.artist + "\u001f" + this.album + "\u001f" + Math.round(this.duration);
   }

   public double positionAt(long var1) {
      int var3 = m0.u;
      double var4 = this.playing ? Math.clamp((var1 - this.observedAt) / 1.0E9, 0.0, 3.0) : 0.0;
      double var10000 = this.duration;
      if (var3 == 0) {
         if (this.duration > 0.0) {
            return Math.min(this.duration, this.position + var4);
         }

         var10000 = this.position;
      }

      return var10000 + var4;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }
}
