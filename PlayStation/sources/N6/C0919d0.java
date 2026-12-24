package N6;

import N6.InterfaceC0921e0;
import android.view.View;
import com.facebook.react.bridge.DynamicFromObject;
import com.facebook.react.uimanager.AbstractC1951f;
import com.facebook.react.uimanager.BaseViewManager;

/* JADX INFO: renamed from: N6.d0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: RNSVGFeFloodManagerDelegate.java */
/* JADX INFO: loaded from: classes2.dex */
public class C0919d0<T extends View, U extends BaseViewManager<T, ? extends com.facebook.react.uimanager.T> & InterfaceC0921e0<T>> extends AbstractC1951f<T, U> {
    /* JADX WARN: Incorrect types in method signature: (TU;)V */
    public C0919d0(BaseViewManager baseViewManager) {
        super(baseViewManager);
    }

    @Override // com.facebook.react.uimanager.AbstractC1951f, com.facebook.react.uimanager.T0
    public void b(T t10, String str, Object obj) {
        str.hashCode();
        switch (str) {
            case "floodColor":
                ((InterfaceC0921e0) this.mViewManager).setFloodColor(t10, new DynamicFromObject(obj));
                break;
            case "height":
                ((InterfaceC0921e0) this.mViewManager).setHeight(t10, new DynamicFromObject(obj));
                break;
            case "floodOpacity":
                ((InterfaceC0921e0) this.mViewManager).setFloodOpacity(t10, obj == null ? 1.0f : ((Double) obj).floatValue());
                break;
            case "result":
                ((InterfaceC0921e0) this.mViewManager).setResult(t10, obj == null ? null : (String) obj);
                break;
            case "x":
                ((InterfaceC0921e0) this.mViewManager).setX(t10, new DynamicFromObject(obj));
                break;
            case "y":
                ((InterfaceC0921e0) this.mViewManager).setY(t10, new DynamicFromObject(obj));
                break;
            case "width":
                ((InterfaceC0921e0) this.mViewManager).setWidth(t10, new DynamicFromObject(obj));
                break;
            default:
                super.b(t10, str, obj);
                break;
        }
    }
}
