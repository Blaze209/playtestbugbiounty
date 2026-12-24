package androidx.media3.exoplayer.hls;

import android.net.Uri;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import p037c1.C1774a;
import p085f1.H;
import p085f1.InterfaceC2176g;
import p085f1.m;
import p085f1.o;

/* JADX INFO: compiled from: Aes128DataSource.java */
/* JADX INFO: loaded from: classes.dex */
class a implements InterfaceC2176g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC2176g f17851a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f17852b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final byte[] f17853c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private CipherInputStream f17854d;

    public a(InterfaceC2176g interfaceC2176g, byte[] bArr, byte[] bArr2) {
        this.f17851a = interfaceC2176g;
        this.f17852b = bArr;
        this.f17853c = bArr2;
    }

    @Override // p085f1.InterfaceC2176g
    public final long a(o oVar) {
        try {
            Cipher cipherO = o();
            try {
                cipherO.init(2, new SecretKeySpec(this.f17852b, "AES"), new IvParameterSpec(this.f17853c));
                m mVar = new m(this.f17851a, oVar);
                this.f17854d = new CipherInputStream(mVar, cipherO);
                mVar.c();
                return -1L;
            } catch (InvalidAlgorithmParameterException | InvalidKeyException e10) {
                throw new RuntimeException(e10);
            }
        } catch (NoSuchAlgorithmException | NoSuchPaddingException e11) {
            throw new RuntimeException(e11);
        }
    }

    @Override // p085f1.InterfaceC2176g
    public void close() {
        if (this.f17854d != null) {
            this.f17854d = null;
            this.f17851a.close();
        }
    }

    @Override // p085f1.InterfaceC2176g
    public final Map<String, List<String>> h() {
        return this.f17851a.h();
    }

    @Override // p085f1.InterfaceC2176g
    public final void k(H h10) {
        C1774a.f(h10);
        this.f17851a.k(h10);
    }

    @Override // p085f1.InterfaceC2176g
    public final Uri m() {
        return this.f17851a.m();
    }

    protected Cipher o() {
        return Cipher.getInstance("AES/CBC/PKCS7Padding");
    }

    @Override // Z0.InterfaceC1267k
    public final int read(byte[] bArr, int i10, int i11) throws IOException {
        C1774a.f(this.f17854d);
        int i12 = this.f17854d.read(bArr, i10, i11);
        if (i12 < 0) {
            return -1;
        }
        return i12;
    }
}
