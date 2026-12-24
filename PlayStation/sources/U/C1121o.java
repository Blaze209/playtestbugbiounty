package U;

import A.InterfaceC0626l0;
import A.InterfaceC0628m0;
import android.util.Size;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import p354x.C3236g0;

/* JADX INFO: renamed from: U.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CapabilitiesByQuality.java */
/* JADX INFO: loaded from: classes.dex */
public class C1121o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<C1129x, W.i> f9272a = new LinkedHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TreeMap<Size, C1129x> f9273b = new TreeMap<>(new D.e());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final W.i f9274c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final W.i f9275d;

    public C1121o(InterfaceC0626l0 interfaceC0626l0) {
        for (C1129x c1129x : C1129x.b()) {
            InterfaceC0628m0 interfaceC0628m0D = d(c1129x, interfaceC0626l0);
            if (interfaceC0628m0D != null) {
                C3236g0.a("CapabilitiesByQuality", "profiles = " + interfaceC0628m0D);
                W.i iVarG = g(interfaceC0628m0D);
                if (iVarG == null) {
                    C3236g0.l("CapabilitiesByQuality", "EncoderProfiles of quality " + c1129x + " has no video validated profiles.");
                } else {
                    InterfaceC0628m0.c cVarK = iVarG.k();
                    this.f9273b.put(new Size(cVarK.k(), cVarK.h()), c1129x);
                    this.f9272a.put(c1129x, iVarG);
                }
            }
        }
        if (this.f9272a.isEmpty()) {
            C3236g0.c("CapabilitiesByQuality", "No supported EncoderProfiles");
            this.f9275d = null;
            this.f9274c = null;
        } else {
            ArrayDeque arrayDeque = new ArrayDeque(this.f9272a.values());
            this.f9274c = (W.i) arrayDeque.peekFirst();
            this.f9275d = (W.i) arrayDeque.peekLast();
        }
    }

    private static void a(C1129x c1129x) {
        p340w0.f.b(C1129x.a(c1129x), "Unknown quality: " + c1129x);
    }

    private InterfaceC0628m0 d(C1129x c1129x, InterfaceC0626l0 interfaceC0626l0) {
        p340w0.f.j(c1129x instanceof C1129x.b, "Currently only support ConstantQuality");
        return interfaceC0626l0.b(((C1129x.b) c1129x).e());
    }

    private W.i g(InterfaceC0628m0 interfaceC0628m0) {
        if (interfaceC0628m0.d().isEmpty()) {
            return null;
        }
        return W.i.i(interfaceC0628m0);
    }

    public W.i b(Size size) {
        C1129x c1129xC = c(size);
        C3236g0.a("CapabilitiesByQuality", "Using supported quality of " + c1129xC + " for size " + size);
        if (c1129xC == C1129x.f9311g) {
            return null;
        }
        W.i iVarE = e(c1129xC);
        if (iVarE != null) {
            return iVarE;
        }
        throw new AssertionError("Camera advertised available quality but did not produce EncoderProfiles for advertised quality.");
    }

    public C1129x c(Size size) {
        C1129x c1129x = (C1129x) K.d.a(size, this.f9273b);
        return c1129x != null ? c1129x : C1129x.f9311g;
    }

    public W.i e(C1129x c1129x) {
        a(c1129x);
        if (c1129x == C1129x.f9310f) {
            return this.f9274c;
        }
        return c1129x == C1129x.f9309e ? this.f9275d : this.f9272a.get(c1129x);
    }

    public List<C1129x> f() {
        return new ArrayList(this.f9272a.keySet());
    }
}
