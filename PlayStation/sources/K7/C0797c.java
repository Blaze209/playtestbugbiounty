package K7;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.Parcelable;
import android.os.RemoteException;
import android.util.Log;
import java.io.IOException;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p213n8.AbstractC3022l;
import p213n8.C3023m;
import p213n8.C3025o;
import p213n8.InterfaceC3013c;
import p213n8.InterfaceC3016f;
import p213n8.InterfaceC3021k;

/* JADX INFO: renamed from: K7.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-cloud-messaging@@17.2.0 */
/* JADX INFO: loaded from: classes2.dex */
public class C0797c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static int f5015h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static PendingIntent f5016i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final Executor f5017j = new Executor() { // from class: K7.E
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            runnable.run();
        }
    };

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final Pattern f5018k = Pattern.compile("\\|ID\\|([^|]+)\\|:?+(.*)");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f5020b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final C f5021c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ScheduledExecutorService f5022d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Messenger f5024f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private com.google.android.gms.cloudmessaging.b f5025g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p145j0.k f5019a = new p145j0.k();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Messenger f5023e = new Messenger(new i(this, Looper.getMainLooper()));

    public C0797c(Context context) {
        this.f5020b = context;
        this.f5021c = new C(context);
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1);
        scheduledThreadPoolExecutor.setKeepAliveTime(60L, TimeUnit.SECONDS);
        scheduledThreadPoolExecutor.allowCoreThreadTimeOut(true);
        this.f5022d = scheduledThreadPoolExecutor;
    }

    static /* synthetic */ AbstractC3022l e(Bundle bundle) {
        return m(bundle) ? C3025o.f(null) : C3025o.f(bundle);
    }

    static /* bridge */ /* synthetic */ void g(C0797c c0797c, Message message) {
        if (message != null) {
            Object obj = message.obj;
            if (obj instanceof Intent) {
                Intent intent = (Intent) obj;
                intent.setExtrasClassLoader(new j());
                if (intent.hasExtra("google.messenger")) {
                    Parcelable parcelableExtra = intent.getParcelableExtra("google.messenger");
                    if (parcelableExtra instanceof com.google.android.gms.cloudmessaging.b) {
                        c0797c.f5025g = (com.google.android.gms.cloudmessaging.b) parcelableExtra;
                    }
                    if (parcelableExtra instanceof Messenger) {
                        c0797c.f5024f = (Messenger) parcelableExtra;
                    }
                }
                Intent intent2 = (Intent) message.obj;
                String action = intent2.getAction();
                if (!Objects.equals(action, "com.google.android.c2dm.intent.REGISTRATION")) {
                    if (Log.isLoggable("Rpc", 3)) {
                        Log.d("Rpc", "Unexpected response action: ".concat(String.valueOf(action)));
                        return;
                    }
                    return;
                }
                String stringExtra = intent2.getStringExtra("registration_id");
                if (stringExtra == null) {
                    stringExtra = intent2.getStringExtra("unregistered");
                }
                if (stringExtra != null) {
                    Matcher matcher = f5018k.matcher(stringExtra);
                    if (!matcher.matches()) {
                        if (Log.isLoggable("Rpc", 3)) {
                            Log.d("Rpc", "Unexpected response string: ".concat(stringExtra));
                            return;
                        }
                        return;
                    }
                    String strGroup = matcher.group(1);
                    String strGroup2 = matcher.group(2);
                    if (strGroup != null) {
                        Bundle extras = intent2.getExtras();
                        extras.putString("registration_id", strGroup2);
                        c0797c.l(strGroup, extras);
                        return;
                    }
                    return;
                }
                String stringExtra2 = intent2.getStringExtra("error");
                if (stringExtra2 == null) {
                    Log.w("Rpc", "Unexpected response, no error or registration id ".concat(String.valueOf(intent2.getExtras())));
                    return;
                }
                if (Log.isLoggable("Rpc", 3)) {
                    Log.d("Rpc", "Received InstanceID error ".concat(stringExtra2));
                }
                if (!stringExtra2.startsWith("|")) {
                    synchronized (c0797c.f5019a) {
                        for (int i10 = 0; i10 < c0797c.f5019a.getSize(); i10++) {
                            try {
                                c0797c.l((String) c0797c.f5019a.g(i10), intent2.getExtras());
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                    return;
                }
                String[] strArrSplit = stringExtra2.split("\\|");
                if (strArrSplit.length <= 2 || !Objects.equals(strArrSplit[1], "ID")) {
                    Log.w("Rpc", "Unexpected structured response ".concat(stringExtra2));
                    return;
                }
                String str = strArrSplit[2];
                String strSubstring = strArrSplit[3];
                if (strSubstring.startsWith(":")) {
                    strSubstring = strSubstring.substring(1);
                }
                c0797c.l(str, intent2.putExtra("error", strSubstring).getExtras());
                return;
            }
        }
        Log.w("Rpc", "Dropping invalid message");
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:29:0x00af  */
    private final AbstractC3022l i(Bundle bundle) {
        final String strJ = j();
        final C3023m c3023m = new C3023m();
        synchronized (this.f5019a) {
            this.f5019a.put(strJ, c3023m);
        }
        Intent intent = new Intent();
        intent.setPackage("com.google.android.gms");
        if (this.f5021c.b() == 2) {
            intent.setAction("com.google.iid.TOKEN_REQUEST");
        } else {
            intent.setAction("com.google.android.c2dm.intent.REGISTER");
        }
        intent.putExtras(bundle);
        k(this.f5020b, intent);
        intent.putExtra("kid", "|ID|" + strJ + "|");
        if (Log.isLoggable("Rpc", 3)) {
            Log.d("Rpc", "Sending ".concat(String.valueOf(intent.getExtras())));
        }
        intent.putExtra("google.messenger", this.f5023e);
        if (this.f5024f != null || this.f5025g != null) {
            Message messageObtain = Message.obtain();
            messageObtain.obj = intent;
            try {
                Messenger messenger = this.f5024f;
                if (messenger != null) {
                    messenger.send(messageObtain);
                } else {
                    this.f5025g.b(messageObtain);
                }
            } catch (RemoteException unused) {
                if (Log.isLoggable("Rpc", 3)) {
                    Log.d("Rpc", "Messenger failed, fallback to startService");
                }
                if (this.f5021c.b() == 2) {
                    this.f5020b.sendBroadcast(intent);
                } else {
                    this.f5020b.startService(intent);
                }
            }
        } else if (this.f5021c.b() == 2) {
            this.f5020b.sendBroadcast(intent);
        } else {
            this.f5020b.startService(intent);
        }
        final ScheduledFuture<?> scheduledFutureSchedule = this.f5022d.schedule(new Runnable() { // from class: K7.g
            @Override // java.lang.Runnable
            public final void run() {
                if (c3023m.d(new IOException("TIMEOUT"))) {
                    Log.w("Rpc", "No response");
                }
            }
        }, 30L, TimeUnit.SECONDS);
        c3023m.a().b(f5017j, new InterfaceC3016f() { // from class: K7.h
            @Override // p213n8.InterfaceC3016f
            public final void a(AbstractC3022l abstractC3022l) {
                this.f5029a.h(strJ, scheduledFutureSchedule, abstractC3022l);
            }
        });
        return c3023m.a();
    }

    private static synchronized String j() {
        int i10;
        i10 = f5015h;
        f5015h = i10 + 1;
        return Integer.toString(i10);
    }

    private static synchronized void k(Context context, Intent intent) {
        try {
            if (f5016i == null) {
                Intent intent2 = new Intent();
                intent2.setPackage("com.google.example.invalidpackage");
                f5016i = PendingIntent.getBroadcast(context, 0, intent2, p011a8.a.f13390a);
            }
            intent.putExtra("app", f5016i);
        } catch (Throwable th) {
            throw th;
        }
    }

    private final void l(String str, Bundle bundle) {
        synchronized (this.f5019a) {
            try {
                C3023m c3023m = (C3023m) this.f5019a.remove(str);
                if (c3023m != null) {
                    c3023m.c(bundle);
                    return;
                }
                Log.w("Rpc", "Missing callback for " + str);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static boolean m(Bundle bundle) {
        return bundle != null && bundle.containsKey("google.messenger");
    }

    public AbstractC3022l<C0795a> a() {
        return this.f5021c.a() >= 241100000 ? B.b(this.f5020b).d(5, Bundle.EMPTY).h(f5017j, new InterfaceC3013c() { // from class: K7.f
            @Override // p213n8.InterfaceC3013c
            public final Object a(AbstractC3022l abstractC3022l) {
                Intent intent = (Intent) ((Bundle) abstractC3022l.k()).getParcelable("notification_data");
                if (intent != null) {
                    return new C0795a(intent);
                }
                return null;
            }
        }) : C3025o.e(new IOException("SERVICE_NOT_AVAILABLE"));
    }

    public AbstractC3022l<Void> b(C0795a c0795a) {
        if (this.f5021c.a() < 233700000) {
            return C3025o.e(new IOException("SERVICE_NOT_AVAILABLE"));
        }
        Bundle bundle = new Bundle();
        bundle.putString("google.message_id", c0795a.p());
        Integer numR = c0795a.r();
        if (numR != null) {
            bundle.putInt("google.product_id", numR.intValue());
        }
        return B.b(this.f5020b).c(3, bundle);
    }

    public AbstractC3022l<Bundle> c(final Bundle bundle) {
        if (this.f5021c.a() < 12000000) {
            return this.f5021c.b() != 0 ? i(bundle).i(f5017j, new InterfaceC3013c() { // from class: K7.F
                @Override // p213n8.InterfaceC3013c
                public final Object a(AbstractC3022l abstractC3022l) {
                    return this.f5010a.f(bundle, abstractC3022l);
                }
            }) : C3025o.e(new IOException("MISSING_INSTANCEID_SERVICE"));
        }
        return B.b(this.f5020b).d(1, bundle).h(f5017j, new InterfaceC3013c() { // from class: K7.e
            @Override // p213n8.InterfaceC3013c
            public final Object a(AbstractC3022l abstractC3022l) throws IOException {
                if (abstractC3022l.o()) {
                    return (Bundle) abstractC3022l.k();
                }
                if (Log.isLoggable("Rpc", 3)) {
                    Log.d("Rpc", "Error making request: ".concat(String.valueOf(abstractC3022l.j())));
                }
                throw new IOException("SERVICE_NOT_AVAILABLE", abstractC3022l.j());
            }
        });
    }

    public AbstractC3022l<Void> d(boolean z10) {
        if (this.f5021c.a() < 241100000) {
            return C3025o.e(new IOException("SERVICE_NOT_AVAILABLE"));
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("proxy_retention", z10);
        return B.b(this.f5020b).c(4, bundle);
    }

    final /* synthetic */ AbstractC3022l f(Bundle bundle, AbstractC3022l abstractC3022l) {
        return (abstractC3022l.o() && m((Bundle) abstractC3022l.k())) ? i(bundle).p(f5017j, new InterfaceC3021k() { // from class: K7.D
            @Override // p213n8.InterfaceC3021k
            public final AbstractC3022l a(Object obj) {
                return C0797c.e((Bundle) obj);
            }
        }) : abstractC3022l;
    }

    final /* synthetic */ void h(String str, ScheduledFuture scheduledFuture, AbstractC3022l abstractC3022l) {
        synchronized (this.f5019a) {
            this.f5019a.remove(str);
        }
        scheduledFuture.cancel(false);
    }
}
