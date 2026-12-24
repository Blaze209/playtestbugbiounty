package ke;

import app.notifee.core.event.NotificationEvent;
import java.nio.charset.Charset;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import ze.C3376h;
import ze.InterfaceC3374f;

/* JADX INFO: compiled from: RequestBody.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\b&\u0018\u0000 \b2\u00020\u0001:\u0001\bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0005\u001a\u0004\u0018\u00010\u0004H&¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0011¨\u0006\u0013"}, d2 = {"Lke/C;", "", "<init>", "()V", "Lke/x;", "b", "()Lke/x;", "", "a", "()J", "Lze/f;", "sink", "Lqc/E;", "i", "(Lze/f;)V", "", "g", "()Z", "h", "okhttp"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
public abstract class C {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: ke.C$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: RequestBody.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\u0010\b\n\u0002\b\f\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u0007*\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0007¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000b\u001a\u00020\u0007*\u00020\n2\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0007¢\u0006\u0004\b\u000b\u0010\fJ3\u0010\u0011\u001a\u00020\u0007*\u00020\r2\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0014\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0013\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u0016\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0013\u001a\u00020\nH\u0007¢\u0006\u0004\b\u0016\u0010\u0017J5\u0010\u0018\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0013\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lke/C$a;", "", "<init>", "()V", "", "Lke/x;", "contentType", "Lke/C;", "a", "(Ljava/lang/String;Lke/x;)Lke/C;", "Lze/h;", "f", "(Lze/h;Lke/x;)Lke/C;", "", "", "offset", "byteCount", "h", "([BLke/x;II)Lke/C;", "content", "b", "(Lke/x;Ljava/lang/String;)Lke/C;", "c", "(Lke/x;Lze/h;)Lke/C;", "e", "(Lke/x;[BII)Lke/C;", "okhttp"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: ke.C$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: RequestBody.kt */
        @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0011\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"ke/C$a$a", "Lke/C;", "Lke/x;", "b", "()Lke/x;", "", "a", "()J", "Lze/f;", "sink", "Lqc/E;", "i", "(Lze/f;)V", "okhttp"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
        public static final class C0431a extends C {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ x f38198b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ C3376h f38199c;

            C0431a(x xVar, C3376h c3376h) {
                this.f38198b = xVar;
                this.f38199c = c3376h;
            }

            @Override // ke.C
            public long a() {
                return this.f38199c.I();
            }

            @Override // ke.C
            /* JADX INFO: renamed from: b, reason: from getter */
            public x getF38200b() {
                return this.f38198b;
            }

            @Override // ke.C
            public void i(InterfaceC3374f sink) {
                kotlin.jvm.internal.l.g(sink, "sink");
                sink.x(this.f38199c);
            }
        }

        /* JADX INFO: renamed from: ke.C$a$b */
        /* JADX INFO: compiled from: RequestBody.kt */
        @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0011\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"ke/C$a$b", "Lke/C;", "Lke/x;", "b", "()Lke/x;", "", "a", "()J", "Lze/f;", "sink", "Lqc/E;", "i", "(Lze/f;)V", "okhttp"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
        public static final class b extends C {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ x f38200b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ int f38201c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ byte[] f38202d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ int f38203e;

            b(x xVar, int i10, byte[] bArr, int i11) {
                this.f38200b = xVar;
                this.f38201c = i10;
                this.f38202d = bArr;
                this.f38203e = i11;
            }

            @Override // ke.C
            public long a() {
                return this.f38201c;
            }

            @Override // ke.C
            /* JADX INFO: renamed from: b, reason: from getter */
            public x getF38200b() {
                return this.f38200b;
            }

            @Override // ke.C
            public void i(InterfaceC3374f sink) {
                kotlin.jvm.internal.l.g(sink, "sink");
                sink.j(this.f38202d, this.f38203e, this.f38201c);
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ C i(Companion companion, x xVar, byte[] bArr, int i10, int i11, int i12, Object obj) {
            if ((i12 & 4) != 0) {
                i10 = 0;
            }
            if ((i12 & 8) != 0) {
                i11 = bArr.length;
            }
            return companion.e(xVar, bArr, i10, i11);
        }

        public static /* synthetic */ C j(Companion companion, C3376h c3376h, x xVar, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                xVar = null;
            }
            return companion.f(c3376h, xVar);
        }

        public static /* synthetic */ C k(Companion companion, byte[] bArr, x xVar, int i10, int i11, int i12, Object obj) {
            if ((i12 & 1) != 0) {
                xVar = null;
            }
            if ((i12 & 2) != 0) {
                i10 = 0;
            }
            if ((i12 & 4) != 0) {
                i11 = bArr.length;
            }
            return companion.h(bArr, xVar, i10, i11);
        }

        public final C a(String str, x xVar) {
            kotlin.jvm.internal.l.g(str, "<this>");
            Charset charset = Zd.d.UTF_8;
            if (xVar != null) {
                Charset charsetD = x.d(xVar, null, 1, null);
                if (charsetD == null) {
                    xVar = x.INSTANCE.b(xVar + "; charset=utf-8");
                } else {
                    charset = charsetD;
                }
            }
            byte[] bytes = str.getBytes(charset);
            kotlin.jvm.internal.l.f(bytes, "this as java.lang.String).getBytes(charset)");
            return h(bytes, xVar, 0, bytes.length);
        }

        public final C b(x contentType, String content) {
            kotlin.jvm.internal.l.g(content, "content");
            return a(content, contentType);
        }

        public final C c(x contentType, C3376h content) {
            kotlin.jvm.internal.l.g(content, "content");
            return f(content, contentType);
        }

        public final C d(x xVar, byte[] content) {
            kotlin.jvm.internal.l.g(content, "content");
            return i(this, xVar, content, 0, 0, 12, null);
        }

        public final C e(x contentType, byte[] content, int offset, int byteCount) {
            kotlin.jvm.internal.l.g(content, "content");
            return h(content, contentType, offset, byteCount);
        }

        public final C f(C3376h c3376h, x xVar) {
            kotlin.jvm.internal.l.g(c3376h, "<this>");
            return new C0431a(xVar, c3376h);
        }

        public final C g(byte[] bArr) {
            kotlin.jvm.internal.l.g(bArr, "<this>");
            return k(this, bArr, null, 0, 0, 7, null);
        }

        public final C h(byte[] bArr, x xVar, int i10, int i11) {
            kotlin.jvm.internal.l.g(bArr, "<this>");
            le.e.l(bArr.length, i10, i11);
            return new b(xVar, i11, bArr, i10);
        }

        private Companion() {
        }
    }

    public static final C c(x xVar, String str) {
        return INSTANCE.b(xVar, str);
    }

    public static final C d(x xVar, C3376h c3376h) {
        return INSTANCE.c(xVar, c3376h);
    }

    public static final C e(x xVar, byte[] bArr) {
        return INSTANCE.d(xVar, bArr);
    }

    public static final C f(byte[] bArr) {
        return INSTANCE.g(bArr);
    }

    public abstract long a();

    /* JADX INFO: renamed from: b */
    public abstract x getF38200b();

    public boolean g() {
        return false;
    }

    public boolean h() {
        return false;
    }

    public abstract void i(InterfaceC3374f sink);
}
