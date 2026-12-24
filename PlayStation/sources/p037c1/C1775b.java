package p037c1;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: renamed from: c1.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AtomicFile.java */
/* JADX INFO: loaded from: classes.dex */
public final class C1775b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final File f22464a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final File f22465b;

    /* JADX INFO: renamed from: c1.b$a */
    /* JADX INFO: compiled from: AtomicFile.java */
    private static final class a extends OutputStream {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final FileOutputStream f22466q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private boolean f22467u = false;

        public a(File file) {
            this.f22466q = new FileOutputStream(file);
        }

        @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.f22467u) {
                return;
            }
            this.f22467u = true;
            flush();
            try {
                this.f22466q.getFD().sync();
            } catch (IOException e10) {
                r.j("AtomicFile", "Failed to sync file descriptor:", e10);
            }
            this.f22466q.close();
        }

        @Override // java.io.OutputStream, java.io.Flushable
        public void flush() throws IOException {
            this.f22466q.flush();
        }

        @Override // java.io.OutputStream
        public void write(int i10) throws IOException {
            this.f22466q.write(i10);
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr) throws IOException {
            this.f22466q.write(bArr);
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr, int i10, int i11) throws IOException {
            this.f22466q.write(bArr, i10, i11);
        }
    }

    public C1775b(File file) {
        this.f22464a = file;
        this.f22465b = new File(file.getPath() + ".bak");
    }

    private void e() {
        if (this.f22465b.exists()) {
            this.f22464a.delete();
            this.f22465b.renameTo(this.f22464a);
        }
    }

    public void a() {
        this.f22464a.delete();
        this.f22465b.delete();
    }

    public void b(OutputStream outputStream) throws IOException {
        outputStream.close();
        this.f22465b.delete();
    }

    public boolean c() {
        return this.f22464a.exists() || this.f22465b.exists();
    }

    public InputStream d() {
        e();
        return new FileInputStream(this.f22464a);
    }

    public OutputStream f() throws IOException {
        if (this.f22464a.exists()) {
            if (this.f22465b.exists()) {
                this.f22464a.delete();
            } else if (!this.f22464a.renameTo(this.f22465b)) {
                r.i("AtomicFile", "Couldn't rename file " + this.f22464a + " to backup file " + this.f22465b);
            }
        }
        try {
            return new a(this.f22464a);
        } catch (FileNotFoundException e10) {
            File parentFile = this.f22464a.getParentFile();
            if (parentFile == null || !parentFile.mkdirs()) {
                throw new IOException("Couldn't create " + this.f22464a, e10);
            }
            try {
                return new a(this.f22464a);
            } catch (FileNotFoundException e11) {
                throw new IOException("Couldn't create " + this.f22464a, e11);
            }
        }
    }
}
