package p016ad;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.l;
import p033bd.C1771f;
import p218nd.x;
import p233od.b;

/* JADX INFO: compiled from: ReflectKotlinClass.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class f implements x {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f13401c = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class<?> f13402a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p233od.a f13403b;

    /* JADX INFO: compiled from: ReflectKotlinClass.kt */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final f a(Class<?> klass) {
            l.g(klass, "klass");
            b bVar = new b();
            c.f13399a.b(klass, bVar);
            p233od.a aVarN = bVar.n();
            DefaultConstructorMarker defaultConstructorMarker = null;
            if (aVarN == null) {
                return null;
            }
            return new f(klass, aVarN, defaultConstructorMarker);
        }

        private a() {
        }
    }

    public /* synthetic */ f(Class cls, p233od.a aVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(cls, aVar);
    }

    @Override // p218nd.x
    public p233od.a a() {
        return this.f13403b;
    }

    @Override // p218nd.x
    public String b() {
        StringBuilder sb2 = new StringBuilder();
        String name = this.f13402a.getName();
        l.f(name, "getName(...)");
        sb2.append(Zd.l.A(name, '.', '/', false, 4, null));
        sb2.append(".class");
        return sb2.toString();
    }

    @Override // p218nd.x
    public void c(x.d visitor, byte[] bArr) {
        l.g(visitor, "visitor");
        c.f13399a.i(this.f13402a, visitor);
    }

    @Override // p218nd.x
    public void d(x.c visitor, byte[] bArr) {
        l.g(visitor, "visitor");
        c.f13399a.b(this.f13402a, visitor);
    }

    public final Class<?> e() {
        return this.f13402a;
    }

    public boolean equals(Object obj) {
        return (obj instanceof f) && l.c(this.f13402a, ((f) obj).f13402a);
    }

    @Override // p218nd.x
    public p323ud.b f() {
        return C1771f.e(this.f13402a);
    }

    public int hashCode() {
        return this.f13402a.hashCode();
    }

    public String toString() {
        return f.class.getName() + ": " + this.f13402a;
    }

    private f(Class<?> cls, p233od.a aVar) {
        this.f13402a = cls;
        this.f13403b = aVar;
    }
}
