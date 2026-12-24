package Nb;

import Ob.o;
import android.accounts.OperationCanceledException;
import android.content.Context;
import android.os.Bundle;

/* JADX INFO: compiled from: AaContextBase.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f6310f = b.class.getCanonicalName() + "@Zwb";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f6311g = b.class.getCanonicalName() + "@Mqp";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f6312h = b.class.getCanonicalName() + "@ZKS";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f6313i = b.class.getCanonicalName() + "@mvF";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f6314j = b.class.getCanonicalName() + "@3II";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f6315a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f6316b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f6317c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private i f6318d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f6319e;

    /* JADX INFO: compiled from: AaContextBase.java */
    private static class a {
        public static int a(Bundle bundle) {
            if (bundle != null && bundle.containsKey("9qz")) {
                return bundle.getInt("9qz");
            }
            return -1895825153;
        }

        public static Nb.a.EnumC0091a b(Bundle bundle) {
            if (bundle == null) {
                return Nb.a.EnumC0091a.FAILURE;
            }
            if (bundle.getBoolean("booleanResult")) {
                return Nb.a.EnumC0091a.SUCCESS;
            }
            return bundle.getInt("9qz") == -2146500607 ? Nb.a.EnumC0091a.CANCEL : Nb.a.EnumC0091a.FAILURE;
        }

        public static boolean c(Bundle bundle) {
            if (bundle == null) {
                return false;
            }
            return bundle.containsKey("intent");
        }
    }

    public b(Context context, boolean z10, String str) {
        this.f6315a = context;
        this.f6316b = z10;
        this.f6317c = str;
        this.f6318d = null;
        this.f6319e = 0;
        o.o("AA(core)", "caller=%s, dryRun=%b, flowState=%d", str, Boolean.valueOf(z10), Integer.valueOf(this.f6319e));
    }

    private void a(int i10) {
        int i11 = this.f6319e;
        if (i11 == i10) {
            return;
        }
        o.o("AA(core)", "Flow state changed. (%d -> %d)", Integer.valueOf(i11), Integer.valueOf(i10));
        this.f6319e = i10;
    }

    private void b(d dVar, int i10) {
        o.o("AA(core)", "%s", dVar);
        if (!p()) {
            dVar.d(o());
        }
        a(i10);
    }

    private void c(i iVar) {
        o.o("AA(core)", "%s", iVar);
        if (!p()) {
            iVar.d(o());
        }
        this.f6318d = iVar;
        a(1);
    }

    private boolean d() {
        if (!r()) {
            return true;
        }
        o.o("AA(core)", "Flow is already entered. mFlowState=%d", Integer.valueOf(this.f6319e));
        return false;
    }

    private boolean e() {
        if (!r()) {
            o.o("AA(core)", "Flow is not entered. mFlowState=%d", Integer.valueOf(this.f6319e));
            return false;
        }
        int i10 = this.f6319e;
        if (i10 < 3) {
            return true;
        }
        o.o("AA(core)", "Flow is already finished. mFlowState=%d", Integer.valueOf(i10));
        return false;
    }

    private boolean f() {
        if (!r()) {
            o.o("AA(core)", "Flow is not entered. mFlowState=%d", Integer.valueOf(this.f6319e));
            return false;
        }
        int i10 = this.f6319e;
        if (i10 < 2) {
            return true;
        }
        o.o("AA(core)", "Flow is already started. mFlowState=%d", Integer.valueOf(i10));
        return false;
    }

    public Bundle g(Throwable th) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("booleanResult", false);
        if (th instanceof OperationCanceledException) {
            bundle.putInt("9qz", -2146500607);
        } else {
            bundle.putInt("9qz", -1895825153);
        }
        return bundle;
    }

    public void h() {
        if (d()) {
            c(new i(this.f6315a, "signin", "at_by_ac", null, this.f6317c));
        }
    }

    public void i() {
        if (d()) {
            c(new i(this.f6315a, "signin", "at_by_rt", null, this.f6317c));
        }
    }

    public void j() {
        if (d()) {
            c(new i(this.f6315a, "signin", "at_by_sc", null, this.f6317c));
        }
    }

    public void k() {
        if (d()) {
            c(new i(this.f6315a, "signin", "at_by_sc_dars", null, this.f6317c));
        }
    }

    public void l() {
        if (d()) {
            c(new i(this.f6315a, "signin", "ac_by_sc", null, this.f6317c));
        }
    }

    public void m() {
        if (d()) {
            c(new i(this.f6315a, "signin", "authorize", null, this.f6317c));
        }
    }

    public void n() {
        if (d()) {
            c(new i(this.f6315a, "signout", "signout", null, this.f6317c));
        }
    }

    protected abstract c o();

    public boolean p() {
        return this.f6316b;
    }

    public boolean q() {
        return this.f6319e == 2;
    }

    public boolean r() {
        return this.f6319e > 0 && this.f6318d != null;
    }

    public void s(Bundle bundle) {
        if (!r()) {
            o.o("AA(core)", "Flow is not entered. mFlowState=%d", Integer.valueOf(this.f6319e));
            return;
        }
        if (q()) {
            u(bundle);
        }
        o.o("AA(core)", "%s", this.f6318d);
        this.f6318d = null;
        a(0);
    }

    public void t(Bundle bundle) {
        Bundle bundle2 = new Bundle();
        bundle2.putString(f6312h, this.f6317c);
        bundle2.putBoolean(f6311g, this.f6316b);
        if (this.f6318d != null) {
            Bundle bundle3 = new Bundle();
            this.f6318d.c(bundle3);
            bundle2.putBundle(f6313i, bundle3);
        }
        bundle2.putInt(f6314j, this.f6319e);
        bundle.putBundle(f6310f, bundle2);
    }

    public void u(Bundle bundle) {
        if (e()) {
            Nb.a.EnumC0091a enumC0091aB = a.b(bundle);
            if (Nb.a.EnumC0091a.FAILURE.equals(enumC0091aB)) {
                if (a.c(bundle)) {
                    o.o("AA(core)", "Since resultData contains an Intent, it does not send the error action.", new Object[0]);
                } else {
                    int iA = a.a(bundle);
                    if (iA != 0) {
                        b(new g(this.f6315a, this.f6318d, iA), this.f6319e);
                    }
                }
            }
            b(new f(this.f6315a, this.f6318d, enumC0091aB), 3);
        }
    }

    public void v() {
        if (f()) {
            b(new h(this.f6315a, this.f6318d), 2);
        }
    }

    public b(Context context, Bundle bundle) {
        this.f6315a = context;
        Bundle bundle2 = bundle.getBundle(f6310f);
        if (bundle2 == null) {
            this.f6317c = null;
            this.f6316b = false;
            this.f6318d = null;
            this.f6319e = 0;
        } else {
            this.f6317c = bundle2.getString(f6312h);
            this.f6316b = bundle2.getBoolean(f6311g);
            Bundle bundle3 = bundle2.getBundle(f6313i);
            if (bundle3 == null) {
                this.f6318d = null;
            } else {
                this.f6318d = new i(bundle3);
            }
            this.f6319e = bundle2.getInt(f6314j);
        }
        o.o("AA(core)", "caller=%s, dryRun=%b, flowState=%d", this.f6317c, Boolean.valueOf(this.f6316b), Integer.valueOf(this.f6319e));
    }
}
