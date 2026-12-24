package p249q;

import A.AbstractC0603a;
import A.AbstractC0616g0;
import A.C0639s0;
import A.G0;
import A.InterfaceC0641t0;
import A.Z;
import A.Z0;
import A.e1;
import A.g1;
import A.q1;
import A.r1;
import P.j;
import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p234p.a;
import p264r.B;
import p340w0.f;
import p354x.C3236g0;

/* JADX INFO: compiled from: StreamUseCaseUtil.java */
/* JADX INFO: loaded from: classes.dex */
public final class R1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Z.a<Long> f44176a = Z.a.a("camera2.streamSpec.streamUseCase", Long.TYPE);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Map<Long, Set<r1.b>> f44177b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Map<Long, Set<r1.b>> f44178c;

    static {
        HashMap map = new HashMap();
        f44177b = map;
        HashMap map2 = new HashMap();
        f44178c = map2;
        if (Build.VERSION.SDK_INT >= 33) {
            HashSet hashSet = new HashSet();
            r1.b bVar = r1.b.PREVIEW;
            hashSet.add(bVar);
            r1.b bVar2 = r1.b.METERING_REPEATING;
            hashSet.add(bVar2);
            map.put(4L, hashSet);
            HashSet hashSet2 = new HashSet();
            hashSet2.add(bVar);
            hashSet2.add(bVar2);
            hashSet2.add(r1.b.IMAGE_ANALYSIS);
            map.put(1L, hashSet2);
            HashSet hashSet3 = new HashSet();
            r1.b bVar3 = r1.b.IMAGE_CAPTURE;
            hashSet3.add(bVar3);
            map.put(2L, hashSet3);
            HashSet hashSet4 = new HashSet();
            r1.b bVar4 = r1.b.VIDEO_CAPTURE;
            hashSet4.add(bVar4);
            map.put(3L, hashSet4);
            HashSet hashSet5 = new HashSet();
            hashSet5.add(bVar);
            hashSet5.add(bVar3);
            hashSet5.add(bVar4);
            map2.put(4L, hashSet5);
            HashSet hashSet6 = new HashSet();
            hashSet6.add(bVar);
            hashSet6.add(bVar4);
            map2.put(3L, hashSet6);
        }
    }

    public static boolean a(Map<Integer, AbstractC0603a> map, Map<Integer, q1<?>> map2, List<g1> list) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            long jF = list.get(i10).f();
            if (map.containsKey(Integer.valueOf(i10))) {
                AbstractC0603a abstractC0603a = map.get(Integer.valueOf(i10));
                if (!g(abstractC0603a.b().size() == 1 ? abstractC0603a.b().get(0) : r1.b.STREAM_SHARING, jF, abstractC0603a.b())) {
                    return false;
                }
            } else {
                if (!map2.containsKey(Integer.valueOf(i10))) {
                    throw new AssertionError("SurfaceConfig does not map to any use case");
                }
                q1<?> q1Var = map2.get(Integer.valueOf(i10));
                if (!g(q1Var.F(), jF, q1Var.F() == r1.b.STREAM_SHARING ? ((j) q1Var).b0() : Collections.emptyList())) {
                    return false;
                }
            }
        }
        return true;
    }

    private static boolean b(Set<Long> set, Set<Long> set2) {
        Iterator<Long> it = set2.iterator();
        while (it.hasNext()) {
            if (!set.contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    public static boolean c(B b10, List<g1> list) {
        long[] jArr;
        if (Build.VERSION.SDK_INT < 33 || (jArr = (long[]) b10.a(CameraCharacteristics.SCALER_AVAILABLE_STREAM_USE_CASES)) == null || jArr.length == 0) {
            return false;
        }
        HashSet hashSet = new HashSet();
        for (long j10 : jArr) {
            hashSet.add(Long.valueOf(j10));
        }
        Iterator<g1> it = list.iterator();
        while (it.hasNext()) {
            if (!hashSet.contains(Long.valueOf(it.next().f()))) {
                return false;
            }
        }
        return true;
    }

    public static boolean d(List<AbstractC0603a> list, List<q1<?>> list2) {
        for (AbstractC0603a abstractC0603a : list) {
            if (j(abstractC0603a.e(), abstractC0603a.b().get(0))) {
                return true;
            }
        }
        for (q1<?> q1Var : list2) {
            if (j(q1Var, q1Var.F())) {
                return true;
            }
        }
        return false;
    }

    public static a e(q1<?> q1Var) {
        G0 g0F0 = G0.f0();
        Z.a<?> aVar = a.f42165M;
        if (q1Var.b(aVar)) {
            g0F0.W(aVar, (Long) q1Var.f(aVar));
        }
        Z.a<?> aVar2 = q1.f310A;
        if (q1Var.b(aVar2)) {
            g0F0.W(aVar2, (Boolean) q1Var.f(aVar2));
        }
        Z.a<?> aVar3 = C0639s0.f349L;
        if (q1Var.b(aVar3)) {
            g0F0.W(aVar3, (Integer) q1Var.f(aVar3));
        }
        Z.a<?> aVar4 = InterfaceC0641t0.f370h;
        if (q1Var.b(aVar4)) {
            g0F0.W(aVar4, (Integer) q1Var.f(aVar4));
        }
        return new a(g0F0);
    }

    private static Z f(Z z10, long j10) {
        Z.a<Long> aVar = f44176a;
        if (z10.b(aVar) && ((Long) z10.f(aVar)).longValue() == j10) {
            return null;
        }
        G0 g10 = G0.g0(z10);
        g10.W(aVar, Long.valueOf(j10));
        return new a(g10);
    }

    private static boolean g(r1.b bVar, long j10, List<r1.b> list) {
        if (Build.VERSION.SDK_INT < 33) {
            return false;
        }
        if (bVar != r1.b.STREAM_SHARING) {
            Map<Long, Set<r1.b>> map = f44177b;
            return map.containsKey(Long.valueOf(j10)) && map.get(Long.valueOf(j10)).contains(bVar);
        }
        Map<Long, Set<r1.b>> map2 = f44178c;
        if (!map2.containsKey(Long.valueOf(j10))) {
            return false;
        }
        Set<r1.b> set = map2.get(Long.valueOf(j10));
        if (list.size() != set.size()) {
            return false;
        }
        Iterator<r1.b> it = list.iterator();
        while (it.hasNext()) {
            if (!set.contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    public static boolean h(B b10) {
        long[] jArr;
        return (Build.VERSION.SDK_INT < 33 || (jArr = (long[]) b10.a(CameraCharacteristics.SCALER_AVAILABLE_STREAM_USE_CASES)) == null || jArr.length == 0) ? false : true;
    }

    private static boolean i(List<AbstractC0603a> list, List<q1<?>> list2, Set<Long> set) {
        boolean z10;
        boolean z11;
        HashSet hashSet = new HashSet();
        Iterator<AbstractC0603a> it = list.iterator();
        if (it.hasNext()) {
            AbstractC0603a next = it.next();
            Z zE = next.e();
            Z.a<Long> aVar = a.f42165M;
            if (zE.b(aVar) && ((Long) next.e().f(aVar)).longValue() != 0) {
                z10 = true;
                z11 = false;
            } else {
                z11 = true;
                z10 = false;
            }
        } else {
            z10 = false;
            z11 = false;
        }
        for (q1<?> q1Var : list2) {
            Z.a<?> aVar2 = a.f42165M;
            if (q1Var.b(aVar2)) {
                Long l10 = (Long) q1Var.f(aVar2);
                if (l10.longValue() != 0) {
                    if (z11) {
                        o();
                    }
                    hashSet.add(l10);
                    z10 = true;
                } else if (z10) {
                    o();
                }
            } else if (z10) {
                o();
            }
            z11 = true;
        }
        return !z11 && b(set, hashSet);
    }

    private static boolean j(Z z10, r1.b bVar) {
        if (((Boolean) z10.h(q1.f310A, Boolean.FALSE)).booleanValue()) {
            return false;
        }
        Z.a<Integer> aVar = C0639s0.f349L;
        return z10.b(aVar) && g2.b(bVar, ((Integer) z10.f(aVar)).intValue()) == 5;
    }

    public static boolean k(B b10, List<AbstractC0603a> list, Map<q1<?>, e1> map, Map<AbstractC0603a, e1> map2) {
        if (Build.VERSION.SDK_INT < 33) {
            return false;
        }
        ArrayList<q1<?>> arrayList = new ArrayList(map.keySet());
        Iterator<AbstractC0603a> it = list.iterator();
        while (it.hasNext()) {
            f.g(it.next().e());
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            f.g(((e1) f.g(map.get((q1) it2.next()))).d());
        }
        long[] jArr = (long[]) b10.a(CameraCharacteristics.SCALER_AVAILABLE_STREAM_USE_CASES);
        if (jArr != null && jArr.length != 0) {
            HashSet hashSet = new HashSet();
            for (long j10 : jArr) {
                hashSet.add(Long.valueOf(j10));
            }
            if (i(list, arrayList, hashSet)) {
                for (AbstractC0603a abstractC0603a : list) {
                    Z zE = abstractC0603a.e();
                    Z zF = f(zE, ((Long) zE.f(a.f42165M)).longValue());
                    if (zF != null) {
                        map2.put(abstractC0603a, abstractC0603a.i(zF));
                    }
                }
                for (q1<?> q1Var : arrayList) {
                    e1 e1Var = map.get(q1Var);
                    Z zD = e1Var.d();
                    Z zF2 = f(zD, ((Long) zD.f(a.f42165M)).longValue());
                    if (zF2 != null) {
                        map.put(q1Var, e1Var.g().d(zF2).a());
                    }
                }
                return true;
            }
        }
        return false;
    }

    public static void l(Map<q1<?>, e1> map, Map<AbstractC0603a, e1> map2, Map<Integer, AbstractC0603a> map3, Map<Integer, q1<?>> map4, List<g1> list) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            long jF = list.get(i10).f();
            if (map3.containsKey(Integer.valueOf(i10))) {
                AbstractC0603a abstractC0603a = map3.get(Integer.valueOf(i10));
                Z zF = f(abstractC0603a.e(), jF);
                if (zF != null) {
                    map2.put(abstractC0603a, abstractC0603a.i(zF));
                }
            } else {
                if (!map4.containsKey(Integer.valueOf(i10))) {
                    throw new AssertionError("SurfaceConfig does not map to any use case");
                }
                q1<?> q1Var = map4.get(Integer.valueOf(i10));
                e1 e1Var = map.get(q1Var);
                Z zF2 = f(e1Var.d(), jF);
                if (zF2 != null) {
                    map.put(q1Var, e1Var.g().d(zF2).a());
                }
            }
        }
    }

    public static void m(Collection<Z0> collection, Collection<q1<?>> collection2, Map<AbstractC0616g0, Long> map) {
        ArrayList arrayList = new ArrayList(collection2);
        for (Z0 z10 : collection) {
            Z zF = z10.f();
            Z.a<Long> aVar = f44176a;
            if (zF.b(aVar) && z10.o().size() != 1) {
                C3236g0.c("StreamUseCaseUtil", String.format("SessionConfig has stream use case but also contains %d surfaces, abort populateSurfaceToStreamUseCaseMapping().", Integer.valueOf(z10.o().size())));
                return;
            }
            if (z10.f().b(aVar)) {
                int i10 = 0;
                for (Z0 z11 : collection) {
                    if (((q1) arrayList.get(i10)).F() == r1.b.METERING_REPEATING) {
                        f.j(!z11.o().isEmpty(), "MeteringRepeating should contain a surface");
                        map.put(z11.o().get(0), 1L);
                    } else {
                        Z zF2 = z11.f();
                        Z.a<Long> aVar2 = f44176a;
                        if (zF2.b(aVar2) && !z11.o().isEmpty()) {
                            map.put(z11.o().get(0), (Long) z11.f().f(aVar2));
                        }
                    }
                    i10++;
                }
                return;
            }
        }
    }

    public static boolean n(T1.b bVar) {
        return bVar.a() == 0 && bVar.b() == 8;
    }

    private static void o() {
        throw new IllegalArgumentException("Either all use cases must have non-default stream use case assigned or none should have it");
    }
}
