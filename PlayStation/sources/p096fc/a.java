package p096fc;

import android.os.Build;
import android.util.Base64;
import java.io.UnsupportedEncodingException;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.KeyGenerator;
import javax.crypto.Mac;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: AesCbcWithIntegrity.java */
/* JADX INFO: loaded from: classes2.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final AtomicBoolean f33624a = new AtomicBoolean(false);

    /* JADX INFO: compiled from: AesCbcWithIntegrity.java */
    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private SecretKey f33629a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private SecretKey f33630b;

        public c(SecretKey secretKey, SecretKey secretKey2) {
            c(secretKey);
            d(secretKey2);
        }

        public SecretKey a() {
            return this.f33629a;
        }

        public SecretKey b() {
            return this.f33630b;
        }

        public void c(SecretKey secretKey) {
            this.f33629a = secretKey;
        }

        public void d(SecretKey secretKey) {
            this.f33630b = secretKey;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            c cVar = (c) obj;
            return this.f33630b.equals(cVar.f33630b) && this.f33629a.equals(cVar.f33629a);
        }

        public int hashCode() {
            return ((this.f33629a.hashCode() + 31) * 31) + this.f33630b.hashCode();
        }

        public String toString() {
            return Base64.encodeToString(a().getEncoded(), 2) + ":" + Base64.encodeToString(b().getEncoded(), 2);
        }
    }

    public static boolean a(byte[] bArr, byte[] bArr2) {
        if (bArr.length != bArr2.length) {
            return false;
        }
        int i10 = 0;
        for (int i11 = 0; i11 < bArr.length; i11++) {
            i10 |= bArr[i11] ^ bArr2[i11];
        }
        return i10 == 0;
    }

    private static byte[] b(byte[] bArr, int i10, int i11) {
        int i12 = i11 - i10;
        byte[] bArr2 = new byte[i12];
        System.arraycopy(bArr, i10, bArr2, 0, i12);
        return bArr2;
    }

    public static byte[] c(C0397a c0397a, c cVar) throws GeneralSecurityException {
        if (!a(n(C0397a.d(c0397a.b(), c0397a.a()), cVar.b()), c0397a.c())) {
            throw new GeneralSecurityException("MAC stored in civ does not match computed MAC.");
        }
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        cipher.init(2, cVar.a(), new IvParameterSpec(c0397a.b()));
        return cipher.doFinal(c0397a.a());
    }

    public static String d(C0397a c0397a, c cVar) {
        return e(c0397a, cVar, "UTF-8");
    }

    public static String e(C0397a c0397a, c cVar, String str) {
        return new String(c(c0397a, cVar), str);
    }

    public static C0397a f(String str, c cVar) {
        return g(str, cVar, "UTF-8");
    }

    public static C0397a g(String str, c cVar, String str2) {
        return h(str.getBytes(str2), cVar);
    }

    public static C0397a h(byte[] bArr, c cVar) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        byte[] bArrJ = j();
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        cipher.init(1, cVar.a(), new IvParameterSpec(bArrJ));
        byte[] iv = cipher.getIV();
        byte[] bArrDoFinal = cipher.doFinal(bArr);
        return new C0397a(bArrDoFinal, iv, n(C0397a.d(iv, bArrDoFinal), cVar.b()));
    }

    private static void i() {
        AtomicBoolean atomicBoolean = f33624a;
        if (atomicBoolean.get()) {
            return;
        }
        synchronized (b.class) {
            try {
                if (!atomicBoolean.get()) {
                    b.a();
                    atomicBoolean.set(true);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static byte[] j() {
        return p(16);
    }

    public static c k() throws NoSuchAlgorithmException {
        i();
        KeyGenerator keyGenerator = KeyGenerator.getInstance("AES");
        keyGenerator.init(128);
        return new c(keyGenerator.generateKey(), new SecretKeySpec(p(32), "HmacSHA256"));
    }

    public static c l(String str, byte[] bArr) {
        return m(str, bArr, 10000);
    }

    public static c m(String str, byte[] bArr, int i10) {
        i();
        byte[] encoded = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA1").generateSecret(new PBEKeySpec(str.toCharArray(), bArr, i10, 384)).getEncoded();
        return new c(new SecretKeySpec(b(encoded, 0, 16), "AES"), new SecretKeySpec(b(encoded, 16, 48), "HmacSHA256"));
    }

    public static byte[] n(byte[] bArr, SecretKey secretKey) throws NoSuchAlgorithmException, InvalidKeyException {
        Mac mac = Mac.getInstance("HmacSHA256");
        mac.init(secretKey);
        return mac.doFinal(bArr);
    }

    public static c o(String str) throws InvalidKeyException {
        String[] strArrSplit = str.split(":");
        if (strArrSplit.length != 2) {
            throw new IllegalArgumentException("Cannot parse aesKey:hmacKey");
        }
        byte[] bArrDecode = Base64.decode(strArrSplit[0], 2);
        if (bArrDecode.length != 16) {
            throw new InvalidKeyException("Base64 decoded key is not 128 bytes");
        }
        byte[] bArrDecode2 = Base64.decode(strArrSplit[1], 2);
        if (bArrDecode2.length == 32) {
            return new c(new SecretKeySpec(bArrDecode, 0, bArrDecode.length, "AES"), new SecretKeySpec(bArrDecode2, "HmacSHA256"));
        }
        throw new InvalidKeyException("Base64 decoded key is not 256 bytes");
    }

    private static byte[] p(int i10) {
        i();
        byte[] bArr = new byte[i10];
        SecureRandom.getInstance("SHA1PRNG").nextBytes(bArr);
        return bArr;
    }

    /* JADX INFO: renamed from: fc.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AesCbcWithIntegrity.java */
    public static class C0397a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final byte[] f33625a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final byte[] f33626b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final byte[] f33627c;

        public C0397a(byte[] bArr, byte[] bArr2, byte[] bArr3) {
            byte[] bArr4 = new byte[bArr.length];
            this.f33625a = bArr4;
            System.arraycopy(bArr, 0, bArr4, 0, bArr.length);
            byte[] bArr5 = new byte[bArr2.length];
            this.f33626b = bArr5;
            System.arraycopy(bArr2, 0, bArr5, 0, bArr2.length);
            byte[] bArr6 = new byte[bArr3.length];
            this.f33627c = bArr6;
            System.arraycopy(bArr3, 0, bArr6, 0, bArr3.length);
        }

        public static byte[] d(byte[] bArr, byte[] bArr2) {
            byte[] bArr3 = new byte[bArr.length + bArr2.length];
            System.arraycopy(bArr, 0, bArr3, 0, bArr.length);
            System.arraycopy(bArr2, 0, bArr3, bArr.length, bArr2.length);
            return bArr3;
        }

        public byte[] a() {
            return this.f33625a;
        }

        public byte[] b() {
            return this.f33626b;
        }

        public byte[] c() {
            return this.f33627c;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            C0397a c0397a = (C0397a) obj;
            return Arrays.equals(this.f33625a, c0397a.f33625a) && Arrays.equals(this.f33626b, c0397a.f33626b) && Arrays.equals(this.f33627c, c0397a.f33627c);
        }

        public int hashCode() {
            return ((((Arrays.hashCode(this.f33625a) + 31) * 31) + Arrays.hashCode(this.f33626b)) * 31) + Arrays.hashCode(this.f33627c);
        }

        public String toString() {
            String strEncodeToString = Base64.encodeToString(this.f33626b, 2);
            String strEncodeToString2 = Base64.encodeToString(this.f33625a, 2);
            return String.format(strEncodeToString + ":" + Base64.encodeToString(this.f33627c, 2) + ":" + strEncodeToString2, new Object[0]);
        }

        public C0397a(String str) {
            String[] strArrSplit = str.split(":");
            if (strArrSplit.length == 3) {
                this.f33626b = Base64.decode(strArrSplit[0], 2);
                this.f33627c = Base64.decode(strArrSplit[1], 2);
                this.f33625a = Base64.decode(strArrSplit[2], 2);
                return;
            }
            throw new IllegalArgumentException("Cannot parse iv:ciphertext:mac");
        }
    }

    /* JADX INFO: compiled from: AesCbcWithIntegrity.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final byte[] f33628a = c();

        private b() {
        }

        public static void a() {
            b();
            e();
        }

        private static byte[] c() {
            StringBuilder sb2 = new StringBuilder();
            String str = Build.FINGERPRINT;
            if (str != null) {
                sb2.append(str);
            }
            String strD = d();
            if (strD != null) {
                sb2.append(strD);
            }
            try {
                return sb2.toString().getBytes("UTF-8");
            } catch (UnsupportedEncodingException unused) {
                throw new RuntimeException("UTF-8 encoding not supported");
            }
        }

        private static String d() {
            try {
                return (String) Build.class.getField("SERIAL").get(null);
            } catch (Exception unused) {
                return null;
            }
        }

        private static void b() {
        }

        private static void e() {
        }
    }
}
