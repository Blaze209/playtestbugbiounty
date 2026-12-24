package p213n8;

import M7.C0860j;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.1.0 */
/* JADX INFO: loaded from: classes2.dex */
final class N<TResult> extends AbstractC3022l<TResult> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f40776a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final J f40777b = new J();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f40778c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile boolean f40779d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Object f40780e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Exception f40781f;

    N() {
    }

    private final void w() {
        C0860j.p(this.f40778c, "Task is not yet complete");
    }

    private final void x() {
        if (this.f40779d) {
            throw new CancellationException("Task is already canceled.");
        }
    }

    private final void y() {
        if (this.f40778c) {
            throw C3014d.a(this);
        }
    }

    private final void z() {
        synchronized (this.f40776a) {
            try {
                if (this.f40778c) {
                    this.f40777b.b(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p213n8.AbstractC3022l
    public final AbstractC3022l<TResult> a(Executor executor, InterfaceC3015e interfaceC3015e) {
        this.f40777b.a(new z(executor, interfaceC3015e));
        z();
        return this;
    }

    @Override // p213n8.AbstractC3022l
    public final AbstractC3022l<TResult> b(Executor executor, InterfaceC3016f<TResult> interfaceC3016f) {
        this.f40777b.a(new B(executor, interfaceC3016f));
        z();
        return this;
    }

    @Override // p213n8.AbstractC3022l
    public final AbstractC3022l<TResult> c(InterfaceC3016f<TResult> interfaceC3016f) {
        this.f40777b.a(new B(C3024n.f40786a, interfaceC3016f));
        z();
        return this;
    }

    @Override // p213n8.AbstractC3022l
    public final AbstractC3022l<TResult> d(Executor executor, InterfaceC3017g interfaceC3017g) {
        this.f40777b.a(new D(executor, interfaceC3017g));
        z();
        return this;
    }

    @Override // p213n8.AbstractC3022l
    public final AbstractC3022l<TResult> e(InterfaceC3017g interfaceC3017g) {
        d(C3024n.f40786a, interfaceC3017g);
        return this;
    }

    @Override // p213n8.AbstractC3022l
    public final AbstractC3022l<TResult> f(Executor executor, InterfaceC3018h<? super TResult> interfaceC3018h) {
        this.f40777b.a(new F(executor, interfaceC3018h));
        z();
        return this;
    }

    @Override // p213n8.AbstractC3022l
    public final AbstractC3022l<TResult> g(InterfaceC3018h<? super TResult> interfaceC3018h) {
        f(C3024n.f40786a, interfaceC3018h);
        return this;
    }

    @Override // p213n8.AbstractC3022l
    public final <TContinuationResult> AbstractC3022l<TContinuationResult> h(Executor executor, InterfaceC3013c<TResult, TContinuationResult> interfaceC3013c) {
        N n10 = new N();
        this.f40777b.a(new v(executor, interfaceC3013c, n10));
        z();
        return n10;
    }

    @Override // p213n8.AbstractC3022l
    public final <TContinuationResult> AbstractC3022l<TContinuationResult> i(Executor executor, InterfaceC3013c<TResult, AbstractC3022l<TContinuationResult>> interfaceC3013c) {
        N n10 = new N();
        this.f40777b.a(new x(executor, interfaceC3013c, n10));
        z();
        return n10;
    }

    @Override // p213n8.AbstractC3022l
    public final Exception j() {
        Exception exc;
        synchronized (this.f40776a) {
            exc = this.f40781f;
        }
        return exc;
    }

    @Override // p213n8.AbstractC3022l
    public final TResult k() {
        TResult tresult;
        synchronized (this.f40776a) {
            try {
                w();
                x();
                Exception exc = this.f40781f;
                if (exc != null) {
                    throw new C3020j(exc);
                }
                tresult = (TResult) this.f40780e;
            } catch (Throwable th) {
                throw th;
            }
        }
        return tresult;
    }

    @Override // p213n8.AbstractC3022l
    public final <X extends Throwable> TResult l(Class<X> cls) {
        TResult tresult;
        synchronized (this.f40776a) {
            try {
                w();
                x();
                if (cls.isInstance(this.f40781f)) {
                    throw cls.cast(this.f40781f);
                }
                Exception exc = this.f40781f;
                if (exc != null) {
                    throw new C3020j(exc);
                }
                tresult = (TResult) this.f40780e;
            } catch (Throwable th) {
                throw th;
            }
        }
        return tresult;
    }

    @Override // p213n8.AbstractC3022l
    public final boolean m() {
        return this.f40779d;
    }

    @Override // p213n8.AbstractC3022l
    public final boolean n() {
        boolean z10;
        synchronized (this.f40776a) {
            z10 = this.f40778c;
        }
        return z10;
    }

    @Override // p213n8.AbstractC3022l
    public final boolean o() {
        boolean z10;
        synchronized (this.f40776a) {
            try {
                z10 = false;
                if (this.f40778c && !this.f40779d && this.f40781f == null) {
                    z10 = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z10;
    }

    @Override // p213n8.AbstractC3022l
    public final <TContinuationResult> AbstractC3022l<TContinuationResult> p(Executor executor, InterfaceC3021k<TResult, TContinuationResult> interfaceC3021k) {
        N n10 = new N();
        this.f40777b.a(new H(executor, interfaceC3021k, n10));
        z();
        return n10;
    }

    @Override // p213n8.AbstractC3022l
    public final <TContinuationResult> AbstractC3022l<TContinuationResult> q(InterfaceC3021k<TResult, TContinuationResult> interfaceC3021k) {
        Executor executor = C3024n.f40786a;
        N n10 = new N();
        this.f40777b.a(new H(executor, interfaceC3021k, n10));
        z();
        return n10;
    }

    public final void r(Exception exc) {
        C0860j.m(exc, "Exception must not be null");
        synchronized (this.f40776a) {
            y();
            this.f40778c = true;
            this.f40781f = exc;
        }
        this.f40777b.b(this);
    }

    public final void s(Object obj) {
        synchronized (this.f40776a) {
            y();
            this.f40778c = true;
            this.f40780e = obj;
        }
        this.f40777b.b(this);
    }

    public final boolean t() {
        synchronized (this.f40776a) {
            try {
                if (this.f40778c) {
                    return false;
                }
                this.f40778c = true;
                this.f40779d = true;
                this.f40777b.b(this);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean u(Exception exc) {
        C0860j.m(exc, "Exception must not be null");
        synchronized (this.f40776a) {
            try {
                if (this.f40778c) {
                    return false;
                }
                this.f40778c = true;
                this.f40781f = exc;
                this.f40777b.b(this);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean v(Object obj) {
        synchronized (this.f40776a) {
            try {
                if (this.f40778c) {
                    return false;
                }
                this.f40778c = true;
                this.f40780e = obj;
                this.f40777b.b(this);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
