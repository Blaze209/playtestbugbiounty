package com.facebook.hermes.intl;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@p042c6.a
public class Collator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a.d f23523a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a.c f23524b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f23525c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f23527e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private a.b f23528f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private p390z5.b<?> f23529g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private p390z5.b<?> f23530h;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f23526d = "default";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private a f23531i = new h();

    @p042c6.a
    public Collator(List<String> list, Map<String, Object> map) throws p390z5.e {
        a(list, map);
        this.f23531i.e(this.f23529g).d(this.f23527e).c(this.f23528f).f(this.f23524b).g(this.f23525c);
    }

    private void a(List<String> list, Map<String, Object> map) throws p390z5.e {
        g.a aVar = g.a.STRING;
        this.f23523a = (a.d) g.d(a.d.class, p390z5.d.h(g.c(map, "usage", aVar, p390z5.a.f50645e, "sort")));
        Object objQ = p390z5.d.q();
        p390z5.d.c(objQ, "localeMatcher", g.c(map, "localeMatcher", aVar, p390z5.a.f50641a, "best fit"));
        Object objC = g.c(map, "numeric", g.a.BOOLEAN, p390z5.d.d(), p390z5.d.d());
        if (!p390z5.d.n(objC)) {
            objC = p390z5.d.r(String.valueOf(p390z5.d.e(objC)));
        }
        p390z5.d.c(objQ, "kn", objC);
        p390z5.d.c(objQ, "kf", g.c(map, "caseFirst", aVar, p390z5.a.f50644d, p390z5.d.d()));
        HashMap<String, Object> mapA = f.a(list, objQ, Arrays.asList("co", "kf", "kn"));
        p390z5.b<?> bVar = (p390z5.b) p390z5.d.g(mapA).get("locale");
        this.f23529g = bVar;
        this.f23530h = bVar.e();
        Object objA = p390z5.d.a(mapA, "co");
        if (p390z5.d.j(objA)) {
            objA = p390z5.d.r("default");
        }
        this.f23526d = p390z5.d.h(objA);
        Object objA2 = p390z5.d.a(mapA, "kn");
        if (p390z5.d.j(objA2)) {
            this.f23527e = false;
        } else {
            this.f23527e = Boolean.parseBoolean(p390z5.d.h(objA2));
        }
        Object objA3 = p390z5.d.a(mapA, "kf");
        if (p390z5.d.j(objA3)) {
            objA3 = p390z5.d.r("false");
        }
        this.f23528f = (a.b) g.d(a.b.class, p390z5.d.h(objA3));
        if (this.f23523a == a.d.SEARCH) {
            ArrayList<String> arrayListC = this.f23529g.c("collation");
            ArrayList<String> arrayList = new ArrayList<>();
            Iterator<String> it = arrayListC.iterator();
            while (it.hasNext()) {
                arrayList.add(p390z5.i.e(it.next()));
            }
            arrayList.add(p390z5.i.e("search"));
            this.f23529g.g("co", arrayList);
        }
        Object objC2 = g.c(map, "sensitivity", g.a.STRING, p390z5.a.f50643c, p390z5.d.d());
        if (!p390z5.d.n(objC2)) {
            this.f23524b = (a.c) g.d(a.c.class, p390z5.d.h(objC2));
        } else if (this.f23523a == a.d.SORT) {
            this.f23524b = a.c.VARIANT;
        } else {
            this.f23524b = a.c.LOCALE;
        }
        this.f23525c = p390z5.d.e(g.c(map, "ignorePunctuation", g.a.BOOLEAN, p390z5.d.d(), Boolean.FALSE));
    }

    @p042c6.a
    public static List<String> supportedLocalesOf(List<String> list, Map<String, Object> map) {
        return p390z5.d.h(g.c(map, "localeMatcher", g.a.STRING, p390z5.a.f50641a, "best fit")).equals("best fit") ? Arrays.asList(e.d((String[]) list.toArray(new String[list.size()]))) : Arrays.asList(e.h((String[]) list.toArray(new String[list.size()])));
    }

    @p042c6.a
    public double compare(String str, String str2) {
        return this.f23531i.a(str, str2);
    }

    @p042c6.a
    public Map<String, Object> resolvedOptions() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("locale", this.f23530h.a().replace("-kn-true", "-kn"));
        linkedHashMap.put("usage", this.f23523a.toString());
        a.c cVar = this.f23524b;
        if (cVar == a.c.LOCALE) {
            linkedHashMap.put("sensitivity", this.f23531i.b().toString());
        } else {
            linkedHashMap.put("sensitivity", cVar.toString());
        }
        linkedHashMap.put("ignorePunctuation", Boolean.valueOf(this.f23525c));
        linkedHashMap.put("collation", this.f23526d);
        linkedHashMap.put("numeric", Boolean.valueOf(this.f23527e));
        linkedHashMap.put("caseFirst", this.f23528f.toString());
        return linkedHashMap;
    }
}
