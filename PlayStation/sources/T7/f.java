package T7;

import android.os.SystemClock;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: classes2.dex */
public class f implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final f f8563a = new f();

    private f() {
    }

    public static d a() {
        return f8563a;
    }

    @Override // T7.d
    public final long b() {
        return SystemClock.elapsedRealtime();
    }
}
