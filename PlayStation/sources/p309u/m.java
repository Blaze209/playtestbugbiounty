package p309u;

import android.util.Size;
import androidx.camera.camera2.internal.compat.quirk.ExtraSupportedOutputSizeQuirk;
import androidx.camera.camera2.internal.compat.quirk.b;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import p354x.C3236g0;

/* JADX INFO: compiled from: OutputSizesCorrector.java */
/* JADX INFO: loaded from: classes.dex */
public class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f46896a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ExtraSupportedOutputSizeQuirk f46897b = (ExtraSupportedOutputSizeQuirk) b.b(ExtraSupportedOutputSizeQuirk.class);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final e f46898c;

    public m(String str) {
        this.f46896a = str;
        this.f46898c = new e(str);
    }

    private void a(List<Size> list, int i10) {
        ExtraSupportedOutputSizeQuirk extraSupportedOutputSizeQuirk = this.f46897b;
        if (extraSupportedOutputSizeQuirk == null) {
            return;
        }
        Size[] sizeArrG = extraSupportedOutputSizeQuirk.g(i10);
        if (sizeArrG.length > 0) {
            list.addAll(Arrays.asList(sizeArrG));
        }
    }

    private void c(List<Size> list, int i10) {
        List<Size> listA = this.f46898c.a(i10);
        if (listA.isEmpty()) {
            return;
        }
        list.removeAll(listA);
    }

    public Size[] b(Size[] sizeArr, int i10) {
        ArrayList arrayList = new ArrayList(Arrays.asList(sizeArr));
        a(arrayList, i10);
        c(arrayList, i10);
        if (arrayList.isEmpty()) {
            C3236g0.l("OutputSizesCorrector", "Sizes array becomes empty after excluding problematic output sizes.");
        }
        return (Size[]) arrayList.toArray(new Size[0]);
    }
}
