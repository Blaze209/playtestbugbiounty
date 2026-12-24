package androidx.transition;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: androidx.transition.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FragmentTransitionSupport.java */
/* JADX INFO: loaded from: classes.dex */
public class C1692e extends androidx.fragment.app.A {

    /* JADX INFO: renamed from: androidx.transition.e$a */
    /* JADX INFO: compiled from: FragmentTransitionSupport.java */
    class a extends AbstractC1698k.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Rect f20928a;

        a(Rect rect) {
            this.f20928a = rect;
        }
    }

    /* JADX INFO: renamed from: androidx.transition.e$c */
    /* JADX INFO: compiled from: FragmentTransitionSupport.java */
    class c extends q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f20933a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ArrayList f20934b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Object f20935c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ ArrayList f20936d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Object f20937e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ ArrayList f20938f;

        c(Object obj, ArrayList arrayList, Object obj2, ArrayList arrayList2, Object obj3, ArrayList arrayList3) {
            this.f20933a = obj;
            this.f20934b = arrayList;
            this.f20935c = obj2;
            this.f20936d = arrayList2;
            this.f20937e = obj3;
            this.f20938f = arrayList3;
        }

        @Override // androidx.transition.q, androidx.transition.AbstractC1698k.f
        public void a(AbstractC1698k abstractC1698k) {
            Object obj = this.f20933a;
            if (obj != null) {
                C1692e.this.y(obj, this.f20934b, null);
            }
            Object obj2 = this.f20935c;
            if (obj2 != null) {
                C1692e.this.y(obj2, this.f20936d, null);
            }
            Object obj3 = this.f20937e;
            if (obj3 != null) {
                C1692e.this.y(obj3, this.f20938f, null);
            }
        }

        @Override // androidx.transition.AbstractC1698k.f
        public void d(AbstractC1698k abstractC1698k) {
            abstractC1698k.X(this);
        }
    }

    /* JADX INFO: renamed from: androidx.transition.e$e, reason: collision with other inner class name */
    /* JADX INFO: compiled from: FragmentTransitionSupport.java */
    class C0259e extends AbstractC1698k.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Rect f20942a;

        C0259e(Rect rect) {
            this.f20942a = rect;
        }
    }

    private static boolean w(AbstractC1698k abstractC1698k) {
        return (androidx.fragment.app.A.i(abstractC1698k.F()) && androidx.fragment.app.A.i(abstractC1698k.G()) && androidx.fragment.app.A.i(abstractC1698k.H())) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void x(Runnable runnable, AbstractC1698k abstractC1698k, Runnable runnable2) {
        if (runnable != null) {
            runnable.run();
        } else {
            abstractC1698k.cancel();
            runnable2.run();
        }
    }

    @Override // androidx.fragment.app.A
    public void a(Object obj, View view) {
        if (obj != null) {
            ((AbstractC1698k) obj).d(view);
        }
    }

    @Override // androidx.fragment.app.A
    public void b(Object obj, ArrayList<View> arrayList) {
        AbstractC1698k abstractC1698k = (AbstractC1698k) obj;
        if (abstractC1698k == null) {
            return;
        }
        int i10 = 0;
        if (abstractC1698k instanceof t) {
            t tVar = (t) abstractC1698k;
            int iP0 = tVar.p0();
            while (i10 < iP0) {
                b(tVar.o0(i10), arrayList);
                i10++;
            }
            return;
        }
        if (w(abstractC1698k) || !androidx.fragment.app.A.i(abstractC1698k.I())) {
            return;
        }
        int size = arrayList.size();
        while (i10 < size) {
            abstractC1698k.d(arrayList.get(i10));
            i10++;
        }
    }

    @Override // androidx.fragment.app.A
    public void c(ViewGroup viewGroup, Object obj) {
        r.a(viewGroup, (AbstractC1698k) obj);
    }

    @Override // androidx.fragment.app.A
    public boolean e(Object obj) {
        return obj instanceof AbstractC1698k;
    }

    @Override // androidx.fragment.app.A
    public Object f(Object obj) {
        if (obj != null) {
            return ((AbstractC1698k) obj).clone();
        }
        return null;
    }

    @Override // androidx.fragment.app.A
    public Object j(Object obj, Object obj2, Object obj3) {
        AbstractC1698k abstractC1698kU0 = (AbstractC1698k) obj;
        AbstractC1698k abstractC1698k = (AbstractC1698k) obj2;
        AbstractC1698k abstractC1698k2 = (AbstractC1698k) obj3;
        if (abstractC1698kU0 != null && abstractC1698k != null) {
            abstractC1698kU0 = new t().m0(abstractC1698kU0).m0(abstractC1698k).u0(1);
        } else if (abstractC1698kU0 == null) {
            abstractC1698kU0 = abstractC1698k != null ? abstractC1698k : null;
        }
        if (abstractC1698k2 == null) {
            return abstractC1698kU0;
        }
        t tVar = new t();
        if (abstractC1698kU0 != null) {
            tVar.m0(abstractC1698kU0);
        }
        tVar.m0(abstractC1698k2);
        return tVar;
    }

    @Override // androidx.fragment.app.A
    public Object k(Object obj, Object obj2, Object obj3) {
        t tVar = new t();
        if (obj != null) {
            tVar.m0((AbstractC1698k) obj);
        }
        if (obj2 != null) {
            tVar.m0((AbstractC1698k) obj2);
        }
        if (obj3 != null) {
            tVar.m0((AbstractC1698k) obj3);
        }
        return tVar;
    }

    @Override // androidx.fragment.app.A
    public void m(Object obj, View view, ArrayList<View> arrayList) {
        ((AbstractC1698k) obj).a(new b(view, arrayList));
    }

    @Override // androidx.fragment.app.A
    public void n(Object obj, Object obj2, ArrayList<View> arrayList, Object obj3, ArrayList<View> arrayList2, Object obj4, ArrayList<View> arrayList3) {
        ((AbstractC1698k) obj).a(new c(obj2, arrayList, obj3, arrayList2, obj4, arrayList3));
    }

    @Override // androidx.fragment.app.A
    public void o(Object obj, Rect rect) {
        if (obj != null) {
            ((AbstractC1698k) obj).d0(new C0259e(rect));
        }
    }

    @Override // androidx.fragment.app.A
    public void p(Object obj, View view) {
        if (view != null) {
            Rect rect = new Rect();
            h(view, rect);
            ((AbstractC1698k) obj).d0(new a(rect));
        }
    }

    @Override // androidx.fragment.app.A
    public void q(androidx.fragment.app.i iVar, Object obj, androidx.core.os.d dVar, Runnable runnable) {
        z(iVar, obj, dVar, null, runnable);
    }

    @Override // androidx.fragment.app.A
    public void s(Object obj, View view, ArrayList<View> arrayList) {
        t tVar = (t) obj;
        List<View> listI = tVar.I();
        listI.clear();
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            androidx.fragment.app.A.d(listI, arrayList.get(i10));
        }
        listI.add(view);
        arrayList.add(view);
        b(tVar, arrayList);
    }

    @Override // androidx.fragment.app.A
    public void t(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2) {
        t tVar = (t) obj;
        if (tVar != null) {
            tVar.I().clear();
            tVar.I().addAll(arrayList2);
            y(tVar, arrayList, arrayList2);
        }
    }

    @Override // androidx.fragment.app.A
    public Object u(Object obj) {
        if (obj == null) {
            return null;
        }
        t tVar = new t();
        tVar.m0((AbstractC1698k) obj);
        return tVar;
    }

    public void y(Object obj, @SuppressLint({"UnknownNullness"}) ArrayList<View> arrayList, @SuppressLint({"UnknownNullness"}) ArrayList<View> arrayList2) {
        AbstractC1698k abstractC1698k = (AbstractC1698k) obj;
        int i10 = 0;
        if (abstractC1698k instanceof t) {
            t tVar = (t) abstractC1698k;
            int iP0 = tVar.p0();
            while (i10 < iP0) {
                y(tVar.o0(i10), arrayList, arrayList2);
                i10++;
            }
            return;
        }
        if (w(abstractC1698k)) {
            return;
        }
        List<View> listI = abstractC1698k.I();
        if (listI.size() == arrayList.size() && listI.containsAll(arrayList)) {
            int size = arrayList2 == null ? 0 : arrayList2.size();
            while (i10 < size) {
                abstractC1698k.d(arrayList2.get(i10));
                i10++;
            }
            for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                abstractC1698k.Y(arrayList.get(size2));
            }
        }
    }

    public void z(androidx.fragment.app.i iVar, Object obj, androidx.core.os.d dVar, final Runnable runnable, final Runnable runnable2) {
        final AbstractC1698k abstractC1698k = (AbstractC1698k) obj;
        dVar.c(new androidx.core.os.d.a() { // from class: androidx.transition.d
            @Override // androidx.core.os.d.a
            public final void onCancel() {
                C1692e.x(runnable, abstractC1698k, runnable2);
            }
        });
        abstractC1698k.a(new d(runnable2));
    }

    /* JADX INFO: renamed from: androidx.transition.e$b */
    /* JADX INFO: compiled from: FragmentTransitionSupport.java */
    class b implements AbstractC1698k.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f20930a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ArrayList f20931b;

        b(View view, ArrayList arrayList) {
            this.f20930a = view;
            this.f20931b = arrayList;
        }

        @Override // androidx.transition.AbstractC1698k.f
        public void a(AbstractC1698k abstractC1698k) {
            abstractC1698k.X(this);
            abstractC1698k.a(this);
        }

        @Override // androidx.transition.AbstractC1698k.f
        public void d(AbstractC1698k abstractC1698k) {
            abstractC1698k.X(this);
            this.f20930a.setVisibility(8);
            int size = this.f20931b.size();
            for (int i10 = 0; i10 < size; i10++) {
                ((View) this.f20931b.get(i10)).setVisibility(0);
            }
        }

        @Override // androidx.transition.AbstractC1698k.f
        public void b(AbstractC1698k abstractC1698k) {
        }

        @Override // androidx.transition.AbstractC1698k.f
        public void e(AbstractC1698k abstractC1698k) {
        }

        @Override // androidx.transition.AbstractC1698k.f
        public void g(AbstractC1698k abstractC1698k) {
        }
    }

    /* JADX INFO: renamed from: androidx.transition.e$d */
    /* JADX INFO: compiled from: FragmentTransitionSupport.java */
    class d implements AbstractC1698k.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Runnable f20940a;

        d(Runnable runnable) {
            this.f20940a = runnable;
        }

        @Override // androidx.transition.AbstractC1698k.f
        public void d(AbstractC1698k abstractC1698k) {
            this.f20940a.run();
        }

        @Override // androidx.transition.AbstractC1698k.f
        public void a(AbstractC1698k abstractC1698k) {
        }

        @Override // androidx.transition.AbstractC1698k.f
        public void b(AbstractC1698k abstractC1698k) {
        }

        @Override // androidx.transition.AbstractC1698k.f
        public void e(AbstractC1698k abstractC1698k) {
        }

        @Override // androidx.transition.AbstractC1698k.f
        public void g(AbstractC1698k abstractC1698k) {
        }
    }
}
