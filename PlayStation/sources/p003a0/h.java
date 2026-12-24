package p003a0;

import A.InterfaceC0628m0;

/* JADX INFO: compiled from: AutoValue_AudioMimeInfo.java */
/* JADX INFO: loaded from: classes.dex */
final class h extends e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f12977a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f12978b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final InterfaceC0628m0.a f12979c;

    /* JADX INFO: compiled from: AutoValue_AudioMimeInfo.java */
    static final class b extends e.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f12980a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Integer f12981b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private InterfaceC0628m0.a f12982c;

        b() {
        }

        @Override // a0.e.a
        public e b() {
            String str = "";
            if (this.f12980a == null) {
                str = " mimeType";
            }
            if (this.f12981b == null) {
                str = str + " profile";
            }
            if (str.isEmpty()) {
                return new h(this.f12980a, this.f12981b.intValue(), this.f12982c);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // a0.e.a
        public e.a c(InterfaceC0628m0.a aVar) {
            this.f12982c = aVar;
            return this;
        }

        protected e.a d(String str) {
            if (str == null) {
                throw new NullPointerException("Null mimeType");
            }
            this.f12980a = str;
            return this;
        }

        @Override // a0.j.a
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public e.a a(int i10) {
            this.f12981b = Integer.valueOf(i10);
            return this;
        }
    }

    @Override // p003a0.j
    public String a() {
        return this.f12977a;
    }

    @Override // p003a0.j
    public int b() {
        return this.f12978b;
    }

    @Override // p003a0.e
    public InterfaceC0628m0.a d() {
        return this.f12979c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        if (this.f12977a.equals(eVar.a()) && this.f12978b == eVar.b()) {
            InterfaceC0628m0.a aVar = this.f12979c;
            if (aVar == null) {
                if (eVar.d() == null) {
                    return true;
                }
            } else if (aVar.equals(eVar.d())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (((this.f12977a.hashCode() ^ 1000003) * 1000003) ^ this.f12978b) * 1000003;
        InterfaceC0628m0.a aVar = this.f12979c;
        return iHashCode ^ (aVar == null ? 0 : aVar.hashCode());
    }

    public String toString() {
        return "AudioMimeInfo{mimeType=" + this.f12977a + ", profile=" + this.f12978b + ", compatibleAudioProfile=" + this.f12979c + "}";
    }

    private h(String str, int i10, InterfaceC0628m0.a aVar) {
        this.f12977a = str;
        this.f12978b = i10;
        this.f12979c = aVar;
    }
}
