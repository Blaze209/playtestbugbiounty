package p029b9;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import p154j9.c;
import p199m9.b;

/* JADX INFO: compiled from: RestrictedComponentContainer.java */
/* JADX INFO: loaded from: classes2.dex */
final class E implements InterfaceC1739d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set<D<?>> f21962a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set<D<?>> f21963b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Set<D<?>> f21964c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Set<D<?>> f21965d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Set<D<?>> f21966e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Set<Class<?>> f21967f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final InterfaceC1739d f21968g;

    /* JADX INFO: compiled from: RestrictedComponentContainer.java */
    private static class a implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Set<Class<?>> f21969a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final c f21970b;

        public a(Set<Class<?>> set, c cVar) {
            this.f21969a = set;
            this.f21970b = cVar;
        }

        @Override // p154j9.c
        public void b(p154j9.a<?> aVar) {
            if (!this.f21969a.contains(aVar.a())) {
                throw new s(String.format("Attempting to publish an undeclared event %s.", aVar));
            }
            this.f21970b.b(aVar);
        }
    }

    E(C1738c<?> c1738c, InterfaceC1739d interfaceC1739d) {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        for (q qVar : c1738c.g()) {
            if (qVar.d()) {
                if (qVar.f()) {
                    hashSet4.add(qVar.b());
                } else {
                    hashSet.add(qVar.b());
                }
            } else if (qVar.c()) {
                hashSet3.add(qVar.b());
            } else if (qVar.f()) {
                hashSet5.add(qVar.b());
            } else {
                hashSet2.add(qVar.b());
            }
        }
        if (!c1738c.k().isEmpty()) {
            hashSet.add(D.b(c.class));
        }
        this.f21962a = Collections.unmodifiableSet(hashSet);
        this.f21963b = Collections.unmodifiableSet(hashSet2);
        this.f21964c = Collections.unmodifiableSet(hashSet3);
        this.f21965d = Collections.unmodifiableSet(hashSet4);
        this.f21966e = Collections.unmodifiableSet(hashSet5);
        this.f21967f = c1738c.k();
        this.f21968g = interfaceC1739d;
    }

    @Override // p029b9.InterfaceC1739d
    public <T> T a(Class<T> cls) {
        if (!this.f21962a.contains(D.b(cls))) {
            throw new s(String.format("Attempting to request an undeclared dependency %s.", cls));
        }
        T t10 = (T) this.f21968g.a(cls);
        return !cls.equals(c.class) ? t10 : (T) new a(this.f21967f, (c) t10);
    }

    @Override // p029b9.InterfaceC1739d
    public <T> b<Set<T>> b(D<T> d10) {
        if (this.f21966e.contains(d10)) {
            return this.f21968g.b(d10);
        }
        throw new s(String.format("Attempting to request an undeclared dependency Provider<Set<%s>>.", d10));
    }

    @Override // p029b9.InterfaceC1739d
    public <T> T c(D<T> d10) {
        if (this.f21962a.contains(d10)) {
            return (T) this.f21968g.c(d10);
        }
        throw new s(String.format("Attempting to request an undeclared dependency %s.", d10));
    }

    @Override // p029b9.InterfaceC1739d
    public <T> b<T> d(Class<T> cls) {
        return g(D.b(cls));
    }

    @Override // p029b9.InterfaceC1739d
    public <T> Set<T> f(D<T> d10) {
        if (this.f21965d.contains(d10)) {
            return this.f21968g.f(d10);
        }
        throw new s(String.format("Attempting to request an undeclared dependency Set<%s>.", d10));
    }

    @Override // p029b9.InterfaceC1739d
    public <T> b<T> g(D<T> d10) {
        if (this.f21963b.contains(d10)) {
            return this.f21968g.g(d10);
        }
        throw new s(String.format("Attempting to request an undeclared dependency Provider<%s>.", d10));
    }
}
