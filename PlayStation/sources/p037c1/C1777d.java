package p037c1;

import S8.f;
import T8.A;
import T8.AbstractC1093y;
import android.os.Bundle;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: c1.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BundleCollectionUtil.java */
/* JADX INFO: loaded from: classes.dex */
public final class C1777d {
    private C1777d() {
    }

    public static HashMap<String, String> a(Bundle bundle) {
        HashMap<String, String> map = new HashMap<>();
        if (bundle == Bundle.EMPTY) {
            return map;
        }
        for (String str : bundle.keySet()) {
            String string = bundle.getString(str);
            if (string != null) {
                map.put(str, string);
            }
        }
        return map;
    }

    public static A<String, String> b(Bundle bundle) {
        return bundle == Bundle.EMPTY ? A.k() : A.c(a(bundle));
    }

    public static void c(Bundle bundle) {
        if (bundle != null) {
            bundle.setClassLoader((ClassLoader) S.l(C1777d.class.getClassLoader()));
        }
    }

    public static <T> AbstractC1093y<T> d(f<Bundle, T> fVar, List<Bundle> list) {
        AbstractC1093y.a aVarS = AbstractC1093y.s();
        for (int i10 = 0; i10 < list.size(); i10++) {
            aVarS.a(fVar.apply((Bundle) C1774a.f(list.get(i10))));
        }
        return aVarS.k();
    }

    public static Bundle e(Bundle bundle, String str, Bundle bundle2) {
        Bundle bundle3 = bundle.getBundle(str);
        return bundle3 != null ? bundle3 : bundle2;
    }

    public static ArrayList<Integer> f(Bundle bundle, String str, ArrayList<Integer> arrayList) {
        ArrayList<Integer> integerArrayList = bundle.getIntegerArrayList(str);
        return integerArrayList != null ? integerArrayList : arrayList;
    }

    public static Bundle g(Map<String, String> map) {
        Bundle bundle = new Bundle();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            bundle.putString(entry.getKey(), entry.getValue());
        }
        return bundle;
    }

    public static <T> ArrayList<Bundle> h(Collection<T> collection, f<T, Bundle> fVar) {
        ArrayList<Bundle> arrayList = new ArrayList<>(collection.size());
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(fVar.apply(it.next()));
        }
        return arrayList;
    }

    public static <T> AbstractC1093y<Bundle> i(List<T> list, f<T, Bundle> fVar) {
        AbstractC1093y.a aVarS = AbstractC1093y.s();
        for (int i10 = 0; i10 < list.size(); i10++) {
            aVarS.a(fVar.apply(list.get(i10)));
        }
        return aVarS.k();
    }

    public static <T> SparseArray<Bundle> j(SparseArray<T> sparseArray, f<T, Bundle> fVar) {
        SparseArray<Bundle> sparseArray2 = new SparseArray<>(sparseArray.size());
        for (int i10 = 0; i10 < sparseArray.size(); i10++) {
            sparseArray2.put(sparseArray.keyAt(i10), fVar.apply(sparseArray.valueAt(i10)));
        }
        return sparseArray2;
    }
}
