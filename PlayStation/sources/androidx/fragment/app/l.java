package androidx.fragment.app;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MenuItem;
import android.view.View;

/* JADX INFO: compiled from: FragmentController.java */
/* JADX INFO: loaded from: classes.dex */
public class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n<?> f16956a;

    private l(n<?> nVar) {
        this.f16956a = nVar;
    }

    public static l b(n<?> nVar) {
        return new l((n) p340w0.f.h(nVar, "callbacks == null"));
    }

    public void a(i iVar) {
        n<?> nVar = this.f16956a;
        nVar.f16962x.l(nVar, nVar, iVar);
    }

    public void c() {
        this.f16956a.f16962x.w();
    }

    public boolean d(MenuItem menuItem) {
        return this.f16956a.f16962x.z(menuItem);
    }

    public void e() {
        this.f16956a.f16962x.A();
    }

    public void f() {
        this.f16956a.f16962x.C();
    }

    public void g() {
        this.f16956a.f16962x.L();
    }

    public void h() {
        this.f16956a.f16962x.P();
    }

    public void i() {
        this.f16956a.f16962x.Q();
    }

    public void j() {
        this.f16956a.f16962x.S();
    }

    public boolean k() {
        return this.f16956a.f16962x.Z(true);
    }

    public q l() {
        return this.f16956a.f16962x;
    }

    public void m() {
        this.f16956a.f16962x.X0();
    }

    public View n(View view, String str, Context context, AttributeSet attributeSet) {
        return this.f16956a.f16962x.w0().onCreateView(view, str, context, attributeSet);
    }
}
