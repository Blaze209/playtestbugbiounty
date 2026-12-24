package p005a2;

import G1.B;
import T8.AbstractC1093y;
import U1.a;
import U1.e;
import U1.i;
import U1.k;
import U1.n;
import Z0.C1276u;
import Z0.H;
import com.reactnativecommunity.clipboard.ClipboardModule;
import p037c1.C;
import p037c1.r;

/* JADX INFO: compiled from: MetadataUtil.java */
/* JADX INFO: loaded from: classes.dex */
final class j {
    private static e a(int i10, C c10) {
        int iQ = c10.q();
        if (c10.q() == 1684108385) {
            c10.V(8);
            String strC = c10.C(iQ - 16);
            return new e("und", strC, strC);
        }
        r.i("MetadataUtil", "Failed to parse comment attribute: " + a.a(i10));
        return null;
    }

    private static a b(C c10) {
        String str;
        int iQ = c10.q();
        if (c10.q() != 1684108385) {
            r.i("MetadataUtil", "Failed to parse cover art attribute");
            return null;
        }
        int iB = a.b(c10.q());
        if (iB == 13) {
            str = ClipboardModule.MIMETYPE_JPEG;
        } else {
            str = iB == 14 ? ClipboardModule.MIMETYPE_PNG : null;
        }
        if (str == null) {
            r.i("MetadataUtil", "Unrecognized cover art flags: " + iB);
            return null;
        }
        c10.V(4);
        int i10 = iQ - 16;
        byte[] bArr = new byte[i10];
        c10.l(bArr, 0, i10);
        return new a(str, null, 3, bArr);
    }

    public static H.b c(C c10) {
        int iF = c10.f() + c10.q();
        int iQ = c10.q();
        int i10 = (iQ >> 24) & 255;
        try {
            if (i10 == 169 || i10 == 253) {
                int i11 = 16777215 & iQ;
                if (i11 == 6516084) {
                    e eVarA = a(iQ, c10);
                    c10.U(iF);
                    return eVarA;
                }
                if (i11 == 7233901 || i11 == 7631467) {
                    n nVarJ = j(iQ, "TIT2", c10);
                    c10.U(iF);
                    return nVarJ;
                }
                if (i11 == 6516589 || i11 == 7828084) {
                    n nVarJ2 = j(iQ, "TCOM", c10);
                    c10.U(iF);
                    return nVarJ2;
                }
                if (i11 == 6578553) {
                    n nVarJ3 = j(iQ, "TDRC", c10);
                    c10.U(iF);
                    return nVarJ3;
                }
                if (i11 == 4280916) {
                    n nVarJ4 = j(iQ, "TPE1", c10);
                    c10.U(iF);
                    return nVarJ4;
                }
                if (i11 == 7630703) {
                    n nVarJ5 = j(iQ, "TSSE", c10);
                    c10.U(iF);
                    return nVarJ5;
                }
                if (i11 == 6384738) {
                    n nVarJ6 = j(iQ, "TALB", c10);
                    c10.U(iF);
                    return nVarJ6;
                }
                if (i11 == 7108978) {
                    n nVarJ7 = j(iQ, "USLT", c10);
                    c10.U(iF);
                    return nVarJ7;
                }
                if (i11 == 6776174) {
                    n nVarJ8 = j(iQ, "TCON", c10);
                    c10.U(iF);
                    return nVarJ8;
                }
                if (i11 == 6779504) {
                    n nVarJ9 = j(iQ, "TIT1", c10);
                    c10.U(iF);
                    return nVarJ9;
                }
            } else {
                if (iQ == 1735291493) {
                    n nVarI = i(c10);
                    c10.U(iF);
                    return nVarI;
                }
                if (iQ == 1684632427) {
                    n nVarD = d(iQ, "TPOS", c10);
                    c10.U(iF);
                    return nVarD;
                }
                if (iQ == 1953655662) {
                    n nVarD2 = d(iQ, "TRCK", c10);
                    c10.U(iF);
                    return nVarD2;
                }
                if (iQ == 1953329263) {
                    i iVarF = f(iQ, "TBPM", c10, true, false);
                    c10.U(iF);
                    return iVarF;
                }
                if (iQ == 1668311404) {
                    i iVarF2 = f(iQ, "TCMP", c10, true, true);
                    c10.U(iF);
                    return iVarF2;
                }
                if (iQ == 1668249202) {
                    a aVarB = b(c10);
                    c10.U(iF);
                    return aVarB;
                }
                if (iQ == 1631670868) {
                    n nVarJ10 = j(iQ, "TPE2", c10);
                    c10.U(iF);
                    return nVarJ10;
                }
                if (iQ == 1936682605) {
                    n nVarJ11 = j(iQ, "TSOT", c10);
                    c10.U(iF);
                    return nVarJ11;
                }
                if (iQ == 1936679276) {
                    n nVarJ12 = j(iQ, "TSOA", c10);
                    c10.U(iF);
                    return nVarJ12;
                }
                if (iQ == 1936679282) {
                    n nVarJ13 = j(iQ, "TSOP", c10);
                    c10.U(iF);
                    return nVarJ13;
                }
                if (iQ == 1936679265) {
                    n nVarJ14 = j(iQ, "TSO2", c10);
                    c10.U(iF);
                    return nVarJ14;
                }
                if (iQ == 1936679791) {
                    n nVarJ15 = j(iQ, "TSOC", c10);
                    c10.U(iF);
                    return nVarJ15;
                }
                if (iQ == 1920233063) {
                    i iVarF3 = f(iQ, "ITUNESADVISORY", c10, false, false);
                    c10.U(iF);
                    return iVarF3;
                }
                if (iQ == 1885823344) {
                    i iVarF4 = f(iQ, "ITUNESGAPLESS", c10, false, true);
                    c10.U(iF);
                    return iVarF4;
                }
                if (iQ == 1936683886) {
                    n nVarJ16 = j(iQ, "TVSHOWSORT", c10);
                    c10.U(iF);
                    return nVarJ16;
                }
                if (iQ == 1953919848) {
                    n nVarJ17 = j(iQ, "TVSHOW", c10);
                    c10.U(iF);
                    return nVarJ17;
                }
                if (iQ == 757935405) {
                    i iVarG = g(c10, iF);
                    c10.U(iF);
                    return iVarG;
                }
            }
            r.b("MetadataUtil", "Skipped unknown metadata entry: " + a.a(iQ));
            c10.U(iF);
            return null;
        } catch (Throwable th) {
            c10.U(iF);
            throw th;
        }
    }

    private static n d(int i10, String str, C c10) {
        int iQ = c10.q();
        if (c10.q() == 1684108385 && iQ >= 22) {
            c10.V(10);
            int iN = c10.N();
            if (iN > 0) {
                String str2 = "" + iN;
                int iN2 = c10.N();
                if (iN2 > 0) {
                    str2 = str2 + "/" + iN2;
                }
                return new n(str, null, AbstractC1093y.A(str2));
            }
        }
        r.i("MetadataUtil", "Failed to parse index/count attribute: " + a.a(i10));
        return null;
    }

    private static int e(C c10) {
        int iQ = c10.q();
        if (c10.q() == 1684108385) {
            c10.V(8);
            int i10 = iQ - 16;
            if (i10 == 1) {
                return c10.H();
            }
            if (i10 == 2) {
                return c10.N();
            }
            if (i10 == 3) {
                return c10.K();
            }
            if (i10 == 4 && (c10.j() & 128) == 0) {
                return c10.L();
            }
        }
        r.i("MetadataUtil", "Failed to parse data atom to int");
        return -1;
    }

    private static i f(int i10, String str, C c10, boolean z10, boolean z11) {
        int iE = e(c10);
        if (z11) {
            iE = Math.min(1, iE);
        }
        if (iE >= 0) {
            return z10 ? new n(str, null, AbstractC1093y.A(Integer.toString(iE))) : new e("und", str, Integer.toString(iE));
        }
        r.i("MetadataUtil", "Failed to parse uint8 attribute: " + a.a(i10));
        return null;
    }

    private static i g(C c10, int i10) {
        String strC = null;
        String strC2 = null;
        int i11 = -1;
        int i12 = -1;
        while (c10.f() < i10) {
            int iF = c10.f();
            int iQ = c10.q();
            int iQ2 = c10.q();
            c10.V(4);
            if (iQ2 == 1835360622) {
                strC = c10.C(iQ - 12);
            } else if (iQ2 == 1851878757) {
                strC2 = c10.C(iQ - 12);
            } else {
                if (iQ2 == 1684108385) {
                    i11 = iF;
                    i12 = iQ;
                }
                c10.V(iQ - 12);
            }
        }
        if (strC == null || strC2 == null || i11 == -1) {
            return null;
        }
        c10.U(i11);
        c10.V(16);
        return new k(strC, strC2, c10.C(i12 - 16));
    }

    public static p053d1.a h(C c10, int i10, String str) {
        while (true) {
            int iF = c10.f();
            if (iF >= i10) {
                return null;
            }
            int iQ = c10.q();
            if (c10.q() == 1684108385) {
                int iQ2 = c10.q();
                int iQ3 = c10.q();
                int i11 = iQ - 16;
                byte[] bArr = new byte[i11];
                c10.l(bArr, 0, i11);
                return new p053d1.a(str, bArr, iQ3, iQ2);
            }
            c10.U(iF + iQ);
        }
    }

    private static n i(C c10) {
        String strA = U1.j.a(e(c10) - 1);
        if (strA != null) {
            return new n("TCON", null, AbstractC1093y.A(strA));
        }
        r.i("MetadataUtil", "Failed to parse standard genre code");
        return null;
    }

    private static n j(int i10, String str, C c10) {
        int iQ = c10.q();
        if (c10.q() == 1684108385) {
            c10.V(8);
            return new n(str, null, AbstractC1093y.A(c10.C(iQ - 16)));
        }
        r.i("MetadataUtil", "Failed to parse text attribute: " + a.a(i10));
        return null;
    }

    public static void k(int i10, B b10, C1276u.b bVar) {
        if (i10 == 1 && b10.a()) {
            bVar.V(b10.f2689a).W(b10.f2690b);
        }
    }

    public static void l(int i10, H h10, C1276u.b bVar, H... hArr) {
        H h11 = new H(new H.b[0]);
        if (h10 != null) {
            for (int i11 = 0; i11 < h10.i(); i11++) {
                H.b bVarG = h10.g(i11);
                if (bVarG instanceof p053d1.a) {
                    p053d1.a aVar = (p053d1.a) bVarG;
                    if (!aVar.f30719q.equals("com.android.capture.fps")) {
                        h11 = h11.a(aVar);
                    } else if (i10 == 2) {
                        h11 = h11.a(aVar);
                    }
                }
            }
        }
        for (H h12 : hArr) {
            h11 = h11.b(h12);
        }
        if (h11.i() > 0) {
            bVar.h0(h11);
        }
    }
}
