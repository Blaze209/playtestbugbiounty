package p092f8;

import java.util.HashMap;
import java.util.Map;
import p093f9.d;
import p109g9.b;

/* JADX INFO: compiled from: com.google.mlkit:language-id-common@@16.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class r implements b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final d f33516d = new d() { // from class: f8.q
        @Override // p093f9.d
        public final void a(Object obj, Object obj2) {
            int i10 = r.f33517e;
            throw new p093f9.b("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
        }
    };

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f33517e = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f33518a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f33519b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d f33520c = f33516d;

    @Override // p109g9.b
    public final /* bridge */ /* synthetic */ b a(Class cls, d dVar) {
        this.f33518a.put(cls, dVar);
        this.f33519b.remove(cls);
        return this;
    }

    public final C2286s b() {
        return new C2286s(new HashMap(this.f33518a), new HashMap(this.f33519b), this.f33520c);
    }
}
