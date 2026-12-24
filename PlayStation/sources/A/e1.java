package A;

import android.util.Range;
import android.util.Size;

/* JADX INFO: compiled from: StreamSpec.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class e1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Range<Integer> f190a = new Range<>(0, 0);

    /* JADX INFO: compiled from: StreamSpec.java */
    public static abstract class a {
        a() {
        }

        public abstract e1 a();

        public abstract a b(p354x.C c10);

        public abstract a c(Range<Integer> range);

        public abstract a d(Z z10);

        public abstract a e(Size size);

        public abstract a f(boolean z10);
    }

    public static a a(Size size) {
        return new C0627m.b().e(size).c(f190a).b(p354x.C.f48430d).f(false);
    }

    public abstract p354x.C b();

    public abstract Range<Integer> c();

    public abstract Z d();

    public abstract Size e();

    public abstract boolean f();

    public abstract a g();
}
