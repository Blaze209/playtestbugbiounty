package com.facebook.react.uimanager;

import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import kotlin.Metadata;

/* JADX INFO: renamed from: com.facebook.react.uimanager.z0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: RootViewUtil.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/facebook/react/uimanager/z0;", "", "<init>", "()V", "Landroid/view/View;", "reactView", "Lcom/facebook/react/uimanager/y0;", "a", "(Landroid/view/View;)Lcom/facebook/react/uimanager/y0;", "v", "Landroid/graphics/Point;", "b", "(Landroid/view/View;)Landroid/graphics/Point;", "ReactAndroid_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class C1991z0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C1991z0 f25578a = new C1991z0();

    private C1991z0() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final InterfaceC1989y0 a(View reactView) {
        kotlin.jvm.internal.l.g(reactView, "reactView");
        View view = reactView;
        while (!(view instanceof InterfaceC1989y0)) {
            Object parent = view.getParent();
            if (parent == null) {
                return null;
            }
            p009a6.a.a(parent instanceof View);
            view = (View) parent;
        }
        return (InterfaceC1989y0) view;
    }

    public static final Point b(View v10) {
        kotlin.jvm.internal.l.g(v10, "v");
        int[] iArr = new int[2];
        v10.getLocationInWindow(iArr);
        Rect rect = new Rect();
        v10.getWindowVisibleDisplayFrame(rect);
        iArr[0] = iArr[0] - rect.left;
        iArr[1] = iArr[1] - rect.top;
        return new Point(iArr[0], iArr[1]);
    }
}
