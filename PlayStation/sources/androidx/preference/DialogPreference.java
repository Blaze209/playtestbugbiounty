package androidx.preference;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.core.content.res.k;
import p252q2.c;
import p252q2.f;

/* JADX INFO: loaded from: classes.dex */
public abstract class DialogPreference extends Preference {

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private CharSequence f20108U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private CharSequence f20109V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private Drawable f20110W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    private CharSequence f20111X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    private CharSequence f20112Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    private int f20113Z;

    public DialogPreference(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f.f44782C, i10, i11);
        String strM = k.m(typedArrayObtainStyledAttributes, f.f44812M, f.f44785D);
        this.f20108U = strM;
        if (strM == null) {
            this.f20108U = q();
        }
        this.f20109V = k.m(typedArrayObtainStyledAttributes, f.f44809L, f.f44788E);
        this.f20110W = k.c(typedArrayObtainStyledAttributes, f.f44803J, f.f44791F);
        this.f20111X = k.m(typedArrayObtainStyledAttributes, f.f44818O, f.f44794G);
        this.f20112Y = k.m(typedArrayObtainStyledAttributes, f.f44815N, f.f44797H);
        this.f20113Z = k.l(typedArrayObtainStyledAttributes, f.f44806K, f.f44800I, 0);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // androidx.preference.Preference
    protected void x() {
        o();
        throw null;
    }

    public DialogPreference(Context context, AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, 0);
    }

    public DialogPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, k.a(context, c.f44765b, R.attr.dialogPreferenceStyle));
    }
}
