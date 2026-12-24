package p249q;

import D.c;
import android.hardware.camera2.CameraCharacteristics;
import android.util.Range;
import androidx.p018lifecycle.AbstractC1449t;
import java.util.Set;
import p264r.B;
import p339w.h;
import p340w0.f;
import p354x.D;
import p354x.F;
import p354x.InterfaceC3250o;
import p354x.M0;
import p354x.r;

/* JADX INFO: compiled from: Camera2PhysicalCameraInfoImpl.java */
/* JADX INFO: loaded from: classes.dex */
public class L0 implements InterfaceC3250o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f44031a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final B f44032b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final h f44033c;

    @Override // p354x.InterfaceC3250o
    public int a() {
        return p(0);
    }

    @Override // p354x.InterfaceC3250o
    public AbstractC1449t<r> c() {
        throw new UnsupportedOperationException("Physical camera doesn't support this function");
    }

    public String e() {
        return this.f44031a;
    }

    @Override // p354x.InterfaceC3250o
    public AbstractC1449t<Integer> f() {
        throw new UnsupportedOperationException("Physical camera doesn't support this function");
    }

    @Override // p354x.InterfaceC3250o
    public D j() {
        throw new UnsupportedOperationException("Physical camera doesn't support this function");
    }

    @Override // p354x.InterfaceC3250o
    public int k() {
        Integer num = (Integer) this.f44032b.a(CameraCharacteristics.LENS_FACING);
        f.b(num != null, "Unable to get the lens facing of the camera.");
        return G1.a(num.intValue());
    }

    @Override // p354x.InterfaceC3250o
    public Set<Range<Integer>> l() {
        throw new UnsupportedOperationException("Physical camera doesn't support this function");
    }

    @Override // p354x.InterfaceC3250o
    public String n() {
        throw new UnsupportedOperationException("Physical camera doesn't support this function");
    }

    @Override // p354x.InterfaceC3250o
    public int p(int i10) {
        return c.a(c.b(i10), z(), 1 == k());
    }

    @Override // p354x.InterfaceC3250o
    public boolean r() {
        throw new UnsupportedOperationException("Physical camera doesn't support this function");
    }

    @Override // p354x.InterfaceC3250o
    public AbstractC1449t<M0> v() {
        throw new UnsupportedOperationException("Physical camera doesn't support this function");
    }

    @Override // p354x.InterfaceC3250o
    public boolean w(F f10) {
        throw new UnsupportedOperationException("Physical camera doesn't support this function");
    }

    public h y() {
        return this.f44033c;
    }

    int z() {
        Integer num = (Integer) this.f44032b.a(CameraCharacteristics.SENSOR_ORIENTATION);
        f.g(num);
        return num.intValue();
    }
}
