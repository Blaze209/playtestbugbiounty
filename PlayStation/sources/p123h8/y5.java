package p123h8;

import M7.C0860j;
import java.io.UnsupportedEncodingException;
import p124h9.d;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class y5 implements InterfaceC2749p5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final G3 f36636a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private K4 f36637b = new K4();

    private y5(G3 g10, int i10) {
        this.f36636a = g10;
        K5.a();
    }

    public static InterfaceC2749p5 d(G3 g10) {
        return new y5(g10, 0);
    }

    @Override // p123h8.InterfaceC2749p5
    public final InterfaceC2749p5 a(K4 k10) {
        this.f36637b = k10;
        return this;
    }

    @Override // p123h8.InterfaceC2749p5
    public final InterfaceC2749p5 b(F3 f10) {
        this.f36636a.c(f10);
        return this;
    }

    @Override // p123h8.InterfaceC2749p5
    public final byte[] c(int i10, boolean z10) {
        this.f36637b.f(Boolean.valueOf(1 == (i10 ^ 1)));
        this.f36637b.e(Boolean.FALSE);
        this.f36636a.e(this.f36637b.m());
        try {
            K5.a();
            if (i10 == 0) {
                return new d().j(N2.f35947a).k(true).i().b(this.f36636a.f()).getBytes("utf-8");
            }
            I3 i3F = this.f36636a.f();
            C2729n c2729n = new C2729n();
            N2.f35947a.a(c2729n);
            return c2729n.b().a(i3F);
        } catch (UnsupportedEncodingException e10) {
            throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e10);
        }
    }

    @Override // p123h8.InterfaceC2749p5
    public final String l() {
        N4 n4C = this.f36636a.f().c();
        return (n4C == null || C2690h2.b(n4C.k())) ? "NA" : (String) C0860j.l(n4C.k());
    }
}
