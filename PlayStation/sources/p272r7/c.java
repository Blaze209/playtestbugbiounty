package p272r7;

import p242p7.d;
import p242p7.g;

/* JADX INFO: compiled from: AutoValue_SendRequest.java */
/* JADX INFO: loaded from: classes2.dex */
final class c extends n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final o f45649a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f45650b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d<?> f45651c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final g<?, byte[]> f45652d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final p242p7.c f45653e;

    /* JADX INFO: compiled from: AutoValue_SendRequest.java */
    static final class b extends n.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private o f45654a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f45655b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private d<?> f45656c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private g<?, byte[]> f45657d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private p242p7.c f45658e;

        b() {
        }

        @Override // r7.n.a
        public n a() {
            String str = "";
            if (this.f45654a == null) {
                str = " transportContext";
            }
            if (this.f45655b == null) {
                str = str + " transportName";
            }
            if (this.f45656c == null) {
                str = str + " event";
            }
            if (this.f45657d == null) {
                str = str + " transformer";
            }
            if (this.f45658e == null) {
                str = str + " encoding";
            }
            if (str.isEmpty()) {
                return new c(this.f45654a, this.f45655b, this.f45656c, this.f45657d, this.f45658e);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // r7.n.a
        n.a b(p242p7.c cVar) {
            if (cVar == null) {
                throw new NullPointerException("Null encoding");
            }
            this.f45658e = cVar;
            return this;
        }

        @Override // r7.n.a
        n.a c(d<?> dVar) {
            if (dVar == null) {
                throw new NullPointerException("Null event");
            }
            this.f45656c = dVar;
            return this;
        }

        @Override // r7.n.a
        n.a d(g<?, byte[]> gVar) {
            if (gVar == null) {
                throw new NullPointerException("Null transformer");
            }
            this.f45657d = gVar;
            return this;
        }

        @Override // r7.n.a
        public n.a e(o oVar) {
            if (oVar == null) {
                throw new NullPointerException("Null transportContext");
            }
            this.f45654a = oVar;
            return this;
        }

        @Override // r7.n.a
        public n.a f(String str) {
            if (str == null) {
                throw new NullPointerException("Null transportName");
            }
            this.f45655b = str;
            return this;
        }
    }

    @Override // p272r7.n
    public p242p7.c b() {
        return this.f45653e;
    }

    @Override // p272r7.n
    d<?> c() {
        return this.f45651c;
    }

    @Override // p272r7.n
    g<?, byte[]> e() {
        return this.f45652d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return this.f45649a.equals(nVar.f()) && this.f45650b.equals(nVar.g()) && this.f45651c.equals(nVar.c()) && this.f45652d.equals(nVar.e()) && this.f45653e.equals(nVar.b());
    }

    @Override // p272r7.n
    public o f() {
        return this.f45649a;
    }

    @Override // p272r7.n
    public String g() {
        return this.f45650b;
    }

    public int hashCode() {
        return ((((((((this.f45649a.hashCode() ^ 1000003) * 1000003) ^ this.f45650b.hashCode()) * 1000003) ^ this.f45651c.hashCode()) * 1000003) ^ this.f45652d.hashCode()) * 1000003) ^ this.f45653e.hashCode();
    }

    public String toString() {
        return "SendRequest{transportContext=" + this.f45649a + ", transportName=" + this.f45650b + ", event=" + this.f45651c + ", transformer=" + this.f45652d + ", encoding=" + this.f45653e + "}";
    }

    private c(o oVar, String str, d<?> dVar, g<?, byte[]> gVar, p242p7.c cVar) {
        this.f45649a = oVar;
        this.f45650b = str;
        this.f45651c = dVar;
        this.f45652d = gVar;
        this.f45653e = cVar;
    }
}
