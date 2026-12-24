package p187lc;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: ServerRequestQueue.java */
/* JADX INFO: loaded from: classes2.dex */
public class H {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static H f39270g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Object f39271h = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private SharedPreferences f39272a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private SharedPreferences.Editor f39273b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<C> f39274c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Semaphore f39275d = new Semaphore(1);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f39276e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final ConcurrentHashMap<String, String> f39277f = new ConcurrentHashMap<>();

    /* JADX INFO: compiled from: ServerRequestQueue.java */
    class a implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ CountDownLatch f39278q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ int f39279u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ b f39280v;

        a(CountDownLatch countDownLatch, int i10, b bVar) {
            this.f39278q = countDownLatch;
            this.f39279u = i10;
            this.f39280v = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            H.this.c(this.f39278q, this.f39279u, this.f39280v);
        }
    }

    /* JADX INFO: compiled from: ServerRequestQueue.java */
    private class b extends AbstractAsyncTaskC2957f<Void, Void, K> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        C f39282a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final CountDownLatch f39283b;

        /* JADX INFO: compiled from: ServerRequestQueue.java */
        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                H.this.w("onPostExecuteInner");
            }
        }

        public b(C c10, CountDownLatch countDownLatch) {
            this.f39282a = c10;
            this.f39283b = countDownLatch;
        }

        private void f(K k10) {
            boolean z10;
            C2961j.i("onRequestSuccess " + k10);
            JSONObject jSONObjectC = k10.c();
            if (jSONObjectC == null) {
                this.f39282a.o(500, "Null response json.");
            }
            C c10 = this.f39282a;
            if ((c10 instanceof D) && jSONObjectC != null) {
                try {
                    C2955d.V().f39407i.put(((D) c10).R(), jSONObjectC.getString("url"));
                } catch (JSONException e10) {
                    C2961j.j("Caught JSONException " + e10.getMessage());
                }
            }
            if (this.f39282a instanceof F) {
                if (!C2955d.V().p0() && jSONObjectC != null) {
                    try {
                        v vVar = v.SessionID;
                        boolean z11 = true;
                        if (jSONObjectC.has(vVar.d())) {
                            C2955d.V().f39401c.P0(jSONObjectC.getString(vVar.d()));
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        v vVar2 = v.RandomizedBundleToken;
                        if (jSONObjectC.has(vVar2.d())) {
                            String string = jSONObjectC.getString(vVar2.d());
                            if (!C2955d.V().f39401c.L().equals(string)) {
                                C2955d.V().f39407i.clear();
                                C2955d.V().f39401c.K0(string);
                                z10 = true;
                            }
                        }
                        v vVar3 = v.RandomizedDeviceToken;
                        if (jSONObjectC.has(vVar3.d())) {
                            C2955d.V().f39401c.L0(jSONObjectC.getString(vVar3.d()));
                        } else {
                            z11 = z10;
                        }
                        if (z11) {
                            H.this.B();
                        }
                    } catch (JSONException e11) {
                        C2961j.j("Caught JSONException " + e11.getMessage());
                    }
                }
                if (this.f39282a instanceof F) {
                    C2955d.V().H0(C2955d.n.INITIALISED);
                    C2955d.V().n();
                    if (C2955d.V().f39414p != null) {
                        C2955d.V().f39414p.countDown();
                    }
                    if (C2955d.V().f39413o != null) {
                        C2955d.V().f39413o.countDown();
                    }
                }
            }
            if (jSONObjectC != null) {
                this.f39282a.w(k10, C2955d.V());
                H.this.x(this.f39282a);
            } else if (this.f39282a.G()) {
                this.f39282a.c();
            } else {
                H.this.x(this.f39282a);
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public K doInBackground(Void... voidArr) {
            K kF;
            this.f39282a.d();
            if (C2955d.V().e0().c() && !this.f39282a.y()) {
                return new K(this.f39282a.m(), -117, "", "");
            }
            String strQ = C2955d.V().f39401c.q();
            if (this.f39282a.q()) {
                kF = C2955d.V().O().e(this.f39282a.n(), this.f39282a.j(), this.f39282a.m(), strQ);
            } else {
                C2961j.i("Beginning rest post for " + this.f39282a);
                kF = C2955d.V().O().f(this.f39282a.l(H.this.f39277f), this.f39282a.n(), this.f39282a.m(), strQ);
            }
            CountDownLatch countDownLatch = this.f39283b;
            if (countDownLatch != null) {
                countDownLatch.countDown();
            }
            return kF;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(K k10) {
            super.onPostExecute(k10);
            d(k10);
        }

        void d(K k10) {
            C2961j.i("onPostExecuteInner " + this + " " + k10);
            CountDownLatch countDownLatch = this.f39283b;
            if (countDownLatch != null) {
                countDownLatch.countDown();
            }
            if (k10 == null) {
                this.f39282a.o(-116, "Null response.");
                return;
            }
            int iD = k10.d();
            if (iD == 200) {
                f(k10);
            } else {
                e(k10, iD);
            }
            H.this.f39276e = 0;
            new Handler(Looper.getMainLooper()).post(new a());
        }

        /* JADX WARN: Code duplicated, block: B:14:0x004d  */
        /* JADX WARN: Instruction removed from duplicated block: B:14:0x004d, please report this as an issue */
        void e(K k10, int i10) {
            C2961j.i("onRequestFailed " + k10.b());
            if ((this.f39282a instanceof F) && "bnc_no_value".equals(C2955d.V().f39401c.V())) {
                C2955d.V().H0(C2955d.n.UNINITIALISED);
            }
            if (i10 == 400 || i10 == 409) {
                C c10 = this.f39282a;
                if (c10 instanceof D) {
                    ((D) c10).T();
                } else {
                    H.this.f39276e = 0;
                    this.f39282a.o(i10, k10.a() + " " + k10.b());
                }
            } else {
                H.this.f39276e = 0;
                this.f39282a.o(i10, k10.a() + " " + k10.b());
            }
            if ((400 > i10 || i10 > 451) && i10 != -117 && this.f39282a.G() && this.f39282a.f39248h < C2955d.V().f39401c.J()) {
                this.f39282a.c();
            } else {
                C2955d.V().f39406h.x(this.f39282a);
            }
            this.f39282a.f39248h++;
        }

        @Override // android.os.AsyncTask
        protected void onPreExecute() {
            super.onPreExecute();
            this.f39282a.u();
            this.f39282a.e();
        }
    }

    @SuppressLint({"CommitPrefEdits"})
    private H(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("BNC_Server_Request_Queue", 0);
        this.f39272a = sharedPreferences;
        this.f39273b = sharedPreferences.edit();
        this.f39274c = z(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(CountDownLatch countDownLatch, int i10, b bVar) {
        try {
            if (countDownLatch.await(i10, TimeUnit.MILLISECONDS)) {
                return;
            }
            bVar.cancel(true);
            bVar.d(new K(bVar.f39282a.m(), -120, "", ""));
        } catch (InterruptedException e10) {
            C2961j.b("Caught InterruptedException " + e10.getMessage());
            bVar.cancel(true);
            bVar.d(new K(bVar.f39282a.m(), -120, "", e10.getMessage()));
        }
    }

    private void g(C c10, int i10) {
        C2961j.i("executeTimedBranchPostTask " + c10);
        if (c10 instanceof F) {
            C2961j.i("callback to be returned " + ((F) c10).f39267k);
        }
        CountDownLatch countDownLatch = new CountDownLatch(1);
        b bVar = new b(c10, countDownLatch);
        bVar.a(new Void[0]);
        if (Looper.myLooper() == Looper.getMainLooper()) {
            new Thread(new a(countDownLatch, i10, bVar)).start();
        } else {
            c(countDownLatch, i10, bVar);
        }
    }

    public static H h(Context context) {
        if (f39270g == null) {
            synchronized (H.class) {
                try {
                    if (f39270g == null) {
                        f39270g = new H(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f39270g;
    }

    private boolean l() {
        return !C2955d.V().f39401c.M().equals("bnc_no_value");
    }

    private boolean m() {
        return !C2955d.V().f39401c.U().equals("bnc_no_value");
    }

    private boolean q() {
        return m() && l();
    }

    private void t() {
        JSONObject jSONObjectI;
        try {
            JSONArray jSONArray = new JSONArray();
            synchronized (f39271h) {
                try {
                    for (C c10 : this.f39274c) {
                        if (c10.s() && (jSONObjectI = c10.I()) != null) {
                            jSONArray.put(jSONObjectI);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.f39273b.putString("BNCServerRequestQueue", jSONArray.toString()).apply();
        } catch (Exception e10) {
            String message = e10.getMessage();
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Failed to persist queue");
            if (message == null) {
                message = "";
            }
            sb2.append(message);
            C2961j.b(sb2.toString());
        }
    }

    private boolean y(C c10) {
        return ((c10 instanceof F) || (c10 instanceof D)) ? false : true;
    }

    private List<C> z(Context context) {
        String string = this.f39272a.getString("BNCServerRequestQueue", null);
        List<C> listSynchronizedList = Collections.synchronizedList(new LinkedList());
        synchronized (f39271h) {
            if (string != null) {
                try {
                    JSONArray jSONArray = new JSONArray(string);
                    int iMin = Math.min(jSONArray.length(), 25);
                    for (int i10 = 0; i10 < iMin; i10++) {
                        C cG = C.g(jSONArray.getJSONObject(i10), context);
                        if (cG != null) {
                            listSynchronizedList.add(cG);
                        }
                    }
                } catch (JSONException e10) {
                    C2961j.j("Caught JSONException " + e10.getMessage());
                }
            }
        }
        return listSynchronizedList;
    }

    void A(C.b bVar) {
        synchronized (f39271h) {
            try {
                for (C c10 : this.f39274c) {
                    if (c10 != null) {
                        c10.C(bVar);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void B() {
        JSONObject jSONObjectK;
        for (int i10 = 0; i10 < j(); i10++) {
            try {
                C cS = s(i10);
                if (cS != null && (jSONObjectK = cS.k()) != null) {
                    v vVar = v.SessionID;
                    if (jSONObjectK.has(vVar.d())) {
                        cS.k().put(vVar.d(), C2955d.V().f39401c.U());
                    }
                    v vVar2 = v.RandomizedBundleToken;
                    if (jSONObjectK.has(vVar2.d())) {
                        cS.k().put(vVar2.d(), C2955d.V().f39401c.L());
                    }
                    v vVar3 = v.RandomizedDeviceToken;
                    if (jSONObjectK.has(vVar3.d())) {
                        cS.k().put(vVar3.d(), C2955d.V().f39401c.M());
                    }
                }
            } catch (JSONException e10) {
                C2961j.b("Caught JSONException " + e10.getMessage());
                return;
            }
        }
    }

    public void b(String str, String str2) {
        this.f39277f.put(str, str2);
    }

    public boolean d() {
        int i10;
        synchronized (f39271h) {
            i10 = 0;
            for (int i11 = 0; i11 < this.f39274c.size(); i11++) {
                try {
                    if (this.f39274c.get(i11) instanceof F) {
                        i10++;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return i10 <= 1;
    }

    void e() {
        synchronized (f39271h) {
            try {
                this.f39274c.clear();
                t();
            } catch (UnsupportedOperationException e10) {
                C2961j.b("Caught UnsupportedOperationException " + e10.getMessage());
            }
        }
    }

    void f(C c10) {
        synchronized (f39271h) {
            if (c10 != null) {
                try {
                    this.f39274c.add(c10);
                    if (j() >= 25) {
                        this.f39274c.remove(1);
                    }
                    t();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    F i() {
        synchronized (f39271h) {
            try {
                for (C c10 : this.f39274c) {
                    if (c10 instanceof F) {
                        F f10 = (F) c10;
                        if (f10.f39268l) {
                            return f10;
                        }
                    }
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public int j() {
        int size;
        synchronized (f39271h) {
            size = this.f39274c.size();
        }
        return size;
    }

    public void k(C c10) {
        C2961j.a("handleNewRequest " + c10);
        if (C2955d.V().e0().c() && !c10.y()) {
            C2961j.a("Requested operation cannot be completed since tracking is disabled [" + c10.f39242b.d() + "]");
            c10.o(-117, "");
            return;
        }
        if (C2955d.V().f39409k != C2955d.n.INITIALISED && !(c10 instanceof F) && y(c10)) {
            C2961j.a("handleNewRequest " + c10 + " needs a session");
            c10.b(C.b.SDK_INIT_WAIT_LOCK);
        }
        f(c10);
        c10.v();
        w("handleNewRequest");
    }

    boolean n() {
        return !C2955d.V().f39401c.L().equals("bnc_no_value");
    }

    void o(C c10, int i10) {
        synchronized (f39271h) {
            try {
                try {
                    if (this.f39274c.size() < i10) {
                        i10 = this.f39274c.size();
                    }
                    this.f39274c.add(i10, c10);
                    t();
                } catch (IndexOutOfBoundsException e10) {
                    C2961j.b("Caught IndexOutOfBoundsException " + e10.getMessage());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void p(C c10) {
        if (this.f39276e == 0) {
            o(c10, 0);
        } else {
            o(c10, 1);
        }
    }

    C r() {
        C c10;
        synchronized (f39271h) {
            try {
                c10 = this.f39274c.get(0);
            } catch (IndexOutOfBoundsException | NoSuchElementException e10) {
                C2961j.j("Caught Exception " + e10.getMessage());
                c10 = null;
            }
        }
        return c10;
    }

    C s(int i10) {
        C c10;
        synchronized (f39271h) {
            try {
                c10 = this.f39274c.get(i10);
            } catch (IndexOutOfBoundsException | NoSuchElementException e10) {
                C2961j.b("Caught Exception " + e10.getMessage());
                c10 = null;
            }
        }
        return c10;
    }

    public void u() {
        A aB0 = C2955d.V().b0();
        boolean zD = d();
        C2961j.i("postInitClear " + aB0 + " can clear init data " + zD);
        if (aB0 == null || !zD) {
            return;
        }
        aB0.H0("bnc_no_value");
        aB0.y0("bnc_no_value");
        aB0.q0("bnc_no_value");
        aB0.x0("bnc_no_value");
        aB0.w0("bnc_no_value");
        aB0.p0("bnc_no_value");
        aB0.J0("bnc_no_value");
        aB0.C0("bnc_no_value");
        aB0.E0(false);
        aB0.A0("bnc_no_value");
        if (aB0.H("bnc_previous_update_time") == 0) {
            aB0.I0("bnc_previous_update_time", aB0.H("bnc_last_known_update_time"));
        }
    }

    public void v() {
        synchronized (f39271h) {
            try {
                StringBuilder sb2 = new StringBuilder();
                for (int i10 = 0; i10 < this.f39274c.size(); i10++) {
                    sb2.append(this.f39274c.get(i10));
                    sb2.append(" with locks ");
                    sb2.append(this.f39274c.get(i10).z());
                    sb2.append("\n");
                }
                C2961j.i("Queue is: " + ((Object) sb2));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void w(String str) {
        C2961j.i("processNextQueueItem " + str);
        v();
        try {
            this.f39275d.acquire();
            if (this.f39276e != 0 || j() <= 0) {
                this.f39275d.release();
            } else {
                this.f39276e = 1;
                C cR = r();
                this.f39275d.release();
                if (cR != null) {
                    C2961j.a("processNextQueueItem, req " + cR);
                    if (cR.t()) {
                        this.f39276e = 0;
                    } else if (!(cR instanceof I) && !n()) {
                        C2961j.a("Branch Error: User session has not been initialized!");
                        this.f39276e = 0;
                        cR.o(-101, "");
                    } else if (!y(cR) || q()) {
                        g(cR, C2955d.V().f39401c.X());
                    } else {
                        this.f39276e = 0;
                        cR.o(-101, "");
                    }
                } else {
                    x(null);
                }
            }
        } catch (Exception e10) {
            C2961j.b("Caught Exception " + e10.getMessage() + C2961j.g(e10));
        }
    }

    public boolean x(C c10) {
        boolean zRemove;
        synchronized (f39271h) {
            zRemove = false;
            try {
                zRemove = this.f39274c.remove(c10);
                t();
            } catch (UnsupportedOperationException e10) {
                C2961j.b("Caught UnsupportedOperationException " + e10.getMessage());
            }
        }
        return zRemove;
    }
}
