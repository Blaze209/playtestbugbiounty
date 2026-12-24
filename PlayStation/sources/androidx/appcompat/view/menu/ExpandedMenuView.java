package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import androidx.appcompat.widget.h0;

/* JADX INFO: loaded from: classes.dex */
public final class ExpandedMenuView extends ListView implements e.b, k, AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final int[] f14056v = {R.attr.background, R.attr.divider};

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private e f14057q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f14058u;

    public ExpandedMenuView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.listViewStyle);
    }

    @Override // androidx.appcompat.view.menu.e.b
    public boolean a(g gVar) {
        return this.f14057q.O(gVar, 0);
    }

    @Override // androidx.appcompat.view.menu.k
    public void b(e eVar) {
        this.f14057q = eVar;
    }

    public int getWindowAnimations() {
        return this.f14058u;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setChildrenDrawingCacheEnabled(false);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i10, long j10) {
        a((g) getAdapter().getItem(i10));
    }

    public ExpandedMenuView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet);
        setOnItemClickListener(this);
        h0 h0VarV = h0.v(context, attributeSet, f14056v, i10, 0);
        if (h0VarV.s(0)) {
            setBackgroundDrawable(h0VarV.g(0));
        }
        if (h0VarV.s(1)) {
            setDivider(h0VarV.g(1));
        }
        h0VarV.x();
    }
}
