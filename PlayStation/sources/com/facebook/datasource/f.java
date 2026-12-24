package com.facebook.datasource;

import L4.k;
import L4.n;
import java.util.List;

/* JADX INFO: compiled from: FirstAvailableDataSourceSupplier.java */
/* JADX INFO: loaded from: classes.dex */
public class f<T> implements n<c<T>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<n<c<T>>> f23491a;

    /* JADX INFO: compiled from: FirstAvailableDataSourceSupplier.java */
    private class a extends com.facebook.datasource.a<T> {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f23492h = 0;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private c<T> f23493i = null;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private c<T> f23494j = null;

        /* JADX INFO: renamed from: com.facebook.datasource.f$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: FirstAvailableDataSourceSupplier.java */
        private class C0294a implements e<T> {
            @Override // com.facebook.datasource.e
            public void onFailure(c<T> cVar) {
                a.this.D(cVar);
            }

            @Override // com.facebook.datasource.e
            public void onNewResult(c<T> cVar) {
                if (cVar.a()) {
                    a.this.E(cVar);
                } else if (cVar.b()) {
                    a.this.D(cVar);
                }
            }

            @Override // com.facebook.datasource.e
            public void onProgressUpdate(c<T> cVar) {
                a.this.r(Math.max(a.this.d(), cVar.d()));
            }

            private C0294a() {
            }

            @Override // com.facebook.datasource.e
            public void onCancellation(c<T> cVar) {
            }
        }

        public a() {
            if (G()) {
                return;
            }
            o(new RuntimeException("No data source supplier or supplier returned null."));
        }

        private synchronized c<T> A() {
            return this.f23494j;
        }

        private synchronized n<c<T>> B() {
            if (j() || this.f23492h >= f.this.f23491a.size()) {
                return null;
            }
            List list = f.this.f23491a;
            int i10 = this.f23492h;
            this.f23492h = i10 + 1;
            return (n) list.get(i10);
        }

        private void C(c<T> cVar, boolean z10) {
            c<T> cVar2;
            synchronized (this) {
                if (cVar == this.f23493i && cVar != (cVar2 = this.f23494j)) {
                    if (cVar2 == null || z10) {
                        this.f23494j = cVar;
                    } else {
                        cVar2 = null;
                    }
                    z(cVar2);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void D(c<T> cVar) {
            if (y(cVar)) {
                if (cVar != A()) {
                    z(cVar);
                }
                if (G()) {
                    return;
                }
                p(cVar.c(), cVar.getExtras());
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void E(c<T> cVar) {
            C(cVar, cVar.b());
            if (cVar == A()) {
                t(null, cVar.b(), cVar.getExtras());
            }
        }

        private synchronized boolean F(c<T> cVar) {
            if (j()) {
                return false;
            }
            this.f23493i = cVar;
            return true;
        }

        private boolean G() {
            n<c<T>> nVarB = B();
            c<T> cVar = nVarB != null ? nVarB.get() : null;
            if (!F(cVar) || cVar == null) {
                z(cVar);
                return false;
            }
            cVar.f(new C0294a(), J4.a.b());
            return true;
        }

        private synchronized boolean y(c<T> cVar) {
            if (!j() && cVar == this.f23493i) {
                this.f23493i = null;
                return true;
            }
            return false;
        }

        private void z(c<T> cVar) {
            if (cVar != null) {
                cVar.close();
            }
        }

        @Override // com.facebook.datasource.a, com.facebook.datasource.c
        public synchronized boolean a() {
            c<T> cVarA;
            cVarA = A();
            return cVarA != null && cVarA.a();
        }

        @Override // com.facebook.datasource.a, com.facebook.datasource.c
        public boolean close() {
            synchronized (this) {
                try {
                    if (!super.close()) {
                        return false;
                    }
                    c<T> cVar = this.f23493i;
                    this.f23493i = null;
                    c<T> cVar2 = this.f23494j;
                    this.f23494j = null;
                    z(cVar2);
                    z(cVar);
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.facebook.datasource.a, com.facebook.datasource.c
        public synchronized T getResult() {
            c<T> cVarA;
            cVarA = A();
            return cVarA != null ? cVarA.getResult() : null;
        }
    }

    private f(List<n<c<T>>> list) {
        k.c(!list.isEmpty(), "List of suppliers is empty!");
        this.f23491a = list;
    }

    public static <T> f<T> b(List<n<c<T>>> list) {
        return new f<>(list);
    }

    @Override // L4.n
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public c<T> get() {
        return new a();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f) {
            return L4.i.a(this.f23491a, ((f) obj).f23491a);
        }
        return false;
    }

    public int hashCode() {
        return this.f23491a.hashCode();
    }

    public String toString() {
        return L4.i.b(this).b("list", this.f23491a).toString();
    }
}
