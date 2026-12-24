package androidx.transition;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: TransitionManager.java */
/* JADX INFO: loaded from: classes.dex */
public class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static AbstractC1698k f21003a = new C1688a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static ThreadLocal<WeakReference<p145j0.a<ViewGroup, ArrayList<AbstractC1698k>>>> f21004b = new ThreadLocal<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static ArrayList<ViewGroup> f21005c = new ArrayList<>();

    public static void a(ViewGroup viewGroup, AbstractC1698k abstractC1698k) {
        if (f21005c.contains(viewGroup) || !viewGroup.isLaidOut()) {
            return;
        }
        f21005c.add(viewGroup);
        if (abstractC1698k == null) {
            abstractC1698k = f21003a;
        }
        AbstractC1698k abstractC1698kClone = abstractC1698k.clone();
        d(viewGroup, abstractC1698kClone);
        C1697j.c(viewGroup, null);
        c(viewGroup, abstractC1698kClone);
    }

    static p145j0.a<ViewGroup, ArrayList<AbstractC1698k>> b() {
        p145j0.a<ViewGroup, ArrayList<AbstractC1698k>> aVar;
        WeakReference<p145j0.a<ViewGroup, ArrayList<AbstractC1698k>>> weakReference = f21004b.get();
        if (weakReference != null && (aVar = weakReference.get()) != null) {
            return aVar;
        }
        p145j0.a<ViewGroup, ArrayList<AbstractC1698k>> aVar2 = new p145j0.a<>();
        f21004b.set(new WeakReference<>(aVar2));
        return aVar2;
    }

    private static void c(ViewGroup viewGroup, AbstractC1698k abstractC1698k) {
        if (abstractC1698k == null || viewGroup == null) {
            return;
        }
        a aVar = new a(abstractC1698k, viewGroup);
        viewGroup.addOnAttachStateChangeListener(aVar);
        viewGroup.getViewTreeObserver().addOnPreDrawListener(aVar);
    }

    private static void d(ViewGroup viewGroup, AbstractC1698k abstractC1698k) {
        ArrayList<AbstractC1698k> arrayList = b().get(viewGroup);
        if (arrayList != null && arrayList.size() > 0) {
            Iterator<AbstractC1698k> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().V(viewGroup);
            }
        }
        if (abstractC1698k != null) {
            abstractC1698k.l(viewGroup, true);
        }
        C1697j c1697jB = C1697j.b(viewGroup);
        if (c1697jB != null) {
            c1697jB.a();
        }
    }

    /* JADX INFO: compiled from: TransitionManager.java */
    private static class a implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        AbstractC1698k f21006q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        ViewGroup f21007u;

        /* JADX INFO: renamed from: androidx.transition.r$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: TransitionManager.java */
        class C0260a extends q {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ p145j0.a f21008a;

            C0260a(p145j0.a aVar) {
                this.f21008a = aVar;
            }

            @Override // androidx.transition.AbstractC1698k.f
            public void d(AbstractC1698k abstractC1698k) {
                ((ArrayList) this.f21008a.get(a.this.f21007u)).remove(abstractC1698k);
                abstractC1698k.X(this);
            }
        }

        a(AbstractC1698k abstractC1698k, ViewGroup viewGroup) {
            this.f21006q = abstractC1698k;
            this.f21007u = viewGroup;
        }

        private void a() {
            this.f21007u.getViewTreeObserver().removeOnPreDrawListener(this);
            this.f21007u.removeOnAttachStateChangeListener(this);
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            a();
            if (!r.f21005c.remove(this.f21007u)) {
                return true;
            }
            p145j0.a<ViewGroup, ArrayList<AbstractC1698k>> aVarB = r.b();
            ArrayList<AbstractC1698k> arrayList = aVarB.get(this.f21007u);
            ArrayList arrayList2 = null;
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                aVarB.put(this.f21007u, arrayList);
            } else if (arrayList.size() > 0) {
                arrayList2 = new ArrayList(arrayList);
            }
            arrayList.add(this.f21006q);
            this.f21006q.a(new C0260a(aVarB));
            this.f21006q.l(this.f21007u, false);
            if (arrayList2 != null) {
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    ((AbstractC1698k) it.next()).Z(this.f21007u);
                }
            }
            this.f21006q.W(this.f21007u);
            return true;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            a();
            r.f21005c.remove(this.f21007u);
            ArrayList<AbstractC1698k> arrayList = r.b().get(this.f21007u);
            if (arrayList != null && arrayList.size() > 0) {
                Iterator<AbstractC1698k> it = arrayList.iterator();
                while (it.hasNext()) {
                    it.next().Z(this.f21007u);
                }
            }
            this.f21006q.m(true);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }
    }
}
