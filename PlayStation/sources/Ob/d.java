package Ob;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;

/* JADX INFO: compiled from: ConnectivityUtils.java */
/* JADX INFO: loaded from: classes2.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static boolean f6677a = false;

    /* JADX INFO: compiled from: ConnectivityUtils.java */
    class a extends ConnectivityManager.NetworkCallback {
        a() {
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onAvailable(Network network) {
            super.onAvailable(network);
            boolean unused = d.f6677a = true;
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(Network network) {
            super.onLost(network);
            boolean unused = d.f6677a = false;
        }
    }

    static boolean a(Context context, String str) {
        return androidx.core.content.b.a(context, str) == 0;
    }

    public static boolean c(Context context) {
        return f6677a;
    }

    @SuppressLint({"MissingPermission"})
    public static void d(Context context) {
        if (a(context, "android.permission.ACCESS_NETWORK_STATE")) {
            ((ConnectivityManager) context.getSystemService("connectivity")).registerDefaultNetworkCallback(new a());
        }
    }
}
