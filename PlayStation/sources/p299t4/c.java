package p299t4;

/* JADX INFO: compiled from: StateVerifier.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: compiled from: StateVerifier.java */
    private static class b extends c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private volatile boolean f46779a;

        b() {
            super();
        }

        @Override // p299t4.c
        public void b(boolean z10) {
            this.f46779a = z10;
        }

        @Override // p299t4.c
        public void c() {
            if (this.f46779a) {
                throw new IllegalStateException("Already released");
            }
        }
    }

    public static c a() {
        return new b();
    }

    abstract void b(boolean z10);

    public abstract void c();

    private c() {
    }
}
