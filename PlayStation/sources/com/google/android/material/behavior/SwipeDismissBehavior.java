package com.google.android.material.behavior;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.C1382f0;
import p355x0.v;
import p355x0.y;

/* JADX INFO: loaded from: classes2.dex */
public class SwipeDismissBehavior<V extends View> extends CoordinatorLayout.c<V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    J0.c f27103a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    c f27104b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f27105c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f27106d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f27108f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f27107e = 0.0f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int f27109g = 2;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    float f27110h = 0.5f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    float f27111i = 0.0f;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    float f27112j = 0.5f;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final J0.c.AbstractC0060c f27113k = new a();

    class a extends J0.c.AbstractC0060c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f27114a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f27115b = -1;

        a() {
        }

        private boolean n(View view, float f10) {
            if (f10 == 0.0f) {
                return Math.abs(view.getLeft() - this.f27114a) >= Math.round(((float) view.getWidth()) * SwipeDismissBehavior.this.f27110h);
            }
            boolean z10 = C1382f0.z(view) == 1;
            int i10 = SwipeDismissBehavior.this.f27109g;
            if (i10 == 2) {
                return true;
            }
            if (i10 == 0) {
                if (z10) {
                    if (f10 >= 0.0f) {
                        return false;
                    }
                } else if (f10 <= 0.0f) {
                    return false;
                }
                return true;
            }
            if (i10 != 1) {
                return false;
            }
            if (z10) {
                if (f10 <= 0.0f) {
                    return false;
                }
            } else if (f10 >= 0.0f) {
                return false;
            }
            return true;
        }

        @Override // J0.c.AbstractC0060c
        public int a(View view, int i10, int i11) {
            int width;
            int width2;
            int width3;
            boolean z10 = C1382f0.z(view) == 1;
            int i12 = SwipeDismissBehavior.this.f27109g;
            if (i12 == 0) {
                if (z10) {
                    width = this.f27114a - view.getWidth();
                    width2 = this.f27114a;
                } else {
                    width = this.f27114a;
                    width3 = view.getWidth();
                    width2 = width3 + width;
                }
            } else if (i12 != 1) {
                width = this.f27114a - view.getWidth();
                width2 = view.getWidth() + this.f27114a;
            } else if (z10) {
                width = this.f27114a;
                width3 = view.getWidth();
                width2 = width3 + width;
            } else {
                width = this.f27114a - view.getWidth();
                width2 = this.f27114a;
            }
            return SwipeDismissBehavior.H(width, i10, width2);
        }

        @Override // J0.c.AbstractC0060c
        public int b(View view, int i10, int i11) {
            return view.getTop();
        }

        @Override // J0.c.AbstractC0060c
        public int d(View view) {
            return view.getWidth();
        }

        @Override // J0.c.AbstractC0060c
        public void i(View view, int i10) {
            this.f27115b = i10;
            this.f27114a = view.getLeft();
            ViewParent parent = view.getParent();
            if (parent != null) {
                SwipeDismissBehavior.this.f27106d = true;
                parent.requestDisallowInterceptTouchEvent(true);
                SwipeDismissBehavior.this.f27106d = false;
            }
        }

        @Override // J0.c.AbstractC0060c
        public void j(int i10) {
            c cVar = SwipeDismissBehavior.this.f27104b;
            if (cVar != null) {
                cVar.b(i10);
            }
        }

        @Override // J0.c.AbstractC0060c
        public void k(View view, int i10, int i11, int i12, int i13) {
            float width = view.getWidth() * SwipeDismissBehavior.this.f27111i;
            float width2 = view.getWidth() * SwipeDismissBehavior.this.f27112j;
            float fAbs = Math.abs(i10 - this.f27114a);
            if (fAbs <= width) {
                view.setAlpha(1.0f);
            } else if (fAbs >= width2) {
                view.setAlpha(0.0f);
            } else {
                view.setAlpha(SwipeDismissBehavior.G(0.0f, 1.0f - SwipeDismissBehavior.J(width, width2, fAbs), 1.0f));
            }
        }

        /* JADX WARN: Code duplicated, block: B:10:0x001d  */
        @Override // J0.c.AbstractC0060c
        public void l(View view, float f10, float f11) {
            int i10;
            boolean z10;
            c cVar;
            this.f27115b = -1;
            int width = view.getWidth();
            if (n(view, f10)) {
                if (f10 >= 0.0f) {
                    int left = view.getLeft();
                    int i11 = this.f27114a;
                    if (left < i11) {
                        i10 = this.f27114a - width;
                    } else {
                        i10 = i11 + width;
                    }
                } else {
                    i10 = this.f27114a - width;
                }
                z10 = true;
            } else {
                i10 = this.f27114a;
                z10 = false;
            }
            if (SwipeDismissBehavior.this.f27103a.O(i10, view.getTop())) {
                C1382f0.f0(view, new d(view, z10));
            } else {
                if (!z10 || (cVar = SwipeDismissBehavior.this.f27104b) == null) {
                    return;
                }
                cVar.a(view);
            }
        }

        @Override // J0.c.AbstractC0060c
        public boolean m(View view, int i10) {
            int i11 = this.f27115b;
            return (i11 == -1 || i11 == i10) && SwipeDismissBehavior.this.F(view);
        }
    }

    class b implements y {
        b() {
        }

        @Override // p355x0.y
        public boolean a(View view, y.a aVar) {
            if (!SwipeDismissBehavior.this.F(view)) {
                return false;
            }
            boolean z10 = C1382f0.z(view) == 1;
            int i10 = SwipeDismissBehavior.this.f27109g;
            C1382f0.X(view, (!(i10 == 0 && z10) && (i10 != 1 || z10)) ? view.getWidth() : -view.getWidth());
            view.setAlpha(0.0f);
            c cVar = SwipeDismissBehavior.this.f27104b;
            if (cVar != null) {
                cVar.a(view);
            }
            return true;
        }
    }

    public interface c {
        void a(View view);

        void b(int i10);
    }

    private class d implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final View f27118q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private final boolean f27119u;

        d(View view, boolean z10) {
            this.f27118q = view;
            this.f27119u = z10;
        }

        @Override // java.lang.Runnable
        public void run() {
            c cVar;
            J0.c cVar2 = SwipeDismissBehavior.this.f27103a;
            if (cVar2 != null && cVar2.m(true)) {
                C1382f0.f0(this.f27118q, this);
            } else {
                if (!this.f27119u || (cVar = SwipeDismissBehavior.this.f27104b) == null) {
                    return;
                }
                cVar.a(this.f27118q);
            }
        }
    }

    static float G(float f10, float f11, float f12) {
        return Math.min(Math.max(f10, f11), f12);
    }

    static int H(int i10, int i11, int i12) {
        return Math.min(Math.max(i10, i11), i12);
    }

    private void I(ViewGroup viewGroup) {
        if (this.f27103a == null) {
            this.f27103a = this.f27108f ? J0.c.n(viewGroup, this.f27107e, this.f27113k) : J0.c.o(viewGroup, this.f27113k);
        }
    }

    static float J(float f10, float f11, float f12) {
        return (f12 - f10) / (f11 - f10);
    }

    private void O(View view) {
        C1382f0.h0(view, 1048576);
        if (F(view)) {
            C1382f0.j0(view, v.a.f48764y, null, new b());
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean D(CoordinatorLayout coordinatorLayout, V v10, MotionEvent motionEvent) {
        if (this.f27103a == null) {
            return false;
        }
        if (this.f27106d && motionEvent.getActionMasked() == 3) {
            return true;
        }
        this.f27103a.F(motionEvent);
        return true;
    }

    public boolean F(View view) {
        return true;
    }

    public void K(float f10) {
        this.f27112j = G(0.0f, f10, 1.0f);
    }

    public void L(c cVar) {
        this.f27104b = cVar;
    }

    public void M(float f10) {
        this.f27111i = G(0.0f, f10, 1.0f);
    }

    public void N(int i10) {
        this.f27109g = i10;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean k(CoordinatorLayout coordinatorLayout, V v10, MotionEvent motionEvent) {
        boolean zC = this.f27105c;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            zC = coordinatorLayout.C(v10, (int) motionEvent.getX(), (int) motionEvent.getY());
            this.f27105c = zC;
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.f27105c = false;
        }
        if (!zC) {
            return false;
        }
        I(coordinatorLayout);
        return !this.f27106d && this.f27103a.P(motionEvent);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean l(CoordinatorLayout coordinatorLayout, V v10, int i10) {
        boolean zL = super.l(coordinatorLayout, v10, i10);
        if (C1382f0.x(v10) == 0) {
            C1382f0.w0(v10, 1);
            O(v10);
        }
        return zL;
    }
}
