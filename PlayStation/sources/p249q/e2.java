package p249q;

import A.AbstractC0616g0;
import A.T0;
import F.a;
import F.d;
import F.n;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.os.Handler;
import android.view.Surface;
import androidx.camera.camera2.internal.compat.quirk.CaptureSessionStuckQuirk;
import androidx.camera.camera2.internal.compat.quirk.IncorrectCaptureStateQuirk;
import com.google.common.util.concurrent.q;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import p309u.h;
import p309u.i;
import p309u.s;
import p309u.u;
import p354x.C3236g0;

/* JADX INFO: compiled from: SynchronizedCaptureSessionImpl.java */
/* JADX INFO: loaded from: classes.dex */
class e2 extends a2 {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final ScheduledExecutorService f44372o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final Object f44373p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private List<AbstractC0616g0> f44374q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    q<List<Void>> f44375r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final i f44376s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final h f44377t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final s f44378u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final u f44379v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final AtomicBoolean f44380w;

    e2(T0 t10, T0 t11, C3084h1 c3084h1, Executor executor, ScheduledExecutorService scheduledExecutorService, Handler handler) {
        super(c3084h1, executor, scheduledExecutorService, handler);
        this.f44373p = new Object();
        this.f44380w = new AtomicBoolean(false);
        this.f44376s = new i(t10, t11);
        this.f44378u = new s(t10.a(CaptureSessionStuckQuirk.class) || t10.a(IncorrectCaptureStateQuirk.class));
        this.f44377t = new h(t11);
        this.f44379v = new u(t11);
        this.f44372o = scheduledExecutorService;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void E() {
        O("Session call super.close()");
        super.close();
    }

    private void N() {
        Iterator<U1> it = this.f44253b.d().iterator();
        while (it.hasNext()) {
            it.next().close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void P(U1 u10) {
        super.s(u10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ q Q(CameraDevice cameraDevice, p279s.q qVar, List list, List list2) {
        if (this.f44379v.a()) {
            N();
        }
        O("start openCaptureSession");
        return super.n(cameraDevice, qVar, list);
    }

    void O(String str) {
        C3236g0.a("SyncCaptureSessionImpl", "[" + this + "] " + str);
    }

    @Override // p249q.a2, p249q.U1
    public void close() {
        if (!this.f44380w.compareAndSet(false, true)) {
            O("close() has been called. Skip this invocation.");
            return;
        }
        if (this.f44379v.a()) {
            try {
                O("Call abortCaptures() before closing session.");
                c();
            } catch (Exception e10) {
                O("Exception when calling abortCaptures()" + e10);
            }
        }
        O("Session call close()");
        this.f44378u.e().d(new Runnable() { // from class: q.c2
            @Override // java.lang.Runnable
            public final void run() {
                this.f44280q.E();
            }
        }, b());
    }

    @Override // p249q.a2, p249q.U1
    public void e() {
        super.e();
        this.f44378u.i();
    }

    @Override // p249q.a2, p249q.U1
    public int f(List<CaptureRequest> list, CameraCaptureSession.CaptureCallback captureCallback) {
        return super.f(list, this.f44378u.d(captureCallback));
    }

    @Override // p249q.a2, p249q.U1
    public void h(int i10) {
        super.h(i10);
        if (i10 == 5) {
            synchronized (this.f44373p) {
                try {
                    if (D() && this.f44374q != null) {
                        O("Close DeferrableSurfaces for CameraDevice error.");
                        Iterator<AbstractC0616g0> it = this.f44374q.iterator();
                        while (it.hasNext()) {
                            it.next().d();
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // p249q.a2, p249q.U1
    public int k(CaptureRequest captureRequest, CameraCaptureSession.CaptureCallback captureCallback) {
        return super.k(captureRequest, this.f44378u.d(captureCallback));
    }

    @Override // p249q.a2, q.U1.a
    public q<List<Surface>> l(List<AbstractC0616g0> list, long j10) {
        q<List<Surface>> qVarL;
        synchronized (this.f44373p) {
            this.f44374q = list;
            qVarL = super.l(list, j10);
        }
        return qVarL;
    }

    @Override // p249q.U1
    public q<Void> m() {
        return n.z(1500L, this.f44372o, this.f44378u.e());
    }

    @Override // p249q.a2, q.U1.a
    public q<Void> n(final CameraDevice cameraDevice, final p279s.q qVar, final List<AbstractC0616g0> list) {
        q<Void> qVarB;
        synchronized (this.f44373p) {
            try {
                List<U1> listD = this.f44253b.d();
                ArrayList arrayList = new ArrayList();
                Iterator<U1> it = listD.iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next().m());
                }
                q<List<Void>> qVarF = n.F(arrayList);
                this.f44375r = qVarF;
                qVarB = n.B(d.a(qVarF).f(new a() { // from class: q.d2
                    @Override // F.a
                    public final q apply(Object obj) {
                        return this.f44317a.Q(cameraDevice, qVar, list, (List) obj);
                    }
                }, b()));
            } catch (Throwable th) {
                throw th;
            }
        }
        return qVarB;
    }

    @Override // p249q.a2, q.U1.c
    public void q(U1 u10) {
        synchronized (this.f44373p) {
            this.f44376s.a(this.f44374q);
        }
        O("onClosed()");
        super.q(u10);
    }

    @Override // p249q.a2, q.U1.c
    public void s(U1 u10) {
        O("Session onConfigured()");
        this.f44377t.c(u10, this.f44253b.e(), this.f44253b.d(), new h.a() { // from class: q.b2
            @Override // u.h.a
            public final void a(U1 u11) {
                this.f44271a.P(u11);
            }
        });
    }

    @Override // p249q.a2, q.U1.a
    public boolean stop() {
        boolean zStop;
        synchronized (this.f44373p) {
            try {
                if (D()) {
                    this.f44376s.a(this.f44374q);
                } else {
                    q<List<Void>> qVar = this.f44375r;
                    if (qVar != null) {
                        qVar.cancel(true);
                    }
                }
                zStop = super.stop();
            } catch (Throwable th) {
                throw th;
            }
        }
        return zStop;
    }
}
