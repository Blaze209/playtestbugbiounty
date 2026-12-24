package p092f8;

import p093f9.c;
import p093f9.d;

/* JADX INFO: renamed from: f8.a2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:language-id-common@@16.1.0 */
/* JADX INFO: loaded from: classes2.dex */
final class C2182a2 implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final C2182a2 f32882a = new C2182a2();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final c f32883b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final c f32884c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final c f32885d;

    static {
        c.b bVarA = c.a("languageOption");
        C2233j c2233j = new C2233j();
        c2233j.a(3);
        f32883b = bVarA.b(c2233j.b()).a();
        c.b bVarA2 = c.a("isUsingLegacyApi");
        C2233j c2233j2 = new C2233j();
        c2233j2.a(4);
        f32884c = bVarA2.b(c2233j2.b()).a();
        c.b bVarA3 = c.a("sdkVersion");
        C2233j c2233j3 = new C2233j();
        c2233j3.a(5);
        f32885d = bVarA3.b(c2233j3.b()).a();
    }

    private C2182a2() {
    }

    @Override // p093f9.d
    public final /* bridge */ /* synthetic */ void a(Object obj, Object obj2) {
        throw null;
    }
}
