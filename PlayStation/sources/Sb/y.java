package Sb;

import android.content.Context;
import android.os.Handler;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ViewConfiguration;

/* JADX INFO: compiled from: ScaleGestureDetector.java */
/* JADX INFO: loaded from: classes2.dex */
public class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f8196a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f8197b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f8198c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f8199d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f8200e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f8201f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f8202g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f8203h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f8204i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f8205j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f8206k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private float f8207l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f8208m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f8209n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f8210o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f8211p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f8212q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f8213r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final Handler f8214s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private float f8215t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private float f8216u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f8217v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private GestureDetector f8218w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f8219x;

    /* JADX INFO: compiled from: ScaleGestureDetector.java */
    class a extends GestureDetector.SimpleOnGestureListener {
        a() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent motionEvent) {
            y.this.f8215t = motionEvent.getX();
            y.this.f8216u = motionEvent.getY();
            y.this.f8217v = 1;
            return true;
        }
    }

    /* JADX INFO: compiled from: ScaleGestureDetector.java */
    public interface b {
        void a(y yVar);

        boolean b(y yVar);

        boolean c(y yVar);
    }

    public y(Context context, b bVar) {
        this(context, bVar, null);
    }

    private boolean j() {
        return this.f8217v != 0;
    }

    public float d() {
        return this.f8202g;
    }

    public float e() {
        return this.f8198c;
    }

    public float f() {
        return this.f8199d;
    }

    public float g() {
        if (!j()) {
            float f10 = this.f8203h;
            if (f10 > 0.0f) {
                return this.f8202g / f10;
            }
            return 1.0f;
        }
        boolean z10 = this.f8219x;
        boolean z11 = (z10 && this.f8202g < this.f8203h) || (!z10 && this.f8202g > this.f8203h);
        float fAbs = Math.abs(1.0f - (this.f8202g / this.f8203h)) * 0.5f;
        if (this.f8203h <= this.f8212q) {
            return 1.0f;
        }
        return z11 ? 1.0f + fAbs : 1.0f - fAbs;
    }

    public long h() {
        return this.f8209n - this.f8210o;
    }

    public double i() {
        return h() / 1000.0d;
    }

    public boolean k(MotionEvent motionEvent) {
        float f10;
        float f11;
        this.f8209n = motionEvent.getEventTime();
        int actionMasked = motionEvent.getActionMasked();
        if (this.f8200e) {
            this.f8218w.onTouchEvent(motionEvent);
        }
        int pointerCount = motionEvent.getPointerCount();
        boolean z10 = (motionEvent.getButtonState() & 32) != 0;
        boolean z11 = this.f8217v == 2 && !z10;
        boolean z12 = actionMasked == 1 || actionMasked == 3 || z11;
        float fAbs = 0.0f;
        if (actionMasked == 0 || z12) {
            if (this.f8211p) {
                this.f8197b.a(this);
                this.f8211p = false;
                this.f8204i = 0.0f;
                this.f8217v = 0;
            } else if (j() && z12) {
                this.f8211p = false;
                this.f8204i = 0.0f;
                this.f8217v = 0;
            }
            if (z12) {
                return true;
            }
        }
        if (!this.f8211p && this.f8201f && !j() && !z12 && z10) {
            this.f8215t = motionEvent.getX();
            this.f8216u = motionEvent.getY();
            this.f8217v = 2;
            this.f8204i = 0.0f;
        }
        boolean z13 = actionMasked == 0 || actionMasked == 6 || actionMasked == 5 || z11;
        boolean z14 = actionMasked == 6;
        int actionIndex = z14 ? motionEvent.getActionIndex() : -1;
        int i10 = z14 ? pointerCount - 1 : pointerCount;
        if (j()) {
            f11 = this.f8215t;
            f10 = this.f8216u;
            if (motionEvent.getY() < f10) {
                this.f8219x = true;
            } else {
                this.f8219x = false;
            }
        } else {
            float x10 = 0.0f;
            float y10 = 0.0f;
            for (int i11 = 0; i11 < pointerCount; i11++) {
                if (actionIndex != i11) {
                    x10 += motionEvent.getX(i11);
                    y10 += motionEvent.getY(i11);
                }
            }
            float f12 = i10;
            float f13 = x10 / f12;
            f10 = y10 / f12;
            f11 = f13;
        }
        float fAbs2 = 0.0f;
        for (int i12 = 0; i12 < pointerCount; i12++) {
            if (actionIndex != i12) {
                fAbs += Math.abs(motionEvent.getX(i12) - f11);
                fAbs2 += Math.abs(motionEvent.getY(i12) - f10);
            }
        }
        float f14 = i10;
        float f15 = (fAbs / f14) * 2.0f;
        float f16 = (fAbs2 / f14) * 2.0f;
        float fHypot = j() ? f16 : (float) Math.hypot(f15, f16);
        boolean z15 = this.f8211p;
        this.f8198c = f11;
        this.f8199d = f10;
        if (!j() && this.f8211p && (fHypot < this.f8213r || z13)) {
            this.f8197b.a(this);
            this.f8211p = false;
            this.f8204i = fHypot;
        }
        if (z13) {
            this.f8205j = f15;
            this.f8207l = f15;
            this.f8206k = f16;
            this.f8208m = f16;
            this.f8202g = fHypot;
            this.f8203h = fHypot;
            this.f8204i = fHypot;
        }
        int i13 = j() ? this.f8212q : this.f8213r;
        if (!this.f8211p && fHypot >= i13 && (z15 || Math.abs(fHypot - this.f8204i) > this.f8212q)) {
            this.f8205j = f15;
            this.f8207l = f15;
            this.f8206k = f16;
            this.f8208m = f16;
            this.f8202g = fHypot;
            this.f8203h = fHypot;
            this.f8210o = this.f8209n;
            this.f8211p = this.f8197b.b(this);
        }
        if (actionMasked == 2) {
            this.f8205j = f15;
            this.f8206k = f16;
            this.f8202g = fHypot;
            if (this.f8211p ? this.f8197b.c(this) : true) {
                this.f8207l = this.f8205j;
                this.f8208m = this.f8206k;
                this.f8203h = this.f8202g;
                this.f8210o = this.f8209n;
            }
        }
        return true;
    }

    public void l(boolean z10) {
        this.f8200e = z10;
        if (z10 && this.f8218w == null) {
            this.f8218w = new GestureDetector(this.f8196a, new a(), this.f8214s);
        }
    }

    public void m(boolean z10) {
        this.f8201f = z10;
    }

    public y(Context context, b bVar, Handler handler) {
        this.f8217v = 0;
        this.f8196a = context;
        this.f8197b = bVar;
        this.f8212q = ViewConfiguration.get(context).getScaledTouchSlop() * 2;
        this.f8213r = 0;
        this.f8214s = handler;
        int i10 = context.getApplicationInfo().targetSdkVersion;
        if (i10 > 18) {
            l(true);
        }
        if (i10 > 22) {
            m(true);
        }
    }
}
