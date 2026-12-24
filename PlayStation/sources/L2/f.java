package L2;

import android.database.Cursor;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: PreferenceDao_Impl.java */
/* JADX INFO: loaded from: classes.dex */
public final class f implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p297t2.r f5471a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p297t2.i<Preference> f5472b;

    /* JADX INFO: compiled from: PreferenceDao_Impl.java */
    class a extends p297t2.i<Preference> {
        a(p297t2.r rVar) {
            super(rVar);
        }

        @Override // p297t2.x
        public String e() {
            return "INSERT OR REPLACE INTO `Preference` (`key`,`long_value`) VALUES (?,?)";
        }

        @Override // p297t2.i
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public void i(p357x2.k kVar, Preference preference) {
            if (preference.getKey() == null) {
                kVar.Z0(1);
            } else {
                kVar.F(1, preference.getKey());
            }
            if (preference.getValue() == null) {
                kVar.Z0(2);
            } else {
                kVar.n0(2, preference.getValue().longValue());
            }
        }
    }

    public f(p297t2.r rVar) {
        this.f5471a = rVar;
        this.f5472b = new a(rVar);
    }

    public static List<Class<?>> c() {
        return Collections.emptyList();
    }

    @Override // L2.e
    public void a(Preference preference) {
        this.f5471a.d();
        this.f5471a.e();
        try {
            this.f5472b.j(preference);
            this.f5471a.B();
        } finally {
            this.f5471a.i();
        }
    }

    @Override // L2.e
    public Long b(String str) {
        p297t2.u uVarP = p297t2.u.p("SELECT long_value FROM Preference where `key`=?", 1);
        if (str == null) {
            uVarP.Z0(1);
        } else {
            uVarP.F(1, str);
        }
        this.f5471a.d();
        Long lValueOf = null;
        Cursor cursorB = p327v2.b.b(this.f5471a, uVarP, false, null);
        try {
            if (cursorB.moveToFirst() && !cursorB.isNull(0)) {
                lValueOf = Long.valueOf(cursorB.getLong(0));
            }
            return lValueOf;
        } finally {
            cursorB.close();
            uVarP.D();
        }
    }
}
