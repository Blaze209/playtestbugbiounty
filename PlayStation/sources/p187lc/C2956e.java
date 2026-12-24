package p187lc;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: renamed from: lc.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BranchActivityLifecycleObserver.java */
/* JADX INFO: loaded from: classes2.dex */
class C2956e implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f39437q = 0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private Set<String> f39438u = new HashSet();

    C2956e() {
    }

    boolean a() {
        C2955d c2955dV = C2955d.V();
        if (c2955dV == null || c2955dV.P() == null) {
            return false;
        }
        return this.f39438u.contains(c2955dV.P().toString());
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        C2961j.i("onActivityCreated, activity = " + activity);
        C2955d c2955dV = C2955d.V();
        if (c2955dV == null) {
            return;
        }
        c2955dV.J0(C2955d.k.PENDING);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        C2961j.i("onActivityDestroyed, activity = " + activity);
        C2955d c2955dV = C2955d.V();
        if (c2955dV == null) {
            return;
        }
        if (c2955dV.P() == activity) {
            c2955dV.f39412n.clear();
        }
        this.f39438u.remove(activity.toString());
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        C2961j.i("onActivityPaused, activity = " + activity);
        C2955d c2955dV = C2955d.V();
        if (c2955dV == null || c2955dV.d0() == null) {
            return;
        }
        c2955dV.d0().p(true);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        C2961j.i("onActivityResumed, activity = " + activity);
        C2955d c2955dV = C2955d.V();
        if (c2955dV == null) {
            return;
        }
        if (!C2955d.l()) {
            c2955dV.u0(activity);
        }
        if (c2955dV.T() == C2955d.n.UNINITIALISED && !C2955d.f39383B) {
            if (C2955d.Z() == null) {
                C2961j.i("initializing session on user's behalf (onActivityResumed called but SESSION_STATE = UNINITIALISED)");
                C2955d.B0(activity).c(true).b();
            } else {
                C2961j.i("onActivityResumed called and SESSION_STATE = UNINITIALISED, however this is a " + C2955d.Z() + " plugin, so we are NOT initializing session on user's behalf");
            }
        }
        this.f39438u.add(activity.toString());
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        C2961j.i("onActivityStarted, activity = " + activity);
        C2955d c2955dV = C2955d.V();
        if (c2955dV == null) {
            return;
        }
        c2955dV.f39412n = new WeakReference<>(activity);
        c2955dV.J0(C2955d.k.PENDING);
        this.f39437q++;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        C2961j.i("onActivityStopped, activity = " + activity);
        C2955d c2955dV = C2955d.V();
        if (c2955dV == null) {
            return;
        }
        int i10 = this.f39437q - 1;
        this.f39437q = i10;
        if (i10 < 1) {
            c2955dV.I0(false);
            c2955dV.u();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }
}
