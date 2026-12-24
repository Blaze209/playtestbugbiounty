package p098fe;

import kotlin.Metadata;
import p082ee.C2166i;
import p262qc.E;
import p262qc.o;
import p262qc.p;
import p352wc.d;
import p367xc.b;

/* JADX INFO: compiled from: Cancellable.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0002\b\u0004\u001aQ\u0010\b\u001a\u00020\u0007\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00022\u0006\u0010\u0005\u001a\u00028\u00002\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u0003H\u0000¢\u0006\u0004\b\b\u0010\t\u001a%\u0010\u000b\u001a\u00020\u0007*\b\u0012\u0004\u0012\u00020\u00070\u00032\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\u0003H\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a#\u0010\u000f\u001a\u00020\u00072\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00032\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"R", "T", "Lkotlin/Function2;", "Lwc/d;", "", "receiver", "completion", "Lqc/E;", "b", "(LFc/o;Ljava/lang/Object;Lwc/d;)V", "fatalCompletion", "c", "(Lwc/d;Lwc/d;)V", "", "e", "a", "(Lwc/d;Ljava/lang/Throwable;)V", "kotlinx-coroutines-core"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class a {
    private static final void a(d<?> dVar, Throwable th) throws Throwable {
        o.Companion companion = o.INSTANCE;
        dVar.resumeWith(o.b(p.a(th)));
        throw th;
    }

    public static final <R, T> void b(Fc.o<? super R, ? super d<? super T>, ? extends Object> oVar, R r10, d<? super T> dVar) {
        try {
            d dVarC = b.c(b.a(oVar, r10, dVar));
            o.Companion companion = o.INSTANCE;
            C2166i.b(dVarC, o.b(E.f45250a));
        } catch (Throwable th) {
            a(dVar, th);
        }
    }

    public static final void c(d<? super E> dVar, d<?> dVar2) throws Throwable {
        try {
            d dVarC = b.c(dVar);
            o.Companion companion = o.INSTANCE;
            C2166i.b(dVarC, o.b(E.f45250a));
        } catch (Throwable th) {
            a(dVar2, th);
        }
    }
}
