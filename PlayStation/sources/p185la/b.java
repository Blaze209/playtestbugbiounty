package p185la;

/* JADX INFO: compiled from: NativePerformance.java */
/* JADX INFO: loaded from: classes2.dex */
public class b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static b f39084d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f39085a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f39086b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private c f39087c;

    public static synchronized b b() {
        try {
            if (f39084d == null) {
                f39084d = new b();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f39084d;
    }

    public long a() {
        return this.f39085a;
    }

    public void c(long j10) {
        this.f39086b = j10;
    }

    public void d(long j10) {
        long j11 = this.f39086b;
        if (j11 <= 0 || j11 + 30 < j10) {
            this.f39085a = j10;
            c cVar = this.f39087c;
            if (cVar != null) {
                cVar.onAppStartTimeChange();
            }
        }
    }

    public void e(c cVar) {
        this.f39087c = cVar;
    }
}
