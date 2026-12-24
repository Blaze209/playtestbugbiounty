package Z3;

import java.io.File;
import java.util.List;

/* JADX INFO: compiled from: ResourceCacheGenerator.java */
/* JADX INFO: loaded from: classes.dex */
class w implements f, com.bumptech.glide.load.data.d.a<Object> {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private volatile d4.n.a<?> f12689A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private File f12690B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private x f12691C;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final f.a f12692q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final g<?> f12693u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f12694v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f12695w = -1;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private X3.f f12696x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private List<p056d4.n<File, ?>> f12697y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f12698z;

    w(g<?> gVar, f.a aVar) {
        this.f12693u = gVar;
        this.f12692q = aVar;
    }

    private boolean b() {
        return this.f12698z < this.f12697y.size();
    }

    @Override // Z3.f
    public boolean a() {
        List<X3.f> listC = this.f12693u.c();
        boolean z10 = false;
        if (listC.isEmpty()) {
            return false;
        }
        List<Class<?>> listM = this.f12693u.m();
        if (listM.isEmpty()) {
            if (File.class.equals(this.f12693u.q())) {
                return false;
            }
            throw new IllegalStateException("Failed to find any load path from " + this.f12693u.i() + " to " + this.f12693u.q());
        }
        while (true) {
            if (this.f12697y != null && b()) {
                this.f12689A = null;
                while (!z10 && b()) {
                    List<p056d4.n<File, ?>> list = this.f12697y;
                    int i10 = this.f12698z;
                    this.f12698z = i10 + 1;
                    this.f12689A = list.get(i10).b(this.f12690B, this.f12693u.s(), this.f12693u.f(), this.f12693u.k());
                    if (this.f12689A != null && this.f12693u.t(this.f12689A.f30907c.a())) {
                        this.f12689A.f30907c.e(this.f12693u.l(), this);
                        z10 = true;
                    }
                }
                return z10;
            }
            int i11 = this.f12695w + 1;
            this.f12695w = i11;
            if (i11 >= listM.size()) {
                int i12 = this.f12694v + 1;
                this.f12694v = i12;
                if (i12 >= listC.size()) {
                    return false;
                }
                this.f12695w = 0;
            }
            X3.f fVar = listC.get(this.f12694v);
            Class<?> cls = listM.get(this.f12695w);
            this.f12691C = new x(this.f12693u.b(), fVar, this.f12693u.o(), this.f12693u.s(), this.f12693u.f(), this.f12693u.r(cls), cls, this.f12693u.k());
            File fileB = this.f12693u.d().b(this.f12691C);
            this.f12690B = fileB;
            if (fileB != null) {
                this.f12696x = fVar;
                this.f12697y = this.f12693u.j(fileB);
                this.f12698z = 0;
            }
        }
    }

    @Override // com.bumptech.glide.load.data.d.a
    public void c(Exception exc) {
        this.f12692q.e(this.f12691C, exc, this.f12689A.f30907c, X3.a.RESOURCE_DISK_CACHE);
    }

    @Override // Z3.f
    public void cancel() {
        d4.n.a<?> aVar = this.f12689A;
        if (aVar != null) {
            aVar.f30907c.cancel();
        }
    }

    @Override // com.bumptech.glide.load.data.d.a
    public void f(Object obj) {
        this.f12692q.b(this.f12696x, obj, this.f12689A.f30907c, X3.a.RESOURCE_DISK_CACHE, this.f12691C);
    }
}
