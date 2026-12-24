package p052d0;

import A.I;
import A.InterfaceC0626l0;
import A.InterfaceC0628m0;
import A.P0;
import A.T0;
import U.C1129x;
import androidx.camera.core.internal.compat.quirk.SurfaceProcessingQuirk;
import androidx.camera.video.internal.compat.quirk.VideoQualityQuirk;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: QualityValidatedEncoderProfilesProvider.java */
/* JADX INFO: loaded from: classes.dex */
public class d implements InterfaceC0626l0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Map<Integer, C1129x> f30705f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final InterfaceC0626l0 f30706c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final I f30707d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final T0 f30708e;

    static {
        HashMap map = new HashMap();
        f30705f = map;
        map.put(1, C1129x.f9310f);
        map.put(8, C1129x.f9308d);
        map.put(6, C1129x.f9307c);
        map.put(5, C1129x.f9306b);
        map.put(4, C1129x.f9305a);
        map.put(0, C1129x.f9309e);
    }

    public d(InterfaceC0626l0 interfaceC0626l0, I i10, T0 t10) {
        this.f30706c = interfaceC0626l0;
        this.f30707d = i10;
        this.f30708e = t10;
    }

    private boolean c(int i10) {
        C1129x c1129x = f30705f.get(Integer.valueOf(i10));
        if (c1129x == null) {
            return true;
        }
        for (VideoQualityQuirk videoQualityQuirk : this.f30708e.c(VideoQualityQuirk.class)) {
            if (videoQualityQuirk != null && videoQualityQuirk.f(this.f30707d, c1129x) && !d(videoQualityQuirk)) {
                return false;
            }
        }
        return true;
    }

    private static boolean d(P0 p10) {
        return (p10 instanceof SurfaceProcessingQuirk) && ((SurfaceProcessingQuirk) p10).a();
    }

    @Override // A.InterfaceC0626l0
    public boolean a(int i10) {
        return this.f30706c.a(i10) && c(i10);
    }

    @Override // A.InterfaceC0626l0
    public InterfaceC0628m0 b(int i10) {
        if (a(i10)) {
            return this.f30706c.b(i10);
        }
        return null;
    }
}
