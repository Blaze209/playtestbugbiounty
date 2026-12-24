package p030ba;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: WebSocketFrame.java */
/* JADX INFO: loaded from: classes2.dex */
public class W {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f22216a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f22217b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f22218c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f22219d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f22220e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f22221f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private byte[] f22222g;

    static byte[] H(byte[] bArr, byte[] bArr2) {
        if (bArr != null && bArr.length >= 4 && bArr2 != null) {
            for (int i10 = 0; i10 < bArr2.length; i10++) {
                bArr2[i10] = (byte) (bArr2[i10] ^ bArr[i10 % 4]);
            }
        }
        return bArr2;
    }

    private static List<W> R(W w10, int i10) {
        byte[] bArrU = w10.u();
        boolean zR = w10.r();
        ArrayList arrayList = new ArrayList();
        w10.J(false).N(Arrays.copyOf(bArrU, i10));
        arrayList.add(w10);
        int i11 = i10;
        while (i11 < bArrU.length) {
            int i12 = i11 + i10;
            arrayList.add(j(Arrays.copyOfRange(bArrU, i11, Math.min(i12, bArrU.length))));
            i11 = i12;
        }
        if (zR) {
            ((W) arrayList.get(arrayList.size() - 1)).J(true);
        }
        return arrayList;
    }

    static List<W> S(W w10, int i10, AbstractC1765z abstractC1765z) {
        if (i10 == 0 || w10.v() <= i10) {
            return null;
        }
        if (w10.A() || w10.G()) {
            w10 = f(w10, abstractC1765z);
            if (w10.v() <= i10) {
                return null;
            }
        } else if (!w10.C()) {
            return null;
        }
        return R(w10, i10);
    }

    private void a(StringBuilder sb2) {
        byte[] bArr;
        if (c(sb2)) {
            return;
        }
        int i10 = 0;
        while (true) {
            bArr = this.f22222g;
            if (i10 >= bArr.length) {
                break;
            }
            sb2.append(String.format("%02X ", Integer.valueOf(bArr[i10] & 255)));
            i10++;
        }
        if (bArr.length != 0) {
            sb2.setLength(sb2.length() - 1);
        }
    }

    private void b(StringBuilder sb2) {
        sb2.append(",CloseCode=");
        sb2.append(p());
        sb2.append(",Reason=");
        String strQ = q();
        if (strQ == null) {
            sb2.append("null");
            return;
        }
        sb2.append("\"");
        sb2.append(strQ);
        sb2.append("\"");
    }

    private boolean c(StringBuilder sb2) {
        sb2.append(",Payload=");
        if (this.f22222g == null) {
            sb2.append("null");
            return true;
        }
        if (!this.f22217b) {
            return false;
        }
        sb2.append("compressed");
        return true;
    }

    private void d(StringBuilder sb2) {
        if (c(sb2)) {
            return;
        }
        sb2.append("\"");
        sb2.append(w());
        sb2.append("\"");
    }

    private static byte[] e(byte[] bArr, AbstractC1765z abstractC1765z) {
        try {
            return abstractC1765z.h(bArr);
        } catch (T unused) {
            return bArr;
        }
    }

    static W f(W w10, AbstractC1765z abstractC1765z) {
        byte[] bArrU;
        if (abstractC1765z == null) {
            return w10;
        }
        if ((w10.G() || w10.A()) && w10.r() && !w10.x() && (bArrU = w10.u()) != null && bArrU.length != 0) {
            byte[] bArrE = e(bArrU, abstractC1765z);
            if (bArrU.length <= bArrE.length) {
                return w10;
            }
            w10.N(bArrE);
            w10.O(true);
        }
        return w10;
    }

    public static W g() {
        return new W().J(true).L(8);
    }

    public static W h(int i10, String str) {
        return g().I(i10, str);
    }

    public static W i() {
        return new W().L(0);
    }

    public static W j(byte[] bArr) {
        return i().N(bArr);
    }

    public static W k() {
        return new W().J(true).L(9);
    }

    public static W l(byte[] bArr) {
        return k().N(bArr);
    }

    public static W m() {
        return new W().J(true).L(10);
    }

    public static W n(byte[] bArr) {
        return m().N(bArr);
    }

    public static W o(String str) {
        return new W().J(true).L(1).M(str);
    }

    public boolean A() {
        return this.f22220e == 2;
    }

    public boolean B() {
        return this.f22220e == 8;
    }

    public boolean C() {
        return this.f22220e == 0;
    }

    public boolean D() {
        int i10 = this.f22220e;
        return 8 <= i10 && i10 <= 15;
    }

    public boolean E() {
        return this.f22220e == 9;
    }

    public boolean F() {
        return this.f22220e == 10;
    }

    public boolean G() {
        return this.f22220e == 1;
    }

    public W I(int i10, String str) {
        byte[] bArr = {(byte) ((i10 >> 8) & 255), (byte) (i10 & 255)};
        if (str == null || str.length() == 0) {
            return N(bArr);
        }
        byte[] bArrD = C1760u.d(str);
        byte[] bArr2 = new byte[bArrD.length + 2];
        System.arraycopy(bArr, 0, bArr2, 0, 2);
        System.arraycopy(bArrD, 0, bArr2, 2, bArrD.length);
        return N(bArr2);
    }

    public W J(boolean z10) {
        this.f22216a = z10;
        return this;
    }

    W K(boolean z10) {
        this.f22221f = z10;
        return this;
    }

    public W L(int i10) {
        this.f22220e = i10;
        return this;
    }

    public W M(String str) {
        return (str == null || str.length() == 0) ? N(null) : N(C1760u.d(str));
    }

    public W N(byte[] bArr) {
        if (bArr != null && bArr.length == 0) {
            bArr = null;
        }
        this.f22222g = bArr;
        return this;
    }

    public W O(boolean z10) {
        this.f22217b = z10;
        return this;
    }

    public W P(boolean z10) {
        this.f22218c = z10;
        return this;
    }

    public W Q(boolean z10) {
        this.f22219d = z10;
        return this;
    }

    public int p() {
        byte[] bArr = this.f22222g;
        if (bArr == null || bArr.length < 2) {
            return 1005;
        }
        return (bArr[1] & 255) | ((bArr[0] & 255) << 8);
    }

    public String q() {
        byte[] bArr = this.f22222g;
        if (bArr == null || bArr.length < 3) {
            return null;
        }
        return C1760u.r(bArr, 2, bArr.length - 2);
    }

    public boolean r() {
        return this.f22216a;
    }

    boolean s() {
        return this.f22221f;
    }

    public int t() {
        return this.f22220e;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("WebSocketFrame(FIN=");
        sb2.append(this.f22216a ? "1" : "0");
        sb2.append(",RSV1=");
        sb2.append(this.f22217b ? "1" : "0");
        sb2.append(",RSV2=");
        sb2.append(this.f22218c ? "1" : "0");
        sb2.append(",RSV3=");
        sb2.append(this.f22219d ? "1" : "0");
        sb2.append(",Opcode=");
        sb2.append(C1760u.p(this.f22220e));
        sb2.append(",Length=");
        sb2.append(v());
        int i10 = this.f22220e;
        if (i10 == 1) {
            d(sb2);
        } else if (i10 == 2) {
            a(sb2);
        } else if (i10 == 8) {
            b(sb2);
        }
        sb2.append(")");
        return sb2.toString();
    }

    public byte[] u() {
        return this.f22222g;
    }

    public int v() {
        byte[] bArr = this.f22222g;
        if (bArr == null) {
            return 0;
        }
        return bArr.length;
    }

    public String w() {
        byte[] bArr = this.f22222g;
        if (bArr == null) {
            return null;
        }
        return C1760u.q(bArr);
    }

    public boolean x() {
        return this.f22217b;
    }

    public boolean y() {
        return this.f22218c;
    }

    public boolean z() {
        return this.f22219d;
    }
}
