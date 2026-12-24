package p052d0;

import A.InterfaceC0626l0;
import A.InterfaceC0628m0;
import A.T0;
import android.util.Size;
import androidx.camera.video.internal.compat.quirk.StretchedVideoResolutionQuirk;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: QualityResolutionModifiedEncoderProfilesProvider.java */
/* JADX INFO: loaded from: classes.dex */
public class c implements InterfaceC0626l0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final InterfaceC0626l0 f30702c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final T0 f30703d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map<Integer, InterfaceC0628m0> f30704e = new HashMap();

    public c(InterfaceC0626l0 interfaceC0626l0, T0 t10) {
        this.f30702c = interfaceC0626l0;
        this.f30703d = t10;
    }

    private InterfaceC0628m0 c(InterfaceC0628m0 interfaceC0628m0, Size size) {
        ArrayList arrayList = new ArrayList();
        Iterator<InterfaceC0628m0.c> it = interfaceC0628m0.d().iterator();
        while (it.hasNext()) {
            arrayList.add(d(it.next(), size));
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return InterfaceC0628m0.b.h(interfaceC0628m0.a(), interfaceC0628m0.b(), interfaceC0628m0.c(), arrayList);
    }

    private static InterfaceC0628m0.c d(InterfaceC0628m0.c cVar, Size size) {
        return InterfaceC0628m0.c.a(cVar.e(), cVar.i(), cVar.c(), cVar.f(), size.getWidth(), size.getHeight(), cVar.j(), cVar.b(), cVar.d(), cVar.g());
    }

    private Size e(int i10) {
        for (StretchedVideoResolutionQuirk stretchedVideoResolutionQuirk : this.f30703d.c(StretchedVideoResolutionQuirk.class)) {
            if (stretchedVideoResolutionQuirk != null) {
                return stretchedVideoResolutionQuirk.g(i10);
            }
        }
        return null;
    }

    private InterfaceC0628m0 f(int i10) {
        InterfaceC0628m0 interfaceC0628m0C;
        if (this.f30704e.containsKey(Integer.valueOf(i10))) {
            return this.f30704e.get(Integer.valueOf(i10));
        }
        if (this.f30702c.a(i10)) {
            InterfaceC0628m0 interfaceC0628m0B = this.f30702c.b(i10);
            Objects.requireNonNull(interfaceC0628m0B);
            interfaceC0628m0C = interfaceC0628m0B;
            Size sizeE = e(i10);
            if (sizeE != null) {
                interfaceC0628m0C = c(interfaceC0628m0C, sizeE);
            }
        } else {
            interfaceC0628m0C = null;
        }
        this.f30704e.put(Integer.valueOf(i10), interfaceC0628m0C);
        return interfaceC0628m0C;
    }

    @Override // A.InterfaceC0626l0
    public boolean a(int i10) {
        return this.f30702c.a(i10) && f(i10) != null;
    }

    @Override // A.InterfaceC0626l0
    public InterfaceC0628m0 b(int i10) {
        return f(i10);
    }
}
