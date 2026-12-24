package Z0;

/* JADX INFO: compiled from: VideoFrameProcessingException.java */
/* JADX INFO: loaded from: classes.dex */
public final class i0 extends Exception {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final long f12221q;

    public i0(Throwable th, long j10) {
        super(th);
        this.f12221q = j10;
    }

    public static i0 a(Exception exc) {
        return b(exc, -9223372036854775807L);
    }

    public static i0 b(Exception exc, long j10) {
        return exc instanceof i0 ? (i0) exc : new i0(exc, j10);
    }
}
