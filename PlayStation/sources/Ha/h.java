package Ha;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import com.facebook.react.bridge.ReactApplicationContext;

/* JADX INFO: compiled from: NetworkCallbackConnectivityReceiver.java */
/* JADX INFO: loaded from: classes2.dex */
@TargetApi(24)
public class h extends d {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final a f3557j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Network f3558k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private NetworkCapabilities f3559l;

    /* JADX INFO: compiled from: NetworkCallbackConnectivityReceiver.java */
    private class a extends ConnectivityManager.NetworkCallback {
        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onAvailable(Network network) {
            h.this.f3558k = network;
            h.this.q(250);
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
            h.this.f3558k = network;
            h.this.f3559l = networkCapabilities;
            h.this.s();
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLinkPropertiesChanged(Network network, LinkProperties linkProperties) {
            if (h.this.f3558k != null) {
                h.this.f3558k = network;
            }
            h.this.q(250);
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLosing(Network network, int i10) {
            h.this.f3558k = network;
            h.this.s();
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(Network network) {
            h.this.f3558k = null;
            h.this.f3559l = null;
            h.this.s();
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onUnavailable() {
            h.this.f3558k = null;
            h.this.f3559l = null;
            h.this.s();
        }

        private a() {
        }
    }

    public h(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        this.f3558k = null;
        this.f3559l = null;
        this.f3557j = new a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q(int i10) {
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: Ha.g
            @Override // java.lang.Runnable
            public final void run() {
                this.f3556q.r();
            }
        }, i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void r() {
        try {
            this.f3559l = c().getNetworkCapabilities(this.f3558k);
            s();
        } catch (SecurityException unused) {
        }
    }

    @Override // Ha.d
    @SuppressLint({"MissingPermission"})
    public void g() {
        try {
            this.f3558k = c().getActiveNetwork();
            q(0);
            c().registerDefaultNetworkCallback(this.f3557j);
        } catch (SecurityException unused) {
        }
    }

    @Override // Ha.d
    public void j() {
        try {
            c().unregisterNetworkCallback(this.f3557j);
        } catch (IllegalArgumentException | SecurityException unused) {
        }
    }

    @SuppressLint({"MissingPermission"})
    void s() {
        NetworkInfo networkInfo;
        boolean z10;
        Ia.b bVar = Ia.b.UNKNOWN;
        Network network = this.f3558k;
        NetworkCapabilities networkCapabilities = this.f3559l;
        Ia.a aVarD = null;
        boolean z11 = false;
        if (networkCapabilities != null) {
            if (networkCapabilities.hasTransport(2)) {
                bVar = Ia.b.BLUETOOTH;
            } else if (networkCapabilities.hasTransport(0)) {
                bVar = Ia.b.CELLULAR;
            } else if (networkCapabilities.hasTransport(3)) {
                bVar = Ia.b.ETHERNET;
            } else if (networkCapabilities.hasTransport(1)) {
                bVar = Ia.b.WIFI;
            } else if (networkCapabilities.hasTransport(4)) {
                bVar = Ia.b.VPN;
            }
            if (network != null) {
                try {
                    networkInfo = c().getNetworkInfo(network);
                } catch (SecurityException unused) {
                    networkInfo = null;
                }
            } else {
                networkInfo = null;
            }
            if (Build.VERSION.SDK_INT >= 28) {
                z10 = !networkCapabilities.hasCapability(21);
            } else {
                z10 = (network == null || networkInfo == null || networkInfo.getDetailedState().equals(NetworkInfo.DetailedState.CONNECTED)) ? false : true;
            }
            boolean z12 = networkCapabilities.hasCapability(12) && networkCapabilities.hasCapability(16) && !z10;
            if (!networkCapabilities.hasTransport(4)) {
                z11 = z12;
            } else if (z12 && networkCapabilities.getLinkDownstreamBandwidthKbps() != 0) {
                z11 = true;
            }
            if (network != null && bVar == Ia.b.CELLULAR && z11) {
                aVarD = Ia.a.d(networkInfo);
            }
        } else {
            bVar = Ia.b.NONE;
        }
        k(bVar, aVarD, z11);
    }
}
