package K6;

import android.graphics.LinearGradient;
import android.graphics.Shader;
import com.facebook.react.bridge.ReadableMap;
import com.rnlineargradient.LinearGradientManager;
import com.swmansion.reanimated.layoutReanimation.Snapshot;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: LinearGradient.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u0014\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0014B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ'\u0010\u000f\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J3\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u00132\u0006\u0010\u0011\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u0017\u001a\u00020\u00162\u0006\u0010\r\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\u0012¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0019R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u001aR\u0014\u0010\u001d\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u001c¨\u0006\u001e"}, d2 = {"LK6/l;", "", "Lcom/facebook/react/bridge/ReadableMap;", "directionMap", "", LinearGradientManager.PROP_COLORS, "", "positions", "<init>", "(Lcom/facebook/react/bridge/ReadableMap;[I[F)V", "LK6/l$a$c;", "keyword", "", Snapshot.WIDTH, Snapshot.HEIGHT, "b", "(LK6/l$a$c;DD)D", LinearGradientManager.PROP_ANGLE, "", "Lqc/n;", "a", "(DFF)Lqc/n;", "Landroid/graphics/Shader;", "c", "(FF)Landroid/graphics/Shader;", "[I", "[F", "LK6/l$a;", "LK6/l$a;", "direction", "ReactAndroid_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final int[] colors;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final float[] positions;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final a direction;

    /* JADX INFO: compiled from: LinearGradient.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b2\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0007\b¨\u0006\t"}, d2 = {"LK6/l$a;", "", "<init>", "()V", "a", "c", "b", "LK6/l$a$a;", "LK6/l$a$b;", "ReactAndroid_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static abstract class a {

        /* JADX INFO: renamed from: K6.l$a$a, reason: collision with other inner class name and from toString */
        /* JADX INFO: compiled from: LinearGradient.kt */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"LK6/l$a$a;", "LK6/l$a;", "", "value", "<init>", "(D)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "D", "()D", "ReactAndroid_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final /* data */ class Angle extends a {

            /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
            private final double value;

            public Angle(double d10) {
                super(null);
                this.value = d10;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final double getValue() {
                return this.value;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Angle) && Double.compare(this.value, ((Angle) other).value) == 0;
            }

            public int hashCode() {
                return Double.hashCode(this.value);
            }

            public String toString() {
                return "Angle(value=" + this.value + ")";
            }
        }

        /* JADX INFO: renamed from: K6.l$a$b, reason: from toString */
        /* JADX INFO: compiled from: LinearGradient.kt */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"LK6/l$a$b;", "LK6/l$a;", "LK6/l$a$c;", "value", "<init>", "(LK6/l$a$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "LK6/l$a$c;", "()LK6/l$a$c;", "ReactAndroid_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final /* data */ class Keyword extends a {

            /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
            private final c value;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Keyword(c value) {
                super(null);
                kotlin.jvm.internal.l.g(value, "value");
                this.value = value;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final c getValue() {
                return this.value;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Keyword) && this.value == ((Keyword) other).value;
            }

            public int hashCode() {
                return this.value.hashCode();
            }

            public String toString() {
                return "Keyword(value=" + this.value + ")";
            }
        }

        /* JADX INFO: compiled from: LinearGradient.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"LK6/l$a$c;", "", "<init>", "(Ljava/lang/String;I)V", "q", "u", "v", "w", "ReactAndroid_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public enum c {
            TO_TOP_RIGHT,
            TO_BOTTOM_RIGHT,
            TO_TOP_LEFT,
            TO_BOTTOM_LEFT;


            /* JADX INFO: renamed from: y, reason: collision with root package name */
            private static final /* synthetic */ EnumEntries f4971y = p382yc.a.a(b());
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: compiled from: LinearGradient.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f4972a;

        static {
            int[] iArr = new int[a.c.values().length];
            try {
                iArr[a.c.TO_TOP_RIGHT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[a.c.TO_BOTTOM_RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[a.c.TO_TOP_LEFT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[a.c.TO_BOTTOM_LEFT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f4972a = iArr;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public l(ReadableMap directionMap, int[] colors, float[] positions) {
        a.c cVar;
        a keyword;
        kotlin.jvm.internal.l.g(directionMap, "directionMap");
        kotlin.jvm.internal.l.g(colors, "colors");
        kotlin.jvm.internal.l.g(positions, "positions");
        this.colors = colors;
        this.positions = positions;
        String string = directionMap.getString("type");
        if (!kotlin.jvm.internal.l.c(string, LinearGradientManager.PROP_ANGLE)) {
            if (!kotlin.jvm.internal.l.c(string, "keyword")) {
                throw new IllegalArgumentException("Invalid direction type: " + string);
            }
            String string2 = directionMap.getString("value");
            if (string2 != null) {
                switch (string2.hashCode()) {
                    case -1849920841:
                        if (string2.equals("to bottom left")) {
                            cVar = a.c.TO_BOTTOM_LEFT;
                            keyword = new a.Keyword(cVar);
                        }
                        break;
                    case -1507310228:
                        if (string2.equals("to bottom right")) {
                            cVar = a.c.TO_BOTTOM_RIGHT;
                            keyword = new a.Keyword(cVar);
                        }
                        break;
                    case -1359525897:
                        if (string2.equals("to top left")) {
                            cVar = a.c.TO_TOP_LEFT;
                            keyword = new a.Keyword(cVar);
                        }
                        break;
                    case 810031148:
                        if (string2.equals("to top right")) {
                            cVar = a.c.TO_TOP_RIGHT;
                            keyword = new a.Keyword(cVar);
                        }
                        break;
                }
            }
            throw new IllegalArgumentException("Invalid linear gradient direction keyword: " + directionMap.getString("value"));
        }
        keyword = new a.Angle(directionMap.getDouble("value"));
        this.direction = keyword;
    }

    private final p262qc.n<float[], float[]> a(double angle, float height, float width) {
        float[] fArr;
        double d10 = 360;
        double d11 = angle % d10;
        if (d11 < 0.0d) {
            d11 += d10;
        }
        if (d11 == 0.0d) {
            return new p262qc.n<>(new float[]{0.0f, height}, new float[]{0.0f, 0.0f});
        }
        if (d11 == 90.0d) {
            return new p262qc.n<>(new float[]{0.0f, 0.0f}, new float[]{width, 0.0f});
        }
        if (d11 == 180.0d) {
            return new p262qc.n<>(new float[]{0.0f, 0.0f}, new float[]{0.0f, height});
        }
        if (d11 == 270.0d) {
            return new p262qc.n<>(new float[]{width, 0.0f}, new float[]{0.0f, 0.0f});
        }
        float fTan = (float) Math.tan(Math.toRadians(((double) 90) - d11));
        float f10 = (-1) / fTan;
        float f11 = 2;
        float f12 = height / f11;
        float f13 = width / f11;
        if (d11 < 90.0d) {
            fArr = new float[]{f13, f12};
        } else if (d11 < 180.0d) {
            fArr = new float[]{f13, -f12};
        } else {
            fArr = d11 < 270.0d ? new float[]{-f13, -f12} : new float[]{-f13, f12};
        }
        float f14 = fArr[1] - (fArr[0] * f10);
        float f15 = f14 / (fTan - f10);
        float f16 = (f10 * f15) + f14;
        return new p262qc.n<>(new float[]{f13 - f15, f12 + f16}, new float[]{f13 + f15, f12 - f16});
    }

    private final double b(a.c keyword, double width, double height) {
        double degrees;
        double d10;
        int i10;
        int i11 = b.f4972a[keyword.ordinal()];
        if (i11 == 1) {
            return ((double) 90) - Math.toDegrees(Math.atan(width / height));
        }
        if (i11 != 2) {
            if (i11 == 3) {
                degrees = Math.toDegrees(Math.atan(width / height));
                i10 = 270;
            } else {
                if (i11 != 4) {
                    throw new p262qc.l();
                }
                degrees = Math.toDegrees(Math.atan(height / width));
                i10 = 180;
            }
            d10 = i10;
        } else {
            degrees = Math.toDegrees(Math.atan(width / height));
            d10 = 90;
        }
        return degrees + d10;
    }

    public final Shader c(float width, float height) {
        double dB;
        a aVar = this.direction;
        if (aVar instanceof a.Angle) {
            dB = ((a.Angle) aVar).getValue();
        } else {
            if (!(aVar instanceof a.Keyword)) {
                throw new p262qc.l();
            }
            dB = b(((a.Keyword) aVar).getValue(), width, height);
        }
        p262qc.n<float[], float[]> nVarA = a(dB, height, width);
        float[] fArrA = nVarA.a();
        float[] fArrB = nVarA.b();
        return new LinearGradient(fArrA[0], fArrA[1], fArrB[0], fArrB[1], this.colors, this.positions, Shader.TileMode.CLAMP);
    }
}
