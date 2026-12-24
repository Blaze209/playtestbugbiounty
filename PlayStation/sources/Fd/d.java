package Fd;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p277rc.C3181o;

/* JADX INFO: compiled from: MemberScope.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f2559c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static int f2560d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f2561e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f2562f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f2563g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f2564h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f2565i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int f2566j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int f2567k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int f2568l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final int f2569m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final int f2570n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final d f2571o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final d f2572p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final d f2573q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final d f2574r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final d f2575s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final d f2576t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final d f2577u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final d f2578v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final d f2579w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final d f2580x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final List<a.C0037a> f2581y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final List<a.C0037a> f2582z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<c> f2583a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f2584b;

    /* JADX INFO: compiled from: MemberScope.kt */
    public static final class a {

        /* JADX INFO: renamed from: Fd.d$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MemberScope.kt */
        private static final class C0037a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final int f2585a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final String f2586b;

            public C0037a(int i10, String name) {
                kotlin.jvm.internal.l.g(name, "name");
                this.f2585a = i10;
                this.f2586b = name;
            }

            public final int a() {
                return this.f2585a;
            }

            public final String b() {
                return this.f2586b;
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final int j() {
            int i10 = d.f2560d;
            d.f2560d <<= 1;
            return i10;
        }

        public final int b() {
            return d.f2567k;
        }

        public final int c() {
            return d.f2568l;
        }

        public final int d() {
            return d.f2565i;
        }

        public final int e() {
            return d.f2561e;
        }

        public final int f() {
            return d.f2564h;
        }

        public final int g() {
            return d.f2562f;
        }

        public final int h() {
            return d.f2563g;
        }

        public final int i() {
            return d.f2566j;
        }

        private a() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        a.C0037a c0037a;
        a.C0037a c0037a2;
        a aVar = new a(null);
        f2559c = aVar;
        f2560d = 1;
        int iJ = aVar.j();
        f2561e = iJ;
        int iJ2 = aVar.j();
        f2562f = iJ2;
        int iJ3 = aVar.j();
        f2563g = iJ3;
        int iJ4 = aVar.j();
        f2564h = iJ4;
        int iJ5 = aVar.j();
        f2565i = iJ5;
        int iJ6 = aVar.j();
        f2566j = iJ6;
        int iJ7 = aVar.j() - 1;
        f2567k = iJ7;
        int i10 = iJ | iJ2 | iJ3;
        f2568l = i10;
        int i11 = iJ2 | iJ5 | iJ6;
        f2569m = i11;
        int i12 = iJ5 | iJ6;
        f2570n = i12;
        int i13 = 2;
        f2571o = new d(iJ7, 0 == true ? 1 : 0, i13, 0 == true ? 1 : 0);
        f2572p = new d(i12, 0 == true ? 1 : 0, i13, 0 == true ? 1 : 0);
        f2573q = new d(iJ, 0 == true ? 1 : 0, i13, 0 == true ? 1 : 0);
        f2574r = new d(iJ2, 0 == true ? 1 : 0, i13, 0 == true ? 1 : 0);
        f2575s = new d(iJ3, 0 == true ? 1 : 0, i13, 0 == true ? 1 : 0);
        f2576t = new d(i10, 0 == true ? 1 : 0, i13, 0 == true ? 1 : 0);
        f2577u = new d(iJ4, 0 == true ? 1 : 0, i13, 0 == true ? 1 : 0);
        f2578v = new d(iJ5, 0 == true ? 1 : 0, i13, 0 == true ? 1 : 0);
        f2579w = new d(iJ6, 0 == true ? 1 : 0, i13, 0 == true ? 1 : 0);
        f2580x = new d(i11, 0 == true ? 1 : 0, i13, 0 == true ? 1 : 0);
        Field[] fields = d.class.getFields();
        kotlin.jvm.internal.l.f(fields, "getFields(...)");
        ArrayList<Field> arrayList = new ArrayList();
        for (Field field : fields) {
            if (Modifier.isStatic(field.getModifiers())) {
                arrayList.add(field);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Field field2 : arrayList) {
            Object obj = field2.get(null);
            d dVar = obj instanceof d ? (d) obj : null;
            if (dVar != null) {
                int i14 = dVar.f2584b;
                String name = field2.getName();
                kotlin.jvm.internal.l.f(name, "getName(...)");
                c0037a2 = new a.C0037a(i14, name);
            } else {
                c0037a2 = null;
            }
            if (c0037a2 != null) {
                arrayList2.add(c0037a2);
            }
        }
        f2581y = arrayList2;
        Field[] fields2 = d.class.getFields();
        kotlin.jvm.internal.l.f(fields2, "getFields(...)");
        ArrayList arrayList3 = new ArrayList();
        for (Field field3 : fields2) {
            if (Modifier.isStatic(field3.getModifiers())) {
                arrayList3.add(field3);
            }
        }
        ArrayList<Field> arrayList4 = new ArrayList();
        for (Object obj2 : arrayList3) {
            if (kotlin.jvm.internal.l.c(((Field) obj2).getType(), Integer.TYPE)) {
                arrayList4.add(obj2);
            }
        }
        ArrayList arrayList5 = new ArrayList();
        for (Field field4 : arrayList4) {
            Object obj3 = field4.get(null);
            kotlin.jvm.internal.l.e(obj3, "null cannot be cast to non-null type kotlin.Int");
            int iIntValue = ((Integer) obj3).intValue();
            if (iIntValue == ((-iIntValue) & iIntValue)) {
                String name2 = field4.getName();
                kotlin.jvm.internal.l.f(name2, "getName(...)");
                c0037a = new a.C0037a(iIntValue, name2);
            } else {
                c0037a = null;
            }
            if (c0037a != null) {
                arrayList5.add(c0037a);
            }
        }
        f2582z = arrayList5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public d(int i10, List<? extends c> excludes) {
        kotlin.jvm.internal.l.g(excludes, "excludes");
        this.f2583a = excludes;
        Iterator it = excludes.iterator();
        while (it.hasNext()) {
            i10 &= ~((c) it.next()).a();
        }
        this.f2584b = i10;
    }

    public final boolean a(int i10) {
        return (i10 & this.f2584b) != 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!kotlin.jvm.internal.l.c(d.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        kotlin.jvm.internal.l.e(obj, "null cannot be cast to non-null type org.jetbrains.kotlin.resolve.scopes.DescriptorKindFilter");
        d dVar = (d) obj;
        return kotlin.jvm.internal.l.c(this.f2583a, dVar.f2583a) && this.f2584b == dVar.f2584b;
    }

    public int hashCode() {
        return (this.f2583a.hashCode() * 31) + this.f2584b;
    }

    public final List<c> l() {
        return this.f2583a;
    }

    public final int m() {
        return this.f2584b;
    }

    public final d n(int i10) {
        int i11 = i10 & this.f2584b;
        if (i11 == 0) {
            return null;
        }
        return new d(i11, this.f2583a);
    }

    public String toString() {
        Object next;
        Iterator<T> it = f2581y.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((a.C0037a) next).a() != this.f2584b);
        a.C0037a c0037a = (a.C0037a) next;
        String strB = c0037a != null ? c0037a.b() : null;
        if (strB == null) {
            List<a.C0037a> list = f2582z;
            ArrayList arrayList = new ArrayList();
            for (a.C0037a c0037a2 : list) {
                String strB2 = a(c0037a2.a()) ? c0037a2.b() : null;
                if (strB2 != null) {
                    arrayList.add(strB2);
                }
            }
            strB = C3181o.p0(arrayList, " | ", null, null, 0, null, null, 62, null);
        }
        return "DescriptorKindFilter(" + strB + ", " + this.f2583a + ')';
    }

    public /* synthetic */ d(int i10, List list, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, (i11 & 2) != 0 ? C3181o.l() : list);
    }
}
