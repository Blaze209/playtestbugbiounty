package Md;

import Vc.InterfaceC1169h;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.jvm.functions.Function1;
import p277rc.C3181o;

/* JADX INFO: compiled from: IntersectionTypeConstructor.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class T implements y0, Qd.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private U f6104a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final LinkedHashSet<U> f6105b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f6106c;

    /* JADX INFO: compiled from: Comparisons.kt */
    public static final class a<T> implements Comparator {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ Function1 f6107q;

        public a(Function1 function1) {
            this.f6107q = function1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t10, T t11) {
            U u10 = (U) t10;
            Function1 function1 = this.f6107q;
            kotlin.jvm.internal.l.d(u10);
            String string = function1.invoke(u10).toString();
            U u11 = (U) t11;
            Function1 function2 = this.f6107q;
            kotlin.jvm.internal.l.d(u11);
            return p322uc.a.d(string, function2.invoke(u11).toString());
        }
    }

    public T(Collection<? extends U> typesToIntersect) {
        kotlin.jvm.internal.l.g(typesToIntersect, "typesToIntersect");
        typesToIntersect.isEmpty();
        LinkedHashSet<U> linkedHashSet = new LinkedHashSet<>(typesToIntersect);
        this.f6105b = linkedHashSet;
        this.f6106c = linkedHashSet.hashCode();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AbstractC0880f0 h(T t10, Nd.g kotlinTypeRefiner) {
        kotlin.jvm.internal.l.g(kotlinTypeRefiner, "kotlinTypeRefiner");
        return t10.s(kotlinTypeRefiner).g();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ String k(T t10, Function1 function1, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            function1 = Q.f6093q;
        }
        return t10.j(function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String l(U it) {
        kotlin.jvm.internal.l.g(it, "it");
        return it.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence m(Function1 function1, U u10) {
        kotlin.jvm.internal.l.d(u10);
        return function1.invoke(u10).toString();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof T) {
            return kotlin.jvm.internal.l.c(this.f6105b, ((T) obj).f6105b);
        }
        return false;
    }

    public final Fd.k f() {
        return Fd.x.f2618d.a("member scope for intersection type", this.f6105b);
    }

    public final AbstractC0880f0 g() {
        return X.n(u0.f6192u.j(), this, C3181o.l(), false, f(), new S(this));
    }

    @Override // Md.y0
    public List<Vc.n0> getParameters() {
        return C3181o.l();
    }

    public int hashCode() {
        return this.f6106c;
    }

    public final U i() {
        return this.f6104a;
    }

    public final String j(Function1<? super U, ? extends Object> getProperTypeRelatedToStringify) {
        kotlin.jvm.internal.l.g(getProperTypeRelatedToStringify, "getProperTypeRelatedToStringify");
        return C3181o.p0(C3181o.J0(this.f6105b, new a(getProperTypeRelatedToStringify)), " & ", "{", "}", 0, null, new P(getProperTypeRelatedToStringify), 24, null);
    }

    @Override // Md.y0
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public T s(Nd.g kotlinTypeRefiner) {
        kotlin.jvm.internal.l.g(kotlinTypeRefiner, "kotlinTypeRefiner");
        Collection<U> collectionR = r();
        ArrayList arrayList = new ArrayList(C3181o.w(collectionR, 10));
        Iterator<T> it = collectionR.iterator();
        boolean z10 = false;
        while (it.hasNext()) {
            arrayList.add(((U) it.next()).X0(kotlinTypeRefiner));
            z10 = true;
        }
        T tO = null;
        if (z10) {
            U uI = i();
            tO = new T(arrayList).o(uI != null ? uI.X0(kotlinTypeRefiner) : null);
        }
        return tO == null ? this : tO;
    }

    public final T o(U u10) {
        return new T(this.f6105b, u10);
    }

    @Override // Md.y0
    public Sc.j q() {
        Sc.j jVarQ = this.f6105b.iterator().next().N0().q();
        kotlin.jvm.internal.l.f(jVarQ, "getBuiltIns(...)");
        return jVarQ;
    }

    @Override // Md.y0
    public Collection<U> r() {
        return this.f6105b;
    }

    @Override // Md.y0
    public InterfaceC1169h t() {
        return null;
    }

    public String toString() {
        return k(this, null, 1, null);
    }

    @Override // Md.y0
    public boolean u() {
        return false;
    }

    private T(Collection<? extends U> collection, U u10) {
        this(collection);
        this.f6104a = u10;
    }
}
