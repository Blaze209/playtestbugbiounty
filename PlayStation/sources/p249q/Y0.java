package p249q;

import A.AbstractC0633p;
import A.C0635q;
import android.hardware.camera2.CameraCaptureSession;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: CaptureCallbackConverter.java */
/* JADX INFO: loaded from: classes.dex */
final class Y0 {
    static CameraCaptureSession.CaptureCallback a(AbstractC0633p abstractC0633p) {
        if (abstractC0633p == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        b(abstractC0633p, arrayList);
        return arrayList.size() == 1 ? (CameraCaptureSession.CaptureCallback) arrayList.get(0) : Z.a(arrayList);
    }

    static void b(AbstractC0633p abstractC0633p, List<CameraCaptureSession.CaptureCallback> list) {
        if (abstractC0633p instanceof C0635q.a) {
            Iterator<AbstractC0633p> it = ((C0635q.a) abstractC0633p).f().iterator();
            while (it.hasNext()) {
                b(it.next(), list);
            }
        } else if (abstractC0633p instanceof X0) {
            list.add(((X0) abstractC0633p).g());
        } else {
            list.add(new W0(abstractC0633p));
        }
    }
}
