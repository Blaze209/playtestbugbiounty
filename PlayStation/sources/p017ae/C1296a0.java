package p017ae;

import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p082ee.C2165h;
import p082ee.H;
import p262qc.E;
import p262qc.o;
import p262qc.p;
import p352wc.d;
import p352wc.g;

/* JADX INFO: renamed from: ae.a0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DispatchedTask.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\u001a'\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a5\u0010\u000b\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\u0006\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a\u0017\u0010\r\u001a\u00020\u0004*\u0006\u0012\u0002\b\u00030\u0001H\u0002¢\u0006\u0004\b\r\u0010\u000e\"\u0018\u0010\u0011\u001a\u00020\t*\u00020\u00028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010\"\u0018\u0010\u0013\u001a\u00020\t*\u00020\u00028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0010¨\u0006\u0014"}, d2 = {"T", "Lae/Z;", "", "mode", "Lqc/E;", "a", "(Lae/Z;I)V", "Lwc/d;", "delegate", "", "undispatched", "d", "(Lae/Z;Lwc/d;Z)V", "e", "(Lae/Z;)V", "b", "(I)Z", "isCancellableMode", "c", "isReusableMode", "kotlinx-coroutines-core"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class C1296a0 {
    public static final <T> void a(Z<? super T> z10, int i10) {
        d<? super T> dVarE = z10.e();
        boolean z11 = i10 == 4;
        if (z11 || !(dVarE instanceof C2165h) || b(i10) != b(z10.resumeMode)) {
            d(z10, dVarE, z11);
            return;
        }
        C2165h c2165h = (C2165h) dVarE;
        J j10 = c2165h.dispatcher;
        g context = c2165h.getContext();
        if (j10.K1(context)) {
            j10.J1(context, z10);
        } else {
            e(z10);
        }
    }

    public static final boolean b(int i10) {
        return i10 == 1 || i10 == 2;
    }

    public static final boolean c(int i10) {
        return i10 == 2;
    }

    public static final <T> void d(Z<? super T> z10, d<? super T> dVar, boolean z11) {
        Object objG;
        Object objK = z10.k();
        Throwable thF = z10.f(objK);
        if (thF != null) {
            o.Companion companion = o.INSTANCE;
            objG = p.a(thF);
        } else {
            o.Companion companion2 = o.INSTANCE;
            objG = z10.g(objK);
        }
        Object objB = o.b(objG);
        if (!z11) {
            dVar.resumeWith(objB);
            return;
        }
        l.e(dVar, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTaskKt.resume>");
        C2165h c2165h = (C2165h) dVar;
        d<T> dVar2 = c2165h.continuation;
        Object obj = c2165h.countOrElement;
        g context = dVar2.getContext();
        Object objI = H.i(context, obj);
        W0<?> w0M = objI != H.f32277a ? H.m(dVar2, context, objI) : null;
        try {
            c2165h.continuation.resumeWith(objB);
            E e10 = E.f45250a;
        } finally {
            if (w0M == null || w0M.z0()) {
                H.f(context, objI);
            }
        }
    }

    private static final void e(Z<?> z10) {
        AbstractC1308g0 abstractC1308g0B = T0.f13457a.b();
        if (abstractC1308g0B.U1()) {
            abstractC1308g0B.Q1(z10);
            return;
        }
        abstractC1308g0B.S1(true);
        try {
            d(z10, z10.e(), true);
            do {
            } while (abstractC1308g0B.X1());
        } catch (Throwable th) {
            try {
                z10.j(th);
            } finally {
                abstractC1308g0B.N1(true);
            }
        }
    }
}
