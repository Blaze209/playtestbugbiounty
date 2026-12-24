package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: MonthAdapter.java */
/* JADX INFO: loaded from: classes2.dex */
class o extends BaseAdapter {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final n f27625q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    final d<?> f27626u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private Collection<Long> f27627v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    c f27628w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    final a f27629x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    final g f27630y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    static final int f27624z = u.i().getMaximum(4);

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static final int f27623A = (u.i().getMaximum(5) + u.i().getMaximum(7)) - 1;

    o(n nVar, d<?> dVar, a aVar, g gVar) {
        this.f27625q = nVar;
        this.f27626u = dVar;
        this.f27629x = aVar;
        this.f27630y = gVar;
        this.f27627v = dVar.o();
    }

    private String c(Context context, long j10) {
        return e.a(context, j10, l(j10), k(j10), g(j10));
    }

    private void f(Context context) {
        if (this.f27628w == null) {
            this.f27628w = new c(context);
        }
    }

    private boolean j(long j10) {
        Iterator<Long> it = this.f27626u.o().iterator();
        while (it.hasNext()) {
            if (u.a(j10) == u.a(it.next().longValue())) {
                return true;
            }
        }
        return false;
    }

    private boolean l(long j10) {
        return u.g().getTimeInMillis() == j10;
    }

    private void o(TextView textView, long j10, int i10) {
        boolean z10;
        b bVar;
        b bVar2;
        if (textView == null) {
            return;
        }
        Context context = textView.getContext();
        String strC = c(context, j10);
        textView.setContentDescription(strC);
        boolean zM = this.f27629x.r().m(j10);
        if (zM) {
            textView.setEnabled(true);
            boolean zJ = j(j10);
            textView.setSelected(zJ);
            if (zJ) {
                bVar2 = this.f27628w.f27520b;
            } else {
                bVar2 = l(j10) ? this.f27628w.f27521c : this.f27628w.f27519a;
            }
            bVar = bVar2;
            z10 = zJ;
        } else {
            textView.setEnabled(false);
            z10 = false;
            bVar = this.f27628w.f27525g;
        }
        g gVar = this.f27630y;
        if (gVar == null || i10 == -1) {
            bVar.d(textView);
            return;
        }
        n nVar = this.f27625q;
        int i11 = nVar.f27618v;
        int i12 = nVar.f27617u;
        ColorStateList colorStateListA = gVar.a(context, i11, i12, i10, zM, z10);
        boolean z11 = z10;
        bVar.e(textView, colorStateListA, this.f27630y.r(context, i11, i12, i10, zM, z11));
        Drawable drawableC = this.f27630y.c(context, i11, i12, i10, zM, z11);
        Drawable drawableI = this.f27630y.i(context, i11, i12, i10, zM, z11);
        Drawable drawableG = this.f27630y.g(context, i11, i12, i10, zM, z11);
        boolean z12 = z10;
        textView.setCompoundDrawables(drawableC, drawableI, drawableG, this.f27630y.b(context, i11, i12, i10, zM, z12));
        textView.setContentDescription(this.f27630y.p(context, i11, i12, i10, zM, z12, strC));
    }

    private void p(MaterialCalendarGridView materialCalendarGridView, long j10) {
        if (n.t(j10).equals(this.f27625q)) {
            int iZ = this.f27625q.z(j10);
            o((TextView) materialCalendarGridView.getChildAt(materialCalendarGridView.getAdapter().a(iZ) - materialCalendarGridView.getFirstVisiblePosition()), j10, iZ);
        }
    }

    int a(int i10) {
        return b() + (i10 - 1);
    }

    int b() {
        return this.f27625q.x(this.f27629x.t());
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public Long getItem(int i10) {
        if (i10 < b() || i10 > m()) {
            return null;
        }
        return Long.valueOf(this.f27625q.y(n(i10)));
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0054  */
    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public TextView getView(int i10, View view, ViewGroup viewGroup) {
        int i11;
        f(viewGroup.getContext());
        TextView textView = (TextView) view;
        if (view == null) {
            textView = (TextView) LayoutInflater.from(viewGroup.getContext()).inflate(p243p8.h.f42694l, viewGroup, false);
        }
        int iB = i10 - b();
        if (iB >= 0) {
            n nVar = this.f27625q;
            if (iB >= nVar.f27620x) {
                textView.setVisibility(8);
                textView.setEnabled(false);
                i11 = -1;
            } else {
                i11 = iB + 1;
                textView.setTag(nVar);
                textView.setText(String.format(textView.getResources().getConfiguration().locale, "%d", Integer.valueOf(i11)));
                textView.setVisibility(0);
                textView.setEnabled(true);
            }
        } else {
            textView.setVisibility(8);
            textView.setEnabled(false);
            i11 = -1;
        }
        Long item = getItem(i10);
        if (item == null) {
            return textView;
        }
        o(textView, item.longValue(), i11);
        return textView;
    }

    boolean g(long j10) {
        Iterator<p340w0.c<Long, Long>> it = this.f27626u.f().iterator();
        while (it.hasNext()) {
            Long l10 = it.next().f47943b;
            if (l10 != null && l10.longValue() == j10) {
                return true;
            }
        }
        return false;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return f27623A;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i10) {
        return i10 / this.f27625q.f27619w;
    }

    boolean h(int i10) {
        return i10 % this.f27625q.f27619w == 0;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public boolean hasStableIds() {
        return true;
    }

    boolean i(int i10) {
        return (i10 + 1) % this.f27625q.f27619w == 0;
    }

    boolean k(long j10) {
        Iterator<p340w0.c<Long, Long>> it = this.f27626u.f().iterator();
        while (it.hasNext()) {
            Long l10 = it.next().f47942a;
            if (l10 != null && l10.longValue() == j10) {
                return true;
            }
        }
        return false;
    }

    int m() {
        return (b() + this.f27625q.f27620x) - 1;
    }

    int n(int i10) {
        return (i10 - b()) + 1;
    }

    public void q(MaterialCalendarGridView materialCalendarGridView) {
        Iterator<Long> it = this.f27627v.iterator();
        while (it.hasNext()) {
            p(materialCalendarGridView, it.next().longValue());
        }
        d<?> dVar = this.f27626u;
        if (dVar != null) {
            Iterator<Long> it2 = dVar.o().iterator();
            while (it2.hasNext()) {
                p(materialCalendarGridView, it2.next().longValue());
            }
            this.f27627v = this.f27626u.o();
        }
    }

    boolean r(int i10) {
        return i10 >= b() && i10 <= m();
    }
}
