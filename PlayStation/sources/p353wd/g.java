package p353wd;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: ExtensionRegistryLite.java */
/* JADX INFO: loaded from: classes3.dex */
public class g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final g f48290b = new g(true);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<a, i.f<?, ?>> f48291a;

    /* JADX INFO: compiled from: ExtensionRegistryLite.java */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f48292a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f48293b;

        a(Object obj, int i10) {
            this.f48292a = obj;
            this.f48293b = i10;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f48292a == aVar.f48292a && this.f48293b == aVar.f48293b;
        }

        public int hashCode() {
            return (System.identityHashCode(this.f48292a) * 65535) + this.f48293b;
        }
    }

    g() {
        this.f48291a = new HashMap();
    }

    public static g c() {
        return f48290b;
    }

    public static g d() {
        return new g();
    }

    public final void a(i.f<?, ?> fVar) {
        this.f48291a.put(new a(fVar.b(), fVar.d()), fVar);
    }

    public <ContainingType extends q> i.f<ContainingType, ?> b(ContainingType containingtype, int i10) {
        return (i.f) this.f48291a.get(new a(containingtype, i10));
    }

    private g(boolean z10) {
        this.f48291a = Collections.emptyMap();
    }
}
