package p108g8;

import p093f9.c;
import p093f9.d;
import p093f9.e;

/* JADX INFO: renamed from: g8.m3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes2.dex */
final class C2489m3 implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final C2489m3 f35092a = new C2489m3();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final c f35093b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final c f35094c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final c f35095d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final c f35096e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final c f35097f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final c f35098g;

    static {
        c.b bVarA = c.a("maxMs");
        I0 i10 = new I0();
        i10.a(1);
        f35093b = bVarA.b(i10.b()).a();
        c.b bVarA2 = c.a("minMs");
        I0 i11 = new I0();
        i11.a(2);
        f35094c = bVarA2.b(i11.b()).a();
        c.b bVarA3 = c.a("avgMs");
        I0 i12 = new I0();
        i12.a(3);
        f35095d = bVarA3.b(i12.b()).a();
        c.b bVarA4 = c.a("firstQuartileMs");
        I0 i13 = new I0();
        i13.a(4);
        f35096e = bVarA4.b(i13.b()).a();
        c.b bVarA5 = c.a("medianMs");
        I0 i14 = new I0();
        i14.a(5);
        f35097f = bVarA5.b(i14.b()).a();
        c.b bVarA6 = c.a("thirdQuartileMs");
        I0 i15 = new I0();
        i15.a(6);
        f35098g = bVarA6.b(i15.b()).a();
    }

    private C2489m3() {
    }

    @Override // p093f9.d
    public final /* bridge */ /* synthetic */ void a(Object obj, Object obj2) {
        C2590v6 c2590v6 = (C2590v6) obj;
        e eVar = (e) obj2;
        eVar.c(f35093b, c2590v6.c());
        eVar.c(f35094c, c2590v6.e());
        eVar.c(f35095d, c2590v6.a());
        eVar.c(f35096e, c2590v6.b());
        eVar.c(f35097f, c2590v6.d());
        eVar.c(f35098g, c2590v6.f());
    }
}
