package X9;

import V9.Y;
import V9.m0;
import android.util.Log;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: PixelFormat.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u0000 \u000e2\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002:\u0001\u000fB\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0013"}, d2 = {"LX9/l;", "LX9/h;", "", "", "unionValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "", "e", "()I", "q", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "u", "a", "v", "w", "x", "react-native-vision-camera_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public enum l implements h {
    YUV("yuv"),
    RGB("rgb"),
    UNKNOWN("unknown");


    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final String unionValue;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f10839z = p382yc.a.a(d());

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: X9.l$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: PixelFormat.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00022\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"LX9/l$a;", "", "LX9/l;", "<init>", "()V", "", "imageFormat", "a", "(I)LX9/l;", "", "unionValue", "b", "(Ljava/lang/String;)LX9/l;", "TAG", "Ljava/lang/String;", "react-native-vision-camera_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final l a(int imageFormat) {
            if (imageFormat == 1) {
                return l.RGB;
            }
            if (imageFormat == 35) {
                return l.YUV;
            }
            Log.w("PixelFormat", "Unknown PixelFormat! " + Y9.h.INSTANCE.a(imageFormat));
            return l.UNKNOWN;
        }

        public l b(String unionValue) throws Y {
            if (unionValue != null) {
                int iHashCode = unionValue.hashCode();
                if (iHashCode != -284840886) {
                    if (iHashCode != 112845) {
                        if (iHashCode == 120026 && unionValue.equals("yuv")) {
                            return l.YUV;
                        }
                    } else if (unionValue.equals("rgb")) {
                        return l.RGB;
                    }
                } else if (unionValue.equals("unknown")) {
                    return l.UNKNOWN;
                }
            }
            throw new Y("pixelFormat", unionValue);
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: PixelFormat.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f10841a;

        static {
            int[] iArr = new int[l.values().length];
            try {
                iArr[l.YUV.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[l.RGB.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f10841a = iArr;
        }
    }

    l(String str) {
        this.unionValue = str;
    }

    @Override // X9.h
    /* JADX INFO: renamed from: b, reason: from getter */
    public String getUnionValue() {
        return this.unionValue;
    }

    public final int e() throws m0 {
        int i10 = b.f10841a[ordinal()];
        int i11 = 1;
        if (i10 != 1) {
            i11 = 2;
            if (i10 != 2) {
                throw new m0(getUnionValue());
            }
        }
        return i11;
    }
}
