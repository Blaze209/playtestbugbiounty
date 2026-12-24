package androidx.media3.ui;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: CanvasSubtitleOutput.java */
/* JADX INFO: loaded from: classes.dex */
final class a extends View implements SubtitleView.a {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final List<g> f19989q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private List<p021b1.a> f19990u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f19991v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private float f19992w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private p237p2.a f19993x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private float f19994y;

    public a(Context context) {
        this(context, null);
    }

    private static p021b1.a b(p021b1.a aVar) {
        b1.a.b bVarP = aVar.a().k(-3.4028235E38f).l(Integer.MIN_VALUE).p(null);
        if (aVar.f21751f == 0) {
            bVarP.h(1.0f - aVar.f21750e, 0);
        } else {
            bVarP.h((-aVar.f21750e) - 1.0f, 1);
        }
        int i10 = aVar.f21752g;
        if (i10 == 0) {
            bVarP.i(2);
        } else if (i10 == 2) {
            bVarP.i(0);
        }
        return bVarP.a();
    }

    @Override // androidx.media3.ui.SubtitleView.a
    public void a(List<p021b1.a> list, p237p2.a aVar, float f10, int i10, float f11) {
        this.f19990u = list;
        this.f19993x = aVar;
        this.f19992w = f10;
        this.f19991v = i10;
        this.f19994y = f11;
        while (this.f19989q.size() < list.size()) {
            this.f19989q.add(new g(getContext()));
        }
        invalidate();
    }

    @Override // android.view.View
    public void dispatchDraw(Canvas canvas) {
        List<p021b1.a> list = this.f19990u;
        if (list.isEmpty()) {
            return;
        }
        int height = getHeight();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int width = getWidth() - getPaddingRight();
        int paddingBottom = height - getPaddingBottom();
        if (paddingBottom <= paddingTop || width <= paddingLeft) {
            return;
        }
        int i10 = paddingBottom - paddingTop;
        float fH = j.h(this.f19991v, this.f19992w, height, i10);
        if (fH <= 0.0f) {
            return;
        }
        int size = list.size();
        int i11 = 0;
        while (i11 < size) {
            p021b1.a aVarB = list.get(i11);
            if (aVarB.f21761p != Integer.MIN_VALUE) {
                aVarB = b(aVarB);
            }
            p021b1.a aVar = aVarB;
            int i12 = paddingBottom;
            this.f19989q.get(i11).b(aVar, this.f19993x, fH, j.h(aVar.f21759n, aVar.f21760o, height, i10), this.f19994y, canvas, paddingLeft, paddingTop, width, i12);
            i11++;
            size = size;
            i10 = i10;
            paddingBottom = i12;
            width = width;
        }
    }

    public a(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f19989q = new ArrayList();
        this.f19990u = Collections.emptyList();
        this.f19991v = 0;
        this.f19992w = 0.0533f;
        this.f19993x = p237p2.a.f42281g;
        this.f19994y = 0.08f;
    }
}
