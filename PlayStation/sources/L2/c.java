package L2;

import android.database.Cursor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: DependencyDao_Impl.java */
/* JADX INFO: loaded from: classes.dex */
public final class c implements InterfaceC0846b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p297t2.r f5466a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p297t2.i<C0845a> f5467b;

    /* JADX INFO: compiled from: DependencyDao_Impl.java */
    class a extends p297t2.i<C0845a> {
        a(p297t2.r rVar) {
            super(rVar);
        }

        @Override // p297t2.x
        public String e() {
            return "INSERT OR IGNORE INTO `Dependency` (`work_spec_id`,`prerequisite_id`) VALUES (?,?)";
        }

        @Override // p297t2.i
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public void i(p357x2.k kVar, C0845a c0845a) {
            if (c0845a.getWorkSpecId() == null) {
                kVar.Z0(1);
            } else {
                kVar.F(1, c0845a.getWorkSpecId());
            }
            if (c0845a.getPrerequisiteId() == null) {
                kVar.Z0(2);
            } else {
                kVar.F(2, c0845a.getPrerequisiteId());
            }
        }
    }

    public c(p297t2.r rVar) {
        this.f5466a = rVar;
        this.f5467b = new a(rVar);
    }

    public static List<Class<?>> e() {
        return Collections.emptyList();
    }

    @Override // L2.InterfaceC0846b
    public List<String> a(String str) {
        p297t2.u uVarP = p297t2.u.p("SELECT work_spec_id FROM dependency WHERE prerequisite_id=?", 1);
        if (str == null) {
            uVarP.Z0(1);
        } else {
            uVarP.F(1, str);
        }
        this.f5466a.d();
        Cursor cursorB = p327v2.b.b(this.f5466a, uVarP, false, null);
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

    @Override // L2.InterfaceC0846b
    public boolean b(String str) {
        p297t2.u uVarP = p297t2.u.p("SELECT COUNT(*)=0 FROM dependency WHERE work_spec_id=? AND prerequisite_id IN (SELECT id FROM workspec WHERE state!=2)", 1);
        if (str == null) {
            uVarP.Z0(1);
        } else {
            uVarP.F(1, str);
        }
        this.f5466a.d();
        boolean z10 = false;
        Cursor cursorB = p327v2.b.b(this.f5466a, uVarP, false, null);
        try {
            if (cursorB.moveToFirst()) {
                z10 = cursorB.getInt(0) != 0;
            }
            return z10;
        } finally {
            cursorB.close();
            uVarP.D();
        }
    }

    @Override // L2.InterfaceC0846b
    public void c(C0845a c0845a) {
        this.f5466a.d();
        this.f5466a.e();
        try {
            this.f5467b.j(c0845a);
            this.f5466a.B();
        } finally {
            this.f5466a.i();
        }
    }

    @Override // L2.InterfaceC0846b
    public boolean d(String str) {
        p297t2.u uVarP = p297t2.u.p("SELECT COUNT(*)>0 FROM dependency WHERE prerequisite_id=?", 1);
        if (str == null) {
            uVarP.Z0(1);
        } else {
            uVarP.F(1, str);
        }
        this.f5466a.d();
        boolean z10 = false;
        Cursor cursorB = p327v2.b.b(this.f5466a, uVarP, false, null);
        try {
            if (cursorB.moveToFirst()) {
                z10 = cursorB.getInt(0) != 0;
            }
            return z10;
        } finally {
            cursorB.close();
            uVarP.D();
        }
    }
}
