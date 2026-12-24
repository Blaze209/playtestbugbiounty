package com.a11yorder.views.A11yGroupView;

import android.view.View;
import android.view.ViewGroup;
import com.a11yorder.A11yGroupViewManagerSpec;
import com.facebook.react.uimanager.D0;
import com.facebook.react.views.view.g;

/* JADX INFO: loaded from: classes.dex */
public class A11yGroupViewManager extends A11yGroupViewManagerSpec<ViewGroup> {
    public static final String REACT_CLASS = "A11yGroupView";

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    @Override // com.a11yorder.A11yGroupViewManagerSpec, com.facebook.react.uimanager.ViewGroupManager, com.facebook.react.uimanager.M
    public /* bridge */ /* synthetic */ void removeAllViews(View view) {
        super.removeAllViews(view);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.ViewManager
    public g createViewInstance(D0 d10) {
        return new g(d10);
    }
}
