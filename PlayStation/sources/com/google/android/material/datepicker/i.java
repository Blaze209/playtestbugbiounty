package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridView;
import android.widget.ListAdapter;
import androidx.core.view.C1371a;
import androidx.core.view.C1382f0;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;
import java.util.Calendar;
import java.util.Iterator;

/* JADX INFO: compiled from: MaterialCalendar.java */
/* JADX INFO: loaded from: classes2.dex */
public final class i<S> extends r<S> {

    /* JADX INFO: renamed from: K0, reason: collision with root package name */
    static final Object f27532K0 = "MONTHS_VIEW_GROUP_TAG";

    /* JADX INFO: renamed from: L0, reason: collision with root package name */
    static final Object f27533L0 = "NAVIGATION_PREV_TAG";

    /* JADX INFO: renamed from: M0, reason: collision with root package name */
    static final Object f27534M0 = "NAVIGATION_NEXT_TAG";

    /* JADX INFO: renamed from: N0, reason: collision with root package name */
    static final Object f27535N0 = "SELECTOR_TOGGLE_TAG";

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    private com.google.android.material.datepicker.g f27536A0;

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    private n f27537B0;

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    private l f27538C0;

    /* JADX INFO: renamed from: D0, reason: collision with root package name */
    private com.google.android.material.datepicker.c f27539D0;

    /* JADX INFO: renamed from: E0, reason: collision with root package name */
    private RecyclerView f27540E0;

    /* JADX INFO: renamed from: F0, reason: collision with root package name */
    private RecyclerView f27541F0;

    /* JADX INFO: renamed from: G0, reason: collision with root package name */
    private View f27542G0;

    /* JADX INFO: renamed from: H0, reason: collision with root package name */
    private View f27543H0;

    /* JADX INFO: renamed from: I0, reason: collision with root package name */
    private View f27544I0;

    /* JADX INFO: renamed from: J0, reason: collision with root package name */
    private View f27545J0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    private int f27546x0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    private com.google.android.material.datepicker.d<S> f27547y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    private com.google.android.material.datepicker.a f27548z0;

    /* JADX INFO: compiled from: MaterialCalendar.java */
    class a implements View.OnClickListener {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ p f27549q;

        a(p pVar) {
            this.f27549q = pVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int iE2 = i.this.B2().e2() - 1;
            if (iE2 >= 0) {
                i.this.E2(this.f27549q.w(iE2));
            }
        }
    }

    /* JADX INFO: compiled from: MaterialCalendar.java */
    class b implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ int f27551q;

        b(int i10) {
            this.f27551q = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            i.this.f27541F0.w1(this.f27551q);
        }
    }

    /* JADX INFO: compiled from: MaterialCalendar.java */
    class c extends C1371a {
        c() {
        }

        @Override // androidx.core.view.C1371a
        public void g(View view, p355x0.v vVar) {
            super.g(view, vVar);
            vVar.m0(null);
        }
    }

    /* JADX INFO: compiled from: MaterialCalendar.java */
    class d extends s {

        /* JADX INFO: renamed from: I, reason: collision with root package name */
        final /* synthetic */ int f27554I;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(Context context, int i10, boolean z10, int i11) {
            super(context, i10, z10);
            this.f27554I = i11;
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager
        protected void Q1(RecyclerView.B b10, int[] iArr) {
            if (this.f27554I == 0) {
                iArr[0] = i.this.f27541F0.getWidth();
                iArr[1] = i.this.f27541F0.getWidth();
            } else {
                iArr[0] = i.this.f27541F0.getHeight();
                iArr[1] = i.this.f27541F0.getHeight();
            }
        }
    }

    /* JADX INFO: compiled from: MaterialCalendar.java */
    class e implements m {
        e() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.android.material.datepicker.i.m
        public void a(long j10) {
            if (i.this.f27548z0.r().m(j10)) {
                i.this.f27547y0.v(j10);
                Iterator<q<S>> it = i.this.f27640w0.iterator();
                while (it.hasNext()) {
                    it.next().a(i.this.f27547y0.q());
                }
                i.this.f27541F0.getAdapter().i();
                if (i.this.f27540E0 != null) {
                    i.this.f27540E0.getAdapter().i();
                }
            }
        }
    }

    /* JADX INFO: compiled from: MaterialCalendar.java */
    class f extends C1371a {
        f() {
        }

        @Override // androidx.core.view.C1371a
        public void g(View view, p355x0.v vVar) {
            super.g(view, vVar);
            vVar.F0(false);
        }
    }

    /* JADX INFO: compiled from: MaterialCalendar.java */
    class g extends RecyclerView.o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Calendar f27558a = u.i();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Calendar f27559b = u.i();

        g() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.o
        public void g(Canvas canvas, RecyclerView recyclerView, RecyclerView.B b10) {
            if ((recyclerView.getAdapter() instanceof v) && (recyclerView.getLayoutManager() instanceof GridLayoutManager)) {
                v vVar = (v) recyclerView.getAdapter();
                GridLayoutManager gridLayoutManager = (GridLayoutManager) recyclerView.getLayoutManager();
                for (p340w0.c<Long, Long> cVar : i.this.f27547y0.f()) {
                    Long l10 = cVar.f47942a;
                    if (l10 != null && cVar.f47943b != null) {
                        this.f27558a.setTimeInMillis(l10.longValue());
                        this.f27559b.setTimeInMillis(cVar.f47943b.longValue());
                        int iX = vVar.x(this.f27558a.get(1));
                        int iX2 = vVar.x(this.f27559b.get(1));
                        View viewH = gridLayoutManager.H(iX);
                        View viewH2 = gridLayoutManager.H(iX2);
                        int iX3 = iX / gridLayoutManager.X2();
                        int iX4 = iX2 / gridLayoutManager.X2();
                        int i10 = iX3;
                        while (i10 <= iX4) {
                            View viewH3 = gridLayoutManager.H(gridLayoutManager.X2() * i10);
                            if (viewH3 != null) {
                                canvas.drawRect((i10 != iX3 || viewH == null) ? 0 : viewH.getLeft() + (viewH.getWidth() / 2), viewH3.getTop() + i.this.f27539D0.f27522d.c(), (i10 != iX4 || viewH2 == null) ? recyclerView.getWidth() : viewH2.getLeft() + (viewH2.getWidth() / 2), viewH3.getBottom() - i.this.f27539D0.f27522d.b(), i.this.f27539D0.f27526h);
                            }
                            i10++;
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: compiled from: MaterialCalendar.java */
    class h extends C1371a {
        h() {
        }

        @Override // androidx.core.view.C1371a
        public void g(View view, p355x0.v vVar) {
            super.g(view, vVar);
            vVar.u0(i.this.f27545J0.getVisibility() == 0 ? i.this.h0(p243p8.j.f42730z) : i.this.h0(p243p8.j.f42728x));
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.i$i, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MaterialCalendar.java */
    class C0331i extends RecyclerView.u {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ p f27562a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ MaterialButton f27563b;

        C0331i(p pVar, MaterialButton materialButton) {
            this.f27562a = pVar;
            this.f27563b = materialButton;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.u
        public void a(RecyclerView recyclerView, int i10) {
            if (i10 == 0) {
                recyclerView.announceForAccessibility(this.f27563b.getText());
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.u
        public void b(RecyclerView recyclerView, int i10, int i11) {
            int iC2 = i10 < 0 ? i.this.B2().c2() : i.this.B2().e2();
            i.this.f27537B0 = this.f27562a.w(iC2);
            this.f27563b.setText(this.f27562a.x(iC2));
        }
    }

    /* JADX INFO: compiled from: MaterialCalendar.java */
    class j implements View.OnClickListener {
        j() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            i.this.H2();
        }
    }

    /* JADX INFO: compiled from: MaterialCalendar.java */
    class k implements View.OnClickListener {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ p f27566q;

        k(p pVar) {
            this.f27566q = pVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int iC2 = i.this.B2().c2() + 1;
            if (iC2 < i.this.f27541F0.getAdapter().d()) {
                i.this.E2(this.f27566q.w(iC2));
            }
        }
    }

    /* JADX INFO: compiled from: MaterialCalendar.java */
    enum l {
        DAY,
        YEAR
    }

    /* JADX INFO: compiled from: MaterialCalendar.java */
    interface m {
        void a(long j10);
    }

    private static int A2(Context context) {
        Resources resources = context.getResources();
        int dimensionPixelSize = resources.getDimensionPixelSize(p243p8.d.f42587k0) + resources.getDimensionPixelOffset(p243p8.d.f42589l0) + resources.getDimensionPixelOffset(p243p8.d.f42585j0);
        int dimensionPixelSize2 = resources.getDimensionPixelSize(p243p8.d.f42577f0);
        int i10 = o.f27624z;
        return dimensionPixelSize + dimensionPixelSize2 + (resources.getDimensionPixelSize(p243p8.d.f42573d0) * i10) + ((i10 - 1) * resources.getDimensionPixelOffset(p243p8.d.f42583i0)) + resources.getDimensionPixelOffset(p243p8.d.f42569b0);
    }

    public static <T> i<T> C2(com.google.android.material.datepicker.d<T> dVar, int i10, com.google.android.material.datepicker.a aVar, com.google.android.material.datepicker.g gVar) {
        i<T> iVar = new i<>();
        Bundle bundle = new Bundle();
        bundle.putInt("THEME_RES_ID_KEY", i10);
        bundle.putParcelable("GRID_SELECTOR_KEY", dVar);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", aVar);
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", gVar);
        bundle.putParcelable("CURRENT_MONTH_KEY", aVar.x());
        iVar.V1(bundle);
        return iVar;
    }

    private void D2(int i10) {
        this.f27541F0.post(new b(i10));
    }

    private void G2() {
        C1382f0.n0(this.f27541F0, new f());
    }

    private void t2(View view, p pVar) {
        MaterialButton materialButton = (MaterialButton) view.findViewById(p243p8.f.f42671r);
        materialButton.setTag(f27535N0);
        C1382f0.n0(materialButton, new h());
        View viewFindViewById = view.findViewById(p243p8.f.f42673t);
        this.f27542G0 = viewFindViewById;
        viewFindViewById.setTag(f27533L0);
        View viewFindViewById2 = view.findViewById(p243p8.f.f42672s);
        this.f27543H0 = viewFindViewById2;
        viewFindViewById2.setTag(f27534M0);
        this.f27544I0 = view.findViewById(p243p8.f.f42629B);
        this.f27545J0 = view.findViewById(p243p8.f.f42676w);
        F2(l.DAY);
        materialButton.setText(this.f27537B0.A());
        this.f27541F0.k(new C0331i(pVar, materialButton));
        materialButton.setOnClickListener(new j());
        this.f27543H0.setOnClickListener(new k(pVar));
        this.f27542G0.setOnClickListener(new a(pVar));
    }

    private RecyclerView.o u2() {
        return new g();
    }

    static int z2(Context context) {
        return context.getResources().getDimensionPixelSize(p243p8.d.f42573d0);
    }

    LinearLayoutManager B2() {
        return (LinearLayoutManager) this.f27541F0.getLayoutManager();
    }

    void E2(n nVar) {
        p pVar = (p) this.f27541F0.getAdapter();
        int iY = pVar.y(nVar);
        int iY2 = iY - pVar.y(this.f27537B0);
        boolean z10 = Math.abs(iY2) > 3;
        boolean z11 = iY2 > 0;
        this.f27537B0 = nVar;
        if (z10 && z11) {
            this.f27541F0.n1(iY - 3);
            D2(iY);
        } else if (!z10) {
            D2(iY);
        } else {
            this.f27541F0.n1(iY + 3);
            D2(iY);
        }
    }

    void F2(l lVar) {
        this.f27538C0 = lVar;
        if (lVar == l.YEAR) {
            this.f27540E0.getLayoutManager().B1(((v) this.f27540E0.getAdapter()).x(this.f27537B0.f27618v));
            this.f27544I0.setVisibility(0);
            this.f27545J0.setVisibility(8);
            this.f27542G0.setVisibility(8);
            this.f27543H0.setVisibility(8);
            return;
        }
        if (lVar == l.DAY) {
            this.f27544I0.setVisibility(8);
            this.f27545J0.setVisibility(0);
            this.f27542G0.setVisibility(0);
            this.f27543H0.setVisibility(0);
            E2(this.f27537B0);
        }
    }

    void H2() {
        l lVar = this.f27538C0;
        l lVar2 = l.YEAR;
        if (lVar == lVar2) {
            F2(l.DAY);
        } else if (lVar == l.DAY) {
            F2(lVar2);
        }
    }

    @Override // androidx.fragment.app.i
    public void L0(Bundle bundle) {
        super.L0(bundle);
        if (bundle == null) {
            bundle = D();
        }
        this.f27546x0 = bundle.getInt("THEME_RES_ID_KEY");
        this.f27547y0 = (com.google.android.material.datepicker.d) bundle.getParcelable("GRID_SELECTOR_KEY");
        this.f27548z0 = (com.google.android.material.datepicker.a) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        this.f27536A0 = (com.google.android.material.datepicker.g) bundle.getParcelable("DAY_VIEW_DECORATOR_KEY");
        this.f27537B0 = (n) bundle.getParcelable("CURRENT_MONTH_KEY");
    }

    @Override // androidx.fragment.app.i
    public View P0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i10;
        int i11;
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(F(), this.f27546x0);
        this.f27539D0 = new com.google.android.material.datepicker.c(contextThemeWrapper);
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(contextThemeWrapper);
        n nVarY = this.f27548z0.y();
        if (com.google.android.material.datepicker.k.P2(contextThemeWrapper)) {
            i10 = p243p8.h.f42698p;
            i11 = 1;
        } else {
            i10 = p243p8.h.f42696n;
            i11 = 0;
        }
        View viewInflate = layoutInflaterCloneInContext.inflate(i10, viewGroup, false);
        viewInflate.setMinimumHeight(A2(P1()));
        GridView gridView = (GridView) viewInflate.findViewById(p243p8.f.f42677x);
        C1382f0.n0(gridView, new c());
        int iT = this.f27548z0.t();
        gridView.setAdapter((ListAdapter) (iT > 0 ? new com.google.android.material.datepicker.h(iT) : new com.google.android.material.datepicker.h()));
        gridView.setNumColumns(nVarY.f27619w);
        gridView.setEnabled(false);
        this.f27541F0 = (RecyclerView) viewInflate.findViewById(p243p8.f.f42628A);
        this.f27541F0.setLayoutManager(new d(F(), i11, false, i11));
        this.f27541F0.setTag(f27532K0);
        p pVar = new p(contextThemeWrapper, this.f27547y0, this.f27548z0, this.f27536A0, new e());
        this.f27541F0.setAdapter(pVar);
        int integer = contextThemeWrapper.getResources().getInteger(p243p8.g.f42682c);
        RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(p243p8.f.f42629B);
        this.f27540E0 = recyclerView;
        if (recyclerView != null) {
            recyclerView.setHasFixedSize(true);
            this.f27540E0.setLayoutManager(new GridLayoutManager((Context) contextThemeWrapper, integer, 1, false));
            this.f27540E0.setAdapter(new v(this));
            this.f27540E0.h(u2());
        }
        if (viewInflate.findViewById(p243p8.f.f42671r) != null) {
            t2(viewInflate, pVar);
        }
        if (!com.google.android.material.datepicker.k.P2(contextThemeWrapper)) {
            new androidx.recyclerview.widget.j().b(this.f27541F0);
        }
        this.f27541F0.n1(pVar.y(this.f27537B0));
        G2();
        return viewInflate;
    }

    @Override // androidx.fragment.app.i
    public void h1(Bundle bundle) {
        super.h1(bundle);
        bundle.putInt("THEME_RES_ID_KEY", this.f27546x0);
        bundle.putParcelable("GRID_SELECTOR_KEY", this.f27547y0);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.f27548z0);
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", this.f27536A0);
        bundle.putParcelable("CURRENT_MONTH_KEY", this.f27537B0);
    }

    @Override // com.google.android.material.datepicker.r
    public boolean k2(q<S> qVar) {
        return super.k2(qVar);
    }

    com.google.android.material.datepicker.a v2() {
        return this.f27548z0;
    }

    com.google.android.material.datepicker.c w2() {
        return this.f27539D0;
    }

    n x2() {
        return this.f27537B0;
    }

    public com.google.android.material.datepicker.d<S> y2() {
        return this.f27547y0;
    }
}
