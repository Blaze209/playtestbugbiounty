package com.google.android.material.bottomnavigation;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.widget.h0;
import androidx.core.view.C1382f0;
import androidx.core.view.H0;
import com.google.android.material.internal.r;
import com.google.android.material.internal.u;
import com.google.android.material.navigation.e;
import p243p8.d;
import p243p8.k;
import p243p8.l;

/* JADX INFO: compiled from: BottomNavigationView.java */
/* JADX INFO: loaded from: classes2.dex */
public class c extends e {

    /* JADX INFO: compiled from: BottomNavigationView.java */
    class a implements u.c {
        a() {
        }

        @Override // com.google.android.material.internal.u.c
        public H0 a(View view, H0 h10, u.d dVar) {
            dVar.f27910d += h10.j();
            boolean z10 = C1382f0.z(view) == 1;
            int iK = h10.k();
            int iL = h10.l();
            dVar.f27907a += z10 ? iL : iK;
            int i10 = dVar.f27909c;
            if (!z10) {
                iK = iL;
            }
            dVar.f27909c = i10 + iK;
            dVar.a(view);
            return h10;
        }
    }

    /* JADX INFO: compiled from: BottomNavigationView.java */
    @Deprecated
    public interface b extends e.b {
    }

    /* JADX INFO: renamed from: com.google.android.material.bottomnavigation.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BottomNavigationView.java */
    @Deprecated
    public interface InterfaceC0326c extends e.c {
    }

    public c(Context context) {
        this(context, null);
    }

    private void g(Context context) {
        View view = new View(context);
        view.setBackgroundColor(androidx.core.content.b.c(context, p243p8.c.f42533a));
        view.setLayoutParams(new FrameLayout.LayoutParams(-1, getResources().getDimensionPixelSize(d.f42578g)));
        addView(view);
    }

    private void h() {
        u.b(this, new a());
    }

    private int i(int i10) {
        int suggestedMinimumHeight = getSuggestedMinimumHeight();
        if (View.MeasureSpec.getMode(i10) == 1073741824 || suggestedMinimumHeight <= 0) {
            return i10;
        }
        return View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i10), suggestedMinimumHeight + getPaddingTop() + getPaddingBottom()), 1073741824);
    }

    private boolean j() {
        return false;
    }

    @Override // com.google.android.material.navigation.e
    protected com.google.android.material.navigation.c c(Context context) {
        return new com.google.android.material.bottomnavigation.b(context);
    }

    @Override // com.google.android.material.navigation.e
    public int getMaxItemCount() {
        return 5;
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i(i11));
    }

    public void setItemHorizontalTranslationEnabled(boolean z10) {
        com.google.android.material.bottomnavigation.b bVar = (com.google.android.material.bottomnavigation.b) getMenuView();
        if (bVar.r() != z10) {
            bVar.setItemHorizontalTranslationEnabled(z10);
            getPresenter().d(false);
        }
    }

    @Deprecated
    public void setOnNavigationItemReselectedListener(b bVar) {
        setOnItemReselectedListener(bVar);
    }

    @Deprecated
    public void setOnNavigationItemSelectedListener(InterfaceC0326c interfaceC0326c) {
        setOnItemSelectedListener(interfaceC0326c);
    }

    public c(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, p243p8.b.f42505d);
    }

    public c(Context context, AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, k.f42742i);
    }

    public c(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        Context context2 = getContext();
        h0 h0VarJ = r.j(context2, attributeSet, l.f43081j0, i10, i11, new int[0]);
        setItemHorizontalTranslationEnabled(h0VarJ.a(l.f43108m0, true));
        if (h0VarJ.s(l.f43090k0)) {
            setMinimumHeight(h0VarJ.f(l.f43090k0, 0));
        }
        if (h0VarJ.a(l.f43099l0, true) && j()) {
            g(context2);
        }
        h0VarJ.x();
        h();
    }
}
