package com.facebook.hermes.intl;

import java.text.AttributedCharacterIterator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@p042c6.a
public class NumberFormat {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static String[] f23554v = {"acre", "bit", "byte", "celsius", "centimeter", "day", "degree", "fahrenheit", "fluid-ounce", "foot", "gallon", "gigabit", "gigabyte", "gram", "hectare", "hour", "inch", "kilobit", "kilobyte", "kilogram", "kilometer", "liter", "megabit", "megabyte", "meter", "mile", "mile-scandinavian", "milliliter", "millimeter", "millisecond", "minute", "month", "ounce", "percent", "petabyte", "pound", "second", "stone", "terabit", "terabyte", "week", "yard", "year"};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private c.h f23555a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private c.i f23560f;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private c.f f23567m;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f23570p;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private c.b f23573s;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f23556b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private c.EnumC0298c f23557c = c.EnumC0298c.SYMBOL;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private c.d f23558d = c.d.STANDARD;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f23559e = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f23561g = true;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f23562h = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f23563i = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f23564j = -1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f23565k = -1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f23566l = -1;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private c.g f23568n = c.g.AUTO;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private String f23571q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private c.e f23572r = null;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private p390z5.b<?> f23574t = null;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private p390z5.b<?> f23575u = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private c f23569o = new j();

    @p042c6.a
    public NumberFormat(List<String> list, Map<String, Object> map) throws p390z5.e {
        a(list, map);
        this.f23569o.i(this.f23574t, this.f23570p ? "" : this.f23571q, this.f23555a, this.f23558d, this.f23572r, this.f23573s).f(this.f23556b, this.f23557c).k(this.f23561g).j(this.f23562h).g(this.f23567m, this.f23565k, this.f23566l).l(this.f23567m, this.f23563i, this.f23564j).e(this.f23568n).d(this.f23559e, this.f23560f);
    }

    private void a(List<String> list, Map<String, Object> map) throws p390z5.e {
        Object objP;
        Object objP2;
        Object objQ = p390z5.d.q();
        g.a aVar = g.a.STRING;
        p390z5.d.c(objQ, "localeMatcher", g.c(map, "localeMatcher", aVar, p390z5.a.f50641a, "best fit"));
        Object objC = g.c(map, "numberingSystem", aVar, p390z5.d.d(), p390z5.d.d());
        if (!p390z5.d.n(objC) && !b(p390z5.d.h(objC))) {
            throw new p390z5.e("Invalid numbering system !");
        }
        p390z5.d.c(objQ, "nu", objC);
        HashMap<String, Object> mapA = f.a(list, objQ, Collections.singletonList("nu"));
        p390z5.b<?> bVar = (p390z5.b) p390z5.d.g(mapA).get("locale");
        this.f23574t = bVar;
        this.f23575u = bVar.e();
        Object objA = p390z5.d.a(mapA, "nu");
        if (p390z5.d.j(objA)) {
            this.f23570p = true;
            this.f23571q = this.f23569o.c(this.f23574t);
        } else {
            this.f23570p = false;
            this.f23571q = p390z5.d.h(objA);
        }
        h(map);
        if (this.f23555a == c.h.CURRENCY) {
            double dN = j.n(this.f23556b);
            objP = p390z5.d.p(dN);
            objP2 = p390z5.d.p(dN);
        } else {
            objP = p390z5.d.p(0.0d);
            objP2 = this.f23555a == c.h.PERCENT ? p390z5.d.p(0.0d) : p390z5.d.p(3.0d);
        }
        this.f23572r = (c.e) g.d(c.e.class, p390z5.d.h(g.c(map, "notation", aVar, new String[]{"standard", "scientific", "engineering", "compact"}, "standard")));
        g(map, objP, objP2);
        Object objC2 = g.c(map, "compactDisplay", aVar, new String[]{"short", "long"}, "short");
        if (this.f23572r == c.e.COMPACT) {
            this.f23573s = (c.b) g.d(c.b.class, p390z5.d.h(objC2));
        }
        this.f23561g = p390z5.d.e(g.c(map, "useGrouping", g.a.BOOLEAN, p390z5.d.d(), p390z5.d.o(true)));
        this.f23568n = (c.g) g.d(c.g.class, p390z5.d.h(g.c(map, "signDisplay", aVar, new String[]{"auto", "never", "always", "exceptZero"}, "auto")));
    }

    private boolean b(String str) {
        return p390z5.c.e(str, 0, str.length() - 1);
    }

    private boolean c(String str) {
        return Arrays.binarySearch(f23554v, str) >= 0;
    }

    private boolean d(String str) {
        return f(str).matches("^[A-Z][A-Z][A-Z]$");
    }

    private boolean e(String str) {
        if (c(str)) {
            return true;
        }
        int iIndexOf = str.indexOf("-per-");
        return iIndexOf >= 0 && str.indexOf("-per-", iIndexOf + 1) < 0 && c(str.substring(0, iIndexOf)) && c(str.substring(iIndexOf + 5));
    }

    private String f(String str) {
        StringBuilder sb2 = new StringBuilder(str.length());
        for (int i10 = 0; i10 < str.length(); i10++) {
            char cCharAt = str.charAt(i10);
            if (cCharAt < 'a' || cCharAt > 'z') {
                sb2.append(cCharAt);
            } else {
                sb2.append((char) (cCharAt - ' '));
            }
        }
        return sb2.toString();
    }

    private void g(Map<String, Object> map, Object obj, Object obj2) throws p390z5.e {
        Object objB = g.b(map, "minimumIntegerDigits", p390z5.d.p(1.0d), p390z5.d.p(21.0d), p390z5.d.p(1.0d));
        Object objA = p390z5.d.a(map, "minimumFractionDigits");
        Object objA2 = p390z5.d.a(map, "maximumFractionDigits");
        Object objA3 = p390z5.d.a(map, "minimumSignificantDigits");
        Object objA4 = p390z5.d.a(map, "maximumSignificantDigits");
        this.f23562h = (int) Math.floor(p390z5.d.f(objB));
        if (!p390z5.d.n(objA3) || !p390z5.d.n(objA4)) {
            this.f23567m = c.f.SIGNIFICANT_DIGITS;
            Object objA5 = g.a("minimumSignificantDigits", objA3, p390z5.d.p(1.0d), p390z5.d.p(21.0d), p390z5.d.p(1.0d));
            Object objA6 = g.a("maximumSignificantDigits", objA4, objA5, p390z5.d.p(21.0d), p390z5.d.p(21.0d));
            this.f23565k = (int) Math.floor(p390z5.d.f(objA5));
            this.f23566l = (int) Math.floor(p390z5.d.f(objA6));
            return;
        }
        if (p390z5.d.n(objA) && p390z5.d.n(objA2)) {
            c.e eVar = this.f23572r;
            if (eVar == c.e.COMPACT) {
                this.f23567m = c.f.COMPACT_ROUNDING;
                return;
            }
            if (eVar == c.e.ENGINEERING) {
                this.f23567m = c.f.FRACTION_DIGITS;
                this.f23564j = 5;
                return;
            } else {
                this.f23567m = c.f.FRACTION_DIGITS;
                this.f23563i = (int) Math.floor(p390z5.d.f(obj));
                this.f23564j = (int) Math.floor(p390z5.d.f(obj2));
                return;
            }
        }
        this.f23567m = c.f.FRACTION_DIGITS;
        Object objA7 = g.a("minimumFractionDigits", objA, p390z5.d.p(0.0d), p390z5.d.p(20.0d), p390z5.d.d());
        Object objA8 = g.a("maximumFractionDigits", objA2, p390z5.d.p(0.0d), p390z5.d.p(20.0d), p390z5.d.d());
        if (p390z5.d.n(objA7)) {
            objA7 = p390z5.d.p(Math.min(p390z5.d.f(obj), p390z5.d.f(objA8)));
        } else if (p390z5.d.n(objA8)) {
            objA8 = p390z5.d.p(Math.max(p390z5.d.f(obj2), p390z5.d.f(objA7)));
        } else if (p390z5.d.f(objA7) > p390z5.d.f(objA8)) {
            throw new p390z5.e("minimumFractionDigits is greater than maximumFractionDigits");
        }
        this.f23563i = (int) Math.floor(p390z5.d.f(objA7));
        this.f23564j = (int) Math.floor(p390z5.d.f(objA8));
    }

    private void h(Map<String, Object> map) throws p390z5.e {
        g.a aVar = g.a.STRING;
        this.f23555a = (c.h) g.d(c.h.class, p390z5.d.h(g.c(map, "style", aVar, new String[]{"decimal", "percent", "currency", "unit"}, "decimal")));
        Object objC = g.c(map, "currency", aVar, p390z5.d.d(), p390z5.d.d());
        if (p390z5.d.n(objC)) {
            if (this.f23555a == c.h.CURRENCY) {
                throw new p390z5.e("Expected currency style !");
            }
        } else if (!d(p390z5.d.h(objC))) {
            throw new p390z5.e("Malformed currency code !");
        }
        Object objC2 = g.c(map, "currencyDisplay", aVar, new String[]{"symbol", "narrowSymbol", "code", "name"}, "symbol");
        Object objC3 = g.c(map, "currencySign", aVar, new String[]{"accounting", "standard"}, "standard");
        Object objC4 = g.c(map, "unit", aVar, p390z5.d.d(), p390z5.d.d());
        if (p390z5.d.n(objC4)) {
            if (this.f23555a == c.h.UNIT) {
                throw new p390z5.e("Expected unit !");
            }
        } else if (!e(p390z5.d.h(objC4))) {
            throw new p390z5.e("Malformed unit identifier !");
        }
        Object objC5 = g.c(map, "unitDisplay", aVar, new String[]{"long", "short", "narrow"}, "short");
        c.h hVar = this.f23555a;
        if (hVar == c.h.CURRENCY) {
            this.f23556b = f(p390z5.d.h(objC));
            this.f23557c = (c.EnumC0298c) g.d(c.EnumC0298c.class, p390z5.d.h(objC2));
            this.f23558d = (c.d) g.d(c.d.class, p390z5.d.h(objC3));
        } else if (hVar == c.h.UNIT) {
            this.f23559e = p390z5.d.h(objC4);
            this.f23560f = (c.i) g.d(c.i.class, p390z5.d.h(objC5));
        }
    }

    @p042c6.a
    public static List<String> supportedLocalesOf(List<String> list, Map<String, Object> map) {
        String strH = p390z5.d.h(g.c(map, "localeMatcher", g.a.STRING, p390z5.a.f50641a, "best fit"));
        String[] strArr = new String[list.size()];
        return strH.equals("best fit") ? Arrays.asList(e.d((String[]) list.toArray(strArr))) : Arrays.asList(e.h((String[]) list.toArray(strArr)));
    }

    @p042c6.a
    public String format(double d10) {
        return this.f23569o.b(d10);
    }

    @p042c6.a
    public List<Map<String, String>> formatToParts(double d10) {
        ArrayList arrayList = new ArrayList();
        AttributedCharacterIterator attributedCharacterIteratorA = this.f23569o.a(d10);
        StringBuilder sb2 = new StringBuilder();
        for (char cFirst = attributedCharacterIteratorA.first(); cFirst != 65535; cFirst = attributedCharacterIteratorA.next()) {
            sb2.append(cFirst);
            if (attributedCharacterIteratorA.getIndex() + 1 == attributedCharacterIteratorA.getRunLimit()) {
                Iterator<AttributedCharacterIterator.Attribute> it = attributedCharacterIteratorA.getAttributes().keySet().iterator();
                String strH = it.hasNext() ? this.f23569o.h(it.next(), d10) : "literal";
                String string = sb2.toString();
                sb2.setLength(0);
                HashMap map = new HashMap();
                map.put("type", strH);
                map.put("value", string);
                arrayList.add(map);
            }
        }
        return arrayList;
    }

    @p042c6.a
    public Map<String, Object> resolvedOptions() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("locale", this.f23575u.a());
        linkedHashMap.put("numberingSystem", this.f23571q);
        linkedHashMap.put("style", this.f23555a.toString());
        c.h hVar = this.f23555a;
        if (hVar == c.h.CURRENCY) {
            linkedHashMap.put("currency", this.f23556b);
            linkedHashMap.put("currencyDisplay", this.f23557c.toString());
            linkedHashMap.put("currencySign", this.f23558d.toString());
        } else if (hVar == c.h.UNIT) {
            linkedHashMap.put("unit", this.f23559e);
            linkedHashMap.put("unitDisplay", this.f23560f.toString());
        }
        int i10 = this.f23562h;
        if (i10 != -1) {
            linkedHashMap.put("minimumIntegerDigits", Integer.valueOf(i10));
        }
        c.f fVar = this.f23567m;
        if (fVar == c.f.SIGNIFICANT_DIGITS) {
            int i11 = this.f23566l;
            if (i11 != -1) {
                linkedHashMap.put("maximumSignificantDigits", Integer.valueOf(i11));
            }
            int i12 = this.f23565k;
            if (i12 != -1) {
                linkedHashMap.put("minimumSignificantDigits", Integer.valueOf(i12));
            }
        } else if (fVar == c.f.FRACTION_DIGITS) {
            int i13 = this.f23563i;
            if (i13 != -1) {
                linkedHashMap.put("minimumFractionDigits", Integer.valueOf(i13));
            }
            int i14 = this.f23564j;
            if (i14 != -1) {
                linkedHashMap.put("maximumFractionDigits", Integer.valueOf(i14));
            }
        }
        linkedHashMap.put("useGrouping", Boolean.valueOf(this.f23561g));
        linkedHashMap.put("notation", this.f23572r.toString());
        if (this.f23572r == c.e.COMPACT) {
            linkedHashMap.put("compactDisplay", this.f23573s.toString());
        }
        linkedHashMap.put("signDisplay", this.f23568n.toString());
        return linkedHashMap;
    }
}
