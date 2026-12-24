package U;

import android.util.Range;

/* JADX INFO: renamed from: U.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AudioSpec.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1096a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Range<Integer> f9189a = new Range<>(0, Integer.MAX_VALUE);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Range<Integer> f9190b = new Range<>(0, Integer.MAX_VALUE);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final AbstractC1096a f9191c = a().c(0).a();

    /* JADX INFO: renamed from: U.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AudioSpec.java */
    public static abstract class AbstractC0130a {
        AbstractC0130a() {
        }

        public abstract AbstractC1096a a();

        public abstract AbstractC0130a b(Range<Integer> range);

        public abstract AbstractC0130a c(int i10);

        public abstract AbstractC0130a d(Range<Integer> range);

        public abstract AbstractC0130a e(int i10);
    }

    AbstractC1096a() {
    }

    public static AbstractC0130a a() {
        return new C1100c.b().f(-1).e(-1).c(-1).b(f9189a).d(f9190b);
    }

    public abstract Range<Integer> b();

    public abstract int c();

    public abstract Range<Integer> d();

    public abstract int e();

    public abstract int f();
}
