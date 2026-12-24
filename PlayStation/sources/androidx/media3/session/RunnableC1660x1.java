package androidx.media3.session;

/* JADX INFO: renamed from: androidx.media3.session.x1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC1660x1 implements Runnable {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ C1658x f19877q;

    public /* synthetic */ RunnableC1660x1(C1658x c1658x) {
        this.f19877q = c1658x;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f19877q.release();
    }
}
