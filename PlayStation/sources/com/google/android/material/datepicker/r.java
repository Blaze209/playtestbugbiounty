package com.google.android.material.datepicker;

import java.util.LinkedHashSet;

/* JADX INFO: compiled from: PickerFragment.java */
/* JADX INFO: loaded from: classes2.dex */
abstract class r<S> extends androidx.fragment.app.i {

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    protected final LinkedHashSet<q<S>> f27640w0 = new LinkedHashSet<>();

    r() {
    }

    boolean k2(q<S> qVar) {
        return this.f27640w0.add(qVar);
    }

    void l2() {
        this.f27640w0.clear();
    }
}
