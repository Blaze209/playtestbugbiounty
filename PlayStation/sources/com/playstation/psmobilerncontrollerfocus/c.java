package com.playstation.psmobilerncontrollerfocus;

import android.content.Context;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p277rc.C3175i;
import p350wa.i;

/* JADX INFO: compiled from: PSMControllerInterceptorView.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\bH\u0014¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\bH\u0014¢\u0006\u0004\b\u0014\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0017\u0010\u0011J#\u0010\u001c\u001a\u0004\u0018\u00010\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001eR\u0014\u0010!\u001a\u00020\u00068\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001f\u0010 R*\u0010\u0007\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u00068\u0006@@X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010 \u001a\u0004\b$\u0010%\"\u0004\b&\u0010\nR*\u0010+\u001a\u00020\u00062\u0006\u0010'\u001a\u00020\u00068\u0006@@X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010 \u001a\u0004\b)\u0010%\"\u0004\b*\u0010\nR:\u00104\u001a\n\u0012\u0004\u0012\u00020-\u0018\u00010,2\u000e\u0010'\u001a\n\u0012\u0004\u0012\u00020-\u0018\u00010,8\u0006@@X\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R \u00108\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u0006058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0014\u0010<\u001a\u0002098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u0014\u0010@\u001a\u00020=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?¨\u0006A"}, d2 = {"Lcom/playstation/psmobilerncontrollerfocus/c;", "Lcom/facebook/react/views/view/g;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "enabled", "Lqc/E;", "j", "(Z)V", "Landroid/view/KeyEvent;", "event", "f", "(Landroid/view/KeyEvent;)V", "Landroid/view/MotionEvent;", "h", "(Landroid/view/MotionEvent;)Z", "onDetachedFromWindow", "()V", "onAttachedToWindow", "dispatchKeyEvent", "(Landroid/view/KeyEvent;)Z", "dispatchGenericMotionEvent", "Landroid/view/View;", "focused", "", "direction", "focusSearch", "(Landroid/view/View;I)Landroid/view/View;", "(I)Landroid/view/View;", "q", "Z", "loggingEnabled", "newEnabled", "u", "getEnabled", "()Z", "setEnabled$ppr_mobile_ps_mobile_rn_controller_focus_release", "value", "v", "getFilterMotionEvents", "setFilterMotionEvents$ppr_mobile_ps_mobile_rn_controller_focus_release", "filterMotionEvents", "", "", "w", "[Ljava/lang/String;", "getButtonAllowList", "()[Ljava/lang/String;", "setButtonAllowList$ppr_mobile_ps_mobile_rn_controller_focus_release", "([Ljava/lang/String;)V", "buttonAllowList", "", "x", "Ljava/util/Map;", "isPressed", "Lva/b;", "y", "Lva/b;", "xAxis", "Lva/c;", "z", "Lva/c;", "yAxis", "ppr-mobile_ps-mobile-rn-controller-focus_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class c extends com.facebook.react.views.view.g {

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final boolean loggingEnabled;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private boolean enabled;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private boolean filterMotionEvents;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private String[] buttonAllowList;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final Map<Integer, Boolean> isPressed;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final p335va.b xAxis;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private final p335va.c yAxis;

    public c(Context context) {
        super(context);
        this.isPressed = new LinkedHashMap();
        this.xAxis = new p335va.b();
        this.yAxis = new p335va.c();
    }

    private final void f(KeyEvent event) {
        if (this.loggingEnabled) {
            Log.d(PSMControllerInterceptorViewManager.REACT_CLASS, "dispatchFilteredKeyEvent " + event);
        }
        super.dispatchKeyEvent(event);
    }

    private final boolean h(MotionEvent event) {
        boolean z10 = false;
        if (event.getAction() != 2) {
            return false;
        }
        p335va.b bVar = this.xAxis;
        if (this.xAxis.f(event.getAxisValue(11))) {
            if (this.xAxis.b()) {
                f(new KeyEvent(1, this.xAxis.g()));
            } else if (bVar.g() != this.xAxis.g()) {
                f(new KeyEvent(event.getDownTime(), event.getEventTime(), 0, this.xAxis.g(), this.xAxis.e()));
            }
            z10 = true;
        } else if ((this.xAxis.c() && bVar.c() == this.xAxis.c()) || (this.xAxis.a() && bVar.a() == this.xAxis.a())) {
            f(new KeyEvent(event.getDownTime(), event.getEventTime(), 0, this.xAxis.g(), this.xAxis.e()));
            z10 = true;
        }
        if (z10) {
            return z10;
        }
        p335va.c cVar = this.yAxis;
        if (this.yAxis.f(event.getAxisValue(14))) {
            if (this.yAxis.b()) {
                f(new KeyEvent(1, this.yAxis.g()));
            } else {
                if (cVar.g() == this.yAxis.g()) {
                    return z10;
                }
                f(new KeyEvent(event.getDownTime(), event.getEventTime(), 0, this.yAxis.g(), this.yAxis.e()));
            }
        } else {
            if ((!this.yAxis.c() || cVar.c() != this.yAxis.c()) && (!this.yAxis.a() || cVar.a() != this.yAxis.a())) {
                return z10;
            }
            f(new KeyEvent(event.getDownTime(), event.getEventTime(), 0, this.yAxis.g(), this.yAxis.e()));
        }
        return true;
    }

    private final void j(boolean enabled) {
        PSMFocusManager pSMFocusManagerA = PSMFocusManager.INSTANCE.a();
        if (pSMFocusManagerA != null) {
            pSMFocusManagerA.resetPressedState();
        }
        b.INSTANCE.a(!enabled);
    }

    @Override // com.facebook.react.views.view.g, android.view.View
    public boolean dispatchGenericMotionEvent(MotionEvent event) {
        l.g(event, "event");
        if (this.loggingEnabled) {
            Log.d(PSMControllerInterceptorViewManager.REACT_CLASS, "dispatchGenericMotionEvent " + event);
        }
        if (!this.filterMotionEvents && this.enabled) {
            return super.dispatchGenericMotionEvent(event);
        }
        boolean z10 = this.enabled;
        h(event);
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent event) {
        boolean zBooleanValue;
        l.g(event, "event");
        boolean z10 = false;
        if (!this.enabled) {
            return false;
        }
        i iVar = i.f48158a;
        String strF = iVar.f(event.getKeyCode());
        boolean z11 = event.getAction() == 0;
        if (z11) {
            this.isPressed.put(Integer.valueOf(event.getKeyCode()), Boolean.TRUE);
            zBooleanValue = false;
        } else {
            Map<Integer, Boolean> map = this.isPressed;
            Integer numValueOf = Integer.valueOf(event.getKeyCode());
            Boolean bool = Boolean.FALSE;
            zBooleanValue = map.getOrDefault(numValueOf, bool).booleanValue();
            if (zBooleanValue) {
                this.isPressed.put(Integer.valueOf(event.getKeyCode()), bool);
            }
        }
        String[] strArr = this.buttonAllowList;
        if ((strArr != null ? C3175i.y(strArr, strF) : false) || (!z11 && !zBooleanValue)) {
            z10 = true;
        }
        if (z10) {
            if (this.loggingEnabled) {
                Log.d(PSMControllerInterceptorViewManager.REACT_CLASS, "dispatchKeyEvent " + event + " to CFM");
            }
            return iVar.g(event);
        }
        if (this.loggingEnabled) {
            Log.d(PSMControllerInterceptorViewManager.REACT_CLASS, "dispatchKeyEvent " + event + " to Android");
        }
        return super.dispatchKeyEvent(event);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public View focusSearch(View focused, int direction) {
        if (this.enabled) {
            return null;
        }
        return super.focusSearch(focused, direction);
    }

    public final String[] getButtonAllowList() {
        return this.buttonAllowList;
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    public final boolean getFilterMotionEvents() {
        return this.filterMotionEvents;
    }

    @Override // com.facebook.react.views.view.g, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        j(this.enabled);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        j(false);
    }

    public final void setButtonAllowList$ppr_mobile_ps_mobile_rn_controller_focus_release(String[] strArr) {
        this.buttonAllowList = strArr;
    }

    public final void setEnabled$ppr_mobile_ps_mobile_rn_controller_focus_release(boolean z10) {
        if (this.enabled != z10) {
            this.enabled = z10;
            if (z10) {
                requestFocus();
            }
            this.isPressed.clear();
            j(this.enabled);
        }
    }

    public final void setFilterMotionEvents$ppr_mobile_ps_mobile_rn_controller_focus_release(boolean z10) {
        this.filterMotionEvents = z10;
    }

    @Override // android.view.View
    public View focusSearch(int direction) {
        if (this.enabled) {
            return null;
        }
        return super.focusSearch(direction);
    }
}
