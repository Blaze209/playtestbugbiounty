package p249q;

import android.hardware.camera2.CameraCharacteristics;
import android.util.Range;
import p264r.B;
import p354x.D;

/* JADX INFO: renamed from: q.p1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ExposureStateImpl.java */
/* JADX INFO: loaded from: classes.dex */
class C3108p1 implements D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f44472a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final B f44473b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f44474c;

    C3108p1(B b10, int i10) {
        this.f44473b = b10;
        this.f44474c = i10;
    }

    @Override // p354x.D
    public int a() {
        int i10;
        synchronized (this.f44472a) {
            i10 = this.f44474c;
        }
        return i10;
    }

    @Override // p354x.D
    public Range<Integer> b() {
        return (Range) this.f44473b.a(CameraCharacteristics.CONTROL_AE_COMPENSATION_RANGE);
    }

    public boolean c() {
        Range range = (Range) this.f44473b.a(CameraCharacteristics.CONTROL_AE_COMPENSATION_RANGE);
        return (range == null || ((Integer) range.getLower()).intValue() == 0 || ((Integer) range.getUpper()).intValue() == 0) ? false : true;
    }

    void d(int i10) {
        synchronized (this.f44472a) {
            this.f44474c = i10;
        }
    }
}
