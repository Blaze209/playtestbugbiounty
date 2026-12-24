package K7;

import M7.C0860j;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;
import android.util.SparseArray;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.Queue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: com.google.android.gms:play-services-cloud-messaging@@17.2.0 */
/* JADX INFO: loaded from: classes2.dex */
final class v implements ServiceConnection {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    w f5053v;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    final /* synthetic */ B f5056y;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    int f5051q = 0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    final Messenger f5052u = new Messenger(new p011a8.f(Looper.getMainLooper(), new Handler.Callback() { // from class: K7.s
        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            int i10 = message.arg1;
            if (Log.isLoggable("MessengerIpcClient", 3)) {
                Log.d("MessengerIpcClient", "Received response to request: " + i10);
            }
            v vVar = this.f5048q;
            synchronized (vVar) {
                try {
                    y yVar = (y) vVar.f5055x.get(i10);
                    if (yVar == null) {
                        Log.w("MessengerIpcClient", "Received response for unknown request: " + i10);
                        return true;
                    }
                    vVar.f5055x.remove(i10);
                    vVar.f();
                    Bundle data = message.getData();
                    if (data.getBoolean("unsupported", false)) {
                        yVar.c(new z(4, "Not supported by GmsCore", null));
                        return true;
                    }
                    yVar.a(data);
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }));

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    final Queue f5054w = new ArrayDeque();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    final SparseArray f5055x = new SparseArray();

    /* synthetic */ v(B b10, u uVar) {
        this.f5056y = b10;
    }

    final synchronized void a(int i10, String str) {
        b(i10, str, null);
    }

    final synchronized void b(int i10, String str, Throwable th) {
        try {
            if (Log.isLoggable("MessengerIpcClient", 3)) {
                Log.d("MessengerIpcClient", "Disconnected: ".concat(String.valueOf(str)));
            }
            int i11 = this.f5051q;
            if (i11 == 0) {
                throw new IllegalStateException();
            }
            if (i11 != 1 && i11 != 2) {
                if (i11 != 3) {
                    return;
                }
                this.f5051q = 4;
                return;
            }
            if (Log.isLoggable("MessengerIpcClient", 2)) {
                Log.v("MessengerIpcClient", "Unbinding service");
            }
            this.f5051q = 4;
            S7.b.b().c(this.f5056y.f5001a, this);
            z zVar = new z(i10, str, th);
            Iterator it = this.f5054w.iterator();
            while (it.hasNext()) {
                ((y) it.next()).c(zVar);
            }
            this.f5054w.clear();
            for (int i12 = 0; i12 < this.f5055x.size(); i12++) {
                ((y) this.f5055x.valueAt(i12)).c(zVar);
            }
            this.f5055x.clear();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    final void c() {
        this.f5056y.f5002b.execute(new Runnable() { // from class: K7.p
            @Override // java.lang.Runnable
            public final void run() {
                final y yVar;
                while (true) {
                    final v vVar = this.f5045q;
                    synchronized (vVar) {
                        try {
                            if (vVar.f5051q != 2) {
                                return;
                            }
                            if (vVar.f5054w.isEmpty()) {
                                vVar.f();
                                return;
                            } else {
                                yVar = (y) vVar.f5054w.poll();
                                vVar.f5055x.put(yVar.f5059a, yVar);
                                vVar.f5056y.f5002b.schedule(new Runnable() { // from class: K7.t
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        vVar.e(yVar.f5059a);
                                    }
                                }, 30L, TimeUnit.SECONDS);
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    if (Log.isLoggable("MessengerIpcClient", 3)) {
                        Log.d("MessengerIpcClient", "Sending ".concat(String.valueOf(yVar)));
                    }
                    B b10 = vVar.f5056y;
                    Messenger messenger = vVar.f5052u;
                    int i10 = yVar.f5061c;
                    Context context = b10.f5001a;
                    Message messageObtain = Message.obtain();
                    messageObtain.what = i10;
                    messageObtain.arg1 = yVar.f5059a;
                    messageObtain.replyTo = messenger;
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("oneWay", yVar.b());
                    bundle.putString("pkg", context.getPackageName());
                    bundle.putBundle("data", yVar.f5062d);
                    messageObtain.setData(bundle);
                    try {
                        vVar.f5053v.a(messageObtain);
                    } catch (RemoteException e10) {
                        vVar.a(2, e10.getMessage());
                    }
                }
            }
        });
    }

    final synchronized void d() {
        if (this.f5051q == 1) {
            a(1, "Timed out while binding");
        }
    }

    final synchronized void e(int i10) {
        y yVar = (y) this.f5055x.get(i10);
        if (yVar != null) {
            Log.w("MessengerIpcClient", "Timing out request: " + i10);
            this.f5055x.remove(i10);
            yVar.c(new z(3, "Timed out waiting for response", null));
            f();
        }
    }

    final synchronized void f() {
        try {
            if (this.f5051q == 2 && this.f5054w.isEmpty() && this.f5055x.size() == 0) {
                if (Log.isLoggable("MessengerIpcClient", 2)) {
                    Log.v("MessengerIpcClient", "Finished handling requests, unbinding");
                }
                this.f5051q = 3;
                S7.b.b().c(this.f5056y.f5001a, this);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    final synchronized boolean g(y yVar) {
        int i10 = this.f5051q;
        if (i10 != 0) {
            if (i10 == 1) {
                this.f5054w.add(yVar);
                return true;
            }
            if (i10 != 2) {
                return false;
            }
            this.f5054w.add(yVar);
            c();
            return true;
        }
        this.f5054w.add(yVar);
        C0860j.o(this.f5051q == 0);
        if (Log.isLoggable("MessengerIpcClient", 2)) {
            Log.v("MessengerIpcClient", "Starting bind to GmsCore");
        }
        this.f5051q = 1;
        Intent intent = new Intent("com.google.android.c2dm.intent.REGISTER");
        intent.setPackage("com.google.android.gms");
        try {
            if (S7.b.b().a(this.f5056y.f5001a, intent, this, 1)) {
                this.f5056y.f5002b.schedule(new Runnable() { // from class: K7.q
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f5046q.d();
                    }
                }, 30L, TimeUnit.SECONDS);
            } else {
                a(0, "Unable to bind to service");
            }
        } catch (SecurityException e10) {
            b(0, "Unable to bind to service", e10);
        }
        return true;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, final IBinder iBinder) {
        if (Log.isLoggable("MessengerIpcClient", 2)) {
            Log.v("MessengerIpcClient", "Service connected");
        }
        this.f5056y.f5002b.execute(new Runnable() { // from class: K7.o
            @Override // java.lang.Runnable
            public final void run() {
                v vVar = this.f5043q;
                IBinder iBinder2 = iBinder;
                synchronized (vVar) {
                    if (iBinder2 == null) {
                        vVar.a(0, "Null service connection");
                        return;
                    }
                    try {
                        vVar.f5053v = new w(iBinder2);
                        vVar.f5051q = 2;
                        vVar.c();
                    } catch (RemoteException e10) {
                        vVar.a(0, e10.getMessage());
                    }
                }
            }
        });
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        if (Log.isLoggable("MessengerIpcClient", 2)) {
            Log.v("MessengerIpcClient", "Service disconnected");
        }
        this.f5056y.f5002b.execute(new Runnable() { // from class: K7.r
            @Override // java.lang.Runnable
            public final void run() {
                this.f5047q.a(2, "Service disconnected");
            }
        });
    }
}
