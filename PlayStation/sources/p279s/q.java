package p279s;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.params.InputConfiguration;
import android.hardware.camera2.params.OutputConfiguration;
import android.hardware.camera2.params.SessionConfiguration;
import android.os.Build;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: SessionConfigurationCompat.java */
/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f45913a;

    /* JADX INFO: compiled from: SessionConfigurationCompat.java */
    private static final class b implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<k> f45916a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final CameraCaptureSession.StateCallback f45917b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Executor f45918c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f45919d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private j f45920e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private CaptureRequest f45921f = null;

        b(int i10, List<k> list, Executor executor, CameraCaptureSession.StateCallback stateCallback) {
            this.f45919d = i10;
            this.f45916a = Collections.unmodifiableList(new ArrayList(list));
            this.f45917b = stateCallback;
            this.f45918c = executor;
        }

        @Override // s.q.c
        public j a() {
            return this.f45920e;
        }

        @Override // s.q.c
        public Executor b() {
            return this.f45918c;
        }

        @Override // s.q.c
        public Object c() {
            return null;
        }

        @Override // s.q.c
        public CameraCaptureSession.StateCallback d() {
            return this.f45917b;
        }

        @Override // s.q.c
        public void e(j jVar) {
            if (this.f45919d == 1) {
                throw new UnsupportedOperationException("Method not supported for high speed session types");
            }
            this.f45920e = jVar;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof b) {
                b bVar = (b) obj;
                if (Objects.equals(this.f45920e, bVar.f45920e) && this.f45919d == bVar.f45919d && this.f45916a.size() == bVar.f45916a.size()) {
                    for (int i10 = 0; i10 < this.f45916a.size(); i10++) {
                        if (!this.f45916a.get(i10).equals(bVar.f45916a.get(i10))) {
                            return false;
                        }
                    }
                    return true;
                }
            }
            return false;
        }

        @Override // s.q.c
        public int f() {
            return this.f45919d;
        }

        @Override // s.q.c
        public List<k> g() {
            return this.f45916a;
        }

        @Override // s.q.c
        public void h(CaptureRequest captureRequest) {
            this.f45921f = captureRequest;
        }

        public int hashCode() {
            int iHashCode = this.f45916a.hashCode() ^ 31;
            int i10 = (iHashCode << 5) - iHashCode;
            j jVar = this.f45920e;
            int iHashCode2 = (jVar == null ? 0 : jVar.hashCode()) ^ i10;
            return this.f45919d ^ ((iHashCode2 << 5) - iHashCode2);
        }
    }

    /* JADX INFO: compiled from: SessionConfigurationCompat.java */
    private interface c {
        j a();

        Executor b();

        Object c();

        CameraCaptureSession.StateCallback d();

        void e(j jVar);

        int f();

        List<k> g();

        void h(CaptureRequest captureRequest);
    }

    public q(int i10, List<k> list, Executor executor, CameraCaptureSession.StateCallback stateCallback) {
        if (Build.VERSION.SDK_INT < 28) {
            this.f45913a = new b(i10, list, executor, stateCallback);
        } else {
            this.f45913a = new a(i10, list, executor, stateCallback);
        }
    }

    public static List<OutputConfiguration> h(List<k> list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<k> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add((OutputConfiguration) it.next().i());
        }
        return arrayList;
    }

    static List<k> i(List<OutputConfiguration> list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<OutputConfiguration> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(k.j(it.next()));
        }
        return arrayList;
    }

    public Executor a() {
        return this.f45913a.b();
    }

    public j b() {
        return this.f45913a.a();
    }

    public List<k> c() {
        return this.f45913a.g();
    }

    public int d() {
        return this.f45913a.f();
    }

    public CameraCaptureSession.StateCallback e() {
        return this.f45913a.d();
    }

    public boolean equals(Object obj) {
        if (obj instanceof q) {
            return this.f45913a.equals(((q) obj).f45913a);
        }
        return false;
    }

    public void f(j jVar) {
        this.f45913a.e(jVar);
    }

    public void g(CaptureRequest captureRequest) {
        this.f45913a.h(captureRequest);
    }

    public int hashCode() {
        return this.f45913a.hashCode();
    }

    public Object j() {
        return this.f45913a.c();
    }

    /* JADX INFO: compiled from: SessionConfigurationCompat.java */
    private static final class a implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final SessionConfiguration f45914a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List<k> f45915b;

        a(Object obj) {
            SessionConfiguration sessionConfiguration = (SessionConfiguration) obj;
            this.f45914a = sessionConfiguration;
            this.f45915b = Collections.unmodifiableList(q.i(sessionConfiguration.getOutputConfigurations()));
        }

        @Override // s.q.c
        public j a() {
            return j.b(this.f45914a.getInputConfiguration());
        }

        @Override // s.q.c
        public Executor b() {
            return this.f45914a.getExecutor();
        }

        @Override // s.q.c
        public Object c() {
            return this.f45914a;
        }

        @Override // s.q.c
        public CameraCaptureSession.StateCallback d() {
            return this.f45914a.getStateCallback();
        }

        @Override // s.q.c
        public void e(j jVar) {
            this.f45914a.setInputConfiguration((InputConfiguration) jVar.a());
        }

        public boolean equals(Object obj) {
            if (obj instanceof a) {
                return Objects.equals(this.f45914a, ((a) obj).f45914a);
            }
            return false;
        }

        @Override // s.q.c
        public int f() {
            return this.f45914a.getSessionType();
        }

        @Override // s.q.c
        public List<k> g() {
            return this.f45915b;
        }

        @Override // s.q.c
        public void h(CaptureRequest captureRequest) {
            this.f45914a.setSessionParameters(captureRequest);
        }

        public int hashCode() {
            return this.f45914a.hashCode();
        }

        a(int i10, List<k> list, Executor executor, CameraCaptureSession.StateCallback stateCallback) {
            this(new SessionConfiguration(i10, q.h(list), executor, stateCallback));
        }
    }
}
