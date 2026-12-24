package com.swmansion.rnscreens.gamma.tabs;

import com.facebook.react.bridge.ReactContext;
import kotlin.Metadata;

/* JADX INFO: compiled from: TabsHostEventEmitter.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/swmansion/rnscreens/gamma/tabs/r;", "LXb/a;", "Lcom/facebook/react/bridge/ReactContext;", "reactContext", "", "viewTag", "<init>", "(Lcom/facebook/react/bridge/ReactContext;I)V", "", "tabKey", "Lqc/E;", "d", "(Ljava/lang/String;)V", "react-native-screens_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class r extends Xb.a {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(ReactContext reactContext, int i10) {
        super(reactContext, i10);
        kotlin.jvm.internal.l.g(reactContext, "reactContext");
    }

    public final void d(String tabKey) {
        kotlin.jvm.internal.l.g(tabKey, "tabKey");
        getReactEventDispatcher().c(new Zb.e(b(), getViewTag(), tabKey));
    }
}
