package N6;

import N6.InterfaceC0930j;
import android.view.View;
import com.facebook.react.uimanager.AbstractC1951f;
import com.facebook.react.uimanager.BaseViewManager;

/* JADX INFO: renamed from: N6.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoLayoutViewManagerDelegate.java */
/* JADX INFO: loaded from: classes2.dex */
public class C0928i<T extends View, U extends BaseViewManager<T, ? extends com.facebook.react.uimanager.T> & InterfaceC0930j<T>> extends AbstractC1951f<T, U> {
    /* JADX WARN: Incorrect types in method signature: (TU;)V */
    public C0928i(BaseViewManager baseViewManager) {
        super(baseViewManager);
    }

    @Override // com.facebook.react.uimanager.AbstractC1951f, com.facebook.react.uimanager.T0
    public void b(T t10, String str, Object obj) {
        str.hashCode();
        switch (str) {
            case "disableAutoLayout":
                ((InterfaceC0930j) this.mViewManager).setDisableAutoLayout(t10, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "enableInstrumentation":
                ((InterfaceC0930j) this.mViewManager).setEnableInstrumentation(t10, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "scrollOffset":
                ((InterfaceC0930j) this.mViewManager).setScrollOffset(t10, obj != null ? ((Double) obj).doubleValue() : 0.0d);
                break;
            case "horizontal":
                ((InterfaceC0930j) this.mViewManager).setHorizontal(t10, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "renderAheadOffset":
                ((InterfaceC0930j) this.mViewManager).setRenderAheadOffset(t10, obj != null ? ((Double) obj).doubleValue() : 0.0d);
                break;
            case "windowSize":
                ((InterfaceC0930j) this.mViewManager).setWindowSize(t10, obj != null ? ((Double) obj).doubleValue() : 0.0d);
                break;
            default:
                super.b(t10, str, obj);
                break;
        }
    }
}
