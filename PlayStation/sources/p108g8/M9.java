package p108g8;

import M7.C0860j;
import java.io.UnsupportedEncodingException;
import p124h9.d;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes2.dex */
public final class M9 implements InterfaceC2626y9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final W6 f34365a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private U8 f34366b = new U8();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f34367c;

    private M9(W6 w10, int i10) {
        this.f34365a = w10;
        W9.a();
        this.f34367c = i10;
    }

    public static InterfaceC2626y9 d(W6 w10) {
        return new M9(w10, 0);
    }

    public static InterfaceC2626y9 e(W6 w10, int i10) {
        return new M9(w10, 1);
    }

    @Override // p108g8.InterfaceC2626y9
    public final byte[] a(int i10, boolean z10) {
        this.f34366b.f(Boolean.valueOf(1 == (i10 ^ 1)));
        this.f34366b.e(Boolean.FALSE);
        this.f34365a.i(this.f34366b.m());
        try {
            W9.a();
            if (i10 == 0) {
                return new d().j(N5.f34372a).k(true).i().b(this.f34365a.j()).getBytes("utf-8");
            }
            Y6 y6J = this.f34365a.j();
            Q0 q10 = new Q0();
            N5.f34372a.a(q10);
            return q10.b().a(y6J);
        } catch (UnsupportedEncodingException e10) {
            throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e10);
        }
    }

    @Override // p108g8.InterfaceC2626y9
    public final InterfaceC2626y9 b(V6 v10) {
        this.f34365a.f(v10);
        return this;
    }

    @Override // p108g8.InterfaceC2626y9
    public final InterfaceC2626y9 c(U8 u10) {
        this.f34366b = u10;
        return this;
    }

    @Override // p108g8.InterfaceC2626y9
    public final String k() {
        W8 w8G = this.f34365a.j().g();
        return (w8G == null || r.b(w8G.k())) ? "NA" : (String) C0860j.l(w8G.k());
    }

    @Override // p108g8.InterfaceC2626y9
    public final int zza() {
        return this.f34367c;
    }
}
