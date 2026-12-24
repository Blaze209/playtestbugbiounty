package ke;

import app.notifee.core.event.NotificationEvent;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: ke.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CacheControl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0019\u0018\u0000 (2\u00020\u0001:\u0002\u0016\u001aBs\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\u0006\u0010\f\u001a\u00020\u0005\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\u0006\u0010\u000e\u001a\u00020\u0002\u0012\u0006\u0010\u000f\u001a\u00020\u0002\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0004\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u001a\u0010\u0017\u001a\u0004\b\u001b\u0010\u0019R\u0017\u0010\u0006\u001a\u00020\u00058\u0007¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u001eR\u0017\u0010\u0007\u001a\u00020\u00058\u0007¢\u0006\f\n\u0004\b\u001f\u0010\u001d\u001a\u0004\b\u0007\u0010\u001eR\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u0017\u001a\u0004\b\u0016\u0010\u0019R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\u0017\u001a\u0004\b\u001a\u0010\u0019R\u0017\u0010\n\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0018\u0010\u0017\u001a\u0004\b!\u0010\u0019R\u0017\u0010\u000b\u001a\u00020\u00058\u0007¢\u0006\f\n\u0004\b\u001b\u0010\u001d\u001a\u0004\b\u001f\u0010\u001eR\u0017\u0010\f\u001a\u00020\u00058\u0007¢\u0006\f\n\u0004\b\"\u0010\u001d\u001a\u0004\b \u0010\u001eR\u0017\u0010\r\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b#\u0010\u0017\u001a\u0004\b\"\u0010\u0019R\u0017\u0010\u000e\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b$\u0010\u0017\u001a\u0004\b\u000e\u0010\u0019R\u0017\u0010\u000f\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b%\u0010\u0017\u001a\u0004\b\u000f\u0010\u0019R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'¨\u0006)"}, d2 = {"Lke/d;", "", "", "noCache", "noStore", "", "maxAgeSeconds", "sMaxAgeSeconds", "isPrivate", "isPublic", "mustRevalidate", "maxStaleSeconds", "minFreshSeconds", "onlyIfCached", "noTransform", "immutable", "", "headerValue", "<init>", "(ZZIIZZZIIZZZLjava/lang/String;)V", "toString", "()Ljava/lang/String;", "a", "Z", "g", "()Z", "b", "h", "c", "I", "()I", "d", "e", "f", "i", "j", "k", "l", "m", "Ljava/lang/String;", "n", "okhttp"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
public final class C2911d {

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final C2911d f38294o = new a().d().a();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final C2911d f38295p = new a().f().c(Integer.MAX_VALUE, TimeUnit.SECONDS).a();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final boolean noCache;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final boolean noStore;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final int maxAgeSeconds;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final int sMaxAgeSeconds;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final boolean isPrivate;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final boolean isPublic;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final boolean mustRevalidate;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final int maxStaleSeconds;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final int minFreshSeconds;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final boolean onlyIfCached;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final boolean noTransform;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final boolean immutable;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private String headerValue;

    /* JADX INFO: renamed from: ke.d$a */
    /* JADX INFO: compiled from: CacheControl.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\r\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\b\u001a\u00020\u0000¢\u0006\u0004\b\b\u0010\tJ\r\u0010\n\u001a\u00020\u0000¢\u0006\u0004\b\n\u0010\tJ\u001d\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\u0000¢\u0006\u0004\b\u0010\u0010\tJ\r\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0016\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0015R\u0016\u0010\u0017\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\u0015R\u0016\u0010\u0019\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u0018R\u0016\u0010\u001a\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\u0018R\u0016\u0010\u001b\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u0018R\u0016\u0010\u001c\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0015R\u0016\u0010\u001e\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u0015R\u0016\u0010 \u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010\u0015¨\u0006!"}, d2 = {"Lke/d$a;", "", "<init>", "()V", "", "", "b", "(J)I", "d", "()Lke/d$a;", "e", "maxStale", "Ljava/util/concurrent/TimeUnit;", "timeUnit", "c", "(ILjava/util/concurrent/TimeUnit;)Lke/d$a;", "f", "Lke/d;", "a", "()Lke/d;", "", "Z", "noCache", "noStore", "I", "maxAgeSeconds", "maxStaleSeconds", "minFreshSeconds", "onlyIfCached", "g", "noTransform", "h", "immutable", "okhttp"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private boolean noCache;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private boolean noStore;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private int maxAgeSeconds = -1;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private int maxStaleSeconds = -1;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        private int minFreshSeconds = -1;

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
        private boolean onlyIfCached;

        /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
        private boolean noTransform;

        /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
        private boolean immutable;

        private final int b(long j10) {
            if (j10 > 2147483647L) {
                return Integer.MAX_VALUE;
            }
            return (int) j10;
        }

        public final C2911d a() {
            return new C2911d(this.noCache, this.noStore, this.maxAgeSeconds, -1, false, false, false, this.maxStaleSeconds, this.minFreshSeconds, this.onlyIfCached, this.noTransform, this.immutable, null, null);
        }

        public final a c(int maxStale, TimeUnit timeUnit) {
            kotlin.jvm.internal.l.g(timeUnit, "timeUnit");
            if (maxStale >= 0) {
                this.maxStaleSeconds = b(timeUnit.toSeconds(maxStale));
                return this;
            }
            throw new IllegalArgumentException(("maxStale < 0: " + maxStale).toString());
        }

        public final a d() {
            this.noCache = true;
            return this;
        }

        public final a e() {
            this.noStore = true;
            return this;
        }

        public final a f() {
            this.onlyIfCached = true;
            return this;
        }
    }

    /* JADX INFO: renamed from: ke.d$b, reason: from kotlin metadata */
    /* JADX INFO: compiled from: CacheControl.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\b\u001a\u00020\u0006*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0010¨\u0006\u0012"}, d2 = {"Lke/d$b;", "", "<init>", "()V", "", "characters", "", "startIndex", "a", "(Ljava/lang/String;Ljava/lang/String;I)I", "Lke/t;", "headers", "Lke/d;", "b", "(Lke/t;)Lke/d;", "FORCE_CACHE", "Lke/d;", "FORCE_NETWORK", "okhttp"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final int a(String str, String str2, int i10) {
            int length = str.length();
            while (i10 < length) {
                if (Zd.l.L(str2, str.charAt(i10), false, 2, null)) {
                    return i10;
                }
                i10++;
            }
            return str.length();
        }

        /* JADX WARN: Code duplicated, block: B:15:0x004b  */
        /* JADX WARN: Code duplicated, block: B:17:0x0068  */
        /* JADX WARN: Code duplicated, block: B:28:0x00c1  */
        /* JADX WARN: Code duplicated, block: B:32:0x00d0  */
        /* JADX WARN: Code duplicated, block: B:34:0x00d8  */
        /* JADX WARN: Code duplicated, block: B:36:0x00e0  */
        /* JADX WARN: Code duplicated, block: B:37:0x00e5  */
        /* JADX WARN: Code duplicated, block: B:39:0x00ed  */
        /* JADX WARN: Code duplicated, block: B:41:0x00f6  */
        /* JADX WARN: Code duplicated, block: B:43:0x00fe  */
        /* JADX WARN: Code duplicated, block: B:44:0x0104  */
        /* JADX WARN: Code duplicated, block: B:46:0x010c  */
        /* JADX WARN: Code duplicated, block: B:47:0x0111  */
        /* JADX WARN: Code duplicated, block: B:49:0x0119  */
        /* JADX WARN: Code duplicated, block: B:50:0x011e  */
        /* JADX WARN: Code duplicated, block: B:52:0x0126  */
        /* JADX WARN: Code duplicated, block: B:53:0x012c  */
        /* JADX WARN: Code duplicated, block: B:55:0x0134  */
        /* JADX WARN: Code duplicated, block: B:56:0x013c  */
        /* JADX WARN: Code duplicated, block: B:58:0x0144  */
        /* JADX WARN: Code duplicated, block: B:59:0x014a  */
        /* JADX WARN: Code duplicated, block: B:61:0x0153  */
        /* JADX WARN: Code duplicated, block: B:62:0x015a  */
        /* JADX WARN: Code duplicated, block: B:64:0x0162  */
        /* JADX WARN: Code duplicated, block: B:65:0x0169  */
        /* JADX WARN: Code duplicated, block: B:67:0x0171  */
        public final C2911d b(t headers) {
            int iA;
            int iA2;
            String string;
            int i10;
            String string2;
            t headers2 = headers;
            kotlin.jvm.internal.l.g(headers2, "headers");
            int size = headers.size();
            boolean z10 = true;
            boolean z11 = true;
            int i11 = 0;
            String str = null;
            boolean z12 = false;
            boolean z13 = false;
            int iY = -1;
            int iY2 = -1;
            boolean z14 = false;
            boolean z15 = false;
            boolean z16 = false;
            int iY3 = -1;
            int iY4 = -1;
            boolean z17 = false;
            boolean z18 = false;
            boolean z19 = false;
            while (i11 < size) {
                String strC = headers2.c(i11);
                String strQ = headers2.q(i11);
                if (Zd.l.t(strC, "Cache-Control", z10)) {
                    if (str == null) {
                        str = strQ;
                    }
                    iA = 0;
                    while (iA < strQ.length()) {
                        iA2 = a(strQ, "=,;", iA);
                        String strSubstring = strQ.substring(iA, iA2);
                        kotlin.jvm.internal.l.f(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                        string = Zd.l.a1(strSubstring).toString();
                        if (iA2 != strQ.length()) {
                            i10 = size;
                            if (strQ.charAt(iA2) == ',' && strQ.charAt(iA2) != ';') {
                                int iD = le.e.D(strQ, iA2 + 1);
                                if (iD >= strQ.length() || strQ.charAt(iD) != '\"') {
                                    iA = a(strQ, ",;", iD);
                                    String strSubstring2 = strQ.substring(iD, iA);
                                    kotlin.jvm.internal.l.f(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
                                    string2 = Zd.l.a1(strSubstring2).toString();
                                } else {
                                    int i12 = iD + 1;
                                    int iY5 = Zd.l.Y(strQ, '\"', i12, false, 4, null);
                                    string2 = strQ.substring(i12, iY5);
                                    kotlin.jvm.internal.l.f(string2, "this as java.lang.String…ing(startIndex, endIndex)");
                                    iA = iY5 + 1;
                                }
                            }
                            z10 = true;
                            if (Zd.l.t("no-cache", string, true)) {
                                z12 = true;
                            } else if (Zd.l.t("no-store", string, true)) {
                                z13 = true;
                            } else if (Zd.l.t("max-age", string, true)) {
                                iY = le.e.Y(string2, -1);
                            } else if (Zd.l.t("s-maxage", string, true)) {
                                iY2 = le.e.Y(string2, -1);
                            } else if (Zd.l.t("private", string, true)) {
                                z14 = true;
                            } else if (Zd.l.t("public", string, true)) {
                                z15 = true;
                            } else if (Zd.l.t("must-revalidate", string, true)) {
                                z16 = true;
                            } else if (Zd.l.t("max-stale", string, true)) {
                                iY3 = le.e.Y(string2, Integer.MAX_VALUE);
                            } else if (Zd.l.t("min-fresh", string, true)) {
                                iY4 = le.e.Y(string2, -1);
                            } else if (Zd.l.t("only-if-cached", string, true)) {
                                z17 = true;
                            } else if (Zd.l.t("no-transform", string, true)) {
                                z18 = true;
                            } else if (Zd.l.t("immutable", string, true)) {
                                z19 = true;
                            }
                            size = i10;
                        } else {
                            i10 = size;
                        }
                        iA = iA2 + 1;
                        string2 = null;
                        z10 = true;
                        if (Zd.l.t("no-cache", string, true)) {
                            z12 = true;
                        } else if (Zd.l.t("no-store", string, true)) {
                            z13 = true;
                        } else if (Zd.l.t("max-age", string, true)) {
                            iY = le.e.Y(string2, -1);
                        } else if (Zd.l.t("s-maxage", string, true)) {
                            iY2 = le.e.Y(string2, -1);
                        } else if (Zd.l.t("private", string, true)) {
                            z14 = true;
                        } else if (Zd.l.t("public", string, true)) {
                            z15 = true;
                        } else if (Zd.l.t("must-revalidate", string, true)) {
                            z16 = true;
                        } else if (Zd.l.t("max-stale", string, true)) {
                            iY3 = le.e.Y(string2, Integer.MAX_VALUE);
                        } else if (Zd.l.t("min-fresh", string, true)) {
                            iY4 = le.e.Y(string2, -1);
                        } else if (Zd.l.t("only-if-cached", string, true)) {
                            z17 = true;
                        } else if (Zd.l.t("no-transform", string, true)) {
                            z18 = true;
                        } else if (Zd.l.t("immutable", string, true)) {
                            z19 = true;
                        }
                        size = i10;
                    }
                    i11++;
                    headers2 = headers;
                    size = size;
                } else {
                    if (Zd.l.t(strC, "Pragma", z10)) {
                    }
                    i11++;
                    headers2 = headers;
                    size = size;
                }
                z11 = false;
                iA = 0;
                while (iA < strQ.length()) {
                    iA2 = a(strQ, "=,;", iA);
                    String strSubstring3 = strQ.substring(iA, iA2);
                    kotlin.jvm.internal.l.f(strSubstring3, "this as java.lang.String…ing(startIndex, endIndex)");
                    string = Zd.l.a1(strSubstring3).toString();
                    if (iA2 != strQ.length()) {
                        i10 = size;
                        if (strQ.charAt(iA2) == ',') {
                        }
                        z10 = true;
                        if (Zd.l.t("no-cache", string, true)) {
                            z12 = true;
                        } else if (Zd.l.t("no-store", string, true)) {
                            z13 = true;
                        } else if (Zd.l.t("max-age", string, true)) {
                            iY = le.e.Y(string2, -1);
                        } else if (Zd.l.t("s-maxage", string, true)) {
                            iY2 = le.e.Y(string2, -1);
                        } else if (Zd.l.t("private", string, true)) {
                            z14 = true;
                        } else if (Zd.l.t("public", string, true)) {
                            z15 = true;
                        } else if (Zd.l.t("must-revalidate", string, true)) {
                            z16 = true;
                        } else if (Zd.l.t("max-stale", string, true)) {
                            iY3 = le.e.Y(string2, Integer.MAX_VALUE);
                        } else if (Zd.l.t("min-fresh", string, true)) {
                            iY4 = le.e.Y(string2, -1);
                        } else if (Zd.l.t("only-if-cached", string, true)) {
                            z17 = true;
                        } else if (Zd.l.t("no-transform", string, true)) {
                            z18 = true;
                        } else if (Zd.l.t("immutable", string, true)) {
                            z19 = true;
                        }
                        size = i10;
                    } else {
                        i10 = size;
                    }
                    iA = iA2 + 1;
                    string2 = null;
                    z10 = true;
                    if (Zd.l.t("no-cache", string, true)) {
                        z12 = true;
                    } else if (Zd.l.t("no-store", string, true)) {
                        z13 = true;
                    } else if (Zd.l.t("max-age", string, true)) {
                        iY = le.e.Y(string2, -1);
                    } else if (Zd.l.t("s-maxage", string, true)) {
                        iY2 = le.e.Y(string2, -1);
                    } else if (Zd.l.t("private", string, true)) {
                        z14 = true;
                    } else if (Zd.l.t("public", string, true)) {
                        z15 = true;
                    } else if (Zd.l.t("must-revalidate", string, true)) {
                        z16 = true;
                    } else if (Zd.l.t("max-stale", string, true)) {
                        iY3 = le.e.Y(string2, Integer.MAX_VALUE);
                    } else if (Zd.l.t("min-fresh", string, true)) {
                        iY4 = le.e.Y(string2, -1);
                    } else if (Zd.l.t("only-if-cached", string, true)) {
                        z17 = true;
                    } else if (Zd.l.t("no-transform", string, true)) {
                        z18 = true;
                    } else if (Zd.l.t("immutable", string, true)) {
                        z19 = true;
                    }
                    size = i10;
                }
                i11++;
                headers2 = headers;
                size = size;
            }
            return new C2911d(z12, z13, iY, iY2, z14, z15, z16, iY3, iY4, z17, z18, z19, !z11 ? null : str, null);
        }

        private Companion() {
        }
    }

    public /* synthetic */ C2911d(boolean z10, boolean z11, int i10, int i11, boolean z12, boolean z13, boolean z14, int i12, int i13, boolean z15, boolean z16, boolean z17, String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(z10, z11, i10, i11, z12, z13, z14, i12, i13, z15, z16, z17, str);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final boolean getIsPrivate() {
        return this.isPrivate;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getIsPublic() {
        return this.isPublic;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getMaxAgeSeconds() {
        return this.maxAgeSeconds;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final int getMaxStaleSeconds() {
        return this.maxStaleSeconds;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final int getMinFreshSeconds() {
        return this.minFreshSeconds;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final boolean getMustRevalidate() {
        return this.mustRevalidate;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final boolean getNoCache() {
        return this.noCache;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final boolean getNoStore() {
        return this.noStore;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final boolean getOnlyIfCached() {
        return this.onlyIfCached;
    }

    public String toString() {
        String str = this.headerValue;
        if (str != null) {
            return str;
        }
        StringBuilder sb2 = new StringBuilder();
        if (this.noCache) {
            sb2.append("no-cache, ");
        }
        if (this.noStore) {
            sb2.append("no-store, ");
        }
        if (this.maxAgeSeconds != -1) {
            sb2.append("max-age=");
            sb2.append(this.maxAgeSeconds);
            sb2.append(", ");
        }
        if (this.sMaxAgeSeconds != -1) {
            sb2.append("s-maxage=");
            sb2.append(this.sMaxAgeSeconds);
            sb2.append(", ");
        }
        if (this.isPrivate) {
            sb2.append("private, ");
        }
        if (this.isPublic) {
            sb2.append("public, ");
        }
        if (this.mustRevalidate) {
            sb2.append("must-revalidate, ");
        }
        if (this.maxStaleSeconds != -1) {
            sb2.append("max-stale=");
            sb2.append(this.maxStaleSeconds);
            sb2.append(", ");
        }
        if (this.minFreshSeconds != -1) {
            sb2.append("min-fresh=");
            sb2.append(this.minFreshSeconds);
            sb2.append(", ");
        }
        if (this.onlyIfCached) {
            sb2.append("only-if-cached, ");
        }
        if (this.noTransform) {
            sb2.append("no-transform, ");
        }
        if (this.immutable) {
            sb2.append("immutable, ");
        }
        if (sb2.length() == 0) {
            return "";
        }
        sb2.delete(sb2.length() - 2, sb2.length());
        String string = sb2.toString();
        kotlin.jvm.internal.l.f(string, "StringBuilder().apply(builderAction).toString()");
        this.headerValue = string;
        return string;
    }

    private C2911d(boolean z10, boolean z11, int i10, int i11, boolean z12, boolean z13, boolean z14, int i12, int i13, boolean z15, boolean z16, boolean z17, String str) {
        this.noCache = z10;
        this.noStore = z11;
        this.maxAgeSeconds = i10;
        this.sMaxAgeSeconds = i11;
        this.isPrivate = z12;
        this.isPublic = z13;
        this.mustRevalidate = z14;
        this.maxStaleSeconds = i12;
        this.minFreshSeconds = i13;
        this.onlyIfCached = z15;
        this.noTransform = z16;
        this.immutable = z17;
        this.headerValue = str;
    }
}
