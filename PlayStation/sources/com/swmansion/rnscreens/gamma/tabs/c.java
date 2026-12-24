package com.swmansion.rnscreens.gamma.tabs;

import com.facebook.react.bridge.ReactContext;
import kotlin.Metadata;

/* JADX INFO: compiled from: TabScreenEventEmitter.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000 \r2\u00020\u0001:\u0001\u000eB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\nJ\r\u0010\f\u001a\u00020\b¢\u0006\u0004\b\f\u0010\nJ\r\u0010\r\u001a\u00020\b¢\u0006\u0004\b\r\u0010\n¨\u0006\u000f"}, d2 = {"Lcom/swmansion/rnscreens/gamma/tabs/c;", "LXb/a;", "Lcom/facebook/react/bridge/ReactContext;", "reactContext", "", "viewTag", "<init>", "(Lcom/facebook/react/bridge/ReactContext;I)V", "Lqc/E;", "f", "()V", "d", "g", "e", "a", "react-native-screens_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class c extends Xb.a {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(ReactContext reactContext, int i10) {
        super(reactContext, i10);
        kotlin.jvm.internal.l.g(reactContext, "reactContext");
    }

    public final void d() {
        d.b(getViewTag(), "onDidAppear");
        getReactEventDispatcher().c(new Zb.a(b(), getViewTag()));
    }

    public final void e() {
        d.b(getViewTag(), "onDidDisappear");
        getReactEventDispatcher().c(new Zb.b(b(), getViewTag()));
    }

    public final void f() {
        d.b(getViewTag(), "onWillAppear");
        getReactEventDispatcher().c(new Zb.c(b(), getViewTag()));
    }

    public final void g() {
        d.b(getViewTag(), "onWillDisappear");
        getReactEventDispatcher().c(new Zb.d(b(), getViewTag()));
    }
}
