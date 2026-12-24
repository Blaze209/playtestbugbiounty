package com.google.android.material.snackbar;

import E8.e;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.text.Layout;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.C1382f0;
import p243p8.d;
import p243p8.f;

/* JADX INFO: loaded from: classes2.dex */
public class SnackbarContentLayout extends LinearLayout implements a {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private TextView f28141q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private Button f28142u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final TimeInterpolator f28143v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f28144w;

    public SnackbarContentLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f28143v = e.g(context, p243p8.b.f42488P, p258q8.a.f45175b);
    }

    private static void c(View view, int i10, int i11) {
        if (C1382f0.T(view)) {
            C1382f0.D0(view, C1382f0.E(view), i10, C1382f0.D(view), i11);
        } else {
            view.setPadding(view.getPaddingLeft(), i10, view.getPaddingRight(), i11);
        }
    }

    private boolean d(int i10, int i11, int i12) {
        boolean z10;
        if (i10 != getOrientation()) {
            setOrientation(i10);
            z10 = true;
        } else {
            z10 = false;
        }
        if (this.f28141q.getPaddingTop() == i11 && this.f28141q.getPaddingBottom() == i12) {
            return z10;
        }
        c(this.f28141q, i11, i12);
        return true;
    }

    @Override // com.google.android.material.snackbar.a
    public void a(int i10, int i11) {
        this.f28141q.setAlpha(0.0f);
        long j10 = i11;
        long j11 = i10;
        this.f28141q.animate().alpha(1.0f).setDuration(j10).setInterpolator(this.f28143v).setStartDelay(j11).start();
        if (this.f28142u.getVisibility() == 0) {
            this.f28142u.setAlpha(0.0f);
            this.f28142u.animate().alpha(1.0f).setDuration(j10).setInterpolator(this.f28143v).setStartDelay(j11).start();
        }
    }

    @Override // com.google.android.material.snackbar.a
    public void b(int i10, int i11) {
        this.f28141q.setAlpha(1.0f);
        long j10 = i11;
        long j11 = i10;
        this.f28141q.animate().alpha(0.0f).setDuration(j10).setInterpolator(this.f28143v).setStartDelay(j11).start();
        if (this.f28142u.getVisibility() == 0) {
            this.f28142u.setAlpha(1.0f);
            this.f28142u.animate().alpha(0.0f).setDuration(j10).setInterpolator(this.f28143v).setStartDelay(j11).start();
        }
    }

    public Button getActionView() {
        return this.f28142u;
    }

    public TextView getMessageView() {
        return this.f28141q;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.f28141q = (TextView) findViewById(f.f42644Q);
        this.f28142u = (Button) findViewById(f.f42643P);
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        if (getOrientation() == 1) {
            return;
        }
        int dimensionPixelSize = getResources().getDimensionPixelSize(d.f42592n);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(d.f42590m);
        Layout layout = this.f28141q.getLayout();
        boolean z10 = layout != null && layout.getLineCount() > 1;
        if (!z10 || this.f28144w <= 0 || this.f28142u.getMeasuredWidth() <= this.f28144w) {
            if (!z10) {
                dimensionPixelSize = dimensionPixelSize2;
            }
            if (!d(0, dimensionPixelSize, dimensionPixelSize)) {
                return;
            }
        } else if (!d(1, dimensionPixelSize, dimensionPixelSize - dimensionPixelSize2)) {
            return;
        }
        super.onMeasure(i10, i11);
    }

    public void setMaxInlineActionWidth(int i10) {
        this.f28144w = i10;
    }
}
