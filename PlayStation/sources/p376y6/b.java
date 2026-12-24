package p376y6;

import U5.c;
import com.facebook.react.bridge.ReadableMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: ReactNetworkImageRequest.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 \u00102\u00020\u0001:\u0001\u0011B#\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0007\u001a\u00020\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\f\u0010\u000e\u001a\u0004\b\n\u0010\u000f¨\u0006\u0012"}, d2 = {"Ly6/b;", "LU5/b;", "LU5/c;", "builder", "Lcom/facebook/react/bridge/ReadableMap;", "headers", "Ly6/a;", "cacheControl", "<init>", "(LU5/c;Lcom/facebook/react/bridge/ReadableMap;Ly6/a;)V", "B", "Lcom/facebook/react/bridge/ReadableMap;", "C", "()Lcom/facebook/react/bridge/ReadableMap;", "Ly6/a;", "()Ly6/a;", "D", "a", "ReactAndroid_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class b extends U5.b {

    /* JADX INFO: renamed from: D, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: B, reason: collision with root package name and from kotlin metadata */
    private final ReadableMap headers;

    /* JADX INFO: renamed from: C, reason: collision with root package name and from kotlin metadata */
    private final a cacheControl;

    /* JADX INFO: renamed from: y6.b$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ReactNetworkImageRequest.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Ly6/b$a;", "", "<init>", "()V", "LU5/c;", "builder", "Lcom/facebook/react/bridge/ReadableMap;", "headers", "Ly6/a;", "cacheControl", "Ly6/b;", "b", "(LU5/c;Lcom/facebook/react/bridge/ReadableMap;Ly6/a;)Ly6/b;", "ReactAndroid_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ b c(Companion companion, c cVar, ReadableMap readableMap, a aVar, int i10, Object obj) {
            if ((i10 & 4) != 0) {
                aVar = a.DEFAULT;
            }
            return companion.b(cVar, readableMap, aVar);
        }

        public final b a(c builder, ReadableMap readableMap) {
            l.g(builder, "builder");
            return c(this, builder, readableMap, null, 4, null);
        }

        public final b b(c builder, ReadableMap headers, a cacheControl) {
            l.g(builder, "builder");
            l.g(cacheControl, "cacheControl");
            return new b(builder, headers, cacheControl, null);
        }

        private Companion() {
        }
    }

    public /* synthetic */ b(c cVar, ReadableMap readableMap, a aVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(cVar, readableMap, aVar);
    }

    public static final b A(c cVar, ReadableMap readableMap) {
        return INSTANCE.a(cVar, readableMap);
    }

    /* JADX INFO: renamed from: B, reason: from getter */
    public final a getCacheControl() {
        return this.cacheControl;
    }

    /* JADX INFO: renamed from: C, reason: from getter */
    public final ReadableMap getHeaders() {
        return this.headers;
    }

    private b(c cVar, ReadableMap readableMap, a aVar) {
        super(cVar);
        this.headers = readableMap;
        this.cacheControl = aVar;
    }
}
