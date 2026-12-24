package p249q;

import android.hardware.camera2.CameraCaptureSession;
import android.view.Surface;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import p264r.C3146b;
import p264r.C3148d;

/* JADX INFO: compiled from: SynchronizedCaptureSessionStateCallbacks.java */
/* JADX INFO: loaded from: classes.dex */
final class f2 extends U1.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<U1.c> f44383a;

    f2(List<U1.c> list) {
        ArrayList arrayList = new ArrayList();
        this.f44383a = arrayList;
        arrayList.addAll(list);
    }

    static U1.c w(U1.c... cVarArr) {
        return new f2(Arrays.asList(cVarArr));
    }

    @Override // q.U1.c
    public void o(U1 u10) {
        Iterator<U1.c> it = this.f44383a.iterator();
        while (it.hasNext()) {
            it.next().o(u10);
        }
    }

    @Override // q.U1.c
    public void p(U1 u10) {
        Iterator<U1.c> it = this.f44383a.iterator();
        while (it.hasNext()) {
            it.next().p(u10);
        }
    }

    @Override // q.U1.c
    public void q(U1 u10) {
        Iterator<U1.c> it = this.f44383a.iterator();
        while (it.hasNext()) {
            it.next().q(u10);
        }
    }

    @Override // q.U1.c
    public void r(U1 u10) {
        Iterator<U1.c> it = this.f44383a.iterator();
        while (it.hasNext()) {
            it.next().r(u10);
        }
    }

    @Override // q.U1.c
    public void s(U1 u10) {
        Iterator<U1.c> it = this.f44383a.iterator();
        while (it.hasNext()) {
            it.next().s(u10);
        }
    }

    @Override // q.U1.c
    public void t(U1 u10) {
        Iterator<U1.c> it = this.f44383a.iterator();
        while (it.hasNext()) {
            it.next().t(u10);
        }
    }

    @Override // q.U1.c
    void u(U1 u10) {
        Iterator<U1.c> it = this.f44383a.iterator();
        while (it.hasNext()) {
            it.next().u(u10);
        }
    }

    @Override // q.U1.c
    public void v(U1 u10, Surface surface) {
        Iterator<U1.c> it = this.f44383a.iterator();
        while (it.hasNext()) {
            it.next().v(u10, surface);
        }
    }

    /* JADX INFO: compiled from: SynchronizedCaptureSessionStateCallbacks.java */
    static class a extends U1.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final CameraCaptureSession.StateCallback f44384a;

        a(CameraCaptureSession.StateCallback stateCallback) {
            this.f44384a = stateCallback;
        }

        @Override // q.U1.c
        public void o(U1 u10) {
            this.f44384a.onActive(u10.g().c());
        }

        @Override // q.U1.c
        public void p(U1 u10) {
            C3148d.a(this.f44384a, u10.g().c());
        }

        @Override // q.U1.c
        public void q(U1 u10) {
            this.f44384a.onClosed(u10.g().c());
        }

        @Override // q.U1.c
        public void r(U1 u10) {
            this.f44384a.onConfigureFailed(u10.g().c());
        }

        @Override // q.U1.c
        public void s(U1 u10) {
            this.f44384a.onConfigured(u10.g().c());
        }

        @Override // q.U1.c
        public void t(U1 u10) {
            this.f44384a.onReady(u10.g().c());
        }

        @Override // q.U1.c
        public void v(U1 u10, Surface surface) {
            C3146b.a(this.f44384a, u10.g().c(), surface);
        }

        a(List<CameraCaptureSession.StateCallback> list) {
            this(Q0.a(list));
        }

        @Override // q.U1.c
        void u(U1 u10) {
        }
    }
}
