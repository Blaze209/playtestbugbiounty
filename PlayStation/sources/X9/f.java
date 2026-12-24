package X9;

import V9.Y;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Flash.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u0000 \u000e2\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002:\u0001\u000fB\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0013"}, d2 = {"LX9/f;", "LX9/h;", "", "", "unionValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "", "e", "()I", "q", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "u", "a", "v", "w", "x", "react-native-vision-camera_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public enum f implements h {
    OFF("off"),
    ON("on"),
    AUTO("auto");


    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final String unionValue;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f10800z = p382yc.a.a(d());

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: X9.f$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Flash.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\u0007\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"LX9/f$a;", "", "LX9/f;", "<init>", "()V", "", "unionValue", "a", "(Ljava/lang/String;)LX9/f;", "react-native-vision-camera_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public f a(String unionValue) throws Y {
            if (unionValue != null) {
                int iHashCode = unionValue.hashCode();
                if (iHashCode != 3551) {
                    if (iHashCode != 109935) {
                        if (iHashCode == 3005871 && unionValue.equals("auto")) {
                            return f.AUTO;
                        }
                    } else if (unionValue.equals("off")) {
                        return f.OFF;
                    }
                } else if (unionValue.equals("on")) {
                    return f.ON;
                }
            }
            if (unionValue == null) {
                unionValue = "(null)";
            }
            throw new Y("flash", unionValue);
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: Flash.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f10802a;

        static {
            int[] iArr = new int[f.values().length];
            try {
                iArr[f.OFF.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[f.ON.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[f.AUTO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f10802a = iArr;
        }
    }

    f(String str) {
        this.unionValue = str;
    }

    @Override // X9.h
    /* JADX INFO: renamed from: b, reason: from getter */
    public String getUnionValue() {
        return this.unionValue;
    }

    public final int e() {
        int i10 = b.f10802a[ordinal()];
        if (i10 == 1) {
            return 2;
        }
        if (i10 == 2) {
            return 1;
        }
        if (i10 == 3) {
            return 0;
        }
        throw new p262qc.l();
    }
}
