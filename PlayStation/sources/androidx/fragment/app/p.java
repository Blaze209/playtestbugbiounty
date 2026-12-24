package androidx.fragment.app;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: FragmentLifecycleCallbacksDispatcher.java */
/* JADX INFO: loaded from: classes.dex */
class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CopyOnWriteArrayList<a> f16966a = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final q f16967b;

    /* JADX INFO: compiled from: FragmentLifecycleCallbacksDispatcher.java */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final q.k f16968a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final boolean f16969b;

        a(q.k kVar, boolean z10) {
            this.f16968a = kVar;
            this.f16969b = z10;
        }
    }

    p(q qVar) {
        this.f16967b = qVar;
    }

    void a(i iVar, Bundle bundle, boolean z10) {
        i iVarY0 = this.f16967b.y0();
        if (iVarY0 != null) {
            iVarY0.U().x0().a(iVar, bundle, true);
        }
        for (a aVar : this.f16966a) {
            if (!z10 || aVar.f16969b) {
                aVar.f16968a.onFragmentActivityCreated(this.f16967b, iVar, bundle);
            }
        }
    }

    void b(i iVar, boolean z10) {
        Context contextL = this.f16967b.v0().l();
        i iVarY0 = this.f16967b.y0();
        if (iVarY0 != null) {
            iVarY0.U().x0().b(iVar, true);
        }
        for (a aVar : this.f16966a) {
            if (!z10 || aVar.f16969b) {
                aVar.f16968a.onFragmentAttached(this.f16967b, iVar, contextL);
            }
        }
    }

    void c(i iVar, Bundle bundle, boolean z10) {
        i iVarY0 = this.f16967b.y0();
        if (iVarY0 != null) {
            iVarY0.U().x0().c(iVar, bundle, true);
        }
        for (a aVar : this.f16966a) {
            if (!z10 || aVar.f16969b) {
                aVar.f16968a.onFragmentCreated(this.f16967b, iVar, bundle);
            }
        }
    }

    void d(i iVar, boolean z10) {
        i iVarY0 = this.f16967b.y0();
        if (iVarY0 != null) {
            iVarY0.U().x0().d(iVar, true);
        }
        for (a aVar : this.f16966a) {
            if (!z10 || aVar.f16969b) {
                aVar.f16968a.onFragmentDestroyed(this.f16967b, iVar);
            }
        }
    }

    void e(i iVar, boolean z10) {
        i iVarY0 = this.f16967b.y0();
        if (iVarY0 != null) {
            iVarY0.U().x0().e(iVar, true);
        }
        for (a aVar : this.f16966a) {
            if (!z10 || aVar.f16969b) {
                aVar.f16968a.onFragmentDetached(this.f16967b, iVar);
            }
        }
    }

    void f(i iVar, boolean z10) {
        i iVarY0 = this.f16967b.y0();
        if (iVarY0 != null) {
            iVarY0.U().x0().f(iVar, true);
        }
        for (a aVar : this.f16966a) {
            if (!z10 || aVar.f16969b) {
                aVar.f16968a.onFragmentPaused(this.f16967b, iVar);
            }
        }
    }

    void g(i iVar, boolean z10) {
        Context contextL = this.f16967b.v0().l();
        i iVarY0 = this.f16967b.y0();
        if (iVarY0 != null) {
            iVarY0.U().x0().g(iVar, true);
        }
        for (a aVar : this.f16966a) {
            if (!z10 || aVar.f16969b) {
                aVar.f16968a.onFragmentPreAttached(this.f16967b, iVar, contextL);
            }
        }
    }

    void h(i iVar, Bundle bundle, boolean z10) {
        i iVarY0 = this.f16967b.y0();
        if (iVarY0 != null) {
            iVarY0.U().x0().h(iVar, bundle, true);
        }
        for (a aVar : this.f16966a) {
            if (!z10 || aVar.f16969b) {
                aVar.f16968a.onFragmentPreCreated(this.f16967b, iVar, bundle);
            }
        }
    }

    void i(i iVar, boolean z10) {
        i iVarY0 = this.f16967b.y0();
        if (iVarY0 != null) {
            iVarY0.U().x0().i(iVar, true);
        }
        for (a aVar : this.f16966a) {
            if (!z10 || aVar.f16969b) {
                aVar.f16968a.onFragmentResumed(this.f16967b, iVar);
            }
        }
    }

    void j(i iVar, Bundle bundle, boolean z10) {
        i iVarY0 = this.f16967b.y0();
        if (iVarY0 != null) {
            iVarY0.U().x0().j(iVar, bundle, true);
        }
        for (a aVar : this.f16966a) {
            if (!z10 || aVar.f16969b) {
                aVar.f16968a.onFragmentSaveInstanceState(this.f16967b, iVar, bundle);
            }
        }
    }

    void k(i iVar, boolean z10) {
        i iVarY0 = this.f16967b.y0();
        if (iVarY0 != null) {
            iVarY0.U().x0().k(iVar, true);
        }
        for (a aVar : this.f16966a) {
            if (!z10 || aVar.f16969b) {
                aVar.f16968a.onFragmentStarted(this.f16967b, iVar);
            }
        }
    }

    void l(i iVar, boolean z10) {
        i iVarY0 = this.f16967b.y0();
        if (iVarY0 != null) {
            iVarY0.U().x0().l(iVar, true);
        }
        for (a aVar : this.f16966a) {
            if (!z10 || aVar.f16969b) {
                aVar.f16968a.onFragmentStopped(this.f16967b, iVar);
            }
        }
    }

    void m(i iVar, View view, Bundle bundle, boolean z10) {
        i iVarY0 = this.f16967b.y0();
        if (iVarY0 != null) {
            iVarY0.U().x0().m(iVar, view, bundle, true);
        }
        for (a aVar : this.f16966a) {
            if (!z10 || aVar.f16969b) {
                aVar.f16968a.onFragmentViewCreated(this.f16967b, iVar, view, bundle);
            }
        }
    }

    void n(i iVar, boolean z10) {
        i iVarY0 = this.f16967b.y0();
        if (iVarY0 != null) {
            iVarY0.U().x0().n(iVar, true);
        }
        for (a aVar : this.f16966a) {
            if (!z10 || aVar.f16969b) {
                aVar.f16968a.onFragmentViewDestroyed(this.f16967b, iVar);
            }
        }
    }

    public void o(q.k kVar, boolean z10) {
        this.f16966a.add(new a(kVar, z10));
    }
}
