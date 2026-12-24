package com.playstation.psmobilerncontrollerfocus;

import android.content.Context;
import android.util.Log;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.uimanager.D0;
import com.facebook.react.uimanager.J0;
import com.facebook.react.views.view.ReactViewManager;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p262qc.t;
import p277rc.I;
import p335va.PSMFocusHighlightStyle;

/* JADX INFO: compiled from: PSMFocusableViewManager.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u0007\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\b\u0007\u0018\u0000 F2\u00020\u0001:\u0001GB\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0082\b¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u0017\u0010\u0015J\u001f\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u0018H\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ!\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u001c\u001a\u0004\u0018\u00010\u0005H\u0007¢\u0006\u0004\b\u001d\u0010\u0015J\u001f\u0010\u001f\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u001e\u001a\u00020\u0018H\u0007¢\u0006\u0004\b\u001f\u0010\u001bJ\u001f\u0010!\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010 \u001a\u00020\u0018H\u0007¢\u0006\u0004\b!\u0010\u001bJ\u001f\u0010$\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010#\u001a\u00020\"H\u0007¢\u0006\u0004\b$\u0010%J\u001f\u0010&\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010#\u001a\u00020\"H\u0007¢\u0006\u0004\b&\u0010%J\u001f\u0010'\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010#\u001a\u00020\"H\u0007¢\u0006\u0004\b'\u0010%J\u001f\u0010(\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010#\u001a\u00020\"H\u0007¢\u0006\u0004\b(\u0010%J\u001f\u0010)\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010#\u001a\u00020\"H\u0007¢\u0006\u0004\b)\u0010%J!\u0010+\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010*\u001a\u0004\u0018\u00010\u0005H\u0007¢\u0006\u0004\b+\u0010\u0015J!\u0010,\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010*\u001a\u0004\u0018\u00010\u0005H\u0007¢\u0006\u0004\b,\u0010\u0015J!\u0010-\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010*\u001a\u0004\u0018\u00010\u0005H\u0007¢\u0006\u0004\b-\u0010\u0015J!\u0010.\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010*\u001a\u0004\u0018\u00010\u0005H\u0007¢\u0006\u0004\b.\u0010\u0015J\u001f\u0010/\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010*\u001a\u00020\u0018H\u0007¢\u0006\u0004\b/\u0010\u001bJ!\u00102\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00112\b\u00101\u001a\u0004\u0018\u000100H\u0007¢\u0006\u0004\b2\u00103J\u001f\u00104\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010*\u001a\u00020\"H\u0007¢\u0006\u0004\b4\u0010%J\u001f\u00105\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010*\u001a\u00020\"H\u0007¢\u0006\u0004\b5\u0010%J\u001f\u00106\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010*\u001a\u00020\"H\u0007¢\u0006\u0004\b6\u0010%J\u001f\u00107\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010*\u001a\u00020\u0018H\u0007¢\u0006\u0004\b7\u0010\u001bJ\u001f\u00108\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010*\u001a\u00020\u0018H\u0007¢\u0006\u0004\b8\u0010\u001bJ\u001f\u0010;\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010:\u001a\u000209H\u0007¢\u0006\u0004\b;\u0010<J!\u0010>\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010=\u001a\u0004\u0018\u00010\u0005H\u0007¢\u0006\u0004\b>\u0010\u0015J!\u0010?\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010=\u001a\u0004\u0018\u00010\u0005H\u0007¢\u0006\u0004\b?\u0010\u0015J\u001d\u0010B\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020A\u0018\u00010@H\u0016¢\u0006\u0004\bB\u0010CR\u0014\u0010D\u001a\u00020\u00188\u0002X\u0082D¢\u0006\u0006\n\u0004\bD\u0010E¨\u0006H"}, d2 = {"Lcom/playstation/psmobilerncontrollerfocus/PSMFocusableViewManager;", "Lcom/facebook/react/views/view/ReactViewManager;", "<init>", "()V", "Lkotlin/Function0;", "", "msgClosure", "Lqc/E;", "logDebug", "(LFc/a;)V", "getName", "()Ljava/lang/String;", "Lcom/facebook/react/uimanager/D0;", "context", "Lcom/facebook/react/views/view/g;", "createViewInstance", "(Lcom/facebook/react/uimanager/D0;)Lcom/facebook/react/views/view/g;", "Lcom/playstation/psmobilerncontrollerfocus/g;", "view", "path", "setParentPath", "(Lcom/playstation/psmobilerncontrollerfocus/g;Ljava/lang/String;)V", "id", "setFocusId", "", "focus", "setFocusChild", "(Lcom/playstation/psmobilerncontrollerfocus/g;Z)V", "child", "setDefaultChild", "lock", "setLockFocus", "disabled", "setFocusDisabled", "", "fov", "setFieldOfView", "(Lcom/playstation/psmobilerncontrollerfocus/g;F)V", "setFieldOfViewUp", "setFieldOfViewDown", "setFieldOfViewLeft", "setFieldOfViewRight", "next", "setNextFocusUp", "setNextFocusDown", "setNextFocusLeft", "setNextFocusRight", "setIgnoreIntersectingContainers", "Lcom/facebook/react/bridge/ReadableMap;", "map", "setFocusHighlightStyle", "(Lcom/playstation/psmobilerncontrollerfocus/g;Lcom/facebook/react/bridge/ReadableMap;)V", "setAutoScrollPosition", "setAutoScrollOffset", "setAutoScrollInset", "setAutoScrollDisabled", "setAutoScrollToContainer", "", "tag", "setScrollView", "(Lcom/playstation/psmobilerncontrollerfocus/g;I)V", "soundId", "setOnPressAcceptSound", "setOnPressCancelSound", "", "", "getExportedCustomBubblingEventTypeConstants", "()Ljava/util/Map;", "loggingEnabled", "Z", "Companion", "a", "ppr-mobile_ps-mobile-rn-controller-focus_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PSMFocusableViewManager extends ReactViewManager {
    public static final String REACT_CLASS = "PSMFocusableView";
    private final boolean loggingEnabled;

    private final void logDebug(Fc.a<String> msgClosure) {
        if (this.loggingEnabled) {
            Log.d(PSMFocusManager.NAME, msgClosure.invoke());
        }
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public Map<String, Object> getExportedCustomBubblingEventTypeConstants() {
        return I.m(t.a("onFocusIn", I.e(t.a("phasedRegistrationNames", I.e(t.a("bubbled", "onFocusIn"))))), t.a("onFocusOut", I.e(t.a("phasedRegistrationNames", I.e(t.a("bubbled", "onFocusOut"))))), t.a("onPressAccept", I.e(t.a("phasedRegistrationNames", I.e(t.a("bubbled", "onPressAccept"))))), t.a("onPressCancel", I.e(t.a("phasedRegistrationNames", I.e(t.a("bubbled", "onPressCancel"))))));
    }

    @Override // com.facebook.react.views.view.ReactViewManager, com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    @F6.a(name = "autoScrollDisabled")
    public final void setAutoScrollDisabled(g view, boolean next) {
        l.g(view, "view");
        view.setAutoScrollDisabled$ppr_mobile_ps_mobile_rn_controller_focus_release(next);
    }

    @F6.a(name = "autoScrollInset")
    public final void setAutoScrollInset(g view, float next) {
        l.g(view, "view");
        view.setAutoScrollInset$ppr_mobile_ps_mobile_rn_controller_focus_release(next);
    }

    @F6.a(name = "autoScrollOffset")
    public final void setAutoScrollOffset(g view, float next) {
        l.g(view, "view");
        view.setAutoScrollOffset$ppr_mobile_ps_mobile_rn_controller_focus_release(next);
    }

    @F6.a(name = "autoScrollPosition")
    public final void setAutoScrollPosition(g view, float next) {
        l.g(view, "view");
        view.setAutoScrollPosition$ppr_mobile_ps_mobile_rn_controller_focus_release(next);
    }

    @F6.a(name = "autoScrollToContainer")
    public final void setAutoScrollToContainer(g view, boolean next) {
        l.g(view, "view");
        view.setAutoScrollToContainer$ppr_mobile_ps_mobile_rn_controller_focus_release(next);
    }

    @F6.a(name = "defaultChild")
    public final void setDefaultChild(g view, String child) {
        l.g(view, "view");
        view.setDefaultChild$ppr_mobile_ps_mobile_rn_controller_focus_release(child);
    }

    @F6.a(name = "fieldOfView")
    public final void setFieldOfView(g view, float fov) {
        l.g(view, "view");
        view.setFieldOfView$ppr_mobile_ps_mobile_rn_controller_focus_release(Float.valueOf(fov));
    }

    @F6.a(name = "fieldOfViewDown")
    public final void setFieldOfViewDown(g view, float fov) {
        l.g(view, "view");
        view.setFieldOfViewDown$ppr_mobile_ps_mobile_rn_controller_focus_release(Float.valueOf(fov));
    }

    @F6.a(name = "fieldOfViewLeft")
    public final void setFieldOfViewLeft(g view, float fov) {
        l.g(view, "view");
        view.setFieldOfViewLeft$ppr_mobile_ps_mobile_rn_controller_focus_release(Float.valueOf(fov));
    }

    @F6.a(name = "fieldOfViewRight")
    public final void setFieldOfViewRight(g view, float fov) {
        l.g(view, "view");
        view.setFieldOfViewRight$ppr_mobile_ps_mobile_rn_controller_focus_release(Float.valueOf(fov));
    }

    @F6.a(name = "fieldOfViewUp")
    public final void setFieldOfViewUp(g view, float fov) {
        l.g(view, "view");
        view.setFieldOfViewUp$ppr_mobile_ps_mobile_rn_controller_focus_release(Float.valueOf(fov));
    }

    @F6.a(name = "focusChild")
    public final void setFocusChild(g view, boolean focus) {
        l.g(view, "view");
        view.setFocusChild(focus);
    }

    @F6.a(name = "focusDisabled")
    public final void setFocusDisabled(g view, boolean disabled) {
        l.g(view, "view");
        view.setFocusDisabled$ppr_mobile_ps_mobile_rn_controller_focus_release(disabled);
    }

    @F6.a(name = "focusHighlightStyle")
    public final void setFocusHighlightStyle(g view, ReadableMap map) {
        l.g(view, "view");
        view.setFocusHighlightStyle$ppr_mobile_ps_mobile_rn_controller_focus_release(map == null ? null : new PSMFocusHighlightStyle(map));
    }

    @F6.a(name = "focusId")
    public final void setFocusId(g view, String id2) {
        l.g(view, "view");
        l.g(id2, "id");
        view.setFocusId$ppr_mobile_ps_mobile_rn_controller_focus_release(id2);
    }

    @F6.a(name = "ignoreIntersectingContainers")
    public final void setIgnoreIntersectingContainers(g view, boolean next) {
        l.g(view, "view");
        view.setIgnoreIntersectingContainers$ppr_mobile_ps_mobile_rn_controller_focus_release(next);
    }

    @F6.a(name = "lockFocus")
    public final void setLockFocus(g view, boolean lock) {
        l.g(view, "view");
        view.setLockFocus$ppr_mobile_ps_mobile_rn_controller_focus_release(lock);
    }

    @F6.a(name = "nextFocusDown")
    public final void setNextFocusDown(g view, String next) {
        l.g(view, "view");
        view.setNextFocusDown$ppr_mobile_ps_mobile_rn_controller_focus_release(next);
    }

    @F6.a(name = "nextFocusLeft")
    public final void setNextFocusLeft(g view, String next) {
        l.g(view, "view");
        view.setNextFocusLeft$ppr_mobile_ps_mobile_rn_controller_focus_release(next);
    }

    @F6.a(name = "nextFocusRight")
    public final void setNextFocusRight(g view, String next) {
        l.g(view, "view");
        view.setNextFocusRight$ppr_mobile_ps_mobile_rn_controller_focus_release(next);
    }

    @F6.a(name = "nextFocusUp")
    public final void setNextFocusUp(g view, String next) {
        l.g(view, "view");
        view.setNextFocusUp$ppr_mobile_ps_mobile_rn_controller_focus_release(next);
    }

    @F6.a(name = "onPressAcceptSound")
    public final void setOnPressAcceptSound(g view, String soundId) {
        l.g(view, "view");
        view.setOnPressAcceptSound$ppr_mobile_ps_mobile_rn_controller_focus_release(soundId);
    }

    @F6.a(name = "onPressCancelSound")
    public final void setOnPressCancelSound(g view, String soundId) {
        l.g(view, "view");
        view.setOnPressCancelSound$ppr_mobile_ps_mobile_rn_controller_focus_release(soundId);
    }

    @F6.a(name = "parentPath")
    public final void setParentPath(g view, String path) {
        l.g(view, "view");
        l.g(path, "path");
        view.setParentPath$ppr_mobile_ps_mobile_rn_controller_focus_release(path);
    }

    @F6.a(name = "scrollView")
    public final void setScrollView(g view, int tag) {
        l.g(view, "view");
        Context context = view.getContext();
        l.e(context, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext");
        try {
            UIManager uIManagerG = J0.g((ReactContext) context, 1);
            view.setScrollView$ppr_mobile_ps_mobile_rn_controller_focus_release(uIManagerG != null ? uIManagerG.resolveView(tag) : null);
        } catch (Exception e10) {
            if (this.loggingEnabled) {
                Log.d(PSMFocusManager.NAME, "Operating on nonexistent scrollView " + view + " : " + e10);
            }
        }
    }

    @Override // com.facebook.react.views.view.ReactViewManager, com.facebook.react.uimanager.ViewManager
    public com.facebook.react.views.view.g createViewInstance(D0 context) {
        l.g(context, "context");
        return new g(context);
    }
}
