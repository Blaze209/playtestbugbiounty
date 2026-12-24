package com.facebook.react.defaults;

import android.app.Application;
import com.facebook.react.EnumC1928h;
import com.facebook.react.M;
import com.facebook.react.U;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.bridge.UIManagerProvider;
import com.facebook.react.fabric.ComponentFactory;
import com.facebook.react.fabric.FabricUIManagerProviderImpl;
import com.facebook.react.fabric.ReactNativeConfig;
import com.facebook.react.uimanager.ViewManager;
import com.facebook.react.uimanager.Y0;
import com.facebook.react.uimanager.Z0;
import java.util.Collection;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: DefaultReactNativeHost.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\b&\u0018\u00002\u00020\u0001B\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0011\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u0011\u0010\n\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u0011\u0010\r\u001a\u0004\u0018\u00010\fH\u0014¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u000f8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0015\u001a\u0004\u0018\u00010\u000f8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Lcom/facebook/react/defaults/c;", "Lcom/facebook/react/M;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "Lcom/facebook/react/U$a;", "q", "()Lcom/facebook/react/U$a;", "Lcom/facebook/react/bridge/UIManagerProvider;", "u", "()Lcom/facebook/react/bridge/UIManagerProvider;", "Lcom/facebook/react/h;", "i", "()Lcom/facebook/react/h;", "", "A", "()Z", "isNewArchEnabled", "z", "()Ljava/lang/Boolean;", "isHermesEnabled", "ReactAndroid_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class c extends M {

    /* JADX INFO: compiled from: DefaultReactNativeHost.kt */
    @Metadata(d1 = {"\u0000-\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u001f\n\u0002\u0010\u001e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001Jw\u0010\b\u001ab\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u0005\u00128\u00126\u0012&\u0012$\u0012\u0014\u0012\u0012\u0012\u0002\b\u0003 \u0006*\b\u0012\u0002\b\u0003\u0018\u00010\u00070\u0007 \u0006*\b\u0012\u0002\b\u0003\u0018\u00010\u00070\u0007 \u0006*\b\u0012\u0002\b\u0003\u0018\u00010\u00070\u0007\u0018\u0001 \u0006*\u000f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u0004¨\u0006\u00010\u0004¨\u0006\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\tJ3\u0010\f\u001a&\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00020\u0002 \u0006*\u0012\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00020\u0002\u0018\u00010\u000b0\nH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"com/facebook/react/defaults/c$a", "Lcom/facebook/react/uimanager/Z0;", "", "viewManagerName", "Lcom/facebook/react/uimanager/ViewManager;", "Landroid/view/View;", "kotlin.jvm.PlatformType", "Lcom/facebook/react/uimanager/r0;", "b", "(Ljava/lang/String;)Lcom/facebook/react/uimanager/ViewManager;", "", "", "a", "()Ljava/util/Collection;", "ReactAndroid_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a implements Z0 {
        a() {
        }

        @Override // com.facebook.react.uimanager.Z0
        public Collection<String> a() {
            return c.this.p().I();
        }

        @Override // com.facebook.react.uimanager.Z0
        public ViewManager b(String viewManagerName) {
            l.g(viewManagerName, "viewManagerName");
            return c.this.p().z(viewManagerName);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    protected c(Application application) {
        super(application);
        l.g(application, "application");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final UIManager y(c cVar, ReactApplicationContext reactApplicationContext) {
        l.g(reactApplicationContext, "reactApplicationContext");
        ComponentFactory componentFactory = new ComponentFactory();
        DefaultComponentsRegistry.register(componentFactory);
        return new FabricUIManagerProviderImpl(componentFactory, ReactNativeConfig.DEFAULT_CONFIG, cVar.m() ? new Y0(cVar.new a()) : new Y0(cVar.p().H(reactApplicationContext))).createUIManager(reactApplicationContext);
    }

    protected abstract boolean A();

    @Override // com.facebook.react.M
    protected EnumC1928h i() {
        Boolean boolZ = z();
        if (l.c(boolZ, Boolean.TRUE)) {
            return EnumC1928h.HERMES;
        }
        if (l.c(boolZ, Boolean.FALSE)) {
            return EnumC1928h.JSC;
        }
        if (boolZ == null) {
            return null;
        }
        throw new p262qc.l();
    }

    @Override // com.facebook.react.M
    protected U.a q() {
        if (A()) {
            return new DefaultTurboModuleManagerDelegate.a();
        }
        return null;
    }

    @Override // com.facebook.react.M
    protected UIManagerProvider u() {
        if (A()) {
            return new UIManagerProvider() { // from class: com.facebook.react.defaults.b
                @Override // com.facebook.react.bridge.UIManagerProvider
                public final UIManager createUIManager(ReactApplicationContext reactApplicationContext) {
                    return c.y(this.f24527a, reactApplicationContext);
                }
            };
        }
        return null;
    }

    protected abstract Boolean z();
}
