package p272r7;

import p242p7.c;
import p242p7.d;
import p242p7.g;

/* JADX INFO: compiled from: SendRequest.java */
/* JADX INFO: loaded from: classes2.dex */
abstract class n {

    /* JADX INFO: compiled from: SendRequest.java */
    public static abstract class a {
        public abstract n a();

        abstract a b(c cVar);

        abstract a c(d<?> dVar);

        abstract a d(g<?, byte[]> gVar);

        public abstract a e(o oVar);

        public abstract a f(String str);
    }

    n() {
    }

    public static a a() {
        return new c.b();
    }

    public abstract c b();

    abstract d<?> c();

    public byte[] d() {
        return e().apply(c().b());
    }

    abstract g<?, byte[]> e();

    public abstract o f();

    public abstract String g();
}
