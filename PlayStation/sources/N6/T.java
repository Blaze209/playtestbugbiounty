package N6;

import N6.U;
import android.view.View;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.uimanager.AbstractC1951f;
import com.facebook.react.uimanager.BaseViewManager;

/* JADX INFO: compiled from: RNSVGDefsManagerDelegate.java */
/* JADX INFO: loaded from: classes2.dex */
public class T<T extends View, U extends BaseViewManager<T, ? extends com.facebook.react.uimanager.T> & U<T>> extends AbstractC1951f<T, U> {
    /* JADX WARN: Incorrect types in method signature: (TU;)V */
    public T(BaseViewManager baseViewManager) {
        super(baseViewManager);
    }

    @Override // com.facebook.react.uimanager.AbstractC1951f, com.facebook.react.uimanager.T0
    public void b(T t10, String str, Object obj) {
        str.hashCode();
        switch (str) {
            case "opacity":
                this.mViewManager.setOpacity(t10, obj == null ? 1.0f : ((Double) obj).floatValue());
                break;
            case "matrix":
                ((U) this.mViewManager).setMatrix(t10, (ReadableArray) obj);
                break;
            case "markerEnd":
                ((U) this.mViewManager).setMarkerEnd(t10, obj != null ? (String) obj : null);
                break;
            case "markerMid":
                ((U) this.mViewManager).setMarkerMid(t10, obj != null ? (String) obj : null);
                break;
            case "pointerEvents":
                ((U) this.mViewManager).setPointerEvents(t10, obj != null ? (String) obj : null);
                break;
            case "mask":
                ((U) this.mViewManager).setMask(t10, obj != null ? (String) obj : null);
                break;
            case "name":
                ((U) this.mViewManager).setName(t10, obj != null ? (String) obj : null);
                break;
            case "markerStart":
                ((U) this.mViewManager).setMarkerStart(t10, obj != null ? (String) obj : null);
                break;
            case "clipPath":
                ((U) this.mViewManager).setClipPath(t10, obj != null ? (String) obj : null);
                break;
            case "clipRule":
                ((U) this.mViewManager).setClipRule(t10, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case "display":
                ((U) this.mViewManager).setDisplay(t10, obj != null ? (String) obj : null);
                break;
            case "responsible":
                ((U) this.mViewManager).setResponsible(t10, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            default:
                super.b(t10, str, obj);
                break;
        }
    }
}
