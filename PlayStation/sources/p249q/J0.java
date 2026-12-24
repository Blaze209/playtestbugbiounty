package p249q;

import A.AbstractC0603a;
import A.G;
import A.e1;
import A.g1;
import A.q1;
import android.content.Context;
import android.media.CamcorderProfile;
import android.util.Pair;
import android.util.Size;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p264r.O;
import p340w0.f;

/* JADX INFO: compiled from: Camera2DeviceSurfaceManager.java */
/* JADX INFO: loaded from: classes.dex */
public final class J0 implements G {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, T1> f44004a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InterfaceC3076f f44005b;

    /* JADX INFO: compiled from: Camera2DeviceSurfaceManager.java */
    class a implements InterfaceC3076f {
        a() {
        }

        @Override // p249q.InterfaceC3076f
        public CamcorderProfile a(int i10, int i11) {
            return CamcorderProfile.get(i10, i11);
        }

        @Override // p249q.InterfaceC3076f
        public boolean b(int i10, int i11) {
            return CamcorderProfile.hasProfile(i10, i11);
        }
    }

    public J0(Context context, Object obj, Set<String> set) {
        this(context, new a(), obj, set);
    }

    private void c(Context context, O o10, Set<String> set) {
        f.g(context);
        for (String str : set) {
            this.f44004a.put(str, new T1(context, str, o10, this.f44005b));
        }
    }

    @Override // A.G
    public g1 a(int i10, String str, int i11, Size size) {
        T1 t10 = this.f44004a.get(str);
        if (t10 != null) {
            return t10.M(i10, i11, size);
        }
        return null;
    }

    @Override // A.G
    public Pair<Map<q1<?>, e1>, Map<AbstractC0603a, e1>> b(int i10, String str, List<AbstractC0603a> list, Map<q1<?>, List<Size>> map, boolean z10, boolean z11) {
        f.b(!map.isEmpty(), "No new use cases to be bound.");
        T1 t10 = this.f44004a.get(str);
        if (t10 != null) {
            return t10.A(i10, list, map, z10, z11);
        }
        throw new IllegalArgumentException("No such camera id in supported combination list: " + str);
    }

    J0(Context context, InterfaceC3076f interfaceC3076f, Object obj, Set<String> set) {
        this.f44004a = new HashMap();
        f.g(interfaceC3076f);
        this.f44005b = interfaceC3076f;
        c(context, obj instanceof O ? (O) obj : O.a(context), set);
    }
}
