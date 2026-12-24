package p131i1;

/* JADX INFO: compiled from: Buffer.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f36798q;

    public final void h(int i10) {
        this.f36798q = i10 | this.f36798q;
    }

    public void j() {
        this.f36798q = 0;
    }

    protected final boolean k(int i10) {
        return (this.f36798q & i10) == i10;
    }

    public final boolean l() {
        return k(268435456);
    }

    public final boolean m() {
        return k(4);
    }

    public final boolean n() {
        return k(134217728);
    }

    public final boolean o() {
        return k(1);
    }

    public final boolean p() {
        return k(536870912);
    }

    public final void q(int i10) {
        this.f36798q = i10;
    }
}
