package Ca;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.DisplayCutout;
import android.view.View;
import android.view.WindowManager;

/* JADX INFO: compiled from: ScreenInfo.java */
/* JADX INFO: loaded from: classes2.dex */
public class m {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static m f1398n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f1399a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f1400b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f1401c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f1402d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f1403e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f1404f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f1405g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private WindowManager f1406h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private o f1407i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private n f1408j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private j f1409k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private j f1410l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final g f1411m = new g();

    /* JADX INFO: compiled from: ScreenInfo.java */
    class a implements View.OnLayoutChangeListener {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ Context f1412q;

        a(Context context) {
            this.f1412q = context;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            if (m.this.f1408j != null) {
                m.this.u(this.f1412q);
            }
        }
    }

    private void d(Resources resources) {
        this.f1402d = resources.getConfiguration().smallestScreenWidthDp < 600;
        int identifier = resources.getIdentifier("navigation_bar_height_landscape", "dimen", "android");
        if (identifier > 0) {
            this.f1404f = resources.getDimensionPixelSize(identifier);
        }
        int identifier2 = resources.getIdentifier("navigation_bar_height", "dimen", "android");
        if (identifier2 > 0) {
            this.f1403e = resources.getDimensionPixelSize(identifier2);
        }
    }

    private d e(d dVar, e eVar, d dVar2) {
        d dVar3 = new d();
        int i10 = eVar.f1365a;
        dVar3.f1361a = i10;
        dVar3.f1362b = eVar.f1366b;
        dVar3.f1363c = dVar.f1363c;
        dVar3.f1364d = (dVar.f1364d - dVar2.f1364d) - i10;
        return dVar3;
    }

    private d f(DisplayMetrics displayMetrics) {
        d dVar = new d();
        boolean zT = t();
        if (!this.f1400b || (zT && this.f1402d)) {
            return dVar;
        }
        dVar.f1364d = Math.round((zT ? this.f1404f : this.f1403e) / displayMetrics.density);
        return dVar;
    }

    private j g(Activity activity, Context context) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        l(displayMetrics);
        j jVar = new j();
        jVar.f1389a = s(activity, context);
        jVar.f1391c = m();
        DisplayCutout displayCutoutJ = j(activity);
        jVar.f1390b = displayCutoutJ != null;
        e eVarN = n(displayCutoutJ, displayMetrics, activity);
        jVar.f1397i = eVarN;
        jVar.f1393e = i(displayMetrics, eVarN);
        jVar.f1394f = h();
        jVar.f1396h = f(displayMetrics);
        if (this.f1405g == 0.0f) {
            this.f1405g = displayMetrics.density;
        }
        jVar.f1392d = this.f1405g;
        boolean z10 = activity != null && activity.isInMultiWindowMode();
        e eVar = jVar.f1397i;
        int i10 = eVar.f1365a;
        boolean z11 = i10 < 100;
        if (z10 && !jVar.f1389a) {
            if (z11) {
                jVar.f1393e.f1364d -= eVar.f1367c;
                eVar.f1367c = 0;
                jVar.f1396h.f1364d = 0;
            } else {
                jVar.f1393e.f1364d -= i10;
                eVar.f1365a = 0;
            }
        }
        jVar.f1395g = e(jVar.f1393e, eVar, jVar.f1396h);
        return jVar;
    }

    private d h() {
        return new d();
    }

    private d i(DisplayMetrics displayMetrics, e eVar) {
        d dVar = new d();
        dVar.f1363c = (Math.round(displayMetrics.widthPixels / displayMetrics.density) - eVar.f1366b) - eVar.f1368d;
        dVar.f1364d = Math.round(displayMetrics.heightPixels / displayMetrics.density);
        return dVar;
    }

    private DisplayCutout j(Activity activity) {
        if (activity == null || Build.VERSION.SDK_INT < 28) {
            return null;
        }
        return activity.getWindow().getDecorView().getRootWindowInsets().getDisplayCutout();
    }

    public static m k() {
        if (f1398n == null) {
            f1398n = new m();
        }
        return f1398n;
    }

    private void l(DisplayMetrics displayMetrics) {
        WindowManager windowManager = this.f1406h;
        if (windowManager != null) {
            windowManager.getDefaultDisplay().getRealMetrics(displayMetrics);
        }
    }

    private String m() {
        WindowManager windowManager = this.f1406h;
        if (windowManager == null) {
            return "UNKNOWN";
        }
        int rotation = windowManager.getDefaultDisplay().getRotation();
        if (rotation == 0) {
            return "PORTRAIT";
        }
        if (rotation == 1) {
            return "LANDSCAPE-LEFT";
        }
        if (rotation != 2) {
            return rotation != 3 ? "UNKNOWN" : "LANDSCAPE-RIGHT";
        }
        return "PORTRAIT-UPSIDEDOWN";
    }

    private e n(DisplayCutout displayCutout, DisplayMetrics displayMetrics, Activity activity) {
        e eVar = new e();
        if (activity != null) {
            Rect rect = new Rect();
            View decorView = activity.getWindow().getDecorView();
            decorView.getWindowVisibleDisplayFrame(rect);
            if (rect.top != -10000) {
                eVar.f1365a = decorView.getRootWindowInsets().getStableInsetTop();
                eVar.f1367c = displayMetrics.heightPixels - rect.bottom;
                eVar.f1366b = rect.left;
                eVar.f1368d = displayMetrics.widthPixels - rect.right;
            }
            if (displayCutout != null && Build.VERSION.SDK_INT >= 28) {
                eVar.f1366b += displayCutout.getSafeInsetLeft();
                eVar.f1368d += displayCutout.getSafeInsetRight();
            }
            eVar.f1365a = Math.round(eVar.f1365a / displayMetrics.density);
            eVar.f1367c = Math.round(eVar.f1367c / displayMetrics.density);
            eVar.f1366b = Math.round(eVar.f1366b / displayMetrics.density);
            eVar.f1368d = Math.round(eVar.f1368d / displayMetrics.density);
        }
        if (!this.f1401c && activity != null) {
            this.f1401c = true;
            this.f1400b = eVar.f1367c > 0;
        }
        return eVar;
    }

    private boolean p(d dVar, d dVar2) {
        return dVar.f1361a == dVar2.f1361a && dVar.f1362b == dVar2.f1362b && dVar.f1363c == dVar2.f1363c && dVar.f1364d == dVar2.f1364d;
    }

    private boolean q(e eVar, e eVar2) {
        return eVar.f1365a == eVar2.f1365a && eVar.f1366b == eVar2.f1366b && eVar.f1367c == eVar2.f1367c && eVar.f1368d == eVar2.f1368d;
    }

    private boolean r(j jVar, j jVar2) {
        return jVar.f1389a == jVar2.f1389a && jVar.f1391c.equals(jVar2.f1391c) && p(jVar.f1393e, jVar2.f1393e) && p(jVar.f1395g, jVar2.f1395g) && p(jVar.f1396h, jVar2.f1396h) && q(jVar.f1397i, jVar2.f1397i);
    }

    private boolean s(Activity activity, Context context) {
        if (activity != null && activity.isInMultiWindowMode()) {
            return t();
        }
        int i10 = context.getResources().getConfiguration().orientation;
        if (i10 != 0) {
            return i10 == 2;
        }
        return t();
    }

    private boolean t() {
        WindowManager windowManager = this.f1406h;
        if (windowManager == null) {
            return false;
        }
        int rotation = windowManager.getDefaultDisplay().getRotation();
        return rotation == 1 || rotation == 3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void u(Context context) {
        o oVar;
        n nVar = this.f1408j;
        j jVarG = g(nVar != null ? nVar.onReturnActivity() : null, context);
        j jVar = this.f1409k;
        boolean z10 = false;
        boolean z11 = jVar == null || !r(jVar, jVarG);
        if (this.f1399a) {
            this.f1410l = this.f1409k;
        } else {
            z10 = z11;
        }
        if (!z10 || (oVar = this.f1407i) == null) {
            return;
        }
        this.f1409k = jVarG;
        oVar.onScreenChange(jVarG);
    }

    public void c(View view, Context context) {
        this.f1401c = false;
        view.addOnLayoutChangeListener(new a(context));
        this.f1411m.m(view);
    }

    public j o() {
        return this.f1409k;
    }

    public void v() {
        if (this.f1399a) {
            return;
        }
        this.f1399a = true;
    }

    public void w() {
        if (this.f1399a) {
            this.f1399a = false;
            if (!r(this.f1409k, this.f1410l)) {
                this.f1409k = this.f1410l;
            }
        }
        this.f1407i.onScreenChange(this.f1409k);
    }

    public void x(o oVar) {
        this.f1407i = oVar;
    }

    public void y(h hVar) {
        this.f1411m.l(hVar);
    }

    public void z(n nVar, Context context) {
        d(context.getResources());
        this.f1408j = nVar;
        Activity activityOnReturnActivity = nVar.onReturnActivity();
        this.f1406h = (WindowManager) context.getSystemService("window");
        this.f1409k = g(activityOnReturnActivity, context);
    }
}
