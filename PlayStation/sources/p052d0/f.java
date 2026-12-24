package p052d0;

import A.j1;
import android.os.Build;
import androidx.camera.video.internal.compat.quirk.CameraUseInconsistentTimebaseQuirk;
import p020b0.o0;
import p354x.C3236g0;

/* JADX INFO: compiled from: VideoTimebaseConverter.java */
/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final o0 f30713a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final j1 f30714b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final CameraUseInconsistentTimebaseQuirk f30715c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f30716d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private j1 f30717e;

    /* JADX INFO: compiled from: VideoTimebaseConverter.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f30718a;

        static {
            int[] iArr = new int[j1.values().length];
            f30718a = iArr;
            try {
                iArr[j1.REALTIME.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f30718a[j1.UPTIME.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public f(o0 o0Var, j1 j1Var, CameraUseInconsistentTimebaseQuirk cameraUseInconsistentTimebaseQuirk) {
        this.f30713a = o0Var;
        this.f30714b = j1Var;
        this.f30715c = cameraUseInconsistentTimebaseQuirk;
    }

    private long a() {
        long j10 = Long.MAX_VALUE;
        long j11 = 0;
        for (int i10 = 0; i10 < 3; i10++) {
            long jA = this.f30713a.a();
            long jB = this.f30713a.b();
            long jA2 = this.f30713a.a();
            long j12 = jA2 - jA;
            if (i10 == 0 || j12 < j10) {
                j11 = jB - ((jA + jA2) >> 1);
                j10 = j12;
            }
        }
        return Math.max(0L, j11);
    }

    private boolean c() {
        return this.f30713a.b() - this.f30713a.a() > 3000000;
    }

    private boolean d(long j10) {
        return Math.abs(j10 - this.f30713a.b()) < Math.abs(j10 - this.f30713a.a());
    }

    private j1 e(long j10) {
        boolean z10;
        String str;
        if (this.f30715c != null) {
            C3236g0.l("VideoTimebaseConverter", "CameraUseInconsistentTimebaseQuirk is enabled");
            z10 = false;
        } else {
            if (!c()) {
                return this.f30714b;
            }
            z10 = true;
        }
        j1 j1Var = d(j10) ? j1.REALTIME : j1.UPTIME;
        if (!z10 || j1Var == this.f30714b) {
            C3236g0.a("VideoTimebaseConverter", "Detect input timebase = " + j1Var);
        } else {
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 31) {
                str = ", SOC: " + Build.SOC_MODEL;
            } else {
                str = "";
            }
            C3236g0.c("VideoTimebaseConverter", String.format("Detected camera timebase inconsistent. Please file an issue at https://issuetracker.google.com/issues/new?component=618491&template=1257717 with this error message [Manufacturer: %s, Model: %s, Hardware: %s, API Level: %d%s].\nCamera timebase is inconsistent. The timebase reported by the camera is %s, but the actual timebase contained in the frame is detected as %s.", Build.MANUFACTURER, Build.MODEL, Build.HARDWARE, Integer.valueOf(i10), str, this.f30714b, j1Var));
        }
        return j1Var;
    }

    public long b(long j10) {
        if (this.f30717e == null) {
            this.f30717e = e(j10);
        }
        int i10 = a.f30718a[this.f30717e.ordinal()];
        if (i10 != 1) {
            if (i10 == 2) {
                return j10;
            }
            throw new AssertionError("Unknown timebase: " + this.f30717e);
        }
        if (this.f30716d == -1) {
            this.f30716d = a();
            C3236g0.a("VideoTimebaseConverter", "mUptimeToRealtimeOffsetUs = " + this.f30716d);
        }
        return j10 - this.f30716d;
    }
}
