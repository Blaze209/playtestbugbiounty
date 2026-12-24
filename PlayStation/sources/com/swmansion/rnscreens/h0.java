package com.swmansion.rnscreens;

import android.view.View;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.uimanager.C1942a0;
import com.facebook.react.uimanager.C1944b0;
import com.facebook.react.uimanager.H0;
import com.facebook.react.uimanager.UIManagerModule;
import kotlin.Metadata;

/* JADX INFO: compiled from: ScreensShadowNode.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/swmansion/rnscreens/h0;", "Lcom/facebook/react/uimanager/T;", "Lcom/facebook/react/bridge/ReactContext;", "context", "<init>", "(Lcom/facebook/react/bridge/ReactContext;)V", "Lcom/facebook/react/uimanager/b0;", "nativeViewHierarchyOptimizer", "Lqc/E;", "onBeforeLayout", "(Lcom/facebook/react/uimanager/b0;)V", "a", "Lcom/facebook/react/bridge/ReactContext;", "react-native-screens_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class h0 extends com.facebook.react.uimanager.T {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private ReactContext context;

    public h0(ReactContext context) {
        kotlin.jvm.internal.l.g(context, "context");
        this.context = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(h0 h0Var, C1942a0 c1942a0) {
        if (c1942a0 == null) {
            return;
        }
        View viewResolveView = c1942a0.resolveView(h0Var.getReactTag());
        if (viewResolveView instanceof C2103v) {
            ((C2103v) viewResolveView).u();
        }
    }

    @Override // com.facebook.react.uimanager.C1977s0, com.facebook.react.uimanager.InterfaceC1975r0
    public void onBeforeLayout(C1944b0 nativeViewHierarchyOptimizer) {
        kotlin.jvm.internal.l.g(nativeViewHierarchyOptimizer, "nativeViewHierarchyOptimizer");
        super.onBeforeLayout(nativeViewHierarchyOptimizer);
        UIManagerModule uIManagerModule = (UIManagerModule) this.context.getNativeModule(UIManagerModule.class);
        if (uIManagerModule != null) {
            uIManagerModule.addUIBlock(new H0() { // from class: com.swmansion.rnscreens.g0
                @Override // com.facebook.react.uimanager.H0
                public final void a(C1942a0 c1942a0) {
                    h0.c(this.f30334a, c1942a0);
                }
            });
        }
    }
}
