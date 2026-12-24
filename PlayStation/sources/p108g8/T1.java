package p108g8;

import p093f9.c;
import p093f9.d;
import p093f9.e;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes2.dex */
final class T1 implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final T1 f34445a = new T1();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final c f34446b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final c f34447c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final c f34448d;

    static {
        c.b bVarA = c.a("logEventKey");
        I0 i10 = new I0();
        i10.a(1);
        f34446b = bVarA.b(i10.b()).a();
        c.b bVarA2 = c.a("eventCount");
        I0 i11 = new I0();
        i11.a(2);
        f34447c = bVarA2.b(i11.b()).a();
        c.b bVarA3 = c.a("inferenceDurationStats");
        I0 i12 = new I0();
        i12.a(3);
        f34448d = bVarA3.b(i12.b()).a();
    }

    private T1() {
    }

    @Override // p093f9.d
    public final /* bridge */ /* synthetic */ void a(Object obj, Object obj2) {
        C2384d1 c2384d1 = (C2384d1) obj;
        e eVar = (e) obj2;
        eVar.c(f34446b, c2384d1.a());
        eVar.c(f34447c, c2384d1.c());
        eVar.c(f34448d, c2384d1.b());
    }
}
