package p052d0;

import A.I;
import A.InterfaceC0626l0;
import A.InterfaceC0628m0;
import A.T0;
import androidx.camera.video.internal.compat.quirk.ExtraSupportedQualityQuirk;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p020b0.p0;
import p020b0.r0;
import p189m.a;
import p340w0.f;

/* JADX INFO: compiled from: QualityAddedEncoderProfilesProvider.java */
/* JADX INFO: loaded from: classes.dex */
public class b implements InterfaceC0626l0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final InterfaceC0626l0 f30700c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Map<Integer, InterfaceC0628m0> f30701d;

    public b(InterfaceC0626l0 interfaceC0626l0, T0 t10, I i10, a<p0, r0> aVar) {
        this.f30700c = interfaceC0626l0;
        List listC = t10.c(ExtraSupportedQualityQuirk.class);
        if (listC.isEmpty()) {
            return;
        }
        f.i(listC.size() == 1);
        Map<Integer, InterfaceC0628m0> mapG = ((ExtraSupportedQualityQuirk) listC.get(0)).g(i10, interfaceC0626l0, aVar);
        if (mapG != null) {
            this.f30701d = new HashMap(mapG);
        }
    }

    private InterfaceC0628m0 c(int i10) {
        Map<Integer, InterfaceC0628m0> map = this.f30701d;
        return (map == null || !map.containsKey(Integer.valueOf(i10))) ? this.f30700c.b(i10) : this.f30701d.get(Integer.valueOf(i10));
    }

    @Override // A.InterfaceC0626l0
    public boolean a(int i10) {
        return c(i10) != null;
    }

    @Override // A.InterfaceC0626l0
    public InterfaceC0628m0 b(int i10) {
        return c(i10);
    }
}
