package Md;

import Vc.InterfaceC1169h;
import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import p277rc.C3181o;

/* JADX INFO: renamed from: Md.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AbstractTypeConstructor.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0901q extends AbstractC0908w {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Ld.i<b> f6176b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f6177c;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Md.q$a */
    /* JADX INFO: compiled from: AbstractTypeConstructor.kt */
    final class a implements y0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Nd.g f6178a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Lazy f6179b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ AbstractC0901q f6180c;

        public a(AbstractC0901q abstractC0901q, Nd.g kotlinTypeRefiner) {
            kotlin.jvm.internal.l.g(kotlinTypeRefiner, "kotlinTypeRefiner");
            this.f6180c = abstractC0901q;
            this.f6178a = kotlinTypeRefiner;
            this.f6179b = p262qc.h.b(p262qc.k.PUBLICATION, new C0899p(this, abstractC0901q));
        }

        private final List<U> d() {
            return (List) this.f6179b.getValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List f(a aVar, AbstractC0901q abstractC0901q) {
            return Nd.h.b(aVar.f6178a, abstractC0901q.r());
        }

        @Override // Md.y0
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public List<U> r() {
            return d();
        }

        public boolean equals(Object obj) {
            return this.f6180c.equals(obj);
        }

        @Override // Md.y0
        public List<Vc.n0> getParameters() {
            List<Vc.n0> parameters = this.f6180c.getParameters();
            kotlin.jvm.internal.l.f(parameters, "getParameters(...)");
            return parameters;
        }

        public int hashCode() {
            return this.f6180c.hashCode();
        }

        @Override // Md.y0
        public Sc.j q() {
            Sc.j jVarQ = this.f6180c.q();
            kotlin.jvm.internal.l.f(jVarQ, "getBuiltIns(...)");
            return jVarQ;
        }

        @Override // Md.y0
        public y0 s(Nd.g kotlinTypeRefiner) {
            kotlin.jvm.internal.l.g(kotlinTypeRefiner, "kotlinTypeRefiner");
            return this.f6180c.s(kotlinTypeRefiner);
        }

        @Override // Md.y0
        public InterfaceC1169h t() {
            return this.f6180c.t();
        }

        public String toString() {
            return this.f6180c.toString();
        }

        @Override // Md.y0
        public boolean u() {
            return this.f6180c.u();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Md.q$b */
    /* JADX INFO: compiled from: AbstractTypeConstructor.kt */
    static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Collection<U> f6181a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private List<? extends U> f6182b;

        /* JADX WARN: Multi-variable type inference failed */
        public b(Collection<? extends U> allSupertypes) {
            kotlin.jvm.internal.l.g(allSupertypes, "allSupertypes");
            this.f6181a = allSupertypes;
            this.f6182b = C3181o.e(Od.l.f6824a.l());
        }

        public final Collection<U> a() {
            return this.f6181a;
        }

        public final List<U> b() {
            return this.f6182b;
        }

        public final void c(List<? extends U> list) {
            kotlin.jvm.internal.l.g(list, "<set-?>");
            this.f6182b = list;
        }
    }

    public AbstractC0901q(Ld.n storageManager) {
        kotlin.jvm.internal.l.g(storageManager, "storageManager");
        this.f6176b = storageManager.a(new C0885i(this), C0887j.f6157q, new C0889k(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b B(AbstractC0901q abstractC0901q) {
        return new b(abstractC0901q.n());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b C(boolean z10) {
        return new b(C3181o.e(Od.l.f6824a.l()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p262qc.E D(AbstractC0901q abstractC0901q, b supertypes) {
        kotlin.jvm.internal.l.g(supertypes, "supertypes");
        Collection<U> collectionA = abstractC0901q.w().a(abstractC0901q, supertypes.a(), new C0891l(abstractC0901q), new C0893m(abstractC0901q));
        if (collectionA.isEmpty()) {
            U uO = abstractC0901q.o();
            collectionA = uO != null ? C3181o.e(uO) : null;
            if (collectionA == null) {
                collectionA = C3181o.l();
            }
        }
        if (abstractC0901q.v()) {
            abstractC0901q.w().a(abstractC0901q, collectionA, new C0895n(abstractC0901q), new C0897o(abstractC0901q));
        }
        List<U> listP0 = collectionA instanceof List ? (List) collectionA : null;
        if (listP0 == null) {
            listP0 = C3181o.P0(collectionA);
        }
        supertypes.c(abstractC0901q.y(listP0));
        return p262qc.E.f45250a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Iterable E(AbstractC0901q abstractC0901q, y0 it) {
        kotlin.jvm.internal.l.g(it, "it");
        return abstractC0901q.m(it, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p262qc.E F(AbstractC0901q abstractC0901q, U it) {
        kotlin.jvm.internal.l.g(it, "it");
        abstractC0901q.A(it);
        return p262qc.E.f45250a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Iterable G(AbstractC0901q abstractC0901q, y0 it) {
        kotlin.jvm.internal.l.g(it, "it");
        return abstractC0901q.m(it, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p262qc.E H(AbstractC0901q abstractC0901q, U it) {
        kotlin.jvm.internal.l.g(it, "it");
        abstractC0901q.z(it);
        return p262qc.E.f45250a;
    }

    private final Collection<U> m(y0 y0Var, boolean z10) {
        List listZ0;
        AbstractC0901q abstractC0901q = y0Var instanceof AbstractC0901q ? (AbstractC0901q) y0Var : null;
        if (abstractC0901q != null && (listZ0 = C3181o.z0(abstractC0901q.f6176b.invoke().a(), abstractC0901q.p(z10))) != null) {
            return listZ0;
        }
        Collection<U> collectionR = y0Var.r();
        kotlin.jvm.internal.l.f(collectionR, "getSupertypes(...)");
        return collectionR;
    }

    protected void A(U type) {
        kotlin.jvm.internal.l.g(type, "type");
    }

    protected abstract Collection<U> n();

    protected U o() {
        return null;
    }

    protected Collection<U> p(boolean z10) {
        return C3181o.l();
    }

    @Override // Md.y0
    public y0 s(Nd.g kotlinTypeRefiner) {
        kotlin.jvm.internal.l.g(kotlinTypeRefiner, "kotlinTypeRefiner");
        return new a(this, kotlinTypeRefiner);
    }

    protected boolean v() {
        return this.f6177c;
    }

    protected abstract Vc.l0 w();

    @Override // Md.y0
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public List<U> r() {
        return this.f6176b.invoke().b();
    }

    protected List<U> y(List<U> supertypes) {
        kotlin.jvm.internal.l.g(supertypes, "supertypes");
        return supertypes;
    }

    protected void z(U type) {
        kotlin.jvm.internal.l.g(type, "type");
    }
}
