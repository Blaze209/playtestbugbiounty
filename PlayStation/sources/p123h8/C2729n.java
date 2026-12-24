package p123h8;

import java.util.HashMap;
import java.util.Map;
import p093f9.d;
import p109g9.b;

/* JADX INFO: renamed from: h8.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2729n implements b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final d f36304d = new d() { // from class: h8.m
        @Override // p093f9.d
        public final void a(Object obj, Object obj2) {
            int i10 = C2729n.f36305e;
            throw new p093f9.b("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
        }
    };

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f36305e = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f36306a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f36307b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d f36308c = f36304d;

    @Override // p109g9.b
    public final /* bridge */ /* synthetic */ b a(Class cls, d dVar) {
        this.f36306a.put(cls, dVar);
        this.f36307b.remove(cls);
        return this;
    }

    public final C2736o b() {
        return new C2736o(new HashMap(this.f36306a), new HashMap(this.f36307b), this.f36308c);
    }
}
