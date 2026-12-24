package Md;

/* JADX INFO: compiled from: TypeSubstitution.kt */
/* JADX INFO: loaded from: classes3.dex */
public class A extends H0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final H0 f6040c;

    public A(H0 substitution) {
        kotlin.jvm.internal.l.g(substitution, "substitution");
        this.f6040c = substitution;
    }

    @Override // Md.H0
    public boolean a() {
        return this.f6040c.a();
    }

    @Override // Md.H0
    public Wc.h d(Wc.h annotations) {
        kotlin.jvm.internal.l.g(annotations, "annotations");
        return this.f6040c.d(annotations);
    }

    @Override // Md.H0
    public E0 e(U key) {
        kotlin.jvm.internal.l.g(key, "key");
        return this.f6040c.e(key);
    }

    @Override // Md.H0
    public boolean f() {
        return this.f6040c.f();
    }

    @Override // Md.H0
    public U g(U topLevelType, Q0 position) {
        kotlin.jvm.internal.l.g(topLevelType, "topLevelType");
        kotlin.jvm.internal.l.g(position, "position");
        return this.f6040c.g(topLevelType, position);
    }
}
