package ne;

import app.notifee.core.event.NotificationEvent;
import java.util.Date;
import java.util.concurrent.TimeUnit;
import ke.B;
import ke.C2911d;
import ke.D;
import ke.t;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: CacheStrategy.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 \u000e2\u00020\u0001:\u0002\b\nB\u001d\b\u0000\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\f\u001a\u0004\b\b\u0010\r¨\u0006\u000f"}, d2 = {"Lne/c;", "", "Lke/B;", "networkRequest", "Lke/D;", "cacheResponse", "<init>", "(Lke/B;Lke/D;)V", "a", "Lke/B;", "b", "()Lke/B;", "Lke/D;", "()Lke/D;", "c", "okhttp"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
public final class c {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final B networkRequest;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final D cacheResponse;

    /* JADX INFO: renamed from: ne.c$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: CacheStrategy.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lne/c$a;", "", "<init>", "()V", "Lke/D;", "response", "Lke/B;", "request", "", "a", "(Lke/D;Lke/B;)Z", "okhttp"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Code duplicated, block: B:24:0x003b  */
        public final boolean a(D response, B request) {
            l.g(response, "response");
            l.g(request, "request");
            int code = response.getCode();
            if (code != 200 && code != 410 && code != 414 && code != 501 && code != 203 && code != 204) {
                if (code == 307) {
                    if (D.b0(response, "Expires", null, 2, null) == null && response.c().getMaxAgeSeconds() == -1 && !response.c().getIsPublic() && !response.c().getIsPrivate()) {
                        return false;
                    }
                } else if (code != 308 && code != 404 && code != 405) {
                    switch (code) {
                        case 300:
                        case 301:
                            break;
                        case 302:
                            if (D.b0(response, "Expires", null, 2, null) == null) {
                                return false;
                            }
                            break;
                        default:
                            return false;
                    }
                }
            }
            return (response.c().getNoStore() || request.b().getNoStore()) ? false : true;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: CacheStrategy.kt */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0012\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\r¢\u0006\u0004\b\u0015\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0016R\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u001aR\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u001cR\u0018\u0010 \u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u001fR\u0018\u0010!\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u001cR\u0018\u0010#\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010\u001fR\u0018\u0010%\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010\u001cR\u0016\u0010'\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010\u0016R\u0016\u0010)\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010\u0016R\u0018\u0010+\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010\u001fR\u0016\u0010/\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.¨\u00060"}, d2 = {"Lne/c$b;", "", "", "nowMillis", "Lke/B;", "request", "Lke/D;", "cacheResponse", "<init>", "(JLke/B;Lke/D;)V", "", "f", "()Z", "Lne/c;", "c", "()Lne/c;", "d", "()J", "a", "e", "(Lke/B;)Z", "b", "J", "Lke/B;", "getRequest$okhttp", "()Lke/B;", "Lke/D;", "Ljava/util/Date;", "Ljava/util/Date;", "servedDate", "", "Ljava/lang/String;", "servedDateString", "lastModified", "g", "lastModifiedString", "h", "expires", "i", "sentRequestMillis", "j", "receivedResponseMillis", "k", "etag", "", "l", "I", "ageSeconds", "okhttp"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final long nowMillis;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final B request;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final D cacheResponse;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private Date servedDate;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        private String servedDateString;

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
        private Date lastModified;

        /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
        private String lastModifiedString;

        /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
        private Date expires;

        /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
        private long sentRequestMillis;

        /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
        private long receivedResponseMillis;

        /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
        private String etag;

        /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
        private int ageSeconds;

        public b(long j10, B request, D d10) {
            l.g(request, "request");
            this.nowMillis = j10;
            this.request = request;
            this.cacheResponse = d10;
            this.ageSeconds = -1;
            if (d10 != null) {
                this.sentRequestMillis = d10.getSentRequestAtMillis();
                this.receivedResponseMillis = d10.getReceivedResponseAtMillis();
                t headers = d10.getHeaders();
                int size = headers.size();
                for (int i10 = 0; i10 < size; i10++) {
                    String strC = headers.c(i10);
                    String strQ = headers.q(i10);
                    if (Zd.l.t(strC, "Date", true)) {
                        this.servedDate = qe.c.a(strQ);
                        this.servedDateString = strQ;
                    } else if (Zd.l.t(strC, "Expires", true)) {
                        this.expires = qe.c.a(strQ);
                    } else if (Zd.l.t(strC, "Last-Modified", true)) {
                        this.lastModified = qe.c.a(strQ);
                        this.lastModifiedString = strQ;
                    } else if (Zd.l.t(strC, "ETag", true)) {
                        this.etag = strQ;
                    } else if (Zd.l.t(strC, "Age", true)) {
                        this.ageSeconds = le.e.Y(strQ, -1);
                    }
                }
            }
        }

        private final long a() {
            Date date = this.servedDate;
            long jMax = date != null ? Math.max(0L, this.receivedResponseMillis - date.getTime()) : 0L;
            int i10 = this.ageSeconds;
            if (i10 != -1) {
                jMax = Math.max(jMax, TimeUnit.SECONDS.toMillis(i10));
            }
            long j10 = this.receivedResponseMillis;
            return jMax + (j10 - this.sentRequestMillis) + (this.nowMillis - j10);
        }

        private final c c() {
            String str;
            if (this.cacheResponse == null) {
                return new c(this.request, null);
            }
            if (this.request.g() && this.cacheResponse.getHandshake() == null) {
                return new c(this.request, null);
            }
            if (!c.INSTANCE.a(this.cacheResponse, this.request)) {
                return new c(this.request, null);
            }
            C2911d c2911dB = this.request.b();
            if (c2911dB.getNoCache() || e(this.request)) {
                return new c(this.request, null);
            }
            C2911d c2911dC = this.cacheResponse.c();
            long jA = a();
            long jD = d();
            if (c2911dB.getMaxAgeSeconds() != -1) {
                jD = Math.min(jD, TimeUnit.SECONDS.toMillis(c2911dB.getMaxAgeSeconds()));
            }
            long millis = 0;
            long millis2 = c2911dB.getMinFreshSeconds() != -1 ? TimeUnit.SECONDS.toMillis(c2911dB.getMinFreshSeconds()) : 0L;
            if (!c2911dC.getMustRevalidate() && c2911dB.getMaxStaleSeconds() != -1) {
                millis = TimeUnit.SECONDS.toMillis(c2911dB.getMaxStaleSeconds());
            }
            if (!c2911dC.getNoCache()) {
                long j10 = millis2 + jA;
                if (j10 < millis + jD) {
                    D.a aVarM0 = this.cacheResponse.m0();
                    if (j10 >= jD) {
                        aVarM0.a("Warning", "110 HttpURLConnection \"Response is stale\"");
                    }
                    if (jA > 86400000 && f()) {
                        aVarM0.a("Warning", "113 HttpURLConnection \"Heuristic expiration\"");
                    }
                    return new c(null, aVarM0.c());
                }
            }
            String str2 = this.etag;
            if (str2 != null) {
                str = "If-None-Match";
            } else {
                if (this.lastModified != null) {
                    str2 = this.lastModifiedString;
                } else {
                    if (this.servedDate == null) {
                        return new c(this.request, null);
                    }
                    str2 = this.servedDateString;
                }
                str = "If-Modified-Since";
            }
            t.a aVarN = this.request.getHeaders().n();
            l.d(str2);
            aVarN.c(str, str2);
            return new c(this.request.i().f(aVarN.e()).b(), this.cacheResponse);
        }

        private final long d() {
            D d10 = this.cacheResponse;
            l.d(d10);
            C2911d c2911dC = d10.c();
            if (c2911dC.getMaxAgeSeconds() != -1) {
                return TimeUnit.SECONDS.toMillis(c2911dC.getMaxAgeSeconds());
            }
            Date date = this.expires;
            if (date != null) {
                Date date2 = this.servedDate;
                long time = date.getTime() - (date2 != null ? date2.getTime() : this.receivedResponseMillis);
                if (time > 0) {
                    return time;
                }
                return 0L;
            }
            if (this.lastModified == null || this.cacheResponse.getRequest().getUrl().n() != null) {
                return 0L;
            }
            Date date3 = this.servedDate;
            long time2 = date3 != null ? date3.getTime() : this.sentRequestMillis;
            Date date4 = this.lastModified;
            l.d(date4);
            long time3 = time2 - date4.getTime();
            if (time3 > 0) {
                return time3 / ((long) 10);
            }
            return 0L;
        }

        private final boolean e(B request) {
            return (request.d("If-Modified-Since") == null && request.d("If-None-Match") == null) ? false : true;
        }

        private final boolean f() {
            D d10 = this.cacheResponse;
            l.d(d10);
            return d10.c().getMaxAgeSeconds() == -1 && this.expires == null;
        }

        public final c b() {
            c cVarC = c();
            return (cVarC.getNetworkRequest() == null || !this.request.b().getOnlyIfCached()) ? cVarC : new c(null, null);
        }
    }

    public c(B b10, D d10) {
        this.networkRequest = b10;
        this.cacheResponse = d10;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final D getCacheResponse() {
        return this.cacheResponse;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final B getNetworkRequest() {
        return this.networkRequest;
    }
}
