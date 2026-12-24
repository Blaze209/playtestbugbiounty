package p345w5;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import p382yc.a;

/* JADX INFO: compiled from: ImageLoadStatus.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u0086\u0081\u0002\u0018\u0000 \r2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000eB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fj\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015¨\u0006\u0016"}, d2 = {"Lw5/e;", "", "", "value", "<init>", "(Ljava/lang/String;II)V", "", "toString", "()Ljava/lang/String;", "q", "I", "getValue", "()I", "u", "a", "w", "x", "y", "z", "A", "B", "C", "ui-common_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public enum e {
    UNKNOWN(-1),
    REQUESTED(0),
    INTERMEDIATE_AVAILABLE(2),
    SUCCESS(3),
    ERROR(5),
    EMPTY_EVENT(7),
    RELEASED(8);


    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f48047E = a.a(b());

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final e[] f48049v = values();

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final int value;

    /* JADX INFO: compiled from: ImageLoadStatus.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f48055a;

        static {
            int[] iArr = new int[e.values().length];
            try {
                iArr[e.REQUESTED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[e.SUCCESS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[e.INTERMEDIATE_AVAILABLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[e.ERROR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[e.RELEASED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f48055a = iArr;
        }
    }

    e(int i10) {
        this.value = i10;
    }

    @Override // java.lang.Enum
    public String toString() {
        int i10 = b.f48055a[ordinal()];
        if (i10 == 1) {
            return "requested";
        }
        if (i10 == 2) {
            return "success";
        }
        if (i10 == 3) {
            return "intermediate_available";
        }
        if (i10 != 4) {
            return i10 != 5 ? "unknown" : "released";
        }
        return "error";
    }
}
