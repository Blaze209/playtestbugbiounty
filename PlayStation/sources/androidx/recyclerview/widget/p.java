package androidx.recyclerview.widget;

import androidx.core.util.Pools$SimplePool;

/* JADX INFO: compiled from: ViewInfoStore.java */
/* JADX INFO: loaded from: classes.dex */
class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final p145j0.k<RecyclerView.F, a> f20736a = new p145j0.k<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final p145j0.h<RecyclerView.F> f20737b = new p145j0.h<>();

    /* JADX INFO: compiled from: ViewInfoStore.java */
    static class a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        static p340w0.d<a> f20738d = new Pools$SimplePool(20);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f20739a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        RecyclerView.m.c f20740b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        RecyclerView.m.c f20741c;

        private a() {
        }

        static void a() {
            while (f20738d.b() != null) {
            }
        }

        static a b() {
            a aVarB = f20738d.b();
            return aVarB == null ? new a() : aVarB;
        }

        static void c(a aVar) {
            aVar.f20739a = 0;
            aVar.f20740b = null;
            aVar.f20741c = null;
            f20738d.a(aVar);
        }
    }

    /* JADX INFO: compiled from: ViewInfoStore.java */
    interface b {
        void a(RecyclerView.F f10);

        void b(RecyclerView.F f10, RecyclerView.m.c cVar, RecyclerView.m.c cVar2);

        void c(RecyclerView.F f10, RecyclerView.m.c cVar, RecyclerView.m.c cVar2);

        void d(RecyclerView.F f10, RecyclerView.m.c cVar, RecyclerView.m.c cVar2);
    }

    p() {
    }

    private RecyclerView.m.c l(RecyclerView.F f10, int i10) {
        a aVarK;
        RecyclerView.m.c cVar;
        int iD = this.f20736a.d(f10);
        if (iD >= 0 && (aVarK = this.f20736a.k(iD)) != null) {
            int i11 = aVarK.f20739a;
            if ((i11 & i10) != 0) {
                int i12 = (~i10) & i11;
                aVarK.f20739a = i12;
                if (i10 == 4) {
                    cVar = aVarK.f20740b;
                } else {
                    if (i10 != 8) {
                        throw new IllegalArgumentException("Must provide flag PRE or POST");
                    }
                    cVar = aVarK.f20741c;
                }
                if ((i12 & 12) == 0) {
                    this.f20736a.i(iD);
                    a.c(aVarK);
                }
                return cVar;
            }
        }
        return null;
    }

    void a(RecyclerView.F f10, RecyclerView.m.c cVar) {
        a aVarB = this.f20736a.get(f10);
        if (aVarB == null) {
            aVarB = a.b();
            this.f20736a.put(f10, aVarB);
        }
        aVarB.f20739a |= 2;
        aVarB.f20740b = cVar;
    }

    void b(RecyclerView.F f10) {
        a aVarB = this.f20736a.get(f10);
        if (aVarB == null) {
            aVarB = a.b();
            this.f20736a.put(f10, aVarB);
        }
        aVarB.f20739a |= 1;
    }

    void c(long j10, RecyclerView.F f10) {
        this.f20737b.i(j10, f10);
    }

    void d(RecyclerView.F f10, RecyclerView.m.c cVar) {
        a aVarB = this.f20736a.get(f10);
        if (aVarB == null) {
            aVarB = a.b();
            this.f20736a.put(f10, aVarB);
        }
        aVarB.f20741c = cVar;
        aVarB.f20739a |= 8;
    }

    void e(RecyclerView.F f10, RecyclerView.m.c cVar) {
        a aVarB = this.f20736a.get(f10);
        if (aVarB == null) {
            aVarB = a.b();
            this.f20736a.put(f10, aVarB);
        }
        aVarB.f20740b = cVar;
        aVarB.f20739a |= 4;
    }

    void f() {
        this.f20736a.clear();
        this.f20737b.a();
    }

    RecyclerView.F g(long j10) {
        return this.f20737b.f(j10);
    }

    boolean h(RecyclerView.F f10) {
        a aVar = this.f20736a.get(f10);
        return (aVar == null || (aVar.f20739a & 1) == 0) ? false : true;
    }

    boolean i(RecyclerView.F f10) {
        a aVar = this.f20736a.get(f10);
        return (aVar == null || (aVar.f20739a & 4) == 0) ? false : true;
    }

    void j() {
        a.a();
    }

    public void k(RecyclerView.F f10) {
        p(f10);
    }

    RecyclerView.m.c m(RecyclerView.F f10) {
        return l(f10, 8);
    }

    RecyclerView.m.c n(RecyclerView.F f10) {
        return l(f10, 4);
    }

    void o(b bVar) {
        for (int size = this.f20736a.getSize() - 1; size >= 0; size--) {
            RecyclerView.F fG = this.f20736a.g(size);
            a aVarI = this.f20736a.i(size);
            int i10 = aVarI.f20739a;
            if ((i10 & 3) == 3) {
                bVar.a(fG);
            } else if ((i10 & 1) != 0) {
                RecyclerView.m.c cVar = aVarI.f20740b;
                if (cVar == null) {
                    bVar.a(fG);
                } else {
                    bVar.c(fG, cVar, aVarI.f20741c);
                }
            } else if ((i10 & 14) == 14) {
                bVar.b(fG, aVarI.f20740b, aVarI.f20741c);
            } else if ((i10 & 12) == 12) {
                bVar.d(fG, aVarI.f20740b, aVarI.f20741c);
            } else if ((i10 & 4) != 0) {
                bVar.c(fG, aVarI.f20740b, null);
            } else if ((i10 & 8) != 0) {
                bVar.b(fG, aVarI.f20740b, aVarI.f20741c);
            }
            a.c(aVarI);
        }
    }

    void p(RecyclerView.F f10) {
        a aVar = this.f20736a.get(f10);
        if (aVar == null) {
            return;
        }
        aVar.f20739a &= -2;
    }

    void q(RecyclerView.F f10) {
        for (int iL = this.f20737b.l() - 1; iL >= 0; iL--) {
            if (f10 == this.f20737b.m(iL)) {
                this.f20737b.k(iL);
                break;
            }
        }
        a aVarRemove = this.f20736a.remove(f10);
        if (aVarRemove != null) {
            a.c(aVarRemove);
        }
    }
}
