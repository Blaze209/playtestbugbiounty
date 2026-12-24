package A;

import android.content.Context;
import android.util.Pair;
import android.util.Size;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: CameraDeviceSurfaceManager.java */
/* JADX INFO: loaded from: classes.dex */
public interface G {

    /* JADX INFO: compiled from: CameraDeviceSurfaceManager.java */
    public interface a {
        G a(Context context, Object obj, Set<String> set);
    }

    g1 a(int i10, String str, int i11, Size size);

    Pair<Map<q1<?>, e1>, Map<AbstractC0603a, e1>> b(int i10, String str, List<AbstractC0603a> list, Map<q1<?>, List<Size>> map, boolean z10, boolean z11);
}
