package N6;

import N6.InterfaceC0948s0;
import android.view.View;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.bridge.DynamicFromObject;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.AbstractC1951f;
import com.facebook.react.uimanager.BaseViewManager;

/* JADX INFO: renamed from: N6.r0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: RNSVGImageManagerDelegate.java */
/* JADX INFO: loaded from: classes2.dex */
public class C0946r0<T extends View, U extends BaseViewManager<T, ? extends com.facebook.react.uimanager.T> & InterfaceC0948s0<T>> extends AbstractC1951f<T, U> {
    /* JADX WARN: Incorrect types in method signature: (TU;)V */
    public C0946r0(BaseViewManager baseViewManager) {
        super(baseViewManager);
    }

    @Override // com.facebook.react.uimanager.AbstractC1951f, com.facebook.react.uimanager.T0
    public void b(T t10, String str, Object obj) {
        str.hashCode();
        switch (str) {
            case "filter":
                ((InterfaceC0948s0) this.mViewManager).setFilter(t10, obj != null ? (String) obj : null);
                break;
            case "opacity":
                this.mViewManager.setOpacity(t10, obj != null ? ((Double) obj).floatValue() : 1.0f);
                break;
            case "height":
                ((InterfaceC0948s0) this.mViewManager).setHeight(t10, new DynamicFromObject(obj));
                break;
            case "matrix":
                ((InterfaceC0948s0) this.mViewManager).setMatrix(t10, (ReadableArray) obj);
                break;
            case "propList":
                ((InterfaceC0948s0) this.mViewManager).setPropList(t10, (ReadableArray) obj);
                break;
            case "markerEnd":
                ((InterfaceC0948s0) this.mViewManager).setMarkerEnd(t10, obj != null ? (String) obj : null);
                break;
            case "markerMid":
                ((InterfaceC0948s0) this.mViewManager).setMarkerMid(t10, obj != null ? (String) obj : null);
                break;
            case "stroke":
                ((InterfaceC0948s0) this.mViewManager).setStroke(t10, new DynamicFromObject(obj));
                break;
            case "fillRule":
                ((InterfaceC0948s0) this.mViewManager).setFillRule(t10, obj != null ? ((Double) obj).intValue() : 1);
                break;
            case "strokeOpacity":
                ((InterfaceC0948s0) this.mViewManager).setStrokeOpacity(t10, obj != null ? ((Double) obj).floatValue() : 1.0f);
                break;
            case "pointerEvents":
                ((InterfaceC0948s0) this.mViewManager).setPointerEvents(t10, obj != null ? (String) obj : null);
                break;
            case "fillOpacity":
                ((InterfaceC0948s0) this.mViewManager).setFillOpacity(t10, obj != null ? ((Double) obj).floatValue() : 1.0f);
                break;
            case "strokeDashoffset":
                ((InterfaceC0948s0) this.mViewManager).setStrokeDashoffset(t10, obj != null ? ((Double) obj).floatValue() : 0.0f);
                break;
            case "x":
                ((InterfaceC0948s0) this.mViewManager).setX(t10, new DynamicFromObject(obj));
                break;
            case "y":
                ((InterfaceC0948s0) this.mViewManager).setY(t10, new DynamicFromObject(obj));
                break;
            case "src":
                ((InterfaceC0948s0) this.mViewManager).setSrc(t10, (ReadableMap) obj);
                break;
            case "fill":
                ((InterfaceC0948s0) this.mViewManager).setFill(t10, new DynamicFromObject(obj));
                break;
            case "mask":
                ((InterfaceC0948s0) this.mViewManager).setMask(t10, obj != null ? (String) obj : null);
                break;
            case "name":
                ((InterfaceC0948s0) this.mViewManager).setName(t10, obj != null ? (String) obj : null);
                break;
            case "strokeMiterlimit":
                ((InterfaceC0948s0) this.mViewManager).setStrokeMiterlimit(t10, obj != null ? ((Double) obj).floatValue() : 0.0f);
                break;
            case "align":
                ((InterfaceC0948s0) this.mViewManager).setAlign(t10, obj != null ? (String) obj : null);
                break;
            case "color":
                ((InterfaceC0948s0) this.mViewManager).setColor(t10, ColorPropConverter.getColor(obj, t10.getContext()));
                break;
            case "vectorEffect":
                ((InterfaceC0948s0) this.mViewManager).setVectorEffect(t10, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case "width":
                ((InterfaceC0948s0) this.mViewManager).setWidth(t10, new DynamicFromObject(obj));
                break;
            case "markerStart":
                ((InterfaceC0948s0) this.mViewManager).setMarkerStart(t10, obj != null ? (String) obj : null);
                break;
            case "strokeDasharray":
                ((InterfaceC0948s0) this.mViewManager).setStrokeDasharray(t10, new DynamicFromObject(obj));
                break;
            case "clipPath":
                ((InterfaceC0948s0) this.mViewManager).setClipPath(t10, obj != null ? (String) obj : null);
                break;
            case "clipRule":
                ((InterfaceC0948s0) this.mViewManager).setClipRule(t10, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case "strokeLinecap":
                ((InterfaceC0948s0) this.mViewManager).setStrokeLinecap(t10, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case "display":
                ((InterfaceC0948s0) this.mViewManager).setDisplay(t10, obj != null ? (String) obj : null);
                break;
            case "strokeLinejoin":
                ((InterfaceC0948s0) this.mViewManager).setStrokeLinejoin(t10, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case "responsible":
                ((InterfaceC0948s0) this.mViewManager).setResponsible(t10, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "meetOrSlice":
                ((InterfaceC0948s0) this.mViewManager).setMeetOrSlice(t10, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case "strokeWidth":
                ((InterfaceC0948s0) this.mViewManager).setStrokeWidth(t10, new DynamicFromObject(obj));
                break;
            default:
                super.b(t10, str, obj);
                break;
        }
    }
}
