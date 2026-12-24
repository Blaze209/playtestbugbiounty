package le;

import app.notifee.core.event.NotificationEvent;
import java.net.IDN;
import java.net.InetAddress;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import ze.C3373e;

/* JADX INFO: compiled from: hostnames.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0007\u001a\u0013\u0010\u0001\u001a\u0004\u0018\u00010\u0000*\u00020\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u0013\u0010\u0004\u001a\u00020\u0003*\u00020\u0000H\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001a)\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0006\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\f\u001a7\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0017\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"", "e", "(Ljava/lang/String;)Ljava/lang/String;", "", "a", "(Ljava/lang/String;)Z", "input", "", "pos", "limit", "Ljava/net/InetAddress;", "c", "(Ljava/lang/String;II)Ljava/net/InetAddress;", "", "address", "addressOffset", "b", "(Ljava/lang/String;II[BI)Z", "d", "([B)Ljava/lang/String;", "okhttp"}, k = 2, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
public final class a {
    private static final boolean a(String str) {
        int length = str.length();
        for (int i10 = 0; i10 < length; i10++) {
            char cCharAt = str.charAt(i10);
            if (l.h(cCharAt, 31) <= 0 || l.h(cCharAt, 127) >= 0 || Zd.l.Y(" #%/:?@[\\]", cCharAt, 0, false, 6, null) != -1) {
                return true;
            }
        }
        return false;
    }

    private static final boolean b(String str, int i10, int i11, byte[] bArr, int i12) {
        int i13 = i12;
        while (i10 < i11) {
            if (i13 == bArr.length) {
                return false;
            }
            if (i13 != i12) {
                if (str.charAt(i10) != '.') {
                    return false;
                }
                i10++;
            }
            int i14 = i10;
            int i15 = 0;
            while (i14 < i11) {
                char cCharAt = str.charAt(i14);
                if (l.h(cCharAt, 48) < 0 || l.h(cCharAt, 57) > 0) {
                    break;
                }
                if ((i15 == 0 && i10 != i14) || (i15 = ((i15 * 10) + cCharAt) - 48) > 255) {
                    return false;
                }
                i14++;
            }
            if (i14 - i10 == 0) {
                return false;
            }
            bArr[i13] = (byte) i15;
            i13++;
            i10 = i14;
        }
        return i13 == i12 + 4;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x006b  */
    /* JADX WARN: Code duplicated, block: B:33:0x0075 A[LOOP:1: B:30:0x0069->B:33:0x0075, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:54:0x007b A[EDGE_INSN: B:54:0x007b->B:34:0x007b BREAK  A[LOOP:1: B:30:0x0069->B:33:0x0075], SYNTHETIC] */
    private static final InetAddress c(String str, int i10, int i11) {
        int i12;
        int i13;
        int I10;
        byte[] bArr = new byte[16];
        int i14 = i10;
        int i15 = -1;
        int i16 = -1;
        int i17 = 0;
        while (i14 < i11) {
            if (i17 == 16) {
                return null;
            }
            int i18 = i14 + 2;
            if (i18 <= i11 && Zd.l.G(str, "::", i14, false, 4, null)) {
                if (i15 != -1) {
                    return null;
                }
                i17 += 2;
                if (i18 == i11) {
                    i15 = i17;
                    break;
                }
                i16 = i18;
                i15 = i17;
                i14 = i16;
                i12 = 0;
                while (i14 < i11) {
                    I10 = e.I(str.charAt(i14));
                    if (I10 != -1) {
                        break;
                        break;
                    }
                    i12 = (i12 << 4) + I10;
                    i14++;
                }
                i13 = i14 - i16;
                if (i13 != 0) {
                }
                return null;
            }
            if (i17 != 0) {
                if (!Zd.l.G(str, ":", i14, false, 4, null)) {
                    if (!Zd.l.G(str, ".", i14, false, 4, null) || !b(str, i16, i11, bArr, i17 - 2)) {
                        return null;
                    }
                    i17 += 2;
                    break;
                }
                i14++;
            }
            i16 = i14;
            i14 = i16;
            i12 = 0;
            while (i14 < i11) {
                I10 = e.I(str.charAt(i14));
                if (I10 != -1) {
                    break;
                }
                i12 = (i12 << 4) + I10;
                i14++;
            }
            i13 = i14 - i16;
            if (i13 != 0 || i13 > 4) {
                return null;
            }
            int i19 = i17 + 1;
            bArr[i17] = (byte) ((i12 >>> 8) & 255);
            i17 += 2;
            bArr[i19] = (byte) (i12 & 255);
        }
        if (i17 != 16) {
            if (i15 == -1) {
                return null;
            }
            int i20 = i17 - i15;
            System.arraycopy(bArr, i15, bArr, 16 - i20, i20);
            Arrays.fill(bArr, i15, (16 - i17) + i15, (byte) 0);
        }
        return InetAddress.getByAddress(bArr);
    }

    private static final String d(byte[] bArr) {
        int i10 = -1;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        while (i12 < bArr.length) {
            int i14 = i12;
            while (i14 < 16 && bArr[i14] == 0 && bArr[i14 + 1] == 0) {
                i14 += 2;
            }
            int i15 = i14 - i12;
            if (i15 > i13 && i15 >= 4) {
                i10 = i12;
                i13 = i15;
            }
            i12 = i14 + 2;
        }
        C3373e c3373e = new C3373e();
        while (i11 < bArr.length) {
            if (i11 == i10) {
                c3373e.Y(58);
                i11 += i13;
                if (i11 == 16) {
                    c3373e.Y(58);
                }
            } else {
                if (i11 > 0) {
                    c3373e.Y(58);
                }
                c3373e.M0((e.d(bArr[i11], 255) << 8) | e.d(bArr[i11 + 1], 255));
                i11 += 2;
            }
        }
        return c3373e.n1();
    }

    public static final String e(String str) {
        l.g(str, "<this>");
        if (!Zd.l.M(str, ":", false, 2, null)) {
            try {
                String ascii = IDN.toASCII(str);
                l.f(ascii, "toASCII(host)");
                Locale US = Locale.US;
                l.f(US, "US");
                String lowerCase = ascii.toLowerCase(US);
                l.f(lowerCase, "this as java.lang.String).toLowerCase(locale)");
                if (lowerCase.length() == 0 || a(lowerCase)) {
                    return null;
                }
                return lowerCase;
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }
        InetAddress inetAddressC = (Zd.l.H(str, "[", false, 2, null) && Zd.l.s(str, "]", false, 2, null)) ? c(str, 1, str.length() - 1) : c(str, 0, str.length());
        if (inetAddressC == null) {
            return null;
        }
        byte[] address = inetAddressC.getAddress();
        if (address.length == 16) {
            l.f(address, "address");
            return d(address);
        }
        if (address.length == 4) {
            return inetAddressC.getHostAddress();
        }
        throw new AssertionError("Invalid IPv6 address: '" + str + '\'');
    }
}
