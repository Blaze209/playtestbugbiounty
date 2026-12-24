package p249q;

import A.AbstractC0616g0;
import A.AbstractC0633p;
import A.V0;
import A.X;
import A.Z0;
import A.c1;
import A.i1;
import A.r;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureFailure;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.view.Surface;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutionException;
import p340w0.f;
import p354x.C3236g0;

/* JADX INFO: compiled from: Camera2RequestProcessor.java */
/* JADX INFO: loaded from: classes.dex */
public class M0 implements V0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private C3072d1 f44041b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<c1> f44042c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile Z0 f44044e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f44040a = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile boolean f44043d = false;

    /* JADX INFO: compiled from: Camera2RequestProcessor.java */
    private class a extends CameraCaptureSession.CaptureCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final V0.a f44045a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final V0.b f44046b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f44047c;

        a(V0.b bVar, V0.a aVar, boolean z10) {
            this.f44045a = aVar;
            this.f44046b = bVar;
            this.f44047c = z10;
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureBufferLost(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, Surface surface, long j10) {
            this.f44045a.onCaptureBufferLost(this.f44046b, j10, M0.this.h(surface));
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
            this.f44045a.onCaptureCompleted(this.f44046b, new C3082h(totalCaptureResult));
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureFailed(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, CaptureFailure captureFailure) {
            this.f44045a.onCaptureFailed(this.f44046b, new C3079g(r.a.ERROR, captureFailure));
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureProgressed(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, CaptureResult captureResult) {
            this.f44045a.onCaptureProgressed(this.f44046b, new C3082h(captureResult));
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureSequenceAborted(CameraCaptureSession cameraCaptureSession, int i10) {
            if (this.f44047c) {
                this.f44045a.onCaptureSequenceAborted(i10);
            }
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureSequenceCompleted(CameraCaptureSession cameraCaptureSession, int i10, long j10) {
            if (this.f44047c) {
                this.f44045a.onCaptureSequenceCompleted(i10, j10);
            }
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureStarted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, long j10, long j11) {
            this.f44045a.onCaptureStarted(this.f44046b, j11, j10);
        }
    }

    public M0(C3072d1 c3072d1, List<c1> list) {
        f.b(c3072d1.f44296i == C3072d1.c.OPENED, "CaptureSession state must be OPENED. Current state:" + c3072d1.f44296i);
        this.f44041b = c3072d1;
        this.f44042c = Collections.unmodifiableList(new ArrayList(list));
    }

    private boolean b(List<V0.b> list) {
        Iterator<V0.b> it = list.iterator();
        while (it.hasNext()) {
            if (!j(it.next())) {
                return false;
            }
        }
        return true;
    }

    private AbstractC0616g0 i(int i10) {
        synchronized (this.f44040a) {
            try {
                List<c1> list = this.f44042c;
                if (list == null) {
                    return null;
                }
                for (c1 c1Var : list) {
                    if (c1Var.t() == i10) {
                        return c1Var;
                    }
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private boolean j(V0.b bVar) {
        if (bVar.getTargetOutputConfigIds().isEmpty()) {
            C3236g0.c("Camera2RequestProcessor", "Unable to submit the RequestProcessor.Request: empty targetOutputConfigIds");
            return false;
        }
        for (Integer num : bVar.getTargetOutputConfigIds()) {
            if (i(num.intValue()) == null) {
                C3236g0.c("Camera2RequestProcessor", "Unable to submit the RequestProcessor.Request: targetOutputConfigId(" + num + ") is not a valid id");
                return false;
            }
        }
        return true;
    }

    @Override // A.V0
    public void a() {
        C3072d1 c3072d1;
        synchronized (this.f44040a) {
            try {
                if (!this.f44043d && (c3072d1 = this.f44041b) != null) {
                    c3072d1.B();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // A.V0
    public void c() {
        C3072d1 c3072d1;
        synchronized (this.f44040a) {
            try {
                if (!this.f44043d && (c3072d1 = this.f44041b) != null) {
                    c3072d1.n();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // A.V0
    public int d(V0.b bVar, V0.a aVar) {
        synchronized (this.f44040a) {
            try {
                if (!this.f44043d && j(bVar) && this.f44041b != null) {
                    Z0.b bVar2 = new Z0.b();
                    bVar2.z(bVar.getTemplateId());
                    bVar2.v(bVar.getParameters());
                    bVar2.e(X0.f(new a(bVar, aVar, true)));
                    if (this.f44044e != null) {
                        Iterator<AbstractC0633p> it = this.f44044e.j().iterator();
                        while (it.hasNext()) {
                            bVar2.e(it.next());
                        }
                        i1 i1VarJ = this.f44044e.k().j();
                        for (String str : i1VarJ.e()) {
                            bVar2.n(str, i1VarJ.d(str));
                        }
                    }
                    Iterator<Integer> it2 = bVar.getTargetOutputConfigIds().iterator();
                    while (it2.hasNext()) {
                        bVar2.l(i(it2.next().intValue()));
                    }
                    return this.f44041b.v(bVar2.o());
                }
                return -1;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // A.V0
    public int e(List<V0.b> list, V0.a aVar) {
        synchronized (this.f44040a) {
            try {
                if (!this.f44043d && b(list) && this.f44041b != null) {
                    ArrayList arrayList = new ArrayList();
                    boolean z10 = true;
                    for (V0.b bVar : list) {
                        X.a aVar2 = new X.a();
                        aVar2.v(bVar.getTemplateId());
                        aVar2.s(bVar.getParameters());
                        aVar2.c(X0.f(new a(bVar, aVar, z10)));
                        Iterator<Integer> it = bVar.getTargetOutputConfigIds().iterator();
                        while (it.hasNext()) {
                            aVar2.f(i(it.next().intValue()));
                        }
                        arrayList.add(aVar2.h());
                        z10 = false;
                    }
                    return this.f44041b.t(arrayList);
                }
                return -1;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // A.V0
    public int f(V0.b bVar, V0.a aVar) {
        return e(Arrays.asList(bVar), aVar);
    }

    public void g() {
        synchronized (this.f44040a) {
            this.f44043d = true;
            this.f44041b = null;
            this.f44044e = null;
            this.f44042c = null;
        }
    }

    int h(Surface surface) {
        synchronized (this.f44040a) {
            try {
                List<c1> list = this.f44042c;
                if (list == null) {
                    return -1;
                }
                for (c1 c1Var : list) {
                    try {
                        if (c1Var.j().get() == surface) {
                            return c1Var.t();
                        }
                        continue;
                    } catch (InterruptedException | ExecutionException unused) {
                    }
                }
                return -1;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void k(Z0 z10) {
        synchronized (this.f44040a) {
            this.f44044e = z10;
        }
    }
}
