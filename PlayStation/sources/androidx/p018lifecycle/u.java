package androidx.p018lifecycle;

import java.util.Iterator;
import java.util.Map;
import p174l.b;

/* JADX INFO: compiled from: MediatorLiveData.java */
/* JADX INFO: loaded from: classes.dex */
public class u<T> extends w<T> {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private b<AbstractC1449t<?>, a<?>> f17245l = new b<>();

    /* JADX INFO: compiled from: MediatorLiveData.java */
    private static class a<V> implements x<V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final AbstractC1449t<V> f17246a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final x<? super V> f17247b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f17248c = -1;

        a(AbstractC1449t<V> abstractC1449t, x<? super V> xVar) {
            this.f17246a = abstractC1449t;
            this.f17247b = xVar;
        }

        void a() {
            this.f17246a.j(this);
        }

        @Override // androidx.p018lifecycle.x
        public void b(V v10) {
            if (this.f17248c != this.f17246a.g()) {
                this.f17248c = this.f17246a.g();
                this.f17247b.b(v10);
            }
        }

        void c() {
            this.f17246a.n(this);
        }
    }

    @Override // androidx.p018lifecycle.AbstractC1449t
    protected void k() {
        Iterator<Map.Entry<AbstractC1449t<?>, a<?>>> it = this.f17245l.iterator();
        while (it.hasNext()) {
            it.next().getValue().a();
        }
    }

    @Override // androidx.p018lifecycle.AbstractC1449t
    protected void l() {
        Iterator<Map.Entry<AbstractC1449t<?>, a<?>>> it = this.f17245l.iterator();
        while (it.hasNext()) {
            it.next().getValue().c();
        }
    }

    public <S> void p(AbstractC1449t<S> abstractC1449t, x<? super S> xVar) {
        if (abstractC1449t == null) {
            throw new NullPointerException("source cannot be null");
        }
        a<?> aVar = new a<>(abstractC1449t, xVar);
        a<?> aVarO = this.f17245l.o(abstractC1449t, aVar);
        if (aVarO != null && aVarO.f17247b != xVar) {
            throw new IllegalArgumentException("This source was already added with the different observer");
        }
        if (aVarO == null && h()) {
            aVar.a();
        }
    }

    public <S> void q(AbstractC1449t<S> abstractC1449t) {
        a<?> aVarP = this.f17245l.p(abstractC1449t);
        if (aVarP != null) {
            aVarP.c();
        }
    }
}
