package com.facebook.hermes.intl;

import java.text.AttributedCharacterIterator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes.dex */
@p042c6.a
public class DateTimeFormat {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f23535d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f23536e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f23537f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f23538g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Object f23539h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private b.g f23540i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private b.e f23541j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private b.m f23542k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private b.d f23543l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private b.n f23544m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private b.i f23545n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private b.c f23546o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private b.f f23547p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private b.h f23548q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private b.j f23549r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private b.l f23550s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private b.EnumC0297b f23551t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private b.k f23552u;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private p390z5.b<?> f23533b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private p390z5.b<?> f23534c = null;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private Object f23553v = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    b f23532a = new i();

    @p042c6.a
    public DateTimeFormat(List<String> list, Map<String, Object> map) throws p390z5.e {
        c(list, map);
        this.f23532a.d(this.f23533b, this.f23535d ? "" : this.f23536e, this.f23537f ? "" : this.f23538g, this.f23541j, this.f23542k, this.f23543l, this.f23544m, this.f23545n, this.f23546o, this.f23547p, this.f23548q, this.f23549r, this.f23550s, this.f23540i, this.f23553v, this.f23551t, this.f23552u, this.f23539h);
    }

    private Object a() {
        return this.f23532a.f(this.f23533b);
    }

    private Object b(Object obj, String str, String str2) throws p390z5.e {
        if (!p390z5.d.l(obj)) {
            throw new p390z5.e("Invalid options object !");
        }
        boolean z10 = true;
        if (str.equals("date") || str.equals("any")) {
            String[] strArr = {"weekday", "year", "month", "day"};
            for (int i10 = 0; i10 < 4; i10++) {
                if (!p390z5.d.n(p390z5.d.a(obj, strArr[i10]))) {
                    z10 = false;
                }
            }
        }
        if (str.equals("time") || str.equals("any")) {
            String[] strArr2 = {"hour", "minute", "second"};
            for (int i11 = 0; i11 < 3; i11++) {
                if (!p390z5.d.n(p390z5.d.a(obj, strArr2[i11]))) {
                    z10 = false;
                }
            }
        }
        if (!p390z5.d.n(p390z5.d.a(obj, "dateStyle")) || !p390z5.d.n(p390z5.d.a(obj, "timeStyle"))) {
            z10 = false;
        }
        if (z10 && (str2.equals("date") || str2.equals("all"))) {
            String[] strArr3 = {"year", "month", "day"};
            for (int i12 = 0; i12 < 3; i12++) {
                p390z5.d.c(obj, strArr3[i12], "numeric");
            }
        }
        if (z10 && (str2.equals("time") || str2.equals("all"))) {
            String[] strArr4 = {"hour", "minute", "second"};
            for (int i13 = 0; i13 < 3; i13++) {
                p390z5.d.c(obj, strArr4[i13], "numeric");
            }
        }
        return obj;
    }

    private void c(List<String> list, Map<String, Object> map) throws p390z5.e {
        List listAsList = Arrays.asList("ca", "nu", "hc");
        Object objB = b(map, "any", "date");
        Object objQ = p390z5.d.q();
        g.a aVar = g.a.STRING;
        p390z5.d.c(objQ, "localeMatcher", g.c(objB, "localeMatcher", aVar, p390z5.a.f50641a, "best fit"));
        Object objC = g.c(objB, "calendar", aVar, p390z5.d.d(), p390z5.d.d());
        if (!p390z5.d.n(objC) && !d(p390z5.d.h(objC))) {
            throw new p390z5.e("Invalid calendar option !");
        }
        p390z5.d.c(objQ, "ca", objC);
        Object objC2 = g.c(objB, "numberingSystem", aVar, p390z5.d.d(), p390z5.d.d());
        if (!p390z5.d.n(objC2) && !d(p390z5.d.h(objC2))) {
            throw new p390z5.e("Invalid numbering system !");
        }
        p390z5.d.c(objQ, "nu", objC2);
        Object objC3 = g.c(objB, "hour12", g.a.BOOLEAN, p390z5.d.d(), p390z5.d.d());
        Object objC4 = g.c(objB, "hourCycle", aVar, new String[]{"h11", "h12", "h23", "h24"}, p390z5.d.d());
        if (!p390z5.d.n(objC3)) {
            objC4 = p390z5.d.b();
        }
        p390z5.d.c(objQ, "hc", objC4);
        HashMap<String, Object> mapA = f.a(list, objQ, listAsList);
        p390z5.b<?> bVar = (p390z5.b) p390z5.d.g(mapA).get("locale");
        this.f23533b = bVar;
        this.f23534c = bVar.e();
        Object objA = p390z5.d.a(mapA, "ca");
        if (p390z5.d.j(objA)) {
            this.f23535d = true;
            this.f23536e = this.f23532a.h(this.f23533b);
        } else {
            this.f23535d = false;
            this.f23536e = p390z5.d.h(objA);
        }
        Object objA2 = p390z5.d.a(mapA, "nu");
        if (p390z5.d.j(objA2)) {
            this.f23537f = true;
            this.f23538g = this.f23532a.c(this.f23533b);
        } else {
            this.f23537f = false;
            this.f23538g = p390z5.d.h(objA2);
        }
        Object objA3 = p390z5.d.a(mapA, "hc");
        Object objA4 = p390z5.d.a(objB, "timeZone");
        this.f23553v = p390z5.d.n(objA4) ? a() : e(objA4.toString());
        this.f23541j = (b.e) g.d(b.e.class, p390z5.d.h(g.c(objB, "formatMatcher", aVar, new String[]{"basic", "best fit"}, "best fit")));
        this.f23542k = (b.m) g.d(b.m.class, g.c(objB, "weekday", aVar, new String[]{"long", "short", "narrow"}, p390z5.d.d()));
        this.f23543l = (b.d) g.d(b.d.class, g.c(objB, "era", aVar, new String[]{"long", "short", "narrow"}, p390z5.d.d()));
        this.f23544m = (b.n) g.d(b.n.class, g.c(objB, "year", aVar, new String[]{"numeric", "2-digit"}, p390z5.d.d()));
        this.f23545n = (b.i) g.d(b.i.class, g.c(objB, "month", aVar, new String[]{"numeric", "2-digit", "long", "short", "narrow"}, p390z5.d.d()));
        this.f23546o = (b.c) g.d(b.c.class, g.c(objB, "day", aVar, new String[]{"numeric", "2-digit"}, p390z5.d.d()));
        Object objC5 = g.c(objB, "hour", aVar, new String[]{"numeric", "2-digit"}, p390z5.d.d());
        this.f23547p = (b.f) g.d(b.f.class, objC5);
        this.f23548q = (b.h) g.d(b.h.class, g.c(objB, "minute", aVar, new String[]{"numeric", "2-digit"}, p390z5.d.d()));
        this.f23549r = (b.j) g.d(b.j.class, g.c(objB, "second", aVar, new String[]{"numeric", "2-digit"}, p390z5.d.d()));
        this.f23550s = (b.l) g.d(b.l.class, g.c(objB, "timeZoneName", aVar, new String[]{"long", "longOffset", "longGeneric", "short", "shortOffset", "shortGeneric"}, p390z5.d.d()));
        this.f23551t = (b.EnumC0297b) g.d(b.EnumC0297b.class, g.c(objB, "dateStyle", aVar, new String[]{"full", "long", "medium", "short"}, p390z5.d.d()));
        Object objC6 = g.c(objB, "timeStyle", aVar, new String[]{"full", "long", "medium", "short"}, p390z5.d.d());
        this.f23552u = (b.k) g.d(b.k.class, objC6);
        if (p390z5.d.n(objC5) && p390z5.d.n(objC6)) {
            this.f23540i = b.g.UNDEFINED;
        } else {
            b.g gVarE = this.f23532a.e(this.f23533b);
            b.g gVar = p390z5.d.j(objA3) ? gVarE : (b.g) g.d(b.g.class, objA3);
            if (!p390z5.d.n(objC3)) {
                if (p390z5.d.e(objC3)) {
                    gVar = b.g.H11;
                    if (gVarE != gVar && gVarE != b.g.H23) {
                        gVar = b.g.H12;
                    }
                } else {
                    gVar = (gVarE == b.g.H11 || gVarE == b.g.H23) ? b.g.H23 : b.g.H24;
                }
            }
            this.f23540i = gVar;
        }
        this.f23539h = objC3;
    }

    private boolean d(String str) {
        return p390z5.c.e(str, 0, str.length() - 1);
    }

    @p042c6.a
    public static List<String> supportedLocalesOf(List<String> list, Map<String, Object> map) {
        String strH = p390z5.d.h(g.c(map, "localeMatcher", g.a.STRING, p390z5.a.f50641a, "best fit"));
        String[] strArr = new String[list.size()];
        return strH.equals("best fit") ? Arrays.asList(e.d((String[]) list.toArray(strArr))) : Arrays.asList(e.h((String[]) list.toArray(strArr)));
    }

    public String e(String str) throws p390z5.e {
        for (String str2 : TimeZone.getAvailableIDs()) {
            if (f(str2).equals(f(str))) {
                return str2;
            }
        }
        throw new p390z5.e("Invalid timezone name!");
    }

    public String f(String str) {
        StringBuilder sb2 = new StringBuilder(str.length());
        for (int i10 = 0; i10 < str.length(); i10++) {
            char cCharAt = str.charAt(i10);
            if (cCharAt < 'A' || cCharAt > 'Z') {
                sb2.append(cCharAt);
            } else {
                sb2.append((char) (cCharAt + ' '));
            }
        }
        return sb2.toString();
    }

    @p042c6.a
    public String format(double d10) {
        return this.f23532a.b(d10);
    }

    @p042c6.a
    public List<Map<String, String>> formatToParts(double d10) {
        ArrayList arrayList = new ArrayList();
        AttributedCharacterIterator attributedCharacterIteratorA = this.f23532a.a(d10);
        StringBuilder sb2 = new StringBuilder();
        for (char cFirst = attributedCharacterIteratorA.first(); cFirst != 65535; cFirst = attributedCharacterIteratorA.next()) {
            sb2.append(cFirst);
            if (attributedCharacterIteratorA.getIndex() + 1 == attributedCharacterIteratorA.getRunLimit()) {
                Iterator<AttributedCharacterIterator.Attribute> it = attributedCharacterIteratorA.getAttributes().keySet().iterator();
                String strG = it.hasNext() ? this.f23532a.g(it.next(), sb2.toString()) : "literal";
                String string = sb2.toString();
                sb2.setLength(0);
                HashMap map = new HashMap();
                map.put("type", strG);
                map.put("value", string);
                arrayList.add(map);
            }
        }
        return arrayList;
    }

    @p042c6.a
    public Map<String, Object> resolvedOptions() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("locale", this.f23534c.a());
        linkedHashMap.put("numberingSystem", this.f23538g);
        linkedHashMap.put("calendar", this.f23536e);
        linkedHashMap.put("timeZone", this.f23553v);
        b.g gVar = this.f23540i;
        if (gVar != b.g.UNDEFINED) {
            linkedHashMap.put("hourCycle", gVar.toString());
            b.g gVar2 = this.f23540i;
            if (gVar2 == b.g.H11 || gVar2 == b.g.H12) {
                linkedHashMap.put("hour12", Boolean.TRUE);
            } else {
                linkedHashMap.put("hour12", Boolean.FALSE);
            }
        }
        b.m mVar = this.f23542k;
        if (mVar != b.m.UNDEFINED) {
            linkedHashMap.put("weekday", mVar.toString());
        }
        b.d dVar = this.f23543l;
        if (dVar != b.d.UNDEFINED) {
            linkedHashMap.put("era", dVar.toString());
        }
        b.n nVar = this.f23544m;
        if (nVar != b.n.UNDEFINED) {
            linkedHashMap.put("year", nVar.toString());
        }
        b.i iVar = this.f23545n;
        if (iVar != b.i.UNDEFINED) {
            linkedHashMap.put("month", iVar.toString());
        }
        b.c cVar = this.f23546o;
        if (cVar != b.c.UNDEFINED) {
            linkedHashMap.put("day", cVar.toString());
        }
        b.f fVar = this.f23547p;
        if (fVar != b.f.UNDEFINED) {
            linkedHashMap.put("hour", fVar.toString());
        }
        b.h hVar = this.f23548q;
        if (hVar != b.h.UNDEFINED) {
            linkedHashMap.put("minute", hVar.toString());
        }
        b.j jVar = this.f23549r;
        if (jVar != b.j.UNDEFINED) {
            linkedHashMap.put("second", jVar.toString());
        }
        b.l lVar = this.f23550s;
        if (lVar != b.l.UNDEFINED) {
            linkedHashMap.put("timeZoneName", lVar.toString());
        }
        b.EnumC0297b enumC0297b = this.f23551t;
        if (enumC0297b != b.EnumC0297b.UNDEFINED) {
            linkedHashMap.put("dateStyle", enumC0297b.toString());
        }
        b.k kVar = this.f23552u;
        if (kVar != b.k.UNDEFINED) {
            linkedHashMap.put("timeStyle", kVar.toString());
        }
        return linkedHashMap;
    }
}
