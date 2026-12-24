package I1;

import p037c1.C;

/* JADX INFO: compiled from: AviMainHeaderChunk.java */
/* JADX INFO: loaded from: classes.dex */
final class c implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3603a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3604b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f3605c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f3606d;

    private c(int i10, int i11, int i12, int i13) {
        this.f3603a = i10;
        this.f3604b = i11;
        this.f3605c = i12;
        this.f3606d = i13;
    }

    public static c b(C c10) {
        int iU = c10.u();
        c10.V(8);
        int iU2 = c10.u();
        int iU3 = c10.u();
        c10.V(4);
        int iU4 = c10.u();
        c10.V(12);
        return new c(iU, iU2, iU3, iU4);
    }

    public boolean a() {
        return (this.f3604b & 16) == 16;
    }

    @Override // I1.a
    public int getType() {
        return 1751742049;
    }
}
