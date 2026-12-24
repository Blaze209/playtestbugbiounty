package app.notifee.core;

import P2.z;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import je.f;

/* JADX INFO: loaded from: classes.dex */
public class RebootBroadcastReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        Log.i("RebootReceiver", "Received reboot event");
        if (f.f37745a == null) {
            f.a(context.getApplicationContext());
        }
        new z().i();
    }
}
