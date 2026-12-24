package p092f8;

import java.io.IOException;
import p093f9.b;
import p093f9.c;
import p093f9.g;

/* JADX INFO: renamed from: f8.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:language-id-common@@16.1.0 */
/* JADX INFO: loaded from: classes2.dex */
final class C2292t implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f33552a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f33553b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private c f33554c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final C2269p f33555d;

    C2292t(C2269p c2269p) {
        this.f33555d = c2269p;
    }

    private final void b() {
        if (this.f33552a) {
            throw new b("Cannot encode a second value in the ValueEncoderContext");
        }
        this.f33552a = true;
    }

    final void a(c cVar, boolean z10) {
        this.f33552a = false;
        this.f33554c = cVar;
        this.f33553b = z10;
    }

    @Override // p093f9.g
    public final g d(String str) throws IOException {
        b();
        this.f33555d.f(this.f33554c, str, this.f33553b);
        return this;
    }

    @Override // p093f9.g
    public final g e(boolean z10) throws IOException {
        b();
        this.f33555d.g(this.f33554c, z10 ? 1 : 0, this.f33553b);
        return this;
    }
}
