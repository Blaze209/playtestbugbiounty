package p325v0;

import android.graphics.Typeface;
import android.os.Handler;

/* JADX INFO: compiled from: CallbackWithHandler.java */
/* JADX INFO: loaded from: classes.dex */
class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g.c f47713a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Handler f47714b;

    /* JADX INFO: renamed from: v0.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CallbackWithHandler.java */
    class RunnableC0554a implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ g.c f47715q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ Typeface f47716u;

        RunnableC0554a(g.c cVar, Typeface typeface) {
            this.f47715q = cVar;
            this.f47716u = typeface;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f47715q.b(this.f47716u);
        }
    }

    /* JADX INFO: compiled from: CallbackWithHandler.java */
    class b implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ g.c f47718q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ int f47719u;

        b(g.c cVar, int i10) {
            this.f47718q = cVar;
            this.f47719u = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f47718q.a(this.f47719u);
        }
    }

    a(g.c cVar, Handler handler) {
        this.f47713a = cVar;
        this.f47714b = handler;
    }

    private void a(int i10) {
        this.f47714b.post(new b(this.f47713a, i10));
    }

    private void c(Typeface typeface) {
        this.f47714b.post(new RunnableC0554a(this.f47713a, typeface));
    }

    void b(f.e eVar) {
        if (eVar.a()) {
            c(eVar.f47743a);
        } else {
            a(eVar.f47744b);
        }
    }
}
