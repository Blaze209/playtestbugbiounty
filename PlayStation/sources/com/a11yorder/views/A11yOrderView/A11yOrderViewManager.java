package com.a11yorder.views.A11yOrderView;

import com.a11yorder.A11yOrderViewManagerSpec;
import com.facebook.react.uimanager.D0;
import p271r6.a;

/* JADX INFO: loaded from: classes.dex */
@a(name = A11yOrderViewManager.NAME)
public class A11yOrderViewManager extends A11yOrderViewManagerSpec<p343w3.a> {
    public static final String NAME = "A11yOrderView";

    @Override // com.facebook.react.views.view.ReactViewManager, com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return NAME;
    }

    @Override // com.a11yorder.A11yOrderViewManagerSpec
    public void setOrderKey(p343w3.a aVar, String str) {
        aVar.setOrderKey(str);
    }

    @Override // com.facebook.react.views.view.ReactViewManager, com.facebook.react.uimanager.ViewManager
    public p343w3.a createViewInstance(D0 d10) {
        return new p343w3.a(d10);
    }
}
