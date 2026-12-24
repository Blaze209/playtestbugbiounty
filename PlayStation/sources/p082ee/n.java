package p082ee;

import androidx.concurrent.futures.b;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.v;
import p017ae.Q;

/* JADX INFO: compiled from: LockFreeLinkedList.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0017\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J \u0010\t\u001a\u00060\u0000j\u0002`\u00072\n\u0010\b\u001a\u00060\u0000j\u0002`\u0007H\u0082\u0010¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\r\u001a\u00020\f2\n\u0010\u000b\u001a\u00060\u0000j\u0002`\u0007H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0018\u0010\u000f\u001a\n\u0018\u00010\u0000j\u0004\u0018\u0001`\u0007H\u0082\u0010¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0013\u001a\u00020\u00122\n\u0010\u0011\u001a\u00060\u0000j\u0002`\u0007¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0017\u001a\u00020\u00122\n\u0010\u0011\u001a\u00060\u0000j\u0002`\u00072\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001a\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u0015¢\u0006\u0004\b\u001a\u0010\u001bJ'\u0010\u001c\u001a\u00020\u00122\n\u0010\u0011\u001a\u00060\u0000j\u0002`\u00072\n\u0010\u000b\u001a\u00060\u0000j\u0002`\u0007H\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\n\u0018\u00010\u0000j\u0004\u0018\u0001`\u0007H\u0001¢\u0006\u0004\b \u0010\u0010J\u000f\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b\"\u0010#R\u0014\u0010%\u001a\u00020\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b$\u0010\u001fR\u0011\u0010\u000b\u001a\u00020\u00018F¢\u0006\u0006\u001a\u0004\b&\u0010'R\u0015\u0010)\u001a\u00060\u0000j\u0002`\u00078F¢\u0006\u0006\u001a\u0004\b(\u0010\u0010R\u0015\u0010+\u001a\u00060\u0000j\u0002`\u00078F¢\u0006\u0006\u001a\u0004\b*\u0010\u0010R\u0011\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00010,8\u0002X\u0082\u0004R\u0011\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00000,8\u0002X\u0082\u0004R\u0013\u0010/\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040,8\u0002X\u0082\u0004¨\u00060"}, d2 = {"Lee/n;", "", "<init>", "()V", "Lee/v;", "t", "()Lee/v;", "Lkotlinx/coroutines/internal/Node;", "current", "i", "(Lee/n;)Lee/n;", "next", "Lqc/E;", "j", "(Lee/n;)V", "h", "()Lee/n;", "node", "", "f", "(Lee/n;)Z", "", "permissionsBitmask", "d", "(Lee/n;I)Z", "forbiddenElementsBit", "g", "(I)V", "e", "(Lee/n;Lee/n;)Z", "r", "()Z", "s", "", "toString", "()Ljava/lang/String;", "q", "isRemoved", "k", "()Ljava/lang/Object;", "l", "nextNode", "m", "prevNode", "Lkotlinx/atomicfu/AtomicRef;", "_next", "_prev", "_removedRef", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class n {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f32310q = AtomicReferenceFieldUpdater.newUpdater(n.class, Object.class, "_next$volatile");

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f32311u = AtomicReferenceFieldUpdater.newUpdater(n.class, Object.class, "_prev$volatile");

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f32312v = AtomicReferenceFieldUpdater.newUpdater(n.class, Object.class, "_removedRef$volatile");
    private volatile /* synthetic */ Object _next$volatile = this;
    private volatile /* synthetic */ Object _prev$volatile = this;
    private volatile /* synthetic */ Object _removedRef$volatile;

    private final n h() {
        Object obj;
        while (true) {
            n nVar = (n) f32311u.get(this);
            n nVar2 = nVar;
            while (true) {
                n nVar3 = null;
                while (true) {
                    obj = f32310q.get(nVar2);
                    if (obj == this) {
                        if (nVar == nVar2) {
                            return nVar2;
                        }
                        if (!b.a(f32311u, this, nVar, nVar2)) {
                            break;
                        }
                        return nVar2;
                    }
                    if (q()) {
                        return null;
                    }
                    if (!(obj instanceof v)) {
                        l.e(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
                        nVar3 = nVar2;
                        nVar2 = (n) obj;
                    } else {
                        if (nVar3 != null) {
                            break;
                        }
                        nVar2 = (n) f32311u.get(nVar2);
                    }
                }
                if (!b.a(f32310q, nVar3, nVar2, ((v) obj).ref)) {
                    break;
                }
                nVar2 = nVar3;
            }
        }
    }

    private final n i(n current) {
        while (current.q()) {
            current = (n) f32311u.get(current);
        }
        return current;
    }

    private final void j(n next) {
        n nVar;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f32311u;
        do {
            nVar = (n) atomicReferenceFieldUpdater.get(next);
            if (k() != next) {
                return;
            }
        } while (!b.a(f32311u, next, nVar, this));
        if (q()) {
            next.h();
        }
    }

    private final v t() {
        v vVar = (v) f32312v.get(this);
        if (vVar != null) {
            return vVar;
        }
        v vVar2 = new v(this);
        f32312v.set(this, vVar2);
        return vVar2;
    }

    public final boolean d(n node, int permissionsBitmask) {
        n nVarM;
        do {
            nVarM = m();
            if (nVarM instanceof C2169l) {
                return (((C2169l) nVarM).forbiddenElementsBitmask & permissionsBitmask) == 0 && nVarM.d(node, permissionsBitmask);
            }
        } while (!nVarM.e(node, this));
        return true;
    }

    public final boolean e(n node, n next) {
        f32311u.set(node, this);
        f32310q.set(node, next);
        if (!b.a(f32310q, this, next, node)) {
            return false;
        }
        node.j(next);
        return true;
    }

    public final boolean f(n node) {
        f32311u.set(node, this);
        f32310q.set(node, this);
        while (k() == this) {
            if (b.a(f32310q, this, this, node)) {
                node.j(this);
                return true;
            }
        }
        return false;
    }

    public final void g(int forbiddenElementsBit) {
        d(new C2169l(forbiddenElementsBit), forbiddenElementsBit);
    }

    public final Object k() {
        return f32310q.get(this);
    }

    public final n l() {
        n nVar;
        Object objK = k();
        v vVar = objK instanceof v ? (v) objK : null;
        if (vVar != null && (nVar = vVar.ref) != null) {
            return nVar;
        }
        l.e(objK, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
        return (n) objK;
    }

    public final n m() {
        n nVarH = h();
        return nVarH == null ? i((n) f32311u.get(this)) : nVarH;
    }

    public boolean q() {
        return k() instanceof v;
    }

    public boolean r() {
        return s() == null;
    }

    public final n s() {
        Object objK;
        n nVar;
        do {
            objK = k();
            if (objK instanceof v) {
                return ((v) objK).ref;
            }
            if (objK == this) {
                return (n) objK;
            }
            l.e(objK, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
            nVar = (n) objK;
        } while (!b.a(f32310q, this, objK, nVar.t()));
        nVar.h();
        return null;
    }

    public String toString() {
        return new v(this) { // from class: ee.n.a
            @Override // Mc.m
            public Object get() {
                return Q.a(this.receiver);
            }
        } + '@' + Q.b(this);
    }
}
