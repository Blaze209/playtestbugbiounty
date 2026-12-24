package p036c0;

import A.InterfaceC0628m0;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import p340w0.f;
import p354x.C;

/* JADX INFO: compiled from: DynamicRangeUtil.java */
/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Map<Integer, Set<Integer>> f22406a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Map<Integer, Set<Integer>> f22407b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Map<Integer, Integer> f22408c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Map<Integer, Integer> f22409d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Map<String, Map<C, Integer>> f22410e;

    static {
        HashMap map = new HashMap();
        f22406a = map;
        HashMap map2 = new HashMap();
        f22407b = map2;
        HashMap map3 = new HashMap();
        f22408c = map3;
        HashMap map4 = new HashMap();
        f22409d = map4;
        HashMap map5 = new HashMap();
        f22410e = map5;
        map.put(8, new HashSet(Collections.singletonList(8)));
        map.put(10, new HashSet(Collections.singletonList(10)));
        map.put(0, new HashSet(Arrays.asList(8, 10)));
        map2.put(0, new HashSet(Arrays.asList(0, 1, 2, 3, 4)));
        map2.put(1, new HashSet(Collections.singletonList(0)));
        map2.put(2, new HashSet(Arrays.asList(1, 2, 3, 4)));
        map2.put(3, new HashSet(Collections.singletonList(1)));
        map2.put(4, new HashSet(Collections.singletonList(2)));
        map2.put(5, new HashSet(Collections.singletonList(3)));
        map2.put(6, new HashSet(Collections.singletonList(4)));
        map3.put(8, 8);
        map3.put(10, 10);
        map4.put(0, 1);
        map4.put(1, 3);
        map4.put(2, 4);
        map4.put(3, 5);
        map4.put(4, 6);
        HashMap map6 = new HashMap();
        C c10 = C.f48430d;
        map6.put(c10, 1);
        C c11 = C.f48432f;
        map6.put(c11, 2);
        C c12 = C.f48433g;
        map6.put(c12, 4096);
        C c13 = C.f48434h;
        map6.put(c13, 8192);
        HashMap map7 = new HashMap();
        map7.put(c10, 1);
        map7.put(c11, 2);
        map7.put(c12, 4096);
        map7.put(c13, 8192);
        HashMap map8 = new HashMap();
        map8.put(c10, 1);
        map8.put(c11, 4);
        map8.put(c12, 4096);
        map8.put(c13, 16384);
        HashMap map9 = new HashMap();
        map9.put(C.f48435i, 256);
        map9.put(C.f48436j, 512);
        map5.put("video/hevc", map6);
        map5.put("video/av01", map7);
        map5.put("video/x-vnd.on2.vp9", map8);
        map5.put("video/dolby-vision", map9);
    }

    public static int a(String str, C c10) {
        Integer num;
        Map<C, Integer> map = f22410e.get(str);
        if (map == null || (num = map.get(c10)) == null) {
            return -1;
        }
        return num.intValue();
    }

    public static Set<Integer> b(C c10) {
        Set<Integer> set = f22406a.get(Integer.valueOf(c10.a()));
        return set == null ? Collections.emptySet() : set;
    }

    public static Set<Integer> c(C c10) {
        Set<Integer> set = f22407b.get(Integer.valueOf(c10.b()));
        return set == null ? Collections.emptySet() : set;
    }

    private static boolean d(int i10, C c10) {
        Set<Integer> set = f22406a.get(Integer.valueOf(c10.a()));
        return set != null && set.contains(Integer.valueOf(i10));
    }

    private static boolean e(int i10, C c10) {
        Set<Integer> set = f22407b.get(Integer.valueOf(c10.b()));
        return set != null && set.contains(Integer.valueOf(i10));
    }

    public static boolean f(InterfaceC0628m0.c cVar, C c10) {
        return d(cVar.b(), c10) && e(cVar.g(), c10);
    }

    public static int g(int i10) {
        Map<Integer, Integer> map = f22408c;
        f.a(map.containsKey(Integer.valueOf(i10)));
        Integer num = map.get(Integer.valueOf(i10));
        Objects.requireNonNull(num);
        return num.intValue();
    }

    public static int h(int i10) {
        Map<Integer, Integer> map = f22409d;
        f.a(map.containsKey(Integer.valueOf(i10)));
        Integer num = map.get(Integer.valueOf(i10));
        Objects.requireNonNull(num);
        return num.intValue();
    }
}
