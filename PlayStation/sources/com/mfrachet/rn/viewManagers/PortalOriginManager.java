package com.mfrachet.rn.viewManagers;

import T9.a;
import U9.b;
import android.view.View;
import com.facebook.react.uimanager.D0;
import com.facebook.react.uimanager.ViewGroupManager;

/* JADX INFO: loaded from: classes2.dex */
public class PortalOriginManager extends ViewGroupManager<b> {
    public static final String REACT_CLASS = "PortalOrigin";
    private a mRegistry;

    public PortalOriginManager(a aVar) {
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

    @F6.a(name = "destination")
    public void setDestination(b bVar, String str) {
        bVar.setDestination(str);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public b createViewInstance(D0 d10) {
        return new b(d10, this.mRegistry);
    }
}
