package A;

import android.view.Surface;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeoutException;

/* JADX INFO: renamed from: A.j0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DeferrableSurfaces.java */
/* JADX INFO: loaded from: classes.dex */
public final class C0622j0 {

    /* JADX INFO: renamed from: A.j0$a */
    /* JADX INFO: compiled from: DeferrableSurfaces.java */
    class a implements F.c<List<Surface>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f254a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.concurrent.futures.c.a f255b;

        a(boolean z10, androidx.concurrent.futures.c.a aVar) {
            this.f254a = z10;
            this.f255b = aVar;
        }

        @Override // F.c
        public void a(Throwable th) {
            if (th instanceof TimeoutException) {
                this.f255b.f(th);
            } else {
                this.f255b.c(Collections.emptyList());
            }
        }

        @Override // F.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onSuccess(List<Surface> list) {
            p340w0.f.g(list);
            ArrayList arrayList = new ArrayList(list);
            if (this.f254a) {
                arrayList.removeAll(Collections.singleton(null));
            }
            this.f255b.c(arrayList);
        }
    }

    public static void c(List<AbstractC0616g0> list) {
        Iterator<AbstractC0616g0> it = list.iterator();
        while (it.hasNext()) {
            it.next().e();
        }
    }

    public static void d(List<AbstractC0616g0> list) throws AbstractC0616g0.a {
        if (list.isEmpty()) {
            return;
        }
        int i10 = 0;
        do {
            try {
                list.get(i10).l();
                i10++;
            } catch (AbstractC0616g0.a e10) {
                for (int i11 = i10 - 1; i11 >= 0; i11--) {
                    list.get(i11).e();
                }
                throw e10;
            }
        } while (i10 < list.size());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object f(final com.google.common.util.concurrent.q qVar, Executor executor, boolean z10, Collection collection, androidx.concurrent.futures.c.a aVar) {
        aVar.a(new Runnable() { // from class: A.i0
            @Override // java.lang.Runnable
            public final void run() {
                qVar.cancel(true);
            }
        }, executor);
        F.n.j(qVar, new a(z10, aVar), executor);
        return "surfaceList[" + collection + "]";
    }

    public static com.google.common.util.concurrent.q<List<Surface>> g(final Collection<AbstractC0616g0> collection, final boolean z10, long j10, final Executor executor, ScheduledExecutorService scheduledExecutorService) {
        ArrayList arrayList = new ArrayList();
        Iterator<AbstractC0616g0> it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(F.n.B(it.next().j()));
        }
        final com.google.common.util.concurrent.q qVarZ = F.n.z(j10, scheduledExecutorService, F.n.F(arrayList));
        return androidx.concurrent.futures.c.a(new androidx.concurrent.futures.c.InterfaceC0194c() { // from class: A.h0
            @Override // androidx.concurrent.futures.c.InterfaceC0194c
            public final Object a(androidx.concurrent.futures.c.a aVar) {
                return C0622j0.f(qVarZ, executor, z10, collection, aVar);
            }
        });
    }
}
