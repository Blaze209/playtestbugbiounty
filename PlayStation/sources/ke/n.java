package ke;

import app.notifee.core.event.NotificationEvent;
import java.util.List;
import kotlin.Metadata;
import p277rc.C3181o;

/* JADX INFO: compiled from: CookieJar.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u0000 \n2\u00020\u0001:\u0001\nJ%\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H&¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lke/n;", "", "Lke/u;", "url", "", "Lke/m;", "cookies", "Lqc/E;", "d", "(Lke/u;Ljava/util/List;)V", "a", "(Lke/u;)Ljava/util/List;", "okhttp"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
public interface n {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = Companion.f38494a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final n f38493b = new Companion.C0436a();

    /* JADX INFO: renamed from: ke.n$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: CookieJar.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0001\u0007B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0001¨\u0006\b"}, d2 = {"Lke/n$a;", "", "<init>", "()V", "Lke/n;", "NO_COOKIES", "Lke/n;", "a", "okhttp"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ Companion f38494a = new Companion();

        /* JADX INFO: renamed from: ke.n$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: CookieJar.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lke/n$a$a;", "Lke/n;", "<init>", "()V", "Lke/u;", "url", "", "Lke/m;", "cookies", "Lqc/E;", "d", "(Lke/u;Ljava/util/List;)V", "a", "(Lke/u;)Ljava/util/List;", "okhttp"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
        private static final class C0436a implements n {
            @Override // ke.n
            public List<m> a(u url) {
                kotlin.jvm.internal.l.g(url, "url");
                return C3181o.l();
            }

            @Override // ke.n
            public void d(u url, List<m> cookies) {
                kotlin.jvm.internal.l.g(url, "url");
                kotlin.jvm.internal.l.g(cookies, "cookies");
            }
        }

        private Companion() {
        }
    }

    List<m> a(u url);

    void d(u url, List<m> cookies);
}
