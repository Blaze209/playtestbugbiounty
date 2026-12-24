package p249q;

import A.AbstractC0616g0;
import A.InterfaceC0652z;
import A.X;
import A.Z;
import A.e1;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import android.view.Surface;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p309u.y;
import p339w.k;
import p354x.C3236g0;

/* JADX INFO: compiled from: Camera2CaptureRequestBuilder.java */
/* JADX INFO: loaded from: classes.dex */
class I0 {

    /* JADX INFO: compiled from: Camera2CaptureRequestBuilder.java */
    static class a {
        static CaptureRequest.Builder a(CameraDevice cameraDevice, TotalCaptureResult totalCaptureResult) {
            return cameraDevice.createReprocessCaptureRequest(totalCaptureResult);
        }
    }

    private static void a(X x10, CaptureRequest.Builder builder) {
        if (x10.e().equals(e1.f190a)) {
            return;
        }
        builder.set(CaptureRequest.CONTROL_AE_TARGET_FPS_RANGE, x10.e());
    }

    private static void b(CaptureRequest.Builder builder, Z z10) {
        k kVarD = k.a.e(z10).d();
        for (Z.a<?> aVar : kVarD.c()) {
            CaptureRequest.Key key = (CaptureRequest.Key) aVar.d();
            try {
                builder.set(key, kVarD.f(aVar));
            } catch (IllegalArgumentException unused) {
                C3236g0.c("Camera2CaptureRequestBuilder", "CaptureRequest.Key is not supported: " + key);
            }
        }
    }

    private static void c(CaptureRequest.Builder builder, int i10, y yVar) {
        for (Map.Entry<CaptureRequest.Key<?>, Object> entry : yVar.a(i10).entrySet()) {
            builder.set(entry.getKey(), entry.getValue());
        }
    }

    static void d(X x10, CaptureRequest.Builder builder) {
        if (x10.h() == 1 || x10.l() == 1) {
            builder.set(CaptureRequest.CONTROL_VIDEO_STABILIZATION_MODE, 0);
        } else if (x10.h() == 2) {
            builder.set(CaptureRequest.CONTROL_VIDEO_STABILIZATION_MODE, 2);
        } else if (x10.l() == 2) {
            builder.set(CaptureRequest.CONTROL_VIDEO_STABILIZATION_MODE, 1);
        }
    }

    public static CaptureRequest e(X x10, CameraDevice cameraDevice, Map<AbstractC0616g0, Surface> map, boolean z10, y yVar) throws CameraAccessException {
        CaptureRequest.Builder builderCreateCaptureRequest;
        if (cameraDevice == null) {
            return null;
        }
        List<Surface> listG = g(x10.i(), map);
        if (listG.isEmpty()) {
            return null;
        }
        InterfaceC0652z interfaceC0652zD = x10.d();
        if (x10.k() == 5 && interfaceC0652zD != null && (interfaceC0652zD.j() instanceof TotalCaptureResult)) {
            C3236g0.a("Camera2CaptureRequestBuilder", "createReprocessCaptureRequest");
            builderCreateCaptureRequest = a.a(cameraDevice, (TotalCaptureResult) interfaceC0652zD.j());
        } else {
            C3236g0.a("Camera2CaptureRequestBuilder", "createCaptureRequest");
            if (x10.k() == 5) {
                builderCreateCaptureRequest = cameraDevice.createCaptureRequest(z10 ? 1 : 2);
            } else {
                builderCreateCaptureRequest = cameraDevice.createCaptureRequest(x10.k());
            }
        }
        c(builderCreateCaptureRequest, x10.k(), yVar);
        a(x10, builderCreateCaptureRequest);
        d(x10, builderCreateCaptureRequest);
        Z zG = x10.g();
        Z.a<Integer> aVar = X.f86i;
        if (zG.b(aVar)) {
            builderCreateCaptureRequest.set(CaptureRequest.JPEG_ORIENTATION, (Integer) x10.g().f(aVar));
        }
        Z zG2 = x10.g();
        Z.a<Integer> aVar2 = X.f87j;
        if (zG2.b(aVar2)) {
            builderCreateCaptureRequest.set(CaptureRequest.JPEG_QUALITY, Byte.valueOf(((Integer) x10.g().f(aVar2)).byteValue()));
        }
        b(builderCreateCaptureRequest, x10.g());
        Iterator<Surface> it = listG.iterator();
        while (it.hasNext()) {
            builderCreateCaptureRequest.addTarget(it.next());
        }
        builderCreateCaptureRequest.setTag(x10.j());
        return builderCreateCaptureRequest.build();
    }

    public static CaptureRequest f(X x10, CameraDevice cameraDevice, y yVar) throws CameraAccessException {
        if (cameraDevice == null) {
            return null;
        }
        C3236g0.a("Camera2CaptureRequestBuilder", "template type = " + x10.k());
        CaptureRequest.Builder builderCreateCaptureRequest = cameraDevice.createCaptureRequest(x10.k());
        c(builderCreateCaptureRequest, x10.k(), yVar);
        a(x10, builderCreateCaptureRequest);
        b(builderCreateCaptureRequest, x10.g());
        return builderCreateCaptureRequest.build();
    }

    private static List<Surface> g(List<AbstractC0616g0> list, Map<AbstractC0616g0, Surface> map) {
        ArrayList arrayList = new ArrayList();
        Iterator<AbstractC0616g0> it = list.iterator();
        while (it.hasNext()) {
            Surface surface = map.get(it.next());
            if (surface == null) {
                throw new IllegalArgumentException("DeferrableSurface not in configuredSurfaceMap");
            }
            arrayList.add(surface);
        }
        return arrayList;
    }
}
