package X;

import java.nio.ByteBuffer;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: AudioStream.java */
/* JADX INFO: loaded from: classes.dex */
public interface p {

    /* JADX INFO: compiled from: AudioStream.java */
    public static class b extends Exception {
        public b(String str) {
            super(str);
        }

        public b(Throwable th) {
            super(th);
        }
    }

    /* JADX INFO: compiled from: AudioStream.java */
    public static abstract class c {
        public static c c(int i10, long j10) {
            return new v(i10, j10);
        }

        public abstract int a();

        public abstract long b();
    }

    void a(a aVar, Executor executor);

    c read(ByteBuffer byteBuffer);

    void release();

    void start();

    void stop();

    /* JADX INFO: compiled from: AudioStream.java */
    public interface a {
        default void a(boolean z10) {
        }
    }
}
