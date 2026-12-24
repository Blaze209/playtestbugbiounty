package L2;

import app.notifee.core.event.NotificationEvent;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: SystemIdInfoDao.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0005\u0010\u0006J!\u0010\u000b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH'¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0011\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH'¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00070\u0017H'¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"LL2/j;", "", "LL2/i;", "systemIdInfo", "Lqc/E;", "c", "(LL2/i;)V", "", "workSpecId", "", "generation", "g", "(Ljava/lang/String;I)LL2/i;", "LL2/m;", "id", "b", "(LL2/m;)LL2/i;", "d", "(Ljava/lang/String;I)V", "f", "(Ljava/lang/String;)V", "e", "(LL2/m;)V", "", "a", "()Ljava/util/List;", "work-runtime_release"}, k = 1, mv = {1, NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED, 1}, xi = 48)
public interface j {

    /* JADX INFO: compiled from: SystemIdInfoDao.kt */
    @Metadata(k = 3, mv = {1, NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED, 1}, xi = 48)
    public static final class a {
        public static SystemIdInfo a(j jVar, WorkGenerationalId id2) {
            kotlin.jvm.internal.l.g(id2, "id");
            return jVar.g(id2.getWorkSpecId(), id2.getGeneration());
        }

        public static void b(j jVar, WorkGenerationalId id2) {
            kotlin.jvm.internal.l.g(id2, "id");
            jVar.d(id2.getWorkSpecId(), id2.getGeneration());
        }
    }

    List<String> a();

    SystemIdInfo b(WorkGenerationalId id2);

    void c(SystemIdInfo systemIdInfo);

    void d(String workSpecId, int generation);

    void e(WorkGenerationalId id2);

    void f(String workSpecId);

    SystemIdInfo g(String workSpecId, int generation);
}
