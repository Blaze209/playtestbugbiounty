package G1;

import java.io.EOFException;

/* JADX INFO: compiled from: Id3Peeker.java */
/* JADX INFO: loaded from: classes.dex */
public final class D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p037c1.C f2703a = new p037c1.C(10);

    public Z0.H a(InterfaceC0716q interfaceC0716q, U1.h.a aVar) {
        Z0.H hE = null;
        int i10 = 0;
        while (true) {
            try {
                interfaceC0716q.n(this.f2703a.e(), 0, 10);
                this.f2703a.U(0);
                if (this.f2703a.K() != 4801587) {
                    break;
                }
                this.f2703a.V(3);
                int iG = this.f2703a.G();
                int i11 = iG + 10;
                if (hE == null) {
                    byte[] bArr = new byte[i11];
                    System.arraycopy(this.f2703a.e(), 0, bArr, 0, 10);
                    interfaceC0716q.n(bArr, 10, iG);
                    hE = new U1.h(aVar).e(bArr, i11);
                } else {
                    interfaceC0716q.f(iG);
                }
                i10 += i11;
            } catch (EOFException unused) {
            }
        }
        interfaceC0716q.i();
        interfaceC0716q.f(i10);
        return hE;
    }
}
