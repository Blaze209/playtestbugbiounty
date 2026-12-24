package p092f8;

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

/* JADX INFO: compiled from: com.google.mlkit:language-id-common@@16.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class b5 implements S4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private b f32908a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f32909b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final N4 f32910c;

    public b5(Context context, N4 n10) {
        this.f32910c = n10;
        a aVar = a.f26344g;
        t.f(context);
        final i iVarG = t.c().g(aVar);
        if (aVar.a().contains(c.b("json"))) {
            this.f32908a = new w(new b() { // from class: f8.Y4
                @Override // p199m9.b
                public final Object get() {
                    return iVarG.a("FIREBASE_ML_SDK", byte[].class, c.b("json"), new g() { // from class: f8.a5
                        @Override // p242p7.g
                        public final Object apply(Object obj) {
                            return (byte[]) obj;
                        }
                    });
                }
            });
        }
        this.f32909b = new w(new b() { // from class: f8.Z4
            @Override // p199m9.b
            public final Object get() {
                return iVarG.a("FIREBASE_ML_SDK", byte[].class, c.b("proto"), new g() { // from class: f8.X4
                    @Override // p242p7.g
                    public final Object apply(Object obj) {
                        return (byte[]) obj;
                    }
                });
            }
        });
    }

    static d b(N4 n10, L4 l10) {
        int iA = n10.a();
        return l10.zza() != 0 ? d.e(l10.a(iA, false)) : d.g(l10.a(iA, false));
    }

    @Override // p092f8.S4
    public final void a(L4 l10) {
        if (this.f32910c.a() != 0) {
            ((h) this.f32909b.get()).a(b(this.f32910c, l10));
            return;
        }
        b bVar = this.f32908a;
        if (bVar != null) {
            ((h) bVar.get()).a(b(this.f32910c, l10));
        }
    }
}
