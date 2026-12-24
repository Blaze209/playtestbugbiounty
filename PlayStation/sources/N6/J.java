package N6;

import N6.K;
import android.view.View;
import com.facebook.react.uimanager.AbstractC1951f;
import com.facebook.react.uimanager.BaseViewManager;

/* JADX INFO: compiled from: RNSScreenStackHeaderSubviewManagerDelegate.java */
/* JADX INFO: loaded from: classes2.dex */
public class J<T extends View, U extends BaseViewManager<T, ? extends com.facebook.react.uimanager.T> & K<T>> extends AbstractC1951f<T, U> {
    /* JADX WARN: Incorrect types in method signature: (TU;)V */
    public J(BaseViewManager baseViewManager) {
        super(baseViewManager);
    }

    @Override // com.facebook.react.uimanager.AbstractC1951f, com.facebook.react.uimanager.T0
    public void b(T t10, String str, Object obj) {
        str.hashCode();
        if (str.equals("type")) {
            ((K) this.mViewManager).setType(t10, (String) obj);
        } else {
            super.b(t10, str, obj);
        }
    }
}
