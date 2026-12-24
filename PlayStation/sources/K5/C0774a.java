package K5;

import android.util.Log;
import java.io.Closeable;

/* JADX INFO: renamed from: K5.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CloseableReferenceFactory.java */
/* JADX INFO: loaded from: classes2.dex */
public class C0774a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final P4.a.c f4658a;

    /* JADX INFO: renamed from: K5.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CloseableReferenceFactory.java */
    class C0065a implements P4.a.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ L5.a f4659a;

        C0065a(L5.a aVar) {
            this.f4659a = aVar;
        }

        @Override // P4.a.c
        public void a(P4.i<Object> iVar, Throwable th) {
            this.f4659a.b(iVar, th);
            Object objF = iVar.f();
            M4.a.L("Fresco", "Finalized without closing: %x %x (type = %s).\nStack:\n%s", Integer.valueOf(System.identityHashCode(this)), Integer.valueOf(System.identityHashCode(iVar)), objF != null ? objF.getClass().getName() : "<value is null>", C0774a.d(th));
        }

        @Override // P4.a.c
        public boolean b() {
            return this.f4659a.a();
        }
    }

    public C0774a(L5.a aVar) {
        this.f4658a = new C0065a(aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String d(Throwable th) {
        return th == null ? "" : Log.getStackTraceString(th);
    }

    public <U extends Closeable> P4.a<U> b(U u10) {
        return P4.a.V0(u10, this.f4658a);
    }

    public <T> P4.a<T> c(T t10, P4.h<T> hVar) {
        return P4.a.b1(t10, hVar, this.f4658a);
    }
}
