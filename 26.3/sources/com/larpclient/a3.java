package com.larpclient;

import com.sun.jna.platform.win32.Kernel32;
import com.sun.jna.platform.win32.WinBase;
import com.sun.jna.platform.win32.WinNT.HANDLE;
import com.sun.jna.ptr.IntByReference;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;

final class a3 implements ByteChannel {
   private final HANDLE t;
   private final IntByReference J;
   private final IntByReference u;
   private volatile boolean n;
   private static  String[] a;
   private static  String[] b;

   a3(String var1) throws IOException {
      int var10000 = b3.I;
      super();
      this.J = new IntByReference();
      this.u = new IntByReference();
      this.n = true;
      this.t = Kernel32.INSTANCE.CreateFile(var1, -1073741824, 0, null, 3, 0, null);
      int var2 = var10000;
      boolean var4 = WinBase.INVALID_HANDLE_VALUE.equals(this.t);
      if (var2 == 0) {
         if (var4) {
            throw d("open");
         }

         var4 = Kernel32.INSTANCE.SetNamedPipeHandleState(this.t, new IntByReference(1), null, null);
      }

      if (!var4) {
         IOException var3 = d("nonblocking mode");
         this.close();
         throw var3;
      }
   }

   @Override
   public synchronized int read(ByteBuffer var1) throws IOException {
      int var2 = b3.I;
      int var10000 = (com.larpclient.DecompiledValues.integer(this.n));
      if (var2 == 0) {
         if (!this.n) {
            return -1;
         }

         var10000 = (com.larpclient.DecompiledValues.integer(var1.hasRemaining()));
      }

      if (var2 == 0) {
         if (var10000 == 0) {
            return 0;
         }

         var10000 = (com.larpclient.DecompiledValues.integer(Kernel32.INSTANCE.PeekNamedPipe(this.t, null, 0, null, this.J, null)));
      }

      if (var2 == 0) {
         if (var10000 == 0) {
            throw d("peek");
         }

         var10000 = Math.min(var1.remaining(), this.J.getValue());
      }

      int var3 = var10000;
      var10000 = var3;
      if (var2 == 0) {
         if (var3 == 0) {
            return 0;
         }

         var10000 = var3;
      }

      byte[] var4 = new byte[var10000];
      if (var2 == 0) {
         if (!Kernel32.INSTANCE.ReadFile(this.t, var4, var3, this.u, null)) {
            throw d("read");
         }

         var1.put(var4, 0, this.u.getValue());
      }

      return this.u.getValue();
   }

   @Override
   public synchronized int write(ByteBuffer var1) throws IOException {
      int var2 = b3.I;
      int var10000 = (com.larpclient.DecompiledValues.integer(this.n));
      if (var2 == 0) {
         if (!this.n) {
            throw new IOException("Discord pipe closed");
         }

         var10000 = var1.remaining();
      }

      byte[] var3 = new byte[var10000];
      var1.duplicate().get(var3);
      if (var2 == 0) {
         if (!Kernel32.INSTANCE.WriteFile(this.t, var3, var3.length, this.u, null)) {
            throw d("write");
         }

         var1.position(var1.position() + this.u.getValue());
      }

      return this.u.getValue();
   }

   @Override
   public boolean isOpen() {
      return this.n;
   }

   @Override
   public synchronized void close() throws IOException {
      int var1 = b3.I;
      a3 var10000 = this;
      if (var1 == 0) {
         if (!this.n) {
            return;
         }

         var10000 = this;
      }

      var10000.n = false;
      if (!Kernel32.INSTANCE.CloseHandle(this.t)) {
         throw d("close");
      }
   }

   private static IOException d(String var0) {
      return new IOException("Discord pipe " + var0 + " failed (Win32 " + Kernel32.INSTANCE.GetLastError() + ")");
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
