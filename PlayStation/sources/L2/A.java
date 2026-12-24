package L2;

import android.database.Cursor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: WorkTagDao_Impl.java */
/* JADX INFO: loaded from: classes.dex */
public final class A implements z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p297t2.r f5454a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p297t2.i<y> f5455b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p297t2.x f5456c;

    /* JADX INFO: compiled from: WorkTagDao_Impl.java */
    class a extends p297t2.i<y> {
        a(p297t2.r rVar) {
            super(rVar);
        }

        @Override // p297t2.x
        public String e() {
            return "INSERT OR IGNORE INTO `WorkTag` (`tag`,`work_spec_id`) VALUES (?,?)";
        }

        @Override // p297t2.i
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public void i(p357x2.k kVar, y yVar) {
            if (yVar.getTag() == null) {
                kVar.Z0(1);
            } else {
                kVar.F(1, yVar.getTag());
            }
            if (yVar.getWorkSpecId() == null) {
                kVar.Z0(2);
            } else {
                kVar.F(2, yVar.getWorkSpecId());
            }
        }
    }

    /* JADX INFO: compiled from: WorkTagDao_Impl.java */
    class b extends p297t2.x {
        b(p297t2.r rVar) {
            super(rVar);
        }

        @Override // p297t2.x
        public String e() {
            return "DELETE FROM worktag WHERE work_spec_id=?";
        }
    }

    public A(p297t2.r rVar) {
        this.f5454a = rVar;
        this.f5455b = new a(rVar);
        this.f5456c = new b(rVar);
    }

    public static List<Class<?>> e() {
        return Collections.emptyList();
    }

    @Override // L2.z
    public void a(y yVar) {
        this.f5454a.d();
        this.f5454a.e();
        try {
            this.f5455b.j(yVar);
            this.f5454a.B();
        } finally {
            this.f5454a.i();
        }
    }

    @Override // L2.z
    public List<String> b(String str) {
        p297t2.u uVarP = p297t2.u.p("SELECT DISTINCT tag FROM worktag WHERE work_spec_id=?", 1);
        if (str == null) {
            uVarP.Z0(1);
        } else {
            uVarP.F(1, str);
        }
        this.f5454a.d();
        Cursor cursorB = p327v2.b.b(this.f5454a, uVarP, false, null);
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

    @Override // L2.z
    public void c(String str, Set<String> set) {
        z.a.a(this, str, set);
    }

    @Override // L2.z
    public void d(String str) {
        this.f5454a.d();
        p357x2.k kVarB = this.f5456c.b();
        if (str == null) {
            kVarB.Z0(1);
        } else {
            kVarB.F(1, str);
        }
        this.f5454a.e();
        try {
            kVarB.O();
            this.f5454a.B();
        } finally {
            this.f5454a.i();
            this.f5456c.h(kVarB);
        }
    }
}
