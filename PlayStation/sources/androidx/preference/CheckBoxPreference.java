package androidx.preference;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.widget.Checkable;
import android.widget.CompoundButton;
import androidx.core.content.res.k;
import p252q2.c;
import p252q2.f;

/* JADX INFO: loaded from: classes.dex */
public class CheckBoxPreference extends TwoStatePreference {

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    private final a f20106Z;

    private class a implements CompoundButton.OnCheckedChangeListener {
        a() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
            if (CheckBoxPreference.this.b(Boolean.valueOf(z10))) {
                CheckBoxPreference.this.J(z10);
            } else {
                compoundButton.setChecked(!z10);
            }
        }
    }

    public CheckBoxPreference(Context context, AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void O(View view) {
        boolean z10 = view instanceof CompoundButton;
        if (z10) {
            ((CompoundButton) view).setOnCheckedChangeListener(null);
        }
        if (view instanceof Checkable) {
            ((Checkable) view).setChecked(this.f20189W);
        }
        if (z10) {
            ((CompoundButton) view).setOnCheckedChangeListener(this.f20106Z);
        }
    }

    private void P(View view) {
        if (((AccessibilityManager) e().getSystemService("accessibility")).isEnabled()) {
            O(view.findViewById(R.id.checkbox));
            N(view.findViewById(R.id.summary));
        }
    }

    @Override // androidx.preference.Preference
    protected void C(View view) {
        super.C(view);
        P(view);
    }

    public CheckBoxPreference(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        this.f20106Z = new a();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f.f44898r, i10, i11);
        M(k.m(typedArrayObtainStyledAttributes, f.f44916x, f.f44901s));
        L(k.m(typedArrayObtainStyledAttributes, f.f44913w, f.f44904t));
        K(k.b(typedArrayObtainStyledAttributes, f.f44910v, f.f44907u, false));
        typedArrayObtainStyledAttributes.recycle();
    }

    public CheckBoxPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, k.a(context, c.f44764a, R.attr.checkBoxPreferenceStyle));
    }
}
