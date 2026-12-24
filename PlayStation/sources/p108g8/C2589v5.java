package p108g8;

import p093f9.c;
import p093f9.d;
import p093f9.e;

/* JADX INFO: renamed from: g8.v5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes2.dex */
final class C2589v5 implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final C2589v5 f35225a = new C2589v5();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final c f35226b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final c f35227c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final c f35228d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final c f35229e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final c f35230f;

    static {
        c.b bVarA = c.a("xMin");
        I0 i10 = new I0();
        i10.a(1);
        f35226b = bVarA.b(i10.b()).a();
        c.b bVarA2 = c.a("yMin");
        I0 i11 = new I0();
        i11.a(2);
        f35227c = bVarA2.b(i11.b()).a();
        c.b bVarA3 = c.a("xMax");
        I0 i12 = new I0();
        i12.a(3);
        f35228d = bVarA3.b(i12.b()).a();
        c.b bVarA4 = c.a("yMax");
        I0 i13 = new I0();
        i13.a(4);
        f35229e = bVarA4.b(i13.b()).a();
        c.b bVarA5 = c.a("confidenceScore");
        I0 i14 = new I0();
        i14.a(5);
        f35230f = bVarA5.b(i14.b()).a();
    }

    private C2589v5() {
    }

    @Override // p093f9.d
    public final /* bridge */ /* synthetic */ void a(Object obj, Object obj2) {
        K8 k10 = (K8) obj;
        e eVar = (e) obj2;
        eVar.c(f35226b, k10.c());
        eVar.c(f35227c, k10.e());
        eVar.c(f35228d, k10.b());
        eVar.c(f35229e, k10.d());
        eVar.c(f35230f, k10.a());
    }
}
