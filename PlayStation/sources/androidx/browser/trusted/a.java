package androidx.browser.trusted;

import android.os.IBinder;
import android.support.customtabs.trusted.ITrustedWebActivityCallback;

/* JADX INFO: compiled from: TrustedWebActivityCallbackRemote.java */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ITrustedWebActivityCallback f15023a;

    private a(ITrustedWebActivityCallback iTrustedWebActivityCallback) {
        this.f15023a = iTrustedWebActivityCallback;
    }

    static a a(IBinder iBinder) {
        ITrustedWebActivityCallback iTrustedWebActivityCallbackZ = iBinder == null ? null : ITrustedWebActivityCallback.Stub.Z(iBinder);
        if (iTrustedWebActivityCallbackZ == null) {
            return null;
        }
        return new a(iTrustedWebActivityCallbackZ);
    }
}
