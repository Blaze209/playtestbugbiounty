package p284s4;

import java.io.IOException;
import java.io.InputStream;
import java.util.Queue;

/* JADX INFO: compiled from: ExceptionPassthroughInputStream.java */
/* JADX INFO: loaded from: classes.dex */
public final class d extends InputStream {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final Queue<d> f46114v = k.f(0);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private InputStream f46115q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private IOException f46116u;

    d() {
    }

    public static d c(InputStream inputStream) {
        d dVarPoll;
        Queue<d> queue = f46114v;
        synchronized (queue) {
            dVarPoll = queue.poll();
        }
        if (dVarPoll == null) {
            dVarPoll = new d();
        }
        dVarPoll.t(inputStream);
        return dVarPoll;
    }

    @Override // java.io.InputStream
    public int available() {
        return this.f46115q.available();
    }

    public IOException b() {
        return this.f46116u;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f46115q.close();
    }

    @Override // java.io.InputStream
    public void mark(int i10) {
        this.f46115q.mark(i10);
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return this.f46115q.markSupported();
    }

    public void p() {
        this.f46116u = null;
        this.f46115q = null;
        Queue<d> queue = f46114v;
        synchronized (queue) {
            queue.offer(this);
        }
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        try {
            return this.f46115q.read();
        } catch (IOException e10) {
            this.f46116u = e10;
            throw e10;
        }
    }

    @Override // java.io.InputStream
    public synchronized void reset() {
        this.f46115q.reset();
    }

    @Override // java.io.InputStream
    public long skip(long j10) throws IOException {
        try {
            return this.f46115q.skip(j10);
        } catch (IOException e10) {
            this.f46116u = e10;
            throw e10;
        }
    }

    void t(InputStream inputStream) {
        this.f46115q = inputStream;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        try {
            return this.f46115q.read(bArr);
        } catch (IOException e10) {
            this.f46116u = e10;
            throw e10;
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i10, int i11) throws IOException {
        try {
            return this.f46115q.read(bArr, i10, i11);
        } catch (IOException e10) {
            this.f46116u = e10;
            throw e10;
        }
    }
}
