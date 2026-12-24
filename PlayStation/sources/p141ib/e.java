package p141ib;

import android.content.Context;
import java.util.List;
import p079eb.o;
import p079eb.p;

/* JADX INFO: compiled from: DelegateCreator.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f37080c = "e";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final o f37081a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c f37082b;

    public e(o oVar, c cVar) {
        this.f37081a = oVar;
        this.f37082b = cVar;
    }

    public a a(Context context, List<e> list, int i10, i iVar) {
        a aVarD = d(context, list, i10, iVar);
        Ob.o.o(f37080c, "SSO delegate created. type=%s", g());
        return aVarD;
    }

    public abstract boolean b();

    public boolean c(Context context) {
        c cVarE = e();
        boolean zH = cVarE == null ? true : cVarE.b() ? h(context) : false;
        if (zH) {
            Ob.o.o(f37080c, "Delegate is available. type=%s", g());
        } else {
            Ob.o.o(f37080c, "Delegate is not available. type=%s", g());
        }
        return zH;
    }

    protected abstract a d(Context context, List<e> list, int i10, i iVar);

    public c e() {
        return this.f37082b;
    }

    public String[] f(Context context) {
        return j(context);
    }

    public String g() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f37081a.d());
        if (b()) {
            sb2.append('.');
            sb2.append(this.f37081a.b());
        }
        return sb2.toString();
    }

    protected abstract boolean h(Context context);

    public o i() {
        return this.f37081a;
    }

    protected String[] j(Context context) {
        return null;
    }

    public p k() {
        return this.f37081a.d();
    }
}
