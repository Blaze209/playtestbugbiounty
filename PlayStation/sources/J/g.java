package J;

import A.AbstractC0616g0;
import A.Z0;
import android.media.MediaCodec;
import androidx.camera.core.internal.compat.quirk.SurfaceOrderQuirk;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import p354x.r0;

/* JADX INFO: compiled from: SurfaceSorter.java */
/* JADX INFO: loaded from: classes.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f4096a;

    public g() {
        this.f4096a = androidx.camera.core.internal.compat.quirk.a.b(SurfaceOrderQuirk.class) != null;
    }

    private int b(AbstractC0616g0 abstractC0616g0) {
        if (abstractC0616g0.g() == MediaCodec.class) {
            return 2;
        }
        return abstractC0616g0.g() == r0.class ? 0 : 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ int c(Z0.f fVar, Z0.f fVar2) {
        return b(fVar.f()) - b(fVar2.f());
    }

    public void d(List<Z0.f> list) {
        if (this.f4096a) {
            Collections.sort(list, new Comparator() { // from class: J.f
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return this.f4095q.c((Z0.f) obj, (Z0.f) obj2);
                }
            });
        }
    }
}
