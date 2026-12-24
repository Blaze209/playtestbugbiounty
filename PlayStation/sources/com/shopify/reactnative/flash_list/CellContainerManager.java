package com.shopify.reactnative.flash_list;

import N6.C0932k;
import N6.InterfaceC0934l;
import android.view.View;
import com.facebook.react.uimanager.D0;
import com.facebook.react.uimanager.T0;
import com.facebook.react.uimanager.ViewGroupManager;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: CellContainerManager.kt */
/* JADX INFO: loaded from: classes2.dex */
@p271r6.a(name = AutoLayoutViewManager.REACT_CLASS)
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00192\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0003:\u0001\u001aB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\tH\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\fH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0011H\u0017¢\u0006\u0004\b\u0014\u0010\u0015R \u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00000\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001b"}, d2 = {"Lcom/shopify/reactnative/flash_list/CellContainerManager;", "Lcom/facebook/react/uimanager/ViewGroupManager;", "Lcom/shopify/reactnative/flash_list/e;", "LN6/l;", "<init>", "()V", "", "getName", "()Ljava/lang/String;", "Lcom/facebook/react/uimanager/T0;", "getDelegate", "()Lcom/facebook/react/uimanager/T0;", "Lcom/facebook/react/uimanager/D0;", "context", "createViewInstance", "(Lcom/facebook/react/uimanager/D0;)Lcom/shopify/reactnative/flash_list/e;", "view", "", "index", "Lqc/E;", "setIndex", "(Lcom/shopify/reactnative/flash_list/e;I)V", "LN6/k;", "mDelegate", "LN6/k;", "Companion", "a", "shopify_flash-list_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CellContainerManager extends ViewGroupManager<e> implements InterfaceC0934l<e> {
    public static final String REACT_CLASS = "CellContainer";
    private final C0932k<e, CellContainerManager> mDelegate = new C0932k<>(this);

    @Override // com.facebook.react.uimanager.ViewManager
    protected T0<e> getDelegate() {
        return this.mDelegate;
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, com.facebook.react.uimanager.M
    public /* bridge */ /* synthetic */ void removeAllViews(View view) {
        super.removeAllViews(view);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.ViewManager
    public e createViewInstance(D0 context) {
        l.g(context, "context");
        return new e(context);
    }

    @Override // N6.InterfaceC0934l
    @F6.a(name = "index")
    public void setIndex(e view, int index) {
        l.g(view, "view");
        view.setIndex(index);
    }
}
