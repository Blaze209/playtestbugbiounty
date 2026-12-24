package com.facebook.react.views.scroll;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.bridge.UIManagerListener;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.uimanager.J0;
import com.facebook.react.views.scroll.i.d;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: MaintainVisibleScrollPositionHelper.java */
/* JADX INFO: loaded from: classes2.dex */
class b<ScrollViewT extends ViewGroup & i.d> implements UIManagerListener {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final ScrollViewT f25680q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final boolean f25681u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private C0319b f25682v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private WeakReference<View> f25683w = null;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private Rect f25684x = null;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f25685y = false;

    /* JADX INFO: compiled from: MaintainVisibleScrollPositionHelper.java */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.b();
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.views.scroll.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MaintainVisibleScrollPositionHelper.java */
    public static class C0319b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f25687a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Integer f25688b;

        C0319b(int i10, Integer num) {
            this.f25687a = i10;
            this.f25688b = num;
        }

        static C0319b a(ReadableMap readableMap) {
            return new C0319b(readableMap.getInt("minIndexForVisible"), readableMap.hasKey("autoscrollToTopThreshold") ? Integer.valueOf(readableMap.getInt("autoscrollToTopThreshold")) : null);
        }
    }

    public b(ScrollViewT scrollviewt, boolean z10) {
        this.f25680q = scrollviewt;
        this.f25681u = z10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        com.facebook.react.views.view.g gVarC;
        float y10;
        int height;
        if (this.f25682v == null || (gVarC = c()) == null) {
            return;
        }
        int scrollX = this.f25681u ? this.f25680q.getScrollX() : this.f25680q.getScrollY();
        for (int i10 = this.f25682v.f25687a; i10 < gVarC.getChildCount(); i10++) {
            View childAt = gVarC.getChildAt(i10);
            if (this.f25681u) {
                y10 = childAt.getX();
                height = childAt.getWidth();
            } else {
                y10 = childAt.getY();
                height = childAt.getHeight();
            }
            if (y10 + height > scrollX || i10 == gVarC.getChildCount() - 1) {
                this.f25683w = new WeakReference<>(childAt);
                Rect rect = new Rect();
                childAt.getHitRect(rect);
                this.f25684x = rect;
                return;
            }
        }
    }

    private com.facebook.react.views.view.g c() {
        return (com.facebook.react.views.view.g) this.f25680q.getChildAt(0);
    }

    private UIManager d() {
        return (UIManager) p009a6.a.c(J0.g((ReactContext) this.f25680q.getContext(), G6.a.a(this.f25680q.getId())));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void i() {
        WeakReference<View> weakReference;
        View view;
        if (this.f25682v == null || (weakReference = this.f25683w) == null || this.f25684x == null || (view = weakReference.get()) == null) {
            return;
        }
        Rect rect = new Rect();
        view.getHitRect(rect);
        if (this.f25681u) {
            int i10 = rect.left - this.f25684x.left;
            if (i10 != 0) {
                int scrollX = this.f25680q.getScrollX();
                ScrollViewT scrollviewt = this.f25680q;
                scrollviewt.b(i10 + scrollX, scrollviewt.getScrollY());
                this.f25684x = rect;
                Integer num = this.f25682v.f25688b;
                if (num == null || scrollX > num.intValue()) {
                    return;
                }
                ScrollViewT scrollviewt2 = this.f25680q;
                scrollviewt2.c(0, scrollviewt2.getScrollY());
                return;
            }
            return;
        }
        int i11 = rect.top - this.f25684x.top;
        if (i11 != 0) {
            int scrollY = this.f25680q.getScrollY();
            ScrollViewT scrollviewt3 = this.f25680q;
            scrollviewt3.b(scrollviewt3.getScrollX(), i11 + scrollY);
            this.f25684x = rect;
            Integer num2 = this.f25682v.f25688b;
            if (num2 == null || scrollY > num2.intValue()) {
                return;
            }
            ScrollViewT scrollviewt4 = this.f25680q;
            scrollviewt4.c(scrollviewt4.getScrollX(), 0);
        }
    }

    @Override // com.facebook.react.bridge.UIManagerListener
    public void didMountItems(UIManager uIManager) {
        i();
    }

    public void e(C0319b c0319b) {
        this.f25682v = c0319b;
    }

    public void f() {
        if (this.f25685y) {
            return;
        }
        this.f25685y = true;
        d().addUIManagerEventListener(this);
    }

    public void g() {
        if (this.f25685y) {
            this.f25685y = false;
            d().removeUIManagerEventListener(this);
        }
    }

    public void h() {
        if (G6.a.a(this.f25680q.getId()) == 2) {
            return;
        }
        i();
    }

    @Override // com.facebook.react.bridge.UIManagerListener
    public void willDispatchViewUpdates(UIManager uIManager) {
        UiThreadUtil.runOnUiThread(new a());
    }

    @Override // com.facebook.react.bridge.UIManagerListener
    public void willMountItems(UIManager uIManager) {
        b();
    }

    @Override // com.facebook.react.bridge.UIManagerListener
    public void didDispatchMountItems(UIManager uIManager) {
    }

    @Override // com.facebook.react.bridge.UIManagerListener
    public void didScheduleMountItems(UIManager uIManager) {
    }
}
