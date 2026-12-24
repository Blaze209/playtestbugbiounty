package androidx.appcompat.app;

import android.content.Context;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.ViewGroup;
import androidx.core.view.C1418y;
import androidx.p018lifecycle.View;
import p002a.M;

/* JADX INFO: compiled from: AppCompatDialog.java */
/* JADX INFO: loaded from: classes.dex */
public class p extends p002a.r implements d {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private f f13891w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final C1418y.a f13892x;

    public p(Context context, int i10) {
        super(context, f(context, i10));
        this.f13892x = new C1418y.a() { // from class: androidx.appcompat.app.o
            @Override // androidx.core.view.C1418y.a
            public final boolean s(KeyEvent keyEvent) {
                return this.f13890q.i(keyEvent);
            }
        };
        f fVarE = e();
        fVarE.P(f(context, i10));
        fVarE.z(null);
    }

    private static int f(Context context, int i10) {
        if (i10 != 0) {
            return i10;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(p067e.a.f31232A, typedValue, true);
        return typedValue.resourceId;
    }

    private void g() {
        View.a(getWindow().getDecorView(), this);
        p342w2.g.a(getWindow().getDecorView(), this);
        M.a(getWindow().getDecorView(), this);
    }

    @Override // p002a.r, android.app.Dialog
    public void addContentView(android.view.View view, ViewGroup.LayoutParams layoutParams) {
        e().e(view, layoutParams);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        e().A();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return C1418y.e(this.f13892x, getWindow().getDecorView(), this, keyEvent);
    }

    public f e() {
        if (this.f13891w == null) {
            this.f13891w = f.k(this, this);
        }
        return this.f13891w;
    }

    @Override // android.app.Dialog
    public <T extends android.view.View> T findViewById(int i10) {
        return (T) e().l(i10);
    }

    boolean i(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.app.Dialog
    public void invalidateOptionsMenu() {
        e().v();
    }

    public boolean k(int i10) {
        return e().I(i10);
    }

    @Override // p002a.r, android.app.Dialog
    protected void onCreate(Bundle bundle) {
        e().u();
        super.onCreate(bundle);
        e().z(bundle);
    }

    @Override // p002a.r, android.app.Dialog
    protected void onStop() {
        super.onStop();
        e().F();
    }

    @Override // androidx.appcompat.app.d
    public androidx.appcompat.view.b q(androidx.appcompat.view.b.a aVar) {
        return null;
    }

    @Override // p002a.r, android.app.Dialog
    public void setContentView(int i10) {
        g();
        e().J(i10);
    }

    @Override // android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        e().Q(charSequence);
    }

    @Override // p002a.r, android.app.Dialog
    public void setContentView(android.view.View view) {
        g();
        e().K(view);
    }

    @Override // android.app.Dialog
    public void setTitle(int i10) {
        super.setTitle(i10);
        e().Q(getContext().getString(i10));
    }

    @Override // p002a.r, android.app.Dialog
    public void setContentView(android.view.View view, ViewGroup.LayoutParams layoutParams) {
        g();
        e().L(view, layoutParams);
    }

    @Override // androidx.appcompat.app.d
    public void h(androidx.appcompat.view.b bVar) {
    }

    @Override // androidx.appcompat.app.d
    public void j(androidx.appcompat.view.b bVar) {
    }
}
