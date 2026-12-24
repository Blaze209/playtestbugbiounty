package N6;

import N6.InterfaceC0949t;
import android.view.View;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.uimanager.AbstractC1951f;
import com.facebook.react.uimanager.BaseViewManager;

/* JADX INFO: renamed from: N6.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: RNCAndroidDropdownPickerManagerDelegate.java */
/* JADX INFO: loaded from: classes2.dex */
public class C0947s<T extends View, U extends BaseViewManager<T, ? extends com.facebook.react.uimanager.T> & InterfaceC0949t<T>> extends AbstractC1951f<T, U> {
    /* JADX WARN: Incorrect types in method signature: (TU;)V */
    public C0947s(BaseViewManager baseViewManager) {
        super(baseViewManager);
    }

    @Override // com.facebook.react.uimanager.AbstractC1951f, com.facebook.react.uimanager.T0
    public void a(T t10, String str, ReadableArray readableArray) {
        str.hashCode();
        switch (str) {
            case "blur":
                ((InterfaceC0949t) this.mViewManager).blur(t10);
                break;
            case "focus":
                ((InterfaceC0949t) this.mViewManager).focus(t10);
                break;
            case "setNativeSelected":
                ((InterfaceC0949t) this.mViewManager).setNativeSelected(t10, readableArray.getInt(0));
                break;
        }
    }

    @Override // com.facebook.react.uimanager.AbstractC1951f, com.facebook.react.uimanager.T0
    public void b(T t10, String str, Object obj) {
        str.hashCode();
        switch (str) {
            case "dropdownIconColor":
                ((InterfaceC0949t) this.mViewManager).setDropdownIconColor(t10, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case "dropdownIconRippleColor":
                ((InterfaceC0949t) this.mViewManager).setDropdownIconRippleColor(t10, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case "enabled":
                ((InterfaceC0949t) this.mViewManager).setEnabled(t10, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "numberOfLines":
                ((InterfaceC0949t) this.mViewManager).setNumberOfLines(t10, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case "prompt":
                ((InterfaceC0949t) this.mViewManager).setPrompt(t10, obj == null ? null : (String) obj);
                break;
            case "color":
                ((InterfaceC0949t) this.mViewManager).setColor(t10, ColorPropConverter.getColor(obj, t10.getContext()));
                break;
            case "items":
                ((InterfaceC0949t) this.mViewManager).setItems(t10, (ReadableArray) obj);
                break;
            case "selected":
                ((InterfaceC0949t) this.mViewManager).setSelected(t10, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case "backgroundColor":
                this.mViewManager.setBackgroundColor(t10, obj != null ? ((Double) obj).intValue() : 0);
                break;
            default:
                super.b(t10, str, obj);
                break;
        }
    }
}
