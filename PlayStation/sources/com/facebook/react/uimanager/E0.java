package com.facebook.react.uimanager;

import android.annotation.SuppressLint;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.react.bridge.UiThreadUtil;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;

/* JADX INFO: compiled from: TouchTargetHelper.java */
/* JADX INFO: loaded from: classes2.dex */
public class E0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float[] f25107a = new float[2];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final PointF f25108b = new PointF();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float[] f25109c = new float[2];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Matrix f25110d = new Matrix();

    /* JADX INFO: compiled from: TouchTargetHelper.java */
    private enum a {
        SELF,
        CHILD
    }

    /* JADX INFO: compiled from: TouchTargetHelper.java */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f25114a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final View f25115b;

        public View a() {
            return this.f25115b;
        }

        public int b() {
            return this.f25114a;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            return (obj instanceof b) && ((b) obj).b() == this.f25114a;
        }

        public int hashCode() {
            return Integer.valueOf(this.f25114a).hashCode();
        }

        private b(int i10, View view) {
            this.f25114a = i10;
            this.f25115b = view;
        }
    }

    @SuppressLint({"ResourceType"})
    private static View a(View view) {
        while (view != null && view.getId() <= 0) {
            view = (View) view.getParent();
        }
        return view;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SuppressLint({"ResourceType"})
    public static List<b> b(float f10, float f11, ViewGroup viewGroup, float[] fArr) {
        UiThreadUtil.assertOnUiThread();
        fArr[0] = f10;
        fArr[1] = f11;
        List<b> arrayList = new ArrayList<>();
        View viewF = f(fArr, viewGroup, arrayList);
        if (viewF != null) {
            int i10 = 0;
            while (viewF != null && viewF.getId() <= 0) {
                viewF = (View) viewF.getParent();
                i10++;
            }
            if (i10 > 0 && i10 <= arrayList.size()) {
                arrayList = arrayList.subList(i10, arrayList.size());
            }
            int iH = h(viewF, fArr[0], fArr[1]);
            if (iH != viewF.getId()) {
                arrayList.add(0, new b(iH, null));
            }
        }
        return arrayList;
    }

    public static int c(float f10, float f11, ViewGroup viewGroup, float[] fArr, int[] iArr) {
        View viewA;
        UiThreadUtil.assertOnUiThread();
        int id2 = viewGroup.getId();
        fArr[0] = f10;
        fArr[1] = f11;
        View viewF = f(fArr, viewGroup, null);
        if (viewF == null || (viewA = a(viewF)) == null) {
            return id2;
        }
        if (iArr != null) {
            iArr[0] = viewA.getId();
        }
        return h(viewA, fArr[0], fArr[1]);
    }

    public static int d(float f10, float f11, ViewGroup viewGroup) {
        return c(f10, f11, viewGroup, f25107a, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static View e(float[] fArr, View view, EnumSet<a> enumSet, List<b> list) {
        if (enumSet.contains(a.CHILD) && (view instanceof ViewGroup)) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (!i(fArr[0], fArr[1], view)) {
                if (view instanceof InterfaceC1968n0) {
                    if (G6.a.a(view.getId()) == 2 && !j(fArr[0], fArr[1], view)) {
                        return null;
                    }
                    String overflow = ((InterfaceC1968n0) view).getOverflow();
                    if ("hidden".equals(overflow) || "scroll".equals(overflow)) {
                        return null;
                    }
                }
                if (viewGroup.getClipChildren()) {
                    return null;
                }
            }
            int childCount = viewGroup.getChildCount();
            InterfaceC1985w0 interfaceC1985w0 = viewGroup instanceof InterfaceC1985w0 ? (InterfaceC1985w0) viewGroup : null;
            for (int i10 = childCount - 1; i10 >= 0; i10--) {
                View childAt = viewGroup.getChildAt(interfaceC1985w0 != null ? interfaceC1985w0.getZIndexMappedChildIndex(i10) : i10);
                PointF pointF = f25108b;
                g(fArr[0], fArr[1], viewGroup, childAt, pointF);
                float f10 = fArr[0];
                float f11 = fArr[1];
                fArr[0] = pointF.x;
                fArr[1] = pointF.y;
                View viewF = f(fArr, childAt, list);
                if (viewF != null) {
                    return viewF;
                }
                fArr[0] = f10;
                fArr[1] = f11;
            }
        }
        if (enumSet.contains(a.SELF) && i(fArr[0], fArr[1], view)) {
            return view;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static View f(float[] fArr, View view, List<b> list) {
        EnumC1952f0 pointerEvents = view instanceof InterfaceC1970o0 ? ((InterfaceC1970o0) view).getPointerEvents() : EnumC1952f0.AUTO;
        if (!view.isEnabled()) {
            if (pointerEvents == EnumC1952f0.AUTO) {
                pointerEvents = EnumC1952f0.BOX_NONE;
            } else if (pointerEvents == EnumC1952f0.BOX_ONLY) {
                pointerEvents = EnumC1952f0.NONE;
            }
        }
        if (pointerEvents == EnumC1952f0.NONE) {
            return null;
        }
        if (pointerEvents == EnumC1952f0.BOX_ONLY) {
            View viewE = e(fArr, view, EnumSet.of(a.SELF), list);
            if (viewE != null && list != null) {
                list.add(new b(view.getId(), view));
            }
            return viewE;
        }
        if (pointerEvents == EnumC1952f0.BOX_NONE) {
            View viewE2 = e(fArr, view, EnumSet.of(a.CHILD), list);
            if (viewE2 != null) {
                if (list != null) {
                    list.add(new b(view.getId(), view));
                }
                return viewE2;
            }
            if (!(view instanceof InterfaceC1962k0) || !i(fArr[0], fArr[1], view) || ((InterfaceC1962k0) view).reactTagForTouch(fArr[0], fArr[1]) == view.getId()) {
                return null;
            }
            if (list != null) {
                list.add(new b(view.getId(), view));
            }
            return view;
        }
        if (pointerEvents != EnumC1952f0.AUTO) {
            M4.a.J("ReactNative", "Unknown pointer event type: " + pointerEvents.toString());
        }
        if ((view instanceof InterfaceC1964l0) && i(fArr[0], fArr[1], view) && ((InterfaceC1964l0) view).interceptsTouchEvent(fArr[0], fArr[1])) {
            if (list != null) {
                list.add(new b(view.getId(), view));
            }
            return view;
        }
        View viewE3 = e(fArr, view, EnumSet.of(a.SELF, a.CHILD), list);
        if (viewE3 != null && list != null) {
            list.add(new b(view.getId(), view));
        }
        return viewE3;
    }

    private static void g(float f10, float f11, ViewGroup viewGroup, View view, PointF pointF) {
        float scrollX = (f10 + viewGroup.getScrollX()) - view.getLeft();
        float scrollY = (f11 + viewGroup.getScrollY()) - view.getTop();
        Matrix matrix = view.getMatrix();
        if (!matrix.isIdentity()) {
            float[] fArr = f25109c;
            fArr[0] = scrollX;
            fArr[1] = scrollY;
            Matrix matrix2 = f25110d;
            matrix.invert(matrix2);
            matrix2.mapPoints(fArr);
            float f12 = fArr[0];
            scrollY = fArr[1];
            scrollX = f12;
        }
        pointF.set(scrollX, scrollY);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static int h(View view, float f10, float f11) {
        return view instanceof InterfaceC1962k0 ? ((InterfaceC1962k0) view).reactTagForTouch(f10, f11) : view.getId();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean i(float f10, float f11, View view) {
        if (view instanceof E6.c) {
            E6.c cVar = (E6.c) view;
            if (cVar.getHitSlopRect() != null) {
                Rect hitSlopRect = cVar.getHitSlopRect();
                return f10 >= ((float) (-hitSlopRect.left)) && f10 < ((float) (view.getWidth() + hitSlopRect.right)) && f11 >= ((float) (-hitSlopRect.top)) && f11 < ((float) (view.getHeight() + hitSlopRect.bottom));
            }
        }
        return f10 >= 0.0f && f10 < ((float) view.getWidth()) && f11 >= 0.0f && f11 < ((float) view.getHeight());
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean j(float f10, float f11, View view) {
        if (!(view instanceof InterfaceC1968n0)) {
            return false;
        }
        Rect overflowInset = ((InterfaceC1968n0) view).getOverflowInset();
        return f10 >= ((float) overflowInset.left) && f10 < ((float) (view.getWidth() - overflowInset.right)) && f11 >= ((float) overflowInset.top) && f11 < ((float) (view.getHeight() - overflowInset.bottom));
    }
}
