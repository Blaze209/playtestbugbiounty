package Md;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: TypeWithEnhancement.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class O0 {
    /* JADX WARN: Multi-variable type inference failed */
    public static final U a(U u10) {
        kotlin.jvm.internal.l.g(u10, "<this>");
        if (u10 instanceof N0) {
            return ((N0) u10).G();
        }
        return null;
    }

    public static final P0 b(P0 p10, U origin) {
        kotlin.jvm.internal.l.g(p10, "<this>");
        kotlin.jvm.internal.l.g(origin, "origin");
        return d(p10, a(origin));
    }

    public static final P0 c(P0 p10, U origin, Function1<? super U, ? extends U> transform) {
        kotlin.jvm.internal.l.g(p10, "<this>");
        kotlin.jvm.internal.l.g(origin, "origin");
        kotlin.jvm.internal.l.g(transform, "transform");
        U uA = a(origin);
        return d(p10, uA != null ? transform.invoke(uA) : null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final P0 d(P0 p10, U u10) {
        kotlin.jvm.internal.l.g(p10, "<this>");
        if (p10 instanceof N0) {
            return d(((N0) p10).F0(), u10);
        }
        if (u10 == null || kotlin.jvm.internal.l.c(u10, p10)) {
            return p10;
        }
        if (p10 instanceof AbstractC0880f0) {
            return new C0886i0((AbstractC0880f0) p10, u10);
        }
        if (p10 instanceof K) {
            return new M((K) p10, u10);
        }
        throw new p262qc.l();
    }
}
