package p178l3;

import kotlin.Metadata;
import ze.C3376h;
import ze.InterfaceC3375g;

/* JADX INFO: compiled from: utils.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\u001a+\u0010\u0006\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lze/g;", "Lze/h;", "bytes", "", "fromIndex", "toIndex", "a", "(Lze/g;Lze/h;JJ)J", "coil-svg_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class e {
    public static final long a(InterfaceC3375g interfaceC3375g, C3376h c3376h, long j10, long j11) {
        if (c3376h.I() <= 0) {
            throw new IllegalArgumentException("bytes is empty");
        }
        byte bK = c3376h.k(0);
        long jI = j11 - ((long) c3376h.I());
        long j12 = j10;
        while (j12 < jI) {
            long jF0 = interfaceC3375g.f0(bK, j12, jI);
            if (jF0 == -1 || interfaceC3375g.W0(jF0, c3376h)) {
                return jF0;
            }
            j12 = jF0 + 1;
        }
        return -1L;
    }
}
