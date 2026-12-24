package p082ee;

import Fc.o;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p017ae.S0;
import p352wc.g;

/* JADX INFO: compiled from: ThreadContext.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a#\u0010\u0006\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a!\u0010\n\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0000¢\u0006\u0004\b\n\u0010\u000b\"\u0014\u0010\u000f\u001a\u00020\f8\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e\"*\u0010\u0014\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013\"2\u0010\u0017\u001a \u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\u0015\u0012\u0004\u0012\u00020\u0011\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\u00150\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0013\"&\u0010\u001a\u001a\u0014\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00180\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0013¨\u0006\u001b"}, d2 = {"Lwc/g;", "context", "", "g", "(Lwc/g;)Ljava/lang/Object;", "countOrElement", "i", "(Lwc/g;Ljava/lang/Object;)Ljava/lang/Object;", "oldState", "Lqc/E;", "f", "(Lwc/g;Ljava/lang/Object;)V", "Lee/A;", "a", "Lee/A;", "NO_THREAD_ELEMENTS", "Lkotlin/Function2;", "Lwc/g$b;", "b", "LFc/o;", "countAll", "Lae/S0;", "c", "findOne", "Lee/L;", "d", "updateState", "kotlinx-coroutines-core"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final A f32277a = new A("NO_THREAD_ELEMENTS");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final o<Object, g.b, Object> f32278b = new o() { // from class: ee.E
        @Override // Fc.o
        public final Object invoke(Object obj, Object obj2) {
            return H.d(obj, (g.b) obj2);
        }
    };

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final o<S0<?>, g.b, S0<?>> f32279c = new o() { // from class: ee.F
        @Override // Fc.o
        public final Object invoke(Object obj, Object obj2) {
            return H.e((S0) obj, (g.b) obj2);
        }
    };

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final o<L, g.b, L> f32280d = new o() { // from class: ee.G
        @Override // Fc.o
        public final Object invoke(Object obj, Object obj2) {
            return H.h((L) obj, (g.b) obj2);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object d(Object obj, g.b bVar) {
        if (!(bVar instanceof S0)) {
            return obj;
        }
        Integer num = obj instanceof Integer ? (Integer) obj : null;
        int iIntValue = num != null ? num.intValue() : 1;
        return iIntValue == 0 ? bVar : Integer.valueOf(iIntValue + 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final S0<?> e(S0<?> s10, g.b bVar) {
        if (s10 != null) {
            return s10;
        }
        if (bVar instanceof S0) {
            return (S0) bVar;
        }
        return null;
    }

    public static final void f(g gVar, Object obj) {
        if (obj == f32277a) {
            return;
        }
        if (obj instanceof L) {
            ((L) obj).b(gVar);
            return;
        }
        Object objI = gVar.I(null, f32279c);
        l.e(objI, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
        ((S0) objI).u1(gVar, obj);
    }

    public static final Object g(g gVar) {
        Object objI = gVar.I(0, f32278b);
        l.d(objI);
        return objI;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final L h(L l10, g.b bVar) {
        if (bVar instanceof S0) {
            S0<?> s10 = (S0) bVar;
            l10.a(s10, s10.V0(l10.context));
        }
        return l10;
    }

    public static final Object i(g gVar, Object obj) {
        if (obj == null) {
            obj = g(gVar);
        }
        if (obj == 0) {
            return f32277a;
        }
        if (obj instanceof Integer) {
            return gVar.I(new L(gVar, ((Number) obj).intValue()), f32280d);
        }
        l.e(obj, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
        return ((S0) obj).V0(gVar);
    }
}
