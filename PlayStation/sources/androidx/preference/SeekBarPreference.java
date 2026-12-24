package androidx.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.widget.SeekBar;
import android.widget.TextView;
import p252q2.c;
import p252q2.f;

/* JADX INFO: loaded from: classes.dex */
public class SeekBarPreference extends Preference {

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    int f20166U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    int f20167V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private int f20168W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    private int f20169X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    boolean f20170Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    SeekBar f20171Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private TextView f20172a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    boolean f20173b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private boolean f20174c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private SeekBar.OnSeekBarChangeListener f20175d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private View.OnKeyListener f20176e0;

    class a implements SeekBar.OnSeekBarChangeListener {
        a() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i10, boolean z10) {
            if (z10) {
                SeekBarPreference seekBarPreference = SeekBarPreference.this;
                if (seekBarPreference.f20170Y) {
                    return;
                }
                seekBarPreference.L(seekBar);
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
            SeekBarPreference.this.f20170Y = true;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            SeekBarPreference.this.f20170Y = false;
            int progress = seekBar.getProgress();
            SeekBarPreference seekBarPreference = SeekBarPreference.this;
            if (progress + seekBarPreference.f20167V != seekBarPreference.f20166U) {
                seekBarPreference.L(seekBar);
            }
        }
    }

    class b implements View.OnKeyListener {
        b() {
        }

        @Override // android.view.View.OnKeyListener
        public boolean onKey(View view, int i10, KeyEvent keyEvent) {
            if (keyEvent.getAction() != 0) {
                return false;
            }
            SeekBarPreference seekBarPreference = SeekBarPreference.this;
            if ((!seekBarPreference.f20173b0 && (i10 == 21 || i10 == 22)) || i10 == 23 || i10 == 66) {
                return false;
            }
            SeekBar seekBar = seekBarPreference.f20171Z;
            if (seekBar != null) {
                return seekBar.onKeyDown(i10, keyEvent);
            }
            Log.e("SeekBarPreference", "SeekBar view is null and hence cannot be adjusted.");
            return false;
        }
    }

    public SeekBarPreference(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        this.f20175d0 = new a();
        this.f20176e0 = new b();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f.f44873i1, i10, i11);
        this.f20167V = typedArrayObtainStyledAttributes.getInt(f.f44882l1, 0);
        I(typedArrayObtainStyledAttributes.getInt(f.f44876j1, 100));
        J(typedArrayObtainStyledAttributes.getInt(f.f44885m1, 0));
        this.f20173b0 = typedArrayObtainStyledAttributes.getBoolean(f.f44879k1, true);
        this.f20174c0 = typedArrayObtainStyledAttributes.getBoolean(f.f44888n1, true);
        typedArrayObtainStyledAttributes.recycle();
    }

    private void K(int i10, boolean z10) {
        int i11 = this.f20167V;
        if (i10 < i11) {
            i10 = i11;
        }
        int i12 = this.f20168W;
        if (i10 > i12) {
            i10 = i12;
        }
        if (i10 != this.f20166U) {
            this.f20166U = i10;
            TextView textView = this.f20172a0;
            if (textView != null) {
                textView.setText(String.valueOf(i10));
            }
            E(i10);
            if (z10) {
                v();
            }
        }
    }

    public final void I(int i10) {
        int i11 = this.f20167V;
        if (i10 < i11) {
            i10 = i11;
        }
        if (i10 != this.f20168W) {
            this.f20168W = i10;
            v();
        }
    }

    public final void J(int i10) {
        if (i10 != this.f20169X) {
            this.f20169X = Math.min(this.f20168W - this.f20167V, Math.abs(i10));
            v();
        }
    }

    void L(SeekBar seekBar) {
        int progress = this.f20167V + seekBar.getProgress();
        if (progress != this.f20166U) {
            if (b(Integer.valueOf(progress))) {
                K(progress, false);
            } else {
                seekBar.setProgress(this.f20166U - this.f20167V);
            }
        }
    }

    @Override // androidx.preference.Preference
    protected Object z(TypedArray typedArray, int i10) {
        return Integer.valueOf(typedArray.getInt(i10, 0));
    }

    public SeekBarPreference(Context context, AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, 0);
    }

    public SeekBarPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, c.f44771h);
    }
}
