package androidx.appcompat.view.menu;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import java.util.ArrayList;

/* JADX INFO: compiled from: MenuAdapter.java */
/* JADX INFO: loaded from: classes.dex */
public class d extends BaseAdapter {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    e f14135q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f14136u = -1;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f14137v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final boolean f14138w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final LayoutInflater f14139x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final int f14140y;

    public d(e eVar, LayoutInflater layoutInflater, boolean z10, int i10) {
        this.f14138w = z10;
        this.f14139x = layoutInflater;
        this.f14135q = eVar;
        this.f14140y = i10;
        a();
    }

    void a() {
        g gVarX = this.f14135q.x();
        if (gVarX != null) {
            ArrayList<g> arrayListB = this.f14135q.B();
            int size = arrayListB.size();
            for (int i10 = 0; i10 < size; i10++) {
                if (arrayListB.get(i10) == gVarX) {
                    this.f14136u = i10;
                    return;
                }
            }
        }
        this.f14136u = -1;
    }

    public e b() {
        return this.f14135q;
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public g getItem(int i10) {
        ArrayList<g> arrayListB = this.f14138w ? this.f14135q.B() : this.f14135q.G();
        int i11 = this.f14136u;
        if (i11 >= 0 && i10 >= i11) {
            i10++;
        }
        return arrayListB.get(i10);
    }

    public void d(boolean z10) {
        this.f14137v = z10;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        ArrayList<g> arrayListB = this.f14138w ? this.f14135q.B() : this.f14135q.G();
        return this.f14136u < 0 ? arrayListB.size() : arrayListB.size() - 1;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i10) {
        return i10;
    }

    @Override // android.widget.Adapter
    public View getView(int i10, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = this.f14139x.inflate(this.f14140y, viewGroup, false);
        }
        int groupId = getItem(i10).getGroupId();
        int i11 = i10 - 1;
        ListMenuItemView listMenuItemView = (ListMenuItemView) view;
        listMenuItemView.setGroupDividerEnabled(this.f14135q.I() && groupId != (i11 >= 0 ? getItem(i11).getGroupId() : groupId));
        k.a aVar = (k.a) view;
        if (this.f14137v) {
            listMenuItemView.setForceShowIcon(true);
        }
        aVar.e(getItem(i10), 0);
        return view;
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
