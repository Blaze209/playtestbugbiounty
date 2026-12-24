package p313u3;

import android.content.Context;
import android.view.View;
import com.facebook.react.views.view.g;

/* JADX INFO: compiled from: A11yIndexView.java */
/* JADX INFO: loaded from: classes.dex */
public class a extends g {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Integer f46923q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private String f46924u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private View f46925v;

    public a(Context context) {
        super(context);
    }

    private void j(boolean z10) {
        if (this.f46925v != null && this.f46924u != null && this.f46923q != null && !z10) {
            p328v3.a.b().a(this.f46925v, this.f46924u, this.f46923q.intValue());
        }
        if (!z10 || this.f46924u == null || this.f46923q == null) {
            return;
        }
        p328v3.a.b().d(this.f46924u, this.f46923q.intValue());
    }

    public void f(View view) {
        if (this.f46925v == null) {
            this.f46925v = view;
            j(false);
        }
    }

    public void h(View view) {
        if (view == this.f46925v) {
            this.f46925v = null;
            j(true);
        }
    }

    public void setIndex(int i10) {
        if (this.f46923q == null) {
            this.f46923q = Integer.valueOf(i10);
            return;
        }
        this.f46923q = Integer.valueOf(i10);
        if (this.f46925v == null || this.f46924u == null) {
            return;
        }
        p328v3.a.b().c(this.f46925v, this.f46924u, i10);
    }

    public void setOrderKey(String str) {
        this.f46924u = str;
    }
}
