package p092f8;

import p093f9.c;
import p093f9.d;
import p093f9.e;

/* JADX INFO: compiled from: com.google.mlkit:language-id-common@@16.1.0 */
/* JADX INFO: loaded from: classes2.dex */
final class I1 implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final I1 f32639a = new I1();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final c f32640b;

    static {
        c.b bVarA = c.a("identifiedLanguage");
        C2233j c2233j = new C2233j();
        c2233j.a(1);
        f32640b = bVarA.b(c2233j.b()).a();
    }

    private I1() {
    }

    @Override // p093f9.d
    public final /* bridge */ /* synthetic */ void a(Object obj, Object obj2) {
        ((e) obj2).c(f32640b, ((J3) obj).a());
    }
}
