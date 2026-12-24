package com.bugsnag.android;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Process;
import app.notifee.core.event.BlockStateEvent;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import p277rc.C3181o;

/* JADX INFO: compiled from: AnrDetailsCollector.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000  2\u00020\u0001:\u0001 B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\t\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\u0010\u001a\u0004\u0018\u00010\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\r\u001a\u00020\fH\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0012\u001a\u00020\u0011H\u0000¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001e\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"Lcom/bugsnag/android/AnrDetailsCollector;", "", "<init>", "()V", "Landroid/content/Context;", "ctx", "Landroid/app/ActivityManager$ProcessErrorStateInfo;", "collectAnrDetails$bugsnag_plugin_android_anr_release", "(Landroid/content/Context;)Landroid/app/ActivityManager$ProcessErrorStateInfo;", "collectAnrDetails", "Landroid/app/ActivityManager;", "am", "", "pid", "captureProcessErrorState$bugsnag_plugin_android_anr_release", "(Landroid/app/ActivityManager;I)Landroid/app/ActivityManager$ProcessErrorStateInfo;", "captureProcessErrorState", "Lcom/bugsnag/android/Event;", "event", "anrState", "Lqc/E;", "addErrorStateInfo$bugsnag_plugin_android_anr_release", "(Lcom/bugsnag/android/Event;Landroid/app/ActivityManager$ProcessErrorStateInfo;)V", "addErrorStateInfo", "Lcom/bugsnag/android/Client;", "client", "collectAnrErrorDetails$bugsnag_plugin_android_anr_release", "(Lcom/bugsnag/android/Client;Lcom/bugsnag/android/Event;)V", "collectAnrErrorDetails", "Landroid/os/HandlerThread;", "handlerThread", "Landroid/os/HandlerThread;", "Companion", "bugsnag-plugin-android-anr_release"}, k = 1, mv = {1, BlockStateEvent.TYPE_CHANNEL_BLOCKED, 1}, xi = 48)
public final class AnrDetailsCollector {
    private static final long INFO_POLL_THRESHOLD_MS = 100;
    private static final int MAX_ATTEMPTS = 300;
    private final HandlerThread handlerThread;

    public AnrDetailsCollector() {
        HandlerThread handlerThread = new HandlerThread("bugsnag-anr-collector");
        this.handlerThread = handlerThread;
        handlerThread.start();
    }

    public final void addErrorStateInfo$bugsnag_plugin_android_anr_release(Event event, ActivityManager.ProcessErrorStateInfo anrState) {
        String strD = anrState.shortMsg;
        if (event.getErrors().isEmpty()) {
            return;
        }
        Error error = event.getErrors().get(0);
        if (Zd.l.H(strD, "ANR", false, 2, null)) {
            strD = Zd.l.D(strD, "ANR", "", false, 4, null);
        }
        error.setErrorMessage(strD);
    }

    public final ActivityManager.ProcessErrorStateInfo captureProcessErrorState$bugsnag_plugin_android_anr_release(ActivityManager am, int pid) {
        List<ActivityManager.ProcessErrorStateInfo> processesInErrorState;
        Object next;
        if (am == null) {
            processesInErrorState = null;
        } else {
            try {
                processesInErrorState = am.getProcessesInErrorState();
            } catch (RuntimeException unused) {
                return null;
            }
        }
        if (processesInErrorState == null) {
            processesInErrorState = C3181o.l();
        }
        Iterator<T> it = processesInErrorState.iterator();
        while (it.hasNext()) {
            next = it.next();
            if (((ActivityManager.ProcessErrorStateInfo) next).pid == pid) {
                return (ActivityManager.ProcessErrorStateInfo) next;
            }
        }
        next = null;
        return (ActivityManager.ProcessErrorStateInfo) next;
    }

    public final ActivityManager.ProcessErrorStateInfo collectAnrDetails$bugsnag_plugin_android_anr_release(Context ctx) {
        Object objB;
        try {
            p262qc.o.Companion companion = p262qc.o.INSTANCE;
            Object systemService = ctx.getSystemService("activity");
            objB = p262qc.o.b(systemService instanceof ActivityManager ? (ActivityManager) systemService : null);
        } catch (Throwable th) {
            p262qc.o.Companion companion2 = p262qc.o.INSTANCE;
            objB = p262qc.o.b(p262qc.p.a(th));
        }
        return captureProcessErrorState$bugsnag_plugin_android_anr_release((ActivityManager) (p262qc.o.f(objB) ? null : objB), Process.myPid());
    }

    public final void collectAnrErrorDetails$bugsnag_plugin_android_anr_release(final Client client, final Event event) {
        final Handler handler = new Handler(this.handlerThread.getLooper());
        final AtomicInteger atomicInteger = new AtomicInteger();
        handler.post(new Runnable() { // from class: com.bugsnag.android.AnrDetailsCollector$collectAnrErrorDetails$1
            @Override // java.lang.Runnable
            public void run() {
                ActivityManager.ProcessErrorStateInfo processErrorStateInfoCollectAnrDetails$bugsnag_plugin_android_anr_release = this.this$0.collectAnrDetails$bugsnag_plugin_android_anr_release(client.appContext);
                if (processErrorStateInfoCollectAnrDetails$bugsnag_plugin_android_anr_release != null) {
                    this.this$0.addErrorStateInfo$bugsnag_plugin_android_anr_release(event, processErrorStateInfoCollectAnrDetails$bugsnag_plugin_android_anr_release);
                    client.populateAndNotifyAndroidEvent(event, null);
                } else if (atomicInteger.getAndIncrement() < 300) {
                    handler.postDelayed(this, 100L);
                }
            }
        });
    }
}
