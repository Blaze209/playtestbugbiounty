package p030ba;

import java.util.Map;

/* JADX INFO: compiled from: PerMessageDeflateExtension.java */
/* JADX INFO: loaded from: classes2.dex */
class A extends AbstractC1765z {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final byte[] f22031i = {0, 0, -1, -1};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f22032c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f22033d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f22034e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f22035f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f22036g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private C1743c f22037h;

    public A() {
        super("permessage-deflate");
        this.f22034e = 32768;
        this.f22035f = 32768;
    }

    private static byte[] j(byte[] bArr) {
        C1743c c1743c = new C1743c(bArr.length + 1);
        c1743c.k(bArr);
        int[] iArr = new int[1];
        boolean[] zArr = new boolean[1];
        while (p(c1743c, iArr, zArr)) {
        }
        if (zArr[0]) {
            return c1743c.r(0, ((iArr[0] - 1) / 8) - 3);
        }
        k(c1743c, iArr);
        return c1743c.r(0, ((iArr[0] - 1) / 8) + 1);
    }

    private static void k(C1743c c1743c, int[] iArr) {
        int i10 = iArr[0] % 8;
        if (i10 == 0 || i10 == 6 || i10 == 7) {
            c1743c.i(0);
        }
        iArr[0] = iArr[0] + 3;
    }

    private boolean l(byte[] bArr) {
        int i10 = this.f22035f;
        return i10 == 32768 || bArr.length < i10;
    }

    private int m(String str, String str2) throws T {
        int iN = n(str, str2);
        int i10 = 256;
        for (int i11 = 8; i11 < iN; i11++) {
            i10 *= 2;
        }
        return i10;
    }

    private int n(String str, String str2) throws T {
        int iO = o(str2);
        if (iO >= 0) {
            return iO;
        }
        throw new T(S.PERMESSAGE_DEFLATE_INVALID_MAX_WINDOW_BITS, String.format("The value of %s parameter of permessage-deflate extension is invalid: %s", str, str2));
    }

    private int o(String str) {
        if (str == null) {
            return -1;
        }
        try {
            int i10 = Integer.parseInt(str);
            if (i10 < 8 || 15 < i10) {
                return -1;
            }
            return i10;
        } catch (NumberFormatException unused) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x004f  */
    private static boolean p(C1743c c1743c, int[] iArr, boolean[] zArr) throws C1754n {
        boolean z10;
        boolean zM = c1743c.m(iArr);
        if (zM) {
            c1743c.b(iArr[0] - 1);
        }
        int iN = c1743c.n(iArr, 2);
        if (iN == 0) {
            if (t(c1743c, iArr) == 0) {
                z10 = true;
            }
            if (c1743c.h() <= iArr[0] / 8) {
                zM = true;
            }
            if (zM && z10) {
                zArr[0] = true;
            }
            return !zM;
        }
        if (iN == 1) {
            s(c1743c, iArr);
        } else {
            if (iN != 2) {
                throw new C1754n(String.format("[%s] Bad compression type '11' at the bit index '%d'.", A.class.getSimpleName(), Integer.valueOf(iArr[0])));
            }
            r(c1743c, iArr);
        }
        z10 = false;
        if (c1743c.h() <= iArr[0] / 8) {
            zM = true;
        }
        if (zM) {
            zArr[0] = true;
        }
        return !zM;
    }

    private static void q(C1743c c1743c, int[] iArr, r rVar, r rVar2) throws C1754n {
        while (true) {
            int iE = rVar.e(c1743c, iArr);
            if (iE == 256) {
                return;
            }
            if (iE < 0 || iE > 255) {
                C1748h.e(c1743c, iArr, iE);
                C1748h.c(c1743c, iArr, rVar2);
            }
        }
    }

    private static void r(C1743c c1743c, int[] iArr) throws C1754n {
        r[] rVarArr = new r[2];
        C1748h.d(c1743c, iArr, rVarArr);
        q(c1743c, iArr, rVarArr[0], rVarArr[1]);
    }

    private static void s(C1743c c1743c, int[] iArr) throws C1754n {
        q(c1743c, iArr, C1753m.g(), C1752l.g());
    }

    private static int t(C1743c c1743c, int[] iArr) {
        int i10 = ((iArr[0] + 7) & (-8)) / 8;
        int iD = (c1743c.d(i10) & 255) + ((c1743c.d(i10 + 1) & 255) * 256);
        iArr[0] = (i10 + 4 + iD) * 8;
        return iD;
    }

    private void u(String str, String str2) throws T {
        if ("server_no_context_takeover".equals(str)) {
            this.f22032c = true;
            return;
        }
        if ("client_no_context_takeover".equals(str)) {
            this.f22033d = true;
            return;
        }
        if ("server_max_window_bits".equals(str)) {
            this.f22034e = m(str, str2);
            return;
        }
        if ("client_max_window_bits".equals(str)) {
            this.f22035f = m(str, str2);
            return;
        }
        throw new T(S.PERMESSAGE_DEFLATE_UNSUPPORTED_PARAMETER, "permessage-deflate extension contains an unsupported parameter: " + str);
    }

    @Override // p030ba.U
    void g() throws T {
        for (Map.Entry<String, String> entry : d().entrySet()) {
            u(entry.getKey(), entry.getValue());
        }
        this.f22036g = this.f22034e + 1024;
    }

    @Override // p030ba.AbstractC1765z
    protected byte[] h(byte[] bArr) throws T {
        if (!l(bArr)) {
            return bArr;
        }
        try {
            return j(C1746f.a(bArr));
        } catch (Exception e10) {
            throw new T(S.COMPRESSION_ERROR, String.format("Failed to compress the message: %s", e10.getMessage()), e10);
        }
    }

    @Override // p030ba.AbstractC1765z
    protected byte[] i(byte[] bArr) throws T {
        int length = bArr.length;
        byte[] bArr2 = f22031i;
        C1743c c1743c = new C1743c(length + bArr2.length);
        c1743c.k(bArr);
        c1743c.k(bArr2);
        if (this.f22037h == null) {
            this.f22037h = new C1743c(this.f22036g);
        }
        int iH = this.f22037h.h();
        try {
            C1747g.b(c1743c, this.f22037h);
            byte[] bArrQ = this.f22037h.q(iH);
            this.f22037h.p(this.f22036g);
            if (this.f22032c) {
                this.f22037h.a();
            }
            return bArrQ;
        } catch (Exception e10) {
            throw new T(S.DECOMPRESSION_ERROR, String.format("Failed to decompress the message: %s", e10.getMessage()), e10);
        }
    }

    public A(String str) {
        super(str);
        this.f22034e = 32768;
        this.f22035f = 32768;
    }
}
