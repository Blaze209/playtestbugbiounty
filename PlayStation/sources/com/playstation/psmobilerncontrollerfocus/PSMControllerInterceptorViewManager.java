package com.playstation.psmobilerncontrollerfocus;

import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.uimanager.D0;
import com.facebook.react.views.view.ReactViewManager;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: PSMControllerInterceptorViewManager.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00192\u00020\u0001:\u0001\u001aB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0014\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0014\u0010\u0012J!\u0010\u0017\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0007¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u001b"}, d2 = {"Lcom/playstation/psmobilerncontrollerfocus/PSMControllerInterceptorViewManager;", "Lcom/facebook/react/views/view/ReactViewManager;", "<init>", "()V", "", "getName", "()Ljava/lang/String;", "Lcom/facebook/react/uimanager/D0;", "context", "Lcom/facebook/react/views/view/g;", "createViewInstance", "(Lcom/facebook/react/uimanager/D0;)Lcom/facebook/react/views/view/g;", "Lcom/playstation/psmobilerncontrollerfocus/c;", "view", "", "enabled", "Lqc/E;", "setEnabled", "(Lcom/playstation/psmobilerncontrollerfocus/c;Z)V", "filterMotionEvents", "setFilterMotionEvents", "Lcom/facebook/react/bridge/ReadableArray;", "buttonAllowList", "setButtonAllowList", "(Lcom/playstation/psmobilerncontrollerfocus/c;Lcom/facebook/react/bridge/ReadableArray;)V", "Companion", "a", "ppr-mobile_ps-mobile-rn-controller-focus_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PSMControllerInterceptorViewManager extends ReactViewManager {
    public static final String REACT_CLASS = "PSMControllerInterceptorView";

    @Override // com.facebook.react.views.view.ReactViewManager, com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    @F6.a(name = "buttonAllowList")
    public final void setButtonAllowList(c view, ReadableArray buttonAllowList) {
        l.g(view, "view");
        if (buttonAllowList == null) {
            view.setButtonAllowList$ppr_mobile_ps_mobile_rn_controller_focus_release(null);
            return;
        }
        int size = buttonAllowList.size();
        String[] strArr = new String[size];
        for (int i10 = 0; i10 < size; i10++) {
            strArr[i10] = String.valueOf(buttonAllowList.getString(i10));
        }
        view.setButtonAllowList$ppr_mobile_ps_mobile_rn_controller_focus_release(strArr);
    }

    @F6.a(name = "enabled")
    public final void setEnabled(c view, boolean enabled) {
        l.g(view, "view");
        view.setEnabled$ppr_mobile_ps_mobile_rn_controller_focus_release(enabled);
    }

    @F6.a(name = "filterMotionEvents")
    public final void setFilterMotionEvents(c view, boolean filterMotionEvents) {
        l.g(view, "view");
        view.setFilterMotionEvents$ppr_mobile_ps_mobile_rn_controller_focus_release(filterMotionEvents);
    }

    @Override // com.facebook.react.views.view.ReactViewManager, com.facebook.react.uimanager.ViewManager
    public com.facebook.react.views.view.g createViewInstance(D0 context) {
        l.g(context, "context");
        return new c(context);
    }
}
