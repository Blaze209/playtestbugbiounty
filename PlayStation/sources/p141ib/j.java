package p141ib;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: compiled from: PackageBroadcastReceiver.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class j extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f37105a;

    public j(String str) {
        this.f37105a = "package:" + str;
    }

    public abstract void a(Context context, Intent intent);

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (this.f37105a.equals(intent.getDataString())) {
            a(context, intent);
        }
    }
}
