package N6;

import android.view.View;
import com.facebook.react.bridge.ReadableArray;

/* JADX INFO: compiled from: RNSVGDefsManagerInterface.java */
/* JADX INFO: loaded from: classes2.dex */
public interface U<T extends View> {
    void setClipPath(T t10, String str);

    void setClipRule(T t10, int i10);

    void setDisplay(T t10, String str);

    void setMarkerEnd(T t10, String str);

    void setMarkerMid(T t10, String str);

    void setMarkerStart(T t10, String str);

    void setMask(T t10, String str);

    void setMatrix(T t10, ReadableArray readableArray);

    void setName(T t10, String str);

    void setPointerEvents(T t10, String str);

    void setResponsible(T t10, boolean z10);
}
