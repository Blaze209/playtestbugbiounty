package p092f8;

import p093f9.c;
import p093f9.d;
import p093f9.e;

/* JADX INFO: compiled from: com.google.mlkit:language-id-common@@16.1.0 */
/* JADX INFO: loaded from: classes2.dex */
final class F1 implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final F1 f32611a = new F1();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final c f32612b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final c f32613c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final c f32614d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final c f32615e;

    static {
        c.b bVarA = c.a("inferenceCommonLogEvent");
        C2233j c2233j = new C2233j();
        c2233j.a(1);
        f32612b = bVarA.b(c2233j.b()).a();
        c.b bVarA2 = c.a("options");
        C2233j c2233j2 = new C2233j();
        c2233j2.a(2);
        f32613c = bVarA2.b(c2233j2.b()).a();
        c.b bVarA3 = c.a("identifyLanguageResult");
        C2233j c2233j3 = new C2233j();
        c2233j3.a(3);
        f32614d = bVarA3.b(c2233j3.b()).a();
        c.b bVarA4 = c.a("identifyPossibleLanguagesResult");
        C2233j c2233j4 = new C2233j();
        c2233j4.a(4);
        f32615e = bVarA4.b(c2233j4.b()).a();
    }

    private F1() {
    }

    @Override // p093f9.d
    public final /* bridge */ /* synthetic */ void a(Object obj, Object obj2) {
        O3 o10 = (O3) obj;
        e eVar = (e) obj2;
        eVar.c(f32612b, o10.a());
        eVar.c(f32613c, o10.b());
        eVar.c(f32614d, o10.c());
        eVar.c(f32615e, o10.d());
    }
}
