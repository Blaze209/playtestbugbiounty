package Ae;

import java.io.EOFException;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import ze.A;
import ze.C3370b;
import ze.C3373e;
import ze.G;
import ze.P;

/* JADX INFO: compiled from: Buffer.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\u001a7\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\t\u0010\n\u001a\u001b\u0010\u000f\u001a\u00020\u000e*\u00020\u000b2\u0006\u0010\r\u001a\u00020\fH\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a%\u0010\u0014\u001a\u00020\u0002*\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0013\u001a\u00020\bH\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u001b\u0010\u0018\u001a\u00020\u0016*\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u0016H\u0000¢\u0006\u0004\b\u0018\u0010\u0019\" \u0010\u001f\u001a\u00020\u00048\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b\u0018\u0010\u001a\u0012\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001b\u0010\u001c¨\u0006 "}, d2 = {"Lze/G;", "segment", "", "segmentPos", "", "bytes", "bytesOffset", "bytesLimit", "", "c", "(Lze/G;I[BII)Z", "Lze/e;", "", "newline", "", "d", "(Lze/e;J)Ljava/lang/String;", "Lze/A;", "options", "selectTruncated", "e", "(Lze/e;Lze/A;Z)I", "Lze/e$a;", "unsafeCursor", "a", "(Lze/e;Lze/e$a;)Lze/e$a;", "[B", "b", "()[B", "getHEX_DIGIT_BYTES$annotations", "()V", "HEX_DIGIT_BYTES", "okio"}, k = 2, mv = {1, 9, 0}, xi = 48)
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final byte[] f582a = P.a("0123456789abcdef");

    public static final C3373e.a a(C3373e c3373e, C3373e.a unsafeCursor) {
        l.g(c3373e, "<this>");
        l.g(unsafeCursor, "unsafeCursor");
        C3373e.a aVarG = C3370b.g(unsafeCursor);
        if (aVarG.buffer != null) {
            throw new IllegalStateException("already attached to a buffer");
        }
        aVarG.buffer = c3373e;
        aVarG.readWrite = true;
        return aVarG;
    }

    public static final byte[] b() {
        return f582a;
    }

    public static final boolean c(G segment, int i10, byte[] bytes, int i11, int i12) {
        l.g(segment, "segment");
        l.g(bytes, "bytes");
        int i13 = segment.limit;
        byte[] bArr = segment.data;
        while (i11 < i12) {
            if (i10 == i13) {
                segment = segment.next;
                l.d(segment);
                byte[] bArr2 = segment.data;
                bArr = bArr2;
                i10 = segment.pos;
                i13 = segment.limit;
            }
            if (bArr[i10] != bytes[i11]) {
                return false;
            }
            i10++;
            i11++;
        }
        return true;
    }

    public static final String d(C3373e c3373e, long j10) throws EOFException {
        l.g(c3373e, "<this>");
        if (j10 > 0) {
            long j11 = j10 - 1;
            if (c3373e.m0(j11) == 13) {
                String strU = c3373e.u(j11);
                c3373e.skip(2L);
                return strU;
            }
        }
        String strU2 = c3373e.u(j10);
        c3373e.skip(1L);
        return strU2;
    }

    public static final int e(C3373e c3373e, A options, boolean z10) {
        int i10;
        int i11;
        G g10;
        int i12;
        int i13;
        l.g(c3373e, "<this>");
        l.g(options, "options");
        G g11 = c3373e.head;
        if (g11 == null) {
            return z10 ? -2 : -1;
        }
        byte[] bArr = g11.data;
        int i14 = g11.pos;
        int i15 = g11.limit;
        int[] iArrO = options.getTrie();
        G g12 = g11;
        int i16 = -1;
        int i17 = 0;
        loop0: while (true) {
            int i18 = i17 + 1;
            int i19 = iArrO[i17];
            int i20 = i17 + 2;
            int i21 = iArrO[i18];
            if (i21 != -1) {
                i16 = i21;
            }
            if (g12 == null) {
                break;
            }
            if (i19 >= 0) {
                i10 = i14 + 1;
                int i22 = bArr[i14] & 255;
                int i23 = i20 + i19;
                while (i20 != i23) {
                    if (i22 == iArrO[i20]) {
                        i11 = iArrO[i20 + i19];
                        if (i10 == i15) {
                            g12 = g12.next;
                            l.d(g12);
                            i10 = g12.pos;
                            bArr = g12.data;
                            i15 = g12.limit;
                            if (g12 == g11) {
                                g12 = null;
                            }
                        }
                    } else {
                        i20++;
                    }
                }
                return i16;
            }
            int i24 = i20 + (i19 * (-1));
            while (true) {
                int i25 = i14 + 1;
                int i26 = i20 + 1;
                if ((bArr[i14] & 255) != iArrO[i20]) {
                    return i16;
                }
                boolean z11 = i26 == i24;
                if (i25 == i15) {
                    l.d(g12);
                    G g13 = g12.next;
                    l.d(g13);
                    i13 = g13.pos;
                    byte[] bArr2 = g13.data;
                    i12 = g13.limit;
                    if (g13 != g11) {
                        g10 = g13;
                        bArr = bArr2;
                    } else {
                        if (!z11) {
                            break loop0;
                        }
                        bArr = bArr2;
                        g10 = null;
                    }
                } else {
                    g10 = g12;
                    i12 = i15;
                    i13 = i25;
                }
                if (z11) {
                    i11 = iArrO[i26];
                    i10 = i13;
                    i15 = i12;
                    g12 = g10;
                    break;
                }
                i14 = i13;
                i15 = i12;
                g12 = g10;
                i20 = i26;
            }
            if (i11 >= 0) {
                return i11;
            }
            i17 = -i11;
            i14 = i10;
        }
        if (z10) {
            return -2;
        }
        return i16;
    }

    public static /* synthetic */ int f(C3373e c3373e, A a10, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return e(c3373e, a10, z10);
    }
}
