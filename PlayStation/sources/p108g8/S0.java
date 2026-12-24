package p108g8;

import java.io.IOException;
import p093f9.b;
import p093f9.c;
import p093f9.g;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes2.dex */
final class S0 implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f34427a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f34428b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private c f34429c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final O0 f34430d;

    S0(O0 o10) {
        this.f34430d = o10;
    }

    private final void b() {
        if (this.f34427a) {
            throw new b("Cannot encode a second value in the ValueEncoderContext");
        }
        this.f34427a = true;
    }

    final void a(c cVar, boolean z10) {
        this.f34427a = false;
        this.f34429c = cVar;
        this.f34428b = z10;
    }

    @Override // p093f9.g
    public final g d(String str) throws IOException {
        b();
        this.f34430d.f(this.f34429c, str, this.f34428b);
        return this;
    }

    @Override // p093f9.g
    public final g e(boolean z10) throws IOException {
        b();
        this.f34430d.g(this.f34429c, z10 ? 1 : 0, this.f34428b);
        return this;
    }
}
