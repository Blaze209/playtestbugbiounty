package N6;

import N6.B;
import android.view.View;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.bridge.DynamicFromObject;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.AbstractC1951f;
import com.facebook.react.uimanager.BaseViewManager;

/* JADX INFO: compiled from: RNSBottomTabsScreenManagerDelegate.java */
/* JADX INFO: loaded from: classes2.dex */
public class A<T extends View, U extends BaseViewManager<T, ? extends com.facebook.react.uimanager.T> & B<T>> extends AbstractC1951f<T, U> {
    /* JADX WARN: Incorrect types in method signature: (TU;)V */
    public A(BaseViewManager baseViewManager) {
        super(baseViewManager);
    }

    @Override // com.facebook.react.uimanager.AbstractC1951f, com.facebook.react.uimanager.T0
    public void b(T t10, String str, Object obj) {
        str.hashCode();
        switch (str) {
            case "specialEffects":
                ((B) this.mViewManager).setSpecialEffects(t10, (ReadableMap) obj);
                break;
            case "iconResourceName":
                ((B) this.mViewManager).setIconResourceName(t10, obj != null ? (String) obj : null);
                break;
            case "orientation":
                ((B) this.mViewManager).setOrientation(t10, (String) obj);
                break;
            case "isFocused":
                ((B) this.mViewManager).setIsFocused(t10, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "overrideScrollViewContentInsetAdjustmentBehavior":
                ((B) this.mViewManager).setOverrideScrollViewContentInsetAdjustmentBehavior(t10, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case "tabKey":
                ((B) this.mViewManager).setTabKey(t10, obj != null ? (String) obj : null);
                break;
            case "iconImageSource":
                ((B) this.mViewManager).setIconImageSource(t10, (ReadableMap) obj);
                break;
            case "iconType":
                ((B) this.mViewManager).setIconType(t10, (String) obj);
                break;
            case "selectedIconSfSymbolName":
                ((B) this.mViewManager).setSelectedIconSfSymbolName(t10, obj != null ? (String) obj : null);
                break;
            case "scrollEdgeAppearance":
                ((B) this.mViewManager).setScrollEdgeAppearance(t10, new DynamicFromObject(obj));
                break;
            case "standardAppearance":
                ((B) this.mViewManager).setStandardAppearance(t10, new DynamicFromObject(obj));
                break;
            case "title":
                ((B) this.mViewManager).setTitle(t10, obj != null ? (String) obj : null);
                break;
            case "iconSfSymbolName":
                ((B) this.mViewManager).setIconSfSymbolName(t10, obj != null ? (String) obj : null);
                break;
            case "systemItem":
                ((B) this.mViewManager).setSystemItem(t10, (String) obj);
                break;
            case "selectedIconImageSource":
                ((B) this.mViewManager).setSelectedIconImageSource(t10, (ReadableMap) obj);
                break;
            case "badgeValue":
                ((B) this.mViewManager).setBadgeValue(t10, obj != null ? (String) obj : null);
                break;
            case "iconResource":
                ((B) this.mViewManager).setIconResource(t10, (ReadableMap) obj);
                break;
            case "tabBarItemBadgeBackgroundColor":
                ((B) this.mViewManager).setTabBarItemBadgeBackgroundColor(t10, ColorPropConverter.getColor(obj, t10.getContext()));
                break;
            case "tabBarItemBadgeTextColor":
                ((B) this.mViewManager).setTabBarItemBadgeTextColor(t10, ColorPropConverter.getColor(obj, t10.getContext()));
                break;
            default:
                super.b(t10, str, obj);
                break;
        }
    }
}
