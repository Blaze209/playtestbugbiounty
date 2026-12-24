package A;

import android.util.Size;
import android.view.Surface;

/* JADX INFO: renamed from: A.w0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ImmediateSurface.java */
/* JADX INFO: loaded from: classes.dex */
public final class C0647w0 extends AbstractC0616g0 {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final Surface f407o;

    public C0647w0(Surface surface, Size size, int i10) {
        super(size, i10);
        this.f407o = surface;
    }

    @Override // A.AbstractC0616g0
    public com.google.common.util.concurrent.q<Surface> r() {
        return F.n.p(this.f407o);
    }

    public C0647w0(Surface surface) {
        this.f407o = surface;
    }
}
