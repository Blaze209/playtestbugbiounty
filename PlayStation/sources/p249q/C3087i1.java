package p249q;

import A.Z;
import android.graphics.Rect;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import androidx.concurrent.futures.c;
import p234p.a;
import p264r.B;
import p340w0.f;
import p354x.InterfaceC3241j;

/* JADX INFO: renamed from: q.i1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CropRegionZoomImpl.java */
/* JADX INFO: loaded from: classes.dex */
final class C3087i1 implements r2.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final B f44406a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private c.a<Void> f44408c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Rect f44407b = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Rect f44409d = null;

    C3087i1(B b10) {
        this.f44406a = b10;
    }

    private static Rect h(Rect rect, float f10) {
        float fWidth = rect.width() / f10;
        float fHeight = rect.height() / f10;
        float fWidth2 = (rect.width() - fWidth) / 2.0f;
        float fHeight2 = (rect.height() - fHeight) / 2.0f;
        return new Rect((int) fWidth2, (int) fHeight2, (int) (fWidth2 + fWidth), (int) (fHeight2 + fHeight));
    }

    private Rect i() {
        return (Rect) f.g((Rect) this.f44406a.a(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE));
    }

    @Override // q.r2.b
    public void a(TotalCaptureResult totalCaptureResult) {
        if (this.f44408c != null) {
            CaptureRequest request = totalCaptureResult.getRequest();
            Rect rect = request == null ? null : (Rect) request.get(CaptureRequest.SCALER_CROP_REGION);
            Rect rect2 = this.f44409d;
            if (rect2 == null || !rect2.equals(rect)) {
                return;
            }
            this.f44408c.c(null);
            this.f44408c = null;
            this.f44409d = null;
        }
    }

    @Override // q.r2.b
    public void b(float f10, c.a<Void> aVar) {
        this.f44407b = h(i(), f10);
        c.a<Void> aVar2 = this.f44408c;
        if (aVar2 != null) {
            aVar2.f(new InterfaceC3241j.a("There is a new zoomRatio being set"));
        }
        this.f44409d = this.f44407b;
        this.f44408c = aVar;
    }

    @Override // q.r2.b
    public float c() {
        Float f10 = (Float) this.f44406a.a(CameraCharacteristics.SCALER_AVAILABLE_MAX_DIGITAL_ZOOM);
        if (f10 == null) {
            return 1.0f;
        }
        return f10.floatValue() < d() ? d() : f10.floatValue();
    }

    @Override // q.r2.b
    public float d() {
        return 1.0f;
    }

    @Override // q.r2.b
    public Rect e() {
        Rect rect = this.f44407b;
        return rect != null ? rect : i();
    }

    @Override // q.r2.b
    public void f(a.C0479a c0479a) {
        Rect rect = this.f44407b;
        if (rect != null) {
            c0479a.g(CaptureRequest.SCALER_CROP_REGION, rect, Z.c.REQUIRED);
        }
    }

    @Override // q.r2.b
    public void g() {
        this.f44409d = null;
        this.f44407b = null;
        c.a<Void> aVar = this.f44408c;
        if (aVar != null) {
            aVar.f(new InterfaceC3241j.a("Camera is not active."));
            this.f44408c = null;
        }
    }
}
