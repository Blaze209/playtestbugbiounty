package p309u;

import A.g1;
import android.util.Size;
import androidx.camera.camera2.internal.compat.quirk.ExtraCroppingQuirk;
import androidx.camera.camera2.internal.compat.quirk.b;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: ResolutionCorrector.java */
/* JADX INFO: loaded from: classes.dex */
public class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ExtraCroppingQuirk f46910a;

    public t() {
        this((ExtraCroppingQuirk) b.b(ExtraCroppingQuirk.class));
    }

    public List<Size> a(g1.b bVar, List<Size> list) {
        Size sizeG;
        ExtraCroppingQuirk extraCroppingQuirk = this.f46910a;
        if (extraCroppingQuirk == null || (sizeG = extraCroppingQuirk.g(bVar)) == null) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(sizeG);
        for (Size size : list) {
            if (!size.equals(sizeG)) {
                arrayList.add(size);
            }
        }
        return arrayList;
    }

    t(ExtraCroppingQuirk extraCroppingQuirk) {
        this.f46910a = extraCroppingQuirk;
    }
}
