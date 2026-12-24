package Nd;

import Md.C0883h;
import Md.P0;
import Md.U;
import Md.x0;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: NewKotlinTypeChecker.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class q implements p {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final g f6369c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final f f6370d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final p383yd.o f6371e;

    public q(g kotlinTypeRefiner, f kotlinTypePreparator) {
        kotlin.jvm.internal.l.g(kotlinTypeRefiner, "kotlinTypeRefiner");
        kotlin.jvm.internal.l.g(kotlinTypePreparator, "kotlinTypePreparator");
        this.f6369c = kotlinTypeRefiner;
        this.f6370d = kotlinTypePreparator;
        p383yd.o oVarM = p383yd.o.m(c());
        kotlin.jvm.internal.l.f(oVarM, "createWithTypeRefiner(...)");
        this.f6371e = oVarM;
    }

    @Override // Nd.p
    public p383yd.o a() {
        return this.f6371e;
    }

    @Override // Nd.e
    public boolean b(U subtype, U supertype) {
        kotlin.jvm.internal.l.g(subtype, "subtype");
        kotlin.jvm.internal.l.g(supertype, "supertype");
        return g(C0961a.b(true, false, null, f(), c(), 6, null), subtype.Q0(), supertype.Q0());
    }

    @Override // Nd.p
    public g c() {
        return this.f6369c;
    }

    @Override // Nd.e
    public boolean d(U a10, U b10) {
        kotlin.jvm.internal.l.g(a10, "a");
        kotlin.jvm.internal.l.g(b10, "b");
        return e(C0961a.b(false, false, null, f(), c(), 6, null), a10.Q0(), b10.Q0());
    }

    public final boolean e(x0 x0Var, P0 a10, P0 b10) {
        kotlin.jvm.internal.l.g(x0Var, "<this>");
        kotlin.jvm.internal.l.g(a10, "a");
        kotlin.jvm.internal.l.g(b10, "b");
        return C0883h.f6149a.m(x0Var, a10, b10);
    }

    public f f() {
        return this.f6370d;
    }

    public final boolean g(x0 x0Var, P0 subType, P0 superType) {
        kotlin.jvm.internal.l.g(x0Var, "<this>");
        kotlin.jvm.internal.l.g(subType, "subType");
        kotlin.jvm.internal.l.g(superType, "superType");
        return C0883h.v(C0883h.f6149a, x0Var, subType, superType, false, 8, null);
    }

    public /* synthetic */ q(g gVar, f fVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(gVar, (i10 & 2) != 0 ? f.a.f6347a : fVar);
    }
}
