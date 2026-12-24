package N6;

import N6.X0;
import android.view.View;
import com.facebook.react.uimanager.AbstractC1951f;
import com.facebook.react.uimanager.BaseViewManager;

/* JADX INFO: compiled from: UnimplementedNativeViewManagerDelegate.java */
/* JADX INFO: loaded from: classes2.dex */
public class W0<T extends View, U extends BaseViewManager<T, ? extends com.facebook.react.uimanager.T> & X0<T>> extends AbstractC1951f<T, U> {
    /* JADX WARN: Incorrect types in method signature: (TU;)V */
    public W0(BaseViewManager baseViewManager) {
        super(baseViewManager);
    }

    @Override // com.facebook.react.uimanager.AbstractC1951f, com.facebook.react.uimanager.T0
    public void b(T t10, String str, Object obj) {
        str.hashCode();
        if (str.equals("name")) {
            ((X0) this.mViewManager).setName(t10, obj == null ? "" : (String) obj);
        } else {
            super.b(t10, str, obj);
        }
    }
}
