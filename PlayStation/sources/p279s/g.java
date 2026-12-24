package p279s;

import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.DynamicRangeProfiles;
import android.os.Build;
import java.util.Set;
import p264r.B;
import p340w0.f;
import p354x.C;

/* JADX INFO: compiled from: DynamicRangesCompat.java */
/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f45893a;

    /* JADX INFO: compiled from: DynamicRangesCompat.java */
    interface a {
        DynamicRangeProfiles a();

        Set<C> b();

        Set<C> c(C c10);
    }

    g(a aVar) {
        this.f45893a = aVar;
    }

    public static g a(B b10) {
        g gVarE = Build.VERSION.SDK_INT >= 33 ? e(f.a(b10.a(CameraCharacteristics.REQUEST_AVAILABLE_DYNAMIC_RANGE_PROFILES))) : null;
        return gVarE == null ? i.f45895a : gVarE;
    }

    public static g e(DynamicRangeProfiles dynamicRangeProfiles) {
        if (dynamicRangeProfiles == null) {
            return null;
        }
        f.j(Build.VERSION.SDK_INT >= 33, "DynamicRangeProfiles can only be converted to DynamicRangesCompat on API 33 or higher.");
        return new g(new h(dynamicRangeProfiles));
    }

    public Set<C> b(C c10) {
        return this.f45893a.c(c10);
    }

    public Set<C> c() {
        return this.f45893a.b();
    }

    public DynamicRangeProfiles d() {
        f.j(Build.VERSION.SDK_INT >= 33, "DynamicRangesCompat can only be converted to DynamicRangeProfiles on API 33 or higher.");
        return this.f45893a.a();
    }
}
