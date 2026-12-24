package K2;

import I2.NetworkState;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import app.notifee.core.event.NotificationEvent;
import kotlin.Metadata;

/* JADX INFO: compiled from: NetworkStateTracker.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\t\u001a%\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\"\u0014\u0010\n\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\t\"\u0018\u0010\u000f\u001a\u00020\f*\u00020\u000b8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e\"\u001e\u0010\u0014\u001a\u00020\u0005*\u00020\u000b8@X\u0080\u0004¢\u0006\f\u0012\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0015"}, d2 = {"Landroid/content/Context;", "context", "LN2/b;", "taskExecutor", "LK2/h;", "LI2/b;", "a", "(Landroid/content/Context;LN2/b;)LK2/h;", "", "Ljava/lang/String;", "TAG", "Landroid/net/ConnectivityManager;", "", "d", "(Landroid/net/ConnectivityManager;)Z", "isActiveNetworkValidated", "c", "(Landroid/net/ConnectivityManager;)LI2/b;", "getActiveNetworkState$annotations", "(Landroid/net/ConnectivityManager;)V", "activeNetworkState", "work-runtime_release"}, k = 2, mv = {1, NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED, 1}, xi = 48)
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f4537a;

    static {
        String strI = G2.i.i("NetworkStateTracker");
        kotlin.jvm.internal.l.f(strI, "tagWithPrefix(\"NetworkStateTracker\")");
        f4537a = strI;
    }

    public static final h<NetworkState> a(Context context, N2.b taskExecutor) {
        kotlin.jvm.internal.l.g(context, "context");
        kotlin.jvm.internal.l.g(taskExecutor, "taskExecutor");
        return new j(context, taskExecutor);
    }

    public static final NetworkState c(ConnectivityManager connectivityManager) {
        kotlin.jvm.internal.l.g(connectivityManager, "<this>");
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        boolean z10 = false;
        boolean z11 = activeNetworkInfo != null && activeNetworkInfo.isConnected();
        boolean zD = d(connectivityManager);
        boolean zA = p310u0.a.a(connectivityManager);
        if (activeNetworkInfo != null && !activeNetworkInfo.isRoaming()) {
            z10 = true;
        }
        return new NetworkState(z11, zD, zA, z10);
    }

    public static final boolean d(ConnectivityManager connectivityManager) {
        kotlin.jvm.internal.l.g(connectivityManager, "<this>");
        try {
            NetworkCapabilities networkCapabilitiesA = M2.m.a(connectivityManager, M2.n.a(connectivityManager));
            if (networkCapabilitiesA != null) {
                return M2.m.b(networkCapabilitiesA, 16);
            }
            return false;
        } catch (SecurityException e10) {
            G2.i.e().d(f4537a, "Unable to validate active network", e10);
            return false;
        }
    }
}
