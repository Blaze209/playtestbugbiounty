package p386z1;

import G1.C0706g;
import G1.InterfaceC0716q;
import G1.O;
import Z0.C1276u;
import java.util.List;
import p054d2.r;
import p161k1.B1;

/* JADX INFO: compiled from: ChunkExtractor.java */
/* JADX INFO: loaded from: classes.dex */
public interface f {

    /* JADX INFO: compiled from: ChunkExtractor.java */
    public interface b {
        O e(int i10, int i11);
    }

    boolean a(InterfaceC0716q interfaceC0716q);

    C1276u[] b();

    void c(b bVar, long j10, long j11);

    C0706g d();

    void release();

    /* JADX INFO: compiled from: ChunkExtractor.java */
    public interface a {
        f d(int i10, C1276u c1276u, boolean z10, List<C1276u> list, O o10, B1 b10);

        default a a(r.a aVar) {
            return this;
        }

        default a b(boolean z10) {
            return this;
        }

        default C1276u c(C1276u c1276u) {
            return c1276u;
        }
    }
}
