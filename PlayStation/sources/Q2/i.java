package Q2;

import android.content.Context;
import app.notifee.core.database.NotifeeCoreDatabase;
import com.google.common.util.concurrent.q;
import java.util.List;
import java.util.concurrent.Callable;
import je.t;
import je.v;

/* JADX INFO: loaded from: classes.dex */
public class i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static i f7503b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public t f7504a;

    public i(Context context) {
        this.f7504a = NotifeeCoreDatabase.D(context).E();
    }

    public static i i(Context context) {
        i iVar;
        synchronized (i.class) {
            try {
                if (f7503b == null) {
                    f7503b = new i(context);
                }
                iVar = f7503b;
            } catch (Throwable th) {
                throw th;
            }
        }
        return iVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List q(Boolean bool) {
        return this.f7504a.h(bool);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void r(List list) {
        this.f7504a.d(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void s(v vVar) {
        this.f7504a.g(vVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void t() {
        this.f7504a.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void u(String str) {
        this.f7504a.c(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void v(v vVar) {
        this.f7504a.e(vVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List w() {
        return this.f7504a.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ v x(String str) {
        return this.f7504a.f(str);
    }

    public q<List<v>> j(final Boolean bool) {
        return NotifeeCoreDatabase.f21492q.submit(new Callable() { // from class: Q2.b
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f7490a.q(bool);
            }
        });
    }

    public void k() {
        NotifeeCoreDatabase.f21492q.execute(new Runnable() { // from class: Q2.f
            @Override // java.lang.Runnable
            public final void run() {
                this.f7498q.t();
            }
        });
    }

    public void l(final String str) {
        NotifeeCoreDatabase.f21492q.execute(new Runnable() { // from class: Q2.h
            @Override // java.lang.Runnable
            public final void run() {
                this.f7501q.u(str);
            }
        });
    }

    public void m(final List<String> list) {
        NotifeeCoreDatabase.f21492q.execute(new Runnable() { // from class: Q2.c
            @Override // java.lang.Runnable
            public final void run() {
                this.f7492q.r(list);
            }
        });
    }

    public void n(final v vVar) {
        NotifeeCoreDatabase.f21492q.execute(new Runnable() { // from class: Q2.d
            @Override // java.lang.Runnable
            public final void run() {
                this.f7494q.s(vVar);
            }
        });
    }

    public q<List<v>> o() {
        return NotifeeCoreDatabase.f21492q.submit(new Callable() { // from class: Q2.a
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f7489a.w();
            }
        });
    }

    public q<v> p(final String str) {
        return NotifeeCoreDatabase.f21492q.submit(new Callable() { // from class: Q2.e
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f7496a.x(str);
            }
        });
    }

    public void y(final v vVar) {
        NotifeeCoreDatabase.f21492q.execute(new Runnable() { // from class: Q2.g
            @Override // java.lang.Runnable
            public final void run() {
                this.f7499q.v(vVar);
            }
        });
    }
}
