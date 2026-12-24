package Td;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: ArrayMap.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class o<T> extends c<T> {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final T f8889q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final int f8890u;

    /* JADX INFO: compiled from: ArrayMap.kt */
    public static final class a implements Iterator<T>, Gc.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private boolean f8891q = true;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ o<T> f8892u;

        a(o<T> oVar) {
            this.f8892u = oVar;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f8891q;
        }

        @Override // java.util.Iterator
        public T next() {
            if (!this.f8891q) {
                throw new NoSuchElementException();
            }
            this.f8891q = false;
            return this.f8892u.n();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(T value, int i10) {
        super(null);
        kotlin.jvm.internal.l.g(value, "value");
        this.f8889q = value;
        this.f8890u = i10;
    }

    @Override // Td.c
    public int b() {
        return 1;
    }

    @Override // Td.c
    public void c(int i10, T value) {
        kotlin.jvm.internal.l.g(value, "value");
        throw new IllegalStateException();
    }

    @Override // Td.c
    public T get(int i10) {
        if (i10 == this.f8890u) {
            return this.f8889q;
        }
        return null;
    }

    @Override // Td.c, java.lang.Iterable
    public Iterator<T> iterator() {
        return new a(this);
    }

    public final int m() {
        return this.f8890u;
    }

    public final T n() {
        return this.f8889q;
    }
}
