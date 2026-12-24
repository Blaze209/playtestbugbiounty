package androidx.preference;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.core.content.res.k;
import androidx.preference.internal.AbstractMultiSelectListPreference;
import java.util.HashSet;
import java.util.Set;
import p252q2.c;
import p252q2.f;

/* JADX INFO: loaded from: classes.dex */
public class MultiSelectListPreference extends AbstractMultiSelectListPreference {

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private CharSequence[] f20125a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private CharSequence[] f20126b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private Set<String> f20127c0;

    public MultiSelectListPreference(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        this.f20127c0 = new HashSet();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f.f44863f0, i10, i11);
        this.f20125a0 = k.o(typedArrayObtainStyledAttributes, f.f44872i0, f.f44866g0);
        this.f20126b0 = k.o(typedArrayObtainStyledAttributes, f.f44875j0, f.f44869h0);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // androidx.preference.Preference
    protected Object z(TypedArray typedArray, int i10) {
        CharSequence[] textArray = typedArray.getTextArray(i10);
        HashSet hashSet = new HashSet();
        for (CharSequence charSequence : textArray) {
            hashSet.add(charSequence.toString());
        }
        return hashSet;
    }

    public MultiSelectListPreference(Context context, AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, 0);
    }

    public MultiSelectListPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, k.a(context, c.f44765b, R.attr.dialogPreferenceStyle));
    }
}
