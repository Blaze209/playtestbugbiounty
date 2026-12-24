package p128hd;

import Ld.n;
import Vc.I;
import kotlin.Lazy;
import kotlin.jvm.internal.l;
import p081ed.E;
import p158jd.e;

/* JADX INFO: compiled from: context.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f36765a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p f36766b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Lazy<E> f36767c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Lazy f36768d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final e f36769e;

    public k(d components, p typeParameterResolver, Lazy<E> delegateForDefaultTypeQualifiers) {
        l.g(components, "components");
        l.g(typeParameterResolver, "typeParameterResolver");
        l.g(delegateForDefaultTypeQualifiers, "delegateForDefaultTypeQualifiers");
        this.f36765a = components;
        this.f36766b = typeParameterResolver;
        this.f36767c = delegateForDefaultTypeQualifiers;
        this.f36768d = delegateForDefaultTypeQualifiers;
        this.f36769e = new e(this, typeParameterResolver);
    }

    public final d a() {
        return this.f36765a;
    }

    public final E b() {
        return (E) this.f36768d.getValue();
    }

    public final Lazy<E> c() {
        return this.f36767c;
    }

    public final I d() {
        return this.f36765a.m();
    }

    public final n e() {
        return this.f36765a.u();
    }

    public final p f() {
        return this.f36766b;
    }

    public final e g() {
        return this.f36769e;
    }
}
