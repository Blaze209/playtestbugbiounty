package N6;

import N6.G0;
import android.view.View;
import com.facebook.react.bridge.DynamicFromObject;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.uimanager.AbstractC1951f;
import com.facebook.react.uimanager.BaseViewManager;

/* JADX INFO: compiled from: RNSVGRadialGradientManagerDelegate.java */
/* JADX INFO: loaded from: classes2.dex */
public class F0<T extends View, U extends BaseViewManager<T, ? extends com.facebook.react.uimanager.T> & G0<T>> extends AbstractC1951f<T, U> {
    /* JADX WARN: Incorrect types in method signature: (TU;)V */
    public F0(BaseViewManager baseViewManager) {
        super(baseViewManager);
    }

    @Override // com.facebook.react.uimanager.AbstractC1951f, com.facebook.react.uimanager.T0
    public void b(T t10, String str, Object obj) {
        str.hashCode();
        switch (str) {
            case "gradientUnits":
                ((G0) this.mViewManager).setGradientUnits(t10, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case "opacity":
                this.mViewManager.setOpacity(t10, obj == null ? 1.0f : ((Double) obj).floatValue());
                break;
            case "matrix":
                ((G0) this.mViewManager).setMatrix(t10, (ReadableArray) obj);
                break;
            case "markerEnd":
                ((G0) this.mViewManager).setMarkerEnd(t10, obj != null ? (String) obj : null);
                break;
            case "markerMid":
                ((G0) this.mViewManager).setMarkerMid(t10, obj != null ? (String) obj : null);
                break;
            case "pointerEvents":
                ((G0) this.mViewManager).setPointerEvents(t10, obj != null ? (String) obj : null);
                break;
            case "cx":
                ((G0) this.mViewManager).setCx(t10, new DynamicFromObject(obj));
                break;
            case "cy":
                ((G0) this.mViewManager).setCy(t10, new DynamicFromObject(obj));
                break;
            case "fx":
                ((G0) this.mViewManager).setFx(t10, new DynamicFromObject(obj));
                break;
            case "fy":
                ((G0) this.mViewManager).setFy(t10, new DynamicFromObject(obj));
                break;
            case "rx":
                ((G0) this.mViewManager).setRx(t10, new DynamicFromObject(obj));
                break;
            case "ry":
                ((G0) this.mViewManager).setRy(t10, new DynamicFromObject(obj));
                break;
            case "mask":
                ((G0) this.mViewManager).setMask(t10, obj != null ? (String) obj : null);
                break;
            case "name":
                ((G0) this.mViewManager).setName(t10, obj != null ? (String) obj : null);
                break;
            case "gradient":
                ((G0) this.mViewManager).setGradient(t10, (ReadableArray) obj);
                break;
            case "markerStart":
                ((G0) this.mViewManager).setMarkerStart(t10, obj != null ? (String) obj : null);
                break;
            case "clipPath":
                ((G0) this.mViewManager).setClipPath(t10, obj != null ? (String) obj : null);
                break;
            case "clipRule":
                ((G0) this.mViewManager).setClipRule(t10, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case "display":
                ((G0) this.mViewManager).setDisplay(t10, obj != null ? (String) obj : null);
                break;
            case "gradientTransform":
                ((G0) this.mViewManager).setGradientTransform(t10, (ReadableArray) obj);
                break;
            case "responsible":
                ((G0) this.mViewManager).setResponsible(t10, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            default:
                super.b(t10, str, obj);
                break;
        }
    }
}
