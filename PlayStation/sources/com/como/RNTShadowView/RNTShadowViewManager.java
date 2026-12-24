package com.como.RNTShadowView;

import F6.a;
import android.view.View;
import com.facebook.react.uimanager.D0;
import com.facebook.react.uimanager.ViewGroupManager;
import com.swmansion.reanimated.layoutReanimation.Snapshot;
import p329v4.b;

/* JADX INFO: loaded from: classes.dex */
public class RNTShadowViewManager extends ViewGroupManager<b> {
    public static final String REACT_CLASS = "RNTShadowView";

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, com.facebook.react.uimanager.M
    public /* bridge */ /* synthetic */ void removeAllViews(View view) {
        super.removeAllViews(view);
    }

    @a(customType = "Color", name = "borderColor")
    public void setBorderColor(b bVar, int i10) {
        if (bVar != null) {
            bVar.setBorderColor(i10);
        }
    }

    @a(defaultDouble = 0.0d, name = Snapshot.BORDER_RADIUS)
    public void setBorderRadius(b bVar, double d10) {
        if (bVar != null) {
            bVar.setBorderRadius(d10);
        }
    }

    @a(name = "borderWidth")
    public void setBorderWidth(b bVar, double d10) {
        if (bVar != null) {
            bVar.setBorderWidth(d10);
        }
    }

    @a(defaultDouble = 0.0d, name = "shadowOffsetX")
    public void setShadowOffsetX(b bVar, double d10) {
        if (bVar != null) {
            bVar.setShadowOffsetX(d10);
        }
    }

    @a(defaultDouble = 0.0d, name = "shadowOffsetY")
    public void setShadowOffsetY(b bVar, double d10) {
        if (bVar != null) {
            bVar.setShadowOffsetY(d10);
        }
    }

    @a(defaultDouble = 1.0d, name = "shadowOpacity")
    public void setShadowOpacity(b bVar, double d10) {
        if (bVar != null) {
            bVar.setShadowOpacity(d10);
        }
    }

    @a(name = "shadowRadius")
    public void setShadowRadius(b bVar, double d10) {
        if (bVar != null) {
            bVar.setShadowRadius(d10);
        }
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public b createViewInstance(D0 d10) {
        return new b(d10);
    }

    @Override // com.facebook.react.uimanager.BaseViewManager
    @a(customType = "Color", name = "backgroundColor")
    public void setBackgroundColor(b bVar, int i10) {
        if (bVar != null) {
            bVar.setBackgroundColor(i10);
        }
    }

    @Override // com.facebook.react.uimanager.BaseViewManager
    @a(customType = "Color", defaultInt = -16777216, name = "shadowColor")
    public void setShadowColor(b bVar, int i10) {
        if (bVar != null) {
            bVar.setShadowColor(i10);
        }
    }
}
