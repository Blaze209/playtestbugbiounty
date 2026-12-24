package com.google.android.material.textfield;

import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.widget.EditText;

/* JADX INFO: compiled from: PasswordToggleEndIconDelegate.java */
/* JADX INFO: loaded from: classes2.dex */
class y extends s {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f28366e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private EditText f28367f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final View.OnClickListener f28368g;

    y(r rVar, int i10) {
        super(rVar);
        this.f28366e = p243p8.e.f42615a;
        this.f28368g = new View.OnClickListener() { // from class: com.google.android.material.textfield.x
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f28365q.y(view);
            }
        };
        if (i10 != 0) {
            this.f28366e = i10;
        }
    }

    private boolean w() {
        EditText editText = this.f28367f;
        return editText != null && (editText.getTransformationMethod() instanceof PasswordTransformationMethod);
    }

    private static boolean x(EditText editText) {
        return editText != null && (editText.getInputType() == 16 || editText.getInputType() == 128 || editText.getInputType() == 144 || editText.getInputType() == 224);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void y(View view) {
        EditText editText = this.f28367f;
        if (editText == null) {
            return;
        }
        int selectionEnd = editText.getSelectionEnd();
        if (w()) {
            this.f28367f.setTransformationMethod(null);
        } else {
            this.f28367f.setTransformationMethod(PasswordTransformationMethod.getInstance());
        }
        if (selectionEnd >= 0) {
            this.f28367f.setSelection(selectionEnd);
        }
        r();
    }

    @Override // com.google.android.material.textfield.s
    void b(CharSequence charSequence, int i10, int i11, int i12) {
        r();
    }

    @Override // com.google.android.material.textfield.s
    int c() {
        return p243p8.j.f42703A;
    }

    @Override // com.google.android.material.textfield.s
    int d() {
        return this.f28366e;
    }

    @Override // com.google.android.material.textfield.s
    View.OnClickListener f() {
        return this.f28368g;
    }

    @Override // com.google.android.material.textfield.s
    boolean l() {
        return true;
    }

    @Override // com.google.android.material.textfield.s
    boolean m() {
        return !w();
    }

    @Override // com.google.android.material.textfield.s
    void n(EditText editText) {
        this.f28367f = editText;
        r();
    }

    @Override // com.google.android.material.textfield.s
    void s() {
        if (x(this.f28367f)) {
            this.f28367f.setTransformationMethod(PasswordTransformationMethod.getInstance());
        }
    }

    @Override // com.google.android.material.textfield.s
    void u() {
        EditText editText = this.f28367f;
        if (editText != null) {
            editText.setTransformationMethod(PasswordTransformationMethod.getInstance());
        }
    }
}
