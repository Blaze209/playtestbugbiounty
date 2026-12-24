package U;

import android.util.Range;
import java.util.Arrays;

/* JADX INFO: compiled from: VideoSpec.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class K0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Range<Integer> f9031a = new Range<>(0, Integer.MAX_VALUE);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Range<Integer> f9032b = new Range<>(0, Integer.MAX_VALUE);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final A f9033c;

    /* JADX INFO: compiled from: VideoSpec.java */
    public static abstract class a {
        a() {
        }

        public abstract K0 a();

        abstract a b(int i10);

        public abstract a c(Range<Integer> range);

        public abstract a d(Range<Integer> range);

        public abstract a e(A a10);
    }

    static {
        C1129x c1129x = C1129x.f9307c;
        f9033c = A.e(Arrays.asList(c1129x, C1129x.f9306b, C1129x.f9305a), C1122p.a(c1129x));
    }

    K0() {
    }

    public static a a() {
        return new C1120n.b().e(f9033c).d(f9031a).c(f9032b).b(-1);
    }

    abstract int b();

    public abstract Range<Integer> c();

    public abstract Range<Integer> d();

    public abstract A e();

    public abstract a f();
}
