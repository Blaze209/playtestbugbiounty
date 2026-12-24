package p123h8;

import p093f9.c;
import p093f9.d;
import p093f9.e;

/* JADX INFO: renamed from: h8.p1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: classes2.dex */
final class C2745p1 implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final C2745p1 f36357a = new C2745p1();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final c f36358b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final c f36359c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final c f36360d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final c f36361e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final c f36362f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final c f36363g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final c f36364h;

    static {
        c.b bVarA = c.a("durationMs");
        C2673f c2673f = new C2673f();
        c2673f.a(1);
        f36358b = bVarA.b(c2673f.b()).a();
        c.b bVarA2 = c.a("imageSource");
        C2673f c2673f2 = new C2673f();
        c2673f2.a(2);
        f36359c = bVarA2.b(c2673f2.b()).a();
        c.b bVarA3 = c.a("imageFormat");
        C2673f c2673f3 = new C2673f();
        c2673f3.a(3);
        f36360d = bVarA3.b(c2673f3.b()).a();
        c.b bVarA4 = c.a("imageByteSize");
        C2673f c2673f4 = new C2673f();
        c2673f4.a(4);
        f36361e = bVarA4.b(c2673f4.b()).a();
        c.b bVarA5 = c.a("imageWidth");
        C2673f c2673f5 = new C2673f();
        c2673f5.a(5);
        f36362f = bVarA5.b(c2673f5.b()).a();
        c.b bVarA6 = c.a("imageHeight");
        C2673f c2673f6 = new C2673f();
        c2673f6.a(6);
        f36363g = bVarA6.b(c2673f6.b()).a();
        c.b bVarA7 = c.a("rotationDegrees");
        C2673f c2673f7 = new C2673f();
        c2673f7.a(7);
        f36364h = bVarA7.b(c2673f7.b()).a();
    }

    private C2745p1() {
    }

    @Override // p093f9.d
    public final /* bridge */ /* synthetic */ void a(Object obj, Object obj2) {
        A3 a10 = (A3) obj;
        e eVar = (e) obj2;
        eVar.c(f36358b, a10.g());
        eVar.c(f36359c, a10.b());
        eVar.c(f36360d, a10.a());
        eVar.c(f36361e, a10.c());
        eVar.c(f36362f, a10.e());
        eVar.c(f36363g, a10.d());
        eVar.c(f36364h, a10.f());
    }
}
