package androidx.media3.exoplayer.dash;

import B1.z;
import C1.m;
import Z0.C1276u;
import java.util.List;
import p054d2.r;
import p085f1.H;
import p161k1.B1;
import p386z1.i;

/* JADX INFO: compiled from: DashChunkSource.java */
/* JADX INFO: loaded from: classes.dex */
public interface a extends i {
    void c(z zVar);

    void e(p206n1.c cVar, int i10);

    /* JADX INFO: renamed from: androidx.media3.exoplayer.dash.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DashChunkSource.java */
    public interface InterfaceC0232a {
        a d(m mVar, p206n1.c cVar, p191m1.b bVar, int i10, int[] iArr, z zVar, int i11, long j10, boolean z10, List<C1276u> list, f.c cVar2, H h10, B1 b10, C1.e eVar);

        default InterfaceC0232a a(r.a aVar) {
            return this;
        }

        default InterfaceC0232a b(boolean z10) {
            return this;
        }

        default C1276u c(C1276u c1276u) {
            return c1276u;
        }
    }
}
