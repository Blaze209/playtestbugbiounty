package Db;

import android.util.SparseArray;

/* JADX INFO: compiled from: CommonReasonCodeSpec.java */
/* JADX INFO: loaded from: classes2.dex */
public class c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final SparseArray<c> f1640e = new SparseArray<>(256);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f1641a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f1642b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f1643c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f1644d;

    static {
        a();
    }

    public c(int i10, boolean z10, boolean z11, int i11) {
        this.f1641a = i10;
        this.f1642b = z10;
        this.f1643c = z11;
        this.f1644d = i11;
    }

    private static void a() {
        b(-2147418111, false, true, -1);
        b(-2147418110, false, true, -1);
        b(-2147418109, false, true, -1);
        b(-2147418108, false, true, -1);
        b(-2147418107, false, true, -1);
        b(-2147418096, false, true, -1);
        b(-2147418080, false, true, -1);
        b(-2147418079, false, true, -1);
        b(-2147418078, false, true, -1);
        b(-2147418077, false, true, -1);
        b(-2147418076, false, true, -1);
        b(-2147417857, false, true, -1);
        b(-2147352575, false, false, -1);
        b(-2147352574, false, false, -1);
        b(-2147352573, true, false, -1);
        b(-2147352572, false, false, -1);
        b(-2147352571, false, false, -1);
        b(-2147287040, true, false, -1);
        b(-2147287039, false, false, -1);
        b(-2147287038, false, false, -1);
        b(-2147287036, false, false, -1);
        b(-2147287035, false, false, -1);
        b(-2147287020, true, false, -1);
        b(-2147287013, true, false, -1);
        b(-2147287012, true, false, -1);
        b(-2147287011, true, false, -1);
        b(-2147286990, false, false, -1);
        b(-2147286989, true, false, -1);
        b(-2147286976, true, false, -1);
        b(-2147286969, false, false, -1);
        b(-2147286957, false, false, -1);
        b(-2147286956, false, false, -1);
        b(-2147286940, true, false, -1);
        b(-2147286937, true, false, -1);
        b(-2147282945, false, false, -1);
        b(-2147282943, false, false, -1);
        b(-2147282942, false, false, -1);
        b(-2147282941, false, false, -1);
        b(-2147282940, false, false, -1);
        b(-2147282939, false, false, -1);
        b(-2147282938, false, false, -1);
        b(-2147282937, false, false, -1);
        b(-2147282936, false, false, -1);
        b(-2147282935, false, false, -1);
        b(-2147282926, false, false, -1);
        b(-2147282924, true, false, -1);
        b(-2147282910, false, false, -1);
        b(-2147282908, false, false, -1);
        b(-2147282905, true, false, -1);
        b(-2147282893, false, false, -1);
        b(-2147282892, false, false, -1);
        b(-2147282890, false, false, -1);
        b(-2147282889, true, false, -1);
        b(-2147282888, false, false, -1);
        b(-2147282887, false, false, -1);
        b(-2147282885, true, false, -1);
        b(-2147282881, true, false, -1);
        b(-2147282880, false, false, -1);
        b(-2147282879, true, false, -1);
        b(-2147282878, true, false, -1);
        b(-2147282877, false, false, -1);
        b(-2147282876, true, false, -1);
        b(-2147282875, true, false, -1);
        b(-2147282874, false, false, -1);
        b(-2147282873, false, false, -1);
        b(-2147282870, false, false, -1);
        b(-2147282869, true, false, -1);
        b(-2147282868, true, false, -1);
        b(-2147282867, true, false, -1);
        b(-2147282866, false, false, -1);
        b(-2147282865, false, false, -1);
        b(-2147282864, true, false, -1);
        b(-2147282831, false, false, -1);
        b(-2147282830, false, false, -1);
        b(-2147282829, true, false, -1);
        b(-2147282824, false, false, -1);
        b(-2147282818, true, false, -1);
        b(-2146238464, false, false, -1);
        b(-2146238363, false, false, -1);
        b(-2146238362, false, true, -1);
        b(-2146238361, false, false, -1);
        b(-2146238360, false, false, -1);
        b(-2146238359, false, false, -1);
        b(-2146238358, false, false, -1);
        b(-2146237465, false, false, -1);
        b(-2147024895, false, true, -1);
        b(-2147024894, false, true, -1);
        b(-2147024893, false, true, -1);
        b(-2147024892, false, true, -1);
        b(-2147024891, false, true, -1);
        b(-2147024880, false, true, -1);
        b(-2147024864, false, true, -1);
        b(-2147024863, false, true, -1);
        b(-2147024862, false, true, -1);
        b(-2147024861, false, true, -1);
        b(-2147024860, false, true, -1);
        b(-2147024641, false, true, -1);
        b(-2146959359, false, false, -1);
        b(-2146959358, false, false, -1);
        b(-2146893823, false, false, -1);
        b(-2146828287, false, true, -1);
        b(-2146828286, false, false, -1);
        b(-2146828285, false, true, -1);
        b(-2146828284, false, true, -1);
        b(-2146828283, false, false, -1);
        b(-2146828282, false, true, -1);
        b(-2146828281, false, false, -1);
        b(-2146828160, true, false, -1);
        b(-2146828159, true, false, -1);
        b(-2146762751, false, false, -1);
        b(-2146697215, false, false, -1);
        b(-2146697214, false, false, -1);
        b(-2146697213, false, false, -1);
        b(-2146631679, false, false, -1);
        b(-2146631678, false, false, -1);
        b(-2146631677, false, true, -1);
        b(-2146631676, false, true, -1);
        b(-2146631675, false, false, -1);
        b(-2146631674, false, false, -1);
        b(-2146631673, false, true, -1);
        b(-2146631672, false, true, -1);
        b(-2146631671, false, true, -1);
        b(-2146631664, false, false, -1);
        b(-2146631663, false, true, -1);
        b(-2146631662, false, false, -1);
        b(-2146631661, false, false, -1);
        b(-2146631660, false, false, -1);
        b(-2146631659, false, false, -1);
        b(-2146631551, false, true, -1);
        b(-2146631550, false, true, -1);
        b(-2146631549, false, true, -1);
        b(-2146631548, false, true, -1);
        b(-2146631547, false, true, -1);
        b(-2146631546, false, true, -1);
        b(-2146631545, false, true, -1);
        b(-2146566143, false, false, -1);
        b(-2146565889, false, false, -1);
        b(-2146500607, false, false, 4);
        b(-2146435071, true, false, -1);
        b(-2146435070, false, false, -1);
        b(-2146369535, false, false, -1);
        b(-2146369534, false, false, -1);
        b(-2146369533, false, false, -1);
        b(-2146369532, false, false, -1);
        b(-2146369531, false, false, -1);
        b(-2146369530, false, false, -1);
        b(-2146369529, false, false, -1);
        b(-2146303999, false, false, -1);
        b(-2146303998, false, false, -1);
        b(-2146303997, false, false, -1);
        b(-2146303996, false, false, -1);
        b(-2131755007, false, true, -1);
        b(-2131755006, false, false, -1);
        b(-2131755005, false, false, -1);
        b(-2131755004, true, false, -1);
        b(-2131755003, true, false, -1);
        b(-1895825153, false, false, -1);
    }

    private static void b(int i10, boolean z10, boolean z11, int i11) {
        f1640e.put(i10, new c(i10, z10, z11, i11));
    }

    public static c f(int i10) {
        c cVar = f1640e.get(i10);
        return cVar == null ? new c(i10, false, false, -1) : cVar;
    }

    public int c() {
        return this.f1644d;
    }

    public boolean d() {
        return this.f1643c;
    }

    public boolean e() {
        return this.f1642b;
    }
}
