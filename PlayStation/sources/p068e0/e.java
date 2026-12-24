package p068e0;

import A.AbstractC0633p;
import A.I;
import A.InterfaceC0652z;
import A.J;
import A.J0;
import F.c;
import F.d;
import F.n;
import androidx.p018lifecycle.w;
import com.google.common.util.concurrent.q;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p354x.C3236g0;
import p354x.InterfaceC3250o;

/* JADX INFO: compiled from: PreviewStreamStateObserver.java */
/* JADX INFO: loaded from: classes.dex */
final class e implements J0.a<J.a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final I f31693a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final w<m.e> f31694b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private m.e f31695c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final n f31696d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    q<Void> f31697e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f31698f = false;

    /* JADX INFO: compiled from: PreviewStreamStateObserver.java */
    class a implements c<Void> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f31699a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ InterfaceC3250o f31700b;

        a(List list, InterfaceC3250o interfaceC3250o) {
            this.f31699a = list;
            this.f31700b = interfaceC3250o;
        }

        @Override // F.c
        public void a(Throwable th) {
            e.this.f31697e = null;
            if (this.f31699a.isEmpty()) {
                return;
            }
            Iterator it = this.f31699a.iterator();
            while (it.hasNext()) {
                ((I) this.f31700b).g((AbstractC0633p) it.next());
            }
            this.f31699a.clear();
        }

        @Override // F.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void r10) {
            e.this.f31697e = null;
        }
    }

    /* JADX INFO: compiled from: PreviewStreamStateObserver.java */
    class b extends AbstractC0633p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.concurrent.futures.c.a f31702a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ InterfaceC3250o f31703b;

        b(androidx.concurrent.futures.c.a aVar, InterfaceC3250o interfaceC3250o) {
            this.f31702a = aVar;
            this.f31703b = interfaceC3250o;
        }

        @Override // A.AbstractC0633p
        public void b(int i10, InterfaceC0652z interfaceC0652z) {
            this.f31702a.c(null);
            ((I) this.f31703b).g(this);
        }
    }

    e(I i10, w<m.e> wVar, n nVar) {
        this.f31693a = i10;
        this.f31694b = wVar;
        this.f31696d = nVar;
        synchronized (this) {
            this.f31695c = wVar.f();
        }
    }

    private void e() {
        q<Void> qVar = this.f31697e;
        if (qVar != null) {
            qVar.cancel(false);
            this.f31697e = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ q g(Void r10) {
        return this.f31696d.i();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Void h(Void r10) {
        l(m.e.STREAMING);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object i(InterfaceC3250o interfaceC3250o, List list, androidx.concurrent.futures.c.a aVar) {
        b bVar = new b(aVar, interfaceC3250o);
        list.add(bVar);
        ((I) interfaceC3250o).i(E.c.b(), bVar);
        return "waitForCaptureResult";
    }

    private void k(InterfaceC3250o interfaceC3250o) {
        l(m.e.IDLE);
        ArrayList arrayList = new ArrayList();
        d dVarE = d.a(m(interfaceC3250o, arrayList)).f(new F.a() { // from class: e0.b
            @Override // F.a
            public final q apply(Object obj) {
                return this.f31688a.g((Void) obj);
            }
        }, E.c.b()).e(new p189m.a() { // from class: e0.c
            @Override // p189m.a
            public final Object apply(Object obj) {
                return this.f31689a.h((Void) obj);
            }
        }, E.c.b());
        this.f31697e = dVarE;
        n.j(dVarE, new a(arrayList, interfaceC3250o), E.c.b());
    }

    private q<Void> m(final InterfaceC3250o interfaceC3250o, final List<AbstractC0633p> list) {
        return androidx.concurrent.futures.c.a(new androidx.concurrent.futures.c.InterfaceC0194c() { // from class: e0.d
            @Override // androidx.concurrent.futures.c.InterfaceC0194c
            public final Object a(androidx.concurrent.futures.c.a aVar) {
                return this.f31690a.i(interfaceC3250o, list, aVar);
            }
        });
    }

    void f() {
        e();
    }

    @Override // A.J0.a
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public void a(J.a aVar) {
        if (aVar == J.a.CLOSING || aVar == J.a.CLOSED || aVar == J.a.RELEASING || aVar == J.a.RELEASED) {
            l(m.e.IDLE);
            if (this.f31698f) {
                this.f31698f = false;
                e();
                return;
            }
            return;
        }
        if ((aVar == J.a.OPENING || aVar == J.a.OPEN || aVar == J.a.PENDING_OPEN) && !this.f31698f) {
            k(this.f31693a);
            this.f31698f = true;
        }
    }

    void l(m.e eVar) {
        synchronized (this) {
            try {
                if (this.f31695c.equals(eVar)) {
                    return;
                }
                this.f31695c = eVar;
                C3236g0.a("StreamStateObserver", "Update Preview stream state to " + eVar);
                this.f31694b.m(eVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // A.J0.a
    public void onError(Throwable th) {
        f();
        l(m.e.IDLE);
    }
}
