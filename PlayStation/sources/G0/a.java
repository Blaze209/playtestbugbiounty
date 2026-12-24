package G0;

import android.content.Context;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.DataSetObserver;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.Filterable;

/* JADX INFO: compiled from: CursorAdapter.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class a extends BaseAdapter implements Filterable, G0.b.a {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    protected G0.b f2673A;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    protected boolean f2674q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    protected boolean f2675u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    protected Cursor f2676v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    protected Context f2677w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    protected int f2678x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    protected C0038a f2679y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    protected DataSetObserver f2680z;

    /* JADX INFO: renamed from: G0.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CursorAdapter.java */
    private class C0038a extends ContentObserver {
        C0038a() {
            super(new Handler());
        }

        @Override // android.database.ContentObserver
        public boolean deliverSelfNotifications() {
            return true;
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z10) {
            a.this.i();
        }
    }

    /* JADX INFO: compiled from: CursorAdapter.java */
    private class b extends DataSetObserver {
        b() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            a aVar = a.this;
            aVar.f2674q = true;
            aVar.notifyDataSetChanged();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            a aVar = a.this;
            aVar.f2674q = false;
            aVar.notifyDataSetInvalidated();
        }
    }

    public a(Context context, Cursor cursor, boolean z10) {
        f(context, cursor, z10 ? 1 : 2);
    }

    @Override // G0.b.a
    public void a(Cursor cursor) {
        Cursor cursorJ = j(cursor);
        if (cursorJ != null) {
            cursorJ.close();
        }
    }

    @Override // G0.b.a
    public Cursor b() {
        return this.f2676v;
    }

    @Override // G0.b.a
    public abstract CharSequence c(Cursor cursor);

    public abstract void e(View view, Context context, Cursor cursor);

    void f(Context context, Cursor cursor, int i10) {
        if ((i10 & 1) == 1) {
            i10 |= 2;
            this.f2675u = true;
        } else {
            this.f2675u = false;
        }
        boolean z10 = cursor != null;
        this.f2676v = cursor;
        this.f2674q = z10;
        this.f2677w = context;
        this.f2678x = z10 ? cursor.getColumnIndexOrThrow("_id") : -1;
        if ((i10 & 2) == 2) {
            this.f2679y = new C0038a();
            this.f2680z = new b();
        } else {
            this.f2679y = null;
            this.f2680z = null;
        }
        if (z10) {
            C0038a c0038a = this.f2679y;
            if (c0038a != null) {
                cursor.registerContentObserver(c0038a);
            }
            DataSetObserver dataSetObserver = this.f2680z;
            if (dataSetObserver != null) {
                cursor.registerDataSetObserver(dataSetObserver);
            }
        }
    }

    public abstract View g(Context context, Cursor cursor, ViewGroup viewGroup);

    @Override // android.widget.Adapter
    public int getCount() {
        Cursor cursor;
        if (!this.f2674q || (cursor = this.f2676v) == null) {
            return 0;
        }
        return cursor.getCount();
    }

    @Override // android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i10, View view, ViewGroup viewGroup) {
        if (!this.f2674q) {
            return null;
        }
        this.f2676v.moveToPosition(i10);
        if (view == null) {
            view = g(this.f2677w, this.f2676v, viewGroup);
        }
        e(view, this.f2677w, this.f2676v);
        return view;
    }

    @Override // android.widget.Filterable
    public Filter getFilter() {
        if (this.f2673A == null) {
            this.f2673A = new G0.b(this);
        }
        return this.f2673A;
    }

    @Override // android.widget.Adapter
    public Object getItem(int i10) {
        Cursor cursor;
        if (!this.f2674q || (cursor = this.f2676v) == null) {
            return null;
        }
        cursor.moveToPosition(i10);
        return this.f2676v;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i10) {
        Cursor cursor;
        if (this.f2674q && (cursor = this.f2676v) != null && cursor.moveToPosition(i10)) {
            return this.f2676v.getLong(this.f2678x);
        }
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int i10, View view, ViewGroup viewGroup) {
        if (!this.f2674q) {
            throw new IllegalStateException("this should only be called when the cursor is valid");
        }
        if (this.f2676v.moveToPosition(i10)) {
            if (view == null) {
                view = h(this.f2677w, this.f2676v, viewGroup);
            }
            e(view, this.f2677w, this.f2676v);
            return view;
        }
        throw new IllegalStateException("couldn't move cursor to position " + i10);
    }

    public abstract View h(Context context, Cursor cursor, ViewGroup viewGroup);

    protected void i() {
        Cursor cursor;
        if (!this.f2675u || (cursor = this.f2676v) == null || cursor.isClosed()) {
            return;
        }
        this.f2674q = this.f2676v.requery();
    }

    public Cursor j(Cursor cursor) {
        Cursor cursor2 = this.f2676v;
        if (cursor == cursor2) {
            return null;
        }
        if (cursor2 != null) {
            C0038a c0038a = this.f2679y;
            if (c0038a != null) {
                cursor2.unregisterContentObserver(c0038a);
            }
            DataSetObserver dataSetObserver = this.f2680z;
            if (dataSetObserver != null) {
                cursor2.unregisterDataSetObserver(dataSetObserver);
            }
        }
        this.f2676v = cursor;
        if (cursor != null) {
            C0038a c0038a2 = this.f2679y;
            if (c0038a2 != null) {
                cursor.registerContentObserver(c0038a2);
            }
            DataSetObserver dataSetObserver2 = this.f2680z;
            if (dataSetObserver2 != null) {
                cursor.registerDataSetObserver(dataSetObserver2);
            }
            this.f2678x = cursor.getColumnIndexOrThrow("_id");
            this.f2674q = true;
            notifyDataSetChanged();
        } else {
            this.f2678x = -1;
            this.f2674q = false;
            notifyDataSetInvalidated();
        }
        return cursor2;
    }
}
