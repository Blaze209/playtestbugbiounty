package O1;

import G1.InterfaceC0716q;
import G1.z;
import p037c1.C1774a;

/* JADX INFO: compiled from: StartOffsetExtractorInput.java */
/* JADX INFO: loaded from: classes.dex */
final class d extends z {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f6440b;

    public d(InterfaceC0716q interfaceC0716q, long j10) {
        super(interfaceC0716q);
        C1774a.a(interfaceC0716q.getPosition() >= j10);
        this.f6440b = j10;
    }

    @Override // G1.z, G1.InterfaceC0716q
    public long e() {
        return super.e() - this.f6440b;
    }

    @Override // G1.z, G1.InterfaceC0716q
    public long getLength() {
        return super.getLength() - this.f6440b;
    }

    @Override // G1.z, G1.InterfaceC0716q
    public long getPosition() {
        return super.getPosition() - this.f6440b;
    }
}
