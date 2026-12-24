package p024b4;

import android.annotation.TargetApi;
import android.app.ActivityManager;
import android.content.Context;
import android.text.format.Formatter;
import android.util.DisplayMetrics;
import android.util.Log;

/* JADX INFO: compiled from: MemorySizeCalculator.java */
/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f21882a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f21883b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Context f21884c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f21885d;

    /* JADX INFO: compiled from: MemorySizeCalculator.java */
    public static final class a {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        static final int f21886i = 1;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Context f21887a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        ActivityManager f21888b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        c f21889c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        float f21891e;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        float f21890d = 2.0f;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        float f21892f = 0.4f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        float f21893g = 0.33f;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f21894h = 4194304;

        public a(Context context) {
            this.f21891e = f21886i;
            this.f21887a = context;
            this.f21888b = (ActivityManager) context.getSystemService("activity");
            this.f21889c = new b(context.getResources().getDisplayMetrics());
            if (i.e(this.f21888b)) {
                this.f21891e = 0.0f;
            }
        }

        public i a() {
            return new i(this);
        }
    }

    /* JADX INFO: compiled from: MemorySizeCalculator.java */
    private static final class b implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final DisplayMetrics f21895a;

        b(DisplayMetrics displayMetrics) {
            this.f21895a = displayMetrics;
        }

        @Override // b4.i.c
        public int a() {
            return this.f21895a.heightPixels;
        }

        @Override // b4.i.c
        public int b() {
            return this.f21895a.widthPixels;
        }
    }

    /* JADX INFO: compiled from: MemorySizeCalculator.java */
    interface c {
        int a();

        int b();
    }

    i(a aVar) {
        this.f21884c = aVar.f21887a;
        int i10 = e(aVar.f21888b) ? aVar.f21894h / 2 : aVar.f21894h;
        this.f21885d = i10;
        int iC = c(aVar.f21888b, aVar.f21892f, aVar.f21893g);
        float fB = aVar.f21889c.b() * aVar.f21889c.a() * 4;
        int iRound = Math.round(aVar.f21891e * fB);
        int iRound2 = Math.round(fB * aVar.f21890d);
        int i11 = iC - i10;
        int i12 = iRound2 + iRound;
        if (i12 <= i11) {
            this.f21883b = iRound2;
            this.f21882a = iRound;
        } else {
            float f10 = i11;
            float f11 = aVar.f21891e;
            float f12 = aVar.f21890d;
            float f13 = f10 / (f11 + f12);
            this.f21883b = Math.round(f12 * f13);
            this.f21882a = Math.round(f13 * aVar.f21891e);
        }
        if (Log.isLoggable("MemorySizeCalculator", 3)) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Calculation complete, Calculated memory cache size: ");
            sb2.append(f(this.f21883b));
            sb2.append(", pool size: ");
            sb2.append(f(this.f21882a));
            sb2.append(", byte array size: ");
            sb2.append(f(i10));
            sb2.append(", memory class limited? ");
            sb2.append(i12 > iC);
            sb2.append(", max size: ");
            sb2.append(f(iC));
            sb2.append(", memoryClass: ");
            sb2.append(aVar.f21888b.getMemoryClass());
            sb2.append(", isLowMemoryDevice: ");
            sb2.append(e(aVar.f21888b));
            Log.d("MemorySizeCalculator", sb2.toString());
        }
    }

    private static int c(ActivityManager activityManager, float f10, float f11) {
        float memoryClass = activityManager.getMemoryClass() * 1048576;
        if (e(activityManager)) {
            f10 = f11;
        }
        return Math.round(memoryClass * f10);
    }

    @TargetApi(19)
    static boolean e(ActivityManager activityManager) {
        return activityManager.isLowRamDevice();
    }

    private String f(int i10) {
        return Formatter.formatFileSize(this.f21884c, i10);
    }

    public int a() {
        return this.f21885d;
    }

    public int b() {
        return this.f21882a;
    }

    public int d() {
        return this.f21883b;
    }
}
