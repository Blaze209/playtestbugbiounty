package p309u;

import A.T0;
import androidx.camera.camera2.internal.compat.quirk.CaptureSessionOnClosedNotCalledQuirk;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import p249q.U1;

/* JADX INFO: compiled from: ForceCloseCaptureSession.java */
/* JADX INFO: loaded from: classes.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CaptureSessionOnClosedNotCalledQuirk f46890a;

    /* JADX INFO: compiled from: ForceCloseCaptureSession.java */
    @FunctionalInterface
    public interface a {
        void a(U1 u10);
    }

    public h(T0 t10) {
        this.f46890a = (CaptureSessionOnClosedNotCalledQuirk) t10.b(CaptureSessionOnClosedNotCalledQuirk.class);
    }

    private void a(Set<U1> set) {
        for (U1 u10 : set) {
            u10.d().q(u10);
        }
    }

    private void b(Set<U1> set) {
        for (U1 u10 : set) {
            u10.d().r(u10);
        }
    }

    public void c(U1 u10, List<U1> list, List<U1> list2, a aVar) {
        U1 next;
        U1 next2;
        if (d()) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Iterator<U1> it = list.iterator();
            while (it.hasNext() && (next2 = it.next()) != u10) {
                linkedHashSet.add(next2);
            }
            b(linkedHashSet);
        }
        aVar.a(u10);
        if (d()) {
            LinkedHashSet linkedHashSet2 = new LinkedHashSet();
            Iterator<U1> it2 = list2.iterator();
            while (it2.hasNext() && (next = it2.next()) != u10) {
                linkedHashSet2.add(next);
            }
            a(linkedHashSet2);
        }
    }

    public boolean d() {
        return this.f46890a != null;
    }
}
