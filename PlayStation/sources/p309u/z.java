package p309u;

import A.AbstractC0616g0;
import A.X;
import android.hardware.camera2.CaptureRequest;
import androidx.camera.camera2.internal.compat.quirk.TorchIsClosedAfterImageCapturingQuirk;
import androidx.camera.camera2.internal.compat.quirk.b;
import java.util.Iterator;
import java.util.List;
import p234p.a;

/* JADX INFO: compiled from: TorchStateReset.java */
/* JADX INFO: loaded from: classes.dex */
public class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f46918a;

    public z() {
        this.f46918a = b.b(TorchIsClosedAfterImageCapturingQuirk.class) != null;
    }

    public X a(X x10) {
        X.a aVar = new X.a();
        aVar.v(x10.k());
        Iterator<AbstractC0616g0> it = x10.i().iterator();
        while (it.hasNext()) {
            aVar.f(it.next());
        }
        aVar.e(x10.g());
        a.C0479a c0479a = new a.C0479a();
        c0479a.f(CaptureRequest.FLASH_MODE, 0);
        aVar.e(c0479a.a());
        return aVar.h();
    }

    public boolean b(List<CaptureRequest> list, boolean z10) {
        if (!this.f46918a || !z10) {
            return false;
        }
        Iterator<CaptureRequest> it = list.iterator();
        while (it.hasNext()) {
            Integer num = (Integer) it.next().get(CaptureRequest.FLASH_MODE);
            if (num != null && num.intValue() == 2) {
                return true;
            }
        }
        return false;
    }
}
