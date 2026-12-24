package Md;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: DisjointKeysUnionTypeSubstitution.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class E extends H0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f6054e = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final H0 f6055c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final H0 f6056d;

    /* JADX INFO: compiled from: DisjointKeysUnionTypeSubstitution.kt */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final H0 a(H0 first, H0 second) {
            kotlin.jvm.internal.l.g(first, "first");
            kotlin.jvm.internal.l.g(second, "second");
            if (first.f()) {
                return second;
            }
            return second.f() ? first : new E(first, second, null);
        }

        private a() {
        }
    }

    public /* synthetic */ E(H0 h10, H0 h11, DefaultConstructorMarker defaultConstructorMarker) {
        this(h10, h11);
    }

    public static final H0 i(H0 h10, H0 h11) {
        return f6054e.a(h10, h11);
    }

    @Override // Md.H0
    public boolean a() {
        return this.f6055c.a() || this.f6056d.a();
    }

    @Override // Md.H0
    public boolean b() {
        return this.f6055c.b() || this.f6056d.b();
    }

    @Override // Md.H0
    public Wc.h d(Wc.h annotations) {
        kotlin.jvm.internal.l.g(annotations, "annotations");
        return this.f6056d.d(this.f6055c.d(annotations));
    }

    @Override // Md.H0
    public E0 e(U key) {
        kotlin.jvm.internal.l.g(key, "key");
        E0 e0E = this.f6055c.e(key);
        return e0E == null ? this.f6056d.e(key) : e0E;
    }

    @Override // Md.H0
    public boolean f() {
        return false;
    }

    @Override // Md.H0
    public U g(U topLevelType, Q0 position) {
        kotlin.jvm.internal.l.g(topLevelType, "topLevelType");
        kotlin.jvm.internal.l.g(position, "position");
        return this.f6056d.g(this.f6055c.g(topLevelType, position), position);
    }

    private E(H0 h10, H0 h11) {
        this.f6055c = h10;
        this.f6056d = h11;
    }
}
