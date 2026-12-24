package X9;

import V9.Y;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: ResizeMode.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u0000 \u000e2\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002:\u0001\u000fB\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0012"}, d2 = {"LX9/q;", "LX9/h;", "", "", "unionValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Le0/m$d;", "e", "()Le0/m$d;", "q", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "u", "a", "v", "w", "react-native-vision-camera_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public enum q implements h {
    COVER("cover"),
    CONTAIN("contain");


    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final String unionValue;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f10871y = p382yc.a.a(d());

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: X9.q$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ResizeMode.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\u0007\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"LX9/q$a;", "", "LX9/q;", "<init>", "()V", "", "unionValue", "a", "(Ljava/lang/String;)LX9/q;", "react-native-vision-camera_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public q a(String unionValue) throws Y {
            if (kotlin.jvm.internal.l.c(unionValue, "cover")) {
                return q.COVER;
            }
            if (kotlin.jvm.internal.l.c(unionValue, "contain")) {
                return q.CONTAIN;
            }
            throw new Y("resizeMode", unionValue);
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: ResizeMode.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f10873a;

        static {
            int[] iArr = new int[q.values().length];
            try {
                iArr[q.COVER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[q.CONTAIN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f10873a = iArr;
        }
    }

    q(String str) {
        this.unionValue = str;
    }

    @Override // X9.h
    /* JADX INFO: renamed from: b, reason: from getter */
    public String getUnionValue() {
        return this.unionValue;
    }

    public final e0.m.d e() {
        int i10 = b.f10873a[ordinal()];
        if (i10 == 1) {
            return e0.m.d.FILL_CENTER;
        }
        if (i10 == 2) {
            return e0.m.d.FIT_CENTER;
        }
        throw new p262qc.l();
    }
}
