package androidx.preference;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import androidx.core.content.res.k;
import p252q2.c;
import p252q2.f;

/* JADX INFO: loaded from: classes.dex */
public class ListPreference extends DialogPreference {

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private CharSequence[] f20120a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private CharSequence[] f20121b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private String f20122c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private String f20123d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private boolean f20124e0;

    public ListPreference(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f.f44841X, i10, i11);
        this.f20120a0 = k.o(typedArrayObtainStyledAttributes, f.f44848a0, f.f44843Y);
        this.f20121b0 = k.o(typedArrayObtainStyledAttributes, f.f44851b0, f.f44845Z);
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, f.f44884m0, i10, i11);
        this.f20123d0 = k.m(typedArrayObtainStyledAttributes2, f.f44834T0, f.f44908u0);
        typedArrayObtainStyledAttributes2.recycle();
    }

    private int N() {
        return I(this.f20122c0);
    }

    public int I(String str) {
        CharSequence[] charSequenceArr;
        if (str == null || (charSequenceArr = this.f20121b0) == null) {
            return -1;
        }
        for (int length = charSequenceArr.length - 1; length >= 0; length--) {
            if (this.f20121b0[length].equals(str)) {
                return length;
            }
        }
        return -1;
    }

    public CharSequence[] J() {
        return this.f20120a0;
    }

    public CharSequence K() {
        CharSequence[] charSequenceArr;
        int iN = N();
        if (iN < 0 || (charSequenceArr = this.f20120a0) == null) {
            return null;
        }
        return charSequenceArr[iN];
    }

    public CharSequence[] L() {
        return this.f20121b0;
    }

    public String M() {
        return this.f20122c0;
    }

    public void O(String str) {
        boolean zEquals = TextUtils.equals(this.f20122c0, str);
        if (zEquals && this.f20124e0) {
            return;
        }
        this.f20122c0 = str;
        this.f20124e0 = true;
        F(str);
        if (zEquals) {
            return;
        }
        v();
    }

    @Override // androidx.preference.Preference
    public CharSequence p() {
        CharSequence charSequenceK = K();
        String str = this.f20123d0;
        if (str == null) {
            return super.p();
        }
        if (charSequenceK == null) {
            charSequenceK = "";
        }
        return String.format(str, charSequenceK);
    }

    @Override // androidx.preference.Preference
    protected Object z(TypedArray typedArray, int i10) {
        return typedArray.getString(i10);
    }

    public ListPreference(Context context, AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, 0);
    }

    public ListPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, k.a(context, c.f44765b, R.attr.dialogPreferenceStyle));
    }
}
