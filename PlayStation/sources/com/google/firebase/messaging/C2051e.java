package com.google.firebase.messaging;

import android.app.ActivityManager;
import android.app.KeyguardManager;
import android.app.NotificationManager;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Process;
import android.os.SystemClock;
import android.util.Log;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import p213n8.C3025o;

/* JADX INFO: renamed from: com.google.firebase.messaging.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DisplayNotification.java */
/* JADX INFO: loaded from: classes2.dex */
class C2051e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ExecutorService f28790a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f28791b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final L f28792c;

    public C2051e(Context context, L l10, ExecutorService executorService) {
        this.f28790a = executorService;
        this.f28791b = context;
        this.f28792c = l10;
    }

    private boolean b() {
        if (((KeyguardManager) this.f28791b.getSystemService("keyguard")).inKeyguardRestrictedInputMode()) {
            return false;
        }
        if (!T7.l.f()) {
            SystemClock.sleep(10L);
        }
        int iMyPid = Process.myPid();
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) this.f28791b.getSystemService("activity")).getRunningAppProcesses();
        if (runningAppProcesses == null) {
            return false;
        }
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
            if (runningAppProcessInfo.pid == iMyPid) {
                return runningAppProcessInfo.importance == 100;
            }
        }
        return false;
    }

    private void c(C2049c.a aVar) {
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Showing notification");
        }
        ((NotificationManager) this.f28791b.getSystemService("notification")).notify(aVar.f28777b, aVar.f28778c, aVar.f28776a.d());
    }

    private H d() {
        H hT = H.t(this.f28792c.p("gcm.n.image"));
        if (hT != null) {
            hT.I(this.f28790a);
        }
        return hT;
    }

    private void e(androidx.core.app.m.e eVar, H h10) {
        if (h10 == null) {
            return;
        }
        try {
            Bitmap bitmap = (Bitmap) C3025o.b(h10.A(), 5L, TimeUnit.SECONDS);
            eVar.C(bitmap);
            eVar.R(new androidx.core.app.m.b().n(bitmap).m(null));
        } catch (InterruptedException unused) {
            Log.w("FirebaseMessaging", "Interrupted while downloading image, showing notification without it");
            h10.close();
            Thread.currentThread().interrupt();
        } catch (ExecutionException e10) {
            Log.w("FirebaseMessaging", "Failed to download image: " + e10.getCause());
        } catch (TimeoutException unused2) {
            Log.w("FirebaseMessaging", "Failed to download image in time, showing notification without it");
            h10.close();
        }
    }

    boolean a() {
        if (this.f28792c.a("gcm.n.noui")) {
            return true;
        }
        if (b()) {
            return false;
        }
        H hD = d();
        C2049c.a aVarE = C2049c.e(this.f28791b, this.f28792c);
        e(aVarE.f28776a, hD);
        c(aVarE);
        return true;
    }
}
