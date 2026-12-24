package androidx.media3.ui;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.accessibility.CaptioningManager;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class SubtitleView extends FrameLayout {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private int f19963A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private a f19964B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private View f19965C;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private List<p021b1.a> f19966q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private p237p2.a f19967u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f19968v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private float f19969w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private float f19970x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f19971y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f19972z;

    interface a {
        void a(List<p021b1.a> list, p237p2.a aVar, float f10, int i10, float f11);
    }

    public SubtitleView(Context context) {
        this(context, null);
    }

    private p021b1.a a(p021b1.a aVar) {
        b1.a.b bVarA = aVar.a();
        if (!this.f19971y) {
            j.e(bVarA);
        } else if (!this.f19972z) {
            j.f(bVarA);
        }
        return bVarA.a();
    }

    private void d(int i10, float f10) {
        this.f19968v = i10;
        this.f19969w = f10;
        g();
    }

    private void g() {
        this.f19964B.a(getCuesWithStylingPreferencesApplied(), this.f19967u, this.f19969w, this.f19968v, this.f19970x);
    }

    private List<p021b1.a> getCuesWithStylingPreferencesApplied() {
        if (this.f19971y && this.f19972z) {
            return this.f19966q;
        }
        ArrayList arrayList = new ArrayList(this.f19966q.size());
        for (int i10 = 0; i10 < this.f19966q.size(); i10++) {
            arrayList.add(a(this.f19966q.get(i10)));
        }
        return arrayList;
    }

    private float getUserCaptionFontScale() {
        CaptioningManager captioningManager;
        if (isInEditMode() || (captioningManager = (CaptioningManager) getContext().getSystemService("captioning")) == null || !captioningManager.isEnabled()) {
            return 1.0f;
        }
        return captioningManager.getFontScale();
    }

    private p237p2.a getUserCaptionStyle() {
        if (isInEditMode()) {
            return p237p2.a.f42281g;
        }
        CaptioningManager captioningManager = (CaptioningManager) getContext().getSystemService("captioning");
        return (captioningManager == null || !captioningManager.isEnabled()) ? p237p2.a.f42281g : p237p2.a.a(captioningManager.getUserStyle());
    }

    private <T extends View & a> void setView(T t10) {
        removeView(this.f19965C);
        View view = this.f19965C;
        if (view instanceof l) {
            ((l) view).g();
        }
        this.f19965C = t10;
        this.f19964B = t10;
        addView(t10);
    }

    public void b(int i10, float f10) {
        Context context = getContext();
        d(2, TypedValue.applyDimension(i10, f10, (context == null ? Resources.getSystem() : context.getResources()).getDisplayMetrics()));
    }

    public void c(float f10, boolean z10) {
        d(z10 ? 1 : 0, f10);
    }

    public void e() {
        setStyle(getUserCaptionStyle());
    }

    public void f() {
        setFractionalTextSize(getUserCaptionFontScale() * 0.0533f);
    }

    public void setApplyEmbeddedFontSizes(boolean z10) {
        this.f19972z = z10;
        g();
    }

    public void setApplyEmbeddedStyles(boolean z10) {
        this.f19971y = z10;
        g();
    }

    public void setBottomPaddingFraction(float f10) {
        this.f19970x = f10;
        g();
    }

    public void setCues(List<p021b1.a> list) {
        if (list == null) {
            list = Collections.emptyList();
        }
        this.f19966q = list;
        g();
    }

    public void setFractionalTextSize(float f10) {
        c(f10, false);
    }

    public void setStyle(p237p2.a aVar) {
        this.f19967u = aVar;
        g();
    }

    public void setViewType(int i10) {
        if (this.f19963A == i10) {
            return;
        }
        if (i10 == 1) {
            setView(new androidx.media3.ui.a(getContext()));
        } else {
            if (i10 != 2) {
                throw new IllegalArgumentException();
            }
            setView(new l(getContext()));
        }
        this.f19963A = i10;
    }

    public SubtitleView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f19966q = Collections.emptyList();
        this.f19967u = p237p2.a.f42281g;
        this.f19968v = 0;
        this.f19969w = 0.0533f;
        this.f19970x = 0.08f;
        this.f19971y = true;
        this.f19972z = true;
        androidx.media3.ui.a aVar = new androidx.media3.ui.a(context);
        this.f19964B = aVar;
        this.f19965C = aVar;
        addView(aVar);
        this.f19963A = 1;
    }
}
