package p264r;

import android.hardware.camera2.params.StreamConfigurationMap;
import android.util.Size;
import java.util.HashMap;
import java.util.Map;
import p309u.m;
import p354x.C3236g0;

/* JADX INFO: compiled from: StreamConfigurationMapCompat.java */
/* JADX INFO: loaded from: classes.dex */
public class U {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f45374a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final m f45375b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<Integer, Size[]> f45376c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map<Integer, Size[]> f45377d = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map<Class<?>, Size[]> f45378e = new HashMap();

    /* JADX INFO: compiled from: StreamConfigurationMapCompat.java */
    interface a {
        StreamConfigurationMap a();

        Size[] b(int i10);

        Size[] c(int i10);

        int[] d();
    }

    private U(StreamConfigurationMap streamConfigurationMap, m mVar) {
        this.f45374a = new V(streamConfigurationMap);
        this.f45375b = mVar;
    }

    static U e(StreamConfigurationMap streamConfigurationMap, m mVar) {
        return new U(streamConfigurationMap, mVar);
    }

    public Size[] a(int i10) {
        if (this.f45377d.containsKey(Integer.valueOf(i10))) {
            if (this.f45377d.get(Integer.valueOf(i10)) == null) {
                return null;
            }
            return (Size[]) this.f45377d.get(Integer.valueOf(i10)).clone();
        }
        Size[] sizeArrB = this.f45374a.b(i10);
        if (sizeArrB != null && sizeArrB.length > 0) {
            sizeArrB = this.f45375b.b(sizeArrB, i10);
        }
        this.f45377d.put(Integer.valueOf(i10), sizeArrB);
        if (sizeArrB != null) {
            return (Size[]) sizeArrB.clone();
        }
        return null;
    }

    public int[] b() {
        int[] iArrD = this.f45374a.d();
        if (iArrD == null) {
            return null;
        }
        return (int[]) iArrD.clone();
    }

    public Size[] c(int i10) {
        if (this.f45376c.containsKey(Integer.valueOf(i10))) {
            if (this.f45376c.get(Integer.valueOf(i10)) == null) {
                return null;
            }
            return (Size[]) this.f45376c.get(Integer.valueOf(i10)).clone();
        }
        Size[] sizeArrC = this.f45374a.c(i10);
        if (sizeArrC != null && sizeArrC.length != 0) {
            Size[] sizeArrB = this.f45375b.b(sizeArrC, i10);
            this.f45376c.put(Integer.valueOf(i10), sizeArrB);
            return (Size[]) sizeArrB.clone();
        }
        C3236g0.l("StreamConfigurationMapCompat", "Retrieved output sizes array is null or empty for format " + i10);
        return sizeArrC;
    }

    public StreamConfigurationMap d() {
        return this.f45374a.a();
    }
}
