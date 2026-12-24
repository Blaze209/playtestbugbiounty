package com.facebook.react;

import android.app.Application;
import com.facebook.react.bridge.JSExceptionHandler;
import com.facebook.react.bridge.JavaScriptExecutorFactory;
import com.facebook.react.bridge.ReactMarker;
import com.facebook.react.bridge.ReactMarkerConstants;
import com.facebook.react.bridge.UIManagerProvider;
import com.facebook.react.common.LifecycleState;
import com.facebook.react.devsupport.InterfaceC1924z;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: ReactNativeHost.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class M {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Application f24192a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private I f24193b;

    /* JADX INFO: compiled from: ReactNativeHost.java */
    class a implements p058d6.h {
        a() {
        }

        @Override // p058d6.h
        public p058d6.g d(String str) {
            return null;
        }
    }

    protected M(Application application) {
        this.f24192a = application;
    }

    public synchronized void a() {
        I i10 = this.f24193b;
        if (i10 != null) {
            i10.M();
            this.f24193b = null;
        }
    }

    protected I b() {
        ReactMarker.logMarker(ReactMarkerConstants.BUILD_REACT_INSTANCE_MANAGER_START);
        L lC = c();
        ReactMarker.logMarker(ReactMarkerConstants.BUILD_REACT_INSTANCE_MANAGER_END);
        return lC.b();
    }

    protected L c() {
        L lQ = I.u().d(this.f24192a).n(k()).w(v()).h(g()).g(f()).t(s()).u(t()).m(j()).p(m()).s(r()).o(l()).v(u()).i(LifecycleState.BEFORE_CREATE).r(q()).l(i()).f(e()).q(o());
        Iterator<N> it = n().iterator();
        while (it.hasNext()) {
            lQ.a(it.next());
        }
        String strH = h();
        if (strH != null) {
            lQ.j(strH);
        } else {
            lQ.e((String) p009a6.a.c(d()));
        }
        return lQ;
    }

    protected String d() {
        return "index.android.bundle";
    }

    protected p196m6.b e() {
        return null;
    }

    protected p151j6.b f() {
        return null;
    }

    protected InterfaceC1924z g() {
        return null;
    }

    protected String h() {
        return null;
    }

    protected abstract EnumC1928h i();

    protected JSExceptionHandler j() {
        return null;
    }

    protected abstract String k();

    protected JavaScriptExecutorFactory l() {
        return null;
    }

    public boolean m() {
        return false;
    }

    protected abstract List<N> n();

    protected p151j6.h o() {
        return null;
    }

    public synchronized I p() {
        try {
            if (this.f24193b == null) {
                ReactMarker.logMarker(ReactMarkerConstants.INIT_REACT_RUNTIME_START);
                ReactMarker.logMarker(ReactMarkerConstants.GET_REACT_INSTANCE_MANAGER_START);
                this.f24193b = b();
                ReactMarker.logMarker(ReactMarkerConstants.GET_REACT_INSTANCE_MANAGER_END);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f24193b;
    }

    protected abstract U.a q();

    protected p151j6.i r() {
        return null;
    }

    public boolean s() {
        return true;
    }

    public p058d6.h t() {
        return new a();
    }

    protected abstract UIManagerProvider u();

    public abstract boolean v();

    public synchronized boolean w() {
        return this.f24193b != null;
    }
}
