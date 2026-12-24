package Td;

import java.util.Iterator;

/* JADX INFO: renamed from: Td.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ArrayMapOwner.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1095a<K, V> implements Iterable<V>, Gc.a {

    /* JADX INFO: renamed from: Td.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ArrayMapOwner.kt */
    public static abstract class AbstractC0129a<K, V, T extends V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f8861a;

        public AbstractC0129a(int i10) {
            this.f8861a = i10;
        }

        protected final T c(AbstractC1095a<K, V> thisRef) {
            kotlin.jvm.internal.l.g(thisRef, "thisRef");
            return thisRef.b().get(this.f8861a);
        }
    }

    protected abstract c<V> b();

    protected abstract z<K, V> c();

    public final boolean isEmpty() {
        return b().b() == 0;
    }

    @Override // java.lang.Iterable
    public final Iterator<V> iterator() {
        return b().iterator();
    }

    protected final void m(Mc.d<? extends K> tClass, V value) {
        kotlin.jvm.internal.l.g(tClass, "tClass");
        kotlin.jvm.internal.l.g(value, "value");
        String strQ = tClass.q();
        kotlin.jvm.internal.l.d(strQ);
        n(strQ, value);
    }

    protected abstract void n(String str, V v10);
}
