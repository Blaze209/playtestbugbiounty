package p092f8;

import p093f9.c;
import p093f9.d;
import p093f9.e;

/* JADX INFO: compiled from: com.google.mlkit:language-id-common@@16.1.0 */
/* JADX INFO: loaded from: classes2.dex */
final class H1 implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final H1 f32626a = new H1();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final c f32627b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final c f32628c;

    static {
        c.b bVarA = c.a("confidence");
        C2233j c2233j = new C2233j();
        c2233j.a(1);
        f32627b = bVarA.b(c2233j.b()).a();
        c.b bVarA2 = c.a("languageCode");
        C2233j c2233j2 = new C2233j();
        c2233j2.a(2);
        f32628c = bVarA2.b(c2233j2.b()).a();
    }

    private H1() {
    }

    @Override // p093f9.d
    public final /* bridge */ /* synthetic */ void a(Object obj, Object obj2) {
        H3 h10 = (H3) obj;
        e eVar = (e) obj2;
        eVar.c(f32627b, h10.a());
        eVar.c(f32628c, h10.b());
    }
}
