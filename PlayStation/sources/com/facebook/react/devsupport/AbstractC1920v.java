package com.facebook.react.devsupport;

import android.R;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.AlertDialog;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.os.Build;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.facebook.fbreact.specs.NativeRedBoxSpec;
import com.facebook.react.C1937q;
import com.facebook.react.bridge.DefaultJSExceptionHandler;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.common.JavascriptException;
import com.facebook.react.modules.core.RCTNativeAppEventEmitter;
import java.io.File;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: com.facebook.react.devsupport.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DevSupportManagerBase.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1920v implements p151j6.d {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final Map<String, B6.f> f24688A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final p058d6.h f24689B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f24690a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final BroadcastReceiver f24691b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final C1905f f24692c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final LinkedHashMap<String, p151j6.c> f24693d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final P f24694e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f24695f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final File f24696g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final DefaultJSExceptionHandler f24697h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final p151j6.b f24698i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final p151j6.h f24699j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private p058d6.g f24700k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private AlertDialog f24701l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private C1902c f24702m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f24703n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private ReactContext f24704o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final p346w6.a f24705p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f24706q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f24707r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f24708s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f24709t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final p151j6.i f24710u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private String f24711v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private p151j6.j[] f24712w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private p151j6.f f24713x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f24714y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private List<p151j6.e> f24715z;

    /* JADX INFO: renamed from: com.facebook.react.devsupport.v$a */
    /* JADX INFO: compiled from: DevSupportManagerBase.java */
    class a implements p151j6.c {
        a() {
        }

        @Override // p151j6.c
        public void a() {
            if (!AbstractC1920v.this.f24705p.h() && AbstractC1920v.this.f24705p.i()) {
                Toast.makeText(AbstractC1920v.this.f24690a, AbstractC1920v.this.f24690a.getString(C1937q.f24999h), 1).show();
                AbstractC1920v.this.f24705p.c(false);
            }
            AbstractC1920v.this.s();
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.devsupport.v$b */
    /* JADX INFO: compiled from: DevSupportManagerBase.java */
    class b implements DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ EditText f24717q;

        b(EditText editText) {
            this.f24717q = editText;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            AbstractC1920v.this.f24705p.getPackagerConnectionSettings().d(this.f24717q.getText().toString());
            AbstractC1920v.this.s();
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.devsupport.v$c */
    /* JADX INFO: compiled from: DevSupportManagerBase.java */
    class c implements p151j6.c {
        c() {
        }

        @Override // p151j6.c
        public void a() {
            AbstractC1920v.this.f24705p.b(!AbstractC1920v.this.f24705p.a());
            AbstractC1920v.this.f24694e.i();
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.devsupport.v$d */
    /* JADX INFO: compiled from: DevSupportManagerBase.java */
    class d extends ArrayAdapter<String> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ Set f24720q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(Context context, int i10, String[] strArr, Set set) {
            super(context, i10, strArr);
            this.f24720q = set;
        }

        @Override // android.widget.BaseAdapter, android.widget.ListAdapter
        public boolean areAllItemsEnabled() {
            return false;
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public View getView(int i10, View view, ViewGroup viewGroup) {
            View view2 = super.getView(i10, view, viewGroup);
            view2.setEnabled(isEnabled(i10));
            return view2;
        }

        @Override // android.widget.BaseAdapter, android.widget.ListAdapter
        public boolean isEnabled(int i10) {
            return !this.f24720q.contains(getItem(i10));
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.devsupport.v$e */
    /* JADX INFO: compiled from: DevSupportManagerBase.java */
    class e implements JSCHeapCapture.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ B6.h f24722a;

        e(B6.h hVar) {
            this.f24722a = hVar;
        }

        @Override // com.facebook.react.devsupport.JSCHeapCapture.a
        public void a(File file) {
            this.f24722a.a(file.toString());
        }

        @Override // com.facebook.react.devsupport.JSCHeapCapture.a
        public void b(JSCHeapCapture.b bVar) {
            this.f24722a.b(bVar.toString());
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.devsupport.v$f */
    /* JADX INFO: compiled from: DevSupportManagerBase.java */
    class f implements C1905f.g {
        f() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void j(B6.h hVar) {
            AbstractC1920v.this.g0(hVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void k() {
            AbstractC1920v.this.D();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void l() {
            AbstractC1920v.this.s();
        }

        @Override // com.facebook.react.devsupport.C1905f.g
        public void a(final B6.h hVar) {
            UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.facebook.react.devsupport.w
                @Override // java.lang.Runnable
                public final void run() {
                    this.f24725q.j(hVar);
                }
            });
        }

        @Override // com.facebook.react.devsupport.C1905f.g
        public void b() {
            AbstractC1920v.this.f24709t = true;
        }

        @Override // com.facebook.react.devsupport.C1905f.g
        public void c() {
            UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.facebook.react.devsupport.y
                @Override // java.lang.Runnable
                public final void run() {
                    this.f24728q.k();
                }
            });
        }

        @Override // com.facebook.react.devsupport.C1905f.g
        public void d() {
            if (!InspectorFlags.getFuseboxEnabled()) {
                AbstractC1920v.this.f24692c.n();
            }
            UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.facebook.react.devsupport.x
                @Override // java.lang.Runnable
                public final void run() {
                    this.f24727q.l();
                }
            });
        }

        @Override // com.facebook.react.devsupport.C1905f.g
        public void e() {
            AbstractC1920v.this.f24709t = false;
        }

        @Override // com.facebook.react.devsupport.C1905f.g
        public Map<String, B6.f> f() {
            return AbstractC1920v.this.f24688A;
        }
    }

    private void B0(String str, p151j6.j[] jVarArr, int i10, p151j6.f fVar) {
        this.f24711v = str;
        this.f24712w = jVarArr;
        this.f24714y = i10;
        this.f24713x = fVar;
    }

    private void a0(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, boolean z10) {
        if (Build.VERSION.SDK_INT < 34 || context.getApplicationInfo().targetSdkVersion < 34) {
            context.registerReceiver(broadcastReceiver, intentFilter);
        } else {
            context.registerReceiver(broadcastReceiver, intentFilter, z10 ? 2 : 4);
        }
    }

    private String c0() {
        try {
            return d0().l().toString();
        } catch (IllegalStateException unused) {
            return null;
        }
    }

    private static String e0(Context context) {
        return context.getPackageName() + ".RELOAD_APP_ACTION";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g0(B6.h hVar) {
        JSCHeapCapture jSCHeapCapture;
        ReactContext reactContext = this.f24704o;
        if (reactContext == null || (jSCHeapCapture = (JSCHeapCapture) reactContext.getNativeModule(JSCHeapCapture.class)) == null) {
            return;
        }
        jSCHeapCapture.captureHeap(this.f24690a.getCacheDir().getPath(), new e(hVar));
    }

    private void h0() {
        AlertDialog alertDialog = this.f24701l;
        if (alertDialog != null) {
            alertDialog.dismiss();
            this.f24701l = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void i0(p151j6.g gVar) {
        this.f24692c.u(gVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void j0(boolean z10) {
        this.f24705p.f(z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void k0(boolean z10) {
        this.f24705p.c(z10);
        s();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void l0(boolean z10) {
        this.f24705p.g(z10);
        s();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void n0() {
        Activity activityK = this.f24694e.k();
        if (activityK == null || activityK.isFinishing()) {
            M4.a.m("ReactNative", "Unable to launch change bundle location because react activity is not available");
            return;
        }
        EditText editText = new EditText(activityK);
        editText.setHint("localhost:8081");
        new AlertDialog.Builder(activityK).setTitle(this.f24690a.getString(C1937q.f24993b)).setView(editText).setPositiveButton(R.string.ok, new b(editText)).create().show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void o0() {
        boolean zI = this.f24705p.i();
        this.f24705p.c(!zI);
        ReactContext reactContext = this.f24704o;
        if (reactContext != null) {
            if (zI) {
                ((HMRClient) reactContext.getJSModule(HMRClient.class)).disable();
            } else {
                ((HMRClient) reactContext.getJSModule(HMRClient.class)).enable();
            }
        }
        if (zI || this.f24705p.h()) {
            return;
        }
        Context context = this.f24690a;
        Toast.makeText(context, context.getString(C1937q.f25000i), 1).show();
        this.f24705p.l(true);
        s();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void p0() {
        if (!this.f24705p.e()) {
            Activity activityK = this.f24694e.k();
            if (activityK == null) {
                M4.a.m("ReactNative", "Unable to get reference to react activity");
            } else {
                C1902c.h(activityK);
            }
        }
        p346w6.a aVar = this.f24705p;
        aVar.f(!aVar.e());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void q0() {
        Intent intent = new Intent(this.f24690a, (Class<?>) C1906g.class);
        intent.setFlags(268435456);
        this.f24690a.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void r0(p151j6.c[] cVarArr, DialogInterface dialogInterface, int i10) {
        cVarArr[i10].a();
        this.f24701l = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void s0(DialogInterface dialogInterface) {
        this.f24701l = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void t0(String str, p151j6.j[] jVarArr, int i10, p151j6.f fVar) {
        B0(str, jVarArr, i10, fVar);
        if (this.f24700k == null) {
            p058d6.g gVarD = d(NativeRedBoxSpec.NAME);
            if (gVarD != null) {
                this.f24700k = gVarD;
            } else {
                this.f24700k = new V(this);
            }
            this.f24700k.f(NativeRedBoxSpec.NAME);
        }
        if (this.f24700k.a()) {
            return;
        }
        this.f24700k.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void u0() {
        p346w6.a aVar = this.f24705p;
        aVar.b(!aVar.a());
        this.f24694e.i();
    }

    private void v0(Exception exc) {
        StringBuilder sb2 = new StringBuilder(exc.getMessage() == null ? "Exception in native call from JS" : exc.getMessage());
        for (Throwable cause = exc.getCause(); cause != null; cause = cause.getCause()) {
            sb2.append("\n\n");
            sb2.append(cause.getMessage());
        }
        if (!(exc instanceof JavascriptException)) {
            A0(sb2.toString(), exc);
        } else {
            M4.a.n("ReactNative", "Exception in native call from JS", exc);
            z0(exc.getMessage().toString(), new p151j6.j[0], -1, p151j6.f.JS);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void w0() {
        UiThreadUtil.assertOnUiThread();
        if (!this.f24708s) {
            C1902c c1902c = this.f24702m;
            if (c1902c != null) {
                c1902c.i(false);
            }
            if (this.f24707r) {
                throw null;
            }
            if (this.f24706q) {
                this.f24690a.unregisterReceiver(this.f24691b);
                this.f24706q = false;
            }
            q();
            h0();
            this.f24698i.c();
            this.f24692c.j();
            return;
        }
        C1902c c1902c2 = this.f24702m;
        if (c1902c2 != null) {
            c1902c2.i(this.f24705p.e());
        }
        if (!this.f24707r) {
            throw null;
        }
        if (!this.f24706q) {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction(e0(this.f24690a));
            a0(this.f24690a, this.f24691b, intentFilter, true);
            this.f24706q = true;
        }
        if (this.f24703n) {
            this.f24698i.a("Reloading...");
        }
        this.f24692c.x(getClass().getSimpleName(), new f());
    }

    private void y0(ReactContext reactContext) {
        if (this.f24704o == reactContext) {
            return;
        }
        this.f24704o = reactContext;
        C1902c c1902c = this.f24702m;
        if (c1902c != null) {
            c1902c.i(false);
        }
        if (reactContext != null) {
            this.f24702m = new C1902c(reactContext);
        }
        if (this.f24704o != null) {
            try {
                URL url = new URL(w());
                ((HMRClient) this.f24704o.getJSModule(HMRClient.class)).setup("android", url.getPath().substring(1), url.getHost(), url.getPort() != -1 ? url.getPort() : url.getDefaultPort(), this.f24705p.i());
            } catch (MalformedURLException e10) {
                A0(e10.getMessage(), e10);
            }
        }
        x0();
    }

    private void z0(final String str, final p151j6.j[] jVarArr, final int i10, final p151j6.f fVar) {
        UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.facebook.react.devsupport.m
            @Override // java.lang.Runnable
            public final void run() {
                this.f24673q.t0(str, jVarArr, i10, fVar);
            }
        });
    }

    @Override // p151j6.d
    public void A() {
        if (this.f24708s) {
            this.f24692c.w();
        }
    }

    public void A0(String str, Throwable th) {
        M4.a.n("ReactNative", "Exception in native call", th);
        z0(str, X.a(th), -1, p151j6.f.NATIVE);
    }

    @Override // p151j6.d
    public boolean B() {
        if (this.f24708s && this.f24696g.exists()) {
            try {
                String packageName = this.f24690a.getPackageName();
                if (this.f24696g.lastModified() > this.f24690a.getPackageManager().getPackageInfo(packageName, 0).lastUpdateTime) {
                    File file = new File(String.format(Locale.US, "/data/local/tmp/exopackage/%s//secondary-dex", packageName));
                    return !file.exists() || this.f24696g.lastModified() > file.lastModified();
                }
            } catch (PackageManager.NameNotFoundException unused) {
                M4.a.m("ReactNative", "DevSupport is unable to get current app info");
            }
        }
        return false;
    }

    @Override // p151j6.d
    public p151j6.j[] C() {
        return this.f24712w;
    }

    @Override // p151j6.d
    public void D() {
        if (this.f24701l == null && this.f24708s && !ActivityManager.isUserAMonkey()) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            HashSet hashSet = new HashSet();
            linkedHashMap.put(this.f24690a.getString(C1937q.f25006o), new a());
            if (this.f24705p.m()) {
                this.f24705p.g(false);
                s();
            }
            if (this.f24705p.getIsDeviceDebugEnabled() && !this.f24705p.m()) {
                boolean z10 = this.f24709t;
                String string = this.f24690a.getString(z10 ? C1937q.f24994c : C1937q.f24995d);
                if (!z10) {
                    hashSet.add(string);
                }
                linkedHashMap.put(string, new p151j6.c() { // from class: com.facebook.react.devsupport.o
                    @Override // p151j6.c
                    public final void a() {
                        this.f24680a.m0();
                    }
                });
            }
            linkedHashMap.put(this.f24690a.getString(C1937q.f24993b), new p151j6.c() { // from class: com.facebook.react.devsupport.p
                @Override // p151j6.c
                public final void a() {
                    this.f24681a.n0();
                }
            });
            linkedHashMap.put(this.f24690a.getString(C1937q.f25002k), new c());
            linkedHashMap.put(this.f24705p.i() ? this.f24690a.getString(C1937q.f25001j) : this.f24690a.getString(C1937q.f24998g), new p151j6.c() { // from class: com.facebook.react.devsupport.q
                @Override // p151j6.c
                public final void a() {
                    this.f24682a.o0();
                }
            });
            linkedHashMap.put(this.f24705p.e() ? this.f24690a.getString(C1937q.f25005n) : this.f24690a.getString(C1937q.f25004m), new p151j6.c() { // from class: com.facebook.react.devsupport.r
                @Override // p151j6.c
                public final void a() {
                    this.f24683a.p0();
                }
            });
            linkedHashMap.put(this.f24690a.getString(C1937q.f25007p), new p151j6.c() { // from class: com.facebook.react.devsupport.s
                @Override // p151j6.c
                public final void a() {
                    this.f24684a.q0();
                }
            });
            if (this.f24693d.size() > 0) {
                linkedHashMap.putAll(this.f24693d);
            }
            final p151j6.c[] cVarArr = (p151j6.c[]) linkedHashMap.values().toArray(new p151j6.c[0]);
            Activity activityK = this.f24694e.k();
            if (activityK == null || activityK.isFinishing()) {
                M4.a.m("ReactNative", "Unable to launch dev options menu because react activity isn't available");
                return;
            }
            LinearLayout linearLayout = new LinearLayout(activityK);
            linearLayout.setOrientation(1);
            TextView textView = new TextView(activityK);
            textView.setText(activityK.getString(C1937q.f24996e, f0()));
            textView.setPadding(0, 50, 0, 0);
            textView.setGravity(17);
            textView.setTextSize(16.0f);
            textView.setTypeface(textView.getTypeface(), 1);
            linearLayout.addView(textView);
            String strC0 = c0();
            if (strC0 != null) {
                TextView textView2 = new TextView(activityK);
                textView2.setText(activityK.getString(C1937q.f24997f, strC0));
                textView2.setPadding(0, 20, 0, 0);
                textView2.setGravity(17);
                textView2.setTextSize(14.0f);
                linearLayout.addView(textView2);
            }
            AlertDialog alertDialogCreate = new AlertDialog.Builder(activityK).setCustomTitle(linearLayout).setAdapter(new d(activityK, R.layout.simple_list_item_1, (String[]) linkedHashMap.keySet().toArray(new String[0]), hashSet), new DialogInterface.OnClickListener() { // from class: com.facebook.react.devsupport.t
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i10) {
                    this.f24685q.r0(cVarArr, dialogInterface, i10);
                }
            }).setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.facebook.react.devsupport.u
                @Override // android.content.DialogInterface.OnCancelListener
                public final void onCancel(DialogInterface dialogInterface) {
                    this.f24687q.s0(dialogInterface);
                }
            }).create();
            this.f24701l = alertDialogCreate;
            alertDialogCreate.show();
            ReactContext reactContext = this.f24704o;
            if (reactContext != null) {
                ((RCTNativeAppEventEmitter) reactContext.getJSModule(RCTNativeAppEventEmitter.class)).emit("RCTDevMenuShown", null);
            }
        }
    }

    @Override // p151j6.d
    public void E(ReactContext reactContext) {
        if (reactContext == this.f24704o) {
            y0(null);
        }
        System.gc();
    }

    @Override // p151j6.d
    /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
    public void m0() {
        this.f24692c.v(this.f24704o, this.f24690a.getString(C1937q.f25003l));
    }

    @Override // p151j6.d
    public void a(String str, j6.d.a aVar) {
        this.f24699j.a(str, aVar);
    }

    @Override // p151j6.d
    public View b(String str) {
        return this.f24694e.b(str);
    }

    public p151j6.b b0() {
        return this.f24698i;
    }

    @Override // p151j6.d
    public void c(final boolean z10) {
        if (this.f24708s) {
            UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.facebook.react.devsupport.k
                @Override // java.lang.Runnable
                public final void run() {
                    this.f24670q.k0(z10);
                }
            });
        }
    }

    @Override // p151j6.d
    public p058d6.g d(String str) {
        p058d6.h hVar = this.f24689B;
        if (hVar == null) {
            return null;
        }
        return hVar.d(str);
    }

    public P d0() {
        return this.f24694e;
    }

    @Override // p151j6.d
    public void e(View view) {
        this.f24694e.e(view);
    }

    @Override // p151j6.d
    public void f(final boolean z10) {
        if (this.f24708s) {
            UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.facebook.react.devsupport.i
                @Override // java.lang.Runnable
                public final void run() {
                    this.f24666q.j0(z10);
                }
            });
        }
    }

    protected abstract String f0();

    @Override // p151j6.d
    public void g(final boolean z10) {
        if (this.f24708s && this.f24705p.m() != z10) {
            UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.facebook.react.devsupport.n
                @Override // java.lang.Runnable
                public final void run() {
                    this.f24678q.l0(z10);
                }
            });
        }
    }

    @Override // p151j6.d
    public void h() {
        this.f24699j.h();
    }

    @Override // com.facebook.react.bridge.JSExceptionHandler
    public void handleException(Exception exc) {
        if (this.f24708s) {
            v0(exc);
        } else {
            this.f24697h.handleException(exc);
        }
    }

    @Override // p151j6.d
    public void i() {
        if (this.f24708s) {
            UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.facebook.react.devsupport.l
                @Override // java.lang.Runnable
                public final void run() {
                    this.f24672q.u0();
                }
            });
        }
    }

    @Override // p151j6.d
    public ReactContext j() {
        return this.f24704o;
    }

    @Override // p151j6.d
    public Activity k() {
        return this.f24694e.k();
    }

    @Override // p151j6.d
    public String l() {
        return this.f24696g.getAbsolutePath();
    }

    @Override // p151j6.d
    public String m() {
        return this.f24711v;
    }

    @Override // p151j6.d
    public void n() {
        this.f24692c.i();
    }

    @Override // p151j6.d
    public boolean o() {
        return this.f24708s;
    }

    @Override // p151j6.d
    public void p(String str, p151j6.c cVar) {
        this.f24693d.put(str, cVar);
    }

    @Override // p151j6.d
    public void q() {
        p058d6.g gVar = this.f24700k;
        if (gVar == null) {
            return;
        }
        gVar.c();
    }

    @Override // p151j6.d
    public void r(ReactContext reactContext) {
        y0(reactContext);
    }

    @Override // p151j6.d
    public Pair<String, p151j6.j[]> t(Pair<String, p151j6.j[]> pair) {
        List<p151j6.e> list = this.f24715z;
        if (list != null) {
            Iterator<p151j6.e> it = list.iterator();
            while (it.hasNext()) {
                Pair<String, p151j6.j[]> pairA = it.next().a(pair);
                if (pairA != null) {
                    pair = pairA;
                }
            }
        }
        return pair;
    }

    @Override // p151j6.d
    public void u(boolean z10) {
        this.f24708s = z10;
        x0();
    }

    @Override // p151j6.d
    public p151j6.f v() {
        return this.f24713x;
    }

    @Override // p151j6.d
    public String w() {
        String str = this.f24695f;
        return str == null ? "" : this.f24692c.t((String) p009a6.a.c(str));
    }

    @Override // p151j6.d
    public void x(final p151j6.g gVar) {
        new Runnable() { // from class: com.facebook.react.devsupport.j
            @Override // java.lang.Runnable
            public final void run() {
                this.f24668q.i0(gVar);
            }
        }.run();
    }

    public void x0() {
        if (UiThreadUtil.isOnUiThread()) {
            w0();
        } else {
            UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.facebook.react.devsupport.h
                @Override // java.lang.Runnable
                public final void run() {
                    this.f24665q.w0();
                }
            });
        }
    }

    @Override // p151j6.d
    /* JADX INFO: renamed from: y */
    public p346w6.a getDevSettings() {
        return this.f24705p;
    }

    @Override // p151j6.d
    public p151j6.i z() {
        return this.f24710u;
    }
}
