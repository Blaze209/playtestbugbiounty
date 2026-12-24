package p041c5;

import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;

/* JADX INFO: compiled from: DeferredReleaserConcurrentImpl.java */
/* JADX INFO: loaded from: classes.dex */
class b extends p041c5.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f22563b = new Object();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Runnable f22567f = new a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ArrayList<p041c5.a.InterfaceC0284a> f22565d = new ArrayList<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ArrayList<p041c5.a.InterfaceC0284a> f22566e = new ArrayList<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Handler f22564c = new Handler(Looper.getMainLooper());

    /* JADX INFO: compiled from: DeferredReleaserConcurrentImpl.java */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (b.this.f22563b) {
                ArrayList arrayList = b.this.f22566e;
                b bVar = b.this;
                bVar.f22566e = bVar.f22565d;
                b.this.f22565d = arrayList;
            }
            int size = b.this.f22566e.size();
            for (int i10 = 0; i10 < size; i10++) {
                ((p041c5.a.InterfaceC0284a) b.this.f22566e.get(i10)).release();
            }
            b.this.f22566e.clear();
        }
    }

    @Override // p041c5.a
    public void a(p041c5.a.InterfaceC0284a interfaceC0284a) {
        synchronized (this.f22563b) {
            this.f22565d.remove(interfaceC0284a);
        }
    }

    @Override // p041c5.a
    public void d(p041c5.a.InterfaceC0284a interfaceC0284a) {
        if (!p041c5.a.c()) {
            interfaceC0284a.release();
            return;
        }
        synchronized (this.f22563b) {
            try {
                if (this.f22565d.contains(interfaceC0284a)) {
                    return;
                }
                this.f22565d.add(interfaceC0284a);
                boolean z10 = true;
                if (this.f22565d.size() != 1) {
                    z10 = false;
                }
                if (z10) {
                    this.f22564c.post(this.f22567f);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
