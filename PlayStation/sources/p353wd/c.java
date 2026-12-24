package p353wd;

import java.util.NoSuchElementException;

/* JADX INFO: compiled from: BoundedByteString.java */
/* JADX INFO: loaded from: classes3.dex */
class c extends p {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final int f48260w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final int f48261x;

    /* JADX INFO: compiled from: BoundedByteString.java */
    private class b implements d.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private int f48262q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private final int f48263u;

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Byte next() {
            return Byte.valueOf(b());
        }

        @Override // wd.d.a
        public byte b() {
            int i10 = this.f48262q;
            if (i10 >= this.f48263u) {
                throw new NoSuchElementException();
            }
            byte[] bArr = c.this.f48332u;
            this.f48262q = i10 + 1;
            return bArr[i10];
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f48262q < this.f48263u;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }

        private b() {
            int iH = c.this.H();
            this.f48262q = iH;
            this.f48263u = iH + c.this.size();
        }
    }

    c(byte[] bArr, int i10, int i11) {
        super(bArr);
        if (i10 < 0) {
            StringBuilder sb2 = new StringBuilder(29);
            sb2.append("Offset too small: ");
            sb2.append(i10);
            throw new IllegalArgumentException(sb2.toString());
        }
        if (i11 < 0) {
            StringBuilder sb3 = new StringBuilder(29);
            sb3.append("Length too small: ");
            sb3.append(i10);
            throw new IllegalArgumentException(sb3.toString());
        }
        if (((long) i10) + ((long) i11) <= bArr.length) {
            this.f48260w = i10;
            this.f48261x = i11;
            return;
        }
        StringBuilder sb4 = new StringBuilder(48);
        sb4.append("Offset+Length too large: ");
        sb4.append(i10);
        sb4.append("+");
        sb4.append(i11);
        throw new IllegalArgumentException(sb4.toString());
    }

    @Override // p353wd.p
    public byte F(int i10) {
        if (i10 < 0) {
            StringBuilder sb2 = new StringBuilder(28);
            sb2.append("Index too small: ");
            sb2.append(i10);
            throw new ArrayIndexOutOfBoundsException(sb2.toString());
        }
        if (i10 < size()) {
            return this.f48332u[this.f48260w + i10];
        }
        int size = size();
        StringBuilder sb3 = new StringBuilder(41);
        sb3.append("Index too large: ");
        sb3.append(i10);
        sb3.append(", ");
        sb3.append(size);
        throw new ArrayIndexOutOfBoundsException(sb3.toString());
    }

    @Override // p353wd.p
    protected int H() {
        return this.f48260w;
    }

    @Override // p353wd.p, p353wd.d
    protected void q(byte[] bArr, int i10, int i11, int i12) {
        System.arraycopy(this.f48332u, H() + i10, bArr, i11, i12);
    }

    @Override // p353wd.p, p353wd.d
    public int size() {
        return this.f48261x;
    }

    @Override // p353wd.p, p353wd.d, java.lang.Iterable
    /* JADX INFO: renamed from: u */
    public d.a iterator() {
        return new b();
    }
}
