package p309u;

import A.g1;
import android.util.Size;
import androidx.camera.camera2.internal.compat.quirk.ExtraCroppingQuirk;
import androidx.camera.camera2.internal.compat.quirk.b;

/* JADX INFO: compiled from: MaxPreviewSize.java */
/* JADX INFO: loaded from: classes.dex */
public class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ExtraCroppingQuirk f46894a;

    public k() {
        this((ExtraCroppingQuirk) b.b(ExtraCroppingQuirk.class));
    }

    public Size a(Size size) {
        Size sizeG;
        ExtraCroppingQuirk extraCroppingQuirk = this.f46894a;
        return (extraCroppingQuirk == null || (sizeG = extraCroppingQuirk.g(g1.b.PRIV)) == null || sizeG.getWidth() * sizeG.getHeight() <= size.getWidth() * size.getHeight()) ? size : sizeG;
    }

    k(ExtraCroppingQuirk extraCroppingQuirk) {
        this.f46894a = extraCroppingQuirk;
    }
}
