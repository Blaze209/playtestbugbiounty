package Z3;

import java.io.File;
import java.util.List;

/* JADX INFO: compiled from: DataCacheGenerator.java */
/* JADX INFO: loaded from: classes.dex */
class c implements f, com.bumptech.glide.load.data.d.a<Object> {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private volatile d4.n.a<?> f12498A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private File f12499B;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final List<X3.f> f12500q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final g<?> f12501u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final f.a f12502v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f12503w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private X3.f f12504x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private List<p056d4.n<File, ?>> f12505y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f12506z;

    c(g<?> gVar, f.a aVar) {
        this(gVar.c(), gVar, aVar);
    }

    private boolean b() {
        return this.f12506z < this.f12505y.size();
    }

    @Override // Z3.f
    public boolean a() {
        while (true) {
            boolean z10 = false;
            if (this.f12505y != null && b()) {
                this.f12498A = null;
                while (!z10 && b()) {
                    List<p056d4.n<File, ?>> list = this.f12505y;
                    int i10 = this.f12506z;
                    this.f12506z = i10 + 1;
                    this.f12498A = list.get(i10).b(this.f12499B, this.f12501u.s(), this.f12501u.f(), this.f12501u.k());
                    if (this.f12498A != null && this.f12501u.t(this.f12498A.f30907c.a())) {
                        this.f12498A.f30907c.e(this.f12501u.l(), this);
                        z10 = true;
                    }
                }
                return z10;
            }
            int i11 = this.f12503w + 1;
            this.f12503w = i11;
            if (i11 >= this.f12500q.size()) {
                return false;
            }
            X3.f fVar = this.f12500q.get(this.f12503w);
            File fileB = this.f12501u.d().b(new d(fVar, this.f12501u.o()));
            this.f12499B = fileB;
            if (fileB != null) {
                this.f12504x = fVar;
                this.f12505y = this.f12501u.j(fileB);
                this.f12506z = 0;
            }
        }
    }

    @Override // com.bumptech.glide.load.data.d.a
    public void c(Exception exc) {
        this.f12502v.e(this.f12504x, exc, this.f12498A.f30907c, X3.a.DATA_DISK_CACHE);
    }

    @Override // Z3.f
    public void cancel() {
        d4.n.a<?> aVar = this.f12498A;
        if (aVar != null) {
            aVar.f30907c.cancel();
        }
    }

    @Override // com.bumptech.glide.load.data.d.a
    public void f(Object obj) {
        this.f12502v.b(this.f12504x, obj, this.f12498A.f30907c, X3.a.DATA_DISK_CACHE, this.f12504x);
    }

    c(List<X3.f> list, g<?> gVar, f.a aVar) {
        this.f12503w = -1;
        this.f12500q = list;
        this.f12501u = gVar;
        this.f12502v = aVar;
    }
}
