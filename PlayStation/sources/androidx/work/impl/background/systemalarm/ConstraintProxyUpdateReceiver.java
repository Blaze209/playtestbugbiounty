package androidx.work.impl.background.systemalarm;

import G2.i;
import M2.p;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import androidx.work.impl.E;

/* JADX INFO: loaded from: classes.dex */
public class ConstraintProxyUpdateReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final String f21280a = i.i("ConstrntProxyUpdtRecvr");

    class a implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ Intent f21281q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ Context f21282u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ BroadcastReceiver.PendingResult f21283v;

        a(Intent intent, Context context, BroadcastReceiver.PendingResult pendingResult) {
            this.f21281q = intent;
            this.f21282u = context;
            this.f21283v = pendingResult;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                boolean booleanExtra = this.f21281q.getBooleanExtra("KEY_BATTERY_NOT_LOW_PROXY_ENABLED", false);
                boolean booleanExtra2 = this.f21281q.getBooleanExtra("KEY_BATTERY_CHARGING_PROXY_ENABLED", false);
                boolean booleanExtra3 = this.f21281q.getBooleanExtra("KEY_STORAGE_NOT_LOW_PROXY_ENABLED", false);
                boolean booleanExtra4 = this.f21281q.getBooleanExtra("KEY_NETWORK_STATE_PROXY_ENABLED", false);
                i.e().a(ConstraintProxyUpdateReceiver.f21280a, "Updating proxies: (BatteryNotLowProxy (" + booleanExtra + "), BatteryChargingProxy (" + booleanExtra2 + "), StorageNotLowProxy (" + booleanExtra3 + "), NetworkStateProxy (" + booleanExtra4 + "), ");
                p.a(this.f21282u, ConstraintProxy.BatteryNotLowProxy.class, booleanExtra);
                p.a(this.f21282u, ConstraintProxy.BatteryChargingProxy.class, booleanExtra2);
                p.a(this.f21282u, ConstraintProxy.StorageNotLowProxy.class, booleanExtra3);
                p.a(this.f21282u, ConstraintProxy.NetworkStateProxy.class, booleanExtra4);
            } finally {
                this.f21283v.finish();
            }
        }
    }

    public static Intent a(Context context, boolean z10, boolean z11, boolean z12, boolean z13) {
        Intent intent = new Intent("androidx.work.impl.background.systemalarm.UpdateProxies");
        intent.setComponent(new ComponentName(context, (Class<?>) ConstraintProxyUpdateReceiver.class));
        intent.putExtra("KEY_BATTERY_NOT_LOW_PROXY_ENABLED", z10).putExtra("KEY_BATTERY_CHARGING_PROXY_ENABLED", z11).putExtra("KEY_STORAGE_NOT_LOW_PROXY_ENABLED", z12).putExtra("KEY_NETWORK_STATE_PROXY_ENABLED", z13);
        return intent;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String action = intent != null ? intent.getAction() : null;
        if ("androidx.work.impl.background.systemalarm.UpdateProxies".equals(action)) {
            E.q(context).w().c(new a(intent, context, goAsync()));
            return;
        }
        i.e().a(f21280a, "Ignoring unknown action " + action);
    }
}
