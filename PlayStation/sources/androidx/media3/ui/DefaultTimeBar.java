package androidx.media3.ui;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.Collections;
import java.util.Formatter;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArraySet;
import p037c1.C1774a;
import p037c1.S;
import p237p2.m;

/* JADX INFO: loaded from: classes.dex */
public class DefaultTimeBar extends View implements k {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final Paint f19922A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final Paint f19923B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final Paint f19924C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final Drawable f19925D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private final int f19926E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private final int f19927F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private final int f19928G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private final int f19929H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private final int f19930I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private final int f19931J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private final int f19932K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private final int f19933L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private final int f19934M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private final StringBuilder f19935N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private final Formatter f19936O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private final Runnable f19937P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private final CopyOnWriteArraySet<k.a> f19938Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private final Point f19939R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private final float f19940S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private int f19941T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private long f19942U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private int f19943V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private Rect f19944W;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private ValueAnimator f19945a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private float f19946b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private boolean f19947c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private boolean f19948d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private long f19949e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private long f19950f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private long f19951g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private long f19952h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private int f19953i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private long[] f19954j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private boolean[] f19955k0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Rect f19956q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final Rect f19957u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final Rect f19958v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final Rect f19959w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final Paint f19960x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final Paint f19961y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final Paint f19962z;

    public DefaultTimeBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private static int e(float f10, int i10) {
        return (int) ((i10 * f10) + 0.5f);
    }

    private void f(Canvas canvas) {
        int i10;
        if (this.f19950f0 <= 0) {
            return;
        }
        Rect rect = this.f19959w;
        int iS = S.s(rect.right, rect.left, this.f19957u.right);
        int iCenterY = this.f19959w.centerY();
        Drawable drawable = this.f19925D;
        if (drawable == null) {
            if (this.f19948d0 || isFocused()) {
                i10 = this.f19932K;
            } else {
                i10 = isEnabled() ? this.f19930I : this.f19931J;
            }
            canvas.drawCircle(iS, iCenterY, (int) ((i10 * this.f19946b0) / 2.0f), this.f19924C);
            return;
        }
        int intrinsicWidth = ((int) (drawable.getIntrinsicWidth() * this.f19946b0)) / 2;
        int intrinsicHeight = ((int) (this.f19925D.getIntrinsicHeight() * this.f19946b0)) / 2;
        this.f19925D.setBounds(iS - intrinsicWidth, iCenterY - intrinsicHeight, iS + intrinsicWidth, iCenterY + intrinsicHeight);
        this.f19925D.draw(canvas);
    }

    private void g(Canvas canvas) {
        int iHeight = this.f19957u.height();
        int iCenterY = this.f19957u.centerY() - (iHeight / 2);
        int i10 = iHeight + iCenterY;
        if (this.f19950f0 <= 0) {
            Rect rect = this.f19957u;
            canvas.drawRect(rect.left, iCenterY, rect.right, i10, this.f19962z);
            return;
        }
        Rect rect2 = this.f19958v;
        int i11 = rect2.left;
        int i12 = rect2.right;
        int iMax = Math.max(Math.max(this.f19957u.left, i12), this.f19959w.right);
        int i13 = this.f19957u.right;
        if (iMax < i13) {
            canvas.drawRect(iMax, iCenterY, i13, i10, this.f19962z);
        }
        int iMax2 = Math.max(i11, this.f19959w.right);
        if (i12 > iMax2) {
            canvas.drawRect(iMax2, iCenterY, i12, i10, this.f19961y);
        }
        if (this.f19959w.width() > 0) {
            Rect rect3 = this.f19959w;
            canvas.drawRect(rect3.left, iCenterY, rect3.right, i10, this.f19960x);
        }
        if (this.f19953i0 == 0) {
            return;
        }
        long[] jArr = (long[]) C1774a.f(this.f19954j0);
        boolean[] zArr = (boolean[]) C1774a.f(this.f19955k0);
        int i14 = this.f19929H / 2;
        for (int i15 = 0; i15 < this.f19953i0; i15++) {
            int iWidth = ((int) ((((long) this.f19957u.width()) * S.t(jArr[i15], 0L, this.f19950f0)) / this.f19950f0)) - i14;
            Rect rect4 = this.f19957u;
            int iMin = rect4.left + Math.min(rect4.width() - this.f19929H, Math.max(0, iWidth));
            canvas.drawRect(iMin, iCenterY, iMin + this.f19929H, i10, zArr[i15] ? this.f19923B : this.f19922A);
        }
    }

    private long getPositionIncrement() {
        long j10 = this.f19942U;
        if (j10 != -9223372036854775807L) {
            return j10;
        }
        long j11 = this.f19950f0;
        if (j11 == -9223372036854775807L) {
            return 0L;
        }
        return j11 / ((long) this.f19941T);
    }

    private String getProgressText() {
        return S.v0(this.f19935N, this.f19936O, this.f19951g0);
    }

    private long getScrubberPosition() {
        if (this.f19957u.width() <= 0 || this.f19950f0 == -9223372036854775807L) {
            return 0L;
        }
        return (((long) this.f19959w.width()) * this.f19950f0) / ((long) this.f19957u.width());
    }

    private boolean h(float f10, float f11) {
        return this.f19956q.contains((int) f10, (int) f11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void i() {
        s(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void j(ValueAnimator valueAnimator) {
        this.f19946b0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        invalidate(this.f19956q);
    }

    private void k(float f10) {
        Rect rect = this.f19959w;
        Rect rect2 = this.f19957u;
        rect.right = S.s((int) f10, rect2.left, rect2.right);
    }

    private static int l(float f10, int i10) {
        return (int) (i10 / f10);
    }

    private Point m(MotionEvent motionEvent) {
        this.f19939R.set((int) motionEvent.getX(), (int) motionEvent.getY());
        return this.f19939R;
    }

    private boolean n(long j10) {
        long j11 = this.f19950f0;
        if (j11 <= 0) {
            return false;
        }
        long j12 = this.f19948d0 ? this.f19949e0 : this.f19951g0;
        long jT = S.t(j12 + j10, 0L, j11);
        if (jT == j12) {
            return false;
        }
        if (this.f19948d0) {
            v(jT);
        } else {
            r(jT);
        }
        t();
        return true;
    }

    private boolean o(Drawable drawable) {
        return S.f22447a >= 23 && p(drawable, getLayoutDirection());
    }

    private static boolean p(Drawable drawable, int i10) {
        return S.f22447a >= 23 && drawable.setLayoutDirection(i10);
    }

    private void q(int i10, int i11) {
        Rect rect = this.f19944W;
        if (rect != null && rect.width() == i10 && this.f19944W.height() == i11) {
            return;
        }
        Rect rect2 = new Rect(0, 0, i10, i11);
        this.f19944W = rect2;
        setSystemGestureExclusionRects(Collections.singletonList(rect2));
    }

    private void r(long j10) {
        this.f19949e0 = j10;
        this.f19948d0 = true;
        setPressed(true);
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(true);
        }
        Iterator<k.a> it = this.f19938Q.iterator();
        while (it.hasNext()) {
            it.next().s(this, j10);
        }
    }

    private void s(boolean z10) {
        removeCallbacks(this.f19937P);
        this.f19948d0 = false;
        setPressed(false);
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(false);
        }
        invalidate();
        Iterator<k.a> it = this.f19938Q.iterator();
        while (it.hasNext()) {
            it.next().Q(this, this.f19949e0, z10);
        }
    }

    private void t() {
        this.f19958v.set(this.f19957u);
        this.f19959w.set(this.f19957u);
        long j10 = this.f19948d0 ? this.f19949e0 : this.f19951g0;
        if (this.f19950f0 > 0) {
            int iWidth = (int) ((((long) this.f19957u.width()) * this.f19952h0) / this.f19950f0);
            Rect rect = this.f19958v;
            Rect rect2 = this.f19957u;
            rect.right = Math.min(rect2.left + iWidth, rect2.right);
            int iWidth2 = (int) ((((long) this.f19957u.width()) * j10) / this.f19950f0);
            Rect rect3 = this.f19959w;
            Rect rect4 = this.f19957u;
            rect3.right = Math.min(rect4.left + iWidth2, rect4.right);
        } else {
            Rect rect5 = this.f19958v;
            int i10 = this.f19957u.left;
            rect5.right = i10;
            this.f19959w.right = i10;
        }
        invalidate(this.f19956q);
    }

    private void u() {
        Drawable drawable = this.f19925D;
        if (drawable != null && drawable.isStateful() && this.f19925D.setState(getDrawableState())) {
            invalidate();
        }
    }

    private void v(long j10) {
        if (this.f19949e0 == j10) {
            return;
        }
        this.f19949e0 = j10;
        Iterator<k.a> it = this.f19938Q.iterator();
        while (it.hasNext()) {
            it.next().I(this, j10);
        }
    }

    @Override // androidx.media3.ui.k
    public void a(k.a aVar) {
        C1774a.f(aVar);
        this.f19938Q.add(aVar);
    }

    @Override // androidx.media3.ui.k
    public void b(long[] jArr, boolean[] zArr, int i10) {
        C1774a.a(i10 == 0 || !(jArr == null || zArr == null));
        this.f19953i0 = i10;
        this.f19954j0 = jArr;
        this.f19955k0 = zArr;
        t();
    }

    @Override // android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        u();
    }

    @Override // androidx.media3.ui.k
    public long getPreferredUpdateDelay() {
        int iL = l(this.f19940S, this.f19957u.width());
        if (iL != 0) {
            long j10 = this.f19950f0;
            if (j10 != 0 && j10 != -9223372036854775807L) {
                return j10 / ((long) iL);
            }
        }
        return Long.MAX_VALUE;
    }

    @Override // android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f19925D;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        canvas.save();
        g(canvas);
        f(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    protected void onFocusChanged(boolean z10, int i10, Rect rect) {
        super.onFocusChanged(z10, i10, rect);
        if (!this.f19948d0 || z10) {
            return;
        }
        s(false);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        if (accessibilityEvent.getEventType() == 4) {
            accessibilityEvent.getText().add(getProgressText());
        }
        accessibilityEvent.setClassName("android.widget.SeekBar");
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.SeekBar");
        accessibilityNodeInfo.setContentDescription(getProgressText());
        if (this.f19950f0 <= 0) {
            return;
        }
        if (S.f22447a >= 21) {
            accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_FORWARD);
            accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_BACKWARD);
        } else {
            accessibilityNodeInfo.addAction(4096);
            accessibilityNodeInfo.addAction(8192);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:11:0x001a  */
    /* JADX WARN: Code duplicated, block: B:13:0x0027  */
    /* JADX WARN: Code duplicated, block: B:15:0x002b  */
    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i10, KeyEvent keyEvent) {
        if (isEnabled()) {
            long positionIncrement = getPositionIncrement();
            if (i10 != 66) {
                switch (i10) {
                    case 21:
                        positionIncrement = -positionIncrement;
                        if (n(positionIncrement)) {
                            removeCallbacks(this.f19937P);
                            postDelayed(this.f19937P, 1000L);
                            return true;
                        }
                        break;
                    case 22:
                        if (n(positionIncrement)) {
                            removeCallbacks(this.f19937P);
                            postDelayed(this.f19937P, 1000L);
                            return true;
                        }
                        break;
                    case 23:
                        if (this.f19948d0) {
                            s(false);
                            return true;
                        }
                        break;
                }
            } else if (this.f19948d0) {
                s(false);
                return true;
            }
        }
        return super.onKeyDown(i10, keyEvent);
    }

    @Override // android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int paddingBottom;
        int iMax;
        int i14 = i12 - i10;
        int i15 = i13 - i11;
        int paddingLeft = getPaddingLeft();
        int paddingRight = i14 - getPaddingRight();
        int i16 = this.f19947c0 ? 0 : this.f19933L;
        if (this.f19928G == 1) {
            paddingBottom = (i15 - getPaddingBottom()) - this.f19927F;
            int paddingBottom2 = i15 - getPaddingBottom();
            int i17 = this.f19926E;
            iMax = (paddingBottom2 - i17) - Math.max(i16 - (i17 / 2), 0);
        } else {
            paddingBottom = (i15 - this.f19927F) / 2;
            iMax = (i15 - this.f19926E) / 2;
        }
        this.f19956q.set(paddingLeft, paddingBottom, paddingRight, this.f19927F + paddingBottom);
        Rect rect = this.f19957u;
        Rect rect2 = this.f19956q;
        rect.set(rect2.left + i16, iMax, rect2.right - i16, this.f19926E + iMax);
        if (S.f22447a >= 29) {
            q(i14, i15);
        }
        t();
    }

    @Override // android.view.View
    protected void onMeasure(int i10, int i11) {
        int mode = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i11);
        if (mode == 0) {
            size = this.f19927F;
        } else if (mode != 1073741824) {
            size = Math.min(this.f19927F, size);
        }
        setMeasuredDimension(View.MeasureSpec.getSize(i10), size);
        u();
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i10) {
        Drawable drawable = this.f19925D;
        if (drawable == null || !p(drawable, i10)) {
            return;
        }
        invalidate();
    }

    /* JADX WARN: Code duplicated, block: B:23:0x004e  */
    /* JADX WARN: Code duplicated, block: B:25:0x0052  */
    /* JADX WARN: Code duplicated, block: B:27:0x0058  */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (isEnabled() && this.f19950f0 > 0) {
            Point pointM = m(motionEvent);
            int i10 = pointM.x;
            int i11 = pointM.y;
            int action = motionEvent.getAction();
            if (action == 0) {
                float f10 = i10;
                if (h(f10, i11)) {
                    k(f10);
                    r(getScrubberPosition());
                    t();
                    invalidate();
                    return true;
                }
            } else if (action == 1) {
                if (this.f19948d0) {
                    s(motionEvent.getAction() == 3);
                    return true;
                }
            } else if (action != 2) {
                if (action == 3) {
                    if (this.f19948d0) {
                        s(motionEvent.getAction() == 3);
                        return true;
                    }
                }
            } else if (this.f19948d0) {
                if (i11 < this.f19934M) {
                    int i12 = this.f19943V;
                    k(i12 + ((i10 - i12) / 3));
                } else {
                    this.f19943V = i10;
                    k(i10);
                }
                v(getScrubberPosition());
                t();
                invalidate();
                return true;
            }
        }
        return false;
    }

    @Override // android.view.View
    public boolean performAccessibilityAction(int i10, Bundle bundle) {
        if (super.performAccessibilityAction(i10, bundle)) {
            return true;
        }
        if (this.f19950f0 <= 0) {
            return false;
        }
        if (i10 == 8192) {
            if (n(-getPositionIncrement())) {
                s(false);
            }
        } else {
            if (i10 != 4096) {
                return false;
            }
            if (n(getPositionIncrement())) {
                s(false);
            }
        }
        sendAccessibilityEvent(4);
        return true;
    }

    public void setAdMarkerColor(int i10) {
        this.f19922A.setColor(i10);
        invalidate(this.f19956q);
    }

    public void setBufferedColor(int i10) {
        this.f19961y.setColor(i10);
        invalidate(this.f19956q);
    }

    @Override // androidx.media3.ui.k
    public void setBufferedPosition(long j10) {
        if (this.f19952h0 == j10) {
            return;
        }
        this.f19952h0 = j10;
        t();
    }

    @Override // androidx.media3.ui.k
    public void setDuration(long j10) {
        if (this.f19950f0 == j10) {
            return;
        }
        this.f19950f0 = j10;
        if (this.f19948d0 && j10 == -9223372036854775807L) {
            s(true);
        }
        t();
    }

    @Override // android.view.View, androidx.media3.ui.k
    public void setEnabled(boolean z10) {
        super.setEnabled(z10);
        if (!this.f19948d0 || z10) {
            return;
        }
        s(true);
    }

    public void setKeyCountIncrement(int i10) {
        C1774a.a(i10 > 0);
        this.f19941T = i10;
        this.f19942U = -9223372036854775807L;
    }

    public void setKeyTimeIncrement(long j10) {
        C1774a.a(j10 > 0);
        this.f19941T = -1;
        this.f19942U = j10;
    }

    public void setPlayedAdMarkerColor(int i10) {
        this.f19923B.setColor(i10);
        invalidate(this.f19956q);
    }

    public void setPlayedColor(int i10) {
        this.f19960x.setColor(i10);
        invalidate(this.f19956q);
    }

    @Override // androidx.media3.ui.k
    public void setPosition(long j10) {
        if (this.f19951g0 == j10) {
            return;
        }
        this.f19951g0 = j10;
        setContentDescription(getProgressText());
        t();
    }

    public void setScrubberColor(int i10) {
        this.f19924C.setColor(i10);
        invalidate(this.f19956q);
    }

    public void setUnplayedColor(int i10) {
        this.f19962z.setColor(i10);
        invalidate(this.f19956q);
    }

    public DefaultTimeBar(Context context, AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, attributeSet);
    }

    public DefaultTimeBar(Context context, AttributeSet attributeSet, int i10, AttributeSet attributeSet2) {
        this(context, attributeSet, i10, attributeSet2, 0);
    }

    public DefaultTimeBar(Context context, AttributeSet attributeSet, int i10, AttributeSet attributeSet2, int i11) {
        super(context, attributeSet, i10);
        this.f19956q = new Rect();
        this.f19957u = new Rect();
        this.f19958v = new Rect();
        this.f19959w = new Rect();
        Paint paint = new Paint();
        this.f19960x = paint;
        Paint paint2 = new Paint();
        this.f19961y = paint2;
        Paint paint3 = new Paint();
        this.f19962z = paint3;
        Paint paint4 = new Paint();
        this.f19922A = paint4;
        Paint paint5 = new Paint();
        this.f19923B = paint5;
        Paint paint6 = new Paint();
        this.f19924C = paint6;
        paint6.setAntiAlias(true);
        this.f19938Q = new CopyOnWriteArraySet<>();
        this.f19939R = new Point();
        float f10 = context.getResources().getDisplayMetrics().density;
        this.f19940S = f10;
        this.f19934M = e(f10, -50);
        int iE = e(f10, 4);
        int iE2 = e(f10, 26);
        int iE3 = e(f10, 4);
        int iE4 = e(f10, 12);
        int iE5 = e(f10, 0);
        int iE6 = e(f10, 16);
        if (attributeSet2 != null) {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet2, m.f42358e, i10, i11);
            try {
                Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(m.f42369p);
                this.f19925D = drawable;
                if (drawable != null) {
                    o(drawable);
                    iE2 = Math.max(drawable.getMinimumHeight(), iE2);
                }
                this.f19926E = typedArrayObtainStyledAttributes.getDimensionPixelSize(m.f42362i, iE);
                this.f19927F = typedArrayObtainStyledAttributes.getDimensionPixelSize(m.f42371r, iE2);
                this.f19928G = typedArrayObtainStyledAttributes.getInt(m.f42361h, 0);
                this.f19929H = typedArrayObtainStyledAttributes.getDimensionPixelSize(m.f42360g, iE3);
                this.f19930I = typedArrayObtainStyledAttributes.getDimensionPixelSize(m.f42370q, iE4);
                this.f19931J = typedArrayObtainStyledAttributes.getDimensionPixelSize(m.f42367n, iE5);
                this.f19932K = typedArrayObtainStyledAttributes.getDimensionPixelSize(m.f42368o, iE6);
                int i12 = typedArrayObtainStyledAttributes.getInt(m.f42365l, -1);
                int i13 = typedArrayObtainStyledAttributes.getInt(m.f42366m, -1);
                int i14 = typedArrayObtainStyledAttributes.getInt(m.f42363j, -855638017);
                int i15 = typedArrayObtainStyledAttributes.getInt(m.f42372s, 872415231);
                int i16 = typedArrayObtainStyledAttributes.getInt(m.f42359f, -1291845888);
                int i17 = typedArrayObtainStyledAttributes.getInt(m.f42364k, 872414976);
                paint.setColor(i12);
                paint6.setColor(i13);
                paint2.setColor(i14);
                paint3.setColor(i15);
                paint4.setColor(i16);
                paint5.setColor(i17);
                typedArrayObtainStyledAttributes.recycle();
            } catch (Throwable th) {
                typedArrayObtainStyledAttributes.recycle();
                throw th;
            }
        } else {
            this.f19926E = iE;
            this.f19927F = iE2;
            this.f19928G = 0;
            this.f19929H = iE3;
            this.f19930I = iE4;
            this.f19931J = iE5;
            this.f19932K = iE6;
            paint.setColor(-1);
            paint6.setColor(-1);
            paint2.setColor(-855638017);
            paint3.setColor(872415231);
            paint4.setColor(-1291845888);
            paint5.setColor(872414976);
            this.f19925D = null;
        }
        StringBuilder sb2 = new StringBuilder();
        this.f19935N = sb2;
        this.f19936O = new Formatter(sb2, Locale.getDefault());
        this.f19937P = new Runnable() { // from class: p2.c
            @Override // java.lang.Runnable
            public final void run() {
                this.f42288q.i();
            }
        };
        Drawable drawable2 = this.f19925D;
        if (drawable2 != null) {
            this.f19933L = (drawable2.getMinimumWidth() + 1) / 2;
        } else {
            this.f19933L = (Math.max(this.f19931J, Math.max(this.f19930I, this.f19932K)) + 1) / 2;
        }
        this.f19946b0 = 1.0f;
        ValueAnimator valueAnimator = new ValueAnimator();
        this.f19945a0 = valueAnimator;
        valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: p2.d
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                this.f42289a.j(valueAnimator2);
            }
        });
        this.f19950f0 = -9223372036854775807L;
        this.f19942U = -9223372036854775807L;
        this.f19941T = 20;
        setFocusable(true);
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
    }
}
