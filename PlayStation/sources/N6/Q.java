package N6;

import N6.S;
import android.view.View;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.bridge.DynamicFromObject;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.uimanager.AbstractC1951f;
import com.facebook.react.uimanager.BaseViewManager;

/* JADX INFO: compiled from: RNSVGClipPathManagerDelegate.java */
/* JADX INFO: loaded from: classes2.dex */
public class Q<T extends View, U extends BaseViewManager<T, ? extends com.facebook.react.uimanager.T> & S<T>> extends AbstractC1951f<T, U> {
    /* JADX WARN: Incorrect types in method signature: (TU;)V */
    public Q(BaseViewManager baseViewManager) {
        super(baseViewManager);
    }

    @Override // com.facebook.react.uimanager.AbstractC1951f, com.facebook.react.uimanager.T0
    public void b(T t10, String str, Object obj) {
        str.hashCode();
        switch (str) {
            case "filter":
                ((S) this.mViewManager).setFilter(t10, obj != null ? (String) obj : null);
                break;
            case "opacity":
                this.mViewManager.setOpacity(t10, obj != null ? ((Double) obj).floatValue() : 1.0f);
                break;
            case "matrix":
                ((S) this.mViewManager).setMatrix(t10, (ReadableArray) obj);
                break;
            case "propList":
                ((S) this.mViewManager).setPropList(t10, (ReadableArray) obj);
                break;
            case "markerEnd":
                ((S) this.mViewManager).setMarkerEnd(t10, obj != null ? (String) obj : null);
                break;
            case "markerMid":
                ((S) this.mViewManager).setMarkerMid(t10, obj != null ? (String) obj : null);
                break;
            case "stroke":
                ((S) this.mViewManager).setStroke(t10, new DynamicFromObject(obj));
                break;
            case "fontWeight":
                ((S) this.mViewManager).setFontWeight(t10, new DynamicFromObject(obj));
                break;
            case "fillRule":
                ((S) this.mViewManager).setFillRule(t10, obj != null ? ((Double) obj).intValue() : 1);
                break;
            case "strokeOpacity":
                ((S) this.mViewManager).setStrokeOpacity(t10, obj != null ? ((Double) obj).floatValue() : 1.0f);
                break;
            case "pointerEvents":
                ((S) this.mViewManager).setPointerEvents(t10, obj != null ? (String) obj : null);
                break;
            case "fillOpacity":
                ((S) this.mViewManager).setFillOpacity(t10, obj != null ? ((Double) obj).floatValue() : 1.0f);
                break;
            case "strokeDashoffset":
                ((S) this.mViewManager).setStrokeDashoffset(t10, obj != null ? ((Double) obj).floatValue() : 0.0f);
                break;
            case "fill":
                ((S) this.mViewManager).setFill(t10, new DynamicFromObject(obj));
                break;
            case "font":
                ((S) this.mViewManager).setFont(t10, new DynamicFromObject(obj));
                break;
            case "mask":
                ((S) this.mViewManager).setMask(t10, obj != null ? (String) obj : null);
                break;
            case "name":
                ((S) this.mViewManager).setName(t10, obj != null ? (String) obj : null);
                break;
            case "strokeMiterlimit":
                ((S) this.mViewManager).setStrokeMiterlimit(t10, obj != null ? ((Double) obj).floatValue() : 0.0f);
                break;
            case "color":
                ((S) this.mViewManager).setColor(t10, ColorPropConverter.getColor(obj, t10.getContext()));
                break;
            case "vectorEffect":
                ((S) this.mViewManager).setVectorEffect(t10, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case "markerStart":
                ((S) this.mViewManager).setMarkerStart(t10, obj != null ? (String) obj : null);
                break;
            case "fontSize":
                ((S) this.mViewManager).setFontSize(t10, new DynamicFromObject(obj));
                break;
            case "strokeDasharray":
                ((S) this.mViewManager).setStrokeDasharray(t10, new DynamicFromObject(obj));
                break;
            case "clipPath":
                ((S) this.mViewManager).setClipPath(t10, obj != null ? (String) obj : null);
                break;
            case "clipRule":
                ((S) this.mViewManager).setClipRule(t10, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case "strokeLinecap":
                ((S) this.mViewManager).setStrokeLinecap(t10, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case "display":
                ((S) this.mViewManager).setDisplay(t10, obj != null ? (String) obj : null);
                break;
            case "strokeLinejoin":
                ((S) this.mViewManager).setStrokeLinejoin(t10, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case "responsible":
                ((S) this.mViewManager).setResponsible(t10, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "strokeWidth":
                ((S) this.mViewManager).setStrokeWidth(t10, new DynamicFromObject(obj));
                break;
            default:
                super.b(t10, str, obj);
                break;
        }
    }
}
