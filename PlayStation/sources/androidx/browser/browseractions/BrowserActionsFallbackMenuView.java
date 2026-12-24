package androidx.browser.browseractions;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import p204n.a;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class BrowserActionsFallbackMenuView extends LinearLayout {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f14937q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final int f14938u;

    public BrowserActionsFallbackMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f14937q = getResources().getDimensionPixelOffset(a.f40413b);
        this.f14938u = getResources().getDimensionPixelOffset(a.f40412a);
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i10, int i11) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(getResources().getDisplayMetrics().widthPixels - (this.f14937q * 2), this.f14938u), 1073741824), i11);
    }
}
