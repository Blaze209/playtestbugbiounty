package p264r;

import D.n;
import android.content.Context;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.os.Build;
import android.os.Handler;
import android.util.ArrayMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: CameraManagerCompat.java */
/* JADX INFO: loaded from: classes.dex */
public final class O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f45364a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<String, B> f45365b = new ArrayMap(4);

    /* JADX INFO: compiled from: CameraManagerCompat.java */
    static final class a extends CameraManager.AvailabilityCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Executor f45366a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final CameraManager.AvailabilityCallback f45367b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Object f45368c = new Object();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f45369d = false;

        a(Executor executor, CameraManager.AvailabilityCallback availabilityCallback) {
            this.f45366a = executor;
            this.f45367b = availabilityCallback;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void d() {
            C3150f.a(this.f45367b);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void e(String str) {
            this.f45367b.onCameraAvailable(str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void f(String str) {
            this.f45367b.onCameraUnavailable(str);
        }

        void g() {
            synchronized (this.f45368c) {
                this.f45369d = true;
            }
        }

        @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
        public void onCameraAccessPrioritiesChanged() {
            synchronized (this.f45368c) {
                try {
                    if (!this.f45369d) {
                        this.f45366a.execute(new Runnable() { // from class: r.M
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.f45361q.d();
                            }
                        });
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
        public void onCameraAvailable(final String str) {
            synchronized (this.f45368c) {
                try {
                    if (!this.f45369d) {
                        this.f45366a.execute(new Runnable() { // from class: r.L
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.f45359q.e(str);
                            }
                        });
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
        public void onCameraUnavailable(final String str) {
            synchronized (this.f45368c) {
                try {
                    if (!this.f45369d) {
                        this.f45366a.execute(new Runnable() { // from class: r.N
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.f45362q.f(str);
                            }
                        });
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: compiled from: CameraManagerCompat.java */
    public interface b {
        static b d(Context context, Handler handler) {
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 30) {
                return new S(context);
            }
            if (i10 >= 29) {
                return new Q(context);
            }
            return i10 >= 28 ? P.i(context) : T.h(context, handler);
        }

        void a(Executor executor, CameraManager.AvailabilityCallback availabilityCallback);

        void b(CameraManager.AvailabilityCallback availabilityCallback);

        CameraCharacteristics c(String str);

        Set<Set<String>> e();

        void f(String str, Executor executor, CameraDevice.StateCallback stateCallback);

        String[] g();
    }

    private O(b bVar) {
        this.f45364a = bVar;
    }

    public static O a(Context context) {
        return b(context, n.a());
    }

    public static O b(Context context, Handler handler) {
        return new O(b.d(context, handler));
    }

    public B c(String str) {
        B bH;
        synchronized (this.f45365b) {
            bH = this.f45365b.get(str);
            if (bH == null) {
                try {
                    bH = B.h(this.f45364a.c(str), str);
                    this.f45365b.put(str, bH);
                } catch (AssertionError e10) {
                    throw new C3151g(10002, e10.getMessage(), e10);
                }
            }
        }
        return bH;
    }

    public String[] d() {
        return this.f45364a.g();
    }

    public Set<Set<String>> e() {
        return this.f45364a.e();
    }

    public void f(String str, Executor executor, CameraDevice.StateCallback stateCallback) {
        this.f45364a.f(str, executor, stateCallback);
    }

    public void g(Executor executor, CameraManager.AvailabilityCallback availabilityCallback) {
        this.f45364a.a(executor, availabilityCallback);
    }

    public void h(CameraManager.AvailabilityCallback availabilityCallback) {
        this.f45364a.b(availabilityCallback);
    }
}
