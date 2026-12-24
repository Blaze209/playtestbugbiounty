package p037c1;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: SystemHandlerWrapper.java */
/* JADX INFO: loaded from: classes.dex */
final class G implements InterfaceC1787n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final List<b> f22426b = new ArrayList(50);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Handler f22427a;

    /* JADX INFO: compiled from: SystemHandlerWrapper.java */
    private static final class b implements InterfaceC1787n.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Message f22428a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private G f22429b;

        private b() {
        }

        private void b() {
            this.f22428a = null;
            this.f22429b = null;
            G.o(this);
        }

        @Override // p037c1.InterfaceC1787n.a
        public void a() {
            ((Message) C1774a.f(this.f22428a)).sendToTarget();
            b();
        }

        public boolean c(Handler handler) {
            boolean zSendMessageAtFrontOfQueue = handler.sendMessageAtFrontOfQueue((Message) C1774a.f(this.f22428a));
            b();
            return zSendMessageAtFrontOfQueue;
        }

        public b d(Message message, G g10) {
            this.f22428a = message;
            this.f22429b = g10;
            return this;
        }
    }

    public G(Handler handler) {
        this.f22427a = handler;
    }

    private static b n() {
        b bVar;
        List<b> list = f22426b;
        synchronized (list) {
            try {
                bVar = list.isEmpty() ? new b() : list.remove(list.size() - 1);
            } catch (Throwable th) {
                throw th;
            }
        }
        return bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void o(b bVar) {
        List<b> list = f22426b;
        synchronized (list) {
            try {
                if (list.size() < 50) {
                    list.add(bVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p037c1.InterfaceC1787n
    public InterfaceC1787n.a a(int i10, int i11, int i12) {
        return n().d(this.f22427a.obtainMessage(i10, i11, i12), this);
    }

    @Override // p037c1.InterfaceC1787n
    public boolean b(InterfaceC1787n.a aVar) {
        return ((b) aVar).c(this.f22427a);
    }

    @Override // p037c1.InterfaceC1787n
    public boolean c(Runnable runnable) {
        return this.f22427a.post(runnable);
    }

    @Override // p037c1.InterfaceC1787n
    public InterfaceC1787n.a d(int i10) {
        return n().d(this.f22427a.obtainMessage(i10), this);
    }

    @Override // p037c1.InterfaceC1787n
    public boolean e(int i10) {
        C1774a.a(i10 != 0);
        return this.f22427a.hasMessages(i10);
    }

    @Override // p037c1.InterfaceC1787n
    public boolean f(int i10) {
        return this.f22427a.sendEmptyMessage(i10);
    }

    @Override // p037c1.InterfaceC1787n
    public InterfaceC1787n.a g(int i10, int i11, int i12, Object obj) {
        return n().d(this.f22427a.obtainMessage(i10, i11, i12, obj), this);
    }

    @Override // p037c1.InterfaceC1787n
    public boolean h(int i10, long j10) {
        return this.f22427a.sendEmptyMessageAtTime(i10, j10);
    }

    @Override // p037c1.InterfaceC1787n
    public void i(int i10) {
        C1774a.a(i10 != 0);
        this.f22427a.removeMessages(i10);
    }

    @Override // p037c1.InterfaceC1787n
    public InterfaceC1787n.a j(int i10, Object obj) {
        return n().d(this.f22427a.obtainMessage(i10, obj), this);
    }

    @Override // p037c1.InterfaceC1787n
    public void k(Object obj) {
        this.f22427a.removeCallbacksAndMessages(obj);
    }

    @Override // p037c1.InterfaceC1787n
    public Looper l() {
        return this.f22427a.getLooper();
    }
}
