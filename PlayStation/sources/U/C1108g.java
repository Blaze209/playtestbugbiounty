package U;

/* JADX INFO: renamed from: U.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_MediaSpec.java */
/* JADX INFO: loaded from: classes.dex */
final class C1108g extends AbstractC1124s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final K0 f9223a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AbstractC1096a f9224b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f9225c;

    /* JADX INFO: renamed from: U.g$b */
    /* JADX INFO: compiled from: AutoValue_MediaSpec.java */
    static final class b extends AbstractC1124s.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private K0 f9226a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private AbstractC1096a f9227b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Integer f9228c;

        @Override // U.AbstractC1124s.a
        public AbstractC1124s a() {
            String str = "";
            if (this.f9226a == null) {
                str = " videoSpec";
            }
            if (this.f9227b == null) {
                str = str + " audioSpec";
            }
            if (this.f9228c == null) {
                str = str + " outputFormat";
            }
            if (str.isEmpty()) {
                return new C1108g(this.f9226a, this.f9227b, this.f9228c.intValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // U.AbstractC1124s.a
        K0 c() {
            K0 k10 = this.f9226a;
            if (k10 != null) {
                return k10;
            }
            throw new IllegalStateException("Property \"videoSpec\" has not been set");
        }

        @Override // U.AbstractC1124s.a
        public AbstractC1124s.a d(AbstractC1096a abstractC1096a) {
            if (abstractC1096a == null) {
                throw new NullPointerException("Null audioSpec");
            }
            this.f9227b = abstractC1096a;
            return this;
        }

        @Override // U.AbstractC1124s.a
        public AbstractC1124s.a e(int i10) {
            this.f9228c = Integer.valueOf(i10);
            return this;
        }

        @Override // U.AbstractC1124s.a
        public AbstractC1124s.a f(K0 k10) {
            if (k10 == null) {
                throw new NullPointerException("Null videoSpec");
            }
            this.f9226a = k10;
            return this;
        }

        b() {
        }

        private b(AbstractC1124s abstractC1124s) {
            this.f9226a = abstractC1124s.d();
            this.f9227b = abstractC1124s.b();
            this.f9228c = Integer.valueOf(abstractC1124s.c());
        }
    }

    @Override // U.AbstractC1124s
    public AbstractC1096a b() {
        return this.f9224b;
    }

    @Override // U.AbstractC1124s
    public int c() {
        return this.f9225c;
    }

    @Override // U.AbstractC1124s
    public K0 d() {
        return this.f9223a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC1124s)) {
            return false;
        }
        AbstractC1124s abstractC1124s = (AbstractC1124s) obj;
        return this.f9223a.equals(abstractC1124s.d()) && this.f9224b.equals(abstractC1124s.b()) && this.f9225c == abstractC1124s.c();
    }

    public int hashCode() {
        return ((((this.f9223a.hashCode() ^ 1000003) * 1000003) ^ this.f9224b.hashCode()) * 1000003) ^ this.f9225c;
    }

    @Override // U.AbstractC1124s
    public AbstractC1124s.a i() {
        return new b(this);
    }

    public String toString() {
        return "MediaSpec{videoSpec=" + this.f9223a + ", audioSpec=" + this.f9224b + ", outputFormat=" + this.f9225c + "}";
    }

    private C1108g(K0 k10, AbstractC1096a abstractC1096a, int i10) {
        this.f9223a = k10;
        this.f9224b = abstractC1096a;
        this.f9225c = i10;
    }
}
