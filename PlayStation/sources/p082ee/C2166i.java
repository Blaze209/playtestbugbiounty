package p082ee;

import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import p017ae.AbstractC1308g0;
import p017ae.C;
import p017ae.H;
import p017ae.InterfaceC1341x0;
import p017ae.T0;
import p017ae.W0;
import p262qc.E;
import p262qc.o;
import p262qc.p;
import p352wc.d;
import p352wc.g;

/* JADX INFO: renamed from: ee.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DispatchedContinuation.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a-\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\"\u0014\u0010\n\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t\"\u0014\u0010\u000b\u001a\u00020\u00078\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\t¨\u0006\f"}, d2 = {"T", "Lwc/d;", "Lqc/o;", "result", "Lqc/E;", "b", "(Lwc/d;Ljava/lang/Object;)V", "Lee/A;", "a", "Lee/A;", "UNDEFINED", "REUSABLE_CLAIMED", "kotlinx-coroutines-core"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class C2166i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final A f32298a = new A("UNDEFINED");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final A f32299b = new A("REUSABLE_CLAIMED");

    public static final <T> void b(d<? super T> dVar, Object obj) {
        if (!(dVar instanceof C2165h)) {
            dVar.resumeWith(obj);
            return;
        }
        C2165h c2165h = (C2165h) dVar;
        Object objB = C.b(obj);
        if (c2165h.dispatcher.K1(c2165h.getContext())) {
            c2165h._state = objB;
            c2165h.resumeMode = 1;
            c2165h.dispatcher.J1(c2165h.getContext(), c2165h);
            return;
        }
        AbstractC1308g0 abstractC1308g0B = T0.f13457a.b();
        if (abstractC1308g0B.U1()) {
            c2165h._state = objB;
            c2165h.resumeMode = 1;
            abstractC1308g0B.Q1(c2165h);
            return;
        }
        abstractC1308g0B.S1(true);
        try {
            InterfaceC1341x0 interfaceC1341x0 = (InterfaceC1341x0) c2165h.getContext().b(InterfaceC1341x0.INSTANCE);
            if (interfaceC1341x0 == null || interfaceC1341x0.c()) {
                d<T> dVar2 = c2165h.continuation;
                Object obj2 = c2165h.countOrElement;
                g context = dVar2.getContext();
                Object objI = H.i(context, obj2);
                W0<?> w0M = objI != H.f32277a ? H.m(dVar2, context, objI) : null;
                try {
                    c2165h.continuation.resumeWith(obj);
                    E e10 = E.f45250a;
                    if (w0M == null || w0M.z0()) {
                        H.f(context, objI);
                    }
                } catch (Throwable th) {
                    if (w0M == null || w0M.z0()) {
                        H.f(context, objI);
                    }
                    throw th;
                }
            } else {
                CancellationException cancellationExceptionI0 = interfaceC1341x0.i0();
                c2165h.b(objB, cancellationExceptionI0);
                o.Companion companion = o.INSTANCE;
                c2165h.resumeWith(o.b(p.a(cancellationExceptionI0)));
            }
            while (abstractC1308g0B.X1()) {
            }
        } catch (Throwable th2) {
            try {
                c2165h.j(th2);
            } finally {
                abstractC1308g0B.N1(true);
            }
        }
    }
}
