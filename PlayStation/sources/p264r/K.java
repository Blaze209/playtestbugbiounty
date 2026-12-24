package p264r;

import android.hardware.camera2.CameraDevice;
import android.os.Handler;
import android.view.Surface;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p279s.k;
import p279s.q;
import p340w0.f;
import p354x.C3236g0;

/* JADX INFO: compiled from: CameraDeviceCompatBaseImpl.java */
/* JADX INFO: loaded from: classes.dex */
class K implements C.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final CameraDevice f45356a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Object f45357b;

    /* JADX INFO: compiled from: CameraDeviceCompatBaseImpl.java */
    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Handler f45358a;

        a(Handler handler) {
            this.f45358a = handler;
        }
    }

    K(CameraDevice cameraDevice, Object obj) {
        this.f45356a = (CameraDevice) f.g(cameraDevice);
        this.f45357b = obj;
    }

    private static void b(CameraDevice cameraDevice, List<k> list) {
        String id2 = cameraDevice.getId();
        Iterator<k> it = list.iterator();
        while (it.hasNext()) {
            String strC = it.next().c();
            if (strC != null && !strC.isEmpty()) {
                C3236g0.l("CameraDeviceCompat", "Camera " + id2 + ": Camera doesn't support physicalCameraId " + strC + ". Ignoring.");
            }
        }
    }

    static void c(CameraDevice cameraDevice, q qVar) {
        f.g(cameraDevice);
        f.g(qVar);
        f.g(qVar.e());
        List<k> listC = qVar.c();
        if (listC == null) {
            throw new IllegalArgumentException("Invalid output configurations");
        }
        if (qVar.a() == null) {
            throw new IllegalArgumentException("Invalid executor");
        }
        b(cameraDevice, listC);
    }

    static List<Surface> d(List<k> list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<k> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().d());
        }
        return arrayList;
    }
}
