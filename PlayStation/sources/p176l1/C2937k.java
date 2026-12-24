package p176l1;

/* JADX INFO: renamed from: l1.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AudioOffloadSupport.java */
/* JADX INFO: loaded from: classes.dex */
public final class C2937k {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C2937k f38921d = new b().d();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f38922a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f38923b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f38924c;

    /* JADX INFO: renamed from: l1.k$b */
    /* JADX INFO: compiled from: AudioOffloadSupport.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f38925a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f38926b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f38927c;

        public C2937k d() {
            if (this.f38925a || !(this.f38926b || this.f38927c)) {
                return new C2937k(this);
            }
            throw new IllegalStateException("Secondary offload attribute fields are true but primary isFormatSupported is false");
        }

        public b e(boolean z10) {
            this.f38925a = z10;
            return this;
        }

        public b f(boolean z10) {
            this.f38926b = z10;
            return this;
        }

        public b g(boolean z10) {
            this.f38927c = z10;
            return this;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C2937k.class != obj.getClass()) {
            return false;
        }
        C2937k c2937k = (C2937k) obj;
        return this.f38922a == c2937k.f38922a && this.f38923b == c2937k.f38923b && this.f38924c == c2937k.f38924c;
    }

    public int hashCode() {
        return ((this.f38922a ? 1 : 0) << 2) + ((this.f38923b ? 1 : 0) << 1) + (this.f38924c ? 1 : 0);
    }

    private C2937k(b bVar) {
        this.f38922a = bVar.f38925a;
        this.f38923b = bVar.f38926b;
        this.f38924c = bVar.f38927c;
    }
}
