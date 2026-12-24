package N6;

import N6.InterfaceC0918d;
import android.view.View;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.uimanager.AbstractC1951f;
import com.facebook.react.uimanager.BaseViewManager;

/* JADX INFO: renamed from: N6.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AndroidProgressBarManagerDelegate.java */
/* JADX INFO: loaded from: classes2.dex */
public class C0916c<T extends View, U extends BaseViewManager<T, ? extends com.facebook.react.uimanager.T> & InterfaceC0918d<T>> extends AbstractC1951f<T, U> {
    /* JADX WARN: Incorrect types in method signature: (TU;)V */
    public C0916c(BaseViewManager baseViewManager) {
        super(baseViewManager);
    }

    @Override // com.facebook.react.uimanager.AbstractC1951f, com.facebook.react.uimanager.T0
    public void b(T t10, String str, Object obj) {
        str.hashCode();
        switch (str) {
            case "progress":
                ((InterfaceC0918d) this.mViewManager).setProgress(t10, obj == null ? 0.0d : ((Double) obj).doubleValue());
                break;
            case "testID":
                ((InterfaceC0918d) this.mViewManager).setTestID(t10, obj == null ? "" : (String) obj);
                break;
            case "typeAttr":
                ((InterfaceC0918d) this.mViewManager).setTypeAttr(t10, obj != null ? (String) obj : null);
                break;
            case "color":
                ((InterfaceC0918d) this.mViewManager).setColor(t10, ColorPropConverter.getColor(obj, t10.getContext()));
                break;
            case "indeterminate":
                ((InterfaceC0918d) this.mViewManager).setIndeterminate(t10, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "animating":
                ((InterfaceC0918d) this.mViewManager).setAnimating(t10, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case "styleAttr":
                ((InterfaceC0918d) this.mViewManager).setStyleAttr(t10, obj != null ? (String) obj : null);
                break;
            default:
                super.b(t10, str, obj);
                break;
        }
    }
}
