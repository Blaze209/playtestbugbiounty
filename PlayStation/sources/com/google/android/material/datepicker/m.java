package com.google.android.material.datepicker;

import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.util.Iterator;

/* JADX INFO: compiled from: MaterialTextInputPicker.java */
/* JADX INFO: loaded from: classes2.dex */
public final class m<S> extends r<S> {

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    private int f27612x0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    private d<S> f27613y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    private com.google.android.material.datepicker.a f27614z0;

    /* JADX INFO: compiled from: MaterialTextInputPicker.java */
    class a extends q<S> {
        a() {
        }

        @Override // com.google.android.material.datepicker.q
        public void a(S s10) {
            Iterator<q<S>> it = m.this.f27640w0.iterator();
            while (it.hasNext()) {
                it.next().a(s10);
            }
        }
    }

    static <T> m<T> m2(d<T> dVar, int i10, com.google.android.material.datepicker.a aVar) {
        m<T> mVar = new m<>();
        Bundle bundle = new Bundle();
        bundle.putInt("THEME_RES_ID_KEY", i10);
        bundle.putParcelable("DATE_SELECTOR_KEY", dVar);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", aVar);
        mVar.V1(bundle);
        return mVar;
    }

    @Override // androidx.fragment.app.i
    public void L0(Bundle bundle) {
        super.L0(bundle);
        if (bundle == null) {
            bundle = D();
        }
        this.f27612x0 = bundle.getInt("THEME_RES_ID_KEY");
        this.f27613y0 = (d) bundle.getParcelable("DATE_SELECTOR_KEY");
        this.f27614z0 = (com.google.android.material.datepicker.a) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
    }

    @Override // androidx.fragment.app.i
    public View P0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return this.f27613y0.j(layoutInflater.cloneInContext(new ContextThemeWrapper(F(), this.f27612x0)), viewGroup, bundle, this.f27614z0, new a());
    }

    @Override // androidx.fragment.app.i
    public void h1(Bundle bundle) {
        super.h1(bundle);
        bundle.putInt("THEME_RES_ID_KEY", this.f27612x0);
        bundle.putParcelable("DATE_SELECTOR_KEY", this.f27613y0);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.f27614z0);
    }
}
