package p333v8;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.AnimatedStateListDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.autofill.AutofillManager;
import android.widget.CompoundButton;
import androidx.appcompat.widget.C1352g;
import androidx.appcompat.widget.h0;
import com.facebook.react.views.progressbar.ReactProgressBarViewManager;
import com.google.android.material.internal.r;
import com.google.android.material.internal.u;
import java.util.Iterator;
import java.util.LinkedHashSet;
import p243p8.e;
import p243p8.f;
import p243p8.j;
import p243p8.k;
import p243p8.l;

/* JADX INFO: compiled from: MaterialCheckBox.java */
/* JADX INFO: loaded from: classes2.dex */
public class a extends C1352g {

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private static final int f47816R = k.f42756w;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private static final int[] f47817S = {p243p8.b.f42502b0};

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private static final int[] f47818T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private static final int[][] f47819U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    @SuppressLint({"DiscouragedApi"})
    private static final int f47820V;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private boolean f47821A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private boolean f47822B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private boolean f47823C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private CharSequence f47824D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private Drawable f47825E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private Drawable f47826F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private boolean f47827G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    ColorStateList f47828H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    ColorStateList f47829I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private PorterDuff.Mode f47830J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private int f47831K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private int[] f47832L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private boolean f47833M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private CharSequence f47834N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private CompoundButton.OnCheckedChangeListener f47835O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private final androidx.vectordrawable.graphics.drawable.c f47836P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private final androidx.vectordrawable.graphics.drawable.b f47837Q;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final LinkedHashSet<c> f47838x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final LinkedHashSet<b> f47839y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private ColorStateList f47840z;

    /* JADX INFO: renamed from: v8.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MaterialCheckBox.java */
    class C0558a extends androidx.vectordrawable.graphics.drawable.b {
        C0558a() {
        }

        @Override // androidx.vectordrawable.graphics.drawable.b
        public void b(Drawable drawable) {
            super.b(drawable);
            ColorStateList colorStateList = a.this.f47828H;
            if (colorStateList != null) {
                androidx.core.graphics.drawable.a.o(drawable, colorStateList);
            }
        }

        @Override // androidx.vectordrawable.graphics.drawable.b
        public void c(Drawable drawable) {
            super.c(drawable);
            a aVar = a.this;
            ColorStateList colorStateList = aVar.f47828H;
            if (colorStateList != null) {
                androidx.core.graphics.drawable.a.n(drawable, colorStateList.getColorForState(aVar.f47832L, a.this.f47828H.getDefaultColor()));
            }
        }
    }

    /* JADX INFO: compiled from: MaterialCheckBox.java */
    public interface b {
        void a(a aVar, int i10);
    }

    /* JADX INFO: compiled from: MaterialCheckBox.java */
    public interface c {
        void a(a aVar, boolean z10);
    }

    /* JADX INFO: compiled from: MaterialCheckBox.java */
    static class d extends View.BaseSavedState {
        public static final Parcelable.Creator<d> CREATOR = new C0559a();

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f47842q;

        /* JADX INFO: renamed from: v8.a$d$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MaterialCheckBox.java */
        class C0559a implements Parcelable.Creator<d> {
            C0559a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public d createFromParcel(Parcel parcel) {
                return new d(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public d[] newArray(int i10) {
                return new d[i10];
            }
        }

        /* synthetic */ d(Parcel parcel, C0558a c0558a) {
            this(parcel);
        }

        private String a() {
            int i10 = this.f47842q;
            if (i10 != 1) {
                return i10 != 2 ? "unchecked" : ReactProgressBarViewManager.PROP_INDETERMINATE;
            }
            return "checked";
        }

        public String toString() {
            return "MaterialCheckBox.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " CheckedState=" + a() + "}";
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeValue(Integer.valueOf(this.f47842q));
        }

        d(Parcelable parcelable) {
            super(parcelable);
        }

        private d(Parcel parcel) {
            super(parcel);
            this.f47842q = ((Integer) parcel.readValue(getClass().getClassLoader())).intValue();
        }
    }

    static {
        int i10 = p243p8.b.f42500a0;
        f47818T = new int[]{i10};
        f47819U = new int[][]{new int[]{R.attr.state_enabled, i10}, new int[]{R.attr.state_enabled, R.attr.state_checked}, new int[]{R.attr.state_enabled, -16842912}, new int[]{-16842910, R.attr.state_checked}, new int[]{-16842910, -16842912}};
        f47820V = Resources.getSystem().getIdentifier("btn_check_material_anim", "drawable", "android");
    }

    public a(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, p243p8.b.f42509f);
    }

    private boolean c(h0 h0Var) {
        return h0Var.n(l.f42881N3, 0) == f47820V && h0Var.n(l.f42890O3, 0) == 0;
    }

    private void e() {
        this.f47825E = com.google.android.material.drawable.d.c(this.f47825E, this.f47828H, androidx.core.widget.c.c(this));
        this.f47826F = com.google.android.material.drawable.d.c(this.f47826F, this.f47829I, this.f47830J);
        g();
        h();
        super.setButtonDrawable(com.google.android.material.drawable.d.a(this.f47825E, this.f47826F));
        refreshDrawableState();
    }

    private void f() {
        if (Build.VERSION.SDK_INT < 30 || this.f47834N != null) {
            return;
        }
        super.setStateDescription(getButtonStateDescription());
    }

    private void g() {
        androidx.vectordrawable.graphics.drawable.c cVar;
        if (this.f47827G) {
            androidx.vectordrawable.graphics.drawable.c cVar2 = this.f47836P;
            if (cVar2 != null) {
                cVar2.f(this.f47837Q);
                this.f47836P.b(this.f47837Q);
            }
            Drawable drawable = this.f47825E;
            if (!(drawable instanceof AnimatedStateListDrawable) || (cVar = this.f47836P) == null) {
                return;
            }
            ((AnimatedStateListDrawable) drawable).addTransition(f.f42655b, f.f42653Z, cVar, false);
            ((AnimatedStateListDrawable) this.f47825E).addTransition(f.f42661h, f.f42653Z, this.f47836P, false);
        }
    }

    private String getButtonStateDescription() {
        int i10 = this.f47831K;
        if (i10 == 1) {
            return getResources().getString(j.f42715k);
        }
        return i10 == 0 ? getResources().getString(j.f42717m) : getResources().getString(j.f42716l);
    }

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.f47840z == null) {
            int[][] iArr = f47819U;
            int[] iArr2 = new int[iArr.length];
            int iD = p393z8.a.d(this, p243p8.b.f42513h);
            int iD2 = p393z8.a.d(this, p243p8.b.f42516j);
            int iD3 = p393z8.a.d(this, p243p8.b.f42525s);
            int iD4 = p393z8.a.d(this, p243p8.b.f42519m);
            iArr2[0] = p393z8.a.j(iD3, iD2, 1.0f);
            iArr2[1] = p393z8.a.j(iD3, iD, 1.0f);
            iArr2[2] = p393z8.a.j(iD3, iD4, 0.54f);
            iArr2[3] = p393z8.a.j(iD3, iD4, 0.38f);
            iArr2[4] = p393z8.a.j(iD3, iD4, 0.38f);
            this.f47840z = new ColorStateList(iArr, iArr2);
        }
        return this.f47840z;
    }

    private ColorStateList getSuperButtonTintList() {
        ColorStateList colorStateList = this.f47828H;
        if (colorStateList != null) {
            return colorStateList;
        }
        return super.getButtonTintList() != null ? super.getButtonTintList() : getSupportButtonTintList();
    }

    private void h() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        Drawable drawable = this.f47825E;
        if (drawable != null && (colorStateList2 = this.f47828H) != null) {
            androidx.core.graphics.drawable.a.o(drawable, colorStateList2);
        }
        Drawable drawable2 = this.f47826F;
        if (drawable2 == null || (colorStateList = this.f47829I) == null) {
            return;
        }
        androidx.core.graphics.drawable.a.o(drawable2, colorStateList);
    }

    public boolean d() {
        return this.f47823C;
    }

    @Override // android.widget.CompoundButton
    public Drawable getButtonDrawable() {
        return this.f47825E;
    }

    public Drawable getButtonIconDrawable() {
        return this.f47826F;
    }

    public ColorStateList getButtonIconTintList() {
        return this.f47829I;
    }

    public PorterDuff.Mode getButtonIconTintMode() {
        return this.f47830J;
    }

    @Override // android.widget.CompoundButton
    public ColorStateList getButtonTintList() {
        return this.f47828H;
    }

    public int getCheckedState() {
        return this.f47831K;
    }

    public CharSequence getErrorAccessibilityLabel() {
        return this.f47824D;
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public boolean isChecked() {
        return this.f47831K == 1;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f47821A && this.f47828H == null && this.f47829I == null) {
            setUseMaterialThemeColors(true);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected int[] onCreateDrawableState(int i10) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i10 + 2);
        if (getCheckedState() == 2) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f47817S);
        }
        if (d()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f47818T);
        }
        this.f47832L = com.google.android.material.drawable.d.e(iArrOnCreateDrawableState);
        i();
        return iArrOnCreateDrawableState;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        Drawable drawableA;
        if (!this.f47822B || !TextUtils.isEmpty(getText()) || (drawableA = androidx.core.widget.c.a(this)) == null) {
            super.onDraw(canvas);
            return;
        }
        int width = ((getWidth() - drawableA.getIntrinsicWidth()) / 2) * (u.g(this) ? -1 : 1);
        int iSave = canvas.save();
        canvas.translate(width, 0.0f);
        super.onDraw(canvas);
        canvas.restoreToCount(iSave);
        if (getBackground() != null) {
            Rect bounds = drawableA.getBounds();
            androidx.core.graphics.drawable.a.l(getBackground(), bounds.left + width, bounds.top, bounds.right + width, bounds.bottom);
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (accessibilityNodeInfo != null && d()) {
            accessibilityNodeInfo.setText(((Object) accessibilityNodeInfo.getText()) + ", " + ((Object) this.f47824D));
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof d)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        d dVar = (d) parcelable;
        super.onRestoreInstanceState(dVar.getSuperState());
        setCheckedState(dVar.f47842q);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public Parcelable onSaveInstanceState() {
        d dVar = new d(super.onSaveInstanceState());
        dVar.f47842q = getCheckedState();
        return dVar;
    }

    @Override // androidx.appcompat.widget.C1352g, android.widget.CompoundButton
    public void setButtonDrawable(int i10) {
        setButtonDrawable(p083f.a.b(getContext(), i10));
    }

    public void setButtonIconDrawable(Drawable drawable) {
        this.f47826F = drawable;
        e();
    }

    public void setButtonIconDrawableResource(int i10) {
        setButtonIconDrawable(p083f.a.b(getContext(), i10));
    }

    public void setButtonIconTintList(ColorStateList colorStateList) {
        if (this.f47829I == colorStateList) {
            return;
        }
        this.f47829I = colorStateList;
        e();
    }

    public void setButtonIconTintMode(PorterDuff.Mode mode) {
        if (this.f47830J == mode) {
            return;
        }
        this.f47830J = mode;
        e();
    }

    @Override // android.widget.CompoundButton
    public void setButtonTintList(ColorStateList colorStateList) {
        if (this.f47828H == colorStateList) {
            return;
        }
        this.f47828H = colorStateList;
        e();
    }

    @Override // android.widget.CompoundButton
    public void setButtonTintMode(PorterDuff.Mode mode) {
        setSupportButtonTintMode(mode);
        e();
    }

    public void setCenterIfNoTextEnabled(boolean z10) {
        this.f47822B = z10;
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z10) {
        setCheckedState(z10 ? 1 : 0);
    }

    public void setCheckedState(int i10) {
        CompoundButton.OnCheckedChangeListener onCheckedChangeListener;
        if (this.f47831K != i10) {
            this.f47831K = i10;
            super.setChecked(i10 == 1);
            refreshDrawableState();
            f();
            if (this.f47833M) {
                return;
            }
            this.f47833M = true;
            LinkedHashSet<b> linkedHashSet = this.f47839y;
            if (linkedHashSet != null) {
                Iterator<b> it = linkedHashSet.iterator();
                while (it.hasNext()) {
                    it.next().a(this, this.f47831K);
                }
            }
            if (this.f47831K != 2 && (onCheckedChangeListener = this.f47835O) != null) {
                onCheckedChangeListener.onCheckedChanged(this, isChecked());
            }
            AutofillManager autofillManager = (AutofillManager) getContext().getSystemService(AutofillManager.class);
            if (autofillManager != null) {
                autofillManager.notifyValueChanged(this);
            }
            this.f47833M = false;
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void setEnabled(boolean z10) {
        super.setEnabled(z10);
        i();
    }

    public void setErrorAccessibilityLabel(CharSequence charSequence) {
        this.f47824D = charSequence;
    }

    public void setErrorAccessibilityLabelResource(int i10) {
        setErrorAccessibilityLabel(i10 != 0 ? getResources().getText(i10) : null);
    }

    public void setErrorShown(boolean z10) {
        if (this.f47823C == z10) {
            return;
        }
        this.f47823C = z10;
        refreshDrawableState();
        Iterator<c> it = this.f47838x.iterator();
        while (it.hasNext()) {
            it.next().a(this, this.f47823C);
        }
    }

    @Override // android.widget.CompoundButton
    public void setOnCheckedChangeListener(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.f47835O = onCheckedChangeListener;
    }

    @Override // android.widget.CompoundButton, android.view.View
    public void setStateDescription(CharSequence charSequence) {
        this.f47834N = charSequence;
        if (charSequence == null) {
            f();
        } else {
            super.setStateDescription(charSequence);
        }
    }

    public void setUseMaterialThemeColors(boolean z10) {
        this.f47821A = z10;
        if (z10) {
            androidx.core.widget.c.d(this, getMaterialThemeColorsTintList());
        } else {
            androidx.core.widget.c.d(this, null);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void toggle() {
        setChecked(!isChecked());
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public a(Context context, AttributeSet attributeSet, int i10) {
        int i11 = f47816R;
        super(N8.a.c(context, attributeSet, i10, i11), attributeSet, i10);
        this.f47838x = new LinkedHashSet<>();
        this.f47839y = new LinkedHashSet<>();
        this.f47836P = androidx.vectordrawable.graphics.drawable.c.a(getContext(), e.f42621g);
        this.f47837Q = new C0558a();
        Context context2 = getContext();
        this.f47825E = androidx.core.widget.c.a(this);
        this.f47828H = getSuperButtonTintList();
        setSupportButtonTintList(null);
        h0 h0VarJ = r.j(context2, attributeSet, l.f42872M3, i10, i11, new int[0]);
        this.f47826F = h0VarJ.g(l.f42899P3);
        if (this.f47825E != null && r.g(context2) && c(h0VarJ)) {
            super.setButtonDrawable((Drawable) null);
            this.f47825E = p083f.a.b(context2, e.f42620f);
            this.f47827G = true;
            if (this.f47826F == null) {
                this.f47826F = p083f.a.b(context2, e.f42622h);
            }
        }
        this.f47829I = G8.c.b(context2, h0VarJ, l.f42908Q3);
        this.f47830J = u.i(h0VarJ.k(l.f42917R3, -1), PorterDuff.Mode.SRC_IN);
        this.f47821A = h0VarJ.a(l.f42962W3, false);
        this.f47822B = h0VarJ.a(l.f42926S3, true);
        this.f47823C = h0VarJ.a(l.f42953V3, false);
        this.f47824D = h0VarJ.p(l.f42944U3);
        if (h0VarJ.s(l.f42935T3)) {
            setCheckedState(h0VarJ.k(l.f42935T3, 0));
        }
        h0VarJ.x();
        e();
    }

    @Override // androidx.appcompat.widget.C1352g, android.widget.CompoundButton
    public void setButtonDrawable(Drawable drawable) {
        this.f47825E = drawable;
        this.f47827G = false;
        e();
    }

    private void i() {
    }
}
