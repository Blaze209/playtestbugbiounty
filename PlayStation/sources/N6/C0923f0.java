package N6;

import N6.InterfaceC0925g0;
import android.view.View;
import com.facebook.react.bridge.DynamicFromObject;
import com.facebook.react.uimanager.AbstractC1951f;
import com.facebook.react.uimanager.BaseViewManager;

/* JADX INFO: renamed from: N6.f0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: RNSVGFeGaussianBlurManagerDelegate.java */
/* JADX INFO: loaded from: classes2.dex */
public class C0923f0<T extends View, U extends BaseViewManager<T, ? extends com.facebook.react.uimanager.T> & InterfaceC0925g0<T>> extends AbstractC1951f<T, U> {
    /* JADX WARN: Incorrect types in method signature: (TU;)V */
    public C0923f0(BaseViewManager baseViewManager) {
        super(baseViewManager);
    }

    @Override // com.facebook.react.uimanager.AbstractC1951f, com.facebook.react.uimanager.T0
    public void b(T t10, String str, Object obj) {
        str.hashCode();
        switch (str) {
            case "height":
                ((InterfaceC0925g0) this.mViewManager).setHeight(t10, new DynamicFromObject(obj));
                break;
            case "result":
                ((InterfaceC0925g0) this.mViewManager).setResult(t10, obj != null ? (String) obj : null);
                break;
            case "x":
                ((InterfaceC0925g0) this.mViewManager).setX(t10, new DynamicFromObject(obj));
                break;
            case "y":
                ((InterfaceC0925g0) this.mViewManager).setY(t10, new DynamicFromObject(obj));
                break;
            case "in1":
                ((InterfaceC0925g0) this.mViewManager).setIn1(t10, obj != null ? (String) obj : null);
                break;
            case "width":
                ((InterfaceC0925g0) this.mViewManager).setWidth(t10, new DynamicFromObject(obj));
                break;
            case "edgeMode":
                ((InterfaceC0925g0) this.mViewManager).setEdgeMode(t10, (String) obj);
                break;
            case "stdDeviationX":
                ((InterfaceC0925g0) this.mViewManager).setStdDeviationX(t10, obj != null ? ((Double) obj).floatValue() : 0.0f);
                break;
            case "stdDeviationY":
                ((InterfaceC0925g0) this.mViewManager).setStdDeviationY(t10, obj != null ? ((Double) obj).floatValue() : 0.0f);
                break;
            default:
                super.b(t10, str, obj);
                break;
        }
    }
}
