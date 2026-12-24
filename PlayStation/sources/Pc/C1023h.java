package Pc;

import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import p277rc.C3181o;

/* JADX INFO: renamed from: Pc.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: caches.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a-\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\"\b\b\u0000\u0010\u0001*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a'\u0010\b\u001a\u00020\u0007\"\b\b\u0000\u0010\u0001*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0000¢\u0006\u0004\b\b\u0010\t\"*\u0010\u000e\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u000e\b\u0001\u0012\n \u000b*\u0004\u0018\u00010\u00000\u00000\u00040\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r\"\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000f0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\r\"\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00120\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\r\"\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\r\"<\u0010\u001e\u001a*\u0012&\u0012$\u0012\u001a\u0012\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\u0019\u0012\u0004\u0012\u00020\u001b0\u0018j\u0002`\u001c\u0012\u0004\u0012\u00020\u00120\u00170\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\r*0\b\u0002\u0010\u001f\"\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\u0019\u0012\u0004\u0012\u00020\u001b0\u00182\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\u0019\u0012\u0004\u0012\u00020\u001b0\u0018¨\u0006 "}, d2 = {"", "T", "Ljava/lang/Class;", "jClass", "LPc/X;", "k", "(Ljava/lang/Class;)LPc/X;", "LMc/f;", "l", "(Ljava/lang/Class;)LMc/f;", "LPc/a;", "kotlin.jvm.PlatformType", "a", "LPc/a;", "K_CLASS_CACHE", "LPc/v0;", "b", "K_PACKAGE_CACHE", "LMc/o;", "c", "CACHE_FOR_BASE_CLASSIFIERS", "d", "CACHE_FOR_NULLABLE_BASE_CLASSIFIERS", "Ljava/util/concurrent/ConcurrentHashMap;", "Lqc/n;", "", "LMc/q;", "", "Lkotlin/reflect/jvm/internal/Key;", "e", "CACHE_FOR_GENERIC_CLASSIFIERS", "Key", "kotlin-reflection"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class C1023h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final AbstractC1009a<X<? extends Object>> f7353a = C1011b.a(C1013c.f7323q);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final AbstractC1009a<C1051v0> f7354b = C1011b.a(C1015d.f7326q);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final AbstractC1009a<Mc.o> f7355c = C1011b.a(C1017e.f7340q);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final AbstractC1009a<Mc.o> f7356d = C1011b.a(C1019f.f7345q);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final AbstractC1009a<ConcurrentHashMap<p262qc.n<List<Mc.q>, Boolean>, Mc.o>> f7357e = C1011b.a(C1021g.f7350q);

    /* JADX INFO: Access modifiers changed from: private */
    public static final Mc.o a(Class it) {
        kotlin.jvm.internal.l.g(it, "it");
        return Nc.c.b(k(it), C3181o.l(), false, C3181o.l());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ConcurrentHashMap b(Class it) {
        kotlin.jvm.internal.l.g(it, "it");
        return new ConcurrentHashMap();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Mc.o c(Class it) {
        kotlin.jvm.internal.l.g(it, "it");
        return Nc.c.b(k(it), C3181o.l(), true, C3181o.l());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final X d(Class it) {
        kotlin.jvm.internal.l.g(it, "it");
        return new X(it);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C1051v0 e(Class it) {
        kotlin.jvm.internal.l.g(it, "it");
        return new C1051v0(it);
    }

    public static final <T> X<T> k(Class<T> jClass) {
        kotlin.jvm.internal.l.g(jClass, "jClass");
        AbstractC1016d0 abstractC1016d0A = f7353a.a(jClass);
        kotlin.jvm.internal.l.e(abstractC1016d0A, "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KClassImpl<T of kotlin.reflect.jvm.internal.CachesKt.getOrCreateKotlinClass>");
        return (X) abstractC1016d0A;
    }

    public static final <T> Mc.f l(Class<T> jClass) {
        kotlin.jvm.internal.l.g(jClass, "jClass");
        return f7354b.a(jClass);
    }
}
