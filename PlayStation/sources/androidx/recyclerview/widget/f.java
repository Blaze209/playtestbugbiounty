package androidx.recyclerview.widget;

import android.view.View;

/* JADX INFO: compiled from: LayoutState.java */
/* JADX INFO: loaded from: classes.dex */
class f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f20696b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f20697c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f20698d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f20699e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    boolean f20702h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    boolean f20703i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    boolean f20695a = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f20700f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int f20701g = 0;

    f() {
    }

    boolean a(RecyclerView.B b10) {
        int i10 = this.f20697c;
        return i10 >= 0 && i10 < b10.b();
    }

    View b(RecyclerView.w wVar) {
        View viewO = wVar.o(this.f20697c);
        this.f20697c += this.f20698d;
        return viewO;
    }

    public String toString() {
        return "LayoutState{mAvailable=" + this.f20696b + ", mCurrentPosition=" + this.f20697c + ", mItemDirection=" + this.f20698d + ", mLayoutDirection=" + this.f20699e + ", mStartLine=" + this.f20700f + ", mEndLine=" + this.f20701g + '}';
    }
}
