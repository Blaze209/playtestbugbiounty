package Sd;

import Md.U;
import Nd.e;
import Vc.n0;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: CapturedTypeApproximation.kt */
/* JADX INFO: loaded from: classes3.dex */
final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n0 f8439a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final U f8440b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final U f8441c;

    public d(n0 typeParameter, U inProjection, U outProjection) {
        l.g(typeParameter, "typeParameter");
        l.g(inProjection, "inProjection");
        l.g(outProjection, "outProjection");
        this.f8439a = typeParameter;
        this.f8440b = inProjection;
        this.f8441c = outProjection;
    }

    public final U a() {
        return this.f8440b;
    }

    public final U b() {
        return this.f8441c;
    }

    public final n0 c() {
        return this.f8439a;
    }

    public final boolean d() {
        return e.f6346a.b(this.f8440b, this.f8441c);
    }
}
