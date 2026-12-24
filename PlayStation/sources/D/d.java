package D;

import android.os.Build;
import android.util.CloseGuard;

/* JADX INFO: compiled from: CloseGuardHelper.java */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f1451a;

    /* JADX INFO: compiled from: CloseGuardHelper.java */
    static final class a implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final CloseGuard f1452a = new CloseGuard();

        a() {
        }

        @Override // D.d.b
        public void a() {
            this.f1452a.warnIfOpen();
        }

        @Override // D.d.b
        public void b(String str) {
            this.f1452a.open(str);
        }

        @Override // D.d.b
        public void close() {
            this.f1452a.close();
        }
    }

    /* JADX INFO: compiled from: CloseGuardHelper.java */
    private interface b {
        void a();

        void b(String str);

        void close();
    }

    private d(b bVar) {
        this.f1451a = bVar;
    }

    public static d b() {
        return Build.VERSION.SDK_INT >= 30 ? new d(new a()) : new d(new c());
    }

    public void a() {
        this.f1451a.close();
    }

    public void c(String str) {
        this.f1451a.b(str);
    }

    public void d() {
        this.f1451a.a();
    }

    /* JADX INFO: compiled from: CloseGuardHelper.java */
    static final class c implements b {
        c() {
        }

        @Override // D.d.b
        public void b(String str) {
            p340w0.f.h(str, "CloseMethodName must not be null.");
        }

        @Override // D.d.b
        public void a() {
        }

        @Override // D.d.b
        public void close() {
        }
    }
}
