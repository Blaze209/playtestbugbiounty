package S2;

/* JADX INFO: compiled from: TaskCompletionSource.java */
/* JADX INFO: loaded from: classes.dex */
public class g<TResult> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f<TResult> f7914a = new f<>();

    public f<TResult> a() {
        return this.f7914a;
    }

    public void b() {
        if (!e()) {
            throw new IllegalStateException("Cannot cancel a completed task.");
        }
    }

    public void c(Exception exc) {
        if (!f(exc)) {
            throw new IllegalStateException("Cannot set the error on a completed task.");
        }
    }

    public void d(TResult tresult) {
        if (!g(tresult)) {
            throw new IllegalStateException("Cannot set the result of a completed task.");
        }
    }

    public boolean e() {
        return this.f7914a.p();
    }

    public boolean f(Exception exc) {
        return this.f7914a.q(exc);
    }

    public boolean g(TResult tresult) {
        return this.f7914a.r(tresult);
    }
}
