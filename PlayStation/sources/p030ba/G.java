package p030ba;

import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;
import com.psmobilerndraganddrop.PsMobileRnDragAndDropViewManager;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: compiled from: ReadingThread.java */
/* JADX INFO: loaded from: classes2.dex */
class G extends b0 {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private Timer f22057A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private b f22058B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private long f22059C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private boolean f22060D;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f22061v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private W f22062w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private List<W> f22063x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final AbstractC1765z f22064y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private Object f22065z;

    /* JADX INFO: compiled from: ReadingThread.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f22066a;

        static {
            int[] iArr = new int[S.values().length];
            f22066a = iArr;
            try {
                iArr[S.INSUFFICENT_DATA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f22066a[S.INVALID_PAYLOAD_LENGTH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f22066a[S.NO_MORE_FRAME.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f22066a[S.TOO_LONG_PAYLOAD.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f22066a[S.INSUFFICIENT_MEMORY_FOR_PAYLOAD.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f22066a[S.NON_ZERO_RESERVED_BITS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f22066a[S.UNEXPECTED_RESERVED_BIT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f22066a[S.UNKNOWN_OPCODE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f22066a[S.FRAME_MASKED.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f22066a[S.FRAGMENTED_CONTROL_FRAME.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f22066a[S.UNEXPECTED_CONTINUATION_FRAME.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f22066a[S.CONTINUATION_NOT_CLOSED.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f22066a[S.TOO_LONG_CONTROL_FRAME_PAYLOAD.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f22066a[S.INTERRUPTED_IN_READING.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f22066a[S.IO_ERROR_IN_READING.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
        }
    }

    /* JADX INFO: compiled from: ReadingThread.java */
    private class b extends TimerTask {
        private b() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            try {
                Socket socketU = G.this.f22233q.u();
                if (socketU != null) {
                    socketU.close();
                }
            } catch (Throwable unused) {
            }
        }

        /* synthetic */ b(G g10, a aVar) {
            this();
        }
    }

    public G(P p10) {
        super("ReadingThread", p10, N.READING_THREAD);
        this.f22063x = new ArrayList();
        this.f22065z = new Object();
        this.f22064y = p10.t();
    }

    private boolean A(W w10) {
        f(w10);
        this.f22063x.add(w10);
        if (!w10.r()) {
            return true;
        }
        byte[] bArrX = x(this.f22063x);
        if (bArrX == null) {
            return false;
        }
        if (this.f22063x.get(0).G()) {
            p(bArrX);
        } else {
            d(bArrX);
        }
        this.f22063x.clear();
        return true;
    }

    private boolean B(W w10) {
        h(w10);
        int iT = w10.t();
        if (iT == 0) {
            return A(w10);
        }
        if (iT == 1) {
            return E(w10);
        }
        if (iT == 2) {
            return y(w10);
        }
        switch (iT) {
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                return z(w10);
            case 9:
                return C(w10);
            case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
                return D(w10);
            default:
                return true;
        }
    }

    private boolean C(W w10) {
        l(w10);
        this.f22233q.L(W.n(w10.u()));
        return true;
    }

    private boolean D(W w10) {
        m(w10);
        return true;
    }

    private boolean E(W w10) {
        n(w10);
        if (w10.r()) {
            p(w(w10));
            return true;
        }
        this.f22063x.add(w10);
        return true;
    }

    private void F() {
        W wH;
        this.f22233q.D();
        do {
            synchronized (this) {
                try {
                    if (this.f22061v) {
                        break;
                    }
                    wH = H();
                    if (wH == null) {
                        break;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } while (B(wH));
        V();
        r();
    }

    private void G() {
        this.f22233q.C(this.f22062w);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x006d  */
    /* JADX WARN: Code duplicated, block: B:34:0x0079  */
    private W H() {
        W wC;
        T t10;
        try {
            wC = this.f22233q.q().c();
            try {
                L(wC);
                return wC;
            } catch (T e10) {
                e = e10;
                if (e instanceof C1761v) {
                    this.f22060D = true;
                    if (!this.f22233q.A()) {
                        g(e);
                        i(e, wC);
                    }
                } else {
                    g(e);
                    i(e, wC);
                }
                this.f22233q.L(u(e));
                return null;
            } catch (InterruptedIOException e11) {
                e = e11;
                if (this.f22061v) {
                    return null;
                }
                t10 = new T(S.INTERRUPTED_IN_READING, "Interruption occurred while a frame was being read from the web socket: " + e.getMessage(), e);
                e = t10;
                if (e instanceof C1761v) {
                    this.f22060D = true;
                    if (!this.f22233q.A()) {
                        g(e);
                        i(e, wC);
                    }
                } else {
                    g(e);
                    i(e, wC);
                }
                this.f22233q.L(u(e));
                return null;
            } catch (IOException e12) {
                e = e12;
                if (this.f22061v && isInterrupted()) {
                    return null;
                }
                t10 = new T(S.IO_ERROR_IN_READING, "An I/O error occurred while a frame was being read from the web socket: " + e.getMessage(), e);
                e = t10;
                if (e instanceof C1761v) {
                    this.f22060D = true;
                    if (!this.f22233q.A()) {
                        g(e);
                        i(e, wC);
                    }
                } else {
                    g(e);
                    i(e, wC);
                }
                this.f22233q.L(u(e));
                return null;
            }
        } catch (T e13) {
            e = e13;
            wC = null;
        } catch (InterruptedIOException e14) {
            e = e14;
            wC = null;
        } catch (IOException e15) {
            e = e15;
            wC = null;
        }
    }

    private void J() {
        synchronized (this.f22065z) {
            s();
            K();
        }
    }

    private void K() {
        this.f22058B = new b(this, null);
        Timer timer = new Timer("ReadingThreadCloseTimer");
        this.f22057A = timer;
        timer.schedule(this.f22058B, this.f22059C);
    }

    private void L(W w10) throws T {
        U(w10);
        O(w10);
        N(w10);
        M(w10);
        P(w10);
    }

    private void M(W w10) throws T {
        if (w10.D()) {
            if (!w10.r()) {
                throw new T(S.FRAGMENTED_CONTROL_FRAME, "A control frame is fragmented.");
            }
            return;
        }
        boolean z10 = this.f22063x.size() != 0;
        if (w10.C()) {
            if (!z10) {
                throw new T(S.UNEXPECTED_CONTINUATION_FRAME, "A continuation frame was detected although a continuation had not started.");
            }
        } else if (z10) {
            throw new T(S.CONTINUATION_NOT_CLOSED, "A non-control frame was detected although the existing continuation had not been closed.");
        }
    }

    private void N(W w10) throws T {
        if (w10.s()) {
            throw new T(S.FRAME_MASKED, "A frame from the server is masked.");
        }
    }

    private void O(W w10) throws T {
        int iT = w10.t();
        if (iT == 0 || iT == 1 || iT == 2) {
            return;
        }
        switch (iT) {
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
            case 9:
            case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
                return;
            default:
                if (this.f22233q.y()) {
                    return;
                }
                throw new T(S.UNKNOWN_OPCODE, "A frame has an unknown opcode: 0x" + Integer.toHexString(w10.t()));
        }
    }

    private void P(W w10) throws T {
        byte[] bArrU;
        if (w10.D() && (bArrU = w10.u()) != null && 125 < bArrU.length) {
            throw new T(S.TOO_LONG_CONTROL_FRAME_PAYLOAD, "The payload size of a control frame exceeds the maximum size (125 bytes): " + bArrU.length);
        }
    }

    private void Q(W w10) throws T {
        if ((this.f22064y == null || !R(w10)) && w10.x()) {
            throw new T(S.UNEXPECTED_RESERVED_BIT, "The RSV1 bit of a frame is set unexpectedly.");
        }
    }

    private boolean R(W w10) {
        return w10.G() || w10.A();
    }

    private void S(W w10) throws T {
        if (w10.y()) {
            throw new T(S.UNEXPECTED_RESERVED_BIT, "The RSV2 bit of a frame is set unexpectedly.");
        }
    }

    private void T(W w10) throws T {
        if (w10.z()) {
            throw new T(S.UNEXPECTED_RESERVED_BIT, "The RSV3 bit of a frame is set unexpectedly.");
        }
    }

    private void U(W w10) throws T {
        if (this.f22233q.y()) {
            return;
        }
        Q(w10);
        S(w10);
        T(w10);
    }

    private void V() {
        if (!this.f22060D && this.f22062w == null) {
            J();
            do {
                try {
                    W wC = this.f22233q.q().c();
                    if (wC.B()) {
                        this.f22062w = wC;
                        return;
                    }
                } catch (Throwable unused) {
                    return;
                }
            } while (!isInterrupted());
        }
    }

    private void c(W w10) {
        this.f22233q.r().c(w10);
    }

    private void d(byte[] bArr) {
        this.f22233q.r().d(bArr);
    }

    private void e(W w10) {
        this.f22233q.r().e(w10);
    }

    private void f(W w10) {
        this.f22233q.r().h(w10);
    }

    private void g(T t10) {
        this.f22233q.r().j(t10);
    }

    private void h(W w10) {
        this.f22233q.r().k(w10);
    }

    private void i(T t10, W w10) {
        this.f22233q.r().l(t10, w10);
    }

    private void j(T t10, byte[] bArr) {
        this.f22233q.r().o(t10, bArr);
    }

    private void k(T t10, List<W> list) {
        this.f22233q.r().p(t10, list);
    }

    private void l(W w10) {
        this.f22233q.r().q(w10);
    }

    private void m(W w10) {
        this.f22233q.r().r(w10);
    }

    private void n(W w10) {
        this.f22233q.r().w(w10);
    }

    private void o(String str) {
        this.f22233q.r().x(str);
    }

    private void p(byte[] bArr) {
        if (this.f22233q.x()) {
            this.f22233q.r().y(bArr);
            return;
        }
        try {
            o(C1760u.q(bArr));
        } catch (Throwable th) {
            T t10 = new T(S.TEXT_MESSAGE_CONSTRUCTION_ERROR, "Failed to convert payload data into a string: " + th.getMessage(), th);
            g(t10);
            q(t10, bArr);
        }
    }

    private void q(T t10, byte[] bArr) {
        this.f22233q.r().z(t10, bArr);
    }

    private void r() {
        synchronized (this.f22065z) {
            s();
        }
    }

    private void s() {
        Timer timer = this.f22057A;
        if (timer != null) {
            timer.cancel();
            this.f22057A = null;
        }
        b bVar = this.f22058B;
        if (bVar != null) {
            bVar.cancel();
            this.f22058B = null;
        }
    }

    private byte[] t(List<W> list) {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            Iterator<W> it = list.iterator();
            while (it.hasNext()) {
                byte[] bArrU = it.next().u();
                if (bArrU != null && bArrU.length != 0) {
                    byteArrayOutputStream.write(bArrU);
                }
            }
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e10) {
            e = e10;
            T t10 = new T(S.MESSAGE_CONSTRUCTION_ERROR, "Failed to concatenate payloads of multiple frames to construct a message: " + e.getMessage(), e);
            g(t10);
            k(t10, list);
            this.f22233q.L(W.h(1009, t10.getMessage()));
            return null;
        } catch (OutOfMemoryError e11) {
            e = e11;
            T t11 = new T(S.MESSAGE_CONSTRUCTION_ERROR, "Failed to concatenate payloads of multiple frames to construct a message: " + e.getMessage(), e);
            g(t11);
            k(t11, list);
            this.f22233q.L(W.h(1009, t11.getMessage()));
            return null;
        }
    }

    private W u(T t10) {
        int i10 = 1002;
        switch (a.f22066a[t10.a().ordinal()]) {
            case 1:
            case 2:
            case 3:
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
            case 9:
            case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
            case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
            case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
            case 13:
                break;
            case 4:
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                i10 = 1009;
                break;
            case 14:
            case 15:
            default:
                i10 = 1008;
                break;
        }
        return W.h(i10, t10.getMessage());
    }

    private byte[] v(byte[] bArr) {
        try {
            return this.f22064y.i(bArr);
        } catch (T e10) {
            g(e10);
            j(e10, bArr);
            this.f22233q.L(W.h(1003, e10.getMessage()));
            return null;
        }
    }

    private byte[] w(W w10) {
        byte[] bArrU = w10.u();
        return (this.f22064y == null || !w10.x()) ? bArrU : v(bArrU);
    }

    private byte[] x(List<W> list) {
        byte[] bArrT = t(this.f22063x);
        if (bArrT == null) {
            return null;
        }
        return (this.f22064y == null || !list.get(0).x()) ? bArrT : v(bArrT);
    }

    private boolean y(W w10) {
        c(w10);
        if (w10.r()) {
            d(w(w10));
            return true;
        }
        this.f22063x.add(w10);
        return true;
    }

    private boolean z(W w10) {
        a0 a0Var;
        boolean z10;
        L lV = this.f22233q.v();
        this.f22062w = w10;
        synchronized (lV) {
            try {
                a0 a0VarC = lV.c();
                a0Var = a0.CLOSING;
                if (a0VarC == a0Var || a0VarC == a0.CLOSED) {
                    z10 = false;
                } else {
                    lV.a(L.a.SERVER);
                    this.f22233q.L(w10);
                    z10 = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z10) {
            this.f22233q.r().v(a0Var);
        }
        e(w10);
        return false;
    }

    void I(long j10) {
        synchronized (this) {
            try {
                if (this.f22061v) {
                    return;
                }
                this.f22061v = true;
                interrupt();
                this.f22059C = j10;
                J();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p030ba.b0
    public void b() {
        try {
            F();
        } catch (Throwable th) {
            T t10 = new T(S.UNEXPECTED_ERROR_IN_READING_THREAD, "An uncaught throwable was detected in the reading thread: " + th.getMessage(), th);
            C1759t c1759tR = this.f22233q.r();
            c1759tR.j(t10);
            c1759tR.D(t10);
        }
        G();
    }
}
