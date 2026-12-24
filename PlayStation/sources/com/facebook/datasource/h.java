package com.facebook.datasource;

import L4.k;
import L4.n;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: IncreasingQualityDataSourceSupplier.java */
/* JADX INFO: loaded from: classes.dex */
public class h<T> implements n<c<T>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<n<c<T>>> f23497a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f23498b;

    private h(List<n<c<T>>> list, boolean z10) {
        k.c(!list.isEmpty(), "List of suppliers is empty!");
        this.f23497a = list;
        this.f23498b = z10;
    }

    public static <T> h<T> c(List<n<c<T>>> list, boolean z10) {
        return new h<>(list, z10);
    }

    @Override // L4.n
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public c<T> get() {
        return new a();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof h) {
            return L4.i.a(this.f23497a, ((h) obj).f23497a);
        }
        return false;
    }

    public int hashCode() {
        return this.f23497a.hashCode();
    }

    public String toString() {
        return L4.i.b(this).b("list", this.f23497a).toString();
    }

    /* JADX INFO: compiled from: IncreasingQualityDataSourceSupplier.java */
    private class a extends com.facebook.datasource.a<T> {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private ArrayList<c<T>> f23499h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f23500i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f23501j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private AtomicInteger f23502k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private Throwable f23503l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private Map<String, Object> f23504m;

        public a() {
            if (h.this.f23498b) {
                return;
            }
            z();
        }

        private synchronized c<T> A(int i10) {
            c<T> cVar;
            ArrayList<c<T>> arrayList = this.f23499h;
            cVar = null;
            if (arrayList != null && i10 < arrayList.size()) {
                cVar = this.f23499h.set(i10, null);
            }
            return cVar;
        }

        private synchronized c<T> B(int i10) {
            ArrayList<c<T>> arrayList;
            arrayList = this.f23499h;
            return (arrayList == null || i10 >= arrayList.size()) ? null : this.f23499h.get(i10);
        }

        private synchronized c<T> C() {
            return B(this.f23500i);
        }

        private void D() {
            Throwable th;
            if (this.f23502k.incrementAndGet() != this.f23501j || (th = this.f23503l) == null) {
                return;
            }
            p(th, this.f23504m);
        }

        private void E(int i10, c<T> cVar, boolean z10) {
            synchronized (this) {
                try {
                    int i11 = this.f23500i;
                    if (cVar == B(i10) && i10 != this.f23500i) {
                        if (C() == null || (z10 && i10 < this.f23500i)) {
                            this.f23500i = i10;
                        } else {
                            i10 = i11;
                        }
                        while (i11 > i10) {
                            y(A(i11));
                            i11--;
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void F(int i10, c<T> cVar) {
            y(H(i10, cVar));
            if (i10 == 0) {
                this.f23503l = cVar.c();
                this.f23504m = cVar.getExtras();
            }
            D();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void G(int i10, c<T> cVar) {
            E(i10, cVar, cVar.b());
            if (cVar == C()) {
                t(null, i10 == 0 && cVar.b(), cVar.getExtras());
            }
            D();
        }

        private synchronized c<T> H(int i10, c<T> cVar) {
            if (cVar == C()) {
                return null;
            }
            if (cVar != B(i10)) {
                return cVar;
            }
            return A(i10);
        }

        private void y(c<T> cVar) {
            if (cVar != null) {
                cVar.close();
            }
        }

        private void z() {
            if (this.f23502k != null) {
                return;
            }
            synchronized (this) {
                try {
                    if (this.f23502k == null) {
                        this.f23502k = new AtomicInteger(0);
                        int size = h.this.f23497a.size();
                        this.f23501j = size;
                        this.f23500i = size;
                        this.f23499h = new ArrayList<>(size);
                        for (int i10 = 0; i10 < size; i10++) {
                            c<T> cVar = (c) ((n) h.this.f23497a.get(i10)).get();
                            this.f23499h.add(cVar);
                            cVar.f(new C0295a(i10), J4.a.b());
                            if (cVar.a()) {
                                break;
                            }
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.facebook.datasource.a, com.facebook.datasource.c
        public synchronized boolean a() {
            c<T> cVarC;
            try {
                if (h.this.f23498b) {
                    z();
                }
                cVarC = C();
            } catch (Throwable th) {
                throw th;
            }
            return cVarC != null && cVarC.a();
        }

        @Override // com.facebook.datasource.a, com.facebook.datasource.c
        public boolean close() {
            if (h.this.f23498b) {
                z();
            }
            synchronized (this) {
                try {
                    if (!super.close()) {
                        return false;
                    }
                    ArrayList<c<T>> arrayList = this.f23499h;
                    this.f23499h = null;
                    if (arrayList == null) {
                        return true;
                    }
                    for (int i10 = 0; i10 < arrayList.size(); i10++) {
                        y(arrayList.get(i10));
                    }
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.facebook.datasource.a, com.facebook.datasource.c
        public synchronized T getResult() {
            c<T> cVarC;
            try {
                if (h.this.f23498b) {
                    z();
                }
                cVarC = C();
            } catch (Throwable th) {
                throw th;
            }
            return cVarC != null ? cVarC.getResult() : null;
        }

        /* JADX INFO: renamed from: com.facebook.datasource.h$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: IncreasingQualityDataSourceSupplier.java */
        private class C0295a implements e<T> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private int f23506a;

            public C0295a(int i10) {
                this.f23506a = i10;
            }

            @Override // com.facebook.datasource.e
            public void onFailure(c<T> cVar) {
                a.this.F(this.f23506a, cVar);
            }

            @Override // com.facebook.datasource.e
            public void onNewResult(c<T> cVar) {
                if (cVar.a()) {
                    a.this.G(this.f23506a, cVar);
                } else if (cVar.b()) {
                    a.this.F(this.f23506a, cVar);
                }
            }

            @Override // com.facebook.datasource.e
            public void onProgressUpdate(c<T> cVar) {
                if (this.f23506a == 0) {
                    a.this.r(cVar.d());
                }
            }

            @Override // com.facebook.datasource.e
            public void onCancellation(c<T> cVar) {
            }
        }
    }
}
