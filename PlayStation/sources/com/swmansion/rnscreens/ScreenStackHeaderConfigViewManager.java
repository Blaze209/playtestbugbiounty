package com.swmansion.rnscreens;

import android.util.Log;
import android.view.View;
import com.facebook.react.bridge.JSApplicationCausedNativeException;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.uimanager.C0;
import com.facebook.react.uimanager.C1979t0;
import com.facebook.react.uimanager.D0;
import com.facebook.react.uimanager.T0;
import com.facebook.react.uimanager.ViewGroupManager;
import com.playstation.ssowebview.SsoWebViewManager;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: ScreenStackHeaderConfigViewManager.kt */
/* JADX INFO: loaded from: classes2.dex */
@p271r6.a(name = ScreenStackHeaderConfigViewManager.REACT_CLASS)
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b#\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0016\b\u0007\u0018\u0000 i2\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0003:\u0001jB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\rH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J'\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ-\u0010#\u001a\u0004\u0018\u00010\"2\u0006\u0010\u001d\u001a\u00020\u00022\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010!\u001a\u0004\u0018\u00010 H\u0016¢\u0006\u0004\b#\u0010$J\u0019\u0010%\u001a\u00020\b2\b\b\u0001\u0010\u001d\u001a\u00020\u0002H\u0016¢\u0006\u0004\b%\u0010&J\u0017\u0010'\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u0002H\u0016¢\u0006\u0004\b'\u0010&J\u001f\u0010(\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b(\u0010)J\u0017\u0010*\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u0002H\u0016¢\u0006\u0004\b*\u0010+J\u001f\u0010,\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b,\u0010-J\u000f\u0010/\u001a\u00020.H\u0016¢\u0006\u0004\b/\u00100J\u0017\u00101\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u0002H\u0014¢\u0006\u0004\b1\u0010&J!\u00104\u001a\u00020\b2\u0006\u00102\u001a\u00020\u00022\b\u00103\u001a\u0004\u0018\u00010\u0006H\u0017¢\u0006\u0004\b4\u00105J!\u00107\u001a\u00020\b2\u0006\u00102\u001a\u00020\u00022\b\u00106\u001a\u0004\u0018\u00010\u0006H\u0017¢\u0006\u0004\b7\u00105J\u001f\u00109\u001a\u00020\b2\u0006\u00102\u001a\u00020\u00022\u0006\u00108\u001a\u00020\u0019H\u0017¢\u0006\u0004\b9\u0010)J!\u0010;\u001a\u00020\b2\u0006\u00102\u001a\u00020\u00022\b\u0010:\u001a\u0004\u0018\u00010\u0006H\u0017¢\u0006\u0004\b;\u00105J!\u0010=\u001a\u00020\b2\u0006\u00102\u001a\u00020\u00022\b\u0010<\u001a\u0004\u0018\u00010\u0019H\u0017¢\u0006\u0004\b=\u0010>J!\u0010@\u001a\u00020\b2\u0006\u00102\u001a\u00020\u00022\b\u0010?\u001a\u0004\u0018\u00010\u0019H\u0017¢\u0006\u0004\b@\u0010>J\u001f\u0010B\u001a\u00020\b2\u0006\u00102\u001a\u00020\u00022\u0006\u0010A\u001a\u00020.H\u0017¢\u0006\u0004\bB\u0010CJ\u001f\u0010E\u001a\u00020\b2\u0006\u00102\u001a\u00020\u00022\u0006\u0010D\u001a\u00020.H\u0017¢\u0006\u0004\bE\u0010CJ\u001f\u0010G\u001a\u00020\b2\u0006\u00102\u001a\u00020\u00022\u0006\u0010F\u001a\u00020.H\u0017¢\u0006\u0004\bG\u0010CJ!\u0010I\u001a\u00020\b2\u0006\u00102\u001a\u00020\u00022\b\u0010H\u001a\u0004\u0018\u00010\u0019H\u0017¢\u0006\u0004\bI\u0010>J\u001f\u0010K\u001a\u00020\b2\u0006\u00102\u001a\u00020\u00022\u0006\u0010J\u001a\u00020.H\u0017¢\u0006\u0004\bK\u0010CJ\u001f\u0010M\u001a\u00020\b2\u0006\u00102\u001a\u00020\u00022\u0006\u0010L\u001a\u00020.H\u0017¢\u0006\u0004\bM\u0010CJ\u001f\u0010O\u001a\u00020\b2\u0006\u00102\u001a\u00020\u00022\u0006\u0010N\u001a\u00020.H\u0017¢\u0006\u0004\bO\u0010CJ!\u0010Q\u001a\u00020\b2\u0006\u00102\u001a\u00020\u00022\b\u0010P\u001a\u0004\u0018\u00010\u0006H\u0017¢\u0006\u0004\bQ\u00105J\u001b\u0010S\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\"0RH\u0016¢\u0006\u0004\bS\u0010TJ\u0015\u0010V\u001a\b\u0012\u0004\u0012\u00020\u00020UH\u0014¢\u0006\u0004\bV\u0010WJ#\u0010Y\u001a\u00020\b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u00022\b\u0010X\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\bY\u00105J#\u0010Z\u001a\u00020\b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u00022\b\u0010X\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\bZ\u00105J!\u0010[\u001a\u00020\b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u00022\u0006\u0010X\u001a\u00020\u0019H\u0016¢\u0006\u0004\b[\u0010)J!\u0010\\\u001a\u00020\b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u00022\u0006\u0010X\u001a\u00020.H\u0016¢\u0006\u0004\b\\\u0010CJ!\u0010]\u001a\u00020\b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u00022\u0006\u0010X\u001a\u00020.H\u0016¢\u0006\u0004\b]\u0010CJ#\u0010^\u001a\u00020\b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u00022\b\u0010X\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b^\u00105J!\u0010_\u001a\u00020\b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u00022\u0006\u0010X\u001a\u00020\u0019H\u0016¢\u0006\u0004\b_\u0010)J#\u0010`\u001a\u00020\b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u00022\b\u0010X\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b`\u00105J#\u0010a\u001a\u00020\b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u00022\b\u0010X\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\ba\u0010>J!\u0010b\u001a\u00020\b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u00022\u0006\u0010X\u001a\u00020.H\u0016¢\u0006\u0004\bb\u0010CJ#\u0010c\u001a\u00020\b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u00022\b\u0010X\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\bc\u0010>J!\u0010d\u001a\u00020\b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u00022\u0006\u0010X\u001a\u00020.H\u0016¢\u0006\u0004\bd\u0010CJ#\u0010e\u001a\u00020\b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u00022\b\u0010X\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\be\u00105J#\u0010f\u001a\u00020\b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u00022\b\u0010X\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\bf\u00105R\u001a\u0010g\u001a\b\u0012\u0004\u0012\u00020\u00020U8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bg\u0010h¨\u0006k"}, d2 = {"Lcom/swmansion/rnscreens/ScreenStackHeaderConfigViewManager;", "Lcom/facebook/react/uimanager/ViewGroupManager;", "Lcom/swmansion/rnscreens/X;", "LN6/I;", "<init>", "()V", "", "propName", "Lqc/E;", "logNotAvailable", "(Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "Lcom/facebook/react/uimanager/D0;", "reactContext", "createViewInstance", "(Lcom/facebook/react/uimanager/D0;)Lcom/swmansion/rnscreens/X;", "Lcom/facebook/react/bridge/ReactApplicationContext;", "context", "Lcom/facebook/react/uimanager/T;", "createShadowNodeInstance", "(Lcom/facebook/react/bridge/ReactApplicationContext;)Lcom/facebook/react/uimanager/T;", "parent", "Landroid/view/View;", "child", "", "index", "addView", "(Lcom/swmansion/rnscreens/X;Landroid/view/View;I)V", "view", "Lcom/facebook/react/uimanager/t0;", "props", "Lcom/facebook/react/uimanager/C0;", "stateWrapper", "", "updateState", "(Lcom/swmansion/rnscreens/X;Lcom/facebook/react/uimanager/t0;Lcom/facebook/react/uimanager/C0;)Ljava/lang/Object;", "onDropViewInstance", "(Lcom/swmansion/rnscreens/X;)V", "removeAllViews", "removeViewAt", "(Lcom/swmansion/rnscreens/X;I)V", "getChildCount", "(Lcom/swmansion/rnscreens/X;)I", "getChildAt", "(Lcom/swmansion/rnscreens/X;I)Landroid/view/View;", "", "needsCustomLayoutForChildren", "()Z", "onAfterUpdateTransaction", "config", "title", "setTitle", "(Lcom/swmansion/rnscreens/X;Ljava/lang/String;)V", "titleFontFamily", "setTitleFontFamily", "titleFontSize", "setTitleFontSize", "titleFontWeight", "setTitleFontWeight", "titleColor", "setTitleColor", "(Lcom/swmansion/rnscreens/X;Ljava/lang/Integer;)V", "backgroundColor", "setBackgroundColor", "hideShadow", "setHideShadow", "(Lcom/swmansion/rnscreens/X;Z)V", "hideBackButton", "setHideBackButton", "topInsetEnabled", "setTopInsetEnabled", "color", "setColor", "hidden", "setHidden", "translucent", "setTranslucent", "backButtonInCustomView", "setBackButtonInCustomView", "direction", "setDirection", "", "getExportedCustomDirectEventTypeConstants", "()Ljava/util/Map;", "Lcom/facebook/react/uimanager/T0;", "getDelegate", "()Lcom/facebook/react/uimanager/T0;", "value", "setBackTitle", "setBackTitleFontFamily", "setBackTitleFontSize", "setBackTitleVisible", "setLargeTitle", "setLargeTitleFontFamily", "setLargeTitleFontSize", "setLargeTitleFontWeight", "setLargeTitleBackgroundColor", "setLargeTitleHideShadow", "setLargeTitleColor", "setDisableBackButtonMenu", "setBackButtonDisplayMode", "setBlurEffect", "delegate", "Lcom/facebook/react/uimanager/T0;", "Companion", "a", "react-native-screens_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ScreenStackHeaderConfigViewManager extends ViewGroupManager<X> implements N6.I<X> {
    public static final String REACT_CLASS = "RNSScreenStackHeaderConfig";
    private final T0<X> delegate = new N6.H(this);

    private final void logNotAvailable(String propName) {
        Log.w("[RNScreens]", propName + " prop is not available on Android");
    }

    @Override // com.facebook.react.uimanager.ViewManager
    protected T0<X> getDelegate() {
        return this.delegate;
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        return p277rc.I.j(p262qc.t.a("topAttached", p277rc.I.j(p262qc.t.a(SsoWebViewManager.WEB_VIEW_EVENT_REGISTRATION_NAME, "onAttached"))), p262qc.t.a("topDetached", p277rc.I.j(p262qc.t.a(SsoWebViewManager.WEB_VIEW_EVENT_REGISTRATION_NAME, "onDetached"))));
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, com.facebook.react.uimanager.N
    public boolean needsCustomLayoutForChildren() {
        return true;
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public com.facebook.react.uimanager.T createShadowNodeInstance(ReactApplicationContext context) {
        kotlin.jvm.internal.l.g(context, "context");
        return new Y(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.ViewManager
    public X createViewInstance(D0 reactContext) {
        kotlin.jvm.internal.l.g(reactContext, "reactContext");
        return new X(reactContext);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void onAfterUpdateTransaction(X parent) {
        kotlin.jvm.internal.l.g(parent, "parent");
        super.onAfterUpdateTransaction(parent);
        parent.l();
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public void onDropViewInstance(X view) {
        kotlin.jvm.internal.l.g(view, "view");
        view.f();
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, com.facebook.react.uimanager.M
    public void removeAllViews(X parent) {
        kotlin.jvm.internal.l.g(parent, "parent");
        parent.m();
    }

    @Override // N6.I
    public void setBackButtonDisplayMode(X view, String value) {
        logNotAvailable("backButtonDisplayMode");
    }

    @Override // N6.I
    @F6.a(name = "backButtonInCustomView")
    public void setBackButtonInCustomView(X config, boolean backButtonInCustomView) {
        kotlin.jvm.internal.l.g(config, "config");
        config.setBackButtonInCustomView(backButtonInCustomView);
    }

    @Override // N6.I
    public void setBackTitle(X view, String value) {
        logNotAvailable("backTitle");
    }

    @Override // N6.I
    public void setBackTitleFontFamily(X view, String value) {
        logNotAvailable("backTitleFontFamily");
    }

    @Override // N6.I
    public void setBackTitleFontSize(X view, int value) {
        logNotAvailable("backTitleFontSize");
    }

    @Override // N6.I
    public void setBackTitleVisible(X view, boolean value) {
        logNotAvailable("backTitleVisible");
    }

    @Override // N6.I
    @F6.a(customType = "Color", name = "backgroundColor")
    public void setBackgroundColor(X config, Integer backgroundColor) {
        kotlin.jvm.internal.l.g(config, "config");
        config.setBackgroundColor(backgroundColor);
    }

    @Override // N6.I
    public void setBlurEffect(X view, String value) {
        logNotAvailable("blurEffect");
    }

    @Override // N6.I
    @F6.a(customType = "Color", name = "color")
    public void setColor(X config, Integer color) {
        kotlin.jvm.internal.l.g(config, "config");
        config.setTintColor(color != null ? color.intValue() : 0);
    }

    @Override // N6.I
    @F6.a(name = "direction")
    public void setDirection(X config, String direction) {
        kotlin.jvm.internal.l.g(config, "config");
        config.setDirection(direction);
    }

    @Override // N6.I
    public void setDisableBackButtonMenu(X view, boolean value) {
        logNotAvailable("disableBackButtonMenu");
    }

    @Override // N6.I
    @F6.a(name = "hidden")
    public void setHidden(X config, boolean hidden) {
        kotlin.jvm.internal.l.g(config, "config");
        config.setHidden(hidden);
    }

    @Override // N6.I
    @F6.a(name = "hideBackButton")
    public void setHideBackButton(X config, boolean hideBackButton) {
        kotlin.jvm.internal.l.g(config, "config");
        config.setHideBackButton(hideBackButton);
    }

    @Override // N6.I
    @F6.a(name = "hideShadow")
    public void setHideShadow(X config, boolean hideShadow) {
        kotlin.jvm.internal.l.g(config, "config");
        config.setHideShadow(hideShadow);
    }

    @Override // N6.I
    public void setLargeTitle(X view, boolean value) {
        logNotAvailable("largeTitle");
    }

    @Override // N6.I
    public void setLargeTitleBackgroundColor(X view, Integer value) {
        logNotAvailable("largeTitleBackgroundColor");
    }

    @Override // N6.I
    public void setLargeTitleColor(X view, Integer value) {
        logNotAvailable("largeTitleColor");
    }

    @Override // N6.I
    public void setLargeTitleFontFamily(X view, String value) {
        logNotAvailable("largeTitleFontFamily");
    }

    @Override // N6.I
    public void setLargeTitleFontSize(X view, int value) {
        logNotAvailable("largeTitleFontSize");
    }

    @Override // N6.I
    public void setLargeTitleFontWeight(X view, String value) {
        logNotAvailable("largeTitleFontWeight");
    }

    @Override // N6.I
    public void setLargeTitleHideShadow(X view, boolean value) {
        logNotAvailable("largeTitleHideShadow");
    }

    @Override // N6.I
    @F6.a(name = "title")
    public void setTitle(X config, String title) {
        kotlin.jvm.internal.l.g(config, "config");
        config.setTitle(title);
    }

    @Override // N6.I
    @F6.a(customType = "Color", name = "titleColor")
    public void setTitleColor(X config, Integer titleColor) {
        kotlin.jvm.internal.l.g(config, "config");
        if (titleColor != null) {
            config.setTitleColor(titleColor.intValue());
        }
    }

    @Override // N6.I
    @F6.a(name = "titleFontFamily")
    public void setTitleFontFamily(X config, String titleFontFamily) {
        kotlin.jvm.internal.l.g(config, "config");
        config.setTitleFontFamily(titleFontFamily);
    }

    @Override // N6.I
    @F6.a(name = "titleFontSize")
    public void setTitleFontSize(X config, int titleFontSize) {
        kotlin.jvm.internal.l.g(config, "config");
        config.setTitleFontSize(titleFontSize);
    }

    @Override // N6.I
    @F6.a(name = "titleFontWeight")
    public void setTitleFontWeight(X config, String titleFontWeight) {
        kotlin.jvm.internal.l.g(config, "config");
        config.setTitleFontWeight(titleFontWeight);
    }

    @Override // N6.I
    @F6.a(name = "topInsetEnabled")
    public void setTopInsetEnabled(X config, boolean topInsetEnabled) {
        kotlin.jvm.internal.l.g(config, "config");
        config.setTopInsetEnabled(topInsetEnabled);
    }

    @Override // N6.I
    @F6.a(name = "translucent")
    public void setTranslucent(X config, boolean translucent) {
        kotlin.jvm.internal.l.g(config, "config");
        config.setTranslucent(translucent);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Object updateState(X view, C1979t0 props, C0 stateWrapper) {
        kotlin.jvm.internal.l.g(view, "view");
        return super.updateState(view, props, stateWrapper);
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public void addView(X parent, View child, int index) {
        kotlin.jvm.internal.l.g(parent, "parent");
        kotlin.jvm.internal.l.g(child, "child");
        if (child instanceof Z) {
            parent.d((Z) child, index);
            return;
        }
        throw new JSApplicationCausedNativeException("Config children should be of type RNSScreenStackHeaderSubview");
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public View getChildAt(X parent, int index) {
        kotlin.jvm.internal.l.g(parent, "parent");
        return parent.g(index);
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public int getChildCount(X parent) {
        kotlin.jvm.internal.l.g(parent, "parent");
        return parent.getConfigSubviewsCount();
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public void removeViewAt(X parent, int index) {
        kotlin.jvm.internal.l.g(parent, "parent");
        parent.n(index);
    }
}
