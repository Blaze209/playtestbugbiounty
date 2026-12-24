package N6;

import N6.InterfaceC0938n;
import android.view.View;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.uimanager.AbstractC1951f;
import com.facebook.react.uimanager.BaseViewManager;

/* JADX INFO: renamed from: N6.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DebuggingOverlayManagerDelegate.java */
/* JADX INFO: loaded from: classes2.dex */
public class C0936m<T extends View, U extends BaseViewManager<T, ? extends com.facebook.react.uimanager.T> & InterfaceC0938n<T>> extends AbstractC1951f<T, U> {
    /* JADX WARN: Incorrect types in method signature: (TU;)V */
    public C0936m(BaseViewManager baseViewManager) {
        super(baseViewManager);
    }

    @Override // com.facebook.react.uimanager.AbstractC1951f, com.facebook.react.uimanager.T0
    public void a(T t10, String str, ReadableArray readableArray) {
        str.hashCode();
        switch (str) {
            case "clearElementsHighlights":
                ((InterfaceC0938n) this.mViewManager).clearElementsHighlights(t10);
                break;
            case "highlightTraceUpdates":
                ((InterfaceC0938n) this.mViewManager).highlightTraceUpdates(t10, readableArray.getArray(0));
                break;
            case "highlightElements":
                ((InterfaceC0938n) this.mViewManager).highlightElements(t10, readableArray.getArray(0));
                break;
        }
    }

    @Override // com.facebook.react.uimanager.AbstractC1951f, com.facebook.react.uimanager.T0
    public void b(T t10, String str, Object obj) {
        super.b(t10, str, obj);
    }
}
