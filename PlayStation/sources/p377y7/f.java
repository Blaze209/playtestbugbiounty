package p377y7;

import android.app.job.JobInfo;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import p242p7.e;

/* JADX INFO: compiled from: SchedulerConfig.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class f {

    /* JADX INFO: compiled from: SchedulerConfig.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private B7.a f49913a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Map<e, b> f49914b = new HashMap();

        public a a(e eVar, b bVar) {
            this.f49914b.put(eVar, bVar);
            return this;
        }

        public f b() {
            if (this.f49913a == null) {
                throw new NullPointerException("missing required property: clock");
            }
            if (this.f49914b.keySet().size() < e.values().length) {
                throw new IllegalStateException("Not all priorities have been configured");
            }
            Map<e, b> map = this.f49914b;
            this.f49914b = new HashMap();
            return f.d(this.f49913a, map);
        }

        public a c(B7.a aVar) {
            this.f49913a = aVar;
            return this;
        }
    }

    /* JADX INFO: compiled from: SchedulerConfig.java */
    public static abstract class b {

        /* JADX INFO: compiled from: SchedulerConfig.java */
        public static abstract class a {
            public abstract b a();

            public abstract a b(long j10);

            public abstract a c(Set<c> set);

            public abstract a d(long j10);
        }

        public static a a() {
            return new y7.c.b().c(Collections.emptySet());
        }

        abstract long b();

        abstract Set<c> c();

        abstract long d();
    }

    /* JADX INFO: compiled from: SchedulerConfig.java */
    public enum c {
        NETWORK_UNMETERED,
        DEVICE_IDLE,
        DEVICE_CHARGING
    }

    private long a(int i10, long j10) {
        int i11 = i10 - 1;
        return (long) (Math.pow(3.0d, i11) * j10 * Math.max(1.0d, Math.log(10000.0d) / Math.log((j10 > 1 ? j10 : 2L) * ((long) i11))));
    }

    public static a b() {
        return new a();
    }

    static f d(B7.a aVar, Map<e, b> map) {
        return new p377y7.b(aVar, map);
    }

    public static f f(B7.a aVar) {
        return b().a(e.DEFAULT, b.a().b(30000L).d(86400000L).a()).a(e.HIGHEST, b.a().b(1000L).d(86400000L).a()).a(e.VERY_LOW, b.a().b(86400000L).d(86400000L).c(i(c.DEVICE_IDLE)).a()).c(aVar).b();
    }

    private static <T> Set<T> i(T... tArr) {
        return Collections.unmodifiableSet(new HashSet(Arrays.asList(tArr)));
    }

    private void j(JobInfo.Builder builder, Set<c> set) {
        if (set.contains(c.NETWORK_UNMETERED)) {
            builder.setRequiredNetworkType(2);
        } else {
            builder.setRequiredNetworkType(1);
        }
        if (set.contains(c.DEVICE_CHARGING)) {
            builder.setRequiresCharging(true);
        }
        if (set.contains(c.DEVICE_IDLE)) {
            builder.setRequiresDeviceIdle(true);
        }
    }

    public JobInfo.Builder c(JobInfo.Builder builder, e eVar, long j10, int i10) {
        builder.setMinimumLatency(g(eVar, j10, i10));
        j(builder, h().get(eVar).c());
        return builder;
    }

    abstract B7.a e();

    public long g(e eVar, long j10, int i10) {
        long jA = j10 - e().a();
        b bVar = h().get(eVar);
        return Math.min(Math.max(a(i10, bVar.b()), jA), bVar.d());
    }

    abstract Map<e, b> h();
}
