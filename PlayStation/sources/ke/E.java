package ke;

import app.notifee.core.event.NotificationEvent;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import ze.C3373e;
import ze.InterfaceC3375g;

/* JADX INFO: compiled from: ResponseBody.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001cB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\b\u001a\u0004\u0018\u00010\u0007H&¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H&¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u0003¨\u0006\u001d"}, d2 = {"Lke/E;", "Ljava/io/Closeable;", "<init>", "()V", "Ljava/nio/charset/Charset;", "p", "()Ljava/nio/charset/Charset;", "Lke/x;", "A", "()Lke/x;", "", "t", "()J", "Ljava/io/InputStream;", "b", "()Ljava/io/InputStream;", "Lze/g;", "z1", "()Lze/g;", "", "c", "()[B", "", "I", "()Ljava/lang/String;", "Lqc/E;", "close", "q", "a", "okhttp"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
public abstract class E implements Closeable {

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: ke.E$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ResponseBody.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u0007*\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0007¢\u0006\u0004\b\b\u0010\tJ)\u0010\r\u001a\u00020\u0007*\u00020\n2\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\r\u0010\u000eJ)\u0010\u0010\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\nH\u0007¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lke/E$a;", "", "<init>", "()V", "", "Lke/x;", "contentType", "Lke/E;", "c", "([BLke/x;)Lke/E;", "Lze/g;", "", "contentLength", "b", "(Lze/g;Lke/x;J)Lke/E;", "content", "a", "(Lke/x;JLze/g;)Lke/E;", "okhttp"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: ke.E$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ResponseBody.kt */
        @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0011\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"ke/E$a$a", "Lke/E;", "Lke/x;", "A", "()Lke/x;", "", "t", "()J", "Lze/g;", "z1", "()Lze/g;", "okhttp"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
        public static final class C0432a extends E {

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            final /* synthetic */ x f38232u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            final /* synthetic */ long f38233v;

            /* JADX INFO: renamed from: w, reason: collision with root package name */
            final /* synthetic */ InterfaceC3375g f38234w;

            C0432a(x xVar, long j10, InterfaceC3375g interfaceC3375g) {
                this.f38232u = xVar;
                this.f38233v = j10;
                this.f38234w = interfaceC3375g;
            }

            @Override // ke.E
            /* JADX INFO: renamed from: A, reason: from getter */
            public x getF38232u() {
                return this.f38232u;
            }

            @Override // ke.E
            /* JADX INFO: renamed from: t, reason: from getter */
            public long getF38233v() {
                return this.f38233v;
            }

            @Override // ke.E
            /* JADX INFO: renamed from: z1, reason: from getter */
            public InterfaceC3375g getF38234w() {
                return this.f38234w;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ E d(Companion companion, byte[] bArr, x xVar, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                xVar = null;
            }
            return companion.c(bArr, xVar);
        }

        public final E a(x contentType, long contentLength, InterfaceC3375g content) {
            kotlin.jvm.internal.l.g(content, "content");
            return b(content, contentType, contentLength);
        }

        public final E b(InterfaceC3375g interfaceC3375g, x xVar, long j10) {
            kotlin.jvm.internal.l.g(interfaceC3375g, "<this>");
            return new C0432a(xVar, j10, interfaceC3375g);
        }

        public final E c(byte[] bArr, x xVar) {
            kotlin.jvm.internal.l.g(bArr, "<this>");
            return b(new C3373e().k1(bArr), xVar, bArr.length);
        }

        private Companion() {
        }
    }

    public static final E D(x xVar, long j10, InterfaceC3375g interfaceC3375g) {
        return INSTANCE.a(xVar, j10, interfaceC3375g);
    }

    private final Charset p() {
        Charset charsetC;
        x f38232u = getF38232u();
        return (f38232u == null || (charsetC = f38232u.c(Zd.d.UTF_8)) == null) ? Zd.d.UTF_8 : charsetC;
    }

    /* JADX INFO: renamed from: A */
    public abstract x getF38232u();

    public final String I() throws IOException {
        InterfaceC3375g f38234w = getF38234w();
        try {
            String strE0 = f38234w.E0(le.e.J(f38234w, p()));
            Cc.a.a(f38234w, null);
            return strE0;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Cc.a.a(f38234w, th);
                throw th2;
            }
        }
    }

    public final InputStream b() {
        return getF38234w().H1();
    }

    public final byte[] c() throws IOException {
        long f38233v = getF38233v();
        if (f38233v > 2147483647L) {
            throw new IOException("Cannot buffer entire body for content length: " + f38233v);
        }
        InterfaceC3375g f38234w = getF38234w();
        try {
            byte[] bArrW = f38234w.W();
            Cc.a.a(f38234w, null);
            int length = bArrW.length;
            if (f38233v == -1 || f38233v == length) {
                return bArrW;
            }
            throw new IOException("Content-Length (" + f38233v + ") and stream length (" + length + ") disagree");
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Cc.a.a(f38234w, th);
                throw th2;
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        le.e.m(getF38234w());
    }

    /* JADX INFO: renamed from: t */
    public abstract long getF38233v();

    /* JADX INFO: renamed from: z1 */
    public abstract InterfaceC3375g getF38234w();
}
