package Td;

import java.util.Collection;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: ArrayMapOwner.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class z<K, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ConcurrentHashMap<String, Integer> f8970a = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicInteger f8971b = new AtomicInteger(0);

    /* JADX INFO: Access modifiers changed from: private */
    public static final int f(z zVar, String it) {
        kotlin.jvm.internal.l.g(it, "it");
        return zVar.f8971b.getAndIncrement();
    }

    public abstract int b(ConcurrentHashMap<String, Integer> concurrentHashMap, String str, Function1<? super String, Integer> function1);

    /* JADX WARN: Multi-variable type inference failed */
    public final <T extends V, KK extends K> n<K, V, T> c(Mc.d<KK> kClass) {
        kotlin.jvm.internal.l.g(kClass, "kClass");
        return new n<>(d(kClass));
    }

    public final <T extends K> int d(Mc.d<T> kClass) {
        kotlin.jvm.internal.l.g(kClass, "kClass");
        String strQ = kClass.q();
        kotlin.jvm.internal.l.d(strQ);
        return e(strQ);
    }

    public final int e(String keyQualifiedName) {
        kotlin.jvm.internal.l.g(keyQualifiedName, "keyQualifiedName");
        return b(this.f8970a, keyQualifiedName, new y(this));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final Collection<Integer> g() {
        Collection<Integer> collectionValues = this.f8970a.values();
        kotlin.jvm.internal.l.f(collectionValues, "<get-values>(...)");
        return collectionValues;
    }
}
