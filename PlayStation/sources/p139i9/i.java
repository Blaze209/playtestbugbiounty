package p139i9;

import java.io.IOException;
import p093f9.b;
import p093f9.c;
import p093f9.g;

/* JADX INFO: compiled from: ProtobufValueEncoderContext.java */
/* JADX INFO: loaded from: classes2.dex */
class i implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f37058a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f37059b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private c f37060c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final f f37061d;

    i(f fVar) {
        this.f37061d = fVar;
    }

    private void a() {
        if (this.f37058a) {
            throw new b("Cannot encode a second value in the ValueEncoderContext");
        }
        this.f37058a = true;
    }

    void b(c cVar, boolean z10) {
        this.f37058a = false;
        this.f37060c = cVar;
        this.f37059b = z10;
    }

    @Override // p093f9.g
    public g d(String str) throws IOException {
        a();
        this.f37061d.g(this.f37060c, str, this.f37059b);
        return this;
    }

    @Override // p093f9.g
    public g e(boolean z10) {
        a();
        this.f37061d.l(this.f37060c, z10, this.f37059b);
        return this;
    }
}
