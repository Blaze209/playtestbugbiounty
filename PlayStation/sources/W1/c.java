package W1;

import Z0.H;
import java.nio.ByteBuffer;
import p037c1.B;
import p037c1.C;
import p037c1.I;

/* JADX INFO: compiled from: SpliceInfoDecoder.java */
/* JADX INFO: loaded from: classes.dex */
public final class c extends P1.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C f10232a = new C();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final B f10233b = new B();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private I f10234c;

    @Override // P1.c
    protected H b(P1.b bVar, ByteBuffer byteBuffer) {
        H.b eVar;
        I i10 = this.f10234c;
        if (i10 == null || bVar.f6908C != i10.f()) {
            I i11 = new I(bVar.f36817y);
            this.f10234c = i11;
            i11.a(bVar.f36817y - bVar.f6908C);
        }
        byte[] bArrArray = byteBuffer.array();
        int iLimit = byteBuffer.limit();
        this.f10232a.S(bArrArray, iLimit);
        this.f10233b.o(bArrArray, iLimit);
        this.f10233b.r(39);
        long jH = (((long) this.f10233b.h(1)) << 32) | ((long) this.f10233b.h(32));
        this.f10233b.r(20);
        int iH = this.f10233b.h(12);
        int iH2 = this.f10233b.h(8);
        this.f10232a.V(14);
        if (iH2 == 0) {
            eVar = new e();
        } else if (iH2 == 255) {
            eVar = a.a(this.f10232a, iH, jH);
        } else if (iH2 == 4) {
            eVar = f.a(this.f10232a);
        } else if (iH2 != 5) {
            eVar = iH2 != 6 ? null : g.a(this.f10232a, jH, this.f10234c);
        } else {
            eVar = d.a(this.f10232a, jH, this.f10234c);
        }
        return eVar == null ? new H(new H.b[0]) : new H(eVar);
    }
}
