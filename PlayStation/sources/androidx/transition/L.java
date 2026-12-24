package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: compiled from: Visibility.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class L extends AbstractC1698k {

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private static final String[] f20871g0 = {"android:visibility:visibility", "android:visibility:parent"};

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private int f20872f0 = 3;

    /* JADX INFO: compiled from: Visibility.java */
    private static class a extends AnimatorListenerAdapter implements AbstractC1698k.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final View f20873a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f20874b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final ViewGroup f20875c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final boolean f20876d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f20877e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        boolean f20878f = false;

        a(View view, int i10, boolean z10) {
            this.f20873a = view;
            this.f20874b = i10;
            this.f20875c = (ViewGroup) view.getParent();
            this.f20876d = z10;
            i(true);
        }

        private void h() {
            if (!this.f20878f) {
                y.f(this.f20873a, this.f20874b);
                ViewGroup viewGroup = this.f20875c;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
            i(false);
        }

        private void i(boolean z10) {
            ViewGroup viewGroup;
            if (!this.f20876d || this.f20877e == z10 || (viewGroup = this.f20875c) == null) {
                return;
            }
            this.f20877e = z10;
            x.b(viewGroup, z10);
        }

        @Override // androidx.transition.AbstractC1698k.f
        public void b(AbstractC1698k abstractC1698k) {
            i(false);
            if (this.f20878f) {
                return;
            }
            y.f(this.f20873a, this.f20874b);
        }

        @Override // androidx.transition.AbstractC1698k.f
        public void d(AbstractC1698k abstractC1698k) {
            abstractC1698k.X(this);
        }

        @Override // androidx.transition.AbstractC1698k.f
        public void g(AbstractC1698k abstractC1698k) {
            i(true);
            if (this.f20878f) {
                return;
            }
            y.f(this.f20873a, 0);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f20878f = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            h();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator, boolean z10) {
            if (z10) {
                return;
            }
            h();
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator, boolean z10) {
            if (z10) {
                y.f(this.f20873a, 0);
                ViewGroup viewGroup = this.f20875c;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
        }

        @Override // androidx.transition.AbstractC1698k.f
        public void a(AbstractC1698k abstractC1698k) {
        }

        @Override // androidx.transition.AbstractC1698k.f
        public void e(AbstractC1698k abstractC1698k) {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }
    }

    /* JADX INFO: compiled from: Visibility.java */
    private class b extends AnimatorListenerAdapter implements AbstractC1698k.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ViewGroup f20879a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final View f20880b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final View f20881c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f20882d = true;

        b(ViewGroup viewGroup, View view, View view2) {
            this.f20879a = viewGroup;
            this.f20880b = view;
            this.f20881c = view2;
        }

        private void h() {
            this.f20881c.setTag(C1695h.f20944a, null);
            this.f20879a.getOverlay().remove(this.f20880b);
            this.f20882d = false;
        }

        @Override // androidx.transition.AbstractC1698k.f
        public void d(AbstractC1698k abstractC1698k) {
            abstractC1698k.X(this);
        }

        @Override // androidx.transition.AbstractC1698k.f
        public void e(AbstractC1698k abstractC1698k) {
            if (this.f20882d) {
                h();
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            h();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationPause(Animator animator) {
            this.f20879a.getOverlay().remove(this.f20880b);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationResume(Animator animator) {
            if (this.f20880b.getParent() == null) {
                this.f20879a.getOverlay().add(this.f20880b);
            } else {
                L.this.cancel();
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator, boolean z10) {
            if (z10) {
                this.f20881c.setTag(C1695h.f20944a, this.f20880b);
                this.f20879a.getOverlay().add(this.f20880b);
                this.f20882d = true;
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator, boolean z10) {
            if (z10) {
                return;
            }
            h();
        }

        @Override // androidx.transition.AbstractC1698k.f
        public void a(AbstractC1698k abstractC1698k) {
        }

        @Override // androidx.transition.AbstractC1698k.f
        public void b(AbstractC1698k abstractC1698k) {
        }

        @Override // androidx.transition.AbstractC1698k.f
        public void g(AbstractC1698k abstractC1698k) {
        }
    }

    /* JADX INFO: compiled from: Visibility.java */
    private static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f20884a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f20885b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f20886c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f20887d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        ViewGroup f20888e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        ViewGroup f20889f;

        c() {
        }
    }

    private void k0(v vVar) {
        vVar.f21019a.put("android:visibility:visibility", Integer.valueOf(vVar.f21020b.getVisibility()));
        vVar.f21019a.put("android:visibility:parent", vVar.f21020b.getParent());
        int[] iArr = new int[2];
        vVar.f21020b.getLocationOnScreen(iArr);
        vVar.f21019a.put("android:visibility:screenLocation", iArr);
    }

    private c l0(v vVar, v vVar2) {
        c cVar = new c();
        cVar.f20884a = false;
        cVar.f20885b = false;
        if (vVar == null || !vVar.f21019a.containsKey("android:visibility:visibility")) {
            cVar.f20886c = -1;
            cVar.f20888e = null;
        } else {
            cVar.f20886c = ((Integer) vVar.f21019a.get("android:visibility:visibility")).intValue();
            cVar.f20888e = (ViewGroup) vVar.f21019a.get("android:visibility:parent");
        }
        if (vVar2 == null || !vVar2.f21019a.containsKey("android:visibility:visibility")) {
            cVar.f20887d = -1;
            cVar.f20889f = null;
        } else {
            cVar.f20887d = ((Integer) vVar2.f21019a.get("android:visibility:visibility")).intValue();
            cVar.f20889f = (ViewGroup) vVar2.f21019a.get("android:visibility:parent");
        }
        if (vVar != null && vVar2 != null) {
            int i10 = cVar.f20886c;
            int i11 = cVar.f20887d;
            if (i10 == i11 && cVar.f20888e == cVar.f20889f) {
                return cVar;
            }
            if (i10 != i11) {
                if (i10 == 0) {
                    cVar.f20885b = false;
                    cVar.f20884a = true;
                } else if (i11 == 0) {
                    cVar.f20885b = true;
                    cVar.f20884a = true;
                }
            } else if (cVar.f20889f == null) {
                cVar.f20885b = false;
                cVar.f20884a = true;
            } else if (cVar.f20888e == null) {
                cVar.f20885b = true;
                cVar.f20884a = true;
            }
        } else if (vVar == null && cVar.f20887d == 0) {
            cVar.f20885b = true;
            cVar.f20884a = true;
        } else if (vVar2 == null && cVar.f20886c == 0) {
            cVar.f20885b = false;
            cVar.f20884a = true;
        }
        return cVar;
    }

    @Override // androidx.transition.AbstractC1698k
    public String[] J() {
        return f20871g0;
    }

    @Override // androidx.transition.AbstractC1698k
    public boolean L(v vVar, v vVar2) {
        if (vVar == null && vVar2 == null) {
            return false;
        }
        if (vVar != null && vVar2 != null && vVar2.f21019a.containsKey("android:visibility:visibility") != vVar.f21019a.containsKey("android:visibility:visibility")) {
            return false;
        }
        c cVarL0 = l0(vVar, vVar2);
        if (cVarL0.f20884a) {
            return cVarL0.f20886c == 0 || cVarL0.f20887d == 0;
        }
        return false;
    }

    @Override // androidx.transition.AbstractC1698k
    public void h(v vVar) {
        k0(vVar);
    }

    @Override // androidx.transition.AbstractC1698k
    public void k(v vVar) {
        k0(vVar);
    }

    public abstract Animator m0(ViewGroup viewGroup, View view, v vVar, v vVar2);

    public Animator n0(ViewGroup viewGroup, v vVar, int i10, v vVar2, int i11) {
        if ((this.f20872f0 & 1) != 1 || vVar2 == null) {
            return null;
        }
        if (vVar == null) {
            View view = (View) vVar2.f21020b.getParent();
            if (l0(w(view, false), K(view, false)).f20884a) {
                return null;
            }
        }
        return m0(viewGroup, vVar2.f21020b, vVar, vVar2);
    }

    @Override // androidx.transition.AbstractC1698k
    public Animator o(ViewGroup viewGroup, v vVar, v vVar2) {
        c cVarL0 = l0(vVar, vVar2);
        if (!cVarL0.f20884a) {
            return null;
        }
        if (cVarL0.f20888e == null && cVarL0.f20889f == null) {
            return null;
        }
        return cVarL0.f20885b ? n0(viewGroup, vVar, cVarL0.f20886c, vVar2, cVarL0.f20887d) : p0(viewGroup, vVar, cVarL0.f20886c, vVar2, cVarL0.f20887d);
    }

    public abstract Animator o0(ViewGroup viewGroup, View view, v vVar, v vVar2);

    /* JADX WARN: Code duplicated, block: B:23:0x0036  */
    public Animator p0(ViewGroup viewGroup, v vVar, int i10, v vVar2, int i11) {
        View view;
        boolean z10;
        boolean z11;
        View view2;
        if ((this.f20872f0 & 2) != 2 || vVar == null) {
            return null;
        }
        View view3 = vVar.f21020b;
        View viewA = vVar2 != null ? vVar2.f21020b : null;
        View view4 = (View) view3.getTag(C1695h.f20944a);
        if (view4 != null) {
            view2 = null;
            z11 = true;
        } else {
            if (viewA == null || viewA.getParent() == null) {
                if (viewA != null) {
                    view = null;
                    z10 = false;
                } else {
                    viewA = null;
                    view = null;
                    z10 = true;
                }
            } else if (i11 == 4 || view3 == viewA) {
                view = viewA;
                z10 = false;
                viewA = null;
            } else {
                viewA = null;
                view = null;
                z10 = true;
            }
            if (z10) {
                if (view3.getParent() != null) {
                    if (view3.getParent() instanceof View) {
                        View view5 = (View) view3.getParent();
                        if (l0(K(view5, true), w(view5, true)).f20884a) {
                            int id2 = view5.getId();
                            if (view5.getParent() != null || id2 == -1 || viewGroup.findViewById(id2) == null || !this.f20970P) {
                            }
                        } else {
                            viewA = u.a(viewGroup, view3, view5);
                        }
                    }
                    z11 = false;
                    View view6 = view;
                    view4 = viewA;
                    view2 = view6;
                }
                view2 = view;
                z11 = false;
                view4 = view3;
            } else {
                z11 = false;
                View view7 = view;
                view4 = viewA;
                view2 = view7;
            }
        }
        if (view4 == null) {
            if (view2 == null) {
                return null;
            }
            int visibility = view2.getVisibility();
            y.f(view2, 0);
            Animator animatorO0 = o0(viewGroup, view2, vVar, vVar2);
            if (animatorO0 != null) {
                a aVar = new a(view2, i11, true);
                animatorO0.addListener(aVar);
                B().a(aVar);
            } else {
                y.f(view2, visibility);
            }
            return animatorO0;
        }
        if (!z11) {
            int[] iArr = (int[]) vVar.f21019a.get("android:visibility:screenLocation");
            int i12 = iArr[0];
            int i13 = iArr[1];
            int[] iArr2 = new int[2];
            viewGroup.getLocationOnScreen(iArr2);
            view4.offsetLeftAndRight((i12 - iArr2[0]) - view4.getLeft());
            view4.offsetTopAndBottom((i13 - iArr2[1]) - view4.getTop());
            viewGroup.getOverlay().add(view4);
        }
        Animator animatorO1 = o0(viewGroup, view4, vVar, vVar2);
        if (!z11) {
            if (animatorO1 == null) {
                viewGroup.getOverlay().remove(view4);
            } else {
                view3.setTag(C1695h.f20944a, view4);
                b bVar = new b(viewGroup, view4, view3);
                animatorO1.addListener(bVar);
                animatorO1.addPauseListener(bVar);
                B().a(bVar);
            }
        }
        return animatorO1;
    }

    public void q0(int i10) {
        if ((i10 & (-4)) != 0) {
            throw new IllegalArgumentException("Only MODE_IN and MODE_OUT flags are allowed");
        }
        this.f20872f0 = i10;
    }
}
