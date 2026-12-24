package p050ce;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p066de.a;
import p066de.c;
import p262qc.E;

/* JADX INFO: compiled from: StateFlow.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0012\u0004\u0012\u00028\u00000\u00042\b\u0012\u0004\u0012\u00028\u00000\u00052\b\u0012\u0004\u0012\u00028\u00000\u0005B\u000f\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\f\u001a\u00020\u000b2\b\u0010\t\u001a\u0004\u0018\u00010\u00052\u0006\u0010\n\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\f\u0010\rR\u0016\u0010\u0011\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R$\u0010\u0012\u001a\u00028\u00002\u0006\u0010\u0012\u001a\u00028\u00008V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\bR\u0011\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00050\u00168\u0002X\u0082\u0004¨\u0006\u0018"}, d2 = {"Lce/b;", "T", "Lde/a;", "Lce/d;", "Lce/a;", "", "initialState", "<init>", "(Ljava/lang/Object;)V", "expectedState", "newState", "", "c", "(Ljava/lang/Object;Ljava/lang/Object;)Z", "", "b", "I", "sequence", "value", "getValue", "()Ljava/lang/Object;", "setValue", "Lkotlinx/atomicfu/AtomicRef;", "_state", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class b<T> extends a<d> implements a<T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f22817c = AtomicReferenceFieldUpdater.newUpdater(b.class, Object.class, "_state$volatile");
    private volatile /* synthetic */ Object _state$volatile;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private int sequence;

    public b(Object obj) {
        this._state$volatile = obj;
    }

    private final boolean c(Object expectedState, Object newState) {
        int i10;
        d[] dVarArrA;
        synchronized (this) {
            Object obj = f22817c.get(this);
            if (expectedState != null && !l.c(obj, expectedState)) {
                return false;
            }
            if (l.c(obj, newState)) {
                return true;
            }
            f22817c.set(this, newState);
            int i11 = this.sequence;
            if ((i11 & 1) != 0) {
                this.sequence = i11 + 2;
                return true;
            }
            int i12 = i11 + 1;
            this.sequence = i12;
            d[] dVarArrA2 = a();
            E e10 = E.f45250a;
            while (true) {
                d[] dVarArr = dVarArrA2;
                if (dVarArr != null) {
                    for (d dVar : dVarArr) {
                        if (dVar != null) {
                            dVar.a();
                        }
                    }
                }
                synchronized (this) {
                    i10 = this.sequence;
                    if (i10 == i12) {
                        this.sequence = i12 + 1;
                        return true;
                    }
                    dVarArrA = a();
                    E e11 = E.f45250a;
                }
                dVarArrA2 = dVarArrA;
                i12 = i10;
            }
        }
    }

    @Override // p050ce.a
    public void setValue(T t10) {
        if (t10 == null) {
            t10 = (T) c.f31229a;
        }
        c(null, t10);
    }
}
