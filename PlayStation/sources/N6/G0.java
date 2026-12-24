package N6;

import android.view.View;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReadableArray;

/* JADX INFO: compiled from: RNSVGRadialGradientManagerInterface.java */
/* JADX INFO: loaded from: classes2.dex */
public interface G0<T extends View> {
    void setClipPath(T t10, String str);

    void setClipRule(T t10, int i10);

    void setCx(T t10, Dynamic dynamic);

    void setCy(T t10, Dynamic dynamic);

    void setDisplay(T t10, String str);

    void setFx(T t10, Dynamic dynamic);

    void setFy(T t10, Dynamic dynamic);

    void setGradient(T t10, ReadableArray readableArray);

    void setGradientTransform(T t10, ReadableArray readableArray);

    void setGradientUnits(T t10, int i10);

    void setMarkerEnd(T t10, String str);

    void setMarkerMid(T t10, String str);

    void setMarkerStart(T t10, String str);

    void setMask(T t10, String str);

    void setMatrix(T t10, ReadableArray readableArray);

    void setName(T t10, String str);

    void setPointerEvents(T t10, String str);

    void setResponsible(T t10, boolean z10);

    void setRx(T t10, Dynamic dynamic);

    void setRy(T t10, Dynamic dynamic);
}
