package p309u;

import A.AbstractC0616g0;
import A.T0;
import androidx.camera.camera2.internal.compat.quirk.ConfigureSurfaceToSecondarySessionFailQuirk;
import androidx.camera.camera2.internal.compat.quirk.PreviewOrientationIncorrectQuirk;
import androidx.camera.camera2.internal.compat.quirk.TextureViewIsClosedQuirk;
import java.util.Iterator;
import java.util.List;
import p354x.C3236g0;

/* JADX INFO: compiled from: ForceCloseDeferrableSurface.java */
/* JADX INFO: loaded from: classes.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f46891a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f46892b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f46893c;

    public i(T0 t10, T0 t11) {
        this.f46891a = t11.a(TextureViewIsClosedQuirk.class);
        this.f46892b = t10.a(PreviewOrientationIncorrectQuirk.class);
        this.f46893c = t10.a(ConfigureSurfaceToSecondarySessionFailQuirk.class);
    }

    public void a(List<AbstractC0616g0> list) {
        if (!b() || list == null) {
            return;
        }
        Iterator<AbstractC0616g0> it = list.iterator();
        while (it.hasNext()) {
            it.next().d();
        }
        C3236g0.a("ForceCloseDeferrableSurface", "deferrableSurface closed");
    }

    public boolean b() {
        return this.f46891a || this.f46892b || this.f46893c;
    }
}
