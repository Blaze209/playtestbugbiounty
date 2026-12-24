package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.Editable;
import android.text.method.KeyListener;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.DragEvent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import android.view.textclassifier.TextClassifier;
import android.widget.EditText;
import androidx.core.view.C1377d;
import androidx.core.view.C1382f0;

/* JADX INFO: renamed from: androidx.appcompat.widget.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AppCompatEditText.java */
/* JADX INFO: loaded from: classes.dex */
public class C1357l extends EditText implements androidx.core.view.O {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final C1350e f14867q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final C f14868u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final B f14869v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final androidx.core.widget.j f14870w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final C1358m f14871x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private a f14872y;

    /* JADX INFO: renamed from: androidx.appcompat.widget.l$a */
    /* JADX INFO: compiled from: AppCompatEditText.java */
    class a {
        a() {
        }

        public TextClassifier a() {
            return C1357l.super.getTextClassifier();
        }

        public void b(TextClassifier textClassifier) {
            C1357l.super.setTextClassifier(textClassifier);
        }
    }

    public C1357l(Context context) {
        this(context, null);
    }

    private a getSuperCaller() {
        if (this.f14872y == null) {
            this.f14872y = new a();
        }
        return this.f14872y;
    }

    @Override // androidx.core.view.O
    public C1377d a(C1377d c1377d) {
        return this.f14870w.a(this, c1377d);
    }

    void d(C1358m c1358m) {
        KeyListener keyListener = getKeyListener();
        if (c1358m.b(keyListener)) {
            boolean zIsFocusable = super.isFocusable();
            boolean zIsClickable = super.isClickable();
            boolean zIsLongClickable = super.isLongClickable();
            int inputType = super.getInputType();
            KeyListener keyListenerA = c1358m.a(keyListener);
            if (keyListenerA == keyListener) {
                return;
            }
            super.setKeyListener(keyListenerA);
            super.setRawInputType(inputType);
            super.setFocusable(zIsFocusable);
            super.setClickable(zIsClickable);
            super.setLongClickable(zIsLongClickable);
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        C1350e c1350e = this.f14867q;
        if (c1350e != null) {
            c1350e.b();
        }
        C c10 = this.f14868u;
        if (c10 != null) {
            c10.b();
        }
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return androidx.core.widget.i.q(super.getCustomSelectionActionModeCallback());
    }

    public ColorStateList getSupportBackgroundTintList() {
        C1350e c1350e = this.f14867q;
        if (c1350e != null) {
            return c1350e.c();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C1350e c1350e = this.f14867q;
        if (c1350e != null) {
            return c1350e.d();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f14868u.j();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f14868u.k();
    }

    @Override // android.widget.TextView
    public TextClassifier getTextClassifier() {
        B b10;
        return (Build.VERSION.SDK_INT >= 28 || (b10 = this.f14869v) == null) ? getSuperCaller().a() : b10.a();
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        String[] strArrC;
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        this.f14868u.r(this, inputConnectionOnCreateInputConnection, editorInfo);
        InputConnection inputConnectionA = C1360o.a(inputConnectionOnCreateInputConnection, editorInfo, this);
        if (inputConnectionA != null && Build.VERSION.SDK_INT <= 30 && (strArrC = C1382f0.C(this)) != null) {
            A0.a.c(editorInfo, strArrC);
            inputConnectionA = A0.c.c(this, inputConnectionA, editorInfo);
        }
        return this.f14871x.d(inputConnectionA, editorInfo);
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i10 = Build.VERSION.SDK_INT;
        if (i10 < 30 || i10 >= 33) {
            return;
        }
        ((InputMethodManager) getContext().getSystemService("input_method")).isActive(this);
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onDragEvent(DragEvent dragEvent) {
        if (C1368x.a(this, dragEvent)) {
            return true;
        }
        return super.onDragEvent(dragEvent);
    }

    @Override // android.widget.EditText, android.widget.TextView
    public boolean onTextContextMenuItem(int i10) {
        if (C1368x.b(this, i10)) {
            return true;
        }
        return super.onTextContextMenuItem(i10);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C1350e c1350e = this.f14867q;
        if (c1350e != null) {
            c1350e.f(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i10) {
        super.setBackgroundResource(i10);
        C1350e c1350e = this.f14867q;
        if (c1350e != null) {
            c1350e.g(i10);
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        C c10 = this.f14868u;
        if (c10 != null) {
            c10.p();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        C c10 = this.f14868u;
        if (c10 != null) {
            c10.p();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(androidx.core.widget.i.r(this, callback));
    }

    public void setEmojiCompatEnabled(boolean z10) {
        this.f14871x.e(z10);
    }

    @Override // android.widget.TextView
    public void setKeyListener(KeyListener keyListener) {
        super.setKeyListener(this.f14871x.a(keyListener));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C1350e c1350e = this.f14867q;
        if (c1350e != null) {
            c1350e.i(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C1350e c1350e = this.f14867q;
        if (c1350e != null) {
            c1350e.j(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        this.f14868u.w(colorStateList);
        this.f14868u.b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        this.f14868u.x(mode);
        this.f14868u.b();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i10) {
        super.setTextAppearance(context, i10);
        C c10 = this.f14868u;
        if (c10 != null) {
            c10.q(context, i10);
        }
    }

    @Override // android.widget.TextView
    public void setTextClassifier(TextClassifier textClassifier) {
        B b10;
        if (Build.VERSION.SDK_INT >= 28 || (b10 = this.f14869v) == null) {
            getSuperCaller().b(textClassifier);
        } else {
            b10.b(textClassifier);
        }
    }

    public C1357l(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, p067e.a.f31234C);
    }

    @Override // android.widget.EditText, android.widget.TextView
    public Editable getText() {
        return Build.VERSION.SDK_INT >= 28 ? super.getText() : super.getEditableText();
    }

    public C1357l(Context context, AttributeSet attributeSet, int i10) {
        super(e0.b(context), attributeSet, i10);
        c0.a(this, getContext());
        C1350e c1350e = new C1350e(this);
        this.f14867q = c1350e;
        c1350e.e(attributeSet, i10);
        C c10 = new C(this);
        this.f14868u = c10;
        c10.m(attributeSet, i10);
        c10.b();
        this.f14869v = new B(this);
        this.f14870w = new androidx.core.widget.j();
        C1358m c1358m = new C1358m(this);
        this.f14871x = c1358m;
        c1358m.c(attributeSet, i10);
        d(c1358m);
    }
}
