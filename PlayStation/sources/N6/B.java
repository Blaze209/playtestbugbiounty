package N6;

import android.view.View;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReadableMap;

/* JADX INFO: compiled from: RNSBottomTabsScreenManagerInterface.java */
/* JADX INFO: loaded from: classes2.dex */
public interface B<T extends View> {
    void setBadgeValue(T t10, String str);

    void setIconImageSource(T t10, ReadableMap readableMap);

    void setIconResource(T t10, ReadableMap readableMap);

    void setIconResourceName(T t10, String str);

    void setIconSfSymbolName(T t10, String str);

    void setIconType(T t10, String str);

    void setIsFocused(T t10, boolean z10);

    void setOrientation(T t10, String str);

    void setOverrideScrollViewContentInsetAdjustmentBehavior(T t10, boolean z10);

    void setScrollEdgeAppearance(T t10, Dynamic dynamic);

    void setSelectedIconImageSource(T t10, ReadableMap readableMap);

    void setSelectedIconSfSymbolName(T t10, String str);

    void setSpecialEffects(T t10, ReadableMap readableMap);

    void setStandardAppearance(T t10, Dynamic dynamic);

    void setSystemItem(T t10, String str);

    void setTabBarItemBadgeBackgroundColor(T t10, Integer num);

    void setTabBarItemBadgeTextColor(T t10, Integer num);

    void setTabKey(T t10, String str);

    void setTitle(T t10, String str);
}
