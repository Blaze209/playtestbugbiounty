package p309u;

import A.T0;
import androidx.camera.camera2.internal.compat.quirk.AutoFlashUnderExposedQuirk;

/* JADX INFO: compiled from: OverrideAeModeForStillCapture.java */
/* JADX INFO: loaded from: classes.dex */
public class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f46899a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f46900b = false;

    public n(T0 t10) {
        this.f46899a = t10.b(AutoFlashUnderExposedQuirk.class) != null;
    }

    public void a() {
        this.f46900b = false;
    }

    public void b() {
        this.f46900b = true;
    }

    public boolean c(int i10) {
        return this.f46900b && i10 == 0 && this.f46899a;
    }
}
