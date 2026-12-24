package F9;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes2.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f2549a = new HashMap();

    /* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Class f2550a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final p199m9.b f2551b;

        public <RemoteT extends b> a(Class<RemoteT> cls, p199m9.b<Object> bVar) {
            this.f2550a = cls;
            this.f2551b = bVar;
        }

        final p199m9.b a() {
            return this.f2551b;
        }

        final Class b() {
            return this.f2550a;
        }
    }

    public c(Set<a> set) {
        for (a aVar : set) {
            this.f2549a.put(aVar.b(), aVar.a());
        }
    }
}
