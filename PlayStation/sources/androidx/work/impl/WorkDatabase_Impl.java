package androidx.work.impl;

import L2.InterfaceC0846b;
import com.facebook.react.views.progressbar.ReactProgressBarViewManager;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class WorkDatabase_Impl extends WorkDatabase {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private volatile L2.v f21270q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private volatile InterfaceC0846b f21271r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private volatile L2.z f21272s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private volatile L2.j f21273t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private volatile L2.o f21274u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private volatile L2.r f21275v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private volatile L2.e f21276w;

    @Override // androidx.work.impl.WorkDatabase
    public InterfaceC0846b E() {
        InterfaceC0846b interfaceC0846b;
        if (this.f21271r != null) {
            return this.f21271r;
        }
        synchronized (this) {
            try {
                if (this.f21271r == null) {
                    this.f21271r = new L2.c(this);
                }
                interfaceC0846b = this.f21271r;
            } catch (Throwable th) {
                throw th;
            }
        }
        return interfaceC0846b;
    }

    @Override // androidx.work.impl.WorkDatabase
    public L2.e F() {
        L2.e eVar;
        if (this.f21276w != null) {
            return this.f21276w;
        }
        synchronized (this) {
            try {
                if (this.f21276w == null) {
                    this.f21276w = new L2.f(this);
                }
                eVar = this.f21276w;
            } catch (Throwable th) {
                throw th;
            }
        }
        return eVar;
    }

    @Override // androidx.work.impl.WorkDatabase
    public L2.j G() {
        L2.j jVar;
        if (this.f21273t != null) {
            return this.f21273t;
        }
        synchronized (this) {
            try {
                if (this.f21273t == null) {
                    this.f21273t = new L2.k(this);
                }
                jVar = this.f21273t;
            } catch (Throwable th) {
                throw th;
            }
        }
        return jVar;
    }

    @Override // androidx.work.impl.WorkDatabase
    public L2.o H() {
        L2.o oVar;
        if (this.f21274u != null) {
            return this.f21274u;
        }
        synchronized (this) {
            try {
                if (this.f21274u == null) {
                    this.f21274u = new L2.p(this);
                }
                oVar = this.f21274u;
            } catch (Throwable th) {
                throw th;
            }
        }
        return oVar;
    }

    @Override // androidx.work.impl.WorkDatabase
    public L2.r I() {
        L2.r rVar;
        if (this.f21275v != null) {
            return this.f21275v;
        }
        synchronized (this) {
            try {
                if (this.f21275v == null) {
                    this.f21275v = new L2.s(this);
                }
                rVar = this.f21275v;
            } catch (Throwable th) {
                throw th;
            }
        }
        return rVar;
    }

    @Override // androidx.work.impl.WorkDatabase
    public L2.v J() {
        L2.v vVar;
        if (this.f21270q != null) {
            return this.f21270q;
        }
        synchronized (this) {
            try {
                if (this.f21270q == null) {
                    this.f21270q = new L2.w(this);
                }
                vVar = this.f21270q;
            } catch (Throwable th) {
                throw th;
            }
        }
        return vVar;
    }

    @Override // androidx.work.impl.WorkDatabase
    public L2.z K() {
        L2.z zVar;
        if (this.f21272s != null) {
            return this.f21272s;
        }
        synchronized (this) {
            try {
                if (this.f21272s == null) {
                    this.f21272s = new L2.A(this);
                }
                zVar = this.f21272s;
            } catch (Throwable th) {
                throw th;
            }
        }
        return zVar;
    }

    @Override // p297t2.r
    protected p297t2.m g() {
        return new p297t2.m(this, new HashMap(0), new HashMap(0), "Dependency", "WorkSpec", "WorkTag", "SystemIdInfo", "WorkName", "WorkProgress", "Preference");
    }

    @Override // p297t2.r
    protected p357x2.h h(p297t2.f fVar) {
        return fVar.sqliteOpenHelperFactory.a(x2.h.b.a(fVar.context).d(fVar.name).c(new p297t2.t(fVar, new a(16), "5181942b9ebc31ce68dacb56c16fd79f", "ae2044fb577e65ee8bb576ca48a2f06e")).b());
    }

    @Override // p297t2.r
    public List<p312u2.b> j(Map<Class<? extends p312u2.a>, p312u2.a> map) {
        return Arrays.asList(new C(), new D());
    }

    @Override // p297t2.r
    public Set<Class<? extends p312u2.a>> o() {
        return new HashSet();
    }

    @Override // p297t2.r
    protected Map<Class<?>, List<Class<?>>> p() {
        HashMap map = new HashMap();
        map.put(L2.v.class, L2.w.y());
        map.put(InterfaceC0846b.class, L2.c.e());
        map.put(L2.z.class, L2.A.e());
        map.put(L2.j.class, L2.k.h());
        map.put(L2.o.class, L2.p.c());
        map.put(L2.r.class, L2.s.c());
        map.put(L2.e.class, L2.f.c());
        map.put(L2.g.class, L2.h.a());
        return map;
    }

    class a extends t2.t.b {
        a(int i10) {
            super(i10);
        }

        @Override // t2.t.b
        public void a(p357x2.g gVar) {
            gVar.E("CREATE TABLE IF NOT EXISTS `Dependency` (`work_spec_id` TEXT NOT NULL, `prerequisite_id` TEXT NOT NULL, PRIMARY KEY(`work_spec_id`, `prerequisite_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE , FOREIGN KEY(`prerequisite_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            gVar.E("CREATE INDEX IF NOT EXISTS `index_Dependency_work_spec_id` ON `Dependency` (`work_spec_id`)");
            gVar.E("CREATE INDEX IF NOT EXISTS `index_Dependency_prerequisite_id` ON `Dependency` (`prerequisite_id`)");
            gVar.E("CREATE TABLE IF NOT EXISTS `WorkSpec` (`id` TEXT NOT NULL, `state` INTEGER NOT NULL, `worker_class_name` TEXT NOT NULL, `input_merger_class_name` TEXT, `input` BLOB NOT NULL, `output` BLOB NOT NULL, `initial_delay` INTEGER NOT NULL, `interval_duration` INTEGER NOT NULL, `flex_duration` INTEGER NOT NULL, `run_attempt_count` INTEGER NOT NULL, `backoff_policy` INTEGER NOT NULL, `backoff_delay_duration` INTEGER NOT NULL, `last_enqueue_time` INTEGER NOT NULL, `minimum_retention_duration` INTEGER NOT NULL, `schedule_requested_at` INTEGER NOT NULL, `run_in_foreground` INTEGER NOT NULL, `out_of_quota_policy` INTEGER NOT NULL, `period_count` INTEGER NOT NULL DEFAULT 0, `generation` INTEGER NOT NULL DEFAULT 0, `required_network_type` INTEGER NOT NULL, `requires_charging` INTEGER NOT NULL, `requires_device_idle` INTEGER NOT NULL, `requires_battery_not_low` INTEGER NOT NULL, `requires_storage_not_low` INTEGER NOT NULL, `trigger_content_update_delay` INTEGER NOT NULL, `trigger_max_content_delay` INTEGER NOT NULL, `content_uri_triggers` BLOB NOT NULL, PRIMARY KEY(`id`))");
            gVar.E("CREATE INDEX IF NOT EXISTS `index_WorkSpec_schedule_requested_at` ON `WorkSpec` (`schedule_requested_at`)");
            gVar.E("CREATE INDEX IF NOT EXISTS `index_WorkSpec_last_enqueue_time` ON `WorkSpec` (`last_enqueue_time`)");
            gVar.E("CREATE TABLE IF NOT EXISTS `WorkTag` (`tag` TEXT NOT NULL, `work_spec_id` TEXT NOT NULL, PRIMARY KEY(`tag`, `work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            gVar.E("CREATE INDEX IF NOT EXISTS `index_WorkTag_work_spec_id` ON `WorkTag` (`work_spec_id`)");
            gVar.E("CREATE TABLE IF NOT EXISTS `SystemIdInfo` (`work_spec_id` TEXT NOT NULL, `generation` INTEGER NOT NULL DEFAULT 0, `system_id` INTEGER NOT NULL, PRIMARY KEY(`work_spec_id`, `generation`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            gVar.E("CREATE TABLE IF NOT EXISTS `WorkName` (`name` TEXT NOT NULL, `work_spec_id` TEXT NOT NULL, PRIMARY KEY(`name`, `work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            gVar.E("CREATE INDEX IF NOT EXISTS `index_WorkName_work_spec_id` ON `WorkName` (`work_spec_id`)");
            gVar.E("CREATE TABLE IF NOT EXISTS `WorkProgress` (`work_spec_id` TEXT NOT NULL, `progress` BLOB NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            gVar.E("CREATE TABLE IF NOT EXISTS `Preference` (`key` TEXT NOT NULL, `long_value` INTEGER, PRIMARY KEY(`key`))");
            gVar.E("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
            gVar.E("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '5181942b9ebc31ce68dacb56c16fd79f')");
        }

        @Override // t2.t.b
        public void b(p357x2.g gVar) {
            gVar.E("DROP TABLE IF EXISTS `Dependency`");
            gVar.E("DROP TABLE IF EXISTS `WorkSpec`");
            gVar.E("DROP TABLE IF EXISTS `WorkTag`");
            gVar.E("DROP TABLE IF EXISTS `SystemIdInfo`");
            gVar.E("DROP TABLE IF EXISTS `WorkName`");
            gVar.E("DROP TABLE IF EXISTS `WorkProgress`");
            gVar.E("DROP TABLE IF EXISTS `Preference`");
            if (((p297t2.r) WorkDatabase_Impl.this).mCallbacks != null) {
                int size = ((p297t2.r) WorkDatabase_Impl.this).mCallbacks.size();
                for (int i10 = 0; i10 < size; i10++) {
                    ((t2.r.b) ((p297t2.r) WorkDatabase_Impl.this).mCallbacks.get(i10)).b(gVar);
                }
            }
        }

        @Override // t2.t.b
        public void c(p357x2.g gVar) {
            if (((p297t2.r) WorkDatabase_Impl.this).mCallbacks != null) {
                int size = ((p297t2.r) WorkDatabase_Impl.this).mCallbacks.size();
                for (int i10 = 0; i10 < size; i10++) {
                    ((t2.r.b) ((p297t2.r) WorkDatabase_Impl.this).mCallbacks.get(i10)).a(gVar);
                }
            }
        }

        @Override // t2.t.b
        public void d(p357x2.g gVar) {
            ((p297t2.r) WorkDatabase_Impl.this).mDatabase = gVar;
            gVar.E("PRAGMA foreign_keys = ON");
            WorkDatabase_Impl.this.u(gVar);
            if (((p297t2.r) WorkDatabase_Impl.this).mCallbacks != null) {
                int size = ((p297t2.r) WorkDatabase_Impl.this).mCallbacks.size();
                for (int i10 = 0; i10 < size; i10++) {
                    ((t2.r.b) ((p297t2.r) WorkDatabase_Impl.this).mCallbacks.get(i10)).c(gVar);
                }
            }
        }

        @Override // t2.t.b
        public void f(p357x2.g gVar) throws IOException {
            p327v2.b.a(gVar);
        }

        @Override // t2.t.b
        public t2.t.c g(p357x2.g gVar) {
            HashMap map = new HashMap(2);
            map.put("work_spec_id", new v2.e.a("work_spec_id", "TEXT", true, 1, null, 1));
            map.put("prerequisite_id", new v2.e.a("prerequisite_id", "TEXT", true, 2, null, 1));
            HashSet hashSet = new HashSet(2);
            hashSet.add(new v2.e.c("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
            hashSet.add(new v2.e.c("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("prerequisite_id"), Arrays.asList("id")));
            HashSet hashSet2 = new HashSet(2);
            hashSet2.add(new p327v2.e.C0557e("index_Dependency_work_spec_id", false, Arrays.asList("work_spec_id"), Arrays.asList("ASC")));
            hashSet2.add(new p327v2.e.C0557e("index_Dependency_prerequisite_id", false, Arrays.asList("prerequisite_id"), Arrays.asList("ASC")));
            p327v2.e eVar = new p327v2.e("Dependency", map, hashSet, hashSet2);
            p327v2.e eVarA = p327v2.e.a(gVar, "Dependency");
            if (!eVar.equals(eVarA)) {
                return new t2.t.c(false, "Dependency(androidx.work.impl.model.Dependency).\n Expected:\n" + eVar + "\n Found:\n" + eVarA);
            }
            HashMap map2 = new HashMap(27);
            map2.put("id", new v2.e.a("id", "TEXT", true, 1, null, 1));
            map2.put("state", new v2.e.a("state", "INTEGER", true, 0, null, 1));
            map2.put("worker_class_name", new v2.e.a("worker_class_name", "TEXT", true, 0, null, 1));
            map2.put("input_merger_class_name", new v2.e.a("input_merger_class_name", "TEXT", false, 0, null, 1));
            map2.put("input", new v2.e.a("input", "BLOB", true, 0, null, 1));
            map2.put("output", new v2.e.a("output", "BLOB", true, 0, null, 1));
            map2.put("initial_delay", new v2.e.a("initial_delay", "INTEGER", true, 0, null, 1));
            map2.put("interval_duration", new v2.e.a("interval_duration", "INTEGER", true, 0, null, 1));
            map2.put("flex_duration", new v2.e.a("flex_duration", "INTEGER", true, 0, null, 1));
            map2.put("run_attempt_count", new v2.e.a("run_attempt_count", "INTEGER", true, 0, null, 1));
            map2.put("backoff_policy", new v2.e.a("backoff_policy", "INTEGER", true, 0, null, 1));
            map2.put("backoff_delay_duration", new v2.e.a("backoff_delay_duration", "INTEGER", true, 0, null, 1));
            map2.put("last_enqueue_time", new v2.e.a("last_enqueue_time", "INTEGER", true, 0, null, 1));
            map2.put("minimum_retention_duration", new v2.e.a("minimum_retention_duration", "INTEGER", true, 0, null, 1));
            map2.put("schedule_requested_at", new v2.e.a("schedule_requested_at", "INTEGER", true, 0, null, 1));
            map2.put("run_in_foreground", new v2.e.a("run_in_foreground", "INTEGER", true, 0, null, 1));
            map2.put("out_of_quota_policy", new v2.e.a("out_of_quota_policy", "INTEGER", true, 0, null, 1));
            map2.put("period_count", new v2.e.a("period_count", "INTEGER", true, 0, "0", 1));
            map2.put("generation", new v2.e.a("generation", "INTEGER", true, 0, "0", 1));
            map2.put("required_network_type", new v2.e.a("required_network_type", "INTEGER", true, 0, null, 1));
            map2.put("requires_charging", new v2.e.a("requires_charging", "INTEGER", true, 0, null, 1));
            map2.put("requires_device_idle", new v2.e.a("requires_device_idle", "INTEGER", true, 0, null, 1));
            map2.put("requires_battery_not_low", new v2.e.a("requires_battery_not_low", "INTEGER", true, 0, null, 1));
            map2.put("requires_storage_not_low", new v2.e.a("requires_storage_not_low", "INTEGER", true, 0, null, 1));
            map2.put("trigger_content_update_delay", new v2.e.a("trigger_content_update_delay", "INTEGER", true, 0, null, 1));
            map2.put("trigger_max_content_delay", new v2.e.a("trigger_max_content_delay", "INTEGER", true, 0, null, 1));
            map2.put("content_uri_triggers", new v2.e.a("content_uri_triggers", "BLOB", true, 0, null, 1));
            HashSet hashSet3 = new HashSet(0);
            HashSet hashSet4 = new HashSet(2);
            hashSet4.add(new p327v2.e.C0557e("index_WorkSpec_schedule_requested_at", false, Arrays.asList("schedule_requested_at"), Arrays.asList("ASC")));
            hashSet4.add(new p327v2.e.C0557e("index_WorkSpec_last_enqueue_time", false, Arrays.asList("last_enqueue_time"), Arrays.asList("ASC")));
            p327v2.e eVar2 = new p327v2.e("WorkSpec", map2, hashSet3, hashSet4);
            p327v2.e eVarA2 = p327v2.e.a(gVar, "WorkSpec");
            if (!eVar2.equals(eVarA2)) {
                return new t2.t.c(false, "WorkSpec(androidx.work.impl.model.WorkSpec).\n Expected:\n" + eVar2 + "\n Found:\n" + eVarA2);
            }
            HashMap map3 = new HashMap(2);
            map3.put("tag", new v2.e.a("tag", "TEXT", true, 1, null, 1));
            map3.put("work_spec_id", new v2.e.a("work_spec_id", "TEXT", true, 2, null, 1));
            HashSet hashSet5 = new HashSet(1);
            hashSet5.add(new v2.e.c("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
            HashSet hashSet6 = new HashSet(1);
            hashSet6.add(new p327v2.e.C0557e("index_WorkTag_work_spec_id", false, Arrays.asList("work_spec_id"), Arrays.asList("ASC")));
            p327v2.e eVar3 = new p327v2.e("WorkTag", map3, hashSet5, hashSet6);
            p327v2.e eVarA3 = p327v2.e.a(gVar, "WorkTag");
            if (!eVar3.equals(eVarA3)) {
                return new t2.t.c(false, "WorkTag(androidx.work.impl.model.WorkTag).\n Expected:\n" + eVar3 + "\n Found:\n" + eVarA3);
            }
            HashMap map4 = new HashMap(3);
            map4.put("work_spec_id", new v2.e.a("work_spec_id", "TEXT", true, 1, null, 1));
            map4.put("generation", new v2.e.a("generation", "INTEGER", true, 2, "0", 1));
            map4.put("system_id", new v2.e.a("system_id", "INTEGER", true, 0, null, 1));
            HashSet hashSet7 = new HashSet(1);
            hashSet7.add(new v2.e.c("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
            p327v2.e eVar4 = new p327v2.e("SystemIdInfo", map4, hashSet7, new HashSet(0));
            p327v2.e eVarA4 = p327v2.e.a(gVar, "SystemIdInfo");
            if (!eVar4.equals(eVarA4)) {
                return new t2.t.c(false, "SystemIdInfo(androidx.work.impl.model.SystemIdInfo).\n Expected:\n" + eVar4 + "\n Found:\n" + eVarA4);
            }
            HashMap map5 = new HashMap(2);
            map5.put("name", new v2.e.a("name", "TEXT", true, 1, null, 1));
            map5.put("work_spec_id", new v2.e.a("work_spec_id", "TEXT", true, 2, null, 1));
            HashSet hashSet8 = new HashSet(1);
            hashSet8.add(new v2.e.c("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
            HashSet hashSet9 = new HashSet(1);
            hashSet9.add(new p327v2.e.C0557e("index_WorkName_work_spec_id", false, Arrays.asList("work_spec_id"), Arrays.asList("ASC")));
            p327v2.e eVar5 = new p327v2.e("WorkName", map5, hashSet8, hashSet9);
            p327v2.e eVarA5 = p327v2.e.a(gVar, "WorkName");
            if (!eVar5.equals(eVarA5)) {
                return new t2.t.c(false, "WorkName(androidx.work.impl.model.WorkName).\n Expected:\n" + eVar5 + "\n Found:\n" + eVarA5);
            }
            HashMap map6 = new HashMap(2);
            map6.put("work_spec_id", new v2.e.a("work_spec_id", "TEXT", true, 1, null, 1));
            map6.put(ReactProgressBarViewManager.PROP_PROGRESS, new v2.e.a(ReactProgressBarViewManager.PROP_PROGRESS, "BLOB", true, 0, null, 1));
            HashSet hashSet10 = new HashSet(1);
            hashSet10.add(new v2.e.c("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
            p327v2.e eVar6 = new p327v2.e("WorkProgress", map6, hashSet10, new HashSet(0));
            p327v2.e eVarA6 = p327v2.e.a(gVar, "WorkProgress");
            if (!eVar6.equals(eVarA6)) {
                return new t2.t.c(false, "WorkProgress(androidx.work.impl.model.WorkProgress).\n Expected:\n" + eVar6 + "\n Found:\n" + eVarA6);
            }
            HashMap map7 = new HashMap(2);
            map7.put("key", new v2.e.a("key", "TEXT", true, 1, null, 1));
            map7.put("long_value", new v2.e.a("long_value", "INTEGER", false, 0, null, 1));
            p327v2.e eVar7 = new p327v2.e("Preference", map7, new HashSet(0), new HashSet(0));
            p327v2.e eVarA7 = p327v2.e.a(gVar, "Preference");
            if (eVar7.equals(eVarA7)) {
                return new t2.t.c(true, null);
            }
            return new t2.t.c(false, "Preference(androidx.work.impl.model.Preference).\n Expected:\n" + eVar7 + "\n Found:\n" + eVarA7);
        }

        @Override // t2.t.b
        public void e(p357x2.g gVar) {
        }
    }
}
