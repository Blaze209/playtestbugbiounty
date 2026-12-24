package p249q;

import android.content.Context;
import android.graphics.Point;
import android.hardware.display.DisplayManager;
import android.util.Size;
import android.view.Display;
import p309u.d;
import p309u.k;

/* JADX INFO: renamed from: q.j1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DisplayInfoManager.java */
/* JADX INFO: loaded from: classes.dex */
public class C3090j1 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Size f44412e = new Size(1920, 1080);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Size f44413f = new Size(320, 240);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Size f44414g = new Size(640, 480);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Object f44415h = new Object();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static volatile C3090j1 f44416i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final DisplayManager f44417a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile Size f44418b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final k f44419c = new k();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final d f44420d = new d();

    private C3090j1(Context context) {
        this.f44417a = (DisplayManager) context.getSystemService("display");
    }

    private Size a() {
        Size sizeB = b();
        int width = sizeB.getWidth() * sizeB.getHeight();
        Size size = f44412e;
        if (width > size.getWidth() * size.getHeight()) {
            sizeB = size;
        }
        return this.f44419c.a(sizeB);
    }

    private Size b() {
        Point point = new Point();
        d(false).getRealSize(point);
        Size size = new Size(point.x, point.y);
        if (K.d.d(size, f44413f) && (size = this.f44420d.a()) == null) {
            size = f44414g;
        }
        return size.getHeight() > size.getWidth() ? new Size(size.getHeight(), size.getWidth()) : size;
    }

    public static C3090j1 c(Context context) {
        if (f44416i == null) {
            synchronized (f44415h) {
                try {
                    if (f44416i == null) {
                        f44416i = new C3090j1(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f44416i;
    }

    private Display e(Display[] displayArr, boolean z10) {
        Display display = null;
        int i10 = -1;
        for (Display display2 : displayArr) {
            if (!z10 || display2.getState() != 1) {
                Point point = new Point();
                display2.getRealSize(point);
                int i11 = point.x;
                int i12 = point.y;
                if (i11 * i12 > i10) {
                    display = display2;
                    i10 = i11 * i12;
                }
            }
        }
        return display;
    }

    public Display d(boolean z10) {
        Display[] displays = this.f44417a.getDisplays();
        if (displays.length == 1) {
            return displays[0];
        }
        Display displayE = e(displays, z10);
        if (displayE == null && z10) {
            displayE = e(displays, false);
        }
        if (displayE != null) {
            return displayE;
        }
        throw new IllegalArgumentException("No display can be found from the input display manager!");
    }

    Size f() {
        if (this.f44418b != null) {
            return this.f44418b;
        }
        this.f44418b = a();
        return this.f44418b;
    }

    void g() {
        this.f44418b = a();
    }
}
