package p309u;

import F.n;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureFailure;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import android.util.Log;
import androidx.concurrent.futures.c;
import com.google.common.util.concurrent.q;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.Objects;
import p249q.Z;

/* JADX INFO: compiled from: RequestMonitor.java */
/* JADX INFO: loaded from: classes.dex */
public class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f46906a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<q<Void>> f46907b = Collections.synchronizedList(new ArrayList());

    /* JADX INFO: compiled from: RequestMonitor.java */
    static class a extends CameraCaptureSession.CaptureCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final q<Void> f46908a = c.a(new c.InterfaceC0194c() { // from class: u.r
            @Override // androidx.concurrent.futures.c.InterfaceC0194c
            public final Object a(c.a aVar) {
                return this.f46905a.c(aVar);
            }
        });

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        c.a<Void> f46909b;

        a() {
        }

        private void b() {
            c.a<Void> aVar = this.f46909b;
            if (aVar != null) {
                aVar.c(null);
                this.f46909b = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Object c(c.a aVar) {
            this.f46909b = aVar;
            return "RequestCompleteListener[" + this + "]";
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
            b();
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureFailed(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, CaptureFailure captureFailure) {
            b();
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureSequenceAborted(CameraCaptureSession cameraCaptureSession, int i10) {
            b();
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureSequenceCompleted(CameraCaptureSession cameraCaptureSession, int i10, long j10) {
            b();
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureStarted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, long j10, long j11) {
            b();
        }
    }

    public s(boolean z10) {
        this.f46906a = z10;
    }

    private CameraCaptureSession.CaptureCallback c() {
        final a aVar = new a();
        final q<Void> qVar = aVar.f46908a;
        this.f46907b.add(qVar);
        Log.d("RequestMonitor", "RequestListener " + aVar + " monitoring " + this);
        qVar.d(new Runnable() { // from class: u.p
            @Override // java.lang.Runnable
            public final void run() {
                this.f46902q.f(aVar, qVar);
            }
        }, E.c.b());
        return aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f(a aVar, q qVar) {
        Log.d("RequestMonitor", "RequestListener " + aVar + " done " + this);
        this.f46907b.remove(qVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Void g(List list) {
        return null;
    }

    public CameraCaptureSession.CaptureCallback d(CameraCaptureSession.CaptureCallback captureCallback) {
        return h() ? Z.b(c(), captureCallback) : captureCallback;
    }

    public q<Void> e() {
        return this.f46907b.isEmpty() ? n.p(null) : n.B(n.G(n.F(new ArrayList(this.f46907b)), new p189m.a() { // from class: u.q
            @Override // p189m.a
            public final Object apply(Object obj) {
                return s.g((List) obj);
            }
        }, E.c.b()));
    }

    public boolean h() {
        return this.f46906a;
    }

    public void i() {
        LinkedList linkedList = new LinkedList(this.f46907b);
        while (!linkedList.isEmpty()) {
            q qVar = (q) linkedList.poll();
            Objects.requireNonNull(qVar);
            qVar.cancel(true);
        }
    }
}
