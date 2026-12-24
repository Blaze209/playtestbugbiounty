package N6;

import N6.N;
import android.view.View;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.uimanager.AbstractC1951f;
import com.facebook.react.uimanager.BaseViewManager;

/* JADX INFO: compiled from: RNSSearchBarManagerDelegate.java */
/* JADX INFO: loaded from: classes2.dex */
public class M<T extends View, U extends BaseViewManager<T, ? extends com.facebook.react.uimanager.T> & N<T>> extends AbstractC1951f<T, U> {
    /* JADX WARN: Incorrect types in method signature: (TU;)V */
    public M(BaseViewManager baseViewManager) {
        super(baseViewManager);
    }

    @Override // com.facebook.react.uimanager.AbstractC1951f, com.facebook.react.uimanager.T0
    public void a(T t10, String str, ReadableArray readableArray) {
        str.hashCode();
        switch (str) {
            case "cancelSearch":
                ((N) this.mViewManager).cancelSearch(t10);
                break;
            case "clearText":
                ((N) this.mViewManager).clearText(t10);
                break;
            case "toggleCancelButton":
                ((N) this.mViewManager).toggleCancelButton(t10, readableArray.getBoolean(0));
                break;
            case "blur":
                ((N) this.mViewManager).blur(t10);
                break;
            case "focus":
                ((N) this.mViewManager).focus(t10);
                break;
            case "setText":
                ((N) this.mViewManager).setText(t10, readableArray.getString(0));
                break;
        }
    }

    @Override // com.facebook.react.uimanager.AbstractC1951f, com.facebook.react.uimanager.T0
    public void b(T t10, String str, Object obj) {
        str.hashCode();
        switch (str) {
            case "hideNavigationBar":
                ((N) this.mViewManager).setHideNavigationBar(t10, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "headerIconColor":
                ((N) this.mViewManager).setHeaderIconColor(t10, ColorPropConverter.getColor(obj, t10.getContext()));
                break;
            case "autoCapitalize":
                ((N) this.mViewManager).setAutoCapitalize(t10, (String) obj);
                break;
            case "textColor":
                ((N) this.mViewManager).setTextColor(t10, ColorPropConverter.getColor(obj, t10.getContext()));
                break;
            case "barTintColor":
                ((N) this.mViewManager).setBarTintColor(t10, ColorPropConverter.getColor(obj, t10.getContext()));
                break;
            case "hintTextColor":
                ((N) this.mViewManager).setHintTextColor(t10, ColorPropConverter.getColor(obj, t10.getContext()));
                break;
            case "hideWhenScrolling":
                ((N) this.mViewManager).setHideWhenScrolling(t10, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case "cancelButtonText":
                ((N) this.mViewManager).setCancelButtonText(t10, obj != null ? (String) obj : null);
                break;
            case "disableBackButtonOverride":
                ((N) this.mViewManager).setDisableBackButtonOverride(t10, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "shouldShowHintSearchIcon":
                ((N) this.mViewManager).setShouldShowHintSearchIcon(t10, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case "placeholder":
                ((N) this.mViewManager).setPlaceholder(t10, obj != null ? (String) obj : null);
                break;
            case "tintColor":
                ((N) this.mViewManager).setTintColor(t10, ColorPropConverter.getColor(obj, t10.getContext()));
                break;
            case "allowToolbarIntegration":
                ((N) this.mViewManager).setAllowToolbarIntegration(t10, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case "obscureBackground":
                ((N) this.mViewManager).setObscureBackground(t10, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "inputType":
                ((N) this.mViewManager).setInputType(t10, obj != null ? (String) obj : null);
                break;
            case "placement":
                ((N) this.mViewManager).setPlacement(t10, (String) obj);
                break;
            default:
                super.b(t10, str, obj);
                break;
        }
    }
}
