package p108g8;

import p093f9.c;
import p093f9.d;
import p093f9.e;

/* JADX INFO: renamed from: g8.u5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes2.dex */
final class C2578u5 implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final C2578u5 f35211a = new C2578u5();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final c f35212b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final c f35213c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final c f35214d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final c f35215e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final c f35216f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final c f35217g;

    static {
        c.b bVarA = c.a("appName");
        I0 i10 = new I0();
        i10.a(1);
        f35212b = bVarA.b(i10.b()).a();
        c.b bVarA2 = c.a("sessionId");
        I0 i11 = new I0();
        i11.a(2);
        f35213c = bVarA2.b(i11.b()).a();
        c.b bVarA3 = c.a("startZoomLevel");
        I0 i12 = new I0();
        i12.a(3);
        f35214d = bVarA3.b(i12.b()).a();
        c.b bVarA4 = c.a("endZoomLevel");
        I0 i13 = new I0();
        i13.a(4);
        f35215e = bVarA4.b(i13.b()).a();
        c.b bVarA5 = c.a("durationMs");
        I0 i14 = new I0();
        i14.a(5);
        f35216f = bVarA5.b(i14.b()).a();
        c.b bVarA6 = c.a("predictedArea");
        I0 i15 = new I0();
        i15.a(6);
        f35217g = bVarA6.b(i15.b()).a();
    }

    private C2578u5() {
    }

    @Override // p093f9.d
    public final /* bridge */ /* synthetic */ void a(Object obj, Object obj2) {
        L8 l10 = (L8) obj;
        e eVar = (e) obj2;
        eVar.c(f35212b, l10.e());
        eVar.c(f35213c, l10.f());
        eVar.c(f35214d, l10.c());
        eVar.c(f35215e, l10.b());
        eVar.c(f35216f, l10.d());
        eVar.c(f35217g, l10.a());
    }
}
