package Yc;

import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: ModuleDescriptorImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C implements B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<F> f11371a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set<F> f11372b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<F> f11373c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Set<F> f11374d;

    public C(List<F> allDependencies, Set<F> modulesWhoseInternalsAreVisible, List<F> directExpectedByDependencies, Set<F> allExpectedByDependencies) {
        kotlin.jvm.internal.l.g(allDependencies, "allDependencies");
        kotlin.jvm.internal.l.g(modulesWhoseInternalsAreVisible, "modulesWhoseInternalsAreVisible");
        kotlin.jvm.internal.l.g(directExpectedByDependencies, "directExpectedByDependencies");
        kotlin.jvm.internal.l.g(allExpectedByDependencies, "allExpectedByDependencies");
        this.f11371a = allDependencies;
        this.f11372b = modulesWhoseInternalsAreVisible;
        this.f11373c = directExpectedByDependencies;
        this.f11374d = allExpectedByDependencies;
    }

    @Override // Yc.B
    public List<F> a() {
        return this.f11371a;
    }

    @Override // Yc.B
    public Set<F> b() {
        return this.f11372b;
    }

    @Override // Yc.B
    public List<F> c() {
        return this.f11373c;
    }
}
