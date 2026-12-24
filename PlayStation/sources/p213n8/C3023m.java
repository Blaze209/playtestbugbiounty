package p213n8;

/* JADX INFO: renamed from: n8.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public class C3023m<TResult> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final N f40785a = new N();

    public C3023m() {
    }

    public AbstractC3022l<TResult> a() {
        return this.f40785a;
    }

    public void b(Exception exc) {
        this.f40785a.r(exc);
    }

    public void c(TResult tresult) {
        this.f40785a.s(tresult);
    }

    public boolean d(Exception exc) {
        return this.f40785a.u(exc);
    }

    public boolean e(TResult tresult) {
        return this.f40785a.v(tresult);
    }

    public C3023m(AbstractC3011a abstractC3011a) {
        abstractC3011a.b(new K(this));
    }
}
