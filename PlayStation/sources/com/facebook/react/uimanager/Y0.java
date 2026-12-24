package com.facebook.react.uimanager;

import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import com.facebook.react.bridge.UiThreadUtil;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: ViewManagerRegistry.java */
/* JADX INFO: loaded from: classes2.dex */
public final class Y0 implements ComponentCallbacks2 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Map<String, ViewManager> f25286q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final Z0 f25287u;

    /* JADX INFO: compiled from: ViewManagerRegistry.java */
    class a implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ List f25288q;

        a(List list) {
            this.f25288q = list;
        }

        @Override // java.lang.Runnable
        public void run() {
            Iterator it = this.f25288q.iterator();
            while (it.hasNext()) {
                ((ViewManager) it.next()).trimMemory();
            }
        }
    }

    public Y0(Z0 z10) {
        this.f25286q = p058d6.d.b();
        this.f25287u = z10;
    }

    private ViewManager d(String str) {
        ViewManager viewManagerB = this.f25287u.b(str);
        if (viewManagerB != null) {
            this.f25286q.put(str, viewManagerB);
        }
        return viewManagerB;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void g(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((ViewManager) it.next()).invalidate();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void h(List list, int i10) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((ViewManager) it.next()).onSurfaceStopped(i10);
        }
    }

    public synchronized ViewManager c(String str) {
        try {
            ViewManager viewManager = this.f25286q.get(str);
            if (viewManager != null) {
                return viewManager;
            }
            String str2 = "RCT" + str;
            ViewManager viewManager2 = this.f25286q.get(str2);
            if (viewManager2 != null) {
                return viewManager2;
            }
            if (this.f25287u == null) {
                throw new O("No ViewManager found for class " + str);
            }
            ViewManager viewManagerD = d(str);
            if (viewManagerD != null) {
                return viewManagerD;
            }
            ViewManager viewManagerD2 = d(str2);
            if (viewManagerD2 != null) {
                return viewManagerD2;
            }
            throw new O("ViewManagerResolver returned null for either " + str + " or " + str2 + ", existing names are: " + this.f25287u.a());
        } catch (Throwable th) {
            throw th;
        }
    }

    synchronized ViewManager e(String str) {
        ViewManager viewManager = this.f25286q.get(str);
        if (viewManager != null) {
            return viewManager;
        }
        if (this.f25287u == null) {
            return null;
        }
        return d(str);
    }

    public void f() {
        final ArrayList arrayList;
        synchronized (this) {
            arrayList = new ArrayList(this.f25286q.values());
        }
        Runnable runnable = new Runnable() { // from class: com.facebook.react.uimanager.W0
            @Override // java.lang.Runnable
            public final void run() {
                Y0.g(arrayList);
            }
        };
        if (UiThreadUtil.isOnUiThread()) {
            runnable.run();
        } else {
            UiThreadUtil.runOnUiThread(runnable);
        }
    }

    public void i(final int i10) {
        final ArrayList arrayList;
        synchronized (this) {
            arrayList = new ArrayList(this.f25286q.values());
        }
        Runnable runnable = new Runnable() { // from class: com.facebook.react.uimanager.X0
            @Override // java.lang.Runnable
            public final void run() {
                Y0.h(arrayList, i10);
            }
        };
        if (UiThreadUtil.isOnUiThread()) {
            runnable.run();
        } else {
            UiThreadUtil.runOnUiThread(runnable);
        }
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
        onTrimMemory(0);
    }

    @Override // android.content.ComponentCallbacks2
    public void onTrimMemory(int i10) {
        ArrayList arrayList;
        synchronized (this) {
            arrayList = new ArrayList(this.f25286q.values());
        }
        a aVar = new a(arrayList);
        if (UiThreadUtil.isOnUiThread()) {
            aVar.run();
        } else {
            UiThreadUtil.runOnUiThread(aVar);
        }
    }

    public Y0(List<ViewManager> list) {
        HashMap mapB = p058d6.d.b();
        for (ViewManager viewManager : list) {
            mapB.put(viewManager.getName(), viewManager);
        }
        this.f25286q = mapB;
        this.f25287u = null;
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
    }
}
