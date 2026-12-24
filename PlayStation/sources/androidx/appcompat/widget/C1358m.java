package androidx.appcompat.widget;

import android.content.res.TypedArray;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;

/* JADX INFO: renamed from: androidx.appcompat.widget.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AppCompatEmojiEditTextHelper.java */
/* JADX INFO: loaded from: classes.dex */
class C1358m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final EditText f14896a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final O0.a f14897b;

    C1358m(EditText editText) {
        this.f14896a = editText;
        this.f14897b = new O0.a(editText, false);
    }

    KeyListener a(KeyListener keyListener) {
        return b(keyListener) ? this.f14897b.a(keyListener) : keyListener;
    }

    boolean b(KeyListener keyListener) {
        return !(keyListener instanceof NumberKeyListener);
    }

    void c(AttributeSet attributeSet, int i10) {
        TypedArray typedArrayObtainStyledAttributes = this.f14896a.getContext().obtainStyledAttributes(attributeSet, p067e.j.f31570g0, i10, 0);
        try {
            boolean z10 = typedArrayObtainStyledAttributes.hasValue(p067e.j.f31640u0) ? typedArrayObtainStyledAttributes.getBoolean(p067e.j.f31640u0, true) : true;
            typedArrayObtainStyledAttributes.recycle();
            e(z10);
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    InputConnection d(InputConnection inputConnection, EditorInfo editorInfo) {
        return this.f14897b.b(inputConnection, editorInfo);
    }

    void e(boolean z10) {
        this.f14897b.c(z10);
    }
}
