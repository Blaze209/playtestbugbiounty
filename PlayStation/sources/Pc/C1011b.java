package Pc;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: Pc.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CacheByClass.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a7\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0016\u0010\u0004\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003\u0012\u0004\u0012\u00028\u00000\u0002H\u0000¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"", "V", "Lkotlin/Function1;", "Ljava/lang/Class;", "compute", "LPc/a;", "a", "(Lkotlin/jvm/functions/Function1;)LPc/a;", "kotlin-reflection"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class C1011b {
    static {
        Object objB;
        try {
            p262qc.o.Companion companion = p262qc.o.INSTANCE;
            objB = p262qc.o.b(Class.forName("java.lang.ClassValue"));
        } catch (Throwable th) {
            p262qc.o.Companion companion2 = p262qc.o.INSTANCE;
            objB = p262qc.o.b(p262qc.p.a(th));
        }
        if (p262qc.o.g(objB)) {
            objB = Boolean.TRUE;
        }
        Object objB2 = p262qc.o.b(objB);
        Boolean bool = Boolean.FALSE;
        if (p262qc.o.f(objB2)) {
            objB2 = bool;
        }
        ((Boolean) objB2).booleanValue();
    }

    public static final <V> AbstractC1009a<V> a(Function1<? super Class<?>, ? extends V> compute) {
        kotlin.jvm.internal.l.g(compute, "compute");
        return new C1025i(compute);
    }
}
