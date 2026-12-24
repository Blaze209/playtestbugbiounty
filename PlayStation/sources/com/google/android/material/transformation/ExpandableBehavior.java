package com.google.android.material.transformation;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.C1382f0;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public abstract class ExpandableBehavior extends CoordinatorLayout.c<View> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f28447a;

    class a implements ViewTreeObserver.OnPreDrawListener {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ View f28448q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ int f28449u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ C8.a f28450v;

        a(View view, int i10, C8.a aVar) {
            this.f28448q = view;
            this.f28449u = i10;
            this.f28450v = aVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            this.f28448q.getViewTreeObserver().removeOnPreDrawListener(this);
            if (ExpandableBehavior.this.f28447a == this.f28449u) {
                ExpandableBehavior expandableBehavior = ExpandableBehavior.this;
                C8.a aVar = this.f28450v;
                expandableBehavior.H((View) aVar, this.f28448q, aVar.a(), false);
            }
            return false;
        }
    }

    public ExpandableBehavior() {
        this.f28447a = 0;
    }

    private boolean F(boolean z10) {
        if (!z10) {
            return this.f28447a == 1;
        }
        int i10 = this.f28447a;
        return i10 == 0 || i10 == 2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected C8.a G(CoordinatorLayout coordinatorLayout, View view) {
        List<View> listS = coordinatorLayout.s(view);
        int size = listS.size();
        for (int i10 = 0; i10 < size; i10++) {
            View view2 = listS.get(i10);
            if (e(coordinatorLayout, view, view2)) {
                return (C8.a) view2;
            }
        }
        return null;
    }

    protected abstract boolean H(View view, View view2, boolean z10, boolean z11);

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public abstract boolean e(CoordinatorLayout coordinatorLayout, View view, View view2);

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean h(CoordinatorLayout coordinatorLayout, View view, View view2) {
        C8.a aVar = (C8.a) view2;
        if (!F(aVar.a())) {
            return false;
        }
        this.f28447a = aVar.a() ? 1 : 2;
        return H((View) aVar, view, aVar.a(), true);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean l(CoordinatorLayout coordinatorLayout, View view, int i10) {
        C8.a aVarG;
        if (C1382f0.R(view) || (aVarG = G(coordinatorLayout, view)) == null || !F(aVarG.a())) {
            return false;
        }
        int i11 = aVarG.a() ? 1 : 2;
        this.f28447a = i11;
        view.getViewTreeObserver().addOnPreDrawListener(new a(view, i11, aVarG));
        return false;
    }

    public ExpandableBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f28447a = 0;
    }
}
