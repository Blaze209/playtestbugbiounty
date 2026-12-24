package p016ad;

import Id.C0762n;
import Vc.I;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.l;
import p262qc.E;

/* JADX INFO: compiled from: RuntimeModuleData.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class k {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f13408c = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C0762n f13409a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p016ad.a f13410b;

    /* JADX INFO: compiled from: RuntimeModuleData.kt */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final k a(ClassLoader classLoader) {
            l.g(classLoader, "classLoader");
            g gVar = new g(classLoader);
            nd.k.a aVar = p218nd.k.f40993b;
            ClassLoader classLoader2 = E.class.getClassLoader();
            l.f(classLoader2, "getClassLoader(...)");
            nd.k.a.C0463a c0463aA = aVar.a(gVar, new g(classLoader2), new d(classLoader), "runtime module for " + classLoader, j.f13407b, l.f13411a);
            return new k(c0463aA.a().a(), new p016ad.a(c0463aA.b(), gVar), null);
        }

        private a() {
        }
    }

    public /* synthetic */ k(C0762n c0762n, p016ad.a aVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(c0762n, aVar);
    }

    public final C0762n a() {
        return this.f13409a;
    }

    public final I b() {
        return this.f13409a.q();
    }

    public final p016ad.a c() {
        return this.f13410b;
    }

    private k(C0762n c0762n, p016ad.a aVar) {
        this.f13409a = c0762n;
        this.f13410b = aVar;
    }
}
