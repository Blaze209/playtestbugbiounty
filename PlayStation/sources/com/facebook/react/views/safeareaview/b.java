package com.facebook.react.views.safeareaview;

import android.view.View;
import android.view.ViewGroup;
import androidx.core.graphics.d;
import androidx.core.view.C1382f0;
import androidx.core.view.H0;
import androidx.core.view.M;
import com.facebook.react.bridge.GuardedRunnable;
import com.facebook.react.bridge.WritableNativeMap;
import com.facebook.react.uimanager.C0;
import com.facebook.react.uimanager.C1950e0;
import com.facebook.react.uimanager.D0;
import com.facebook.react.uimanager.UIManagerModule;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: ReactSafeAreaView.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0014¢\u0006\u0004\b\u000b\u0010\fJ7\u0010\u0014\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u000fH\u0014¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R$\u0010!\u001a\u0004\u0018\u00010\u001a8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 ¨\u0006\""}, d2 = {"Lcom/facebook/react/views/safeareaview/b;", "Landroid/view/ViewGroup;", "Lcom/facebook/react/uimanager/D0;", "reactContext", "<init>", "(Lcom/facebook/react/uimanager/D0;)V", "Landroidx/core/graphics/d;", "insets", "Lqc/E;", "c", "(Landroidx/core/graphics/d;)V", "onAttachedToWindow", "()V", "", "p0", "", "p1", "p2", "p3", "p4", "onLayout", "(ZIIII)V", "q", "Lcom/facebook/react/uimanager/D0;", "getReactContext", "()Lcom/facebook/react/uimanager/D0;", "Lcom/facebook/react/uimanager/C0;", "u", "Lcom/facebook/react/uimanager/C0;", "getStateWrapper$ReactAndroid_release", "()Lcom/facebook/react/uimanager/C0;", "setStateWrapper$ReactAndroid_release", "(Lcom/facebook/react/uimanager/C0;)V", "stateWrapper", "ReactAndroid_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class b extends ViewGroup {

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final D0 reactContext;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private C0 stateWrapper;

    /* JADX INFO: compiled from: ReactSafeAreaView.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"com/facebook/react/views/safeareaview/b$a", "Lcom/facebook/react/bridge/GuardedRunnable;", "Lqc/E;", "runGuarded", "()V", "ReactAndroid_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a extends GuardedRunnable {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ d f25679u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(d dVar, D0 d10) {
            super(d10);
            this.f25679u = dVar;
        }

        @Override // com.facebook.react.bridge.GuardedRunnable
        public void runGuarded() {
            UIManagerModule uIManagerModule = (UIManagerModule) b.this.getReactContext().b().getNativeModule(UIManagerModule.class);
            if (uIManagerModule != null) {
                int id2 = b.this.getId();
                d dVar = this.f25679u;
                uIManagerModule.updateInsetsPadding(id2, dVar.f16212b, dVar.f16211a, dVar.f16214d, dVar.f16213c);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(D0 reactContext) {
        super(reactContext);
        l.g(reactContext, "reactContext");
        this.reactContext = reactContext;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final H0 b(b bVar, View view, H0 windowInsets) {
        l.g(view, "<unused var>");
        l.g(windowInsets, "windowInsets");
        d dVarF = windowInsets.f(H0.m.g() | H0.m.a());
        l.f(dVarF, "getInsets(...)");
        bVar.c(dVarF);
        return H0.f16315b;
    }

    private final void c(d insets) {
        C0 c10 = this.stateWrapper;
        if (c10 == null) {
            D0 d10 = this.reactContext;
            d10.runOnNativeModulesQueueThread(new a(insets, d10));
            return;
        }
        WritableNativeMap writableNativeMap = new WritableNativeMap();
        C1950e0 c1950e0 = C1950e0.f25333a;
        writableNativeMap.putDouble("left", c1950e0.d(insets.f16211a));
        writableNativeMap.putDouble("top", c1950e0.d(insets.f16212b));
        writableNativeMap.putDouble("bottom", c1950e0.d(insets.f16214d));
        writableNativeMap.putDouble("right", c1950e0.d(insets.f16213c));
        c10.updateState(writableNativeMap);
    }

    public final D0 getReactContext() {
        return this.reactContext;
    }

    /* JADX INFO: renamed from: getStateWrapper$ReactAndroid_release, reason: from getter */
    public final C0 getStateWrapper() {
        return this.stateWrapper;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        C1382f0.B0(this, new M() { // from class: com.facebook.react.views.safeareaview.a
            @Override // androidx.core.view.M
            public final H0 a(View view, H0 h10) {
                return b.b(this.f25675q, view, h10);
            }
        });
        requestApplyInsets();
    }

    public final void setStateWrapper$ReactAndroid_release(C0 c10) {
        this.stateWrapper = c10;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean p10, int p11, int p12, int p13, int p14) {
    }
}
