package p081ed;

import java.util.List;
import java.util.Map;
import p203md.C2997l;
import p203md.EnumC2996k;
import p262qc.t;
import p277rc.C3181o;
import p277rc.I;
import p323ud.c;

/* JADX INFO: compiled from: JavaDefaultQualifiers.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final List<EnumC2139c> f32265a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final List<EnumC2139c> f32266b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Map<c, w> f32267c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Map<c, w> f32268d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Map<c, w> f32269e;

    static {
        EnumC2139c enumC2139c = EnumC2139c.FIELD;
        EnumC2139c enumC2139c2 = EnumC2139c.METHOD_RETURN_TYPE;
        EnumC2139c enumC2139c3 = EnumC2139c.VALUE_PARAMETER;
        List<EnumC2139c> listO = C3181o.o(enumC2139c, enumC2139c2, enumC2139c3, EnumC2139c.TYPE_PARAMETER_BOUNDS, EnumC2139c.TYPE_USE);
        f32265a = listO;
        List<EnumC2139c> listE = C3181o.e(enumC2139c3);
        f32266b = listE;
        c cVarK = J.k();
        EnumC2996k enumC2996k = EnumC2996k.NOT_NULL;
        Map<c, w> mapL = I.l(t.a(cVarK, new w(new C2997l(enumC2996k, false, 2, null), listO, false)), t.a(J.i(), new w(new C2997l(enumC2996k, false, 2, null), listO, false)), t.a(J.j(), new w(new C2997l(EnumC2996k.FORCE_FLEXIBILITY, false, 2, null), listO, false, 4, null)));
        f32267c = mapL;
        Map<c, w> mapL2 = I.l(t.a(J.d(), new w(new C2997l(enumC2996k, false, 2, null), listE, false, 4, null)), t.a(J.e(), new w(new C2997l(EnumC2996k.NULLABLE, false, 2, null), listE, false, 4, null)));
        f32268d = mapL2;
        f32269e = I.o(mapL, mapL2);
    }

    public static final Map<c, w> a() {
        return f32269e;
    }

    public static final Map<c, w> b() {
        return f32267c;
    }
}
