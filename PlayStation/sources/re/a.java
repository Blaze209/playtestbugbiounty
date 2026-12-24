package re;

import app.notifee.core.event.NotificationEvent;
import ke.t;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import ze.InterfaceC3375g;

/* JADX INFO: compiled from: HeadersReader.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0004\u0018\u0000 \u00122\u00020\u0001:\u0001\nB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0011\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u0010¨\u0006\u0013"}, d2 = {"Lre/a;", "", "Lze/g;", "source", "<init>", "(Lze/g;)V", "", "b", "()Ljava/lang/String;", "Lke/t;", "a", "()Lke/t;", "Lze/g;", "getSource", "()Lze/g;", "", "J", "headerLimit", "c", "okhttp"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3375g source;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private long headerLimit;

    public a(InterfaceC3375g source) {
        l.g(source, "source");
        this.source = source;
        this.headerLimit = 262144L;
    }

    public final t a() {
        t.a aVar = new t.a();
        while (true) {
            String strB = b();
            if (strB.length() == 0) {
                return aVar.e();
            }
            aVar.b(strB);
        }
    }

    public final String b() {
        String strL0 = this.source.l0(this.headerLimit);
        this.headerLimit -= (long) strL0.length();
        return strL0;
    }
}
