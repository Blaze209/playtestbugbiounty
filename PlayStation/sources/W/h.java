package W;

import A.InterfaceC0626l0;
import A.InterfaceC0628m0;
import U.C1121o;
import U.C1129x;
import android.util.Size;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TreeMap;
import p003a0.k;
import p020b0.p0;
import p020b0.r0;
import p354x.C;

/* JADX INFO: compiled from: QualityExploredEncoderProfilesProvider.java */
/* JADX INFO: loaded from: classes.dex */
public class h implements InterfaceC0626l0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final InterfaceC0626l0 f10183c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Set<C1129x> f10184d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Set<Size> f10185e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Set<C> f10186f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final p189m.a<p0, r0> f10187g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Map<Integer, InterfaceC0628m0> f10188h = new HashMap();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Map<C, C1121o> f10189i = new HashMap();

    public h(InterfaceC0626l0 interfaceC0626l0, Collection<C1129x> collection, Collection<C> collection2, Collection<Size> collection3, p189m.a<p0, r0> aVar) {
        c(collection2);
        this.f10183c = interfaceC0626l0;
        this.f10184d = new HashSet(collection);
        this.f10186f = new HashSet(collection2);
        this.f10185e = new HashSet(collection3);
        this.f10187g = aVar;
    }

    private static void c(Collection<C> collection) {
        for (C c10 : collection) {
            if (!c10.e()) {
                throw new IllegalArgumentException("Contains non-fully specified DynamicRange: " + c10);
            }
        }
    }

    private InterfaceC0628m0 d(C1129x.b bVar) {
        i iVarB;
        p340w0.f.a(this.f10184d.contains(bVar));
        InterfaceC0628m0 interfaceC0628m0B = this.f10183c.b(bVar.e());
        for (Size size : bVar.d()) {
            if (this.f10185e.contains(size)) {
                TreeMap treeMap = new TreeMap(new D.e());
                ArrayList arrayList = new ArrayList();
                for (C c10 : this.f10186f) {
                    if (!i(interfaceC0628m0B, c10) && (iVarB = f(c10).b(size)) != null) {
                        InterfaceC0628m0.c cVarK = iVarB.k();
                        r0 r0VarApply = this.f10187g.apply(k.f(cVarK));
                        if (r0VarApply != null && r0VarApply.a(size.getWidth(), size.getHeight())) {
                            treeMap.put(new Size(cVarK.k(), cVarK.h()), iVarB);
                            arrayList.add(p036c0.c.a(cVarK, size, r0VarApply.c()));
                        }
                    }
                }
                if (!arrayList.isEmpty()) {
                    InterfaceC0628m0 interfaceC0628m0 = (InterfaceC0628m0) K.d.a(size, treeMap);
                    Objects.requireNonNull(interfaceC0628m0);
                    InterfaceC0628m0 interfaceC0628m1 = interfaceC0628m0;
                    return InterfaceC0628m0.b.h(interfaceC0628m1.a(), interfaceC0628m1.b(), interfaceC0628m1.c(), arrayList);
                }
            }
        }
        return null;
    }

    private C1129x.b e(int i10) {
        Iterator<C1129x> it = this.f10184d.iterator();
        while (it.hasNext()) {
            C1129x.b bVar = (C1129x.b) it.next();
            if (bVar.e() == i10) {
                return bVar;
            }
        }
        return null;
    }

    private C1121o f(C c10) {
        if (this.f10189i.containsKey(c10)) {
            C1121o c1121o = this.f10189i.get(c10);
            Objects.requireNonNull(c1121o);
            return c1121o;
        }
        C1121o c1121o2 = new C1121o(new e(this.f10183c, c10));
        this.f10189i.put(c10, c1121o2);
        return c1121o2;
    }

    private InterfaceC0628m0 g(int i10) {
        if (this.f10188h.containsKey(Integer.valueOf(i10))) {
            return this.f10188h.get(Integer.valueOf(i10));
        }
        InterfaceC0628m0 interfaceC0628m0B = this.f10183c.b(i10);
        C1129x.b bVarE = e(i10);
        if (bVarE != null && !h(interfaceC0628m0B)) {
            interfaceC0628m0B = j(interfaceC0628m0B, d(bVarE));
        }
        this.f10188h.put(Integer.valueOf(i10), interfaceC0628m0B);
        return interfaceC0628m0B;
    }

    private boolean h(InterfaceC0628m0 interfaceC0628m0) {
        if (interfaceC0628m0 == null) {
            return false;
        }
        Iterator<C> it = this.f10186f.iterator();
        while (it.hasNext()) {
            if (!i(interfaceC0628m0, it.next())) {
                return false;
            }
        }
        return true;
    }

    private static boolean i(InterfaceC0628m0 interfaceC0628m0, C c10) {
        if (interfaceC0628m0 == null) {
            return false;
        }
        Iterator<InterfaceC0628m0.c> it = interfaceC0628m0.d().iterator();
        while (it.hasNext()) {
            if (p036c0.b.f(it.next(), c10)) {
                return true;
            }
        }
        return false;
    }

    private static InterfaceC0628m0 j(InterfaceC0628m0 interfaceC0628m0, InterfaceC0628m0 interfaceC0628m1) {
        if (interfaceC0628m0 == null && interfaceC0628m1 == null) {
            return null;
        }
        int iA = interfaceC0628m0 != null ? interfaceC0628m0.a() : interfaceC0628m1.a();
        int iB = interfaceC0628m0 != null ? interfaceC0628m0.b() : interfaceC0628m1.b();
        List<InterfaceC0628m0.a> listC = interfaceC0628m0 != null ? interfaceC0628m0.c() : interfaceC0628m1.c();
        ArrayList arrayList = new ArrayList();
        if (interfaceC0628m0 != null) {
            arrayList.addAll(interfaceC0628m0.d());
        }
        if (interfaceC0628m1 != null) {
            arrayList.addAll(interfaceC0628m1.d());
        }
        return InterfaceC0628m0.b.h(iA, iB, listC, arrayList);
    }

    @Override // A.InterfaceC0626l0
    public boolean a(int i10) {
        return g(i10) != null;
    }

    @Override // A.InterfaceC0626l0
    public InterfaceC0628m0 b(int i10) {
        return g(i10);
    }
}
