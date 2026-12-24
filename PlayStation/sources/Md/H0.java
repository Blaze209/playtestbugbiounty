package Md;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: TypeSubstitution.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class H0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f6060a = new b(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final H0 f6061b = new a();

    /* JADX INFO: compiled from: TypeSubstitution.kt */
    public static final class a extends H0 {
        a() {
        }

        @Override // Md.H0
        public /* bridge */ /* synthetic */ E0 e(U u10) {
            return (E0) i(u10);
        }

        @Override // Md.H0
        public boolean f() {
            return true;
        }

        public Void i(U key) {
            kotlin.jvm.internal.l.g(key, "key");
            return null;
        }

        public String toString() {
            return "Empty TypeSubstitution";
        }
    }

    /* JADX INFO: compiled from: TypeSubstitution.kt */
    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    /* JADX INFO: compiled from: TypeSubstitution.kt */
    public static final class c extends H0 {
        c() {
        }

        @Override // Md.H0
        public boolean a() {
            return false;
        }

        @Override // Md.H0
        public boolean b() {
            return false;
        }

        @Override // Md.H0
        public Wc.h d(Wc.h annotations) {
            kotlin.jvm.internal.l.g(annotations, "annotations");
            return H0.this.d(annotations);
        }

        @Override // Md.H0
        public E0 e(U key) {
            kotlin.jvm.internal.l.g(key, "key");
            return H0.this.e(key);
        }

        @Override // Md.H0
        public boolean f() {
            return H0.this.f();
        }

        @Override // Md.H0
        public U g(U topLevelType, Q0 position) {
            kotlin.jvm.internal.l.g(topLevelType, "topLevelType");
            kotlin.jvm.internal.l.g(position, "position");
            return H0.this.g(topLevelType, position);
        }
    }

    public boolean a() {
        return false;
    }

    public boolean b() {
        return false;
    }

    public final J0 c() {
        J0 j0G = J0.g(this);
        kotlin.jvm.internal.l.f(j0G, "create(...)");
        return j0G;
    }

    public Wc.h d(Wc.h annotations) {
        kotlin.jvm.internal.l.g(annotations, "annotations");
        return annotations;
    }

    public abstract E0 e(U u10);

    public boolean f() {
        return false;
    }

    public U g(U topLevelType, Q0 position) {
        kotlin.jvm.internal.l.g(topLevelType, "topLevelType");
        kotlin.jvm.internal.l.g(position, "position");
        return topLevelType;
    }

    public final H0 h() {
        return new c();
    }
}
