package N6;

import N6.InterfaceC0956w0;
import android.view.View;
import com.facebook.react.bridge.DynamicFromObject;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.uimanager.AbstractC1951f;
import com.facebook.react.uimanager.BaseViewManager;

/* JADX INFO: renamed from: N6.v0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: RNSVGLinearGradientManagerDelegate.java */
/* JADX INFO: loaded from: classes2.dex */
public class C0954v0<T extends View, U extends BaseViewManager<T, ? extends com.facebook.react.uimanager.T> & InterfaceC0956w0<T>> extends AbstractC1951f<T, U> {
    /* JADX WARN: Incorrect types in method signature: (TU;)V */
    public C0954v0(BaseViewManager baseViewManager) {
        super(baseViewManager);
    }

    @Override // com.facebook.react.uimanager.AbstractC1951f, com.facebook.react.uimanager.T0
    public void b(T t10, String str, Object obj) {
        str.hashCode();
        switch (str) {
            case "gradientUnits":
                ((InterfaceC0956w0) this.mViewManager).setGradientUnits(t10, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case "opacity":
                this.mViewManager.setOpacity(t10, obj == null ? 1.0f : ((Double) obj).floatValue());
                break;
            case "matrix":
                ((InterfaceC0956w0) this.mViewManager).setMatrix(t10, (ReadableArray) obj);
                break;
            case "markerEnd":
                ((InterfaceC0956w0) this.mViewManager).setMarkerEnd(t10, obj != null ? (String) obj : null);
                break;
            case "markerMid":
                ((InterfaceC0956w0) this.mViewManager).setMarkerMid(t10, obj != null ? (String) obj : null);
                break;
            case "pointerEvents":
                ((InterfaceC0956w0) this.mViewManager).setPointerEvents(t10, obj != null ? (String) obj : null);
                break;
            case "x1":
                ((InterfaceC0956w0) this.mViewManager).setX1(t10, new DynamicFromObject(obj));
                break;
            case "x2":
                ((InterfaceC0956w0) this.mViewManager).setX2(t10, new DynamicFromObject(obj));
                break;
            case "y1":
                ((InterfaceC0956w0) this.mViewManager).setY1(t10, new DynamicFromObject(obj));
                break;
            case "y2":
                ((InterfaceC0956w0) this.mViewManager).setY2(t10, new DynamicFromObject(obj));
                break;
            case "mask":
                ((InterfaceC0956w0) this.mViewManager).setMask(t10, obj != null ? (String) obj : null);
                break;
            case "name":
                ((InterfaceC0956w0) this.mViewManager).setName(t10, obj != null ? (String) obj : null);
                break;
            case "gradient":
                ((InterfaceC0956w0) this.mViewManager).setGradient(t10, (ReadableArray) obj);
                break;
            case "markerStart":
                ((InterfaceC0956w0) this.mViewManager).setMarkerStart(t10, obj != null ? (String) obj : null);
                break;
            case "clipPath":
                ((InterfaceC0956w0) this.mViewManager).setClipPath(t10, obj != null ? (String) obj : null);
                break;
            case "clipRule":
                ((InterfaceC0956w0) this.mViewManager).setClipRule(t10, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case "display":
                ((InterfaceC0956w0) this.mViewManager).setDisplay(t10, obj != null ? (String) obj : null);
                break;
            case "gradientTransform":
                ((InterfaceC0956w0) this.mViewManager).setGradientTransform(t10, (ReadableArray) obj);
                break;
            case "responsible":
                ((InterfaceC0956w0) this.mViewManager).setResponsible(t10, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            default:
                super.b(t10, str, obj);
                break;
        }
    }
}
