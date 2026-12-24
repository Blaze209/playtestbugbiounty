package ke;

import app.notifee.core.event.NotificationEvent;
import java.net.URL;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import p277rc.C3181o;

/* JADX INFO: compiled from: Request.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001 BC\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0016\u0010\f\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000b\u0012\u0004\u0012\u00020\u00010\n¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000f\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\u0011J\u001b\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u00122\u0006\u0010\u000f\u001a\u00020\u0004¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0015\u0010\u0016J%\u0010\u0019\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00172\u000e\u0010\u0018\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u000b¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\u0005\u001a\u00020\u00048\u0007¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010\u001fR\u0017\u0010\u0007\u001a\u00020\u00068\u0007¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0007¢\u0006\f\n\u0004\b\u0010\u0010+\u001a\u0004\b \u0010,R*\u0010\f\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000b\u0012\u0004\u0012\u00020\u00010\n8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0013\u0010-\u001a\u0004\b'\u0010.R\u0018\u00101\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u00100R\u0011\u00105\u001a\u0002028F¢\u0006\u0006\u001a\u0004\b3\u00104R\u0011\u00107\u001a\u00020/8G¢\u0006\u0006\u001a\u0004\b$\u00106¨\u00068"}, d2 = {"Lke/B;", "", "Lke/u;", "url", "", "method", "Lke/t;", "headers", "Lke/C;", "body", "", "Ljava/lang/Class;", "tags", "<init>", "(Lke/u;Ljava/lang/String;Lke/t;Lke/C;Ljava/util/Map;)V", "name", "d", "(Ljava/lang/String;)Ljava/lang/String;", "", "e", "(Ljava/lang/String;)Ljava/util/List;", "j", "()Ljava/lang/Object;", "T", "type", "k", "(Ljava/lang/Class;)Ljava/lang/Object;", "Lke/B$a;", "i", "()Lke/B$a;", "toString", "()Ljava/lang/String;", "a", "Lke/u;", "l", "()Lke/u;", "b", "Ljava/lang/String;", "h", "c", "Lke/t;", "f", "()Lke/t;", "Lke/C;", "()Lke/C;", "Ljava/util/Map;", "()Ljava/util/Map;", "Lke/d;", "Lke/d;", "lazyCacheControl", "", "g", "()Z", "isHttps", "()Lke/d;", "cacheControl", "okhttp"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
public final class B {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final u url;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final String method;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final t headers;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final C body;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final Map<Class<?>, Object> tags;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private C2911d lazyCacheControl;

    public B(u url, String method, t headers, C c10, Map<Class<?>, ? extends Object> tags) {
        kotlin.jvm.internal.l.g(url, "url");
        kotlin.jvm.internal.l.g(method, "method");
        kotlin.jvm.internal.l.g(headers, "headers");
        kotlin.jvm.internal.l.g(tags, "tags");
        this.url = url;
        this.method = method;
        this.headers = headers;
        this.body = c10;
        this.tags = tags;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final C getBody() {
        return this.body;
    }

    public final C2911d b() {
        C2911d c2911d = this.lazyCacheControl;
        if (c2911d != null) {
            return c2911d;
        }
        C2911d c2911dB = C2911d.INSTANCE.b(this.headers);
        this.lazyCacheControl = c2911dB;
        return c2911dB;
    }

    public final Map<Class<?>, Object> c() {
        return this.tags;
    }

    public final String d(String name) {
        kotlin.jvm.internal.l.g(name, "name");
        return this.headers.b(name);
    }

    public final List<String> e(String name) {
        kotlin.jvm.internal.l.g(name, "name");
        return this.headers.r(name);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final t getHeaders() {
        return this.headers;
    }

    public final boolean g() {
        return this.url.getIsHttps();
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getMethod() {
        return this.method;
    }

    public final a i() {
        return new a(this);
    }

    public final Object j() {
        return k(Object.class);
    }

    public final <T> T k(Class<? extends T> type) {
        kotlin.jvm.internal.l.g(type, "type");
        return type.cast(this.tags.get(type));
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final u getUrl() {
        return this.url;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Request{method=");
        sb2.append(this.method);
        sb2.append(", url=");
        sb2.append(this.url);
        if (this.headers.size() != 0) {
            sb2.append(", headers=[");
            int i10 = 0;
            for (p262qc.n<? extends String, ? extends String> nVar : this.headers) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    C3181o.v();
                }
                p262qc.n<? extends String, ? extends String> nVar2 = nVar;
                String strA = nVar2.a();
                String strB = nVar2.b();
                if (i10 > 0) {
                    sb2.append(", ");
                }
                sb2.append(strA);
                sb2.append(':');
                sb2.append(strB);
                i10 = i11;
            }
            sb2.append(']');
        }
        if (!this.tags.isEmpty()) {
            sb2.append(", tags=");
            sb2.append(this.tags);
        }
        sb2.append('}');
        String string = sb2.toString();
        kotlin.jvm.internal.l.f(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    /* JADX INFO: compiled from: Request.kt */
    @Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010%\n\u0002\b\u0007\b\u0016\u0018\u00002\u00020\u0001B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0002\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0015\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0016\u0010\rJ\u0017\u0010\u0019\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u00002\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0000H\u0016¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010#\u001a\u00020\u00002\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b#\u0010$J!\u0010&\u001a\u00020\u00002\u0006\u0010%\u001a\u00020\u000b2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0016¢\u0006\u0004\b&\u0010'J\u0019\u0010)\u001a\u00020\u00002\b\u0010(\u001a\u0004\u0018\u00010\u0001H\u0016¢\u0006\u0004\b)\u0010*J/\u0010.\u001a\u00020\u0000\"\u0004\b\u0000\u0010+2\u000e\u0010-\u001a\n\u0012\u0006\b\u0000\u0012\u00028\u00000,2\b\u0010(\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\u0004H\u0016¢\u0006\u0004\b0\u00101R$\u0010\b\u001a\u0004\u0018\u00010\u00078\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0015\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\"\u0010%\u001a\u00020\u000b8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b0\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\"\u0010\u0018\u001a\u00020<8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR$\u0010\"\u001a\u0004\u0018\u00010!8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010B\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR2\u0010M\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030,\u0012\u0004\u0012\u00020\u00010G8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010H\u001a\u0004\bI\u0010J\"\u0004\bK\u0010L¨\u0006N"}, d2 = {"Lke/B$a;", "", "<init>", "()V", "Lke/B;", "request", "(Lke/B;)V", "Lke/u;", "url", "n", "(Lke/u;)Lke/B$a;", "", "l", "(Ljava/lang/String;)Lke/B$a;", "Ljava/net/URL;", "m", "(Ljava/net/URL;)Lke/B$a;", "name", "value", "e", "(Ljava/lang/String;Ljava/lang/String;)Lke/B$a;", "a", "i", "Lke/t;", "headers", "f", "(Lke/t;)Lke/B$a;", "Lke/d;", "cacheControl", "c", "(Lke/d;)Lke/B$a;", "d", "()Lke/B$a;", "Lke/C;", "body", "h", "(Lke/C;)Lke/B$a;", "method", "g", "(Ljava/lang/String;Lke/C;)Lke/B$a;", "tag", "k", "(Ljava/lang/Object;)Lke/B$a;", "T", "Ljava/lang/Class;", "type", "j", "(Ljava/lang/Class;Ljava/lang/Object;)Lke/B$a;", "b", "()Lke/B;", "Lke/u;", "getUrl$okhttp", "()Lke/u;", "setUrl$okhttp", "(Lke/u;)V", "Ljava/lang/String;", "getMethod$okhttp", "()Ljava/lang/String;", "setMethod$okhttp", "(Ljava/lang/String;)V", "Lke/t$a;", "Lke/t$a;", "getHeaders$okhttp", "()Lke/t$a;", "setHeaders$okhttp", "(Lke/t$a;)V", "Lke/C;", "getBody$okhttp", "()Lke/C;", "setBody$okhttp", "(Lke/C;)V", "", "Ljava/util/Map;", "getTags$okhttp", "()Ljava/util/Map;", "setTags$okhttp", "(Ljava/util/Map;)V", "tags", "okhttp"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private u url;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private String method;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private t.a headers;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private C body;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        private Map<Class<?>, Object> tags;

        public a() {
            this.tags = new LinkedHashMap();
            this.method = "GET";
            this.headers = new t.a();
        }

        public a a(String name, String value) {
            kotlin.jvm.internal.l.g(name, "name");
            kotlin.jvm.internal.l.g(value, "value");
            this.headers.a(name, value);
            return this;
        }

        public B b() {
            u uVar = this.url;
            if (uVar != null) {
                return new B(uVar, this.method, this.headers.e(), this.body, le.e.W(this.tags));
            }
            throw new IllegalStateException("url == null");
        }

        public a c(C2911d cacheControl) {
            kotlin.jvm.internal.l.g(cacheControl, "cacheControl");
            String string = cacheControl.toString();
            return string.length() == 0 ? i("Cache-Control") : e("Cache-Control", string);
        }

        public a d() {
            return g("GET", null);
        }

        public a e(String name, String value) {
            kotlin.jvm.internal.l.g(name, "name");
            kotlin.jvm.internal.l.g(value, "value");
            this.headers.i(name, value);
            return this;
        }

        public a f(t headers) {
            kotlin.jvm.internal.l.g(headers, "headers");
            this.headers = headers.n();
            return this;
        }

        public a g(String method, C body) {
            kotlin.jvm.internal.l.g(method, "method");
            if (method.length() <= 0) {
                throw new IllegalArgumentException("method.isEmpty() == true");
            }
            if (body == null) {
                if (qe.f.e(method)) {
                    throw new IllegalArgumentException(("method " + method + " must have a request body.").toString());
                }
            } else if (!qe.f.b(method)) {
                throw new IllegalArgumentException(("method " + method + " must not have a request body.").toString());
            }
            this.method = method;
            this.body = body;
            return this;
        }

        public a h(C body) {
            kotlin.jvm.internal.l.g(body, "body");
            return g("POST", body);
        }

        public a i(String name) {
            kotlin.jvm.internal.l.g(name, "name");
            this.headers.h(name);
            return this;
        }

        public <T> a j(Class<? super T> type, T tag) {
            kotlin.jvm.internal.l.g(type, "type");
            if (tag == null) {
                this.tags.remove(type);
            } else {
                if (this.tags.isEmpty()) {
                    this.tags = new LinkedHashMap();
                }
                Map<Class<?>, Object> map = this.tags;
                T tCast = type.cast(tag);
                kotlin.jvm.internal.l.d(tCast);
                map.put(type, tCast);
            }
            return this;
        }

        public a k(Object tag) {
            return j(Object.class, tag);
        }

        public a l(String url) {
            kotlin.jvm.internal.l.g(url, "url");
            if (Zd.l.F(url, "ws:", true)) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("http:");
                String strSubstring = url.substring(3);
                kotlin.jvm.internal.l.f(strSubstring, "this as java.lang.String).substring(startIndex)");
                sb2.append(strSubstring);
                url = sb2.toString();
            } else if (Zd.l.F(url, "wss:", true)) {
                StringBuilder sb3 = new StringBuilder();
                sb3.append("https:");
                String strSubstring2 = url.substring(4);
                kotlin.jvm.internal.l.f(strSubstring2, "this as java.lang.String).substring(startIndex)");
                sb3.append(strSubstring2);
                url = sb3.toString();
            }
            return n(u.INSTANCE.d(url));
        }

        public a m(URL url) {
            kotlin.jvm.internal.l.g(url, "url");
            u.Companion bVar = u.INSTANCE;
            String string = url.toString();
            kotlin.jvm.internal.l.f(string, "url.toString()");
            return n(bVar.d(string));
        }

        public a n(u url) {
            kotlin.jvm.internal.l.g(url, "url");
            this.url = url;
            return this;
        }

        public a(B request) {
            Map<Class<?>, Object> mapW;
            kotlin.jvm.internal.l.g(request, "request");
            this.tags = new LinkedHashMap();
            this.url = request.getUrl();
            this.method = request.getMethod();
            this.body = request.getBody();
            if (request.c().isEmpty()) {
                mapW = new LinkedHashMap<>();
            } else {
                mapW = p277rc.I.w(request.c());
            }
            this.tags = mapW;
            this.headers = request.getHeaders().n();
        }
    }
}
