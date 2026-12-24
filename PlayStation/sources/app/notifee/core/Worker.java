package app.notifee.core;

import P2.W;
import android.content.Context;
import androidx.annotation.Keep;
import androidx.work.WorkerParameters;
import androidx.work.c;
import com.google.common.util.concurrent.q;

/* JADX INFO: loaded from: classes.dex */
public class Worker extends c {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public androidx.concurrent.futures.c.a<c.a> f21490x;

    @Keep
    public Worker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object p(androidx.concurrent.futures.c.a aVar) {
        this.f21490x = aVar;
        String strM = g().m("workType");
        if (strM == null) {
            Logger.d("Worker", "received task with no input key type.");
            aVar.c(c.a.c());
            return "Worker.startWork operation cancelled - no input.";
        }
        if (strM.equals("app.notifee.core.BlockStateBroadcastReceiver.WORKER")) {
            Logger.d("Worker", "received task with type " + strM);
            BlockStateBroadcastReceiver.d(g(), aVar);
            return "Worker.startWork operation created successfully.";
        }
        if (strM.equals("app.notifee.core.NotificationManager.TRIGGER")) {
            W.t(g(), aVar);
            return "Worker.startWork operation created successfully.";
        }
        Logger.d("Worker", "unknown work type received: " + strM);
        aVar.c(c.a.c());
        return "Worker.startWork operation cancelled - unknown work type.";
    }

    @Override // androidx.work.c
    public void k() {
        androidx.concurrent.futures.c.a<c.a> aVar = this.f21490x;
        if (aVar != null) {
            aVar.c(c.a.a());
        }
        this.f21490x = null;
    }

    @Override // androidx.work.c
    public q<c.a> m() {
        return androidx.concurrent.futures.c.a(new androidx.concurrent.futures.c.InterfaceC0194c() { // from class: P2.g
            @Override // androidx.concurrent.futures.c.InterfaceC0194c
            public final Object a(androidx.concurrent.futures.c.a aVar) {
                return this.f6959a.p(aVar);
            }
        });
    }
}
