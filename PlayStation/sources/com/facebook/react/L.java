package com.facebook.react;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import com.facebook.hermes.reactexecutor.HermesExecutor;
import com.facebook.react.bridge.JSBundleLoader;
import com.facebook.react.bridge.JSExceptionHandler;
import com.facebook.react.bridge.JavaScriptExecutorFactory;
import com.facebook.react.bridge.NotThreadSafeBridgeIdleDebugListener;
import com.facebook.react.bridge.UIManagerProvider;
import com.facebook.react.common.LifecycleState;
import com.facebook.react.devsupport.C1903d;
import com.facebook.react.devsupport.InterfaceC1924z;
import com.facebook.react.jscexecutor.JSCExecutor;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: ReactInstanceManagerBuilder.java */
/* JADX INFO: loaded from: classes2.dex */
public class L {

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private static final String f24163C = "L";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f24167b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private JSBundleLoader f24168c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f24169d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private NotThreadSafeBridgeIdleDebugListener f24170e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Application f24171f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f24172g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private InterfaceC1924z f24173h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f24174i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f24175j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private LifecycleState f24176k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private JSExceptionHandler f24177l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Activity f24178m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private p331v6.a f24179n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private p151j6.i f24180o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f24181p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private p151j6.a f24182q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private JavaScriptExecutorFactory f24183r;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private UIManagerProvider f24186u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private Map<String, B6.f> f24187v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private U.a f24188w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private p058d6.h f24189x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private p151j6.b f24190y;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<N> f24166a = new ArrayList();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f24184s = 1;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f24185t = -1;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private EnumC1928h f24191z = null;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private p196m6.b f24164A = null;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private p151j6.h f24165B = null;

    L() {
    }

    private JavaScriptExecutorFactory c(String str, String str2, Context context) {
        I.L(context);
        EnumC1928h enumC1928h = this.f24191z;
        if (enumC1928h != null) {
            if (enumC1928h == EnumC1928h.HERMES) {
                HermesExecutor.a();
                return new com.facebook.hermes.reactexecutor.a();
            }
            JSCExecutor.b();
            return new p241p6.a(str, str2);
        }
        try {
            try {
                HermesExecutor.a();
                return new com.facebook.hermes.reactexecutor.a();
            } catch (UnsatisfiedLinkError unused) {
                JSCExecutor.b();
                return new p241p6.a(str, str2);
            }
        } catch (UnsatisfiedLinkError e10) {
            M4.a.m(f24163C, "Unable to load neither the Hermes nor the JSC native library. Your application is not built correctly and will fail to execute");
            if (e10.getMessage().contains("__cxa_bad_typeid")) {
                throw e10;
            }
            return null;
        }
    }

    public L a(N n10) {
        this.f24166a.add(n10);
        return this;
    }

    public I b() {
        String str;
        p009a6.a.d(this.f24171f, "Application property has not been set with this builder");
        if (this.f24176k == LifecycleState.RESUMED) {
            p009a6.a.d(this.f24178m, "Activity needs to be set if initial lifecycle state is resumed");
        }
        boolean z10 = true;
        p009a6.a.b((!this.f24172g && this.f24167b == null && this.f24168c == null) ? false : true, "JS Bundle File or Asset URL has to be provided when dev support is disabled");
        if (this.f24169d == null && this.f24167b == null && this.f24168c == null) {
            z10 = false;
        }
        p009a6.a.b(z10, "Either MainModulePath or JS Bundle File needs to be provided");
        String packageName = this.f24171f.getPackageName();
        String strD = com.facebook.react.modules.systeminfo.a.d();
        Application application = this.f24171f;
        Activity activity = this.f24178m;
        p331v6.a aVar = this.f24179n;
        JavaScriptExecutorFactory javaScriptExecutorFactory = this.f24183r;
        JavaScriptExecutorFactory javaScriptExecutorFactoryC = javaScriptExecutorFactory == null ? c(packageName, strD, application.getApplicationContext()) : javaScriptExecutorFactory;
        JSBundleLoader jSBundleLoaderCreateAssetLoader = this.f24168c;
        if (jSBundleLoaderCreateAssetLoader == null && (str = this.f24167b) != null) {
            jSBundleLoaderCreateAssetLoader = JSBundleLoader.createAssetLoader(this.f24171f, str, false);
        }
        JSBundleLoader jSBundleLoader = jSBundleLoaderCreateAssetLoader;
        String str2 = this.f24169d;
        List<N> list = this.f24166a;
        boolean z11 = this.f24172g;
        InterfaceC1924z c1903d = this.f24173h;
        if (c1903d == null) {
            c1903d = new C1903d();
        }
        return new I(application, activity, aVar, javaScriptExecutorFactoryC, jSBundleLoader, str2, list, z11, c1903d, this.f24174i, this.f24175j, this.f24170e, (LifecycleState) p009a6.a.d(this.f24176k, "Initial lifecycle state was not set"), this.f24177l, this.f24180o, this.f24181p, this.f24182q, this.f24184s, this.f24185t, this.f24186u, this.f24187v, this.f24188w, this.f24189x, this.f24190y, this.f24164A, this.f24165B);
    }

    public L d(Application application) {
        this.f24171f = application;
        return this;
    }

    public L e(String str) {
        String str2;
        if (str == null) {
            str2 = null;
        } else {
            str2 = "assets://" + str;
        }
        this.f24167b = str2;
        this.f24168c = null;
        return this;
    }

    public L f(p196m6.b bVar) {
        this.f24164A = bVar;
        return this;
    }

    public L g(p151j6.b bVar) {
        this.f24190y = bVar;
        return this;
    }

    public L h(InterfaceC1924z interfaceC1924z) {
        this.f24173h = interfaceC1924z;
        return this;
    }

    public L i(LifecycleState lifecycleState) {
        this.f24176k = lifecycleState;
        return this;
    }

    public L j(String str) {
        if (!str.startsWith("assets://")) {
            return k(JSBundleLoader.createFileLoader(str));
        }
        this.f24167b = str;
        this.f24168c = null;
        return this;
    }

    public L k(JSBundleLoader jSBundleLoader) {
        this.f24168c = jSBundleLoader;
        this.f24167b = null;
        return this;
    }

    public L l(EnumC1928h enumC1928h) {
        this.f24191z = enumC1928h;
        return this;
    }

    public L m(JSExceptionHandler jSExceptionHandler) {
        this.f24177l = jSExceptionHandler;
        return this;
    }

    public L n(String str) {
        this.f24169d = str;
        return this;
    }

    public L o(JavaScriptExecutorFactory javaScriptExecutorFactory) {
        this.f24183r = javaScriptExecutorFactory;
        return this;
    }

    public L p(boolean z10) {
        this.f24181p = z10;
        return this;
    }

    public L q(p151j6.h hVar) {
        this.f24165B = hVar;
        return this;
    }

    public L r(U.a aVar) {
        this.f24188w = aVar;
        return this;
    }

    public L s(p151j6.i iVar) {
        this.f24180o = iVar;
        return this;
    }

    public L t(boolean z10) {
        this.f24174i = z10;
        return this;
    }

    public L u(p058d6.h hVar) {
        this.f24189x = hVar;
        return this;
    }

    public L v(UIManagerProvider uIManagerProvider) {
        this.f24186u = uIManagerProvider;
        return this;
    }

    public L w(boolean z10) {
        this.f24172g = z10;
        return this;
    }
}
