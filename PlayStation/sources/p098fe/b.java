package p098fe;

import Fc.o;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.a;
import kotlin.coroutines.jvm.internal.h;
import kotlin.jvm.internal.I;
import p017ae.A;
import p017ae.E0;
import p082ee.H;
import p082ee.x;
import p262qc.p;
import p352wc.d;
import p352wc.g;

/* JADX INFO: compiled from: Undispatched.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aQ\u0010\b\u001a\u00020\u0007\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00022\u0006\u0010\u0005\u001a\u00028\u00002\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u0003H\u0000¢\u0006\u0004\b\b\u0010\t\u001aS\u0010\f\u001a\u0004\u0018\u00010\u0004\"\u0004\b\u0000\u0010\u0001\"\u0004\b\u0001\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\n2\u0006\u0010\u0005\u001a\u00028\u00012\"\u0010\u000b\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0002H\u0000¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"R", "T", "Lkotlin/Function2;", "Lwc/d;", "", "receiver", "completion", "Lqc/E;", "a", "(LFc/o;Ljava/lang/Object;Lwc/d;)V", "Lee/x;", "block", "b", "(Lee/x;Ljava/lang/Object;LFc/o;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class b {
    public static final <R, T> void a(o<? super R, ? super d<? super T>, ? extends Object> oVar, R r10, d<? super T> dVar) {
        d dVarA = h.a(dVar);
        try {
            g context = dVarA.getContext();
            Object objI = H.i(context, null);
            try {
                h.b(dVarA);
                Object objD = !(oVar instanceof a) ? p367xc.b.d(oVar, r10, dVarA) : ((o) I.f(oVar, 2)).invoke(r10, dVarA);
                H.f(context, objI);
                if (objD != p367xc.b.e()) {
                    dVarA.resumeWith(p262qc.o.b(objD));
                }
            } catch (Throwable th) {
                H.f(context, objI);
                throw th;
            }
        } catch (Throwable th2) {
            p262qc.o.Companion companion = p262qc.o.INSTANCE;
            dVarA.resumeWith(p262qc.o.b(p.a(th2)));
        }
    }

    public static final <T, R> Object b(x<? super T> xVar, R r10, o<? super R, ? super d<? super T>, ? extends Object> oVar) {
        Object a10;
        try {
            a10 = !(oVar instanceof a) ? p367xc.b.d(oVar, r10, xVar) : ((o) I.f(oVar, 2)).invoke(r10, xVar);
        } catch (Throwable th) {
            a10 = new A(th, false, 2, null);
        }
        if (a10 == p367xc.b.e()) {
            return p367xc.b.e();
        }
        Object objU = xVar.U(a10);
        if (objU == E0.f13429b) {
            return p367xc.b.e();
        }
        if (objU instanceof A) {
            throw ((A) objU).cause;
        }
        return E0.h(objU);
    }
}
