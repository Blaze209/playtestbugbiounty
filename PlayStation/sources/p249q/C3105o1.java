package p249q;

import A.Z;
import F.n;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.util.Range;
import androidx.concurrent.futures.c;
import com.google.common.util.concurrent.q;
import java.util.concurrent.Executor;
import p234p.a;
import p264r.B;
import p340w0.f;
import p354x.D;
import p354x.InterfaceC3241j;

/* JADX INFO: renamed from: q.o1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ExposureControl.java */
/* JADX INFO: loaded from: classes.dex */
public class C3105o1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C3123v f44461a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C3108p1 f44462b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Executor f44463c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f44464d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private c.a<Integer> f44465e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private C3123v.c f44466f;

    C3105o1(C3123v c3123v, B b10, Executor executor) {
        this.f44461a = c3123v;
        this.f44462b = new C3108p1(b10, 0);
        this.f44463c = executor;
    }

    private void d() {
        c.a<Integer> aVar = this.f44465e;
        if (aVar != null) {
            aVar.f(new InterfaceC3241j.a("Cancelled by another setExposureCompensationIndex()"));
            this.f44465e = null;
        }
        C3123v.c cVar = this.f44466f;
        if (cVar != null) {
            this.f44461a.l0(cVar);
            this.f44466f = null;
        }
    }

    static D e(B b10) {
        return new C3108p1(b10, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean g(int i10, c.a aVar, TotalCaptureResult totalCaptureResult) {
        Integer num = (Integer) totalCaptureResult.get(CaptureResult.CONTROL_AE_STATE);
        Integer num2 = (Integer) totalCaptureResult.get(CaptureResult.CONTROL_AE_EXPOSURE_COMPENSATION);
        if (num == null || num2 == null) {
            if (num2 == null || num2.intValue() != i10) {
                return false;
            }
            aVar.c(Integer.valueOf(i10));
            return true;
        }
        int iIntValue = num.intValue();
        if ((iIntValue != 2 && iIntValue != 3 && iIntValue != 4) || num2.intValue() != i10) {
            return false;
        }
        aVar.c(Integer.valueOf(i10));
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void h(final c.a aVar, final int i10) {
        if (!this.f44464d) {
            this.f44462b.d(0);
            aVar.f(new InterfaceC3241j.a("Camera is not active."));
            return;
        }
        d();
        f.j(this.f44465e == null, "mRunningCompleter should be null when starting set a new exposure compensation value");
        f.j(this.f44466f == null, "mRunningCaptureResultListener should be null when starting set a new exposure compensation value");
        C3123v.c cVar = new C3123v.c() { // from class: q.n1
            @Override // p249q.C3123v.c
            public final boolean a(TotalCaptureResult totalCaptureResult) {
                return C3105o1.g(i10, aVar, totalCaptureResult);
            }
        };
        this.f44466f = cVar;
        this.f44465e = aVar;
        this.f44461a.z(cVar);
        this.f44461a.u0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object i(final int i10, final c.a aVar) {
        this.f44463c.execute(new Runnable() { // from class: q.m1
            @Override // java.lang.Runnable
            public final void run() {
                this.f44444q.h(aVar, i10);
            }
        });
        return "setExposureCompensationIndex[" + i10 + "]";
    }

    D f() {
        return this.f44462b;
    }

    void j(boolean z10) {
        if (z10 == this.f44464d) {
            return;
        }
        this.f44464d = z10;
        if (z10) {
            return;
        }
        this.f44462b.d(0);
        d();
    }

    void k(a.C0479a c0479a) {
        c0479a.g(CaptureRequest.CONTROL_AE_EXPOSURE_COMPENSATION, Integer.valueOf(this.f44462b.a()), Z.c.REQUIRED);
    }

    q<Integer> l(final int i10) {
        if (!this.f44462b.c()) {
            return n.n(new IllegalArgumentException("ExposureCompensation is not supported"));
        }
        Range<Integer> rangeB = this.f44462b.b();
        if (rangeB.contains(Integer.valueOf(i10))) {
            this.f44462b.d(i10);
            return n.B(c.a(new c.InterfaceC0194c() { // from class: q.l1
                @Override // androidx.concurrent.futures.c.InterfaceC0194c
                public final Object a(c.a aVar) {
                    return this.f44439a.i(i10, aVar);
                }
            }));
        }
        return n.n(new IllegalArgumentException("Requested ExposureCompensation " + i10 + " is not within valid range [" + rangeB.getUpper() + ".." + rangeB.getLower() + "]"));
    }
}
