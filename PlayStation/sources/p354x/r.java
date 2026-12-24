package p354x;

/* JADX INFO: compiled from: CameraState.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class r {

    /* JADX INFO: compiled from: CameraState.java */
    public static abstract class a {
        public static a a(int i10) {
            return b(i10, null);
        }

        public static a b(int i10, Throwable th) {
            return new C3227c(i10, th);
        }

        public abstract Throwable c();

        public abstract int d();
    }

    /* JADX INFO: compiled from: CameraState.java */
    public enum b {
        PENDING_OPEN,
        OPENING,
        OPEN,
        CLOSING,
        CLOSED
    }

    public static r a(b bVar) {
        return b(bVar, null);
    }

    public static r b(b bVar, a aVar) {
        return new C3225b(bVar, aVar);
    }

    public abstract a c();

    public abstract b d();
}
