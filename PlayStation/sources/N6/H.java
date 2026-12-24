package N6;

import N6.I;
import android.view.View;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.uimanager.AbstractC1951f;
import com.facebook.react.uimanager.BaseViewManager;

/* JADX INFO: compiled from: RNSScreenStackHeaderConfigManagerDelegate.java */
/* JADX INFO: loaded from: classes2.dex */
public class H<T extends View, U extends BaseViewManager<T, ? extends com.facebook.react.uimanager.T> & I<T>> extends AbstractC1951f<T, U> {
    /* JADX WARN: Incorrect types in method signature: (TU;)V */
    public H(BaseViewManager baseViewManager) {
        super(baseViewManager);
    }

    @Override // com.facebook.react.uimanager.AbstractC1951f, com.facebook.react.uimanager.T0
    public void b(T t10, String str, Object obj) {
        str.hashCode();
        switch (str) {
            case "translucent":
                ((I) this.mViewManager).setTranslucent(t10, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "titleColor":
                ((I) this.mViewManager).setTitleColor(t10, ColorPropConverter.getColor(obj, t10.getContext()));
                break;
            case "blurEffect":
                ((I) this.mViewManager).setBlurEffect(t10, (String) obj);
                break;
            case "largeTitleColor":
                ((I) this.mViewManager).setLargeTitleColor(t10, ColorPropConverter.getColor(obj, t10.getContext()));
                break;
            case "titleFontFamily":
                ((I) this.mViewManager).setTitleFontFamily(t10, obj != null ? (String) obj : null);
                break;
            case "disableBackButtonMenu":
                ((I) this.mViewManager).setDisableBackButtonMenu(t10, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "titleFontWeight":
                ((I) this.mViewManager).setTitleFontWeight(t10, obj != null ? (String) obj : null);
                break;
            case "hidden":
                ((I) this.mViewManager).setHidden(t10, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "largeTitleFontSize":
                ((I) this.mViewManager).setLargeTitleFontSize(t10, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case "backButtonDisplayMode":
                ((I) this.mViewManager).setBackButtonDisplayMode(t10, (String) obj);
                break;
            case "backTitleVisible":
                ((I) this.mViewManager).setBackTitleVisible(t10, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case "direction":
                ((I) this.mViewManager).setDirection(t10, (String) obj);
                break;
            case "largeTitleBackgroundColor":
                ((I) this.mViewManager).setLargeTitleBackgroundColor(t10, ColorPropConverter.getColor(obj, t10.getContext()));
                break;
            case "backButtonInCustomView":
                ((I) this.mViewManager).setBackButtonInCustomView(t10, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "largeTitleFontFamily":
                ((I) this.mViewManager).setLargeTitleFontFamily(t10, obj != null ? (String) obj : null);
                break;
            case "color":
                ((I) this.mViewManager).setColor(t10, ColorPropConverter.getColor(obj, t10.getContext()));
                break;
            case "title":
                ((I) this.mViewManager).setTitle(t10, obj != null ? (String) obj : null);
                break;
            case "backTitleFontSize":
                ((I) this.mViewManager).setBackTitleFontSize(t10, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case "backTitleFontFamily":
                ((I) this.mViewManager).setBackTitleFontFamily(t10, obj != null ? (String) obj : null);
                break;
            case "hideShadow":
                ((I) this.mViewManager).setHideShadow(t10, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "largeTitleFontWeight":
                ((I) this.mViewManager).setLargeTitleFontWeight(t10, obj != null ? (String) obj : null);
                break;
            case "hideBackButton":
                ((I) this.mViewManager).setHideBackButton(t10, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "backgroundColor":
                ((I) this.mViewManager).setBackgroundColor(t10, ColorPropConverter.getColor(obj, t10.getContext()));
                break;
            case "backTitle":
                ((I) this.mViewManager).setBackTitle(t10, obj != null ? (String) obj : null);
                break;
            case "titleFontSize":
                ((I) this.mViewManager).setTitleFontSize(t10, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case "largeTitleHideShadow":
                ((I) this.mViewManager).setLargeTitleHideShadow(t10, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "largeTitle":
                ((I) this.mViewManager).setLargeTitle(t10, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "topInsetEnabled":
                ((I) this.mViewManager).setTopInsetEnabled(t10, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            default:
                super.b(t10, str, obj);
                break;
        }
    }
}
