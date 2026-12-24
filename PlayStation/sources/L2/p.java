package L2;

import android.database.Cursor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: WorkNameDao_Impl.java */
/* JADX INFO: loaded from: classes.dex */
public final class p implements o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p297t2.r f5488a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p297t2.i<n> f5489b;

    /* JADX INFO: compiled from: WorkNameDao_Impl.java */
    class a extends p297t2.i<n> {
        a(p297t2.r rVar) {
            super(rVar);
        }

        @Override // p297t2.x
        public String e() {
            return "INSERT OR IGNORE INTO `WorkName` (`name`,`work_spec_id`) VALUES (?,?)";
        }

        @Override // p297t2.i
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public void i(p357x2.k kVar, n nVar) {
            if (nVar.getName() == null) {
                kVar.Z0(1);
            } else {
                kVar.F(1, nVar.getName());
            }
            if (nVar.getWorkSpecId() == null) {
                kVar.Z0(2);
            } else {
                kVar.F(2, nVar.getWorkSpecId());
            }
        }
    }

    public p(p297t2.r rVar) {
        this.f5488a = rVar;
        this.f5489b = new a(rVar);
    }

    public static List<Class<?>> c() {
        return Collections.emptyList();
    }

    @Override // L2.o
    public void a(n nVar) {
        this.f5488a.d();
        this.f5488a.e();
        try {
            this.f5489b.j(nVar);
            this.f5488a.B();
        } finally {
            this.f5488a.i();
        }
    }

    @Override // L2.o
    public List<String> b(String str) {
        p297t2.u uVarP = p297t2.u.p("SELECT name FROM workname WHERE work_spec_id=?", 1);
        if (str == null) {
            uVarP.Z0(1);
        } else {
            uVarP.F(1, str);
        }
        this.f5488a.d();
        Cursor cursorB = p327v2.b.b(this.f5488a, uVarP, false, null);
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
}
