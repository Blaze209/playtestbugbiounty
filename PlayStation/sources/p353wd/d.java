package p353wd;

import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: ByteString.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class d implements Iterable<Byte> {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final d f48265q = new p(new byte[0]);

    /* JADX INFO: compiled from: ByteString.java */
    public interface a extends Iterator<Byte> {
        byte b();
    }

    d() {
    }

    private static d b(Iterator<d> it, int i10) {
        if (i10 == 1) {
            return it.next();
        }
        int i11 = i10 >>> 1;
        return b(it, i11).c(b(it, i10 - i11));
    }

    public static d f(Iterable<d> iterable) {
        Collection arrayList;
        if (iterable instanceof Collection) {
            arrayList = (Collection) iterable;
        } else {
            arrayList = new ArrayList();
            Iterator<d> it = iterable.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next());
            }
        }
        return arrayList.isEmpty() ? f48265q : b(arrayList.iterator(), arrayList.size());
    }

    public static d m(byte[] bArr) {
        return n(bArr, 0, bArr.length);
    }

    public static d n(byte[] bArr, int i10, int i11) {
        byte[] bArr2 = new byte[i11];
        System.arraycopy(bArr, i10, bArr2, 0, i11);
        return new p(bArr2);
    }

    public static d o(String str) {
        try {
            return new p(str.getBytes("UTF-8"));
        } catch (UnsupportedEncodingException e10) {
            throw new RuntimeException("UTF-8 not supported?", e10);
        }
    }

    public static b w() {
        return new b(128);
    }

    public byte[] A() {
        int size = size();
        if (size == 0) {
            return j.f48320a;
        }
        byte[] bArr = new byte[size];
        q(bArr, 0, 0, size);
        return bArr;
    }

    public abstract String B(String str);

    public String C() {
        try {
            return B("UTF-8");
        } catch (UnsupportedEncodingException e10) {
            throw new RuntimeException("UTF-8 not supported?", e10);
        }
    }

    void D(OutputStream outputStream, int i10, int i11) {
        if (i10 < 0) {
            StringBuilder sb2 = new StringBuilder(30);
            sb2.append("Source offset < 0: ");
            sb2.append(i10);
            throw new IndexOutOfBoundsException(sb2.toString());
        }
        if (i11 < 0) {
            StringBuilder sb3 = new StringBuilder(23);
            sb3.append("Length < 0: ");
            sb3.append(i11);
            throw new IndexOutOfBoundsException(sb3.toString());
        }
        int i12 = i10 + i11;
        if (i12 <= size()) {
            if (i11 > 0) {
                E(outputStream, i10, i11);
            }
        } else {
            StringBuilder sb4 = new StringBuilder(39);
            sb4.append("Source end offset exceeded: ");
            sb4.append(i12);
            throw new IndexOutOfBoundsException(sb4.toString());
        }
    }

    abstract void E(OutputStream outputStream, int i10, int i11);

    public d c(d dVar) {
        int size = size();
        int size2 = dVar.size();
        if (((long) size) + ((long) size2) < 2147483647L) {
            return u.I(this, dVar);
        }
        StringBuilder sb2 = new StringBuilder(53);
        sb2.append("ByteString would be too long: ");
        sb2.append(size);
        sb2.append("+");
        sb2.append(size2);
        throw new IllegalArgumentException(sb2.toString());
    }

    public boolean isEmpty() {
        return size() == 0;
    }

    public void p(byte[] bArr, int i10, int i11, int i12) {
        if (i10 < 0) {
            StringBuilder sb2 = new StringBuilder(30);
            sb2.append("Source offset < 0: ");
            sb2.append(i10);
            throw new IndexOutOfBoundsException(sb2.toString());
        }
        if (i11 < 0) {
            StringBuilder sb3 = new StringBuilder(30);
            sb3.append("Target offset < 0: ");
            sb3.append(i11);
            throw new IndexOutOfBoundsException(sb3.toString());
        }
        if (i12 < 0) {
            StringBuilder sb4 = new StringBuilder(23);
            sb4.append("Length < 0: ");
            sb4.append(i12);
            throw new IndexOutOfBoundsException(sb4.toString());
        }
        int i13 = i10 + i12;
        if (i13 > size()) {
            StringBuilder sb5 = new StringBuilder(34);
            sb5.append("Source end offset < 0: ");
            sb5.append(i13);
            throw new IndexOutOfBoundsException(sb5.toString());
        }
        int i14 = i11 + i12;
        if (i14 <= bArr.length) {
            if (i12 > 0) {
                q(bArr, i10, i11, i12);
            }
        } else {
            StringBuilder sb6 = new StringBuilder(34);
            sb6.append("Target end offset < 0: ");
            sb6.append(i14);
            throw new IndexOutOfBoundsException(sb6.toString());
        }
    }

    protected abstract void q(byte[] bArr, int i10, int i11, int i12);

    protected abstract int r();

    protected abstract boolean s();

    public abstract int size();

    public abstract boolean t();

    public String toString() {
        return String.format("<ByteString@%s size=%d>", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(size()));
    }

    @Override // java.lang.Iterable
    /* JADX INFO: renamed from: u */
    public abstract a iterator();

    public abstract e v();

    protected abstract int x(int i10, int i11, int i12);

    protected abstract int y(int i10, int i11, int i12);

    protected abstract int z();

    /* JADX INFO: compiled from: ByteString.java */
    public static final class b extends OutputStream {

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private static final byte[] f48266y = new byte[0];

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final int f48267q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private final ArrayList<d> f48268u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private int f48269v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private byte[] f48270w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private int f48271x;

        b(int i10) {
            if (i10 < 0) {
                throw new IllegalArgumentException("Buffer size < 0");
            }
            this.f48267q = i10;
            this.f48268u = new ArrayList<>();
            this.f48270w = new byte[i10];
        }

        private byte[] b(byte[] bArr, int i10) {
            byte[] bArr2 = new byte[i10];
            System.arraycopy(bArr, 0, bArr2, 0, Math.min(bArr.length, i10));
            return bArr2;
        }

        private void c(int i10) {
            this.f48268u.add(new p(this.f48270w));
            int length = this.f48269v + this.f48270w.length;
            this.f48269v = length;
            this.f48270w = new byte[Math.max(this.f48267q, Math.max(i10, length >>> 1))];
            this.f48271x = 0;
        }

        private void p() {
            int i10 = this.f48271x;
            byte[] bArr = this.f48270w;
            if (i10 >= bArr.length) {
                this.f48268u.add(new p(this.f48270w));
                this.f48270w = f48266y;
            } else if (i10 > 0) {
                this.f48268u.add(new p(b(bArr, i10)));
            }
            this.f48269v += this.f48271x;
            this.f48271x = 0;
        }

        public synchronized int size() {
            return this.f48269v + this.f48271x;
        }

        public synchronized d t() {
            p();
            return d.f(this.f48268u);
        }

        public String toString() {
            return String.format("<ByteString.Output@%s size=%d>", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(size()));
        }

        @Override // java.io.OutputStream
        public synchronized void write(int i10) {
            try {
                if (this.f48271x == this.f48270w.length) {
                    c(1);
                }
                byte[] bArr = this.f48270w;
                int i11 = this.f48271x;
                this.f48271x = i11 + 1;
                bArr[i11] = (byte) i10;
            } catch (Throwable th) {
                throw th;
            }
        }

        @Override // java.io.OutputStream
        public synchronized void write(byte[] bArr, int i10, int i11) {
            try {
                byte[] bArr2 = this.f48270w;
                int length = bArr2.length;
                int i12 = this.f48271x;
                if (i11 <= length - i12) {
                    System.arraycopy(bArr, i10, bArr2, i12, i11);
                    this.f48271x += i11;
                } else {
                    int length2 = bArr2.length - i12;
                    System.arraycopy(bArr, i10, bArr2, i12, length2);
                    int i13 = i11 - length2;
                    c(i13);
                    System.arraycopy(bArr, i10 + length2, this.f48270w, 0, i13);
                    this.f48271x = i13;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
