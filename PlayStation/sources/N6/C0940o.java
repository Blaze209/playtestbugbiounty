package N6;

import N6.InterfaceC0942p;
import android.view.View;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.uimanager.AbstractC1951f;
import com.facebook.react.uimanager.BaseViewManager;

/* JADX INFO: renamed from: N6.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ModalHostViewManagerDelegate.java */
/* JADX INFO: loaded from: classes2.dex */
public class C0940o<T extends View, U extends BaseViewManager<T, ? extends com.facebook.react.uimanager.T> & InterfaceC0942p<T>> extends AbstractC1951f<T, U> {
    /* JADX WARN: Incorrect types in method signature: (TU;)V */
    public C0940o(BaseViewManager baseViewManager) {
        super(baseViewManager);
    }

    @Override // com.facebook.react.uimanager.AbstractC1951f, com.facebook.react.uimanager.T0
    public void b(T t10, String str, Object obj) {
        str.hashCode();
        switch (str) {
            case "presentationStyle":
                ((InterfaceC0942p) this.mViewManager).setPresentationStyle(t10, (String) obj);
                break;
            case "supportedOrientations":
                ((InterfaceC0942p) this.mViewManager).setSupportedOrientations(t10, (ReadableArray) obj);
                break;
            case "transparent":
                ((InterfaceC0942p) this.mViewManager).setTransparent(t10, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "identifier":
                ((InterfaceC0942p) this.mViewManager).setIdentifier(t10, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case "statusBarTranslucent":
                ((InterfaceC0942p) this.mViewManager).setStatusBarTranslucent(t10, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "animated":
                ((InterfaceC0942p) this.mViewManager).setAnimated(t10, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "visible":
                ((InterfaceC0942p) this.mViewManager).setVisible(t10, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "navigationBarTranslucent":
                ((InterfaceC0942p) this.mViewManager).setNavigationBarTranslucent(t10, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "hardwareAccelerated":
                ((InterfaceC0942p) this.mViewManager).setHardwareAccelerated(t10, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "animationType":
                ((InterfaceC0942p) this.mViewManager).setAnimationType(t10, (String) obj);
                break;
            default:
                super.b(t10, str, obj);
                break;
        }
    }
}
