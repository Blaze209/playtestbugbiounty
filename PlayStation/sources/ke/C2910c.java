package ke;

import app.notifee.core.event.NotificationEvent;
import java.io.Closeable;
import java.io.File;
import java.io.Flushable;
import java.io.IOException;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p277rc.C3181o;
import p277rc.Q;
import ze.AbstractC3382n;
import ze.AbstractC3383o;
import ze.C3373e;
import ze.C3376h;
import ze.InterfaceC3374f;
import ze.InterfaceC3375g;
import ze.J;
import ze.L;

/* JADX INFO: renamed from: ke.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Cache.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0014\u0018\u0000 ?2\u00020\u00012\u00020\u0002:\u0004@\u0010\u0015AB!\b\u0000\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nB\u0019\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\u000bJ\u001d\u0010\u0010\u001a\u00020\u000f2\f\u0010\u000e\u001a\b\u0018\u00010\fR\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0000¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0017\u001a\u00020\u0014H\u0000¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0000¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001f\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u0014H\u0000¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u000fH\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u000fH\u0016¢\u0006\u0004\b#\u0010\"J\u0017\u0010&\u001a\u00020\u000f2\u0006\u0010%\u001a\u00020$H\u0000¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u000fH\u0000¢\u0006\u0004\b(\u0010\"R\u001a\u0010-\u001a\u00020\r8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\"\u00105\u001a\u00020.8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\"\u00108\u001a\u00020.8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b6\u00100\u001a\u0004\b7\u00102\"\u0004\b0\u00104R\u0016\u0010:\u001a\u00020.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u00100R\u0016\u0010<\u001a\u00020.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u00100R\u0016\u0010>\u001a\u00020.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u00100¨\u0006B"}, d2 = {"Lke/c;", "Ljava/io/Closeable;", "Ljava/io/Flushable;", "Ljava/io/File;", "directory", "", "maxSize", "Lte/a;", "fileSystem", "<init>", "(Ljava/io/File;JLte/a;)V", "(Ljava/io/File;J)V", "Lne/d$b;", "Lne/d;", "editor", "Lqc/E;", "b", "(Lne/d$b;)V", "Lke/B;", "request", "Lke/D;", "c", "(Lke/B;)Lke/D;", "response", "Lne/b;", "A", "(Lke/D;)Lne/b;", "D", "(Lke/B;)V", "cached", "network", "e0", "(Lke/D;Lke/D;)V", "flush", "()V", "close", "Lne/c;", "cacheStrategy", "b0", "(Lne/c;)V", "T", "q", "Lne/d;", "getCache$okhttp", "()Lne/d;", "cache", "", "u", "I", "t", "()I", "S", "(I)V", "writeSuccessCount", "v", "p", "writeAbortCount", "w", "networkCount", "x", "hitCount", "y", "requestCount", "z", "a", "d", "okhttp"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
public final class C2910c implements Closeable, Flushable {

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final ne.d cache;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private int writeSuccessCount;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private int writeAbortCount;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private int networkCount;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private int hitCount;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private int requestCount;

    /* JADX INFO: renamed from: ke.c$a */
    /* JADX INFO: compiled from: Cache.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b\u0002\u0018\u00002\u00020\u0001B'\u0012\n\u0010\u0004\u001a\u00060\u0002R\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0004\u001a\u00060\u0002R\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0018R\u0014\u0010\u001c\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Lke/c$a;", "Lke/E;", "Lne/d$d;", "Lne/d;", "snapshot", "", "contentType", "contentLength", "<init>", "(Lne/d$d;Ljava/lang/String;Ljava/lang/String;)V", "Lke/x;", "A", "()Lke/x;", "", "t", "()J", "Lze/g;", "z1", "()Lze/g;", "u", "Lne/d$d;", "S", "()Lne/d$d;", "v", "Ljava/lang/String;", "w", "x", "Lze/g;", "bodySource", "okhttp"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
    private static final class a extends E {

        /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
        private final ne.d.C0466d snapshot;

        /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
        private final String contentType;

        /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
        private final String contentLength;

        /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
        private final InterfaceC3375g bodySource;

        /* JADX INFO: renamed from: ke.c$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Cache.kt */
        @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"ke/c$a$a", "Lze/o;", "Lqc/E;", "close", "()V", "okhttp"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
        public static final class C0434a extends AbstractC3383o {

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            final /* synthetic */ a f38272u;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0434a(L l10, a aVar) {
                super(l10);
                this.f38272u = aVar;
            }

            @Override // ze.AbstractC3383o, ze.L, java.io.Closeable, java.lang.AutoCloseable
            public void close() {
                this.f38272u.getSnapshot().close();
                super.close();
            }
        }

        public a(ne.d.C0466d snapshot, String str, String str2) {
            kotlin.jvm.internal.l.g(snapshot, "snapshot");
            this.snapshot = snapshot;
            this.contentType = str;
            this.contentLength = str2;
            this.bodySource = ze.w.d(new C0434a(snapshot.c(1), this));
        }

        @Override // ke.E
        /* JADX INFO: renamed from: A */
        public x getF38232u() {
            String str = this.contentType;
            if (str != null) {
                return x.INSTANCE.b(str);
            }
            return null;
        }

        /* JADX INFO: renamed from: S, reason: from getter */
        public final ne.d.C0466d getSnapshot() {
            return this.snapshot;
        }

        @Override // ke.E
        /* JADX INFO: renamed from: t */
        public long getContentLength() {
            String str = this.contentLength;
            if (str != null) {
                return le.e.X(str, -1L);
            }
            return -1L;
        }

        @Override // ke.E
        /* JADX INFO: renamed from: z1, reason: from getter */
        public InterfaceC3375g getBodySource() {
            return this.bodySource;
        }
    }

    /* JADX INFO: renamed from: ke.c$b, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Cache.kt */
    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005*\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0000¢\u0006\u0004\b\u0014\u0010\u0015J%\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001c\u0010\u001dJ\u0011\u0010\u001e\u001a\u00020\u001b*\u00020\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0011\u0010 \u001a\u00020\u0004*\u00020\u0016¢\u0006\u0004\b \u0010!R\u0014\u0010\"\u001a\u00020\u00138\u0002X\u0082T¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010$\u001a\u00020\u00138\u0002X\u0082T¢\u0006\u0006\n\u0004\b$\u0010#R\u0014\u0010%\u001a\u00020\u00138\u0002X\u0082T¢\u0006\u0006\n\u0004\b%\u0010#R\u0014\u0010&\u001a\u00020\u00138\u0002X\u0082T¢\u0006\u0006\n\u0004\b&\u0010#¨\u0006'"}, d2 = {"Lke/c$b;", "", "<init>", "()V", "Lke/t;", "", "", "d", "(Lke/t;)Ljava/util/Set;", "requestHeaders", "responseHeaders", "e", "(Lke/t;Lke/t;)Lke/t;", "Lke/u;", "url", "b", "(Lke/u;)Ljava/lang/String;", "Lze/g;", "source", "", "c", "(Lze/g;)I", "Lke/D;", "cachedResponse", "cachedRequest", "Lke/B;", "newRequest", "", "g", "(Lke/D;Lke/t;Lke/B;)Z", "a", "(Lke/D;)Z", "f", "(Lke/D;)Lke/t;", "ENTRY_BODY", "I", "ENTRY_COUNT", "ENTRY_METADATA", "VERSION", "okhttp"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final Set<String> d(t tVar) {
            int size = tVar.size();
            TreeSet treeSet = null;
            for (int i10 = 0; i10 < size; i10++) {
                if (Zd.l.t("Vary", tVar.c(i10), true)) {
                    String strQ = tVar.q(i10);
                    if (treeSet == null) {
                        treeSet = new TreeSet(Zd.l.u(kotlin.jvm.internal.H.f38645a));
                    }
                    Iterator it = Zd.l.z0(strQ, new char[]{','}, false, 0, 6, null).iterator();
                    while (it.hasNext()) {
                        treeSet.add(Zd.l.a1((String) it.next()).toString());
                    }
                }
            }
            return treeSet == null ? Q.d() : treeSet;
        }

        private final t e(t requestHeaders, t responseHeaders) {
            Set<String> setD = d(responseHeaders);
            if (setD.isEmpty()) {
                return le.e.f39772b;
            }
            t.a aVar = new t.a();
            int size = requestHeaders.size();
            for (int i10 = 0; i10 < size; i10++) {
                String strC = requestHeaders.c(i10);
                if (setD.contains(strC)) {
                    aVar.a(strC, requestHeaders.q(i10));
                }
            }
            return aVar.e();
        }

        public final boolean a(D d10) {
            kotlin.jvm.internal.l.g(d10, "<this>");
            return d(d10.getHeaders()).contains("*");
        }

        public final String b(u url) {
            kotlin.jvm.internal.l.g(url, "url");
            return C3376h.INSTANCE.d(url.getUrl()).A().p();
        }

        public final int c(InterfaceC3375g source) throws IOException {
            kotlin.jvm.internal.l.g(source, "source");
            try {
                long jH0 = source.h0();
                String strA1 = source.a1();
                if (jH0 >= 0 && jH0 <= 2147483647L && strA1.length() <= 0) {
                    return (int) jH0;
                }
                throw new IOException("expected an int but was \"" + jH0 + strA1 + '\"');
            } catch (NumberFormatException e10) {
                throw new IOException(e10.getMessage());
            }
        }

        public final t f(D d10) {
            kotlin.jvm.internal.l.g(d10, "<this>");
            D networkResponse = d10.getNetworkResponse();
            kotlin.jvm.internal.l.d(networkResponse);
            return e(networkResponse.getRequest().getHeaders(), d10.getHeaders());
        }

        public final boolean g(D cachedResponse, t cachedRequest, B newRequest) {
            kotlin.jvm.internal.l.g(cachedResponse, "cachedResponse");
            kotlin.jvm.internal.l.g(cachedRequest, "cachedRequest");
            kotlin.jvm.internal.l.g(newRequest, "newRequest");
            Set<String> setD = d(cachedResponse.getHeaders());
            if (setD != null && setD.isEmpty()) {
                return true;
            }
            for (String str : setD) {
                if (!kotlin.jvm.internal.l.c(cachedRequest.r(str), newRequest.e(str))) {
                    return false;
                }
            }
            return true;
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: ke.c$d */
    /* JADX INFO: compiled from: Cache.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0004\u001a\u00060\u0002R\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0018\u0010\u0004\u001a\u00060\u0002R\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\rR\u0014\u0010\u000f\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u000eR\"\u0010\u0018\u001a\u00020\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Lke/c$d;", "Lne/b;", "Lne/d$b;", "Lne/d;", "editor", "<init>", "(Lke/c;Lne/d$b;)V", "Lqc/E;", "a", "()V", "Lze/J;", "b", "()Lze/J;", "Lne/d$b;", "Lze/J;", "cacheOut", "c", "body", "", "d", "Z", "()Z", "e", "(Z)V", "done", "okhttp"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
    private final class d implements ne.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final ne.d.b editor;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final J cacheOut;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final J body;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private boolean done;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ C2910c f38290e;

        /* JADX INFO: renamed from: ke.c$d$a */
        /* JADX INFO: compiled from: Cache.kt */
        @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"ke/c$d$a", "Lze/n;", "Lqc/E;", "close", "()V", "okhttp"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
        public static final class a extends AbstractC3382n {

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            final /* synthetic */ C2910c f38291u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            final /* synthetic */ d f38292v;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(C2910c c2910c, d dVar, J j10) {
                super(j10);
                this.f38291u = c2910c;
                this.f38292v = dVar;
            }

            @Override // ze.AbstractC3382n, ze.J, java.io.Closeable, java.lang.AutoCloseable
            public void close() {
                C2910c c2910c = this.f38291u;
                d dVar = this.f38292v;
                synchronized (c2910c) {
                    if (dVar.getDone()) {
                        return;
                    }
                    dVar.e(true);
                    c2910c.S(c2910c.getWriteSuccessCount() + 1);
                    super.close();
                    this.f38292v.editor.b();
                }
            }
        }

        public d(C2910c c2910c, ne.d.b editor) {
            kotlin.jvm.internal.l.g(editor, "editor");
            this.f38290e = c2910c;
            this.editor = editor;
            J jF = editor.f(1);
            this.cacheOut = jF;
            this.body = new a(c2910c, this, jF);
        }

        @Override // ne.b
        public void a() {
            C2910c c2910c = this.f38290e;
            synchronized (c2910c) {
                if (this.done) {
                    return;
                }
                this.done = true;
                c2910c.I(c2910c.getWriteAbortCount() + 1);
                le.e.m(this.cacheOut);
                try {
                    this.editor.a();
                } catch (IOException unused) {
                }
            }
        }

        @Override // ne.b
        /* JADX INFO: renamed from: b, reason: from getter */
        public J getBody() {
            return this.body;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final boolean getDone() {
            return this.done;
        }

        public final void e(boolean z10) {
            this.done = z10;
        }
    }

    public C2910c(File directory, long j10, te.a fileSystem) {
        kotlin.jvm.internal.l.g(directory, "directory");
        kotlin.jvm.internal.l.g(fileSystem, "fileSystem");
        this.cache = new ne.d(fileSystem, directory, 201105, 2, j10, oe.e.f42130i);
    }

    private final void b(ne.d.b editor) {
        if (editor != null) {
            try {
                editor.a();
            } catch (IOException unused) {
            }
        }
    }

    public final ne.b A(D response) {
        ne.d.b bVarJ0;
        kotlin.jvm.internal.l.g(response, "response");
        String method = response.getRequest().getMethod();
        if (qe.f.f45320a.a(response.getRequest().getMethod())) {
            try {
                D(response.getRequest());
            } catch (IOException unused) {
            }
            return null;
        }
        if (!kotlin.jvm.internal.l.c(method, "GET")) {
            return null;
        }
        Companion companion = INSTANCE;
        if (companion.a(response)) {
            return null;
        }
        C0435c c0435c = new C0435c(response);
        try {
            bVarJ0 = ne.d.j0(this.cache, companion.b(response.getRequest().getUrl()), 0L, 2, null);
            if (bVarJ0 == null) {
                return null;
            }
            try {
                c0435c.f(bVarJ0);
                return new d(this, bVarJ0);
            } catch (IOException unused2) {
                b(bVarJ0);
                return null;
            }
        } catch (IOException unused3) {
            bVarJ0 = null;
        }
    }

    public final void D(B request) {
        kotlin.jvm.internal.l.g(request, "request");
        this.cache.w1(INSTANCE.b(request.getUrl()));
    }

    public final void I(int i10) {
        this.writeAbortCount = i10;
    }

    public final void S(int i10) {
        this.writeSuccessCount = i10;
    }

    public final synchronized void T() {
        this.hitCount++;
    }

    public final synchronized void b0(ne.c cacheStrategy) {
        try {
            kotlin.jvm.internal.l.g(cacheStrategy, "cacheStrategy");
            this.requestCount++;
            if (cacheStrategy.getNetworkRequest() != null) {
                this.networkCount++;
            } else if (cacheStrategy.getCacheResponse() != null) {
                this.hitCount++;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final D c(B request) {
        kotlin.jvm.internal.l.g(request, "request");
        try {
            ne.d.C0466d c0466dM0 = this.cache.m0(INSTANCE.b(request.getUrl()));
            if (c0466dM0 == null) {
                return null;
            }
            try {
                C0435c c0435c = new C0435c(c0466dM0.c(0));
                D d10 = c0435c.d(c0466dM0);
                if (c0435c.b(request, d10)) {
                    return d10;
                }
                E body = d10.getBody();
                if (body != null) {
                    le.e.m(body);
                }
                return null;
            } catch (IOException unused) {
                le.e.m(c0466dM0);
                return null;
            }
        } catch (IOException unused2) {
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.cache.close();
    }

    public final void e0(D cached, D network) {
        ne.d.b bVarB;
        kotlin.jvm.internal.l.g(cached, "cached");
        kotlin.jvm.internal.l.g(network, "network");
        C0435c c0435c = new C0435c(network);
        E body = cached.getBody();
        kotlin.jvm.internal.l.e(body, "null cannot be cast to non-null type okhttp3.Cache.CacheResponseBody");
        try {
            bVarB = ((a) body).getSnapshot().b();
            if (bVarB == null) {
                return;
            }
            try {
                c0435c.f(bVarB);
                bVarB.b();
            } catch (IOException unused) {
                b(bVarB);
            }
        } catch (IOException unused2) {
            bVarB = null;
        }
    }

    @Override // java.io.Flushable
    public void flush() {
        this.cache.flush();
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final int getWriteAbortCount() {
        return this.writeAbortCount;
    }

    /* JADX INFO: renamed from: t, reason: from getter */
    public final int getWriteSuccessCount() {
        return this.writeSuccessCount;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2910c(File directory, long j10) {
        this(directory, j10, te.a.f46881b);
        kotlin.jvm.internal.l.g(directory, "directory");
    }

    /* JADX INFO: renamed from: ke.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Cache.kt */
    @Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\t\b\u0002\u0018\u0000 B2\u00020\u0001:\u0001$B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\bJ\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\r\u0010\u000eJ%\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u000f2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0018\u001a\u00020\u00122\n\u0010\u0017\u001a\u00060\u0015R\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001d\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u001d\u0010\u001eJ\u0019\u0010!\u001a\u00020\u00062\n\u0010 \u001a\u00060\u001fR\u00020\u0016¢\u0006\u0004\b!\u0010\"R\u0014\u0010&\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010)\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010(R\u0014\u0010,\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010+R\u0014\u0010/\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010.R\u0014\u00102\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u00101R\u0014\u00103\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010+R\u0014\u00105\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u0010(R\u0016\u00109\u001a\u0004\u0018\u0001068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u0014\u0010=\u001a\u00020:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u0014\u0010?\u001a\u00020:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010<R\u0014\u0010A\u001a\u00020\u001c8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b$\u0010@¨\u0006C"}, d2 = {"Lke/c$c;", "", "Lze/L;", "rawSource", "<init>", "(Lze/L;)V", "Lke/D;", "response", "(Lke/D;)V", "Lze/g;", "source", "", "Ljava/security/cert/Certificate;", "c", "(Lze/g;)Ljava/util/List;", "Lze/f;", "sink", "certificates", "Lqc/E;", "e", "(Lze/f;Ljava/util/List;)V", "Lne/d$b;", "Lne/d;", "editor", "f", "(Lne/d$b;)V", "Lke/B;", "request", "", "b", "(Lke/B;Lke/D;)Z", "Lne/d$d;", "snapshot", "d", "(Lne/d$d;)Lke/D;", "Lke/u;", "a", "Lke/u;", "url", "Lke/t;", "Lke/t;", "varyHeaders", "", "Ljava/lang/String;", "requestMethod", "Lke/A;", "Lke/A;", "protocol", "", "I", "code", "message", "g", "responseHeaders", "Lke/s;", "h", "Lke/s;", "handshake", "", "i", "J", "sentRequestMillis", "j", "receivedResponseMillis", "()Z", "isHttps", "k", "okhttp"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
    private static final class C0435c {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static final String f38274l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private static final String f38275m;

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final u url;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final t varyHeaders;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final String requestMethod;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private final A protocol;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        private final int code;

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
        private final String message;

        /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
        private final t responseHeaders;

        /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
        private final s handshake;

        /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
        private final long sentRequestMillis;

        /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
        private final long receivedResponseMillis;

        static {
            StringBuilder sb2 = new StringBuilder();
            ue.j.Companion companion = ue.j.INSTANCE;
            sb2.append(companion.g().g());
            sb2.append("-Sent-Millis");
            f38274l = sb2.toString();
            f38275m = companion.g().g() + "-Received-Millis";
        }

        public C0435c(L rawSource) throws IOException {
            kotlin.jvm.internal.l.g(rawSource, "rawSource");
            try {
                InterfaceC3375g interfaceC3375gD = ze.w.d(rawSource);
                String strA1 = interfaceC3375gD.a1();
                u uVarF = u.INSTANCE.f(strA1);
                if (uVarF == null) {
                    IOException iOException = new IOException("Cache corruption for " + strA1);
                    ue.j.INSTANCE.g().k("cache corruption", 5, iOException);
                    throw iOException;
                }
                this.url = uVarF;
                this.requestMethod = interfaceC3375gD.a1();
                t.a aVar = new t.a();
                int iC = C2910c.INSTANCE.c(interfaceC3375gD);
                for (int i10 = 0; i10 < iC; i10++) {
                    aVar.b(interfaceC3375gD.a1());
                }
                this.varyHeaders = aVar.e();
                qe.k kVarA = qe.k.INSTANCE.a(interfaceC3375gD.a1());
                this.protocol = kVarA.protocol;
                this.code = kVarA.code;
                this.message = kVarA.message;
                t.a aVar2 = new t.a();
                int iC2 = C2910c.INSTANCE.c(interfaceC3375gD);
                for (int i11 = 0; i11 < iC2; i11++) {
                    aVar2.b(interfaceC3375gD.a1());
                }
                String str = f38274l;
                String strF = aVar2.f(str);
                String str2 = f38275m;
                String strF2 = aVar2.f(str2);
                aVar2.h(str);
                aVar2.h(str2);
                this.sentRequestMillis = strF != null ? Long.parseLong(strF) : 0L;
                this.receivedResponseMillis = strF2 != null ? Long.parseLong(strF2) : 0L;
                this.responseHeaders = aVar2.e();
                if (a()) {
                    String strA2 = interfaceC3375gD.a1();
                    if (strA2.length() > 0) {
                        throw new IOException("expected \"\" but was \"" + strA2 + '\"');
                    }
                    this.handshake = s.INSTANCE.b(!interfaceC3375gD.X() ? G.INSTANCE.a(interfaceC3375gD.a1()) : G.SSL_3_0, C2916i.INSTANCE.b(interfaceC3375gD.a1()), c(interfaceC3375gD), c(interfaceC3375gD));
                } else {
                    this.handshake = null;
                }
                p262qc.E e10 = p262qc.E.f45250a;
                Cc.a.a(rawSource, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    Cc.a.a(rawSource, th);
                    throw th2;
                }
            }
        }

        private final boolean a() {
            return kotlin.jvm.internal.l.c(this.url.getScheme(), "https");
        }

        private final List<Certificate> c(InterfaceC3375g source) throws IOException {
            int iC = C2910c.INSTANCE.c(source);
            if (iC == -1) {
                return C3181o.l();
            }
            try {
                CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
                ArrayList arrayList = new ArrayList(iC);
                for (int i10 = 0; i10 < iC; i10++) {
                    String strA1 = source.a1();
                    C3373e c3373e = new C3373e();
                    C3376h c3376hA = C3376h.INSTANCE.a(strA1);
                    if (c3376hA == null) {
                        throw new IOException("Corrupt certificate in cache entry");
                    }
                    c3373e.x(c3376hA);
                    arrayList.add(certificateFactory.generateCertificate(c3373e.H1()));
                }
                return arrayList;
            } catch (CertificateException e10) {
                throw new IOException(e10.getMessage());
            }
        }

        private final void e(InterfaceC3374f sink, List<? extends Certificate> certificates) throws IOException {
            try {
                sink.B1(certificates.size()).Y(10);
                Iterator<? extends Certificate> it = certificates.iterator();
                while (it.hasNext()) {
                    byte[] bytes = it.next().getEncoded();
                    C3376h.Companion companion = C3376h.INSTANCE;
                    kotlin.jvm.internal.l.f(bytes, "bytes");
                    sink.A0(C3376h.Companion.g(companion, bytes, 0, 0, 3, null).b()).Y(10);
                }
            } catch (CertificateEncodingException e10) {
                throw new IOException(e10.getMessage());
            }
        }

        public final boolean b(B request, D response) {
            kotlin.jvm.internal.l.g(request, "request");
            kotlin.jvm.internal.l.g(response, "response");
            return kotlin.jvm.internal.l.c(this.url, request.getUrl()) && kotlin.jvm.internal.l.c(this.requestMethod, request.getMethod()) && C2910c.INSTANCE.g(response, this.varyHeaders, request);
        }

        public final D d(ne.d.C0466d snapshot) {
            kotlin.jvm.internal.l.g(snapshot, "snapshot");
            String strB = this.responseHeaders.b("Content-Type");
            String strB2 = this.responseHeaders.b("Content-Length");
            return new D.a().r(new B.a().n(this.url).g(this.requestMethod, null).f(this.varyHeaders).b()).p(this.protocol).g(this.code).m(this.message).k(this.responseHeaders).b(new a(snapshot, strB, strB2)).i(this.handshake).s(this.sentRequestMillis).q(this.receivedResponseMillis).c();
        }

        public final void f(ne.d.b editor) throws IOException {
            kotlin.jvm.internal.l.g(editor, "editor");
            InterfaceC3374f interfaceC3374fC = ze.w.c(editor.f(0));
            try {
                interfaceC3374fC.A0(this.url.getUrl()).Y(10);
                interfaceC3374fC.A0(this.requestMethod).Y(10);
                interfaceC3374fC.B1(this.varyHeaders.size()).Y(10);
                int size = this.varyHeaders.size();
                for (int i10 = 0; i10 < size; i10++) {
                    interfaceC3374fC.A0(this.varyHeaders.c(i10)).A0(": ").A0(this.varyHeaders.q(i10)).Y(10);
                }
                interfaceC3374fC.A0(new qe.k(this.protocol, this.code, this.message).toString()).Y(10);
                interfaceC3374fC.B1(this.responseHeaders.size() + 2).Y(10);
                int size2 = this.responseHeaders.size();
                for (int i11 = 0; i11 < size2; i11++) {
                    interfaceC3374fC.A0(this.responseHeaders.c(i11)).A0(": ").A0(this.responseHeaders.q(i11)).Y(10);
                }
                interfaceC3374fC.A0(f38274l).A0(": ").B1(this.sentRequestMillis).Y(10);
                interfaceC3374fC.A0(f38275m).A0(": ").B1(this.receivedResponseMillis).Y(10);
                if (a()) {
                    interfaceC3374fC.Y(10);
                    s sVar = this.handshake;
                    kotlin.jvm.internal.l.d(sVar);
                    interfaceC3374fC.A0(sVar.getCipherSuite().getJavaName()).Y(10);
                    e(interfaceC3374fC, this.handshake.d());
                    e(interfaceC3374fC, this.handshake.c());
                    interfaceC3374fC.A0(this.handshake.getTlsVersion().getJavaName()).Y(10);
                }
                p262qc.E e10 = p262qc.E.f45250a;
                Cc.a.a(interfaceC3374fC, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    Cc.a.a(interfaceC3374fC, th);
                    throw th2;
                }
            }
        }

        public C0435c(D response) {
            kotlin.jvm.internal.l.g(response, "response");
            this.url = response.getRequest().getUrl();
            this.varyHeaders = C2910c.INSTANCE.f(response);
            this.requestMethod = response.getRequest().getMethod();
            this.protocol = response.getProtocol();
            this.code = response.getCode();
            this.message = response.getMessage();
            this.responseHeaders = response.getHeaders();
            this.handshake = response.getHandshake();
            this.sentRequestMillis = response.getSentRequestAtMillis();
            this.receivedResponseMillis = response.getReceivedResponseAtMillis();
        }
    }
}
