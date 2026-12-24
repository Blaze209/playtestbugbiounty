package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.PointF;
import android.graphics.Rect;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import java.util.Map;

/* JADX INFO: renamed from: androidx.transition.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ChangeBounds.java */
/* JADX INFO: loaded from: classes.dex */
public class C1689b extends AbstractC1698k {

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private static final String[] f20890g0 = {"android:changeBounds:bounds", "android:changeBounds:clip", "android:changeBounds:parent", "android:changeBounds:windowX", "android:changeBounds:windowY"};

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private static final Property<i, PointF> f20891h0 = new a(PointF.class, "topLeft");

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private static final Property<i, PointF> f20892i0 = new C0258b(PointF.class, "bottomRight");

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private static final Property<View, PointF> f20893j0 = new c(PointF.class, "bottomRight");

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private static final Property<View, PointF> f20894k0 = new d(PointF.class, "topLeft");

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private static final Property<View, PointF> f20895l0 = new e(PointF.class, "position");

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private static final C1696i f20896m0 = new C1696i();

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private boolean f20897f0 = false;

    /* JADX INFO: renamed from: androidx.transition.b$a */
    /* JADX INFO: compiled from: ChangeBounds.java */
    class a extends Property<i, PointF> {
        a(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PointF get(i iVar) {
            return null;
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(i iVar, PointF pointF) {
            iVar.c(pointF);
        }
    }

    /* JADX INFO: renamed from: androidx.transition.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ChangeBounds.java */
    class C0258b extends Property<i, PointF> {
        C0258b(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PointF get(i iVar) {
            return null;
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(i iVar, PointF pointF) {
            iVar.a(pointF);
        }
    }

    /* JADX INFO: renamed from: androidx.transition.b$c */
    /* JADX INFO: compiled from: ChangeBounds.java */
    class c extends Property<View, PointF> {
        c(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PointF get(View view) {
            return null;
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(View view, PointF pointF) {
            y.d(view, view.getLeft(), view.getTop(), Math.round(pointF.x), Math.round(pointF.y));
        }
    }

    /* JADX INFO: renamed from: androidx.transition.b$d */
    /* JADX INFO: compiled from: ChangeBounds.java */
    class d extends Property<View, PointF> {
        d(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PointF get(View view) {
            return null;
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(View view, PointF pointF) {
            y.d(view, Math.round(pointF.x), Math.round(pointF.y), view.getRight(), view.getBottom());
        }
    }

    /* JADX INFO: renamed from: androidx.transition.b$e */
    /* JADX INFO: compiled from: ChangeBounds.java */
    class e extends Property<View, PointF> {
        e(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PointF get(View view) {
            return null;
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(View view, PointF pointF) {
            int iRound = Math.round(pointF.x);
            int iRound2 = Math.round(pointF.y);
            y.d(view, iRound, iRound2, view.getWidth() + iRound, view.getHeight() + iRound2);
        }
    }

    /* JADX INFO: renamed from: androidx.transition.b$f */
    /* JADX INFO: compiled from: ChangeBounds.java */
    class f extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ i f20898a;
        private final i mViewBounds;

        f(i iVar) {
            this.f20898a = iVar;
            this.mViewBounds = iVar;
        }
    }

    /* JADX INFO: renamed from: androidx.transition.b$g */
    /* JADX INFO: compiled from: ChangeBounds.java */
    private static class g extends AnimatorListenerAdapter implements AbstractC1698k.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final View f20900a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Rect f20901b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f20902c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Rect f20903d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final boolean f20904e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int f20905f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final int f20906g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final int f20907h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final int f20908i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final int f20909j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final int f20910k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private final int f20911l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private final int f20912m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private boolean f20913n;

        g(View view, Rect rect, boolean z10, Rect rect2, boolean z11, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            this.f20900a = view;
            this.f20901b = rect;
            this.f20902c = z10;
            this.f20903d = rect2;
            this.f20904e = z11;
            this.f20905f = i10;
            this.f20906g = i11;
            this.f20907h = i12;
            this.f20908i = i13;
            this.f20909j = i14;
            this.f20910k = i15;
            this.f20911l = i16;
            this.f20912m = i17;
        }

        @Override // androidx.transition.AbstractC1698k.f
        public void b(AbstractC1698k abstractC1698k) {
            this.f20900a.setTag(C1695h.f20945b, this.f20900a.getClipBounds());
            this.f20900a.setClipBounds(this.f20904e ? null : this.f20903d);
        }

        @Override // androidx.transition.AbstractC1698k.f
        public void e(AbstractC1698k abstractC1698k) {
            this.f20913n = true;
        }

        @Override // androidx.transition.AbstractC1698k.f
        public void g(AbstractC1698k abstractC1698k) {
            Rect rect = (Rect) this.f20900a.getTag(C1695h.f20945b);
            this.f20900a.setTag(C1695h.f20945b, null);
            this.f20900a.setClipBounds(rect);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            onAnimationEnd(animator, false);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            onAnimationStart(animator, false);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator, boolean z10) {
            if (this.f20913n) {
                return;
            }
            Rect rect = null;
            if (z10) {
                if (!this.f20902c) {
                    rect = this.f20901b;
                }
            } else if (!this.f20904e) {
                rect = this.f20903d;
            }
            this.f20900a.setClipBounds(rect);
            if (z10) {
                y.d(this.f20900a, this.f20905f, this.f20906g, this.f20907h, this.f20908i);
            } else {
                y.d(this.f20900a, this.f20909j, this.f20910k, this.f20911l, this.f20912m);
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator, boolean z10) {
            int iMax = Math.max(this.f20907h - this.f20905f, this.f20911l - this.f20909j);
            int iMax2 = Math.max(this.f20908i - this.f20906g, this.f20912m - this.f20910k);
            int i10 = z10 ? this.f20909j : this.f20905f;
            int i11 = z10 ? this.f20910k : this.f20906g;
            y.d(this.f20900a, i10, i11, iMax + i10, iMax2 + i11);
            this.f20900a.setClipBounds(z10 ? this.f20903d : this.f20901b);
        }

        @Override // androidx.transition.AbstractC1698k.f
        public void a(AbstractC1698k abstractC1698k) {
        }

        @Override // androidx.transition.AbstractC1698k.f
        public void d(AbstractC1698k abstractC1698k) {
        }
    }

    /* JADX INFO: renamed from: androidx.transition.b$h */
    /* JADX INFO: compiled from: ChangeBounds.java */
    private static class h extends q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f20914a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final ViewGroup f20915b;

        h(ViewGroup viewGroup) {
            this.f20915b = viewGroup;
        }

        @Override // androidx.transition.q, androidx.transition.AbstractC1698k.f
        public void b(AbstractC1698k abstractC1698k) {
            x.b(this.f20915b, false);
        }

        @Override // androidx.transition.AbstractC1698k.f
        public void d(AbstractC1698k abstractC1698k) {
            if (!this.f20914a) {
                x.b(this.f20915b, false);
            }
            abstractC1698k.X(this);
        }

        @Override // androidx.transition.q, androidx.transition.AbstractC1698k.f
        public void e(AbstractC1698k abstractC1698k) {
            x.b(this.f20915b, false);
            this.f20914a = true;
        }

        @Override // androidx.transition.q, androidx.transition.AbstractC1698k.f
        public void g(AbstractC1698k abstractC1698k) {
            x.b(this.f20915b, true);
        }
    }

    /* JADX INFO: renamed from: androidx.transition.b$i */
    /* JADX INFO: compiled from: ChangeBounds.java */
    private static class i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f20916a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f20917b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f20918c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f20919d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final View f20920e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f20921f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f20922g;

        i(View view) {
            this.f20920e = view;
        }

        private void b() {
            y.d(this.f20920e, this.f20916a, this.f20917b, this.f20918c, this.f20919d);
            this.f20921f = 0;
            this.f20922g = 0;
        }

        void a(PointF pointF) {
            this.f20918c = Math.round(pointF.x);
            this.f20919d = Math.round(pointF.y);
            int i10 = this.f20922g + 1;
            this.f20922g = i10;
            if (this.f20921f == i10) {
                b();
            }
        }

        void c(PointF pointF) {
            this.f20916a = Math.round(pointF.x);
            this.f20917b = Math.round(pointF.y);
            int i10 = this.f20921f + 1;
            this.f20921f = i10;
            if (i10 == this.f20922g) {
                b();
            }
        }
    }

    private void k0(v vVar) {
        View view = vVar.f21020b;
        if (!view.isLaidOut() && view.getWidth() == 0 && view.getHeight() == 0) {
            return;
        }
        vVar.f21019a.put("android:changeBounds:bounds", new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()));
        vVar.f21019a.put("android:changeBounds:parent", vVar.f21020b.getParent());
        if (this.f20897f0) {
            vVar.f21019a.put("android:changeBounds:clip", view.getClipBounds());
        }
    }

    @Override // androidx.transition.AbstractC1698k
    public String[] J() {
        return f20890g0;
    }

    @Override // androidx.transition.AbstractC1698k
    public void h(v vVar) {
        k0(vVar);
    }

    @Override // androidx.transition.AbstractC1698k
    public void k(v vVar) {
        Rect rect;
        k0(vVar);
        if (!this.f20897f0 || (rect = (Rect) vVar.f21020b.getTag(C1695h.f20945b)) == null) {
            return;
        }
        vVar.f21019a.put("android:changeBounds:clip", rect);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.transition.AbstractC1698k
    public Animator o(ViewGroup viewGroup, v vVar, v vVar2) {
        int i10;
        View view;
        int i11;
        ObjectAnimator objectAnimatorOfObject;
        Animator animatorC;
        if (vVar == null || vVar2 == null) {
            return null;
        }
        Map<String, Object> map = vVar.f21019a;
        Map<String, Object> map2 = vVar2.f21019a;
        ViewGroup viewGroup2 = (ViewGroup) map.get("android:changeBounds:parent");
        ViewGroup viewGroup3 = (ViewGroup) map2.get("android:changeBounds:parent");
        if (viewGroup2 == null || viewGroup3 == null) {
            return null;
        }
        View view2 = vVar2.f21020b;
        Rect rect = (Rect) vVar.f21019a.get("android:changeBounds:bounds");
        Rect rect2 = (Rect) vVar2.f21019a.get("android:changeBounds:bounds");
        int i12 = rect.left;
        int i13 = rect2.left;
        int i14 = rect.top;
        int i15 = rect2.top;
        int i16 = rect.right;
        int i17 = rect2.right;
        int i18 = rect.bottom;
        int i19 = rect2.bottom;
        int i20 = i16 - i12;
        int i21 = i18 - i14;
        int i22 = i17 - i13;
        int i23 = i19 - i15;
        Rect rect3 = (Rect) vVar.f21019a.get("android:changeBounds:clip");
        Rect rect4 = (Rect) vVar2.f21019a.get("android:changeBounds:clip");
        if ((i20 == 0 || i21 == 0) && (i22 == 0 || i23 == 0)) {
            i10 = 0;
        } else {
            i10 = (i12 == i13 && i14 == i15) ? 0 : 1;
            if (i16 != i17 || i18 != i19) {
                i10++;
            }
        }
        if ((rect3 != null && !rect3.equals(rect4)) || (rect3 == null && rect4 != null)) {
            i10++;
        }
        if (i10 <= 0) {
            return null;
        }
        if (this.f20897f0) {
            view = view2;
            y.d(view, i12, i14, Math.max(i20, i22) + i12, i14 + Math.max(i21, i23));
            ObjectAnimator objectAnimatorA = (i12 == i13 && i14 == i15) ? null : C1693f.a(view, f20895l0, y().a(i12, i14, i13, i15));
            boolean z10 = rect3 == null;
            if (z10) {
                i11 = 0;
                rect3 = new Rect(0, 0, i20, i21);
            } else {
                i11 = 0;
            }
            Rect rect5 = rect3;
            int i24 = rect4 == null ? 1 : i11;
            Rect rect6 = i24 != 0 ? new Rect(i11, i11, i22, i23) : rect4;
            if (rect5.equals(rect6)) {
                objectAnimatorOfObject = null;
            } else {
                view.setClipBounds(rect5);
                objectAnimatorOfObject = ObjectAnimator.ofObject(view, "clipBounds", f20896m0, rect5, rect6);
                g gVar = new g(view, rect5, z10, rect6, i24, i12, i14, i16, i18, i13, i15, i17, i19);
                objectAnimatorOfObject.addListener(gVar);
                a(gVar);
            }
            animatorC = u.c(objectAnimatorA, objectAnimatorOfObject);
        } else {
            view = view2;
            y.d(view, i12, i14, i16, i18);
            if (i10 != 2) {
                animatorC = (i12 == i13 && i14 == i15) ? C1693f.a(view, f20893j0, y().a(i16, i18, i17, i19)) : C1693f.a(view, f20894k0, y().a(i12, i14, i13, i15));
            } else if (i20 == i22 && i21 == i23) {
                animatorC = C1693f.a(view, f20895l0, y().a(i12, i14, i13, i15));
            } else {
                i iVar = new i(view);
                ObjectAnimator objectAnimatorA2 = C1693f.a(iVar, f20891h0, y().a(i12, i14, i13, i15));
                ObjectAnimator objectAnimatorA3 = C1693f.a(iVar, f20892i0, y().a(i16, i18, i17, i19));
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playTogether(objectAnimatorA2, objectAnimatorA3);
                animatorSet.addListener(new f(iVar));
                animatorC = animatorSet;
            }
        }
        if (view.getParent() instanceof ViewGroup) {
            ViewGroup viewGroup4 = (ViewGroup) view.getParent();
            x.b(viewGroup4, true);
            B().a(new h(viewGroup4));
        }
        return animatorC;
    }
}
