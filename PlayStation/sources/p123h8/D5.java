package p123h8;

import android.content.Context;
import com.google.android.datatransport.cct.a;
import p029b9.w;
import p199m9.b;
import p242p7.c;
import p242p7.d;
import p242p7.g;
import p242p7.h;
import p242p7.i;
import p272r7.t;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class D5 implements InterfaceC2756q5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private b f35597a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f35598b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AbstractC2769s5 f35599c;

    public D5(Context context, AbstractC2769s5 abstractC2769s5) {
        this.f35599c = abstractC2769s5;
        a aVar = a.f26344g;
        t.f(context);
        final i iVarG = t.c().g(aVar);
        if (aVar.a().contains(c.b("json"))) {
            this.f35597a = new w(new b() { // from class: h8.A5
                @Override // p199m9.b
                public final Object get() {
                    return iVarG.a("FIREBASE_ML_SDK", byte[].class, c.b("json"), new g() { // from class: h8.C5
                        @Override // p242p7.g
                        public final Object apply(Object obj) {
                            return (byte[]) obj;
                        }
                    });
                }
            });
        }
        this.f35598b = new w(new b() { // from class: h8.B5
            @Override // p199m9.b
            public final Object get() {
                return iVarG.a("FIREBASE_ML_SDK", byte[].class, c.b("proto"), new g() { // from class: h8.z5
                    @Override // p242p7.g
                    public final Object apply(Object obj) {
                        return (byte[]) obj;
                    }
                });
            }
        });
    }

    static d b(AbstractC2769s5 abstractC2769s5, InterfaceC2749p5 interfaceC2749p5) {
        return d.g(interfaceC2749p5.c(abstractC2769s5.a(), false));
    }

    @Override // p123h8.InterfaceC2756q5
    public final void a(InterfaceC2749p5 interfaceC2749p5) {
        if (this.f35599c.a() != 0) {
            ((h) this.f35598b.get()).a(b(this.f35599c, interfaceC2749p5));
            return;
        }
        b bVar = this.f35597a;
        if (bVar != null) {
            ((h) bVar.get()).a(b(this.f35599c, interfaceC2749p5));
        }
    }
}
