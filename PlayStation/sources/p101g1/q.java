package p101g1;

import java.io.BufferedOutputStream;
import java.io.OutputStream;
import p037c1.C1774a;
import p037c1.S;

/* JADX INFO: compiled from: ReusableBufferedOutputStream.java */
/* JADX INFO: loaded from: classes.dex */
final class q extends BufferedOutputStream {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f33771q;

    public q(OutputStream outputStream) {
        super(outputStream);
    }

    public void b(OutputStream outputStream) {
        C1774a.h(this.f33771q);
        ((BufferedOutputStream) this).out = outputStream;
        ((BufferedOutputStream) this).count = 0;
        this.f33771q = false;
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Throwable {
        this.f33771q = true;
        flush();
        th = null;
        try {
            ((BufferedOutputStream) this).out.close();
        } catch (Throwable th) {
            if (th == null) {
                th = th;
            }
        }
        if (th != null) {
            S.A1(th);
        }
    }

    public q(OutputStream outputStream, int i10) {
        super(outputStream, i10);
    }
}
