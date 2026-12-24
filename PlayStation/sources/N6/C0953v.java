package N6;

import N6.InterfaceC0955w;
import android.view.View;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.uimanager.AbstractC1951f;
import com.facebook.react.uimanager.BaseViewManager;

/* JADX INFO: renamed from: N6.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: RNGestureHandlerButtonManagerDelegate.java */
/* JADX INFO: loaded from: classes2.dex */
public class C0953v<T extends View, U extends BaseViewManager<T, ? extends com.facebook.react.uimanager.T> & InterfaceC0955w<T>> extends AbstractC1951f<T, U> {
    /* JADX WARN: Incorrect types in method signature: (TU;)V */
    public C0953v(BaseViewManager baseViewManager) {
        super(baseViewManager);
    }

    @Override // com.facebook.react.uimanager.AbstractC1951f, com.facebook.react.uimanager.T0
    public void b(T t10, String str, Object obj) {
        str.hashCode();
        switch (str) {
            case "rippleRadius":
                ((InterfaceC0955w) this.mViewManager).setRippleRadius(t10, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case "enabled":
                ((InterfaceC0955w) this.mViewManager).setEnabled(t10, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case "rippleColor":
                ((InterfaceC0955w) this.mViewManager).setRippleColor(t10, ColorPropConverter.getColor(obj, t10.getContext()));
                break;
            case "borderColor":
                ((InterfaceC0955w) this.mViewManager).setBorderColor(t10, ColorPropConverter.getColor(obj, t10.getContext()));
                break;
            case "borderStyle":
                ((InterfaceC0955w) this.mViewManager).setBorderStyle(t10, obj == null ? "solid" : (String) obj);
                break;
            case "borderWidth":
                ((InterfaceC0955w) this.mViewManager).setBorderWidth(t10, obj == null ? 0.0f : ((Double) obj).floatValue());
                break;
            case "touchSoundDisabled":
                ((InterfaceC0955w) this.mViewManager).setTouchSoundDisabled(t10, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "exclusive":
                ((InterfaceC0955w) this.mViewManager).setExclusive(t10, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case "borderless":
                ((InterfaceC0955w) this.mViewManager).setBorderless(t10, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "foreground":
                ((InterfaceC0955w) this.mViewManager).setForeground(t10, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            default:
                super.b(t10, str, obj);
                break;
        }
    }
}
