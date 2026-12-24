package W0;

import android.content.Context;
import android.database.ContentObserver;
import android.os.Handler;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* JADX INFO: compiled from: Loader.java */
/* JADX INFO: loaded from: classes.dex */
public class c<D> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f10206a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private b<D> f10207b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Context f10208c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f10209d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f10210e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f10211f = true;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f10212g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f10213h = false;

    /* JADX INFO: compiled from: Loader.java */
    public final class a extends ContentObserver {
        public a() {
            super(new Handler());
        }

        @Override // android.database.ContentObserver
        public boolean deliverSelfNotifications() {
            return true;
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z10) {
            c.this.o();
        }
    }

    /* JADX INFO: compiled from: Loader.java */
    public interface b<D> {
        void a(c<D> cVar, D d10);
    }

    public c(Context context) {
        this.f10208c = context.getApplicationContext();
    }

    public void a() {
        this.f10210e = true;
        m();
    }

    public boolean b() {
        return n();
    }

    public void c() {
        this.f10213h = false;
    }

    public String d(D d10) {
        StringBuilder sb2 = new StringBuilder(64);
        if (d10 == null) {
            sb2.append("null");
        } else {
            Class<?> cls = d10.getClass();
            sb2.append(cls.getSimpleName());
            sb2.append("{");
            sb2.append(Integer.toHexString(System.identityHashCode(cls)));
            sb2.append("}");
        }
        return sb2.toString();
    }

    public void f(D d10) {
        b<D> bVar = this.f10207b;
        if (bVar != null) {
            bVar.a(this, d10);
        }
    }

    @Deprecated
    public void g(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.print(str);
        printWriter.print("mId=");
        printWriter.print(this.f10206a);
        printWriter.print(" mListener=");
        printWriter.println(this.f10207b);
        if (this.f10209d || this.f10212g || this.f10213h) {
            printWriter.print(str);
            printWriter.print("mStarted=");
            printWriter.print(this.f10209d);
            printWriter.print(" mContentChanged=");
            printWriter.print(this.f10212g);
            printWriter.print(" mProcessingChange=");
            printWriter.println(this.f10213h);
        }
        if (this.f10210e || this.f10211f) {
            printWriter.print(str);
            printWriter.print("mAbandoned=");
            printWriter.print(this.f10210e);
            printWriter.print(" mReset=");
            printWriter.println(this.f10211f);
        }
    }

    public void h() {
        p();
    }

    public Context i() {
        return this.f10208c;
    }

    public boolean j() {
        return this.f10210e;
    }

    public boolean k() {
        return this.f10211f;
    }

    public boolean l() {
        return this.f10209d;
    }

    protected boolean n() {
        throw null;
    }

    public void o() {
        if (this.f10209d) {
            h();
        } else {
            this.f10212g = true;
        }
    }

    protected void r() {
        throw null;
    }

    public void t(int i10, b<D> bVar) {
        if (this.f10207b != null) {
            throw new IllegalStateException("There is already a listener registered");
        }
        this.f10207b = bVar;
        this.f10206a = i10;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(64);
        Class<?> cls = getClass();
        sb2.append(cls.getSimpleName());
        sb2.append("{");
        sb2.append(Integer.toHexString(System.identityHashCode(cls)));
        sb2.append(" id=");
        sb2.append(this.f10206a);
        sb2.append("}");
        return sb2.toString();
    }

    public void u() {
        q();
        this.f10211f = true;
        this.f10209d = false;
        this.f10210e = false;
        this.f10212g = false;
        this.f10213h = false;
    }

    public void v() {
        if (this.f10213h) {
            o();
        }
    }

    public final void w() {
        this.f10209d = true;
        this.f10211f = false;
        this.f10210e = false;
        r();
    }

    public void x() {
        this.f10209d = false;
        s();
    }

    public boolean y() {
        boolean z10 = this.f10212g;
        this.f10212g = false;
        this.f10213h |= z10;
        return z10;
    }

    public void z(b<D> bVar) {
        b<D> bVar2 = this.f10207b;
        if (bVar2 == null) {
            throw new IllegalStateException("No listener register");
        }
        if (bVar2 != bVar) {
            throw new IllegalArgumentException("Attempting to unregister the wrong listener");
        }
        this.f10207b = null;
    }

    public void e() {
    }

    protected void m() {
    }

    protected void p() {
    }

    protected void q() {
    }

    protected void s() {
    }
}
