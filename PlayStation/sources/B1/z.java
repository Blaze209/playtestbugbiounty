package B1;

import Z0.C1276u;
import Z0.Y;
import Z0.a0;
import java.util.List;

/* JADX INFO: compiled from: ExoTrackSelection.java */
/* JADX INFO: loaded from: classes.dex */
public interface z extends C {

    /* JADX INFO: compiled from: ExoTrackSelection.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final a0 f904a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int[] f905b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f906c;

        public a(a0 a0Var, int... iArr) {
            this(a0Var, iArr, 0);
        }

        public a(a0 a0Var, int[] iArr, int i10) {
            if (iArr.length == 0) {
                p037c1.r.e("ETSDefinition", "Empty tracks are not allowed", new IllegalArgumentException());
            }
            this.f904a = a0Var;
            this.f905b = iArr;
            this.f906c = i10;
        }
    }

    /* JADX INFO: compiled from: ExoTrackSelection.java */
    public interface b {
        z[] a(a[] aVarArr, C1.d dVar, x1.D.b bVar, Y y10);
    }

    default long a() {
        return -2147483647L;
    }

    boolean b(int i10, long j10);

    void c(long j10, long j11, long j12, List<? extends p386z1.m> list, p386z1.n[] nVarArr);

    void disable();

    void enable();

    int f();

    int j(long j10, List<? extends p386z1.m> list);

    default boolean k(long j10, p386z1.e eVar, List<? extends p386z1.m> list) {
        return false;
    }

    int l();

    C1276u m();

    int n();

    boolean o(int i10, long j10);

    void p(float f10);

    Object q();

    default void r() {
    }

    default void s() {
    }

    default void g(boolean z10) {
    }
}
