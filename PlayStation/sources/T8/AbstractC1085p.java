package T8;

import java.util.Comparator;

/* JADX INFO: renamed from: T8.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ComparisonChain.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1085p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final AbstractC1085p f8760a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final AbstractC1085p f8761b = new b(-1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final AbstractC1085p f8762c = new b(1);

    /* JADX INFO: renamed from: T8.p$a */
    /* JADX INFO: compiled from: ComparisonChain.java */
    class a extends AbstractC1085p {
        a() {
            super(null);
        }

        @Override // T8.AbstractC1085p
        public AbstractC1085p d(int i10, int i11) {
            return k(Integer.compare(i10, i11));
        }

        @Override // T8.AbstractC1085p
        public AbstractC1085p e(long j10, long j11) {
            return k(Long.compare(j10, j11));
        }

        @Override // T8.AbstractC1085p
        public <T> AbstractC1085p f(T t10, T t11, Comparator<T> comparator) {
            return k(comparator.compare(t10, t11));
        }

        @Override // T8.AbstractC1085p
        public AbstractC1085p g(boolean z10, boolean z11) {
            return k(Boolean.compare(z10, z11));
        }

        @Override // T8.AbstractC1085p
        public AbstractC1085p h(boolean z10, boolean z11) {
            return k(Boolean.compare(z11, z10));
        }

        @Override // T8.AbstractC1085p
        public int i() {
            return 0;
        }

        AbstractC1085p k(int i10) {
            if (i10 < 0) {
                return AbstractC1085p.f8761b;
            }
            return i10 > 0 ? AbstractC1085p.f8762c : AbstractC1085p.f8760a;
        }
    }

    /* synthetic */ AbstractC1085p(a aVar) {
        this();
    }

    public static AbstractC1085p j() {
        return f8760a;
    }

    public abstract AbstractC1085p d(int i10, int i11);

    public abstract AbstractC1085p e(long j10, long j11);

    public abstract <T> AbstractC1085p f(T t10, T t11, Comparator<T> comparator);

    public abstract AbstractC1085p g(boolean z10, boolean z11);

    public abstract AbstractC1085p h(boolean z10, boolean z11);

    public abstract int i();

    private AbstractC1085p() {
    }

    /* JADX INFO: renamed from: T8.p$b */
    /* JADX INFO: compiled from: ComparisonChain.java */
    private static final class b extends AbstractC1085p {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final int f8763d;

        b(int i10) {
            super(null);
            this.f8763d = i10;
        }

        @Override // T8.AbstractC1085p
        public int i() {
            return this.f8763d;
        }

        @Override // T8.AbstractC1085p
        public AbstractC1085p d(int i10, int i11) {
            return this;
        }

        @Override // T8.AbstractC1085p
        public AbstractC1085p e(long j10, long j11) {
            return this;
        }

        @Override // T8.AbstractC1085p
        public AbstractC1085p g(boolean z10, boolean z11) {
            return this;
        }

        @Override // T8.AbstractC1085p
        public AbstractC1085p h(boolean z10, boolean z11) {
            return this;
        }

        @Override // T8.AbstractC1085p
        public <T> AbstractC1085p f(T t10, T t11, Comparator<T> comparator) {
            return this;
        }
    }
}
