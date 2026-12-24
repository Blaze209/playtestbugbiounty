package p249q;

import A.Z;
import android.graphics.Rect;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import android.util.Range;
import androidx.concurrent.futures.c;
import p234p.a;
import p264r.B;
import p279s.b;
import p340w0.f;
import p354x.InterfaceC3241j;

/* JADX INFO: renamed from: q.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AndroidRZoomImpl.java */
/* JADX INFO: loaded from: classes.dex */
final class C3067c implements r2.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final B f44272a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Range<Float> f44273b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private c.a<Void> f44275d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f44277f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f44274c = 1.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f44276e = 1.0f;

    C3067c(B b10) {
        this.f44277f = false;
        this.f44272a = b10;
        this.f44273b = (Range) b10.a(CameraCharacteristics.CONTROL_ZOOM_RATIO_RANGE);
        this.f44277f = b10.f();
    }

    @Override // q.r2.b
    public void a(TotalCaptureResult totalCaptureResult) {
        if (this.f44275d != null) {
            CaptureRequest request = totalCaptureResult.getRequest();
            Float f10 = request == null ? null : (Float) request.get(CaptureRequest.CONTROL_ZOOM_RATIO);
            if (f10 == null) {
                return;
            }
            if (this.f44276e == f10.floatValue()) {
                this.f44275d.c(null);
                this.f44275d = null;
            }
        }
    }

    @Override // q.r2.b
    public void b(float f10, c.a<Void> aVar) {
        this.f44274c = f10;
        c.a<Void> aVar2 = this.f44275d;
        if (aVar2 != null) {
            aVar2.f(new InterfaceC3241j.a("There is a new zoomRatio being set"));
        }
        this.f44276e = this.f44274c;
        this.f44275d = aVar;
    }

    @Override // q.r2.b
    public float c() {
        return ((Float) this.f44273b.getUpper()).floatValue();
    }

    @Override // q.r2.b
    public float d() {
        return ((Float) this.f44273b.getLower()).floatValue();
    }

    @Override // q.r2.b
    public Rect e() {
        return (Rect) f.g((Rect) this.f44272a.a(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE));
    }

    @Override // q.r2.b
    public void f(a.C0479a c0479a) {
        CaptureRequest.Key key = CaptureRequest.CONTROL_ZOOM_RATIO;
        Float fValueOf = Float.valueOf(this.f44274c);
        Z.c cVar = Z.c.REQUIRED;
        c0479a.g(key, fValueOf, cVar);
        if (this.f44277f) {
            b.a(c0479a, cVar);
        }
    }

    @Override // q.r2.b
    public void g() {
        this.f44274c = 1.0f;
        c.a<Void> aVar = this.f44275d;
        if (aVar != null) {
            aVar.f(new InterfaceC3241j.a("Camera is not active."));
            this.f44275d = null;
        }
    }
}
