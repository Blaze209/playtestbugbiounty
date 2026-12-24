package p314u4;

/* JADX INFO: compiled from: PreserveAspectRatio.java */
/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final e f47012c = new e(null, null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final e f47013d = new e(a.none, null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final e f47014e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final e f47015f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final e f47016g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final e f47017h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final e f47018i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final e f47019j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final e f47020k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a f47021a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private b f47022b;

    /* JADX INFO: compiled from: PreserveAspectRatio.java */
    public enum a {
        none,
        xMinYMin,
        xMidYMin,
        xMaxYMin,
        xMinYMid,
        xMidYMid,
        xMaxYMid,
        xMinYMax,
        xMidYMax,
        xMaxYMax
    }

    /* JADX INFO: compiled from: PreserveAspectRatio.java */
    public enum b {
        meet,
        slice
    }

    static {
        a aVar = a.xMidYMid;
        b bVar = b.meet;
        f47014e = new e(aVar, bVar);
        a aVar2 = a.xMinYMin;
        f47015f = new e(aVar2, bVar);
        f47016g = new e(a.xMaxYMax, bVar);
        f47017h = new e(a.xMidYMin, bVar);
        f47018i = new e(a.xMidYMax, bVar);
        b bVar2 = b.slice;
        f47019j = new e(aVar, bVar2);
        f47020k = new e(aVar2, bVar2);
    }

    e(a aVar, b bVar) {
        this.f47021a = aVar;
        this.f47022b = bVar;
    }

    public a a() {
        return this.f47021a;
    }

    public b b() {
        return this.f47022b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        e eVar = (e) obj;
        return this.f47021a == eVar.f47021a && this.f47022b == eVar.f47022b;
    }

    public String toString() {
        return this.f47021a + " " + this.f47022b;
    }
}
