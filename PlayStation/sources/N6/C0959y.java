package N6;

import N6.InterfaceC0960z;
import android.view.View;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.uimanager.AbstractC1951f;
import com.facebook.react.uimanager.BaseViewManager;

/* JADX INFO: renamed from: N6.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: RNSBottomTabsManagerDelegate.java */
/* JADX INFO: loaded from: classes2.dex */
public class C0959y<T extends View, U extends BaseViewManager<T, ? extends com.facebook.react.uimanager.T> & InterfaceC0960z<T>> extends AbstractC1951f<T, U> {
    /* JADX WARN: Incorrect types in method signature: (TU;)V */
    public C0959y(BaseViewManager baseViewManager) {
        super(baseViewManager);
    }

    @Override // com.facebook.react.uimanager.AbstractC1951f, com.facebook.react.uimanager.T0
    public void b(T t10, String str, Object obj) {
        str.hashCode();
        switch (str) {
            case "tabBarTintColor":
                ((InterfaceC0960z) this.mViewManager).setTabBarTintColor(t10, ColorPropConverter.getColor(obj, t10.getContext()));
                break;
            case "tabBarItemLabelVisibilityMode":
                ((InterfaceC0960z) this.mViewManager).setTabBarItemLabelVisibilityMode(t10, (String) obj);
                break;
            case "tabBarItemIconColor":
                ((InterfaceC0960z) this.mViewManager).setTabBarItemIconColor(t10, ColorPropConverter.getColor(obj, t10.getContext()));
                break;
            case "tabBarItemActiveIndicatorColor":
                ((InterfaceC0960z) this.mViewManager).setTabBarItemActiveIndicatorColor(t10, ColorPropConverter.getColor(obj, t10.getContext()));
                break;
            case "tabBarItemTitleFontColorActive":
                ((InterfaceC0960z) this.mViewManager).setTabBarItemTitleFontColorActive(t10, ColorPropConverter.getColor(obj, t10.getContext()));
                break;
            case "tabBarBackgroundColor":
                ((InterfaceC0960z) this.mViewManager).setTabBarBackgroundColor(t10, ColorPropConverter.getColor(obj, t10.getContext()));
                break;
            case "tabBarItemTitleFontSize":
                ((InterfaceC0960z) this.mViewManager).setTabBarItemTitleFontSize(t10, obj != null ? ((Double) obj).floatValue() : 0.0f);
                break;
            case "tabBarItemTitleFontColor":
                ((InterfaceC0960z) this.mViewManager).setTabBarItemTitleFontColor(t10, ColorPropConverter.getColor(obj, t10.getContext()));
                break;
            case "tabBarItemTitleFontStyle":
                ((InterfaceC0960z) this.mViewManager).setTabBarItemTitleFontStyle(t10, obj != null ? (String) obj : null);
                break;
            case "tabBarMinimizeBehavior":
                ((InterfaceC0960z) this.mViewManager).setTabBarMinimizeBehavior(t10, (String) obj);
                break;
            case "tabBarItemActiveIndicatorEnabled":
                ((InterfaceC0960z) this.mViewManager).setTabBarItemActiveIndicatorEnabled(t10, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case "tabBarItemIconColorActive":
                ((InterfaceC0960z) this.mViewManager).setTabBarItemIconColorActive(t10, ColorPropConverter.getColor(obj, t10.getContext()));
                break;
            case "controlNavigationStateInJS":
                ((InterfaceC0960z) this.mViewManager).setControlNavigationStateInJS(t10, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "tabBarItemTitleFontFamily":
                ((InterfaceC0960z) this.mViewManager).setTabBarItemTitleFontFamily(t10, obj != null ? (String) obj : null);
                break;
            case "tabBarItemRippleColor":
                ((InterfaceC0960z) this.mViewManager).setTabBarItemRippleColor(t10, ColorPropConverter.getColor(obj, t10.getContext()));
                break;
            case "tabBarItemTitleFontWeight":
                ((InterfaceC0960z) this.mViewManager).setTabBarItemTitleFontWeight(t10, obj != null ? (String) obj : null);
                break;
            case "tabBarItemTitleFontSizeActive":
                ((InterfaceC0960z) this.mViewManager).setTabBarItemTitleFontSizeActive(t10, obj != null ? ((Double) obj).floatValue() : 0.0f);
                break;
            default:
                super.b(t10, str, obj);
                break;
        }
    }
}
