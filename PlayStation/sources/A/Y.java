package A;

/* JADX INFO: compiled from: CaptureStage.java */
/* JADX INFO: loaded from: classes.dex */
public interface Y {

    /* JADX INFO: compiled from: CaptureStage.java */
    public static final class a implements Y {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final X f111a = new X.a().h();

        @Override // A.Y
        public X a() {
            return this.f111a;
        }

        @Override // A.Y
        public int getId() {
            return 0;
        }
    }

    X a();

    int getId();
}
