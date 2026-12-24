package p060d8;

import android.content.Context;
import com.google.android.datatransport.cct.a;
import p029b9.w;
import p199m9.b;
import p242p7.c;
import p242p7.g;
import p242p7.i;
import p272r7.t;

/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class S implements F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private b f31039a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f31040b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final I f31041c;

    public S(Context context, I i10) {
        this.f31041c = i10;
        a aVar = a.f26344g;
        t.f(context);
        final i iVarG = t.c().g(aVar);
        if (aVar.a().contains(c.b("json"))) {
            this.f31039a = new w(new b() { // from class: d8.O
                @Override // p199m9.b
                public final Object get() {
                    return iVarG.a("FIREBASE_ML_SDK", byte[].class, c.b("json"), new g() { // from class: d8.Q
                        @Override // p242p7.g
                        public final Object apply(Object obj) {
                            return (byte[]) obj;
                        }
                    });
                }
            });
        }
        this.f31040b = new w(new b() { // from class: d8.P
            @Override // p199m9.b
            public final Object get() {
                return iVarG.a("FIREBASE_ML_SDK", byte[].class, c.b("proto"), new g() { // from class: d8.N
                    @Override // p242p7.g
                    public final Object apply(Object obj) {
                        return (byte[]) obj;
                    }
                });
            }
        });
    }
}
