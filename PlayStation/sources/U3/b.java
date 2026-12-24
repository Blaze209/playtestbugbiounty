package U3;

import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: StrictLineReader.java */
/* JADX INFO: loaded from: classes.dex */
class b implements Closeable {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final InputStream f9447q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final Charset f9448u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private byte[] f9449v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f9450w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f9451x;

    /* JADX INFO: compiled from: StrictLineReader.java */
    class a extends ByteArrayOutputStream {
        a(int i10) {
            super(i10);
        }

        @Override // java.io.ByteArrayOutputStream
        public String toString() {
            int i10 = ((ByteArrayOutputStream) this).count;
            if (i10 > 0 && ((ByteArrayOutputStream) this).buf[i10 - 1] == 13) {
                i10--;
            }
            try {
                return new String(((ByteArrayOutputStream) this).buf, 0, i10, b.this.f9448u.name());
            } catch (UnsupportedEncodingException e10) {
                throw new AssertionError(e10);
            }
        }
    }

    public b(InputStream inputStream, Charset charset) {
        this(inputStream, 8192, charset);
    }

    private void c() throws IOException {
        InputStream inputStream = this.f9447q;
        byte[] bArr = this.f9449v;
        int i10 = inputStream.read(bArr, 0, bArr.length);
        if (i10 == -1) {
            throw new EOFException();
        }
        this.f9450w = 0;
        this.f9451x = i10;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        synchronized (this.f9447q) {
            try {
                if (this.f9449v != null) {
                    this.f9449v = null;
                    this.f9447q.close();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean p() {
        return this.f9451x == -1;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x002f  */
    public String t() {
        int i10;
        byte[] bArr;
        int i11;
        synchronized (this.f9447q) {
            try {
                if (this.f9449v == null) {
                    throw new IOException("LineReader is closed");
                }
                if (this.f9450w >= this.f9451x) {
                    c();
                }
                for (int i12 = this.f9450w; i12 != this.f9451x; i12++) {
                    byte[] bArr2 = this.f9449v;
                    if (bArr2[i12] == 10) {
                        int i13 = this.f9450w;
                        if (i12 != i13) {
                            i11 = i12 - 1;
                            if (bArr2[i11] != 13) {
                                i11 = i12;
                            }
                        } else {
                            i11 = i12;
                        }
                        String str = new String(bArr2, i13, i11 - i13, this.f9448u.name());
                        this.f9450w = i12 + 1;
                        return str;
                    }
                }
                a aVar = new a((this.f9451x - this.f9450w) + 80);
                loop1: while (true) {
                    byte[] bArr3 = this.f9449v;
                    int i14 = this.f9450w;
                    aVar.write(bArr3, i14, this.f9451x - i14);
                    this.f9451x = -1;
                    c();
                    i10 = this.f9450w;
                    while (i10 != this.f9451x) {
                        bArr = this.f9449v;
                        if (bArr[i10] == 10) {
                            break loop1;
                        }
                        i10++;
                    }
                }
                int i15 = this.f9450w;
                if (i10 != i15) {
                    aVar.write(bArr, i15, i10 - i15);
                }
                this.f9450w = i10 + 1;
                return aVar.toString();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public b(InputStream inputStream, int i10, Charset charset) {
        if (inputStream == null || charset == null) {
            throw null;
        }
        if (i10 < 0) {
            throw new IllegalArgumentException("capacity <= 0");
        }
        if (!charset.equals(c.f9453a)) {
            throw new IllegalArgumentException("Unsupported encoding");
        }
        this.f9447q = inputStream;
        this.f9448u = charset;
        this.f9449v = new byte[i10];
    }
}
