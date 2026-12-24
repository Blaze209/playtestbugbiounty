package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.graphics.Path;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowId;
import android.widget.ListView;
import androidx.core.view.C1382f0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: androidx.transition.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Transition.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1698k implements Cloneable {

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private static final Animator[] f20951b0 = new Animator[0];

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private static final int[] f20952c0 = {2, 1, 3, 4};

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private static final AbstractC1694g f20953d0 = new a();

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private static ThreadLocal<p145j0.a<Animator, d>> f20954e0 = new ThreadLocal<>();

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private ArrayList<v> f20967M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private ArrayList<v> f20968N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private f[] f20969O;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    private e f20979Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    private p145j0.a<String, String> f20980Z;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private String f20982q = getClass().getName();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private long f20983u = -1;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    long f20984v = -1;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private TimeInterpolator f20985w = null;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    ArrayList<Integer> f20986x = new ArrayList<>();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    ArrayList<View> f20987y = new ArrayList<>();

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private ArrayList<String> f20988z = null;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private ArrayList<Class<?>> f20955A = null;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private ArrayList<Integer> f20956B = null;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private ArrayList<View> f20957C = null;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private ArrayList<Class<?>> f20958D = null;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private ArrayList<String> f20959E = null;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private ArrayList<Integer> f20960F = null;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private ArrayList<View> f20961G = null;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private ArrayList<Class<?>> f20962H = null;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private w f20963I = new w();

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private w f20964J = new w();

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    t f20965K = null;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private int[] f20966L = f20952c0;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    boolean f20970P = false;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    ArrayList<Animator> f20971Q = new ArrayList<>();

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private Animator[] f20972R = f20951b0;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    int f20973S = 0;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private boolean f20974T = false;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    boolean f20975U = false;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private AbstractC1698k f20976V = null;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private ArrayList<f> f20977W = null;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    ArrayList<Animator> f20978X = new ArrayList<>();

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private AbstractC1694g f20981a0 = f20953d0;

    /* JADX INFO: renamed from: androidx.transition.k$a */
    /* JADX INFO: compiled from: Transition.java */
    class a extends AbstractC1694g {
        a() {
        }

        @Override // androidx.transition.AbstractC1694g
        public Path a(float f10, float f11, float f12, float f13) {
            Path path = new Path();
            path.moveTo(f10, f11);
            path.lineTo(f12, f13);
            return path;
        }
    }

    /* JADX INFO: renamed from: androidx.transition.k$b */
    /* JADX INFO: compiled from: Transition.java */
    class b extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ p145j0.a f20989a;

        b(p145j0.a aVar) {
            this.f20989a = aVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f20989a.remove(animator);
            AbstractC1698k.this.f20971Q.remove(animator);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            AbstractC1698k.this.f20971Q.add(animator);
        }
    }

    /* JADX INFO: renamed from: androidx.transition.k$c */
    /* JADX INFO: compiled from: Transition.java */
    class c extends AnimatorListenerAdapter {
        c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            AbstractC1698k.this.r();
            animator.removeListener(this);
        }
    }

    /* JADX INFO: renamed from: androidx.transition.k$d */
    /* JADX INFO: compiled from: Transition.java */
    private static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        View f20992a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        String f20993b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        v f20994c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        WindowId f20995d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        AbstractC1698k f20996e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        Animator f20997f;

        d(View view, String str, AbstractC1698k abstractC1698k, WindowId windowId, v vVar, Animator animator) {
            this.f20992a = view;
            this.f20993b = str;
            this.f20994c = vVar;
            this.f20995d = windowId;
            this.f20996e = abstractC1698k;
            this.f20997f = animator;
        }
    }

    /* JADX INFO: renamed from: androidx.transition.k$e */
    /* JADX INFO: compiled from: Transition.java */
    public static abstract class e {
    }

    /* JADX INFO: renamed from: androidx.transition.k$f */
    /* JADX INFO: compiled from: Transition.java */
    public interface f {
        void a(AbstractC1698k abstractC1698k);

        void b(AbstractC1698k abstractC1698k);

        default void c(AbstractC1698k abstractC1698k, boolean z10) {
            d(abstractC1698k);
        }

        void d(AbstractC1698k abstractC1698k);

        void e(AbstractC1698k abstractC1698k);

        default void f(AbstractC1698k abstractC1698k, boolean z10) {
            a(abstractC1698k);
        }

        void g(AbstractC1698k abstractC1698k);
    }

    /* JADX INFO: renamed from: androidx.transition.k$g */
    /* JADX INFO: compiled from: Transition.java */
    interface g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final g f20998a = new g() { // from class: androidx.transition.l
            @Override // androidx.transition.AbstractC1698k.g
            public final void a(AbstractC1698k.f fVar, AbstractC1698k abstractC1698k, boolean z10) {
                fVar.f(abstractC1698k, z10);
            }
        };

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final g f20999b = new g() { // from class: androidx.transition.m
            @Override // androidx.transition.AbstractC1698k.g
            public final void a(AbstractC1698k.f fVar, AbstractC1698k abstractC1698k, boolean z10) {
                fVar.c(abstractC1698k, z10);
            }
        };

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final g f21000c = new g() { // from class: androidx.transition.n
            @Override // androidx.transition.AbstractC1698k.g
            public final void a(AbstractC1698k.f fVar, AbstractC1698k abstractC1698k, boolean z10) {
                fVar.e(abstractC1698k);
            }
        };

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final g f21001d = new g() { // from class: androidx.transition.o
            @Override // androidx.transition.AbstractC1698k.g
            public final void a(AbstractC1698k.f fVar, AbstractC1698k abstractC1698k, boolean z10) {
                fVar.b(abstractC1698k);
            }
        };

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final g f21002e = new g() { // from class: androidx.transition.p
            @Override // androidx.transition.AbstractC1698k.g
            public final void a(AbstractC1698k.f fVar, AbstractC1698k abstractC1698k, boolean z10) {
                fVar.g(abstractC1698k);
            }
        };

        void a(f fVar, AbstractC1698k abstractC1698k, boolean z10);
    }

    private static p145j0.a<Animator, d> C() {
        p145j0.a<Animator, d> aVar = f20954e0.get();
        if (aVar != null) {
            return aVar;
        }
        p145j0.a<Animator, d> aVar2 = new p145j0.a<>();
        f20954e0.set(aVar2);
        return aVar2;
    }

    private static boolean N(v vVar, v vVar2, String str) {
        Object obj = vVar.f21019a.get(str);
        Object obj2 = vVar2.f21019a.get(str);
        if (obj == null && obj2 == null) {
            return false;
        }
        if (obj == null || obj2 == null) {
            return true;
        }
        return !obj.equals(obj2);
    }

    private void O(p145j0.a<View, v> aVar, p145j0.a<View, v> aVar2, SparseArray<View> sparseArray, SparseArray<View> sparseArray2) {
        View view;
        int size = sparseArray.size();
        for (int i10 = 0; i10 < size; i10++) {
            View viewValueAt = sparseArray.valueAt(i10);
            if (viewValueAt != null && M(viewValueAt) && (view = sparseArray2.get(sparseArray.keyAt(i10))) != null && M(view)) {
                v vVar = aVar.get(viewValueAt);
                v vVar2 = aVar2.get(view);
                if (vVar != null && vVar2 != null) {
                    this.f20967M.add(vVar);
                    this.f20968N.add(vVar2);
                    aVar.remove(viewValueAt);
                    aVar2.remove(view);
                }
            }
        }
    }

    private void P(p145j0.a<View, v> aVar, p145j0.a<View, v> aVar2) {
        v vVarRemove;
        for (int size = aVar.getSize() - 1; size >= 0; size--) {
            View viewG = aVar.g(size);
            if (viewG != null && M(viewG) && (vVarRemove = aVar2.remove(viewG)) != null && M(vVarRemove.f21020b)) {
                this.f20967M.add(aVar.i(size));
                this.f20968N.add(vVarRemove);
            }
        }
    }

    private void Q(p145j0.a<View, v> aVar, p145j0.a<View, v> aVar2, p145j0.h<View> hVar, p145j0.h<View> hVar2) {
        View viewF;
        int iL = hVar.l();
        for (int i10 = 0; i10 < iL; i10++) {
            View viewM = hVar.m(i10);
            if (viewM != null && M(viewM) && (viewF = hVar2.f(hVar.h(i10))) != null && M(viewF)) {
                v vVar = aVar.get(viewM);
                v vVar2 = aVar2.get(viewF);
                if (vVar != null && vVar2 != null) {
                    this.f20967M.add(vVar);
                    this.f20968N.add(vVar2);
                    aVar.remove(viewM);
                    aVar2.remove(viewF);
                }
            }
        }
    }

    private void R(p145j0.a<View, v> aVar, p145j0.a<View, v> aVar2, p145j0.a<String, View> aVar3, p145j0.a<String, View> aVar4) {
        View view;
        int size = aVar3.getSize();
        for (int i10 = 0; i10 < size; i10++) {
            View viewK = aVar3.k(i10);
            if (viewK != null && M(viewK) && (view = aVar4.get(aVar3.g(i10))) != null && M(view)) {
                v vVar = aVar.get(viewK);
                v vVar2 = aVar2.get(view);
                if (vVar != null && vVar2 != null) {
                    this.f20967M.add(vVar);
                    this.f20968N.add(vVar2);
                    aVar.remove(viewK);
                    aVar2.remove(view);
                }
            }
        }
    }

    private void S(w wVar, w wVar2) {
        p145j0.a<View, v> aVar = new p145j0.a<>(wVar.f21022a);
        p145j0.a<View, v> aVar2 = new p145j0.a<>(wVar2.f21022a);
        int i10 = 0;
        while (true) {
            int[] iArr = this.f20966L;
            if (i10 >= iArr.length) {
                e(aVar, aVar2);
                return;
            }
            int i11 = iArr[i10];
            if (i11 == 1) {
                P(aVar, aVar2);
            } else if (i11 == 2) {
                R(aVar, aVar2, wVar.f21025d, wVar2.f21025d);
            } else if (i11 == 3) {
                O(aVar, aVar2, wVar.f21023b, wVar2.f21023b);
            } else if (i11 == 4) {
                Q(aVar, aVar2, wVar.f21024c, wVar2.f21024c);
            }
            i10++;
        }
    }

    private void T(AbstractC1698k abstractC1698k, g gVar, boolean z10) {
        AbstractC1698k abstractC1698k2 = this.f20976V;
        if (abstractC1698k2 != null) {
            abstractC1698k2.T(abstractC1698k, gVar, z10);
        }
        ArrayList<f> arrayList = this.f20977W;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        int size = this.f20977W.size();
        f[] fVarArr = this.f20969O;
        if (fVarArr == null) {
            fVarArr = new f[size];
        }
        this.f20969O = null;
        f[] fVarArr2 = (f[]) this.f20977W.toArray(fVarArr);
        for (int i10 = 0; i10 < size; i10++) {
            gVar.a(fVarArr2[i10], abstractC1698k, z10);
            fVarArr2[i10] = null;
        }
        this.f20969O = fVarArr2;
    }

    private void a0(Animator animator, p145j0.a<Animator, d> aVar) {
        if (animator != null) {
            animator.addListener(new b(aVar));
            g(animator);
        }
    }

    private void e(p145j0.a<View, v> aVar, p145j0.a<View, v> aVar2) {
        for (int i10 = 0; i10 < aVar.getSize(); i10++) {
            v vVarK = aVar.k(i10);
            if (M(vVarK.f21020b)) {
                this.f20967M.add(vVarK);
                this.f20968N.add(null);
            }
        }
        for (int i11 = 0; i11 < aVar2.getSize(); i11++) {
            v vVarK2 = aVar2.k(i11);
            if (M(vVarK2.f21020b)) {
                this.f20968N.add(vVarK2);
                this.f20967M.add(null);
            }
        }
    }

    private static void f(w wVar, View view, v vVar) {
        wVar.f21022a.put(view, vVar);
        int id2 = view.getId();
        if (id2 >= 0) {
            if (wVar.f21023b.indexOfKey(id2) >= 0) {
                wVar.f21023b.put(id2, null);
            } else {
                wVar.f21023b.put(id2, view);
            }
        }
        String strI = C1382f0.I(view);
        if (strI != null) {
            if (wVar.f21025d.containsKey(strI)) {
                wVar.f21025d.put(strI, null);
            } else {
                wVar.f21025d.put(strI, view);
            }
        }
        if (view.getParent() instanceof ListView) {
            ListView listView = (ListView) view.getParent();
            if (listView.getAdapter().hasStableIds()) {
                long itemIdAtPosition = listView.getItemIdAtPosition(listView.getPositionForView(view));
                if (wVar.f21024c.g(itemIdAtPosition) < 0) {
                    view.setHasTransientState(true);
                    wVar.f21024c.i(itemIdAtPosition, view);
                    return;
                }
                View viewF = wVar.f21024c.f(itemIdAtPosition);
                if (viewF != null) {
                    viewF.setHasTransientState(false);
                    wVar.f21024c.i(itemIdAtPosition, null);
                }
            }
        }
    }

    private void i(View view, boolean z10) {
        if (view == null) {
            return;
        }
        int id2 = view.getId();
        ArrayList<Integer> arrayList = this.f20956B;
        if (arrayList == null || !arrayList.contains(Integer.valueOf(id2))) {
            ArrayList<View> arrayList2 = this.f20957C;
            if (arrayList2 == null || !arrayList2.contains(view)) {
                ArrayList<Class<?>> arrayList3 = this.f20958D;
                if (arrayList3 != null) {
                    int size = arrayList3.size();
                    for (int i10 = 0; i10 < size; i10++) {
                        if (this.f20958D.get(i10).isInstance(view)) {
                            return;
                        }
                    }
                }
                if (view.getParent() instanceof ViewGroup) {
                    v vVar = new v(view);
                    if (z10) {
                        k(vVar);
                    } else {
                        h(vVar);
                    }
                    vVar.f21021c.add(this);
                    j(vVar);
                    if (z10) {
                        f(this.f20963I, view, vVar);
                    } else {
                        f(this.f20964J, view, vVar);
                    }
                }
                if (view instanceof ViewGroup) {
                    ArrayList<Integer> arrayList4 = this.f20960F;
                    if (arrayList4 == null || !arrayList4.contains(Integer.valueOf(id2))) {
                        ArrayList<View> arrayList5 = this.f20961G;
                        if (arrayList5 == null || !arrayList5.contains(view)) {
                            ArrayList<Class<?>> arrayList6 = this.f20962H;
                            if (arrayList6 != null) {
                                int size2 = arrayList6.size();
                                for (int i11 = 0; i11 < size2; i11++) {
                                    if (this.f20962H.get(i11).isInstance(view)) {
                                        return;
                                    }
                                }
                            }
                            ViewGroup viewGroup = (ViewGroup) view;
                            for (int i12 = 0; i12 < viewGroup.getChildCount(); i12++) {
                                i(viewGroup.getChildAt(i12), z10);
                            }
                        }
                    }
                }
            }
        }
    }

    public final AbstractC1698k B() {
        t tVar = this.f20965K;
        return tVar != null ? tVar.B() : this;
    }

    public long E() {
        return this.f20983u;
    }

    public List<Integer> F() {
        return this.f20986x;
    }

    public List<String> G() {
        return this.f20988z;
    }

    public List<Class<?>> H() {
        return this.f20955A;
    }

    public List<View> I() {
        return this.f20987y;
    }

    public String[] J() {
        return null;
    }

    public v K(View view, boolean z10) {
        t tVar = this.f20965K;
        if (tVar != null) {
            return tVar.K(view, z10);
        }
        return (z10 ? this.f20963I : this.f20964J).f21022a.get(view);
    }

    public boolean L(v vVar, v vVar2) {
        if (vVar == null || vVar2 == null) {
            return false;
        }
        String[] strArrJ = J();
        if (strArrJ == null) {
            Iterator<String> it = vVar.f21019a.keySet().iterator();
            while (it.hasNext()) {
                if (N(vVar, vVar2, it.next())) {
                }
            }
            return false;
        }
        for (String str : strArrJ) {
            if (!N(vVar, vVar2, str)) {
            }
        }
        return false;
        return true;
    }

    boolean M(View view) {
        ArrayList<Class<?>> arrayList;
        ArrayList<String> arrayList2;
        int id2 = view.getId();
        ArrayList<Integer> arrayList3 = this.f20956B;
        if (arrayList3 != null && arrayList3.contains(Integer.valueOf(id2))) {
            return false;
        }
        ArrayList<View> arrayList4 = this.f20957C;
        if (arrayList4 != null && arrayList4.contains(view)) {
            return false;
        }
        ArrayList<Class<?>> arrayList5 = this.f20958D;
        if (arrayList5 != null) {
            int size = arrayList5.size();
            for (int i10 = 0; i10 < size; i10++) {
                if (this.f20958D.get(i10).isInstance(view)) {
                    return false;
                }
            }
        }
        if (this.f20959E != null && C1382f0.I(view) != null && this.f20959E.contains(C1382f0.I(view))) {
            return false;
        }
        if ((this.f20986x.size() == 0 && this.f20987y.size() == 0 && (((arrayList = this.f20955A) == null || arrayList.isEmpty()) && ((arrayList2 = this.f20988z) == null || arrayList2.isEmpty()))) || this.f20986x.contains(Integer.valueOf(id2)) || this.f20987y.contains(view)) {
            return true;
        }
        ArrayList<String> arrayList6 = this.f20988z;
        if (arrayList6 != null && arrayList6.contains(C1382f0.I(view))) {
            return true;
        }
        if (this.f20955A != null) {
            for (int i11 = 0; i11 < this.f20955A.size(); i11++) {
                if (this.f20955A.get(i11).isInstance(view)) {
                    return true;
                }
            }
        }
        return false;
    }

    void U(g gVar, boolean z10) {
        T(this, gVar, z10);
    }

    public void V(View view) {
        if (this.f20975U) {
            return;
        }
        int size = this.f20971Q.size();
        Animator[] animatorArr = (Animator[]) this.f20971Q.toArray(this.f20972R);
        this.f20972R = f20951b0;
        for (int i10 = size - 1; i10 >= 0; i10--) {
            Animator animator = animatorArr[i10];
            animatorArr[i10] = null;
            animator.pause();
        }
        this.f20972R = animatorArr;
        U(g.f21001d, false);
        this.f20974T = true;
    }

    void W(ViewGroup viewGroup) {
        d dVar;
        this.f20967M = new ArrayList<>();
        this.f20968N = new ArrayList<>();
        S(this.f20963I, this.f20964J);
        p145j0.a<Animator, d> aVarC = C();
        int size = aVarC.getSize();
        WindowId windowId = viewGroup.getWindowId();
        for (int i10 = size - 1; i10 >= 0; i10--) {
            Animator animatorG = aVarC.g(i10);
            if (animatorG != null && (dVar = aVarC.get(animatorG)) != null && dVar.f20992a != null && windowId.equals(dVar.f20995d)) {
                v vVar = dVar.f20994c;
                View view = dVar.f20992a;
                v vVarK = K(view, true);
                v vVarW = w(view, true);
                if (vVarK == null && vVarW == null) {
                    vVarW = this.f20964J.f21022a.get(view);
                }
                if ((vVarK != null || vVarW != null) && dVar.f20996e.L(vVar, vVarW)) {
                    dVar.f20996e.B().getClass();
                    if (animatorG.isRunning() || animatorG.isStarted()) {
                        animatorG.cancel();
                    } else {
                        aVarC.remove(animatorG);
                    }
                }
            }
        }
        q(viewGroup, this.f20963I, this.f20964J, this.f20967M, this.f20968N);
        b0();
    }

    public AbstractC1698k X(f fVar) {
        AbstractC1698k abstractC1698k;
        ArrayList<f> arrayList = this.f20977W;
        if (arrayList == null) {
            return this;
        }
        if (!arrayList.remove(fVar) && (abstractC1698k = this.f20976V) != null) {
            abstractC1698k.X(fVar);
        }
        if (this.f20977W.size() == 0) {
            this.f20977W = null;
        }
        return this;
    }

    public AbstractC1698k Y(View view) {
        this.f20987y.remove(view);
        return this;
    }

    public void Z(View view) {
        if (this.f20974T) {
            if (!this.f20975U) {
                int size = this.f20971Q.size();
                Animator[] animatorArr = (Animator[]) this.f20971Q.toArray(this.f20972R);
                this.f20972R = f20951b0;
                for (int i10 = size - 1; i10 >= 0; i10--) {
                    Animator animator = animatorArr[i10];
                    animatorArr[i10] = null;
                    animator.resume();
                }
                this.f20972R = animatorArr;
                U(g.f21002e, false);
            }
            this.f20974T = false;
        }
    }

    public AbstractC1698k a(f fVar) {
        if (this.f20977W == null) {
            this.f20977W = new ArrayList<>();
        }
        this.f20977W.add(fVar);
        return this;
    }

    protected void b0() {
        i0();
        p145j0.a<Animator, d> aVarC = C();
        for (Animator animator : this.f20978X) {
            if (aVarC.containsKey(animator)) {
                i0();
                a0(animator, aVarC);
            }
        }
        this.f20978X.clear();
        r();
    }

    public AbstractC1698k c0(long j10) {
        this.f20984v = j10;
        return this;
    }

    protected void cancel() {
        int size = this.f20971Q.size();
        Animator[] animatorArr = (Animator[]) this.f20971Q.toArray(this.f20972R);
        this.f20972R = f20951b0;
        for (int i10 = size - 1; i10 >= 0; i10--) {
            Animator animator = animatorArr[i10];
            animatorArr[i10] = null;
            animator.cancel();
        }
        this.f20972R = animatorArr;
        U(g.f21000c, false);
    }

    public AbstractC1698k d(View view) {
        this.f20987y.add(view);
        return this;
    }

    public void d0(e eVar) {
        this.f20979Y = eVar;
    }

    public AbstractC1698k e0(TimeInterpolator timeInterpolator) {
        this.f20985w = timeInterpolator;
        return this;
    }

    public void f0(AbstractC1694g abstractC1694g) {
        if (abstractC1694g == null) {
            this.f20981a0 = f20953d0;
        } else {
            this.f20981a0 = abstractC1694g;
        }
    }

    protected void g(Animator animator) {
        if (animator == null) {
            r();
            return;
        }
        if (s() >= 0) {
            animator.setDuration(s());
        }
        if (E() >= 0) {
            animator.setStartDelay(E() + animator.getStartDelay());
        }
        if (v() != null) {
            animator.setInterpolator(v());
        }
        animator.addListener(new c());
        animator.start();
    }

    public abstract void h(v vVar);

    public AbstractC1698k h0(long j10) {
        this.f20983u = j10;
        return this;
    }

    protected void i0() {
        if (this.f20973S == 0) {
            U(g.f20998a, false);
            this.f20975U = false;
        }
        this.f20973S++;
    }

    String j0(String str) {
        StringBuilder sb2 = new StringBuilder(str);
        sb2.append(getClass().getSimpleName());
        sb2.append("@");
        sb2.append(Integer.toHexString(hashCode()));
        sb2.append(": ");
        if (this.f20984v != -1) {
            sb2.append("dur(");
            sb2.append(this.f20984v);
            sb2.append(") ");
        }
        if (this.f20983u != -1) {
            sb2.append("dly(");
            sb2.append(this.f20983u);
            sb2.append(") ");
        }
        if (this.f20985w != null) {
            sb2.append("interp(");
            sb2.append(this.f20985w);
            sb2.append(") ");
        }
        if (this.f20986x.size() > 0 || this.f20987y.size() > 0) {
            sb2.append("tgts(");
            if (this.f20986x.size() > 0) {
                for (int i10 = 0; i10 < this.f20986x.size(); i10++) {
                    if (i10 > 0) {
                        sb2.append(", ");
                    }
                    sb2.append(this.f20986x.get(i10));
                }
            }
            if (this.f20987y.size() > 0) {
                for (int i11 = 0; i11 < this.f20987y.size(); i11++) {
                    if (i11 > 0) {
                        sb2.append(", ");
                    }
                    sb2.append(this.f20987y.get(i11));
                }
            }
            sb2.append(")");
        }
        return sb2.toString();
    }

    public abstract void k(v vVar);

    void l(ViewGroup viewGroup, boolean z10) {
        ArrayList<String> arrayList;
        ArrayList<Class<?>> arrayList2;
        p145j0.a<String, String> aVar;
        m(z10);
        if ((this.f20986x.size() > 0 || this.f20987y.size() > 0) && (((arrayList = this.f20988z) == null || arrayList.isEmpty()) && ((arrayList2 = this.f20955A) == null || arrayList2.isEmpty()))) {
            for (int i10 = 0; i10 < this.f20986x.size(); i10++) {
                View viewFindViewById = viewGroup.findViewById(this.f20986x.get(i10).intValue());
                if (viewFindViewById != null) {
                    v vVar = new v(viewFindViewById);
                    if (z10) {
                        k(vVar);
                    } else {
                        h(vVar);
                    }
                    vVar.f21021c.add(this);
                    j(vVar);
                    if (z10) {
                        f(this.f20963I, viewFindViewById, vVar);
                    } else {
                        f(this.f20964J, viewFindViewById, vVar);
                    }
                }
            }
            for (int i11 = 0; i11 < this.f20987y.size(); i11++) {
                View view = this.f20987y.get(i11);
                v vVar2 = new v(view);
                if (z10) {
                    k(vVar2);
                } else {
                    h(vVar2);
                }
                vVar2.f21021c.add(this);
                j(vVar2);
                if (z10) {
                    f(this.f20963I, view, vVar2);
                } else {
                    f(this.f20964J, view, vVar2);
                }
            }
        } else {
            i(viewGroup, z10);
        }
        if (z10 || (aVar = this.f20980Z) == null) {
            return;
        }
        int size = aVar.getSize();
        ArrayList arrayList3 = new ArrayList(size);
        for (int i12 = 0; i12 < size; i12++) {
            arrayList3.add(this.f20963I.f21025d.remove(this.f20980Z.g(i12)));
        }
        for (int i13 = 0; i13 < size; i13++) {
            View view2 = (View) arrayList3.get(i13);
            if (view2 != null) {
                this.f20963I.f21025d.put(this.f20980Z.k(i13), view2);
            }
        }
    }

    void m(boolean z10) {
        if (z10) {
            this.f20963I.f21022a.clear();
            this.f20963I.f21023b.clear();
            this.f20963I.f21024c.a();
        } else {
            this.f20964J.f21022a.clear();
            this.f20964J.f21023b.clear();
            this.f20964J.f21024c.a();
        }
    }

    @Override // 
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public AbstractC1698k clone() {
        try {
            AbstractC1698k abstractC1698k = (AbstractC1698k) super.clone();
            abstractC1698k.f20978X = new ArrayList<>();
            abstractC1698k.f20963I = new w();
            abstractC1698k.f20964J = new w();
            abstractC1698k.f20967M = null;
            abstractC1698k.f20968N = null;
            abstractC1698k.f20976V = this;
            abstractC1698k.f20977W = null;
            return abstractC1698k;
        } catch (CloneNotSupportedException e10) {
            throw new RuntimeException(e10);
        }
    }

    public Animator o(ViewGroup viewGroup, v vVar, v vVar2) {
        return null;
    }

    void q(ViewGroup viewGroup, w wVar, w wVar2, ArrayList<v> arrayList, ArrayList<v> arrayList2) {
        View view;
        Animator animator;
        v vVar;
        Animator animator2;
        v vVar2;
        p145j0.a<Animator, d> aVarC = C();
        SparseIntArray sparseIntArray = new SparseIntArray();
        B().getClass();
        int i10 = 0;
        for (int size = arrayList.size(); i10 < size; size = size) {
            v vVar3 = arrayList.get(i10);
            v vVar4 = arrayList2.get(i10);
            if (vVar3 != null && !vVar3.f21021c.contains(this)) {
                vVar3 = null;
            }
            if (vVar4 != null && !vVar4.f21021c.contains(this)) {
                vVar4 = null;
            }
            if ((vVar3 != null || vVar4 != null) && (vVar3 == null || vVar4 == null || L(vVar3, vVar4))) {
                Animator animatorO = o(viewGroup, vVar3, vVar4);
                if (animatorO != null) {
                    if (vVar4 != null) {
                        View view2 = vVar4.f21020b;
                        String[] strArrJ = J();
                        if (strArrJ != null && strArrJ.length > 0) {
                            vVar2 = new v(view2);
                            v vVar5 = wVar2.f21022a.get(view2);
                            if (vVar5 != null) {
                                int i11 = 0;
                                while (i11 < strArrJ.length) {
                                    Map<String, Object> map = vVar2.f21019a;
                                    Animator animator3 = animatorO;
                                    String str = strArrJ[i11];
                                    map.put(str, vVar5.f21019a.get(str));
                                    i11++;
                                    animatorO = animator3;
                                    strArrJ = strArrJ;
                                }
                            }
                            Animator animator4 = animatorO;
                            int size2 = aVarC.getSize();
                            int i12 = 0;
                            while (true) {
                                if (i12 >= size2) {
                                    animator2 = animator4;
                                    break;
                                }
                                d dVar = aVarC.get(aVarC.g(i12));
                                if (dVar.f20994c != null && dVar.f20992a == view2 && dVar.f20993b.equals(x()) && dVar.f20994c.equals(vVar2)) {
                                    animator2 = null;
                                    break;
                                }
                                i12++;
                            }
                        } else {
                            animator2 = animatorO;
                            vVar2 = null;
                        }
                        view = view2;
                        animator = animator2;
                        vVar = vVar2;
                    } else {
                        view = vVar3.f21020b;
                        animator = animatorO;
                        vVar = null;
                    }
                    if (animator != null) {
                        aVarC.put(animator, new d(view, x(), this, viewGroup.getWindowId(), vVar, animator));
                        this.f20978X.add(animator);
                    }
                }
                i10++;
            }
            i10++;
        }
        if (sparseIntArray.size() != 0) {
            for (int i13 = 0; i13 < sparseIntArray.size(); i13++) {
                d dVar2 = aVarC.get(this.f20978X.get(sparseIntArray.keyAt(i13)));
                dVar2.f20997f.setStartDelay((((long) sparseIntArray.valueAt(i13)) - Long.MAX_VALUE) + dVar2.f20997f.getStartDelay());
            }
        }
    }

    protected void r() {
        int i10 = this.f20973S - 1;
        this.f20973S = i10;
        if (i10 == 0) {
            U(g.f20999b, false);
            for (int i11 = 0; i11 < this.f20963I.f21024c.l(); i11++) {
                View viewM = this.f20963I.f21024c.m(i11);
                if (viewM != null) {
                    viewM.setHasTransientState(false);
                }
            }
            for (int i12 = 0; i12 < this.f20964J.f21024c.l(); i12++) {
                View viewM2 = this.f20964J.f21024c.m(i12);
                if (viewM2 != null) {
                    viewM2.setHasTransientState(false);
                }
            }
            this.f20975U = true;
        }
    }

    public long s() {
        return this.f20984v;
    }

    public String toString() {
        return j0("");
    }

    public e u() {
        return this.f20979Y;
    }

    public TimeInterpolator v() {
        return this.f20985w;
    }

    v w(View view, boolean z10) {
        t tVar = this.f20965K;
        if (tVar != null) {
            return tVar.w(view, z10);
        }
        ArrayList<v> arrayList = z10 ? this.f20967M : this.f20968N;
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                i10 = -1;
                break;
            }
            v vVar = arrayList.get(i10);
            if (vVar == null) {
                return null;
            }
            if (vVar.f21020b == view) {
                break;
            }
            i10++;
        }
        if (i10 >= 0) {
            return (z10 ? this.f20968N : this.f20967M).get(i10);
        }
        return null;
    }

    public String x() {
        return this.f20982q;
    }

    public AbstractC1694g y() {
        return this.f20981a0;
    }

    public s z() {
        return null;
    }

    public void g0(s sVar) {
    }

    void j(v vVar) {
    }
}
