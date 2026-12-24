package com.taluttasgiran.rnsecurestorage;

import android.content.Context;
import android.security.KeyPairGeneratorSpec;
import android.util.Log;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.math.BigInteger;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.cert.CertificateException;
import java.util.Calendar;
import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;
import javax.crypto.CipherOutputStream;
import javax.crypto.KeyGenerator;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import javax.security.auth.x500.X500Principal;

/* JADX INFO: compiled from: RNKeyStore.java */
/* JADX INFO: loaded from: classes2.dex */
public class a {
    private byte[] a(SecretKey secretKey, byte[] bArr) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException {
        Cipher cipher = Cipher.getInstance("AES/ECB/PKCS5Padding");
        cipher.init(2, secretKey);
        return b(cipher, bArr);
    }

    private byte[] b(Cipher cipher, byte[] bArr) throws IOException {
        CipherInputStream cipherInputStream = new CipherInputStream(new ByteArrayInputStream(bArr), cipher);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr2 = new byte[256];
        for (int i10 = cipherInputStream.read(bArr2); i10 != -1; i10 = cipherInputStream.read(bArr2)) {
            byteArrayOutputStream.write(bArr2, 0, i10);
        }
        return byteArrayOutputStream.toByteArray();
    }

    private byte[] c(PrivateKey privateKey, byte[] bArr) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException {
        Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
        cipher.init(2, privateKey);
        return b(cipher, bArr);
    }

    private byte[] d(SecretKey secretKey, String str) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException {
        Cipher cipher = Cipher.getInstance("AES/ECB/PKCS5Padding");
        cipher.init(1, secretKey);
        return e(cipher, str);
    }

    private byte[] e(Cipher cipher, String str) {
        return f(cipher, str.getBytes("UTF-8"));
    }

    private byte[] f(Cipher cipher, byte[] bArr) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        CipherOutputStream cipherOutputStream = new CipherOutputStream(byteArrayOutputStream, cipher);
        cipherOutputStream.write(bArr);
        cipherOutputStream.close();
        return byteArrayOutputStream.toByteArray();
    }

    private byte[] g(PublicKey publicKey, byte[] bArr) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException {
        Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
        cipher.init(1, publicKey);
        return f(cipher, bArr);
    }

    private KeyStore i() {
        try {
            try {
                return KeyStore.getInstance("AndroidKeyStore");
            } catch (Exception unused) {
                return KeyStore.getInstance("AndroidOpenSSL");
            }
        } catch (Exception unused2) {
            return KeyStore.getInstance("AndroidKeyStoreBCWorkaround");
        }
    }

    private PublicKey j(Context context, String str) throws NoSuchAlgorithmException, IOException, CertificateException, InvalidAlgorithmParameterException {
        KeyStore keyStoreI = i();
        keyStoreI.load(null);
        if (!keyStoreI.containsAlias(str) || keyStoreI.getCertificate(str) == null) {
            Log.i("RNSecureStorage", "no existing asymmetric keys for alias");
            Calendar calendar = Calendar.getInstance();
            Calendar calendar2 = Calendar.getInstance();
            calendar2.add(1, 50);
            KeyPairGeneratorSpec keyPairGeneratorSpecBuild = new KeyPairGeneratorSpec.Builder(context).setAlias(str).setSubject(new X500Principal("CN=" + str)).setSerialNumber(BigInteger.ONE).setStartDate(calendar.getTime()).setEndDate(calendar2.getTime()).build();
            KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("RSA", keyStoreI.getProvider());
            keyPairGenerator.initialize(keyPairGeneratorSpecBuild);
            keyPairGenerator.generateKeyPair();
            Log.i("RNSecureStorage", "created new asymmetric keys for alias");
        }
        return keyStoreI.getCertificate(str).getPublicKey();
    }

    private SecretKey k(Context context, String str) throws NoSuchAlgorithmException, IOException, CertificateException, InvalidAlgorithmParameterException {
        try {
            return n(context, str);
        } catch (FileNotFoundException unused) {
            Log.i("RNSecureStorage", "no existing symmetric key for alias");
            KeyGenerator keyGenerator = KeyGenerator.getInstance("AES");
            keyGenerator.init(256);
            SecretKey secretKeyGenerateKey = keyGenerator.generateKey();
            c.c(context, "SKS_KEY_FILE" + str, g(j(context, str), secretKeyGenerateKey.getEncoded()));
            Log.i("RNSecureStorage", "created new symmetric keys for alias");
            return secretKeyGenerateKey;
        }
    }

    private PrivateKey m(String str) throws NoSuchAlgorithmException, IOException, CertificateException {
        KeyStore keyStoreI = i();
        keyStoreI.load(null);
        return (PrivateKey) keyStoreI.getKey(str, null);
    }

    private SecretKey n(Context context, String str) throws IOException {
        return new SecretKeySpec(c(m(str), c.b(context, "SKS_KEY_FILE" + str)), "AES/ECB/PKCS5Padding");
    }

    public boolean h(Context context, String str) {
        return c.a(context, "SKS_DATA_FILE" + str);
    }

    public String l(Context context, String str) throws IOException {
        return new String(a(n(context, str), c.b(context, "SKS_DATA_FILE" + str)), "UTF-8");
    }

    public void o(Context context, String str, String str2) throws IOException {
        c.c(context, "SKS_DATA_FILE" + str, d(k(context, str), str2));
    }
}
