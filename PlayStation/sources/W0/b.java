package W0;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import androidx.core.os.k;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Arrays;

/* JADX INFO: compiled from: CursorLoader.java */
/* JADX INFO: loaded from: classes.dex */
public class b extends a<Cursor> {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final c<Cursor>.a f10198o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Uri f10199p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private String[] f10200q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private String f10201r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private String[] f10202s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private String f10203t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private Cursor f10204u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private androidx.core.os.d f10205v;

    public b(Context context, Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        super(context);
        this.f10198o = new c.a();
        this.f10199p = uri;
        this.f10200q = strArr;
        this.f10201r = str;
        this.f10202s = strArr2;
        this.f10203t = str2;
    }

    @Override // W0.a
    public void A() {
        super.A();
        synchronized (this) {
            try {
                androidx.core.os.d dVar = this.f10205v;
                if (dVar != null) {
                    dVar.a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // W0.c
    /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
    public void f(Cursor cursor) {
        if (k()) {
            if (cursor != null) {
                cursor.close();
                return;
            }
            return;
        }
        Cursor cursor2 = this.f10204u;
        this.f10204u = cursor;
        if (l()) {
            super.f(cursor);
        }
        if (cursor2 == null || cursor2 == cursor || cursor2.isClosed()) {
            return;
        }
        cursor2.close();
    }

    @Override // W0.a
    /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
    public Cursor G() {
        synchronized (this) {
            if (F()) {
                throw new k();
            }
            this.f10205v = new androidx.core.os.d();
        }
        try {
            Cursor cursorB = androidx.core.content.a.b(i().getContentResolver(), this.f10199p, this.f10200q, this.f10201r, this.f10202s, this.f10203t, this.f10205v);
            if (cursorB != null) {
                try {
                    cursorB.getCount();
                    cursorB.registerContentObserver(this.f10198o);
                } catch (RuntimeException e10) {
                    cursorB.close();
                    throw e10;
                }
            }
            synchronized (this) {
                this.f10205v = null;
            }
            return cursorB;
        } catch (Throwable th) {
            synchronized (this) {
                this.f10205v = null;
                throw th;
            }
        }
    }

    @Override // W0.a
    /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
    public void H(Cursor cursor) {
        if (cursor == null || cursor.isClosed()) {
            return;
        }
        cursor.close();
    }

    @Override // W0.a, W0.c
    @Deprecated
    public void g(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.g(str, fileDescriptor, printWriter, strArr);
        printWriter.print(str);
        printWriter.print("mUri=");
        printWriter.println(this.f10199p);
        printWriter.print(str);
        printWriter.print("mProjection=");
        printWriter.println(Arrays.toString(this.f10200q));
        printWriter.print(str);
        printWriter.print("mSelection=");
        printWriter.println(this.f10201r);
        printWriter.print(str);
        printWriter.print("mSelectionArgs=");
        printWriter.println(Arrays.toString(this.f10202s));
        printWriter.print(str);
        printWriter.print("mSortOrder=");
        printWriter.println(this.f10203t);
        printWriter.print(str);
        printWriter.print("mCursor=");
        printWriter.println(this.f10204u);
    }

    @Override // W0.c
    protected void q() {
        super.q();
        s();
        Cursor cursor = this.f10204u;
        if (cursor != null && !cursor.isClosed()) {
            this.f10204u.close();
        }
        this.f10204u = null;
    }

    @Override // W0.c
    protected void r() {
        Cursor cursor = this.f10204u;
        if (cursor != null) {
            f(cursor);
        }
        if (y() || this.f10204u == null) {
            h();
        }
    }

    @Override // W0.c
    protected void s() {
        b();
    }
}
