package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import android.view.View;

/* JADX INFO: compiled from: SimpleItemAnimator.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class m extends RecyclerView.m {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    boolean f20723g = true;

    @SuppressLint({"UnknownNullness"})
    public final void A(RecyclerView.F f10) {
        I(f10);
        h(f10);
    }

    @SuppressLint({"UnknownNullness"})
    public final void B(RecyclerView.F f10) {
        J(f10);
    }

    @SuppressLint({"UnknownNullness"})
    public final void C(RecyclerView.F f10, boolean z10) {
        K(f10, z10);
        h(f10);
    }

    @SuppressLint({"UnknownNullness"})
    public final void D(RecyclerView.F f10, boolean z10) {
        L(f10, z10);
    }

    @SuppressLint({"UnknownNullness"})
    public final void E(RecyclerView.F f10) {
        M(f10);
        h(f10);
    }

    @SuppressLint({"UnknownNullness"})
    public final void F(RecyclerView.F f10) {
        N(f10);
    }

    @SuppressLint({"UnknownNullness"})
    public final void G(RecyclerView.F f10) {
        O(f10);
        h(f10);
    }

    @SuppressLint({"UnknownNullness"})
    public final void H(RecyclerView.F f10) {
        P(f10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public boolean a(RecyclerView.F f10, RecyclerView.m.c cVar, RecyclerView.m.c cVar2) {
        int i10;
        int i11;
        return (cVar == null || ((i10 = cVar.f20470a) == (i11 = cVar2.f20470a) && cVar.f20471b == cVar2.f20471b)) ? w(f10) : y(f10, i10, cVar.f20471b, i11, cVar2.f20471b);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public boolean b(RecyclerView.F f10, RecyclerView.F f11, RecyclerView.m.c cVar, RecyclerView.m.c cVar2) {
        int i10;
        int i11;
        int i12 = cVar.f20470a;
        int i13 = cVar.f20471b;
        if (f11.J()) {
            int i14 = cVar.f20470a;
            i11 = cVar.f20471b;
            i10 = i14;
        } else {
            i10 = cVar2.f20470a;
            i11 = cVar2.f20471b;
        }
        return x(f10, f11, i12, i13, i10, i11);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public boolean c(RecyclerView.F f10, RecyclerView.m.c cVar, RecyclerView.m.c cVar2) {
        int i10 = cVar.f20470a;
        int i11 = cVar.f20471b;
        View view = f10.f20432a;
        int left = cVar2 == null ? view.getLeft() : cVar2.f20470a;
        int top = cVar2 == null ? view.getTop() : cVar2.f20471b;
        if (f10.v() || (i10 == left && i11 == top)) {
            return z(f10);
        }
        view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
        return y(f10, i10, i11, left, top);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public boolean d(RecyclerView.F f10, RecyclerView.m.c cVar, RecyclerView.m.c cVar2) {
        int i10 = cVar.f20470a;
        int i11 = cVar2.f20470a;
        if (i10 != i11 || cVar.f20471b != cVar2.f20471b) {
            return y(f10, i10, cVar.f20471b, i11, cVar2.f20471b);
        }
        E(f10);
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public boolean f(RecyclerView.F f10) {
        return !this.f20723g || f10.t();
    }

    @SuppressLint({"UnknownNullness"})
    public abstract boolean w(RecyclerView.F f10);

    @SuppressLint({"UnknownNullness"})
    public abstract boolean x(RecyclerView.F f10, RecyclerView.F f11, int i10, int i11, int i12, int i13);

    @SuppressLint({"UnknownNullness"})
    public abstract boolean y(RecyclerView.F f10, int i10, int i11, int i12, int i13);

    @SuppressLint({"UnknownNullness"})
    public abstract boolean z(RecyclerView.F f10);

    @SuppressLint({"UnknownNullness"})
    public void I(RecyclerView.F f10) {
    }

    @SuppressLint({"UnknownNullness"})
    public void J(RecyclerView.F f10) {
    }

    @SuppressLint({"UnknownNullness"})
    public void M(RecyclerView.F f10) {
    }

    @SuppressLint({"UnknownNullness"})
    public void N(RecyclerView.F f10) {
    }

    @SuppressLint({"UnknownNullness"})
    public void O(RecyclerView.F f10) {
    }

    @SuppressLint({"UnknownNullness"})
    public void P(RecyclerView.F f10) {
    }

    @SuppressLint({"UnknownNullness"})
    public void K(RecyclerView.F f10, boolean z10) {
    }

    @SuppressLint({"UnknownNullness"})
    public void L(RecyclerView.F f10, boolean z10) {
    }
}
