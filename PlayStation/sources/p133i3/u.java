package p133i3;

import Fc.o;
import android.view.View;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import p017ae.C1300c0;
import p017ae.C1311i;
import p017ae.C1328q0;
import p017ae.InterfaceC1341x0;
import p017ae.M;
import p017ae.U;
import p238p3.F;
import p262qc.E;
import p262qc.p;
import p352wc.d;
import p367xc.b;

/* JADX INFO: compiled from: ViewTargetRequestManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\n\u001a\u00020\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0011\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0002H\u0017¢\u0006\u0004\b\u0014\u0010\u0005J\u0017\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0002H\u0017¢\u0006\u0004\b\u0015\u0010\u0005R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u001cR\u0018\u0010 \u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010$\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006%"}, d2 = {"Li3/u;", "Landroid/view/View$OnAttachStateChangeListener;", "Landroid/view/View;", "view", "<init>", "(Landroid/view/View;)V", "Lae/U;", "Li3/i;", "job", "Li3/s;", "b", "(Lae/U;)Li3/s;", "Lqc/E;", "a", "()V", "Li3/t;", "request", "c", "(Li3/t;)V", "v", "onViewAttachedToWindow", "onViewDetachedFromWindow", "q", "Landroid/view/View;", "u", "Li3/s;", "currentDisposable", "Lae/x0;", "Lae/x0;", "pendingClear", "w", "Li3/t;", "currentRequest", "", "x", "Z", "isRestart", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class u implements View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final View view;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private s currentDisposable;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private InterfaceC1341x0 pendingClear;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private t currentRequest;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private boolean isRestart;

    /* JADX INFO: compiled from: ViewTargetRequestManager.kt */
    @f(c = "coil3.request.ViewTargetRequestManager$dispose$1", f = "ViewTargetRequestManager.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lae/M;", "Lqc/E;", "<anonymous>", "(Lae/M;)V"}, k = 3, mv = {2, 0, 0})
    static final class a extends l implements o<M, d<? super E>, Object> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f36984q;

        a(d<? super a> dVar) {
            super(2, dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final d<E> create(Object obj, d<?> dVar) {
            return u.this.new a(dVar);
        }

        @Override // Fc.o
        public final Object invoke(M m10, d<? super E> dVar) {
            return ((a) create(m10, dVar)).invokeSuspend(E.f45250a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            b.e();
            if (this.f36984q != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p.b(obj);
            u.this.c(null);
            return E.f45250a;
        }
    }

    public u(View view) {
        this.view = view;
    }

    public final synchronized void a() {
        try {
            InterfaceC1341x0 interfaceC1341x0 = this.pendingClear;
            if (interfaceC1341x0 != null) {
                InterfaceC1341x0.a.a(interfaceC1341x0, null, 1, null);
            }
            this.pendingClear = C1311i.d(C1328q0.f13505q, C1300c0.c().N1(), null, new a(null), 2, null);
            this.currentDisposable = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized s b(U<? extends i> job) {
        s sVar = this.currentDisposable;
        if (sVar != null && F.i() && this.isRestart) {
            this.isRestart = false;
            sVar.a(job);
            return sVar;
        }
        InterfaceC1341x0 interfaceC1341x0 = this.pendingClear;
        if (interfaceC1341x0 != null) {
            InterfaceC1341x0.a.a(interfaceC1341x0, null, 1, null);
        }
        this.pendingClear = null;
        s sVar2 = new s(this.view, job);
        this.currentDisposable = sVar2;
        return sVar2;
    }

    public final void c(t request) {
        t tVar = this.currentRequest;
        if (tVar != null) {
            tVar.f();
        }
        this.currentRequest = request;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View v10) {
        t tVar = this.currentRequest;
        if (tVar == null) {
            return;
        }
        this.isRestart = true;
        tVar.g();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View v10) {
        t tVar = this.currentRequest;
        if (tVar != null) {
            tVar.f();
        }
    }
}
