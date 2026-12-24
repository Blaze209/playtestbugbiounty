package Q9;

import M7.C0854d;
import M7.C0860j;
import android.os.SystemClock;
import java.util.LinkedList;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: classes2.dex */
public class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final C0854d f7540c = new C0854d("StreamingFormatChecker", "");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LinkedList f7541a = new LinkedList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f7542b = -1;

    public void a(P9.a aVar) {
        if (aVar.e() != -1) {
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        this.f7541a.add(Long.valueOf(jElapsedRealtime));
        if (this.f7541a.size() > 5) {
            this.f7541a.removeFirst();
        }
        if (this.f7541a.size() != 5 || jElapsedRealtime - ((Long) C0860j.l((Long) this.f7541a.peekFirst())).longValue() >= 5000) {
            return;
        }
        long j10 = this.f7542b;
        if (j10 == -1 || jElapsedRealtime - j10 >= TimeUnit.SECONDS.toMillis(5L)) {
            this.f7542b = jElapsedRealtime;
            f7540c.f("StreamingFormatChecker", "ML Kit has detected that you seem to pass camera frames to the detector as a Bitmap object. This is inefficient. Please use YUV_420_888 format for camera2 API or NV21 format for (legacy) camera API and directly pass down the byte array to ML Kit.");
        }
    }
}
