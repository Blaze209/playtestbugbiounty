package androidx.appcompat.view.menu;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.View;
import android.view.WindowManager;
import android.widget.PopupWindow;
import androidx.core.view.C1416x;

/* JADX INFO: compiled from: MenuPopupHelper.java */
/* JADX INFO: loaded from: classes.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f14205a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e f14206b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f14207c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f14208d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f14209e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private View f14210f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f14211g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f14212h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private j.a f14213i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private h f14214j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private PopupWindow.OnDismissListener f14215k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final PopupWindow.OnDismissListener f14216l;

    /* JADX INFO: compiled from: MenuPopupHelper.java */
    class a implements PopupWindow.OnDismissListener {
        a() {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            i.this.e();
        }
    }

    public i(Context context, e eVar, View view, boolean z10, int i10) {
        this(context, eVar, view, z10, i10, 0);
    }

    private h a() {
        Display defaultDisplay = ((WindowManager) this.f14205a.getSystemService("window")).getDefaultDisplay();
        Point point = new Point();
        defaultDisplay.getRealSize(point);
        h bVar = Math.min(point.x, point.y) >= this.f14205a.getResources().getDimensionPixelSize(p067e.d.f31285c) ? new b(this.f14205a, this.f14210f, this.f14208d, this.f14209e, this.f14207c) : new l(this.f14205a, this.f14206b, this.f14210f, this.f14208d, this.f14209e, this.f14207c);
        bVar.n(this.f14206b);
        bVar.w(this.f14216l);
        bVar.r(this.f14210f);
        bVar.h(this.f14213i);
        bVar.t(this.f14212h);
        bVar.u(this.f14211g);
        return bVar;
    }

    private void l(int i10, int i11, boolean z10, boolean z11) {
        h hVarC = c();
        hVarC.x(z11);
        if (z10) {
            if ((C1416x.b(this.f14211g, this.f14210f.getLayoutDirection()) & 7) == 5) {
                i10 -= this.f14210f.getWidth();
            }
            hVarC.v(i10);
            hVarC.y(i11);
            int i12 = (int) ((this.f14205a.getResources().getDisplayMetrics().density * 48.0f) / 2.0f);
            hVarC.s(new Rect(i10 - i12, i11 - i12, i10 + i12, i11 + i12));
        }
        hVarC.b();
    }

    public void b() {
        if (d()) {
            this.f14214j.dismiss();
        }
    }

    public h c() {
        if (this.f14214j == null) {
            this.f14214j = a();
        }
        return this.f14214j;
    }

    public boolean d() {
        h hVar = this.f14214j;
        return hVar != null && hVar.a();
    }

    protected void e() {
        this.f14214j = null;
        PopupWindow.OnDismissListener onDismissListener = this.f14215k;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    public void f(View view) {
        this.f14210f = view;
    }

    public void g(boolean z10) {
        this.f14212h = z10;
        h hVar = this.f14214j;
        if (hVar != null) {
            hVar.t(z10);
        }
    }

    public void h(int i10) {
        this.f14211g = i10;
    }

    public void i(PopupWindow.OnDismissListener onDismissListener) {
        this.f14215k = onDismissListener;
    }

    public void j(j.a aVar) {
        this.f14213i = aVar;
        h hVar = this.f14214j;
        if (hVar != null) {
            hVar.h(aVar);
        }
    }

    public void k() {
        if (!m()) {
            throw new IllegalStateException("MenuPopupHelper cannot be used without an anchor");
        }
    }

    public boolean m() {
        if (d()) {
            return true;
        }
        if (this.f14210f == null) {
            return false;
        }
        l(0, 0, false, false);
        return true;
    }

    public boolean n(int i10, int i11) {
        if (d()) {
            return true;
        }
        if (this.f14210f == null) {
            return false;
        }
        l(i10, i11, true, true);
        return true;
    }

    public i(Context context, e eVar, View view, boolean z10, int i10, int i11) {
        this.f14211g = 8388611;
        this.f14216l = new a();
        this.f14205a = context;
        this.f14206b = eVar;
        this.f14210f = view;
        this.f14207c = z10;
        this.f14208d = i10;
        this.f14209e = i11;
    }
}
