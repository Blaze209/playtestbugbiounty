package com.facebook.react.views.drawer;

import android.annotation.SuppressLint;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.core.view.C1371a;
import androidx.core.view.C1382f0;
import app.notifee.core.event.LogEvent;
import com.facebook.react.C1934n;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.uimanager.C1954g0;
import com.facebook.react.uimanager.events.k;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p355x0.v;

/* JADX INFO: compiled from: ReactDrawerLayout.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0013\u0018\u0000 !2\u00020\u0001:\u0001\"B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\r\u001a\u00020\fH\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0001¢\u0006\u0004\b\u000f\u0010\u000eJ\u0017\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0010H\u0000¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u0010H\u0000¢\u0006\u0004\b\u0016\u0010\u0013J\u000f\u0010\u0018\u001a\u00020\fH\u0000¢\u0006\u0004\b\u0018\u0010\u000eR\u0016\u0010\u001b\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001d\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001aR\u0016\u0010 \u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006#"}, d2 = {"Lcom/facebook/react/views/drawer/a;", "LL0/a;", "Lcom/facebook/react/bridge/ReactContext;", "reactContext", "<init>", "(Lcom/facebook/react/bridge/ReactContext;)V", "Landroid/view/MotionEvent;", "ev", "", "onInterceptTouchEvent", "(Landroid/view/MotionEvent;)Z", "onTouchEvent", "Lqc/E;", "X", "()V", "W", "", "newDrawerPosition", "setDrawerPosition$ReactAndroid_release", "(I)V", "setDrawerPosition", "drawerWidthInPx", "setDrawerWidth$ReactAndroid_release", "setDrawerWidth", "Y", "m0", "I", "drawerPosition", "n0", "drawerWidth", "o0", "Z", "dragging", "p0", "b", "ReactAndroid_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class a extends L0.a {

    /* JADX INFO: renamed from: m0, reason: collision with root package name and from kotlin metadata */
    private int drawerPosition;

    /* JADX INFO: renamed from: n0, reason: collision with root package name and from kotlin metadata */
    private int drawerWidth;

    /* JADX INFO: renamed from: o0, reason: collision with root package name and from kotlin metadata */
    private boolean dragging;

    /* JADX INFO: renamed from: com.facebook.react.views.drawer.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ReactDrawerLayout.kt */
    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"com/facebook/react/views/drawer/a$a", "Landroidx/core/view/a;", "Landroid/view/View;", "host", "Lx0/v;", LogEvent.LEVEL_INFO, "Lqc/E;", "g", "(Landroid/view/View;Lx0/v;)V", "Landroid/view/accessibility/AccessibilityEvent;", "event", "f", "(Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)V", "ReactAndroid_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class C0316a extends C1371a {
        C0316a() {
        }

        @Override // androidx.core.view.C1371a
        public void f(View host, AccessibilityEvent event) {
            l.g(host, "host");
            l.g(event, "event");
            super.f(host, event);
            Object tag = host.getTag(C1934n.f24956g);
            if (tag instanceof C1954g0.e) {
                event.setClassName(C1954g0.e.h((C1954g0.e) tag));
            }
        }

        @Override // androidx.core.view.C1371a
        public void g(View host, v info) {
            l.g(host, "host");
            l.g(info, "info");
            super.g(host, info);
            C1954g0.e eVarF = C1954g0.e.f(host);
            if (eVarF != null) {
                info.k0(C1954g0.e.h(eVarF));
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(ReactContext reactContext) {
        super(reactContext);
        l.g(reactContext, "reactContext");
        this.drawerPosition = 8388611;
        this.drawerWidth = -1;
        C1382f0.n0(this, new C0316a());
    }

    @SuppressLint({"WrongConstant"})
    public final void W() {
        d(this.drawerPosition);
    }

    @SuppressLint({"WrongConstant"})
    public final void X() {
        I(this.drawerPosition);
    }

    public final void Y() {
        if (getChildCount() == 2) {
            View childAt = getChildAt(1);
            ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
            l.e(layoutParams, "null cannot be cast to non-null type androidx.drawerlayout.widget.DrawerLayout.LayoutParams");
            L0.a.f fVar = (L0.a.f) layoutParams;
            fVar.f5421a = this.drawerPosition;
            ((ViewGroup.MarginLayoutParams) fVar).width = this.drawerWidth;
            childAt.setLayoutParams(fVar);
            childAt.setClickable(true);
        }
    }

    @Override // L0.a, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent ev) {
        l.g(ev, "ev");
        try {
            if (!super.onInterceptTouchEvent(ev)) {
                return false;
            }
            k.b(this, ev);
            this.dragging = true;
            return true;
        } catch (IllegalArgumentException e10) {
            M4.a.K("ReactNative", "Error intercepting touch event.", e10);
            return false;
        }
    }

    @Override // L0.a, android.view.View
    public boolean onTouchEvent(MotionEvent ev) {
        l.g(ev, "ev");
        if (ev.getActionMasked() == 1 && this.dragging) {
            k.a(this, ev);
            this.dragging = false;
        }
        return super.onTouchEvent(ev);
    }

    public final void setDrawerPosition$ReactAndroid_release(int newDrawerPosition) {
        this.drawerPosition = newDrawerPosition;
        Y();
    }

    public final void setDrawerWidth$ReactAndroid_release(int drawerWidthInPx) {
        this.drawerWidth = drawerWidthInPx;
        Y();
    }
}
