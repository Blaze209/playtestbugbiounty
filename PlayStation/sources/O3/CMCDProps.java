package O3;

import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p262qc.n;
import p277rc.C3181o;
import p277rc.G;

/* JADX INFO: renamed from: O3.d, reason: from toString */
/* JADX INFO: compiled from: CMCDProps.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u0000 \u001d2\u00020\u0001:\u0001\u0015B\u0081\u0001\u0012\u001a\b\u0002\u0010\u0005\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u00030\u0002\u0012\u001a\b\u0002\u0010\u0006\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u00030\u0002\u0012\u001a\b\u0002\u0010\u0007\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u00030\u0002\u0012\u001a\b\u0002\u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u00030\u0002\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R)\u0010\u0005\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017R)\u0010\u0006\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0018\u0010\u0017R)\u0010\u0007\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0016\u001a\u0004\b\u0019\u0010\u0017R)\u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0016\u001a\u0004\b\u001a\u0010\u0017R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u0010¨\u0006\u001e"}, d2 = {"LO3/d;", "", "", "Lqc/n;", "", "cmcdObject", "cmcdRequest", "cmcdSession", "cmcdStatus", "", "mode", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;I)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "()Ljava/util/List;", "b", "c", "d", "e", "I", "f", "react-native-video_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CMCDProps {

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<n<String, Object>> cmcdObject;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<n<String, Object>> cmcdRequest;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<n<String, Object>> cmcdSession;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<n<String, Object>> cmcdStatus;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private final int mode;

    /* JADX INFO: renamed from: O3.d$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: CMCDProps.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\t\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u00070\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0011R\u0014\u0010\u0015\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0011¨\u0006\u0016"}, d2 = {"LO3/d$a;", "", "<init>", "()V", "Lcom/facebook/react/bridge/ReadableArray;", "array", "", "Lqc/n;", "", "b", "(Lcom/facebook/react/bridge/ReadableArray;)Ljava/util/List;", "Lcom/facebook/react/bridge/ReadableMap;", "src", "LO3/d;", "a", "(Lcom/facebook/react/bridge/ReadableMap;)LO3/d;", "PROP_CMCD_OBJECT", "Ljava/lang/String;", "PROP_CMCD_REQUEST", "PROP_CMCD_SESSION", "PROP_CMCD_STATUS", "PROP_CMCD_MODE", "react-native-video_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: O3.d$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: CMCDProps.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public /* synthetic */ class C0095a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f6484a;

            static {
                int[] iArr = new int[ReadableType.values().length];
                try {
                    iArr[ReadableType.Number.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[ReadableType.String.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f6484a = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Code duplicated, block: B:23:0x0051  */
        private final List<n<String, Object>> b(ReadableArray array) {
            Object objValueOf;
            if (array == null) {
                return C3181o.l();
            }
            Lc.f fVarP = Lc.g.p(0, array.size());
            ArrayList arrayList = new ArrayList();
            Iterator<Integer> it = fVarP.iterator();
            while (it.hasNext()) {
                ReadableMap map = array.getMap(((G) it).c());
                n nVar = null;
                String string = map != null ? map.getString("key") : null;
                ReadableType type = map != null ? map.getType("value") : null;
                int i10 = type == null ? -1 : C0095a.f6484a[type.ordinal()];
                if (i10 != 1) {
                    if (i10 == 2 && map != null) {
                        objValueOf = map.getString("value");
                    } else {
                        objValueOf = null;
                    }
                } else if (map != null) {
                    objValueOf = Double.valueOf(map.getDouble("value"));
                } else {
                    objValueOf = null;
                }
                if (string != null && objValueOf != null) {
                    nVar = new n(string, objValueOf);
                }
                if (nVar != null) {
                    arrayList.add(nVar);
                }
            }
            return arrayList;
        }

        public final CMCDProps a(ReadableMap src) {
            if (src == null) {
                return null;
            }
            return new CMCDProps(b(src.getArray("object")), b(src.getArray("request")), b(src.getArray("session")), b(src.getArray("status")), Q3.b.e(src, "mode", 1));
        }

        private Companion() {
        }
    }

    public CMCDProps() {
        this(null, null, null, null, 0, 31, null);
    }

    public final List<n<String, Object>> a() {
        return this.cmcdObject;
    }

    public final List<n<String, Object>> b() {
        return this.cmcdRequest;
    }

    public final List<n<String, Object>> c() {
        return this.cmcdSession;
    }

    public final List<n<String, Object>> d() {
        return this.cmcdStatus;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final int getMode() {
        return this.mode;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CMCDProps)) {
            return false;
        }
        CMCDProps cMCDProps = (CMCDProps) other;
        return kotlin.jvm.internal.l.c(this.cmcdObject, cMCDProps.cmcdObject) && kotlin.jvm.internal.l.c(this.cmcdRequest, cMCDProps.cmcdRequest) && kotlin.jvm.internal.l.c(this.cmcdSession, cMCDProps.cmcdSession) && kotlin.jvm.internal.l.c(this.cmcdStatus, cMCDProps.cmcdStatus) && this.mode == cMCDProps.mode;
    }

    public int hashCode() {
        return (((((((this.cmcdObject.hashCode() * 31) + this.cmcdRequest.hashCode()) * 31) + this.cmcdSession.hashCode()) * 31) + this.cmcdStatus.hashCode()) * 31) + Integer.hashCode(this.mode);
    }

    public String toString() {
        return "CMCDProps(cmcdObject=" + this.cmcdObject + ", cmcdRequest=" + this.cmcdRequest + ", cmcdSession=" + this.cmcdSession + ", cmcdStatus=" + this.cmcdStatus + ", mode=" + this.mode + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CMCDProps(List<? extends n<String, ? extends Object>> cmcdObject, List<? extends n<String, ? extends Object>> cmcdRequest, List<? extends n<String, ? extends Object>> cmcdSession, List<? extends n<String, ? extends Object>> cmcdStatus, int i10) {
        kotlin.jvm.internal.l.g(cmcdObject, "cmcdObject");
        kotlin.jvm.internal.l.g(cmcdRequest, "cmcdRequest");
        kotlin.jvm.internal.l.g(cmcdSession, "cmcdSession");
        kotlin.jvm.internal.l.g(cmcdStatus, "cmcdStatus");
        this.cmcdObject = cmcdObject;
        this.cmcdRequest = cmcdRequest;
        this.cmcdSession = cmcdSession;
        this.cmcdStatus = cmcdStatus;
        this.mode = i10;
    }

    public /* synthetic */ CMCDProps(List list, List list2, List list3, List list4, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? C3181o.l() : list, (i11 & 2) != 0 ? C3181o.l() : list2, (i11 & 4) != 0 ? C3181o.l() : list3, (i11 & 8) != 0 ? C3181o.l() : list4, (i11 & 16) != 0 ? 1 : i10);
    }
}
