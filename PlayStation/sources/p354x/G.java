package p354x;

/* JADX INFO: compiled from: FocusMeteringResult.java */
/* JADX INFO: loaded from: classes.dex */
public final class G {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f48454a;

    private G(boolean z10) {
        this.f48454a = z10;
    }

    public static G a(boolean z10) {
        return new G(z10);
    }

    public static G b() {
        return new G(false);
    }

    public boolean c() {
        return this.f48454a;
    }
}
