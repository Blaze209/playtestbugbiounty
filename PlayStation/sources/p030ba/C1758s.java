package p030ba;

/* JADX INFO: renamed from: ba.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: InsufficientDataException.java */
/* JADX INFO: loaded from: classes2.dex */
class C1758s extends T {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final int f22277u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final int f22278v;

    public C1758s(int i10, int i11) {
        super(S.INSUFFICENT_DATA, "The end of the stream has been reached unexpectedly.");
        this.f22277u = i10;
        this.f22278v = i11;
    }

    public int b() {
        return this.f22278v;
    }
}
