package N6;

import N6.InterfaceC0917c0;
import android.view.View;
import com.facebook.react.bridge.DynamicFromObject;
import com.facebook.react.uimanager.AbstractC1951f;
import com.facebook.react.uimanager.BaseViewManager;

/* JADX INFO: renamed from: N6.b0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: RNSVGFeCompositeManagerDelegate.java */
/* JADX INFO: loaded from: classes2.dex */
public class C0915b0<T extends View, U extends BaseViewManager<T, ? extends com.facebook.react.uimanager.T> & InterfaceC0917c0<T>> extends AbstractC1951f<T, U> {
    /* JADX WARN: Incorrect types in method signature: (TU;)V */
    public C0915b0(BaseViewManager baseViewManager) {
        super(baseViewManager);
    }

    @Override // com.facebook.react.uimanager.AbstractC1951f, com.facebook.react.uimanager.T0
    public void b(T t10, String str, Object obj) {
        str.hashCode();
        switch (str) {
            case "height":
                ((InterfaceC0917c0) this.mViewManager).setHeight(t10, new DynamicFromObject(obj));
                break;
            case "result":
                ((InterfaceC0917c0) this.mViewManager).setResult(t10, obj != null ? (String) obj : null);
                break;
            case "x":
                ((InterfaceC0917c0) this.mViewManager).setX(t10, new DynamicFromObject(obj));
                break;
            case "y":
                ((InterfaceC0917c0) this.mViewManager).setY(t10, new DynamicFromObject(obj));
                break;
            case "k1":
                ((InterfaceC0917c0) this.mViewManager).setK1(t10, obj != null ? ((Double) obj).floatValue() : 0.0f);
                break;
            case "k2":
                ((InterfaceC0917c0) this.mViewManager).setK2(t10, obj != null ? ((Double) obj).floatValue() : 0.0f);
                break;
            case "k3":
                ((InterfaceC0917c0) this.mViewManager).setK3(t10, obj != null ? ((Double) obj).floatValue() : 0.0f);
                break;
            case "k4":
                ((InterfaceC0917c0) this.mViewManager).setK4(t10, obj != null ? ((Double) obj).floatValue() : 0.0f);
                break;
            case "in1":
                ((InterfaceC0917c0) this.mViewManager).setIn1(t10, obj != null ? (String) obj : null);
                break;
            case "in2":
                ((InterfaceC0917c0) this.mViewManager).setIn2(t10, obj != null ? (String) obj : null);
                break;
            case "width":
                ((InterfaceC0917c0) this.mViewManager).setWidth(t10, new DynamicFromObject(obj));
                break;
            case "operator1":
                ((InterfaceC0917c0) this.mViewManager).setOperator1(t10, (String) obj);
                break;
            default:
                super.b(t10, str, obj);
                break;
        }
    }
}
