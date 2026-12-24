package com.facebook.hermes.intl;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: compiled from: LocaleResolver.java */
/* JADX INFO: loaded from: classes.dex */
public class f {
    public static HashMap<String, Object> a(List<String> list, Object obj, List<String> list2) {
        Object obj2;
        Object objO;
        Object objR;
        HashMap<String, Object> map = new HashMap<>();
        e.a aVarF = p390z5.d.h(p390z5.d.a(obj, "localeMatcher")).equals("lookup") ? e.f((String[]) list.toArray(new String[list.size()])) : e.c((String[]) list.toArray(new String[list.size()]));
        HashSet<String> hashSet = new HashSet();
        for (String str : list2) {
            Object objB = p390z5.d.b();
            if (!aVarF.f23713b.isEmpty() && aVarF.f23713b.containsKey(str)) {
                String str2 = aVarF.f23713b.get(str);
                if (str2.isEmpty()) {
                    obj2 = objB;
                    obj2 = objB;
                    objR = str2;
                    objR = p390z5.d.r("true");
                }
                obj2 = objB;
                obj2 = objB;
                objR = str2;
                hashSet.add(str);
                obj2 = objR;
            }
            obj2 = objB;
            obj2 = objB;
            obj2 = objB;
            Object obj3 = obj2;
            if (p390z5.d.g(obj).containsKey(str)) {
                Object objA = p390z5.d.a(obj, str);
                if (p390z5.d.m(objA) && p390z5.d.h(objA).isEmpty()) {
                    objO = objA;
                    objO = objA;
                    objO = p390z5.d.o(true);
                }
                objO = objA;
                objO = objA;
                objO = objA;
                obj3 = obj2;
                if (!p390z5.d.n(objO) && !objO.equals(obj2)) {
                    obj3 = obj2;
                    hashSet.remove(str);
                    obj3 = objO;
                }
            }
            obj3 = obj2;
            boolean zJ = p390z5.d.j(obj3);
            Object objF = obj3;
            if (!zJ) {
                objF = p390z5.i.f(str, obj3);
            }
            if (!p390z5.d.m(objF) || p390z5.i.c(str, p390z5.d.h(objF), aVarF.f23712a)) {
                map.put(str, objF);
            } else {
                map.put(str, p390z5.d.b());
            }
        }
        for (String str3 : hashSet) {
            ArrayList<String> arrayList = new ArrayList<>();
            String strH = p390z5.d.h(p390z5.i.f(str3, p390z5.d.r(aVarF.f23713b.get(str3))));
            if (!p390z5.d.m(strH) || p390z5.i.c(str3, p390z5.d.h(strH), aVarF.f23712a)) {
                arrayList.add(strH);
                aVarF.f23712a.g(str3, arrayList);
            }
        }
        map.put("locale", aVarF.f23712a);
        return map;
    }
}
