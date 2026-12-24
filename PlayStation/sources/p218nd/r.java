package p218nd;

import Dd.d;
import Id.C0772y;
import Kd.InterfaceC0818s;
import Vc.j0;
import p248pd.l;
import p278rd.c;
import p293sd.a;
import p308td.e;
import p323ud.b;
import p323ud.f;
import p353wd.i;

/* JADX INFO: compiled from: JvmPackagePartSource.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class r implements InterfaceC0818s {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d f41008b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d f41009c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final C0772y<e> f41010d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f41011e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Kd.r f41012f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final x f41013g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f41014h;

    public r(d className, d dVar, l packageProto, c nameResolver, C0772y<e> c0772y, boolean z10, Kd.r abiStability, x xVar) {
        String string;
        kotlin.jvm.internal.l.g(className, "className");
        kotlin.jvm.internal.l.g(packageProto, "packageProto");
        kotlin.jvm.internal.l.g(nameResolver, "nameResolver");
        kotlin.jvm.internal.l.g(abiStability, "abiStability");
        this.f41008b = className;
        this.f41009c = dVar;
        this.f41010d = c0772y;
        this.f41011e = z10;
        this.f41012f = abiStability;
        this.f41013g = xVar;
        i.f<l, Integer> packageModuleName = a.f46296m;
        kotlin.jvm.internal.l.f(packageModuleName, "packageModuleName");
        Integer num = (Integer) p278rd.e.a(packageProto, packageModuleName);
        this.f41014h = (num == null || (string = nameResolver.getString(num.intValue())) == null) ? "main" : string;
    }

    @Override // Vc.i0
    public j0 a() {
        j0 NO_SOURCE_FILE = j0.f10126a;
        kotlin.jvm.internal.l.f(NO_SOURCE_FILE, "NO_SOURCE_FILE");
        return NO_SOURCE_FILE;
    }

    @Override // Kd.InterfaceC0818s
    public String c() {
        return "Class '" + d().a().b() + '\'';
    }

    public final b d() {
        p323ud.c cVarG = e().g();
        kotlin.jvm.internal.l.f(cVarG, "getPackageFqName(...)");
        return new b(cVarG, h());
    }

    public d e() {
        return this.f41008b;
    }

    public d f() {
        return this.f41009c;
    }

    public final x g() {
        return this.f41013g;
    }

    public final f h() {
        String strF = e().f();
        kotlin.jvm.internal.l.f(strF, "getInternalName(...)");
        f fVarJ = f.j(Zd.l.Q0(strF, '/', null, 2, null));
        kotlin.jvm.internal.l.f(fVarJ, "identifier(...)");
        return fVarJ;
    }

    public String toString() {
        return r.class.getSimpleName() + ": " + e();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public r(x kotlinClass, l packageProto, c nameResolver, C0772y<e> c0772y, boolean z10, Kd.r abiStability) {
        kotlin.jvm.internal.l.g(kotlinClass, "kotlinClass");
        kotlin.jvm.internal.l.g(packageProto, "packageProto");
        kotlin.jvm.internal.l.g(nameResolver, "nameResolver");
        kotlin.jvm.internal.l.g(abiStability, "abiStability");
        d dVarB = d.b(kotlinClass.f());
        kotlin.jvm.internal.l.f(dVarB, "byClassId(...)");
        String strE = kotlinClass.a().e();
        d dVarD = null;
        if (strE != null && strE.length() > 0) {
            dVarD = d.d(strE);
        }
        this(dVarB, dVarD, packageProto, nameResolver, c0772y, z10, abiStability, kotlinClass);
    }
}
