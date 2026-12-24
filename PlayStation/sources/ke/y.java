package ke;

import app.notifee.core.event.NotificationEvent;
import com.bugsnag.android.repackaged.dslplatform.json.JsonWriter;
import java.io.EOFException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import ze.C3373e;
import ze.C3376h;
import ze.InterfaceC3374f;

/* JADX INFO: compiled from: MultipartBody.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u0000 (2\u00020\u0001:\u0003\u0014\u0012\u001aB'\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ!\u0010\u0010\u001a\u00020\u000f2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00048\u0007¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0005\u0010\u0013R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0007¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\b\u0010\u001eR\u0014\u0010 \u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u001bR\u0016\u0010#\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0011\u0010'\u001a\u00020$8G¢\u0006\u0006\u001a\u0004\b%\u0010&¨\u0006)"}, d2 = {"Lke/y;", "Lke/C;", "Lze/h;", "boundaryByteString", "Lke/x;", "type", "", "Lke/y$c;", "parts", "<init>", "(Lze/h;Lke/x;Ljava/util/List;)V", "Lze/f;", "sink", "", "countBytes", "", "k", "(Lze/f;Z)J", "b", "()Lke/x;", "a", "()J", "Lqc/E;", "i", "(Lze/f;)V", "Lze/h;", "c", "Lke/x;", "d", "Ljava/util/List;", "()Ljava/util/List;", "e", "contentType", "f", "J", "contentLength", "", "j", "()Ljava/lang/String;", "boundary", "g", "okhttp"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
public final class y extends C {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final x f38549h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final x f38550i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final x f38551j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final x f38552k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final x f38553l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final byte[] f38554m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final byte[] f38555n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final byte[] f38556o;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final C3376h boundaryByteString;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final x type;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final List<c> parts;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final x contentType;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private long contentLength;

    /* JADX INFO: compiled from: MultipartBody.kt */
    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0013\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000e\u001a\u00020\u00002\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0018R\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0019R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00100\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u001b¨\u0006\u001d"}, d2 = {"Lke/y$a;", "", "", "boundary", "<init>", "(Ljava/lang/String;)V", "Lke/x;", "type", "d", "(Lke/x;)Lke/y$a;", "Lke/t;", "headers", "Lke/C;", "body", "a", "(Lke/t;Lke/C;)Lke/y$a;", "Lke/y$c;", "part", "b", "(Lke/y$c;)Lke/y$a;", "Lke/y;", "c", "()Lke/y;", "Lze/h;", "Lze/h;", "Lke/x;", "", "Ljava/util/List;", "parts", "okhttp"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final C3376h boundary;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private x type;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final List<c> parts;

        /* JADX WARN: Multi-variable type inference failed */
        public a() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public final a a(t headers, C body) {
            kotlin.jvm.internal.l.g(body, "body");
            b(c.INSTANCE.a(headers, body));
            return this;
        }

        public final a b(c part) {
            kotlin.jvm.internal.l.g(part, "part");
            this.parts.add(part);
            return this;
        }

        public final y c() {
            if (this.parts.isEmpty()) {
                throw new IllegalStateException("Multipart body must have at least one part.");
            }
            return new y(this.boundary, this.type, le.e.V(this.parts));
        }

        public final a d(x type) {
            kotlin.jvm.internal.l.g(type, "type");
            if (kotlin.jvm.internal.l.c(type.getType(), "multipart")) {
                this.type = type;
                return this;
            }
            throw new IllegalArgumentException(("multipart != " + type).toString());
        }

        public a(String boundary) {
            kotlin.jvm.internal.l.g(boundary, "boundary");
            this.boundary = C3376h.INSTANCE.d(boundary);
            this.type = y.f38549h;
            this.parts = new ArrayList();
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ a(String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            if ((i10 & 1) != 0) {
                str = UUID.randomUUID().toString();
                kotlin.jvm.internal.l.f(str, "randomUUID().toString()");
            }
            this(str);
        }
    }

    /* JADX INFO: compiled from: MultipartBody.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 \u000e2\u00020\u0001:\u0001\bB\u001b\b\u0002\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0007¢\u0006\f\n\u0004\b\n\u0010\f\u001a\u0004\b\b\u0010\r¨\u0006\u000f"}, d2 = {"Lke/y$c;", "", "Lke/t;", "headers", "Lke/C;", "body", "<init>", "(Lke/t;Lke/C;)V", "a", "Lke/t;", "b", "()Lke/t;", "Lke/C;", "()Lke/C;", "c", "okhttp"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
    public static final class c {

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final t headers;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final C body;

        /* JADX INFO: renamed from: ke.y$c$a, reason: from kotlin metadata */
        /* JADX INFO: compiled from: MultipartBody.kt */
        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lke/y$c$a;", "", "<init>", "()V", "Lke/t;", "headers", "Lke/C;", "body", "Lke/y$c;", "a", "(Lke/t;Lke/C;)Lke/y$c;", "okhttp"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final c a(t headers, C body) {
                kotlin.jvm.internal.l.g(body, "body");
                DefaultConstructorMarker defaultConstructorMarker = null;
                if ((headers != null ? headers.b("Content-Type") : null) != null) {
                    throw new IllegalArgumentException("Unexpected header: Content-Type");
                }
                if ((headers != null ? headers.b("Content-Length") : null) == null) {
                    return new c(headers, body, defaultConstructorMarker);
                }
                throw new IllegalArgumentException("Unexpected header: Content-Length");
            }

            private Companion() {
            }
        }

        public /* synthetic */ c(t tVar, C c10, DefaultConstructorMarker defaultConstructorMarker) {
            this(tVar, c10);
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final C getBody() {
            return this.body;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final t getHeaders() {
            return this.headers;
        }

        private c(t tVar, C c10) {
            this.headers = tVar;
            this.body = c10;
        }
    }

    static {
        x.Companion companion = x.INSTANCE;
        f38549h = companion.a("multipart/mixed");
        f38550i = companion.a("multipart/alternative");
        f38551j = companion.a("multipart/digest");
        f38552k = companion.a("multipart/parallel");
        f38553l = companion.a("multipart/form-data");
        f38554m = new byte[]{JsonWriter.SEMI, 32};
        f38555n = new byte[]{13, 10};
        f38556o = new byte[]{45, 45};
    }

    public y(C3376h boundaryByteString, x type, List<c> parts) {
        kotlin.jvm.internal.l.g(boundaryByteString, "boundaryByteString");
        kotlin.jvm.internal.l.g(type, "type");
        kotlin.jvm.internal.l.g(parts, "parts");
        this.boundaryByteString = boundaryByteString;
        this.type = type;
        this.parts = parts;
        this.contentType = x.INSTANCE.a(type + "; boundary=" + j());
        this.contentLength = -1L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final long k(InterfaceC3374f sink, boolean countBytes) throws EOFException {
        C3373e c3373e;
        if (countBytes) {
            sink = new C3373e();
            c3373e = sink;
        } else {
            c3373e = 0;
        }
        int size = this.parts.size();
        long j10 = 0;
        for (int i10 = 0; i10 < size; i10++) {
            c cVar = this.parts.get(i10);
            t headers = cVar.getHeaders();
            C body = cVar.getBody();
            kotlin.jvm.internal.l.d(sink);
            sink.k1(f38556o);
            sink.x(this.boundaryByteString);
            sink.k1(f38555n);
            if (headers != null) {
                int size2 = headers.size();
                for (int i11 = 0; i11 < size2; i11++) {
                    sink.A0(headers.c(i11)).k1(f38554m).A0(headers.q(i11)).k1(f38555n);
                }
            }
            x contentType = body.getContentType();
            if (contentType != null) {
                sink.A0("Content-Type: ").A0(contentType.getMediaType()).k1(f38555n);
            }
            long jA = body.a();
            if (jA != -1) {
                sink.A0("Content-Length: ").B1(jA).k1(f38555n);
            } else if (countBytes) {
                kotlin.jvm.internal.l.d(c3373e);
                c3373e.I();
                return -1L;
            }
            byte[] bArr = f38555n;
            sink.k1(bArr);
            if (countBytes) {
                j10 += jA;
            } else {
                body.i(sink);
            }
            sink.k1(bArr);
        }
        kotlin.jvm.internal.l.d(sink);
        byte[] bArr2 = f38556o;
        sink.k1(bArr2);
        sink.x(this.boundaryByteString);
        sink.k1(bArr2);
        sink.k1(f38555n);
        if (!countBytes) {
            return j10;
        }
        kotlin.jvm.internal.l.d(c3373e);
        long size3 = j10 + c3373e.getSize();
        c3373e.I();
        return size3;
    }

    @Override // ke.C
    public long a() throws EOFException {
        long j10 = this.contentLength;
        if (j10 != -1) {
            return j10;
        }
        long jK = k(null, true);
        this.contentLength = jK;
        return jK;
    }

    @Override // ke.C
    /* JADX INFO: renamed from: b, reason: from getter */
    public x getContentType() {
        return this.contentType;
    }

    @Override // ke.C
    public void i(InterfaceC3374f sink) throws EOFException {
        kotlin.jvm.internal.l.g(sink, "sink");
        k(sink, false);
    }

    public final String j() {
        return this.boundaryByteString.O();
    }
}
