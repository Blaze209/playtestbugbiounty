package U1;

import T8.AbstractC1093y;
import Z0.H;
import Z0.I;
import com.reactnativecommunity.clipboard.ClipboardModule;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import p037c1.B;
import p037c1.C;
import p037c1.S;
import p037c1.r;

/* JADX INFO: compiled from: Id3Decoder.java */
/* JADX INFO: loaded from: classes.dex */
public final class h extends P1.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f9381b = new a() { // from class: U1.g
        @Override // U1.h.a
        public final boolean a(int i10, int i11, int i12, int i13, int i14) {
            return h.A(i10, i11, i12, i13, i14);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f9382a;

    /* JADX INFO: compiled from: Id3Decoder.java */
    public interface a {
        boolean a(int i10, int i11, int i12, int i13, int i14);
    }

    /* JADX INFO: compiled from: Id3Decoder.java */
    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f9383a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f9384b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f9385c;

        public b(int i10, boolean z10, int i11) {
            this.f9383a = i10;
            this.f9384b = z10;
            this.f9385c = i11;
        }
    }

    public h() {
        this(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean A(int i10, int i11, int i12, int i13, int i14) {
        return false;
    }

    private static int B(C c10, int i10) {
        byte[] bArrE = c10.e();
        int iF = c10.f();
        int i11 = iF;
        while (true) {
            int i12 = i11 + 1;
            if (i12 >= iF + i10) {
                return i10;
            }
            if ((bArrE[i11] & 255) == 255 && bArrE[i12] == 0) {
                System.arraycopy(bArrE, i11 + 2, bArrE, i12, (i10 - (i11 - iF)) - 2);
                i10--;
            }
            i11 = i12;
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x007c A[PHI: r3
      0x007c: PHI (r3v16 int) = (r3v5 int), (r3v19 int) binds: [B:42:0x0089, B:33:0x0079] A[DONT_GENERATE, DONT_INLINE]] */
    private static boolean C(C c10, int i10, int i11, boolean z10) {
        int iK;
        long jK;
        int iN;
        int i12;
        int iF = c10.f();
        while (true) {
            try {
                boolean z11 = true;
                if (c10.a() < i11) {
                    c10.U(iF);
                    return true;
                }
                if (i10 >= 3) {
                    iK = c10.q();
                    jK = c10.J();
                    iN = c10.N();
                } else {
                    iK = c10.K();
                    jK = c10.K();
                    iN = 0;
                }
                if (iK == 0 && jK == 0 && iN == 0) {
                    c10.U(iF);
                    return true;
                }
                if (i10 == 4 && !z10) {
                    if ((8421504 & jK) != 0) {
                        c10.U(iF);
                        return false;
                    }
                    jK = (((jK >> 24) & 255) << 21) | (jK & 255) | (((jK >> 8) & 255) << 7) | (((jK >> 16) & 255) << 14);
                }
                if (i10 == 4) {
                    i12 = (iN & 64) != 0 ? 1 : 0;
                    if ((iN & 1) == 0) {
                        z11 = false;
                    }
                } else if (i10 == 3) {
                    i12 = (iN & 32) != 0 ? 1 : 0;
                    if ((iN & 128) == 0) {
                        z11 = false;
                    }
                } else {
                    i12 = 0;
                    z11 = false;
                }
                if (z11) {
                    i12 += 4;
                }
                if (jK < i12) {
                    c10.U(iF);
                    return false;
                }
                if (c10.a() < jK) {
                    c10.U(iF);
                    return false;
                }
                c10.V((int) jK);
            } catch (Throwable th) {
                c10.U(iF);
                throw th;
            }
        }
    }

    private static byte[] d(byte[] bArr, int i10, int i11) {
        return i11 <= i10 ? S.f22452f : Arrays.copyOfRange(bArr, i10, i11);
    }

    private static U1.a f(C c10, int i10, int i11) {
        int iZ;
        String str;
        int iH = c10.H();
        Charset charsetW = w(iH);
        int i12 = i10 - 1;
        byte[] bArr = new byte[i12];
        c10.l(bArr, 0, i12);
        if (i11 == 2) {
            str = "image/" + S8.b.e(new String(bArr, 0, 3, S8.d.f7950b));
            if (ClipboardModule.MIMETYPE_JPG.equals(str)) {
                str = ClipboardModule.MIMETYPE_JPEG;
            }
            iZ = 2;
        } else {
            iZ = z(bArr, 0);
            String strE = S8.b.e(new String(bArr, 0, iZ, S8.d.f7950b));
            if (strE.indexOf(47) == -1) {
                str = "image/" + strE;
            } else {
                str = strE;
            }
        }
        int i13 = bArr[iZ + 1] & 255;
        int i14 = iZ + 2;
        int iY = y(bArr, i14, iH);
        return new U1.a(str, new String(bArr, i14, iY - i14, charsetW), i13, d(bArr, iY + v(iH), i12));
    }

    private static U1.b g(C c10, int i10, String str) {
        byte[] bArr = new byte[i10];
        c10.l(bArr, 0, i10);
        return new U1.b(str, bArr);
    }

    private static c h(C c10, int i10, int i11, boolean z10, int i12, a aVar) {
        int iF = c10.f();
        int iZ = z(c10.e(), iF);
        String str = new String(c10.e(), iF, iZ - iF, S8.d.f7950b);
        c10.U(iZ + 1);
        int iQ = c10.q();
        int iQ2 = c10.q();
        long J10 = c10.J();
        long j10 = J10 == 4294967295L ? -1L : J10;
        long J11 = c10.J();
        long j11 = J11 == 4294967295L ? -1L : J11;
        ArrayList arrayList = new ArrayList();
        int i13 = iF + i10;
        while (c10.f() < i13) {
            i iVarK = k(i11, c10, z10, i12, aVar);
            if (iVarK != null) {
                arrayList.add(iVarK);
            }
        }
        return new c(str, iQ, iQ2, j10, j11, (i[]) arrayList.toArray(new i[0]));
    }

    private static d i(C c10, int i10, int i11, boolean z10, int i12, a aVar) {
        int iF = c10.f();
        int iZ = z(c10.e(), iF);
        String str = new String(c10.e(), iF, iZ - iF, S8.d.f7950b);
        c10.U(iZ + 1);
        int iH = c10.H();
        boolean z11 = (iH & 2) != 0;
        boolean z12 = (iH & 1) != 0;
        int iH2 = c10.H();
        String[] strArr = new String[iH2];
        for (int i13 = 0; i13 < iH2; i13++) {
            int iF2 = c10.f();
            int iZ2 = z(c10.e(), iF2);
            strArr[i13] = new String(c10.e(), iF2, iZ2 - iF2, S8.d.f7950b);
            c10.U(iZ2 + 1);
        }
        ArrayList arrayList = new ArrayList();
        int i14 = iF + i10;
        while (c10.f() < i14) {
            i iVarK = k(i11, c10, z10, i12, aVar);
            if (iVarK != null) {
                arrayList.add(iVarK);
            }
        }
        return new d(str, z11, z12, strArr, (i[]) arrayList.toArray(new i[0]));
    }

    private static e j(C c10, int i10) {
        if (i10 < 4) {
            return null;
        }
        int iH = c10.H();
        Charset charsetW = w(iH);
        byte[] bArr = new byte[3];
        c10.l(bArr, 0, 3);
        String str = new String(bArr, 0, 3);
        int i11 = i10 - 4;
        byte[] bArr2 = new byte[i11];
        c10.l(bArr2, 0, i11);
        int iY = y(bArr2, 0, iH);
        String str2 = new String(bArr2, 0, iY, charsetW);
        int iV = iY + v(iH);
        return new e(str, str2, p(bArr2, iV, y(bArr2, iV, iH), charsetW));
    }

    /* JADX WARN: Code duplicated, block: B:137:0x019b  */
    /* JADX WARN: Code duplicated, block: B:144:0x01ac A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:145:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:150:0x01c6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:151:0x01c8 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:155:0x01de A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:156:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:161:0x01ed A[Catch: all -> 0x011f, Exception -> 0x0122, OutOfMemoryError -> 0x0125, TRY_LEAVE, TryCatch #2 {Exception -> 0x0122, OutOfMemoryError -> 0x0125, all -> 0x011f, blocks: (B:91:0x0119, B:99:0x012a, B:106:0x0140, B:108:0x0148, B:116:0x0162, B:125:0x017a, B:136:0x0195, B:143:0x01a7, B:149:0x01b6, B:154:0x01ce, B:160:0x01e8, B:161:0x01ed), top: B:171:0x010f }] */
    private static i k(int i10, C c10, boolean z10, int i11, a aVar) {
        int iL;
        int i12;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        i iVarG;
        int iH = c10.H();
        int iH2 = c10.H();
        int iH3 = c10.H();
        int iH4 = i10 >= 3 ? c10.H() : 0;
        if (i10 == 4) {
            iL = c10.L();
            if (!z10) {
                iL = (((iL >> 24) & 255) << 21) | (iL & 255) | (((iL >> 8) & 255) << 7) | (((iL >> 16) & 255) << 14);
            }
        } else {
            iL = i10 == 3 ? c10.L() : c10.K();
        }
        int iB = iL;
        int iN = i10 >= 3 ? c10.N() : 0;
        i iVar = null;
        if (iH == 0 && iH2 == 0 && iH3 == 0 && iH4 == 0 && iB == 0 && iN == 0) {
            c10.U(c10.g());
            return null;
        }
        int iF = c10.f() + iB;
        if (iF > c10.g()) {
            r.i("Id3Decoder", "Frame size exceeds remaining tag data");
            c10.U(c10.g());
            return null;
        }
        if (aVar != null) {
            i12 = iF;
            if (!aVar.a(i10, iH, iH2, iH3, iH4)) {
                c10.U(i12);
                return null;
            }
        } else {
            i12 = iF;
        }
        if (i10 == 3) {
            boolean z16 = (iN & 128) != 0;
            z13 = (iN & 64) != 0;
            z15 = z16;
            z14 = false;
            z12 = (iN & 32) != 0;
            z11 = z15;
        } else if (i10 == 4) {
            z12 = (iN & 64) != 0;
            boolean z17 = (iN & 8) != 0;
            boolean z18 = (iN & 4) != 0;
            z14 = (iN & 2) != 0;
            z15 = (iN & 1) != 0;
            z11 = z17;
            z13 = z18;
        } else {
            z11 = false;
            z12 = false;
            z13 = false;
            z14 = false;
            z15 = false;
        }
        if (z11 || z13) {
            r.i("Id3Decoder", "Skipping unsupported compressed or encrypted frame");
            c10.U(i12);
            return null;
        }
        if (z12) {
            iB--;
            c10.V(1);
        }
        if (z15) {
            iB -= 4;
            c10.V(4);
        }
        if (z14) {
            iB = B(c10, iB);
        }
        try {
            if (iH == 84 && iH2 == 88 && iH3 == 88 && (i10 == 2 || iH4 == 88)) {
                iVarG = s(c10, iB);
            } else if (iH == 84) {
                iVarG = q(c10, iB, x(i10, iH, iH2, iH3, iH4));
            } else if (iH == 87 && iH2 == 88 && iH3 == 88 && (i10 == 2 || iH4 == 88)) {
                iVarG = u(c10, iB);
            } else if (iH == 87) {
                iVarG = t(c10, iB, x(i10, iH, iH2, iH3, iH4));
            } else if (iH == 80 && iH2 == 82 && iH3 == 73 && iH4 == 86) {
                iVarG = o(c10, iB);
            } else if (iH == 71 && iH2 == 69 && iH3 == 79 && (iH4 == 66 || i10 == 2)) {
                iVarG = l(c10, iB);
            } else if (i10 == 2) {
                if (iH == 80 && iH2 == 73 && iH3 == 67) {
                    iVarG = f(c10, iB, i10);
                } else if (iH != 67 && iH2 == 79 && iH3 == 77 && (iH4 == 77 || i10 == 2)) {
                    iVarG = j(c10, iB);
                } else if (iH != 67 && iH2 == 72 && iH3 == 65 && iH4 == 80) {
                    iVarG = h(c10, iB, i10, z10, i11, aVar);
                } else if (iH != 67 && iH2 == 84 && iH3 == 79 && iH4 == 67) {
                    iVarG = i(c10, iB, i10, z10, i11, aVar);
                } else if (iH != 77 && iH2 == 76 && iH3 == 76 && iH4 == 84) {
                    iVarG = n(c10, iB);
                } else {
                    iVarG = g(c10, iB, x(i10, iH, iH2, iH3, iH4));
                }
            } else if (iH == 65 && iH2 == 80 && iH3 == 73 && iH4 == 67) {
                iVarG = f(c10, iB, i10);
            } else if (iH != 67) {
                if (iH != 67) {
                    if (iH != 67) {
                        if (iH != 77) {
                            iVarG = g(c10, iB, x(i10, iH, iH2, iH3, iH4));
                        } else {
                            iVarG = g(c10, iB, x(i10, iH, iH2, iH3, iH4));
                        }
                    } else if (iH != 77) {
                        iVarG = g(c10, iB, x(i10, iH, iH2, iH3, iH4));
                    } else {
                        iVarG = g(c10, iB, x(i10, iH, iH2, iH3, iH4));
                    }
                } else if (iH != 67) {
                    if (iH != 77) {
                        iVarG = g(c10, iB, x(i10, iH, iH2, iH3, iH4));
                    } else {
                        iVarG = g(c10, iB, x(i10, iH, iH2, iH3, iH4));
                    }
                } else if (iH != 77) {
                    iVarG = g(c10, iB, x(i10, iH, iH2, iH3, iH4));
                } else {
                    iVarG = g(c10, iB, x(i10, iH, iH2, iH3, iH4));
                }
            } else if (iH != 67) {
                if (iH != 67) {
                    if (iH != 77) {
                        iVarG = g(c10, iB, x(i10, iH, iH2, iH3, iH4));
                    } else {
                        iVarG = g(c10, iB, x(i10, iH, iH2, iH3, iH4));
                    }
                } else if (iH != 77) {
                    iVarG = g(c10, iB, x(i10, iH, iH2, iH3, iH4));
                } else {
                    iVarG = g(c10, iB, x(i10, iH, iH2, iH3, iH4));
                }
            } else if (iH != 67) {
                if (iH != 77) {
                    iVarG = g(c10, iB, x(i10, iH, iH2, iH3, iH4));
                } else {
                    iVarG = g(c10, iB, x(i10, iH, iH2, iH3, iH4));
                }
            } else if (iH != 77) {
                iVarG = g(c10, iB, x(i10, iH, iH2, iH3, iH4));
            } else {
                iVarG = g(c10, iB, x(i10, iH, iH2, iH3, iH4));
            }
            c10.U(i12);
            iVar = iVarG;
            e = null;
        } catch (Exception e10) {
            e = e10;
        } catch (OutOfMemoryError e11) {
            e = e11;
        } finally {
            c10.U(i12);
        }
        if (iVar == null) {
            r.j("Id3Decoder", "Failed to decode frame: id=" + x(i10, iH, iH2, iH3, iH4) + ", frameSize=" + iB, e);
        }
        return iVar;
    }

    private static f l(C c10, int i10) {
        int iH = c10.H();
        Charset charsetW = w(iH);
        int i11 = i10 - 1;
        byte[] bArr = new byte[i11];
        c10.l(bArr, 0, i11);
        int iZ = z(bArr, 0);
        String strT = I.t(new String(bArr, 0, iZ, S8.d.f7950b));
        int i12 = iZ + 1;
        int iY = y(bArr, i12, iH);
        String strP = p(bArr, i12, iY, charsetW);
        int iV = iY + v(iH);
        int iY2 = y(bArr, iV, iH);
        return new f(strT, strP, p(bArr, iV, iY2, charsetW), d(bArr, iY2 + v(iH), i11));
    }

    private static b m(C c10) {
        if (c10.a() < 10) {
            r.i("Id3Decoder", "Data too short to be an ID3 tag");
            return null;
        }
        int iK = c10.K();
        if (iK != 4801587) {
            r.i("Id3Decoder", "Unexpected first three bytes of ID3 tag header: 0x" + String.format("%06X", Integer.valueOf(iK)));
            return null;
        }
        int iH = c10.H();
        c10.V(1);
        int iH2 = c10.H();
        int iG = c10.G();
        if (iH == 2) {
            if ((iH2 & 64) != 0) {
                r.i("Id3Decoder", "Skipped ID3 tag with majorVersion=2 and undefined compression scheme");
                return null;
            }
        } else if (iH == 3) {
            if ((iH2 & 64) != 0) {
                int iQ = c10.q();
                c10.V(iQ);
                iG -= iQ + 4;
            }
        } else {
            if (iH != 4) {
                r.i("Id3Decoder", "Skipped ID3 tag with unsupported majorVersion=" + iH);
                return null;
            }
            if ((iH2 & 64) != 0) {
                int iG2 = c10.G();
                c10.V(iG2 - 4);
                iG -= iG2;
            }
            if ((iH2 & 16) != 0) {
                iG -= 10;
            }
        }
        return new b(iH, iH < 4 && (iH2 & 128) != 0, iG);
    }

    private static l n(C c10, int i10) {
        int iN = c10.N();
        int iK = c10.K();
        int iK2 = c10.K();
        int iH = c10.H();
        int iH2 = c10.H();
        B b10 = new B();
        b10.m(c10);
        int i11 = ((i10 - 10) * 8) / (iH + iH2);
        int[] iArr = new int[i11];
        int[] iArr2 = new int[i11];
        for (int i12 = 0; i12 < i11; i12++) {
            int iH3 = b10.h(iH);
            int iH4 = b10.h(iH2);
            iArr[i12] = iH3;
            iArr2[i12] = iH4;
        }
        return new l(iN, iK, iK2, iArr, iArr2);
    }

    private static m o(C c10, int i10) {
        byte[] bArr = new byte[i10];
        c10.l(bArr, 0, i10);
        int iZ = z(bArr, 0);
        return new m(new String(bArr, 0, iZ, S8.d.f7950b), d(bArr, iZ + 1, i10));
    }

    private static String p(byte[] bArr, int i10, int i11, Charset charset) {
        return (i11 <= i10 || i11 > bArr.length) ? "" : new String(bArr, i10, i11 - i10, charset);
    }

    private static n q(C c10, int i10, String str) {
        if (i10 < 1) {
            return null;
        }
        int iH = c10.H();
        int i11 = i10 - 1;
        byte[] bArr = new byte[i11];
        c10.l(bArr, 0, i11);
        return new n(str, null, r(bArr, iH, 0));
    }

    private static AbstractC1093y<String> r(byte[] bArr, int i10, int i11) {
        if (i11 >= bArr.length) {
            return AbstractC1093y.A("");
        }
        AbstractC1093y.a aVarS = AbstractC1093y.s();
        int iY = y(bArr, i11, i10);
        while (i11 < iY) {
            aVarS.a(new String(bArr, i11, iY - i11, w(i10)));
            i11 = v(i10) + iY;
            iY = y(bArr, i11, i10);
        }
        AbstractC1093y<String> abstractC1093yK = aVarS.k();
        return abstractC1093yK.isEmpty() ? AbstractC1093y.A("") : abstractC1093yK;
    }

    private static n s(C c10, int i10) {
        if (i10 < 1) {
            return null;
        }
        int iH = c10.H();
        int i11 = i10 - 1;
        byte[] bArr = new byte[i11];
        c10.l(bArr, 0, i11);
        int iY = y(bArr, 0, iH);
        return new n("TXXX", new String(bArr, 0, iY, w(iH)), r(bArr, iH, iY + v(iH)));
    }

    private static o t(C c10, int i10, String str) {
        byte[] bArr = new byte[i10];
        c10.l(bArr, 0, i10);
        return new o(str, null, new String(bArr, 0, z(bArr, 0), S8.d.f7950b));
    }

    private static o u(C c10, int i10) {
        if (i10 < 1) {
            return null;
        }
        int iH = c10.H();
        int i11 = i10 - 1;
        byte[] bArr = new byte[i11];
        c10.l(bArr, 0, i11);
        int iY = y(bArr, 0, iH);
        String str = new String(bArr, 0, iY, w(iH));
        int iV = iY + v(iH);
        return new o("WXXX", str, p(bArr, iV, z(bArr, iV), S8.d.f7950b));
    }

    private static int v(int i10) {
        return (i10 == 0 || i10 == 3) ? 1 : 2;
    }

    private static Charset w(int i10) {
        if (i10 == 1) {
            return S8.d.f7954f;
        }
        if (i10 != 2) {
            return i10 != 3 ? S8.d.f7950b : S8.d.f7951c;
        }
        return S8.d.f7952d;
    }

    private static String x(int i10, int i11, int i12, int i13, int i14) {
        return i10 == 2 ? String.format(Locale.US, "%c%c%c", Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13)) : String.format(Locale.US, "%c%c%c%c", Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14));
    }

    private static int y(byte[] bArr, int i10, int i11) {
        int iZ = z(bArr, i10);
        if (i11 == 0 || i11 == 3) {
            return iZ;
        }
        while (iZ < bArr.length - 1) {
            if ((iZ - i10) % 2 == 0 && bArr[iZ + 1] == 0) {
                return iZ;
            }
            iZ = z(bArr, iZ + 1);
        }
        return bArr.length;
    }

    private static int z(byte[] bArr, int i10) {
        while (i10 < bArr.length) {
            if (bArr[i10] == 0) {
                return i10;
            }
            i10++;
        }
        return bArr.length;
    }

    @Override // P1.c
    protected H b(P1.b bVar, ByteBuffer byteBuffer) {
        return e(byteBuffer.array(), byteBuffer.limit());
    }

    public H e(byte[] bArr, int i10) {
        ArrayList arrayList = new ArrayList();
        C c10 = new C(bArr, i10);
        b bVarM = m(c10);
        if (bVarM == null) {
            return null;
        }
        int iF = c10.f();
        int i11 = bVarM.f9383a == 2 ? 6 : 10;
        int iB = bVarM.f9385c;
        if (bVarM.f9384b) {
            iB = B(c10, bVarM.f9385c);
        }
        c10.T(iF + iB);
        boolean z10 = false;
        if (!C(c10, bVarM.f9383a, i11, false)) {
            if (bVarM.f9383a != 4 || !C(c10, 4, i11, true)) {
                r.i("Id3Decoder", "Failed to validate ID3 tag with majorVersion=" + bVarM.f9383a);
                return null;
            }
            z10 = true;
        }
        while (c10.a() >= i11) {
            i iVarK = k(bVarM.f9383a, c10, z10, i11, this.f9382a);
            if (iVarK != null) {
                arrayList.add(iVarK);
            }
        }
        return new H(arrayList);
    }

    public h(a aVar) {
        this.f9382a = aVar;
    }
}
