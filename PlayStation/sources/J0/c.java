package J0;

import android.content.Context;
import android.util.Log;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.OverScroller;
import androidx.core.view.C1382f0;
import java.util.Arrays;

/* JADX INFO: compiled from: ViewDragHelper.java */
/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final Interpolator f4115x = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f4116a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f4117b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float[] f4119d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float[] f4120e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float[] f4121f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float[] f4122g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int[] f4123h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int[] f4124i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int[] f4125j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f4126k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private VelocityTracker f4127l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f4128m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f4129n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f4130o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final int f4131p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f4132q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private OverScroller f4133r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final AbstractC0060c f4134s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private View f4135t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f4136u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final ViewGroup f4137v;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f4118c = -1;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final Runnable f4138w = new b();

    /* JADX INFO: compiled from: ViewDragHelper.java */
    class a implements Interpolator {
        a() {
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f10) {
            float f11 = f10 - 1.0f;
            return (f11 * f11 * f11 * f11 * f11) + 1.0f;
        }
    }

    /* JADX INFO: compiled from: ViewDragHelper.java */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            c.this.K(0);
        }
    }

    private c(Context context, ViewGroup viewGroup, AbstractC0060c abstractC0060c) {
        if (viewGroup == null) {
            throw new IllegalArgumentException("Parent view may not be null");
        }
        if (abstractC0060c == null) {
            throw new IllegalArgumentException("Callback may not be null");
        }
        this.f4137v = viewGroup;
        this.f4134s = abstractC0060c;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        int i10 = (int) ((context.getResources().getDisplayMetrics().density * 20.0f) + 0.5f);
        this.f4131p = i10;
        this.f4130o = i10;
        this.f4117b = viewConfiguration.getScaledTouchSlop();
        this.f4128m = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f4129n = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f4133r = new OverScroller(context, f4115x);
    }

    private boolean D(int i10) {
        if (C(i10)) {
            return true;
        }
        Log.e("ViewDragHelper", "Ignoring pointerId=" + i10 + " because ACTION_DOWN was not received for this pointer before ACTION_MOVE. It likely happened because  ViewDragHelper did not receive all the events in the event stream.");
        return false;
    }

    private void G() {
        this.f4127l.computeCurrentVelocity(1000, this.f4128m);
        p(g(this.f4127l.getXVelocity(this.f4118c), this.f4129n, this.f4128m), g(this.f4127l.getYVelocity(this.f4118c), this.f4129n, this.f4128m));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4, types: [int] */
    /* JADX WARN: Type inference failed for: r3v3, types: [J0.c$c] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private void H(float f10, float f11, int i10) {
        int i11;
        boolean zC = c(f10, f11, i10, 1);
        ?? r10 = zC;
        if (c(f11, f10, i10, 4)) {
            r10 = (zC ? 1 : 0) | 4;
        }
        ?? r11 = r10;
        if (c(f10, f11, i10, 2)) {
            r11 = (r10 == true ? 1 : 0) | 2;
        }
        ?? r12 = r11;
        if (c(f11, f10, i10, 8)) {
            i11 = (r11 == true ? 1 : 0) | 8;
        }
        if (r12 == 0) {
            r12 = i11;
            return;
        }
        r12 = i11;
        int[] iArr = this.f4124i;
        iArr[i10] = (iArr[i10] | r12) == true ? 1 : 0;
        this.f4134s.f(r12, i10);
    }

    private void I(float f10, float f11, int i10) {
        s(i10);
        float[] fArr = this.f4119d;
        this.f4121f[i10] = f10;
        fArr[i10] = f10;
        float[] fArr2 = this.f4120e;
        this.f4122g[i10] = f11;
        fArr2[i10] = f11;
        this.f4123h[i10] = y((int) f10, (int) f11);
        this.f4126k |= 1 << i10;
    }

    private void J(MotionEvent motionEvent) {
        int pointerCount = motionEvent.getPointerCount();
        for (int i10 = 0; i10 < pointerCount; i10++) {
            int pointerId = motionEvent.getPointerId(i10);
            if (D(pointerId)) {
                float x10 = motionEvent.getX(i10);
                float y10 = motionEvent.getY(i10);
                this.f4121f[pointerId] = x10;
                this.f4122g[pointerId] = y10;
            }
        }
    }

    private boolean c(float f10, float f11, int i10, int i11) {
        float fAbs = Math.abs(f10);
        float fAbs2 = Math.abs(f11);
        if ((this.f4123h[i10] & i11) != i11 || (this.f4132q & i11) == 0 || (this.f4125j[i10] & i11) == i11 || (this.f4124i[i10] & i11) == i11) {
            return false;
        }
        int i12 = this.f4117b;
        if (fAbs <= i12 && fAbs2 <= i12) {
            return false;
        }
        if (fAbs >= fAbs2 * 0.5f || !this.f4134s.g(i11)) {
            return (this.f4124i[i10] & i11) == 0 && fAbs > ((float) this.f4117b);
        }
        int[] iArr = this.f4125j;
        iArr[i10] = iArr[i10] | i11;
        return false;
    }

    private boolean f(View view, float f10, float f11) {
        if (view == null) {
            return false;
        }
        boolean z10 = this.f4134s.d(view) > 0;
        boolean z11 = this.f4134s.e(view) > 0;
        if (z10 && z11) {
            float f12 = (f10 * f10) + (f11 * f11);
            int i10 = this.f4117b;
            return f12 > ((float) (i10 * i10));
        }
        if (z10) {
            return Math.abs(f10) > ((float) this.f4117b);
        }
        return z11 && Math.abs(f11) > ((float) this.f4117b);
    }

    private float g(float f10, float f11, float f12) {
        float fAbs = Math.abs(f10);
        if (fAbs < f11) {
            return 0.0f;
        }
        if (fAbs > f12) {
            return f10 > 0.0f ? f12 : -f12;
        }
        return f10;
    }

    private int h(int i10, int i11, int i12) {
        int iAbs = Math.abs(i10);
        if (iAbs < i11) {
            return 0;
        }
        if (iAbs > i12) {
            return i10 > 0 ? i12 : -i12;
        }
        return i10;
    }

    private void i() {
        float[] fArr = this.f4119d;
        if (fArr == null) {
            return;
        }
        Arrays.fill(fArr, 0.0f);
        Arrays.fill(this.f4120e, 0.0f);
        Arrays.fill(this.f4121f, 0.0f);
        Arrays.fill(this.f4122g, 0.0f);
        Arrays.fill(this.f4123h, 0);
        Arrays.fill(this.f4124i, 0);
        Arrays.fill(this.f4125j, 0);
        this.f4126k = 0;
    }

    private void j(int i10) {
        if (this.f4119d == null || !C(i10)) {
            return;
        }
        this.f4119d[i10] = 0.0f;
        this.f4120e[i10] = 0.0f;
        this.f4121f[i10] = 0.0f;
        this.f4122g[i10] = 0.0f;
        this.f4123h[i10] = 0;
        this.f4124i[i10] = 0;
        this.f4125j[i10] = 0;
        this.f4126k = (~(1 << i10)) & this.f4126k;
    }

    private int k(int i10, int i11, int i12) {
        if (i10 == 0) {
            return 0;
        }
        int width = this.f4137v.getWidth();
        float f10 = width / 2;
        float fQ = f10 + (q(Math.min(1.0f, Math.abs(i10) / width)) * f10);
        int iAbs = Math.abs(i11);
        return Math.min(iAbs > 0 ? Math.round(Math.abs(fQ / iAbs) * 1000.0f) * 4 : (int) (((Math.abs(i10) / i12) + 1.0f) * 256.0f), 600);
    }

    private int l(View view, int i10, int i11, int i12, int i13) {
        float f10;
        float f11;
        float f12;
        float f13;
        int iH = h(i12, (int) this.f4129n, (int) this.f4128m);
        int iH2 = h(i13, (int) this.f4129n, (int) this.f4128m);
        int iAbs = Math.abs(i10);
        int iAbs2 = Math.abs(i11);
        int iAbs3 = Math.abs(iH);
        int iAbs4 = Math.abs(iH2);
        int i14 = iAbs3 + iAbs4;
        int i15 = iAbs + iAbs2;
        if (iH != 0) {
            f10 = iAbs3;
            f11 = i14;
        } else {
            f10 = iAbs;
            f11 = i15;
        }
        float f14 = f10 / f11;
        if (iH2 != 0) {
            f12 = iAbs4;
            f13 = i14;
        } else {
            f12 = iAbs2;
            f13 = i15;
        }
        return (int) ((k(i10, iH, this.f4134s.d(view)) * f14) + (k(i11, iH2, this.f4134s.e(view)) * (f12 / f13)));
    }

    public static c n(ViewGroup viewGroup, float f10, AbstractC0060c abstractC0060c) {
        c cVarO = o(viewGroup, abstractC0060c);
        cVarO.f4117b = (int) (cVarO.f4117b * (1.0f / f10));
        return cVarO;
    }

    public static c o(ViewGroup viewGroup, AbstractC0060c abstractC0060c) {
        return new c(viewGroup.getContext(), viewGroup, abstractC0060c);
    }

    private void p(float f10, float f11) {
        this.f4136u = true;
        this.f4134s.l(this.f4135t, f10, f11);
        this.f4136u = false;
        if (this.f4116a == 1) {
            K(0);
        }
    }

    private float q(float f10) {
        return (float) Math.sin((f10 - 0.5f) * 0.47123894f);
    }

    private void r(int i10, int i11, int i12, int i13) {
        int left = this.f4135t.getLeft();
        int top = this.f4135t.getTop();
        if (i12 != 0) {
            i10 = this.f4134s.a(this.f4135t, i10, i12);
            C1382f0.X(this.f4135t, i10 - left);
        }
        int i14 = i10;
        if (i13 != 0) {
            i11 = this.f4134s.b(this.f4135t, i11, i13);
            C1382f0.Y(this.f4135t, i11 - top);
        }
        int i15 = i11;
        if (i12 == 0 && i13 == 0) {
            return;
        }
        this.f4134s.k(this.f4135t, i14, i15, i14 - left, i15 - top);
    }

    private void s(int i10) {
        float[] fArr = this.f4119d;
        if (fArr == null || fArr.length <= i10) {
            int i11 = i10 + 1;
            float[] fArr2 = new float[i11];
            float[] fArr3 = new float[i11];
            float[] fArr4 = new float[i11];
            float[] fArr5 = new float[i11];
            int[] iArr = new int[i11];
            int[] iArr2 = new int[i11];
            int[] iArr3 = new int[i11];
            if (fArr != null) {
                System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
                float[] fArr6 = this.f4120e;
                System.arraycopy(fArr6, 0, fArr3, 0, fArr6.length);
                float[] fArr7 = this.f4121f;
                System.arraycopy(fArr7, 0, fArr4, 0, fArr7.length);
                float[] fArr8 = this.f4122g;
                System.arraycopy(fArr8, 0, fArr5, 0, fArr8.length);
                int[] iArr4 = this.f4123h;
                System.arraycopy(iArr4, 0, iArr, 0, iArr4.length);
                int[] iArr5 = this.f4124i;
                System.arraycopy(iArr5, 0, iArr2, 0, iArr5.length);
                int[] iArr6 = this.f4125j;
                System.arraycopy(iArr6, 0, iArr3, 0, iArr6.length);
            }
            this.f4119d = fArr2;
            this.f4120e = fArr3;
            this.f4121f = fArr4;
            this.f4122g = fArr5;
            this.f4123h = iArr;
            this.f4124i = iArr2;
            this.f4125j = iArr3;
        }
    }

    private boolean u(int i10, int i11, int i12, int i13) {
        int left = this.f4135t.getLeft();
        int top = this.f4135t.getTop();
        int i14 = i10 - left;
        int i15 = i11 - top;
        if (i14 == 0 && i15 == 0) {
            this.f4133r.abortAnimation();
            K(0);
            return false;
        }
        this.f4133r.startScroll(left, top, i14, i15, l(this.f4135t, i14, i15, i12, i13));
        K(2);
        return true;
    }

    private int y(int i10, int i11) {
        int i12 = i10 < this.f4137v.getLeft() + this.f4130o ? 1 : 0;
        if (i11 < this.f4137v.getTop() + this.f4130o) {
            i12 |= 4;
        }
        if (i10 > this.f4137v.getRight() - this.f4130o) {
            i12 |= 2;
        }
        return i11 > this.f4137v.getBottom() - this.f4130o ? i12 | 8 : i12;
    }

    public int A() {
        return this.f4116a;
    }

    public boolean B(int i10, int i11) {
        return E(this.f4135t, i10, i11);
    }

    public boolean C(int i10) {
        return ((1 << i10) & this.f4126k) != 0;
    }

    public boolean E(View view, int i10, int i11) {
        return view != null && i10 >= view.getLeft() && i10 < view.getRight() && i11 >= view.getTop() && i11 < view.getBottom();
    }

    public void F(MotionEvent motionEvent) {
        int i10;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            a();
        }
        if (this.f4127l == null) {
            this.f4127l = VelocityTracker.obtain();
        }
        this.f4127l.addMovement(motionEvent);
        int i11 = 0;
        if (actionMasked == 0) {
            float x10 = motionEvent.getX();
            float y10 = motionEvent.getY();
            int pointerId = motionEvent.getPointerId(0);
            View viewT = t((int) x10, (int) y10);
            I(x10, y10, pointerId);
            R(viewT, pointerId);
            int i12 = this.f4123h[pointerId];
            int i13 = this.f4132q;
            if ((i12 & i13) != 0) {
                this.f4134s.h(i12 & i13, pointerId);
                return;
            }
            return;
        }
        if (actionMasked == 1) {
            if (this.f4116a == 1) {
                G();
            }
            a();
            return;
        }
        if (actionMasked == 2) {
            if (this.f4116a == 1) {
                if (D(this.f4118c)) {
                    int iFindPointerIndex = motionEvent.findPointerIndex(this.f4118c);
                    float x11 = motionEvent.getX(iFindPointerIndex);
                    float y11 = motionEvent.getY(iFindPointerIndex);
                    float[] fArr = this.f4121f;
                    int i14 = this.f4118c;
                    int i15 = (int) (x11 - fArr[i14]);
                    int i16 = (int) (y11 - this.f4122g[i14]);
                    r(this.f4135t.getLeft() + i15, this.f4135t.getTop() + i16, i15, i16);
                    J(motionEvent);
                    return;
                }
                return;
            }
            int pointerCount = motionEvent.getPointerCount();
            while (i11 < pointerCount) {
                int pointerId2 = motionEvent.getPointerId(i11);
                if (D(pointerId2)) {
                    float x12 = motionEvent.getX(i11);
                    float y12 = motionEvent.getY(i11);
                    float f10 = x12 - this.f4119d[pointerId2];
                    float f11 = y12 - this.f4120e[pointerId2];
                    H(f10, f11, pointerId2);
                    if (this.f4116a != 1) {
                        View viewT2 = t((int) x12, (int) y12);
                        if (f(viewT2, f10, f11) && R(viewT2, pointerId2)) {
                            break;
                        }
                    } else {
                        break;
                    }
                }
                i11++;
            }
            J(motionEvent);
            return;
        }
        if (actionMasked == 3) {
            if (this.f4116a == 1) {
                p(0.0f, 0.0f);
            }
            a();
            return;
        }
        if (actionMasked == 5) {
            int pointerId3 = motionEvent.getPointerId(actionIndex);
            float x13 = motionEvent.getX(actionIndex);
            float y13 = motionEvent.getY(actionIndex);
            I(x13, y13, pointerId3);
            if (this.f4116a != 0) {
                if (B((int) x13, (int) y13)) {
                    R(this.f4135t, pointerId3);
                    return;
                }
                return;
            } else {
                R(t((int) x13, (int) y13), pointerId3);
                int i17 = this.f4123h[pointerId3];
                int i18 = this.f4132q;
                if ((i17 & i18) != 0) {
                    this.f4134s.h(i17 & i18, pointerId3);
                    return;
                }
                return;
            }
        }
        if (actionMasked != 6) {
            return;
        }
        int pointerId4 = motionEvent.getPointerId(actionIndex);
        if (this.f4116a == 1 && pointerId4 == this.f4118c) {
            int pointerCount2 = motionEvent.getPointerCount();
            while (true) {
                if (i11 >= pointerCount2) {
                    i10 = -1;
                    break;
                }
                int pointerId5 = motionEvent.getPointerId(i11);
                if (pointerId5 != this.f4118c) {
                    View viewT3 = t((int) motionEvent.getX(i11), (int) motionEvent.getY(i11));
                    View view = this.f4135t;
                    if (viewT3 == view && R(view, pointerId5)) {
                        i10 = this.f4118c;
                        break;
                    }
                }
                i11++;
            }
            if (i10 == -1) {
                G();
            }
        }
        j(pointerId4);
    }

    void K(int i10) {
        this.f4137v.removeCallbacks(this.f4138w);
        if (this.f4116a != i10) {
            this.f4116a = i10;
            this.f4134s.j(i10);
            if (this.f4116a == 0) {
                this.f4135t = null;
            }
        }
    }

    public void L(int i10) {
        this.f4130o = i10;
    }

    public void M(int i10) {
        this.f4132q = i10;
    }

    public void N(float f10) {
        this.f4129n = f10;
    }

    public boolean O(int i10, int i11) {
        if (this.f4136u) {
            return u(i10, i11, (int) this.f4127l.getXVelocity(this.f4118c), (int) this.f4127l.getYVelocity(this.f4118c));
        }
        throw new IllegalStateException("Cannot settleCapturedViewAt outside of a call to Callback#onViewReleased");
    }

    /* JADX WARN: Code duplicated, block: B:54:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ff  */
    public boolean P(MotionEvent motionEvent) {
        boolean z10;
        View viewT;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            a();
        }
        if (this.f4127l == null) {
            this.f4127l = VelocityTracker.obtain();
        }
        this.f4127l.addMovement(motionEvent);
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                a();
            } else if (actionMasked != 2) {
                if (actionMasked == 3) {
                    a();
                } else if (actionMasked == 5) {
                    int pointerId = motionEvent.getPointerId(actionIndex);
                    float x10 = motionEvent.getX(actionIndex);
                    float y10 = motionEvent.getY(actionIndex);
                    I(x10, y10, pointerId);
                    int i10 = this.f4116a;
                    if (i10 == 0) {
                        int i11 = this.f4123h[pointerId];
                        int i12 = this.f4132q;
                        if ((i11 & i12) != 0) {
                            this.f4134s.h(i11 & i12, pointerId);
                        }
                    } else if (i10 == 2 && (viewT = t((int) x10, (int) y10)) == this.f4135t) {
                        R(viewT, pointerId);
                    }
                } else if (actionMasked == 6) {
                    j(motionEvent.getPointerId(actionIndex));
                }
            } else if (this.f4119d != null && this.f4120e != null) {
                int pointerCount = motionEvent.getPointerCount();
                for (int i13 = 0; i13 < pointerCount; i13++) {
                    int pointerId2 = motionEvent.getPointerId(i13);
                    if (D(pointerId2)) {
                        float x11 = motionEvent.getX(i13);
                        float y11 = motionEvent.getY(i13);
                        float f10 = x11 - this.f4119d[pointerId2];
                        float f11 = y11 - this.f4120e[pointerId2];
                        View viewT2 = t((int) x11, (int) y11);
                        boolean z11 = viewT2 != null && f(viewT2, f10, f11);
                        if (!z11) {
                            H(f10, f11, pointerId2);
                            if (this.f4116a != 1) {
                                break;
                            }
                        } else {
                            int left = viewT2.getLeft();
                            int i14 = (int) f10;
                            int iA = this.f4134s.a(viewT2, left + i14, i14);
                            int top = viewT2.getTop();
                            int i15 = (int) f11;
                            int iB = this.f4134s.b(viewT2, top + i15, i15);
                            int iD = this.f4134s.d(viewT2);
                            int iE = this.f4134s.e(viewT2);
                            if ((iD == 0 || (iD > 0 && iA == left)) && (iE == 0 || (iE > 0 && iB == top))) {
                                break;
                            }
                            H(f10, f11, pointerId2);
                            if (this.f4116a != 1 || (z11 && R(viewT2, pointerId2))) {
                                break;
                            }
                        }
                    }
                }
                J(motionEvent);
            }
            z10 = false;
        } else {
            float x12 = motionEvent.getX();
            float y12 = motionEvent.getY();
            z10 = false;
            int pointerId3 = motionEvent.getPointerId(0);
            I(x12, y12, pointerId3);
            View viewT3 = t((int) x12, (int) y12);
            if (viewT3 == this.f4135t && this.f4116a == 2) {
                R(viewT3, pointerId3);
            }
            int i16 = this.f4123h[pointerId3];
            int i17 = this.f4132q;
            if ((i16 & i17) != 0) {
                this.f4134s.h(i16 & i17, pointerId3);
            }
        }
        if (this.f4116a == 1) {
            return true;
        }
        return z10;
    }

    public boolean Q(View view, int i10, int i11) {
        this.f4135t = view;
        this.f4118c = -1;
        boolean zU = u(i10, i11, 0, 0);
        if (!zU && this.f4116a == 0 && this.f4135t != null) {
            this.f4135t = null;
        }
        return zU;
    }

    boolean R(View view, int i10) {
        if (view == this.f4135t && this.f4118c == i10) {
            return true;
        }
        if (view == null || !this.f4134s.m(view, i10)) {
            return false;
        }
        this.f4118c = i10;
        b(view, i10);
        return true;
    }

    public void a() {
        this.f4118c = -1;
        i();
        VelocityTracker velocityTracker = this.f4127l;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f4127l = null;
        }
    }

    public void b(View view, int i10) {
        if (view.getParent() == this.f4137v) {
            this.f4135t = view;
            this.f4118c = i10;
            this.f4134s.i(view, i10);
            K(1);
            return;
        }
        throw new IllegalArgumentException("captureChildView: parameter must be a descendant of the ViewDragHelper's tracked parent view (" + this.f4137v + ")");
    }

    public boolean d(int i10) {
        int length = this.f4119d.length;
        for (int i11 = 0; i11 < length; i11++) {
            if (e(i10, i11)) {
                return true;
            }
        }
        return false;
    }

    public boolean e(int i10, int i11) {
        if (!C(i11)) {
            return false;
        }
        boolean z10 = (i10 & 1) == 1;
        boolean z11 = (i10 & 2) == 2;
        float f10 = this.f4121f[i11] - this.f4119d[i11];
        float f11 = this.f4122g[i11] - this.f4120e[i11];
        if (z10 && z11) {
            float f12 = (f10 * f10) + (f11 * f11);
            int i12 = this.f4117b;
            return f12 > ((float) (i12 * i12));
        }
        if (z10) {
            return Math.abs(f10) > ((float) this.f4117b);
        }
        return z11 && Math.abs(f11) > ((float) this.f4117b);
    }

    public boolean m(boolean z10) {
        if (this.f4116a == 2) {
            boolean zComputeScrollOffset = this.f4133r.computeScrollOffset();
            int currX = this.f4133r.getCurrX();
            int currY = this.f4133r.getCurrY();
            int left = currX - this.f4135t.getLeft();
            int top = currY - this.f4135t.getTop();
            if (left != 0) {
                C1382f0.X(this.f4135t, left);
            }
            if (top != 0) {
                C1382f0.Y(this.f4135t, top);
            }
            if (left != 0 || top != 0) {
                this.f4134s.k(this.f4135t, currX, currY, left, top);
            }
            if (zComputeScrollOffset && currX == this.f4133r.getFinalX() && currY == this.f4133r.getFinalY()) {
                this.f4133r.abortAnimation();
                zComputeScrollOffset = false;
            }
            if (!zComputeScrollOffset) {
                if (z10) {
                    this.f4137v.post(this.f4138w);
                } else {
                    K(0);
                }
            }
        }
        return this.f4116a == 2;
    }

    public View t(int i10, int i11) {
        for (int childCount = this.f4137v.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = this.f4137v.getChildAt(this.f4134s.c(childCount));
            if (i10 >= childAt.getLeft() && i10 < childAt.getRight() && i11 >= childAt.getTop() && i11 < childAt.getBottom()) {
                return childAt;
            }
        }
        return null;
    }

    public View v() {
        return this.f4135t;
    }

    public int w() {
        return this.f4131p;
    }

    public int x() {
        return this.f4130o;
    }

    public int z() {
        return this.f4117b;
    }

    /* JADX INFO: renamed from: J0.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ViewDragHelper.java */
    public static abstract class AbstractC0060c {
        public abstract int a(View view, int i10, int i11);

        public abstract int b(View view, int i10, int i11);

        public int d(View view) {
            return 0;
        }

        public int e(View view) {
            return 0;
        }

        public boolean g(int i10) {
            return false;
        }

        public abstract void j(int i10);

        public abstract void k(View view, int i10, int i11, int i12, int i13);

        public abstract void l(View view, float f10, float f11);

        public abstract boolean m(View view, int i10);

        public int c(int i10) {
            return i10;
        }

        public void f(int i10, int i11) {
        }

        public void h(int i10, int i11) {
        }

        public void i(View view, int i10) {
        }
    }
}
