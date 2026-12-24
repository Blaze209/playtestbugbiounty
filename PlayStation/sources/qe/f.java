package qe;

import app.notifee.core.event.NotificationEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: HttpMethod.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\t\u0010\bJ\u0015\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\bJ\u0015\u0010\f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\b¨\u0006\r"}, d2 = {"Lqe/f;", "", "<init>", "()V", "", "method", "", "e", "(Ljava/lang/String;)Z", "b", "a", "d", "c", "okhttp"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f45320a = new f();

    private f() {
    }

    public static final boolean b(String method) {
        l.g(method, "method");
        return (l.c(method, "GET") || l.c(method, "HEAD")) ? false : true;
    }

    public static final boolean e(String method) {
        l.g(method, "method");
        return l.c(method, "POST") || l.c(method, "PUT") || l.c(method, "PATCH") || l.c(method, "PROPPATCH") || l.c(method, "REPORT");
    }

    public final boolean a(String method) {
        l.g(method, "method");
        return l.c(method, "POST") || l.c(method, "PATCH") || l.c(method, "PUT") || l.c(method, "DELETE") || l.c(method, "MOVE");
    }

    public final boolean c(String method) {
        l.g(method, "method");
        return !l.c(method, "PROPFIND");
    }

    public final boolean d(String method) {
        l.g(method, "method");
        return l.c(method, "PROPFIND");
    }
}
