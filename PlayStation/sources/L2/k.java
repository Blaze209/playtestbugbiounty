package L2;

import android.database.Cursor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: SystemIdInfoDao_Impl.java */
/* JADX INFO: loaded from: classes.dex */
public final class k implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p297t2.r f5477a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p297t2.i<SystemIdInfo> f5478b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p297t2.x f5479c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p297t2.x f5480d;

    /* JADX INFO: compiled from: SystemIdInfoDao_Impl.java */
    class a extends p297t2.i<SystemIdInfo> {
        a(p297t2.r rVar) {
            super(rVar);
        }

        @Override // p297t2.x
        public String e() {
            return "INSERT OR REPLACE INTO `SystemIdInfo` (`work_spec_id`,`generation`,`system_id`) VALUES (?,?,?)";
        }

        @Override // p297t2.i
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public void i(p357x2.k kVar, SystemIdInfo systemIdInfo) {
            String str = systemIdInfo.workSpecId;
            if (str == null) {
                kVar.Z0(1);
            } else {
                kVar.F(1, str);
            }
            kVar.n0(2, systemIdInfo.getGeneration());
            kVar.n0(3, systemIdInfo.systemId);
        }
    }

    /* JADX INFO: compiled from: SystemIdInfoDao_Impl.java */
    class b extends p297t2.x {
        b(p297t2.r rVar) {
            super(rVar);
        }

        @Override // p297t2.x
        public String e() {
            return "DELETE FROM SystemIdInfo where work_spec_id=? AND generation=?";
        }
    }

    /* JADX INFO: compiled from: SystemIdInfoDao_Impl.java */
    class c extends p297t2.x {
        c(p297t2.r rVar) {
            super(rVar);
        }

        @Override // p297t2.x
        public String e() {
            return "DELETE FROM SystemIdInfo where work_spec_id=?";
        }
    }

    public k(p297t2.r rVar) {
        this.f5477a = rVar;
        this.f5478b = new a(rVar);
        this.f5479c = new b(rVar);
        this.f5480d = new c(rVar);
    }

    public static List<Class<?>> h() {
        return Collections.emptyList();
    }

    @Override // L2.j
    public List<String> a() {
        p297t2.u uVarP = p297t2.u.p("SELECT DISTINCT work_spec_id FROM SystemIdInfo", 0);
        this.f5477a.d();
        Cursor cursorB = p327v2.b.b(this.f5477a, uVarP, false, null);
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

    @Override // L2.j
    public SystemIdInfo b(WorkGenerationalId workGenerationalId) {
        return j.a.a(this, workGenerationalId);
    }

    @Override // L2.j
    public void c(SystemIdInfo systemIdInfo) {
        this.f5477a.d();
        this.f5477a.e();
        try {
            this.f5478b.j(systemIdInfo);
            this.f5477a.B();
        } finally {
            this.f5477a.i();
        }
    }

    @Override // L2.j
    public void d(String str, int i10) {
        this.f5477a.d();
        p357x2.k kVarB = this.f5479c.b();
        if (str == null) {
            kVarB.Z0(1);
        } else {
            kVarB.F(1, str);
        }
        kVarB.n0(2, i10);
        this.f5477a.e();
        try {
            kVarB.O();
            this.f5477a.B();
        } finally {
            this.f5477a.i();
            this.f5479c.h(kVarB);
        }
    }

    @Override // L2.j
    public void e(WorkGenerationalId workGenerationalId) {
        j.a.b(this, workGenerationalId);
    }

    @Override // L2.j
    public void f(String str) {
        this.f5477a.d();
        p357x2.k kVarB = this.f5480d.b();
        if (str == null) {
            kVarB.Z0(1);
        } else {
            kVarB.F(1, str);
        }
        this.f5477a.e();
        try {
            kVarB.O();
            this.f5477a.B();
        } finally {
            this.f5477a.i();
            this.f5480d.h(kVarB);
        }
    }

    @Override // L2.j
    public SystemIdInfo g(String str, int i10) {
        p297t2.u uVarP = p297t2.u.p("SELECT * FROM SystemIdInfo WHERE work_spec_id=? AND generation=?", 2);
        if (str == null) {
            uVarP.Z0(1);
        } else {
            uVarP.F(1, str);
        }
        uVarP.n0(2, i10);
        this.f5477a.d();
        SystemIdInfo systemIdInfo = null;
        String string = null;
        Cursor cursorB = p327v2.b.b(this.f5477a, uVarP, false, null);
        try {
            int iD = p327v2.a.d(cursorB, "work_spec_id");
            int iD2 = p327v2.a.d(cursorB, "generation");
            int iD3 = p327v2.a.d(cursorB, "system_id");
            if (cursorB.moveToFirst()) {
                if (!cursorB.isNull(iD)) {
                    string = cursorB.getString(iD);
                }
                systemIdInfo = new SystemIdInfo(string, cursorB.getInt(iD2), cursorB.getInt(iD3));
            }
            return systemIdInfo;
        } finally {
            cursorB.close();
            uVarP.D();
        }
    }
}
