package com.facebook.react.uimanager;

import android.util.SparseBooleanArray;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMapKeySetIterator;
import com.facebook.react.views.view.ReactViewManager;

/* JADX INFO: renamed from: com.facebook.react.uimanager.b0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: NativeViewHierarchyOptimizer.java */
/* JADX INFO: loaded from: classes2.dex */
public class C1944b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final P0 f25318a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final A0 f25319b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final SparseBooleanArray f25320c = new SparseBooleanArray();

    /* JADX INFO: renamed from: com.facebook.react.uimanager.b0$a */
    /* JADX INFO: compiled from: NativeViewHierarchyOptimizer.java */
    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final InterfaceC1975r0 f25321a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f25322b;

        a(InterfaceC1975r0 interfaceC1975r0, int i10) {
            this.f25321a = interfaceC1975r0;
            this.f25322b = i10;
        }
    }

    public C1944b0(P0 p10, A0 a10) {
        this.f25318a = p10;
        this.f25319b = a10;
    }

    private void a(InterfaceC1975r0 interfaceC1975r0, InterfaceC1975r0 interfaceC1975r1, int i10) {
        p009a6.a.a(interfaceC1975r1.getNativeKind() != Z.PARENT);
        for (int i11 = 0; i11 < interfaceC1975r1.getChildCount(); i11++) {
            InterfaceC1975r0 childAt = interfaceC1975r1.getChildAt(i11);
            p009a6.a.a(childAt.getNativeParent() == null);
            int nativeChildCount = interfaceC1975r0.getNativeChildCount();
            if (childAt.getNativeKind() == Z.NONE) {
                d(interfaceC1975r0, childAt, i10);
            } else {
                b(interfaceC1975r0, childAt, i10);
            }
            i10 += interfaceC1975r0.getNativeChildCount() - nativeChildCount;
        }
    }

    private void b(InterfaceC1975r0 interfaceC1975r0, InterfaceC1975r0 interfaceC1975r1, int i10) {
        interfaceC1975r0.addNativeChildAt(interfaceC1975r1, i10);
        this.f25318a.G(interfaceC1975r0.getReactTag(), null, new R0[]{new R0(interfaceC1975r1.getReactTag(), i10)}, null);
        if (interfaceC1975r1.getNativeKind() != Z.PARENT) {
            a(interfaceC1975r0, interfaceC1975r1, i10 + 1);
        }
    }

    private void c(InterfaceC1975r0 interfaceC1975r0, InterfaceC1975r0 interfaceC1975r1, int i10) {
        int nativeOffsetForChild = interfaceC1975r0.getNativeOffsetForChild(interfaceC1975r0.getChildAt(i10));
        if (interfaceC1975r0.getNativeKind() != Z.PARENT) {
            a aVarS = s(interfaceC1975r0, nativeOffsetForChild);
            if (aVarS == null) {
                return;
            }
            InterfaceC1975r0 interfaceC1975r2 = aVarS.f25321a;
            nativeOffsetForChild = aVarS.f25322b;
            interfaceC1975r0 = interfaceC1975r2;
        }
        if (interfaceC1975r1.getNativeKind() != Z.NONE) {
            b(interfaceC1975r0, interfaceC1975r1, nativeOffsetForChild);
        } else {
            d(interfaceC1975r0, interfaceC1975r1, nativeOffsetForChild);
        }
    }

    private void d(InterfaceC1975r0 interfaceC1975r0, InterfaceC1975r0 interfaceC1975r1, int i10) {
        a(interfaceC1975r0, interfaceC1975r1, i10);
    }

    private void e(InterfaceC1975r0 interfaceC1975r0) {
        int reactTag = interfaceC1975r0.getReactTag();
        if (this.f25320c.get(reactTag)) {
            return;
        }
        this.f25320c.put(reactTag, true);
        int screenX = interfaceC1975r0.getScreenX();
        int screenY = interfaceC1975r0.getScreenY();
        for (InterfaceC1975r0 parent = interfaceC1975r0.getParent(); parent != null && parent.getNativeKind() != Z.PARENT; parent = parent.getParent()) {
            if (!parent.isVirtual()) {
                screenX += Math.round(parent.getLayoutX());
                screenY += Math.round(parent.getLayoutY());
            }
        }
        f(interfaceC1975r0, screenX, screenY);
    }

    private void f(InterfaceC1975r0 interfaceC1975r0, int i10, int i11) {
        if (interfaceC1975r0.getNativeKind() != Z.NONE && interfaceC1975r0.getNativeParent() != null) {
            this.f25318a.P(interfaceC1975r0.getLayoutParent().getReactTag(), interfaceC1975r0.getReactTag(), i10, i11, interfaceC1975r0.getScreenWidth(), interfaceC1975r0.getScreenHeight(), interfaceC1975r0.getLayoutDirection());
            return;
        }
        for (int i12 = 0; i12 < interfaceC1975r0.getChildCount(); i12++) {
            InterfaceC1975r0 childAt = interfaceC1975r0.getChildAt(i12);
            int reactTag = childAt.getReactTag();
            if (!this.f25320c.get(reactTag)) {
                this.f25320c.put(reactTag, true);
                f(childAt, childAt.getScreenX() + i10, childAt.getScreenY() + i11);
            }
        }
    }

    public static void j(InterfaceC1975r0 interfaceC1975r0) {
        interfaceC1975r0.removeAllNativeChildren();
    }

    private static boolean n(C1979t0 c1979t0) {
        if (c1979t0 == null) {
            return true;
        }
        if (c1979t0.c("collapsable") && !c1979t0.a("collapsable", true)) {
            return false;
        }
        ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = c1979t0.f25571a.keySetIterator();
        while (readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
            if (!c1.a(c1979t0.f25571a, readableMapKeySetIteratorKeySetIterator.nextKey())) {
                return false;
            }
        }
        return true;
    }

    private void q(InterfaceC1975r0 interfaceC1975r0, boolean z10) {
        if (interfaceC1975r0.getNativeKind() != Z.PARENT) {
            for (int childCount = interfaceC1975r0.getChildCount() - 1; childCount >= 0; childCount--) {
                q(interfaceC1975r0.getChildAt(childCount), z10);
            }
        }
        InterfaceC1975r0 nativeParent = interfaceC1975r0.getNativeParent();
        if (nativeParent != null) {
            int iIndexOfNativeChild = nativeParent.indexOfNativeChild(interfaceC1975r0);
            nativeParent.removeNativeChildAt(iIndexOfNativeChild);
            this.f25318a.G(nativeParent.getReactTag(), new int[]{iIndexOfNativeChild}, null, z10 ? new int[]{interfaceC1975r0.getReactTag()} : null);
        }
    }

    private void r(InterfaceC1975r0 interfaceC1975r0, C1979t0 c1979t0) {
        InterfaceC1975r0 parent = interfaceC1975r0.getParent();
        if (parent == null) {
            interfaceC1975r0.setIsLayoutOnly(false);
            return;
        }
        int iIndexOf = parent.indexOf(interfaceC1975r0);
        parent.removeChildAt(iIndexOf);
        q(interfaceC1975r0, false);
        interfaceC1975r0.setIsLayoutOnly(false);
        this.f25318a.C(interfaceC1975r0.getThemedContext(), interfaceC1975r0.getReactTag(), interfaceC1975r0.getViewClass(), c1979t0);
        parent.addChildAt(interfaceC1975r0, iIndexOf);
        c(parent, interfaceC1975r0, iIndexOf);
        for (int i10 = 0; i10 < interfaceC1975r0.getChildCount(); i10++) {
            c(interfaceC1975r0, interfaceC1975r0.getChildAt(i10), i10);
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Transitioning LayoutOnlyView - tag: ");
        sb2.append(interfaceC1975r0.getReactTag());
        sb2.append(" - rootTag: ");
        sb2.append(interfaceC1975r0.getRootTag());
        sb2.append(" - hasProps: ");
        sb2.append(c1979t0 != null);
        sb2.append(" - tagsWithLayout.size: ");
        sb2.append(this.f25320c.size());
        M4.a.s("NativeViewHierarchyOptimizer", sb2.toString());
        p009a6.a.a(this.f25320c.size() == 0);
        e(interfaceC1975r0);
        for (int i11 = 0; i11 < interfaceC1975r0.getChildCount(); i11++) {
            e(interfaceC1975r0.getChildAt(i11));
        }
        this.f25320c.clear();
    }

    private a s(InterfaceC1975r0 interfaceC1975r0, int i10) {
        while (interfaceC1975r0.getNativeKind() != Z.PARENT) {
            InterfaceC1975r0 parent = interfaceC1975r0.getParent();
            if (parent == null) {
                return null;
            }
            i10 = i10 + (interfaceC1975r0.getNativeKind() == Z.LEAF ? 1 : 0) + parent.getNativeOffsetForChild(interfaceC1975r0);
            interfaceC1975r0 = parent;
        }
        return new a(interfaceC1975r0, i10);
    }

    public void g(InterfaceC1975r0 interfaceC1975r0, D0 d10, C1979t0 c1979t0) {
        interfaceC1975r0.setIsLayoutOnly(interfaceC1975r0.getViewClass().equals(ReactViewManager.REACT_CLASS) && n(c1979t0));
        if (interfaceC1975r0.getNativeKind() != Z.NONE) {
            this.f25318a.C(d10, interfaceC1975r0.getReactTag(), interfaceC1975r0.getViewClass(), c1979t0);
        }
    }

    public void h(InterfaceC1975r0 interfaceC1975r0) {
        if (interfaceC1975r0.isLayoutOnly()) {
            r(interfaceC1975r0, null);
        }
    }

    public void i(InterfaceC1975r0 interfaceC1975r0, int[] iArr, int[] iArr2, R0[] r0Arr, int[] iArr3) {
        boolean z10;
        for (int i10 : iArr2) {
            int i11 = 0;
            while (true) {
                if (i11 >= iArr3.length) {
                    z10 = false;
                    break;
                } else {
                    if (iArr3[i11] == i10) {
                        z10 = true;
                        break;
                    }
                    i11++;
                }
            }
            q(this.f25319b.c(i10), z10);
        }
        for (R0 r10 : r0Arr) {
            c(interfaceC1975r0, this.f25319b.c(r10.f25244a), r10.f25245b);
        }
    }

    public void k(InterfaceC1975r0 interfaceC1975r0, ReadableArray readableArray) {
        for (int i10 = 0; i10 < readableArray.size(); i10++) {
            c(interfaceC1975r0, this.f25319b.c(readableArray.getInt(i10)), i10);
        }
    }

    public void l(InterfaceC1975r0 interfaceC1975r0) {
        e(interfaceC1975r0);
    }

    public void m(InterfaceC1975r0 interfaceC1975r0, String str, C1979t0 c1979t0) {
        if (interfaceC1975r0.isLayoutOnly() && !n(c1979t0)) {
            r(interfaceC1975r0, c1979t0);
        } else {
            if (interfaceC1975r0.isLayoutOnly()) {
                return;
            }
            this.f25318a.Q(interfaceC1975r0.getReactTag(), str, c1979t0);
        }
    }

    public void o() {
        this.f25320c.clear();
    }

    void p(InterfaceC1975r0 interfaceC1975r0) {
        this.f25320c.clear();
    }
}
