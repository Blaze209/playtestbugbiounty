package p108g8;

import p093f9.c;
import p093f9.d;
import p093f9.e;

/* JADX INFO: renamed from: g8.s3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes2.dex */
final class C2554s3 implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final C2554s3 f35184a = new C2554s3();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final c f35185b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final c f35186c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final c f35187d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final c f35188e;

    static {
        c.b bVarA = c.a("imageFormat");
        I0 i10 = new I0();
        i10.a(1);
        f35185b = bVarA.b(i10.b()).a();
        c.b bVarA2 = c.a("originalImageSize");
        I0 i11 = new I0();
        i11.a(2);
        f35186c = bVarA2.b(i11.b()).a();
        c.b bVarA3 = c.a("compressedImageSize");
        I0 i12 = new I0();
        i12.a(3);
        f35187d = bVarA3.b(i12.b()).a();
        c.b bVarA4 = c.a("isOdmlImage");
        I0 i13 = new I0();
        i13.a(4);
        f35188e = bVarA4.b(i13.b()).a();
    }

    private C2554s3() {
    }

    @Override // p093f9.d
    public final /* bridge */ /* synthetic */ void a(Object obj, Object obj2) {
        C6 c10 = (C6) obj;
        e eVar = (e) obj2;
        eVar.c(f35185b, c10.a());
        eVar.c(f35186c, c10.b());
        eVar.c(f35187d, null);
        eVar.c(f35188e, null);
    }
}
