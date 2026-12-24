package androidx.core.view;

import android.content.Context;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;

/* JADX INFO: renamed from: androidx.core.view.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DifferentialMotionFlingController.java */
/* JADX INFO: loaded from: classes.dex */
public class C1408t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f16439a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InterfaceC1410u f16440b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f16441c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final a f16442d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private VelocityTracker f16443e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f16444f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f16445g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f16446h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f16447i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int[] f16448j;

    /* JADX INFO: renamed from: androidx.core.view.t$a */
    /* JADX INFO: compiled from: DifferentialMotionFlingController.java */
    interface a {
        float a(VelocityTracker velocityTracker, MotionEvent motionEvent, int i10);
    }

    /* JADX INFO: renamed from: androidx.core.view.t$b */
    /* JADX INFO: compiled from: DifferentialMotionFlingController.java */
    interface b {
        void a(Context context, int[] iArr, MotionEvent motionEvent, int i10);
    }

    public C1408t(Context context, InterfaceC1410u interfaceC1410u) {
        this(context, interfaceC1410u, new b() { // from class: androidx.core.view.r
            @Override // androidx.core.view.C1408t.b
            public final void a(Context context2, int[] iArr, MotionEvent motionEvent, int i10) {
                C1408t.c(context2, iArr, motionEvent, i10);
            }
        }, new a() { // from class: androidx.core.view.s
            @Override // androidx.core.view.C1408t.a
            public final float a(VelocityTracker velocityTracker, MotionEvent motionEvent, int i10) {
                return C1408t.f(velocityTracker, motionEvent, i10);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void c(Context context, int[] iArr, MotionEvent motionEvent, int i10) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        iArr[0] = C1390j0.g(context, viewConfiguration, motionEvent.getDeviceId(), i10, motionEvent.getSource());
        iArr[1] = C1390j0.f(context, viewConfiguration, motionEvent.getDeviceId(), i10, motionEvent.getSource());
    }

    private boolean d(MotionEvent motionEvent, int i10) {
        int source = motionEvent.getSource();
        int deviceId = motionEvent.getDeviceId();
        if (this.f16446h == source && this.f16447i == deviceId && this.f16445g == i10) {
            return false;
        }
        this.f16441c.a(this.f16439a, this.f16448j, motionEvent, i10);
        this.f16446h = source;
        this.f16447i = deviceId;
        this.f16445g = i10;
        return true;
    }

    private float e(MotionEvent motionEvent, int i10) {
        if (this.f16443e == null) {
            this.f16443e = VelocityTracker.obtain();
        }
        return this.f16442d.a(this.f16443e, motionEvent, i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static float f(VelocityTracker velocityTracker, MotionEvent motionEvent, int i10) {
        C1376c0.a(velocityTracker, motionEvent);
        C1376c0.b(velocityTracker, 1000);
        return C1376c0.d(velocityTracker, i10);
    }

    public void g(MotionEvent motionEvent, int i10) {
        boolean zD = d(motionEvent, i10);
        if (this.f16448j[0] == Integer.MAX_VALUE) {
            VelocityTracker velocityTracker = this.f16443e;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.f16443e = null;
                return;
            }
            return;
        }
        float fE = e(motionEvent, i10) * this.f16440b.b();
        float fSignum = Math.signum(fE);
        if (zD || (fSignum != Math.signum(this.f16444f) && fSignum != 0.0f)) {
            this.f16440b.c();
        }
        float fAbs = Math.abs(fE);
        int[] iArr = this.f16448j;
        if (fAbs < iArr[0]) {
            return;
        }
        int i11 = iArr[1];
        float fMax = Math.max(-i11, Math.min(fE, i11));
        this.f16444f = this.f16440b.a(fMax) ? fMax : 0.0f;
    }

    C1408t(Context context, InterfaceC1410u interfaceC1410u, b bVar, a aVar) {
        this.f16445g = -1;
        this.f16446h = -1;
        this.f16447i = -1;
        this.f16448j = new int[]{Integer.MAX_VALUE, 0};
        this.f16439a = context;
        this.f16440b = interfaceC1410u;
        this.f16441c = bVar;
        this.f16442d = aVar;
    }
}
