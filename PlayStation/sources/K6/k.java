package K6;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.Shader;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;

/* JADX INFO: compiled from: Gradient.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001:\u0001\u000bB\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u000f\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u000eR\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"LK6/k;", "", "Lcom/facebook/react/bridge/ReadableMap;", "gradient", "Landroid/content/Context;", "context", "<init>", "(Lcom/facebook/react/bridge/ReadableMap;Landroid/content/Context;)V", "Landroid/graphics/Rect;", "bounds", "Landroid/graphics/Shader;", "a", "(Landroid/graphics/Rect;)Landroid/graphics/Shader;", "LK6/k$a;", "LK6/k$a;", "type", "LK6/l;", "b", "LK6/l;", "linearGradient", "ReactAndroid_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final a type;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final l linearGradient;

    /* JADX INFO: compiled from: Gradient.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"LK6/k$a;", "", "<init>", "(Ljava/lang/String;I)V", "q", "ReactAndroid_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private enum a {
        LINEAR_GRADIENT;


        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private static final /* synthetic */ EnumEntries f4959v = p382yc.a.a(b());
    }

    /* JADX INFO: compiled from: Gradient.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f4960a;

        static {
            int[] iArr = new int[a.values().length];
            try {
                iArr[a.LINEAR_GRADIENT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f4960a = iArr;
        }
    }

    public k(ReadableMap readableMap, Context context) {
        kotlin.jvm.internal.l.g(context, "context");
        if (readableMap == null) {
            throw new IllegalArgumentException("Gradient cannot be null");
        }
        String string = readableMap.getString("type");
        if (!kotlin.jvm.internal.l.c(string, "linearGradient")) {
            throw new IllegalArgumentException("Unsupported gradient type: " + string);
        }
        this.type = a.LINEAR_GRADIENT;
        ReadableMap map = readableMap.getMap("direction");
        if (map == null) {
            throw new IllegalArgumentException("Gradient must have direction");
        }
        ReadableArray array = readableMap.getArray("colorStops");
        if (array == null) {
            throw new IllegalArgumentException("Invalid colorStops array");
        }
        int size = array.size();
        int[] iArr = new int[size];
        float[] fArr = new float[size];
        for (int i10 = 0; i10 < size; i10++) {
            ReadableMap map2 = array.getMap(i10);
            if (map2 != null) {
                Integer color = map2.getType("color") == ReadableType.Map ? ColorPropConverter.getColor(map2.getMap("color"), context) : Integer.valueOf(map2.getInt("color"));
                kotlin.jvm.internal.l.d(color);
                iArr[i10] = color.intValue();
                fArr[i10] = (float) map2.getDouble("position");
            }
        }
        this.linearGradient = new l(map, iArr, fArr);
    }

    public final Shader a(Rect bounds) {
        kotlin.jvm.internal.l.g(bounds, "bounds");
        if (b.f4960a[this.type.ordinal()] == 1) {
            return this.linearGradient.c(bounds.width(), bounds.height());
        }
        throw new p262qc.l();
    }
}
