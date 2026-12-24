package net.zetetic.database.sqlcipher;

import java.io.Closeable;

/* JADX INFO: loaded from: classes3.dex */
public abstract class SQLiteClosable implements Closeable {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f41131q = 1;

    public void b() {
        synchronized (this) {
            try {
                int i10 = this.f41131q;
                if (i10 <= 0) {
                    throw new IllegalStateException("attempt to re-open an already-closed object: " + this);
                }
                this.f41131q = i10 + 1;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    protected abstract void c();

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        p();
    }

    public void p() {
        boolean z10;
        synchronized (this) {
            z10 = true;
            int i10 = this.f41131q - 1;
            this.f41131q = i10;
            if (i10 != 0) {
                z10 = false;
            }
        }
        if (z10) {
            c();
        }
    }
}
