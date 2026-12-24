package p169k9;

/* JADX INFO: compiled from: HeartBeatInfo.java */
/* JADX INFO: loaded from: classes2.dex */
public interface j {

    /* JADX INFO: compiled from: HeartBeatInfo.java */
    public enum a {
        NONE(0),
        SDK(1),
        GLOBAL(2),
        COMBINED(3);


        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final int f38170q;

        a(int i10) {
            this.f38170q = i10;
        }

        public int d() {
            return this.f38170q;
        }
    }

    a b(String str);
}
