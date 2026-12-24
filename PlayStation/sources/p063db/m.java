package p063db;

import java.util.Map;

/* JADX INFO: compiled from: WebSocketProxy.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f31167a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Throwable f31168b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private n f31169c;

    /* JADX INFO: compiled from: WebSocketProxy.java */
    public enum a {
        UNSPECIFIED(0),
        PONG_NOT_REACHED_BEFORE_TIMEOUT(4100),
        MOBILE_APP_CLOSE_CONNECTION(4101);


        /* JADX INFO: renamed from: q, reason: collision with root package name */
        protected int f31174q;

        a(int i10) {
            this.f31174q = i10;
        }

        public int b() {
            return this.f31174q;
        }
    }

    protected abstract void a();

    protected abstract void b(a aVar);

    void c(a aVar, boolean z10, Throwable th) {
        this.f31167a = z10;
        this.f31168b = th;
        b(aVar);
    }

    Throwable d() {
        return this.f31168b;
    }

    protected n e() {
        return this.f31169c;
    }

    protected abstract void f(String str, Map<String, String> map, int i10);

    protected abstract void h(byte[] bArr);

    void i(n nVar) {
        this.f31169c = nVar;
    }

    protected void g(String str) {
    }
}
