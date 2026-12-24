package ie;

import Fc.p;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import p017ae.C1321n;
import p017ae.C1325p;
import p017ae.InterfaceC1317l;
import p017ae.J;
import p017ae.Q;
import p017ae.Y0;
import p082ee.y;
import p262qc.E;

/* JADX INFO: compiled from: Mutex.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0010\u0018\u00002\u00020\u00012\u00020\u0002:\u0001$B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0082@¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u000f\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\u000f\u0010\u000bJ\u001a\u0010\u0010\u001a\u00020\f2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0096@¢\u0006\u0004\b\u0010\u0010\u000eJ\u0019\u0010\u0011\u001a\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0013\u001a\u00020\f2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017RR\u0010\u001f\u001a@\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0019\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u001e\u0012\u001c\u0012\u0004\u0012\u00020\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\f0\u00180\u0018j\u0002`\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\"\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b \u0010!R\u0013\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070#8\u0002X\u0082\u0004¨\u0006%"}, d2 = {"Lie/f;", "Lie/j;", "Lie/a;", "", "locked", "<init>", "(Z)V", "", "owner", "", "y", "(Ljava/lang/Object;)I", "Lqc/E;", "B", "(Ljava/lang/Object;Lwc/d;)Ljava/lang/Object;", "F", "b", "E", "(Ljava/lang/Object;)Z", "c", "(Ljava/lang/Object;)V", "", "toString", "()Ljava/lang/String;", "Lkotlin/Function3;", "Lhe/a;", "", "Lwc/g;", "Lkotlinx/coroutines/selects/OnCancellationConstructor;", "h", "LFc/p;", "onSelectCancellationUnlockConstructor", "z", "()Z", "isLocked", "Lkotlinx/atomicfu/AtomicRef;", "a", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class f extends j implements ie.a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f37264i = AtomicReferenceFieldUpdater.newUpdater(f.class, Object.class, "owner$volatile");

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final p<he.a<?>, Object, Object, p<Throwable, Object, p352wc.g, E>> onSelectCancellationUnlockConstructor;
    private volatile /* synthetic */ Object owner$volatile;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: Mutex.kt */
    @Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u001f\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0006H\u0097\u0001¢\u0006\u0004\b\u000b\u0010\fJ*\u0010\u0011\u001a\u00020\u00022\u0018\u0010\u0010\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0012\u0004\u0012\u00020\u00020\rj\u0002`\u000fH\u0096\u0001¢\u0006\u0004\b\u0011\u0010\u0012J$\u0010\u0017\u001a\u00020\u00022\n\u0010\u0014\u001a\u0006\u0012\u0002\b\u00030\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0096\u0001¢\u0006\u0004\b\u0017\u0010\u0018JO\u0010\u001f\u001a\u0004\u0018\u00010\u0006\"\b\b\u0000\u0010\u0019*\u00020\u00022\u0006\u0010\u001a\u001a\u00028\u00002\b\u0010\u001b\u001a\u0004\u0018\u00010\u00062 \u0010\u001e\u001a\u001c\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u001cH\u0016¢\u0006\u0004\b\u001f\u0010 JC\u0010!\u001a\u00020\u0002\"\b\b\u0000\u0010\u0019*\u00020\u00022\u0006\u0010\u001a\u001a\u00028\u00002 \u0010\u001e\u001a\u001c\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u001cH\u0016¢\u0006\u0004\b!\u0010\"J.\u0010#\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u00022\u0014\u0010\u001e\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u0002\u0018\u00010\rH\u0097\u0001¢\u0006\u0004\b#\u0010$J\u001c\u0010&\u001a\u00020\u0002*\u00020%2\u0006\u0010\u001a\u001a\u00020\u0002H\u0097\u0001¢\u0006\u0004\b&\u0010'J\u001e\u0010*\u001a\u00020\u00022\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00020(H\u0096\u0001¢\u0006\u0004\b*\u0010+J$\u0010,\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u001a\u001a\u00020\u00022\b\u0010\u001b\u001a\u0004\u0018\u00010\u0006H\u0097\u0001¢\u0006\u0004\b,\u0010-R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u000b\u00102\u001a\u00020\u001d8\u0016X\u0096\u0005R\u000b\u00104\u001a\u0002038\u0016X\u0096\u0005R\u000b\u00105\u001a\u0002038\u0016X\u0096\u0005R\u000b\u00106\u001a\u0002038\u0016X\u0096\u0005¨\u00067"}, d2 = {"Lie/f$a;", "Lae/l;", "Lqc/E;", "Lae/Y0;", "Lae/n;", "cont", "", "owner", "<init>", "(Lie/f;Lae/n;Ljava/lang/Object;)V", "token", "o", "(Ljava/lang/Object;)V", "Lkotlin/Function1;", "", "Lkotlinx/coroutines/CompletionHandler;", "handler", "m", "(Lkotlin/jvm/functions/Function1;)V", "Lee/y;", "segment", "", "index", "a", "(Lee/y;I)V", "R", "value", "idempotent", "Lkotlin/Function3;", "Lwc/g;", "onCancellation", "k", "(Lqc/E;Ljava/lang/Object;LFc/p;)Ljava/lang/Object;", "f", "(Lqc/E;LFc/p;)V", "resume", "(VLkotlin/jvm/functions/Function1;)V", "Lae/J;", "resumeUndispatched", "(Lkotlinx/coroutines/CoroutineDispatcher;V)V", "Lqc/o;", "result", "resumeWith", "(Lqc/o;)V", "tryResume", "(VLjava/lang/Object;)Ljava/lang/Object;", "q", "Lae/n;", "u", "Ljava/lang/Object;", "context", "", "isActive", "isCancelled", "isCompleted", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    final class a implements InterfaceC1317l<E>, Y0 {

        /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
        public final C1321n<E> cont;

        /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
        public final Object owner;

        /* JADX WARN: Multi-variable type inference failed */
        public a(C1321n<? super E> c1321n, Object obj) {
            this.cont = c1321n;
            this.owner = obj;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final E g(f fVar, a aVar, Throwable th) {
            fVar.c(aVar.owner);
            return E.f45250a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final E l(f fVar, a aVar, Throwable th, E e10, p352wc.g gVar) {
            f.x().set(fVar, aVar.owner);
            fVar.c(aVar.owner);
            return E.f45250a;
        }

        @Override // p017ae.Y0
        public void a(y<?> segment, int index) {
            this.cont.a(segment, index);
        }

        @Override // p017ae.InterfaceC1317l
        public boolean c() {
            return this.cont.c();
        }

        @Override // p017ae.InterfaceC1317l
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public <R extends E> void d(R value, p<? super Throwable, ? super R, ? super p352wc.g, E> onCancellation) {
            f.x().set(f.this, this.owner);
            C1321n<E> c1321n = this.cont;
            final f fVar = f.this;
            c1321n.Q(value, new Function1() { // from class: ie.d
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return f.a.g(fVar, this, (Throwable) obj);
                }
            });
        }

        @Override // p352wc.d
        public p352wc.g getContext() {
            return this.cont.getContext();
        }

        @Override // p017ae.InterfaceC1317l
        public boolean isCancelled() {
            return this.cont.isCancelled();
        }

        @Override // p017ae.InterfaceC1317l
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public void i(J j10, E e10) {
            this.cont.i(j10, e10);
        }

        @Override // p017ae.InterfaceC1317l
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public <R extends E> Object h(R value, Object idempotent, p<? super Throwable, ? super R, ? super p352wc.g, E> onCancellation) {
            final f fVar = f.this;
            Object objH = this.cont.h(value, idempotent, new p() { // from class: ie.e
                @Override // Fc.p
                public final Object j(Object obj, Object obj2, Object obj3) {
                    return f.a.l(fVar, this, (Throwable) obj, (E) obj2, (p352wc.g) obj3);
                }
            });
            if (objH != null) {
                f.x().set(f.this, this.owner);
            }
            return objH;
        }

        @Override // p017ae.InterfaceC1317l
        public void m(Function1<? super Throwable, E> handler) {
            this.cont.m(handler);
        }

        @Override // p017ae.InterfaceC1317l
        public void o(Object token) {
            this.cont.o(token);
        }

        @Override // p352wc.d
        public void resumeWith(Object obj) {
            this.cont.resumeWith(obj);
        }
    }

    public f(boolean z10) {
        super(1, z10 ? 1 : 0);
        this.owner$volatile = z10 ? null : g.f37269a;
        this.onSelectCancellationUnlockConstructor = new p() { // from class: ie.b
            @Override // Fc.p
            public final Object j(Object obj, Object obj2, Object obj3) {
                return f.C(this.f37257q, (he.a) obj, obj2, obj3);
            }
        };
    }

    static /* synthetic */ Object A(f fVar, Object obj, p352wc.d<? super E> dVar) {
        if (fVar.E(obj)) {
            return E.f45250a;
        }
        Object objB = fVar.B(obj, dVar);
        return objB == p367xc.b.e() ? objB : E.f45250a;
    }

    private final Object B(Object obj, p352wc.d<? super E> dVar) {
        C1321n c1321nB = C1325p.b(p367xc.b.c(dVar));
        try {
            f(new a(c1321nB, obj));
            Object objZ = c1321nB.z();
            if (objZ == p367xc.b.e()) {
                kotlin.coroutines.jvm.internal.h.c(dVar);
            }
            return objZ == p367xc.b.e() ? objZ : E.f45250a;
        } catch (Throwable th) {
            c1321nB.O();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p C(final f fVar, he.a aVar, final Object obj, Object obj2) {
        return new p() { // from class: ie.c
            @Override // Fc.p
            public final Object j(Object obj3, Object obj4, Object obj5) {
                return f.D(this.f37258q, obj, (Throwable) obj3, obj4, (p352wc.g) obj5);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final E D(f fVar, Object obj, Throwable th, Object obj2, p352wc.g gVar) {
        fVar.c(obj);
        return E.f45250a;
    }

    private final int F(Object owner) {
        while (!r()) {
            if (owner == null) {
                return 1;
            }
            int iY = y(owner);
            if (iY == 1) {
                return 2;
            }
            if (iY == 2) {
                return 1;
            }
        }
        f37264i.set(this, owner);
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ AtomicReferenceFieldUpdater x() {
        return f37264i;
    }

    private final int y(Object owner) {
        while (z()) {
            Object obj = f37264i.get(this);
            if (obj != g.f37269a) {
                return obj == owner ? 1 : 2;
            }
        }
        return 0;
    }

    public boolean E(Object owner) {
        int iF = F(owner);
        if (iF == 0) {
            return true;
        }
        if (iF == 1) {
            return false;
        }
        if (iF != 2) {
            throw new IllegalStateException("unexpected");
        }
        throw new IllegalStateException(("This mutex is already locked by the specified owner: " + owner).toString());
    }

    @Override // ie.a
    public Object b(Object obj, p352wc.d<? super E> dVar) {
        return A(this, obj, dVar);
    }

    @Override // ie.a
    public void c(Object owner) {
        while (z()) {
            Object obj = f37264i.get(this);
            if (obj != g.f37269a) {
                if (obj != owner && owner != null) {
                    throw new IllegalStateException(("This mutex is locked by " + obj + ", but " + owner + " is expected").toString());
                }
                if (androidx.concurrent.futures.b.a(f37264i, this, obj, g.f37269a)) {
                    release();
                    return;
                }
            }
        }
        throw new IllegalStateException("This mutex is not locked");
    }

    public String toString() {
        return "Mutex@" + Q.b(this) + "[isLocked=" + z() + ",owner=" + f37264i.get(this) + ']';
    }

    public boolean z() {
        return k() == 0;
    }
}
