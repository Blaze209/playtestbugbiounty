package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.core.view.C1371a;
import androidx.core.view.C1382f0;
import java.util.Map;
import java.util.WeakHashMap;
import p355x0.v;
import p355x0.w;

/* JADX INFO: compiled from: RecyclerViewAccessibilityDelegate.java */
/* JADX INFO: loaded from: classes.dex */
public class k extends C1371a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final RecyclerView f20719d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final a f20720e;

    /* JADX INFO: compiled from: RecyclerViewAccessibilityDelegate.java */
    public static class a extends C1371a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final k f20721d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Map<View, C1371a> f20722e = new WeakHashMap();

        public a(k kVar) {
            this.f20721d = kVar;
        }

        @Override // androidx.core.view.C1371a
        public boolean a(View view, AccessibilityEvent accessibilityEvent) {
            C1371a c1371a = this.f20722e.get(view);
            return c1371a != null ? c1371a.a(view, accessibilityEvent) : super.a(view, accessibilityEvent);
        }

        @Override // androidx.core.view.C1371a
        public w b(View view) {
            C1371a c1371a = this.f20722e.get(view);
            return c1371a != null ? c1371a.b(view) : super.b(view);
        }

        @Override // androidx.core.view.C1371a
        public void f(View view, AccessibilityEvent accessibilityEvent) {
            C1371a c1371a = this.f20722e.get(view);
            if (c1371a != null) {
                c1371a.f(view, accessibilityEvent);
            } else {
                super.f(view, accessibilityEvent);
            }
        }

        @Override // androidx.core.view.C1371a
        public void g(@SuppressLint({"InvalidNullabilityOverride"}) View view, @SuppressLint({"InvalidNullabilityOverride"}) v vVar) {
            if (this.f20721d.o() || this.f20721d.f20719d.getLayoutManager() == null) {
                super.g(view, vVar);
                return;
            }
            this.f20721d.f20719d.getLayoutManager().S0(view, vVar);
            C1371a c1371a = this.f20722e.get(view);
            if (c1371a != null) {
                c1371a.g(view, vVar);
            } else {
                super.g(view, vVar);
            }
        }

        @Override // androidx.core.view.C1371a
        public void h(View view, AccessibilityEvent accessibilityEvent) {
            C1371a c1371a = this.f20722e.get(view);
            if (c1371a != null) {
                c1371a.h(view, accessibilityEvent);
            } else {
                super.h(view, accessibilityEvent);
            }
        }

        @Override // androidx.core.view.C1371a
        public boolean i(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            C1371a c1371a = this.f20722e.get(viewGroup);
            return c1371a != null ? c1371a.i(viewGroup, view, accessibilityEvent) : super.i(viewGroup, view, accessibilityEvent);
        }

        @Override // androidx.core.view.C1371a
        public boolean j(@SuppressLint({"InvalidNullabilityOverride"}) View view, int i10, @SuppressLint({"InvalidNullabilityOverride"}) Bundle bundle) {
            if (this.f20721d.o() || this.f20721d.f20719d.getLayoutManager() == null) {
                return super.j(view, i10, bundle);
            }
            C1371a c1371a = this.f20722e.get(view);
            if (c1371a != null) {
                if (c1371a.j(view, i10, bundle)) {
                    return true;
                }
            } else if (super.j(view, i10, bundle)) {
                return true;
            }
            return this.f20721d.f20719d.getLayoutManager().m1(view, i10, bundle);
        }

        @Override // androidx.core.view.C1371a
        public void l(View view, int i10) {
            C1371a c1371a = this.f20722e.get(view);
            if (c1371a != null) {
                c1371a.l(view, i10);
            } else {
                super.l(view, i10);
            }
        }

        @Override // androidx.core.view.C1371a
        public void m(View view, AccessibilityEvent accessibilityEvent) {
            C1371a c1371a = this.f20722e.get(view);
            if (c1371a != null) {
                c1371a.m(view, accessibilityEvent);
            } else {
                super.m(view, accessibilityEvent);
            }
        }

        C1371a n(View view) {
            return this.f20722e.remove(view);
        }

        void o(View view) {
            C1371a c1371aL = C1382f0.l(view);
            if (c1371aL == null || c1371aL == this) {
                return;
            }
            this.f20722e.put(view, c1371aL);
        }
    }

    public k(RecyclerView recyclerView) {
        this.f20719d = recyclerView;
        C1371a c1371aN = n();
        if (c1371aN == null || !(c1371aN instanceof a)) {
            this.f20720e = new a(this);
        } else {
            this.f20720e = (a) c1371aN;
        }
    }

    @Override // androidx.core.view.C1371a
    public void f(@SuppressLint({"InvalidNullabilityOverride"}) View view, @SuppressLint({"InvalidNullabilityOverride"}) AccessibilityEvent accessibilityEvent) {
        super.f(view, accessibilityEvent);
        if (!(view instanceof RecyclerView) || o()) {
            return;
        }
        RecyclerView recyclerView = (RecyclerView) view;
        if (recyclerView.getLayoutManager() != null) {
            recyclerView.getLayoutManager().O0(accessibilityEvent);
        }
    }

    @Override // androidx.core.view.C1371a
    public void g(@SuppressLint({"InvalidNullabilityOverride"}) View view, @SuppressLint({"InvalidNullabilityOverride"}) v vVar) {
        super.g(view, vVar);
        if (o() || this.f20719d.getLayoutManager() == null) {
            return;
        }
        this.f20719d.getLayoutManager().R0(vVar);
    }

    @Override // androidx.core.view.C1371a
    public boolean j(@SuppressLint({"InvalidNullabilityOverride"}) View view, int i10, @SuppressLint({"InvalidNullabilityOverride"}) Bundle bundle) {
        if (super.j(view, i10, bundle)) {
            return true;
        }
        if (o() || this.f20719d.getLayoutManager() == null) {
            return false;
        }
        return this.f20719d.getLayoutManager().k1(i10, bundle);
    }

    public C1371a n() {
        return this.f20720e;
    }

    boolean o() {
        return this.f20719d.p0();
    }
}
