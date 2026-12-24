package je;

import android.database.Cursor;
import java.util.ArrayList;
import java.util.List;
import p297t2.x;

/* JADX INFO: loaded from: classes3.dex */
public final class u implements t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p297t2.r f37762a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p297t2.i<v> f37763b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p297t2.h<v> f37764c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final x f37765d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final x f37766e;

    public class a extends p297t2.i<v> {
        public a(u uVar, p297t2.r rVar) {
            super(rVar);
        }

        @Override // p297t2.x
        public String e() {
            return "INSERT OR REPLACE INTO `work_data` (`id`,`notification`,`trigger`,`with_alarm_manager`) VALUES (?,?,?,?)";
        }

        @Override // p297t2.i
        public void i(p357x2.k kVar, v vVar) {
            v vVar2 = vVar;
            String str = vVar2.f37767a;
            if (str == null) {
                kVar.Z0(1);
            } else {
                kVar.F(1, str);
            }
            byte[] bArr = vVar2.f37768b;
            if (bArr == null) {
                kVar.Z0(2);
            } else {
                kVar.y0(2, bArr);
            }
            byte[] bArr2 = vVar2.f37769c;
            if (bArr2 == null) {
                kVar.Z0(3);
            } else {
                kVar.y0(3, bArr2);
            }
            Boolean bool = vVar2.f37770d;
            Integer numValueOf = bool == null ? null : Integer.valueOf(bool.booleanValue() ? 1 : 0);
            if (numValueOf == null) {
                kVar.Z0(4);
            } else {
                kVar.n0(4, numValueOf.intValue());
            }
        }
    }

    public class b extends p297t2.h<v> {
        public b(u uVar, p297t2.r rVar) {
            super(rVar);
        }

        @Override // p297t2.x
        public String e() {
            return "UPDATE OR REPLACE `work_data` SET `id` = ?,`notification` = ?,`trigger` = ?,`with_alarm_manager` = ? WHERE `id` = ?";
        }

        @Override // p297t2.h
        public void i(p357x2.k kVar, v vVar) {
            v vVar2 = vVar;
            String str = vVar2.f37767a;
            if (str == null) {
                kVar.Z0(1);
            } else {
                kVar.F(1, str);
            }
            byte[] bArr = vVar2.f37768b;
            if (bArr == null) {
                kVar.Z0(2);
            } else {
                kVar.y0(2, bArr);
            }
            byte[] bArr2 = vVar2.f37769c;
            if (bArr2 == null) {
                kVar.Z0(3);
            } else {
                kVar.y0(3, bArr2);
            }
            Boolean bool = vVar2.f37770d;
            Integer numValueOf = bool == null ? null : Integer.valueOf(bool.booleanValue() ? 1 : 0);
            if (numValueOf == null) {
                kVar.Z0(4);
            } else {
                kVar.n0(4, numValueOf.intValue());
            }
            String str2 = vVar2.f37767a;
            if (str2 == null) {
                kVar.Z0(5);
            } else {
                kVar.F(5, str2);
            }
        }
    }

    public class c extends x {
        public c(u uVar, p297t2.r rVar) {
            super(rVar);
        }

        @Override // p297t2.x
        public String e() {
            return "DELETE FROM work_data";
        }
    }

    public class d extends x {
        public d(u uVar, p297t2.r rVar) {
            super(rVar);
        }

        @Override // p297t2.x
        public String e() {
            return "DELETE FROM work_data WHERE id = ?";
        }
    }

    public u(p297t2.r rVar) {
        this.f37762a = rVar;
        this.f37763b = new a(this, rVar);
        this.f37764c = new b(this, rVar);
        this.f37765d = new c(this, rVar);
        this.f37766e = new d(this, rVar);
    }

    @Override // je.t
    public List<v> a() {
        Boolean boolValueOf;
        p297t2.u uVarP = p297t2.u.p("SELECT * FROM work_data", 0);
        this.f37762a.d();
        Cursor cursorB = p327v2.b.b(this.f37762a, uVarP, false, null);
        try {
            int iD = p327v2.a.d(cursorB, "id");
            int iD2 = p327v2.a.d(cursorB, "notification");
            int iD3 = p327v2.a.d(cursorB, "trigger");
            int iD4 = p327v2.a.d(cursorB, "with_alarm_manager");
            ArrayList arrayList = new ArrayList(cursorB.getCount());
            while (cursorB.moveToNext()) {
                String string = cursorB.isNull(iD) ? null : cursorB.getString(iD);
                byte[] blob = cursorB.isNull(iD2) ? null : cursorB.getBlob(iD2);
                byte[] blob2 = cursorB.isNull(iD3) ? null : cursorB.getBlob(iD3);
                Integer numValueOf = cursorB.isNull(iD4) ? null : Integer.valueOf(cursorB.getInt(iD4));
                if (numValueOf == null) {
                    boolValueOf = null;
                } else {
                    boolValueOf = Boolean.valueOf(numValueOf.intValue() != 0);
                }
                arrayList.add(new v(string, blob, blob2, boolValueOf));
            }
            return arrayList;
        } finally {
            cursorB.close();
            uVarP.D();
        }
    }

    @Override // je.t
    public void b() {
        this.f37762a.d();
        p357x2.k kVarB = this.f37765d.b();
        this.f37762a.e();
        try {
            kVarB.O();
            this.f37762a.B();
        } finally {
            this.f37762a.i();
            this.f37765d.h(kVarB);
        }
    }

    @Override // je.t
    public void c(String str) {
        this.f37762a.d();
        p357x2.k kVarB = this.f37766e.b();
        if (str == null) {
            kVarB.Z0(1);
        } else {
            kVarB.F(1, str);
        }
        this.f37762a.e();
        try {
            kVarB.O();
            this.f37762a.B();
        } finally {
            this.f37762a.i();
            this.f37766e.h(kVarB);
        }
    }

    @Override // je.t
    public void d(List<String> list) {
        this.f37762a.d();
        StringBuilder sbB = p327v2.d.b();
        sbB.append("DELETE FROM work_data WHERE id in (");
        p327v2.d.a(sbB, list.size());
        sbB.append(")");
        p357x2.k kVarF = this.f37762a.f(sbB.toString());
        int i10 = 1;
        for (String str : list) {
            if (str == null) {
                kVarF.Z0(i10);
            } else {
                kVarF.F(i10, str);
            }
            i10++;
        }
        this.f37762a.e();
        try {
            kVarF.O();
            this.f37762a.B();
        } finally {
            this.f37762a.i();
        }
    }

    @Override // je.t
    public void e(v vVar) {
        this.f37762a.d();
        this.f37762a.e();
        try {
            this.f37764c.j(vVar);
            this.f37762a.B();
        } finally {
            this.f37762a.i();
        }
    }

    @Override // je.t
    public v f(String str) {
        boolean z10 = true;
        p297t2.u uVarP = p297t2.u.p("SELECT * from work_data WHERE id = ?", 1);
        if (str == null) {
            uVarP.Z0(1);
        } else {
            uVarP.F(1, str);
        }
        this.f37762a.d();
        v vVar = null;
        Boolean boolValueOf = null;
        Cursor cursorB = p327v2.b.b(this.f37762a, uVarP, false, null);
        try {
            int iD = p327v2.a.d(cursorB, "id");
            int iD2 = p327v2.a.d(cursorB, "notification");
            int iD3 = p327v2.a.d(cursorB, "trigger");
            int iD4 = p327v2.a.d(cursorB, "with_alarm_manager");
            if (cursorB.moveToFirst()) {
                String string = cursorB.isNull(iD) ? null : cursorB.getString(iD);
                byte[] blob = cursorB.isNull(iD2) ? null : cursorB.getBlob(iD2);
                byte[] blob2 = cursorB.isNull(iD3) ? null : cursorB.getBlob(iD3);
                Integer numValueOf = cursorB.isNull(iD4) ? null : Integer.valueOf(cursorB.getInt(iD4));
                if (numValueOf != null) {
                    if (numValueOf.intValue() == 0) {
                        z10 = false;
                    }
                    boolValueOf = Boolean.valueOf(z10);
                }
                vVar = new v(string, blob, blob2, boolValueOf);
            }
            return vVar;
        } finally {
            cursorB.close();
            uVarP.D();
        }
    }

    @Override // je.t
    public void g(v vVar) {
        this.f37762a.d();
        this.f37762a.e();
        try {
            this.f37763b.j(vVar);
            this.f37762a.B();
        } finally {
            this.f37762a.i();
        }
    }

    @Override // je.t
    public List<v> h(Boolean bool) {
        Boolean boolValueOf;
        p297t2.u uVarP = p297t2.u.p("SELECT * FROM work_data WHERE with_alarm_manager = ?", 1);
        Integer numValueOf = bool == null ? null : Integer.valueOf(bool.booleanValue() ? 1 : 0);
        if (numValueOf == null) {
            uVarP.Z0(1);
        } else {
            uVarP.n0(1, numValueOf.intValue());
        }
        this.f37762a.d();
        Cursor cursorB = p327v2.b.b(this.f37762a, uVarP, false, null);
        try {
            int iD = p327v2.a.d(cursorB, "id");
            int iD2 = p327v2.a.d(cursorB, "notification");
            int iD3 = p327v2.a.d(cursorB, "trigger");
            int iD4 = p327v2.a.d(cursorB, "with_alarm_manager");
            ArrayList arrayList = new ArrayList(cursorB.getCount());
            while (cursorB.moveToNext()) {
                String string = cursorB.isNull(iD) ? null : cursorB.getString(iD);
                byte[] blob = cursorB.isNull(iD2) ? null : cursorB.getBlob(iD2);
                byte[] blob2 = cursorB.isNull(iD3) ? null : cursorB.getBlob(iD3);
                Integer numValueOf2 = cursorB.isNull(iD4) ? null : Integer.valueOf(cursorB.getInt(iD4));
                if (numValueOf2 == null) {
                    boolValueOf = null;
                } else {
                    boolValueOf = Boolean.valueOf(numValueOf2.intValue() != 0);
                }
                arrayList.add(new v(string, blob, blob2, boolValueOf));
            }
            return arrayList;
        } finally {
            cursorB.close();
            uVarP.D();
        }
    }
}
