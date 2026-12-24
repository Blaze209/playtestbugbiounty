package N6;

import N6.InterfaceC0914b;
import android.view.View;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.uimanager.AbstractC1951f;
import com.facebook.react.uimanager.BaseViewManager;
import com.facebook.react.views.drawer.ReactDrawerLayoutManager;

/* JADX INFO: renamed from: N6.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AndroidDrawerLayoutManagerDelegate.java */
/* JADX INFO: loaded from: classes2.dex */
public class C0912a<T extends View, U extends BaseViewManager<T, ? extends com.facebook.react.uimanager.T> & InterfaceC0914b<T>> extends AbstractC1951f<T, U> {
    /* JADX WARN: Incorrect types in method signature: (TU;)V */
    public C0912a(BaseViewManager baseViewManager) {
        super(baseViewManager);
    }

    @Override // com.facebook.react.uimanager.AbstractC1951f, com.facebook.react.uimanager.T0
    public void a(T t10, String str, ReadableArray readableArray) {
        str.hashCode();
        if (str.equals(ReactDrawerLayoutManager.COMMAND_CLOSE_DRAWER)) {
            ((InterfaceC0914b) this.mViewManager).closeDrawer(t10);
        } else if (str.equals(ReactDrawerLayoutManager.COMMAND_OPEN_DRAWER)) {
            ((InterfaceC0914b) this.mViewManager).openDrawer(t10);
        }
    }

    @Override // com.facebook.react.uimanager.AbstractC1951f, com.facebook.react.uimanager.T0
    public void b(T t10, String str, Object obj) {
        str.hashCode();
        switch (str) {
            case "statusBarBackgroundColor":
                ((InterfaceC0914b) this.mViewManager).setStatusBarBackgroundColor(t10, ColorPropConverter.getColor(obj, t10.getContext()));
                break;
            case "drawerBackgroundColor":
                ((InterfaceC0914b) this.mViewManager).setDrawerBackgroundColor(t10, ColorPropConverter.getColor(obj, t10.getContext()));
                break;
            case "keyboardDismissMode":
                ((InterfaceC0914b) this.mViewManager).setKeyboardDismissMode(t10, (String) obj);
                break;
            case "drawerWidth":
                ((InterfaceC0914b) this.mViewManager).setDrawerWidth(t10, obj == null ? null : Float.valueOf(((Double) obj).floatValue()));
                break;
            case "drawerPosition":
                ((InterfaceC0914b) this.mViewManager).setDrawerPosition(t10, (String) obj);
                break;
            case "drawerLockMode":
                ((InterfaceC0914b) this.mViewManager).setDrawerLockMode(t10, (String) obj);
                break;
            default:
                super.b(t10, str, obj);
                break;
        }
    }
}
