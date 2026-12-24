package p359x4;

import android.util.Base64;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.cert.Certificate;

/* JADX INFO: compiled from: PublicKeyPin.java */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f49518a;

    public d(Certificate certificate) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            messageDigest.reset();
            this.f49518a = Base64.encodeToString(messageDigest.digest(certificate.getPublicKey().getEncoded()), 0).trim();
        } catch (NoSuchAlgorithmException unused) {
            throw new IllegalStateException("Should never happen");
        }
    }

    public boolean equals(Object obj) {
        return (obj instanceof d) && obj.toString().equals(toString());
    }

    public int hashCode() {
        return this.f49518a.hashCode();
    }

    public String toString() {
        return this.f49518a;
    }

    public d(String str) {
        if (Base64.decode(str, 0).length == 32) {
            this.f49518a = str.trim();
            return;
        }
        throw new IllegalArgumentException("Invalid pin: length is not 32 bytes");
    }
}
