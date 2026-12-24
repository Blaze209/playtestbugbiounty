package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: GapWorker.java */
/* JADX INFO: loaded from: classes.dex */
final class e implements Runnable {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    static final ThreadLocal<e> f20680x = new ThreadLocal<>();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    static Comparator<c> f20681y = new a();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    long f20683u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    long f20684v;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    ArrayList<RecyclerView> f20682q = new ArrayList<>();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private ArrayList<c> f20685w = new ArrayList<>();

    /* JADX INFO: compiled from: GapWorker.java */
    class a implements Comparator<c> {
        a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(c cVar, c cVar2) {
            RecyclerView recyclerView = cVar.f20693d;
            if ((recyclerView == null) != (cVar2.f20693d == null)) {
                return recyclerView == null ? 1 : -1;
            }
            boolean z10 = cVar.f20690a;
            if (z10 != cVar2.f20690a) {
                return z10 ? -1 : 1;
            }
            int i10 = cVar2.f20691b - cVar.f20691b;
            if (i10 != 0) {
                return i10;
            }
            int i11 = cVar.f20692c - cVar2.f20692c;
            if (i11 != 0) {
                return i11;
            }
            return 0;
        }
    }

    /* JADX INFO: compiled from: GapWorker.java */
    @SuppressLint({"VisibleForTests"})
    static class b implements RecyclerView.p.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f20686a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f20687b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int[] f20688c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f20689d;

        b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.p.c
        public void a(int i10, int i11) {
            if (i10 < 0) {
                throw new IllegalArgumentException("Layout positions must be non-negative");
            }
            if (i11 < 0) {
                throw new IllegalArgumentException("Pixel distance must be non-negative");
            }
            int i12 = this.f20689d;
            int i13 = i12 * 2;
            int[] iArr = this.f20688c;
            if (iArr == null) {
                int[] iArr2 = new int[4];
                this.f20688c = iArr2;
                Arrays.fill(iArr2, -1);
            } else if (i13 >= iArr.length) {
                int[] iArr3 = new int[i12 * 4];
                this.f20688c = iArr3;
                System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            }
            int[] iArr4 = this.f20688c;
            iArr4[i13] = i10;
            iArr4[i13 + 1] = i11;
            this.f20689d++;
        }

        void b() {
            int[] iArr = this.f20688c;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            this.f20689d = 0;
        }

        void c(RecyclerView recyclerView, boolean z10) {
            this.f20689d = 0;
            int[] iArr = this.f20688c;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            RecyclerView.p pVar = recyclerView.f20327G;
            if (recyclerView.f20325F == null || pVar == null || !pVar.y0()) {
                return;
            }
            if (z10) {
                if (!recyclerView.f20386x.p()) {
                    pVar.u(recyclerView.f20325F.d(), this);
                }
            } else if (!recyclerView.p0()) {
                pVar.t(this.f20686a, this.f20687b, recyclerView.f20320C0, this);
            }
            int i10 = this.f20689d;
            if (i10 > pVar.f20487m) {
                pVar.f20487m = i10;
                pVar.f20488n = z10;
                recyclerView.f20382v.P();
            }
        }

        boolean d(int i10) {
            if (this.f20688c != null) {
                int i11 = this.f20689d * 2;
                for (int i12 = 0; i12 < i11; i12 += 2) {
                    if (this.f20688c[i12] == i10) {
                        return true;
                    }
                }
            }
            return false;
        }

        void e(int i10, int i11) {
            this.f20686a = i10;
            this.f20687b = i11;
        }
    }

    /* JADX INFO: compiled from: GapWorker.java */
    static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f20690a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f20691b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f20692c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public RecyclerView f20693d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f20694e;

        c() {
        }

        public void a() {
            this.f20690a = false;
            this.f20691b = 0;
            this.f20692c = 0;
            this.f20693d = null;
            this.f20694e = 0;
        }
    }

    e() {
    }

    private void b() {
        c cVar;
        int size = this.f20682q.size();
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            RecyclerView recyclerView = this.f20682q.get(i11);
            if (recyclerView.getWindowVisibility() == 0) {
                recyclerView.f20318B0.c(recyclerView, false);
                i10 += recyclerView.f20318B0.f20689d;
            }
        }
        this.f20685w.ensureCapacity(i10);
        int i12 = 0;
        for (int i13 = 0; i13 < size; i13++) {
            RecyclerView recyclerView2 = this.f20682q.get(i13);
            if (recyclerView2.getWindowVisibility() == 0) {
                b bVar = recyclerView2.f20318B0;
                int iAbs = Math.abs(bVar.f20686a) + Math.abs(bVar.f20687b);
                for (int i14 = 0; i14 < bVar.f20689d * 2; i14 += 2) {
                    if (i12 >= this.f20685w.size()) {
                        cVar = new c();
                        this.f20685w.add(cVar);
                    } else {
                        cVar = this.f20685w.get(i12);
                    }
                    int[] iArr = bVar.f20688c;
                    int i15 = iArr[i14 + 1];
                    cVar.f20690a = i15 <= iAbs;
                    cVar.f20691b = iAbs;
                    cVar.f20692c = i15;
                    cVar.f20693d = recyclerView2;
                    cVar.f20694e = iArr[i14];
                    i12++;
                }
            }
        }
        Collections.sort(this.f20685w, f20681y);
    }

    private void c(c cVar, long j10) {
        RecyclerView.F fI = i(cVar.f20693d, cVar.f20694e, cVar.f20690a ? Long.MAX_VALUE : j10);
        if (fI == null || fI.f20433b == null || !fI.s() || fI.t()) {
            return;
        }
        h(fI.f20433b.get(), j10);
    }

    private void d(long j10) {
        for (int i10 = 0; i10 < this.f20685w.size(); i10++) {
            c cVar = this.f20685w.get(i10);
            if (cVar.f20693d == null) {
                return;
            }
            c(cVar, j10);
            cVar.a();
        }
    }

    static boolean e(RecyclerView recyclerView, int i10) {
        int iJ = recyclerView.f20388y.j();
        for (int i11 = 0; i11 < iJ; i11++) {
            RecyclerView.F fI0 = RecyclerView.i0(recyclerView.f20388y.i(i11));
            if (fI0.f20434c == i10 && !fI0.t()) {
                return true;
            }
        }
        return false;
    }

    private void h(RecyclerView recyclerView, long j10) {
        if (recyclerView == null) {
            return;
        }
        if (recyclerView.f20360b0 && recyclerView.f20388y.j() != 0) {
            recyclerView.a1();
        }
        b bVar = recyclerView.f20318B0;
        bVar.c(recyclerView, true);
        if (bVar.f20689d != 0) {
            try {
                androidx.core.os.l.a("RV Nested Prefetch");
                recyclerView.f20320C0.f(recyclerView.f20325F);
                for (int i10 = 0; i10 < bVar.f20689d * 2; i10 += 2) {
                    i(recyclerView, bVar.f20688c[i10], j10);
                }
                androidx.core.os.l.b();
            } catch (Throwable th) {
                androidx.core.os.l.b();
                throw th;
            }
        }
    }

    private RecyclerView.F i(RecyclerView recyclerView, int i10, long j10) {
        if (e(recyclerView, i10)) {
            return null;
        }
        RecyclerView.w wVar = recyclerView.f20382v;
        try {
            recyclerView.K0();
            RecyclerView.F fN = wVar.N(i10, false, j10);
            if (fN != null) {
                if (!fN.s() || fN.t()) {
                    wVar.a(fN, false);
                } else {
                    wVar.G(fN.f20432a);
                }
            }
            return fN;
        } finally {
            recyclerView.M0(false);
        }
    }

    public void a(RecyclerView recyclerView) {
        this.f20682q.add(recyclerView);
    }

    void f(RecyclerView recyclerView, int i10, int i11) {
        if (recyclerView.isAttachedToWindow() && this.f20683u == 0) {
            this.f20683u = recyclerView.getNanoTime();
            recyclerView.post(this);
        }
        recyclerView.f20318B0.e(i10, i11);
    }

    void g(long j10) {
        b();
        d(j10);
    }

    public void j(RecyclerView recyclerView) {
        this.f20682q.remove(recyclerView);
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            androidx.core.os.l.a("RV Prefetch");
            if (!this.f20682q.isEmpty()) {
                int size = this.f20682q.size();
                long jMax = 0;
                for (int i10 = 0; i10 < size; i10++) {
                    RecyclerView recyclerView = this.f20682q.get(i10);
                    if (recyclerView.getWindowVisibility() == 0) {
                        jMax = Math.max(recyclerView.getDrawingTime(), jMax);
                    }
                }
                if (jMax != 0) {
                    g(TimeUnit.MILLISECONDS.toNanos(jMax) + this.f20684v);
                }
            }
        } finally {
            this.f20683u = 0L;
            androidx.core.os.l.b();
        }
    }
}
