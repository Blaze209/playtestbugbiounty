package androidx.work.impl.foreground;

import G2.e;
import G2.i;
import I2.c;
import I2.d;
import L2.WorkGenerationalId;
import L2.u;
import L2.x;
import android.app.Notification;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.text.TextUtils;
import androidx.work.impl.E;
import androidx.work.impl.InterfaceC1704e;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

/* JADX INFO: compiled from: SystemForegroundDispatcher.java */
/* JADX INFO: loaded from: classes.dex */
public class b implements c, InterfaceC1704e {

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    static final String f21362D = i.i("SystemFgDispatcher");

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    final Set<u> f21363A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    final d f21364B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private InterfaceC0267b f21365C;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Context f21366q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private E f21367u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final N2.b f21368v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    final Object f21369w = new Object();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    WorkGenerationalId f21370x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    final Map<WorkGenerationalId, e> f21371y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    final Map<WorkGenerationalId, u> f21372z;

    /* JADX INFO: compiled from: SystemForegroundDispatcher.java */
    class a implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ String f21373q;

        a(String str) {
            this.f21373q = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            u uVarH = b.this.f21367u.s().h(this.f21373q);
            if (uVarH == null || !uVarH.h()) {
                return;
            }
            synchronized (b.this.f21369w) {
                b.this.f21372z.put(x.a(uVarH), uVarH);
                b.this.f21363A.add(uVarH);
                b bVar = b.this;
                bVar.f21364B.a(bVar.f21363A);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.work.impl.foreground.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: SystemForegroundDispatcher.java */
    interface InterfaceC0267b {
        void b(int i10, int i11, Notification notification);

        void c(int i10, Notification notification);

        void d(int i10);

        void stop();
    }

    b(Context context) {
        this.f21366q = context;
        E eQ = E.q(context);
        this.f21367u = eQ;
        this.f21368v = eQ.w();
        this.f21370x = null;
        this.f21371y = new LinkedHashMap();
        this.f21363A = new HashSet();
        this.f21372z = new HashMap();
        this.f21364B = new I2.e(this.f21367u.u(), this);
        this.f21367u.s().g(this);
    }

    public static Intent d(Context context, WorkGenerationalId workGenerationalId, e eVar) {
        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
        intent.setAction("ACTION_NOTIFY");
        intent.putExtra("KEY_NOTIFICATION_ID", eVar.c());
        intent.putExtra("KEY_FOREGROUND_SERVICE_TYPE", eVar.a());
        intent.putExtra("KEY_NOTIFICATION", eVar.b());
        intent.putExtra("KEY_WORKSPEC_ID", workGenerationalId.getWorkSpecId());
        intent.putExtra("KEY_GENERATION", workGenerationalId.getGeneration());
        return intent;
    }

    public static Intent f(Context context, WorkGenerationalId workGenerationalId, e eVar) {
        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
        intent.setAction("ACTION_START_FOREGROUND");
        intent.putExtra("KEY_WORKSPEC_ID", workGenerationalId.getWorkSpecId());
        intent.putExtra("KEY_GENERATION", workGenerationalId.getGeneration());
        intent.putExtra("KEY_NOTIFICATION_ID", eVar.c());
        intent.putExtra("KEY_FOREGROUND_SERVICE_TYPE", eVar.a());
        intent.putExtra("KEY_NOTIFICATION", eVar.b());
        return intent;
    }

    public static Intent g(Context context) {
        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
        intent.setAction("ACTION_STOP_FOREGROUND");
        return intent;
    }

    private void h(Intent intent) {
        i.e().f(f21362D, "Stopping foreground work for " + intent);
        String stringExtra = intent.getStringExtra("KEY_WORKSPEC_ID");
        if (stringExtra == null || TextUtils.isEmpty(stringExtra)) {
            return;
        }
        this.f21367u.k(UUID.fromString(stringExtra));
    }

    private void i(Intent intent) {
        int iA = 0;
        int intExtra = intent.getIntExtra("KEY_NOTIFICATION_ID", 0);
        int intExtra2 = intent.getIntExtra("KEY_FOREGROUND_SERVICE_TYPE", 0);
        String stringExtra = intent.getStringExtra("KEY_WORKSPEC_ID");
        WorkGenerationalId workGenerationalId = new WorkGenerationalId(stringExtra, intent.getIntExtra("KEY_GENERATION", 0));
        Notification notification = (Notification) intent.getParcelableExtra("KEY_NOTIFICATION");
        i.e().a(f21362D, "Notifying with (id:" + intExtra + ", workSpecId: " + stringExtra + ", notificationType :" + intExtra2 + ")");
        if (notification == null || this.f21365C == null) {
            return;
        }
        this.f21371y.put(workGenerationalId, new e(intExtra, notification, intExtra2));
        if (this.f21370x == null) {
            this.f21370x = workGenerationalId;
            this.f21365C.b(intExtra, intExtra2, notification);
            return;
        }
        this.f21365C.c(intExtra, notification);
        if (intExtra2 == 0 || Build.VERSION.SDK_INT < 29) {
            return;
        }
        Iterator<Map.Entry<WorkGenerationalId, e>> it = this.f21371y.entrySet().iterator();
        while (it.hasNext()) {
            iA |= it.next().getValue().a();
        }
        e eVar = this.f21371y.get(this.f21370x);
        if (eVar != null) {
            this.f21365C.b(eVar.c(), iA, eVar.b());
        }
    }

    private void j(Intent intent) {
        i.e().f(f21362D, "Started foreground service " + intent);
        this.f21368v.c(new a(intent.getStringExtra("KEY_WORKSPEC_ID")));
    }

    @Override // androidx.work.impl.InterfaceC1704e
    /* JADX INFO: renamed from: a */
    public void l(WorkGenerationalId workGenerationalId, boolean z10) {
        Map.Entry<WorkGenerationalId, e> entry;
        synchronized (this.f21369w) {
            try {
                u uVarRemove = this.f21372z.remove(workGenerationalId);
                if (uVarRemove != null ? this.f21363A.remove(uVarRemove) : false) {
                    this.f21364B.a(this.f21363A);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        e eVarRemove = this.f21371y.remove(workGenerationalId);
        if (workGenerationalId.equals(this.f21370x) && this.f21371y.size() > 0) {
            Iterator<Map.Entry<WorkGenerationalId, e>> it = this.f21371y.entrySet().iterator();
            Map.Entry<WorkGenerationalId, e> next = it.next();
            while (true) {
                entry = next;
                if (!it.hasNext()) {
                    break;
                } else {
                    next = it.next();
                }
            }
            this.f21370x = entry.getKey();
            if (this.f21365C != null) {
                e value = entry.getValue();
                this.f21365C.b(value.c(), value.a(), value.b());
                this.f21365C.d(value.c());
            }
        }
        InterfaceC0267b interfaceC0267b = this.f21365C;
        if (eVarRemove == null || interfaceC0267b == null) {
            return;
        }
        i.e().a(f21362D, "Removing Notification (id: " + eVarRemove.c() + ", workSpecId: " + workGenerationalId + ", notificationType: " + eVarRemove.a());
        interfaceC0267b.d(eVarRemove.c());
    }

    @Override // I2.c
    public void b(List<u> list) {
        if (list.isEmpty()) {
            return;
        }
        for (u uVar : list) {
            String str = uVar.id;
            i.e().a(f21362D, "Constraints unmet for WorkSpec " + str);
            this.f21367u.D(x.a(uVar));
        }
    }

    void k(Intent intent) {
        i.e().f(f21362D, "Stopping foreground service");
        InterfaceC0267b interfaceC0267b = this.f21365C;
        if (interfaceC0267b != null) {
            interfaceC0267b.stop();
        }
    }

    void l() {
        this.f21365C = null;
        synchronized (this.f21369w) {
            this.f21364B.reset();
        }
        this.f21367u.s().n(this);
    }

    void m(Intent intent) {
        String action = intent.getAction();
        if ("ACTION_START_FOREGROUND".equals(action)) {
            j(intent);
            i(intent);
        } else if ("ACTION_NOTIFY".equals(action)) {
            i(intent);
        } else if ("ACTION_CANCEL_WORK".equals(action)) {
            h(intent);
        } else if ("ACTION_STOP_FOREGROUND".equals(action)) {
            k(intent);
        }
    }

    void n(InterfaceC0267b interfaceC0267b) {
        if (this.f21365C != null) {
            i.e().c(f21362D, "A callback already exists.");
        } else {
            this.f21365C = interfaceC0267b;
        }
    }

    @Override // I2.c
    public void e(List<u> list) {
    }
}
