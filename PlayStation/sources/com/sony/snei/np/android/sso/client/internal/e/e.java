package com.sony.snei.np.android.sso.client.internal.e;

import Kb.d;
import Ob.o;
import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Pair;
import com.sony.snei.np.android.sso.share.service.ISsoService;
import com.sony.snei.np.android.sso.share.service.ISsoServiceResponse;
import com.sony.snei.np.android.sso.share.service.SsoServiceResponse;

/* JADX INFO: compiled from: SsoServiceSession.java */
/* JADX INFO: loaded from: classes2.dex */
public class e extends ISsoServiceResponse.Stub implements ServiceConnection {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final Context f30061w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final Intent f30062x;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private ISsoService f30058q = null;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private Pair<Bundle, Bundle> f30059u = null;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private Bundle f30060v = null;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f30064z = false;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private boolean f30057A = false;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final Object f30063y = new Object();

    public e(Context context, Intent intent) {
        this.f30061w = context;
        this.f30062x = intent;
    }

    private void E4() {
        this.f30059u = null;
        this.f30057A = false;
    }

    private void F4(Pair<Bundle, Bundle> pair) {
        this.f30059u = pair;
        this.f30057A = true;
    }

    private Pair<Bundle, Bundle> H4() {
        return this.f30059u;
    }

    private boolean J4() {
        return this.f30057A;
    }

    public void G4() {
        o.i("SsoServiceSession", "[%08X] close", Integer.valueOf(hashCode()));
        synchronized (this.f30063y) {
            try {
                if (this.f30058q != null) {
                    if (this.f30060v != null) {
                        try {
                            o.i("SsoServiceSession", "[%08X] close: Cancel incompleted service call.", Integer.valueOf(hashCode()));
                            this.f30058q.t0(this.f30060v);
                        } catch (RemoteException unused) {
                        } finally {
                            this.f30060v = null;
                        }
                    }
                    this.f30061w.unbindService(this);
                }
                this.f30058q = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    protected Intent I4() {
        return this.f30062x;
    }

    public Bundle o0(Activity activity, Intent intent) throws d {
        Pair<Bundle, Bundle> pairH4;
        try {
            o.i("SsoServiceSession", "[%08X] startServiceActivity:1", Integer.valueOf(hashCode()));
            if (activity == null) {
                throw new IllegalArgumentException();
            }
            if (intent == null) {
                throw new IllegalArgumentException();
            }
            o.i("SsoServiceSession", "[%08X] startServiceActivity:2", Integer.valueOf(hashCode()));
            synchronized (this.f30063y) {
                try {
                    E4();
                    intent.putExtra("TnA", new SsoServiceResponse(this));
                    try {
                        activity.startActivity(intent);
                        while (!J4()) {
                            this.f30063y.wait();
                        }
                        pairH4 = H4();
                    } catch (ActivityNotFoundException e10) {
                        throw new d(-2146369531, "start activity", e10);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            o.i("SsoServiceSession", "[%08X] startServiceActivity:3", Integer.valueOf(hashCode()));
            if (pairH4 != null) {
                return (Bundle) pairH4.second;
            }
            throw new d(-2146369532, "null response activity result");
        } catch (InterruptedException e11) {
            throw new d(-2146500607, "interrupted", e11);
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        o.i("SsoServiceSession", "[%08X] onServiceConnected", Integer.valueOf(hashCode()));
        synchronized (this.f30063y) {
            try {
                if (I4().getComponent().equals(componentName)) {
                    this.f30058q = ISsoService.Stub.Z(iBinder);
                }
                this.f30064z = true;
                this.f30063y.notifyAll();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        o.i("SsoServiceSession", "[%08X] onServiceDisconnected", Integer.valueOf(hashCode()));
        synchronized (this.f30063y) {
            this.f30058q = null;
            this.f30064z = true;
            this.f30063y.notifyAll();
        }
    }

    @Override // com.sony.snei.np.android.sso.share.service.ISsoServiceResponse
    public void s2(Bundle bundle, Bundle bundle2) {
        o.i("SsoServiceSession", "[%08X] onResponse", Integer.valueOf(hashCode()));
        synchronized (this.f30063y) {
            F4(new Pair<>(bundle, bundle2));
            this.f30063y.notifyAll();
        }
    }

    public Bundle v4(Bundle bundle) throws d {
        Pair<Bundle, Bundle> pairH4;
        ISsoService iSsoService;
        try {
            ISsoService iSsoService2 = this.f30058q;
            o.i("SsoServiceSession", "[%08X] invoke:1", Integer.valueOf(hashCode()));
            if (iSsoService2 == null) {
                synchronized (this.f30063y) {
                    try {
                        this.f30064z = false;
                        if (!this.f30061w.bindService(I4(), this, 1)) {
                            throw new d(-2146369535, "bindService");
                        }
                        while (!this.f30064z) {
                            this.f30063y.wait();
                        }
                        iSsoService = this.f30058q;
                        this.f30064z = false;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                iSsoService2 = iSsoService;
            }
            if (iSsoService2 == null) {
                throw new d(-2146369535, "null service");
            }
            o.i("SsoServiceSession", "[%08X] invoke:2", Integer.valueOf(hashCode()));
            Bundle bundle2 = new Bundle(bundle);
            bundle2.putParcelable("TnA", new SsoServiceResponse(this));
            synchronized (this.f30063y) {
                try {
                    this.f30064z = false;
                    this.f30060v = null;
                    E4();
                    try {
                        Bundle bundleV4 = iSsoService2.v4(bundle2);
                        if (bundleV4 == null) {
                            throw new d(-2146369534);
                        }
                        if (bundleV4.getInt("M8j", 0) == 0) {
                            throw new d(bundleV4.getInt("9qz", -2146369534), "no request id returned");
                        }
                        this.f30060v = new Bundle(bundleV4);
                        while (!this.f30064z && !J4()) {
                            this.f30063y.wait();
                        }
                        this.f30060v = null;
                        pairH4 = H4();
                    } catch (RemoteException e10) {
                        throw new d(-2146369533, "invoke", e10);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            o.i("SsoServiceSession", "[%08X] invoke:3", Integer.valueOf(hashCode()));
            if (pairH4 == null) {
                throw new d(-2146369532, "null response");
            }
            Object obj = pairH4.second;
            if (((Bundle) obj) != null) {
                return (Bundle) obj;
            }
            throw new d(-2146369532, "null response bundle");
        } catch (InterruptedException e11) {
            throw new d(-2146500607, "interrupted", e11);
        }
    }
}
