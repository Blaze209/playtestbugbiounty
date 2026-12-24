package com.playstation.psmobilerncontrollerfocus;

import android.animation.ObjectAnimator;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewParent;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import com.facebook.react.uimanager.C1950e0;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: PSMScrollViewExtensions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0001\u0010\u0002\u001a%\u0010\t\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n\u001a!\u0010\u0011\u001a\u00020\u0010*\u00020\u000b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0019\u0010\u0014\u001a\u00020\b*\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001a)\u0010\u0018\u001a\u00020\b*\u00020\u000b2\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019\u001a!\u0010\u001b\u001a\u00020\u0010*\u00020\u001a2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u0019\u0010\u001d\u001a\u00020\b*\u00020\u001a2\u0006\u0010\u0013\u001a\u00020\u0000¢\u0006\u0004\b\u001d\u0010\u001e\u001a)\u0010\u001f\u001a\u00020\b*\u00020\u001a2\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u0016¢\u0006\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"", "a", "()I", "Landroid/view/View;", "startView", "descendantParam", "Landroid/graphics/Rect;", "rect", "Lqc/E;", "b", "(Landroid/view/View;Landroid/view/View;Landroid/graphics/Rect;)V", "Lcom/facebook/react/views/scroll/f;", "Lcom/playstation/psmobilerncontrollerfocus/g;", "child", "Lcom/playstation/psmobilerncontrollerfocus/e$a;", "direction", "", "f", "(Lcom/facebook/react/views/scroll/f;Lcom/playstation/psmobilerncontrollerfocus/g;Lcom/playstation/psmobilerncontrollerfocus/e$a;)Z", "offset", "d", "(Lcom/facebook/react/views/scroll/f;I)V", "", "position", "h", "(Lcom/facebook/react/views/scroll/f;Landroid/view/View;FF)V", "Lcom/facebook/react/views/scroll/e;", "e", "(Lcom/facebook/react/views/scroll/e;Lcom/playstation/psmobilerncontrollerfocus/g;Lcom/playstation/psmobilerncontrollerfocus/e$a;)Z", "c", "(Lcom/facebook/react/views/scroll/e;I)V", "g", "(Lcom/facebook/react/views/scroll/e;Landroid/view/View;FF)V", "ppr-mobile_ps-mobile-rn-controller-focus_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class h {

    /* JADX INFO: compiled from: PSMScrollViewExtensions.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f29618a;

        static {
            int[] iArr = new int[e.a.values().length];
            try {
                iArr[e.a.up.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[e.a.down.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[e.a.left.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[e.a.right.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f29618a = iArr;
        }
    }

    private static final int a() {
        return Hc.a.c(C1950e0.g(75.0d));
    }

    public static final void b(View startView, View descendantParam, Rect rect) {
        l.g(startView, "startView");
        l.g(descendantParam, "descendantParam");
        l.g(rect, "rect");
        if (descendantParam == startView) {
            return;
        }
        ViewParent parent = descendantParam.getParent();
        while (parent != null && (parent instanceof View) && parent != startView) {
            boolean z10 = descendantParam.getScaleY() < 0.0f;
            boolean z11 = descendantParam.getScaleX() < 0.0f;
            int i10 = z10 ? -1 : 1;
            int i11 = z11 ? -1 : 1;
            rect.top *= i10;
            rect.bottom *= i10;
            rect.left *= i11;
            rect.right *= i11;
            rect.offset((z11 ? descendantParam.getRight() : descendantParam.getLeft()) - descendantParam.getScrollX(), (z10 ? descendantParam.getBottom() : descendantParam.getTop()) - descendantParam.getScrollY());
            descendantParam = parent;
            parent = descendantParam.getParent();
        }
        if (parent != startView) {
            throw new IllegalArgumentException("parameter must be a descendant of this view");
        }
        rect.offset(descendantParam.getLeft() - descendantParam.getScrollX(), descendantParam.getTop() - descendantParam.getScrollY());
    }

    public static final void c(com.facebook.react.views.scroll.e eVar, int i10) {
        l.g(eVar, "<this>");
        ObjectAnimator duration = ObjectAnimator.ofInt(eVar, "scrollX", Math.max(0, eVar.getScrollX() + i10)).setDuration(Hc.a.d(((double) Math.abs(i10)) / (((double) a()) / 150.0d)));
        l.f(duration, "setDuration(...)");
        duration.setInterpolator(new LinearInterpolator());
        duration.start();
    }

    public static final void d(com.facebook.react.views.scroll.f fVar, int i10) {
        l.g(fVar, "<this>");
        ObjectAnimator duration = ObjectAnimator.ofInt(fVar, "scrollY", Math.max(0, fVar.getScrollY() + i10)).setDuration(Hc.a.d(((double) Math.abs(i10)) / (((double) a()) / 150.0d)));
        l.f(duration, "setDuration(...)");
        duration.setInterpolator(new LinearInterpolator());
        duration.start();
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x00a2, code lost:
    
        if (r9 > 1) goto L34;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean e(com.facebook.react.views.scroll.e r7, com.playstation.psmobilerncontrollerfocus.g r8, com.playstation.psmobilerncontrollerfocus.e.a r9) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r7, r0)
            java.lang.String r0 = "child"
            kotlin.jvm.internal.l.g(r8, r0)
            java.lang.String r0 = "direction"
            kotlin.jvm.internal.l.g(r9, r0)
            int r0 = a()
            android.graphics.Rect r1 = new android.graphics.Rect
            r1.<init>()
            r8.getDrawingRect(r1)
            r2 = 0
            r7.offsetDescendantRectToMyCoords(r8, r1)     // Catch: java.lang.IllegalArgumentException -> La9
            int r3 = r7.getWidth()
            float r3 = (float) r3
            float r8 = r8.getAutoScrollInset()
            float r3 = r3 * r8
            int r8 = r7.getWidth()
            int r4 = r1.width()
            int r8 = r8 - r4
            float r8 = (float) r8
            float r8 = r8 - r3
            r4 = 0
            int r8 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            r5 = 1
            if (r8 < 0) goto L3c
            r8 = r5
            goto L3d
        L3c:
            r8 = r2
        L3d:
            float r6 = r7.getScaleX()
            int r4 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r4 >= 0) goto L51
            com.playstation.psmobilerncontrollerfocus.e$a r4 = com.playstation.psmobilerncontrollerfocus.e.a.left
            if (r9 != r4) goto L4c
            com.playstation.psmobilerncontrollerfocus.e$a r9 = com.playstation.psmobilerncontrollerfocus.e.a.right
            goto L51
        L4c:
            com.playstation.psmobilerncontrollerfocus.e$a r6 = com.playstation.psmobilerncontrollerfocus.e.a.right
            if (r9 != r6) goto L51
            r9 = r4
        L51:
            int[] r4 = com.playstation.psmobilerncontrollerfocus.h.a.f29618a
            int r9 = r9.ordinal()
            r9 = r4[r9]
            if (r9 == r5) goto La9
            r4 = 2
            if (r9 == r4) goto La9
            r4 = 3
            if (r9 == r4) goto L87
            r4 = 4
            if (r9 != r4) goto L81
            int r9 = r1.right
            float r9 = (float) r9
            float r9 = r9 + r3
            int r1 = r7.getRight()
            float r1 = (float) r1
            float r9 = r9 - r1
            int r1 = r7.getScrollX()
            float r1 = (float) r1
            float r9 = r9 - r1
            int r9 = Hc.a.c(r9)
            int r0 = java.lang.Math.min(r0, r9)
            if (r8 != 0) goto L80
            if (r9 > r5) goto La5
        L80:
            return r2
        L81:
            qc.l r7 = new qc.l
            r7.<init>()
            throw r7
        L87:
            int r9 = r7.getLeft()
            int r4 = r7.getScrollX()
            int r9 = r9 + r4
            float r9 = (float) r9
            float r9 = r9 + r3
            int r1 = r1.left
            float r1 = (float) r1
            float r9 = r9 - r1
            int r9 = Hc.a.c(r9)
            int r0 = -r0
            int r1 = -r9
            int r0 = java.lang.Math.max(r0, r1)
            if (r8 != 0) goto La9
            if (r9 > r5) goto La5
            goto La9
        La5:
            c(r7, r0)
            return r5
        La9:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.playstation.psmobilerncontrollerfocus.h.e(com.facebook.react.views.scroll.e, com.playstation.psmobilerncontrollerfocus.g, com.playstation.psmobilerncontrollerfocus.e$a):boolean");
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x00a4, code lost:
    
        if (r9 > 1) goto L36;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean f(com.facebook.react.views.scroll.f r7, com.playstation.psmobilerncontrollerfocus.g r8, com.playstation.psmobilerncontrollerfocus.e.a r9) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r7, r0)
            java.lang.String r0 = "child"
            kotlin.jvm.internal.l.g(r8, r0)
            java.lang.String r0 = "direction"
            kotlin.jvm.internal.l.g(r9, r0)
            int r0 = a()
            android.graphics.Rect r1 = new android.graphics.Rect
            r1.<init>()
            r8.getDrawingRect(r1)
            r2 = 0
            r7.offsetDescendantRectToMyCoords(r8, r1)     // Catch: java.lang.IllegalArgumentException -> Lab
            int r3 = r7.getHeight()
            float r3 = (float) r3
            float r8 = r8.getAutoScrollInset()
            float r3 = r3 * r8
            int r8 = r7.getHeight()
            int r4 = r1.height()
            int r8 = r8 - r4
            float r8 = (float) r8
            float r8 = r8 - r3
            r4 = 0
            int r8 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            r5 = 1
            if (r8 < 0) goto L3c
            r8 = r5
            goto L3d
        L3c:
            r8 = r2
        L3d:
            float r6 = r7.getScaleY()
            int r4 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r4 >= 0) goto L51
            com.playstation.psmobilerncontrollerfocus.e$a r4 = com.playstation.psmobilerncontrollerfocus.e.a.up
            if (r9 != r4) goto L4c
            com.playstation.psmobilerncontrollerfocus.e$a r9 = com.playstation.psmobilerncontrollerfocus.e.a.down
            goto L51
        L4c:
            com.playstation.psmobilerncontrollerfocus.e$a r6 = com.playstation.psmobilerncontrollerfocus.e.a.down
            if (r9 != r6) goto L51
            r9 = r4
        L51:
            int[] r4 = com.playstation.psmobilerncontrollerfocus.h.a.f29618a
            int r9 = r9.ordinal()
            r9 = r4[r9]
            if (r9 == r5) goto L89
            r4 = 2
            if (r9 == r4) goto L6c
            r7 = 3
            if (r9 == r7) goto L6b
            r7 = 4
            if (r9 != r7) goto L65
            return r2
        L65:
            qc.l r7 = new qc.l
            r7.<init>()
            throw r7
        L6b:
            return r2
        L6c:
            int r9 = r1.bottom
            float r9 = (float) r9
            float r9 = r9 + r3
            int r1 = r7.getBottom()
            float r1 = (float) r1
            float r9 = r9 - r1
            int r1 = r7.getScrollY()
            float r1 = (float) r1
            float r9 = r9 - r1
            int r9 = Hc.a.c(r9)
            int r0 = java.lang.Math.min(r0, r9)
            if (r8 != 0) goto L88
            if (r9 > r5) goto La7
        L88:
            return r2
        L89:
            int r9 = r7.getTop()
            int r4 = r7.getScrollY()
            int r9 = r9 + r4
            float r9 = (float) r9
            float r9 = r9 + r3
            int r1 = r1.top
            float r1 = (float) r1
            float r9 = r9 - r1
            int r9 = Hc.a.c(r9)
            int r0 = -r0
            int r1 = -r9
            int r0 = java.lang.Math.max(r0, r1)
            if (r8 != 0) goto Lab
            if (r9 > r5) goto La7
            goto Lab
        La7:
            d(r7, r0)
            return r5
        Lab:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.playstation.psmobilerncontrollerfocus.h.f(com.facebook.react.views.scroll.f, com.playstation.psmobilerncontrollerfocus.g, com.playstation.psmobilerncontrollerfocus.e$a):boolean");
    }

    public static final void g(com.facebook.react.views.scroll.e eVar, View child, float f10, float f11) {
        int iMax;
        l.g(eVar, "<this>");
        l.g(child, "child");
        Rect rect = new Rect();
        child.getDrawingRect(rect);
        try {
            b(eVar, child, rect);
            int width = eVar.getWidth();
            int iWidth = width - rect.width();
            if (iWidth >= 0) {
                iMax = Math.max(0, Hc.a.c(rect.left - ((f10 * iWidth) + f11)));
            } else {
                double d10 = ((double) width) * 0.5d;
                iMax = Math.max(0, Hc.a.b(((double) (((double) eVar.getScrollX()) + d10 > ((double) rect.centerY()) ? rect.right : rect.left)) - d10));
            }
            ObjectAnimator duration = ObjectAnimator.ofInt(eVar, "scrollX", iMax).setDuration(150L);
            l.f(duration, "setDuration(...)");
            duration.setInterpolator(new DecelerateInterpolator());
            duration.start();
        } catch (IllegalArgumentException unused) {
        }
    }

    public static final void h(com.facebook.react.views.scroll.f fVar, View child, float f10, float f11) {
        int iMax;
        l.g(fVar, "<this>");
        l.g(child, "child");
        Rect rect = new Rect();
        child.getDrawingRect(rect);
        try {
            b(fVar, child, rect);
            int height = fVar.getHeight();
            int iHeight = height - rect.height();
            if (iHeight >= 0) {
                iMax = Math.max(0, Hc.a.c(rect.top - ((f10 * iHeight) + f11)));
            } else {
                double d10 = ((double) height) * 0.5d;
                iMax = Math.max(0, Hc.a.b(((double) (((double) fVar.getScrollY()) + d10 > ((double) rect.centerY()) ? rect.bottom : rect.top)) - d10));
            }
            ObjectAnimator duration = ObjectAnimator.ofInt(fVar, "scrollY", iMax).setDuration(150L);
            l.f(duration, "setDuration(...)");
            duration.setInterpolator(new DecelerateInterpolator());
            duration.start();
        } catch (IllegalArgumentException unused) {
        }
    }
}
