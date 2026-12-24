package p353wd;

import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Stack;

/* JADX INFO: compiled from: RopeByteString.java */
/* JADX INFO: loaded from: classes3.dex */
class u extends p353wd.d {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static final int[] f48337A;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final int f48338u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final p353wd.d f48339v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final p353wd.d f48340w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final int f48341x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final int f48342y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f48343z;

    /* JADX INFO: compiled from: RopeByteString.java */
    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Stack<p353wd.d> f48344a;

        private b() {
            this.f48344a = new Stack<>();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public p353wd.d b(p353wd.d dVar, p353wd.d dVar2) {
            c(dVar);
            c(dVar2);
            p353wd.d dVarPop = this.f48344a.pop();
            while (!this.f48344a.isEmpty()) {
                dVarPop = new u(this.f48344a.pop(), dVarPop);
            }
            return dVarPop;
        }

        private void c(p353wd.d dVar) {
            if (dVar.s()) {
                e(dVar);
                return;
            }
            if (dVar instanceof u) {
                u uVar = (u) dVar;
                c(uVar.f48339v);
                c(uVar.f48340w);
            } else {
                String strValueOf = String.valueOf(dVar.getClass());
                StringBuilder sb2 = new StringBuilder(strValueOf.length() + 49);
                sb2.append("Has a new type of ByteString been created? Found ");
                sb2.append(strValueOf);
                throw new IllegalArgumentException(sb2.toString());
            }
        }

        private int d(int i10) {
            int iBinarySearch = Arrays.binarySearch(u.f48337A, i10);
            return iBinarySearch < 0 ? (-(iBinarySearch + 1)) - 1 : iBinarySearch;
        }

        private void e(p353wd.d dVar) {
            int iD = d(dVar.size());
            int i10 = u.f48337A[iD + 1];
            if (this.f48344a.isEmpty() || this.f48344a.peek().size() >= i10) {
                this.f48344a.push(dVar);
                return;
            }
            int i11 = u.f48337A[iD];
            p353wd.d dVarPop = this.f48344a.pop();
            while (true) {
                if (this.f48344a.isEmpty() || this.f48344a.peek().size() >= i11) {
                    break;
                } else {
                    dVarPop = new u(this.f48344a.pop(), dVarPop);
                }
            }
            u uVar = new u(dVarPop, dVar);
            while (!this.f48344a.isEmpty()) {
                if (this.f48344a.peek().size() >= u.f48337A[d(uVar.size()) + 1]) {
                    break;
                } else {
                    uVar = new u(this.f48344a.pop(), uVar);
                }
            }
            this.f48344a.push(uVar);
        }
    }

    /* JADX INFO: compiled from: RopeByteString.java */
    private static class c implements Iterator<p> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final Stack<u> f48345q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private p f48346u;

        private p a(p353wd.d dVar) {
            while (dVar instanceof u) {
                u uVar = (u) dVar;
                this.f48345q.push(uVar);
                dVar = uVar.f48339v;
            }
            return (p) dVar;
        }

        private p c() {
            while (!this.f48345q.isEmpty()) {
                p pVarA = a(this.f48345q.pop().f48340w);
                if (!pVarA.isEmpty()) {
                    return pVarA;
                }
            }
            return null;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public p next() {
            p pVar = this.f48346u;
            if (pVar == null) {
                throw new NoSuchElementException();
            }
            this.f48346u = c();
            return pVar;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f48346u != null;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }

        private c(p353wd.d dVar) {
            this.f48345q = new Stack<>();
            this.f48346u = a(dVar);
        }
    }

    /* JADX INFO: compiled from: RopeByteString.java */
    private class d implements wd.d.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final c f48347q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private wd.d.a f48348u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        int f48349v;

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Byte next() {
            return Byte.valueOf(b());
        }

        @Override // wd.d.a
        public byte b() {
            if (!this.f48348u.hasNext()) {
                this.f48348u = this.f48347q.next().iterator();
            }
            this.f48349v--;
            return this.f48348u.b();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f48349v > 0;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }

        private d() {
            c cVar = new c(u.this);
            this.f48347q = cVar;
            this.f48348u = cVar.next().iterator();
            this.f48349v = u.this.size();
        }
    }

    static {
        ArrayList arrayList = new ArrayList();
        int i10 = 1;
        int i11 = 1;
        while (i10 > 0) {
            arrayList.add(Integer.valueOf(i10));
            int i12 = i11 + i10;
            i11 = i10;
            i10 = i12;
        }
        arrayList.add(Integer.MAX_VALUE);
        f48337A = new int[arrayList.size()];
        int i13 = 0;
        while (true) {
            int[] iArr = f48337A;
            if (i13 >= iArr.length) {
                return;
            }
            iArr[i13] = ((Integer) arrayList.get(i13)).intValue();
            i13++;
        }
    }

    static p353wd.d I(p353wd.d dVar, p353wd.d dVar2) {
        u uVar = dVar instanceof u ? (u) dVar : null;
        if (dVar2.size() == 0) {
            return dVar;
        }
        if (dVar.size() != 0) {
            int size = dVar.size() + dVar2.size();
            if (size < 128) {
                return J(dVar, dVar2);
            }
            if (uVar != null && uVar.f48340w.size() + dVar2.size() < 128) {
                dVar2 = new u(uVar.f48339v, J(uVar.f48340w, dVar2));
            } else {
                if (uVar == null || uVar.f48339v.r() <= uVar.f48340w.r() || uVar.r() <= dVar2.r()) {
                    return size >= f48337A[Math.max(dVar.r(), dVar2.r()) + 1] ? new u(dVar, dVar2) : new b().b(dVar, dVar2);
                }
                dVar2 = new u(uVar.f48339v, new u(uVar.f48340w, dVar2));
            }
        }
        return dVar2;
    }

    private static p J(p353wd.d dVar, p353wd.d dVar2) {
        int size = dVar.size();
        int size2 = dVar2.size();
        byte[] bArr = new byte[size + size2];
        dVar.p(bArr, 0, 0, size);
        dVar2.p(bArr, 0, size, size2);
        return new p(bArr);
    }

    private boolean K(p353wd.d dVar) {
        c cVar = new c(this);
        p next = cVar.next();
        c cVar2 = new c(dVar);
        p next2 = cVar2.next();
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        while (true) {
            int size = next.size() - i10;
            int size2 = next2.size() - i11;
            int iMin = Math.min(size, size2);
            if (!(i10 == 0 ? next.G(next2, i11, iMin) : next2.G(next, i10, iMin))) {
                return false;
            }
            i12 += iMin;
            int i13 = this.f48338u;
            if (i12 >= i13) {
                if (i12 == i13) {
                    return true;
                }
                throw new IllegalStateException();
            }
            if (iMin == size) {
                next = cVar.next();
                i10 = 0;
            } else {
                i10 += iMin;
            }
            if (iMin == size2) {
                next2 = cVar2.next();
                i11 = 0;
            } else {
                i11 += iMin;
            }
        }
    }

    @Override // p353wd.d
    public String B(String str) {
        return new String(A(), str);
    }

    @Override // p353wd.d
    void E(OutputStream outputStream, int i10, int i11) {
        int i12 = i10 + i11;
        int i13 = this.f48341x;
        if (i12 <= i13) {
            this.f48339v.E(outputStream, i10, i11);
        } else {
            if (i10 >= i13) {
                this.f48340w.E(outputStream, i10 - i13, i11);
                return;
            }
            int i14 = i13 - i10;
            this.f48339v.E(outputStream, i10, i14);
            this.f48340w.E(outputStream, 0, i11 - i14);
        }
    }

    public boolean equals(Object obj) {
        int iZ;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof p353wd.d)) {
            return false;
        }
        p353wd.d dVar = (p353wd.d) obj;
        if (this.f48338u != dVar.size()) {
            return false;
        }
        if (this.f48338u == 0) {
            return true;
        }
        if (this.f48343z == 0 || (iZ = dVar.z()) == 0 || this.f48343z == iZ) {
            return K(dVar);
        }
        return false;
    }

    public int hashCode() {
        int iX = this.f48343z;
        if (iX == 0) {
            int i10 = this.f48338u;
            iX = x(i10, 0, i10);
            if (iX == 0) {
                iX = 1;
            }
            this.f48343z = iX;
        }
        return iX;
    }

    @Override // p353wd.d
    protected void q(byte[] bArr, int i10, int i11, int i12) {
        int i13 = i10 + i12;
        int i14 = this.f48341x;
        if (i13 <= i14) {
            this.f48339v.q(bArr, i10, i11, i12);
        } else {
            if (i10 >= i14) {
                this.f48340w.q(bArr, i10 - i14, i11, i12);
                return;
            }
            int i15 = i14 - i10;
            this.f48339v.q(bArr, i10, i11, i15);
            this.f48340w.q(bArr, 0, i11 + i15, i12 - i15);
        }
    }

    @Override // p353wd.d
    protected int r() {
        return this.f48342y;
    }

    @Override // p353wd.d
    protected boolean s() {
        return this.f48338u >= f48337A[this.f48342y];
    }

    @Override // p353wd.d
    public int size() {
        return this.f48338u;
    }

    @Override // p353wd.d
    public boolean t() {
        int iY = this.f48339v.y(0, 0, this.f48341x);
        p353wd.d dVar = this.f48340w;
        return dVar.y(iY, 0, dVar.size()) == 0;
    }

    @Override // p353wd.d, java.lang.Iterable
    /* JADX INFO: renamed from: u */
    public wd.d.a iterator() {
        return new d();
    }

    @Override // p353wd.d
    public p353wd.e v() {
        return p353wd.e.g(new e());
    }

    @Override // p353wd.d
    protected int x(int i10, int i11, int i12) {
        int i13 = i11 + i12;
        int i14 = this.f48341x;
        if (i13 <= i14) {
            return this.f48339v.x(i10, i11, i12);
        }
        if (i11 >= i14) {
            return this.f48340w.x(i10, i11 - i14, i12);
        }
        int i15 = i14 - i11;
        return this.f48340w.x(this.f48339v.x(i10, i11, i15), 0, i12 - i15);
    }

    @Override // p353wd.d
    protected int y(int i10, int i11, int i12) {
        int i13 = i11 + i12;
        int i14 = this.f48341x;
        if (i13 <= i14) {
            return this.f48339v.y(i10, i11, i12);
        }
        if (i11 >= i14) {
            return this.f48340w.y(i10, i11 - i14, i12);
        }
        int i15 = i14 - i11;
        return this.f48340w.y(this.f48339v.y(i10, i11, i15), 0, i12 - i15);
    }

    @Override // p353wd.d
    protected int z() {
        return this.f48343z;
    }

    private u(p353wd.d dVar, p353wd.d dVar2) {
        this.f48343z = 0;
        this.f48339v = dVar;
        this.f48340w = dVar2;
        int size = dVar.size();
        this.f48341x = size;
        this.f48338u = size + dVar2.size();
        this.f48342y = Math.max(dVar.r(), dVar2.r()) + 1;
    }

    /* JADX INFO: compiled from: RopeByteString.java */
    private class e extends InputStream {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private c f48351q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private p f48352u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private int f48353v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private int f48354w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private int f48355x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private int f48356y;

        public e() {
            c();
        }

        private void b() {
            if (this.f48352u != null) {
                int i10 = this.f48354w;
                int i11 = this.f48353v;
                if (i10 == i11) {
                    this.f48355x += i11;
                    this.f48354w = 0;
                    if (!this.f48351q.hasNext()) {
                        this.f48352u = null;
                        this.f48353v = 0;
                    } else {
                        p next = this.f48351q.next();
                        this.f48352u = next;
                        this.f48353v = next.size();
                    }
                }
            }
        }

        private void c() {
            c cVar = new c(u.this);
            this.f48351q = cVar;
            p next = cVar.next();
            this.f48352u = next;
            this.f48353v = next.size();
            this.f48354w = 0;
            this.f48355x = 0;
        }

        private int p(byte[] bArr, int i10, int i11) {
            int i12 = i11;
            while (i12 > 0) {
                b();
                if (this.f48352u == null) {
                    if (i12 != i11) {
                        break;
                    }
                    return -1;
                }
                int iMin = Math.min(this.f48353v - this.f48354w, i12);
                if (bArr != null) {
                    this.f48352u.p(bArr, this.f48354w, i10, iMin);
                    i10 += iMin;
                }
                this.f48354w += iMin;
                i12 -= iMin;
            }
            return i11 - i12;
        }

        @Override // java.io.InputStream
        public int available() {
            return u.this.size() - (this.f48355x + this.f48354w);
        }

        @Override // java.io.InputStream
        public void mark(int i10) {
            this.f48356y = this.f48355x + this.f48354w;
        }

        @Override // java.io.InputStream
        public boolean markSupported() {
            return true;
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i10, int i11) {
            bArr.getClass();
            if (i10 < 0 || i11 < 0 || i11 > bArr.length - i10) {
                throw new IndexOutOfBoundsException();
            }
            return p(bArr, i10, i11);
        }

        @Override // java.io.InputStream
        public synchronized void reset() {
            c();
            p(null, 0, this.f48356y);
        }

        @Override // java.io.InputStream
        public long skip(long j10) {
            if (j10 < 0) {
                throw new IndexOutOfBoundsException();
            }
            if (j10 > 2147483647L) {
                j10 = 2147483647L;
            }
            return p(null, 0, (int) j10);
        }

        @Override // java.io.InputStream
        public int read() {
            b();
            p pVar = this.f48352u;
            if (pVar == null) {
                return -1;
            }
            int i10 = this.f48354w;
            this.f48354w = i10 + 1;
            return pVar.F(i10) & 255;
        }
    }
}
