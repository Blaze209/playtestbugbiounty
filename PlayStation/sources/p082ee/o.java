package p082ee;

import androidx.concurrent.futures.b;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;

/* JADX INFO: compiled from: LockFreeTaskQueue.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0010\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\u000b\u001a\u00020\u00032\u0006\u0010\n\u001a\u00028\u0000¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\r\u0010\u000eR\u0011\u0010\u0012\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00140\u00138\u0002X\u0082\u0004¨\u0006\u0016"}, d2 = {"Lee/o;", "", "E", "", "singleConsumer", "<init>", "(Z)V", "Lqc/E;", "b", "()V", "element", "a", "(Ljava/lang/Object;)Z", "e", "()Ljava/lang/Object;", "", "c", "()I", "size", "Lkotlinx/atomicfu/AtomicRef;", "Lee/p;", "_cur", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class o<E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f32313a = AtomicReferenceFieldUpdater.newUpdater(o.class, Object.class, "_cur$volatile");
    private volatile /* synthetic */ Object _cur$volatile;

    public o(boolean z10) {
        this._cur$volatile = new p(8, z10);
    }

    public final boolean a(E element) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f32313a;
        while (true) {
            p pVar = (p) atomicReferenceFieldUpdater.get(this);
            int iA = pVar.a(element);
            if (iA == 0) {
                return true;
            }
            if (iA == 1) {
                b.a(f32313a, this, pVar, pVar.l());
            } else if (iA == 2) {
                return false;
            }
        }
    }

    public final void b() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f32313a;
        while (true) {
            p pVar = (p) atomicReferenceFieldUpdater.get(this);
            if (pVar.d()) {
                return;
            } else {
                b.a(f32313a, this, pVar, pVar.l());
            }
        }
    }

    public final int c() {
        return ((p) f32313a.get(this)).g();
    }

    public final E e() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f32313a;
        while (true) {
            p pVar = (p) atomicReferenceFieldUpdater.get(this);
            E e10 = (E) pVar.m();
            if (e10 != p.f32317h) {
                return e10;
            }
            b.a(f32313a, this, pVar, pVar.l());
        }
    }
}
