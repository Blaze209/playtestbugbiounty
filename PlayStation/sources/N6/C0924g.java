package N6;

import N6.InterfaceC0926h;
import android.view.View;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.uimanager.AbstractC1951f;
import com.facebook.react.uimanager.BaseViewManager;

/* JADX INFO: renamed from: N6.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AndroidSwitchManagerDelegate.java */
/* JADX INFO: loaded from: classes2.dex */
public class C0924g<T extends View, U extends BaseViewManager<T, ? extends com.facebook.react.uimanager.T> & InterfaceC0926h<T>> extends AbstractC1951f<T, U> {
    /* JADX WARN: Incorrect types in method signature: (TU;)V */
    public C0924g(BaseViewManager baseViewManager) {
        super(baseViewManager);
    }

    @Override // com.facebook.react.uimanager.AbstractC1951f, com.facebook.react.uimanager.T0
    public void a(T t10, String str, ReadableArray readableArray) {
        str.hashCode();
        if (str.equals("setNativeValue")) {
            ((InterfaceC0926h) this.mViewManager).setNativeValue(t10, readableArray.getBoolean(0));
        }
    }

    @Override // com.facebook.react.uimanager.AbstractC1951f, com.facebook.react.uimanager.T0
    public void b(T t10, String str, Object obj) {
        str.hashCode();
        switch (str) {
            case "thumbColor":
                ((InterfaceC0926h) this.mViewManager).setThumbColor(t10, ColorPropConverter.getColor(obj, t10.getContext()));
                break;
            case "enabled":
                ((InterfaceC0926h) this.mViewManager).setEnabled(t10, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case "trackTintColor":
                ((InterfaceC0926h) this.mViewManager).setTrackTintColor(t10, ColorPropConverter.getColor(obj, t10.getContext()));
                break;
            case "on":
                ((InterfaceC0926h) this.mViewManager).setOn(t10, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "value":
                ((InterfaceC0926h) this.mViewManager).setValue(t10, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "disabled":
                ((InterfaceC0926h) this.mViewManager).setDisabled(t10, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "trackColorForFalse":
                ((InterfaceC0926h) this.mViewManager).setTrackColorForFalse(t10, ColorPropConverter.getColor(obj, t10.getContext()));
                break;
            case "thumbTintColor":
                ((InterfaceC0926h) this.mViewManager).setThumbTintColor(t10, ColorPropConverter.getColor(obj, t10.getContext()));
                break;
            case "trackColorForTrue":
                ((InterfaceC0926h) this.mViewManager).setTrackColorForTrue(t10, ColorPropConverter.getColor(obj, t10.getContext()));
                break;
            default:
                super.b(t10, str, obj);
                break;
        }
    }
}
