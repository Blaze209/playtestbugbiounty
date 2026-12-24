package N6;

import N6.InterfaceC0922f;
import android.view.View;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.uimanager.AbstractC1951f;
import com.facebook.react.uimanager.BaseViewManager;

/* JADX INFO: renamed from: N6.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AndroidSwipeRefreshLayoutManagerDelegate.java */
/* JADX INFO: loaded from: classes2.dex */
public class C0920e<T extends View, U extends BaseViewManager<T, ? extends com.facebook.react.uimanager.T> & InterfaceC0922f<T>> extends AbstractC1951f<T, U> {
    /* JADX WARN: Incorrect types in method signature: (TU;)V */
    public C0920e(BaseViewManager baseViewManager) {
        super(baseViewManager);
    }

    @Override // com.facebook.react.uimanager.AbstractC1951f, com.facebook.react.uimanager.T0
    public void a(T t10, String str, ReadableArray readableArray) {
        str.hashCode();
        if (str.equals("setNativeRefreshing")) {
            ((InterfaceC0922f) this.mViewManager).setNativeRefreshing(t10, readableArray.getBoolean(0));
        }
    }

    @Override // com.facebook.react.uimanager.AbstractC1951f, com.facebook.react.uimanager.T0
    public void b(T t10, String str, Object obj) {
        str.hashCode();
        switch (str) {
            case "enabled":
                ((InterfaceC0922f) this.mViewManager).setEnabled(t10, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case "colors":
                ((InterfaceC0922f) this.mViewManager).setColors(t10, (ReadableArray) obj);
                break;
            case "progressBackgroundColor":
                ((InterfaceC0922f) this.mViewManager).setProgressBackgroundColor(t10, ColorPropConverter.getColor(obj, t10.getContext()));
                break;
            case "progressViewOffset":
                ((InterfaceC0922f) this.mViewManager).setProgressViewOffset(t10, obj == null ? 0.0f : ((Double) obj).floatValue());
                break;
            case "refreshing":
                ((InterfaceC0922f) this.mViewManager).setRefreshing(t10, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "size":
                ((InterfaceC0922f) this.mViewManager).setSize(t10, (String) obj);
                break;
            default:
                super.b(t10, str, obj);
                break;
        }
    }
}
