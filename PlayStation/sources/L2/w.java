package L2;

import android.database.Cursor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: WorkSpecDao_Impl.java */
/* JADX INFO: loaded from: classes.dex */
public final class w implements v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p297t2.r f5532a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p297t2.i<u> f5533b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p297t2.h<u> f5534c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p297t2.x f5535d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final p297t2.x f5536e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final p297t2.x f5537f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final p297t2.x f5538g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final p297t2.x f5539h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final p297t2.x f5540i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final p297t2.x f5541j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final p297t2.x f5542k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final p297t2.x f5543l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final p297t2.x f5544m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final p297t2.x f5545n;

    /* JADX INFO: compiled from: WorkSpecDao_Impl.java */
    class a extends p297t2.x {
        a(p297t2.r rVar) {
            super(rVar);
        }

        @Override // p297t2.x
        public String e() {
            return "UPDATE workspec SET schedule_requested_at=? WHERE id=?";
        }
    }

    /* JADX INFO: compiled from: WorkSpecDao_Impl.java */
    class b extends p297t2.x {
        b(p297t2.r rVar) {
            super(rVar);
        }

        @Override // p297t2.x
        public String e() {
            return "UPDATE workspec SET schedule_requested_at=-1 WHERE state NOT IN (2, 3, 5)";
        }
    }

    /* JADX INFO: compiled from: WorkSpecDao_Impl.java */
    class c extends p297t2.x {
        c(p297t2.r rVar) {
            super(rVar);
        }

        @Override // p297t2.x
        public String e() {
            return "DELETE FROM workspec WHERE state IN (2, 3, 5) AND (SELECT COUNT(*)=0 FROM dependency WHERE     prerequisite_id=id AND     work_spec_id NOT IN         (SELECT id FROM workspec WHERE state IN (2, 3, 5)))";
        }
    }

    /* JADX INFO: compiled from: WorkSpecDao_Impl.java */
    class d extends p297t2.x {
        d(p297t2.r rVar) {
            super(rVar);
        }

        @Override // p297t2.x
        public String e() {
            return "UPDATE workspec SET generation=generation+1 WHERE id=?";
        }
    }

    /* JADX INFO: compiled from: WorkSpecDao_Impl.java */
    class e extends p297t2.i<u> {
        e(p297t2.r rVar) {
            super(rVar);
        }

        @Override // p297t2.x
        public String e() {
            return "INSERT OR IGNORE INTO `WorkSpec` (`id`,`state`,`worker_class_name`,`input_merger_class_name`,`input`,`output`,`initial_delay`,`interval_duration`,`flex_duration`,`run_attempt_count`,`backoff_policy`,`backoff_delay_duration`,`last_enqueue_time`,`minimum_retention_duration`,`schedule_requested_at`,`run_in_foreground`,`out_of_quota_policy`,`period_count`,`generation`,`required_network_type`,`requires_charging`,`requires_device_idle`,`requires_battery_not_low`,`requires_storage_not_low`,`trigger_content_update_delay`,`trigger_max_content_delay`,`content_uri_triggers`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }

        @Override // p297t2.i
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public void i(p357x2.k kVar, u uVar) throws Throwable {
            String str = uVar.id;
            if (str == null) {
                kVar.Z0(1);
            } else {
                kVar.F(1, str);
            }
            B b10 = B.f5459a;
            kVar.n0(2, B.j(uVar.state));
            String str2 = uVar.workerClassName;
            if (str2 == null) {
                kVar.Z0(3);
            } else {
                kVar.F(3, str2);
            }
            String str3 = uVar.inputMergerClassName;
            if (str3 == null) {
                kVar.Z0(4);
            } else {
                kVar.F(4, str3);
            }
            byte[] bArrO = androidx.work.b.o(uVar.input);
            if (bArrO == null) {
                kVar.Z0(5);
            } else {
                kVar.y0(5, bArrO);
            }
            byte[] bArrO2 = androidx.work.b.o(uVar.output);
            if (bArrO2 == null) {
                kVar.Z0(6);
            } else {
                kVar.y0(6, bArrO2);
            }
            kVar.n0(7, uVar.initialDelay);
            kVar.n0(8, uVar.intervalDuration);
            kVar.n0(9, uVar.flexDuration);
            kVar.n0(10, uVar.runAttemptCount);
            kVar.n0(11, B.a(uVar.backoffPolicy));
            kVar.n0(12, uVar.backoffDelayDuration);
            kVar.n0(13, uVar.lastEnqueueTime);
            kVar.n0(14, uVar.minimumRetentionDuration);
            kVar.n0(15, uVar.scheduleRequestedAt);
            kVar.n0(16, uVar.expedited ? 1L : 0L);
            kVar.n0(17, B.h(uVar.outOfQuotaPolicy));
            kVar.n0(18, uVar.getPeriodCount());
            kVar.n0(19, uVar.getGeneration());
            G2.b bVar = uVar.constraints;
            if (bVar == null) {
                kVar.Z0(20);
                kVar.Z0(21);
                kVar.Z0(22);
                kVar.Z0(23);
                kVar.Z0(24);
                kVar.Z0(25);
                kVar.Z0(26);
                kVar.Z0(27);
                return;
            }
            kVar.n0(20, B.g(bVar.getRequiredNetworkType()));
            kVar.n0(21, bVar.getRequiresCharging() ? 1L : 0L);
            kVar.n0(22, bVar.getRequiresDeviceIdle() ? 1L : 0L);
            kVar.n0(23, bVar.getRequiresBatteryNotLow() ? 1L : 0L);
            kVar.n0(24, bVar.getRequiresStorageNotLow() ? 1L : 0L);
            kVar.n0(25, bVar.getContentTriggerUpdateDelayMillis());
            kVar.n0(26, bVar.getContentTriggerMaxDelayMillis());
            byte[] bArrI = B.i(bVar.c());
            if (bArrI == null) {
                kVar.Z0(27);
            } else {
                kVar.y0(27, bArrI);
            }
        }
    }

    /* JADX INFO: compiled from: WorkSpecDao_Impl.java */
    class f extends p297t2.h<u> {
        f(p297t2.r rVar) {
            super(rVar);
        }

        @Override // p297t2.x
        public String e() {
            return "UPDATE OR ABORT `WorkSpec` SET `id` = ?,`state` = ?,`worker_class_name` = ?,`input_merger_class_name` = ?,`input` = ?,`output` = ?,`initial_delay` = ?,`interval_duration` = ?,`flex_duration` = ?,`run_attempt_count` = ?,`backoff_policy` = ?,`backoff_delay_duration` = ?,`last_enqueue_time` = ?,`minimum_retention_duration` = ?,`schedule_requested_at` = ?,`run_in_foreground` = ?,`out_of_quota_policy` = ?,`period_count` = ?,`generation` = ?,`required_network_type` = ?,`requires_charging` = ?,`requires_device_idle` = ?,`requires_battery_not_low` = ?,`requires_storage_not_low` = ?,`trigger_content_update_delay` = ?,`trigger_max_content_delay` = ?,`content_uri_triggers` = ? WHERE `id` = ?";
        }

        @Override // p297t2.h
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public void i(p357x2.k kVar, u uVar) throws Throwable {
            String str = uVar.id;
            if (str == null) {
                kVar.Z0(1);
            } else {
                kVar.F(1, str);
            }
            B b10 = B.f5459a;
            kVar.n0(2, B.j(uVar.state));
            String str2 = uVar.workerClassName;
            if (str2 == null) {
                kVar.Z0(3);
            } else {
                kVar.F(3, str2);
            }
            String str3 = uVar.inputMergerClassName;
            if (str3 == null) {
                kVar.Z0(4);
            } else {
                kVar.F(4, str3);
            }
            byte[] bArrO = androidx.work.b.o(uVar.input);
            if (bArrO == null) {
                kVar.Z0(5);
            } else {
                kVar.y0(5, bArrO);
            }
            byte[] bArrO2 = androidx.work.b.o(uVar.output);
            if (bArrO2 == null) {
                kVar.Z0(6);
            } else {
                kVar.y0(6, bArrO2);
            }
            kVar.n0(7, uVar.initialDelay);
            kVar.n0(8, uVar.intervalDuration);
            kVar.n0(9, uVar.flexDuration);
            kVar.n0(10, uVar.runAttemptCount);
            kVar.n0(11, B.a(uVar.backoffPolicy));
            kVar.n0(12, uVar.backoffDelayDuration);
            kVar.n0(13, uVar.lastEnqueueTime);
            kVar.n0(14, uVar.minimumRetentionDuration);
            kVar.n0(15, uVar.scheduleRequestedAt);
            kVar.n0(16, uVar.expedited ? 1L : 0L);
            kVar.n0(17, B.h(uVar.outOfQuotaPolicy));
            kVar.n0(18, uVar.getPeriodCount());
            kVar.n0(19, uVar.getGeneration());
            G2.b bVar = uVar.constraints;
            if (bVar != null) {
                kVar.n0(20, B.g(bVar.getRequiredNetworkType()));
                kVar.n0(21, bVar.getRequiresCharging() ? 1L : 0L);
                kVar.n0(22, bVar.getRequiresDeviceIdle() ? 1L : 0L);
                kVar.n0(23, bVar.getRequiresBatteryNotLow() ? 1L : 0L);
                kVar.n0(24, bVar.getRequiresStorageNotLow() ? 1L : 0L);
                kVar.n0(25, bVar.getContentTriggerUpdateDelayMillis());
                kVar.n0(26, bVar.getContentTriggerMaxDelayMillis());
                byte[] bArrI = B.i(bVar.c());
                if (bArrI == null) {
                    kVar.Z0(27);
                } else {
                    kVar.y0(27, bArrI);
                }
            } else {
                kVar.Z0(20);
                kVar.Z0(21);
                kVar.Z0(22);
                kVar.Z0(23);
                kVar.Z0(24);
                kVar.Z0(25);
                kVar.Z0(26);
                kVar.Z0(27);
            }
            String str4 = uVar.id;
            if (str4 == null) {
                kVar.Z0(28);
            } else {
                kVar.F(28, str4);
            }
        }
    }

    /* JADX INFO: compiled from: WorkSpecDao_Impl.java */
    class g extends p297t2.x {
        g(p297t2.r rVar) {
            super(rVar);
        }

        @Override // p297t2.x
        public String e() {
            return "DELETE FROM workspec WHERE id=?";
        }
    }

    /* JADX INFO: compiled from: WorkSpecDao_Impl.java */
    class h extends p297t2.x {
        h(p297t2.r rVar) {
            super(rVar);
        }

        @Override // p297t2.x
        public String e() {
            return "UPDATE workspec SET state=? WHERE id=?";
        }
    }

    /* JADX INFO: compiled from: WorkSpecDao_Impl.java */
    class i extends p297t2.x {
        i(p297t2.r rVar) {
            super(rVar);
        }

        @Override // p297t2.x
        public String e() {
            return "UPDATE workspec SET period_count=period_count+1 WHERE id=?";
        }
    }

    /* JADX INFO: compiled from: WorkSpecDao_Impl.java */
    class j extends p297t2.x {
        j(p297t2.r rVar) {
            super(rVar);
        }

        @Override // p297t2.x
        public String e() {
            return "UPDATE workspec SET output=? WHERE id=?";
        }
    }

    /* JADX INFO: compiled from: WorkSpecDao_Impl.java */
    class k extends p297t2.x {
        k(p297t2.r rVar) {
            super(rVar);
        }

        @Override // p297t2.x
        public String e() {
            return "UPDATE workspec SET last_enqueue_time=? WHERE id=?";
        }
    }

    /* JADX INFO: compiled from: WorkSpecDao_Impl.java */
    class l extends p297t2.x {
        l(p297t2.r rVar) {
            super(rVar);
        }

        @Override // p297t2.x
        public String e() {
            return "UPDATE workspec SET run_attempt_count=run_attempt_count+1 WHERE id=?";
        }
    }

    /* JADX INFO: compiled from: WorkSpecDao_Impl.java */
    class m extends p297t2.x {
        m(p297t2.r rVar) {
            super(rVar);
        }

        @Override // p297t2.x
        public String e() {
            return "UPDATE workspec SET run_attempt_count=0 WHERE id=?";
        }
    }

    public w(p297t2.r rVar) {
        this.f5532a = rVar;
        this.f5533b = new e(rVar);
        this.f5534c = new f(rVar);
        this.f5535d = new g(rVar);
        this.f5536e = new h(rVar);
        this.f5537f = new i(rVar);
        this.f5538g = new j(rVar);
        this.f5539h = new k(rVar);
        this.f5540i = new l(rVar);
        this.f5541j = new m(rVar);
        this.f5542k = new a(rVar);
        this.f5543l = new b(rVar);
        this.f5544m = new c(rVar);
        this.f5545n = new d(rVar);
    }

    public static List<Class<?>> y() {
        return Collections.emptyList();
    }

    @Override // L2.v
    public void a(String str) {
        this.f5532a.d();
        p357x2.k kVarB = this.f5535d.b();
        if (str == null) {
            kVarB.Z0(1);
        } else {
            kVarB.F(1, str);
        }
        this.f5532a.e();
        try {
            kVarB.O();
            this.f5532a.B();
        } finally {
            this.f5532a.i();
            this.f5535d.h(kVarB);
        }
    }

    @Override // L2.v
    public void b() {
        this.f5532a.d();
        p357x2.k kVarB = this.f5544m.b();
        this.f5532a.e();
        try {
            kVarB.O();
            this.f5532a.B();
        } finally {
            this.f5532a.i();
            this.f5544m.h(kVarB);
        }
    }

    @Override // L2.v
    public void c(String str) {
        this.f5532a.d();
        p357x2.k kVarB = this.f5537f.b();
        if (str == null) {
            kVarB.Z0(1);
        } else {
            kVarB.F(1, str);
        }
        this.f5532a.e();
        try {
            kVarB.O();
            this.f5532a.B();
        } finally {
            this.f5532a.i();
            this.f5537f.h(kVarB);
        }
    }

    @Override // L2.v
    public int d(String str, long j10) {
        this.f5532a.d();
        p357x2.k kVarB = this.f5542k.b();
        kVarB.n0(1, j10);
        if (str == null) {
            kVarB.Z0(2);
        } else {
            kVarB.F(2, str);
        }
        this.f5532a.e();
        try {
            int iO = kVarB.O();
            this.f5532a.B();
            return iO;
        } finally {
            this.f5532a.i();
            this.f5542k.h(kVarB);
        }
    }

    @Override // L2.v
    public List<u.IdAndState> e(String str) {
        p297t2.u uVarP = p297t2.u.p("SELECT id, state FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)", 1);
        if (str == null) {
            uVarP.Z0(1);
        } else {
            uVarP.F(1, str);
        }
        this.f5532a.d();
        Cursor cursorB = p327v2.b.b(this.f5532a, uVarP, false, null);
        try {
            ArrayList arrayList = new ArrayList(cursorB.getCount());
            while (cursorB.moveToNext()) {
                arrayList.add(new u.IdAndState(cursorB.isNull(0) ? null : cursorB.getString(0), B.f(cursorB.getInt(1))));
            }
            return arrayList;
        } finally {
            cursorB.close();
            uVarP.D();
        }
    }

    @Override // L2.v
    public void f(u uVar) {
        this.f5532a.d();
        this.f5532a.e();
        try {
            this.f5534c.j(uVar);
            this.f5532a.B();
        } finally {
            this.f5532a.i();
        }
    }

    @Override // L2.v
    public List<u> g(long j10) throws Throwable {
        p297t2.u uVar;
        p297t2.u uVarP = p297t2.u.p("SELECT * FROM workspec WHERE last_enqueue_time >= ? AND state IN (2, 3, 5) ORDER BY last_enqueue_time DESC", 1);
        uVarP.n0(1, j10);
        this.f5532a.d();
        Cursor cursorB = p327v2.b.b(this.f5532a, uVarP, false, null);
        try {
            int iD = p327v2.a.d(cursorB, "id");
            int iD2 = p327v2.a.d(cursorB, "state");
            int iD3 = p327v2.a.d(cursorB, "worker_class_name");
            int iD4 = p327v2.a.d(cursorB, "input_merger_class_name");
            int iD5 = p327v2.a.d(cursorB, "input");
            int iD6 = p327v2.a.d(cursorB, "output");
            int iD7 = p327v2.a.d(cursorB, "initial_delay");
            int iD8 = p327v2.a.d(cursorB, "interval_duration");
            int iD9 = p327v2.a.d(cursorB, "flex_duration");
            int iD10 = p327v2.a.d(cursorB, "run_attempt_count");
            int iD11 = p327v2.a.d(cursorB, "backoff_policy");
            int iD12 = p327v2.a.d(cursorB, "backoff_delay_duration");
            int iD13 = p327v2.a.d(cursorB, "last_enqueue_time");
            int iD14 = p327v2.a.d(cursorB, "minimum_retention_duration");
            uVar = uVarP;
            try {
                int iD15 = p327v2.a.d(cursorB, "schedule_requested_at");
                int iD16 = p327v2.a.d(cursorB, "run_in_foreground");
                int iD17 = p327v2.a.d(cursorB, "out_of_quota_policy");
                int iD18 = p327v2.a.d(cursorB, "period_count");
                int iD19 = p327v2.a.d(cursorB, "generation");
                int iD20 = p327v2.a.d(cursorB, "required_network_type");
                int iD21 = p327v2.a.d(cursorB, "requires_charging");
                int iD22 = p327v2.a.d(cursorB, "requires_device_idle");
                int iD23 = p327v2.a.d(cursorB, "requires_battery_not_low");
                int iD24 = p327v2.a.d(cursorB, "requires_storage_not_low");
                int iD25 = p327v2.a.d(cursorB, "trigger_content_update_delay");
                int iD26 = p327v2.a.d(cursorB, "trigger_max_content_delay");
                int iD27 = p327v2.a.d(cursorB, "content_uri_triggers");
                int i10 = iD14;
                ArrayList arrayList = new ArrayList(cursorB.getCount());
                while (cursorB.moveToNext()) {
                    String string = cursorB.isNull(iD) ? null : cursorB.getString(iD);
                    G2.s.a aVarF = B.f(cursorB.getInt(iD2));
                    String string2 = cursorB.isNull(iD3) ? null : cursorB.getString(iD3);
                    String string3 = cursorB.isNull(iD4) ? null : cursorB.getString(iD4);
                    androidx.work.b bVarH = androidx.work.b.h(cursorB.isNull(iD5) ? null : cursorB.getBlob(iD5));
                    androidx.work.b bVarH2 = androidx.work.b.h(cursorB.isNull(iD6) ? null : cursorB.getBlob(iD6));
                    long j11 = cursorB.getLong(iD7);
                    long j12 = cursorB.getLong(iD8);
                    long j13 = cursorB.getLong(iD9);
                    int i11 = cursorB.getInt(iD10);
                    G2.a aVarC = B.c(cursorB.getInt(iD11));
                    long j14 = cursorB.getLong(iD12);
                    long j15 = cursorB.getLong(iD13);
                    int i12 = i10;
                    long j16 = cursorB.getLong(i12);
                    int i13 = iD;
                    int i14 = iD15;
                    long j17 = cursorB.getLong(i14);
                    iD15 = i14;
                    iD16 = iD16;
                    boolean z10 = cursorB.getInt(iD16) != 0;
                    G2.m mVarE = B.e(cursorB.getInt(iD17));
                    iD17 = iD17;
                    int i15 = iD18;
                    int i16 = cursorB.getInt(i15);
                    iD18 = i15;
                    int i17 = iD19;
                    int i18 = cursorB.getInt(i17);
                    iD19 = i17;
                    int i19 = iD20;
                    G2.j jVarD = B.d(cursorB.getInt(i19));
                    iD20 = i19;
                    iD21 = iD21;
                    boolean z11 = cursorB.getInt(iD21) != 0;
                    boolean z12 = cursorB.getInt(iD22) != 0;
                    boolean z13 = cursorB.getInt(iD23) != 0;
                    boolean z14 = cursorB.getInt(iD24) != 0;
                    long j18 = cursorB.getLong(iD25);
                    iD25 = iD25;
                    int i20 = iD26;
                    long j19 = cursorB.getLong(i20);
                    iD26 = i20;
                    int i21 = iD27;
                    iD27 = i21;
                    arrayList.add(new u(string, aVarF, string2, string3, bVarH, bVarH2, j11, j12, j13, new G2.b(jVarD, z11, z12, z13, z14, j18, j19, B.b(cursorB.isNull(i21) ? null : cursorB.getBlob(i21))), i11, aVarC, j14, j15, j16, j17, z10, mVarE, i16, i18));
                    iD = i13;
                    i10 = i12;
                }
                cursorB.close();
                uVar.D();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                cursorB.close();
                uVar.D();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            uVar = uVarP;
        }
    }

    @Override // L2.v
    public List<u> h(int i10) throws Throwable {
        p297t2.u uVar;
        p297t2.u uVarP = p297t2.u.p("SELECT * FROM workspec WHERE state=0 AND schedule_requested_at=-1 ORDER BY last_enqueue_time LIMIT (SELECT MAX(?-COUNT(*), 0) FROM workspec WHERE schedule_requested_at<>-1 AND state NOT IN (2, 3, 5))", 1);
        uVarP.n0(1, i10);
        this.f5532a.d();
        Cursor cursorB = p327v2.b.b(this.f5532a, uVarP, false, null);
        try {
            int iD = p327v2.a.d(cursorB, "id");
            int iD2 = p327v2.a.d(cursorB, "state");
            int iD3 = p327v2.a.d(cursorB, "worker_class_name");
            int iD4 = p327v2.a.d(cursorB, "input_merger_class_name");
            int iD5 = p327v2.a.d(cursorB, "input");
            int iD6 = p327v2.a.d(cursorB, "output");
            int iD7 = p327v2.a.d(cursorB, "initial_delay");
            int iD8 = p327v2.a.d(cursorB, "interval_duration");
            int iD9 = p327v2.a.d(cursorB, "flex_duration");
            int iD10 = p327v2.a.d(cursorB, "run_attempt_count");
            int iD11 = p327v2.a.d(cursorB, "backoff_policy");
            int iD12 = p327v2.a.d(cursorB, "backoff_delay_duration");
            int iD13 = p327v2.a.d(cursorB, "last_enqueue_time");
            int iD14 = p327v2.a.d(cursorB, "minimum_retention_duration");
            uVar = uVarP;
            try {
                int iD15 = p327v2.a.d(cursorB, "schedule_requested_at");
                int iD16 = p327v2.a.d(cursorB, "run_in_foreground");
                int iD17 = p327v2.a.d(cursorB, "out_of_quota_policy");
                int iD18 = p327v2.a.d(cursorB, "period_count");
                int iD19 = p327v2.a.d(cursorB, "generation");
                int iD20 = p327v2.a.d(cursorB, "required_network_type");
                int iD21 = p327v2.a.d(cursorB, "requires_charging");
                int iD22 = p327v2.a.d(cursorB, "requires_device_idle");
                int iD23 = p327v2.a.d(cursorB, "requires_battery_not_low");
                int iD24 = p327v2.a.d(cursorB, "requires_storage_not_low");
                int iD25 = p327v2.a.d(cursorB, "trigger_content_update_delay");
                int iD26 = p327v2.a.d(cursorB, "trigger_max_content_delay");
                int iD27 = p327v2.a.d(cursorB, "content_uri_triggers");
                int i11 = iD14;
                ArrayList arrayList = new ArrayList(cursorB.getCount());
                while (cursorB.moveToNext()) {
                    String string = cursorB.isNull(iD) ? null : cursorB.getString(iD);
                    G2.s.a aVarF = B.f(cursorB.getInt(iD2));
                    String string2 = cursorB.isNull(iD3) ? null : cursorB.getString(iD3);
                    String string3 = cursorB.isNull(iD4) ? null : cursorB.getString(iD4);
                    androidx.work.b bVarH = androidx.work.b.h(cursorB.isNull(iD5) ? null : cursorB.getBlob(iD5));
                    androidx.work.b bVarH2 = androidx.work.b.h(cursorB.isNull(iD6) ? null : cursorB.getBlob(iD6));
                    long j10 = cursorB.getLong(iD7);
                    long j11 = cursorB.getLong(iD8);
                    long j12 = cursorB.getLong(iD9);
                    int i12 = cursorB.getInt(iD10);
                    G2.a aVarC = B.c(cursorB.getInt(iD11));
                    long j13 = cursorB.getLong(iD12);
                    long j14 = cursorB.getLong(iD13);
                    int i13 = i11;
                    long j15 = cursorB.getLong(i13);
                    int i14 = iD;
                    int i15 = iD15;
                    long j16 = cursorB.getLong(i15);
                    iD15 = i15;
                    iD16 = iD16;
                    boolean z10 = cursorB.getInt(iD16) != 0;
                    G2.m mVarE = B.e(cursorB.getInt(iD17));
                    iD17 = iD17;
                    int i16 = iD18;
                    int i17 = cursorB.getInt(i16);
                    iD18 = i16;
                    int i18 = iD19;
                    int i19 = cursorB.getInt(i18);
                    iD19 = i18;
                    int i20 = iD20;
                    G2.j jVarD = B.d(cursorB.getInt(i20));
                    iD20 = i20;
                    iD21 = iD21;
                    boolean z11 = cursorB.getInt(iD21) != 0;
                    boolean z12 = cursorB.getInt(iD22) != 0;
                    boolean z13 = cursorB.getInt(iD23) != 0;
                    boolean z14 = cursorB.getInt(iD24) != 0;
                    long j17 = cursorB.getLong(iD25);
                    iD25 = iD25;
                    int i21 = iD26;
                    long j18 = cursorB.getLong(i21);
                    iD26 = i21;
                    int i22 = iD27;
                    iD27 = i22;
                    arrayList.add(new u(string, aVarF, string2, string3, bVarH, bVarH2, j10, j11, j12, new G2.b(jVarD, z11, z12, z13, z14, j17, j18, B.b(cursorB.isNull(i22) ? null : cursorB.getBlob(i22))), i12, aVarC, j13, j14, j15, j16, z10, mVarE, i17, i19));
                    iD = i14;
                    i11 = i13;
                }
                cursorB.close();
                uVar.D();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                cursorB.close();
                uVar.D();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            uVar = uVarP;
        }
    }

    @Override // L2.v
    public List<u> i() throws Throwable {
        p297t2.u uVar;
        p297t2.u uVarP = p297t2.u.p("SELECT * FROM workspec WHERE state=0 AND schedule_requested_at<>-1", 0);
        this.f5532a.d();
        Cursor cursorB = p327v2.b.b(this.f5532a, uVarP, false, null);
        try {
            int iD = p327v2.a.d(cursorB, "id");
            int iD2 = p327v2.a.d(cursorB, "state");
            int iD3 = p327v2.a.d(cursorB, "worker_class_name");
            int iD4 = p327v2.a.d(cursorB, "input_merger_class_name");
            int iD5 = p327v2.a.d(cursorB, "input");
            int iD6 = p327v2.a.d(cursorB, "output");
            int iD7 = p327v2.a.d(cursorB, "initial_delay");
            int iD8 = p327v2.a.d(cursorB, "interval_duration");
            int iD9 = p327v2.a.d(cursorB, "flex_duration");
            int iD10 = p327v2.a.d(cursorB, "run_attempt_count");
            int iD11 = p327v2.a.d(cursorB, "backoff_policy");
            int iD12 = p327v2.a.d(cursorB, "backoff_delay_duration");
            int iD13 = p327v2.a.d(cursorB, "last_enqueue_time");
            int iD14 = p327v2.a.d(cursorB, "minimum_retention_duration");
            uVar = uVarP;
            try {
                int iD15 = p327v2.a.d(cursorB, "schedule_requested_at");
                int iD16 = p327v2.a.d(cursorB, "run_in_foreground");
                int iD17 = p327v2.a.d(cursorB, "out_of_quota_policy");
                int iD18 = p327v2.a.d(cursorB, "period_count");
                int iD19 = p327v2.a.d(cursorB, "generation");
                int iD20 = p327v2.a.d(cursorB, "required_network_type");
                int iD21 = p327v2.a.d(cursorB, "requires_charging");
                int iD22 = p327v2.a.d(cursorB, "requires_device_idle");
                int iD23 = p327v2.a.d(cursorB, "requires_battery_not_low");
                int iD24 = p327v2.a.d(cursorB, "requires_storage_not_low");
                int iD25 = p327v2.a.d(cursorB, "trigger_content_update_delay");
                int iD26 = p327v2.a.d(cursorB, "trigger_max_content_delay");
                int iD27 = p327v2.a.d(cursorB, "content_uri_triggers");
                int i10 = iD14;
                ArrayList arrayList = new ArrayList(cursorB.getCount());
                while (cursorB.moveToNext()) {
                    String string = cursorB.isNull(iD) ? null : cursorB.getString(iD);
                    G2.s.a aVarF = B.f(cursorB.getInt(iD2));
                    String string2 = cursorB.isNull(iD3) ? null : cursorB.getString(iD3);
                    String string3 = cursorB.isNull(iD4) ? null : cursorB.getString(iD4);
                    androidx.work.b bVarH = androidx.work.b.h(cursorB.isNull(iD5) ? null : cursorB.getBlob(iD5));
                    androidx.work.b bVarH2 = androidx.work.b.h(cursorB.isNull(iD6) ? null : cursorB.getBlob(iD6));
                    long j10 = cursorB.getLong(iD7);
                    long j11 = cursorB.getLong(iD8);
                    long j12 = cursorB.getLong(iD9);
                    int i11 = cursorB.getInt(iD10);
                    G2.a aVarC = B.c(cursorB.getInt(iD11));
                    long j13 = cursorB.getLong(iD12);
                    long j14 = cursorB.getLong(iD13);
                    int i12 = i10;
                    long j15 = cursorB.getLong(i12);
                    int i13 = iD;
                    int i14 = iD15;
                    long j16 = cursorB.getLong(i14);
                    iD15 = i14;
                    iD16 = iD16;
                    boolean z10 = cursorB.getInt(iD16) != 0;
                    G2.m mVarE = B.e(cursorB.getInt(iD17));
                    iD17 = iD17;
                    int i15 = iD18;
                    int i16 = cursorB.getInt(i15);
                    iD18 = i15;
                    int i17 = iD19;
                    int i18 = cursorB.getInt(i17);
                    iD19 = i17;
                    int i19 = iD20;
                    G2.j jVarD = B.d(cursorB.getInt(i19));
                    iD20 = i19;
                    iD21 = iD21;
                    boolean z11 = cursorB.getInt(iD21) != 0;
                    boolean z12 = cursorB.getInt(iD22) != 0;
                    boolean z13 = cursorB.getInt(iD23) != 0;
                    boolean z14 = cursorB.getInt(iD24) != 0;
                    long j17 = cursorB.getLong(iD25);
                    iD25 = iD25;
                    int i20 = iD26;
                    long j18 = cursorB.getLong(i20);
                    iD26 = i20;
                    int i21 = iD27;
                    iD27 = i21;
                    arrayList.add(new u(string, aVarF, string2, string3, bVarH, bVarH2, j10, j11, j12, new G2.b(jVarD, z11, z12, z13, z14, j17, j18, B.b(cursorB.isNull(i21) ? null : cursorB.getBlob(i21))), i11, aVarC, j13, j14, j15, j16, z10, mVarE, i16, i18));
                    iD = i13;
                    i10 = i12;
                }
                cursorB.close();
                uVar.D();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                cursorB.close();
                uVar.D();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            uVar = uVarP;
        }
    }

    @Override // L2.v
    public void j(String str, androidx.work.b bVar) throws Throwable {
        this.f5532a.d();
        p357x2.k kVarB = this.f5538g.b();
        byte[] bArrO = androidx.work.b.o(bVar);
        if (bArrO == null) {
            kVarB.Z0(1);
        } else {
            kVarB.y0(1, bArrO);
        }
        if (str == null) {
            kVarB.Z0(2);
        } else {
            kVarB.F(2, str);
        }
        this.f5532a.e();
        try {
            kVarB.O();
            this.f5532a.B();
        } finally {
            this.f5532a.i();
            this.f5538g.h(kVarB);
        }
    }

    @Override // L2.v
    public void k(u uVar) {
        this.f5532a.d();
        this.f5532a.e();
        try {
            this.f5533b.j(uVar);
            this.f5532a.B();
        } finally {
            this.f5532a.i();
        }
    }

    @Override // L2.v
    public List<u> l() throws Throwable {
        p297t2.u uVar;
        p297t2.u uVarP = p297t2.u.p("SELECT * FROM workspec WHERE state=1", 0);
        this.f5532a.d();
        Cursor cursorB = p327v2.b.b(this.f5532a, uVarP, false, null);
        try {
            int iD = p327v2.a.d(cursorB, "id");
            int iD2 = p327v2.a.d(cursorB, "state");
            int iD3 = p327v2.a.d(cursorB, "worker_class_name");
            int iD4 = p327v2.a.d(cursorB, "input_merger_class_name");
            int iD5 = p327v2.a.d(cursorB, "input");
            int iD6 = p327v2.a.d(cursorB, "output");
            int iD7 = p327v2.a.d(cursorB, "initial_delay");
            int iD8 = p327v2.a.d(cursorB, "interval_duration");
            int iD9 = p327v2.a.d(cursorB, "flex_duration");
            int iD10 = p327v2.a.d(cursorB, "run_attempt_count");
            int iD11 = p327v2.a.d(cursorB, "backoff_policy");
            int iD12 = p327v2.a.d(cursorB, "backoff_delay_duration");
            int iD13 = p327v2.a.d(cursorB, "last_enqueue_time");
            int iD14 = p327v2.a.d(cursorB, "minimum_retention_duration");
            uVar = uVarP;
            try {
                int iD15 = p327v2.a.d(cursorB, "schedule_requested_at");
                int iD16 = p327v2.a.d(cursorB, "run_in_foreground");
                int iD17 = p327v2.a.d(cursorB, "out_of_quota_policy");
                int iD18 = p327v2.a.d(cursorB, "period_count");
                int iD19 = p327v2.a.d(cursorB, "generation");
                int iD20 = p327v2.a.d(cursorB, "required_network_type");
                int iD21 = p327v2.a.d(cursorB, "requires_charging");
                int iD22 = p327v2.a.d(cursorB, "requires_device_idle");
                int iD23 = p327v2.a.d(cursorB, "requires_battery_not_low");
                int iD24 = p327v2.a.d(cursorB, "requires_storage_not_low");
                int iD25 = p327v2.a.d(cursorB, "trigger_content_update_delay");
                int iD26 = p327v2.a.d(cursorB, "trigger_max_content_delay");
                int iD27 = p327v2.a.d(cursorB, "content_uri_triggers");
                int i10 = iD14;
                ArrayList arrayList = new ArrayList(cursorB.getCount());
                while (cursorB.moveToNext()) {
                    String string = cursorB.isNull(iD) ? null : cursorB.getString(iD);
                    G2.s.a aVarF = B.f(cursorB.getInt(iD2));
                    String string2 = cursorB.isNull(iD3) ? null : cursorB.getString(iD3);
                    String string3 = cursorB.isNull(iD4) ? null : cursorB.getString(iD4);
                    androidx.work.b bVarH = androidx.work.b.h(cursorB.isNull(iD5) ? null : cursorB.getBlob(iD5));
                    androidx.work.b bVarH2 = androidx.work.b.h(cursorB.isNull(iD6) ? null : cursorB.getBlob(iD6));
                    long j10 = cursorB.getLong(iD7);
                    long j11 = cursorB.getLong(iD8);
                    long j12 = cursorB.getLong(iD9);
                    int i11 = cursorB.getInt(iD10);
                    G2.a aVarC = B.c(cursorB.getInt(iD11));
                    long j13 = cursorB.getLong(iD12);
                    long j14 = cursorB.getLong(iD13);
                    int i12 = i10;
                    long j15 = cursorB.getLong(i12);
                    int i13 = iD;
                    int i14 = iD15;
                    long j16 = cursorB.getLong(i14);
                    iD15 = i14;
                    iD16 = iD16;
                    boolean z10 = cursorB.getInt(iD16) != 0;
                    G2.m mVarE = B.e(cursorB.getInt(iD17));
                    iD17 = iD17;
                    int i15 = iD18;
                    int i16 = cursorB.getInt(i15);
                    iD18 = i15;
                    int i17 = iD19;
                    int i18 = cursorB.getInt(i17);
                    iD19 = i17;
                    int i19 = iD20;
                    G2.j jVarD = B.d(cursorB.getInt(i19));
                    iD20 = i19;
                    iD21 = iD21;
                    boolean z11 = cursorB.getInt(iD21) != 0;
                    boolean z12 = cursorB.getInt(iD22) != 0;
                    boolean z13 = cursorB.getInt(iD23) != 0;
                    boolean z14 = cursorB.getInt(iD24) != 0;
                    long j17 = cursorB.getLong(iD25);
                    iD25 = iD25;
                    int i20 = iD26;
                    long j18 = cursorB.getLong(i20);
                    iD26 = i20;
                    int i21 = iD27;
                    iD27 = i21;
                    arrayList.add(new u(string, aVarF, string2, string3, bVarH, bVarH2, j10, j11, j12, new G2.b(jVarD, z11, z12, z13, z14, j17, j18, B.b(cursorB.isNull(i21) ? null : cursorB.getBlob(i21))), i11, aVarC, j13, j14, j15, j16, z10, mVarE, i16, i18));
                    iD = i13;
                    i10 = i12;
                }
                cursorB.close();
                uVar.D();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                cursorB.close();
                uVar.D();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            uVar = uVarP;
        }
    }

    @Override // L2.v
    public boolean m() {
        boolean z10 = false;
        p297t2.u uVarP = p297t2.u.p("SELECT COUNT(*) > 0 FROM workspec WHERE state NOT IN (2, 3, 5) LIMIT 1", 0);
        this.f5532a.d();
        Cursor cursorB = p327v2.b.b(this.f5532a, uVarP, false, null);
        try {
            if (cursorB.moveToFirst() && cursorB.getInt(0) != 0) {
                z10 = true;
            }
            return z10;
        } finally {
            cursorB.close();
            uVarP.D();
        }
    }

    @Override // L2.v
    public List<String> n(String str) {
        p297t2.u uVarP = p297t2.u.p("SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM workname WHERE name=?)", 1);
        if (str == null) {
            uVarP.Z0(1);
        } else {
            uVarP.F(1, str);
        }
        this.f5532a.d();
        Cursor cursorB = p327v2.b.b(this.f5532a, uVarP, false, null);
        try {
            ArrayList arrayList = new ArrayList(cursorB.getCount());
            while (cursorB.moveToNext()) {
                arrayList.add(cursorB.isNull(0) ? null : cursorB.getString(0));
            }
            return arrayList;
        } finally {
            cursorB.close();
            uVarP.D();
        }
    }

    @Override // L2.v
    public int o(G2.s.a aVar, String str) {
        this.f5532a.d();
        p357x2.k kVarB = this.f5536e.b();
        kVarB.n0(1, B.j(aVar));
        if (str == null) {
            kVarB.Z0(2);
        } else {
            kVarB.F(2, str);
        }
        this.f5532a.e();
        try {
            int iO = kVarB.O();
            this.f5532a.B();
            return iO;
        } finally {
            this.f5532a.i();
            this.f5536e.h(kVarB);
        }
    }

    @Override // L2.v
    public G2.s.a p(String str) {
        p297t2.u uVarP = p297t2.u.p("SELECT state FROM workspec WHERE id=?", 1);
        if (str == null) {
            uVarP.Z0(1);
        } else {
            uVarP.F(1, str);
        }
        this.f5532a.d();
        G2.s.a aVarF = null;
        Cursor cursorB = p327v2.b.b(this.f5532a, uVarP, false, null);
        try {
            if (cursorB.moveToFirst()) {
                Integer numValueOf = cursorB.isNull(0) ? null : Integer.valueOf(cursorB.getInt(0));
                if (numValueOf != null) {
                    B b10 = B.f5459a;
                    aVarF = B.f(numValueOf.intValue());
                }
            }
            return aVarF;
        } finally {
            cursorB.close();
            uVarP.D();
        }
    }

    @Override // L2.v
    public u q(String str) throws Throwable {
        p297t2.u uVar;
        u uVar2;
        p297t2.u uVarP = p297t2.u.p("SELECT * FROM workspec WHERE id=?", 1);
        if (str == null) {
            uVarP.Z0(1);
        } else {
            uVarP.F(1, str);
        }
        this.f5532a.d();
        Cursor cursorB = p327v2.b.b(this.f5532a, uVarP, false, null);
        try {
            int iD = p327v2.a.d(cursorB, "id");
            int iD2 = p327v2.a.d(cursorB, "state");
            int iD3 = p327v2.a.d(cursorB, "worker_class_name");
            int iD4 = p327v2.a.d(cursorB, "input_merger_class_name");
            int iD5 = p327v2.a.d(cursorB, "input");
            int iD6 = p327v2.a.d(cursorB, "output");
            int iD7 = p327v2.a.d(cursorB, "initial_delay");
            int iD8 = p327v2.a.d(cursorB, "interval_duration");
            int iD9 = p327v2.a.d(cursorB, "flex_duration");
            int iD10 = p327v2.a.d(cursorB, "run_attempt_count");
            int iD11 = p327v2.a.d(cursorB, "backoff_policy");
            int iD12 = p327v2.a.d(cursorB, "backoff_delay_duration");
            int iD13 = p327v2.a.d(cursorB, "last_enqueue_time");
            int iD14 = p327v2.a.d(cursorB, "minimum_retention_duration");
            uVar = uVarP;
            try {
                int iD15 = p327v2.a.d(cursorB, "schedule_requested_at");
                int iD16 = p327v2.a.d(cursorB, "run_in_foreground");
                int iD17 = p327v2.a.d(cursorB, "out_of_quota_policy");
                int iD18 = p327v2.a.d(cursorB, "period_count");
                int iD19 = p327v2.a.d(cursorB, "generation");
                int iD20 = p327v2.a.d(cursorB, "required_network_type");
                int iD21 = p327v2.a.d(cursorB, "requires_charging");
                int iD22 = p327v2.a.d(cursorB, "requires_device_idle");
                int iD23 = p327v2.a.d(cursorB, "requires_battery_not_low");
                int iD24 = p327v2.a.d(cursorB, "requires_storage_not_low");
                int iD25 = p327v2.a.d(cursorB, "trigger_content_update_delay");
                int iD26 = p327v2.a.d(cursorB, "trigger_max_content_delay");
                int iD27 = p327v2.a.d(cursorB, "content_uri_triggers");
                if (cursorB.moveToFirst()) {
                    uVar2 = new u(cursorB.isNull(iD) ? null : cursorB.getString(iD), B.f(cursorB.getInt(iD2)), cursorB.isNull(iD3) ? null : cursorB.getString(iD3), cursorB.isNull(iD4) ? null : cursorB.getString(iD4), androidx.work.b.h(cursorB.isNull(iD5) ? null : cursorB.getBlob(iD5)), androidx.work.b.h(cursorB.isNull(iD6) ? null : cursorB.getBlob(iD6)), cursorB.getLong(iD7), cursorB.getLong(iD8), cursorB.getLong(iD9), new G2.b(B.d(cursorB.getInt(iD20)), cursorB.getInt(iD21) != 0, cursorB.getInt(iD22) != 0, cursorB.getInt(iD23) != 0, cursorB.getInt(iD24) != 0, cursorB.getLong(iD25), cursorB.getLong(iD26), B.b(cursorB.isNull(iD27) ? null : cursorB.getBlob(iD27))), cursorB.getInt(iD10), B.c(cursorB.getInt(iD11)), cursorB.getLong(iD12), cursorB.getLong(iD13), cursorB.getLong(iD14), cursorB.getLong(iD15), cursorB.getInt(iD16) != 0, B.e(cursorB.getInt(iD17)), cursorB.getInt(iD18), cursorB.getInt(iD19));
                } else {
                    uVar2 = null;
                }
                cursorB.close();
                uVar.D();
                return uVar2;
            } catch (Throwable th) {
                th = th;
                cursorB.close();
                uVar.D();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            uVar = uVarP;
        }
    }

    @Override // L2.v
    public int r(String str) {
        this.f5532a.d();
        p357x2.k kVarB = this.f5541j.b();
        if (str == null) {
            kVarB.Z0(1);
        } else {
            kVarB.F(1, str);
        }
        this.f5532a.e();
        try {
            int iO = kVarB.O();
            this.f5532a.B();
            return iO;
        } finally {
            this.f5532a.i();
            this.f5541j.h(kVarB);
        }
    }

    @Override // L2.v
    public void s(String str, long j10) {
        this.f5532a.d();
        p357x2.k kVarB = this.f5539h.b();
        kVarB.n0(1, j10);
        if (str == null) {
            kVarB.Z0(2);
        } else {
            kVarB.F(2, str);
        }
        this.f5532a.e();
        try {
            kVarB.O();
            this.f5532a.B();
        } finally {
            this.f5532a.i();
            this.f5539h.h(kVarB);
        }
    }

    @Override // L2.v
    public List<String> t(String str) {
        p297t2.u uVarP = p297t2.u.p("SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM worktag WHERE tag=?)", 1);
        if (str == null) {
            uVarP.Z0(1);
        } else {
            uVarP.F(1, str);
        }
        this.f5532a.d();
        Cursor cursorB = p327v2.b.b(this.f5532a, uVarP, false, null);
        try {
            ArrayList arrayList = new ArrayList(cursorB.getCount());
            while (cursorB.moveToNext()) {
                arrayList.add(cursorB.isNull(0) ? null : cursorB.getString(0));
            }
            return arrayList;
        } finally {
            cursorB.close();
            uVarP.D();
        }
    }

    @Override // L2.v
    public List<androidx.work.b> u(String str) {
        p297t2.u uVarP = p297t2.u.p("SELECT output FROM workspec WHERE id IN\n             (SELECT prerequisite_id FROM dependency WHERE work_spec_id=?)", 1);
        if (str == null) {
            uVarP.Z0(1);
        } else {
            uVarP.F(1, str);
        }
        this.f5532a.d();
        Cursor cursorB = p327v2.b.b(this.f5532a, uVarP, false, null);
        try {
            ArrayList arrayList = new ArrayList(cursorB.getCount());
            while (cursorB.moveToNext()) {
                arrayList.add(androidx.work.b.h(cursorB.isNull(0) ? null : cursorB.getBlob(0)));
            }
            return arrayList;
        } finally {
            cursorB.close();
            uVarP.D();
        }
    }

    @Override // L2.v
    public int v(String str) {
        this.f5532a.d();
        p357x2.k kVarB = this.f5540i.b();
        if (str == null) {
            kVarB.Z0(1);
        } else {
            kVarB.F(1, str);
        }
        this.f5532a.e();
        try {
            int iO = kVarB.O();
            this.f5532a.B();
            return iO;
        } finally {
            this.f5532a.i();
            this.f5540i.h(kVarB);
        }
    }

    @Override // L2.v
    public List<u> w(int i10) throws Throwable {
        p297t2.u uVar;
        p297t2.u uVarP = p297t2.u.p("SELECT * FROM workspec WHERE state=0 ORDER BY last_enqueue_time LIMIT ?", 1);
        uVarP.n0(1, i10);
        this.f5532a.d();
        Cursor cursorB = p327v2.b.b(this.f5532a, uVarP, false, null);
        try {
            int iD = p327v2.a.d(cursorB, "id");
            int iD2 = p327v2.a.d(cursorB, "state");
            int iD3 = p327v2.a.d(cursorB, "worker_class_name");
            int iD4 = p327v2.a.d(cursorB, "input_merger_class_name");
            int iD5 = p327v2.a.d(cursorB, "input");
            int iD6 = p327v2.a.d(cursorB, "output");
            int iD7 = p327v2.a.d(cursorB, "initial_delay");
            int iD8 = p327v2.a.d(cursorB, "interval_duration");
            int iD9 = p327v2.a.d(cursorB, "flex_duration");
            int iD10 = p327v2.a.d(cursorB, "run_attempt_count");
            int iD11 = p327v2.a.d(cursorB, "backoff_policy");
            int iD12 = p327v2.a.d(cursorB, "backoff_delay_duration");
            int iD13 = p327v2.a.d(cursorB, "last_enqueue_time");
            int iD14 = p327v2.a.d(cursorB, "minimum_retention_duration");
            uVar = uVarP;
            try {
                int iD15 = p327v2.a.d(cursorB, "schedule_requested_at");
                int iD16 = p327v2.a.d(cursorB, "run_in_foreground");
                int iD17 = p327v2.a.d(cursorB, "out_of_quota_policy");
                int iD18 = p327v2.a.d(cursorB, "period_count");
                int iD19 = p327v2.a.d(cursorB, "generation");
                int iD20 = p327v2.a.d(cursorB, "required_network_type");
                int iD21 = p327v2.a.d(cursorB, "requires_charging");
                int iD22 = p327v2.a.d(cursorB, "requires_device_idle");
                int iD23 = p327v2.a.d(cursorB, "requires_battery_not_low");
                int iD24 = p327v2.a.d(cursorB, "requires_storage_not_low");
                int iD25 = p327v2.a.d(cursorB, "trigger_content_update_delay");
                int iD26 = p327v2.a.d(cursorB, "trigger_max_content_delay");
                int iD27 = p327v2.a.d(cursorB, "content_uri_triggers");
                int i11 = iD14;
                ArrayList arrayList = new ArrayList(cursorB.getCount());
                while (cursorB.moveToNext()) {
                    String string = cursorB.isNull(iD) ? null : cursorB.getString(iD);
                    G2.s.a aVarF = B.f(cursorB.getInt(iD2));
                    String string2 = cursorB.isNull(iD3) ? null : cursorB.getString(iD3);
                    String string3 = cursorB.isNull(iD4) ? null : cursorB.getString(iD4);
                    androidx.work.b bVarH = androidx.work.b.h(cursorB.isNull(iD5) ? null : cursorB.getBlob(iD5));
                    androidx.work.b bVarH2 = androidx.work.b.h(cursorB.isNull(iD6) ? null : cursorB.getBlob(iD6));
                    long j10 = cursorB.getLong(iD7);
                    long j11 = cursorB.getLong(iD8);
                    long j12 = cursorB.getLong(iD9);
                    int i12 = cursorB.getInt(iD10);
                    G2.a aVarC = B.c(cursorB.getInt(iD11));
                    long j13 = cursorB.getLong(iD12);
                    long j14 = cursorB.getLong(iD13);
                    int i13 = i11;
                    long j15 = cursorB.getLong(i13);
                    int i14 = iD;
                    int i15 = iD15;
                    long j16 = cursorB.getLong(i15);
                    iD15 = i15;
                    iD16 = iD16;
                    boolean z10 = cursorB.getInt(iD16) != 0;
                    G2.m mVarE = B.e(cursorB.getInt(iD17));
                    iD17 = iD17;
                    int i16 = iD18;
                    int i17 = cursorB.getInt(i16);
                    iD18 = i16;
                    int i18 = iD19;
                    int i19 = cursorB.getInt(i18);
                    iD19 = i18;
                    int i20 = iD20;
                    G2.j jVarD = B.d(cursorB.getInt(i20));
                    iD20 = i20;
                    iD21 = iD21;
                    boolean z11 = cursorB.getInt(iD21) != 0;
                    boolean z12 = cursorB.getInt(iD22) != 0;
                    boolean z13 = cursorB.getInt(iD23) != 0;
                    boolean z14 = cursorB.getInt(iD24) != 0;
                    long j17 = cursorB.getLong(iD25);
                    iD25 = iD25;
                    int i21 = iD26;
                    long j18 = cursorB.getLong(i21);
                    iD26 = i21;
                    int i22 = iD27;
                    iD27 = i22;
                    arrayList.add(new u(string, aVarF, string2, string3, bVarH, bVarH2, j10, j11, j12, new G2.b(jVarD, z11, z12, z13, z14, j17, j18, B.b(cursorB.isNull(i22) ? null : cursorB.getBlob(i22))), i12, aVarC, j13, j14, j15, j16, z10, mVarE, i17, i19));
                    iD = i14;
                    i11 = i13;
                }
                cursorB.close();
                uVar.D();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                cursorB.close();
                uVar.D();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            uVar = uVarP;
        }
    }

    @Override // L2.v
    public int x() {
        this.f5532a.d();
        p357x2.k kVarB = this.f5543l.b();
        this.f5532a.e();
        try {
            int iO = kVarB.O();
            this.f5532a.B();
            return iO;
        } finally {
            this.f5532a.i();
            this.f5543l.h(kVarB);
        }
    }
}
