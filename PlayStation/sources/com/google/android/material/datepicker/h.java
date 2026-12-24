package com.google.android.material.datepicker;

import android.annotation.SuppressLint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import java.util.Calendar;
import java.util.Locale;

/* JADX INFO: compiled from: DaysOfWeekAdapter.java */
/* JADX INFO: loaded from: classes2.dex */
class h extends BaseAdapter {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final int f27528w = 4;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Calendar f27529q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final int f27530u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final int f27531v;

    public h() {
        Calendar calendarI = u.i();
        this.f27529q = calendarI;
        this.f27530u = calendarI.getMaximum(7);
        this.f27531v = calendarI.getFirstDayOfWeek();
    }

    private int b(int i10) {
        int i11 = i10 + this.f27531v;
        int i12 = this.f27530u;
        return i11 > i12 ? i11 - i12 : i11;
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Integer getItem(int i10) {
        if (i10 >= this.f27530u) {
            return null;
        }
        return Integer.valueOf(b(i10));
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f27530u;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i10) {
        return 0L;
    }

    @Override // android.widget.Adapter
    @SuppressLint({"WrongConstant"})
    public View getView(int i10, View view, ViewGroup viewGroup) {
        TextView textView = (TextView) view;
        if (view == null) {
            textView = (TextView) LayoutInflater.from(viewGroup.getContext()).inflate(p243p8.h.f42695m, viewGroup, false);
        }
        this.f27529q.set(7, b(i10));
        textView.setText(this.f27529q.getDisplayName(7, f27528w, textView.getResources().getConfiguration().locale));
        textView.setContentDescription(String.format(viewGroup.getContext().getString(p243p8.j.f42721q), this.f27529q.getDisplayName(7, 2, Locale.getDefault())));
        return textView;
    }

    public h(int i10) {
        Calendar calendarI = u.i();
        this.f27529q = calendarI;
        this.f27530u = calendarI.getMaximum(7);
        this.f27531v = i10;
    }
}
