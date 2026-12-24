package androidx.appcompat.view.menu;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.ListAdapter;
import java.util.ArrayList;

/* JADX INFO: compiled from: ListMenuPresenter.java */
/* JADX INFO: loaded from: classes.dex */
public class c implements j, AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private j.a f14123A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    a f14124B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private int f14125C;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    Context f14126q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    LayoutInflater f14127u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    e f14128v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    ExpandedMenuView f14129w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    int f14130x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    int f14131y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    int f14132z;

    /* JADX INFO: compiled from: ListMenuPresenter.java */
    private class a extends BaseAdapter {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private int f14133q = -1;

        public a() {
            a();
        }

        void a() {
            g gVarX = c.this.f14128v.x();
            if (gVarX != null) {
                ArrayList<g> arrayListB = c.this.f14128v.B();
                int size = arrayListB.size();
                for (int i10 = 0; i10 < size; i10++) {
                    if (arrayListB.get(i10) == gVarX) {
                        this.f14133q = i10;
                        return;
                    }
                }
            }
            this.f14133q = -1;
        }

        @Override // android.widget.Adapter
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public g getItem(int i10) {
            ArrayList<g> arrayListB = c.this.f14128v.B();
            int i11 = i10 + c.this.f14130x;
            int i12 = this.f14133q;
            if (i12 >= 0 && i11 >= i12) {
                i11++;
            }
            return arrayListB.get(i11);
        }

        @Override // android.widget.Adapter
        public int getCount() {
            int size = c.this.f14128v.B().size() - c.this.f14130x;
            return this.f14133q < 0 ? size : size - 1;
        }

        @Override // android.widget.Adapter
        public long getItemId(int i10) {
            return i10;
        }

        @Override // android.widget.Adapter
        public View getView(int i10, View view, ViewGroup viewGroup) {
            if (view == null) {
                c cVar = c.this;
                view = cVar.f14127u.inflate(cVar.f14132z, viewGroup, false);
            }
            ((k.a) view).e(getItem(i10), 0);
            return view;
        }

        @Override // android.widget.BaseAdapter
        public void notifyDataSetChanged() {
            a();
            super.notifyDataSetChanged();
        }
    }

    public c(Context context, int i10) {
        this(i10, 0);
        this.f14126q = context;
        this.f14127u = LayoutInflater.from(context);
    }

    public ListAdapter a() {
        if (this.f14124B == null) {
            this.f14124B = new a();
        }
        return this.f14124B;
    }

    public k b(ViewGroup viewGroup) {
        if (this.f14129w == null) {
            this.f14129w = (ExpandedMenuView) this.f14127u.inflate(p067e.g.f31387g, viewGroup, false);
            if (this.f14124B == null) {
                this.f14124B = new a();
            }
            this.f14129w.setAdapter((ListAdapter) this.f14124B);
            this.f14129w.setOnItemClickListener(this);
        }
        return this.f14129w;
    }

    @Override // androidx.appcompat.view.menu.j
    public void c(e eVar, boolean z10) {
        j.a aVar = this.f14123A;
        if (aVar != null) {
            aVar.c(eVar, z10);
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public void d(boolean z10) {
        a aVar = this.f14124B;
        if (aVar != null) {
            aVar.notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public boolean e() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.j
    public boolean f(e eVar, g gVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.j
    public boolean g(e eVar, g gVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.j
    public int getId() {
        return this.f14125C;
    }

    @Override // androidx.appcompat.view.menu.j
    public void h(j.a aVar) {
        this.f14123A = aVar;
    }

    @Override // androidx.appcompat.view.menu.j
    public void i(Context context, e eVar) {
        if (this.f14131y != 0) {
            ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, this.f14131y);
            this.f14126q = contextThemeWrapper;
            this.f14127u = LayoutInflater.from(contextThemeWrapper);
        } else if (this.f14126q != null) {
            this.f14126q = context;
            if (this.f14127u == null) {
                this.f14127u = LayoutInflater.from(context);
            }
        }
        this.f14128v = eVar;
        a aVar = this.f14124B;
        if (aVar != null) {
            aVar.notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public void j(Parcelable parcelable) {
        k((Bundle) parcelable);
    }

    public void k(Bundle bundle) {
        SparseArray<Parcelable> sparseParcelableArray = bundle.getSparseParcelableArray("android:menu:list");
        if (sparseParcelableArray != null) {
            this.f14129w.restoreHierarchyState(sparseParcelableArray);
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public boolean l(m mVar) {
        if (!mVar.hasVisibleItems()) {
            return false;
        }
        new f(mVar).b(null);
        j.a aVar = this.f14123A;
        if (aVar == null) {
            return true;
        }
        aVar.d(mVar);
        return true;
    }

    @Override // androidx.appcompat.view.menu.j
    public Parcelable m() {
        if (this.f14129w == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        n(bundle);
        return bundle;
    }

    public void n(Bundle bundle) {
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        ExpandedMenuView expandedMenuView = this.f14129w;
        if (expandedMenuView != null) {
            expandedMenuView.saveHierarchyState(sparseArray);
        }
        bundle.putSparseParcelableArray("android:menu:list", sparseArray);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i10, long j10) {
        this.f14128v.P(this.f14124B.getItem(i10), this, 0);
    }

    public c(int i10, int i11) {
        this.f14132z = i10;
        this.f14131y = i11;
    }
}
