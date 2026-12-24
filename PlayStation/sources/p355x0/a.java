package p355x0;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.view.View;

/* JADX INFO: compiled from: AccessibilityClickableSpanCompat.java */
/* JADX INFO: loaded from: classes.dex */
public final class a extends ClickableSpan {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f48715q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final v f48716u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final int f48717v;

    public a(int i10, v vVar, int i11) {
        this.f48715q = i10;
        this.f48716u = vVar;
        this.f48717v = i11;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        Bundle bundle = new Bundle();
        bundle.putInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", this.f48715q);
        this.f48716u.b0(this.f48717v, bundle);
    }
}
