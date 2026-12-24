package p108g8;

import p093f9.c;
import p093f9.d;
import p093f9.e;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes2.dex */
final class U1 implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final U1 f34460a = new U1();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final c f34461b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final c f34462c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final c f34463d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final c f34464e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final c f34465f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final c f34466g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final c f34467h;

    static {
        c.b bVarA = c.a("errorCode");
        I0 i10 = new I0();
        i10.a(1);
        f34461b = bVarA.b(i10.b()).a();
        c.b bVarA2 = c.a("hasResult");
        I0 i11 = new I0();
        i11.a(2);
        f34462c = bVarA2.b(i11.b()).a();
        c.b bVarA3 = c.a("isColdCall");
        I0 i12 = new I0();
        i12.a(3);
        f34463d = bVarA3.b(i12.b()).a();
        c.b bVarA4 = c.a("imageInfo");
        I0 i13 = new I0();
        i13.a(4);
        f34464e = bVarA4.b(i13.b()).a();
        c.b bVarA5 = c.a("options");
        I0 i14 = new I0();
        i14.a(5);
        f34465f = bVarA5.b(i14.b()).a();
        c.b bVarA6 = c.a("detectedBarcodeFormats");
        I0 i15 = new I0();
        i15.a(6);
        f34466g = bVarA6.b(i15.b()).a();
        c.b bVarA7 = c.a("detectedBarcodeValueTypes");
        I0 i16 = new I0();
        i16.a(7);
        f34467h = bVarA7.b(i16.b()).a();
    }

    private U1() {
    }

    @Override // p093f9.d
    public final /* bridge */ /* synthetic */ void a(Object obj, Object obj2) {
        C2360b1 c2360b1 = (C2360b1) obj;
        e eVar = (e) obj2;
        eVar.c(f34461b, c2360b1.c());
        eVar.c(f34462c, null);
        eVar.c(f34463d, c2360b1.e());
        eVar.c(f34464e, null);
        eVar.c(f34465f, c2360b1.d());
        eVar.c(f34466g, c2360b1.a());
        eVar.c(f34467h, c2360b1.b());
    }
}
