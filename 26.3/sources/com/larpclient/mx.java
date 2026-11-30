package com.larpclient;

import java.util.List;

public record mx(gi timed, List<String> plain, String status, long retryAfterSeconds) {
   public mx(gi timed, List<String> plain, String status, long retryAfterSeconds) {
      plain = List.copyOf(plain);
      this.timed = timed;
      this.plain = plain;
      this.status = status;
      this.retryAfterSeconds = retryAfterSeconds;
   }

   public static mx unavailable(String var0, long var1) {
      return new mx(null, List.of(), var0, var1);
   }
}
