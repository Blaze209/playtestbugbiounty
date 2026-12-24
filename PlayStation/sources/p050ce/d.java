package p050ce;

import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import p017ae.C1321n;
import p066de.b;
import p068e0.i;
import p082ee.C2160c;
import p262qc.E;
import p262qc.o;

/* JADX INFO: compiled from: StateFlow.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\r\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0004R(\u0010\u000b\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007j\n\u0012\u0006\u0012\u0004\u0018\u00010\b`\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\n¨\u0006\f"}, d2 = {"Lce/d;", "Lde/b;", "Lce/b;", "<init>", "()V", "Lqc/E;", "a", "Ljava/util/concurrent/atomic/AtomicReference;", "", "Lkotlinx/coroutines/internal/WorkaroundAtomicReference;", "Ljava/util/concurrent/atomic/AtomicReference;", "_state", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class d extends b<b<?>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final AtomicReference<Object> _state = new AtomicReference<>(null);

    public final void a() {
        AtomicReference<Object> atomicReference = this._state;
        while (true) {
            Object objA = C2160c.a(atomicReference);
            if (objA == null || objA == c.f22820b) {
                return;
            }
            if (objA == c.f22819a) {
                if (i.a(this._state, objA, c.f22820b)) {
                    return;
                }
            } else if (i.a(this._state, objA, c.f22819a)) {
                o.Companion companion = o.INSTANCE;
                ((C1321n) objA).resumeWith(o.b(E.f45250a));
                return;
            }
        }
    }
}
