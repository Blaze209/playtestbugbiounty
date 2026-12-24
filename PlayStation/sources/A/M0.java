package A;

import android.util.Size;
import android.view.Surface;

/* JADX INFO: compiled from: OutputSurface.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class M0 {
    public static M0 a(Surface surface, Size size, int i10) {
        return new C0619i(surface, size, i10);
    }

    public abstract int b();

    public abstract Size c();

    public abstract Surface d();
}
