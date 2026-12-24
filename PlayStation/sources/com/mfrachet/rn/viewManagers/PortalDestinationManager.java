package com.mfrachet.rn.viewManagers;

import U9.a;
import android.view.View;
import com.facebook.react.uimanager.D0;
import com.facebook.react.uimanager.ViewGroupManager;

/* JADX INFO: loaded from: classes2.dex */
public class PortalDestinationManager extends ViewGroupManager<a> {
    public static final String REACT_CLASS = "PortalDestination";
    private T9.a mRegistry;

    public PortalDestinationManager(T9.a aVar) {
        this.mRegistry = aVar;
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, com.facebook.react.uimanager.M
    public /* bridge */ /* synthetic */ void removeAllViews(View view) {
        super.removeAllViews(view);
    }

    @F6.a(name = "name")
    public void setName(a aVar, String str) {
        aVar.setName(str);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public a createViewInstance(D0 d10) {
        return new a(d10, this.mRegistry);
    }
}
