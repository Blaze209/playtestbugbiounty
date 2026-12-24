package p123h8;

import java.io.IOException;
import p093f9.b;
import p093f9.c;
import p093f9.g;

/* JADX INFO: renamed from: h8.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: classes2.dex */
final class C2743p implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f36348a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f36349b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private c f36350c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final C2715l f36351d;

    C2743p(C2715l c2715l) {
        this.f36351d = c2715l;
    }

    private final void b() {
        if (this.f36348a) {
            throw new b("Cannot encode a second value in the ValueEncoderContext");
        }
        this.f36348a = true;
    }

    final void a(c cVar, boolean z10) {
        this.f36348a = false;
        this.f36350c = cVar;
        this.f36349b = z10;
    }

    @Override // p093f9.g
    public final g d(String str) throws IOException {
        b();
        this.f36351d.f(this.f36350c, str, this.f36349b);
        return this;
    }

    @Override // p093f9.g
    public final g e(boolean z10) throws IOException {
        b();
        this.f36351d.g(this.f36350c, z10 ? 1 : 0, this.f36349b);
        return this;
    }
}
