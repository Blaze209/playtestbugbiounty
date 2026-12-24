package androidx.appcompat.widget;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import android.view.textclassifier.TextClassifier;
import android.widget.TextView;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

/* JADX INFO: compiled from: AppCompatTextView.java */
/* JADX INFO: loaded from: classes.dex */
public class D extends TextView {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final C1350e f14388q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final C f14389u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final B f14390v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private C1359n f14391w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f14392x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private a f14393y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private Future<androidx.core.text.r> f14394z;

    /* JADX INFO: compiled from: AppCompatTextView.java */
    private interface a {
        void a(int[] iArr, int i10);

        int[] b();

        TextClassifier c();

        int d();

        void e(TextClassifier textClassifier);

        void f(int i10);

        void g(int i10, int i11, int i12, int i13);

        int h();

        int i();

        void j(int i10);

        int k();

        void l(int i10);

        void m(int i10, float f10);
    }

    /* JADX INFO: compiled from: AppCompatTextView.java */
    class c extends b {
        c() {
            super();
        }

        @Override // androidx.appcompat.widget.D.b, androidx.appcompat.widget.D.a
        public void f(int i10) {
            D.super.setLastBaselineToBottomHeight(i10);
        }

        @Override // androidx.appcompat.widget.D.b, androidx.appcompat.widget.D.a
        public void j(int i10) {
            D.super.setFirstBaselineToTopHeight(i10);
        }
    }

    /* JADX INFO: compiled from: AppCompatTextView.java */
    class d extends c {
        d() {
            super();
        }

        @Override // androidx.appcompat.widget.D.b, androidx.appcompat.widget.D.a
        public void m(int i10, float f10) {
            D.super.setLineHeight(i10, f10);
        }
    }

    public D(Context context) {
        this(context, null);
    }

    private C1359n getEmojiTextViewHelper() {
        if (this.f14391w == null) {
            this.f14391w = new C1359n(this);
        }
        return this.f14391w;
    }

    private void r() {
        Future<androidx.core.text.r> future = this.f14394z;
        if (future != null) {
            try {
                this.f14394z = null;
                androidx.core.widget.i.n(this, future.get());
            } catch (InterruptedException | ExecutionException unused) {
            }
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        C1350e c1350e = this.f14388q;
        if (c1350e != null) {
            c1350e.b();
        }
        C c10 = this.f14389u;
        if (c10 != null) {
            c10.b();
        }
    }

    @Override // android.widget.TextView
    public int getAutoSizeMaxTextSize() {
        if (o0.f14904c) {
            return getSuperCaller().d();
        }
        C c10 = this.f14389u;
        if (c10 != null) {
            return c10.e();
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeMinTextSize() {
        if (o0.f14904c) {
            return getSuperCaller().i();
        }
        C c10 = this.f14389u;
        if (c10 != null) {
            return c10.f();
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeStepGranularity() {
        if (o0.f14904c) {
            return getSuperCaller().k();
        }
        C c10 = this.f14389u;
        if (c10 != null) {
            return c10.g();
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int[] getAutoSizeTextAvailableSizes() {
        if (o0.f14904c) {
            return getSuperCaller().b();
        }
        C c10 = this.f14389u;
        return c10 != null ? c10.h() : new int[0];
    }

    @Override // android.widget.TextView
    @SuppressLint({"WrongConstant"})
    public int getAutoSizeTextType() {
        if (o0.f14904c) {
            return getSuperCaller().h() == 1 ? 1 : 0;
        }
        C c10 = this.f14389u;
        if (c10 != null) {
            return c10.i();
        }
        return 0;
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return androidx.core.widget.i.q(super.getCustomSelectionActionModeCallback());
    }

    @Override // android.widget.TextView
    public int getFirstBaselineToTopHeight() {
        return androidx.core.widget.i.b(this);
    }

    @Override // android.widget.TextView
    public int getLastBaselineToBottomHeight() {
        return androidx.core.widget.i.c(this);
    }

    a getSuperCaller() {
        if (this.f14393y == null) {
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 34) {
                this.f14393y = new d();
            } else if (i10 >= 28) {
                this.f14393y = new c();
            } else {
                this.f14393y = new b();
            }
        }
        return this.f14393y;
    }

    public ColorStateList getSupportBackgroundTintList() {
        C1350e c1350e = this.f14388q;
        if (c1350e != null) {
            return c1350e.c();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C1350e c1350e = this.f14388q;
        if (c1350e != null) {
            return c1350e.d();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f14389u.j();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f14389u.k();
    }

    @Override // android.widget.TextView
    public CharSequence getText() {
        r();
        return super.getText();
    }

    @Override // android.widget.TextView
    public TextClassifier getTextClassifier() {
        B b10;
        return (Build.VERSION.SDK_INT >= 28 || (b10 = this.f14390v) == null) ? getSuperCaller().c() : b10.a();
    }

    public androidx.core.text.r.a getTextMetricsParamsCompat() {
        return androidx.core.widget.i.f(this);
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        this.f14389u.r(this, inputConnectionOnCreateInputConnection, editorInfo);
        return C1360o.a(inputConnectionOnCreateInputConnection, editorInfo, this);
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i10 = Build.VERSION.SDK_INT;
        if (i10 < 30 || i10 >= 33 || !onCheckIsTextEditor()) {
            return;
        }
        ((InputMethodManager) getContext().getSystemService("input_method")).isActive(this);
    }

    @Override // android.widget.TextView, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        C c10 = this.f14389u;
        if (c10 != null) {
            c10.o(z10, i10, i11, i12, i13);
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected void onMeasure(int i10, int i11) {
        r();
        super.onMeasure(i10, i11);
    }

    @Override // android.widget.TextView
    protected void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        super.onTextChanged(charSequence, i10, i11, i12);
        C c10 = this.f14389u;
        if (c10 == null || o0.f14904c || !c10.l()) {
            return;
        }
        this.f14389u.c();
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z10) {
        super.setAllCaps(z10);
        getEmojiTextViewHelper().d(z10);
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeUniformWithConfiguration(int i10, int i11, int i12, int i13) {
        if (o0.f14904c) {
            getSuperCaller().g(i10, i11, i12, i13);
            return;
        }
        C c10 = this.f14389u;
        if (c10 != null) {
            c10.t(i10, i11, i12, i13);
        }
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeUniformWithPresetSizes(int[] iArr, int i10) {
        if (o0.f14904c) {
            getSuperCaller().a(iArr, i10);
            return;
        }
        C c10 = this.f14389u;
        if (c10 != null) {
            c10.u(iArr, i10);
        }
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeWithDefaults(int i10) {
        if (o0.f14904c) {
            getSuperCaller().l(i10);
            return;
        }
        C c10 = this.f14389u;
        if (c10 != null) {
            c10.v(i10);
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C1350e c1350e = this.f14388q;
        if (c1350e != null) {
            c1350e.f(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i10) {
        super.setBackgroundResource(i10);
        C1350e c1350e = this.f14388q;
        if (c1350e != null) {
            c1350e.g(i10);
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        C c10 = this.f14389u;
        if (c10 != null) {
            c10.p();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        C c10 = this.f14389u;
        if (c10 != null) {
            c10.p();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        C c10 = this.f14389u;
        if (c10 != null) {
            c10.p();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        C c10 = this.f14389u;
        if (c10 != null) {
            c10.p();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(androidx.core.widget.i.r(this, callback));
    }

    public void setEmojiCompatEnabled(boolean z10) {
        getEmojiTextViewHelper().e(z10);
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().a(inputFilterArr));
    }

    @Override // android.widget.TextView
    public void setFirstBaselineToTopHeight(int i10) {
        if (Build.VERSION.SDK_INT >= 28) {
            getSuperCaller().j(i10);
        } else {
            androidx.core.widget.i.j(this, i10);
        }
    }

    @Override // android.widget.TextView
    public void setLastBaselineToBottomHeight(int i10) {
        if (Build.VERSION.SDK_INT >= 28) {
            getSuperCaller().f(i10);
        } else {
            androidx.core.widget.i.k(this, i10);
        }
    }

    @Override // android.widget.TextView
    public void setLineHeight(int i10) {
        androidx.core.widget.i.l(this, i10);
    }

    public void setPrecomputedText(androidx.core.text.r rVar) {
        androidx.core.widget.i.n(this, rVar);
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C1350e c1350e = this.f14388q;
        if (c1350e != null) {
            c1350e.i(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C1350e c1350e = this.f14388q;
        if (c1350e != null) {
            c1350e.j(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        this.f14389u.w(colorStateList);
        this.f14389u.b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        this.f14389u.x(mode);
        this.f14389u.b();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i10) {
        super.setTextAppearance(context, i10);
        C c10 = this.f14389u;
        if (c10 != null) {
            c10.q(context, i10);
        }
    }

    @Override // android.widget.TextView
    public void setTextClassifier(TextClassifier textClassifier) {
        B b10;
        if (Build.VERSION.SDK_INT >= 28 || (b10 = this.f14390v) == null) {
            getSuperCaller().e(textClassifier);
        } else {
            b10.b(textClassifier);
        }
    }

    public void setTextFuture(Future<androidx.core.text.r> future) {
        this.f14394z = future;
        if (future != null) {
            requestLayout();
        }
    }

    public void setTextMetricsParamsCompat(androidx.core.text.r.a aVar) {
        androidx.core.widget.i.p(this, aVar);
    }

    @Override // android.widget.TextView
    public void setTextSize(int i10, float f10) {
        if (o0.f14904c) {
            super.setTextSize(i10, f10);
            return;
        }
        C c10 = this.f14389u;
        if (c10 != null) {
            c10.A(i10, f10);
        }
    }

    @Override // android.widget.TextView
    public void setTypeface(Typeface typeface, int i10) {
        if (this.f14392x) {
            return;
        }
        Typeface typefaceA = (typeface == null || i10 <= 0) ? null : androidx.core.graphics.g.a(getContext(), typeface, i10);
        this.f14392x = true;
        if (typefaceA != null) {
            typeface = typefaceA;
        }
        try {
            super.setTypeface(typeface, i10);
        } finally {
            this.f14392x = false;
        }
    }

    public D(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.textViewStyle);
    }

    @Override // android.widget.TextView
    public void setLineHeight(int i10, float f10) {
        if (Build.VERSION.SDK_INT >= 34) {
            getSuperCaller().m(i10, f10);
        } else {
            androidx.core.widget.i.m(this, i10, f10);
        }
    }

    public D(Context context, AttributeSet attributeSet, int i10) {
        super(e0.b(context), attributeSet, i10);
        this.f14392x = false;
        this.f14393y = null;
        c0.a(this, getContext());
        C1350e c1350e = new C1350e(this);
        this.f14388q = c1350e;
        c1350e.e(attributeSet, i10);
        C c10 = new C(this);
        this.f14389u = c10;
        c10.m(attributeSet, i10);
        c10.b();
        this.f14390v = new B(this);
        getEmojiTextViewHelper().c(attributeSet, i10);
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(int i10, int i11, int i12, int i13) {
        Context context = getContext();
        setCompoundDrawablesRelativeWithIntrinsicBounds(i10 != 0 ? p083f.a.b(context, i10) : null, i11 != 0 ? p083f.a.b(context, i11) : null, i12 != 0 ? p083f.a.b(context, i12) : null, i13 != 0 ? p083f.a.b(context, i13) : null);
        C c10 = this.f14389u;
        if (c10 != null) {
            c10.p();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(int i10, int i11, int i12, int i13) {
        Context context = getContext();
        setCompoundDrawablesWithIntrinsicBounds(i10 != 0 ? p083f.a.b(context, i10) : null, i11 != 0 ? p083f.a.b(context, i11) : null, i12 != 0 ? p083f.a.b(context, i12) : null, i13 != 0 ? p083f.a.b(context, i13) : null);
        C c10 = this.f14389u;
        if (c10 != null) {
            c10.p();
        }
    }

    /* JADX INFO: compiled from: AppCompatTextView.java */
    class b implements a {
        b() {
        }

        @Override // androidx.appcompat.widget.D.a
        public void a(int[] iArr, int i10) {
            D.super.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i10);
        }

        @Override // androidx.appcompat.widget.D.a
        public int[] b() {
            return D.super.getAutoSizeTextAvailableSizes();
        }

        @Override // androidx.appcompat.widget.D.a
        public TextClassifier c() {
            return D.super.getTextClassifier();
        }

        @Override // androidx.appcompat.widget.D.a
        public int d() {
            return D.super.getAutoSizeMaxTextSize();
        }

        @Override // androidx.appcompat.widget.D.a
        public void e(TextClassifier textClassifier) {
            D.super.setTextClassifier(textClassifier);
        }

        @Override // androidx.appcompat.widget.D.a
        public void g(int i10, int i11, int i12, int i13) {
            D.super.setAutoSizeTextTypeUniformWithConfiguration(i10, i11, i12, i13);
        }

        @Override // androidx.appcompat.widget.D.a
        public int h() {
            return D.super.getAutoSizeTextType();
        }

        @Override // androidx.appcompat.widget.D.a
        public int i() {
            return D.super.getAutoSizeMinTextSize();
        }

        @Override // androidx.appcompat.widget.D.a
        public int k() {
            return D.super.getAutoSizeStepGranularity();
        }

        @Override // androidx.appcompat.widget.D.a
        public void l(int i10) {
            D.super.setAutoSizeTextTypeWithDefaults(i10);
        }

        @Override // androidx.appcompat.widget.D.a
        public void f(int i10) {
        }

        @Override // androidx.appcompat.widget.D.a
        public void j(int i10) {
        }

        @Override // androidx.appcompat.widget.D.a
        public void m(int i10, float f10) {
        }
    }
}
