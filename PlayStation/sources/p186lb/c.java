package p186lb;

import android.content.Context;
import java.util.List;
import p079eb.i;
import p079eb.n;
import p079eb.o;
import p079eb.p;
import p141ib.a;
import p141ib.e;
import p291sb.h;

/* JADX INFO: compiled from: SsoServiceDelegateCreator.java */
/* JADX INFO: loaded from: classes2.dex */
public final class c extends e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f39221e = "c";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final /* synthetic */ boolean f39222f = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private h.a f39223d;

    public c(Context context, o oVar) {
        super(oVar, null);
        this.f39223d = null;
        if (oVar.d() != p.SSO_SERVICE) {
            throw new IllegalArgumentException("SSO Type is invalid in SSO Spec.");
        }
    }

    private boolean l(Context context) throws i, p079eb.e {
        try {
            h.a aVarB = h.b(context);
            this.f39223d = aVarB;
            if (aVarB == null) {
                return false;
            }
            if (!n.INSTALLED_AVAILABLE.equals(aVarB.f46237e)) {
                Ob.o.o(f39221e, "SSO service APK not installed. (status=%s)", this.f39223d.f46237e);
                return false;
            }
            int iB = i().b();
            if (iB == 0) {
                return true;
            }
            if ((iB <= 5 || this.f39223d.f46233a < 5) && iB > this.f39223d.f46233a) {
                Ob.o.o(f39221e, "Capability version is low. (required=%d, actual=%d)", Integer.valueOf(iB), Integer.valueOf(this.f39223d.f46233a));
                throw new p079eb.e(this.f39223d.f46235c, p.SSO_SERVICE);
            }
            if (this.f39223d.f46233a < 5 || 1 > iB || iB >= 5) {
                return true;
            }
            Ob.o.o(f39221e, "No longer compatible with previous version. (required=%d)", Integer.valueOf(iB));
            throw new p079eb.e(this.f39223d.f46235c, p.SSO_SERVICE);
        } catch (i e10) {
            Ob.o.r(f39221e, "Malformed SSO Service APK has been detected.", e10);
            throw e10;
        }
    }

    @Override // p141ib.e
    public boolean b() {
        return true;
    }

    @Override // p141ib.e
    protected a d(Context context, List<e> list, int i10, p141ib.i iVar) {
        if (f39222f || this.f39223d != null) {
            return new a(context, list, i10, iVar, this.f39223d);
        }
        throw new AssertionError();
    }

    @Override // p141ib.e
    protected boolean h(Context context) {
        return l(context);
    }
}
