package p257q7;

/* JADX INFO: compiled from: ClientInfo.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class k {

    /* JADX INFO: compiled from: ClientInfo.java */
    public static abstract class a {
        public abstract k a();

        public abstract a b(p257q7.a aVar);

        public abstract a c(b bVar);
    }

    /* JADX INFO: compiled from: ClientInfo.java */
    public enum b {
        UNKNOWN(0),
        ANDROID_FIREBASE(23);


        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final int f45118q;

        b(int i10) {
            this.f45118q = i10;
        }
    }

    public static a a() {
        return new e.b();
    }

    public abstract p257q7.a b();

    public abstract b c();
}
