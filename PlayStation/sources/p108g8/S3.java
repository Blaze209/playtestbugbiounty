package p108g8;

import p093f9.c;
import p093f9.d;
import p093f9.e;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes2.dex */
final class S3 implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final S3 f34433a = new S3();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final c f34434b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final c f34435c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final c f34436d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final c f34437e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final c f34438f;

    static {
        c.b bVarA = c.a("inferenceCommonLogEvent");
        I0 i10 = new I0();
        i10.a(1);
        f34434b = bVarA.b(i10.b()).a();
        c.b bVarA2 = c.a("options");
        I0 i11 = new I0();
        i11.a(2);
        f34435c = bVarA2.b(i11.b()).a();
        c.b bVarA3 = c.a("detectedBarcodeFormats");
        I0 i12 = new I0();
        i12.a(3);
        f34436d = bVarA3.b(i12.b()).a();
        c.b bVarA4 = c.a("detectedBarcodeValueTypes");
        I0 i13 = new I0();
        i13.a(4);
        f34437e = bVarA4.b(i13.b()).a();
        c.b bVarA5 = c.a("imageInfo");
        I0 i14 = new I0();
        i14.a(5);
        f34438f = bVarA5.b(i14.b()).a();
    }

    private S3() {
    }

    @Override // p093f9.d
    public final /* bridge */ /* synthetic */ void a(Object obj, Object obj2) {
        C2471k7 c2471k7 = (C2471k7) obj;
        e eVar = (e) obj2;
        eVar.c(f34434b, c2471k7.d());
        eVar.c(f34435c, c2471k7.e());
        eVar.c(f34436d, c2471k7.a());
        eVar.c(f34437e, c2471k7.b());
        eVar.c(f34438f, c2471k7.c());
    }
}
