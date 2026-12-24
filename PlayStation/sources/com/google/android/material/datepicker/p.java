package com.google.android.material.datepicker;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.core.view.C1382f0;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: MonthsPagerAdapter.java */
/* JADX INFO: loaded from: classes2.dex */
class p extends RecyclerView.h<b> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.material.datepicker.a f27631d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final d<?> f27632e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final g f27633f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final i.m f27634g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f27635h;

    /* JADX INFO: compiled from: MonthsPagerAdapter.java */
    class a implements AdapterView.OnItemClickListener {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ MaterialCalendarGridView f27636q;

        a(MaterialCalendarGridView materialCalendarGridView) {
            this.f27636q = materialCalendarGridView;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i10, long j10) {
            if (this.f27636q.getAdapter().r(i10)) {
                p.this.f27634g.a(this.f27636q.getAdapter().getItem(i10).longValue());
            }
        }
    }

    /* JADX INFO: compiled from: MonthsPagerAdapter.java */
    public static class b extends RecyclerView.F {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final TextView f27638u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final MaterialCalendarGridView f27639v;

        b(LinearLayout linearLayout, boolean z10) {
            super(linearLayout);
            TextView textView = (TextView) linearLayout.findViewById(p243p8.f.f42674u);
            this.f27638u = textView;
            C1382f0.o0(textView, true);
            this.f27639v = (MaterialCalendarGridView) linearLayout.findViewById(p243p8.f.f42670q);
            if (z10) {
                return;
            }
            textView.setVisibility(8);
        }
    }

    p(Context context, d<?> dVar, com.google.android.material.datepicker.a aVar, g gVar, i.m mVar) {
        n nVarY = aVar.y();
        n nVarS = aVar.s();
        n nVarX = aVar.x();
        if (nVarY.compareTo(nVarX) > 0) {
            throw new IllegalArgumentException("firstPage cannot be after currentPage");
        }
        if (nVarX.compareTo(nVarS) > 0) {
            throw new IllegalArgumentException("currentPage cannot be after lastPage");
        }
        this.f27635h = (o.f27624z * i.z2(context)) + (k.P2(context) ? i.z2(context) : 0);
        this.f27631d = aVar;
        this.f27632e = dVar;
        this.f27633f = gVar;
        this.f27634g = mVar;
        t(true);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public b m(ViewGroup viewGroup, int i10) {
        LinearLayout linearLayout = (LinearLayout) LayoutInflater.from(viewGroup.getContext()).inflate(p243p8.h.f42697o, viewGroup, false);
        if (!k.P2(viewGroup.getContext())) {
            return new b(linearLayout, false);
        }
        linearLayout.setLayoutParams(new RecyclerView.q(-1, this.f27635h));
        return new b(linearLayout, true);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public int d() {
        return this.f27631d.w();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public long e(int i10) {
        return this.f27631d.y().C(i10).B();
    }

    n w(int i10) {
        return this.f27631d.y().C(i10);
    }

    CharSequence x(int i10) {
        return w(i10).A();
    }

    int y(n nVar) {
        return this.f27631d.y().D(nVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public void k(b bVar, int i10) {
        n nVarC = this.f27631d.y().C(i10);
        bVar.f27638u.setText(nVarC.A());
        MaterialCalendarGridView materialCalendarGridView = (MaterialCalendarGridView) bVar.f27639v.findViewById(p243p8.f.f42670q);
        if (materialCalendarGridView.getAdapter() == null || !nVarC.equals(materialCalendarGridView.getAdapter().f27625q)) {
            o oVar = new o(nVarC, this.f27632e, this.f27631d, this.f27633f);
            materialCalendarGridView.setNumColumns(nVarC.f27619w);
            materialCalendarGridView.setAdapter((ListAdapter) oVar);
        } else {
            materialCalendarGridView.invalidate();
            materialCalendarGridView.getAdapter().q(materialCalendarGridView);
        }
        materialCalendarGridView.setOnItemClickListener(new a(materialCalendarGridView));
    }
}
