package Z3;

/* JADX INFO: compiled from: DiskCacheStrategy.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j f12589a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final j f12590b = new b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final j f12591c = new c();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final j f12592d = new d();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final j f12593e = new e();

    /* JADX INFO: compiled from: DiskCacheStrategy.java */
    class a extends j {
        a() {
        }

        @Override // Z3.j
        public boolean a() {
            return true;
        }

        @Override // Z3.j
        public boolean b() {
            return true;
        }

        @Override // Z3.j
        public boolean c(X3.a aVar) {
            return aVar == X3.a.REMOTE;
        }

        @Override // Z3.j
        public boolean d(boolean z10, X3.a aVar, X3.c cVar) {
            return (aVar == X3.a.RESOURCE_DISK_CACHE || aVar == X3.a.MEMORY_CACHE) ? false : true;
        }
    }

    /* JADX INFO: compiled from: DiskCacheStrategy.java */
    class b extends j {
        b() {
        }

        @Override // Z3.j
        public boolean a() {
            return false;
        }

        @Override // Z3.j
        public boolean b() {
            return false;
        }

        @Override // Z3.j
        public boolean c(X3.a aVar) {
            return false;
        }

        @Override // Z3.j
        public boolean d(boolean z10, X3.a aVar, X3.c cVar) {
            return false;
        }
    }

    /* JADX INFO: compiled from: DiskCacheStrategy.java */
    class c extends j {
        c() {
        }

        @Override // Z3.j
        public boolean a() {
            return true;
        }

        @Override // Z3.j
        public boolean b() {
            return false;
        }

        @Override // Z3.j
        public boolean c(X3.a aVar) {
            return (aVar == X3.a.DATA_DISK_CACHE || aVar == X3.a.MEMORY_CACHE) ? false : true;
        }

        @Override // Z3.j
        public boolean d(boolean z10, X3.a aVar, X3.c cVar) {
            return false;
        }
    }

    /* JADX INFO: compiled from: DiskCacheStrategy.java */
    class d extends j {
        d() {
        }

        @Override // Z3.j
        public boolean a() {
            return false;
        }

        @Override // Z3.j
        public boolean b() {
            return true;
        }

        @Override // Z3.j
        public boolean c(X3.a aVar) {
            return false;
        }

        @Override // Z3.j
        public boolean d(boolean z10, X3.a aVar, X3.c cVar) {
            return (aVar == X3.a.RESOURCE_DISK_CACHE || aVar == X3.a.MEMORY_CACHE) ? false : true;
        }
    }

    /* JADX INFO: compiled from: DiskCacheStrategy.java */
    class e extends j {
        e() {
        }

        @Override // Z3.j
        public boolean a() {
            return true;
        }

        @Override // Z3.j
        public boolean b() {
            return true;
        }

        @Override // Z3.j
        public boolean c(X3.a aVar) {
            return aVar == X3.a.REMOTE;
        }

        @Override // Z3.j
        public boolean d(boolean z10, X3.a aVar, X3.c cVar) {
            return ((z10 && aVar == X3.a.DATA_DISK_CACHE) || aVar == X3.a.LOCAL) && cVar == X3.c.TRANSFORMED;
        }
    }

    public abstract boolean a();

    public abstract boolean b();

    public abstract boolean c(X3.a aVar);

    public abstract boolean d(boolean z10, X3.a aVar, X3.c cVar);
}
