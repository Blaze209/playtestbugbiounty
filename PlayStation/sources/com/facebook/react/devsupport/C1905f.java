package com.facebook.react.devsupport;

import android.content.Context;
import android.net.Uri;
import android.os.AsyncTask;
import android.provider.Settings;
import com.facebook.react.bridge.ReactContext;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import ke.InterfaceC2912e;
import ke.InterfaceC2913f;

/* JADX INFO: renamed from: com.facebook.react.devsupport.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DevServerHelper.java */
/* JADX INFO: loaded from: classes2.dex */
public class C1905f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p346w6.a f24639a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final B6.d f24640b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ke.z f24641c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final C1900a f24642d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final N f24643e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Context f24644f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f24645g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private B6.b f24646h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private E f24647i;

    /* JADX INFO: renamed from: com.facebook.react.devsupport.f$a */
    /* JADX INFO: compiled from: DevServerHelper.java */
    class a extends AsyncTask<Void, Void, Void> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ g f24648a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f24649b;

        /* JADX INFO: renamed from: com.facebook.react.devsupport.f$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: DevServerHelper.java */
        class C0310a extends B6.c {
            C0310a() {
            }

            @Override // B6.f
            public void a(Object obj) {
                a.this.f24648a.d();
            }
        }

        /* JADX INFO: renamed from: com.facebook.react.devsupport.f$a$b */
        /* JADX INFO: compiled from: DevServerHelper.java */
        class b extends B6.c {
            b() {
            }

            @Override // B6.f
            public void a(Object obj) {
                a.this.f24648a.c();
            }
        }

        /* JADX INFO: renamed from: com.facebook.react.devsupport.f$a$c */
        /* JADX INFO: compiled from: DevServerHelper.java */
        class c extends B6.g {
            c() {
            }

            @Override // B6.f
            public void b(Object obj, B6.h hVar) {
                a.this.f24648a.a(hVar);
            }
        }

        /* JADX INFO: renamed from: com.facebook.react.devsupport.f$a$d */
        /* JADX INFO: compiled from: DevServerHelper.java */
        class d implements B6.e.b {
            d() {
            }

            @Override // B6.e.b
            public void a() {
                a.this.f24648a.e();
            }

            @Override // B6.e.b
            public void onConnected() {
                a.this.f24648a.b();
            }
        }

        a(g gVar, String str) {
            this.f24648a = gVar;
            this.f24649b = str;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void doInBackground(Void... voidArr) {
            HashMap map = new HashMap();
            map.put("reload", new C0310a());
            map.put("devMenu", new b());
            map.put("captureHeap", new c());
            Map<String, B6.f> mapF = this.f24648a.f();
            if (mapF != null) {
                map.putAll(mapF);
            }
            map.putAll(new B6.a().d());
            d dVar = new d();
            C1905f.this.f24646h = new B6.b(this.f24649b, C1905f.this.f24640b, map, dVar);
            C1905f.this.f24646h.f();
            return null;
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.devsupport.f$b */
    /* JADX INFO: compiled from: DevServerHelper.java */
    class b extends AsyncTask<Void, Void, Void> {
        b() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void doInBackground(Void... voidArr) {
            if (C1905f.this.f24646h != null) {
                C1905f.this.f24646h.e();
                C1905f.this.f24646h = null;
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.devsupport.f$c */
    /* JADX INFO: compiled from: DevServerHelper.java */
    class c extends AsyncTask<Void, Void, Void> {
        c() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void doInBackground(Void... voidArr) {
            if (InspectorFlags.getFuseboxEnabled()) {
                Map<String, String> mapE = com.facebook.react.modules.systeminfo.a.e(C1905f.this.f24644f);
                C1905f.this.f24647i = new CxxInspectorPackagerConnection(C1905f.this.q(), mapE.get("deviceName"), C1905f.this.f24645g);
            } else {
                C1905f c1905f = C1905f.this;
                c1905f.f24647i = new F(c1905f.q(), C1905f.this.f24645g);
            }
            C1905f.this.f24647i.connect();
            return null;
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.devsupport.f$d */
    /* JADX INFO: compiled from: DevServerHelper.java */
    class d extends AsyncTask<Void, Void, Void> {
        d() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void doInBackground(Void... voidArr) {
            if (C1905f.this.f24647i != null) {
                C1905f.this.f24647i.closeQuietly();
                C1905f.this.f24647i = null;
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.devsupport.f$f, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DevServerHelper.java */
    private enum EnumC0311f {
        BUNDLE("bundle"),
        MAP("map");


        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final String f24664q;

        EnumC0311f(String str) {
            this.f24664q = str;
        }

        public String d() {
            return this.f24664q;
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.devsupport.f$g */
    /* JADX INFO: compiled from: DevServerHelper.java */
    public interface g {
        void a(B6.h hVar);

        void b();

        void c();

        void d();

        void e();

        Map<String, B6.f> f();
    }

    public C1905f(p346w6.a aVar, Context context, B6.d dVar) {
        this.f24639a = aVar;
        this.f24640b = dVar;
        ke.z.a aVar2 = new ke.z.a();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        ke.z zVarC = aVar2.f(5000L, timeUnit).S(0L, timeUnit).W(0L, timeUnit).c();
        this.f24641c = zVarC;
        this.f24642d = new C1900a(zVarC);
        this.f24643e = new N(zVarC);
        this.f24644f = context;
        this.f24645g = context.getPackageName();
    }

    private String k(String str, EnumC0311f enumC0311f) {
        return l(str, enumC0311f, this.f24640b.b());
    }

    private String l(String str, EnumC0311f enumC0311f, String str2) {
        return m(str, enumC0311f, str2, false, true);
    }

    private String m(String str, EnumC0311f enumC0311f, String str2, boolean z10, boolean z11) {
        boolean zO = o();
        StringBuilder sb2 = new StringBuilder();
        for (Map.Entry<String, String> entry : this.f24640b.a().entrySet()) {
            if (entry.getValue().length() != 0) {
                sb2.append("&" + entry.getKey() + "=" + Uri.encode(entry.getValue()));
            }
        }
        StringBuilder sb3 = new StringBuilder();
        sb3.append(String.format(Locale.US, "http://%s/%s.%s?platform=android&dev=%s&lazy=%s&minify=%s&app=%s&modulesOnly=%s&runModule=%s", str2, str, enumC0311f.d(), Boolean.valueOf(zO), Boolean.valueOf(zO), Boolean.valueOf(r()), this.f24645g, z10 ? "true" : "false", z11 ? "true" : "false"));
        sb3.append(InspectorFlags.getFuseboxEnabled() ? "&excludeSource=true&sourcePaths=url-server" : "");
        sb3.append(sb2.toString());
        return sb3.toString();
    }

    private boolean o() {
        return this.f24639a.h();
    }

    private String p() {
        return s(String.format(Locale.US, "android-%s-%s-%s", this.f24645g, Settings.Secure.getString(this.f24644f.getContentResolver(), "android_id"), InspectorFlags.getFuseboxEnabled() ? "fusebox" : "legacy"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String q() {
        return String.format(Locale.US, "http://%s/inspector/device?name=%s&app=%s&device=%s", this.f24640b.b(), Uri.encode(com.facebook.react.modules.systeminfo.a.d()), Uri.encode(this.f24645g), Uri.encode(p()));
    }

    private boolean r() {
        return this.f24639a.d();
    }

    private static String s(String str) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            messageDigest.reset();
            try {
                byte[] bArrDigest = messageDigest.digest(str.getBytes("UTF-8"));
                return String.format("%02x%02x%02x%02x%02x%02x%02x%02x%02x%02x%02x%02x%02x%02x%02x%02x%02x%02x%02x%02x", Byte.valueOf(bArrDigest[0]), Byte.valueOf(bArrDigest[1]), Byte.valueOf(bArrDigest[2]), Byte.valueOf(bArrDigest[3]), Byte.valueOf(bArrDigest[4]), Byte.valueOf(bArrDigest[5]), Byte.valueOf(bArrDigest[6]), Byte.valueOf(bArrDigest[7]), Byte.valueOf(bArrDigest[8]), Byte.valueOf(bArrDigest[9]), Byte.valueOf(bArrDigest[10]), Byte.valueOf(bArrDigest[11]), Byte.valueOf(bArrDigest[12]), Byte.valueOf(bArrDigest[13]), Byte.valueOf(bArrDigest[14]), Byte.valueOf(bArrDigest[15]), Byte.valueOf(bArrDigest[16]), Byte.valueOf(bArrDigest[17]), Byte.valueOf(bArrDigest[18]), Byte.valueOf(bArrDigest[19]));
            } catch (UnsupportedEncodingException e10) {
                throw new AssertionError("This environment doesn't support UTF-8 encoding", e10);
            }
        } catch (NoSuchAlgorithmException e11) {
            throw new AssertionError("Could not get standard SHA-256 algorithm", e11);
        }
    }

    public void i() {
        new d().executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
    }

    public void j() {
        new b().executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
    }

    public void n() {
        E e10 = this.f24647i;
        if (e10 != null) {
            e10.sendEventToAllConnections("{ \"id\":1,\"method\":\"Debugger.disable\" }");
        }
    }

    public String t(String str) {
        return k(str, EnumC0311f.BUNDLE);
    }

    public void u(p151j6.g gVar) {
        String strB = this.f24640b.b();
        if (strB != null) {
            this.f24643e.b(strB, gVar);
        } else {
            M4.a.J("ReactNative", "No packager host configured.");
            gVar.a(false);
        }
    }

    public void v(ReactContext reactContext, String str) {
        this.f24641c.a(new ke.B.a().l(String.format(Locale.US, "http://%s/open-debugger?device=%s", this.f24640b.b(), Uri.encode(p()))).g("POST", ke.C.c(null, "")).b()).D(new e(reactContext, str));
    }

    public void w() {
        if (this.f24647i != null) {
            M4.a.J("ReactNative", "Inspector connection already open, nooping.");
        } else {
            new c().executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
        }
    }

    public void x(String str, g gVar) {
        if (this.f24646h != null) {
            M4.a.J("ReactNative", "Packager connection already open, nooping.");
        } else {
            new a(gVar, str).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.devsupport.f$e */
    /* JADX INFO: compiled from: DevServerHelper.java */
    class e implements InterfaceC2913f {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ ReactContext f24658q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ String f24659u;

        e(ReactContext reactContext, String str) {
            this.f24658q = reactContext;
            this.f24659u = str;
        }

        @Override // ke.InterfaceC2913f
        public void h(InterfaceC2912e interfaceC2912e, IOException iOException) {
            M6.c.d(this.f24658q, this.f24659u);
        }

        @Override // ke.InterfaceC2913f
        public void c(InterfaceC2912e interfaceC2912e, ke.D d10) {
        }
    }
}
