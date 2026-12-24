package W9;

import android.util.Size;
import kotlin.Metadata;

/* JADX INFO: compiled from: Size+aspectRatio.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\"\u0015\u0010\u0004\u001a\u00020\u0001*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Landroid/util/Size;", "", "a", "(Landroid/util/Size;)F", "aspectRatio", "react-native-vision-camera_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class l {
    public static final float a(Size size) {
        kotlin.jvm.internal.l.g(size, "<this>");
        return size.getWidth() / size.getHeight();
    }
}
