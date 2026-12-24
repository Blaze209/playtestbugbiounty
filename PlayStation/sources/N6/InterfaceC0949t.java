package N6;

import android.view.View;
import com.facebook.react.bridge.ReadableArray;

/* JADX INFO: renamed from: N6.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: RNCAndroidDropdownPickerManagerInterface.java */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC0949t<T extends View> {
    void blur(T t10);

    void focus(T t10);

    void setColor(T t10, Integer num);

    void setDropdownIconColor(T t10, int i10);

    void setDropdownIconRippleColor(T t10, int i10);

    void setEnabled(T t10, boolean z10);

    void setItems(T t10, ReadableArray readableArray);

    void setNativeSelected(T t10, int i10);

    void setNumberOfLines(T t10, int i10);

    void setPrompt(T t10, String str);

    void setSelected(T t10, int i10);
}
