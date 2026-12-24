package N6;

import N6.InterfaceC0934l;
import android.view.View;
import com.facebook.react.uimanager.AbstractC1951f;
import com.facebook.react.uimanager.BaseViewManager;

/* JADX INFO: renamed from: N6.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CellContainerManagerDelegate.java */
/* JADX INFO: loaded from: classes2.dex */
public class C0932k<T extends View, U extends BaseViewManager<T, ? extends com.facebook.react.uimanager.T> & InterfaceC0934l<T>> extends AbstractC1951f<T, U> {
    /* JADX WARN: Incorrect types in method signature: (TU;)V */
    public C0932k(BaseViewManager baseViewManager) {
        super(baseViewManager);
    }

    @Override // com.facebook.react.uimanager.AbstractC1951f, com.facebook.react.uimanager.T0
    public void b(T t10, String str, Object obj) {
        str.hashCode();
        if (str.equals("index")) {
            ((InterfaceC0934l) this.mViewManager).setIndex(t10, obj == null ? 0 : ((Double) obj).intValue());
        } else {
            super.b(t10, str, obj);
        }
    }
}
