package A;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import p354x.C3236g0;
import p354x.InterfaceC3239i;

/* JADX INFO: compiled from: CameraStateRegistry.java */
/* JADX INFO: loaded from: classes.dex */
public final class T implements p369y.a.InterfaceC0588a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final StringBuilder f71a = new StringBuilder();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f72b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f73c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p369y.a f74d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map<InterfaceC3239i, a> f75e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f76f;

    /* JADX INFO: compiled from: CameraStateRegistry.java */
    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private J.a f77a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Executor f78b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final b f79c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final c f80d;

        a(J.a aVar, Executor executor, b bVar, c cVar) {
            this.f77a = aVar;
            this.f78b = executor;
            this.f79c = bVar;
            this.f80d = cVar;
        }

        J.a a() {
            return this.f77a;
        }

        void b() {
            try {
                Executor executor = this.f78b;
                final b bVar = this.f79c;
                Objects.requireNonNull(bVar);
                executor.execute(new Runnable() { // from class: A.S
                    @Override // java.lang.Runnable
                    public final void run() {
                        bVar.a();
                    }
                });
            } catch (RejectedExecutionException e10) {
                C3236g0.d("CameraStateRegistry", "Unable to notify camera to configure.", e10);
            }
        }

        void c() {
            try {
                Executor executor = this.f78b;
                final c cVar = this.f80d;
                Objects.requireNonNull(cVar);
                executor.execute(new Runnable() { // from class: A.Q
                    @Override // java.lang.Runnable
                    public final void run() {
                        cVar.a();
                    }
                });
            } catch (RejectedExecutionException e10) {
                C3236g0.d("CameraStateRegistry", "Unable to notify camera to open.", e10);
            }
        }

        J.a d(J.a aVar) {
            J.a aVar2 = this.f77a;
            this.f77a = aVar;
            return aVar2;
        }
    }

    /* JADX INFO: compiled from: CameraStateRegistry.java */
    public interface b {
        void a();
    }

    /* JADX INFO: compiled from: CameraStateRegistry.java */
    public interface c {
        void a();
    }

    public T(p369y.a aVar, int i10) {
        Object obj = new Object();
        this.f72b = obj;
        this.f75e = new HashMap();
        this.f73c = i10;
        synchronized (obj) {
            this.f74d = aVar;
            this.f76f = this.f73c;
        }
    }

    private a b(String str) {
        for (InterfaceC3239i interfaceC3239i : this.f75e.keySet()) {
            if (str.equals(((I) interfaceC3239i.d()).e())) {
                return this.f75e.get(interfaceC3239i);
            }
        }
        return null;
    }

    private static boolean d(J.a aVar) {
        return aVar != null && aVar.d();
    }

    private void f() {
        if (C3236g0.f("CameraStateRegistry")) {
            this.f71a.setLength(0);
            this.f71a.append("Recalculating open cameras:\n");
            this.f71a.append(String.format(Locale.US, "%-45s%-22s\n", "Camera", "State"));
            this.f71a.append("-------------------------------------------------------------------\n");
        }
        int i10 = 0;
        for (Map.Entry<InterfaceC3239i, a> entry : this.f75e.entrySet()) {
            if (C3236g0.f("CameraStateRegistry")) {
                this.f71a.append(String.format(Locale.US, "%-45s%-22s\n", entry.getKey().toString(), entry.getValue().a() != null ? entry.getValue().a().toString() : "UNKNOWN"));
            }
            if (d(entry.getValue().a())) {
                i10++;
            }
        }
        if (C3236g0.f("CameraStateRegistry")) {
            this.f71a.append("-------------------------------------------------------------------\n");
            this.f71a.append(String.format(Locale.US, "Open count: %d (Max allowed: %d)", Integer.valueOf(i10), Integer.valueOf(this.f73c)));
            C3236g0.a("CameraStateRegistry", this.f71a.toString());
        }
        this.f76f = Math.max(this.f73c - i10, 0);
    }

    private static void h(InterfaceC3239i interfaceC3239i, J.a aVar) {
        if (C2.a.h()) {
            C2.a.j("CX:State[" + interfaceC3239i + "]", aVar.ordinal());
        }
    }

    private J.a k(InterfaceC3239i interfaceC3239i) {
        a aVarRemove = this.f75e.remove(interfaceC3239i);
        if (aVarRemove == null) {
            return null;
        }
        f();
        return aVarRemove.a();
    }

    private J.a l(InterfaceC3239i interfaceC3239i, J.a aVar) {
        J.a aVarD = ((a) p340w0.f.h(this.f75e.get(interfaceC3239i), "Cannot update state of camera which has not yet been registered. Register with CameraStateRegistry.registerCamera()")).d(aVar);
        J.a aVar2 = J.a.OPENING;
        if (aVar == aVar2) {
            p340w0.f.j(d(aVar) || aVarD == aVar2, "Cannot mark camera as opening until camera was successful at calling CameraStateRegistry.tryOpenCamera()");
        }
        if (aVarD != aVar) {
            h(interfaceC3239i, aVar);
            f();
        }
        return aVarD;
    }

    @Override // p369y.a.InterfaceC0588a
    public void a(int i10, int i11) {
        synchronized (this.f72b) {
            boolean z10 = true;
            this.f73c = i11 == 2 ? 2 : 1;
            boolean z11 = i10 != 2 && i11 == 2;
            if (i10 != 2 || i11 == 2) {
                z10 = false;
            }
            if (z11 || z10) {
                f();
            }
        }
    }

    public boolean c() {
        synchronized (this.f72b) {
            try {
                Iterator<Map.Entry<InterfaceC3239i, a>> it = this.f75e.entrySet().iterator();
                while (it.hasNext()) {
                    if (it.next().getValue().a() == J.a.CLOSING) {
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x003e  */
    public void e(InterfaceC3239i interfaceC3239i, J.a aVar, boolean z10) {
        a aVarB;
        synchronized (this.f72b) {
            try {
                int i10 = this.f76f;
                if ((aVar == J.a.RELEASED ? k(interfaceC3239i) : l(interfaceC3239i, aVar)) == aVar) {
                    return;
                }
                HashMap map = null;
                if (this.f74d.a() == 2 && aVar == J.a.CONFIGURED) {
                    String strC = this.f74d.c(((I) interfaceC3239i.d()).e());
                    if (strC != null) {
                        aVarB = b(strC);
                    } else {
                        aVarB = null;
                    }
                } else {
                    aVarB = null;
                }
                if (i10 < 1 && this.f76f > 0) {
                    map = new HashMap();
                    for (Map.Entry<InterfaceC3239i, a> entry : this.f75e.entrySet()) {
                        if (entry.getValue().a() == J.a.PENDING_OPEN) {
                            map.put(entry.getKey(), entry.getValue());
                        }
                    }
                } else if (aVar == J.a.PENDING_OPEN && this.f76f > 0) {
                    map = new HashMap();
                    map.put(interfaceC3239i, this.f75e.get(interfaceC3239i));
                }
                if (map != null && !z10) {
                    map.remove(interfaceC3239i);
                }
                if (map != null) {
                    Iterator it = map.values().iterator();
                    while (it.hasNext()) {
                        ((a) it.next()).c();
                    }
                }
                if (aVarB != null) {
                    aVarB.b();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void g(InterfaceC3239i interfaceC3239i, Executor executor, b bVar, c cVar) {
        synchronized (this.f72b) {
            p340w0.f.j(!this.f75e.containsKey(interfaceC3239i), "Camera is already registered: " + interfaceC3239i);
            this.f75e.put(interfaceC3239i, new a(null, executor, bVar, cVar));
        }
    }

    public boolean i(InterfaceC3239i interfaceC3239i) {
        boolean z10;
        synchronized (this.f72b) {
            try {
                a aVar = (a) p340w0.f.h(this.f75e.get(interfaceC3239i), "Camera must first be registered with registerCamera()");
                z10 = false;
                if (C3236g0.f("CameraStateRegistry")) {
                    this.f71a.setLength(0);
                    this.f71a.append(String.format(Locale.US, "tryOpenCamera(%s) [Available Cameras: %d, Already Open: %b (Previous state: %s)]", interfaceC3239i, Integer.valueOf(this.f76f), Boolean.valueOf(d(aVar.a())), aVar.a()));
                }
                if (this.f76f > 0 || d(aVar.a())) {
                    J.a aVar2 = J.a.OPENING;
                    aVar.d(aVar2);
                    h(interfaceC3239i, aVar2);
                    z10 = true;
                }
                if (C3236g0.f("CameraStateRegistry")) {
                    this.f71a.append(String.format(Locale.US, " --> %s", z10 ? "SUCCESS" : "FAIL"));
                    C3236g0.a("CameraStateRegistry", this.f71a.toString());
                }
                if (z10) {
                    f();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z10;
    }

    public boolean j(String str, String str2) {
        synchronized (this.f72b) {
            try {
                boolean z10 = true;
                if (this.f74d.a() != 2) {
                    return true;
                }
                a aVarB = b(str);
                J.a aVarA = aVarB != null ? aVarB.a() : null;
                a aVarB2 = str2 != null ? b(str2) : null;
                J.a aVarA2 = aVarB2 != null ? aVarB2.a() : null;
                J.a aVar = J.a.OPEN;
                boolean z11 = aVar.equals(aVarA) || J.a.CONFIGURED.equals(aVarA);
                boolean z12 = aVar.equals(aVarA2) || J.a.CONFIGURED.equals(aVarA2);
                if (!z11 || !z12) {
                    z10 = false;
                }
                return z10;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
