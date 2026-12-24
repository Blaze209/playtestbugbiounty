package p063db;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import android.util.ArrayMap;
import com.facebook.react.modules.appstate.AppStateModule;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;
import java.net.MalformedURLException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: WebSocket.java */
/* JADX INFO: loaded from: classes2.dex */
public class g extends p063db.a implements PropertyChangeListener {

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private static final String f31101J = "g";

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private boolean f31104C;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private o f31106E;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private h f31111c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private n f31113e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private k f31114f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private p f31115g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private j f31116h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private j f31117i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f31118j;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f31121m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f31122n;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f31124p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private String f31125q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private String f31126r;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private p047cb.d f31131w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private Random f31132x;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f31134z;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private m f31112d = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f31119k = 10000;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f31120l = 20000;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f31123o = 30000;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private ScheduledFuture<?> f31128t = null;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private ScheduledFuture<?> f31129u = null;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private Runnable f31130v = new a();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f31133y = 0;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private long f31102A = 0;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private long f31103B = 0;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private Runnable f31105D = new b();

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private boolean f31107F = false;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private ScheduledFuture<?> f31108G = null;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private Runnable f31109H = new c();

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private final PropertyChangeSupport f31110I = new PropertyChangeSupport(this);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private ScheduledExecutorService f31127s = Executors.newSingleThreadScheduledExecutor();

    /* JADX INFO: compiled from: WebSocket.java */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            g.this.R();
        }
    }

    /* JADX INFO: compiled from: WebSocket.java */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            g.this.e0();
        }
    }

    /* JADX INFO: compiled from: WebSocket.java */
    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            g.this.J();
        }
    }

    /* JADX INFO: compiled from: WebSocket.java */
    class d implements cb.d.a {
        d() {
        }

        @Override // cb.d.a
        public void onFailure(p047cb.c cVar, Exception exc) {
            if ((exc instanceof SocketTimeoutException) || (exc instanceof UnknownHostException)) {
                g.this.Z(new i(i.a.SERVER_UNREACHABLE, exc));
            } else {
                g.this.Z(exc);
            }
        }

        @Override // cb.d.a
        public void onResponse(p047cb.c cVar, p047cb.e eVar) {
            if (g.this.f31115g.g() || g.this.f31115g.f()) {
                g.this.Y(m.a.MOBILE_APP_CLOSE_CONNECTION.b(), new i(i.a.CLOSED_BY_USER_REQUEST_DURING_CONNECTING));
                return;
            }
            if (g.this.m0(eVar)) {
                g.this.L();
                return;
            }
            p063db.c cVarT = g.this.T(eVar);
            if (cVarT != null) {
                g.this.Z(cVarT);
            } else {
                g.this.Z(new i(i.a.INVALID_GET_SERVER_ADDRESS_RESPONSE));
            }
        }
    }

    /* JADX INFO: compiled from: WebSocket.java */
    static /* synthetic */ class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f31139a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f31140b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final /* synthetic */ int[] f31141c;

        static {
            int[] iArr = new int[i.a.values().length];
            f31141c = iArr;
            try {
                iArr[i.a.INVALID_PROXY_CLASS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f31141c[i.a.INVALID_AUTH_CONFIG.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f31141c[i.a.CLOSED_BY_USER_REQUEST_DURING_CONNECTING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f31141c[i.a.ALREADY_REQUESTED_TO_DISCONNECT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f31141c[i.a.NO_ACCESS_TOKEN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f31141c[i.a.SERVER_UNREACHABLE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            int[] iArr2 = new int[j.values().length];
            f31140b = iArr2;
            try {
                iArr2[j.INVALID.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f31140b[j.VOICE_CHAT.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f31140b[j.IDLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
            int[] iArr3 = new int[q.values().length];
            f31139a = iArr3;
            try {
                iArr3[q.INVALID.ordinal()] = 1;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f31139a[q.ACTIVE.ordinal()] = 2;
            } catch (NoSuchFieldError unused11) {
            }
        }
    }

    /* JADX INFO: compiled from: WebSocket.java */
    private class f implements n {
        private f() {
        }

        @Override // p063db.n
        public void a(m mVar) {
            p063db.b.a(g.f31101J, "onConnected");
            g.this.f31133y = 0;
            g.this.f31102A = 0L;
            g.this.f31103B = 0L;
            if (g.this.f31115g.g()) {
                p063db.b.d(g.f31101J, "Establishing connection is canceled by user. move to disconnect.");
                g.this.Y(m.a.UNSPECIFIED.b(), new i(i.a.ALREADY_REQUESTED_TO_DISCONNECT));
                return;
            }
            g.this.h0(o.CONNECT);
            g.this.r0();
            g.this.o0();
            if (g.this.f31114f != null) {
                g.this.f31114f.g(g.this);
            }
        }

        @Override // p063db.n
        public void b(m mVar, int i10, Throwable th) {
            String str = g.f31101J;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("onDisconnected, proxyError=");
            sb2.append(th != null ? th.getMessage() : "");
            p063db.b.a(str, sb2.toString());
            Throwable thD = mVar.d() != null ? mVar.d() : th;
            if (th != null) {
                p063db.b.a(g.f31101J, "WebSocketProxyAdapter#onDisconnected: current mRetryCount: " + g.this.f31133y);
                thD = new i(i.a.CLOSED_BY_WEBSOCKET_PROXY_EXCEPTION, thD);
            }
            g.this.Y(i10, thD);
        }

        @Override // p063db.n
        public void c(m mVar, Map<String, List<String>> map) {
            p063db.b.a(g.f31101J, "onHttpUpgraded, headers=" + map);
            List<String> list = map.get("X-PSN-RETRY-INTERVAL-MIN");
            if (list != null) {
                g.this.f31121m = Integer.parseInt(list.get(0)) * 1000;
            }
            List<String> list2 = map.get("X-PSN-RETRY-INTERVAL-MAX");
            if (list2 != null) {
                g.this.f31122n = Integer.parseInt(list2.get(0)) * 1000;
            }
        }

        @Override // p063db.n
        public void d(m mVar, byte[] bArr) {
            p063db.b.a(g.f31101J, "onDataReceived, data=" + Arrays.toString(bArr));
            if (g.this.f31114f != null) {
                g.this.f31114f.b(g.this, bArr);
            }
        }

        @Override // p063db.n
        public void e(m mVar, String str) {
            p063db.b.a(g.f31101J, "onMessageReceived, message=" + str);
            if (g.this.f31114f == null) {
                p063db.b.a(g.f31101J, "onMessageReceived: No listener registered.");
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject(str);
                int i10 = jSONObject.getInt("method");
                int i11 = 60;
                if (i10 == 1003) {
                    String string = "";
                    try {
                        string = jSONObject.getString("tranId");
                        int i12 = jSONObject.getInt("returnCode");
                        i11 = i12 != 0 ? jSONObject.getInt("retryInterval") : 60;
                        g.this.f31114f.c(g.this, i11, string, i12);
                        return;
                    } catch (Exception e10) {
                        p063db.b.c(g.f31101J, "onMessageReceived, error=" + e10.getLocalizedMessage());
                        g.this.f31114f.c(g.this, i11, string, -1);
                        return;
                    }
                }
                if (i10 != 1007) {
                    g.this.f31114f.a(g.this, str);
                    return;
                }
                String strSubstring = "";
                try {
                    String string2 = jSONObject.getString("tranId");
                    try {
                        int i13 = Integer.parseInt(string2.substring(0, 1));
                        strSubstring = string2.substring(1);
                        int i14 = jSONObject.getInt("returnCode");
                        if (i14 != 0) {
                            i11 = jSONObject.getInt("retryInterval");
                        } else {
                            if (!jSONObject.has("keepAliveStatus")) {
                                throw new JSONException("keepAliveStatus is not enough.");
                            }
                            JSONObject jSONObject2 = jSONObject.getJSONObject("keepAliveStatus");
                            if (!jSONObject2.has("clientKeepAliveInterval") || !jSONObject2.has("clientKeepAliveTimeout") || !jSONObject2.has("serverPresenceTimeout")) {
                                throw new JSONException("keepAliveStatus elements are not enough.");
                            }
                            synchronized (g.this) {
                                g.this.f31119k = jSONObject2.getInt("clientKeepAliveInterval");
                                g.this.f31120l = jSONObject2.getInt("clientKeepAliveTimeout");
                                g.this.f31123o = jSONObject2.getInt("serverPresenceTimeout");
                                g.this.f31117i = j.values()[i13];
                                p063db.b.a(g.f31101J, "onMessageReceived: METHOD_CHANGE_KEEP_ALIVE_STATUS_TYPE mCurrentKeepAliveStatusType: " + g.this.f31117i);
                            }
                            g.this.d0();
                        }
                        g.this.f31114f.e(g.this, i11, strSubstring, i14);
                    } catch (Exception unused) {
                        throw new JSONException("Incorrect tranId.");
                    }
                } catch (Exception e11) {
                    p063db.b.c(g.f31101J, "onMessageReceived, error=" + e11.getLocalizedMessage());
                    g.this.f31114f.e(g.this, 60, strSubstring, -1);
                }
            } catch (Exception unused2) {
                g.this.f31114f.a(g.this, str);
            }
        }

        @Override // p063db.n
        public void f(m mVar, Throwable th) {
            p063db.b.a(g.f31101J, "onConnectionFailed, error=" + th.getLocalizedMessage());
            g.this.Z(new i(i.a.CLOSED_BY_WEBSOCKET_PROXY_EXCEPTION, th));
        }

        @Override // p063db.n
        public void g(m mVar) {
            p063db.b.a(g.f31101J, "onPongReceived");
            g.this.t0();
        }

        /* synthetic */ f(g gVar, a aVar) {
            this();
        }
    }

    public g(h hVar) {
        this.f31111c = hVar;
        p pVar = new p(this);
        this.f31115g = pVar;
        pVar.b(this);
        f0(this.f31115g.c());
        this.f31121m = 120000;
        this.f31122n = 180000;
        this.f31124p = hVar.d();
        this.f31116h = hVar.b();
    }

    private void D(Throwable th) {
        k kVar = this.f31114f;
        if (kVar != null) {
            kVar.d(this, th);
        }
    }

    private void E(Throwable th) {
        k kVar = this.f31114f;
        if (kVar != null) {
            kVar.h(this, th);
        }
    }

    private void H() {
        synchronized (this) {
            try {
                if (this.f31112d != null) {
                    this.f31112d = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private synchronized void I() {
        p063db.b.a(f31101J, "connectByWaitingRetryInterval.");
        int iB = B(C());
        this.f31134z = iB;
        this.f31108G = this.f31127s.schedule(this.f31109H, iB, TimeUnit.MILLISECONDS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void J() {
        String str = f31101J;
        p063db.b.a(str, "connectByWaitingRetryIntervalTask");
        u0();
        if (this.f31115g.e() || this.f31115g.d()) {
            K();
        } else {
            p063db.b.a(str, "stop() has already invoked.");
        }
    }

    @SuppressLint({"RestrictedApi"})
    private void K() {
        p063db.b.a(f31101J, "connectToAddressResolverServer");
        if (!this.f31115g.e() && !this.f31115g.d()) {
            D(new IllegalStateException("Current status is invalid: " + this.f31115g.c().name()));
            return;
        }
        if (b0()) {
            L();
            return;
        }
        Map<String, Map<String, String>> mapJ0 = j0();
        String strC = W().c();
        if (mapJ0 == null) {
            mapJ0 = k0(strC);
        }
        P();
        HashMap map = new HashMap();
        map.put("version", this.f31126r);
        map.put("fields", "keepAliveStatus");
        map.put("keepAliveStatusType", this.f31125q);
        p047cb.c cVar = new p047cb.c("std:userNotificationManager", "/np/serveraddr");
        cVar.o(map);
        if (this.f31131w == null) {
            this.f31131w = new p047cb.d(new p031bb.d(new p031bb.b(strC, U(), mapJ0)));
        }
        this.f31131w.b(cVar, new d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void L() {
        if (this.f31118j == null) {
            Z(new MalformedURLException("Server URL is null"));
            return;
        }
        Future<String> futureA = U().a();
        if (futureA == null) {
            Z(new i(i.a.INVALID_AUTH_CONFIG, new IllegalStateException("access token task is null")));
            return;
        }
        if (this.f31104C && this.f31123o <= System.currentTimeMillis() - this.f31102A) {
            this.f31104C = false;
        }
        try {
            String str = futureA.get();
            if (TextUtils.isEmpty(str)) {
                Z(new i(i.a.NO_ACCESS_TOKEN));
                return;
            }
            P();
            ArrayMap arrayMap = new ArrayMap();
            arrayMap.put("Sec-WebSocket-Protocol", "np-pushpacket");
            arrayMap.put("Sec-WebSocket-Version", "13");
            arrayMap.put("X-PSN-PROTOCOL-VERSION", this.f31126r);
            arrayMap.put("Authorization", "Bearer " + str);
            arrayMap.put("X-PSN-RECONNECTION", Boolean.toString(this.f31104C));
            arrayMap.put("X-PSN-KEEP-ALIVE-STATUS-TYPE", this.f31125q);
            arrayMap.put("X-PSN-APP-TYPE", "MOBILE_APP.PSAPP");
            arrayMap.put("X-PSN-APP-VER", this.f31111c.a());
            arrayMap.put("X-PSN-OS-VER", this.f31111c.c());
            synchronized (this) {
                if (this.f31112d != null) {
                    p063db.b.a(f31101J, "Note: We'll create new mSocketProxy, but it's already been active.");
                }
                try {
                    this.f31112d = this.f31111c.e().newInstance();
                    this.f31113e = new f(this, null);
                    this.f31112d.f(this.f31118j, arrayMap, 0);
                    this.f31112d.i(this.f31113e);
                    this.f31112d.a();
                } catch (IllegalAccessException e10) {
                    e = e10;
                    Z(new i(i.a.INVALID_PROXY_CLASS, e));
                } catch (InstantiationException e11) {
                    e = e11;
                    Z(new i(i.a.INVALID_PROXY_CLASS, e));
                }
            }
        } catch (Exception unused) {
            Z(new IllegalStateException("failed to get access token"));
        }
    }

    protected static String M(j jVar) {
        int i10 = e.f31140b[jVar.ordinal()];
        if (i10 == 1) {
            return "";
        }
        if (i10 != 2) {
            return i10 != 3 ? "" : "6";
        }
        return "3";
    }

    protected static String N(q qVar) {
        int i10 = e.f31139a[qVar.ordinal()];
        return (i10 == 1 || i10 != 2) ? "" : AppStateModule.APP_STATE_ACTIVE;
    }

    protected static String O(int i10) {
        if (i10 < 0 || i10 > 16777215) {
            return "";
        }
        return "0x82" + String.format(Locale.getDefault(), "%06X", Integer.valueOf(i10));
    }

    private void P() {
        j jVar = this.f31116h;
        j jVar2 = j.INVALID;
        if (jVar == jVar2) {
            this.f31117i = j.VOICE_CHAT;
        } else if (this.f31117i == jVar2) {
            this.f31117i = jVar;
        }
        this.f31126r = "3.0";
        this.f31125q = M(this.f31117i);
        p063db.b.a(f31101J, "determineProperties: mCurrentKeepAliveStatusType: " + this.f31117i);
    }

    private void Q(int i10) {
        synchronized (this) {
            try {
                m mVar = this.f31112d;
                if (mVar != null) {
                    mVar.c(S(i10), true, null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void R() {
        p063db.b.a(f31101J, "expiredTimeout");
        t0();
        Q(m.a.PONG_NOT_REACHED_BEFORE_TIMEOUT.b());
    }

    private p031bb.a U() {
        return p031bb.c.a().a();
    }

    private p031bb.e W() {
        return p031bb.c.a().c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Y(int i10, Throwable th) {
        String str = f31101J;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("handleDisconnectState: statusCode: ");
        sb2.append(i10);
        sb2.append(" / current state: ");
        sb2.append(this.f31115g.c().name());
        sb2.append(" / throwable: ");
        sb2.append(th != null ? th.getMessage() : "");
        p063db.b.a(str, sb2.toString());
        if (this.f31115g.f()) {
            return;
        }
        boolean zG = this.f31115g.g();
        h0(o.DISCONNECT);
        r0();
        E(th);
        a0(th);
        this.f31103B = System.currentTimeMillis();
        if (this.f31114f == null || zG || !c0(th)) {
            v0(i10);
            return;
        }
        boolean zF = this.f31114f.f(this, i10, th);
        StringBuilder sb3 = new StringBuilder();
        sb3.append("stopService=");
        sb3.append(!zF ? "true" : Boolean.FALSE);
        p063db.b.a(str, sb3.toString());
        if (!zF) {
            v0(i10);
            return;
        }
        if (this.f31102A == 0) {
            this.f31102A = System.currentTimeMillis();
        }
        this.f31104C = true;
        h0(o.CONNECTING);
        p063db.b.a(str, "handleDisconnectState: call connectByWaitingRetryInterval");
        I();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Z(Throwable th) {
        String str = f31101J;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("handleFailure: Current State: ");
        sb2.append(this.f31115g.c().name());
        sb2.append(" / error: ");
        sb2.append(th != null ? th.getLocalizedMessage() : "null");
        p063db.b.a(str, sb2.toString());
        r0();
        D(th);
        if (!this.f31115g.e() && !this.f31115g.d()) {
            h0(o.DISCONNECT);
            v0(m.a.MOBILE_APP_CLOSE_CONNECTION.b());
            return;
        }
        p063db.b.a(str, "handleFailure: current mRetryCount: " + this.f31133y);
        Y(m.a.UNSPECIFIED.b(), th);
    }

    private boolean b0() {
        return false;
    }

    private boolean c0(Throwable th) {
        int i10;
        return ((th instanceof i) && ((i10 = e.f31141c[((i) th).a().ordinal()]) == 1 || i10 == 2)) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d0() {
        s0();
        t0();
        o0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void e0() {
        if (this.f31128t == null) {
            p063db.b.a(f31101J, "sendKeepAlive: keepAliveIntervalTimer has already cancelled.");
            return;
        }
        m mVar = this.f31112d;
        if (mVar != null) {
            mVar.h(null);
            p0();
        } else {
            p063db.b.a(f31101J, "sendKeepAlive: WebSocket is not available.");
            Z(new IllegalStateException("WebSocket is not available"));
        }
    }

    private void f0(o oVar) {
        o oVar2 = this.f31106E;
        this.f31106E = oVar;
        this.f31110I.firePropertyChange("connectionState", oVar2, oVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"RestrictedApi"})
    public boolean h0(o oVar) {
        if (this.f31115g.h(oVar)) {
            return true;
        }
        p063db.b.d(f31101J, "Failed to change state to " + oVar.name());
        return false;
    }

    private void i0(String str) {
        this.f31118j = String.format("%s://%s/np/pushNotification", "wss", str);
        String strL0 = l0(str);
        if (strL0 != null) {
            this.f31118j = strL0;
        }
    }

    private Map<String, Map<String, String>> j0() {
        return null;
    }

    private String l0(String str) {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"RestrictedApi"})
    public boolean m0(p047cb.e eVar) {
        JSONObject jSONObject;
        if (eVar == null || !eVar.g() || eVar.a() == null) {
            p063db.b.d(f31101J, eVar != null ? eVar.b() : "Response is null");
            return false;
        }
        try {
            JSONObject jSONObject2 = new JSONObject(eVar.a());
            if (jSONObject2.has("keepAliveStatus")) {
                jSONObject = jSONObject2.getJSONObject("keepAliveStatus");
                if (!jSONObject.has("clientKeepAliveInterval") || !jSONObject.has("clientKeepAliveTimeout") || !jSONObject.has("serverPresenceTimeout")) {
                    throw new JSONException("keepAliveStatus is not enough.");
                }
            } else {
                jSONObject = null;
            }
            if (jSONObject2.getString("fqdn") == null) {
                throw new JSONException("fqdn does not exist.");
            }
            i0(jSONObject2.getString("fqdn"));
            if (!w0(jSONObject2)) {
                throw new JSONException("retryInterval values are necessary.");
            }
            if (jSONObject == null) {
                return true;
            }
            this.f31119k = jSONObject.getInt("clientKeepAliveInterval");
            this.f31120l = jSONObject.getInt("clientKeepAliveTimeout");
            this.f31123o = jSONObject.getInt("serverPresenceTimeout");
            return true;
        } catch (JSONException e10) {
            p063db.b.e(f31101J, "Failed to parse GetServerAddress response", e10);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void o0() {
        int i10 = this.f31119k;
        if (i10 > 0) {
            this.f31128t = this.f31127s.scheduleAtFixedRate(this.f31105D, i10, i10, TimeUnit.MILLISECONDS);
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0014 A[Catch: all -> 0x000a, TRY_LEAVE, TryCatch #0 {all -> 0x000a, blocks: (B:3:0x0001, B:5:0x0005, B:12:0x0014, B:10:0x000c), top: B:17:0x0001 }] */
    private synchronized void p0() {
        try {
            if (this.f31120l > 0 && this.f31129u == null) {
                this.f31129u = this.f31127s.schedule(this.f31130v, this.f31120l, TimeUnit.MILLISECONDS);
            } else if (this.f31129u.isCancelled()) {
                this.f31129u = this.f31127s.schedule(this.f31130v, this.f31120l, TimeUnit.MILLISECONDS);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r0() {
        u0();
        s0();
        t0();
    }

    private synchronized void s0() {
        ScheduledFuture<?> scheduledFuture = this.f31128t;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
            this.f31128t = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void t0() {
        ScheduledFuture<?> scheduledFuture = this.f31129u;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
            this.f31129u = null;
        }
    }

    private synchronized void u0() {
        ScheduledFuture<?> scheduledFuture = this.f31108G;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
            this.f31108G = null;
        }
    }

    private void v0(int i10) {
        synchronized (this) {
            try {
                m mVar = this.f31112d;
                if (mVar != null) {
                    mVar.i(null);
                    Q(i10);
                    H();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private boolean w0(JSONObject jSONObject) {
        if (!jSONObject.has("retryIntervalMin") || !jSONObject.has("retryIntervalMax")) {
            return false;
        }
        this.f31121m = jSONObject.getInt("retryIntervalMin") * 1000;
        this.f31122n = jSONObject.getInt("retryIntervalMax") * 1000;
        return true;
    }

    public void A(PropertyChangeListener propertyChangeListener) {
        this.f31110I.addPropertyChangeListener(propertyChangeListener);
    }

    int B(int i10) {
        long jCurrentTimeMillis = ((long) i10) - (System.currentTimeMillis() - this.f31103B);
        int i11 = jCurrentTimeMillis < 0 ? 0 : (int) jCurrentTimeMillis;
        p063db.b.a(f31101J, "Retry count=" + this.f31133y + ", delay(ms)=" + this.f31134z);
        return i11;
    }

    int C() {
        if (this.f31132x == null) {
            this.f31132x = new Random();
        }
        int iNextInt = this.f31132x.nextInt(Math.abs(this.f31122n - this.f31121m) + 1) + this.f31121m;
        int i10 = this.f31133y;
        int iPow = (i10 > 0 ? (int) Math.pow(2.0d, i10) : 0) * iNextInt;
        int i11 = this.f31124p;
        return (i11 <= 0 || iPow < i11) ? iPow : i11;
    }

    public void F(j jVar, String str) throws i {
        String str2 = f31101J;
        p063db.b.a(str2, "changeKeepAliveStatusType");
        if (jVar == null) {
            p063db.b.a(str2, "changeKeepAliveStatusType: keepAliveStatusType is null.");
            throw new i(i.a.BAD_REQUEST);
        }
        if (str == null) {
            p063db.b.a(str2, "changeKeepAliveStatusType: tranId is null.");
            throw new i(i.a.BAD_REQUEST);
        }
        if (this.f31112d == null) {
            p063db.b.a(str2, "changeKeepAliveStatusType: WebSocket is not available.");
            throw new i(i.a.INVALID_PROXY_CLASS);
        }
        if (!this.f31115g.d()) {
            p063db.b.a(str2, "changeKeepAliveStatusType: Invalid state: " + this.f31115g.c().name());
            throw new i(i.a.CONNECTION_CONTROL_IN_INVALID_STATE);
        }
        try {
            String str3 = jVar.ordinal() + str;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("version", this.f31126r);
            jSONObject.put("method", 1007);
            jSONObject.put("tranId", str3);
            jSONObject.put("keepAliveStatusType", Integer.parseInt(M(jVar)));
            this.f31112d.g(jSONObject.toString());
        } catch (Exception e10) {
            p063db.b.b(f31101J, "changeKeepAliveStatusType: Failed to parse changeKeepAliveStatusType response", e10);
            throw new i(i.a.BAD_REQUEST);
        }
    }

    public void G(String str, q qVar, String str2) throws i {
        String str3 = f31101J;
        p063db.b.a(str3, "changeUserStatus");
        if (qVar == null) {
            p063db.b.a(str3, "changeUserStatus: userStatus is null.");
            throw new i(i.a.BAD_REQUEST);
        }
        if (str2 == null) {
            p063db.b.a(str3, "changeUserStatus: tranId is null.");
            throw new i(i.a.BAD_REQUEST);
        }
        if (this.f31112d == null) {
            p063db.b.a(str3, "changeUserStatus: WebSocket is not available.");
            throw new i(i.a.INVALID_PROXY_CLASS);
        }
        if (!this.f31115g.d()) {
            p063db.b.a(str3, "changeUserStatus: Invalid state: " + this.f31115g.c().name());
            throw new i(i.a.CONNECTION_CONTROL_IN_INVALID_STATE);
        }
        Future<String> futureA = U().a();
        if (futureA == null) {
            p063db.b.c(str3, "changeUserStatus: Failed to get access token");
            throw new i(i.a.NO_ACCESS_TOKEN);
        }
        try {
            String str4 = futureA.get();
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("accessToken", str4);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("version", this.f31126r);
                jSONObject2.put("method", 1003);
                jSONObject2.put("tranId", str2);
                jSONObject2.put("accountId", Long.parseLong(str));
                jSONObject2.put("status", N(qVar));
                jSONObject2.put("auth", jSONObject);
                this.f31112d.g(jSONObject2.toString());
            } catch (Exception e10) {
                p063db.b.b(f31101J, "changeUserStatus: Failed to parse changeUserStatus response", e10);
                throw new i(i.a.BAD_REQUEST);
            }
        } catch (Exception unused) {
            p063db.b.c(f31101J, "changeUserStatus: No access token.");
            throw new i(i.a.NO_ACCESS_TOKEN);
        }
    }

    public m.a S(int i10) {
        m.a aVar = m.a.PONG_NOT_REACHED_BEFORE_TIMEOUT;
        return i10 == aVar.b() ? aVar : m.a.MOBILE_APP_CLOSE_CONNECTION;
    }

    p063db.c T(p047cb.e eVar) {
        String strB;
        if (eVar == null || (strB = eVar.b()) == null) {
            p063db.b.d(f31101J, "Error response is null");
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(strB);
            if (!jSONObject.has("error")) {
                throw new JSONException("error object is necessary.");
            }
            JSONObject jSONObject2 = jSONObject.getJSONObject("error");
            if (!jSONObject2.has("message") || !jSONObject2.has("code")) {
                throw new JSONException("properties in error are not enough.");
            }
            int i10 = jSONObject2.getInt("code");
            if (w0(jSONObject2)) {
                return new p063db.c("Failed to get server address", eVar.f(), Long.decode(O(i10)).longValue(), strB);
            }
            throw new JSONException("retryInterval values are necessary.");
        } catch (JSONException e10) {
            p063db.b.e(f31101J, "Failed to parse GetServerAddress response", e10);
            return null;
        }
    }

    public o V() {
        return this.f31106E;
    }

    public int X() {
        return this.f31123o;
    }

    void a0(Throwable th) {
        int i10;
        if (!c0(th) || th == null) {
            return;
        }
        if ((th instanceof i) && ((i10 = e.f31141c[((i) th).a().ordinal()]) == 3 || i10 == 4 || i10 == 5 || i10 == 6)) {
            return;
        }
        this.f31133y++;
        p063db.b.a(f31101J, "incrementRetryCount: New mRetryCount: " + this.f31133y);
    }

    public void g0(k kVar) {
        this.f31114f = kVar;
    }

    public Map<String, Map<String, String>> k0(String str) {
        HashMap map = new HashMap();
        map.put("std:userNotificationManager", String.format("https://mobile-pushcl.%s.communication.playstation.net", str));
        HashMap map2 = new HashMap();
        map2.put(str, map);
        return map2;
    }

    public void n0() throws i {
        String str = f31101J;
        p063db.b.a(str, "start");
        if (!this.f31115g.f()) {
            p063db.b.a(str, "start: Invalid state: " + this.f31115g.c().name());
            throw new i(i.a.CONNECTION_CONTROL_IN_INVALID_STATE);
        }
        this.f31104C = false;
        this.f31117i = this.f31116h;
        h0(o.CONNECTING);
        p063db.b.a(str, "start: call connectByWaitingRetryInterval");
        I();
    }

    @Override // java.beans.PropertyChangeListener
    public void propertyChange(PropertyChangeEvent propertyChangeEvent) {
        String str = f31101J;
        p063db.b.a(str, "propertyChange: Property Changed:");
        if (propertyChangeEvent == null) {
            p063db.b.a(str, "propertyChange: propertyChangeEvent object is null.");
            return;
        }
        Object source = propertyChangeEvent.getSource();
        if (source == null) {
            p063db.b.a(str, "propertyChange: source is null.");
            return;
        }
        String propertyName = propertyChangeEvent.getPropertyName();
        if (propertyName == null) {
            p063db.b.a(str, "propertyChange: propertyName is null.");
            return;
        }
        p063db.b.a(str, "propertyChange: Property Changed: [" + source.toString() + "." + propertyName + "]");
        if ((source instanceof p) && "currentState".equals(propertyName)) {
            f0((o) propertyChangeEvent.getNewValue());
            p063db.b.a(str, "propertyChange: Property Changed: newValue: " + this.f31106E);
        }
    }

    public synchronized void q0() {
        try {
            String str = f31101J;
            p063db.b.a(str, "stop");
            if (!this.f31115g.e() && !this.f31115g.d()) {
                p063db.b.a(str, "stop: Invalid state: " + this.f31115g.c().name());
                throw new i(i.a.CONNECTION_CONTROL_IN_INVALID_STATE);
            }
            boolean zE = this.f31115g.e();
            h0(o.DISCONNECTING);
            if (zE) {
                Y(m.a.MOBILE_APP_CLOSE_CONNECTION.b(), new i(i.a.CLOSED_BY_USER_REQUEST_DURING_CONNECTING));
            } else {
                Q(m.a.MOBILE_APP_CLOSE_CONNECTION.b());
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
