package N6;

import N6.InterfaceC0913a0;
import android.view.View;
import com.facebook.react.bridge.DynamicFromObject;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.uimanager.AbstractC1951f;
import com.facebook.react.uimanager.BaseViewManager;

/* JADX INFO: compiled from: RNSVGFeColorMatrixManagerDelegate.java */
/* JADX INFO: loaded from: classes2.dex */
public class Z<T extends View, U extends BaseViewManager<T, ? extends com.facebook.react.uimanager.T> & InterfaceC0913a0<T>> extends AbstractC1951f<T, U> {
    /* JADX WARN: Incorrect types in method signature: (TU;)V */
    public Z(BaseViewManager baseViewManager) {
        super(baseViewManager);
    }

    @Override // com.facebook.react.uimanager.AbstractC1951f, com.facebook.react.uimanager.T0
    public void b(T t10, String str, Object obj) {
        str.hashCode();
        switch (str) {
            case "height":
                ((InterfaceC0913a0) this.mViewManager).setHeight(t10, new DynamicFromObject(obj));
                break;
            case "result":
                ((InterfaceC0913a0) this.mViewManager).setResult(t10, obj != null ? (String) obj : null);
                break;
            case "values":
                ((InterfaceC0913a0) this.mViewManager).setValues(t10, (ReadableArray) obj);
                break;
            case "x":
                ((InterfaceC0913a0) this.mViewManager).setX(t10, new DynamicFromObject(obj));
                break;
            case "y":
                ((InterfaceC0913a0) this.mViewManager).setY(t10, new DynamicFromObject(obj));
                break;
            case "in1":
                ((InterfaceC0913a0) this.mViewManager).setIn1(t10, obj != null ? (String) obj : null);
                break;
            case "type":
                ((InterfaceC0913a0) this.mViewManager).setType(t10, (String) obj);
                break;
            case "width":
                ((InterfaceC0913a0) this.mViewManager).setWidth(t10, new DynamicFromObject(obj));
                break;
            default:
                super.b(t10, str, obj);
                break;
        }
    }
}
