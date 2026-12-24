package Td;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: ArrayMap.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class i extends c {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final i f8880q = new i();

    /* JADX INFO: compiled from: ArrayMap.kt */
    public static final class a implements Iterator, Gc.a {
        a() {
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Void next() {
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return false;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    private i() {
        super(null);
    }

    @Override // Td.c
    public int b() {
        return 0;
    }

    @Override // Td.c, java.lang.Iterable
    public Iterator iterator() {
        return new a();
    }

    @Override // Td.c
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public Void get(int i10) {
        return null;
    }

    @Override // Td.c
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public void c(int i10, Void value) {
        kotlin.jvm.internal.l.g(value, "value");
        throw new IllegalStateException();
    }
}
