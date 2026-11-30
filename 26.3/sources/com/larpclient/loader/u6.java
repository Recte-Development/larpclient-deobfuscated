package com.larpclient.loader;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HexFormat;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;

public final class u6 implements AutoCloseable {
   private final p_ M;
   private final p_.n q;
   private final Map<String, u6.q> r;
   private final Map<String, u6.q> W;
   private final u6.x d;
   private final byte[] C;
   private u6.l I;
   private boolean u;
   private static final String[] a;
   private static final String[] b;

   private u6(p_ var1, p_.n var2, ClassLoader var3, byte[] var4, Map<String, u6.q> var5, Map<String, u6.q> var6, u6.l var7) {
      this.M = var1;
      this.q = var2;
      this.C = (byte[])var4.clone();
      this.r = var5;
      this.W = var6;
      this.I = var7;
      this.d = new u6.x(var3, Set.copyOf(var5.keySet()));
   }

   public static u6 p(p_ var0, String var1, ClassLoader var2, byte[] var3, InputStream var4) throws IOException {
      return h(var0, var1, var2, var3, var4, null);
   }

   static u6 h(p_ var0, String var1, ClassLoader var2, byte[] var3, InputStream var4, u6.l var5) throws IOException {
      int var10000 = fw.x;
      Objects.requireNonNull(var2);
      int var6 = var10000;
      if (var3.length != 32) {
         throw new IOException("Invalid feature content key size");
      }

      p_.n var7 = var0.W(var1);
      HashMap var8 = new HashMap();
      HashMap var9 = new HashMap();
      MessageDigest var10 = u();
      int var11 = 0;
      Iterator var12 = var7.items().iterator();

      while (true) {
         if (var12.hasNext()) {
            p_.e var13 = (p_.e)var12.next();
            if (var6 != 0) {
               break;
            }

            byte[] var14 = var4.readNBytes(var13.sealedBytes());
            var10000 = var14.length;
            if (var6 == 0) {
               if (var10000 != var13.sealedBytes()) {
                  throw new IOException("Truncated feature item");
               }

               var10000 = HexFormat.of().formatHex(var10.digest(var14)).equals(var13.sha256()) ? 1 : 0;
            }

            if (var10000 == 0) {
               throw new IOException("Feature item ciphertext digest mismatch");
            }

            ByteBuffer var15 = ByteBuffer.wrap(var14);
            ByteBuffer var18 = var15;
            if (var6 == 0) {
               if (var15.getLong() != 0L) {
                  throw new IOException("Invalid feature item nonce");
               }

               var18 = var15;
            }

            if (var18.getInt() != var11) {
               throw new IOException("Invalid feature item nonce");
            }

            u6.q var16 = new u6.q(var13, var14, var11++);
            (var13.kind().equals("class") ? var8 : var9).put(var13.id(), var16);
            if (var6 == 0) {
               continue;
            }
         }

         if (var4.read() != -1) {
            throw new IOException("Trailing feature group bytes");
         }
         break;
      }

      return new u6(var0, var7, var2, var3, var8, var9, var5);
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public <T> T z(Class<T> var1) throws IOException, ReflectiveOperationException {
      u6 var4 = this;
      synchronized (this){} // $VF: monitorenter 
      int var2 = fw.x;
      boolean var7 = false /* VF: Semaphore variable */;

      u6.l var3;
      try {
         var7 = true;
         this.X();
         var3 = this.I;
         // $VF: monitorexit
         var7 = false;
      } finally {
         if (var7) {
            // $VF: monitorexit
         }
      }

      Class var9 = this.d.loadClass(this.q.factoryClass()).asSubclass(var1);
      Object var10000 = this.q;
      if (var2 == 0) {
         if (u(this.q.id())) {
            var10000 = var3;
            if (var2 == 0) {
               if (var3 == null) {
                  throw new IOException("A signed feature grant is required");
               }

               var10000 = var9.getConstructor(String.class, PublicKey.class, Map.class).newInstance(var3.proof(), var3.issuer(), var3.bindings());
            }

            return (T)var10000;
         }

         var10000 = var9.getConstructor().newInstance();
      }

      return (T)var10000;
   }

   static boolean u(String var0) {
      int var1 = fw.x;
      boolean var10000 = var0.equals("custom-fov");
      if (var1 == 0) {
         if (!var10000) {
            var10000 = var0.equals("no-weather");
            if (var1 != 0) {
               return var10000;
            }

            if (!var10000) {
               return false;
            }
         }

         var10000 = true;
      }

      return var10000;
   }

   String i() {
      return this.q.id();
   }

   public <T> T k(String var1, u6.g<T> var2) throws IOException {
      byte[] var3 = this.e(this.W, var1);

      try (ByteArrayInputStream var4 = new ByteArrayInputStream(var3)) {
         return (T)var2.O(var4);
      } finally {
         Arrays.fill(var3, (byte)0);
      }
   }

   private synchronized byte[] e(Map<String, u6.q> var1, String var2) throws IOException {
      int var10000 = fw.x;
      this.X();
      int var3 = var10000;
      u6.q var4 = (u6.q)var1.get(var2);
      u6.q var8 = var4;
      if (var3 == 0) {
         if (var4 == null) {
            throw new IOException("Feature item absent from the signed manifest");
         }

         var8 = var4;
      }

      byte[] var5 = var8.bytes();

      try {
         Cipher var6 = Cipher.getInstance("AES/GCM/NoPadding");
         var6.init(2, new SecretKeySpec(this.C, "AES"), new GCMParameterSpec(128, var5, 0, 12));
         var6.updateAAD(this.M.T(this.q, var4.ordinal(), var4.descriptor()));
         return var6.doFinal(var5, 12, var5.length - 12);
      } catch (GeneralSecurityException var7) {
         throw new IOException("Feature item authentication failed", var7);
      }
   }

   private void X() throws IOException {
      if (this.u) {
         throw new IOException("Feature group is closed");
      }
   }

   @Override
   public synchronized void close() {
      this.u = true;
      Arrays.fill(this.C, (byte)0);
      this.r.clear();
      this.W.clear();
      this.I = null;
   }

   private static MessageDigest u() {
      try {
         return MessageDigest.getInstance("SHA-256");
      } catch (NoSuchAlgorithmException var1) {
         throw new IllegalStateException("JVM is missing SHA-256", var1);
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      String[] var5 = new String[16];
      int var3 = 0;
      String var2 = "#e¦Ãe\u0004³°\u008d\u0086Ê\u008bµÙ-ýÄ+^Ð\u0012ûÁ\u001e_\t\u00898'ø\u0097\u008du\u0019w\ráy\u00114%>\u0097\u0099õb\u009fË\u001f°rÓdÞQ\u0005\u009bK¶){ø\u008d¦Þ\u0018\u0088«\"Ë\u000eëFÕ\u0011\u0094-J\u0088R\u0016òó\u001c?MB2¤\u001c\u001eÞÅÅ½Ã\u0085®\u008dkªÜ\u0081\"]vÌ¹sL\u0010]\u0093X\tPÍ¢\"\u0092%Æbc\u008eF*&(0;×9>lT<\u0083\nc»\u009f¸\u008e¾üáxV\u0005º\u0099D\u009b&\n\b\u0005\u00005â`c¹ó\u0096\u0011\u0011tevB\u0016:Õ\u0095b_?\u0084^\u00025\u001e\u001a\u001bÿ\b\u0007E\u0095½ÅA\u0084Ù½R¯ç\u0091!X\u0095ÍË\u0004J0\u0092P\u0007w\u000eë\u0097¶\u001e\u0004\u0003²\u0018\u0011\u0017ç°n\u0091eë\u0082r\u0086e\u000eubÅH\u0097\u0010¶ÚçY\b*\u0016±÷\u0005x½\tCB]\u0086¦4ö5N\u0006Ø\u0082çZÑ\u001a ùÅT@Î}ÌØo'\u001cÉê!ð@ÉyÈ\u0088O\u0096,,.TëóKKsr";
      int var4 = "#e¦Ãe\u0004³°\u008d\u0086Ê\u008bµÙ-ýÄ+^Ð\u0012ûÁ\u001e_\t\u00898'ø\u0097\u008du\u0019w\ráy\u00114%>\u0097\u0099õb\u009fË\u001f°rÓdÞQ\u0005\u009bK¶){ø\u008d¦Þ\u0018\u0088«\"Ë\u000eëFÕ\u0011\u0094-J\u0088R\u0016òó\u001c?MB2¤\u001c\u001eÞÅÅ½Ã\u0085®\u008dkªÜ\u0081\"]vÌ¹sL\u0010]\u0093X\tPÍ¢\"\u0092%Æbc\u008eF*&(0;×9>lT<\u0083\nc»\u009f¸\u008e¾üáxV\u0005º\u0099D\u009b&\n\b\u0005\u00005â`c¹ó\u0096\u0011\u0011tevB\u0016:Õ\u0095b_?\u0084^\u00025\u001e\u001a\u001bÿ\b\u0007E\u0095½ÅA\u0084Ù½R¯ç\u0091!X\u0095ÍË\u0004J0\u0092P\u0007w\u000eë\u0097¶\u001e\u0004\u0003²\u0018\u0011\u0017ç°n\u0091eë\u0082r\u0086e\u000eubÅH\u0097\u0010¶ÚçY\b*\u0016±÷\u0005x½\tCB]\u0086¦4ö5N\u0006Ø\u0082çZÑ\u001a ùÅT@Î}ÌØo'\u001cÉê!ð@ÉyÈ\u0088O\u0096,,.TëóKKsr"
         .length();
      char var1 = 28;
      int var8 = -1;

      label52:
      while (true) {
         String var10000 = var2.substring(++var8, var8 + var1);
         int var10001 = -1;

         while (true) {
            char[] var20;
            label47: {
               char[] var11 = var10000.toCharArray();
               int var10003 = var11.length;
               int var6 = 0;
               var20 = var11;
               var10001 = var10003;
               char[] var28;
               int var10004;
               if (var10003 <= 1) {
                  var28 = var11;
                  var10004 = var6;
               } else {
                  var20 = var11;
                  var10001 = var10003;
                  if (var10003 <= var6) {
                     break label47;
                  }

                  var28 = var11;
                  var10004 = var6;
               }

               while (true) {
                  var28[var10004] = (char)(var28[var10004] ^ switch (var6 % 7) {
                     case 0 -> 88;
                     case 1 -> 19;
                     case 2 -> 118;
                     case 3 -> 88;
                     case 4 -> 94;
                     case 5 -> 90;
                     default -> 91;
                  });
                  var6++;
                  if (var10001 == 0) {
                     var10004 = var10001;
                     var28 = var20;
                  } else {
                     if (var10001 <= var6) {
                        break;
                     }

                     var28 = var20;
                     var10004 = var6;
                  }
               }
            }

            String var35 = new String(var20).intern();
            switch (var10001) {
               case 0:
                  var5[var3++] = var35;
                  if ((var8 += var1) >= var4) {
                     a = var5;
                     b = new String[16];
                     break label52;
                  }

                  var1 = var2.charAt(var8);
                  break;
               default:
                  var5[var3++] = var35;
                  if ((var8 += var1) < var4) {
                     var1 = var2.charAt(var8);
                     continue label52;
                  }

                  var2 = " ºÂ?ptåµZ\"ÿ\u0095e\u009f\u0087\u00033FVÉ{½,Àá\u008a»ù®\u0011ÚúvDÉ0\bSG\\¡¦æØ\u0099¦\u001fLÇ\u0094÷Ä<¨Ç¯G¢\u0012©z¡û ÎÞ\u001c";
                  var4 = " ºÂ?ptåµZ\"ÿ\u0095e\u009f\u0087\u00033FVÉ{½,Àá\u008a»ù®\u0011ÚúvDÉ0\bSG\\¡¦æØ\u0099¦\u001fLÇ\u0094÷Ä<¨Ç¯G¢\u0012©z¡û ÎÞ\u001c"
                     .length();
                  var1 = 22;
                  var8 = -1;
            }

            var10000 = var2.substring(++var8, var8 + var1);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1) {
      int var2 = (var0 ^ 17173) & 65535;
      if (b[var2] == null) {
         char[] var3 = a[var2].toCharArray();

         short var4 = switch (var3[0] & 0xFF) {
            case 0 -> 237;
            case 1 -> 231;
            case 2 -> 248;
            case 3 -> 68;
            case 4 -> 97;
            case 5 -> 149;
            case 6 -> 238;
            case 7 -> 210;
            case 8 -> 192;
            case 9 -> 26;
            case 10 -> 52;
            case 11 -> 126;
            case 12 -> 229;
            case 13 -> 135;
            case 14 -> 28;
            case 15 -> 86;
            case 16 -> 22;
            case 17 -> 76;
            case 18 -> 17;
            case 19 -> 183;
            case 20 -> 218;
            case 21 -> 106;
            case 22 -> 5;
            case 23 -> 234;
            case 24 -> 32;
            case 25 -> 204;
            case 26 -> 44;
            case 27 -> 221;
            case 28 -> 146;
            case 29 -> 246;
            case 30 -> 51;
            case 31 -> 166;
            case 32 -> 113;
            case 33 -> 101;
            case 34 -> 118;
            case 35 -> 217;
            case 36 -> 9;
            case 37 -> 227;
            case 38 -> 185;
            case 39 -> 55;
            case 40 -> 205;
            case 41 -> 110;
            case 42 -> 171;
            case 43 -> 117;
            case 44 -> 18;
            case 45 -> 20;
            case 46 -> 107;
            case 47 -> 89;
            case 48 -> 14;
            case 49 -> 73;
            case 50 -> 201;
            case 51 -> 23;
            case 52 -> 98;
            case 53 -> 13;
            case 54 -> 206;
            case 55 -> 189;
            case 56 -> 99;
            case 57 -> 147;
            case 58 -> 134;
            case 59 -> 156;
            case 60 -> 124;
            case 61 -> 25;
            case 62 -> 109;
            case 63 -> 74;
            case 64 -> 1;
            case 65 -> 80;
            case 66 -> 4;
            case 67 -> 56;
            case 68 -> 243;
            case 69 -> 12;
            case 70 -> 27;
            case 71 -> 194;
            case 72 -> 155;
            case 73 -> 193;
            case 74 -> 200;
            case 75 -> 100;
            case 76 -> 163;
            case 77 -> 226;
            case 78 -> 228;
            case 79 -> 108;
            case 80 -> 0;
            case 81 -> 128;
            case 82 -> 92;
            case 83 -> 8;
            case 84 -> 11;
            case 85 -> 39;
            case 86 -> 122;
            case 87 -> 137;
            case 88 -> 65;
            case 89 -> 151;
            case 90 -> 167;
            case 91 -> 253;
            case 92 -> 220;
            case 93 -> 82;
            case 94 -> 66;
            case 95 -> 182;
            case 96 -> 50;
            case 97 -> 133;
            case 98 -> 48;
            case 99 -> 174;
            case 100 -> 161;
            case 101 -> 91;
            case 102 -> 170;
            case 103 -> 207;
            case 104 -> 16;
            case 105 -> 19;
            case 106 -> 203;
            case 107 -> 157;
            case 108 -> 213;
            case 109 -> 41;
            case 110 -> 31;
            case 111 -> 36;
            case 112 -> 43;
            case 113 -> 139;
            case 114 -> 235;
            case 115 -> 214;
            case 116 -> 94;
            case 117 -> 180;
            case 118 -> 191;
            case 119 -> 6;
            case 120 -> 69;
            case 121 -> 67;
            case 122 -> 150;
            case 123 -> 169;
            case 124 -> 162;
            case 125 -> 105;
            case 126 -> 176;
            case 127 -> 215;
            case 128 -> 242;
            case 129 -> 245;
            case 130 -> 225;
            case 131 -> 239;
            case 132 -> 199;
            case 133 -> 37;
            case 134 -> 158;
            case 135 -> 7;
            case 136 -> 34;
            case 137 -> 125;
            case 138 -> 112;
            case 139 -> 59;
            case 140 -> 250;
            case 141 -> 255;
            case 142 -> 154;
            case 143 -> 130;
            case 144 -> 45;
            case 145 -> 230;
            case 146 -> 77;
            case 147 -> 219;
            case 148 -> 249;
            case 149 -> 188;
            case 150 -> 232;
            case 151 -> 136;
            case 152 -> 184;
            case 153 -> 187;
            case 154 -> 152;
            case 155 -> 129;
            case 156 -> 143;
            case 157 -> 195;
            case 158 -> 102;
            case 159 -> 40;
            case 160 -> 111;
            case 161 -> 254;
            case 162 -> 120;
            case 163 -> 212;
            case 164 -> 42;
            case 165 -> 115;
            case 166 -> 148;
            case 167 -> 123;
            case 168 -> 85;
            case 169 -> 241;
            case 170 -> 49;
            case 171 -> 236;
            case 172 -> 87;
            case 173 -> 216;
            case 174 -> 160;
            case 175 -> 38;
            case 176 -> 190;
            case 177 -> 222;
            case 178 -> 244;
            case 179 -> 64;
            case 180 -> 138;
            case 181 -> 15;
            case 182 -> 46;
            case 183 -> 60;
            case 184 -> 72;
            case 185 -> 127;
            case 186 -> 75;
            case 187 -> 114;
            case 188 -> 54;
            case 189 -> 208;
            case 190 -> 78;
            case 191 -> 119;
            case 192 -> 209;
            case 193 -> 145;
            case 194 -> 159;
            case 195 -> 223;
            case 196 -> 177;
            case 197 -> 63;
            case 198 -> 81;
            case 199 -> 168;
            case 200 -> 93;
            case 201 -> 173;
            case 202 -> 252;
            case 203 -> 251;
            case 204 -> 197;
            case 205 -> 144;
            case 206 -> 121;
            case 207 -> 35;
            case 208 -> 70;
            case 209 -> 90;
            case 210 -> 88;
            case 211 -> 10;
            case 212 -> 53;
            case 213 -> 79;
            case 214 -> 165;
            case 215 -> 2;
            case 216 -> 3;
            case 217 -> 186;
            case 218 -> 240;
            case 219 -> 175;
            case 220 -> 30;
            case 221 -> 141;
            case 222 -> 21;
            case 223 -> 142;
            case 224 -> 33;
            case 225 -> 29;
            case 226 -> 224;
            case 227 -> 104;
            case 228 -> 178;
            case 229 -> 172;
            case 230 -> 24;
            case 231 -> 140;
            case 232 -> 83;
            case 233 -> 181;
            case 234 -> 62;
            case 235 -> 179;
            case 236 -> 84;
            case 237 -> 196;
            case 238 -> 153;
            case 239 -> 95;
            case 240 -> 61;
            case 241 -> 96;
            case 242 -> 116;
            case 243 -> 131;
            case 244 -> 132;
            case 245 -> 211;
            case 246 -> 233;
            case 247 -> 198;
            case 248 -> 164;
            case 249 -> 57;
            case 250 -> 202;
            case 251 -> 58;
            case 252 -> 247;
            case 253 -> 47;
            case 254 -> 71;
            default -> 103;
         };
         int var5 = (var1 & 0xFF) - var4;
         if (var5 < 0) {
            var5 += 256;
         }

         int var6 = ((var1 & 65535) >>> 8) - var4;
         if (var6 < 0) {
            var6 += 256;
         }

         for (int var7 = 0; var7 < var3.length; var7++) {
            int var8 = var7 % 2;
            char var10002 = var3[var7];
            if (var8 == 0) {
               var3[var7] = (char)(var10002 ^ var5);
               var5 = ((var5 >>> 3 | var5 << 5) ^ var3[var7]) & 0xFF;
            } else {
               var3[var7] = (char)(var10002 ^ var6);
               var6 = ((var6 >>> 3 | var6 << 5) ^ var3[var7]) & 0xFF;
            }
         }

         b[var2] = new String(var3).intern();
      }

      return b[var2];
   }

   @FunctionalInterface
   public interface g<T> {
      T O(InputStream var1) throws IOException;
   }

   record l(String proof, PublicKey issuer, Map<String, String> bindings) {
   }

   private record q(p_.e descriptor, byte[] bytes, int ordinal) {
   }

   private final class x extends ClassLoader {
      private final Set<String> F;

      x(ClassLoader parent, Set<String> featureNames) {
         super(parent);
         this.F = featureNames;
      }
   }
}
