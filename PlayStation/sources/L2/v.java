package L2;

import android.annotation.SuppressLint;
import app.notifee.core.event.NotificationEvent;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: WorkSpecDao.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0016\bg\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\r\u001a\u00020\u0007H'¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b\u0017\u0010\nJ\u001f\u0010\u001a\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u0018H'¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001e\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u001cH'¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\u00142\u0006\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\u00142\u0006\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b\"\u0010!J\u0019\u0010#\u001a\u0004\u0018\u00010\u00122\u0006\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b#\u0010$J\u001d\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00180\u000e2\u0006\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b%\u0010\u0011J\u001d\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00070\u000e2\u0006\u0010&\u001a\u00020\u0007H'¢\u0006\u0004\b'\u0010\u0011J\u001d\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00070\u000e2\u0006\u0010\r\u001a\u00020\u0007H'¢\u0006\u0004\b(\u0010\u0011J\u000f\u0010*\u001a\u00020)H'¢\u0006\u0004\b*\u0010+J\u001f\u0010-\u001a\u00020\u00142\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010,\u001a\u00020\u001cH'¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\u0014H'¢\u0006\u0004\b/\u00100J\u001d\u00102\u001a\b\u0012\u0004\u0012\u00020\u00020\u000e2\u0006\u00101\u001a\u00020\u0014H'¢\u0006\u0004\b2\u00103J\u001d\u00105\u001a\b\u0012\u0004\u0012\u00020\u00020\u000e2\u0006\u00104\u001a\u00020\u0014H'¢\u0006\u0004\b5\u00103J\u0015\u00106\u001a\b\u0012\u0004\u0012\u00020\u00020\u000eH'¢\u0006\u0004\b6\u00107J\u0015\u00108\u001a\b\u0012\u0004\u0012\u00020\u00020\u000eH'¢\u0006\u0004\b8\u00107J\u001d\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00020\u000e2\u0006\u00109\u001a\u00020\u001cH'¢\u0006\u0004\b:\u0010;J\u000f\u0010<\u001a\u00020\u0004H'¢\u0006\u0004\b<\u0010=J\u0017\u0010>\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b>\u0010\u0006¨\u0006?"}, d2 = {"LL2/v;", "", "LL2/u;", "workSpec", "Lqc/E;", "k", "(LL2/u;)V", "", "id", "a", "(Ljava/lang/String;)V", "q", "(Ljava/lang/String;)LL2/u;", "name", "", "LL2/u$b;", "e", "(Ljava/lang/String;)Ljava/util/List;", "LG2/s$a;", "state", "", "o", "(LG2/s$a;Ljava/lang/String;)I", "c", "Landroidx/work/b;", "output", "j", "(Ljava/lang/String;Landroidx/work/b;)V", "", "enqueueTime", "s", "(Ljava/lang/String;J)V", "v", "(Ljava/lang/String;)I", "r", "p", "(Ljava/lang/String;)LG2/s$a;", "u", "tag", "t", "n", "", "m", "()Z", "startTime", "d", "(Ljava/lang/String;J)I", "x", "()I", "schedulerLimit", "h", "(I)Ljava/util/List;", "maxLimit", "w", "i", "()Ljava/util/List;", "l", "startingAt", "g", "(J)Ljava/util/List;", "b", "()V", "f", "work-runtime_release"}, k = 1, mv = {1, NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED, 1}, xi = 48)
@SuppressLint({"UnknownNullness"})
public interface v {
    void a(String id2);

    void b();

    void c(String id2);

    int d(String id2, long startTime);

    List<u.IdAndState> e(String name);

    void f(u workSpec);

    List<u> g(long startingAt);

    List<u> h(int schedulerLimit);

    List<u> i();

    void j(String id2, androidx.work.b output);

    void k(u workSpec);

    List<u> l();

    boolean m();

    List<String> n(String name);

    int o(G2.s.a state, String id2);

    G2.s.a p(String id2);

    u q(String id2);

    int r(String id2);

    void s(String id2, long enqueueTime);

    List<String> t(String tag);

    List<androidx.work.b> u(String id2);

    int v(String id2);

    List<u> w(int maxLimit);

    int x();
}
