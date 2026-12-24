package p249q;

import A.InterfaceC0626l0;
import A.InterfaceC0628m0;
import A.T0;
import android.media.CamcorderProfile;
import android.media.EncoderProfiles;
import android.os.Build;
import android.util.Size;
import androidx.camera.camera2.internal.compat.quirk.CamcorderProfileResolutionQuirk;
import androidx.camera.camera2.internal.compat.quirk.InvalidVideoProfilesQuirk;
import androidx.camera.camera2.internal.compat.quirk.b;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p354x.C3236g0;

/* JADX INFO: compiled from: Camera2EncoderProfilesProvider.java */
/* JADX INFO: loaded from: classes.dex */
public class K0 implements InterfaceC0626l0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f44019c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f44020d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f44021e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Map<Integer, InterfaceC0628m0> f44022f = new HashMap();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final T0 f44023g;

    /* JADX INFO: compiled from: Camera2EncoderProfilesProvider.java */
    static class a {
        static EncoderProfiles a(String str, int i10) {
            return CamcorderProfile.getAll(str, i10);
        }
    }

    public K0(String str, T0 t10) {
        boolean z10;
        int i10;
        this.f44020d = str;
        try {
            i10 = Integer.parseInt(str);
            z10 = true;
        } catch (NumberFormatException unused) {
            C3236g0.l("Camera2EncoderProfilesProvider", "Camera id is not an integer: " + str + ", unable to create Camera2EncoderProfilesProvider");
            z10 = false;
            i10 = -1;
        }
        this.f44019c = z10;
        this.f44021e = i10;
        this.f44023g = t10;
    }

    private InterfaceC0628m0 c(int i10) {
        CamcorderProfile camcorderProfile;
        try {
            camcorderProfile = CamcorderProfile.get(this.f44021e, i10);
        } catch (RuntimeException e10) {
            C3236g0.m("Camera2EncoderProfilesProvider", "Unable to get CamcorderProfile by quality: " + i10, e10);
            camcorderProfile = null;
        }
        if (camcorderProfile != null) {
            return C.a.a(camcorderProfile);
        }
        return null;
    }

    private InterfaceC0628m0 d() {
        Iterator<Integer> it = InterfaceC0626l0.f276b.iterator();
        while (it.hasNext()) {
            InterfaceC0628m0 interfaceC0628m0B = b(it.next().intValue());
            if (interfaceC0628m0B != null) {
                return interfaceC0628m0B;
            }
        }
        return null;
    }

    private InterfaceC0628m0 e() {
        for (int size = InterfaceC0626l0.f276b.size() - 1; size >= 0; size--) {
            InterfaceC0628m0 interfaceC0628m0B = b(size);
            if (interfaceC0628m0B != null) {
                return interfaceC0628m0B;
            }
        }
        return null;
    }

    private InterfaceC0628m0 f(int i10) {
        if (Build.VERSION.SDK_INT >= 31) {
            EncoderProfiles encoderProfilesA = a.a(this.f44020d, i10);
            if (encoderProfilesA == null) {
                return null;
            }
            if (b.b(InvalidVideoProfilesQuirk.class) != null) {
                C3236g0.a("Camera2EncoderProfilesProvider", "EncoderProfiles contains invalid video profiles, use CamcorderProfile to create EncoderProfilesProxy.");
            } else {
                try {
                    return C.a.b(encoderProfilesA);
                } catch (NullPointerException e10) {
                    C3236g0.m("Camera2EncoderProfilesProvider", "Failed to create EncoderProfilesProxy, EncoderProfiles might  contain invalid video profiles. Use CamcorderProfile instead.", e10);
                }
            }
        }
        return c(i10);
    }

    private boolean g(InterfaceC0628m0 interfaceC0628m0) {
        CamcorderProfileResolutionQuirk camcorderProfileResolutionQuirk = (CamcorderProfileResolutionQuirk) this.f44023g.b(CamcorderProfileResolutionQuirk.class);
        if (camcorderProfileResolutionQuirk == null) {
            return true;
        }
        List<InterfaceC0628m0.c> listD = interfaceC0628m0.d();
        if (listD.isEmpty()) {
            return true;
        }
        InterfaceC0628m0.c cVar = listD.get(0);
        return camcorderProfileResolutionQuirk.g().contains(new Size(cVar.k(), cVar.h()));
    }

    @Override // A.InterfaceC0626l0
    public boolean a(int i10) {
        return this.f44019c && b(i10) != null;
    }

    @Override // A.InterfaceC0626l0
    public InterfaceC0628m0 b(int i10) {
        InterfaceC0628m0 interfaceC0628m0E = null;
        if (!this.f44019c || !CamcorderProfile.hasProfile(this.f44021e, i10)) {
            return null;
        }
        if (this.f44022f.containsKey(Integer.valueOf(i10))) {
            return this.f44022f.get(Integer.valueOf(i10));
        }
        InterfaceC0628m0 interfaceC0628m0F = f(i10);
        if (interfaceC0628m0F == null || g(interfaceC0628m0F)) {
            interfaceC0628m0E = interfaceC0628m0F;
        } else if (i10 == 1) {
            interfaceC0628m0E = d();
        } else if (i10 == 0) {
            interfaceC0628m0E = e();
        }
        this.f44022f.put(Integer.valueOf(i10), interfaceC0628m0E);
        return interfaceC0628m0E;
    }
}
