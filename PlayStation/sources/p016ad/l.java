package p016ad;

import Vc.j0;
import p033bd.u;
import p173kd.b;

/* JADX INFO: compiled from: RuntimeSourceElementFactory.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class l implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l f13411a = new l();

    /* JADX INFO: compiled from: RuntimeSourceElementFactory.kt */
    public static final class a implements p173kd.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final u f13412b;

        public a(u javaElement) {
            kotlin.jvm.internal.l.g(javaElement, "javaElement");
            this.f13412b = javaElement;
        }

        @Override // Vc.i0
        public j0 a() {
            j0 NO_SOURCE_FILE = j0.f10126a;
            kotlin.jvm.internal.l.f(NO_SOURCE_FILE, "NO_SOURCE_FILE");
            return NO_SOURCE_FILE;
        }

        @Override // p173kd.a
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public u b() {
            return this.f13412b;
        }

        public String toString() {
            return a.class.getName() + ": " + b();
        }
    }

    private l() {
    }

    @Override // p173kd.b
    public p173kd.a a(p188ld.l javaElement) {
        kotlin.jvm.internal.l.g(javaElement, "javaElement");
        return new a((u) javaElement);
    }
}
