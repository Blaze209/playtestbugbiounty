package p107g7;

import android.os.HandlerThread;
import android.os.Looper;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: FrameDecoderExecutor.java */
/* JADX INFO: loaded from: classes2.dex */
public class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static int f34054c = 4;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ArrayList<HandlerThread> f34055a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private AtomicInteger f34056b;

    /* JADX INFO: compiled from: FrameDecoderExecutor.java */
    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final a f34057a = new a();
    }

    public static a b() {
        return b.f34057a;
    }

    public int a() {
        return this.f34056b.getAndIncrement();
    }

    public Looper c(int i10) {
        int i11 = i10 % f34054c;
        if (i11 < this.f34055a.size()) {
            if (this.f34055a.get(i11) == null) {
                return Looper.getMainLooper();
            }
            Looper looper = this.f34055a.get(i11).getLooper();
            return looper != null ? looper : Looper.getMainLooper();
        }
        HandlerThread handlerThread = new HandlerThread("FrameDecoderExecutor-" + i11);
        handlerThread.start();
        this.f34055a.add(handlerThread);
        Looper looper2 = handlerThread.getLooper();
        return looper2 != null ? looper2 : Looper.getMainLooper();
    }

    private a() {
        this.f34055a = new ArrayList<>();
        this.f34056b = new AtomicInteger(0);
    }
}
