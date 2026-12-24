package p249q;

import D.s;
import F.n;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import androidx.concurrent.futures.c;
import androidx.p018lifecycle.AbstractC1449t;
import androidx.p018lifecycle.w;
import com.google.common.util.concurrent.q;
import java.util.Objects;
import java.util.concurrent.Executor;
import p264r.B;
import p309u.g;
import p354x.C3236g0;
import p354x.InterfaceC3241j;

/* JADX INFO: compiled from: TorchControl.java */
/* JADX INFO: loaded from: classes.dex */
final class k2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C3123v f44430a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final w<Integer> f44431b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f44432c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Executor f44433d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f44434e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    c.a<Void> f44435f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    boolean f44436g;

    k2(C3123v c3123v, B b10, Executor executor) {
        this.f44430a = c3123v;
        this.f44433d = executor;
        Objects.requireNonNull(b10);
        this.f44432c = g.a(new W(b10));
        this.f44431b = new w<>(0);
        c3123v.z(new C3123v.c() { // from class: q.i2
            @Override // p249q.C3123v.c
            public final boolean a(TotalCaptureResult totalCaptureResult) {
                return this.f44410a.i(totalCaptureResult);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object h(final boolean z10, final c.a aVar) {
        this.f44433d.execute(new Runnable() { // from class: q.j2
            @Override // java.lang.Runnable
            public final void run() {
                this.f44421q.g(aVar, z10);
            }
        });
        return "enableTorch: " + z10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean i(TotalCaptureResult totalCaptureResult) {
        if (this.f44435f != null) {
            Integer num = (Integer) totalCaptureResult.getRequest().get(CaptureRequest.FLASH_MODE);
            if ((num != null && num.intValue() == 2) == this.f44436g) {
                this.f44435f.c(null);
                this.f44435f = null;
            }
        }
        return false;
    }

    private <T> void k(w<T> wVar, T t10) {
        if (s.d()) {
            wVar.o(t10);
        } else {
            wVar.m(t10);
        }
    }

    q<Void> d(final boolean z10) {
        if (this.f44432c) {
            k(this.f44431b, Integer.valueOf(z10 ? 1 : 0));
            return c.a(new c.InterfaceC0194c() { // from class: q.h2
                @Override // androidx.concurrent.futures.c.InterfaceC0194c
                public final Object a(c.a aVar) {
                    return this.f44398a.h(z10, aVar);
                }
            });
        }
        C3236g0.a("TorchControl", "Unable to enableTorch due to there is no flash unit.");
        return n.n(new IllegalStateException("No flash unit"));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public void g(c.a<Void> aVar, boolean z10) {
        if (!this.f44432c) {
            if (aVar != null) {
                aVar.f(new IllegalStateException("No flash unit"));
            }
        } else {
            if (!this.f44434e) {
                k(this.f44431b, 0);
                if (aVar != null) {
                    aVar.f(new InterfaceC3241j.a("Camera is not active."));
                    return;
                }
                return;
            }
            this.f44436g = z10;
            this.f44430a.C(z10);
            k(this.f44431b, Integer.valueOf(z10 ? 1 : 0));
            c.a<Void> aVar2 = this.f44435f;
            if (aVar2 != null) {
                aVar2.f(new InterfaceC3241j.a("There is a new enableTorch being set"));
            }
            this.f44435f = aVar;
        }
    }

    AbstractC1449t<Integer> f() {
        return this.f44431b;
    }

    void j(boolean z10) {
        if (this.f44434e == z10) {
            return;
        }
        this.f44434e = z10;
        if (z10) {
            return;
        }
        if (this.f44436g) {
            this.f44436g = false;
            this.f44430a.C(false);
            k(this.f44431b, 0);
        }
        c.a<Void> aVar = this.f44435f;
        if (aVar != null) {
            aVar.f(new InterfaceC3241j.a("Camera is not active."));
            this.f44435f = null;
        }
    }
}
