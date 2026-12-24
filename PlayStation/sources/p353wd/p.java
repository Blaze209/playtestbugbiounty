package p353wd;

import java.io.IOException;
import java.io.OutputStream;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: LiteralByteString.java */
/* JADX INFO: loaded from: classes3.dex */
class p extends d {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    protected final byte[] f48332u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f48333v = 0;

    /* JADX INFO: compiled from: LiteralByteString.java */
    private class b implements d.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private int f48334q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private final int f48335u;

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Byte next() {
            return Byte.valueOf(b());
        }

        @Override // wd.d.a
        public byte b() {
            try {
                byte[] bArr = p.this.f48332u;
                int i10 = this.f48334q;
                this.f48334q = i10 + 1;
                return bArr[i10];
            } catch (ArrayIndexOutOfBoundsException e10) {
                throw new NoSuchElementException(e10.getMessage());
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f48334q < this.f48335u;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }

        private b() {
            this.f48334q = 0;
            this.f48335u = p.this.size();
        }
    }

    p(byte[] bArr) {
        this.f48332u = bArr;
    }

    static int I(int i10, byte[] bArr, int i11, int i12) {
        for (int i13 = i11; i13 < i11 + i12; i13++) {
            i10 = (i10 * 31) + bArr[i13];
        }
        return i10;
    }

    @Override // p353wd.d
    public String B(String str) {
        return new String(this.f48332u, H(), size(), str);
    }

    @Override // p353wd.d
    void E(OutputStream outputStream, int i10, int i11) throws IOException {
        outputStream.write(this.f48332u, H() + i10, i11);
    }

    public byte F(int i10) {
        return this.f48332u[i10];
    }

    boolean G(p pVar, int i10, int i11) {
        if (i11 > pVar.size()) {
            int size = size();
            StringBuilder sb2 = new StringBuilder(40);
            sb2.append("Length too large: ");
            sb2.append(i11);
            sb2.append(size);
            throw new IllegalArgumentException(sb2.toString());
        }
        if (i10 + i11 > pVar.size()) {
            int size2 = pVar.size();
            StringBuilder sb3 = new StringBuilder(59);
            sb3.append("Ran off end of other: ");
            sb3.append(i10);
            sb3.append(", ");
            sb3.append(i11);
            sb3.append(", ");
            sb3.append(size2);
            throw new IllegalArgumentException(sb3.toString());
        }
        byte[] bArr = this.f48332u;
        byte[] bArr2 = pVar.f48332u;
        int iH = H() + i11;
        int iH2 = H();
        int iH3 = pVar.H() + i10;
        while (iH2 < iH) {
            if (bArr[iH2] != bArr2[iH3]) {
                return false;
            }
            iH2++;
            iH3++;
        }
        return true;
    }

    protected int H() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof d) || size() != ((d) obj).size()) {
            return false;
        }
        if (size() == 0) {
            return true;
        }
        if (obj instanceof p) {
            return G((p) obj, 0, size());
        }
        if (obj instanceof u) {
            return obj.equals(this);
        }
        String strValueOf = String.valueOf(obj.getClass());
        StringBuilder sb2 = new StringBuilder(strValueOf.length() + 49);
        sb2.append("Has a new type of ByteString been created? Found ");
        sb2.append(strValueOf);
        throw new IllegalArgumentException(sb2.toString());
    }

    public int hashCode() {
        int iX = this.f48333v;
        if (iX == 0) {
            int size = size();
            iX = x(size, 0, size);
            if (iX == 0) {
                iX = 1;
            }
            this.f48333v = iX;
        }
        return iX;
    }

    @Override // p353wd.d
    protected void q(byte[] bArr, int i10, int i11, int i12) {
        System.arraycopy(this.f48332u, i10, bArr, i11, i12);
    }

    @Override // p353wd.d
    protected int r() {
        return 0;
    }

    @Override // p353wd.d
    protected boolean s() {
        return true;
    }

    @Override // p353wd.d
    public int size() {
        return this.f48332u.length;
    }

    @Override // p353wd.d
    public boolean t() {
        int iH = H();
        return y.f(this.f48332u, iH, size() + iH);
    }

    @Override // p353wd.d, java.lang.Iterable
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public d.a iterator() {
        return new b();
    }

    @Override // p353wd.d
    public e v() {
        return e.h(this);
    }

    @Override // p353wd.d
    protected int x(int i10, int i11, int i12) {
        return I(i10, this.f48332u, H() + i11, i12);
    }

    @Override // p353wd.d
    protected int y(int i10, int i11, int i12) {
        int iH = H() + i11;
        return y.g(i10, this.f48332u, iH, i12 + iH);
    }

    @Override // p353wd.d
    protected int z() {
        return this.f48333v;
    }
}
