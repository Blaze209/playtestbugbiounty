package p246pb;

import android.annotation.SuppressLint;
import android.content.Context;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Base64;
import java.nio.charset.StandardCharsets;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.spec.InvalidKeySpecException;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: ObfuscatorVer1.java */
/* JADX INFO: loaded from: classes2.dex */
class c extends a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final SecureRandom f43267d = new SecureRandom();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f43268a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Cipher f43269b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Cipher f43270c = null;

    public c(Context context) {
        this.f43268a = context;
    }

    private Cipher e(int i10, byte[] bArr, byte[] bArr2) {
        if (i10 == 2) {
            if (this.f43269b == null) {
                this.f43269b = f(bArr2, bArr, 2);
            }
            return this.f43269b;
        }
        if (this.f43270c == null) {
            this.f43270c = f(bArr2, bArr, 1);
        }
        return this.f43270c;
    }

    private Cipher f(byte[] bArr, byte[] bArr2, int i10) {
        try {
            String strK = k();
            if (TextUtils.isEmpty(strK)) {
                return null;
            }
            String packageName = j().getPackageName();
            String strValueOf = String.valueOf(i());
            SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("PBEWITHSHAAND256BITAES-CBC-BC");
            char[] charArray = (strK + strValueOf + packageName).toCharArray();
            PBEKeySpec pBEKeySpec = new PBEKeySpec(charArray, bArr, 16, 256);
            Arrays.fill(charArray, (char) 0);
            SecretKeySpec secretKeySpec = new SecretKeySpec(secretKeyFactory.generateSecret(pBEKeySpec).getEncoded(), "AES");
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            cipher.init(i10, secretKeySpec, new IvParameterSpec(bArr2));
            return cipher;
        } catch (InvalidAlgorithmParameterException | InvalidKeyException | NoSuchAlgorithmException | InvalidKeySpecException | NoSuchPaddingException unused) {
            return null;
        }
    }

    private byte[] g() {
        byte[] bArr = new byte[16];
        f43267d.nextBytes(bArr);
        return bArr;
    }

    private byte[] h() {
        byte[] bArr = new byte[20];
        f43267d.nextBytes(bArr);
        return bArr;
    }

    private int i() {
        return j().getApplicationInfo().uid;
    }

    private Context j() {
        return this.f43268a;
    }

    @SuppressLint({"HardwareIds"})
    private String k() {
        return Settings.Secure.getString(j().getContentResolver(), "android_id");
    }

    @Override // p246pb.a
    public String a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        byte[] bArrDecode = Base64.decode(str, 2);
        byte[] bArr = new byte[16];
        byte[] bArr2 = new byte[20];
        int length = bArrDecode.length - 36;
        if (length <= 0) {
            return null;
        }
        byte[] bArr3 = new byte[length];
        System.arraycopy(bArrDecode, 0, bArr, 0, 16);
        System.arraycopy(bArrDecode, 16, bArr2, 0, 20);
        System.arraycopy(bArrDecode, 36, bArr3, 0, length);
        try {
            Cipher cipherE = e(2, bArr, bArr2);
            if (cipherE != null) {
                return new String(cipherE.doFinal(bArr3), StandardCharsets.UTF_8);
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // p246pb.a
    public void b() {
        this.f43269b = null;
        this.f43270c = null;
    }

    @Override // p246pb.a
    public int c() {
        return 1;
    }

    @Override // p246pb.a
    public String d(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        byte[] bArrG = g();
        byte[] bArrH = h();
        try {
            byte[] bytes = str.getBytes(StandardCharsets.UTF_8);
            Cipher cipherE = e(1, bArrG, bArrH);
            if (cipherE == null) {
                return null;
            }
            byte[] bArrDoFinal = cipherE.doFinal(bytes);
            byte[] bArr = new byte[bArrDoFinal.length + 36];
            System.arraycopy(bArrG, 0, bArr, 0, 16);
            System.arraycopy(bArrH, 0, bArr, 16, 20);
            System.arraycopy(bArrDoFinal, 0, bArr, 36, bArrDoFinal.length);
            return Base64.encodeToString(bArr, 2);
        } catch (Throwable unused) {
            return null;
        }
    }
}
