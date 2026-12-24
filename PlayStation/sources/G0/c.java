package G0;

import android.content.Context;
import android.database.Cursor;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: compiled from: ResourceCursorAdapter.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class c extends a {

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private int f2684B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private int f2685C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private LayoutInflater f2686D;

    @Deprecated
    public c(Context context, int i10, Cursor cursor, boolean z10) {
        super(context, cursor, z10);
        this.f2685C = i10;
        this.f2684B = i10;
        this.f2686D = (LayoutInflater) context.getSystemService("layout_inflater");
    }

    @Override // G0.a
    public View g(Context context, Cursor cursor, ViewGroup viewGroup) {
        return this.f2686D.inflate(this.f2685C, viewGroup, false);
    }

    @Override // G0.a
    public View h(Context context, Cursor cursor, ViewGroup viewGroup) {
        return this.f2686D.inflate(this.f2684B, viewGroup, false);
    }
}
