package com.google.android.material.datepicker;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.util.Collection;

/* JADX INFO: compiled from: DateSelector.java */
/* JADX INFO: loaded from: classes2.dex */
public interface d<S> extends Parcelable {
    String e(Context context);

    Collection<p340w0.c<Long, Long>> f();

    View j(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle, a aVar, q<S> qVar);

    String k(Context context);

    int l(Context context);

    boolean n();

    Collection<Long> o();

    S q();

    void v(long j10);
}
