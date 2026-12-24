package p081ed;

import kotlin.jvm.internal.l;
import p262qc.C3143f;
import p262qc.n;
import p262qc.t;
import p277rc.I;
import p323ud.c;

/* JADX INFO: compiled from: JavaNullabilityAnnotationSettings.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final c f32096a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final c f32097b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final c f32098c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final c f32099d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f32100e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final c[] f32101f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final K<C> f32102g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final C f32103h;

    static {
        c cVar = new c("org.jspecify.nullness");
        f32096a = cVar;
        c cVar2 = new c("org.jspecify.annotations");
        f32097b = cVar2;
        c cVar3 = new c("io.reactivex.rxjava3.annotations");
        f32098c = cVar3;
        c cVar4 = new c("org.checkerframework.checker.nullness.compatqual");
        f32099d = cVar4;
        String strB = cVar3.b();
        l.f(strB, "asString(...)");
        f32100e = strB;
        f32101f = new c[]{new c(strB + ".Nullable"), new c(strB + ".NonNull")};
        c cVar5 = new c("org.jetbrains.annotations");
        C.a aVar = C.f32104d;
        n nVarA = t.a(cVar5, aVar.a());
        n nVarA2 = t.a(new c("androidx.annotation"), aVar.a());
        n nVarA3 = t.a(new c("android.support.annotation"), aVar.a());
        n nVarA4 = t.a(new c("android.annotation"), aVar.a());
        n nVarA5 = t.a(new c("com.android.annotations"), aVar.a());
        n nVarA6 = t.a(new c("org.eclipse.jdt.annotation"), aVar.a());
        n nVarA7 = t.a(new c("org.checkerframework.checker.nullness.qual"), aVar.a());
        n nVarA8 = t.a(cVar4, aVar.a());
        n nVarA9 = t.a(new c("javax.annotation"), aVar.a());
        n nVarA10 = t.a(new c("edu.umd.cs.findbugs.annotations"), aVar.a());
        n nVarA11 = t.a(new c("io.reactivex.annotations"), aVar.a());
        c cVar6 = new c("androidx.annotation.RecentlyNullable");
        O o10 = O.WARN;
        n nVarA12 = t.a(cVar6, new C(o10, null, null, 4, null));
        n nVarA13 = t.a(new c("androidx.annotation.RecentlyNonNull"), new C(o10, null, null, 4, null));
        n nVarA14 = t.a(new c("lombok"), aVar.a());
        C3143f c3143f = new C3143f(2, 1);
        O o11 = O.STRICT;
        f32102g = new M(I.l(nVarA, nVarA2, nVarA3, nVarA4, nVarA5, nVarA6, nVarA7, nVarA8, nVarA9, nVarA10, nVarA11, nVarA12, nVarA13, nVarA14, t.a(cVar, new C(o10, c3143f, o11)), t.a(cVar2, new C(o10, new C3143f(2, 1), o11)), t.a(cVar3, new C(o10, new C3143f(1, 8), o11))));
        f32103h = new C(o10, null, null, 4, null);
    }

    public static final G a(C3143f configuredKotlinVersion) {
        l.g(configuredKotlinVersion, "configuredKotlinVersion");
        C c10 = f32103h;
        O oC = (c10.d() == null || c10.d().compareTo(configuredKotlinVersion) > 0) ? c10.c() : c10.b();
        return new G(oC, c(oC), null, 4, null);
    }

    public static /* synthetic */ G b(C3143f c3143f, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            c3143f = C3143f.f45255y;
        }
        return a(c3143f);
    }

    public static final O c(O globalReportLevel) {
        l.g(globalReportLevel, "globalReportLevel");
        if (globalReportLevel == O.WARN) {
            return null;
        }
        return globalReportLevel;
    }

    public static final O d(c annotationFqName) {
        l.g(annotationFqName, "annotationFqName");
        return h(annotationFqName, K.f32175a.a(), null, 4, null);
    }

    public static final c e() {
        return f32097b;
    }

    public static final c[] f() {
        return f32101f;
    }

    public static final O g(c annotation, K<? extends O> configuredReportLevels, C3143f configuredKotlinVersion) {
        l.g(annotation, "annotation");
        l.g(configuredReportLevels, "configuredReportLevels");
        l.g(configuredKotlinVersion, "configuredKotlinVersion");
        O oA = configuredReportLevels.a(annotation);
        if (oA != null) {
            return oA;
        }
        C cA = f32102g.a(annotation);
        if (cA == null) {
            return O.IGNORE;
        }
        return (cA.d() == null || cA.d().compareTo(configuredKotlinVersion) > 0) ? cA.c() : cA.b();
    }

    public static /* synthetic */ O h(c cVar, K k10, C3143f c3143f, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            c3143f = new C3143f(1, 7, 20);
        }
        return g(cVar, k10, c3143f);
    }
}
