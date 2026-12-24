package p081ed;

import Dd.e;
import Lc.g;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.l;
import p218nd.F;
import p262qc.n;
import p262qc.t;
import p277rc.C3181o;
import p277rc.I;
import p277rc.Q;
import p323ud.f;

/* JADX INFO: compiled from: SpecialGenericSignatures.kt */
/* JADX INFO: loaded from: classes3.dex */
public class U {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f32192a = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final List<a.C0392a> f32193b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final List<String> f32194c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final List<String> f32195d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Map<a.C0392a, c> f32196e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Map<String, c> f32197f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Set<f> f32198g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Set<String> f32199h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final a.C0392a f32200i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final Map<a.C0392a, f> f32201j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final Map<String, f> f32202k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final Set<String> f32203l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final Set<f> f32204m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final Map<f, f> f32205n;

    /* JADX INFO: compiled from: SpecialGenericSignatures.kt */
    public static final class a {

        /* JADX INFO: renamed from: ed.U$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: SpecialGenericSignatures.kt */
        public static final class C0392a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final String f32206a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final f f32207b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private final String f32208c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private final String f32209d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private final String f32210e;

            public C0392a(String classInternalName, f name, String parameters, String returnType) {
                l.g(classInternalName, "classInternalName");
                l.g(name, "name");
                l.g(parameters, "parameters");
                l.g(returnType, "returnType");
                this.f32206a = classInternalName;
                this.f32207b = name;
                this.f32208c = parameters;
                this.f32209d = returnType;
                this.f32210e = F.f40920a.l(classInternalName, name + '(' + parameters + ')' + returnType);
            }

            public static /* synthetic */ C0392a b(C0392a c0392a, String str, f fVar, String str2, String str3, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    str = c0392a.f32206a;
                }
                if ((i10 & 2) != 0) {
                    fVar = c0392a.f32207b;
                }
                if ((i10 & 4) != 0) {
                    str2 = c0392a.f32208c;
                }
                if ((i10 & 8) != 0) {
                    str3 = c0392a.f32209d;
                }
                return c0392a.a(str, fVar, str2, str3);
            }

            public final C0392a a(String classInternalName, f name, String parameters, String returnType) {
                l.g(classInternalName, "classInternalName");
                l.g(name, "name");
                l.g(parameters, "parameters");
                l.g(returnType, "returnType");
                return new C0392a(classInternalName, name, parameters, returnType);
            }

            public final f c() {
                return this.f32207b;
            }

            public final String d() {
                return this.f32210e;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C0392a)) {
                    return false;
                }
                C0392a c0392a = (C0392a) obj;
                return l.c(this.f32206a, c0392a.f32206a) && l.c(this.f32207b, c0392a.f32207b) && l.c(this.f32208c, c0392a.f32208c) && l.c(this.f32209d, c0392a.f32209d);
            }

            public int hashCode() {
                return (((((this.f32206a.hashCode() * 31) + this.f32207b.hashCode()) * 31) + this.f32208c.hashCode()) * 31) + this.f32209d.hashCode();
            }

            public String toString() {
                return "NameAndSignature(classInternalName=" + this.f32206a + ", name=" + this.f32207b + ", parameters=" + this.f32208c + ", returnType=" + this.f32209d + ')';
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final C0392a m(String str, String str2, String str3, String str4) {
            f fVarJ = f.j(str2);
            l.f(fVarJ, "identifier(...)");
            return new C0392a(str, fVarJ, str3, str4);
        }

        public final f b(f name) {
            l.g(name, "name");
            return f().get(name);
        }

        public final List<String> c() {
            return U.f32194c;
        }

        public final Set<f> d() {
            return U.f32198g;
        }

        public final Set<String> e() {
            return U.f32199h;
        }

        public final Map<f, f> f() {
            return U.f32205n;
        }

        public final Set<f> g() {
            return U.f32204m;
        }

        public final C0392a h() {
            return U.f32200i;
        }

        public final Map<String, c> i() {
            return U.f32197f;
        }

        public final Map<String, f> j() {
            return U.f32202k;
        }

        public final boolean k(f fVar) {
            l.g(fVar, "<this>");
            return g().contains(fVar);
        }

        public final b l(String builtinSignature) {
            l.g(builtinSignature, "builtinSignature");
            if (c().contains(builtinSignature)) {
                return b.ONE_COLLECTION_PARAMETER;
            }
            return ((c) I.i(i(), builtinSignature)) == c.f32218u ? b.OBJECT_PARAMETER_GENERIC : b.OBJECT_PARAMETER_NON_GENERIC;
        }

        private a() {
        }
    }

    /* JADX INFO: compiled from: SpecialGenericSignatures.kt */
    public enum b {
        ONE_COLLECTION_PARAMETER("Ljava/util/Collection<+Ljava/lang/Object;>;", false),
        OBJECT_PARAMETER_NON_GENERIC(null, true),
        OBJECT_PARAMETER_GENERIC("Ljava/lang/Object;", true);


        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private static final /* synthetic */ EnumEntries f32215z = p382yc.a.a(b());

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final String f32216q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private final boolean f32217u;

        b(String str, boolean z10) {
            this.f32216q = str;
            this.f32217u = z10;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: SpecialGenericSignatures.kt */
    public static final class c {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public static final c f32218u = new c("NULL", 0, null);

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public static final c f32219v = new c("INDEX", 1, -1);

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public static final c f32220w = new c("FALSE", 2, Boolean.FALSE);

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public static final c f32221x = new a("MAP_GET_OR_DEFAULT", 3);

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private static final /* synthetic */ c[] f32222y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private static final /* synthetic */ EnumEntries f32223z;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final Object f32224q;

        /* JADX INFO: compiled from: SpecialGenericSignatures.kt */
        static final class a extends c {
            /* JADX WARN: Illegal instructions before constructor call */
            a(String str, int i10) {
                DefaultConstructorMarker defaultConstructorMarker = null;
                super(str, i10, defaultConstructorMarker, defaultConstructorMarker);
            }
        }

        static {
            c[] cVarArrB = b();
            f32222y = cVarArrB;
            f32223z = p382yc.a.a(cVarArrB);
        }

        public /* synthetic */ c(String str, int i10, Object obj, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, i10, obj);
        }

        private static final /* synthetic */ c[] b() {
            return new c[]{f32218u, f32219v, f32220w, f32221x};
        }

        public static c valueOf(String str) {
            return (c) Enum.valueOf(c.class, str);
        }

        public static c[] values() {
            return (c[]) f32222y.clone();
        }

        private c(String str, int i10, Object obj) {
            super(str, i10);
            this.f32224q = obj;
        }
    }

    static {
        Set<String> setH = Q.h("containsAll", "removeAll", "retainAll");
        ArrayList arrayList = new ArrayList(C3181o.w(setH, 10));
        for (String str : setH) {
            a aVar = f32192a;
            String strF = e.BOOLEAN.f();
            l.f(strF, "getDesc(...)");
            arrayList.add(aVar.m("java/util/Collection", str, "Ljava/util/Collection;", strF));
        }
        f32193b = arrayList;
        ArrayList arrayList2 = new ArrayList(C3181o.w(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((a.C0392a) it.next()).d());
        }
        f32194c = arrayList2;
        List<a.C0392a> list = f32193b;
        ArrayList arrayList3 = new ArrayList(C3181o.w(list, 10));
        Iterator<T> it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList3.add(((a.C0392a) it2.next()).c().d());
        }
        f32195d = arrayList3;
        F f10 = F.f40920a;
        a aVar2 = f32192a;
        String strI = f10.i("Collection");
        e eVar = e.BOOLEAN;
        String strF2 = eVar.f();
        l.f(strF2, "getDesc(...)");
        a.C0392a c0392aM = aVar2.m(strI, "contains", "Ljava/lang/Object;", strF2);
        c cVar = c.f32220w;
        n nVarA = t.a(c0392aM, cVar);
        String strI2 = f10.i("Collection");
        String strF3 = eVar.f();
        l.f(strF3, "getDesc(...)");
        n nVarA2 = t.a(aVar2.m(strI2, "remove", "Ljava/lang/Object;", strF3), cVar);
        String strI3 = f10.i("Map");
        String strF4 = eVar.f();
        l.f(strF4, "getDesc(...)");
        n nVarA3 = t.a(aVar2.m(strI3, "containsKey", "Ljava/lang/Object;", strF4), cVar);
        String strI4 = f10.i("Map");
        String strF5 = eVar.f();
        l.f(strF5, "getDesc(...)");
        n nVarA4 = t.a(aVar2.m(strI4, "containsValue", "Ljava/lang/Object;", strF5), cVar);
        String strI5 = f10.i("Map");
        String strF6 = eVar.f();
        l.f(strF6, "getDesc(...)");
        n nVarA5 = t.a(aVar2.m(strI5, "remove", "Ljava/lang/Object;Ljava/lang/Object;", strF6), cVar);
        n nVarA6 = t.a(aVar2.m(f10.i("Map"), "getOrDefault", "Ljava/lang/Object;Ljava/lang/Object;", "Ljava/lang/Object;"), c.f32221x);
        a.C0392a c0392aM2 = aVar2.m(f10.i("Map"), "get", "Ljava/lang/Object;", "Ljava/lang/Object;");
        c cVar2 = c.f32218u;
        n nVarA7 = t.a(c0392aM2, cVar2);
        n nVarA8 = t.a(aVar2.m(f10.i("Map"), "remove", "Ljava/lang/Object;", "Ljava/lang/Object;"), cVar2);
        String strI6 = f10.i("List");
        e eVar2 = e.INT;
        String strF7 = eVar2.f();
        l.f(strF7, "getDesc(...)");
        a.C0392a c0392aM3 = aVar2.m(strI6, "indexOf", "Ljava/lang/Object;", strF7);
        c cVar3 = c.f32219v;
        n nVarA9 = t.a(c0392aM3, cVar3);
        String strI7 = f10.i("List");
        String strF8 = eVar2.f();
        l.f(strF8, "getDesc(...)");
        Map<a.C0392a, c> mapL = I.l(nVarA, nVarA2, nVarA3, nVarA4, nVarA5, nVarA6, nVarA7, nVarA8, nVarA9, t.a(aVar2.m(strI7, "lastIndexOf", "Ljava/lang/Object;", strF8), cVar3));
        f32196e = mapL;
        LinkedHashMap linkedHashMap = new LinkedHashMap(I.d(mapL.size()));
        Iterator<T> it3 = mapL.entrySet().iterator();
        while (it3.hasNext()) {
            Map.Entry entry = (Map.Entry) it3.next();
            linkedHashMap.put(((a.C0392a) entry.getKey()).d(), entry.getValue());
        }
        f32197f = linkedHashMap;
        Set setK = Q.k(f32196e.keySet(), f32193b);
        ArrayList arrayList4 = new ArrayList(C3181o.w(setK, 10));
        Iterator it4 = setK.iterator();
        while (it4.hasNext()) {
            arrayList4.add(((a.C0392a) it4.next()).c());
        }
        f32198g = C3181o.T0(arrayList4);
        ArrayList arrayList5 = new ArrayList(C3181o.w(setK, 10));
        Iterator it5 = setK.iterator();
        while (it5.hasNext()) {
            arrayList5.add(((a.C0392a) it5.next()).d());
        }
        f32199h = C3181o.T0(arrayList5);
        a aVar3 = f32192a;
        e eVar3 = e.INT;
        String strF9 = eVar3.f();
        l.f(strF9, "getDesc(...)");
        a.C0392a c0392aM4 = aVar3.m("java/util/List", "removeAt", strF9, "Ljava/lang/Object;");
        f32200i = c0392aM4;
        F f11 = F.f40920a;
        String strH = f11.h("Number");
        String strF10 = e.BYTE.f();
        l.f(strF10, "getDesc(...)");
        n nVarA10 = t.a(aVar3.m(strH, "toByte", "", strF10), f.j("byteValue"));
        String strH2 = f11.h("Number");
        String strF11 = e.SHORT.f();
        l.f(strF11, "getDesc(...)");
        n nVarA11 = t.a(aVar3.m(strH2, "toShort", "", strF11), f.j("shortValue"));
        String strH3 = f11.h("Number");
        String strF12 = eVar3.f();
        l.f(strF12, "getDesc(...)");
        n nVarA12 = t.a(aVar3.m(strH3, "toInt", "", strF12), f.j("intValue"));
        String strH4 = f11.h("Number");
        String strF13 = e.LONG.f();
        l.f(strF13, "getDesc(...)");
        n nVarA13 = t.a(aVar3.m(strH4, "toLong", "", strF13), f.j("longValue"));
        String strH5 = f11.h("Number");
        String strF14 = e.FLOAT.f();
        l.f(strF14, "getDesc(...)");
        n nVarA14 = t.a(aVar3.m(strH5, "toFloat", "", strF14), f.j("floatValue"));
        String strH6 = f11.h("Number");
        String strF15 = e.DOUBLE.f();
        l.f(strF15, "getDesc(...)");
        n nVarA15 = t.a(aVar3.m(strH6, "toDouble", "", strF15), f.j("doubleValue"));
        n nVarA16 = t.a(c0392aM4, f.j("remove"));
        String strH7 = f11.h("CharSequence");
        String strF16 = eVar3.f();
        l.f(strF16, "getDesc(...)");
        String strF17 = e.CHAR.f();
        l.f(strF17, "getDesc(...)");
        Map<a.C0392a, f> mapL2 = I.l(nVarA10, nVarA11, nVarA12, nVarA13, nVarA14, nVarA15, nVarA16, t.a(aVar3.m(strH7, "get", strF16, strF17), f.j("charAt")));
        f32201j = mapL2;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(I.d(mapL2.size()));
        Iterator<T> it6 = mapL2.entrySet().iterator();
        while (it6.hasNext()) {
            Map.Entry entry2 = (Map.Entry) it6.next();
            linkedHashMap2.put(((a.C0392a) entry2.getKey()).d(), entry2.getValue());
        }
        f32202k = linkedHashMap2;
        Map<a.C0392a, f> map = f32201j;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Map.Entry<a.C0392a, f> entry3 : map.entrySet()) {
            linkedHashSet.add(a.C0392a.b(entry3.getKey(), null, entry3.getValue(), null, null, 13, null).d());
        }
        f32203l = linkedHashSet;
        Set<a.C0392a> setKeySet = f32201j.keySet();
        HashSet hashSet = new HashSet();
        Iterator<T> it7 = setKeySet.iterator();
        while (it7.hasNext()) {
            hashSet.add(((a.C0392a) it7.next()).c());
        }
        f32204m = hashSet;
        Set<Map.Entry<a.C0392a, f>> setEntrySet = f32201j.entrySet();
        ArrayList<n> arrayList6 = new ArrayList(C3181o.w(setEntrySet, 10));
        Iterator<T> it8 = setEntrySet.iterator();
        while (it8.hasNext()) {
            Map.Entry entry4 = (Map.Entry) it8.next();
            arrayList6.add(new n(((a.C0392a) entry4.getKey()).c(), entry4.getValue()));
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap(g.d(I.d(C3181o.w(arrayList6, 10)), 16));
        for (n nVar : arrayList6) {
            linkedHashMap3.put((f) nVar.d(), (f) nVar.c());
        }
        f32205n = linkedHashMap3;
    }
}
