package G1;

import Z0.C1276u;
import Z0.InterfaceC1267k;
import java.io.EOFException;

/* JADX INFO: renamed from: G1.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DiscardingTrackOutput.java */
/* JADX INFO: loaded from: classes.dex */
public final class C0712m implements O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f2872a = new byte[4096];

    @Override // G1.O
    public void c(p037c1.C c10, int i10, int i11) {
        c10.V(i10);
    }

    @Override // G1.O
    public int e(InterfaceC1267k interfaceC1267k, int i10, boolean z10, int i11) throws EOFException {
        int i12 = interfaceC1267k.read(this.f2872a, 0, Math.min(this.f2872a.length, i10));
        if (i12 != -1) {
            return i12;
        }
        if (z10) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // G1.O
    public void f(C1276u c1276u) {
    }

    @Override // G1.O
    public void a(long j10, int i10, int i11, int i12, O.a aVar) {
    }
}
