package p249q;

import A.AbstractC0616g0;
import A.AbstractC0633p;
import A.C0647w0;
import A.InterfaceC0645v0;
import A.Z0;
import D.e;
import K.c;
import K.f;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.InputConfiguration;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.media.Image;
import android.media.ImageWriter;
import android.util.Size;
import android.view.Surface;
import androidx.camera.camera2.internal.compat.quirk.ZslDisablerQuirk;
import androidx.camera.camera2.internal.compat.quirk.b;
import androidx.camera.core.n;
import androidx.camera.core.p;
import androidx.camera.core.q;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import p264r.B;
import p354x.C3236g0;

/* JADX INFO: compiled from: ZslControlImpl.java */
/* JADX INFO: loaded from: classes.dex */
final class x2 implements t2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final B f44570a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final f f44571b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f44572c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f44573d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f44574e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f44575f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    q f44576g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private AbstractC0633p f44577h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private AbstractC0616g0 f44578i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    ImageWriter f44579j;

    x2(B b10) {
        this.f44574e = false;
        this.f44575f = false;
        this.f44570a = b10;
        this.f44574e = y2.a(b10, 4);
        this.f44575f = b.b(ZslDisablerQuirk.class) != null;
        this.f44571b = new f(3, new c.a() { // from class: q.u2
            @Override // K.c.a
            public final void a(Object obj) {
                ((n) obj).close();
            }
        });
    }

    private void j() {
        f fVar = this.f44571b;
        while (!fVar.isEmpty()) {
            fVar.a().close();
        }
        AbstractC0616g0 abstractC0616g0 = this.f44578i;
        if (abstractC0616g0 != null) {
            q qVar = this.f44576g;
            if (qVar != null) {
                abstractC0616g0.k().d(new w2(qVar), E.c.e());
                this.f44576g = null;
            }
            abstractC0616g0.d();
            this.f44578i = null;
        }
        ImageWriter imageWriter = this.f44579j;
        if (imageWriter != null) {
            imageWriter.close();
            this.f44579j = null;
        }
    }

    private Map<Integer, Size> k(B b10) {
        StreamConfigurationMap streamConfigurationMap;
        try {
            streamConfigurationMap = (StreamConfigurationMap) b10.a(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
        } catch (AssertionError e10) {
            C3236g0.c("ZslControlImpl", "Failed to retrieve StreamConfigurationMap, error = " + e10.getMessage());
            streamConfigurationMap = null;
        }
        if (streamConfigurationMap == null || streamConfigurationMap.getInputFormats() == null) {
            return new HashMap();
        }
        HashMap map = new HashMap();
        for (int i10 : streamConfigurationMap.getInputFormats()) {
            Size[] inputSizes = streamConfigurationMap.getInputSizes(i10);
            if (inputSizes != null) {
                Arrays.sort(inputSizes, new e(true));
                map.put(Integer.valueOf(i10), inputSizes[0]);
            }
        }
        return map;
    }

    private boolean l(B b10, int i10) {
        int[] validOutputFormatsForInput;
        StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) b10.a(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
        if (streamConfigurationMap == null || (validOutputFormatsForInput = streamConfigurationMap.getValidOutputFormatsForInput(i10)) == null) {
            return false;
        }
        for (int i11 : validOutputFormatsForInput) {
            if (i11 == 256) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void m(InterfaceC0645v0 interfaceC0645v0) {
        try {
            n nVarB = interfaceC0645v0.b();
            if (nVarB != null) {
                this.f44571b.b(nVarB);
            }
        } catch (IllegalStateException e10) {
            C3236g0.c("ZslControlImpl", "Failed to acquire latest image IllegalStateException = " + e10.getMessage());
        }
    }

    @Override // p249q.t2
    public void a(Z0.b bVar) {
        j();
        if (this.f44572c) {
            bVar.z(1);
            return;
        }
        if (this.f44575f) {
            bVar.z(1);
            return;
        }
        Map<Integer, Size> mapK = k(this.f44570a);
        if (!this.f44574e || mapK.isEmpty() || !mapK.containsKey(34) || !l(this.f44570a, 34)) {
            bVar.z(1);
            return;
        }
        Size size = mapK.get(34);
        p pVar = new p(size.getWidth(), size.getHeight(), 34, 9);
        this.f44577h = pVar.n();
        this.f44576g = new q(pVar);
        pVar.f(new InterfaceC0645v0.a() { // from class: q.v2
            @Override // A.InterfaceC0645v0.a
            public final void a(InterfaceC0645v0 interfaceC0645v0) {
                this.f44549a.m(interfaceC0645v0);
            }
        }, E.c.d());
        C0647w0 c0647w0 = new C0647w0(this.f44576g.a(), new Size(this.f44576g.getWidth(), this.f44576g.getHeight()), 34);
        this.f44578i = c0647w0;
        q qVar = this.f44576g;
        com.google.common.util.concurrent.q<Void> qVarK = c0647w0.k();
        Objects.requireNonNull(qVar);
        qVarK.d(new w2(qVar), E.c.e());
        bVar.l(this.f44578i);
        bVar.e(this.f44577h);
        bVar.k(new a());
        bVar.w(new InputConfiguration(this.f44576g.getWidth(), this.f44576g.getHeight(), this.f44576g.d()));
    }

    @Override // p249q.t2
    public boolean b() {
        return this.f44572c;
    }

    @Override // p249q.t2
    public boolean c() {
        return this.f44573d;
    }

    @Override // p249q.t2
    public void d(boolean z10) {
        this.f44573d = z10;
    }

    @Override // p249q.t2
    public void e(boolean z10) {
        this.f44572c = z10;
    }

    @Override // p249q.t2
    public n f() {
        try {
            return this.f44571b.a();
        } catch (NoSuchElementException unused) {
            C3236g0.c("ZslControlImpl", "dequeueImageFromBuffer no such element");
            return null;
        }
    }

    @Override // p249q.t2
    public boolean g(n nVar) {
        Image imageI1 = nVar.i1();
        ImageWriter imageWriter = this.f44579j;
        if (imageWriter != null && imageI1 != null) {
            try {
                H.a.d(imageWriter, imageI1);
                return true;
            } catch (IllegalStateException e10) {
                C3236g0.c("ZslControlImpl", "enqueueImageToImageWriter throws IllegalStateException = " + e10.getMessage());
            }
        }
        return false;
    }

    /* JADX INFO: compiled from: ZslControlImpl.java */
    class a extends CameraCaptureSession.StateCallback {
        a() {
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onConfigured(CameraCaptureSession cameraCaptureSession) {
            Surface inputSurface = cameraCaptureSession.getInputSurface();
            if (inputSurface != null) {
                x2.this.f44579j = H.a.c(inputSurface, 1);
            }
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onConfigureFailed(CameraCaptureSession cameraCaptureSession) {
        }
    }
}
