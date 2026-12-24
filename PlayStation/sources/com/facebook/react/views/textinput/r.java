package com.facebook.react.views.textinput;

import android.text.SpannableStringBuilder;
import android.widget.EditText;

/* JADX INFO: compiled from: ReactTextInputLocalData.java */
/* JADX INFO: loaded from: classes2.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SpannableStringBuilder f26072a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f26073b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f26074c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f26075d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f26076e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f26077f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final CharSequence f26078g;

    public r(EditText editText) {
        this.f26072a = new SpannableStringBuilder(editText.getText());
        this.f26073b = editText.getTextSize();
        this.f26076e = editText.getInputType();
        this.f26078g = editText.getHint();
        this.f26074c = editText.getMinLines();
        this.f26075d = editText.getMaxLines();
        this.f26077f = editText.getBreakStrategy();
    }

    public void a(EditText editText) {
        editText.setText(this.f26072a);
        editText.setTextSize(0, this.f26073b);
        editText.setMinLines(this.f26074c);
        editText.setMaxLines(this.f26075d);
        editText.setInputType(this.f26076e);
        editText.setHint(this.f26078g);
        editText.setBreakStrategy(this.f26077f);
    }
}
