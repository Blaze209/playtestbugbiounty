package N6;

import N6.InterfaceC0937m0;
import android.view.View;
import com.facebook.react.bridge.DynamicFromObject;
import com.facebook.react.uimanager.AbstractC1951f;
import com.facebook.react.uimanager.BaseViewManager;

/* JADX INFO: renamed from: N6.l0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: RNSVGFilterManagerDelegate.java */
/* JADX INFO: loaded from: classes2.dex */
public class C0935l0<T extends View, U extends BaseViewManager<T, ? extends com.facebook.react.uimanager.T> & InterfaceC0937m0<T>> extends AbstractC1951f<T, U> {
    /* JADX WARN: Incorrect types in method signature: (TU;)V */
    public C0935l0(BaseViewManager baseViewManager) {
        super(baseViewManager);
    }

    @Override // com.facebook.react.uimanager.AbstractC1951f, com.facebook.react.uimanager.T0
    public void b(T t10, String str, Object obj) {
        str.hashCode();
        switch (str) {
            case "primitiveUnits":
                ((InterfaceC0937m0) this.mViewManager).setPrimitiveUnits(t10, (String) obj);
                break;
            case "height":
                ((InterfaceC0937m0) this.mViewManager).setHeight(t10, new DynamicFromObject(obj));
                break;
            case "filterUnits":
                ((InterfaceC0937m0) this.mViewManager).setFilterUnits(t10, (String) obj);
                break;
            case "x":
                ((InterfaceC0937m0) this.mViewManager).setX(t10, new DynamicFromObject(obj));
                break;
            case "y":
                ((InterfaceC0937m0) this.mViewManager).setY(t10, new DynamicFromObject(obj));
                break;
            case "name":
                ((InterfaceC0937m0) this.mViewManager).setName(t10, obj == null ? null : (String) obj);
                break;
            case "width":
                ((InterfaceC0937m0) this.mViewManager).setWidth(t10, new DynamicFromObject(obj));
                break;
            default:
                super.b(t10, str, obj);
                break;
        }
    }
}
