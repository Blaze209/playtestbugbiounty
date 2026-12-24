package p092f8;

import p093f9.c;
import p093f9.d;
import p093f9.e;

/* JADX INFO: compiled from: com.google.mlkit:language-id-common@@16.1.0 */
/* JADX INFO: loaded from: classes2.dex */
final class J1 implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final J1 f32647a = new J1();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final c f32648b;

    static {
        c.b bVarA = c.a("identifiedLanguages");
        C2233j c2233j = new C2233j();
        c2233j.a(1);
        f32648b = bVarA.b(c2233j.b()).a();
    }

    private J1() {
    }

    @Override // p093f9.d
    public final /* bridge */ /* synthetic */ void a(Object obj, Object obj2) {
        ((e) obj2).c(f32648b, ((M3) obj).a());
    }
}
