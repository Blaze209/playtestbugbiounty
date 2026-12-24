package p092f8;

import p093f9.c;
import p093f9.d;

/* JADX INFO: compiled from: com.google.mlkit:language-id-common@@16.1.0 */
/* JADX INFO: loaded from: classes2.dex */
final class E1 implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final E1 f32599a = new E1();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final c f32600b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final c f32601c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final c f32602d;

    static {
        c.b bVarA = c.a("maxLabels");
        C2233j c2233j = new C2233j();
        c2233j.a(1);
        f32600b = bVarA.b(c2233j.b()).a();
        c.b bVarA2 = c.a("confidenceThreshold");
        C2233j c2233j2 = new C2233j();
        c2233j2.a(2);
        f32601c = bVarA2.b(c2233j2.b()).a();
        c.b bVarA3 = c.a("customLocalModelOptions");
        C2233j c2233j3 = new C2233j();
        c2233j3.a(3);
        f32602d = bVarA3.b(c2233j3.b()).a();
    }

    private E1() {
    }

    @Override // p093f9.d
    public final /* bridge */ /* synthetic */ void a(Object obj, Object obj2) {
        throw null;
    }
}
