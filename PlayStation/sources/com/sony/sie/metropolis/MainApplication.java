package com.sony.sie.metropolis;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.SystemClock;
import com.bugsnag.android.BreadcrumbType;
import com.bugsnag.android.Bugsnag;
import com.bugsnag.android.Configuration;
import com.bugsnag.android.Event;
import com.bugsnag.android.OnErrorCallback;
import com.bugsnag.android.internal.ImmutableConfigKt;
import com.facebook.react.C1933m;
import com.facebook.react.InterfaceC2001x;
import com.facebook.react.M;
import com.facebook.react.N;
import com.facebook.react.modules.network.i;
import com.facebook.react.modules.network.j;
import com.facebook.react.soloader.OpenSourceMergedSoMapping;
import com.facebook.soloader.SoLoader;
import com.scee.psxandroid.BuildConfig;
import com.shopify.reactnative.flash_list.f;
import com.sony.sie.metropolis.MainApplication;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import ke.z;

/* JADX INFO: loaded from: classes2.dex */
public class MainApplication extends Application implements InterfaceC2001x {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final M f29952q = new a(this);

    class a extends com.facebook.react.defaults.c {
        a(Application application) {
            super(application);
        }

        @Override // com.facebook.react.defaults.c
        protected boolean A() {
            return false;
        }

        @Override // com.facebook.react.M
        protected String k() {
            return "index";
        }

        @Override // com.facebook.react.M
        protected List<N> n() {
            ArrayList<N> arrayListA = new C1933m(this).a();
            arrayListA.add(new Wa.a(Oa.c.a()));
            arrayListA.add(new Za.b());
            arrayListA.add(new p014ab.b());
            arrayListA.add(new Ua.c());
            arrayListA.add(new Ta.a());
            arrayListA.add(new Pa.b());
            arrayListA.add(new Ra.a());
            arrayListA.add(new com.sony.sie.metropolis.credential.b());
            arrayListA.add(new f());
            return arrayListA;
        }

        @Override // com.facebook.react.M
        public boolean v() {
            return false;
        }

        @Override // com.facebook.react.defaults.c
        protected Boolean z() {
            return Boolean.TRUE;
        }
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ Context f29954q;

        b(Context context) {
            this.f29954q = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            Ua.b.c().d(this.f29954q);
        }
    }

    class c extends HashSet<String> {
        c() {
            add(ImmutableConfigKt.RELEASE_STAGE_PRODUCTION);
        }
    }

    class d extends HashSet<BreadcrumbType> {
        d() {
            add(BreadcrumbType.NAVIGATION);
            add(BreadcrumbType.STATE);
            add(BreadcrumbType.ERROR);
            add(BreadcrumbType.USER);
        }
    }

    class e implements OnErrorCallback {
        e() {
        }

        @Override // com.bugsnag.android.OnErrorCallback
        public boolean onError(Event event) {
            Context applicationContext = MainApplication.this.getApplicationContext();
            Ca.c cVar = new Ca.c(applicationContext);
            Ca.b bVar = new Ca.b(applicationContext);
            event.addMetadata("SpecialInfo", "hAccountId", com.playstation.persistent.a.e(applicationContext).f("hashedAccountId"));
            event.addMetadata("SpecialInfo", "duid", cVar.p());
            if (cVar.q()) {
                return true;
            }
            event.addMetadata("SpecialInfo", "networkOperatorName", cVar.j());
            event.addMetadata("SpecialInfo", "simOperatorName", cVar.l());
            event.addMetadata("SpecialInfo", "grantedPermissions", bVar.f());
            return true;
        }
    }

    private Configuration d() {
        Configuration configurationLoad = Configuration.load(this);
        configurationLoad.setMaxBreadcrumbs(100);
        configurationLoad.setEnabledReleaseStages(new c());
        configurationLoad.setReleaseStage(ImmutableConfigKt.RELEASE_STAGE_PRODUCTION);
        configurationLoad.getEnabledErrorTypes().setAnrs(true);
        configurationLoad.getEnabledErrorTypes().setNdkCrashes(true);
        configurationLoad.getEnabledErrorTypes().setUnhandledExceptions(true);
        configurationLoad.getEnabledErrorTypes().setUnhandledRejections(true);
        configurationLoad.addMetadata("App", "GIT_SHA", BuildConfig.GIT_SHA);
        configurationLoad.setEnabledBreadcrumbTypes(new d());
        configurationLoad.addOnError(new e());
        return configurationLoad;
    }

    @Override // com.facebook.react.InterfaceC2001x
    public M a() {
        return this.f29952q;
    }

    void f() {
        Va.c.a().b().execute(new b(this));
    }

    @Override // android.app.Application, android.content.ComponentCallbacks
    public void onConfigurationChanged(android.content.res.Configuration configuration) {
        super.onConfigurationChanged(configuration);
        X0.a.b(this).d(new Intent("onConfigurationChanged"));
    }

    @Override // android.app.Application
    public void onCreate() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        p185la.b.b().d(jCurrentTimeMillis);
        p185la.e.INSTANCE.l(jElapsedRealtime);
        Bugsnag.start(this, d());
        super.onCreate();
        try {
            SoLoader.l(this, OpenSourceMergedSoMapping.f25089a);
            Context applicationContext = getApplicationContext();
            Oa.d.a();
            String strA = Va.a.a(applicationContext);
            Oa.c.b(applicationContext, strA);
            final z zVarA = Qa.a.a(this, strA);
            j.g(new i() { // from class: Na.d
                @Override // com.facebook.react.modules.network.i
                public final z a() {
                    return MainApplication.e(zVarA);
                }
            });
            f();
            p185la.b.b().c(System.currentTimeMillis());
            registerActivityLifecycleCallbacks(org.wonday.orientation.a.a());
            Na.e.a(this);
        } catch (Exception e10) {
            throw new RuntimeException("SoLoader.init() failed.", e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ z e(z zVar) {
        return zVar;
    }
}
