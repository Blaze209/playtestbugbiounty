package Uc;

import java.lang.annotation.Annotation;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import p277rc.C3181o;

/* JADX INFO: compiled from: JavaToKotlinClassMap.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f9571a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f9572b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f9573c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f9574d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f9575e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final p323ud.b f9576f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final p323ud.c f9577g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final p323ud.b f9578h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final p323ud.b f9579i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final p323ud.b f9580j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final HashMap<p323ud.d, p323ud.b> f9581k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final HashMap<p323ud.d, p323ud.b> f9582l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final HashMap<p323ud.d, p323ud.c> f9583m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final HashMap<p323ud.d, p323ud.c> f9584n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final HashMap<p323ud.b, p323ud.b> f9585o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final HashMap<p323ud.b, p323ud.b> f9586p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final List<a> f9587q;

    /* JADX INFO: compiled from: JavaToKotlinClassMap.kt */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final p323ud.b f9588a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final p323ud.b f9589b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final p323ud.b f9590c;

        public a(p323ud.b javaClass, p323ud.b kotlinReadOnly, p323ud.b kotlinMutable) {
            kotlin.jvm.internal.l.g(javaClass, "javaClass");
            kotlin.jvm.internal.l.g(kotlinReadOnly, "kotlinReadOnly");
            kotlin.jvm.internal.l.g(kotlinMutable, "kotlinMutable");
            this.f9588a = javaClass;
            this.f9589b = kotlinReadOnly;
            this.f9590c = kotlinMutable;
        }

        public final p323ud.b a() {
            return this.f9588a;
        }

        public final p323ud.b b() {
            return this.f9589b;
        }

        public final p323ud.b c() {
            return this.f9590c;
        }

        public final p323ud.b d() {
            return this.f9588a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return kotlin.jvm.internal.l.c(this.f9588a, aVar.f9588a) && kotlin.jvm.internal.l.c(this.f9589b, aVar.f9589b) && kotlin.jvm.internal.l.c(this.f9590c, aVar.f9590c);
        }

        public int hashCode() {
            return (((this.f9588a.hashCode() * 31) + this.f9589b.hashCode()) * 31) + this.f9590c.hashCode();
        }

        public String toString() {
            return "PlatformMutabilityMapping(javaClass=" + this.f9588a + ", kotlinReadOnly=" + this.f9589b + ", kotlinMutable=" + this.f9590c + ')';
        }
    }

    static {
        c cVar = new c();
        f9571a = cVar;
        StringBuilder sb2 = new StringBuilder();
        Tc.f.a aVar = Tc.f.a.f8846e;
        sb2.append(aVar.b());
        sb2.append('.');
        sb2.append(aVar.a());
        f9572b = sb2.toString();
        StringBuilder sb3 = new StringBuilder();
        Tc.f.b bVar = Tc.f.b.f8847e;
        sb3.append(bVar.b());
        sb3.append('.');
        sb3.append(bVar.a());
        f9573c = sb3.toString();
        StringBuilder sb4 = new StringBuilder();
        Tc.f.d dVar = Tc.f.d.f8849e;
        sb4.append(dVar.b());
        sb4.append('.');
        sb4.append(dVar.a());
        f9574d = sb4.toString();
        StringBuilder sb5 = new StringBuilder();
        Tc.f.c cVar2 = Tc.f.c.f8848e;
        sb5.append(cVar2.b());
        sb5.append('.');
        sb5.append(cVar2.a());
        f9575e = sb5.toString();
        ud.b.a aVar2 = p323ud.b.f47541d;
        p323ud.b bVarC = aVar2.c(new p323ud.c("kotlin.jvm.functions.FunctionN"));
        f9576f = bVarC;
        f9577g = bVarC.a();
        p323ud.i iVar = p323ud.i.f47617a;
        f9578h = iVar.k();
        f9579i = iVar.j();
        f9580j = cVar.g(Class.class);
        f9581k = new HashMap<>();
        f9582l = new HashMap<>();
        f9583m = new HashMap<>();
        f9584n = new HashMap<>();
        f9585o = new HashMap<>();
        f9586p = new HashMap<>();
        p323ud.b bVarC2 = aVar2.c(Sc.p.a.f8354W);
        a aVar3 = new a(cVar.g(Iterable.class), bVarC2, new p323ud.b(bVarC2.f(), p323ud.e.g(Sc.p.a.f8367e0, bVarC2.f()), false));
        p323ud.b bVarC3 = aVar2.c(Sc.p.a.f8353V);
        a aVar4 = new a(cVar.g(Iterator.class), bVarC3, new p323ud.b(bVarC3.f(), p323ud.e.g(Sc.p.a.f8365d0, bVarC3.f()), false));
        p323ud.b bVarC4 = aVar2.c(Sc.p.a.f8355X);
        a aVar5 = new a(cVar.g(Collection.class), bVarC4, new p323ud.b(bVarC4.f(), p323ud.e.g(Sc.p.a.f8369f0, bVarC4.f()), false));
        p323ud.b bVarC5 = aVar2.c(Sc.p.a.f8356Y);
        a aVar6 = new a(cVar.g(List.class), bVarC5, new p323ud.b(bVarC5.f(), p323ud.e.g(Sc.p.a.f8371g0, bVarC5.f()), false));
        p323ud.b bVarC6 = aVar2.c(Sc.p.a.f8359a0);
        a aVar7 = new a(cVar.g(Set.class), bVarC6, new p323ud.b(bVarC6.f(), p323ud.e.g(Sc.p.a.f8375i0, bVarC6.f()), false));
        p323ud.b bVarC7 = aVar2.c(Sc.p.a.f8357Z);
        a aVar8 = new a(cVar.g(ListIterator.class), bVarC7, new p323ud.b(bVarC7.f(), p323ud.e.g(Sc.p.a.f8373h0, bVarC7.f()), false));
        p323ud.c cVar3 = Sc.p.a.f8361b0;
        p323ud.b bVarC8 = aVar2.c(cVar3);
        a aVar9 = new a(cVar.g(Map.class), bVarC8, new p323ud.b(bVarC8.f(), p323ud.e.g(Sc.p.a.f8377j0, bVarC8.f()), false));
        p323ud.b bVarC9 = aVar2.c(cVar3);
        p323ud.f fVarG = Sc.p.a.f8363c0.g();
        kotlin.jvm.internal.l.f(fVarG, "shortName(...)");
        p323ud.b bVarD = bVarC9.d(fVarG);
        List<a> listO = C3181o.o(aVar3, aVar4, aVar5, aVar6, aVar7, aVar8, aVar9, new a(cVar.g(Map.Entry.class), bVarD, new p323ud.b(bVarD.f(), p323ud.e.g(Sc.p.a.f8379k0, bVarD.f()), false)));
        f9587q = listO;
        cVar.f(Object.class, Sc.p.a.f8360b);
        cVar.f(String.class, Sc.p.a.f8372h);
        cVar.f(CharSequence.class, Sc.p.a.f8370g);
        cVar.e(Throwable.class, Sc.p.a.f8398u);
        cVar.f(Cloneable.class, Sc.p.a.f8364d);
        cVar.f(Number.class, Sc.p.a.f8392r);
        cVar.e(Comparable.class, Sc.p.a.f8400v);
        cVar.f(Enum.class, Sc.p.a.f8394s);
        cVar.e(Annotation.class, Sc.p.a.f8329G);
        Iterator<a> it = listO.iterator();
        while (it.hasNext()) {
            f9571a.d(it.next());
        }
        for (Dd.e eVar : Dd.e.values()) {
            c cVar4 = f9571a;
            ud.b.a aVar10 = p323ud.b.f47541d;
            p323ud.c cVarK = eVar.k();
            kotlin.jvm.internal.l.f(cVarK, "getWrapperFqName(...)");
            p323ud.b bVarC10 = aVar10.c(cVarK);
            Sc.m mVarJ = eVar.j();
            kotlin.jvm.internal.l.f(mVarJ, "getPrimitiveType(...)");
            cVar4.a(bVarC10, aVar10.c(Sc.p.c(mVarJ)));
        }
        for (p323ud.b bVar2 : Sc.d.f8231a.a()) {
            f9571a.a(p323ud.b.f47541d.c(new p323ud.c("kotlin.jvm.internal." + bVar2.h().d() + "CompanionObject")), bVar2.d(p323ud.h.f47564d));
        }
        for (int i10 = 0; i10 < 23; i10++) {
            c cVar5 = f9571a;
            cVar5.a(p323ud.b.f47541d.c(new p323ud.c("kotlin.jvm.functions.Function" + i10)), Sc.p.a(i10));
            cVar5.c(new p323ud.c(f9573c + i10), f9578h);
        }
        for (int i11 = 0; i11 < 22; i11++) {
            Tc.f.c cVar6 = Tc.f.c.f8848e;
            f9571a.c(new p323ud.c((cVar6.b() + '.' + cVar6.a()) + i11), f9578h);
        }
        c cVar7 = f9571a;
        p323ud.c cVarL = Sc.p.a.f8362c.l();
        kotlin.jvm.internal.l.f(cVarL, "toSafe(...)");
        cVar7.c(cVarL, cVar7.g(Void.class));
    }

    private c() {
    }

    private final void a(p323ud.b bVar, p323ud.b bVar2) {
        b(bVar, bVar2);
        c(bVar2.a(), bVar);
    }

    private final void b(p323ud.b bVar, p323ud.b bVar2) {
        f9581k.put(bVar.a().j(), bVar2);
    }

    private final void c(p323ud.c cVar, p323ud.b bVar) {
        f9582l.put(cVar.j(), bVar);
    }

    private final void d(a aVar) {
        p323ud.b bVarA = aVar.a();
        p323ud.b bVarB = aVar.b();
        p323ud.b bVarC = aVar.c();
        a(bVarA, bVarB);
        c(bVarC.a(), bVarA);
        f9585o.put(bVarC, bVarB);
        f9586p.put(bVarB, bVarC);
        p323ud.c cVarA = bVarB.a();
        p323ud.c cVarA2 = bVarC.a();
        f9583m.put(bVarC.a().j(), cVarA);
        f9584n.put(cVarA.j(), cVarA2);
    }

    private final void e(Class<?> cls, p323ud.c cVar) {
        a(g(cls), p323ud.b.f47541d.c(cVar));
    }

    private final void f(Class<?> cls, p323ud.d dVar) {
        p323ud.c cVarL = dVar.l();
        kotlin.jvm.internal.l.f(cVarL, "toSafe(...)");
        e(cls, cVarL);
    }

    private final p323ud.b g(Class<?> cls) {
        if (!cls.isPrimitive()) {
            cls.isArray();
        }
        Class<?> declaringClass = cls.getDeclaringClass();
        if (declaringClass == null) {
            return p323ud.b.f47541d.c(new p323ud.c(cls.getCanonicalName()));
        }
        p323ud.b bVarG = g(declaringClass);
        p323ud.f fVarJ = p323ud.f.j(cls.getSimpleName());
        kotlin.jvm.internal.l.f(fVarJ, "identifier(...)");
        return bVarG.d(fVarJ);
    }

    private final boolean j(p323ud.d dVar, String str) {
        Integer numJ;
        String strB = dVar.b();
        kotlin.jvm.internal.l.f(strB, "asString(...)");
        if (!Zd.l.H(strB, str, false, 2, null)) {
            return false;
        }
        String strSubstring = strB.substring(str.length());
        kotlin.jvm.internal.l.f(strSubstring, "substring(...)");
        return (Zd.l.H0(strSubstring, '0', false, 2, null) || (numJ = Zd.l.j(strSubstring)) == null || numJ.intValue() < 23) ? false : true;
    }

    public final p323ud.c h() {
        return f9577g;
    }

    public final List<a> i() {
        return f9587q;
    }

    public final boolean k(p323ud.d dVar) {
        return f9583m.containsKey(dVar);
    }

    public final boolean l(p323ud.d dVar) {
        return f9584n.containsKey(dVar);
    }

    public final p323ud.b m(p323ud.c fqName) {
        kotlin.jvm.internal.l.g(fqName, "fqName");
        return f9581k.get(fqName.j());
    }

    public final p323ud.b n(p323ud.d kotlinFqName) {
        kotlin.jvm.internal.l.g(kotlinFqName, "kotlinFqName");
        if (j(kotlinFqName, f9572b)) {
            return f9576f;
        }
        if (j(kotlinFqName, f9574d)) {
            return f9576f;
        }
        if (j(kotlinFqName, f9573c)) {
            return f9578h;
        }
        return j(kotlinFqName, f9575e) ? f9578h : f9582l.get(kotlinFqName);
    }

    public final p323ud.c o(p323ud.d dVar) {
        return f9583m.get(dVar);
    }

    public final p323ud.c p(p323ud.d dVar) {
        return f9584n.get(dVar);
    }
}
