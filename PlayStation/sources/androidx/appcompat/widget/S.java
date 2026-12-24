package androidx.appcompat.widget;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewParent;

/* JADX INFO: compiled from: ForwardingListener.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class S implements View.OnTouchListener, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private int f14445A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final int[] f14446B = new int[2];

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final float f14447q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final int f14448u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final int f14449v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    final View f14450w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private Runnable f14451x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private Runnable f14452y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f14453z;

    /* JADX INFO: compiled from: ForwardingListener.java */
    private class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ViewParent parent = S.this.f14450w.getParent();
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
        }
    }

    /* JADX INFO: compiled from: ForwardingListener.java */
    private class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            S.this.e();
        }
    }

    public S(View view) {
        this.f14450w = view;
        view.setLongClickable(true);
        view.addOnAttachStateChangeListener(this);
        this.f14447q = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
        int tapTimeout = ViewConfiguration.getTapTimeout();
        this.f14448u = tapTimeout;
        this.f14449v = (tapTimeout + ViewConfiguration.getLongPressTimeout()) / 2;
    }

    private void a() {
        Runnable runnable = this.f14452y;
        if (runnable != null) {
            this.f14450w.removeCallbacks(runnable);
        }
        Runnable runnable2 = this.f14451x;
        if (runnable2 != null) {
            this.f14450w.removeCallbacks(runnable2);
        }
    }

    private boolean f(MotionEvent motionEvent) {
        P p10;
        View view = this.f14450w;
        p144j.e eVarB = b();
        if (eVarB == null || !eVarB.a() || (p10 = (P) eVarB.k()) == null || !p10.isShown()) {
            return false;
        }
        MotionEvent motionEventObtainNoHistory = MotionEvent.obtainNoHistory(motionEvent);
        i(view, motionEventObtainNoHistory);
        j(p10, motionEventObtainNoHistory);
        boolean zE = p10.e(motionEventObtainNoHistory, this.f14445A);
        motionEventObtainNoHistory.recycle();
        int actionMasked = motionEvent.getActionMasked();
        return zE && (actionMasked != 1 && actionMasked != 3);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x003d  */
    private boolean g(MotionEvent motionEvent) {
        View view = this.f14450w;
        if (!view.isEnabled()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f14445A = motionEvent.getPointerId(0);
            if (this.f14451x == null) {
                this.f14451x = new a();
            }
            view.postDelayed(this.f14451x, this.f14448u);
            if (this.f14452y == null) {
                this.f14452y = new b();
            }
            view.postDelayed(this.f14452y, this.f14449v);
        } else if (actionMasked == 1) {
            a();
        } else if (actionMasked == 2) {
            int iFindPointerIndex = motionEvent.findPointerIndex(this.f14445A);
            if (iFindPointerIndex >= 0 && !h(view, motionEvent.getX(iFindPointerIndex), motionEvent.getY(iFindPointerIndex), this.f14447q)) {
                a();
                view.getParent().requestDisallowInterceptTouchEvent(true);
                return true;
            }
        } else if (actionMasked == 3) {
            a();
        }
        return false;
    }

    private static boolean h(View view, float f10, float f11, float f12) {
        float f13 = -f12;
        return f10 >= f13 && f11 >= f13 && f10 < ((float) (view.getRight() - view.getLeft())) + f12 && f11 < ((float) (view.getBottom() - view.getTop())) + f12;
    }

    private boolean i(View view, MotionEvent motionEvent) {
        int[] iArr = this.f14446B;
        view.getLocationOnScreen(iArr);
        motionEvent.offsetLocation(iArr[0], iArr[1]);
        return true;
    }

    private boolean j(View view, MotionEvent motionEvent) {
        int[] iArr = this.f14446B;
        view.getLocationOnScreen(iArr);
        motionEvent.offsetLocation(-iArr[0], -iArr[1]);
        return true;
    }

    public abstract p144j.e b();

    protected abstract boolean c();

    protected boolean d() {
        p144j.e eVarB = b();
        if (eVarB == null || !eVarB.a()) {
            return true;
        }
        eVarB.dismiss();
        return true;
    }

    void e() {
        a();
        View view = this.f14450w;
        if (view.isEnabled() && !view.isLongClickable() && c()) {
            view.getParent().requestDisallowInterceptTouchEvent(true);
            long jUptimeMillis = SystemClock.uptimeMillis();
            MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
            view.onTouchEvent(motionEventObtain);
            motionEventObtain.recycle();
            this.f14453z = true;
        }
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        boolean z10;
        boolean z11 = this.f14453z;
        if (z11) {
            z10 = f(motionEvent) || !d();
        } else {
            z10 = g(motionEvent) && c();
            if (z10) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                this.f14450w.onTouchEvent(motionEventObtain);
                motionEventObtain.recycle();
            }
        }
        this.f14453z = z10;
        return z10 || z11;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        this.f14453z = false;
        this.f14445A = -1;
        Runnable runnable = this.f14451x;
        if (runnable != null) {
            this.f14450w.removeCallbacks(runnable);
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
    }
}
