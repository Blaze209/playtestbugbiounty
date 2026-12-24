package p249q;

import A.AbstractC0633p;
import A.I;
import A.InterfaceC0626l0;
import A.T0;
import A.j1;
import D.c;
import android.hardware.camera2.CameraCharacteristics;
import android.util.Pair;
import android.util.Range;
import android.util.Size;
import androidx.p018lifecycle.AbstractC1449t;
import androidx.p018lifecycle.u;
import androidx.p018lifecycle.x;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.Executor;
import p264r.B;
import p264r.C3151g;
import p264r.O;
import p279s.g;
import p339w.h;
import p340w0.f;
import p354x.C;
import p354x.C3236g0;
import p354x.D;
import p354x.F;
import p354x.M0;
import p354x.r;

/* JADX INFO: compiled from: Camera2CameraInfoImpl.java */
/* JADX INFO: loaded from: classes.dex */
public final class Y implements I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f44227a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final B f44228b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final h f44229c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private C3123v f44231e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final a<r> f44234h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final T0 f44236j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final InterfaceC0626l0 f44237k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final O f44238l;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Object f44230d = new Object();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private a<Integer> f44232f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private a<M0> f44233g = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private List<Pair<AbstractC0633p, Executor>> f44235i = null;

    /* JADX INFO: compiled from: Camera2CameraInfoImpl.java */
    static class a<T> extends u<T> {

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private AbstractC1449t<T> f44239m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private final T f44240n;

        a(T t10) {
            this.f44240n = t10;
        }

        @Override // androidx.p018lifecycle.AbstractC1449t
        public T f() {
            AbstractC1449t<T> abstractC1449t = this.f44239m;
            return abstractC1449t == null ? this.f44240n : abstractC1449t.f();
        }

        /* JADX WARN: Multi-variable type inference failed */
        void r(AbstractC1449t<T> abstractC1449t) {
            AbstractC1449t<T> abstractC1449t2 = this.f44239m;
            if (abstractC1449t2 != null) {
                super.q(abstractC1449t2);
            }
            this.f44239m = abstractC1449t;
            super.p(abstractC1449t, new x() { // from class: q.X
                @Override // androidx.p018lifecycle.x
                public final void b(Object obj) {
                    this.f44223a.o(obj);
                }
            });
        }
    }

    public Y(String str, O o10) {
        String str2 = (String) f.g(str);
        this.f44227a = str2;
        this.f44238l = o10;
        B bC = o10.c(str2);
        this.f44228b = bC;
        this.f44229c = new h(this);
        T0 t0A = androidx.camera.camera2.internal.compat.quirk.a.a(str, bC);
        this.f44236j = t0A;
        this.f44237k = new K0(str, t0A);
        this.f44234h = new a<>(r.a(r.b.CLOSED));
    }

    private void E() {
        F();
    }

    private void F() {
        String str;
        int iC = C();
        if (iC == 0) {
            str = "INFO_SUPPORTED_HARDWARE_LEVEL_LIMITED";
        } else if (iC == 1) {
            str = "INFO_SUPPORTED_HARDWARE_LEVEL_FULL";
        } else if (iC == 2) {
            str = "INFO_SUPPORTED_HARDWARE_LEVEL_LEGACY";
        } else if (iC == 3) {
            str = "INFO_SUPPORTED_HARDWARE_LEVEL_3";
        } else if (iC != 4) {
            str = "Unknown value: " + iC;
        } else {
            str = "INFO_SUPPORTED_HARDWARE_LEVEL_EXTERNAL";
        }
        C3236g0.e("Camera2CameraInfo", "Device Level: " + str);
    }

    public Map<String, CameraCharacteristics> A() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(this.f44227a, this.f44228b.g());
        for (String str : this.f44228b.c()) {
            if (!Objects.equals(str, this.f44227a)) {
                try {
                    linkedHashMap.put(str, this.f44238l.c(str).g());
                } catch (C3151g e10) {
                    C3236g0.d("Camera2CameraInfo", "Failed to get CameraCharacteristics for cameraId " + str, e10);
                }
            }
        }
        return linkedHashMap;
    }

    int B() {
        Integer num = (Integer) this.f44228b.a(CameraCharacteristics.SENSOR_ORIENTATION);
        f.g(num);
        return num.intValue();
    }

    int C() {
        Integer num = (Integer) this.f44228b.a(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
        f.g(num);
        return num.intValue();
    }

    void D(C3123v c3123v) {
        synchronized (this.f44230d) {
            try {
                this.f44231e = c3123v;
                a<M0> aVar = this.f44233g;
                if (aVar != null) {
                    aVar.r(c3123v.T().h());
                }
                a<Integer> aVar2 = this.f44232f;
                if (aVar2 != null) {
                    aVar2.r(this.f44231e.R().f());
                }
                List<Pair<AbstractC0633p, Executor>> list = this.f44235i;
                if (list != null) {
                    for (Pair<AbstractC0633p, Executor> pair : list) {
                        this.f44231e.A((Executor) pair.second, (AbstractC0633p) pair.first);
                    }
                    this.f44235i = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        E();
    }

    void G(AbstractC1449t<r> abstractC1449t) {
        this.f44234h.r(abstractC1449t);
    }

    @Override // p354x.InterfaceC3250o
    public int a() {
        return p(0);
    }

    @Override // A.I
    public Set<C> b() {
        return g.a(this.f44228b).c();
    }

    @Override // p354x.InterfaceC3250o
    public AbstractC1449t<r> c() {
        return this.f44234h;
    }

    @Override // A.I
    public boolean d() {
        int[] iArr = (int[]) this.f44228b.a(CameraCharacteristics.CONTROL_AVAILABLE_VIDEO_STABILIZATION_MODES);
        if (iArr != null) {
            for (int i10 : iArr) {
                if (i10 == 1) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // A.I
    public String e() {
        return this.f44227a;
    }

    @Override // p354x.InterfaceC3250o
    public AbstractC1449t<Integer> f() {
        synchronized (this.f44230d) {
            try {
                C3123v c3123v = this.f44231e;
                if (c3123v == null) {
                    if (this.f44232f == null) {
                        this.f44232f = new a<>(0);
                    }
                    return this.f44232f;
                }
                a<Integer> aVar = this.f44232f;
                if (aVar != null) {
                    return aVar;
                }
                return c3123v.R().f();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // A.I
    public void g(AbstractC0633p abstractC0633p) {
        synchronized (this.f44230d) {
            try {
                C3123v c3123v = this.f44231e;
                if (c3123v != null) {
                    c3123v.m0(abstractC0633p);
                    return;
                }
                List<Pair<AbstractC0633p, Executor>> list = this.f44235i;
                if (list == null) {
                    return;
                }
                Iterator<Pair<AbstractC0633p, Executor>> it = list.iterator();
                while (it.hasNext()) {
                    if (it.next().first == abstractC0633p) {
                        it.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // A.I
    public void i(Executor executor, AbstractC0633p abstractC0633p) {
        synchronized (this.f44230d) {
            try {
                C3123v c3123v = this.f44231e;
                if (c3123v != null) {
                    c3123v.A(executor, abstractC0633p);
                    return;
                }
                if (this.f44235i == null) {
                    this.f44235i = new ArrayList();
                }
                this.f44235i.add(new Pair<>(abstractC0633p, executor));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p354x.InterfaceC3250o
    public D j() {
        synchronized (this.f44230d) {
            try {
                C3123v c3123v = this.f44231e;
                if (c3123v == null) {
                    return C3105o1.e(this.f44228b);
                }
                return c3123v.E().f();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p354x.InterfaceC3250o
    public int k() {
        Integer num = (Integer) this.f44228b.a(CameraCharacteristics.LENS_FACING);
        f.b(num != null, "Unable to get the lens facing of the camera.");
        return G1.a(num.intValue());
    }

    @Override // p354x.InterfaceC3250o
    public Set<Range<Integer>> l() {
        Range[] rangeArr = (Range[]) this.f44228b.a(CameraCharacteristics.CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES);
        return rangeArr != null ? new HashSet(Arrays.asList(rangeArr)) : Collections.emptySet();
    }

    @Override // A.I
    public j1 m() {
        Integer num = (Integer) this.f44228b.a(CameraCharacteristics.SENSOR_INFO_TIMESTAMP_SOURCE);
        f.g(num);
        return num.intValue() != 1 ? j1.UPTIME : j1.REALTIME;
    }

    @Override // p354x.InterfaceC3250o
    public String n() {
        return C() == 2 ? "androidx.camera.camera2.legacy" : "androidx.camera.camera2";
    }

    @Override // A.I
    public List<Size> o(int i10) {
        Size[] sizeArrA = this.f44228b.d().a(i10);
        return sizeArrA != null ? Arrays.asList(sizeArrA) : Collections.emptyList();
    }

    @Override // p354x.InterfaceC3250o
    public int p(int i10) {
        return c.a(c.b(i10), B(), 1 == k());
    }

    @Override // A.I
    public Object q() {
        return this.f44228b.g();
    }

    @Override // p354x.InterfaceC3250o
    public boolean r() {
        B b10 = this.f44228b;
        Objects.requireNonNull(b10);
        return p309u.g.a(new W(b10));
    }

    @Override // A.I
    public InterfaceC0626l0 s() {
        return this.f44237k;
    }

    @Override // A.I
    public T0 t() {
        return this.f44236j;
    }

    @Override // A.I
    public List<Size> u(int i10) {
        Size[] sizeArrC = this.f44228b.d().c(i10);
        return sizeArrC != null ? Arrays.asList(sizeArrC) : Collections.emptyList();
    }

    @Override // p354x.InterfaceC3250o
    public AbstractC1449t<M0> v() {
        synchronized (this.f44230d) {
            try {
                C3123v c3123v = this.f44231e;
                if (c3123v == null) {
                    if (this.f44233g == null) {
                        this.f44233g = new a<>(r2.f(this.f44228b));
                    }
                    return this.f44233g;
                }
                a<M0> aVar = this.f44233g;
                if (aVar != null) {
                    return aVar;
                }
                return c3123v.T().h();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p354x.InterfaceC3250o
    public boolean w(F f10) {
        synchronized (this.f44230d) {
            try {
                C3123v c3123v = this.f44231e;
                if (c3123v == null) {
                    return false;
                }
                return c3123v.G().H(f10);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // A.I
    public boolean x() {
        int[] iArr = (int[]) this.f44228b.a(CameraCharacteristics.CONTROL_AVAILABLE_VIDEO_STABILIZATION_MODES);
        if (iArr != null) {
            for (int i10 : iArr) {
                if (i10 == 2) {
                    return true;
                }
            }
        }
        return false;
    }

    public h y() {
        return this.f44229c;
    }

    public B z() {
        return this.f44228b;
    }
}
