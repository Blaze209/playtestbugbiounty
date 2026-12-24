package p249q;

import android.hardware.camera2.CameraDevice;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: q.h1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CaptureSessionRepository.java */
/* JADX INFO: loaded from: classes.dex */
class C3084h1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Executor f44391a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Object f44392b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Set<U1> f44393c = new LinkedHashSet();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final Set<U1> f44394d = new LinkedHashSet();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final Set<U1> f44395e = new LinkedHashSet();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final CameraDevice.StateCallback f44396f = new a();

    C3084h1(Executor executor) {
        this.f44391a = executor;
    }

    private void a(U1 u10) {
        U1 next;
        Iterator<U1> it = f().iterator();
        while (it.hasNext() && (next = it.next()) != u10) {
            next.e();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void b(Set<U1> set) {
        for (U1 u10 : set) {
            u10.d().q(u10);
        }
    }

    CameraDevice.StateCallback c() {
        return this.f44396f;
    }

    List<U1> d() {
        ArrayList arrayList;
        synchronized (this.f44392b) {
            arrayList = new ArrayList(this.f44393c);
        }
        return arrayList;
    }

    List<U1> e() {
        ArrayList arrayList;
        synchronized (this.f44392b) {
            arrayList = new ArrayList(this.f44395e);
        }
        return arrayList;
    }

    List<U1> f() {
        ArrayList arrayList;
        synchronized (this.f44392b) {
            arrayList = new ArrayList();
            arrayList.addAll(d());
            arrayList.addAll(e());
        }
        return arrayList;
    }

    void g(U1 u10) {
        synchronized (this.f44392b) {
            this.f44393c.remove(u10);
            this.f44394d.remove(u10);
        }
    }

    void h(U1 u10) {
        synchronized (this.f44392b) {
            this.f44394d.add(u10);
        }
    }

    void i(U1 u10) {
        a(u10);
        synchronized (this.f44392b) {
            this.f44395e.remove(u10);
        }
    }

    void j(U1 u10) {
        synchronized (this.f44392b) {
            this.f44393c.add(u10);
            this.f44395e.remove(u10);
        }
        a(u10);
    }

    void k(U1 u10) {
        synchronized (this.f44392b) {
            this.f44395e.add(u10);
        }
    }

    /* JADX INFO: renamed from: q.h1$a */
    /* JADX INFO: compiled from: CaptureSessionRepository.java */
    class a extends CameraDevice.StateCallback {
        a() {
        }

        private void c() {
            List<U1> listF;
            synchronized (C3084h1.this.f44392b) {
                listF = C3084h1.this.f();
                C3084h1.this.f44395e.clear();
                C3084h1.this.f44393c.clear();
                C3084h1.this.f44394d.clear();
            }
            Iterator<U1> it = listF.iterator();
            while (it.hasNext()) {
                it.next().e();
            }
        }

        private void d(final int i10) {
            final LinkedHashSet linkedHashSet = new LinkedHashSet();
            synchronized (C3084h1.this.f44392b) {
                linkedHashSet.addAll(C3084h1.this.f44395e);
                linkedHashSet.addAll(C3084h1.this.f44393c);
            }
            C3084h1.this.f44391a.execute(new Runnable() { // from class: q.g1
                @Override // java.lang.Runnable
                public final void run() {
                    C3084h1.a.f(linkedHashSet, i10);
                }
            });
        }

        private void e() {
            final LinkedHashSet linkedHashSet = new LinkedHashSet();
            synchronized (C3084h1.this.f44392b) {
                linkedHashSet.addAll(C3084h1.this.f44395e);
                linkedHashSet.addAll(C3084h1.this.f44393c);
            }
            C3084h1.this.f44391a.execute(new Runnable() { // from class: q.f1
                @Override // java.lang.Runnable
                public final void run() {
                    C3084h1.b(linkedHashSet);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void f(LinkedHashSet linkedHashSet, int i10) {
            Iterator it = linkedHashSet.iterator();
            while (it.hasNext()) {
                ((U1) it.next()).h(i10);
            }
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onClosed(CameraDevice cameraDevice) {
            e();
            c();
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onDisconnected(CameraDevice cameraDevice) {
            e();
            c();
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onError(CameraDevice cameraDevice, int i10) {
            e();
            d(i10);
            c();
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onOpened(CameraDevice cameraDevice) {
        }
    }
}
