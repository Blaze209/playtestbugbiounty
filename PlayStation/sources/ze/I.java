package ze;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import kotlin.Metadata;
import p277rc.C3175i;

/* JADX INFO: compiled from: SegmentedByteString.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0005\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u0000\n\u0002\b\f\b\u0000\u0018\u00002\u00020\u0001B\u001f\b\u0000\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\u000f\u0010\nJ\u0017\u0010\u0011\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u000bH\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0016\u001a\u00020\u00012\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0013H\u0010¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0013H\u0010¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ'\u0010%\u001a\u00020$2\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020\u00132\u0006\u0010#\u001a\u00020\u0013H\u0010¢\u0006\u0004\b%\u0010&J/\u0010*\u001a\u00020)2\u0006\u0010\"\u001a\u00020\u00132\u0006\u0010'\u001a\u00020\u00012\u0006\u0010(\u001a\u00020\u00132\u0006\u0010#\u001a\u00020\u0013H\u0016¢\u0006\u0004\b*\u0010+J/\u0010,\u001a\u00020)2\u0006\u0010\"\u001a\u00020\u00132\u0006\u0010'\u001a\u00020\u00032\u0006\u0010(\u001a\u00020\u00132\u0006\u0010#\u001a\u00020\u0013H\u0016¢\u0006\u0004\b,\u0010-J\u001f\u0010/\u001a\u00020\u00132\u0006\u0010'\u001a\u00020\u00032\u0006\u0010.\u001a\u00020\u0013H\u0016¢\u0006\u0004\b/\u00100J\u001f\u00101\u001a\u00020\u00132\u0006\u0010'\u001a\u00020\u00032\u0006\u0010.\u001a\u00020\u0013H\u0016¢\u0006\u0004\b1\u00100J\u000f\u00102\u001a\u00020\u0003H\u0010¢\u0006\u0004\b2\u0010\u001fJ\u001a\u00104\u001a\u00020)2\b\u0010'\u001a\u0004\u0018\u000103H\u0096\u0002¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020\u0013H\u0016¢\u0006\u0004\b6\u0010\u001dJ\u000f\u00107\u001a\u00020\u000bH\u0016¢\u0006\u0004\b7\u0010\rR \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b1\u00108\u001a\u0004\b9\u0010:R\u001a\u0010\u0006\u001a\u00020\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>¨\u0006?"}, d2 = {"Lze/I;", "Lze/h;", "", "", "segments", "", "directory", "<init>", "([[B[I)V", "S", "()Lze/h;", "", "b", "()Ljava/lang/String;", "p", "M", "algorithm", "f", "(Ljava/lang/String;)Lze/h;", "", "beginIndex", "endIndex", "K", "(II)Lze/h;", "pos", "", "w", "(I)B", "n", "()I", "N", "()[B", "Lze/e;", "buffer", "offset", "byteCount", "Lqc/E;", "P", "(Lze/e;II)V", "other", "otherOffset", "", "C", "(ILze/h;II)Z", "D", "(I[BII)Z", "fromIndex", "t", "([BI)I", "y", "v", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "[[B", "R", "()[[B", "z", "[I", "Q", "()[I", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class I extends C3376h {

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final transient byte[][] segments;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private final transient int[] directory;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public I(byte[][] segments, int[] directory) {
        super(C3376h.f50862x.getData());
        kotlin.jvm.internal.l.g(segments, "segments");
        kotlin.jvm.internal.l.g(directory, "directory");
        this.segments = segments;
        this.directory = directory;
    }

    private final C3376h S() {
        return new C3376h(N());
    }

    @Override // ze.C3376h
    public boolean C(int offset, C3376h other, int otherOffset, int byteCount) {
        kotlin.jvm.internal.l.g(other, "other");
        if (offset < 0 || offset > I() - byteCount) {
            return false;
        }
        int i10 = byteCount + offset;
        int iB = Ae.e.b(this, offset);
        while (offset < i10) {
            int i11 = iB == 0 ? 0 : getDirectory()[iB - 1];
            int i12 = getDirectory()[iB] - i11;
            int i13 = getDirectory()[getSegments().length + iB];
            int iMin = Math.min(i10, i12 + i11) - offset;
            if (!other.D(otherOffset, getSegments()[iB], i13 + (offset - i11), iMin)) {
                return false;
            }
            otherOffset += iMin;
            offset += iMin;
            iB++;
        }
        return true;
    }

    @Override // ze.C3376h
    public boolean D(int offset, byte[] other, int otherOffset, int byteCount) {
        kotlin.jvm.internal.l.g(other, "other");
        if (offset < 0 || offset > I() - byteCount || otherOffset < 0 || otherOffset > other.length - byteCount) {
            return false;
        }
        int i10 = byteCount + offset;
        int iB = Ae.e.b(this, offset);
        while (offset < i10) {
            int i11 = iB == 0 ? 0 : getDirectory()[iB - 1];
            int i12 = getDirectory()[iB] - i11;
            int i13 = getDirectory()[getSegments().length + iB];
            int iMin = Math.min(i10, i12 + i11) - offset;
            if (!C3370b.a(getSegments()[iB], i13 + (offset - i11), other, otherOffset, iMin)) {
                return false;
            }
            otherOffset += iMin;
            offset += iMin;
            iB++;
        }
        return true;
    }

    @Override // ze.C3376h
    public C3376h K(int beginIndex, int endIndex) {
        int iE = C3370b.e(this, endIndex);
        if (beginIndex < 0) {
            throw new IllegalArgumentException(("beginIndex=" + beginIndex + " < 0").toString());
        }
        if (iE > I()) {
            throw new IllegalArgumentException(("endIndex=" + iE + " > length(" + I() + ')').toString());
        }
        int i10 = iE - beginIndex;
        if (i10 < 0) {
            throw new IllegalArgumentException(("endIndex=" + iE + " < beginIndex=" + beginIndex).toString());
        }
        if (beginIndex == 0 && iE == I()) {
            return this;
        }
        if (beginIndex == iE) {
            return C3376h.f50862x;
        }
        int iB = Ae.e.b(this, beginIndex);
        int iB2 = Ae.e.b(this, iE - 1);
        byte[][] bArr = (byte[][]) C3175i.n(getSegments(), iB, iB2 + 1);
        int[] iArr = new int[bArr.length * 2];
        if (iB <= iB2) {
            int i11 = iB;
            int i12 = 0;
            while (true) {
                iArr[i12] = Math.min(getDirectory()[i11] - beginIndex, i10);
                int i13 = i12 + 1;
                iArr[i12 + bArr.length] = getDirectory()[getSegments().length + i11];
                if (i11 == iB2) {
                    break;
                }
                i11++;
                i12 = i13;
            }
        }
        int i14 = iB != 0 ? getDirectory()[iB - 1] : 0;
        int length = bArr.length;
        iArr[length] = iArr[length] + (beginIndex - i14);
        return new I(bArr, iArr);
    }

    @Override // ze.C3376h
    public C3376h M() {
        return S().M();
    }

    @Override // ze.C3376h
    public byte[] N() {
        byte[] bArr = new byte[I()];
        int length = getSegments().length;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        while (i10 < length) {
            int i13 = getDirectory()[length + i10];
            int i14 = getDirectory()[i10];
            int i15 = i14 - i11;
            C3175i.f(getSegments()[i10], bArr, i12, i13, i13 + i15);
            i12 += i15;
            i10++;
            i11 = i14;
        }
        return bArr;
    }

    @Override // ze.C3376h
    public void P(C3373e buffer, int offset, int byteCount) {
        kotlin.jvm.internal.l.g(buffer, "buffer");
        int i10 = offset + byteCount;
        int iB = Ae.e.b(this, offset);
        while (offset < i10) {
            int i11 = iB == 0 ? 0 : getDirectory()[iB - 1];
            int i12 = getDirectory()[iB] - i11;
            int i13 = getDirectory()[getSegments().length + iB];
            int iMin = Math.min(i10, i12 + i11) - offset;
            int i14 = i13 + (offset - i11);
            G g10 = new G(getSegments()[iB], i14, i14 + iMin, true, false);
            G g11 = buffer.head;
            if (g11 == null) {
                g10.prev = g10;
                g10.next = g10;
                buffer.head = g10;
            } else {
                kotlin.jvm.internal.l.d(g11);
                G g12 = g11.prev;
                kotlin.jvm.internal.l.d(g12);
                g12.c(g10);
            }
            offset += iMin;
            iB++;
        }
        buffer.t1(buffer.getSize() + ((long) byteCount));
    }

    /* JADX INFO: renamed from: Q, reason: from getter */
    public final int[] getDirectory() {
        return this.directory;
    }

    /* JADX INFO: renamed from: R, reason: from getter */
    public final byte[][] getSegments() {
        return this.segments;
    }

    @Override // ze.C3376h
    public String b() {
        return S().b();
    }

    @Override // ze.C3376h
    public boolean equals(Object other) {
        if (other == this) {
            return true;
        }
        if (other instanceof C3376h) {
            C3376h c3376h = (C3376h) other;
            if (c3376h.I() == I() && C(0, c3376h, 0, I())) {
                return true;
            }
        }
        return false;
    }

    @Override // ze.C3376h
    public C3376h f(String algorithm) throws NoSuchAlgorithmException {
        kotlin.jvm.internal.l.g(algorithm, "algorithm");
        MessageDigest messageDigest = MessageDigest.getInstance(algorithm);
        int length = getSegments().length;
        int i10 = 0;
        int i11 = 0;
        while (i10 < length) {
            int i12 = getDirectory()[length + i10];
            int i13 = getDirectory()[i10];
            messageDigest.update(getSegments()[i10], i12, i13 - i11);
            i10++;
            i11 = i13;
        }
        byte[] bArrDigest = messageDigest.digest();
        kotlin.jvm.internal.l.d(bArrDigest);
        return new C3376h(bArrDigest);
    }

    @Override // ze.C3376h
    public int hashCode() {
        int hashCode = getHashCode();
        if (hashCode != 0) {
            return hashCode;
        }
        int length = getSegments().length;
        int i10 = 0;
        int i11 = 1;
        int i12 = 0;
        while (i10 < length) {
            int i13 = getDirectory()[length + i10];
            int i14 = getDirectory()[i10];
            byte[] bArr = getSegments()[i10];
            int i15 = (i14 - i12) + i13;
            while (i13 < i15) {
                i11 = (i11 * 31) + bArr[i13];
                i13++;
            }
            i10++;
            i12 = i14;
        }
        E(i11);
        return i11;
    }

    @Override // ze.C3376h
    public int n() {
        return getDirectory()[getSegments().length - 1];
    }

    @Override // ze.C3376h
    public String p() {
        return S().p();
    }

    @Override // ze.C3376h
    public int t(byte[] other, int fromIndex) {
        kotlin.jvm.internal.l.g(other, "other");
        return S().t(other, fromIndex);
    }

    @Override // ze.C3376h
    public String toString() {
        return S().toString();
    }

    @Override // ze.C3376h
    public byte[] v() {
        return N();
    }

    @Override // ze.C3376h
    public byte w(int pos) {
        C3370b.b(getDirectory()[getSegments().length - 1], pos, 1L);
        int iB = Ae.e.b(this, pos);
        return getSegments()[iB][(pos - (iB == 0 ? 0 : getDirectory()[iB - 1])) + getDirectory()[getSegments().length + iB]];
    }

    @Override // ze.C3376h
    public int y(byte[] other, int fromIndex) {
        kotlin.jvm.internal.l.g(other, "other");
        return S().y(other, fromIndex);
    }
}
