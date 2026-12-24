package p017ae;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.h;
import p262qc.E;
import p352wc.d;
import p352wc.e;
import p352wc.g;
import p367xc.b;

/* JADX INFO: compiled from: Delay.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0018\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0086@¢\u0006\u0004\b\u0003\u0010\u0004\"\u0018\u0010\t\u001a\u00020\u0006*\u00020\u00058@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"", "timeMillis", "Lqc/E;", "a", "(JLwc/d;)Ljava/lang/Object;", "Lwc/g;", "Lae/W;", "b", "(Lwc/g;)Lae/W;", "delay", "kotlinx-coroutines-core"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class X {
    public static final Object a(long j10, d<? super E> dVar) {
        if (j10 <= 0) {
            return E.f45250a;
        }
        C1321n c1321n = new C1321n(b.c(dVar), 1);
        c1321n.F();
        if (j10 < Long.MAX_VALUE) {
            b(c1321n.getContext()).v0(j10, c1321n);
        }
        Object objZ = c1321n.z();
        if (objZ == b.e()) {
            h.c(dVar);
        }
        return objZ == b.e() ? objZ : E.f45250a;
    }

    public static final W b(g gVar) {
        g.b bVarB = gVar.b(e.INSTANCE);
        W w10 = bVarB instanceof W ? (W) bVarB : null;
        return w10 == null ? T.a() : w10;
    }
}
