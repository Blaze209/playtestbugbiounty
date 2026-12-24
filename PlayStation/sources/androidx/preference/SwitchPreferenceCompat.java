package androidx.preference;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.widget.Checkable;
import android.widget.CompoundButton;
import androidx.appcompat.widget.SwitchCompat;
import androidx.core.content.res.k;
import p252q2.c;
import p252q2.d;
import p252q2.f;

/* JADX INFO: loaded from: classes.dex */
public class SwitchPreferenceCompat extends TwoStatePreference {

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    private final a f20183Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private CharSequence f20184a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private CharSequence f20185b0;

    private class a implements CompoundButton.OnCheckedChangeListener {
        a() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
            if (SwitchPreferenceCompat.this.b(Boolean.valueOf(z10))) {
                SwitchPreferenceCompat.this.J(z10);
            } else {
                compoundButton.setChecked(!z10);
            }
        }
    }

    public SwitchPreferenceCompat(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        this.f20183Z = new a();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f.f44787D1, i10, i11);
        M(k.m(typedArrayObtainStyledAttributes, f.f44811L1, f.f44790E1));
        L(k.m(typedArrayObtainStyledAttributes, f.f44808K1, f.f44793F1));
        P(k.m(typedArrayObtainStyledAttributes, f.f44817N1, f.f44799H1));
        O(k.m(typedArrayObtainStyledAttributes, f.f44814M1, f.f44802I1));
        K(k.b(typedArrayObtainStyledAttributes, f.f44805J1, f.f44796G1, false));
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void Q(View view) {
        boolean z10 = view instanceof SwitchCompat;
        if (z10) {
            ((SwitchCompat) view).setOnCheckedChangeListener(null);
        }
        if (view instanceof Checkable) {
            ((Checkable) view).setChecked(this.f20189W);
        }
        if (z10) {
            SwitchCompat switchCompat = (SwitchCompat) view;
            switchCompat.setTextOn(this.f20184a0);
            switchCompat.setTextOff(this.f20185b0);
            switchCompat.setOnCheckedChangeListener(this.f20183Z);
        }
    }

    private void R(View view) {
        if (((AccessibilityManager) e().getSystemService("accessibility")).isEnabled()) {
            Q(view.findViewById(d.f44774a));
            N(view.findViewById(R.id.summary));
        }
    }

    @Override // androidx.preference.Preference
    protected void C(View view) {
        super.C(view);
        R(view);
    }

    public void O(CharSequence charSequence) {
        this.f20185b0 = charSequence;
        v();
    }

    public void P(CharSequence charSequence) {
        this.f20184a0 = charSequence;
        v();
    }

    public SwitchPreferenceCompat(Context context, AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, 0);
    }

    public SwitchPreferenceCompat(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, c.f44772i);
    }
}
