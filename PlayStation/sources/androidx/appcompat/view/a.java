package androidx.appcompat.view;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import p067e.j;

/* JADX INFO: compiled from: ActionBarPolicy.java */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f13971a;

    private a(Context context) {
        this.f13971a = context;
    }

    public static a b(Context context) {
        return new a(context);
    }

    public boolean a() {
        return this.f13971a.getApplicationInfo().targetSdkVersion < 14;
    }

    public int c() {
        return this.f13971a.getResources().getDisplayMetrics().widthPixels / 2;
    }

    public int d() {
        Configuration configuration = this.f13971a.getResources().getConfiguration();
        int i10 = configuration.screenWidthDp;
        int i11 = configuration.screenHeightDp;
        if (configuration.smallestScreenWidthDp > 600 || i10 > 600) {
            return 5;
        }
        if (i10 > 960 && i11 > 720) {
            return 5;
        }
        if (i10 > 720 && i11 > 960) {
            return 5;
        }
        if (i10 >= 500) {
            return 4;
        }
        if (i10 > 640 && i11 > 480) {
            return 4;
        }
        if (i10 <= 480 || i11 <= 640) {
            return i10 >= 360 ? 3 : 2;
        }
        return 4;
    }

    public int e() {
        return this.f13971a.getResources().getDimensionPixelSize(p067e.d.f31284b);
    }

    public int f() {
        TypedArray typedArrayObtainStyledAttributes = this.f13971a.obtainStyledAttributes(null, j.f31539a, p067e.a.f31250c, 0);
        int layoutDimension = typedArrayObtainStyledAttributes.getLayoutDimension(j.f31584j, 0);
        Resources resources = this.f13971a.getResources();
        if (!g()) {
            layoutDimension = Math.min(layoutDimension, resources.getDimensionPixelSize(p067e.d.f31283a));
        }
        typedArrayObtainStyledAttributes.recycle();
        return layoutDimension;
    }

    public boolean g() {
        return this.f13971a.getResources().getBoolean(p067e.b.f31274a);
    }

    public boolean h() {
        return true;
    }
}
