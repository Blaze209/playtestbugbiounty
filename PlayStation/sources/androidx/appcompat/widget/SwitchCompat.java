package androidx.appcompat.widget;

import android.R;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.InputFilter;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.TransformationMethod;
import android.util.AttributeSet;
import android.util.Property;
import android.view.ActionMode;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.CompoundButton;
import androidx.core.view.C1382f0;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public class SwitchCompat extends CompoundButton {

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private static final Property<SwitchCompat, Float> f14531o0 = new a(Float.class, "thumbPos");

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private static final int[] f14532p0 = {R.attr.state_checked};

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private PorterDuff.Mode f14533A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private boolean f14534B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private boolean f14535C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private int f14536D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private int f14537E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private int f14538F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private boolean f14539G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private CharSequence f14540H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private CharSequence f14541I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private CharSequence f14542J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private CharSequence f14543K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private boolean f14544L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private int f14545M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private int f14546N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private float f14547O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private float f14548P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private VelocityTracker f14549Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private int f14550R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    float f14551S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private int f14552T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private int f14553U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private int f14554V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private int f14555W;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private int f14556a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private int f14557b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private int f14558c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private boolean f14559d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private final TextPaint f14560e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private ColorStateList f14561f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private Layout f14562g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private Layout f14563h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private TransformationMethod f14564i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    ObjectAnimator f14565j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private final C f14566k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private C1359n f14567l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private b f14568m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private final Rect f14569n0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Drawable f14570q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private ColorStateList f14571u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private PorterDuff.Mode f14572v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f14573w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f14574x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private Drawable f14575y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private ColorStateList f14576z;

    class a extends Property<SwitchCompat, Float> {
        a(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(SwitchCompat switchCompat) {
            return Float.valueOf(switchCompat.f14551S);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(SwitchCompat switchCompat, Float f10) {
            switchCompat.setThumbPosition(f10.floatValue());
        }
    }

    static class b extends androidx.emoji2.text.e.AbstractC0218e {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final Reference<SwitchCompat> f14577q;

        b(SwitchCompat switchCompat) {
            this.f14577q = new WeakReference(switchCompat);
        }

        @Override // androidx.emoji2.text.e.AbstractC0218e
        public void a(Throwable th) {
            SwitchCompat switchCompat = this.f14577q.get();
            if (switchCompat != null) {
                switchCompat.j();
            }
        }

        @Override // androidx.emoji2.text.e.AbstractC0218e
        public void b() {
            SwitchCompat switchCompat = this.f14577q.get();
            if (switchCompat != null) {
                switchCompat.j();
            }
        }
    }

    public SwitchCompat(Context context) {
        this(context, null);
    }

    private void a(boolean z10) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, f14531o0, z10 ? 1.0f : 0.0f);
        this.f14565j0 = objectAnimatorOfFloat;
        objectAnimatorOfFloat.setDuration(250L);
        this.f14565j0.setAutoCancel(true);
        this.f14565j0.start();
    }

    private void b() {
        Drawable drawable = this.f14570q;
        if (drawable != null) {
            if (this.f14573w || this.f14574x) {
                Drawable drawableMutate = androidx.core.graphics.drawable.a.r(drawable).mutate();
                this.f14570q = drawableMutate;
                if (this.f14573w) {
                    androidx.core.graphics.drawable.a.o(drawableMutate, this.f14571u);
                }
                if (this.f14574x) {
                    androidx.core.graphics.drawable.a.p(this.f14570q, this.f14572v);
                }
                if (this.f14570q.isStateful()) {
                    this.f14570q.setState(getDrawableState());
                }
            }
        }
    }

    private void c() {
        Drawable drawable = this.f14575y;
        if (drawable != null) {
            if (this.f14534B || this.f14535C) {
                Drawable drawableMutate = androidx.core.graphics.drawable.a.r(drawable).mutate();
                this.f14575y = drawableMutate;
                if (this.f14534B) {
                    androidx.core.graphics.drawable.a.o(drawableMutate, this.f14576z);
                }
                if (this.f14535C) {
                    androidx.core.graphics.drawable.a.p(this.f14575y, this.f14533A);
                }
                if (this.f14575y.isStateful()) {
                    this.f14575y.setState(getDrawableState());
                }
            }
        }
    }

    private void d() {
        ObjectAnimator objectAnimator = this.f14565j0;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }

    private void e(MotionEvent motionEvent) {
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        motionEventObtain.setAction(3);
        super.onTouchEvent(motionEventObtain);
        motionEventObtain.recycle();
    }

    private static float f(float f10, float f11, float f12) {
        if (f10 < f11) {
            return f11;
        }
        return f10 > f12 ? f12 : f10;
    }

    private CharSequence g(CharSequence charSequence) {
        TransformationMethod transformationMethodF = getEmojiTextViewHelper().f(this.f14564i0);
        return transformationMethodF != null ? transformationMethodF.getTransformation(charSequence, this) : charSequence;
    }

    private C1359n getEmojiTextViewHelper() {
        if (this.f14567l0 == null) {
            this.f14567l0 = new C1359n(this);
        }
        return this.f14567l0;
    }

    private boolean getTargetCheckedState() {
        return this.f14551S > 0.5f;
    }

    private int getThumbOffset() {
        return (int) (((o0.b(this) ? 1.0f - this.f14551S : this.f14551S) * getThumbScrollRange()) + 0.5f);
    }

    private int getThumbScrollRange() {
        Drawable drawable = this.f14575y;
        if (drawable == null) {
            return 0;
        }
        Rect rect = this.f14569n0;
        drawable.getPadding(rect);
        Drawable drawable2 = this.f14570q;
        Rect rectD = drawable2 != null ? O.d(drawable2) : O.f14418c;
        return ((((this.f14552T - this.f14554V) - rect.left) - rect.right) - rectD.left) - rectD.right;
    }

    private boolean h(float f10, float f11) {
        if (this.f14570q == null) {
            return false;
        }
        int thumbOffset = getThumbOffset();
        this.f14570q.getPadding(this.f14569n0);
        int i10 = this.f14556a0;
        int i11 = this.f14546N;
        int i12 = i10 - i11;
        int i13 = (this.f14555W + thumbOffset) - i11;
        int i14 = this.f14554V + i13;
        Rect rect = this.f14569n0;
        return f10 > ((float) i13) && f10 < ((float) (((i14 + rect.left) + rect.right) + i11)) && f11 > ((float) i12) && f11 < ((float) (this.f14558c0 + i11));
    }

    private Layout i(CharSequence charSequence) {
        TextPaint textPaint = this.f14560e0;
        return new StaticLayout(charSequence, textPaint, charSequence != null ? (int) Math.ceil(Layout.getDesiredWidth(charSequence, textPaint)) : 0, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
    }

    private void k() {
        if (Build.VERSION.SDK_INT >= 30) {
            CharSequence string = this.f14542J;
            if (string == null) {
                string = getResources().getString(p067e.h.f31401b);
            }
            C1382f0.H0(this, string);
        }
    }

    private void l() {
        if (Build.VERSION.SDK_INT >= 30) {
            CharSequence string = this.f14540H;
            if (string == null) {
                string = getResources().getString(p067e.h.f31402c);
            }
            C1382f0.H0(this, string);
        }
    }

    private void o(int i10, int i11) {
        Typeface typeface;
        if (i10 == 1) {
            typeface = Typeface.SANS_SERIF;
        } else if (i10 != 2) {
            typeface = i10 != 3 ? null : Typeface.MONOSPACE;
        } else {
            typeface = Typeface.SERIF;
        }
        n(typeface, i11);
    }

    private void p() {
        if (this.f14568m0 == null && this.f14567l0.b() && androidx.emoji2.text.e.i()) {
            androidx.emoji2.text.e eVarC = androidx.emoji2.text.e.c();
            int iE = eVarC.e();
            if (iE == 3 || iE == 0) {
                b bVar = new b(this);
                this.f14568m0 = bVar;
                eVarC.t(bVar);
            }
        }
    }

    private void q(MotionEvent motionEvent) {
        this.f14545M = 0;
        boolean targetCheckedState = true;
        boolean z10 = motionEvent.getAction() == 1 && isEnabled();
        boolean zIsChecked = isChecked();
        if (z10) {
            this.f14549Q.computeCurrentVelocity(1000);
            float xVelocity = this.f14549Q.getXVelocity();
            if (Math.abs(xVelocity) <= this.f14550R) {
                targetCheckedState = getTargetCheckedState();
            } else if (!o0.b(this) ? xVelocity <= 0.0f : xVelocity >= 0.0f) {
                targetCheckedState = false;
            }
        } else {
            targetCheckedState = zIsChecked;
        }
        if (targetCheckedState != zIsChecked) {
            playSoundEffect(0);
        }
        setChecked(targetCheckedState);
        e(motionEvent);
    }

    private void setTextOffInternal(CharSequence charSequence) {
        this.f14542J = charSequence;
        this.f14543K = g(charSequence);
        this.f14563h0 = null;
        if (this.f14544L) {
            p();
        }
    }

    private void setTextOnInternal(CharSequence charSequence) {
        this.f14540H = charSequence;
        this.f14541I = g(charSequence);
        this.f14562g0 = null;
        if (this.f14544L) {
            p();
        }
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        int i10;
        int i11;
        Rect rect = this.f14569n0;
        int i12 = this.f14555W;
        int i13 = this.f14556a0;
        int i14 = this.f14557b0;
        int i15 = this.f14558c0;
        int thumbOffset = getThumbOffset() + i12;
        Drawable drawable = this.f14570q;
        Rect rectD = drawable != null ? O.d(drawable) : O.f14418c;
        Drawable drawable2 = this.f14575y;
        if (drawable2 != null) {
            drawable2.getPadding(rect);
            int i16 = rect.left;
            thumbOffset += i16;
            if (rectD != null) {
                int i17 = rectD.left;
                if (i17 > i16) {
                    i12 += i17 - i16;
                }
                int i18 = rectD.top;
                int i19 = rect.top;
                i10 = i18 > i19 ? (i18 - i19) + i13 : i13;
                int i20 = rectD.right;
                int i21 = rect.right;
                if (i20 > i21) {
                    i14 -= i20 - i21;
                }
                int i22 = rectD.bottom;
                int i23 = rect.bottom;
                if (i22 > i23) {
                    i11 = i15 - (i22 - i23);
                }
                this.f14575y.setBounds(i12, i10, i14, i11);
            } else {
                i10 = i13;
            }
            i11 = i15;
            this.f14575y.setBounds(i12, i10, i14, i11);
        }
        Drawable drawable3 = this.f14570q;
        if (drawable3 != null) {
            drawable3.getPadding(rect);
            int i24 = thumbOffset - rect.left;
            int i25 = thumbOffset + this.f14554V + rect.right;
            this.f14570q.setBounds(i24, i13, i25, i15);
            Drawable background = getBackground();
            if (background != null) {
                androidx.core.graphics.drawable.a.l(background, i24, i13, i25, i15);
            }
        }
        super.draw(canvas);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void drawableHotspotChanged(float f10, float f11) {
        super.drawableHotspotChanged(f10, f11);
        Drawable drawable = this.f14570q;
        if (drawable != null) {
            androidx.core.graphics.drawable.a.k(drawable, f10, f11);
        }
        Drawable drawable2 = this.f14575y;
        if (drawable2 != null) {
            androidx.core.graphics.drawable.a.k(drawable2, f10, f11);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f14570q;
        boolean state = (drawable == null || !drawable.isStateful()) ? false : drawable.setState(drawableState);
        Drawable drawable2 = this.f14575y;
        if (drawable2 != null && drawable2.isStateful()) {
            state |= drawable2.setState(drawableState);
        }
        if (state) {
            invalidate();
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingLeft() {
        if (!o0.b(this)) {
            return super.getCompoundPaddingLeft();
        }
        int compoundPaddingLeft = super.getCompoundPaddingLeft() + this.f14552T;
        return !TextUtils.isEmpty(getText()) ? compoundPaddingLeft + this.f14538F : compoundPaddingLeft;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingRight() {
        if (o0.b(this)) {
            return super.getCompoundPaddingRight();
        }
        int compoundPaddingRight = super.getCompoundPaddingRight() + this.f14552T;
        return !TextUtils.isEmpty(getText()) ? compoundPaddingRight + this.f14538F : compoundPaddingRight;
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return androidx.core.widget.i.q(super.getCustomSelectionActionModeCallback());
    }

    public boolean getShowText() {
        return this.f14544L;
    }

    public boolean getSplitTrack() {
        return this.f14539G;
    }

    public int getSwitchMinWidth() {
        return this.f14537E;
    }

    public int getSwitchPadding() {
        return this.f14538F;
    }

    public CharSequence getTextOff() {
        return this.f14542J;
    }

    public CharSequence getTextOn() {
        return this.f14540H;
    }

    public Drawable getThumbDrawable() {
        return this.f14570q;
    }

    protected final float getThumbPosition() {
        return this.f14551S;
    }

    public int getThumbTextPadding() {
        return this.f14536D;
    }

    public ColorStateList getThumbTintList() {
        return this.f14571u;
    }

    public PorterDuff.Mode getThumbTintMode() {
        return this.f14572v;
    }

    public Drawable getTrackDrawable() {
        return this.f14575y;
    }

    public ColorStateList getTrackTintList() {
        return this.f14576z;
    }

    public PorterDuff.Mode getTrackTintMode() {
        return this.f14533A;
    }

    void j() {
        setTextOnInternal(this.f14540H);
        setTextOffInternal(this.f14542J);
        requestLayout();
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f14570q;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.f14575y;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        ObjectAnimator objectAnimator = this.f14565j0;
        if (objectAnimator == null || !objectAnimator.isStarted()) {
            return;
        }
        this.f14565j0.end();
        this.f14565j0 = null;
    }

    public void m(Context context, int i10) {
        h0 h0VarT = h0.t(context, i10, p067e.j.f31510S2);
        ColorStateList colorStateListC = h0VarT.c(p067e.j.f31526W2);
        if (colorStateListC != null) {
            this.f14561f0 = colorStateListC;
        } else {
            this.f14561f0 = getTextColors();
        }
        int iF = h0VarT.f(p067e.j.f31514T2, 0);
        if (iF != 0) {
            float f10 = iF;
            if (f10 != this.f14560e0.getTextSize()) {
                this.f14560e0.setTextSize(f10);
                requestLayout();
            }
        }
        o(h0VarT.k(p067e.j.f31518U2, -1), h0VarT.k(p067e.j.f31522V2, -1));
        if (h0VarT.a(p067e.j.f31548b3, false)) {
            this.f14564i0 = new p129i.a(getContext());
        } else {
            this.f14564i0 = null;
        }
        setTextOnInternal(this.f14540H);
        setTextOffInternal(this.f14542J);
        h0VarT.x();
    }

    public void n(Typeface typeface, int i10) {
        if (i10 <= 0) {
            this.f14560e0.setFakeBoldText(false);
            this.f14560e0.setTextSkewX(0.0f);
            setSwitchTypeface(typeface);
        } else {
            Typeface typefaceDefaultFromStyle = typeface == null ? Typeface.defaultFromStyle(i10) : Typeface.create(typeface, i10);
            setSwitchTypeface(typefaceDefaultFromStyle);
            int i11 = (~(typefaceDefaultFromStyle != null ? typefaceDefaultFromStyle.getStyle() : 0)) & i10;
            this.f14560e0.setFakeBoldText((i11 & 1) != 0);
            this.f14560e0.setTextSkewX((i11 & 2) != 0 ? -0.25f : 0.0f);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected int[] onCreateDrawableState(int i10) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i10 + 1);
        if (isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f14532p0);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        int width;
        super.onDraw(canvas);
        Rect rect = this.f14569n0;
        Drawable drawable = this.f14575y;
        if (drawable != null) {
            drawable.getPadding(rect);
        } else {
            rect.setEmpty();
        }
        int i10 = this.f14556a0;
        int i11 = this.f14558c0;
        int i12 = i10 + rect.top;
        int i13 = i11 - rect.bottom;
        Drawable drawable2 = this.f14570q;
        if (drawable != null) {
            if (!this.f14539G || drawable2 == null) {
                drawable.draw(canvas);
            } else {
                Rect rectD = O.d(drawable2);
                drawable2.copyBounds(rect);
                rect.left += rectD.left;
                rect.right -= rectD.right;
                int iSave = canvas.save();
                canvas.clipRect(rect, Region.Op.DIFFERENCE);
                drawable.draw(canvas);
                canvas.restoreToCount(iSave);
            }
        }
        int iSave2 = canvas.save();
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
        Layout layout = getTargetCheckedState() ? this.f14562g0 : this.f14563h0;
        if (layout != null) {
            int[] drawableState = getDrawableState();
            ColorStateList colorStateList = this.f14561f0;
            if (colorStateList != null) {
                this.f14560e0.setColor(colorStateList.getColorForState(drawableState, 0));
            }
            this.f14560e0.drawableState = drawableState;
            if (drawable2 != null) {
                Rect bounds = drawable2.getBounds();
                width = bounds.left + bounds.right;
            } else {
                width = getWidth();
            }
            canvas.translate((width / 2) - (layout.getWidth() / 2), ((i12 + i13) / 2) - (layout.getHeight() / 2));
            layout.draw(canvas);
        }
        canvas.restoreToCount(iSave2);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("android.widget.Switch");
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.Switch");
        if (Build.VERSION.SDK_INT < 30) {
            CharSequence charSequence = isChecked() ? this.f14540H : this.f14542J;
            if (TextUtils.isEmpty(charSequence)) {
                return;
            }
            CharSequence text = accessibilityNodeInfo.getText();
            if (TextUtils.isEmpty(text)) {
                accessibilityNodeInfo.setText(charSequence);
                return;
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append(text);
            sb2.append(' ');
            sb2.append(charSequence);
            accessibilityNodeInfo.setText(sb2);
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int iMax;
        int width;
        int paddingLeft;
        int i14;
        int paddingTop;
        int height;
        super.onLayout(z10, i10, i11, i12, i13);
        int iMax2 = 0;
        if (this.f14570q != null) {
            Rect rect = this.f14569n0;
            Drawable drawable = this.f14575y;
            if (drawable != null) {
                drawable.getPadding(rect);
            } else {
                rect.setEmpty();
            }
            Rect rectD = O.d(this.f14570q);
            iMax = Math.max(0, rectD.left - rect.left);
            iMax2 = Math.max(0, rectD.right - rect.right);
        } else {
            iMax = 0;
        }
        if (o0.b(this)) {
            paddingLeft = getPaddingLeft() + iMax;
            width = ((this.f14552T + paddingLeft) - iMax) - iMax2;
        } else {
            width = (getWidth() - getPaddingRight()) - iMax2;
            paddingLeft = (width - this.f14552T) + iMax + iMax2;
        }
        int gravity = getGravity() & 112;
        if (gravity != 16) {
            if (gravity != 80) {
                paddingTop = getPaddingTop();
                i14 = this.f14553U;
            } else {
                height = getHeight() - getPaddingBottom();
                paddingTop = height - this.f14553U;
            }
            this.f14555W = paddingLeft;
            this.f14556a0 = paddingTop;
            this.f14558c0 = height;
            this.f14557b0 = width;
        }
        int paddingTop2 = ((getPaddingTop() + getHeight()) - getPaddingBottom()) / 2;
        i14 = this.f14553U;
        paddingTop = paddingTop2 - (i14 / 2);
        height = i14 + paddingTop;
        this.f14555W = paddingLeft;
        this.f14556a0 = paddingTop;
        this.f14558c0 = height;
        this.f14557b0 = width;
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i10, int i11) {
        int intrinsicWidth;
        int intrinsicHeight;
        if (this.f14544L) {
            if (this.f14562g0 == null) {
                this.f14562g0 = i(this.f14541I);
            }
            if (this.f14563h0 == null) {
                this.f14563h0 = i(this.f14543K);
            }
        }
        Rect rect = this.f14569n0;
        Drawable drawable = this.f14570q;
        int intrinsicHeight2 = 0;
        if (drawable != null) {
            drawable.getPadding(rect);
            intrinsicWidth = (this.f14570q.getIntrinsicWidth() - rect.left) - rect.right;
            intrinsicHeight = this.f14570q.getIntrinsicHeight();
        } else {
            intrinsicWidth = 0;
            intrinsicHeight = 0;
        }
        this.f14554V = Math.max(this.f14544L ? Math.max(this.f14562g0.getWidth(), this.f14563h0.getWidth()) + (this.f14536D * 2) : 0, intrinsicWidth);
        Drawable drawable2 = this.f14575y;
        if (drawable2 != null) {
            drawable2.getPadding(rect);
            intrinsicHeight2 = this.f14575y.getIntrinsicHeight();
        } else {
            rect.setEmpty();
        }
        int iMax = rect.left;
        int iMax2 = rect.right;
        Drawable drawable3 = this.f14570q;
        if (drawable3 != null) {
            Rect rectD = O.d(drawable3);
            iMax = Math.max(iMax, rectD.left);
            iMax2 = Math.max(iMax2, rectD.right);
        }
        int iMax3 = this.f14559d0 ? Math.max(this.f14537E, (this.f14554V * 2) + iMax + iMax2) : this.f14537E;
        int iMax4 = Math.max(intrinsicHeight2, intrinsicHeight);
        this.f14552T = iMax3;
        this.f14553U = iMax4;
        super.onMeasure(i10, i11);
        if (getMeasuredHeight() < iMax4) {
            setMeasuredDimension(getMeasuredWidthAndState(), iMax4);
        }
    }

    @Override // android.view.View
    public void onPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onPopulateAccessibilityEvent(accessibilityEvent);
        CharSequence charSequence = isChecked() ? this.f14540H : this.f14542J;
        if (charSequence != null) {
            accessibilityEvent.getText().add(charSequence);
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0089  */
    /* JADX WARN: Code duplicated, block: B:36:0x008d  */
    /* JADX WARN: Code duplicated, block: B:38:0x0094  */
    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        float f10;
        this.f14549Q.addMovement(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            float x10 = motionEvent.getX();
            float y10 = motionEvent.getY();
            if (isEnabled() && h(x10, y10)) {
                this.f14545M = 1;
                this.f14547O = x10;
                this.f14548P = y10;
            }
        } else if (actionMasked == 1) {
            if (this.f14545M == 2) {
                q(motionEvent);
                super.onTouchEvent(motionEvent);
                return true;
            }
            this.f14545M = 0;
            this.f14549Q.clear();
        } else if (actionMasked == 2) {
            int i10 = this.f14545M;
            if (i10 == 1) {
                float x11 = motionEvent.getX();
                float y11 = motionEvent.getY();
                if (Math.abs(x11 - this.f14547O) > this.f14546N || Math.abs(y11 - this.f14548P) > this.f14546N) {
                    this.f14545M = 2;
                    getParent().requestDisallowInterceptTouchEvent(true);
                    this.f14547O = x11;
                    this.f14548P = y11;
                    return true;
                }
            } else if (i10 == 2) {
                float x12 = motionEvent.getX();
                int thumbScrollRange = getThumbScrollRange();
                float f11 = x12 - this.f14547O;
                if (thumbScrollRange != 0) {
                    f10 = f11 / thumbScrollRange;
                } else {
                    f10 = f11 > 0.0f ? 1.0f : -1.0f;
                }
                if (o0.b(this)) {
                    f10 = -f10;
                }
                float f12 = f(this.f14551S + f10, 0.0f, 1.0f);
                if (f12 != this.f14551S) {
                    this.f14547O = x12;
                    setThumbPosition(f12);
                }
                return true;
            }
        } else if (actionMasked == 3) {
            if (this.f14545M == 2) {
                q(motionEvent);
                super.onTouchEvent(motionEvent);
                return true;
            }
            this.f14545M = 0;
            this.f14549Q.clear();
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z10) {
        super.setAllCaps(z10);
        getEmojiTextViewHelper().d(z10);
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z10) {
        super.setChecked(z10);
        boolean zIsChecked = isChecked();
        if (zIsChecked) {
            l();
        } else {
            k();
        }
        if (getWindowToken() != null && isLaidOut()) {
            a(zIsChecked);
        } else {
            d();
            setThumbPosition(zIsChecked ? 1.0f : 0.0f);
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(androidx.core.widget.i.r(this, callback));
    }

    public void setEmojiCompatEnabled(boolean z10) {
        getEmojiTextViewHelper().e(z10);
        setTextOnInternal(this.f14540H);
        setTextOffInternal(this.f14542J);
        requestLayout();
    }

    protected final void setEnforceSwitchWidth(boolean z10) {
        this.f14559d0 = z10;
        invalidate();
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().a(inputFilterArr));
    }

    public void setShowText(boolean z10) {
        if (this.f14544L != z10) {
            this.f14544L = z10;
            requestLayout();
            if (z10) {
                p();
            }
        }
    }

    public void setSplitTrack(boolean z10) {
        this.f14539G = z10;
        invalidate();
    }

    public void setSwitchMinWidth(int i10) {
        this.f14537E = i10;
        requestLayout();
    }

    public void setSwitchPadding(int i10) {
        this.f14538F = i10;
        requestLayout();
    }

    public void setSwitchTypeface(Typeface typeface) {
        if ((this.f14560e0.getTypeface() == null || this.f14560e0.getTypeface().equals(typeface)) && (this.f14560e0.getTypeface() != null || typeface == null)) {
            return;
        }
        this.f14560e0.setTypeface(typeface);
        requestLayout();
        invalidate();
    }

    public void setTextOff(CharSequence charSequence) {
        setTextOffInternal(charSequence);
        requestLayout();
        if (isChecked()) {
            return;
        }
        k();
    }

    public void setTextOn(CharSequence charSequence) {
        setTextOnInternal(charSequence);
        requestLayout();
        if (isChecked()) {
            l();
        }
    }

    public void setThumbDrawable(Drawable drawable) {
        Drawable drawable2 = this.f14570q;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f14570q = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        requestLayout();
    }

    void setThumbPosition(float f10) {
        this.f14551S = f10;
        invalidate();
    }

    public void setThumbResource(int i10) {
        setThumbDrawable(p083f.a.b(getContext(), i10));
    }

    public void setThumbTextPadding(int i10) {
        this.f14536D = i10;
        requestLayout();
    }

    public void setThumbTintList(ColorStateList colorStateList) {
        this.f14571u = colorStateList;
        this.f14573w = true;
        b();
    }

    public void setThumbTintMode(PorterDuff.Mode mode) {
        this.f14572v = mode;
        this.f14574x = true;
        b();
    }

    public void setTrackDrawable(Drawable drawable) {
        Drawable drawable2 = this.f14575y;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f14575y = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        requestLayout();
    }

    public void setTrackResource(int i10) {
        setTrackDrawable(p083f.a.b(getContext(), i10));
    }

    public void setTrackTintList(ColorStateList colorStateList) {
        this.f14576z = colorStateList;
        this.f14534B = true;
        c();
    }

    public void setTrackTintMode(PorterDuff.Mode mode) {
        this.f14533A = mode;
        this.f14535C = true;
        c();
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void toggle() {
        setChecked(!isChecked());
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f14570q || drawable == this.f14575y;
    }

    public SwitchCompat(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, p067e.a.f31244M);
    }

    public SwitchCompat(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f14571u = null;
        this.f14572v = null;
        this.f14573w = false;
        this.f14574x = false;
        this.f14576z = null;
        this.f14533A = null;
        this.f14534B = false;
        this.f14535C = false;
        this.f14549Q = VelocityTracker.obtain();
        this.f14559d0 = true;
        this.f14569n0 = new Rect();
        c0.a(this, getContext());
        TextPaint textPaint = new TextPaint(1);
        this.f14560e0 = textPaint;
        textPaint.density = getResources().getDisplayMetrics().density;
        h0 h0VarV = h0.v(context, attributeSet, p067e.j.f31435D2, i10, 0);
        C1382f0.l0(this, context, p067e.j.f31435D2, attributeSet, h0VarV.r(), i10, 0);
        Drawable drawableG = h0VarV.g(p067e.j.f31450G2);
        this.f14570q = drawableG;
        if (drawableG != null) {
            drawableG.setCallback(this);
        }
        Drawable drawableG2 = h0VarV.g(p067e.j.f31495P2);
        this.f14575y = drawableG2;
        if (drawableG2 != null) {
            drawableG2.setCallback(this);
        }
        setTextOnInternal(h0VarV.p(p067e.j.f31440E2));
        setTextOffInternal(h0VarV.p(p067e.j.f31445F2));
        this.f14544L = h0VarV.a(p067e.j.f31455H2, true);
        this.f14536D = h0VarV.f(p067e.j.f31480M2, 0);
        this.f14537E = h0VarV.f(p067e.j.f31465J2, 0);
        this.f14538F = h0VarV.f(p067e.j.f31470K2, 0);
        this.f14539G = h0VarV.a(p067e.j.f31460I2, false);
        ColorStateList colorStateListC = h0VarV.c(p067e.j.f31485N2);
        if (colorStateListC != null) {
            this.f14571u = colorStateListC;
            this.f14573w = true;
        }
        PorterDuff.Mode modeE = O.e(h0VarV.k(p067e.j.f31490O2, -1), null);
        if (this.f14572v != modeE) {
            this.f14572v = modeE;
            this.f14574x = true;
        }
        if (this.f14573w || this.f14574x) {
            b();
        }
        ColorStateList colorStateListC2 = h0VarV.c(p067e.j.f31500Q2);
        if (colorStateListC2 != null) {
            this.f14576z = colorStateListC2;
            this.f14534B = true;
        }
        PorterDuff.Mode modeE2 = O.e(h0VarV.k(p067e.j.f31505R2, -1), null);
        if (this.f14533A != modeE2) {
            this.f14533A = modeE2;
            this.f14535C = true;
        }
        if (this.f14534B || this.f14535C) {
            c();
        }
        int iN = h0VarV.n(p067e.j.f31475L2, 0);
        if (iN != 0) {
            m(context, iN);
        }
        C c10 = new C(this);
        this.f14566k0 = c10;
        c10.m(attributeSet, i10);
        h0VarV.x();
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f14546N = viewConfiguration.getScaledTouchSlop();
        this.f14550R = viewConfiguration.getScaledMinimumFlingVelocity();
        getEmojiTextViewHelper().c(attributeSet, i10);
        refreshDrawableState();
        setChecked(isChecked());
    }
}
