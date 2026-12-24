package Ua;

import android.content.Context;
import android.util.Base64;
import com.sony.sie.metropolis.secure.SecureKey;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: Cryptor.java */
/* JADX INFO: loaded from: classes2.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SecureKey f9535a = new SecureKey();

    public String a(String str) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        byte[] bArrD = this.f9535a.d(Base64.decode(str, 0));
        byte[] bArrB = this.f9535a.b();
        byte[] bArrA = this.f9535a.a();
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArrB, "AES");
        IvParameterSpec ivParameterSpec = new IvParameterSpec(bArrA);
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        cipher.init(2, secretKeySpec, ivParameterSpec);
        return new String(cipher.doFinal(bArrD));
    }

    public void b(Context context) {
        this.f9535a.c(context);
    }
}
