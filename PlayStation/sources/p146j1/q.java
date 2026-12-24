package p146j1;

/* JADX INFO: compiled from: ExoTimeoutException.java */
/* JADX INFO: loaded from: classes.dex */
public final class q extends RuntimeException {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f37510q;

    public q(int i10) {
        super(a(i10));
        this.f37510q = i10;
    }

    private static String a(int i10) {
        if (i10 == 1) {
            return "Player release timed out.";
        }
        if (i10 != 2) {
            return i10 != 3 ? "Undefined timeout." : "Detaching surface timed out.";
        }
        return "Setting foreground mode timed out.";
    }
}
