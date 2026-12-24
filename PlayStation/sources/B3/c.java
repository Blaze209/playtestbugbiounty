package B3;

import K3.j;
import android.content.Context;

/* JADX INFO: compiled from: SystemReducedMotionOption.java */
/* JADX INFO: loaded from: classes.dex */
public class c implements b {
    @Override // B3.b
    public a a(Context context) {
        return (context == null || j.f(context) != 0.0f) ? a.STANDARD_MOTION : a.REDUCED_MOTION;
    }
}
