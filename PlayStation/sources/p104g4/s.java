package p104g4;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.util.Log;
import java.io.File;
import java.util.Arrays;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import p284s4.k;

/* JADX INFO: compiled from: HardwareConfigState.java */
/* JADX INFO: loaded from: classes.dex */
public final class s {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final boolean f33868g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final boolean f33869h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final File f33870i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static volatile s f33871j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static volatile int f33872k;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f33874b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f33875c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f33876d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f33877e = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final AtomicBoolean f33878f = new AtomicBoolean(false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f33873a = f();

    static {
        f33868g = Build.VERSION.SDK_INT < 29;
        f33869h = true;
        f33870i = new File("/proc/self/fd");
        f33872k = -1;
    }

    s() {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f33874b = 20000;
            this.f33875c = 0;
        } else {
            this.f33874b = 700;
            this.f33875c = 128;
        }
    }

    private boolean a() {
        return f33868g && !this.f33878f.get();
    }

    public static s b() {
        if (f33871j == null) {
            synchronized (s.class) {
                try {
                    if (f33871j == null) {
                        f33871j = new s();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f33871j;
    }

    private int c() {
        return f33872k != -1 ? f33872k : this.f33874b;
    }

    private synchronized boolean d() {
        try {
            boolean z10 = true;
            int i10 = this.f33876d + 1;
            this.f33876d = i10;
            if (i10 >= 50) {
                this.f33876d = 0;
                int length = f33870i.list().length;
                long jC = c();
                if (length >= jC) {
                    z10 = false;
                }
                this.f33877e = z10;
                if (!z10 && Log.isLoggable("Downsampler", 5)) {
                    Log.w("Downsampler", "Excluding HARDWARE bitmap config because we're over the file descriptor limit, file descriptors " + length + ", limit " + jC);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f33877e;
    }

    private static boolean f() {
        return (g() || h()) ? false : true;
    }

    private static boolean g() {
        if (Build.VERSION.SDK_INT != 26) {
            return false;
        }
        Iterator it = Arrays.asList("SC-04J", "SM-N935", "SM-J720", "SM-G570F", "SM-G570M", "SM-G960", "SM-G965", "SM-G935", "SM-G930", "SM-A520", "SM-A720F", "moto e5", "moto e5 play", "moto e5 plus", "moto e5 cruise", "moto g(6) forge", "moto g(6) play").iterator();
        while (it.hasNext()) {
            if (Build.MODEL.startsWith((String) it.next())) {
                return true;
            }
        }
        return false;
    }

    private static boolean h() {
        if (Build.VERSION.SDK_INT != 27) {
            return false;
        }
        return Arrays.asList("LG-M250", "LG-M320", "LG-Q710AL", "LG-Q710PL", "LGM-K121K", "LGM-K121L", "LGM-K121S", "LGM-X320K", "LGM-X320L", "LGM-X320S", "LGM-X401L", "LGM-X401S", "LM-Q610.FG", "LM-Q610.FGN", "LM-Q617.FG", "LM-Q617.FGN", "LM-Q710.FG", "LM-Q710.FGN", "LM-X220PM", "LM-X220QMA", "LM-X410PM").contains(Build.MODEL);
    }

    public boolean e(int i10, int i11, boolean z10, boolean z11) {
        if (!z10) {
            if (Log.isLoggable("HardwareConfig", 2)) {
                Log.v("HardwareConfig", "Hardware config disallowed by caller");
            }
            return false;
        }
        if (!this.f33873a) {
            if (Log.isLoggable("HardwareConfig", 2)) {
                Log.v("HardwareConfig", "Hardware config disallowed by device model");
            }
            return false;
        }
        if (!f33869h) {
            if (Log.isLoggable("HardwareConfig", 2)) {
                Log.v("HardwareConfig", "Hardware config disallowed by sdk");
            }
            return false;
        }
        if (a()) {
            if (Log.isLoggable("HardwareConfig", 2)) {
                Log.v("HardwareConfig", "Hardware config disallowed by app state");
            }
            return false;
        }
        if (z11) {
            if (Log.isLoggable("HardwareConfig", 2)) {
                Log.v("HardwareConfig", "Hardware config disallowed because exif orientation is required");
            }
            return false;
        }
        int i12 = this.f33875c;
        if (i10 < i12) {
            if (Log.isLoggable("HardwareConfig", 2)) {
                Log.v("HardwareConfig", "Hardware config disallowed because width is too small");
            }
            return false;
        }
        if (i11 < i12) {
            if (Log.isLoggable("HardwareConfig", 2)) {
                Log.v("HardwareConfig", "Hardware config disallowed because height is too small");
            }
            return false;
        }
        if (d()) {
            return true;
        }
        if (Log.isLoggable("HardwareConfig", 2)) {
            Log.v("HardwareConfig", "Hardware config disallowed because there are insufficient FDs");
        }
        return false;
    }

    @TargetApi(26)
    boolean i(int i10, int i11, BitmapFactory.Options options, boolean z10, boolean z11) {
        boolean zE = e(i10, i11, z10, z11);
        if (zE) {
            options.inPreferredConfig = Bitmap.Config.HARDWARE;
            options.inMutable = false;
        }
        return zE;
    }

    public void j() {
        k.b();
        this.f33878f.set(true);
    }
}
