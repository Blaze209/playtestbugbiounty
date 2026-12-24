package G2;

import app.notifee.core.event.NotificationEvent;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import p277rc.Q;

/* JADX INFO: compiled from: WorkRequest.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0010\b&\u0018\u0000 \u00102\u00020\u0001:\u0002\u000b\u000eB'\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0007¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0007¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0011\u0010\u0016\u001a\u00020\u00078G¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u0015¨\u0006\u0017"}, d2 = {"LG2/u;", "", "Ljava/util/UUID;", "id", "LL2/u;", "workSpec", "", "", "tags", "<init>", "(Ljava/util/UUID;LL2/u;Ljava/util/Set;)V", "a", "Ljava/util/UUID;", "()Ljava/util/UUID;", "b", "LL2/u;", "d", "()LL2/u;", "c", "Ljava/util/Set;", "()Ljava/util/Set;", "()Ljava/lang/String;", "stringId", "work-runtime_release"}, k = 1, mv = {1, NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED, 1}, xi = 48)
public abstract class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final UUID id;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final L2.u workSpec;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final Set<String> tags;

    /* JADX INFO: compiled from: WorkRequest.kt */
    @Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010#\n\u0002\b\b\b&\u0018\u0000*\u0012\b\u0000\u0010\u0001*\f\u0012\u0004\u0012\u00028\u0000\u0012\u0002\b\u00030\u0000*\b\b\u0001\u0010\u0003*\u00020\u00022\u00020\u0004B\u0019\b\u0000\u0012\u000e\u0010\u0007\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\u00028\u00002\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00028\u00002\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u001a\u001a\u00028\u00002\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001c\u001a\u00028\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00028\u0001H ¢\u0006\u0004\b\u001e\u0010\u001dR\"\u0010\u0007\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u001f\u001a\u0004\b \u0010!R\"\u0010(\u001a\u00020\"8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\"\u0010\u000b\u001a\u00020\n8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\"\u00104\u001a\u00020.8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b$\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R \u00109\u001a\b\u0012\u0004\u0012\u00020\u0012058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b*\u00106\u001a\u0004\b7\u00108R\u0014\u0010<\u001a\u00028\u00008 X \u0004¢\u0006\u0006\u001a\u0004\b:\u0010;¨\u0006="}, d2 = {"LG2/u$a;", "B", "LG2/u;", "W", "", "Ljava/lang/Class;", "Landroidx/work/c;", "workerClass", "<init>", "(Ljava/lang/Class;)V", "Ljava/util/UUID;", "id", "i", "(Ljava/util/UUID;)LG2/u$a;", "Landroidx/work/b;", "inputData", "k", "(Landroidx/work/b;)LG2/u$a;", "", "tag", "a", "(Ljava/lang/String;)LG2/u$a;", "", "duration", "Ljava/util/concurrent/TimeUnit;", "timeUnit", "j", "(JLjava/util/concurrent/TimeUnit;)LG2/u$a;", "b", "()LG2/u;", "c", "Ljava/lang/Class;", "getWorkerClass$work_runtime_release", "()Ljava/lang/Class;", "", "Z", "d", "()Z", "setBackoffCriteriaSet$work_runtime_release", "(Z)V", "backoffCriteriaSet", "Ljava/util/UUID;", "e", "()Ljava/util/UUID;", "setId$work_runtime_release", "(Ljava/util/UUID;)V", "LL2/u;", "LL2/u;", "h", "()LL2/u;", "setWorkSpec$work_runtime_release", "(LL2/u;)V", "workSpec", "", "Ljava/util/Set;", "f", "()Ljava/util/Set;", "tags", "g", "()LG2/u$a;", "thisObject", "work-runtime_release"}, k = 1, mv = {1, NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED, 1}, xi = 48)
    public static abstract class a<B extends a<B, ?>, W extends u> {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final Class<? extends androidx.work.c> workerClass;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private boolean backoffCriteriaSet;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private UUID id;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private L2.u workSpec;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        private final Set<String> tags;

        public a(Class<? extends androidx.work.c> workerClass) {
            kotlin.jvm.internal.l.g(workerClass, "workerClass");
            this.workerClass = workerClass;
            UUID uuidRandomUUID = UUID.randomUUID();
            kotlin.jvm.internal.l.f(uuidRandomUUID, "randomUUID()");
            this.id = uuidRandomUUID;
            String string = this.id.toString();
            kotlin.jvm.internal.l.f(string, "id.toString()");
            String name = workerClass.getName();
            kotlin.jvm.internal.l.f(name, "workerClass.name");
            this.workSpec = new L2.u(string, name);
            String name2 = workerClass.getName();
            kotlin.jvm.internal.l.f(name2, "workerClass.name");
            this.tags = Q.f(name2);
        }

        public final B a(String tag) {
            kotlin.jvm.internal.l.g(tag, "tag");
            this.tags.add(tag);
            return (B) g();
        }

        public final W b() {
            W w10 = (W) c();
            b bVar = this.workSpec.constraints;
            boolean z10 = bVar.e() || bVar.getRequiresBatteryNotLow() || bVar.getRequiresCharging() || bVar.getRequiresDeviceIdle();
            L2.u uVar = this.workSpec;
            if (uVar.expedited) {
                if (z10) {
                    throw new IllegalArgumentException("Expedited jobs only support network and storage constraints");
                }
                if (uVar.initialDelay > 0) {
                    throw new IllegalArgumentException("Expedited jobs cannot be delayed");
                }
            }
            UUID uuidRandomUUID = UUID.randomUUID();
            kotlin.jvm.internal.l.f(uuidRandomUUID, "randomUUID()");
            i(uuidRandomUUID);
            return w10;
        }

        public abstract W c();

        /* JADX INFO: renamed from: d, reason: from getter */
        public final boolean getBackoffCriteriaSet() {
            return this.backoffCriteriaSet;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final UUID getId() {
            return this.id;
        }

        public final Set<String> f() {
            return this.tags;
        }

        public abstract B g();

        /* JADX INFO: renamed from: h, reason: from getter */
        public final L2.u getWorkSpec() {
            return this.workSpec;
        }

        public final B i(UUID id2) {
            kotlin.jvm.internal.l.g(id2, "id");
            this.id = id2;
            String string = id2.toString();
            kotlin.jvm.internal.l.f(string, "id.toString()");
            this.workSpec = new L2.u(string, this.workSpec);
            return (B) g();
        }

        public B j(long duration, TimeUnit timeUnit) {
            kotlin.jvm.internal.l.g(timeUnit, "timeUnit");
            this.workSpec.initialDelay = timeUnit.toMillis(duration);
            if (Long.MAX_VALUE - System.currentTimeMillis() > this.workSpec.initialDelay) {
                return (B) g();
            }
            throw new IllegalArgumentException("The given initial delay is too large and will cause an overflow!");
        }

        public final B k(androidx.work.b inputData) {
            kotlin.jvm.internal.l.g(inputData, "inputData");
            this.workSpec.input = inputData;
            return (B) g();
        }
    }

    public u(UUID id2, L2.u workSpec, Set<String> tags) {
        kotlin.jvm.internal.l.g(id2, "id");
        kotlin.jvm.internal.l.g(workSpec, "workSpec");
        kotlin.jvm.internal.l.g(tags, "tags");
        this.id = id2;
        this.workSpec = workSpec;
        this.tags = tags;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public UUID getId() {
        return this.id;
    }

    public final String b() {
        String string = getId().toString();
        kotlin.jvm.internal.l.f(string, "id.toString()");
        return string;
    }

    public final Set<String> c() {
        return this.tags;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final L2.u getWorkSpec() {
        return this.workSpec;
    }
}
