package N6;

import N6.Y;
import android.view.View;
import com.facebook.react.bridge.DynamicFromObject;
import com.facebook.react.uimanager.AbstractC1951f;
import com.facebook.react.uimanager.BaseViewManager;

/* JADX INFO: compiled from: RNSVGFeBlendManagerDelegate.java */
/* JADX INFO: loaded from: classes2.dex */
public class X<T extends View, U extends BaseViewManager<T, ? extends com.facebook.react.uimanager.T> & Y<T>> extends AbstractC1951f<T, U> {
    /* JADX WARN: Incorrect types in method signature: (TU;)V */
    public X(BaseViewManager baseViewManager) {
        super(baseViewManager);
    }

    @Override // com.facebook.react.uimanager.AbstractC1951f, com.facebook.react.uimanager.T0
    public void b(T t10, String str, Object obj) {
        str.hashCode();
        switch (str) {
            case "height":
                ((Y) this.mViewManager).setHeight(t10, new DynamicFromObject(obj));
                break;
            case "result":
                ((Y) this.mViewManager).setResult(t10, obj != null ? (String) obj : null);
                break;
            case "x":
                ((Y) this.mViewManager).setX(t10, new DynamicFromObject(obj));
                break;
            case "y":
                ((Y) this.mViewManager).setY(t10, new DynamicFromObject(obj));
                break;
            case "in1":
                ((Y) this.mViewManager).setIn1(t10, obj != null ? (String) obj : null);
                break;
            case "in2":
                ((Y) this.mViewManager).setIn2(t10, obj != null ? (String) obj : null);
                break;
            case "mode":
                ((Y) this.mViewManager).setMode(t10, (String) obj);
                break;
            case "width":
                ((Y) this.mViewManager).setWidth(t10, new DynamicFromObject(obj));
                break;
            default:
                super.b(t10, str, obj);
                break;
        }
    }
}
