package D;

import java.io.BufferedOutputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: ExifOutputStream.java */
/* JADX INFO: loaded from: classes.dex */
public final class j extends FilterOutputStream {

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final byte[] f1497z = "Exif\u0000\u0000".getBytes(h.f1463e);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final i f1498q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final byte[] f1499u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final ByteBuffer f1500v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f1501w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f1502x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f1503y;

    /* JADX INFO: compiled from: ExifOutputStream.java */
    static final class a {
        public static boolean a(short s10) {
            return (s10 < -64 || s10 > -49 || s10 == -60 || s10 == -56 || s10 == -52) ? false : true;
        }
    }

    public j(OutputStream outputStream, i iVar) {
        super(new BufferedOutputStream(outputStream, 65536));
        this.f1499u = new byte[1];
        this.f1500v = ByteBuffer.allocate(4);
        this.f1501w = 0;
        this.f1498q = iVar;
    }

    private int b(int i10, byte[] bArr, int i11, int i12) {
        int iMin = Math.min(i12, i10 - this.f1500v.position());
        this.f1500v.put(bArr, i11, iMin);
        return iMin;
    }

    private void c(b bVar) throws IOException {
        k[][] kVarArr = i.f1477i;
        int[] iArr = new int[kVarArr.length];
        int[] iArr2 = new int[kVarArr.length];
        for (k kVar : i.f1475g) {
            for (int i10 = 0; i10 < i.f1477i.length; i10++) {
                this.f1498q.d(i10).remove(kVar.f1505b);
            }
        }
        if (!this.f1498q.d(1).isEmpty()) {
            this.f1498q.d(0).put(i.f1475g[1].f1505b, h.f(0L, this.f1498q.e()));
        }
        if (!this.f1498q.d(2).isEmpty()) {
            this.f1498q.d(0).put(i.f1475g[2].f1505b, h.f(0L, this.f1498q.e()));
        }
        if (!this.f1498q.d(3).isEmpty()) {
            this.f1498q.d(1).put(i.f1475g[3].f1505b, h.f(0L, this.f1498q.e()));
        }
        for (int i11 = 0; i11 < i.f1477i.length; i11++) {
            Iterator<Map.Entry<String, h>> it = this.f1498q.d(i11).entrySet().iterator();
            int i12 = 0;
            while (it.hasNext()) {
                int iJ = it.next().getValue().j();
                if (iJ > 4) {
                    i12 += iJ;
                }
            }
            iArr2[i11] = iArr2[i11] + i12;
        }
        int size = 8;
        for (int i13 = 0; i13 < i.f1477i.length; i13++) {
            if (!this.f1498q.d(i13).isEmpty()) {
                iArr[i13] = size;
                size += (this.f1498q.d(i13).size() * 12) + 6 + iArr2[i13];
            }
        }
        int i14 = size + 8;
        if (!this.f1498q.d(1).isEmpty()) {
            this.f1498q.d(0).put(i.f1475g[1].f1505b, h.f(iArr[1], this.f1498q.e()));
        }
        if (!this.f1498q.d(2).isEmpty()) {
            this.f1498q.d(0).put(i.f1475g[2].f1505b, h.f(iArr[2], this.f1498q.e()));
        }
        if (!this.f1498q.d(3).isEmpty()) {
            this.f1498q.d(1).put(i.f1475g[3].f1505b, h.f(iArr[3], this.f1498q.e()));
        }
        bVar.D(i14);
        bVar.write(f1497z);
        bVar.t(this.f1498q.e() == ByteOrder.BIG_ENDIAN ? (short) 19789 : (short) 18761);
        bVar.b(this.f1498q.e());
        bVar.D(42);
        bVar.A(8L);
        for (int i15 = 0; i15 < i.f1477i.length; i15++) {
            if (!this.f1498q.d(i15).isEmpty()) {
                bVar.D(this.f1498q.d(i15).size());
                int size2 = iArr[i15] + 2 + (this.f1498q.d(i15).size() * 12) + 4;
                for (Map.Entry<String, h> entry : this.f1498q.d(i15).entrySet()) {
                    int i16 = ((k) p340w0.f.h(i.b.f1486f.get(i15).get(entry.getKey()), "Tag not supported: " + entry.getKey() + ". Tag needs to be ported from ExifInterface to ExifData.")).f1504a;
                    h value = entry.getValue();
                    int iJ2 = value.j();
                    bVar.D(i16);
                    bVar.D(value.f1467a);
                    bVar.p(value.f1468b);
                    if (iJ2 > 4) {
                        bVar.A(size2);
                        size2 += iJ2;
                    } else {
                        bVar.write(value.f1470d);
                        if (iJ2 < 4) {
                            while (iJ2 < 4) {
                                bVar.c(0);
                                iJ2++;
                            }
                        }
                    }
                }
                bVar.A(0L);
                Iterator<Map.Entry<String, h>> it2 = this.f1498q.d(i15).entrySet().iterator();
                while (it2.hasNext()) {
                    byte[] bArr = it2.next().getValue().f1470d;
                    if (bArr.length > 4) {
                        bVar.write(bArr, 0, bArr.length);
                    }
                }
            }
        }
        bVar.b(ByteOrder.BIG_ENDIAN);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] bArr, int i10, int i11) throws IOException {
        while (true) {
            int i12 = this.f1502x;
            if ((i12 <= 0 && this.f1503y <= 0 && this.f1501w == 2) || i11 <= 0) {
                break;
            }
            if (i12 > 0) {
                int iMin = Math.min(i11, i12);
                i11 -= iMin;
                this.f1502x -= iMin;
                i10 += iMin;
            }
            int i13 = this.f1503y;
            if (i13 > 0) {
                int iMin2 = Math.min(i11, i13);
                ((FilterOutputStream) this).out.write(bArr, i10, iMin2);
                i11 -= iMin2;
                this.f1503y -= iMin2;
                i10 += iMin2;
            }
            if (i11 == 0) {
                return;
            }
            int i14 = this.f1501w;
            if (i14 == 0) {
                int iB = b(2, bArr, i10, i11);
                i10 += iB;
                i11 -= iB;
                if (this.f1500v.position() < 2) {
                    return;
                }
                this.f1500v.rewind();
                if (this.f1500v.getShort() != -40) {
                    throw new IOException("Not a valid jpeg image, cannot write exif");
                }
                ((FilterOutputStream) this).out.write(this.f1500v.array(), 0, 2);
                this.f1501w = 1;
                this.f1500v.rewind();
                b bVar = new b(((FilterOutputStream) this).out, ByteOrder.BIG_ENDIAN);
                bVar.t((short) -31);
                c(bVar);
            } else if (i14 != 1) {
                continue;
            } else {
                int iB2 = b(4, bArr, i10, i11);
                i10 += iB2;
                i11 -= iB2;
                if (this.f1500v.position() == 2 && this.f1500v.getShort() == -39) {
                    ((FilterOutputStream) this).out.write(this.f1500v.array(), 0, 2);
                    this.f1500v.rewind();
                }
                if (this.f1500v.position() < 4) {
                    return;
                }
                this.f1500v.rewind();
                short s10 = this.f1500v.getShort();
                if (s10 == -31) {
                    this.f1502x = (this.f1500v.getShort() & 65535) - 2;
                    this.f1501w = 2;
                } else if (a.a(s10)) {
                    ((FilterOutputStream) this).out.write(this.f1500v.array(), 0, 4);
                    this.f1501w = 2;
                } else {
                    ((FilterOutputStream) this).out.write(this.f1500v.array(), 0, 4);
                    this.f1503y = (this.f1500v.getShort() & 65535) - 2;
                }
                this.f1500v.rewind();
            }
        }
        if (i11 > 0) {
            ((FilterOutputStream) this).out.write(bArr, i10, i11);
        }
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(int i10) throws IOException {
        byte[] bArr = this.f1499u;
        bArr[0] = (byte) (i10 & 255);
        write(bArr);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }
}
