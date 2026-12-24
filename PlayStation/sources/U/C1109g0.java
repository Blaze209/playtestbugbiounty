package U;

import A.C0624k0;
import A.InterfaceC0626l0;
import A.T0;
import android.util.Size;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: U.g0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: RecorderVideoCapabilities.java */
/* JADX INFO: loaded from: classes.dex */
public final class C1109g0 implements InterfaceC1117k0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InterfaceC0626l0 f9229b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f9230c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map<p354x.C, C1121o> f9231d = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map<p354x.C, C1121o> f9232e = new HashMap();

    C1109g0(int i10, A.I i11, p189m.a<p020b0.p0, p020b0.r0> aVar) {
        p340w0.f.b(i10 == 0 || i10 == 1, "Not a supported video capabilities source: " + i10);
        InterfaceC0626l0 interfaceC0626l0S = i11.s();
        T0 t0C = androidx.camera.video.internal.compat.quirk.a.c();
        InterfaceC0626l0 bVar = new p052d0.b(interfaceC0626l0S, t0C, i11, aVar);
        InterfaceC0626l0 cVar = new p052d0.c(i10 == 1 ? new W.h(bVar, C1129x.b(), Collections.singleton(p354x.C.f48430d), i11.u(34), aVar) : bVar, t0C);
        this.f9229b = new p052d0.d(i(i11) ? new W.b(cVar, aVar) : cVar, i11, t0C);
        for (p354x.C c10 : i11.b()) {
            C1121o c1121o = new C1121o(new W.e(this.f9229b, c10));
            if (!c1121o.f().isEmpty()) {
                this.f9231d.put(c10, c1121o);
            }
        }
        this.f9230c = i11.d();
    }

    private C1121o g(p354x.C c10) {
        if (C0624k0.c(c10, b())) {
            return new C1121o(new W.e(this.f9229b, c10));
        }
        return null;
    }

    private C1121o h(p354x.C c10) {
        if (c10.e()) {
            return this.f9231d.get(c10);
        }
        if (this.f9232e.containsKey(c10)) {
            return this.f9232e.get(c10);
        }
        C1121o c1121oG = g(c10);
        this.f9232e.put(c10, c1121oG);
        return c1121oG;
    }

    private static boolean i(A.I i10) {
        for (p354x.C c10 : i10.b()) {
            Integer numValueOf = Integer.valueOf(c10.b());
            int iA = c10.a();
            if (numValueOf.equals(3) && iA == 10) {
                return true;
            }
        }
        return false;
    }

    @Override // U.InterfaceC1117k0
    public boolean a() {
        return this.f9230c;
    }

    @Override // U.InterfaceC1117k0
    public Set<p354x.C> b() {
        return this.f9231d.keySet();
    }

    @Override // U.InterfaceC1117k0
    public W.i c(Size size, p354x.C c10) {
        C1121o c1121oH = h(c10);
        if (c1121oH == null) {
            return null;
        }
        return c1121oH.b(size);
    }

    @Override // U.InterfaceC1117k0
    public List<C1129x> d(p354x.C c10) {
        C1121o c1121oH = h(c10);
        return c1121oH == null ? new ArrayList() : c1121oH.f();
    }

    @Override // U.InterfaceC1117k0
    public W.i e(C1129x c1129x, p354x.C c10) {
        C1121o c1121oH = h(c10);
        if (c1121oH == null) {
            return null;
        }
        return c1121oH.e(c1129x);
    }

    @Override // U.InterfaceC1117k0
    public C1129x f(Size size, p354x.C c10) {
        C1121o c1121oH = h(c10);
        return c1121oH == null ? C1129x.f9311g : c1121oH.c(size);
    }
}
