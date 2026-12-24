package androidx.fragment.app;

import android.util.Log;
import java.io.Writer;

/* JADX INFO: compiled from: LogWriter.java */
/* JADX INFO: loaded from: classes.dex */
final class C extends Writer {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String f16752q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private StringBuilder f16753u = new StringBuilder(128);

    C(String str) {
        this.f16752q = str;
    }

    private void b() {
        if (this.f16753u.length() > 0) {
            Log.d(this.f16752q, this.f16753u.toString());
            StringBuilder sb2 = this.f16753u;
            sb2.delete(0, sb2.length());
        }
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        b();
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() {
        b();
    }

    @Override // java.io.Writer
    public void write(char[] cArr, int i10, int i11) {
        for (int i12 = 0; i12 < i11; i12++) {
            char c10 = cArr[i10 + i12];
            if (c10 == '\n') {
                b();
            } else {
                this.f16753u.append(c10);
            }
        }
    }
}
