package O;

/* JADX INFO: compiled from: ResolutionSelector.java */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final O.a f6382a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d f6383b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f6384c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f6385d;

    c(O.a aVar, d dVar, b bVar, int i10) {
        this.f6382a = aVar;
        this.f6383b = dVar;
        this.f6384c = bVar;
        this.f6385d = i10;
    }

    public int a() {
        return this.f6385d;
    }

    public O.a b() {
        return this.f6382a;
    }

    public b c() {
        return this.f6384c;
    }

    public d d() {
        return this.f6383b;
    }

    /* JADX INFO: compiled from: ResolutionSelector.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private O.a f6386a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private d f6387b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private b f6388c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f6389d;

        public a() {
            this.f6386a = O.a.f6378c;
            this.f6387b = null;
            this.f6388c = null;
            this.f6389d = 0;
        }

        public static a b(c cVar) {
            return new a(cVar);
        }

        public c a() {
            return new c(this.f6386a, this.f6387b, this.f6388c, this.f6389d);
        }

        public a c(int i10) {
            this.f6389d = i10;
            return this;
        }

        public a d(O.a aVar) {
            this.f6386a = aVar;
            return this;
        }

        public a e(b bVar) {
            this.f6388c = bVar;
            return this;
        }

        public a f(d dVar) {
            this.f6387b = dVar;
            return this;
        }

        private a(c cVar) {
            this.f6386a = O.a.f6378c;
            this.f6387b = null;
            this.f6388c = null;
            this.f6389d = 0;
            this.f6386a = cVar.b();
            this.f6387b = cVar.d();
            this.f6388c = cVar.c();
            this.f6389d = cVar.a();
        }
    }
}
