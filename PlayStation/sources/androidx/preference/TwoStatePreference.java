package androidx.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;

/* JADX INFO: loaded from: classes.dex */
public abstract class TwoStatePreference extends Preference {

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private CharSequence f20187U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private CharSequence f20188V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    protected boolean f20189W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    private boolean f20190X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    private boolean f20191Y;

    public TwoStatePreference(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
    }

    @Override // androidx.preference.Preference
    public boolean G() {
        boolean z10;
        if (this.f20191Y) {
            z10 = this.f20189W;
        } else {
            z10 = !this.f20189W;
        }
        return z10 || super.G();
    }

    public boolean I() {
        return this.f20189W;
    }

    public void J(boolean z10) {
        boolean z11 = this.f20189W != z10;
        if (z11 || !this.f20190X) {
            this.f20189W = z10;
            this.f20190X = true;
            D(z10);
            if (z11) {
                w(G());
                v();
            }
        }
    }

    public void K(boolean z10) {
        this.f20191Y = z10;
    }

    public void L(CharSequence charSequence) {
        this.f20188V = charSequence;
        if (I()) {
            return;
        }
        v();
    }

    public void M(CharSequence charSequence) {
        this.f20187U = charSequence;
        if (I()) {
            v();
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0030  */
    /* JADX WARN: Code duplicated, block: B:20:0x003a  */
    /* JADX WARN: Code duplicated, block: B:23:0x0041  */
    /* JADX WARN: Code duplicated, block: B:26:0x0049  */
    /* JADX WARN: Code duplicated, block: B:28:? A[RETURN, SYNTHETIC] */
    protected void N(View view) {
        boolean z10;
        int i10;
        CharSequence charSequenceP;
        if (view instanceof TextView) {
            TextView textView = (TextView) view;
            if (!this.f20189W || TextUtils.isEmpty(this.f20187U)) {
                if (this.f20189W || TextUtils.isEmpty(this.f20188V)) {
                    z10 = true;
                } else {
                    textView.setText(this.f20188V);
                }
                if (z10) {
                    charSequenceP = p();
                    if (!TextUtils.isEmpty(charSequenceP)) {
                        textView.setText(charSequenceP);
                        z10 = false;
                    }
                }
                i10 = z10 ? 8 : 0;
                if (i10 != textView.getVisibility()) {
                    textView.setVisibility(i10);
                }
            }
            textView.setText(this.f20187U);
            z10 = false;
            if (z10) {
                charSequenceP = p();
                if (!TextUtils.isEmpty(charSequenceP)) {
                    textView.setText(charSequenceP);
                    z10 = false;
                }
            }
            if (z10) {
            }
            if (i10 != textView.getVisibility()) {
                textView.setVisibility(i10);
            }
        }
    }

    @Override // androidx.preference.Preference
    protected void x() {
        super.x();
        boolean z10 = !I();
        if (b(Boolean.valueOf(z10))) {
            J(z10);
        }
    }

    @Override // androidx.preference.Preference
    protected Object z(TypedArray typedArray, int i10) {
        return Boolean.valueOf(typedArray.getBoolean(i10, false));
    }

    public TwoStatePreference(Context context, AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, 0);
    }

    public TwoStatePreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
