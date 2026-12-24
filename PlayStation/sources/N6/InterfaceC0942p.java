package N6;

import android.view.View;
import com.facebook.react.bridge.ReadableArray;

/* JADX INFO: renamed from: N6.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ModalHostViewManagerInterface.java */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC0942p<T extends View> {
    void setAnimated(T t10, boolean z10);

    void setAnimationType(T t10, String str);

    void setHardwareAccelerated(T t10, boolean z10);

    void setIdentifier(T t10, int i10);

    void setNavigationBarTranslucent(T t10, boolean z10);

    void setPresentationStyle(T t10, String str);

    void setStatusBarTranslucent(T t10, boolean z10);

    void setSupportedOrientations(T t10, ReadableArray readableArray);

    void setTransparent(T t10, boolean z10);

    void setVisible(T t10, boolean z10);
}
