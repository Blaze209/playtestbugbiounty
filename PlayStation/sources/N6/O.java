package N6;

import N6.P;
import android.view.View;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.bridge.DynamicFromObject;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.uimanager.AbstractC1951f;
import com.facebook.react.uimanager.BaseViewManager;

/* JADX INFO: compiled from: RNSVGCircleManagerDelegate.java */
/* JADX INFO: loaded from: classes2.dex */
public class O<T extends View, U extends BaseViewManager<T, ? extends com.facebook.react.uimanager.T> & P<T>> extends AbstractC1951f<T, U> {
    /* JADX WARN: Incorrect types in method signature: (TU;)V */
    public O(BaseViewManager baseViewManager) {
        super(baseViewManager);
    }

    @Override // com.facebook.react.uimanager.AbstractC1951f, com.facebook.react.uimanager.T0
    public void b(T t10, String str, Object obj) {
        str.hashCode();
        switch (str) {
            case "filter":
                ((P) this.mViewManager).setFilter(t10, obj != null ? (String) obj : null);
                break;
            case "opacity":
                this.mViewManager.setOpacity(t10, obj != null ? ((Double) obj).floatValue() : 1.0f);
                break;
            case "matrix":
                ((P) this.mViewManager).setMatrix(t10, (ReadableArray) obj);
                break;
            case "propList":
                ((P) this.mViewManager).setPropList(t10, (ReadableArray) obj);
                break;
            case "markerEnd":
                ((P) this.mViewManager).setMarkerEnd(t10, obj != null ? (String) obj : null);
                break;
            case "markerMid":
                ((P) this.mViewManager).setMarkerMid(t10, obj != null ? (String) obj : null);
                break;
            case "stroke":
                ((P) this.mViewManager).setStroke(t10, new DynamicFromObject(obj));
                break;
            case "fillRule":
                ((P) this.mViewManager).setFillRule(t10, obj != null ? ((Double) obj).intValue() : 1);
                break;
            case "strokeOpacity":
                ((P) this.mViewManager).setStrokeOpacity(t10, obj != null ? ((Double) obj).floatValue() : 1.0f);
                break;
            case "pointerEvents":
                ((P) this.mViewManager).setPointerEvents(t10, obj != null ? (String) obj : null);
                break;
            case "fillOpacity":
                ((P) this.mViewManager).setFillOpacity(t10, obj != null ? ((Double) obj).floatValue() : 1.0f);
                break;
            case "strokeDashoffset":
                ((P) this.mViewManager).setStrokeDashoffset(t10, obj != null ? ((Double) obj).floatValue() : 0.0f);
                break;
            case "r":
                ((P) this.mViewManager).setR(t10, new DynamicFromObject(obj));
                break;
            case "cx":
                ((P) this.mViewManager).setCx(t10, new DynamicFromObject(obj));
                break;
            case "cy":
                ((P) this.mViewManager).setCy(t10, new DynamicFromObject(obj));
                break;
            case "fill":
                ((P) this.mViewManager).setFill(t10, new DynamicFromObject(obj));
                break;
            case "mask":
                ((P) this.mViewManager).setMask(t10, obj != null ? (String) obj : null);
                break;
            case "name":
                ((P) this.mViewManager).setName(t10, obj != null ? (String) obj : null);
                break;
            case "strokeMiterlimit":
                ((P) this.mViewManager).setStrokeMiterlimit(t10, obj != null ? ((Double) obj).floatValue() : 0.0f);
                break;
            case "color":
                ((P) this.mViewManager).setColor(t10, ColorPropConverter.getColor(obj, t10.getContext()));
                break;
            case "vectorEffect":
                ((P) this.mViewManager).setVectorEffect(t10, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case "markerStart":
                ((P) this.mViewManager).setMarkerStart(t10, obj != null ? (String) obj : null);
                break;
            case "strokeDasharray":
                ((P) this.mViewManager).setStrokeDasharray(t10, new DynamicFromObject(obj));
                break;
            case "clipPath":
                ((P) this.mViewManager).setClipPath(t10, obj != null ? (String) obj : null);
                break;
            case "clipRule":
                ((P) this.mViewManager).setClipRule(t10, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case "strokeLinecap":
                ((P) this.mViewManager).setStrokeLinecap(t10, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case "display":
                ((P) this.mViewManager).setDisplay(t10, obj != null ? (String) obj : null);
                break;
            case "strokeLinejoin":
                ((P) this.mViewManager).setStrokeLinejoin(t10, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case "responsible":
                ((P) this.mViewManager).setResponsible(t10, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "strokeWidth":
                ((P) this.mViewManager).setStrokeWidth(t10, new DynamicFromObject(obj));
                break;
            default:
                super.b(t10, str, obj);
                break;
        }
    }
}
