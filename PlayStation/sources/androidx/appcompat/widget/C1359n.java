package androidx.appcompat.widget;

import android.content.res.TypedArray;
import android.text.InputFilter;
import android.text.method.TransformationMethod;
import android.util.AttributeSet;
import android.widget.TextView;

/* JADX INFO: renamed from: androidx.appcompat.widget.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AppCompatEmojiTextHelper.java */
/* JADX INFO: loaded from: classes.dex */
class C1359n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final TextView f14898a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final O0.f f14899b;

    C1359n(TextView textView) {
        this.f14898a = textView;
        this.f14899b = new O0.f(textView, false);
    }

    InputFilter[] a(InputFilter[] inputFilterArr) {
        return this.f14899b.a(inputFilterArr);
    }

    public boolean b() {
        return this.f14899b.b();
    }

    void c(AttributeSet attributeSet, int i10) {
        TypedArray typedArrayObtainStyledAttributes = this.f14898a.getContext().obtainStyledAttributes(attributeSet, p067e.j.f31570g0, i10, 0);
        try {
            boolean z10 = typedArrayObtainStyledAttributes.hasValue(p067e.j.f31640u0) ? typedArrayObtainStyledAttributes.getBoolean(p067e.j.f31640u0, true) : true;
            typedArrayObtainStyledAttributes.recycle();
            e(z10);
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    void d(boolean z10) {
        this.f14899b.c(z10);
    }

    void e(boolean z10) {
        this.f14899b.d(z10);
    }

    public TransformationMethod f(TransformationMethod transformationMethod) {
        return this.f14899b.e(transformationMethod);
    }
}
