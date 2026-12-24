package p108g8;

import java.util.HashMap;
import java.util.Map;
import p093f9.d;
import p109g9.b;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes2.dex */
public final class Q0 implements b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final d f34400d = new d() { // from class: g8.P0
        @Override // p093f9.d
        public final void a(Object obj, Object obj2) {
            int i10 = Q0.f34401e;
            throw new p093f9.b("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
        }
    };

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f34401e = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f34402a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f34403b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d f34404c = f34400d;

    @Override // p109g9.b
    public final /* bridge */ /* synthetic */ b a(Class cls, d dVar) {
        this.f34402a.put(cls, dVar);
        this.f34403b.remove(cls);
        return this;
    }

    public final R0 b() {
        return new R0(new HashMap(this.f34402a), new HashMap(this.f34403b), this.f34404c);
    }
}
