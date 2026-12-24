package com.swmansion.rnscreens;

import android.util.Log;
import android.view.View;
import com.facebook.react.uimanager.D0;
import com.facebook.react.uimanager.T0;
import com.facebook.react.uimanager.ViewGroupManager;
import com.playstation.ssowebview.SsoWebViewManager;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: SearchBarManager.kt */
/* JADX INFO: loaded from: classes2.dex */
@p271r6.a(name = SearchBarManager.REACT_CLASS)
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0017\b\u0007\u0018\u0000 D2\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0003:\u0001EB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\u000bH\u0014¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0010H\u0014¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u00022\b\u0010\u0017\u001a\u0004\u0018\u00010\u0006H\u0017¢\u0006\u0004\b\u0018\u0010\u0019J!\u0010\u001c\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u00022\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ!\u0010 \u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u00022\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0017¢\u0006\u0004\b \u0010!J\u001f\u0010#\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010\"\u001a\u00020\u001aH\u0017¢\u0006\u0004\b#\u0010$J!\u0010&\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u00022\b\u0010%\u001a\u0004\u0018\u00010\u0006H\u0017¢\u0006\u0004\b&\u0010\u0019J!\u0010(\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u00022\b\u0010'\u001a\u0004\u0018\u00010\u0006H\u0017¢\u0006\u0004\b(\u0010\u0019J!\u0010)\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u00022\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0017¢\u0006\u0004\b)\u0010!J!\u0010*\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u00022\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0017¢\u0006\u0004\b*\u0010!J!\u0010+\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u00022\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0017¢\u0006\u0004\b+\u0010!J\u001f\u0010-\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010,\u001a\u00020\u001aH\u0017¢\u0006\u0004\b-\u0010$J\u001b\u00100\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020/0.H\u0016¢\u0006\u0004\b0\u00101J\u0019\u00102\u001a\u00020\b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b2\u0010\u0016J\u0019\u00103\u001a\u00020\b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b3\u0010\u0016J\u0019\u00104\u001a\u00020\b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b4\u0010\u0016J!\u00106\u001a\u00020\b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00022\u0006\u00105\u001a\u00020\u001aH\u0016¢\u0006\u0004\b6\u0010$J#\u00108\u001a\u00020\b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00022\b\u00107\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b8\u0010\u0019J\u0019\u00109\u001a\u00020\b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b9\u0010\u0016J!\u0010:\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u00022\b\u0010'\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b:\u0010\u0019J\u001f\u0010<\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010;\u001a\u00020\u001aH\u0016¢\u0006\u0004\b<\u0010$J!\u0010=\u001a\u00020\b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00022\u0006\u0010;\u001a\u00020\u001aH\u0016¢\u0006\u0004\b=\u0010$J!\u0010>\u001a\u00020\b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00022\u0006\u0010;\u001a\u00020\u001aH\u0016¢\u0006\u0004\b>\u0010$J!\u0010?\u001a\u00020\b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00022\u0006\u0010;\u001a\u00020\u001aH\u0016¢\u0006\u0004\b?\u0010$J#\u0010@\u001a\u00020\b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00022\b\u0010;\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b@\u0010\u0019J#\u0010A\u001a\u00020\b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00022\b\u0010;\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\bA\u0010!R\u001a\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010C¨\u0006F"}, d2 = {"Lcom/swmansion/rnscreens/SearchBarManager;", "Lcom/facebook/react/uimanager/ViewGroupManager;", "Lcom/swmansion/rnscreens/m0;", "LN6/N;", "<init>", "()V", "", "propName", "Lqc/E;", "logNotAvailable", "(Ljava/lang/String;)V", "Lcom/facebook/react/uimanager/T0;", "getDelegate", "()Lcom/facebook/react/uimanager/T0;", "getName", "()Ljava/lang/String;", "Lcom/facebook/react/uimanager/D0;", "context", "createViewInstance", "(Lcom/facebook/react/uimanager/D0;)Lcom/swmansion/rnscreens/m0;", "view", "onAfterUpdateTransaction", "(Lcom/swmansion/rnscreens/m0;)V", "autoCapitalize", "setAutoCapitalize", "(Lcom/swmansion/rnscreens/m0;Ljava/lang/String;)V", "", "autoFocus", "setAutoFocus", "(Lcom/swmansion/rnscreens/m0;Ljava/lang/Boolean;)V", "", "color", "setBarTintColor", "(Lcom/swmansion/rnscreens/m0;Ljava/lang/Integer;)V", "disableBackButtonOverride", "setDisableBackButtonOverride", "(Lcom/swmansion/rnscreens/m0;Z)V", "inputType", "setInputType", "placeholder", "setPlaceholder", "setTextColor", "setHeaderIconColor", "setHintTextColor", "shouldShowHintSearchIcon", "setShouldShowHintSearchIcon", "", "", "getExportedCustomDirectEventTypeConstants", "()Ljava/util/Map;", "blur", "focus", "clearText", "flag", "toggleCancelButton", "text", "setText", "cancelSearch", "setPlacement", "value", "setAllowToolbarIntegration", "setHideWhenScrolling", "setObscureBackground", "setHideNavigationBar", "setCancelButtonText", "setTintColor", "delegate", "Lcom/facebook/react/uimanager/T0;", "Companion", "a", "react-native-screens_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SearchBarManager extends ViewGroupManager<m0> implements N6.N<m0> {
    public static final String REACT_CLASS = "RNSSearchBar";
    private final T0<m0> delegate = new N6.M(this);

    private final void logNotAvailable(String propName) {
        Log.w("[RNScreens]", propName + " prop is not available on Android");
    }

    @Override // com.facebook.react.uimanager.ViewManager
    protected T0<m0> getDelegate() {
        return this.delegate;
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        return p277rc.I.j(p262qc.t.a("topSearchBlur", p277rc.I.j(p262qc.t.a(SsoWebViewManager.WEB_VIEW_EVENT_REGISTRATION_NAME, "onSearchBlur"))), p262qc.t.a("topChangeText", p277rc.I.j(p262qc.t.a(SsoWebViewManager.WEB_VIEW_EVENT_REGISTRATION_NAME, "onChangeText"))), p262qc.t.a("topClose", p277rc.I.j(p262qc.t.a(SsoWebViewManager.WEB_VIEW_EVENT_REGISTRATION_NAME, "onClose"))), p262qc.t.a("topSearchFocus", p277rc.I.j(p262qc.t.a(SsoWebViewManager.WEB_VIEW_EVENT_REGISTRATION_NAME, "onSearchFocus"))), p262qc.t.a("topOpen", p277rc.I.j(p262qc.t.a(SsoWebViewManager.WEB_VIEW_EVENT_REGISTRATION_NAME, "onOpen"))), p262qc.t.a("topSearchButtonPress", p277rc.I.j(p262qc.t.a(SsoWebViewManager.WEB_VIEW_EVENT_REGISTRATION_NAME, "onSearchButtonPress"))));
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, com.facebook.react.uimanager.M
    public /* bridge */ /* synthetic */ void removeAllViews(View view) {
        super.removeAllViews(view);
    }

    @F6.a(name = "autoFocus")
    public final void setAutoFocus(m0 view, Boolean autoFocus) {
        kotlin.jvm.internal.l.g(view, "view");
        view.setAutoFocus(autoFocus != null ? autoFocus.booleanValue() : false);
    }

    @Override // N6.N
    public void blur(m0 view) {
        if (view != null) {
            view.n();
        }
    }

    @Override // N6.N
    public void cancelSearch(m0 view) {
        if (view != null) {
            view.t();
        }
    }

    @Override // N6.N
    public void clearText(m0 view) {
        if (view != null) {
            view.o();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.ViewManager
    public m0 createViewInstance(D0 context) {
        kotlin.jvm.internal.l.g(context, "context");
        return new m0(context);
    }

    @Override // N6.N
    public void focus(m0 view) {
        if (view != null) {
            view.t();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void onAfterUpdateTransaction(m0 view) {
        kotlin.jvm.internal.l.g(view, "view");
        super.onAfterUpdateTransaction(view);
        view.A();
    }

    @Override // N6.N
    public void setAllowToolbarIntegration(m0 view, boolean value) {
        kotlin.jvm.internal.l.g(view, "view");
        logNotAvailable("allowToolbarIntegration");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0036, code lost:
    
        if (r3.equals("none") != false) goto L21;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // N6.N
    @F6.a(name = "autoCapitalize")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setAutoCapitalize(com.swmansion.rnscreens.m0 r2, java.lang.String r3) {
        /*
            r1 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.l.g(r2, r0)
            if (r3 == 0) goto L41
            int r0 = r3.hashCode()
            switch(r0) {
                case 3387192: goto L30;
                case 113318569: goto L25;
                case 490141296: goto L1a;
                case 1245424234: goto Lf;
                default: goto Le;
            }
        Le:
            goto L39
        Lf:
            java.lang.String r0 = "characters"
            boolean r3 = r3.equals(r0)
            if (r3 == 0) goto L39
            com.swmansion.rnscreens.m0$a r3 = com.swmansion.rnscreens.m0.a.CHARACTERS
            goto L43
        L1a:
            java.lang.String r0 = "sentences"
            boolean r3 = r3.equals(r0)
            if (r3 == 0) goto L39
            com.swmansion.rnscreens.m0$a r3 = com.swmansion.rnscreens.m0.a.SENTENCES
            goto L43
        L25:
            java.lang.String r0 = "words"
            boolean r3 = r3.equals(r0)
            if (r3 == 0) goto L39
            com.swmansion.rnscreens.m0$a r3 = com.swmansion.rnscreens.m0.a.WORDS
            goto L43
        L30:
            java.lang.String r0 = "none"
            boolean r3 = r3.equals(r0)
            if (r3 == 0) goto L39
            goto L41
        L39:
            com.facebook.react.bridge.JSApplicationIllegalArgumentException r2 = new com.facebook.react.bridge.JSApplicationIllegalArgumentException
            java.lang.String r3 = "Forbidden auto capitalize value passed"
            r2.<init>(r3)
            throw r2
        L41:
            com.swmansion.rnscreens.m0$a r3 = com.swmansion.rnscreens.m0.a.NONE
        L43:
            r2.setAutoCapitalize(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.swmansion.rnscreens.SearchBarManager.setAutoCapitalize(com.swmansion.rnscreens.m0, java.lang.String):void");
    }

    @Override // N6.N
    @F6.a(customType = "Color", name = "barTintColor")
    public void setBarTintColor(m0 view, Integer color) {
        kotlin.jvm.internal.l.g(view, "view");
        view.setTintColor(color);
    }

    @Override // N6.N
    public void setCancelButtonText(m0 view, String value) {
        logNotAvailable("cancelButtonText");
    }

    @Override // N6.N
    @F6.a(name = "disableBackButtonOverride")
    public void setDisableBackButtonOverride(m0 view, boolean disableBackButtonOverride) {
        kotlin.jvm.internal.l.g(view, "view");
        view.setShouldOverrideBackButton(!disableBackButtonOverride);
    }

    @Override // N6.N
    @F6.a(customType = "Color", name = "headerIconColor")
    public void setHeaderIconColor(m0 view, Integer color) {
        kotlin.jvm.internal.l.g(view, "view");
        view.setHeaderIconColor(color);
    }

    @Override // N6.N
    public void setHideNavigationBar(m0 view, boolean value) {
        logNotAvailable("hideNavigationBar");
    }

    @Override // N6.N
    public void setHideWhenScrolling(m0 view, boolean value) {
        logNotAvailable("hideWhenScrolling");
    }

    @Override // N6.N
    @F6.a(customType = "Color", name = "hintTextColor")
    public void setHintTextColor(m0 view, Integer color) {
        kotlin.jvm.internal.l.g(view, "view");
        view.setHintTextColor(color);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002b, code lost:
    
        if (r3.equals("text") != false) goto L21;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // N6.N
    @F6.a(name = "inputType")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setInputType(com.swmansion.rnscreens.m0 r2, java.lang.String r3) {
        /*
            r1 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.l.g(r2, r0)
            if (r3 == 0) goto L41
            int r0 = r3.hashCode()
            switch(r0) {
                case -1034364087: goto L2e;
                case 3556653: goto L25;
                case 96619420: goto L1a;
                case 106642798: goto Lf;
                default: goto Le;
            }
        Le:
            goto L39
        Lf:
            java.lang.String r0 = "phone"
            boolean r3 = r3.equals(r0)
            if (r3 == 0) goto L39
            com.swmansion.rnscreens.m0$b r3 = com.swmansion.rnscreens.m0.b.f30457u
            goto L43
        L1a:
            java.lang.String r0 = "email"
            boolean r3 = r3.equals(r0)
            if (r3 == 0) goto L39
            com.swmansion.rnscreens.m0$b r3 = com.swmansion.rnscreens.m0.b.f30459w
            goto L43
        L25:
            java.lang.String r0 = "text"
            boolean r3 = r3.equals(r0)
            if (r3 == 0) goto L39
            goto L41
        L2e:
            java.lang.String r0 = "number"
            boolean r3 = r3.equals(r0)
            if (r3 == 0) goto L39
            com.swmansion.rnscreens.m0$b r3 = com.swmansion.rnscreens.m0.b.f30458v
            goto L43
        L39:
            com.facebook.react.bridge.JSApplicationIllegalArgumentException r2 = new com.facebook.react.bridge.JSApplicationIllegalArgumentException
            java.lang.String r3 = "Forbidden input type value"
            r2.<init>(r3)
            throw r2
        L41:
            com.swmansion.rnscreens.m0$b r3 = com.swmansion.rnscreens.m0.b.f30456q
        L43:
            r2.setInputType(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.swmansion.rnscreens.SearchBarManager.setInputType(com.swmansion.rnscreens.m0, java.lang.String):void");
    }

    @Override // N6.N
    public void setObscureBackground(m0 view, boolean value) {
        logNotAvailable("hideNavigationBar");
    }

    @Override // N6.N
    @F6.a(name = "placeholder")
    public void setPlaceholder(m0 view, String placeholder) {
        kotlin.jvm.internal.l.g(view, "view");
        if (placeholder != null) {
            view.setPlaceholder(placeholder);
        }
    }

    @Override // N6.N
    public void setPlacement(m0 view, String placeholder) {
        kotlin.jvm.internal.l.g(view, "view");
        logNotAvailable("setPlacement");
    }

    @Override // N6.N
    @F6.a(name = "shouldShowHintSearchIcon")
    public void setShouldShowHintSearchIcon(m0 view, boolean shouldShowHintSearchIcon) {
        kotlin.jvm.internal.l.g(view, "view");
        view.setShouldShowHintSearchIcon(shouldShowHintSearchIcon);
    }

    @Override // N6.N
    public void setText(m0 view, String text) {
        if (view != null) {
            view.v(text);
        }
    }

    @Override // N6.N
    @F6.a(customType = "Color", name = "textColor")
    public void setTextColor(m0 view, Integer color) {
        kotlin.jvm.internal.l.g(view, "view");
        view.setTextColor(color);
    }

    @Override // N6.N
    public void setTintColor(m0 view, Integer value) {
        logNotAvailable("tintColor");
    }

    @Override // N6.N
    public void toggleCancelButton(m0 view, boolean flag) {
        if (view != null) {
            view.y(flag);
        }
    }
}
