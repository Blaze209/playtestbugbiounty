package p003a0;

import A.InterfaceC0628m0;

/* JADX INFO: compiled from: AutoValue_VideoMimeInfo.java */
/* JADX INFO: loaded from: classes.dex */
final class i extends n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f12983a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f12984b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final InterfaceC0628m0.c f12985c;

    /* JADX INFO: compiled from: AutoValue_VideoMimeInfo.java */
    static final class b extends n.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f12986a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Integer f12987b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private InterfaceC0628m0.c f12988c;

        b() {
        }

        @Override // a0.n.a
        public n b() {
            String str = "";
            if (this.f12986a == null) {
                str = " mimeType";
            }
            if (this.f12987b == null) {
                str = str + " profile";
            }
            if (str.isEmpty()) {
                return new i(this.f12986a, this.f12987b.intValue(), this.f12988c);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // a0.n.a
        public n.a c(InterfaceC0628m0.c cVar) {
            this.f12988c = cVar;
            return this;
        }

        protected n.a d(String str) {
            if (str == null) {
                throw new NullPointerException("Null mimeType");
            }
            this.f12986a = str;
            return this;
        }

        @Override // a0.j.a
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public n.a a(int i10) {
            this.f12987b = Integer.valueOf(i10);
            return this;
        }
    }

    @Override // p003a0.j
    public String a() {
        return this.f12983a;
    }

    @Override // p003a0.j
    public int b() {
        return this.f12984b;
    }

    @Override // p003a0.n
    public InterfaceC0628m0.c d() {
        return this.f12985c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        if (this.f12983a.equals(nVar.a()) && this.f12984b == nVar.b()) {
            InterfaceC0628m0.c cVar = this.f12985c;
            if (cVar == null) {
                if (nVar.d() == null) {
                    return true;
                }
            } else if (cVar.equals(nVar.d())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (((this.f12983a.hashCode() ^ 1000003) * 1000003) ^ this.f12984b) * 1000003;
        InterfaceC0628m0.c cVar = this.f12985c;
        return iHashCode ^ (cVar == null ? 0 : cVar.hashCode());
    }

    public String toString() {
        return "VideoMimeInfo{mimeType=" + this.f12983a + ", profile=" + this.f12984b + ", compatibleVideoProfile=" + this.f12985c + "}";
    }

    private i(String str, int i10, InterfaceC0628m0.c cVar) {
        this.f12983a = str;
        this.f12984b = i10;
        this.f12985c = cVar;
    }
}
