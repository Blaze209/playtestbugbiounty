package p279s;

import android.hardware.camera2.params.DynamicRangeProfiles;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p354x.C;

/* JADX INFO: compiled from: DynamicRangeConversions.java */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Map<Long, C> f45891a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Map<C, List<Long>> f45892b;

    static {
        HashMap map = new HashMap();
        f45891a = map;
        HashMap map2 = new HashMap();
        f45892b = map2;
        C c10 = C.f48430d;
        map.put(1L, c10);
        map2.put(c10, Collections.singletonList(1L));
        map.put(2L, C.f48432f);
        map2.put((C) map.get(2L), Collections.singletonList(2L));
        C c11 = C.f48433g;
        map.put(4L, c11);
        map2.put(c11, Collections.singletonList(4L));
        C c12 = C.f48434h;
        map.put(8L, c12);
        map2.put(c12, Collections.singletonList(8L));
        List<Long> listAsList = Arrays.asList(64L, 128L, 16L, 32L);
        Iterator<Long> it = listAsList.iterator();
        while (it.hasNext()) {
            f45891a.put(it.next(), C.f48435i);
        }
        f45892b.put(C.f48435i, listAsList);
        List<Long> listAsList2 = Arrays.asList(1024L, 2048L, 256L, 512L);
        Iterator<Long> it2 = listAsList2.iterator();
        while (it2.hasNext()) {
            f45891a.put(it2.next(), C.f48436j);
        }
        f45892b.put(C.f48436j, listAsList2);
    }

    public static Long a(C c10, DynamicRangeProfiles dynamicRangeProfiles) {
        List<Long> list = f45892b.get(c10);
        if (list == null) {
            return null;
        }
        Set supportedProfiles = dynamicRangeProfiles.getSupportedProfiles();
        for (Long l10 : list) {
            if (supportedProfiles.contains(l10)) {
                return l10;
            }
        }
        return null;
    }

    public static C b(long j10) {
        return f45891a.get(Long.valueOf(j10));
    }
}
