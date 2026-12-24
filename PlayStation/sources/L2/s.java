package L2;

import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: WorkProgressDao_Impl.java */
/* JADX INFO: loaded from: classes.dex */
public final class s implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p297t2.r f5493a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p297t2.i<q> f5494b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p297t2.x f5495c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p297t2.x f5496d;

    /* JADX INFO: compiled from: WorkProgressDao_Impl.java */
    class a extends p297t2.i<q> {
        a(p297t2.r rVar) {
            super(rVar);
        }

        @Override // p297t2.x
        public String e() {
            return "INSERT OR REPLACE INTO `WorkProgress` (`work_spec_id`,`progress`) VALUES (?,?)";
        }

        @Override // p297t2.i
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public void i(p357x2.k kVar, q qVar) throws Throwable {
            if (qVar.getWorkSpecId() == null) {
                kVar.Z0(1);
            } else {
                kVar.F(1, qVar.getWorkSpecId());
            }
            byte[] bArrO = androidx.work.b.o(qVar.getProgress());
            if (bArrO == null) {
                kVar.Z0(2);
            } else {
                kVar.y0(2, bArrO);
            }
        }
    }

    /* JADX INFO: compiled from: WorkProgressDao_Impl.java */
    class b extends p297t2.x {
        b(p297t2.r rVar) {
            super(rVar);
        }

        @Override // p297t2.x
        public String e() {
            return "DELETE from WorkProgress where work_spec_id=?";
        }
    }

    /* JADX INFO: compiled from: WorkProgressDao_Impl.java */
    class c extends p297t2.x {
        c(p297t2.r rVar) {
            super(rVar);
        }

        @Override // p297t2.x
        public String e() {
            return "DELETE FROM WorkProgress";
        }
    }

    public s(p297t2.r rVar) {
        this.f5493a = rVar;
        this.f5494b = new a(rVar);
        this.f5495c = new b(rVar);
        this.f5496d = new c(rVar);
    }

    public static List<Class<?>> c() {
        return Collections.emptyList();
    }

    @Override // L2.r
    public void a(String str) {
        this.f5493a.d();
        p357x2.k kVarB = this.f5495c.b();
        if (str == null) {
            kVarB.Z0(1);
        } else {
            kVarB.F(1, str);
        }
        this.f5493a.e();
        try {
            kVarB.O();
            this.f5493a.B();
        } finally {
            this.f5493a.i();
            this.f5495c.h(kVarB);
        }
    }

    @Override // L2.r
    public void b() {
        this.f5493a.d();
        p357x2.k kVarB = this.f5496d.b();
        this.f5493a.e();
        try {
            kVarB.O();
            this.f5493a.B();
        } finally {
            this.f5493a.i();
            this.f5496d.h(kVarB);
        }
    }
}
