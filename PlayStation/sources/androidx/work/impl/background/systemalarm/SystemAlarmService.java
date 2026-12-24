package androidx.work.impl.background.systemalarm;

import G2.i;
import M2.x;
import android.content.Intent;
import androidx.p018lifecycle.r;

/* JADX INFO: loaded from: classes.dex */
public class SystemAlarmService extends r implements g.c {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final String f21286w = i.i("SystemAlarmService");

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private g f21287u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f21288v;

    private void e() {
        g gVar = new g(this);
        this.f21287u = gVar;
        gVar.l(this);
    }

    @Override // androidx.work.impl.background.systemalarm.g.c
    public void a() {
        this.f21288v = true;
        i.e().a(f21286w, "All commands completed in dispatcher");
        x.a();
        stopSelf();
    }

    @Override // androidx.p018lifecycle.r, android.app.Service
    public void onCreate() {
        super.onCreate();
        e();
        this.f21288v = false;
    }

    @Override // androidx.p018lifecycle.r, android.app.Service
    public void onDestroy() {
        super.onDestroy();
        this.f21288v = true;
        this.f21287u.j();
    }

    @Override // androidx.p018lifecycle.r, android.app.Service
    public int onStartCommand(Intent intent, int i10, int i11) {
        super.onStartCommand(intent, i10, i11);
        if (this.f21288v) {
            i.e().f(f21286w, "Re-initializing SystemAlarmDispatcher after a request to shut-down.");
            this.f21287u.j();
            e();
            this.f21288v = false;
        }
        if (intent == null) {
            return 3;
        }
        this.f21287u.b(intent, i11);
        return 3;
    }
}
