package androidx.work.impl.diagnostics;

import G2.i;
import G2.k;
import G2.t;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.work.impl.workers.DiagnosticsWorker;

/* JADX INFO: loaded from: classes.dex */
public class DiagnosticsReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f21345a = i.i("DiagnosticsRcvr");

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent == null) {
            return;
        }
        i.e().a(f21345a, "Requesting diagnostics");
        try {
            t.h(context).c(k.e(DiagnosticsWorker.class));
        } catch (IllegalStateException e10) {
            i.e().d(f21345a, "WorkManager is not initialized", e10);
        }
    }
}
