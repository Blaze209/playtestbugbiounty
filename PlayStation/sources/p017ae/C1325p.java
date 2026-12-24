package p017ae;

import kotlin.Metadata;
import p082ee.C2165h;
import p352wc.d;

/* JADX INFO: renamed from: ae.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CancellableContinuation.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a'\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a)\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t\"\u0004\b\u0000\u0010\u00002\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007H\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a\u001f\u0010\u000e\u001a\u00020\u0004*\u0006\u0012\u0002\b\u00030\u00012\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"T", "Lae/l;", "Lae/k;", "handler", "Lqc/E;", "c", "(Lae/l;Lae/k;)V", "Lwc/d;", "delegate", "Lae/n;", "b", "(Lwc/d;)Lae/n;", "Lae/d0;", "handle", "a", "(Lae/l;Lae/d0;)V", "kotlinx-coroutines-core"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class C1325p {
    public static final void a(InterfaceC1317l<?> interfaceC1317l, InterfaceC1302d0 interfaceC1302d0) {
        c(interfaceC1317l, new C1304e0(interfaceC1302d0));
    }

    public static final <T> C1321n<T> b(d<? super T> dVar) {
        if (!(dVar instanceof C2165h)) {
            return new C1321n<>(dVar, 1);
        }
        C1321n<T> c1321nN = ((C2165h) dVar).n();
        if (c1321nN != null) {
            if (!c1321nN.P()) {
                c1321nN = null;
            }
            if (c1321nN != null) {
                return c1321nN;
            }
        }
        return new C1321n<>(dVar, 2);
    }

    public static final <T> void c(InterfaceC1317l<? super T> interfaceC1317l, InterfaceC1315k interfaceC1315k) {
        if (!(interfaceC1317l instanceof C1321n)) {
            throw new UnsupportedOperationException("third-party implementation of CancellableContinuation is not supported");
        }
        ((C1321n) interfaceC1317l).I(interfaceC1315k);
    }
}
