package p092f8;

import M7.C0860j;
import java.io.UnsupportedEncodingException;
import p124h9.d;

/* JADX INFO: compiled from: com.google.mlkit:language-id-common@@16.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class W4 implements L4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C2231i3 f32819a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private C2256m4 f32820b = new C2256m4();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f32821c;

    private W4(C2231i3 c2231i3, int i10) {
        this.f32819a = c2231i3;
        f5.a();
        this.f32821c = i10;
    }

    public static L4 d(C2231i3 c2231i3) {
        return new W4(c2231i3, 0);
    }

    public static L4 e(C2231i3 c2231i3, int i10) {
        return new W4(c2231i3, 1);
    }

    @Override // p092f8.L4
    public final byte[] a(int i10, boolean z10) {
        this.f32820b.f(Boolean.valueOf(1 == (i10 ^ 1)));
        this.f32820b.e(Boolean.FALSE);
        this.f32819a.f(this.f32820b.m());
        try {
            f5.a();
            if (i10 == 0) {
                return new d().j(C2295t2.f33567a).k(true).i().b(this.f32819a.g()).getBytes("utf-8");
            }
            C2249l3 c2249l3G = this.f32819a.g();
            r rVar = new r();
            C2295t2.f33567a.a(rVar);
            return rVar.b().a(c2249l3G);
        } catch (UnsupportedEncodingException e10) {
            throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e10);
        }
    }

    @Override // p092f8.L4
    public final L4 b(C2256m4 c2256m4) {
        this.f32820b = c2256m4;
        return this;
    }

    @Override // p092f8.L4
    public final L4 c(EnumC2225h3 enumC2225h3) {
        this.f32819a.d(enumC2225h3);
        return this;
    }

    @Override // p092f8.L4
    public final String k() {
        C2268o4 c2268o4D = this.f32819a.g().d();
        return (c2268o4D == null || K4.b(c2268o4D.k())) ? "NA" : (String) C0860j.l(c2268o4D.k());
    }

    @Override // p092f8.L4
    public final int zza() {
        return this.f32821c;
    }
}
