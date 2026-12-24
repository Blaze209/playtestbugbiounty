package p249q;

import A.AbstractC0603a;
import A.K;
import A.e1;
import A.f1;
import A.g1;
import A.h1;
import A.q1;
import D.e;
import K.d;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.media.CamcorderProfile;
import android.media.MediaRecorder;
import android.os.Build;
import android.util.Pair;
import android.util.Range;
import android.util.Rational;
import android.util.Size;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p264r.B;
import p264r.C3151g;
import p264r.O;
import p309u.f;
import p309u.t;
import p309u.x;
import p354x.C;
import p354x.C3253s;

/* JADX INFO: compiled from: SupportedSurfaceCombination.java */
/* JADX INFO: loaded from: classes.dex */
final class T1 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f44189i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final InterfaceC3076f f44190j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final B f44191k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final f f44192l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final int f44193m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f44194n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f44195o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f44196p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f44197q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f44198r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f44199s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    h1 f44200t;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final C3090j1 f44202v;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final C3093k1 f44205y;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<f1> f44181a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<f1> f44182b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<f1> f44183c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List<f1> f44184d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map<b, List<f1>> f44185e = new HashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List<f1> f44186f = new ArrayList();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final List<f1> f44187g = new ArrayList();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final List<f1> f44188h = new ArrayList();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    List<Integer> f44201u = new ArrayList();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final x f44203w = new x();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final t f44204x = new t();

    /* JADX INFO: compiled from: SupportedSurfaceCombination.java */
    static class a {
        static Size[] a(StreamConfigurationMap streamConfigurationMap, int i10) {
            return streamConfigurationMap.getHighResolutionOutputSizes(i10);
        }
    }

    /* JADX INFO: compiled from: SupportedSurfaceCombination.java */
    static abstract class b {
        b() {
        }

        static b e(int i10, int i11, boolean z10, boolean z11) {
            return new C3073e(i10, i11, z10, z11);
        }

        abstract int a();

        abstract int b();

        abstract boolean c();

        abstract boolean d();
    }

    T1(Context context, String str, O o10, InterfaceC3076f interfaceC3076f) throws C3253s {
        this.f44194n = false;
        this.f44195o = false;
        this.f44196p = false;
        this.f44197q = false;
        this.f44198r = false;
        this.f44199s = false;
        String str2 = (String) p340w0.f.g(str);
        this.f44189i = str2;
        this.f44190j = (InterfaceC3076f) p340w0.f.g(interfaceC3076f);
        this.f44192l = new f();
        this.f44202v = C3090j1.c(context);
        try {
            B bC = o10.c(str2);
            this.f44191k = bC;
            Integer num = (Integer) bC.a(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
            this.f44193m = num != null ? num.intValue() : 2;
            int[] iArr = (int[]) bC.a(CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES);
            if (iArr != null) {
                for (int i10 : iArr) {
                    if (i10 == 3) {
                        this.f44194n = true;
                    } else if (i10 == 6) {
                        this.f44195o = true;
                    } else if (Build.VERSION.SDK_INT >= 31 && i10 == 16) {
                        this.f44198r = true;
                    }
                }
            }
            C3093k1 c3093k1 = new C3093k1(this.f44191k);
            this.f44205y = c3093k1;
            k();
            if (this.f44198r) {
                n();
            }
            boolean zHasSystemFeature = context.getPackageManager().hasSystemFeature("android.hardware.camera.concurrent");
            this.f44196p = zHasSystemFeature;
            if (zHasSystemFeature) {
                h();
            }
            if (c3093k1.d()) {
                g();
            }
            if (J()) {
                m();
            }
            boolean zH = R1.h(this.f44191k);
            this.f44197q = zH;
            if (zH) {
                j();
            }
            boolean zA = l2.a(this.f44191k);
            this.f44199s = zA;
            if (zA) {
                i();
            }
            l();
            b();
        } catch (C3151g e10) {
            throw V0.a(e10);
        }
    }

    private List<f1> B(b bVar) {
        if (this.f44185e.containsKey(bVar)) {
            return this.f44185e.get(bVar);
        }
        List<f1> arrayList = new ArrayList<>();
        if (bVar.d()) {
            if (bVar.a() == 0) {
                arrayList.addAll(this.f44187g);
            }
        } else if (bVar.b() == 8) {
            int iA = bVar.a();
            if (iA == 1) {
                arrayList = this.f44183c;
            } else if (iA != 2) {
                arrayList.addAll(bVar.c() ? this.f44184d : this.f44181a);
            } else {
                arrayList.addAll(this.f44182b);
                arrayList.addAll(this.f44181a);
            }
        } else if (bVar.b() == 10 && bVar.a() == 0) {
            arrayList.addAll(this.f44186f);
        }
        this.f44185e.put(bVar, arrayList);
        return arrayList;
    }

    private Pair<List<g1>, Integer> C(int i10, List<AbstractC0603a> list, List<Size> list2, List<q1<?>> list3, List<Integer> list4, int i11, Map<Integer, AbstractC0603a> map, Map<Integer, q1<?>> map2) {
        ArrayList arrayList = new ArrayList();
        for (AbstractC0603a abstractC0603a : list) {
            arrayList.add(abstractC0603a.g());
            if (map != null) {
                map.put(Integer.valueOf(arrayList.size() - 1), abstractC0603a);
            }
        }
        for (int i12 = 0; i12 < list2.size(); i12++) {
            Size size = list2.get(i12);
            q1<?> q1Var = list3.get(list4.get(i12).intValue());
            int iS = q1Var.s();
            arrayList.add(g1.h(i10, iS, size, F(iS)));
            if (map2 != null) {
                map2.put(Integer.valueOf(arrayList.size() - 1), q1Var);
            }
            i11 = E(i11, q1Var.s(), size);
        }
        return new Pair<>(arrayList, Integer.valueOf(i11));
    }

    private Range<Integer> D(List<AbstractC0603a> list, List<q1<?>> list2, List<Integer> list3) {
        Iterator<AbstractC0603a> it = list.iterator();
        Range<Integer> rangeG = null;
        while (it.hasNext()) {
            rangeG = G(it.next().h(), rangeG);
        }
        Iterator<Integer> it2 = list3.iterator();
        while (it2.hasNext()) {
            rangeG = G(list2.get(it2.next().intValue()).I(null), rangeG);
        }
        return rangeG;
    }

    private int E(int i10, int i11, Size size) {
        return Math.min(i10, q(this.f44191k, i11, size));
    }

    private Range<Integer> G(Range<Integer> range, Range<Integer> range2) {
        if (range2 == null) {
            return range;
        }
        if (range != null) {
            try {
                return range2.intersect(range);
            } catch (IllegalArgumentException unused) {
            }
        }
        return range2;
    }

    private static List<Integer> H(List<q1<?>> list) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator<q1<?>> it = list.iterator();
        while (it.hasNext()) {
            int iL = it.next().L(0);
            if (!arrayList2.contains(Integer.valueOf(iL))) {
                arrayList2.add(Integer.valueOf(iL));
            }
        }
        Collections.sort(arrayList2);
        Collections.reverse(arrayList2);
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            int iIntValue = ((Integer) it2.next()).intValue();
            for (q1<?> q1Var : list) {
                if (iIntValue == q1Var.L(0)) {
                    arrayList.add(Integer.valueOf(list.indexOf(q1Var)));
                }
            }
        }
        return arrayList;
    }

    private static boolean I(List<AbstractC0603a> list, Map<q1<?>, List<Size>> map) {
        Iterator<AbstractC0603a> it = list.iterator();
        while (it.hasNext()) {
            if (it.next().d() == 4101) {
                return true;
            }
        }
        Iterator<q1<?>> it2 = map.keySet().iterator();
        while (it2.hasNext()) {
            if (it2.next().s() == 4101) {
                return true;
            }
        }
        return false;
    }

    private boolean J() {
        int[] iArrB = this.f44191k.d().b();
        if (iArrB == null) {
            return false;
        }
        for (int i10 : iArrB) {
            if (i10 == 4101) {
                return true;
            }
        }
        return false;
    }

    private boolean K(b bVar, List<AbstractC0603a> list, Map<q1<?>, List<Size>> map) {
        ArrayList arrayList = new ArrayList();
        Iterator<AbstractC0603a> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().g());
        }
        e eVar = new e();
        for (q1<?> q1Var : map.keySet()) {
            List<Size> list2 = map.get(q1Var);
            p340w0.f.b((list2 == null || list2.isEmpty()) ? false : true, "No available output size is found for " + q1Var + ".");
            Size size = (Size) Collections.min(list2, eVar);
            int iS = q1Var.s();
            arrayList.add(g1.h(bVar.a(), iS, size, F(iS)));
        }
        return c(bVar, arrayList);
    }

    private void L() {
        this.f44202v.g();
        if (this.f44200t == null) {
            l();
        } else {
            this.f44200t = h1.a(this.f44200t.b(), this.f44200t.j(), this.f44202v.f(), this.f44200t.h(), this.f44200t.f(), this.f44200t.d(), this.f44200t.l());
        }
    }

    private void N(Map<Integer, Size> map, int i10) {
        Size sizeR = r(this.f44191k.d().d(), i10, true);
        if (sizeR != null) {
            map.put(Integer.valueOf(i10), sizeR);
        }
    }

    private void O(Map<Integer, Size> map, Size size, int i10) {
        if (this.f44196p) {
            Size sizeR = r(this.f44191k.d().d(), i10, false);
            Integer numValueOf = Integer.valueOf(i10);
            if (sizeR != null) {
                size = (Size) Collections.min(Arrays.asList(size, sizeR), new e());
            }
            map.put(numValueOf, size);
        }
    }

    private void P(Map<Integer, Size> map, int i10) {
        StreamConfigurationMap streamConfigurationMap;
        if (Build.VERSION.SDK_INT < 31 || !this.f44198r || (streamConfigurationMap = (StreamConfigurationMap) this.f44191k.a(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP_MAXIMUM_RESOLUTION)) == null) {
            return;
        }
        map.put(Integer.valueOf(i10), r(streamConfigurationMap, i10, true));
    }

    private static Range<Integer> d(Range<Integer> range, Range<Integer> range2, Range<Integer> range3) {
        double dV = v(range2.intersect(range));
        double dV2 = v(range3.intersect(range));
        double dV3 = dV2 / ((double) v(range3));
        double dV4 = dV / ((double) v(range2));
        if (dV2 > dV) {
            if (dV3 >= 0.5d || dV3 >= dV4) {
                return range3;
            }
        } else if (dV2 == dV) {
            if (dV3 > dV4) {
                return range3;
            }
            if (dV3 == dV4 && ((Integer) range3.getLower()).intValue() > ((Integer) range2.getLower()).intValue()) {
                return range3;
            }
        } else if (dV4 < 0.5d && dV3 > dV4) {
            return range3;
        }
        return range2;
    }

    private b e(int i10, Map<q1<?>, C> map, boolean z10, boolean z11) {
        int iZ = z(map);
        if (i10 != 0 && z11) {
            throw new IllegalArgumentException(String.format("Camera device id is %s. Ultra HDR is not currently supported in %s camera mode.", this.f44189i, K.a(i10)));
        }
        if (i10 == 0 || iZ != 10) {
            return b.e(i10, iZ, z10, z11);
        }
        throw new IllegalArgumentException(String.format("Camera device id is %s. 10 bit dynamic range is not currently supported in %s camera mode.", this.f44189i, K.a(i10)));
    }

    private Map<q1<?>, List<Size>> f(Map<q1<?>, List<Size>> map, b bVar, Range<Integer> range) {
        HashMap map2 = new HashMap();
        for (q1<?> q1Var : map.keySet()) {
            ArrayList arrayList = new ArrayList();
            HashMap map3 = new HashMap();
            for (Size size : map.get(q1Var)) {
                int iS = q1Var.s();
                g1.a aVarC = g1.h(bVar.a(), iS, size, F(iS)).c();
                int iQ = range != null ? q(this.f44191k, iS, size) : Integer.MAX_VALUE;
                Set hashSet = (Set) map3.get(aVarC);
                if (hashSet == null) {
                    hashSet = new HashSet();
                    map3.put(aVarC, hashSet);
                }
                if (!hashSet.contains(Integer.valueOf(iQ))) {
                    arrayList.add(size);
                    hashSet.add(Integer.valueOf(iQ));
                }
            }
            map2.put(q1Var, arrayList);
        }
        return map2;
    }

    private void g() {
        this.f44186f.addAll(E1.b());
    }

    private void h() {
        this.f44183c.addAll(E1.d());
    }

    private void i() {
        if (Build.VERSION.SDK_INT >= 33) {
            this.f44184d.addAll(E1.i());
        }
    }

    private void j() {
        if (Build.VERSION.SDK_INT >= 33) {
            this.f44188h.addAll(E1.k());
        }
    }

    private void k() {
        this.f44181a.addAll(E1.a(this.f44193m, this.f44194n, this.f44195o));
        this.f44181a.addAll(this.f44192l.a(this.f44189i));
    }

    private void l() {
        this.f44200t = h1.a(d.f4506c, new HashMap(), this.f44202v.f(), new HashMap(), w(), new HashMap(), new HashMap());
    }

    private void m() {
        this.f44187g.addAll(E1.l());
    }

    private void n() {
        this.f44182b.addAll(E1.m());
    }

    private List<List<Size>> o(List<List<Size>> list) {
        Iterator<List<Size>> it = list.iterator();
        int size = 1;
        while (it.hasNext()) {
            size *= it.next().size();
        }
        if (size == 0) {
            throw new IllegalArgumentException("Failed to find supported resolutions.");
        }
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < size; i10++) {
            arrayList.add(new ArrayList());
        }
        int size2 = size / list.get(0).size();
        int i11 = size;
        for (int i12 = 0; i12 < list.size(); i12++) {
            List<Size> list2 = list.get(i12);
            for (int i13 = 0; i13 < size; i13++) {
                ((List) arrayList.get(i13)).add(list2.get((i13 % i11) / size2));
            }
            if (i12 < list.size() - 1) {
                i11 = size2;
                size2 /= list.get(i12 + 1).size();
            }
        }
        return arrayList;
    }

    private Range<Integer> p(Range<Integer> range, int i10) {
        if (range != null) {
            Range<Integer> rangeD = e1.f190a;
            if (!range.equals(rangeD)) {
                Range<Integer>[] rangeArr = (Range[]) this.f44191k.a(CameraCharacteristics.CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES);
                if (rangeArr == null) {
                    return rangeD;
                }
                Range<T> range2 = new Range<>(Integer.valueOf(Math.min(((Integer) range.getLower()).intValue(), i10)), Integer.valueOf(Math.min(((Integer) range.getUpper()).intValue(), i10)));
                int iV = 0;
                for (Range<Integer> range3 : rangeArr) {
                    if (i10 >= ((Integer) range3.getLower()).intValue()) {
                        if (rangeD.equals(e1.f190a)) {
                            rangeD = range3;
                        }
                        if (range3.equals(range2)) {
                            return range3;
                        }
                        try {
                            int iV2 = v(range3.intersect(range2));
                            if (iV == 0) {
                                iV = iV2;
                            } else {
                                if (iV2 >= iV) {
                                    rangeD = d(range2, rangeD, range3);
                                    iV = v(range2.intersect(rangeD));
                                }
                                range3 = rangeD;
                            }
                        } catch (IllegalArgumentException unused) {
                            if (iV != 0 || (u(range3, range2) >= u(rangeD, range2) && (u(range3, range2) != u(rangeD, range2) || (((Integer) range3.getLower()).intValue() <= ((Integer) rangeD.getUpper()).intValue() && v(range3) >= v(rangeD))))) {
                            }
                        }
                        rangeD = range3;
                    }
                }
                return rangeD;
            }
        }
        return e1.f190a;
    }

    static int q(B b10, int i10, Size size) {
        try {
            return (int) (1.0E9d / ((StreamConfigurationMap) b10.a(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP)).getOutputMinFrameDuration(i10, size));
        } catch (Exception unused) {
            return 0;
        }
    }

    private Size r(StreamConfigurationMap streamConfigurationMap, int i10, boolean z10) {
        Size[] sizeArrA;
        Size[] outputSizes = i10 == 34 ? streamConfigurationMap.getOutputSizes(SurfaceTexture.class) : streamConfigurationMap.getOutputSizes(i10);
        if (outputSizes == null || outputSizes.length == 0) {
            return null;
        }
        e eVar = new e();
        Size size = (Size) Collections.max(Arrays.asList(outputSizes), eVar);
        Size size2 = d.f4504a;
        if (z10 && (sizeArrA = a.a(streamConfigurationMap, i10)) != null && sizeArrA.length > 0) {
            size2 = (Size) Collections.max(Arrays.asList(sizeArrA), eVar);
        }
        return (Size) Collections.max(Arrays.asList(size, size2), eVar);
    }

    private int s(List<AbstractC0603a> list) {
        int iE = Integer.MAX_VALUE;
        for (AbstractC0603a abstractC0603a : list) {
            iE = E(iE, abstractC0603a.d(), abstractC0603a.f());
        }
        return iE;
    }

    private static int u(Range<Integer> range, Range<Integer> range2) {
        p340w0.f.j((range.contains((Integer) range2.getUpper()) || range.contains((Integer) range2.getLower())) ? false : true, "Ranges must not intersect");
        return ((Integer) range.getLower()).intValue() > ((Integer) range2.getUpper()).intValue() ? ((Integer) range.getLower()).intValue() - ((Integer) range2.getUpper()).intValue() : ((Integer) range2.getLower()).intValue() - ((Integer) range.getUpper()).intValue();
    }

    private static int v(Range<Integer> range) {
        return (((Integer) range.getUpper()).intValue() - ((Integer) range.getLower()).intValue()) + 1;
    }

    private Size w() {
        try {
            int i10 = Integer.parseInt(this.f44189i);
            CamcorderProfile camcorderProfileA = this.f44190j.b(i10, 1) ? this.f44190j.a(i10, 1) : null;
            return camcorderProfileA != null ? new Size(camcorderProfileA.videoFrameWidth, camcorderProfileA.videoFrameHeight) : x(i10);
        } catch (NumberFormatException unused) {
            return y();
        }
    }

    private Size x(int i10) {
        CamcorderProfile camcorderProfileA;
        Size size = d.f4507d;
        if (this.f44190j.b(i10, 10)) {
            camcorderProfileA = this.f44190j.a(i10, 10);
        } else if (this.f44190j.b(i10, 8)) {
            camcorderProfileA = this.f44190j.a(i10, 8);
        } else if (this.f44190j.b(i10, 12)) {
            camcorderProfileA = this.f44190j.a(i10, 12);
        } else if (this.f44190j.b(i10, 6)) {
            camcorderProfileA = this.f44190j.a(i10, 6);
        } else if (this.f44190j.b(i10, 5)) {
            camcorderProfileA = this.f44190j.a(i10, 5);
        } else {
            camcorderProfileA = this.f44190j.b(i10, 4) ? this.f44190j.a(i10, 4) : null;
        }
        return camcorderProfileA != null ? new Size(camcorderProfileA.videoFrameWidth, camcorderProfileA.videoFrameHeight) : size;
    }

    private Size y() {
        Size[] outputSizes = this.f44191k.d().d().getOutputSizes(MediaRecorder.class);
        if (outputSizes == null) {
            return d.f4507d;
        }
        Arrays.sort(outputSizes, new e(true));
        for (Size size : outputSizes) {
            int width = size.getWidth();
            Size size2 = d.f4509f;
            if (width <= size2.getWidth() && size.getHeight() <= size2.getHeight()) {
                return size;
            }
        }
        return d.f4507d;
    }

    private static int z(Map<q1<?>, C> map) {
        Iterator<C> it = map.values().iterator();
        while (it.hasNext()) {
            if (it.next().a() == 10) {
                return 10;
            }
        }
        return 8;
    }

    Pair<Map<q1<?>, e1>, Map<AbstractC0603a, e1>> A(int i10, List<AbstractC0603a> list, Map<q1<?>, List<Size>> map, boolean z10, boolean z11) {
        HashMap map2;
        HashMap map3;
        HashMap map4;
        Range<Integer> range;
        List<Integer> list2;
        Map<q1<?>, C> map5;
        int i11;
        String str;
        String str2;
        HashMap map6;
        List<g1> list3;
        String str3;
        String str4;
        HashMap map7;
        HashMap map8;
        List<Size> list4;
        List<Size> list5;
        HashMap map9;
        int i12;
        int i13;
        int i14;
        String str5;
        L();
        ArrayList arrayList = new ArrayList(map.keySet());
        List<Integer> listH = H(arrayList);
        Map<q1<?>, C> mapG = this.f44205y.g(list, arrayList, listH);
        b bVarE = e(i10, mapG, z10, I(list, map));
        boolean zK = K(bVarE, list, map);
        String str6 = ".  May be attempting to bind too many use cases. Existing surfaces: ";
        String str7 = " New configs: ";
        String str8 = "No supported surface combination is found for camera device - Id : ";
        if (!zK) {
            throw new IllegalArgumentException("No supported surface combination is found for camera device - Id : " + this.f44189i + ".  May be attempting to bind too many use cases. Existing surfaces: " + list + " New configs: " + arrayList);
        }
        Range<Integer> rangeD = D(list, arrayList, listH);
        Map<q1<?>, List<Size>> mapF = f(map, bVarE, rangeD);
        ArrayList arrayList2 = new ArrayList();
        Iterator<Integer> it = listH.iterator();
        while (it.hasNext()) {
            q1<?> q1Var = arrayList.get(it.next().intValue());
            arrayList2.add(a(mapF.get(q1Var), q1Var.s()));
        }
        List<List<Size>> listO = o(arrayList2);
        HashMap map10 = new HashMap();
        HashMap map11 = new HashMap();
        HashMap map12 = new HashMap();
        HashMap map13 = new HashMap();
        boolean zD = R1.d(list, arrayList);
        int iS = s(list);
        HashMap map14 = map13;
        if (!this.f44197q || zD) {
            map2 = map12;
            map3 = map11;
            map4 = map10;
            range = rangeD;
            list2 = listH;
            map5 = mapG;
            i11 = iS;
            str = "No supported surface combination is found for camera device - Id : ";
            str2 = " New configs: ";
            map6 = map14;
            list3 = null;
        } else {
            Iterator<List<Size>> it2 = listO.iterator();
            List<g1> listT = null;
            while (true) {
                if (!it2.hasNext()) {
                    map3 = map11;
                    map4 = map10;
                    range = rangeD;
                    list2 = listH;
                    map5 = mapG;
                    i11 = iS;
                    str = str8;
                    str2 = str7;
                    str5 = str6;
                    map6 = map14;
                    map2 = map12;
                    break;
                }
                HashMap map15 = map14;
                HashMap map16 = map12;
                map3 = map11;
                map4 = map10;
                map5 = mapG;
                Range<Integer> range2 = rangeD;
                List<Integer> list6 = listH;
                range = range2;
                str = str8;
                int i15 = iS;
                i11 = iS;
                str2 = str7;
                list2 = listH;
                str5 = str6;
                listT = t(bVarE, (List) C(i10, list, it2.next(), arrayList, list6, i15, map16, map15).first);
                map2 = map16;
                map6 = map15;
                if (listT != null && !R1.a(map2, map6, listT)) {
                    listT = null;
                }
                if (listT != null) {
                    if (R1.c(this.f44191k, listT)) {
                        break;
                    }
                    listT = null;
                }
                map2.clear();
                map6.clear();
                map14 = map6;
                map12 = map2;
                str6 = str5;
                str8 = str;
                str7 = str2;
                mapG = map5;
                map11 = map3;
                map10 = map4;
                rangeD = range;
                iS = i11;
                listH = list2;
            }
            if (listT == null && !zK) {
                throw new IllegalArgumentException(str + this.f44189i + str5 + list + str2 + arrayList);
            }
            list3 = listT;
        }
        Iterator<List<Size>> it3 = listO.iterator();
        int i16 = Integer.MAX_VALUE;
        int iIntValue = Integer.MAX_VALUE;
        boolean z12 = false;
        boolean z13 = false;
        List<Size> list7 = null;
        List<Size> list8 = null;
        while (true) {
            if (!it3.hasNext()) {
                str3 = str;
                str4 = str2;
                map7 = map6;
                map8 = map2;
                list4 = list7;
                list5 = list8;
                break;
            }
            List<Size> next = it3.next();
            int i17 = i16;
            int i18 = iIntValue;
            str4 = str2;
            map7 = map6;
            str3 = str;
            map8 = map2;
            Pair<List<g1>, Integer> pairC = C(i10, list, next, arrayList, list2, i11, null, null);
            List<g1> list9 = (List) pairC.first;
            iIntValue = ((Integer) pairC.second).intValue();
            int i19 = i11;
            boolean z14 = range == null || i19 <= iIntValue || iIntValue >= ((Integer) range.getLower()).intValue();
            if (z12 || !c(bVarE, list9)) {
                i12 = i18;
                i13 = Integer.MAX_VALUE;
            } else {
                i12 = i18;
                i13 = Integer.MAX_VALUE;
                if (i12 == Integer.MAX_VALUE || i12 < iIntValue) {
                    i12 = iIntValue;
                    list7 = next;
                }
                if (z14) {
                    if (z13) {
                        list5 = list8;
                        list4 = next;
                        i16 = i17;
                        break;
                    }
                    z12 = true;
                    i12 = iIntValue;
                    list7 = next;
                }
            }
            if (list3 == null || z13 || t(bVarE, list9) == null) {
                i14 = i17;
            } else {
                i14 = i17;
                if (i14 == i13 || i14 < iIntValue) {
                    i14 = iIntValue;
                    list8 = next;
                }
                if (!z14) {
                    continue;
                } else {
                    if (z12) {
                        i16 = iIntValue;
                        iIntValue = i12;
                        list4 = list7;
                        list5 = next;
                        break;
                    }
                    z13 = true;
                    i14 = iIntValue;
                    list8 = next;
                }
            }
            i11 = i19;
            iIntValue = i12;
            map2 = map8;
            map6 = map7;
            str = str3;
            str2 = str4;
            i16 = i14;
        }
        if (list4 == null) {
            throw new IllegalArgumentException(str3 + this.f44189i + " and Hardware level: " + this.f44193m + ". May be the specified resolution is too large and not supported. Existing surfaces: " + list + str4 + arrayList);
        }
        Range<Integer> rangeP = range != null ? p(range, iIntValue) : null;
        Iterator<q1<?>> it4 = arrayList.iterator();
        while (it4.hasNext()) {
            q1<?> next2 = it4.next();
            List<Integer> list10 = list2;
            Map<q1<?>, C> map17 = map5;
            Iterator<q1<?>> it5 = it4;
            e1.a aVarF = e1.a(list4.get(list10.indexOf(Integer.valueOf(arrayList.indexOf(next2))))).b((C) p340w0.f.g(map17.get(next2))).d(R1.e(next2)).f(z11);
            if (rangeP != null) {
                aVarF.c(rangeP);
            }
            map3.put(next2, aVarF.a());
            it4 = it5;
            list2 = list10;
            map5 = map17;
            rangeP = rangeP;
        }
        HashMap map18 = map3;
        if (list3 == null || iIntValue != i16 || list4.size() != list5.size()) {
            map9 = map4;
            break;
        }
        int i20 = 0;
        while (true) {
            if (i20 >= list4.size()) {
                map9 = map4;
                if (!R1.k(this.f44191k, list, map18, map9)) {
                    R1.l(map18, map9, map8, map7, list3);
                    break;
                }
                break;
            }
            if (!list4.get(i20).equals(list5.get(i20))) {
                map9 = map4;
                break;
            }
            i20++;
        }
        return new Pair<>(map18, map9);
    }

    h1 F(int i10) {
        if (!this.f44201u.contains(Integer.valueOf(i10))) {
            O(this.f44200t.j(), d.f4508e, i10);
            O(this.f44200t.h(), d.f4510g, i10);
            N(this.f44200t.d(), i10);
            P(this.f44200t.l(), i10);
            this.f44201u.add(Integer.valueOf(i10));
        }
        return this.f44200t;
    }

    g1 M(int i10, int i11, Size size) {
        return g1.h(i10, i11, size, F(i11));
    }

    List<Size> a(List<Size> list, int i10) {
        Rational rational;
        int iA = this.f44203w.a(this.f44189i, this.f44191k);
        if (iA == 0) {
            rational = D.a.f1442a;
        } else if (iA == 1) {
            rational = D.a.f1444c;
        } else if (iA != 2) {
            rational = null;
        } else {
            Size sizeC = F(256).c(256);
            rational = new Rational(sizeC.getWidth(), sizeC.getHeight());
        }
        if (rational != null) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (Size size : list) {
                if (D.a.a(size, rational)) {
                    arrayList.add(size);
                } else {
                    arrayList2.add(size);
                }
            }
            arrayList2.addAll(0, arrayList);
            list = arrayList2;
        }
        return this.f44204x.a(g1.e(i10), list);
    }

    boolean c(b bVar, List<g1> list) {
        Iterator<f1> it = B(bVar).iterator();
        boolean z10 = false;
        while (it.hasNext()) {
            z10 = it.next().d(list) != null;
            if (z10) {
                break;
            }
        }
        return z10;
    }

    List<g1> t(b bVar, List<g1> list) {
        if (!R1.n(bVar)) {
            return null;
        }
        Iterator<f1> it = this.f44188h.iterator();
        while (it.hasNext()) {
            List<g1> listD = it.next().d(list);
            if (listD != null) {
                return listD;
            }
        }
        return null;
    }

    private void b() {
    }
}
