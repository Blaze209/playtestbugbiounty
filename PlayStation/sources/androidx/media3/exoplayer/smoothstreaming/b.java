package androidx.media3.exoplayer.smoothstreaming;

import B1.z;
import C1.e;
import C1.m;
import Z0.C1276u;
import p054d2.r;
import p085f1.H;
import p386z1.i;

/* JADX INFO: compiled from: SsChunkSource.java */
/* JADX INFO: loaded from: classes.dex */
public interface b extends i {
    void c(z zVar);

    void h(p341w1.a aVar);

    /* JADX INFO: compiled from: SsChunkSource.java */
    public interface a {
        b d(m mVar, p341w1.a aVar, int i10, z zVar, H h10, e eVar);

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
