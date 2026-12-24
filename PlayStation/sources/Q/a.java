package Q;

/* JADX INFO: compiled from: AutoValue_Version.java */
/* JADX INFO: loaded from: classes.dex */
final class a extends e {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final int f7446A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final int f7447B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final String f7448C;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final int f7449z;

    a(int i10, int i11, int i12, String str) {
        this.f7449z = i10;
        this.f7446A = i11;
        this.f7447B = i12;
        if (str == null) {
            throw new NullPointerException("Null description");
        }
        this.f7448C = str;
    }

    @Override // Q.e
    String h() {
        return this.f7448C;
    }

    @Override // Q.e
    public int j() {
        return this.f7449z;
    }

    @Override // Q.e
    int k() {
        return this.f7446A;
    }

    @Override // Q.e
    int l() {
        return this.f7447B;
    }
}
