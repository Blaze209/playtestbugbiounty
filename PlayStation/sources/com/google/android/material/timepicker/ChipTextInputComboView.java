package com.google.android.material.timepicker;

import android.content.Context;
import android.content.res.Configuration;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Checkable;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.view.C1382f0;
import com.google.android.material.chip.Chip;
import com.google.android.material.internal.q;
import com.google.android.material.internal.u;
import com.google.android.material.textfield.TextInputLayout;
import p243p8.h;

/* JADX INFO: loaded from: classes2.dex */
class ChipTextInputComboView extends FrameLayout implements Checkable {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Chip f28379q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final TextInputLayout f28380u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final EditText f28381v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private TextWatcher f28382w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private TextView f28383x;

    private class b extends q {
        private b() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (TextUtils.isEmpty(editable)) {
                ChipTextInputComboView.this.f28379q.setText(ChipTextInputComboView.this.c("00"));
                return;
            }
            String strC = ChipTextInputComboView.this.c(editable);
            Chip chip = ChipTextInputComboView.this.f28379q;
            if (TextUtils.isEmpty(strC)) {
                strC = ChipTextInputComboView.this.c("00");
            }
            chip.setText(strC);
        }
    }

    public ChipTextInputComboView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String c(CharSequence charSequence) {
        return e.a(getResources(), charSequence);
    }

    private void d() {
        this.f28381v.setImeHintLocales(getContext().getResources().getConfiguration().getLocales());
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.f28379q.isChecked();
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        d();
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z10) {
        this.f28379q.setChecked(z10);
        this.f28381v.setVisibility(z10 ? 0 : 4);
        this.f28379q.setVisibility(z10 ? 8 : 0);
        if (isChecked()) {
            u.k(this.f28381v, false);
        }
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.f28379q.setOnClickListener(onClickListener);
    }

    @Override // android.view.View
    public void setTag(int i10, Object obj) {
        this.f28379q.setTag(i10, obj);
    }

    @Override // android.widget.Checkable
    public void toggle() {
        this.f28379q.toggle();
    }

    public ChipTextInputComboView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        Chip chip = (Chip) layoutInflaterFrom.inflate(h.f42690h, (ViewGroup) this, false);
        this.f28379q = chip;
        chip.setAccessibilityClassName("android.view.View");
        TextInputLayout textInputLayout = (TextInputLayout) layoutInflaterFrom.inflate(h.f42691i, (ViewGroup) this, false);
        this.f28380u = textInputLayout;
        EditText editText = textInputLayout.getEditText();
        this.f28381v = editText;
        editText.setVisibility(4);
        b bVar = new b();
        this.f28382w = bVar;
        editText.addTextChangedListener(bVar);
        d();
        addView(chip);
        addView(textInputLayout);
        this.f28383x = (TextView) findViewById(p243p8.f.f42667n);
        editText.setId(C1382f0.k());
        C1382f0.z0(this.f28383x, editText.getId());
        editText.setSaveEnabled(false);
        editText.setLongClickable(false);
    }
}
