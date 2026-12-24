package G4;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: DiskStorageCache.java */
/* JADX INFO: loaded from: classes.dex */
public class g implements k, I4.a {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final Class<?> f3163r = g.class;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final long f3164s = TimeUnit.HOURS.toMillis(2);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final long f3165t = TimeUnit.MINUTES.toMillis(30);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f3166a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f3167b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final CountDownLatch f3168c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f3169d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final F4.c f3170e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final Set<String> f3171f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f3172g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final long f3173h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Q4.a f3174i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final f f3175j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final j f3176k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final F4.a f3177l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final boolean f3178m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final b f3179n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final S4.a f3180o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final Object f3181p = new Object();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f3182q;

    /* JADX INFO: compiled from: DiskStorageCache.java */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (g.this.f3181p) {
                g.this.p();
            }
            g.this.f3182q = true;
            g.this.f3168c.countDown();
        }
    }

    /* JADX INFO: compiled from: DiskStorageCache.java */
    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f3184a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f3185b = -1;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f3186c = -1;

        b() {
        }

        public synchronized long a() {
            return this.f3186c;
        }

        public synchronized long b() {
            return this.f3185b;
        }

        public synchronized void c(long j10, long j11) {
            if (this.f3184a) {
                this.f3185b += j10;
                this.f3186c += j11;
            }
        }

        public synchronized boolean d() {
            return this.f3184a;
        }

        public synchronized void e() {
            this.f3184a = false;
            this.f3186c = -1L;
            this.f3185b = -1L;
        }

        public synchronized void f(long j10, long j11) {
            this.f3186c = j11;
            this.f3185b = j10;
            this.f3184a = true;
        }
    }

    /* JADX INFO: compiled from: DiskStorageCache.java */
    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f3187a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f3188b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f3189c;

        public c(long j10, long j11, long j12) {
            this.f3187a = j10;
            this.f3188b = j11;
            this.f3189c = j12;
        }
    }

    public g(f fVar, j jVar, c cVar, F4.c cVar2, F4.a aVar, I4.b bVar, Executor executor, boolean z10) {
        this.f3166a = cVar.f3188b;
        long j10 = cVar.f3189c;
        this.f3167b = j10;
        this.f3169d = j10;
        this.f3174i = Q4.a.d();
        this.f3175j = fVar;
        this.f3176k = jVar;
        this.f3172g = -1L;
        this.f3170e = cVar2;
        this.f3173h = cVar.f3187a;
        this.f3177l = aVar;
        this.f3179n = new b();
        this.f3180o = S4.d.a();
        this.f3178m = z10;
        this.f3171f = new HashSet();
        if (bVar != null) {
            bVar.a(this);
        }
        if (!z10) {
            this.f3168c = new CountDownLatch(0);
        } else {
            this.f3168c = new CountDownLatch(1);
            executor.execute(new a());
        }
    }

    private E4.a l(f.b bVar, F4.d dVar, String str) {
        E4.a aVarH;
        synchronized (this.f3181p) {
            aVarH = bVar.h(dVar);
            this.f3171f.add(str);
            this.f3179n.c(aVarH.size(), 1L);
        }
        return aVarH;
    }

    private void m(long j10, F4.c.a aVar) throws IOException {
        try {
            Collection<f.a> collectionN = n(this.f3175j.h());
            long jB = this.f3179n.b();
            long j11 = jB - j10;
            int i10 = 0;
            long j12 = 0;
            for (f.a aVar2 : collectionN) {
                if (j12 > j11) {
                    break;
                }
                long jE = this.f3175j.e(aVar2);
                this.f3171f.remove(aVar2.getId());
                if (jE > 0) {
                    i10++;
                    j12 += jE;
                    l lVarE = l.a().j(aVar2.getId()).g(aVar).i(jE).f(jB - j12).e(j10);
                    F4.c cVar = this.f3170e;
                    if (cVar != null) {
                        cVar.c(lVarE);
                    }
                    lVarE.b();
                }
            }
            this.f3179n.c(-j12, -i10);
            this.f3175j.b();
        } catch (IOException e10) {
            this.f3177l.a(F4.a.EnumC0035a.EVICTION, f3163r, "evictAboveSize: " + e10.getMessage(), e10);
            throw e10;
        }
    }

    private Collection<f.a> n(Collection<f.a> collection) {
        long jNow = this.f3180o.now() + f3164s;
        ArrayList arrayList = new ArrayList(collection.size());
        ArrayList arrayList2 = new ArrayList(collection.size());
        for (f.a aVar : collection) {
            if (aVar.b() > jNow) {
                arrayList.add(aVar);
            } else {
                arrayList2.add(aVar);
            }
        }
        Collections.sort(arrayList2, this.f3176k.get());
        arrayList.addAll(arrayList2);
        return arrayList;
    }

    private void o() {
        synchronized (this.f3181p) {
            try {
                boolean zP = p();
                s();
                long jB = this.f3179n.b();
                if (jB > this.f3169d && !zP) {
                    this.f3179n.e();
                    p();
                }
                long j10 = this.f3169d;
                if (jB > j10) {
                    m((j10 * 9) / 10, F4.c.a.CACHE_FULL);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean p() {
        long jNow = this.f3180o.now();
        if (this.f3179n.d()) {
            long j10 = this.f3172g;
            if (j10 != -1 && jNow - j10 <= f3165t) {
                return false;
            }
        }
        return q();
    }

    private boolean q() {
        long j10;
        long jNow = this.f3180o.now();
        long j11 = f3164s + jNow;
        Set<String> hashSet = (this.f3178m && this.f3171f.isEmpty()) ? this.f3171f : this.f3178m ? new HashSet<>() : null;
        try {
            long jA = 0;
            long jMax = -1;
            int iA = 0;
            boolean z10 = false;
            int i10 = 0;
            int i11 = 0;
            for (f.a aVar : this.f3175j.h()) {
                i10++;
                jA += aVar.a();
                if (aVar.b() > j11) {
                    i11++;
                    iA = (int) (((long) iA) + aVar.a());
                    j10 = j11;
                    jMax = Math.max(aVar.b() - jNow, jMax);
                    z10 = true;
                } else {
                    j10 = j11;
                    if (this.f3178m) {
                        L4.k.g(hashSet);
                        hashSet.add(aVar.getId());
                    }
                }
                j11 = j10;
            }
            if (z10) {
                this.f3177l.a(F4.a.EnumC0035a.READ_INVALID_ENTRY, f3163r, "Future timestamp found in " + i11 + " files , with a total size of " + iA + " bytes, and a maximum time delta of " + jMax + "ms", null);
            }
            long j12 = i10;
            if (this.f3179n.a() != j12 || this.f3179n.b() != jA) {
                if (this.f3178m && this.f3171f != hashSet) {
                    L4.k.g(hashSet);
                    this.f3171f.clear();
                    this.f3171f.addAll(hashSet);
                }
                this.f3179n.f(jA, j12);
            }
            this.f3172g = jNow;
            return true;
        } catch (IOException e10) {
            this.f3177l.a(F4.a.EnumC0035a.GENERIC_IO, f3163r, "calcFileCacheSize: " + e10.getMessage(), e10);
            return false;
        }
    }

    private f.b r(String str, F4.d dVar) {
        o();
        return this.f3175j.c(str, dVar);
    }

    private void s() {
        if (this.f3174i.f(this.f3175j.isExternal() ? Q4.a.EnumC0103a.EXTERNAL : Q4.a.EnumC0103a.INTERNAL, this.f3167b - this.f3179n.b())) {
            this.f3169d = this.f3166a;
        } else {
            this.f3169d = this.f3167b;
        }
    }

    @Override // G4.k
    public void a() {
        synchronized (this.f3181p) {
            try {
                this.f3175j.a();
                this.f3171f.clear();
                F4.c cVar = this.f3170e;
                if (cVar != null) {
                    cVar.d();
                }
            } catch (IOException | NullPointerException e10) {
                this.f3177l.a(F4.a.EnumC0035a.EVICTION, f3163r, "clearAll: " + e10.getMessage(), e10);
            }
            this.f3179n.e();
        }
    }

    @Override // G4.k
    public void b(F4.d dVar) {
        synchronized (this.f3181p) {
            try {
                List<String> listB = F4.e.b(dVar);
                for (int i10 = 0; i10 < listB.size(); i10++) {
                    String str = listB.get(i10);
                    this.f3175j.remove(str);
                    this.f3171f.remove(str);
                }
            } catch (IOException e10) {
                this.f3177l.a(F4.a.EnumC0035a.DELETE_FILE, f3163r, "delete: " + e10.getMessage(), e10);
            }
        }
    }

    @Override // G4.k
    public E4.a c(F4.d dVar, F4.j jVar) {
        String strA;
        l lVarD = l.a().d(dVar);
        F4.c cVar = this.f3170e;
        if (cVar != null) {
            cVar.a(lVarD);
        }
        synchronized (this.f3181p) {
            strA = F4.e.a(dVar);
        }
        lVarD.j(strA);
        try {
            try {
                f.b bVarR = r(strA, dVar);
                try {
                    bVarR.i(jVar, dVar);
                    E4.a aVarL = l(bVarR, dVar, strA);
                    lVarD.i(aVarL.size()).f(this.f3179n.b());
                    F4.c cVar2 = this.f3170e;
                    if (cVar2 != null) {
                        cVar2.g(lVarD);
                    }
                    if (!bVarR.g()) {
                        M4.a.i(f3163r, "Failed to delete temp file");
                    }
                    lVarD.b();
                    return aVarL;
                } catch (Throwable th) {
                    if (!bVarR.g()) {
                        M4.a.i(f3163r, "Failed to delete temp file");
                    }
                    throw th;
                }
            } catch (IOException e10) {
                lVarD.h(e10);
                F4.c cVar3 = this.f3170e;
                if (cVar3 != null) {
                    cVar3.f(lVarD);
                }
                M4.a.j(f3163r, "Failed inserting a file into the cache", e10);
                throw e10;
            }
        } catch (Throwable th2) {
            lVarD.b();
            throw th2;
        }
    }

    @Override // G4.k
    public boolean d(F4.d dVar) throws Throwable {
        String str;
        IOException e10;
        String str2 = null;
        try {
            try {
                synchronized (this.f3181p) {
                    try {
                        List<String> listB = F4.e.b(dVar);
                        int i10 = 0;
                        while (i10 < listB.size()) {
                            String str3 = listB.get(i10);
                            if (this.f3175j.d(str3, dVar)) {
                                this.f3171f.add(str3);
                                return true;
                            }
                            i10++;
                            str2 = str3;
                        }
                        return false;
                    } catch (Throwable th) {
                        str = str2;
                        th = th;
                        try {
                            throw th;
                        } catch (IOException e11) {
                            e10 = e11;
                            l lVarH = l.a().d(dVar).j(str).h(e10);
                            F4.c cVar = this.f3170e;
                            if (cVar != null) {
                                cVar.e(lVarH);
                            }
                            lVarH.b();
                            return false;
                        }
                    }
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e12) {
            str = null;
            e10 = e12;
        }
    }

    @Override // G4.k
    public boolean e(F4.d dVar) {
        synchronized (this.f3181p) {
            if (f(dVar)) {
                return true;
            }
            try {
                List<String> listB = F4.e.b(dVar);
                for (int i10 = 0; i10 < listB.size(); i10++) {
                    String str = listB.get(i10);
                    if (this.f3175j.f(str, dVar)) {
                        this.f3171f.add(str);
                        return true;
                    }
                }
                return false;
            } catch (IOException unused) {
                return false;
            }
        }
    }

    @Override // G4.k
    public boolean f(F4.d dVar) {
        synchronized (this.f3181p) {
            try {
                List<String> listB = F4.e.b(dVar);
                for (int i10 = 0; i10 < listB.size(); i10++) {
                    if (this.f3171f.contains(listB.get(i10))) {
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // G4.k
    public E4.a g(F4.d dVar) {
        E4.a aVarG;
        l lVarD = l.a().d(dVar);
        try {
            try {
                synchronized (this.f3181p) {
                    try {
                        List<String> listB = F4.e.b(dVar);
                        String str = null;
                        aVarG = null;
                        for (int i10 = 0; i10 < listB.size(); i10++) {
                            str = listB.get(i10);
                            lVarD.j(str);
                            aVarG = this.f3175j.g(str, dVar);
                            if (aVarG != null) {
                                break;
                            }
                        }
                        if (aVarG == null) {
                            F4.c cVar = this.f3170e;
                            if (cVar != null) {
                                cVar.b(lVarD);
                            }
                            this.f3171f.remove(str);
                        } else {
                            L4.k.g(str);
                            F4.c cVar2 = this.f3170e;
                            if (cVar2 != null) {
                                cVar2.h(lVarD);
                            }
                            this.f3171f.add(str);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                lVarD.b();
                return aVarG;
            } catch (IOException e10) {
                this.f3177l.a(F4.a.EnumC0035a.GENERIC_IO, f3163r, "getResource", e10);
                lVarD.h(e10);
                F4.c cVar3 = this.f3170e;
                if (cVar3 != null) {
                    cVar3.e(lVarD);
                }
                lVarD.b();
                return null;
            }
        } catch (Throwable th2) {
            lVarD.b();
            throw th2;
        }
    }
}
