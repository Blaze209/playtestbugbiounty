package com.google.android.material.datepicker;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Calendar;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: compiled from: YearGridAdapter.java */
/* JADX INFO: loaded from: classes2.dex */
class v extends RecyclerView.h<b> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final i<?> f27646d;

    /* JADX INFO: compiled from: YearGridAdapter.java */
    class a implements View.OnClickListener {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ int f27647q;

        a(int i10) {
            this.f27647q = i10;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            v.this.f27646d.E2(v.this.f27646d.v2().p(n.p(this.f27647q, v.this.f27646d.x2().f27617u)));
            v.this.f27646d.F2(i.l.DAY);
        }
    }

    /* JADX INFO: compiled from: YearGridAdapter.java */
    public static class b extends RecyclerView.F {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final TextView f27649u;

        b(TextView textView) {
            super(textView);
            this.f27649u = textView;
        }
    }

    v(i<?> iVar) {
        this.f27646d = iVar;
    }

    private View.OnClickListener w(int i10) {
        return new a(i10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public b m(ViewGroup viewGroup, int i10) {
        return new b((TextView) LayoutInflater.from(viewGroup.getContext()).inflate(p243p8.h.f42699q, viewGroup, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public int d() {
        return this.f27646d.v2().z();
    }

    int x(int i10) {
        return i10 - this.f27646d.v2().y().f27618v;
    }

    int y(int i10) {
        return this.f27646d.v2().y().f27618v + i10;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public void k(b bVar, int i10) {
        int iY = y(i10);
        bVar.f27649u.setText(String.format(Locale.getDefault(), "%d", Integer.valueOf(iY)));
        TextView textView = bVar.f27649u;
        textView.setContentDescription(e.e(textView.getContext(), iY));
        c cVarW2 = this.f27646d.w2();
        Calendar calendarG = u.g();
        com.google.android.material.datepicker.b bVar2 = calendarG.get(1) == iY ? cVarW2.f27524f : cVarW2.f27522d;
        Iterator<Long> it = this.f27646d.y2().o().iterator();
        while (it.hasNext()) {
            calendarG.setTimeInMillis(it.next().longValue());
            if (calendarG.get(1) == iY) {
                bVar2 = cVarW2.f27523e;
            }
        }
        bVar2.d(bVar.f27649u);
        bVar.f27649u.setOnClickListener(w(iY));
    }
}
