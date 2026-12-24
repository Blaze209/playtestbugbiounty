package M3;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import com.google.android.finsky.externalreferrer.IGetInstallReferrerService;
import java.util.List;

/* JADX INFO: compiled from: InstallReferrerClientImpl.java */
/* JADX INFO: loaded from: classes.dex */
class b extends M3.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f5868a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f5869b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private IGetInstallReferrerService f5870c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ServiceConnection f5871d;

    /* JADX INFO: renamed from: M3.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: InstallReferrerClientImpl.java */
    private final class ServiceConnectionC0083b implements ServiceConnection {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final c f5872q;

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            N3.a.a("InstallReferrerClient", "Install Referrer service connected.");
            b.this.f5870c = IGetInstallReferrerService.Stub.h0(iBinder);
            b.this.f5868a = 2;
            this.f5872q.a(0);
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            N3.a.b("InstallReferrerClient", "Install Referrer service disconnected.");
            b.this.f5870c = null;
            b.this.f5868a = 0;
            this.f5872q.b();
        }

        private ServiceConnectionC0083b(c cVar) {
            if (cVar == null) {
                throw new RuntimeException("Please specify a listener to know when setup is done.");
            }
            this.f5872q = cVar;
        }
    }

    public b(Context context) {
        this.f5869b = context.getApplicationContext();
    }

    private boolean g() {
        try {
            return this.f5869b.getPackageManager().getPackageInfo("com.android.vending", 128).versionCode >= 80837300;
        } catch (PackageManager.NameNotFoundException unused) {
        }
    }

    @Override // M3.a
    public void a() {
        this.f5868a = 3;
        if (this.f5871d != null) {
            N3.a.a("InstallReferrerClient", "Unbinding from service.");
            this.f5869b.unbindService(this.f5871d);
            this.f5871d = null;
        }
        this.f5870c = null;
    }

    @Override // M3.a
    public d b() throws RemoteException {
        if (!h()) {
            throw new IllegalStateException("Service not connected. Please start a connection before using the service.");
        }
        Bundle bundle = new Bundle();
        bundle.putString("package_name", this.f5869b.getPackageName());
        try {
            return new d(this.f5870c.E1(bundle));
        } catch (RemoteException e10) {
            N3.a.b("InstallReferrerClient", "RemoteException getting install referrer information");
            this.f5868a = 0;
            throw e10;
        }
    }

    @Override // M3.a
    public void d(c cVar) {
        ServiceInfo serviceInfo;
        if (h()) {
            N3.a.a("InstallReferrerClient", "Service connection is valid. No need to re-initialize.");
            cVar.a(0);
            return;
        }
        int i10 = this.f5868a;
        if (i10 == 1) {
            N3.a.b("InstallReferrerClient", "Client is already in the process of connecting to the service.");
            cVar.a(3);
            return;
        }
        if (i10 == 3) {
            N3.a.b("InstallReferrerClient", "Client was already closed and can't be reused. Please create another instance.");
            cVar.a(3);
            return;
        }
        N3.a.a("InstallReferrerClient", "Starting install referrer service setup.");
        Intent intent = new Intent("com.google.android.finsky.BIND_GET_INSTALL_REFERRER_SERVICE");
        intent.setComponent(new ComponentName("com.android.vending", "com.google.android.finsky.externalreferrer.GetInstallReferrerService"));
        List<ResolveInfo> listQueryIntentServices = this.f5869b.getPackageManager().queryIntentServices(intent, 0);
        if (listQueryIntentServices == null || listQueryIntentServices.isEmpty() || (serviceInfo = listQueryIntentServices.get(0).serviceInfo) == null) {
            this.f5868a = 0;
            N3.a.a("InstallReferrerClient", "Install Referrer service unavailable on device.");
            cVar.a(2);
            return;
        }
        String str = serviceInfo.packageName;
        String str2 = serviceInfo.name;
        if (!"com.android.vending".equals(str) || str2 == null || !g()) {
            N3.a.b("InstallReferrerClient", "Play Store missing or incompatible. Version 8.3.73 or later required.");
            this.f5868a = 0;
            cVar.a(2);
            return;
        }
        Intent intent2 = new Intent(intent);
        ServiceConnectionC0083b serviceConnectionC0083b = new ServiceConnectionC0083b(cVar);
        this.f5871d = serviceConnectionC0083b;
        try {
            if (this.f5869b.bindService(intent2, serviceConnectionC0083b, 1)) {
                N3.a.a("InstallReferrerClient", "Service was bonded successfully.");
                return;
            }
            N3.a.b("InstallReferrerClient", "Connection to service is blocked.");
            this.f5868a = 0;
            cVar.a(1);
        } catch (SecurityException unused) {
            N3.a.b("InstallReferrerClient", "No permission to connect to service.");
            this.f5868a = 0;
            cVar.a(4);
        }
    }

    public boolean h() {
        return (this.f5868a != 2 || this.f5870c == null || this.f5871d == null) ? false : true;
    }
}
