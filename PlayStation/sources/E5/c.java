package E5;

import I5.n;
import L4.i;
import O5.e;
import android.net.Uri;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: AnimatedFrameCache.java */
/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final F4.d f2053a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final n<F4.d, e> f2054b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final LinkedHashSet<F4.d> f2056d = new LinkedHashSet<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final n.b<F4.d> f2055c = new a();

    /* JADX INFO: compiled from: AnimatedFrameCache.java */
    class a implements n.b<F4.d> {
        a() {
        }

        @Override // I5.n.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(F4.d dVar, boolean z10) {
            c.this.f(dVar, z10);
        }
    }

    /* JADX INFO: compiled from: AnimatedFrameCache.java */
    static class b implements F4.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final F4.d f2058a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f2059b;

        public b(F4.d dVar, int i10) {
            this.f2058a = dVar;
            this.f2059b = i10;
        }

        @Override // F4.d
        public boolean a(Uri uri) {
            return this.f2058a.a(uri);
        }

        @Override // F4.d
        public boolean b() {
            return false;
        }

        @Override // F4.d
        /* JADX INFO: renamed from: c */
        public String getAnimationUriString() {
            return null;
        }

        @Override // F4.d
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f2059b == bVar.f2059b && this.f2058a.equals(bVar.f2058a);
        }

        @Override // F4.d
        public int hashCode() {
            return (this.f2058a.hashCode() * 1013) + this.f2059b;
        }

        public String toString() {
            return i.b(this).b("imageCacheKey", this.f2058a).a("frameIndex", this.f2059b).toString();
        }
    }

    public c(F4.d dVar, n<F4.d, e> nVar) {
        this.f2053a = dVar;
        this.f2054b = nVar;
    }

    private b e(int i10) {
        return new b(this.f2053a, i10);
    }

    private synchronized F4.d g() {
        F4.d next;
        Iterator<F4.d> it = this.f2056d.iterator();
        if (it.hasNext()) {
            next = it.next();
            it.remove();
        } else {
            next = null;
        }
        return next;
    }

    public P4.a<e> a(int i10, P4.a<e> aVar) {
        return this.f2054b.e(e(i10), aVar, this.f2055c);
    }

    public boolean b(int i10) {
        return this.f2054b.contains(e(i10));
    }

    public P4.a<e> c(int i10) {
        return this.f2054b.get(e(i10));
    }

    public P4.a<e> d() {
        P4.a<e> aVarD;
        do {
            F4.d dVarG = g();
            if (dVarG == null) {
                return null;
            }
            aVarD = this.f2054b.d(dVarG);
        } while (aVarD == null);
        return aVarD;
    }

    public synchronized void f(F4.d dVar, boolean z10) {
        try {
            if (z10) {
                this.f2056d.add(dVar);
            } else {
                this.f2056d.remove(dVar);
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
