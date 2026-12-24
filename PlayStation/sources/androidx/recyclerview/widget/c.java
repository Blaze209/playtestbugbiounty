package androidx.recyclerview.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.core.view.C1382f0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: DefaultItemAnimator.java */
/* JADX INFO: loaded from: classes.dex */
public class c extends m {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static TimeInterpolator f20593s;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private ArrayList<RecyclerView.F> f20594h = new ArrayList<>();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ArrayList<RecyclerView.F> f20595i = new ArrayList<>();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private ArrayList<j> f20596j = new ArrayList<>();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ArrayList<i> f20597k = new ArrayList<>();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    ArrayList<ArrayList<RecyclerView.F>> f20598l = new ArrayList<>();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    ArrayList<ArrayList<j>> f20599m = new ArrayList<>();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    ArrayList<ArrayList<i>> f20600n = new ArrayList<>();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    ArrayList<RecyclerView.F> f20601o = new ArrayList<>();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    ArrayList<RecyclerView.F> f20602p = new ArrayList<>();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    ArrayList<RecyclerView.F> f20603q = new ArrayList<>();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    ArrayList<RecyclerView.F> f20604r = new ArrayList<>();

    /* JADX INFO: compiled from: DefaultItemAnimator.java */
    class a implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ ArrayList f20605q;

        a(ArrayList arrayList) {
            this.f20605q = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            for (j jVar : this.f20605q) {
                c.this.S(jVar.f20639a, jVar.f20640b, jVar.f20641c, jVar.f20642d, jVar.f20643e);
            }
            this.f20605q.clear();
            c.this.f20599m.remove(this.f20605q);
        }
    }

    /* JADX INFO: compiled from: DefaultItemAnimator.java */
    class b implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ ArrayList f20607q;

        b(ArrayList arrayList) {
            this.f20607q = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            Iterator it = this.f20607q.iterator();
            while (it.hasNext()) {
                c.this.R((i) it.next());
            }
            this.f20607q.clear();
            c.this.f20600n.remove(this.f20607q);
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DefaultItemAnimator.java */
    class RunnableC0253c implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ ArrayList f20609q;

        RunnableC0253c(ArrayList arrayList) {
            this.f20609q = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            Iterator it = this.f20609q.iterator();
            while (it.hasNext()) {
                c.this.Q((RecyclerView.F) it.next());
            }
            this.f20609q.clear();
            c.this.f20598l.remove(this.f20609q);
        }
    }

    /* JADX INFO: compiled from: DefaultItemAnimator.java */
    class d extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ RecyclerView.F f20611a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ViewPropertyAnimator f20612b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ View f20613c;

        d(RecyclerView.F f10, ViewPropertyAnimator viewPropertyAnimator, View view) {
            this.f20611a = f10;
            this.f20612b = viewPropertyAnimator;
            this.f20613c = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f20612b.setListener(null);
            this.f20613c.setAlpha(1.0f);
            c.this.G(this.f20611a);
            c.this.f20603q.remove(this.f20611a);
            c.this.V();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            c.this.H(this.f20611a);
        }
    }

    /* JADX INFO: compiled from: DefaultItemAnimator.java */
    class e extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ RecyclerView.F f20615a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f20616b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ ViewPropertyAnimator f20617c;

        e(RecyclerView.F f10, View view, ViewPropertyAnimator viewPropertyAnimator) {
            this.f20615a = f10;
            this.f20616b = view;
            this.f20617c = viewPropertyAnimator;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f20616b.setAlpha(1.0f);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f20617c.setListener(null);
            c.this.A(this.f20615a);
            c.this.f20601o.remove(this.f20615a);
            c.this.V();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            c.this.B(this.f20615a);
        }
    }

    /* JADX INFO: compiled from: DefaultItemAnimator.java */
    class f extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ RecyclerView.F f20619a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f20620b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ View f20621c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f20622d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ ViewPropertyAnimator f20623e;

        f(RecyclerView.F f10, int i10, View view, int i11, ViewPropertyAnimator viewPropertyAnimator) {
            this.f20619a = f10;
            this.f20620b = i10;
            this.f20621c = view;
            this.f20622d = i11;
            this.f20623e = viewPropertyAnimator;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            if (this.f20620b != 0) {
                this.f20621c.setTranslationX(0.0f);
            }
            if (this.f20622d != 0) {
                this.f20621c.setTranslationY(0.0f);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f20623e.setListener(null);
            c.this.E(this.f20619a);
            c.this.f20602p.remove(this.f20619a);
            c.this.V();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            c.this.F(this.f20619a);
        }
    }

    /* JADX INFO: compiled from: DefaultItemAnimator.java */
    class g extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ i f20625a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ViewPropertyAnimator f20626b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ View f20627c;

        g(i iVar, ViewPropertyAnimator viewPropertyAnimator, View view) {
            this.f20625a = iVar;
            this.f20626b = viewPropertyAnimator;
            this.f20627c = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f20626b.setListener(null);
            this.f20627c.setAlpha(1.0f);
            this.f20627c.setTranslationX(0.0f);
            this.f20627c.setTranslationY(0.0f);
            c.this.C(this.f20625a.f20633a, true);
            c.this.f20604r.remove(this.f20625a.f20633a);
            c.this.V();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            c.this.D(this.f20625a.f20633a, true);
        }
    }

    /* JADX INFO: compiled from: DefaultItemAnimator.java */
    class h extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ i f20629a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ViewPropertyAnimator f20630b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ View f20631c;

        h(i iVar, ViewPropertyAnimator viewPropertyAnimator, View view) {
            this.f20629a = iVar;
            this.f20630b = viewPropertyAnimator;
            this.f20631c = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f20630b.setListener(null);
            this.f20631c.setAlpha(1.0f);
            this.f20631c.setTranslationX(0.0f);
            this.f20631c.setTranslationY(0.0f);
            c.this.C(this.f20629a.f20634b, false);
            c.this.f20604r.remove(this.f20629a.f20634b);
            c.this.V();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            c.this.D(this.f20629a.f20634b, false);
        }
    }

    /* JADX INFO: compiled from: DefaultItemAnimator.java */
    private static class j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public RecyclerView.F f20639a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f20640b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f20641c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f20642d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f20643e;

        j(RecyclerView.F f10, int i10, int i11, int i12, int i13) {
            this.f20639a = f10;
            this.f20640b = i10;
            this.f20641c = i11;
            this.f20642d = i12;
            this.f20643e = i13;
        }
    }

    private void T(RecyclerView.F f10) {
        View view = f10.f20432a;
        ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        this.f20603q.add(f10);
        viewPropertyAnimatorAnimate.setDuration(o()).alpha(0.0f).setListener(new d(f10, viewPropertyAnimatorAnimate, view)).start();
    }

    private void W(List<i> list, RecyclerView.F f10) {
        for (int size = list.size() - 1; size >= 0; size--) {
            i iVar = list.get(size);
            if (Y(iVar, f10) && iVar.f20633a == null && iVar.f20634b == null) {
                list.remove(iVar);
            }
        }
    }

    private void X(i iVar) {
        RecyclerView.F f10 = iVar.f20633a;
        if (f10 != null) {
            Y(iVar, f10);
        }
        RecyclerView.F f11 = iVar.f20634b;
        if (f11 != null) {
            Y(iVar, f11);
        }
    }

    private boolean Y(i iVar, RecyclerView.F f10) {
        boolean z10 = false;
        if (iVar.f20634b == f10) {
            iVar.f20634b = null;
        } else {
            if (iVar.f20633a != f10) {
                return false;
            }
            iVar.f20633a = null;
            z10 = true;
        }
        f10.f20432a.setAlpha(1.0f);
        f10.f20432a.setTranslationX(0.0f);
        f10.f20432a.setTranslationY(0.0f);
        C(f10, z10);
        return true;
    }

    private void Z(RecyclerView.F f10) {
        if (f20593s == null) {
            f20593s = new ValueAnimator().getInterpolator();
        }
        f10.f20432a.animate().setInterpolator(f20593s);
        j(f10);
    }

    void Q(RecyclerView.F f10) {
        View view = f10.f20432a;
        ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        this.f20601o.add(f10);
        viewPropertyAnimatorAnimate.alpha(1.0f).setDuration(l()).setListener(new e(f10, view, viewPropertyAnimatorAnimate)).start();
    }

    void R(i iVar) {
        RecyclerView.F f10 = iVar.f20633a;
        View view = f10 == null ? null : f10.f20432a;
        RecyclerView.F f11 = iVar.f20634b;
        View view2 = f11 != null ? f11.f20432a : null;
        if (view != null) {
            ViewPropertyAnimator duration = view.animate().setDuration(m());
            this.f20604r.add(iVar.f20633a);
            duration.translationX(iVar.f20637e - iVar.f20635c);
            duration.translationY(iVar.f20638f - iVar.f20636d);
            duration.alpha(0.0f).setListener(new g(iVar, duration, view)).start();
        }
        if (view2 != null) {
            ViewPropertyAnimator viewPropertyAnimatorAnimate = view2.animate();
            this.f20604r.add(iVar.f20634b);
            viewPropertyAnimatorAnimate.translationX(0.0f).translationY(0.0f).setDuration(m()).alpha(1.0f).setListener(new h(iVar, viewPropertyAnimatorAnimate, view2)).start();
        }
    }

    void S(RecyclerView.F f10, int i10, int i11, int i12, int i13) {
        View view = f10.f20432a;
        int i14 = i12 - i10;
        int i15 = i13 - i11;
        if (i14 != 0) {
            view.animate().translationX(0.0f);
        }
        if (i15 != 0) {
            view.animate().translationY(0.0f);
        }
        ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        this.f20602p.add(f10);
        viewPropertyAnimatorAnimate.setDuration(n()).setListener(new f(f10, i14, view, i15, viewPropertyAnimatorAnimate)).start();
    }

    void U(List<RecyclerView.F> list) {
        for (int size = list.size() - 1; size >= 0; size--) {
            list.get(size).f20432a.animate().cancel();
        }
    }

    void V() {
        if (p()) {
            return;
        }
        i();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public boolean g(RecyclerView.F f10, List<Object> list) {
        return !list.isEmpty() || super.g(f10, list);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    @SuppressLint({"UnknownNullness"})
    public void j(RecyclerView.F f10) {
        View view = f10.f20432a;
        view.animate().cancel();
        int size = this.f20596j.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            if (this.f20596j.get(size).f20639a == f10) {
                view.setTranslationY(0.0f);
                view.setTranslationX(0.0f);
                E(f10);
                this.f20596j.remove(size);
            }
        }
        W(this.f20597k, f10);
        if (this.f20594h.remove(f10)) {
            view.setAlpha(1.0f);
            G(f10);
        }
        if (this.f20595i.remove(f10)) {
            view.setAlpha(1.0f);
            A(f10);
        }
        for (int size2 = this.f20600n.size() - 1; size2 >= 0; size2--) {
            ArrayList<i> arrayList = this.f20600n.get(size2);
            W(arrayList, f10);
            if (arrayList.isEmpty()) {
                this.f20600n.remove(size2);
            }
        }
        for (int size3 = this.f20599m.size() - 1; size3 >= 0; size3--) {
            ArrayList<j> arrayList2 = this.f20599m.get(size3);
            for (int size4 = arrayList2.size() - 1; size4 >= 0; size4--) {
                if (arrayList2.get(size4).f20639a == f10) {
                    view.setTranslationY(0.0f);
                    view.setTranslationX(0.0f);
                    E(f10);
                    arrayList2.remove(size4);
                    if (!arrayList2.isEmpty()) {
                        break;
                    }
                    this.f20599m.remove(size3);
                    break;
                }
            }
        }
        for (int size5 = this.f20598l.size() - 1; size5 >= 0; size5--) {
            ArrayList<RecyclerView.F> arrayList3 = this.f20598l.get(size5);
            if (arrayList3.remove(f10)) {
                view.setAlpha(1.0f);
                A(f10);
                if (arrayList3.isEmpty()) {
                    this.f20598l.remove(size5);
                }
            }
        }
        this.f20603q.remove(f10);
        this.f20601o.remove(f10);
        this.f20604r.remove(f10);
        this.f20602p.remove(f10);
        V();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void k() {
        int size = this.f20596j.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            j jVar = this.f20596j.get(size);
            View view = jVar.f20639a.f20432a;
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
            E(jVar.f20639a);
            this.f20596j.remove(size);
        }
        for (int size2 = this.f20594h.size() - 1; size2 >= 0; size2--) {
            G(this.f20594h.get(size2));
            this.f20594h.remove(size2);
        }
        int size3 = this.f20595i.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                break;
            }
            RecyclerView.F f10 = this.f20595i.get(size3);
            f10.f20432a.setAlpha(1.0f);
            A(f10);
            this.f20595i.remove(size3);
        }
        for (int size4 = this.f20597k.size() - 1; size4 >= 0; size4--) {
            X(this.f20597k.get(size4));
        }
        this.f20597k.clear();
        if (p()) {
            for (int size5 = this.f20599m.size() - 1; size5 >= 0; size5--) {
                ArrayList<j> arrayList = this.f20599m.get(size5);
                for (int size6 = arrayList.size() - 1; size6 >= 0; size6--) {
                    j jVar2 = arrayList.get(size6);
                    View view2 = jVar2.f20639a.f20432a;
                    view2.setTranslationY(0.0f);
                    view2.setTranslationX(0.0f);
                    E(jVar2.f20639a);
                    arrayList.remove(size6);
                    if (arrayList.isEmpty()) {
                        this.f20599m.remove(arrayList);
                    }
                }
            }
            for (int size7 = this.f20598l.size() - 1; size7 >= 0; size7--) {
                ArrayList<RecyclerView.F> arrayList2 = this.f20598l.get(size7);
                for (int size8 = arrayList2.size() - 1; size8 >= 0; size8--) {
                    RecyclerView.F f11 = arrayList2.get(size8);
                    f11.f20432a.setAlpha(1.0f);
                    A(f11);
                    arrayList2.remove(size8);
                    if (arrayList2.isEmpty()) {
                        this.f20598l.remove(arrayList2);
                    }
                }
            }
            for (int size9 = this.f20600n.size() - 1; size9 >= 0; size9--) {
                ArrayList<i> arrayList3 = this.f20600n.get(size9);
                for (int size10 = arrayList3.size() - 1; size10 >= 0; size10--) {
                    X(arrayList3.get(size10));
                    if (arrayList3.isEmpty()) {
                        this.f20600n.remove(arrayList3);
                    }
                }
            }
            U(this.f20603q);
            U(this.f20602p);
            U(this.f20601o);
            U(this.f20604r);
            i();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public boolean p() {
        return (this.f20595i.isEmpty() && this.f20597k.isEmpty() && this.f20596j.isEmpty() && this.f20594h.isEmpty() && this.f20602p.isEmpty() && this.f20603q.isEmpty() && this.f20601o.isEmpty() && this.f20604r.isEmpty() && this.f20599m.isEmpty() && this.f20598l.isEmpty() && this.f20600n.isEmpty()) ? false : true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void u() {
        boolean zIsEmpty = this.f20594h.isEmpty();
        boolean zIsEmpty2 = this.f20596j.isEmpty();
        boolean zIsEmpty3 = this.f20597k.isEmpty();
        boolean zIsEmpty4 = this.f20595i.isEmpty();
        if (zIsEmpty && zIsEmpty2 && zIsEmpty4 && zIsEmpty3) {
            return;
        }
        Iterator<RecyclerView.F> it = this.f20594h.iterator();
        while (it.hasNext()) {
            T(it.next());
        }
        this.f20594h.clear();
        if (!zIsEmpty2) {
            ArrayList<j> arrayList = new ArrayList<>();
            arrayList.addAll(this.f20596j);
            this.f20599m.add(arrayList);
            this.f20596j.clear();
            a aVar = new a(arrayList);
            if (zIsEmpty) {
                aVar.run();
            } else {
                C1382f0.g0(arrayList.get(0).f20639a.f20432a, aVar, o());
            }
        }
        if (!zIsEmpty3) {
            ArrayList<i> arrayList2 = new ArrayList<>();
            arrayList2.addAll(this.f20597k);
            this.f20600n.add(arrayList2);
            this.f20597k.clear();
            b bVar = new b(arrayList2);
            if (zIsEmpty) {
                bVar.run();
            } else {
                C1382f0.g0(arrayList2.get(0).f20633a.f20432a, bVar, o());
            }
        }
        if (zIsEmpty4) {
            return;
        }
        ArrayList<RecyclerView.F> arrayList3 = new ArrayList<>();
        arrayList3.addAll(this.f20595i);
        this.f20598l.add(arrayList3);
        this.f20595i.clear();
        RunnableC0253c runnableC0253c = new RunnableC0253c(arrayList3);
        if (zIsEmpty && zIsEmpty2 && zIsEmpty3) {
            runnableC0253c.run();
        } else {
            C1382f0.g0(arrayList3.get(0).f20432a, runnableC0253c, (!zIsEmpty ? o() : 0L) + Math.max(!zIsEmpty2 ? n() : 0L, zIsEmpty3 ? 0L : m()));
        }
    }

    @Override // androidx.recyclerview.widget.m
    @SuppressLint({"UnknownNullness"})
    public boolean w(RecyclerView.F f10) {
        Z(f10);
        f10.f20432a.setAlpha(0.0f);
        this.f20595i.add(f10);
        return true;
    }

    @Override // androidx.recyclerview.widget.m
    @SuppressLint({"UnknownNullness"})
    public boolean x(RecyclerView.F f10, RecyclerView.F f11, int i10, int i11, int i12, int i13) {
        if (f10 == f11) {
            return y(f10, i10, i11, i12, i13);
        }
        float translationX = f10.f20432a.getTranslationX();
        float translationY = f10.f20432a.getTranslationY();
        float alpha = f10.f20432a.getAlpha();
        Z(f10);
        int i14 = (int) ((i12 - i10) - translationX);
        int i15 = (int) ((i13 - i11) - translationY);
        f10.f20432a.setTranslationX(translationX);
        f10.f20432a.setTranslationY(translationY);
        f10.f20432a.setAlpha(alpha);
        if (f11 != null) {
            Z(f11);
            f11.f20432a.setTranslationX(-i14);
            f11.f20432a.setTranslationY(-i15);
            f11.f20432a.setAlpha(0.0f);
        }
        this.f20597k.add(new i(f10, f11, i10, i11, i12, i13));
        return true;
    }

    @Override // androidx.recyclerview.widget.m
    @SuppressLint({"UnknownNullness"})
    public boolean y(RecyclerView.F f10, int i10, int i11, int i12, int i13) {
        View view = f10.f20432a;
        int translationX = i10 + ((int) view.getTranslationX());
        int translationY = i11 + ((int) f10.f20432a.getTranslationY());
        Z(f10);
        int i14 = i12 - translationX;
        int i15 = i13 - translationY;
        if (i14 == 0 && i15 == 0) {
            E(f10);
            return false;
        }
        if (i14 != 0) {
            view.setTranslationX(-i14);
        }
        if (i15 != 0) {
            view.setTranslationY(-i15);
        }
        this.f20596j.add(new j(f10, translationX, translationY, i12, i13));
        return true;
    }

    @Override // androidx.recyclerview.widget.m
    @SuppressLint({"UnknownNullness"})
    public boolean z(RecyclerView.F f10) {
        Z(f10);
        this.f20594h.add(f10);
        return true;
    }

    /* JADX INFO: compiled from: DefaultItemAnimator.java */
    private static class i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public RecyclerView.F f20633a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public RecyclerView.F f20634b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f20635c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f20636d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f20637e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f20638f;

        private i(RecyclerView.F f10, RecyclerView.F f11) {
            this.f20633a = f10;
            this.f20634b = f11;
        }

        @SuppressLint({"UnknownNullness"})
        public String toString() {
            return "ChangeInfo{oldHolder=" + this.f20633a + ", newHolder=" + this.f20634b + ", fromX=" + this.f20635c + ", fromY=" + this.f20636d + ", toX=" + this.f20637e + ", toY=" + this.f20638f + '}';
        }

        i(RecyclerView.F f10, RecyclerView.F f11, int i10, int i11, int i12, int i13) {
            this(f10, f11);
            this.f20635c = i10;
            this.f20636d = i11;
            this.f20637e = i12;
            this.f20638f = i13;
        }
    }
}
