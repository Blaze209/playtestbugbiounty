package p108g8;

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

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes2.dex */
public final class R9 implements InterfaceC2637z9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private b f34423a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f34424b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final B9 f34425c;

    public R9(Context context, B9 b10) {
        this.f34425c = b10;
        a aVar = a.f26344g;
        t.f(context);
        final i iVarG = t.c().g(aVar);
        if (aVar.a().contains(c.b("json"))) {
            this.f34423a = new w(new b() { // from class: g8.O9
                @Override // p199m9.b
                public final Object get() {
                    return iVarG.a("FIREBASE_ML_SDK", byte[].class, c.b("json"), new g() { // from class: g8.Q9
                        @Override // p242p7.g
                        public final Object apply(Object obj) {
                            return (byte[]) obj;
                        }
                    });
                }
            });
        }
        this.f34424b = new w(new b() { // from class: g8.P9
            @Override // p199m9.b
            public final Object get() {
                return iVarG.a("FIREBASE_ML_SDK", byte[].class, c.b("proto"), new g() { // from class: g8.N9
                    @Override // p242p7.g
                    public final Object apply(Object obj) {
                        return (byte[]) obj;
                    }
                });
            }
        });
    }

    static d b(B9 b10, InterfaceC2626y9 interfaceC2626y9) {
        int iA = b10.a();
        return interfaceC2626y9.zza() != 0 ? d.e(interfaceC2626y9.a(iA, false)) : d.g(interfaceC2626y9.a(iA, false));
    }

    @Override // p108g8.InterfaceC2637z9
    public final void a(InterfaceC2626y9 interfaceC2626y9) {
        if (this.f34425c.a() != 0) {
            ((h) this.f34424b.get()).a(b(this.f34425c, interfaceC2626y9));
            return;
        }
        b bVar = this.f34423a;
        if (bVar != null) {
            ((h) bVar.get()).a(b(this.f34425c, interfaceC2626y9));
        }
    }
}
